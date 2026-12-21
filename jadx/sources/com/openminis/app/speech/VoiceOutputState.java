package com.openminis.app.speech;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceOutputState.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001dJ\u001a\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u0005J\u000e\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020<J\u000e\u0010B\u001a\u00020\u00162\u0006\u0010A\u001a\u00020<J\u000e\u0010C\u001a\u00020\u00162\u0006\u0010A\u001a\u00020<J\u0006\u0010G\u001a\u000207J\u0006\u0010H\u001a\u000207J\u000e\u0010I\u001a\u0002072\u0006\u0010J\u001a\u00020KJ\u0016\u0010L\u001a\u0002072\u0006\u0010M\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020\u001dJ\u000e\u0010O\u001a\u0002072\u0006\u0010P\u001a\u00020\u0016J\u0006\u0010Q\u001a\u000207J\u000e\u0010R\u001a\u0002072\u0006\u0010P\u001a\u00020\u0016J\u000e\u0010S\u001a\u0002072\u0006\u0010P\u001a\u00020\u001dJ\u0018\u0010T\u001a\u0002072\u0006\u0010P\u001a\u00020\u001d2\b\b\u0002\u0010U\u001a\u00020\u0016J\u0006\u0010V\u001a\u000207J\u0006\u0010W\u001a\u000207J\u0010\u0010X\u001a\u00020\u00052\b\b\u0002\u0010Y\u001a\u00020\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u000e\u0010#\u001a\u00020\u001dX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001dX\u0086T¢\u0006\u0002\n\u0000R\"\u0010'\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010(0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010)\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010(0\u0018¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0016\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0019R\u0016\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0018¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0019R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010=\u001a\u0004\u0018\u00010<8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0011\u0010D\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006Z"}, d2 = {"Lcom/openminis/app/speech/VoiceOutputState;", "", "<init>", "()V", "PREFS", "", "KEY_ENABLED", "KEY_MUTED", "KEY_SPEED", "KEY_VOLUME", "KEY_SYSTEM_VOICE", "KEY_SYSTEM_VOICE_LABEL", "KEY_DRAG_X_DP", "KEY_DRAG_Y_DP", "SPEED_STEPS", "", "getSPEED_STEPS", "()[F", "prefs", "Landroid/content/SharedPreferences;", "_isEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_isMuted", "isMuted", "_speed", "", "speed", "getSpeed", "_volume", "volume", "getVolume", "DEFAULT_VOLUME", "MAX_VOLUME", "clampVolume", "v", "_dragOffsetDp", "Lkotlin/Pair;", "dragOffsetDp", "getDragOffsetDp", "isSpeaking", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "isSynthesizing", "activeModelLabel", "getActiveModelLabel", "_systemVoiceName", "systemVoiceName", "getSystemVoiceName", "_systemVoiceLabel", "systemVoiceLabel", "getSystemVoiceLabel", "setSystemVoice", "", HintConstants.AUTOFILL_HINT_NAME, "label", "players", "Lkotlin/collections/ArrayDeque;", "Lcom/openminis/app/speech/ReadAloudPlayer;", "activePlayer", "getActivePlayer", "()Lcom/openminis/app/speech/ReadAloudPlayer;", "registerPlayer", "player", "unregisterPlayer", "isActivePlayer", "canPlay", "getCanPlay", "()Z", "suspendAllForCapture", "resumeAllAfterCapture", "init", "context", "Landroid/content/Context;", "setCapsuleDragOffsetDp", "xDp", "yDp", "setEnabled", "value", "activateForExplicitReadAloud", "setMuted", "setSpeed", "setVolume", "persist", "persistVolume", "nextSpeed", "speedLabel", "s", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceOutputState {
    public static final int $stable;
    public static final float DEFAULT_VOLUME = 1.0f;
    private static final String KEY_DRAG_X_DP = "readReplies.capsuleDragXDp";
    private static final String KEY_DRAG_Y_DP = "readReplies.capsuleDragYDp";
    private static final String KEY_ENABLED = "readReplies";
    private static final String KEY_MUTED = "readReplies.muted";
    private static final String KEY_SPEED = "readReplies.speed";
    private static final String KEY_SYSTEM_VOICE = "readReplies.systemVoice";
    private static final String KEY_SYSTEM_VOICE_LABEL = "readReplies.systemVoiceLabel";
    private static final String KEY_VOLUME = "readReplies.volume";
    public static final float MAX_VOLUME = 2.0f;
    private static final String PREFS = "voice_prefs";
    private static final MutableStateFlow<Pair<Float, Float>> _dragOffsetDp;
    private static final MutableStateFlow<Float> _speed;
    private static final MutableStateFlow<String> _systemVoiceLabel;
    private static final MutableStateFlow<String> _systemVoiceName;
    private static final MutableStateFlow<Float> _volume;
    private static final MutableStateFlow<String> activeModelLabel;
    private static final StateFlow<Pair<Float, Float>> dragOffsetDp;
    private static final MutableStateFlow<Boolean> isSpeaking;
    private static final MutableStateFlow<Boolean> isSynthesizing;
    private static final ArrayDeque<ReadAloudPlayer> players;
    private static volatile SharedPreferences prefs;
    private static final StateFlow<Float> speed;
    private static final StateFlow<String> systemVoiceLabel;
    private static final StateFlow<String> systemVoiceName;
    private static final StateFlow<Float> volume;
    public static final VoiceOutputState INSTANCE = new VoiceOutputState();
    private static final float[] SPEED_STEPS = {1.0f, 1.25f, 1.5f, 2.0f};
    private static final MutableStateFlow<Boolean> _isEnabled = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isEnabled = FlowKt.asStateFlow(_isEnabled);
    private static final MutableStateFlow<Boolean> _isMuted = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isMuted = FlowKt.asStateFlow(_isMuted);

    private VoiceOutputState() {
    }

    static {
        Float fValueOf = Float.valueOf(1.0f);
        _speed = StateFlowKt.MutableStateFlow(fValueOf);
        speed = FlowKt.asStateFlow(_speed);
        _volume = StateFlowKt.MutableStateFlow(fValueOf);
        volume = FlowKt.asStateFlow(_volume);
        _dragOffsetDp = StateFlowKt.MutableStateFlow(null);
        dragOffsetDp = FlowKt.asStateFlow(_dragOffsetDp);
        isSpeaking = StateFlowKt.MutableStateFlow(false);
        isSynthesizing = StateFlowKt.MutableStateFlow(false);
        activeModelLabel = StateFlowKt.MutableStateFlow(null);
        _systemVoiceName = StateFlowKt.MutableStateFlow(null);
        systemVoiceName = FlowKt.asStateFlow(_systemVoiceName);
        _systemVoiceLabel = StateFlowKt.MutableStateFlow(null);
        systemVoiceLabel = FlowKt.asStateFlow(_systemVoiceLabel);
        players = new ArrayDeque<>();
        $stable = 8;
    }

    public final float[] getSPEED_STEPS() {
        return SPEED_STEPS;
    }

    public final StateFlow<Boolean> isEnabled() {
        return isEnabled;
    }

    public final StateFlow<Boolean> isMuted() {
        return isMuted;
    }

    public final StateFlow<Float> getSpeed() {
        return speed;
    }

    public final StateFlow<Float> getVolume() {
        return volume;
    }

    public final float clampVolume(float v) {
        if (Float.isNaN(v)) {
            return 1.0f;
        }
        return RangesKt.coerceIn(v, 0.0f, 2.0f);
    }

    public final StateFlow<Pair<Float, Float>> getDragOffsetDp() {
        return dragOffsetDp;
    }

    public final MutableStateFlow<Boolean> isSpeaking() {
        return isSpeaking;
    }

    public final MutableStateFlow<Boolean> isSynthesizing() {
        return isSynthesizing;
    }

    public final MutableStateFlow<String> getActiveModelLabel() {
        return activeModelLabel;
    }

    public final StateFlow<String> getSystemVoiceName() {
        return systemVoiceName;
    }

    public final StateFlow<String> getSystemVoiceLabel() {
        return systemVoiceLabel;
    }

    public final void setSystemVoice(String name, String label) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        _systemVoiceName.setValue(name);
        _systemVoiceLabel.setValue(label);
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(KEY_SYSTEM_VOICE, name)) == null || (editorPutString2 = editorPutString.putString(KEY_SYSTEM_VOICE_LABEL, label)) == null) {
            return;
        }
        editorPutString2.apply();
    }

    public final ReadAloudPlayer getActivePlayer() {
        ReadAloudPlayer readAloudPlayerLastOrNull;
        synchronized (players) {
            readAloudPlayerLastOrNull = players.lastOrNull();
        }
        return readAloudPlayerLastOrNull;
    }

    public final void registerPlayer(ReadAloudPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        synchronized (players) {
            players.remove(player);
            players.addLast(player);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean unregisterPlayer(ReadAloudPlayer player) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(player, "player");
        synchronized (players) {
            zRemove = players.remove(player);
        }
        return zRemove;
    }

    public final boolean isActivePlayer(ReadAloudPlayer player) {
        boolean z;
        Intrinsics.checkNotNullParameter(player, "player");
        synchronized (players) {
            z = players.lastOrNull() == player;
        }
        return z;
    }

    public final boolean getCanPlay() {
        return _isEnabled.getValue().booleanValue() && !_isMuted.getValue().booleanValue();
    }

    public final void suspendAllForCapture() {
        Iterable live;
        synchronized (players) {
            live = CollectionsKt.toList(players);
        }
        Iterable $this$forEach$iv = live;
        for (Object element$iv : $this$forEach$iv) {
            ReadAloudPlayer it = (ReadAloudPlayer) element$iv;
            VoiceOutputState voiceOutputState = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                it.suspendForCapture();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void resumeAllAfterCapture() {
        Iterable live;
        synchronized (players) {
            live = CollectionsKt.toList(players);
        }
        Iterable $this$forEach$iv = live;
        for (Object element$iv : $this$forEach$iv) {
            ReadAloudPlayer it = (ReadAloudPlayer) element$iv;
            VoiceOutputState voiceOutputState = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                it.resumeAfterCapture();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefs != null) {
            return;
        }
        SharedPreferences p = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        prefs = p;
        _isEnabled.setValue(Boolean.valueOf(p.getBoolean(KEY_ENABLED, false)));
        _isMuted.setValue(Boolean.valueOf(p.getBoolean(KEY_MUTED, false)));
        _speed.setValue(Float.valueOf(p.getFloat(KEY_SPEED, 1.0f)));
        _volume.setValue(Float.valueOf(clampVolume(p.getFloat(KEY_VOLUME, 1.0f))));
        Pair<Float, Float> pair = null;
        _systemVoiceName.setValue(p.getString(KEY_SYSTEM_VOICE, null));
        _systemVoiceLabel.setValue(p.getString(KEY_SYSTEM_VOICE_LABEL, null));
        MutableStateFlow<Pair<Float, Float>> mutableStateFlow = _dragOffsetDp;
        if (p.contains(KEY_DRAG_X_DP) && p.contains(KEY_DRAG_Y_DP)) {
            pair = TuplesKt.to(Float.valueOf(p.getFloat(KEY_DRAG_X_DP, 0.0f)), Float.valueOf(p.getFloat(KEY_DRAG_Y_DP, 0.0f)));
        }
        mutableStateFlow.setValue(pair);
    }

    public final void setCapsuleDragOffsetDp(float xDp, float yDp) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences.Editor editorPutFloat2;
        _dragOffsetDp.setValue(TuplesKt.to(Float.valueOf(xDp), Float.valueOf(yDp)));
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutFloat = editorEdit.putFloat(KEY_DRAG_X_DP, xDp)) == null || (editorPutFloat2 = editorPutFloat.putFloat(KEY_DRAG_Y_DP, yDp)) == null) {
            return;
        }
        editorPutFloat2.apply();
    }

    public final void setEnabled(boolean value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        if (_isEnabled.getValue().booleanValue() == value) {
            return;
        }
        _isEnabled.setValue(Boolean.valueOf(value));
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(KEY_ENABLED, value)) != null) {
            editorPutBoolean.apply();
        }
        if (!value) {
            ReadAloudPlayer activePlayer = getActivePlayer();
            if (activePlayer != null) {
                activePlayer.stop();
            }
            setMuted(false);
        }
    }

    public final void activateForExplicitReadAloud() {
        if (!_isEnabled.getValue().booleanValue()) {
            setEnabled(true);
        }
        if (_isMuted.getValue().booleanValue()) {
            setMuted(false);
        }
    }

    public final void setMuted(boolean value) {
        ReadAloudPlayer activePlayer;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        if (_isMuted.getValue().booleanValue() == value) {
            return;
        }
        _isMuted.setValue(Boolean.valueOf(value));
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(KEY_MUTED, value)) != null) {
            editorPutBoolean.apply();
        }
        if (!value || (activePlayer = getActivePlayer()) == null) {
            return;
        }
        activePlayer.stop();
    }

    public final void setSpeed(float value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        if (_speed.getValue().floatValue() == value) {
            return;
        }
        _speed.setValue(Float.valueOf(value));
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutFloat = editorEdit.putFloat(KEY_SPEED, value)) == null) {
            return;
        }
        editorPutFloat.apply();
    }

    public static /* synthetic */ void setVolume$default(VoiceOutputState voiceOutputState, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        voiceOutputState.setVolume(f, z);
    }

    public final void setVolume(float value, boolean persist) {
        _volume.setValue(Float.valueOf(clampVolume(value)));
        if (persist) {
            persistVolume();
        }
    }

    public final void persistVolume() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutFloat = editorEdit.putFloat(KEY_VOLUME, _volume.getValue().floatValue())) == null) {
            return;
        }
        editorPutFloat.apply();
    }

    public final void nextSpeed() {
        float[] $this$indexOfFirst$iv = SPEED_STEPS;
        int index$iv = 0;
        int length = $this$indexOfFirst$iv.length;
        while (true) {
            if (index$iv < length) {
                float it = $this$indexOfFirst$iv[index$iv];
                if (Math.abs(it - _speed.getValue().floatValue()) < 0.001f) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int idx = index$iv;
        setSpeed(SPEED_STEPS[(idx >= 0 ? idx + 1 : 0) % SPEED_STEPS.length]);
    }

    public static /* synthetic */ String speedLabel$default(VoiceOutputState voiceOutputState, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = _speed.getValue().floatValue();
        }
        return voiceOutputState.speedLabel(f);
    }

    public final String speedLabel(float s) {
        StringBuilder sbAppend;
        if (s == ((float) ((int) s))) {
            sbAppend = new StringBuilder().append((int) s);
        } else {
            sbAppend = new StringBuilder().append(s);
        }
        return sbAppend.append("×").toString();
    }
}
