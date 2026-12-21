package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OsCompat.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tR\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/sandbox/offload/OsCompat;", "", "<init>", "()V", "isHarmonyOsNext", "", "context", "Landroid/content/Context;", "systemProp", "", "key", "isXiaomi", "()Z", "isHuawei", "oemLabel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OsCompat {
    public static final int $stable = 0;
    public static final OsCompat INSTANCE = new OsCompat();

    private OsCompat() {
    }

    public final boolean isHarmonyOsNext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager pm = context.getPackageManager();
            boolean hasHarmony = pm.hasSystemFeature("com.huawei.software.features.ohos") || pm.hasSystemFeature("ohos.system.harmony");
            if (!hasHarmony) {
                return false;
            }
            String strSystemProp = systemProp("hw_sc.build.os.enable");
            if (strSystemProp.length() == 0) {
                strSystemProp = INSTANCE.systemProp("ro.build.version.harmony");
            }
            String harmonyVer = strSystemProp;
            return StringsKt.startsWith$default(harmonyVer, "5", false, 2, (Object) null) || StringsKt.startsWith$default(harmonyVer, "6", false, 2, (Object) null);
        } catch (Throwable th) {
            return false;
        }
    }

    public final String systemProp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Method m = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            Object objInvoke = m.invoke(null, key);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable th) {
            return "";
        }
    }

    public final boolean isXiaomi() {
        return StringsKt.equals(Build.MANUFACTURER, "Xiaomi", true) || StringsKt.equals(Build.MANUFACTURER, "Redmi", true);
    }

    public final boolean isHuawei() {
        return StringsKt.equals(Build.MANUFACTURER, "HUAWEI", true) || StringsKt.equals(Build.MANUFACTURER, "HONOR", true);
    }

    public final String oemLabel() {
        String str = Build.MANUFACTURER;
        if (StringsKt.isBlank(str)) {
            str = "Android";
        }
        String mfr = str;
        Intrinsics.checkNotNull(mfr);
        if (!(mfr.length() > 0)) {
            return mfr;
        }
        StringBuilder sb = new StringBuilder();
        char it = mfr.charAt(0);
        StringBuilder sbAppend = sb.append((Object) CharsKt.titlecase(it));
        String strSubstring = mfr.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return sbAppend.append(strSubstring).toString();
    }
}
