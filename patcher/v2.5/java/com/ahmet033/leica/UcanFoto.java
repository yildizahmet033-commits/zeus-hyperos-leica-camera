package com.ahmet033.leica;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.AttachedSurfaceControl;
import android.view.Choreographer;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;

import java.util.ArrayDeque;

/** Cekilen kareyi kucultup galeri simgesine ucurur. Arayuz is parcacigindan bagimsiz calisir. */
public final class UcanFoto {
    private static final String TAG = "UcanFoto";
    private static final int SIMGE_KART = 0x7f0b0c4a;
    private static final int SIMGE_RESIM = 0x7f0b0c48;
    private static final long SURE_NS = 420_000_000L;
    private static final long SOLMA_NS = 50_000_000L;
    /** Inince simgenin yeni resmi ekrana gelene kadar en cok bu kadar beklenir. */
    private static final long KONMA_NS = 120_000_000L;
    private static final long EN_COK_BEKLE_MS = 2000;
    private static final int EN_COK = 3;
    private static final int EN_GENIS = 720;

    private static final Handler ANA = new Handler(Looper.getMainLooper());
    private static Handler is;
    private static volatile int ucan;
    private static volatile long sonBaslama;
    private static volatile long sonResim;
    private static int sira;

    static synchronized Handler is() {
        if (is == null) {
            HandlerThread t = new HandlerThread(TAG, android.os.Process.THREAD_PRIORITY_DISPLAY);
            t.start();
            is = new Handler(t.getLooper());
        }
        return is;
    }

    /** Penceredeki alanin, gorunumun kendi yuzey koordinatlarindaki karsiligi. */
    static Rect yuzeyde(SurfaceView v, Rect alan) {
        Rect c = v.getHolder().getSurfaceFrame();
        int[] k = new int[2];
        v.getLocationInWindow(k);
        float ox = c.width() / (float) v.getWidth();
        float oy = c.height() / (float) v.getHeight();
        Rect r = new Rect(Math.round((alan.left - k[0]) * ox), Math.round((alan.top - k[1]) * oy),
                Math.round((alan.right - k[0]) * ox), Math.round((alan.bottom - k[1]) * oy));
        if (!r.intersect(0, 0, c.width(), c.height())) r.setEmpty();
        return r;
    }

    /**
     * Gorunumun penceredeki yeri. Telefon yan tutulunca simge doner; getLocationInWindow o zaman
     * donmus sol ust koseyi verir, bu yuzden yer simgenin ortasindan bulunur.
     */
    private static Rect pencerede(View v) {
        int[] k = new int[2];
        v.getLocationInWindow(k);
        float[] n = {0, 0, v.getWidth() / 2f, v.getHeight() / 2f};
        Matrix m = new Matrix();
        v.transformMatrixToGlobal(m);
        m.mapPoints(n);
        int x = Math.round(k[0] + n[2] - n[0] - v.getWidth() / 2f), y = Math.round(k[1] + n[3] - n[1] - v.getHeight() / 2f);
        return new Rect(x, y, x + v.getWidth(), y + v.getHeight());
    }

    /** Video kaydi durdu: galeri simgesi geri gelince goruntu simgeye suzulur (diyafram yok). */
    public static void video(Activity a, Surface yuzey, SurfaceView gpu, SurfaceView saf, Rect alan) {
        sonBaslama = SystemClock.uptimeMillis();
        videoDene(a, yuzey, gpu, saf, new Rect(alan), 8);
    }

    private static void videoDene(Activity a, Surface yuzey, SurfaceView gpu, SurfaceView saf, Rect alan, int hak) {
        ANA.postDelayed(() -> {
            if (a.isFinishing() || a.isDestroyed() || basla(a, yuzey, gpu, saf, alan, false)) return;
            if (hak > 1) videoDene(a, yuzey, gpu, saf, alan, hak - 1);
            else Log.w(TAG, "video ucusu: simge gorunmedi");
        }, 16);
    }

    /** true: ucus ustlenildi, uygulamanin kendi karartmasi gerekmez. */
    public static boolean basla(Activity a, Surface yuzey, SurfaceView gpu, SurfaceView saf, Rect alan) {
        return basla(a, yuzey, gpu, saf, alan, true);
    }

    private static boolean basla(Activity a, Surface yuzey, SurfaceView gpu, SurfaceView saf, Rect alan, boolean yaprakli) {
        try {
            if (a == null || yuzey == null || !yuzey.isValid() || alan == null || alan.isEmpty()) return false;
            View kart = a.findViewById(SIMGE_KART);
            View resim = a.findViewById(SIMGE_RESIM);
            if (kart == null || resim == null || !kart.isShown() || kart.getWidth() == 0) return false;
            AttachedSurfaceControl kok = a.getWindow().getRootSurfaceControl();
            if (kok == null) return false;
            if (ucan >= EN_COK) return true;

            // Buyuk (GPU) yuzeyde onizleme yalniz bir bolumu kaplar; saf yuzey zaten alan kadardir.
            Rect kaynak = null;
            if (gpu != null && gpu.getHolder().getSurface() == yuzey && gpu.getWidth() > 0) {
                Rect cerceve = gpu.getHolder().getSurfaceFrame();
                int[] k = new int[2];
                gpu.getLocationInWindow(k);
                float ox = cerceve.width() / (float) gpu.getWidth();
                float oy = cerceve.height() / (float) gpu.getHeight();
                kaynak = new Rect(Math.round((alan.left - k[0]) * ox), Math.round((alan.top - k[1]) * oy),
                        Math.round((alan.right - k[0]) * ox), Math.round((alan.bottom - k[1]) * oy));
                if (!kaynak.intersect(0, 0, cerceve.width(), cerceve.height())) return false;
            }
            // Siyah katman onizlemenin hemen ustune, pencerenin (dugmelerin) altina baglanir.
            // Kamera cogu zaman ara yuzey (SurfaceTexture) verir; o zaman ekrandaki GPU gorunumudur.
            SurfaceView onizleme = saf != null && saf.getHolder().getSurface() == yuzey ? saf : gpu;
            if (onizleme != null && (!onizleme.isShown() || onizleme.getWidth() == 0)) onizleme = null;
            SurfaceControl ust = onizleme == null ? null : onizleme.getSurfaceControl();
            if (ust != null && !ust.isValid()) ust = null;
            if (ust == null) Log.w(TAG, "onizleme katmani yok, karartma pencerenin ustunde");
            Rect siyahYer = ust == null ? new Rect(alan) : yuzeyde(onizleme, alan);
            if (siyahYer.isEmpty()) return false;
            SurfaceControl siyahUst = ust;
            Rect hedef = pencerede(kart);

            Rect kesit = kaynak;
            Rect yer = new Rect(alan);
            // Art arda hizli cekimde diyafram yok, yalniz ucus.
            boolean diyaframli = yaprakli && ust != null && ucan == 0 && SystemClock.uptimeMillis() - sonBaslama > 700;
            arttir(1);
            sonBaslama = SystemClock.uptimeMillis();
            is().post(() -> {
                Diyafram d = null;
                try {
                    if (diyaframli && Diyafram.hazir()) d = new Diyafram(siyahUst, siyahYer);
                    else Diyafram.hazirla();
                } catch (Throwable t) {
                    Log.w(TAG, "diyafram", t);
                }
                Diyafram diyafram = d;
                try {
                    float oran = Math.min(1f, EN_GENIS / (float) yer.width());
                    Bitmap kare = Bitmap.createBitmap(Math.round(yer.width() * oran),
                            Math.round(yer.height() * oran), Bitmap.Config.ARGB_8888);
                    PixelCopy.request(yuzey, kesit, kare, s -> {
                        if (s != PixelCopy.SUCCESS) {
                            Log.w(TAG, "PixelCopy " + s);
                            bitti();
                            return;
                        }
                        try {
                            Ucus u = new Ucus(kok, siyahUst, siyahYer, kare, yer, hedef, (ImageView) resim);
                            if (diyafram == null) u.basla();
                            else diyafram.fotoGeldi(u.donanim, u::basla);
                        } catch (Throwable t) {
                            Log.w(TAG, "ucus", t);
                            bitti();
                        }
                    }, is());
                } catch (Throwable t) {
                    Log.w(TAG, "kopya", t);
                    bitti();
                }
            });
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "basla", t);
            return false;
        }
    }

    /** Kucuk resim guncellenirken cagrilir; ucus varsa simgenin kendi buyume animasyonunu kapatir. */
    public static boolean guncelle(Object kucukResim, boolean animasyon) {
        Diyafram.hazirla();
        if (kucukResim == null) return animasyon;
        long simdi = SystemClock.uptimeMillis();
        sonResim = simdi;
        return animasyon && ucan == 0 && simdi - sonBaslama > 5000;
    }

    /** Simgeye konmayi bekleyen resim; ait: resim geldiginde en son baslamis ucus. */
    private static final class Bekleyen {
        final ImageView simge;
        final Bitmap resim;
        final long ait;

        Bekleyen(ImageView simge, Bitmap resim, long ait) {
            this.simge = simge;
            this.resim = resim;
            this.ait = ait;
        }
    }

    /** Yalniz ana is parcaciginda kullanilir. */
    private static final ArrayDeque<Bekleyen> BEKLEYEN = new ArrayDeque<>();
    private static final Runnable HEPSINI_KOY = () -> koy(Long.MAX_VALUE);

    /** Uygulama galeri simgesinin resmini degistirirken cagrilir; ucus varsa resim inise kadar bekler. */
    public static void simgeKoy(ImageView simge, Bitmap resim) {
        ANA.removeCallbacks(HEPSINI_KOY);
        if (ucan == 0 || resim == null) {
            BEKLEYEN.clear();
            simge.setImageBitmap(resim);
            return;
        }
        BEKLEYEN.add(new Bekleyen(simge, resim, sonBaslama));
        ANA.postDelayed(HEPSINI_KOY, EN_COK_BEKLE_MS);
    }

    /** Verilen ucusa (ve oncekilere) ait resimlerin sonuncusunu simgeye koyar. */
    private static boolean koy(long ucus) {
        Bekleyen son = null;
        while (!BEKLEYEN.isEmpty() && BEKLEYEN.peek().ait <= ucus) son = BEKLEYEN.poll();
        if (son == null || son.resim.isRecycled()) return false;
        son.simge.setImageBitmap(son.resim);
        return true;
    }

    private static synchronized void arttir(int n) {
        ucan += n;
    }

    private static void bitti() {
        arttir(-1);
        ANA.post(() -> {
            if (ucan == 0) HEPSINI_KOY.run();
        });
    }

    private static final class Ucus implements Choreographer.FrameCallback {
        private final SurfaceControl arka, foto;
        private final Bitmap kare;
        private Bitmap donanim;
        private final Rect yer, hedef, siyahYer;
        /** Fotograf deklansoru orttugu surece dugmelerin altindaki bu katmanda ucar. */
        private final SurfaceControl alt;
        private final ImageView resim;
        private final long baslama = sonBaslama;
        private final SurfaceControl.Transaction tx = new SurfaceControl.Transaction();
        private final Rect kirp = new Rect();
        private long ilk, gecikme;
        private int sayac;

        Ucus(AttachedSurfaceControl kok, SurfaceControl siyahUst, Rect siyahYer, Bitmap kare, Rect yer, Rect hedef, ImageView resim) {
            this.kare = kare;
            this.yer = yer;
            this.hedef = hedef;
            this.siyahYer = siyahYer;
            this.resim = resim;
            // Yeni ucus eskilerin altinda kalir; seri cekimde kucuk fotograflar gorunur.
            int katman = 100_000 - 2 * (sira++ % 40_000);
            foto = katman(kok, null, "UcanFoto", kare, katman);
            alt = siyahUst == null ? null : katman(kok, siyahUst, "UcanFotoAlt", kare, 100_000);
            Bitmap siyah = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
            siyah.eraseColor(Color.BLACK);
            arka = katman(kok, siyahUst, "UcanFotoArka", siyah, katman - 1);
            tx.setPosition(arka, siyahYer.left, siyahYer.top)
                    .setScale(arka, siyahYer.width() / 8f, siyahYer.height() / 8f)
                    .setFrameRate(foto, 120f, Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
        }

        private SurfaceControl katman(AttachedSurfaceControl kok, SurfaceControl ust, String ad, Bitmap b, int z) {
            SurfaceControl sc = new SurfaceControl.Builder().setName(ad).build();
            if (ust != null) {
                tx.reparent(sc, ust);
            } else {
                SurfaceControl.Transaction bag = kok.buildReparentTransaction(sc);
                if (bag == null) throw new IllegalStateException("pencere yok");
                tx.merge(bag);
            }
            Bitmap h = b.copy(Bitmap.Config.HARDWARE, false);
            if (b == kare) donanim = h;
            HardwareBuffer hb = h.getHardwareBuffer();
            tx.setBuffer(sc, hb).setLayer(sc, z).setOpaque(sc, true).setVisibility(sc, true);
            hb.close();
            return sc;
        }

        void basla() {
            ciz(0f);
            Choreographer.getInstance().postFrameCallback(this);
        }

        /**
         * t: gecen sure orani. Egriler iPhone (iOS 6) videosunda kare kare olculen yere uyduruldu:
         * fotograf yumusak kalkip kuculur, sola neredeyse sabit hizla gider, asagi inisi gec hizlanir.
         */
        private void ciz(float t) {
            float kucul = 1f - (float) Math.pow(1f - Math.pow(t, 1.15), 2.15);
            float sola = 1f - (float) Math.pow(1f - t, 1.15);
            float asagi = (float) Math.pow(t, 1.85);
            float w = kare.getWidth(), h = kare.getHeight();
            float s0 = yer.width() / w;
            float s1 = hedef.width() / Math.min(w, h);
            float s = s0 + (s1 - s0) * kucul;
            // Sonda simgenin kare bicimine kirpilir.
            float c = Math.max(0f, (t - 0.75f) / 0.25f);
            float kisa = Math.min(w, h);
            float gw = w + (kisa - w) * c, gh = h + (kisa - h) * c;
            kirp.set(Math.round((w - gw) / 2), Math.round((h - gh) / 2),
                    Math.round((w + gw) / 2), Math.round((h + gh) / 2));
            float mx = yer.exactCenterX() + (hedef.exactCenterX() - yer.exactCenterX()) * sola;
            float my = yer.exactCenterY() + (hedef.exactCenterY() - yer.exactCenterY()) * asagi;
            float x = mx - w * s / 2, y = my - h * s / 2;
            boolean altta = alt != null && my + gh * s / 2 > hedef.top - hedef.height() / 3f
                    && mx + gw * s / 2 > yer.exactCenterX() - hedef.width();
            if (alt != null) {
                float ox = siyahYer.width() / (float) yer.width(), oy = siyahYer.height() / (float) yer.height();
                tx.setScale(alt, s * ox, s * oy)
                        .setPosition(alt, siyahYer.left + (x - yer.left) * ox, siyahYer.top + (y - yer.top) * oy)
                        .setCrop(alt, kirp)
                        .setAlpha(alt, altta ? 1f : 0f);
            }
            tx.setScale(foto, s, s)
                    .setPosition(foto, x, y)
                    .setCrop(foto, kirp)
                    .setAlpha(foto, altta ? 0f : 1f)
                    .setAlpha(arka, Math.min(1f, Math.max(0f, 1f - (t - 0.17f) / 0.63f)))
                    .apply();
        }

        @Override
        public void doFrame(long an) {
            if (ilk == 0) {
                ilk = an;
                gecikme = SystemClock.uptimeMillis() - baslama;
            }
            sayac++;
            float t = (an - ilk) / (float) SURE_NS;
            if (t < 1f) {
                ciz(t);
                Choreographer.getInstance().postFrameCallback(this);
                if (t > 0.6f && simge == null) simge = simgeResmi();
                return;
            }
            // Simgenin tam ustune in, sonra kisa surede simgeye karis.
            if (!indi) {
                indi = true;
                ciz(1f);
                ANA.post(() -> {
                    if (!koy(baslama)) {
                        if (simge == null || sonResim >= baslama) {
                            kondu = true;
                            return;
                        }
                        resim.setImageBitmap(simge);
                    }
                    resim.getViewTreeObserver().registerFrameCommitCallback(() -> kondu = true);
                });
                Choreographer.getInstance().postFrameCallback(this);
                return;
            }
            if (solma == 0) {
                if (!kondu && an - ilk - SURE_NS < KONMA_NS) {
                    Choreographer.getInstance().postFrameCallback(this);
                    return;
                }
                solma = an;
            }
            float sol = (an - solma) / (float) SOLMA_NS;
            if (sol < 1f) {
                tx.setAlpha(foto, 1f - sol).apply();
                Choreographer.getInstance().postFrameCallback(this);
                return;
            }
            if (alt != null) tx.reparent(alt, null);
            tx.reparent(foto, null).reparent(arka, null).apply();
            foto.release();
            arka.release();
            if (alt != null) alt.release();
            tx.close();
            bitti();
            Log.d(TAG, "ucus bitti, kare=" + sayac + " sure=" + (an - ilk) / 1_000_000 + "ms gecikme=" + gecikme + "ms simge=" + (sonResim - baslama) + "ms");
        }

        private boolean indi;
        private long solma;
        private volatile boolean kondu;
        private volatile Bitmap simge;

        /** Asil kucuk resim henuz gelmediyse simgeye konacak kare. */
        private Bitmap simgeResmi() {
            int boy = hedef.width();
            Bitmap k = Bitmap.createBitmap(boy, boy, Bitmap.Config.ARGB_8888);
            // Telefon yan tutulunca simge doner; kareyi ters yonde dondurup ekrandaki yonde tut.
            float aci = 0;
            for (Object v = resim; v instanceof View; v = ((View) v).getParent()) aci += ((View) v).getRotation();
            float s = boy / (float) Math.min(kare.getWidth(), kare.getHeight());
            Matrix m = new Matrix();
            m.postTranslate(-kare.getWidth() / 2f, -kare.getHeight() / 2f);
            m.postScale(s, s);
            m.postRotate(-aci);
            m.postTranslate(boy / 2f, boy / 2f);
            new Canvas(k).drawBitmap(kare, m, new Paint(Paint.FILTER_BITMAP_FLAG));
            return k;
        }
    }
}
