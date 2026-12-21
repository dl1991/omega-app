package com.openminis.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoCompactPrefs.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\nJ\u0016\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/AutoCompactPrefs;", "", "<init>", "()V", "PREFS", "", "KEY_ENABLED", "appContext", "Landroid/content/Context;", "cachedEnabled", "", "prefs", "Landroid/content/SharedPreferences;", "context", "prime", "", "isEnabled", "setEnabled", "enabled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoCompactPrefs {
    private static final String KEY_ENABLED = "autoCompactOnThreshold";
    private static final String PREFS = "minis_auto_compact_prefs";
    private static volatile Context appContext;
    private static volatile boolean cachedEnabled;
    public static final AutoCompactPrefs INSTANCE = new AutoCompactPrefs();
    public static final int $stable = 8;

    private AutoCompactPrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void prime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        cachedEnabled = prefs(context).getBoolean(KEY_ENABLED, false);
    }

    public final boolean isEnabled() {
        return cachedEnabled;
    }

    public final void setEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        cachedEnabled = enabled;
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply();
    }

    public final void setEnabled(boolean enabled) {
        cachedEnabled = enabled;
        Context it = appContext;
        if (it != null) {
            INSTANCE.prefs(it).edit().putBoolean(KEY_ENABLED, enabled).apply();
        }
    }
}
