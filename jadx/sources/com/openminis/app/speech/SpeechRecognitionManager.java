package com.openminis.app.speech;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002ghB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0002J\u0010\u00109\u001a\u0002042\u0006\u0010:\u001a\u000204H\u0002J\u0015\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u000204H\u0000¢\u0006\u0002\b=J\b\u0010>\u001a\u00020\u0018H\u0002J\u000e\u0010?\u001a\u00020\u00182\u0006\u0010@\u001a\u00020\nJ\b\u0010A\u001a\u00020\u0018H\u0002J\u0010\u0010B\u001a\u00020\u00182\u0006\u0010C\u001a\u00020*H\u0002J\u0006\u0010D\u001a\u00020\u0018J\b\u0010E\u001a\u00020\u0005H\u0002J\u000e\u0010F\u001a\u00020\u00182\u0006\u0010G\u001a\u00020\u0005J\u0006\u0010H\u001a\u00020\u0018J\u000e\u0010I\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001eJ\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000f00J\f\u0010O\u001a\b\u0012\u0004\u0012\u00020*0\u0014J\u0018\u0010P\u001a\u0004\u0018\u00010\u00052\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0005J\u0006\u0010S\u001a\u00020\u0018J\n\u0010T\u001a\u0004\u0018\u00010\u000fH\u0002Jr\u0010U\u001a\u00020\u001826\u0010V\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b(Z\u0012\u0013\u0012\u00110*¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b([\u0012\u0004\u0012\u00020\u00180W2\u001a\u0010\\\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00180W2\u0016\b\u0002\u0010]\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u0018\u0018\u00010^Jv\u0010`\u001a\u00020*2\u0006\u0010a\u001a\u00020_26\u0010V\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b(Z\u0012\u0013\u0012\u00110*¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b([\u0012\u0004\u0012\u00020\u00180W2\u001a\u0010\\\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00180W2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u00180^Jz\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020\u000526\u0010V\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b(Z\u0012\u0013\u0012\u00110*¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b([\u0012\u0004\u0012\u00020\u00180W2\u001a\u0010\\\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00180W2\u0014\u0010]\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u0018\u0018\u00010^H\u0002J\u0006\u0010e\u001a\u00020\u0018J\u0006\u0010f\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0016\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0016R\u0011\u0010,\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e000\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e000\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0016R\u001a\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000204000\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000204000\u0014¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0016R\u000e\u00107\u001a\u000208X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020*0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/openminis/app/speech/SpeechRecognitionManager;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY_ENGINE_ID", "KEY_LOCALE", "appContext", "Landroid/content/Context;", "prefs", "Landroid/content/SharedPreferences;", "engines", "", "Lcom/openminis/app/speech/SpeechRecognitionEngine;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/speech/RecognitionState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "setState", "", HelperHandoff.KEY_NEXT, "_recognizedText", "recognizedText", "getRecognizedText", "_locale", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", SpeechRecognitionManager.KEY_LOCALE, "getLocale", "_selectedEngineId", "selectedEngineId", "getSelectedEngineId", "_lastError", "Lcom/openminis/app/speech/RecognitionError;", "lastError", "getLastError", "_isAvailable", "", "isAvailable", "hasMicrophoneHardware", "getHasMicrophoneHardware", "()Z", "_supportedLocales", "", "supportedLocales", "getSupportedLocales", "_audioLevels", "", "audioLevels", "getAudioLevels", "WAVEFORM_SIZE", "", "normalizeRms", "db", "pushLevel", "rawDb", "pushLevel$app_githubDebug", "resetLevels", "init", "context", "observeAppLifecycle", "setBackgrounded", "backgrounded", "refreshSupportedLocales", "pickDefaultEngineId", "selectEngine", "id", "clearDegradationAndRefresh", "selectLocale", "activeCallbacks", "Lcom/openminis/app/speech/SpeechRecognitionManager$Callbacks;", "retryEngine", "availableEngines", "noAsrStall", "asrStalled", "skipStalledTranscription", "systemName", "genericName", "refreshAvailability", "currentEngine", "startRecording", "onPartialOrFinal", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "text", "isFinal", "onError", "onFailedAudio", "Lkotlin/Function1;", "Lcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;", "retryTranscription", "failed", "makeListener", "Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", SpeechRecognitionManager.KEY_ENGINE_ID, "stopRecording", "cancelRecording", "Callbacks", "FailedAudio", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechRecognitionManager {
    public static final int $stable;
    private static final String KEY_ENGINE_ID = "engineId";
    private static final String KEY_LOCALE = "locale";
    private static final String PREFS = "speech_recognition";
    private static final String TAG = "SpeechManager";
    public static final int WAVEFORM_SIZE = 40;
    private static final MutableStateFlow<List<Float>> _audioLevels;
    private static Callbacks activeCallbacks;
    private static Context appContext;
    private static final StateFlow<List<Float>> audioLevels;
    private static final StateFlow<Boolean> noAsrStall;
    private static SharedPreferences prefs;
    private static volatile SpeechRecognitionEngine retryEngine;
    public static final SpeechRecognitionManager INSTANCE = new SpeechRecognitionManager();
    private static final List<SpeechRecognitionEngine> engines = new ArrayList();
    private static final MutableStateFlow<RecognitionState> _state = StateFlowKt.MutableStateFlow(RecognitionState.IDLE);
    private static final StateFlow<RecognitionState> state = FlowKt.asStateFlow(_state);
    private static final MutableStateFlow<String> _recognizedText = StateFlowKt.MutableStateFlow("");
    private static final StateFlow<String> recognizedText = FlowKt.asStateFlow(_recognizedText);
    private static final MutableStateFlow<Locale> _locale = StateFlowKt.MutableStateFlow(Locale.getDefault());
    private static final StateFlow<Locale> locale = FlowKt.asStateFlow(_locale);
    private static final MutableStateFlow<String> _selectedEngineId = StateFlowKt.MutableStateFlow("system");
    private static final StateFlow<String> selectedEngineId = FlowKt.asStateFlow(_selectedEngineId);
    private static final MutableStateFlow<RecognitionError> _lastError = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<RecognitionError> lastError = FlowKt.asStateFlow(_lastError);
    private static final MutableStateFlow<Boolean> _isAvailable = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isAvailable = FlowKt.asStateFlow(_isAvailable);
    private static final MutableStateFlow<List<Locale>> _supportedLocales = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<Locale>> supportedLocales = FlowKt.asStateFlow(_supportedLocales);

    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SpeechRecognitionManager() {
    }

    static {
        ArrayList arrayList = new ArrayList(40);
        for (int i = 0; i < 40; i++) {
            arrayList.add(Float.valueOf(0.0f));
        }
        _audioLevels = StateFlowKt.MutableStateFlow(arrayList);
        audioLevels = FlowKt.asStateFlow(_audioLevels);
        noAsrStall = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(false));
        $stable = 8;
    }

    public final StateFlow<RecognitionState> getState() {
        return state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(RecognitionState next) {
        RecognitionState prev = _state.getValue();
        _state.setValue(next);
        if (next == RecognitionState.IDLE && prev != RecognitionState.IDLE) {
            VoiceOutputState.INSTANCE.resumeAllAfterCapture();
        }
    }

    public final StateFlow<String> getRecognizedText() {
        return recognizedText;
    }

    public final StateFlow<Locale> getLocale() {
        return locale;
    }

    public final StateFlow<String> getSelectedEngineId() {
        return selectedEngineId;
    }

    public final StateFlow<RecognitionError> getLastError() {
        return lastError;
    }

    public final StateFlow<Boolean> isAvailable() {
        return isAvailable;
    }

    public final boolean getHasMicrophoneHardware() {
        Object objM13175constructorimpl;
        if (appContext == null) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SpeechRecognitionManager speechRecognitionManager = this;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.microphone")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = true;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final StateFlow<List<Locale>> getSupportedLocales() {
        return supportedLocales;
    }

    public final StateFlow<List<Float>> getAudioLevels() {
        return audioLevels;
    }

    private final float normalizeRms(float db) {
        float clamped = RangesKt.coerceIn(db, 0.0f, 12.0f);
        return RangesKt.coerceIn(clamped / 12.0f, 0.0f, 1.0f);
    }

    public final void pushLevel$app_githubDebug(float rawDb) {
        float n = normalizeRms(rawDb);
        List<Float> value = _audioLevels.getValue();
        ArrayList updated = new ArrayList(value.size());
        int size = value.size();
        for (int i = 1; i < size; i++) {
            updated.add(value.get(i));
        }
        updated.add(Float.valueOf(n));
        _audioLevels.setValue(updated);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetLevels() {
        MutableStateFlow<List<Float>> mutableStateFlow = _audioLevels;
        ArrayList arrayList = new ArrayList(40);
        for (int i = 0; i < 40; i++) {
            arrayList.add(Float.valueOf(0.0f));
        }
        mutableStateFlow.setValue(arrayList);
    }

    public final void init(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (appContext != null) {
            return;
        }
        appContext = context.getApplicationContext();
        Context context2 = appContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context2 = null;
        }
        prefs = context2.getSharedPreferences(PREFS, 0);
        engines.clear();
        List<SpeechRecognitionEngine> list = engines;
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context3 = null;
        }
        list.add(new SystemSpeechRecognitionEngine(context3));
        List<SpeechRecognitionEngine> list2 = engines;
        Context context4 = appContext;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context4 = null;
        }
        list2.add(new ProviderSpeechRecognitionEngine(context4));
        MutableStateFlow<String> mutableStateFlow = _selectedEngineId;
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString(KEY_ENGINE_ID, null);
        if (string == null) {
            string = pickDefaultEngineId();
        }
        mutableStateFlow.setValue(string);
        SharedPreferences sharedPreferences2 = prefs;
        if (sharedPreferences2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences2 = null;
        }
        String tag = sharedPreferences2.getString(KEY_LOCALE, null);
        if (tag != null) {
            SpeechRecognitionManager speechRecognitionManager = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                _locale.setValue(Locale.forLanguageTag(tag));
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        refreshAvailability();
        refreshSupportedLocales();
        observeAppLifecycle();
    }

    private final void observeAppLifecycle() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.speech.SpeechRecognitionManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SpeechRecognitionManager.observeAppLifecycle$lambda$8();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeAppLifecycle$lambda$8() {
        Object objM13175constructorimpl;
        final SpeechRecognitionManager $this$observeAppLifecycle_u24lambda_u248_u24lambda_u246 = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProcessLifecycleOwner.INSTANCE.get().getLifecycleRegistry().addObserver(new LifecycleEventObserver() { // from class: com.openminis.app.speech.SpeechRecognitionManager$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    SpeechRecognitionManager.observeAppLifecycle$lambda$8$lambda$6$lambda$5(this.f$0, lifecycleOwner, event);
                }
            });
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "lifecycle observer failed: " + it.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeAppLifecycle$lambda$8$lambda$6$lambda$5(SpeechRecognitionManager $this_runCatching, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                $this_runCatching.setBackgrounded(true);
                break;
            case 2:
                $this_runCatching.setBackgrounded(false);
                break;
        }
    }

    private final void setBackgrounded(boolean backgrounded) {
        for (SpeechRecognitionEngine e : engines) {
            if (e instanceof SystemSpeechRecognitionEngine) {
                ((SystemSpeechRecognitionEngine) e).setBackgrounded(backgrounded);
            } else if (e instanceof ProviderSpeechRecognitionEngine) {
                ((ProviderSpeechRecognitionEngine) e).setBackgrounded(backgrounded);
            }
        }
    }

    public final void refreshSupportedLocales() {
        SpeechRecognitionEngine engine = currentEngine();
        if (engine == null) {
            return;
        }
        if (engine instanceof SystemSpeechRecognitionEngine) {
            ((SystemSpeechRecognitionEngine) engine).fetchSupportedLocales(new Function1() { // from class: com.openminis.app.speech.SpeechRecognitionManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeechRecognitionManager.refreshSupportedLocales$lambda$12((List) obj);
                }
            });
        } else {
            _supportedLocales.setValue(engine.getSupportedLocales());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshSupportedLocales$lambda$12(List locales) {
        Object obj;
        Object element$iv;
        Locale it;
        Intrinsics.checkNotNullParameter(locales, "locales");
        _supportedLocales.setValue(locales);
        if (!locales.isEmpty()) {
            List $this$none$iv = locales;
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                for (Object element$iv2 : $this$none$iv) {
                    Locale it2 = (Locale) element$iv2;
                    if (Intrinsics.areEqual(it2.toLanguageTag(), _locale.getValue().toLanguageTag())) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                List $this$firstOrNull$iv = locales;
                Iterator it3 = $this$firstOrNull$iv.iterator();
                do {
                    obj = null;
                    if (!it3.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it3.next();
                    it = (Locale) element$iv;
                } while (!Intrinsics.areEqual(it.getLanguage(), Locale.getDefault().getLanguage()));
                Locale locale2 = (Locale) element$iv;
                if (locale2 == null) {
                    List $this$firstOrNull$iv2 = locales;
                    for (Object element$iv3 : $this$firstOrNull$iv2) {
                        Locale it4 = (Locale) element$iv3;
                        if (Intrinsics.areEqual(it4.getLanguage(), "en")) {
                            obj = element$iv3;
                            break;
                        }
                    }
                    locale2 = (Locale) obj;
                    if (locale2 == null) {
                        locale2 = (Locale) CollectionsKt.first(locales);
                    }
                }
                Locale fallback = locale2;
                _locale.setValue(fallback);
            }
        }
        return Unit.INSTANCE;
    }

    private final String pickDefaultEngineId() {
        Object element$iv;
        String id;
        SpeechRecognitionEngine it;
        Iterable $this$firstOrNull$iv = engines;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (SpeechRecognitionEngine) element$iv;
        } while (!it.isAvailable());
        SpeechRecognitionEngine speechRecognitionEngine = (SpeechRecognitionEngine) element$iv;
        return (speechRecognitionEngine == null || (id = speechRecognitionEngine.getId()) == null) ? "system" : id;
    }

    public final void selectEngine(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(_selectedEngineId.getValue(), id)) {
            return;
        }
        _selectedEngineId.setValue(id);
        SharedPreferences sharedPreferences = prefs;
        Object obj = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(KEY_ENGINE_ID, id).apply();
        Iterable $this$firstOrNull$iv = engines;
        for (Object element$iv : $this$firstOrNull$iv) {
            SpeechRecognitionEngine it = (SpeechRecognitionEngine) element$iv;
            if (Intrinsics.areEqual(it.getId(), id)) {
                obj = element$iv;
                break;
            }
        }
        SpeechRecognitionEngine speechRecognitionEngine = (SpeechRecognitionEngine) obj;
        if (speechRecognitionEngine != null) {
            speechRecognitionEngine.clearDegraded();
        }
        refreshAvailability();
    }

    public final void clearDegradationAndRefresh() {
        Iterable $this$forEach$iv = engines;
        for (Object element$iv : $this$forEach$iv) {
            SpeechRecognitionEngine it = (SpeechRecognitionEngine) element$iv;
            it.clearDegraded();
        }
        refreshAvailability();
    }

    public final void selectLocale(Locale locale2) {
        Callbacks cb;
        Intrinsics.checkNotNullParameter(locale2, "locale");
        if (Intrinsics.areEqual(_locale.getValue().toLanguageTag(), locale2.toLanguageTag())) {
            return;
        }
        _locale.setValue(locale2);
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString(KEY_LOCALE, locale2.toLanguageTag()).apply();
        if ((_state.getValue() == RecognitionState.RECORDING || _state.getValue() == RecognitionState.STARTING) && (cb = activeCallbacks) != null) {
            SpeechRecognitionEngine speechRecognitionEngineCurrentEngine = currentEngine();
            if (speechRecognitionEngineCurrentEngine != null) {
                speechRecognitionEngineCurrentEngine.cancel();
            }
            setState(RecognitionState.IDLE);
            startRecording(cb.getOnPartialOrFinal(), cb.getOnError(), cb.getOnFailedAudio());
        }
    }

    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001BS\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/speech/SpeechRecognitionManager$Callbacks;", "", "onPartialOrFinal", "Lkotlin/Function2;", "", "", "", "onError", "Lcom/openminis/app/speech/RecognitionError;", "onFailedAudio", "Lkotlin/Function1;", "Lcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "getOnPartialOrFinal", "()Lkotlin/jvm/functions/Function2;", "getOnError", "getOnFailedAudio", "()Lkotlin/jvm/functions/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Callbacks {
        private final Function2<RecognitionError, String, Unit> onError;
        private final Function1<FailedAudio, Unit> onFailedAudio;
        private final Function2<String, Boolean, Unit> onPartialOrFinal;

        /* JADX WARN: Multi-variable type inference failed */
        public Callbacks(Function2<? super String, ? super Boolean, Unit> onPartialOrFinal, Function2<? super RecognitionError, ? super String, Unit> onError, Function1<? super FailedAudio, Unit> function1) {
            Intrinsics.checkNotNullParameter(onPartialOrFinal, "onPartialOrFinal");
            Intrinsics.checkNotNullParameter(onError, "onError");
            this.onPartialOrFinal = onPartialOrFinal;
            this.onError = onError;
            this.onFailedAudio = function1;
        }

        public final Function2<String, Boolean, Unit> getOnPartialOrFinal() {
            return this.onPartialOrFinal;
        }

        public final Function2<RecognitionError, String, Unit> getOnError() {
            return this.onError;
        }

        public final Function1<FailedAudio, Unit> getOnFailedAudio() {
            return this.onFailedAudio;
        }
    }

    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;", "", "wav", "", "seconds", "", "error", "Lcom/openminis/app/speech/RecognitionError;", "message", "", SpeechRecognitionManager.KEY_ENGINE_ID, "<init>", "([BDLcom/openminis/app/speech/RecognitionError;Ljava/lang/String;Ljava/lang/String;)V", "getWav", "()[B", "getSeconds", "()D", "getError", "()Lcom/openminis/app/speech/RecognitionError;", "getMessage", "()Ljava/lang/String;", "getEngineId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FailedAudio {
        public static final int $stable = 8;
        private final String engineId;
        private final RecognitionError error;
        private final String message;
        private final double seconds;
        private final byte[] wav;

        public FailedAudio(byte[] wav, double seconds, RecognitionError error, String message, String engineId) {
            Intrinsics.checkNotNullParameter(wav, "wav");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(engineId, "engineId");
            this.wav = wav;
            this.seconds = seconds;
            this.error = error;
            this.message = message;
            this.engineId = engineId;
        }

        public final byte[] getWav() {
            return this.wav;
        }

        public final double getSeconds() {
            return this.seconds;
        }

        public final RecognitionError getError() {
            return this.error;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getEngineId() {
            return this.engineId;
        }
    }

    public final List<SpeechRecognitionEngine> availableEngines() {
        return CollectionsKt.toList(engines);
    }

    public final StateFlow<Boolean> asrStalled() {
        SkippableAsrAttempts asrAttempts;
        StateFlow<Boolean> stalled;
        Iterable $this$filterIsInstance$iv = engines;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof ProviderSpeechRecognitionEngine) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine = (ProviderSpeechRecognitionEngine) CollectionsKt.firstOrNull((List) destination$iv$iv);
        return (providerSpeechRecognitionEngine == null || (asrAttempts = providerSpeechRecognitionEngine.getAsrAttempts()) == null || (stalled = asrAttempts.getStalled()) == null) ? noAsrStall : stalled;
    }

    public final String skipStalledTranscription(String systemName, String genericName) {
        Intrinsics.checkNotNullParameter(systemName, "systemName");
        Intrinsics.checkNotNullParameter(genericName, "genericName");
        Iterable $this$filterIsInstance$iv = engines;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof ProviderSpeechRecognitionEngine) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine = (ProviderSpeechRecognitionEngine) CollectionsKt.firstOrNull((List) destination$iv$iv);
        if (providerSpeechRecognitionEngine != null) {
            return providerSpeechRecognitionEngine.skipStalledTranscription(systemName, genericName);
        }
        return null;
    }

    public final void refreshAvailability() {
        MutableStateFlow<Boolean> mutableStateFlow = _isAvailable;
        Iterable $this$any$iv = engines;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                SpeechRecognitionEngine it = (SpeechRecognitionEngine) element$iv;
                if (it.isAvailable()) {
                    z = true;
                    break;
                }
            }
        }
        mutableStateFlow.setValue(Boolean.valueOf(z));
    }

    private final SpeechRecognitionEngine currentEngine() {
        Object obj;
        Object element$iv;
        SpeechRecognitionEngine it;
        Iterable $this$firstOrNull$iv = engines;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (SpeechRecognitionEngine) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), _selectedEngineId.getValue()));
        SpeechRecognitionEngine byId = (SpeechRecognitionEngine) element$iv;
        if (byId != null && byId.isAvailable()) {
            return byId;
        }
        Iterable $this$firstOrNull$iv2 = engines;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            SpeechRecognitionEngine it3 = (SpeechRecognitionEngine) element$iv2;
            if (it3.isAvailable()) {
                obj = element$iv2;
                break;
            }
        }
        return (SpeechRecognitionEngine) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void startRecording$default(SpeechRecognitionManager speechRecognitionManager, Function2 function2, Function2 function3, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        speechRecognitionManager.startRecording(function2, function3, function1);
    }

    public final void startRecording(Function2<? super String, ? super Boolean, Unit> onPartialOrFinal, Function2<? super RecognitionError, ? super String, Unit> onError, Function1<? super FailedAudio, Unit> onFailedAudio) {
        Intrinsics.checkNotNullParameter(onPartialOrFinal, "onPartialOrFinal");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (_state.getValue() != RecognitionState.IDLE) {
            Log.d(TAG, "startRecording ignored; state=" + _state.getValue());
            VoicePipelineLog.INSTANCE.event("manager.start.rejected", TuplesKt.to("state", _state.getValue()));
            return;
        }
        SpeechRecognitionEngine engine = currentEngine();
        if (engine == null) {
            _lastError.setValue(RecognitionError.OEM_NO_SERVICE);
            VoicePipelineLog.INSTANCE.event("manager.start.noEngine", new Pair[0]);
            onError.invoke(RecognitionError.OEM_NO_SERVICE, "No recognition engine available");
            return;
        }
        VoicePipelineLog.INSTANCE.event("manager.start", TuplesKt.to("engine", engine.getId()));
        VoiceOutputState.INSTANCE.suspendAllForCapture();
        setState(RecognitionState.STARTING);
        _recognizedText.setValue("");
        _lastError.setValue(null);
        resetLevels();
        activeCallbacks = new Callbacks(onPartialOrFinal, onError, onFailedAudio);
        SpeechRecognitionEngine.Listener listener = makeListener(engine.getId(), onPartialOrFinal, onError, onFailedAudio);
        try {
            Locale value = _locale.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            engine.start(value, listener);
        } catch (Throwable e) {
            setState(RecognitionState.IDLE);
            _lastError.setValue(RecognitionError.UNKNOWN);
            onError.invoke(RecognitionError.UNKNOWN, e.getMessage());
        }
    }

    public final boolean retryTranscription(FailedAudio failed, Function2<? super String, ? super Boolean, Unit> onPartialOrFinal, Function2<? super RecognitionError, ? super String, Unit> onError, Function1<? super FailedAudio, Unit> onFailedAudio) {
        Object element$iv;
        SpeechRecognitionEngine it;
        Intrinsics.checkNotNullParameter(failed, "failed");
        Intrinsics.checkNotNullParameter(onPartialOrFinal, "onPartialOrFinal");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onFailedAudio, "onFailedAudio");
        if (_state.getValue() != RecognitionState.IDLE) {
            VoicePipelineLog.INSTANCE.event("manager.retry.rejected", TuplesKt.to("state", _state.getValue()));
            return false;
        }
        Iterable $this$firstOrNull$iv = engines;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (SpeechRecognitionEngine) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), failed.getEngineId()));
        SpeechRecognitionEngine speechRecognitionEngineCurrentEngine = (SpeechRecognitionEngine) element$iv;
        if (speechRecognitionEngineCurrentEngine == null) {
            speechRecognitionEngineCurrentEngine = currentEngine();
        }
        SpeechRecognitionEngine engine = speechRecognitionEngineCurrentEngine;
        if (engine == null) {
            onFailedAudio.invoke(failed);
            return true;
        }
        VoicePipelineLog voicePipelineLog = VoicePipelineLog.INSTANCE;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(failed.getSeconds())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        voicePipelineLog.event("manager.retry", TuplesKt.to("engine", engine.getId()), TuplesKt.to("seconds", str));
        setState(RecognitionState.FINISHING);
        _lastError.setValue(null);
        retryEngine = engine;
        SpeechRecognitionEngine.Listener listener = makeListener(engine.getId(), onPartialOrFinal, onError, onFailedAudio);
        try {
            byte[] wav = failed.getWav();
            Locale value = _locale.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            engine.transcribeRetained(wav, value, listener);
        } catch (Throwable e) {
            retryEngine = null;
            setState(RecognitionState.IDLE);
            onFailedAudio.invoke(new FailedAudio(failed.getWav(), failed.getSeconds(), RecognitionError.UNKNOWN, e.getMessage(), engine.getId()));
        }
        return true;
    }

    private final SpeechRecognitionEngine.Listener makeListener(final String engineId, final Function2<? super String, ? super Boolean, Unit> onPartialOrFinal, final Function2<? super RecognitionError, ? super String, Unit> onError, final Function1<? super FailedAudio, Unit> onFailedAudio) {
        final Ref.ObjectRef retained = new Ref.ObjectRef();
        return new SpeechRecognitionEngine.Listener() { // from class: com.openminis.app.speech.SpeechRecognitionManager.makeListener.1
            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onReadyForSpeech() {
                SpeechRecognitionManager.INSTANCE.setState(RecognitionState.RECORDING);
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onPartial(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                SpeechRecognitionManager._recognizedText.setValue(text);
                onPartialOrFinal.invoke(text, false);
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onFinal(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                VoicePipelineLog.INSTANCE.event("manager.final", TuplesKt.to("chars", Integer.valueOf(text.length())), TuplesKt.to("state", SpeechRecognitionManager._state.getValue()));
                retained.element = null;
                SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
                SpeechRecognitionManager.retryEngine = null;
                if (text.length() > 0) {
                    SpeechRecognitionManager._recognizedText.setValue(text);
                }
                onPartialOrFinal.invoke(text, true);
                SpeechRecognitionManager.INSTANCE.setState(RecognitionState.IDLE);
                SpeechRecognitionManager.INSTANCE.resetLevels();
                SpeechRecognitionManager.INSTANCE.refreshAvailability();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onRetainedAudio(byte[] wav) {
                Intrinsics.checkNotNullParameter(wav, "wav");
                retained.element = wav;
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onError(RecognitionError error, String message) {
                Function1<FailedAudio, Unit> function1;
                Intrinsics.checkNotNullParameter(error, "error");
                VoicePipelineLog.INSTANCE.event("manager.error", TuplesKt.to("kind", error.name()), TuplesKt.to("state", SpeechRecognitionManager._state.getValue()));
                SpeechRecognitionManager._lastError.setValue(error);
                SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
                FailedAudio failed = null;
                SpeechRecognitionManager.retryEngine = null;
                byte[] audio = retained.element;
                retained.element = null;
                double seconds = audio != null ? VoiceAsrWatchdog.INSTANCE.wavSeconds(audio) : 0.0d;
                if (audio != null && onFailedAudio != null && VoiceAsrFailurePolicy.INSTANCE.shouldPromptRetry(error, seconds)) {
                    failed = new FailedAudio(audio, seconds, error, message, engineId);
                }
                if (failed != null && (function1 = onFailedAudio) != null) {
                    function1.invoke(failed);
                }
                SpeechRecognitionManager.INSTANCE.setState(RecognitionState.IDLE);
                SpeechRecognitionManager.INSTANCE.resetLevels();
                if (failed == null) {
                    onError.invoke(error, message);
                }
                SpeechRecognitionManager.INSTANCE.refreshAvailability();
            }

            @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
            public void onRmsDb(float rms) {
                SpeechRecognitionManager.INSTANCE.pushLevel$app_githubDebug(rms);
            }
        };
    }

    public final void stopRecording() {
        if (_state.getValue() != RecognitionState.RECORDING && _state.getValue() != RecognitionState.STARTING) {
            VoicePipelineLog.INSTANCE.event("manager.stop.ignored", TuplesKt.to("state", _state.getValue()));
            return;
        }
        VoicePipelineLog.INSTANCE.event("manager.stop", TuplesKt.to("state", _state.getValue()));
        setState(RecognitionState.FINISHING);
        SpeechRecognitionEngine speechRecognitionEngineCurrentEngine = currentEngine();
        if (speechRecognitionEngineCurrentEngine != null) {
            speechRecognitionEngineCurrentEngine.stop();
        }
    }

    public final void cancelRecording() {
        VoicePipelineLog.INSTANCE.event("manager.cancel", TuplesKt.to("state", _state.getValue()));
        SpeechRecognitionEngine it = retryEngine;
        if (it != null && it != INSTANCE.currentEngine()) {
            it.cancel();
        }
        retryEngine = null;
        SpeechRecognitionEngine speechRecognitionEngineCurrentEngine = currentEngine();
        if (speechRecognitionEngineCurrentEngine != null) {
            speechRecognitionEngineCurrentEngine.cancel();
        }
        setState(RecognitionState.IDLE);
        _recognizedText.setValue("");
    }
}
