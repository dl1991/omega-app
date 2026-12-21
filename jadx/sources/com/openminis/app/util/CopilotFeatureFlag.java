package com.openminis.app.util;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CopilotFeatureFlag.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/util/CopilotFeatureFlag;", "", "<init>", "()V", "PREFS", "", "KEY", "getKEY$annotations", "KEY_CONSENT", "hasAcceptedConsent", "", "context", "Landroid/content/Context;", "recordConsent", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CopilotFeatureFlag {
    public static final int $stable = 0;
    public static final CopilotFeatureFlag INSTANCE = new CopilotFeatureFlag();
    private static final String KEY = "copilotProviderEnabled";
    private static final String KEY_CONSENT = "copilotSignInConsentAccepted";
    private static final String PREFS = "feature_flags";

    private static /* synthetic */ void getKEY$annotations() {
    }

    private CopilotFeatureFlag() {
    }

    public final boolean hasAcceptedConsent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("feature_flags", 0).getBoolean(KEY_CONSENT, false);
    }

    public final void recordConsent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences("feature_flags", 0).edit().putBoolean(KEY_CONSENT, true).apply();
    }
}
