package com.openminis.app.ui.chat;

import android.content.Context;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposerInputModePrefs.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/ComposerInputModePrefs;", "", "<init>", "()V", "PREFS", "", "KEY_MODE", "save", "", "context", "Landroid/content/Context;", VoiceCorrectionDb.SOURCE_VOICE, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposerInputModePrefs {
    public static final int $stable = 0;
    public static final ComposerInputModePrefs INSTANCE = new ComposerInputModePrefs();
    private static final String KEY_MODE = "composer_input_mode_pref";
    private static final String PREFS = "composer_input_prefs";

    private ComposerInputModePrefs() {
    }

    public final void save(Context context, boolean voice) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY_MODE, voice ? VoiceCorrectionDb.SOURCE_VOICE : "text").apply();
    }
}
