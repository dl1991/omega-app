package com.openminis.app.data.repository;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: AppIconRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/repository/AppIconRepository;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY_SELECTED_ID", "PACKAGE_NAME", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "current", "Lcom/openminis/app/data/repository/AppIconRepository$Variant;", "apply", "", "target", "Variant", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppIconRepository {
    public static final int $stable = 0;
    public static final AppIconRepository INSTANCE = new AppIconRepository();
    private static final String KEY_SELECTED_ID = "selected_icon_id";
    private static final String PACKAGE_NAME = "com.openminis.app";
    private static final String PREFS = "app_icon_prefs";
    private static final String TAG = "AppIconRepository";

    private AppIconRepository() {
    }

    /* JADX INFO: compiled from: AppIconRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/data/repository/AppIconRepository$Variant;", "", "id", "", "aliasClass", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAliasClass", "Auto", "ClassicLight", "ClassicDark", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Variant {
        Auto(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "com.openminis.app.MainActivityIconAuto"),
        ClassicLight("classic_light", "com.openminis.app.MainActivityIconLight"),
        ClassicDark("classic_dark", "com.openminis.app.MainActivityIconDark");

        private final String aliasClass;
        private final String id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Variant(String id, String aliasClass) {
            this.id = id;
            this.aliasClass = aliasClass;
        }

        public final String getAliasClass() {
            return this.aliasClass;
        }

        public final String getId() {
            return this.id;
        }

        /* JADX INFO: compiled from: AppIconRepository.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/repository/AppIconRepository$Variant$Companion;", "", "<init>", "()V", "fromId", "Lcom/openminis/app/data/repository/AppIconRepository$Variant;", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Variant fromId(String id) {
                Object element$iv;
                Variant it;
                Iterable $this$firstOrNull$iv = Variant.getEntries();
                Iterator<Variant> it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    it = (Variant) element$iv;
                } while (!Intrinsics.areEqual(it.getId(), id));
                Variant variant = (Variant) element$iv;
                return variant == null ? Variant.Auto : variant;
            }
        }

        public static EnumEntries<Variant> getEntries() {
            return $ENTRIES;
        }
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final Variant current(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Variant.INSTANCE.fromId(prefs(context).getString(KEY_SELECTED_ID, Variant.Auto.getId()));
    }

    public final boolean apply(Context context, Variant target) {
        int desiredState;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(target, "target");
        Context ctx = context.getApplicationContext();
        Intrinsics.checkNotNull(ctx);
        Variant current = current(ctx);
        if (current == target) {
            return false;
        }
        PackageManager pm = ctx.getPackageManager();
        try {
            for (Variant variant : Variant.getEntries()) {
                ComponentName component = new ComponentName(ctx, variant.getAliasClass());
                if (variant == target) {
                    desiredState = 1;
                } else {
                    desiredState = 2;
                }
                pm.setComponentEnabledSetting(component, desiredState, 1);
            }
            prefs(ctx).edit().putString(KEY_SELECTED_ID, target.getId()).apply();
            Log.i(TAG, "icon switched " + current.getId() + " → " + target.getId());
            return true;
        } catch (Throwable t) {
            Log.w(TAG, "icon switch failed: " + t.getMessage(), t);
            return false;
        }
    }
}
