package com.ahmet033.leica;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.os.Handler;
import android.util.Log;
import android.view.AttachedSurfaceControl;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;

/**
 * Kamera acilirken bulanik son kare yerine kapali diyafram; ilk goruntu gelince acilir.
 * Acilis sirasinda ana is parcacigi kamerayla mesgul oldugundan hareket ayri is parcaciginda,
 * onizlemenin ustunde ve dugmelerin altinda duran bir katmanda oynar.
 */
public final class Acilis implements Choreographer.FrameCallback {
    /** iPhone'da (iOS 6) 290 ms; 290 uzun, 140 kisa bulundugu icin ikisinin ortasi. Delik sabit hizla buyur. */
    private static final long SURE_NS = 215_000_000L;
    private static final long KARE_BEKLE_NS = 500_000_000L;
    private static volatile Bitmap kapali;

    private final SurfaceControl yaprak;
    private final SurfaceControl.Transaction tx;
    private boolean basladi;
    private long istek, ilk;
    private int sayac, son = -1;

    private Acilis(SurfaceControl yaprak, SurfaceControl.Transaction tx) {
        this.yaprak = yaprak;
        this.tx = tx;
    }

    /** Ortuye konacak resim: kapali diyafram; acilamazsa uygulamanin kendi bulanik karesi. */
    public static Bitmap kapak(Bitmap bulanik) {
        try {
            Diyafram.hazirla();
            Bitmap k = kapali;
            if (k == null || k.isRecycled()) kapali = k = Diyafram.oku(Diyafram.KARE - 1);
            if (k != null) return k;
        } catch (Throwable t) {
            Log.w("UcanFoto", "acilis kapagi", t);
        }
        return bulanik;
    }

    /** Bulanik kare icin hesaplanan donus acisi diyaframa uygulanmaz. */
    public static int donus(Bitmap b, int aci) {
        return b != null && b == kapali ? 0 : aci;
    }

    /** Ilk goruntu geldi: diyafram ortuyorsa acilarak, degilse eskisi gibi hemen kalkar. */
    public static void kaldir(ImageView g, Activity a, Surface yuzey, SurfaceView gpu, SurfaceView saf) {
        try {
            if (resim(g) == kapali && kapali != null && g.isShown() && g.getWidth() > 0) ac(g, a, yuzey, gpu, saf);
        } catch (Throwable t) {
            Log.w("UcanFoto", "acilis", t);
        }
        gizle(g);
    }

    private static void ac(ImageView g, Activity a, Surface yuzey, SurfaceView gpu, SurfaceView saf) {
        SurfaceView onizleme = saf != null && yuzey != null && saf.getHolder().getSurface() == yuzey ? saf : gpu;
        AttachedSurfaceControl kok = a.getWindow().getRootSurfaceControl();
        if (kok == null || onizleme == null || !onizleme.isShown() || onizleme.getWidth() == 0) return;
        SurfaceControl ust = onizleme.getSurfaceControl();
        if (ust == null || !ust.isValid()) return;
        int[] k = new int[2];
        g.getLocationInWindow(k);
        Rect yer = UcanFoto.yuzeyde(onizleme, new Rect(k[0], k[1], k[0] + g.getWidth(), k[1] + g.getHeight()));
        if (yer.isEmpty()) return;

        // Kapali katman once ortunun altina konur; ortu ekrandan gercekten kalkinca hareket baslar.
        SurfaceControl.Transaction tx = new SurfaceControl.Transaction();
        Acilis s = new Acilis(Diyafram.yaprakKatmani(ust, yer, kapali, tx), tx);
        tx.apply();
        // Once yedek: asagida ne olursa olsun katman oynayip kalkar, ekranda asili kalmaz.
        Handler is = UcanFoto.is();
        is.postDelayed(s::basla, 400);
        SurfaceControl.Transaction kalkis = new SurfaceControl.Transaction();
        kalkis.addTransactionCommittedListener(is::post, s::basla);
        kok.applyTransactionOnDraw(kalkis);
    }

    /** Uygulama kapanirken ortudeki resmi geri donusturuyor; ortak karemiz silinmesin. */
    public static void birak(ImageView g) {
        if (g != null && kapali != null && resim(g) == kapali) g.setImageDrawable(null);
    }

    private static Bitmap resim(ImageView g) {
        Drawable d = g.getDrawable();
        return d instanceof BitmapDrawable ? ((BitmapDrawable) d).getBitmap() : null;
    }

    public static void gizle(ImageView g) {
        g.setImageBitmap(null);
        g.setVisibility(View.GONE);
    }

    private void basla() {
        if (basladi) return;
        basladi = true;
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override
    public void doFrame(long an) {
        if (istek == 0) istek = an;
        Bitmap[] kareler = Diyafram.kareler();
        if (kareler == null && an - istek < KARE_BEKLE_NS) {
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        if (ilk == 0) ilk = an;
        float t = (an - ilk) / (float) SURE_NS;
        try {
            if (kareler != null && t < 1f) {
                int i = Math.round((1f - t) * (Diyafram.KARE - 1));
                if (i != son) {
                    HardwareBuffer hb = kareler[i].getHardwareBuffer();
                    tx.setBuffer(yaprak, hb).apply();
                    hb.close();
                    son = i;
                    sayac++;
                }
                Choreographer.getInstance().postFrameCallback(this);
                return;
            }
            Log.d("UcanFoto", "acilis diyaframi bitti, kare=" + sayac + " bekleme=" + (ilk - istek) / 1_000_000
                    + "ms toplam=" + (an - ilk) / 1_000_000 + "ms");
        } catch (Throwable e) {
            Log.w("UcanFoto", "acilis karesi", e);
        }
        tx.reparent(yaprak, null).apply();
        yaprak.release();
        tx.close();
    }
}
