package com.openminis.app.speech;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TextToSpeechManager.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0007J\n\u00107\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u00108\u001a\u0002052\u0006\u00109\u001a\u00020\u001fH\u0016J\u0018\u0010:\u001a\u00020\u000b2\b\b\u0002\u0010;\u001a\u00020<H\u0086@¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u0002052\u0006\u0010?\u001a\u00020\u0014J\u000e\u0010@\u001a\u0002052\u0006\u0010?\u001a\u00020\u0014J\u000e\u0010A\u001a\u0002052\u0006\u0010B\u001a\u00020\u0014J\u0006\u0010C\u001a\u000205J\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00140E2\n\u0010F\u001a\u00060!j\u0002`\"H\u0002J\u0006\u0010G\u001a\u000205J\u0006\u0010H\u001a\u000205J\u000e\u0010I\u001a\u0002052\u0006\u0010J\u001a\u00020\tJ\u0006\u0010K\u001a\u000205J\u0010\u0010Q\u001a\u0002052\u0006\u0010?\u001a\u00020\u0014H\u0002J\u0010\u0010R\u001a\u0002052\u0006\u0010S\u001a\u00020\tH\u0002J\b\u0010T\u001a\u00020UH\u0002J\b\u0010V\u001a\u00020\u0014H\u0002J\b\u0010W\u001a\u00020XH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00060!j\u0002`\"X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010$\u001a\u00020#2\u0006\u0010\n\u001a\u00020#@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u00020#2\u0006\u0010\n\u001a\u00020#@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R$\u0010,\u001a\u00020#2\u0006\u0010\n\u001a\u00020#@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R\u001a\u0010/\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010L\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006Z"}, d2 = {"Lcom/openminis/app/speech/TextToSpeechManager;", "Landroid/speech/tts/TextToSpeech$OnInitListener;", "<init>", "()V", VoiceRole.TTS, "Landroid/speech/tts/TextToSpeech;", "appContext", "Landroid/content/Context;", "explicitLocale", "Ljava/util/Locale;", "value", "", "isInitialized", "()Z", "initFailed", "getInitFailed", "initResult", "Lkotlinx/coroutines/CompletableDeferred;", "preInitQueue", "", "", "queueLock", "", "_isSpeaking", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isSpeaking", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "isPaused", "pendingTexts", "pausedAtIndex", "", "sentenceBuffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "speechRate", "getSpeechRate", "()F", "setSpeechRate", "(F)V", "speechPitch", "getSpeechPitch", "setSpeechPitch", "speechVolume", "getSpeechVolume", "setSpeechVolume", "audioSessionId", "getAudioSessionId", "()I", "setAudioSessionId", "(I)V", "init", "", "context", "savedAppLanguageTag", "onInit", NotificationCompat.CATEGORY_STATUS, "awaitReady", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speak", "text", "speakQueued", "appendText", "chunk", "flush", "extractCompleteSentences", "", "buffer", "stop", "togglePause", "setLanguage", "locale", "shutdown", "preferredVoiceName", "getPreferredVoiceName", "()Ljava/lang/String;", "setPreferredVoiceName", "(Ljava/lang/String;)V", "autoDetectAndSetLanguage", "applyResolvedLocale", "wanted", "buildSpeechParams", "Landroid/os/Bundle;", "generateUtteranceId", "createProgressListener", "Landroid/speech/tts/UtteranceProgressListener;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextToSpeechManager implements TextToSpeech.OnInitListener {
    public static final long INIT_TIMEOUT_MS = 4000;
    private static final String TAG = "TextToSpeech";
    private volatile Context appContext;
    private int audioSessionId;
    private volatile Locale explicitLocale;
    private boolean initFailed;
    private volatile boolean isInitialized;
    private boolean isPaused;
    private int pausedAtIndex;
    private volatile String preferredVoiceName;
    private volatile TextToSpeech tts;
    public static final int $stable = 8;
    private final CompletableDeferred<Boolean> initResult = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    private final List<String> preInitQueue = new ArrayList();
    private final Object queueLock = new Object();
    private final MutableStateFlow<Boolean> _isSpeaking = StateFlowKt.MutableStateFlow(false);
    private final StateFlow<Boolean> isSpeaking = FlowKt.asStateFlow(this._isSpeaking);
    private List<String> pendingTexts = new ArrayList();
    private final StringBuilder sentenceBuffer = new StringBuilder();
    private float speechRate = 1.0f;
    private float speechPitch = 1.0f;
    private float speechVolume = 1.0f;

    /* JADX INFO: renamed from: com.openminis.app.speech.TextToSpeechManager$awaitReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextToSpeechManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.TextToSpeechManager", f = "TextToSpeechManager.kt", i = {}, l = {226}, m = "awaitReady", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextToSpeechManager.this.awaitReady(0L, this);
        }
    }

    /* JADX INFO: renamed from: isInitialized, reason: from getter */
    public final boolean getIsInitialized() {
        return this.isInitialized;
    }

    public final boolean getInitFailed() {
        return this.initFailed;
    }

    public final StateFlow<Boolean> isSpeaking() {
        return this.isSpeaking;
    }

    public final float getSpeechRate() {
        return this.speechRate;
    }

    public final void setSpeechRate(float value) {
        this.speechRate = RangesKt.coerceIn(value, 0.1f, 3.0f);
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.setSpeechRate(this.speechRate);
        }
    }

    public final float getSpeechPitch() {
        return this.speechPitch;
    }

    public final void setSpeechPitch(float value) {
        this.speechPitch = RangesKt.coerceIn(value, 0.5f, 2.0f);
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.setPitch(this.speechPitch);
        }
    }

    public final float getSpeechVolume() {
        return this.speechVolume;
    }

    public final void setSpeechVolume(float value) {
        this.speechVolume = RangesKt.coerceIn(value, 0.0f, 1.0f);
    }

    public final int getAudioSessionId() {
        return this.audioSessionId;
    }

    public final void setAudioSessionId(int i) {
        this.audioSessionId = i;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        this.tts = new TextToSpeech(context.getApplicationContext(), this);
    }

    private final String savedAppLanguageTag() {
        Object objM13175constructorimpl;
        String it;
        SharedPreferences sharedPreferences;
        try {
            Result.Companion companion = Result.INSTANCE;
            TextToSpeechManager $this$savedAppLanguageTag_u24lambda_u241 = this;
            Context context = $this$savedAppLanguageTag_u24lambda_u241.appContext;
            if (context == null || (sharedPreferences = context.getSharedPreferences(AppearanceScreenKt.PREF_APPEARANCE, 0)) == null || (it = sharedPreferences.getString(AppearanceScreenKt.KEY_LANGUAGE, "")) == null || StringsKt.isBlank(it)) {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int status) {
        final List queued;
        if (status == 0) {
            this.isInitialized = true;
            TextToSpeech $this$onInit_u24lambda_u242 = this.tts;
            if ($this$onInit_u24lambda_u242 != null) {
                $this$onInit_u24lambda_u242.setSpeechRate(this.speechRate);
                $this$onInit_u24lambda_u242.setPitch(this.speechPitch);
                applyResolvedLocale(TtsLocaleResolver.resolve$default(TtsLocaleResolver.INSTANCE, "", savedAppLanguageTag(), null, 4, null));
                $this$onInit_u24lambda_u242.setOnUtteranceProgressListener(createProgressListener());
            }
            Log.d(TAG, "TTS initialized successfully");
            synchronized (this.queueLock) {
                queued = CollectionsKt.toList(this.preInitQueue);
                this.preInitQueue.clear();
            }
            if (!queued.isEmpty()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.speech.TextToSpeechManager$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        TextToSpeechManager.onInit$lambda$4(this.f$0, queued);
                    }
                });
            }
        } else {
            this.initFailed = true;
            synchronized (this.queueLock) {
                this.preInitQueue.clear();
                Unit unit = Unit.INSTANCE;
            }
            this._isSpeaking.setValue(false);
            Log.e(TAG, "TTS initialization failed with status: " + status);
        }
        this.initResult.complete(Boolean.valueOf(status == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInit$lambda$4(TextToSpeechManager this$0, List $queued) {
        if (this$0.tts != null && this$0.isInitialized) {
            Iterator it = $queued.iterator();
            while (it.hasNext()) {
                String text = (String) it.next();
                this$0.speakQueued(text);
            }
            return;
        }
        Log.d(TAG, "pre-init replay dropped — engine shut down during init");
    }

    public static /* synthetic */ Object awaitReady$default(TextToSpeechManager textToSpeechManager, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 4000;
        }
        return textToSpeechManager.awaitReady(j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitReady(long timeoutMs, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.isInitialized) {
                    return Boxing.boxBoolean(true);
                }
                if (this.initFailed) {
                    return Boxing.boxBoolean(false);
                }
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs, anonymousClass2, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.TextToSpeechManager$awaitReady$2, reason: invalid class name */
    /* JADX INFO: compiled from: TextToSpeechManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.TextToSpeechManager$awaitReady$2", f = "TextToSpeechManager.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TextToSpeechManager.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = TextToSpeechManager.this.initResult.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void speak(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        if (!this.isInitialized) {
            if (!this.initFailed) {
                synchronized (this.queueLock) {
                    this.preInitQueue.clear();
                    this.preInitQueue.add(text);
                }
                this._isSpeaking.setValue(true);
                return;
            }
            return;
        }
        this.isPaused = false;
        this.pendingTexts.clear();
        this.pendingTexts.add(text);
        this.pausedAtIndex = 0;
        this.sentenceBuffer.setLength(0);
        autoDetectAndSetLanguage(text);
        Bundle params = buildSpeechParams();
        TextToSpeech textToSpeech = this.tts;
        Integer rc = textToSpeech != null ? Integer.valueOf(textToSpeech.speak(text, 0, params, generateUtteranceId())) : null;
        if (rc == null || rc.intValue() != 0) {
            Log.w(TAG, "speak rejected by engine (rc=" + rc + " len=" + text.length() + ")");
            this._isSpeaking.setValue(false);
        } else {
            this._isSpeaking.setValue(true);
        }
    }

    public final void speakQueued(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        if (!this.isInitialized) {
            Log.i(TAG, "speakQueued deferred (init pending) len=" + text.length() + " initFailed=" + this.initFailed);
            if (!this.initFailed) {
                synchronized (this.queueLock) {
                    this.preInitQueue.add(text);
                }
                this._isSpeaking.setValue(true);
                return;
            }
            return;
        }
        Log.i(TAG, "speakQueued len=" + text.length());
        this.pendingTexts.add(text);
        autoDetectAndSetLanguage(text);
        Bundle params = buildSpeechParams();
        TextToSpeech textToSpeech = this.tts;
        Integer rc = textToSpeech != null ? Integer.valueOf(textToSpeech.speak(text, 1, params, generateUtteranceId())) : null;
        if (rc == null || rc.intValue() != 0) {
            Log.w(TAG, "speakQueued rejected by engine (rc=" + rc + " len=" + text.length() + ")");
            if (this.pendingTexts.isEmpty()) {
                this._isSpeaking.setValue(false);
                return;
            }
            return;
        }
        this._isSpeaking.setValue(true);
    }

    public final void appendText(String chunk) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        if (chunk.length() == 0) {
            return;
        }
        this.sentenceBuffer.append(chunk);
        List<String> listExtractCompleteSentences = extractCompleteSentences(this.sentenceBuffer);
        if (listExtractCompleteSentences.isEmpty()) {
            return;
        }
        for (String sentence : listExtractCompleteSentences) {
            speakQueued(sentence);
        }
    }

    public final void flush() {
        if (this.sentenceBuffer.length() == 0) {
            return;
        }
        String string = this.sentenceBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String tail = StringsKt.trim((CharSequence) string).toString();
        this.sentenceBuffer.setLength(0);
        if (tail.length() > 0) {
            speakQueued(tail);
        }
    }

    private final List<String> extractCompleteSentences(StringBuilder buffer) {
        return SpeechSentenceSplitter.extractCompleteSentences$default(SpeechSentenceSplitter.INSTANCE, buffer, false, 2, null);
    }

    public final void stop() {
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        this.explicitLocale = null;
        this.isPaused = false;
        this.pendingTexts.clear();
        this.pausedAtIndex = 0;
        this.sentenceBuffer.setLength(0);
        synchronized (this.queueLock) {
            this.preInitQueue.clear();
            Unit unit = Unit.INSTANCE;
        }
        this._isSpeaking.setValue(false);
    }

    public final void togglePause() {
        int i = 0;
        if (this.isPaused) {
            this.isPaused = false;
            if (this.pausedAtIndex < this.pendingTexts.size()) {
                Iterable $this$forEachIndexed$iv = this.pendingTexts.subList(this.pausedAtIndex, this.pendingTexts.size());
                int index = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = index + 1;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String text = (String) item$iv;
                    autoDetectAndSetLanguage(text);
                    Bundle params = buildSpeechParams();
                    int queueMode = index == 0 ? i : 1;
                    TextToSpeech textToSpeech = this.tts;
                    if (textToSpeech != null) {
                        textToSpeech.speak(text, queueMode, params, generateUtteranceId());
                    }
                    index = index$iv;
                    i = 0;
                }
                this._isSpeaking.setValue(true);
                return;
            }
            return;
        }
        this.isPaused = true;
        TextToSpeech textToSpeech2 = this.tts;
        if (textToSpeech2 != null) {
            textToSpeech2.stop();
        }
        this._isSpeaking.setValue(false);
    }

    public final void setLanguage(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (this.isInitialized) {
            this.explicitLocale = locale;
            TextToSpeech textToSpeech = this.tts;
            Integer result = textToSpeech != null ? Integer.valueOf(textToSpeech.setLanguage(locale)) : null;
            if ((result != null && result.intValue() == -1) || (result != null && result.intValue() == -2)) {
                Log.w(TAG, "Language not supported: " + locale.toLanguageTag());
            } else {
                Log.d(TAG, "Language set to: " + locale.toLanguageTag());
            }
        }
    }

    public final void shutdown() {
        stop();
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.shutdown();
        }
        this.explicitLocale = null;
        this.appContext = null;
        this.tts = null;
        this.isInitialized = false;
        Log.d(TAG, "TTS shut down");
    }

    public final String getPreferredVoiceName() {
        return this.preferredVoiceName;
    }

    public final void setPreferredVoiceName(String str) {
        this.preferredVoiceName = str;
    }

    private final void autoDetectAndSetLanguage(String text) {
        Object objM13175constructorimpl;
        Voice voice;
        Iterable voices;
        Object element$iv;
        String wanted = this.preferredVoiceName;
        if (wanted != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                TextToSpeechManager $this$autoDetectAndSetLanguage_u24lambda_u2412_u24lambda_u2411 = this;
                TextToSpeech textToSpeech = $this$autoDetectAndSetLanguage_u24lambda_u2412_u24lambda_u2411.tts;
                if (textToSpeech == null || (voices = textToSpeech.getVoices()) == null) {
                    voice = null;
                } else {
                    Iterable $this$firstOrNull$iv = voices;
                    Iterator it = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it.next();
                    } while (!Intrinsics.areEqual(((Voice) element$iv).getName(), wanted));
                    voice = (Voice) element$iv;
                }
                objM13175constructorimpl = Result.m13175constructorimpl(voice);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Voice v = (Voice) objM13175constructorimpl;
            if (v != null) {
                TextToSpeech textToSpeech2 = this.tts;
                Integer rc = textToSpeech2 != null ? Integer.valueOf(textToSpeech2.setVoice(v)) : null;
                if (rc != null && rc.intValue() == 0) {
                    return;
                } else {
                    Log.w(TAG, "setVoice(" + wanted + ") rejected (rc=" + rc + ") — falling back to auto language");
                }
            } else {
                Log.w(TAG, "preferred voice '" + wanted + "' not found on this engine — falling back to auto language");
            }
        }
        Locale it2 = this.explicitLocale;
        if (it2 != null) {
            applyResolvedLocale(it2);
        } else {
            applyResolvedLocale(TtsLocaleResolver.resolve$default(TtsLocaleResolver.INSTANCE, text, savedAppLanguageTag(), null, 4, null));
        }
    }

    private final void applyResolvedLocale(Locale wanted) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        TextToSpeech engine = this.tts;
        if (engine == null) {
            return;
        }
        for (Locale candidate : TtsLocaleResolver.INSTANCE.candidates(wanted)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                TextToSpeechManager textToSpeechManager = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(engine.isLanguageAvailable(candidate)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = -2;
            }
            int availability = ((Number) objM13175constructorimpl).intValue();
            switch (availability) {
                case -2:
                case -1:
                    break;
                default:
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        TextToSpeechManager textToSpeechManager2 = this;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf(engine.setLanguage(candidate)));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = -2;
                    }
                    int rc = ((Number) objM13175constructorimpl2).intValue();
                    if (rc != -1 && rc != -2) {
                        return;
                    }
                    break;
            }
        }
        Log.w(TAG, "no voice data for " + wanted.toLanguageTag() + " — keeping the engine's current language (install the language's TTS data to fix)");
    }

    private final Bundle buildSpeechParams() {
        Bundle $this$buildSpeechParams_u24lambda_u2416 = new Bundle();
        $this$buildSpeechParams_u24lambda_u2416.putFloat("volume", this.speechVolume);
        if (this.audioSessionId > 0) {
            $this$buildSpeechParams_u24lambda_u2416.putInt("sessionId", this.audioSessionId);
        }
        return $this$buildSpeechParams_u24lambda_u2416;
    }

    private final String generateUtteranceId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.TextToSpeechManager$createProgressListener$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextToSpeechManager.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0017J\u001a\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/openminis/app/speech/TextToSpeechManager$createProgressListener$1", "Landroid/speech/tts/UtteranceProgressListener;", "onStart", "", "utteranceId", "", "onDone", "onError", "errorCode", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C17341 extends UtteranceProgressListener {
        C17341() {
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onStart(String utteranceId) {
            TextToSpeechManager.this._isSpeaking.setValue(true);
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onDone(String utteranceId) {
            Handler handler = new Handler(Looper.getMainLooper());
            final TextToSpeechManager textToSpeechManager = TextToSpeechManager.this;
            handler.post(new Runnable() { // from class: com.openminis.app.speech.TextToSpeechManager$createProgressListener$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TextToSpeechManager.C17341.onDone$lambda$0(textToSpeechManager);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onDone$lambda$0(TextToSpeechManager this$0) {
            this$0.pausedAtIndex++;
            if (this$0.pausedAtIndex >= this$0.pendingTexts.size()) {
                this$0._isSpeaking.setValue(false);
            }
        }

        @Override // android.speech.tts.UtteranceProgressListener
        @Deprecated(message = "Deprecated in API level 21")
        public void onError(String utteranceId) {
            Log.e(TextToSpeechManager.TAG, "TTS error for utterance: " + utteranceId);
            TextToSpeechManager.this._isSpeaking.setValue(false);
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public void onError(String utteranceId, int errorCode) {
            Log.e(TextToSpeechManager.TAG, "TTS error for utterance " + utteranceId + ", code: " + errorCode);
            TextToSpeechManager.this._isSpeaking.setValue(false);
        }
    }

    private final UtteranceProgressListener createProgressListener() {
        return new C17341();
    }
}
