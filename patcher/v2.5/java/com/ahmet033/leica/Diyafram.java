package com.ahmet033.leica;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.IntStream;

/** Cekimde onizlemenin ustunde kapanip acilan diyafram; dugmelerin altinda kalir. */
final class Diyafram implements Choreographer.FrameCallback {
    private static final int EN = 810, BOY = 1080;
    static final int KARE = 16;
    private static final long YARI_NS = 120_000_000L;
    /** Tam kapaliyken ve acildiktan sonra fotografin durdugu sure (iPhone videosundan). */
    private static final long KAPALI_NS = 70_000_000L;
    private static final long DUR_NS = 85_000_000L;
    private static final long BEKLE_NS = 400_000_000L;
    /** 0: tam acik, KARE-1: tam kapali. */
    private static volatile Bitmap[] kareler;
    private static boolean istendi;

    private final SurfaceControl ust, yaprak;
    private final Rect yer;
    private final SurfaceControl.Transaction tx = new SurfaceControl.Transaction();
    private SurfaceControl foto;
    private Runnable sonra;
    private long ilk, acilis;
    private int sayac;

    static boolean hazir() {
        return kareler != null;
    }

    static Bitmap oku(int i) {
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inPreferredConfig = Bitmap.Config.HARDWARE;
        try (InputStream g = Diyafram.class.getResourceAsStream("/assets/diyafram/" + i + ".webp")) {
            return BitmapFactory.decodeStream(g, null, o);
        } catch (IOException e) {
            return null;
        }
    }

    static Bitmap[] kareler() {
        return kareler;
    }

    /** Kareleri (diyafram-ciz.py) APK'dan bir kez acar; ucusu bekletmesin diye ayri is parcaciginda. */
    static synchronized void hazirla() {
        if (istendi) return;
        istendi = true;
        new Thread(() -> {
            try {
                long t = SystemClock.uptimeMillis();
                Bitmap[] k = new Bitmap[KARE];
                IntStream.range(0, KARE).parallel().forEach(i -> k[i] = oku(i));
                for (int i = 0; i < KARE; i++) if (k[i] == null) throw new IllegalStateException("kare " + i);
                kareler = k;
                Log.d("UcanFoto", "diyafram hazir " + (SystemClock.uptimeMillis() - t) + "ms");
            } catch (Throwable t) {
                Log.w("UcanFoto", "diyafram kareleri", t);
            }
        }, "Diyafram").start();
    }

    Diyafram(SurfaceControl ust, Rect yer) {
        this.ust = ust;
        this.yer = yer;
        yaprak = yaprakKatmani(ust, yer, kareler[0], tx);
        tx.apply();
        Choreographer.getInstance().postFrameCallback(this);
    }

    private SurfaceControl katman(String ad, Bitmap b, int z) {
        return katman(ust, ad, b, z, tx);
    }

    private static SurfaceControl katman(SurfaceControl ust, String ad, Bitmap b, int z, SurfaceControl.Transaction tx) {
        SurfaceControl sc = new SurfaceControl.Builder().setName(ad).setParent(ust).build();
        HardwareBuffer hb = b.getHardwareBuffer();
        tx.setBuffer(sc, hb).setLayer(sc, z).setVisibility(sc, true);
        hb.close();
        return sc;
    }

    /** Yaprak karesini 'yer' alanini ortalayip kaplayacak bicimde yerlestirir. */
    static SurfaceControl yaprakKatmani(SurfaceControl ust, Rect yer, Bitmap kare, SurfaceControl.Transaction tx) {
        float s = Math.max(yer.width() / (float) EN, yer.height() / (float) BOY);
        int gx = Math.round(yer.width() / s / 2), gy = Math.round(yer.height() / s / 2);
        SurfaceControl y = katman(ust, "Diyafram", kare, 100_002, tx);
        tx.setOpaque(y, false)
                .setPosition(y, yer.exactCenterX() - EN * s / 2, yer.exactCenterY() - BOY * s / 2)
                .setScale(y, s, s)
                .setCrop(y, new Rect(EN / 2 - gx, BOY / 2 - gy, EN / 2 + gx, BOY / 2 + gy))
                .setFrameRate(y, 120f, Surface.FRAME_RATE_COMPATIBILITY_DEFAULT);
        return y;
    }

    /** Cekilen kare geldi: diyafram bunun ustunde acilir, bitince 'sonra' calisir. */
    void fotoGeldi(Bitmap kare, Runnable sonra) {
        if (bitti) {
            sonra.run();
            return;
        }
        SurfaceControl f = katman("DiyaframFoto", kare, 100_001);
        tx.setOpaque(f, true).setAlpha(f, 0f)
                .setPosition(f, yer.left, yer.top)
                .setScale(f, yer.width() / (float) kare.getWidth(), yer.height() / (float) kare.getHeight());
        foto = f;
        this.sonra = sonra;
    }

    @Override
    public void doFrame(long an) {
        if (ilk == 0) ilk = an;
        sayac++;
        float kapali;
        if (acilis == 0) {
            kapali = Math.min(1f, (an - ilk) / (float) YARI_NS);
            if (an - ilk >= YARI_NS + KAPALI_NS && (foto != null || an - ilk > BEKLE_NS)) {
                acilis = an;
                if (foto != null) tx.setAlpha(foto, 1f);
            }
        } else {
            kapali = 1f - (an - acilis) / (float) YARI_NS;
        }
        // Ilk karede kapali=0; bitis yalniz acilma basladiktan sonra sayilir.
        if (acilis == 0 || an - acilis < YARI_NS + (foto == null ? 0 : DUR_NS)) {
            HardwareBuffer hb = kareler[Math.round(Math.max(0f, kapali) * (KARE - 1))].getHardwareBuffer();
            tx.setBuffer(yaprak, hb).apply();
            hb.close();
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        bitti = true;
        if (sonra != null) sonra.run();
        tx.reparent(yaprak, null);
        if (foto != null) tx.reparent(foto, null);
        tx.apply();
        yaprak.release();
        if (foto != null) foto.release();
        tx.close();
        Log.d("UcanFoto", "diyafram bitti, kare=" + sayac + " bekleme=" + (acilis - ilk - YARI_NS - KAPALI_NS) / 1_000_000
                + "ms toplam=" + (an - ilk) / 1_000_000 + "ms");
    }

    private boolean bitti;
}
