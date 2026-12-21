package com.openminis.app.mikova.voice;

import android.content.Context;
import android.content.Intent;
import android.media.AudioTrack;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.openminis.app.data.model.VoiceRole;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PlatformVoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0018\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0017J\b\u0010)\u001a\u00020\u0017H\u0016J\b\u0010*\u001a\u00020\u0017H\u0016J\u0018\u0010+\u001a\u0004\u0018\u00010\u000b2\u0006\u0010,\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010-J \u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u00020/H\u0002J\b\u00107\u001a\u00020\u0017H\u0016J\b\u00108\u001a\u00020\u0017H\u0016J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0011¨\u0006>"}, d2 = {"Lcom/openminis/app/mikova/voice/PlatformVoiceEngine;", "Lcom/openminis/app/mikova/voice/VoiceEngine;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "id", "Lcom/openminis/app/mikova/voice/VoiceEngineId;", "getId", "()Lcom/openminis/app/mikova/voice/VoiceEngineId;", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "supportsPartialResults", "", "getSupportsPartialResults", "()Z", "degradedFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "degraded", "getDegraded", "markDegraded", "", "clearDegraded", "recognizer", "Landroid/speech/SpeechRecognizer;", VoiceRole.TTS, "Landroid/speech/tts/TextToSpeech;", "ttsReady", "ttsInit", "Lkotlinx/coroutines/CompletableDeferred;", "capturing", "playback", "Landroid/media/AudioTrack;", "isAvailable", "startListen", "locale", "Lcom/openminis/app/mikova/voice/VoiceEngine$LocaleCompat;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/mikova/voice/VoiceEngine$Listener;", "stopListen", "cancel", "transcribeFile", "wavPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesize", "", "text", "play", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureTts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playWav", "bytes", "stopSpeaking", "shutdown", "mapError", "Lcom/openminis/app/mikova/voice/VoiceEngine$VoiceError;", "code", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformVoiceEngine implements VoiceEngine {

    @Deprecated
    public static final String TAG = "PlatformVoice";
    private final Context appContext;
    private boolean capturing;
    private final AtomicBoolean degradedFlag;
    private AudioTrack playback;
    private SpeechRecognizer recognizer;
    private TextToSpeech tts;
    private final CompletableDeferred<Boolean> ttsInit;
    private AtomicBoolean ttsReady;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.PlatformVoiceEngine$ensureTts$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformVoiceEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.voice.PlatformVoiceEngine", f = "PlatformVoiceEngine.kt", i = {0}, l = {146}, m = "ensureTts", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlatformVoiceEngine.this.ensureTts(this);
        }
    }

    public PlatformVoiceEngine(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.degradedFlag = new AtomicBoolean(false);
        this.ttsReady = new AtomicBoolean(false);
        this.ttsInit = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public VoiceEngineId getId() {
        return VoiceEngineId.PLATFORM;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public String getDisplayName() {
        return "系统识别";
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public boolean getSupportsPartialResults() {
        return true;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public boolean getDegraded() {
        return this.degradedFlag.get();
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void markDegraded() {
        this.degradedFlag.set(true);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void clearDegraded() {
        this.degradedFlag.set(false);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public boolean isAvailable() {
        return SpeechRecognizer.isRecognitionAvailable(this.appContext);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void startListen(VoiceEngine.LocaleCompat locale, final VoiceEngine.Listener listener) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!isAvailable()) {
            listener.onError(VoiceEngine.VoiceError.UNAVAILABLE, "这台设备不支持语音识别");
            return;
        }
        if (this.capturing) {
            return;
        }
        SpeechRecognizer sr = SpeechRecognizer.createSpeechRecognizer(this.appContext);
        this.recognizer = sr;
        this.capturing = true;
        Intent $this$startListen_u24lambda_u240 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        $this$startListen_u24lambda_u240.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        $this$startListen_u24lambda_u240.putExtra("android.speech.extra.LANGUAGE", locale.getTag());
        $this$startListen_u24lambda_u240.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        $this$startListen_u24lambda_u240.putExtra("android.speech.extra.MAX_RESULTS", 1);
        sr.setRecognitionListener(new RecognitionListener() { // from class: com.openminis.app.mikova.voice.PlatformVoiceEngine.startListen.1
            @Override // android.speech.RecognitionListener
            public void onReadyForSpeech(Bundle params) {
            }

            @Override // android.speech.RecognitionListener
            public void onBeginningOfSpeech() {
            }

            @Override // android.speech.RecognitionListener
            public void onRmsChanged(float rmsdB) {
                listener.onLevel(rmsdB);
            }

            @Override // android.speech.RecognitionListener
            public void onBufferReceived(byte[] buffer) {
            }

            @Override // android.speech.RecognitionListener
            public void onEndOfSpeech() {
            }

            @Override // android.speech.RecognitionListener
            public void onError(int error) {
                this.capturing = false;
                VoiceEngine.Listener.DefaultImpls.onError$default(listener, this.mapError(error), null, 2, null);
            }

            @Override // android.speech.RecognitionListener
            public void onResults(Bundle results) {
                ArrayList<String> stringArrayList;
                this.capturing = false;
                String text = (results == null || (stringArrayList = results.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
                if (text == null) {
                    text = "";
                }
                if (StringsKt.isBlank(text)) {
                    VoiceEngine.Listener.DefaultImpls.onError$default(listener, VoiceEngine.VoiceError.NO_MATCH, null, 2, null);
                } else {
                    listener.onFinal(text);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onPartialResults(Bundle partialResults) {
                ArrayList<String> stringArrayList;
                String text = (partialResults == null || (stringArrayList = partialResults.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
                String str = text;
                if (!(str == null || StringsKt.isBlank(str))) {
                    listener.onPartial(text);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onEvent(int eventType, Bundle params) {
            }
        });
        sr.startListening($this$startListen_u24lambda_u240);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void stopListen() {
        this.capturing = false;
        SpeechRecognizer speechRecognizer = this.recognizer;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void cancel() {
        this.capturing = false;
        SpeechRecognizer speechRecognizer = this.recognizer;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
        SpeechRecognizer speechRecognizer2 = this.recognizer;
        if (speechRecognizer2 != null) {
            speechRecognizer2.destroy();
        }
        this.recognizer = null;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public Object transcribeFile(String wavPath, Continuation<? super String> continuation) {
        return null;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.PlatformVoiceEngine$synthesize$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformVoiceEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.voice.PlatformVoiceEngine$synthesize$2", f = "PlatformVoiceEngine.kt", i = {1, 1}, l = {110, 199}, m = "invokeSuspend", n = {"engine", "out"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ boolean $play;
        final /* synthetic */ String $text;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$play = z;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlatformVoiceEngine.this.new AnonymousClass2(this.$play, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0043 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0044  */
        /* JADX WARN: Code duplicated, block: B:18:0x00af  */
        /* JADX WARN: Code duplicated, block: B:26:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00da  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e2 A[ADDED_TO_REGION] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            TextToSpeech engine;
            final CancellableContinuationImpl cont;
            boolean ok;
            byte[] bytes;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objEnsureTts = PlatformVoiceEngine.this.ensureTts(this);
                    if (objEnsureTts == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objEnsureTts;
                    engine = (TextToSpeech) $result;
                    if (engine == null) {
                        return null;
                    }
                    final File out = new File(PlatformVoiceEngine.this.appContext.getCacheDir(), "tts_" + UUID.randomUUID() + ".wav");
                    out.delete();
                    String str = this.$text;
                    this.L$0 = engine;
                    this.L$1 = out;
                    this.L$2 = str;
                    this.label = 2;
                    AnonymousClass2 uCont$iv = this;
                    CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                    cancellable$iv.initCancellability();
                    cont = cancellable$iv;
                    engine.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.openminis.app.mikova.voice.PlatformVoiceEngine$synthesize$2$bytes$1$1
                        @Override // android.speech.tts.UtteranceProgressListener
                        public void onStart(String utteranceId) {
                        }

                        @Override // android.speech.tts.UtteranceProgressListener
                        public void onDone(String utteranceId) {
                            Object objM13175constructorimpl;
                            File file = out;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                PlatformVoiceEngine$synthesize$2$bytes$1$1 platformVoiceEngine$synthesize$2$bytes$1$1 = this;
                                objM13175constructorimpl = Result.m13175constructorimpl(file.exists() ? FilesKt.readBytes(file) : null);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            byte[] b = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                            if (cont.isActive()) {
                                CancellableContinuation<byte[]> cancellableContinuation = cont;
                                Result.Companion companion3 = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m13175constructorimpl(b));
                            }
                        }

                        @Override // android.speech.tts.UtteranceProgressListener
                        @Deprecated(message = "Deprecated in Java")
                        public void onError(String utteranceId) {
                            if (cont.isActive()) {
                                CancellableContinuation<byte[]> cancellableContinuation = cont;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m13175constructorimpl(null));
                            }
                        }
                    });
                    ok = engine.synthesizeToFile(str, (Bundle) null, out, UUID.randomUUID().toString()) == 0;
                    if (!ok && cont.isActive()) {
                        Result.Companion companion = Result.INSTANCE;
                        cont.resumeWith(Result.m13175constructorimpl(null));
                    }
                    $result = cancellable$iv.getResult();
                    if ($result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = (byte[]) $result;
                    if (this.$play && bytes != null) {
                        PlatformVoiceEngine.this.playWav(bytes);
                    }
                    return bytes;
                case 1:
                    ResultKt.throwOnFailure($result);
                    engine = (TextToSpeech) $result;
                    if (engine == null) {
                        return null;
                    }
                    final File out2 = new File(PlatformVoiceEngine.this.appContext.getCacheDir(), "tts_" + UUID.randomUUID() + ".wav");
                    out2.delete();
                    String str2 = this.$text;
                    this.L$0 = engine;
                    this.L$1 = out2;
                    this.L$2 = str2;
                    this.label = 2;
                    AnonymousClass2 uCont$iv2 = this;
                    CancellableContinuationImpl cancellable$iv2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv2), 1);
                    cancellable$iv2.initCancellability();
                    cont = cancellable$iv2;
                    engine.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.openminis.app.mikova.voice.PlatformVoiceEngine$synthesize$2$bytes$1$1
                        @Override // android.speech.tts.UtteranceProgressListener
                        public void onStart(String utteranceId) {
                        }

                        @Override // android.speech.tts.UtteranceProgressListener
                        public void onDone(String utteranceId) {
                            Object objM13175constructorimpl;
                            File file = out2;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                PlatformVoiceEngine$synthesize$2$bytes$1$1 platformVoiceEngine$synthesize$2$bytes$1$1 = this;
                                objM13175constructorimpl = Result.m13175constructorimpl(file.exists() ? FilesKt.readBytes(file) : null);
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            byte[] b = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                            if (cont.isActive()) {
                                CancellableContinuation<byte[]> cancellableContinuation = cont;
                                Result.Companion companion4 = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m13175constructorimpl(b));
                            }
                        }

                        @Override // android.speech.tts.UtteranceProgressListener
                        @Deprecated(message = "Deprecated in Java")
                        public void onError(String utteranceId) {
                            if (cont.isActive()) {
                                CancellableContinuation<byte[]> cancellableContinuation = cont;
                                Result.Companion companion2 = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m13175constructorimpl(null));
                            }
                        }
                    });
                    ok = engine.synthesizeToFile(str2, (Bundle) null, out2, UUID.randomUUID().toString()) == 0;
                    if (!ok) {
                        Result.Companion companion2 = Result.INSTANCE;
                        cont.resumeWith(Result.m13175constructorimpl(null));
                    }
                    $result = cancellable$iv2.getResult();
                    if ($result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = (byte[]) $result;
                    if (this.$play) {
                        PlatformVoiceEngine.this.playWav(bytes);
                    }
                    return bytes;
                case 2:
                    ResultKt.throwOnFailure($result);
                    bytes = (byte[]) $result;
                    if (this.$play) {
                        PlatformVoiceEngine.this.playWav(bytes);
                    }
                    return bytes;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public Object synthesize(String text, boolean play, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(play, text, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ensureTts(Continuation<? super TextToSpeech> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objAwait;
        PlatformVoiceEngine platformVoiceEngine;
        TextToSpeech engine;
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
                synchronized (this) {
                    if (this.tts == null) {
                        this.tts = new TextToSpeech(this.appContext, new TextToSpeech.OnInitListener() { // from class: com.openminis.app.mikova.voice.PlatformVoiceEngine$$ExternalSyntheticLambda0
                            @Override // android.speech.tts.TextToSpeech.OnInitListener
                            public final void onInit(int i) {
                                PlatformVoiceEngine.ensureTts$lambda$2$lambda$1(this.f$0, i);
                            }
                        });
                    }
                    Unit unit = Unit.INSTANCE;
                }
                CompletableDeferred<Boolean> completableDeferred = this.ttsInit;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objAwait = completableDeferred.await(anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                platformVoiceEngine = this;
                break;
                break;
            case 1:
                platformVoiceEngine = (PlatformVoiceEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objAwait = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = ((Boolean) objAwait).booleanValue();
        if (!ok || (engine = platformVoiceEngine.tts) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            engine.setLanguage(Locale.getDefault());
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return engine;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureTts$lambda$2$lambda$1(PlatformVoiceEngine this$0, int status) {
        this$0.ttsReady.set(status == 0);
        this$0.ttsInit.complete(Boolean.valueOf(status == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playWav(byte[] bytes) {
        byte[] pcm = bytes.length > 44 ? ArraysKt.copyOfRange(bytes, 44, bytes.length) : bytes;
        AudioTrack track = new AudioTrack(3, 16000, 4, 2, pcm.length, 0);
        track.write(pcm, 0, pcm.length);
        this.playback = track;
        track.play();
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void stopSpeaking() {
        Unit unit;
        Unit unit2 = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            PlatformVoiceEngine $this$stopSpeaking_u24lambda_u244 = this;
            TextToSpeech textToSpeech = $this$stopSpeaking_u24lambda_u244.tts;
            Result.m13175constructorimpl(textToSpeech != null ? Integer.valueOf(textToSpeech.stop()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        AudioTrack t = this.playback;
        this.playback = null;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            PlatformVoiceEngine platformVoiceEngine = this;
            if (t != null) {
                t.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            PlatformVoiceEngine platformVoiceEngine2 = this;
            if (t != null) {
                t.release();
                unit2 = Unit.INSTANCE;
            }
            Result.m13175constructorimpl(unit2);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void shutdown() {
        Unit unit;
        cancel();
        stopSpeaking();
        try {
            Result.Companion companion = Result.INSTANCE;
            PlatformVoiceEngine $this$shutdown_u24lambda_u247 = this;
            TextToSpeech textToSpeech = $this$shutdown_u24lambda_u247.tts;
            if (textToSpeech != null) {
                textToSpeech.shutdown();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.tts = null;
        this.ttsReady.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoiceEngine.VoiceError mapError(int code) {
        switch (code) {
            case 1:
            case 2:
                return VoiceEngine.VoiceError.NETWORK;
            case 3:
            case 4:
            case 5:
            default:
                return VoiceEngine.VoiceError.UNKNOWN;
            case 6:
                return VoiceEngine.VoiceError.SPEECH_TIMEOUT;
            case 7:
                return VoiceEngine.VoiceError.NO_MATCH;
            case 8:
                return VoiceEngine.VoiceError.BUSY;
            case 9:
                return VoiceEngine.VoiceError.PERMISSION;
        }
    }

    /* JADX INFO: compiled from: PlatformVoiceEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/mikova/voice/PlatformVoiceEngine$Companion;", "", "<init>", "()V", "TAG", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
