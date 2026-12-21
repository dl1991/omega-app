package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaPolish107.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/omegabot/ui/OmegaUxHints;", "", "<init>", "()V", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "shouldShow", "", "key", "", "markShown", "", "SWIPE_ROW", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaUxHints {
    public static final int $stable = 0;
    public static final OmegaUxHints INSTANCE = new OmegaUxHints();
    public static final String SWIPE_ROW = "swipe_row_hint";

    private OmegaUxHints() {
    }

    private final SharedPreferences p(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("omega_ux_hints", 0);
    }

    public final boolean shouldShow(Context ctx, String key) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(key, "key");
        return !p(ctx).getBoolean(key, false);
    }

    public final void markShown(Context ctx, String key) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(key, "key");
        p(ctx).edit().putBoolean(key, true).apply();
    }
}
