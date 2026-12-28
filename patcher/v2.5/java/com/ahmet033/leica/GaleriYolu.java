package com.ahmet033.leica;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;

/** Varsayilan galeri kameradan gelen REVIEW istegini destekliyorsa ara ekransiz acar. */
public final class GaleriYolu {
    private static final String TAG = "GaleriYolu";
    private static final String REVIEW = "com.android.camera.action.REVIEW";

    private GaleriYolu() {}

    public static void dogrudan(Context c, Intent i) {
        try {
            if (i.getPackage() != null) return;
            PackageManager pm = c.getPackageManager();
            ResolveInfo v = pm.resolveActivity(i, PackageManager.MATCH_DEFAULT_ONLY);
            // Varsayilan secilmemisse secim ekrani gelir; o zaman istege dokunulmaz.
            if (v == null || "android".equals(v.activityInfo.packageName)) return;
            Intent r = new Intent(i).setAction(REVIEW).setPackage(v.activityInfo.packageName);
            ResolveInfo d = pm.resolveActivity(r, PackageManager.MATCH_DEFAULT_ONLY);
            if (d == null) return;
            ActivityInfo a = d.activityInfo;
            if (!a.exported || !a.packageName.equals(v.activityInfo.packageName)
                    || a.name.equals(v.activityInfo.name)) return;
            i.setAction(REVIEW).setComponent(new ComponentName(a.packageName, a.name));
            // Fossify'in ara ekrani da asil ekrana bunu iletir.
            i.putExtra("is_view_intent", true);
            Log.d(TAG, "dogrudan " + a.name);
        } catch (Exception e) {
            Log.w(TAG, "eski yol", e);
        }
    }
}
