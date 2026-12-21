package com.openminis.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryGlobalPrefs.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/data/MemoryGlobalPrefs;", "", "<init>", "()V", "PREFS", "", "KEY_GLOBAL_ENABLED", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "isGlobalEnabled", "", "setGlobalEnabled", "", "enabled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryGlobalPrefs {
    public static final int $stable = 0;
    public static final MemoryGlobalPrefs INSTANCE = new MemoryGlobalPrefs();
    private static final String KEY_GLOBAL_ENABLED = "memory.global.enabled";
    private static final String PREFS = "minis_memory_prefs";

    private MemoryGlobalPrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final boolean isGlobalEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_GLOBAL_ENABLED, true);
    }

    public final void setGlobalEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_GLOBAL_ENABLED, enabled).apply();
    }
}
