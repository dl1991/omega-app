package com.openminis.app.power;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.tool.LinkPolicy;
import com.openminis.app.logging.AppLogger;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PowerOptimizationManager.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/power/PowerOptimizationManager;", "", "<init>", "()V", "TAG", "", "isIgnoringBatteryOptimizations", "", "context", "Landroid/content/Context;", "requestBatteryOptimizationExemption", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "needsOemAutostartGuidance", "openOemAutostartSettings", "openAppDetailsSettings", "tryStartActivity", "intent", "Landroid/content/Intent;", "Vendor", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PowerOptimizationManager {
    public static final int $stable = 0;
    public static final PowerOptimizationManager INSTANCE = new PowerOptimizationManager();
    private static final String TAG = "PowerOpt";

    /* JADX INFO: compiled from: PowerOptimizationManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Vendor.values().length];
            try {
                iArr[Vendor.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Vendor.HUAWEI.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Vendor.OPPO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Vendor.VIVO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Vendor.SAMSUNG.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Vendor.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PowerOptimizationManager() {
    }

    public final boolean isIgnoringBatteryOptimizations(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        PowerManager pm = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (pm == null) {
            return false;
        }
        return pm.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public final boolean requestBatteryOptimizationExemption(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent direct = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS").setData(Uri.parse("package:" + activity.getPackageName()));
        Intrinsics.checkNotNullExpressionValue(direct, "setData(...)");
        if (tryStartActivity(activity, direct)) {
            AppLogger.INSTANCE.info(TAG, "battery-opt direct dialog launched");
            return true;
        }
        Intent list = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        if (tryStartActivity(activity, list)) {
            AppLogger.INSTANCE.info(TAG, "battery-opt list page launched (fallback)");
            return true;
        }
        AppLogger.INSTANCE.warning(TAG, "no battery-opt settings page available on this device");
        return false;
    }

    /* JADX INFO: compiled from: PowerOptimizationManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/power/PowerOptimizationManager$Vendor;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "XIAOMI", "HUAWEI", "OPPO", "VIVO", "SAMSUNG", "OTHER", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Vendor {
        XIAOMI("Xiaomi / Redmi"),
        HUAWEI("Huawei / Honor"),
        OPPO("OPPO / OnePlus / Realme"),
        VIVO("Vivo / iQOO"),
        SAMSUNG("Samsung"),
        OTHER("Other");

        private final String displayName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Vendor(String displayName) {
            this.displayName = displayName;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: compiled from: PowerOptimizationManager.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/power/PowerOptimizationManager$Vendor$Companion;", "", "<init>", "()V", "current", "Lcom/openminis/app/power/PowerOptimizationManager$Vendor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Vendor current() {
                String MANUFACTURER = Build.MANUFACTURER;
                Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                String m = MANUFACTURER.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(m, "toLowerCase(...)");
                String BRAND = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                String b = BRAND.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(b, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) m, (CharSequence) "xiaomi", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "redmi", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) b, (CharSequence) "xiaomi", false, 2, (Object) null)) {
                    return Vendor.XIAOMI;
                }
                if (StringsKt.contains$default((CharSequence) m, (CharSequence) "huawei", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "honor", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) b, (CharSequence) "huawei", false, 2, (Object) null)) {
                    return Vendor.HUAWEI;
                }
                if (StringsKt.contains$default((CharSequence) m, (CharSequence) "oppo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "oneplus", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "realme", false, 2, (Object) null)) {
                    return Vendor.OPPO;
                }
                if (StringsKt.contains$default((CharSequence) m, (CharSequence) "vivo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) m, (CharSequence) "iqoo", false, 2, (Object) null)) {
                    return Vendor.VIVO;
                }
                return StringsKt.contains$default((CharSequence) m, (CharSequence) "samsung", false, 2, (Object) null) ? Vendor.SAMSUNG : Vendor.OTHER;
            }
        }

        public static EnumEntries<Vendor> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean needsOemAutostartGuidance() {
        return Vendor.INSTANCE.current() != Vendor.OTHER;
    }

    public final boolean openOemAutostartSettings(Activity activity) {
        List<ComponentName> candidates;
        Intrinsics.checkNotNullParameter(activity, "activity");
        switch (WhenMappings.$EnumSwitchMapping$0[Vendor.INSTANCE.current().ordinal()]) {
            case 1:
                candidates = CollectionsKt.listOf((Object[]) new ComponentName[]{new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"), new ComponentName("com.miui.securitycenter", "com.miui.powercenter.PowerSettings")});
                break;
            case 2:
                candidates = CollectionsKt.listOf((Object[]) new ComponentName[]{new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"), new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.process.ProtectActivity")});
                break;
            case 3:
                candidates = CollectionsKt.listOf((Object[]) new ComponentName[]{new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"), new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity"), new ComponentName("com.oppo.safe", "com.oppo.safe.permission.startup.StartupAppListActivity")});
                break;
            case 4:
                candidates = CollectionsKt.listOf((Object[]) new ComponentName[]{new ComponentName("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity"), new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity")});
                break;
            case 5:
                candidates = CollectionsKt.listOf((Object[]) new ComponentName[]{new ComponentName("com.samsung.android.lool", "com.samsung.android.sm.battery.ui.BatteryActivity"), new ComponentName("com.samsung.android.lool", "com.samsung.android.sm.ui.battery.BatteryActivity")});
                break;
            case 6:
                candidates = CollectionsKt.emptyList();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        for (ComponentName component : candidates) {
            Intent intent = new Intent();
            intent.setComponent(component);
            intent.addFlags(268435456);
            if (tryStartActivity(activity, intent)) {
                AppLogger.INSTANCE.info(TAG, "OEM autostart settings launched: " + component.flattenToShortString());
                return true;
            }
        }
        AppLogger.INSTANCE.warning(TAG, "no OEM autostart Activity matched on " + Build.MANUFACTURER);
        return false;
    }

    public final boolean openAppDetailsSettings(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(LinkPolicy.APP_DETAILS).setData(Uri.parse("package:" + activity.getPackageName())).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        return tryStartActivity(activity, intent);
    }

    private final boolean tryStartActivity(Activity activity, Intent intent) {
        try {
            activity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        } catch (SecurityException e2) {
            AppLogger.INSTANCE.warning(TAG, "startActivity SecurityException: " + e2.getMessage());
            return false;
        }
    }
}
