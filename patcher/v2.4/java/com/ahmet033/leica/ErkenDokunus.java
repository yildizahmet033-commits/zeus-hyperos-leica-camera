package com.ahmet033.leica;

import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;

/** Fotograf daha kaydedilirken galeri simgesine dokunulursa bekler, hazir olunca acar. */
public final class ErkenDokunus {
    public interface Kapi {
        Uri uri();
        void ac();
    }

    private static final String TAG = "ErkenDokunus";
    private static final long ARALIK = 100;
    private static final long SINIR = 10_000;
    private static final Handler ana = new Handler(Looper.getMainLooper());
    private static Handler is;
    // Asagidakiler yalniz ana is parcaciginda degisir.
    private static int sira;
    private static boolean bekliyor;
    private static boolean aciliyor;
    private static boolean yineHazirDegil;

    private ErkenDokunus() {}

    public static void bekle(Activity a, Kapi kapi) {
        if (aciliyor) {
            yineHazirDegil = true;
            return;
        }
        if (is == null) {
            HandlerThread t = new HandlerThread("ErkenDokunus");
            t.start();
            is = new Handler(t.getLooper());
        }
        bekliyor = true;
        Log.d(TAG, "bekleniyor " + kapi.uri());
        dene(a, kapi, kapi.uri(), ++sira, SystemClock.uptimeMillis());
    }

    public static void iptal() {
        if (bekliyor && !aciliyor) {
            bekliyor = false;
            sira++;
            Log.d(TAG, "iptal");
        }
    }

    public static void dokunma(MotionEvent e) {
        if (e.getActionMasked() == MotionEvent.ACTION_DOWN) iptal();
    }

    private static void dene(Activity a, Kapi kapi, Uri ilk, int no, long bas) {
        is.postDelayed(() -> {
            boolean hazir = ilk != null && acilir(a, ilk);
            ana.post(() -> {
                if (no != sira || !bekliyor) return;
                long gecen = SystemClock.uptimeMillis() - bas;
                Uri simdi = kapi.uri();
                if (!a.hasWindowFocus() || gecen > SINIR) {
                    iptal();
                } else if (!hazir || !ilk.equals(simdi)) {
                    // Hizli cekimde simge daha yeni fotografa gecebilir: onu bekle.
                    dene(a, kapi, simdi, no, bas);
                } else {
                    Log.d(TAG, "hazir, aciliyor: " + gecen + " ms");
                    bekliyor = false;
                    aciliyor = true;
                    yineHazirDegil = false;
                    try {
                        kapi.ac();
                    } finally {
                        aciliyor = false;
                    }
                    // Dosya tam o anda yeniden adlandirilirsa kamera yine reddeder: beklemeyi surdur.
                    if (yineHazirDegil) {
                        Log.d(TAG, "yine hazir degil, bekleniyor");
                        bekliyor = true;
                        dene(a, kapi, simdi, no, bas);
                    }
                }
            });
        }, ARALIK);
    }

    private static boolean acilir(Activity a, Uri u) {
        try (ParcelFileDescriptor p = a.getContentResolver().openFileDescriptor(u, "r")) {
            return p != null;
        } catch (Exception e) {
            return false;
        }
    }
}
