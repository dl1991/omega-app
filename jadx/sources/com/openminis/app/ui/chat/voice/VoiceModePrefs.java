package com.openminis.app.ui.chat.voice;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mibot.core.uistate.UiStates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/openminis/app/ui/chat/voice/VoiceModePrefs;", "", "<init>", "()V", "PREFS", "", "KEY_EXPANDED", "appContext", "Landroid/content/Context;", "<set-?>", "", "isVoiceActive", "()Z", "setVoiceActive", "(Z)V", "isVoiceActive$delegate", "Landroidx/compose/runtime/MutableState;", "expandedState", "getExpandedState", "setExpandedState", "expandedState$delegate", "value", UiStates.EXPANDED, "getExpanded", "setExpanded", "enteredFromText", "getEnteredFromText", "setEnteredFromText", "lastSpokenAssistantKey", "", "getLastSpokenAssistantKey", "()I", "setLastSpokenAssistantKey", "(I)V", "init", "", "context", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModePrefs {
    private static final String KEY_EXPANDED = "voice.panel.expanded";
    private static final String PREFS = "voice_prefs";
    private static Context appContext;
    private static boolean enteredFromText;
    private static int lastSpokenAssistantKey;
    public static final VoiceModePrefs INSTANCE = new VoiceModePrefs();

    /* JADX INFO: renamed from: isVoiceActive$delegate, reason: from kotlin metadata */
    private static final MutableState isVoiceActive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: expandedState$delegate, reason: from kotlin metadata */
    private static final MutableState expandedState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
    public static final int $stable = 8;

    private VoiceModePrefs() {
    }

    public final boolean isVoiceActive() {
        State $this$getValue$iv = isVoiceActive;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setVoiceActive(boolean z) {
        MutableState $this$setValue$iv = isVoiceActive;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    private final boolean getExpandedState() {
        State $this$getValue$iv = expandedState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private final void setExpandedState(boolean z) {
        MutableState $this$setValue$iv = expandedState;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getExpanded() {
        return getExpandedState();
    }

    public final void setExpanded(boolean value) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        setExpandedState(value);
        Context context = appContext;
        if (context == null || (sharedPreferences = context.getSharedPreferences(PREFS, 0)) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean(KEY_EXPANDED, value)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public final boolean getEnteredFromText() {
        return enteredFromText;
    }

    public final void setEnteredFromText(boolean z) {
        enteredFromText = z;
    }

    public final int getLastSpokenAssistantKey() {
        return lastSpokenAssistantKey;
    }

    public final void setLastSpokenAssistantKey(int i) {
        lastSpokenAssistantKey = i;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (appContext != null) {
            return;
        }
        Context ctx = context.getApplicationContext();
        appContext = ctx;
        setExpandedState(ctx.getSharedPreferences(PREFS, 0).getBoolean(KEY_EXPANDED, true));
    }
}
