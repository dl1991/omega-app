package com.openminis.app.mikova.voice;

import android.content.Context;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.Build;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.data.model.VoiceRole;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SherpaVoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001LB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\u000fH\u0002J\u0018\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0017J \u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010.\u001a\u00020\"H\u0016J\u001a\u00102\u001a\u00020\"2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\"01J\b\u00104\u001a\u00020\"H\u0016J\u0018\u00105\u001a\u0004\u0018\u00010\u000b2\u0006\u00106\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u00107J \u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010<J\u0018\u0010=\u001a\u00020\"2\u0006\u0010>\u001a\u00020?2\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010@\u001a\u00020\"H\u0016J\b\u0010A\u001a\u00020\"H\u0016J\u001c\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0C2\u0006\u0010D\u001a\u00020\u0003H\u0002J\u001c\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0C2\u0006\u0010D\u001a\u00020\u0003H\u0002J&\u0010F\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u000b2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0KH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0011R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\"\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/openminis/app/mikova/voice/SherpaVoiceEngine;", "Lcom/openminis/app/mikova/voice/VoiceEngine;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "id", "Lcom/openminis/app/mikova/voice/VoiceEngineId;", "getId", "()Lcom/openminis/app/mikova/voice/VoiceEngineId;", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "supportsPartialResults", "", "getSupportsPartialResults", "()Z", "degradedFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "degraded", "getDegraded", "nativeLoaded", "recognizer", "", "stream", VoiceRole.TTS, "recorder", "Landroid/media/AudioRecord;", "capturing", "playback", "Landroid/media/AudioTrack;", "isAvailable", "markDegraded", "", "clearDegraded", "ensureNative", "startListen", "locale", "Lcom/openminis/app/mikova/voice/VoiceEngine$LocaleCompat;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/mikova/voice/VoiceEngine$Listener;", "captureLoop", "rec", "sampleRate", "", "stopListen", "onFinalText", "finalSink", "Lkotlin/Function1;", "onFinalSink", "sink", "cancel", "transcribeFile", "wavPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesize", "", "text", "play", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playPcm", "samples", "", "stopSpeaking", "shutdown", "asrConfig", "", "ctx", "ttsConfig", "findFile", "dir", "Ljava/io/File;", "prefix", "suffixes", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SherpaVoiceEngine implements VoiceEngine {
    private static final String TAG = "SherpaVoice";
    private final Context appContext;
    private volatile boolean capturing;
    private final AtomicBoolean degradedFlag;
    private volatile Function1<? super String, Unit> finalSink;
    private volatile boolean nativeLoaded;
    private volatile String onFinalText;
    private volatile AudioTrack playback;
    private volatile Object recognizer;
    private volatile AudioRecord recorder;
    private volatile Object stream;
    private volatile Object tts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SherpaVoiceEngine(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.degradedFlag = new AtomicBoolean(false);
        this.onFinalText = "";
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public VoiceEngineId getId() {
        return VoiceEngineId.SHERPA;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public String getDisplayName() {
        return "离线 sherpa-onnx";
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
    public boolean isAvailable() {
        return this.nativeLoaded && VoiceModelManager.INSTANCE.hasAsrModel(this.appContext);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void markDegraded() {
        this.degradedFlag.set(true);
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void clearDegraded() {
        this.degradedFlag.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ensureNative() {
        if (this.nativeLoaded) {
            return true;
        }
        this.nativeLoaded = SherpaJni.INSTANCE.load();
        return this.nativeLoaded;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void startListen(VoiceEngine.LocaleCompat locale, final VoiceEngine.Listener listener) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!ensureNative()) {
            listener.onError(VoiceEngine.VoiceError.UNAVAILABLE, "离线引擎未就绪(so 或模型缺失)");
            return;
        }
        if (!VoiceModelManager.INSTANCE.hasAsrModel(this.appContext)) {
            listener.onError(VoiceEngine.VoiceError.UNAVAILABLE, "未下载 ASR 模型");
            return;
        }
        if (this.capturing) {
            return;
        }
        Object rec = SherpaJni.INSTANCE.buildOnlineRecognizer(asrConfig(this.appContext));
        if (rec == null) {
            markDegraded();
            listener.onError(VoiceEngine.VoiceError.UNAVAILABLE, "初始化流式识别失败");
            return;
        }
        this.recognizer = rec;
        this.stream = SherpaJni.INSTANCE.createStream(rec);
        this.capturing = true;
        final int sampleRate = 16000;
        int minBuf = AudioRecord.getMinBufferSize(16000, 16, 2);
        if (minBuf <= 0) {
            this.capturing = false;
            listener.onError(VoiceEngine.VoiceError.UNAVAILABLE, "无法打开麦克风缓冲");
            return;
        }
        try {
            final AudioRecord rec2 = new AudioRecord(1, 16000, 16, 2, minBuf * 2);
            this.recorder = rec2;
            rec2.startRecording();
            new Thread(new Runnable() { // from class: com.openminis.app.mikova.voice.SherpaVoiceEngine$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.captureLoop(rec2, sampleRate, listener);
                }
            }, "sherpa-asr").start();
        } catch (Throwable t) {
            this.capturing = false;
            listener.onError(VoiceEngine.VoiceError.PERMISSION, t.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void captureLoop(AudioRecord rec, int sampleRate, VoiceEngine.Listener listener) {
        short[] pcm = new short[SoulStore.CHINESE_CHAR_LIMIT];
        float[] floats = new float[SoulStore.CHINESE_CHAR_LIMIT];
        Object st = this.stream;
        if (st == null) {
            return;
        }
        while (this.capturing) {
            int n = rec.read(pcm, 0, SoulStore.CHINESE_CHAR_LIMIT);
            if (n > 0) {
                double sumSq = 0.0d;
                for (int i = 0; i < n; i++) {
                    float f = pcm[i] / 32768.0f;
                    floats[i] = f;
                    sumSq += ((double) f) * ((double) f);
                }
                double rms = Math.sqrt(sumSq / ((double) n));
                listener.onLevel((float) (Math.log10(Math.max(rms, 1.0E-6d)) * 20.0d));
                SherpaJni sherpaJni = SherpaJni.INSTANCE;
                float[] fArrCopyOf = Arrays.copyOf(floats, n);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
                sherpaJni.acceptWaveform(st, fArrCopyOf, sampleRate);
                Object r = this.recognizer;
                if (r != null) {
                    while (SherpaJni.INSTANCE.isReady(r)) {
                        SherpaJni.INSTANCE.decode(r);
                    }
                    if (SherpaJni.INSTANCE.isEndpoint(r)) {
                        SherpaJni.INSTANCE.decode(r);
                        SherpaJni.INSTANCE.reset(r);
                    }
                    String partial = SherpaJni.INSTANCE.resultText(st);
                    String str = partial;
                    if (!(str == null || StringsKt.isBlank(str))) {
                        listener.onPartial(partial);
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void stopListen() {
        Unit unit;
        this.capturing = false;
        AudioRecord rec = this.recorder;
        this.recorder = null;
        if (rec != null) {
            try {
                rec.stop();
            } catch (Throwable th) {
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaVoiceEngine sherpaVoiceEngine = this;
            if (rec != null) {
                rec.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Object st = this.stream;
        Object r = this.recognizer;
        if (st != null && r != null) {
            SherpaJni.INSTANCE.inputFinished(st);
            int guard = 0;
            while (SherpaJni.INSTANCE.isReady(r)) {
                int guard2 = guard + 1;
                if (guard >= 64) {
                    break;
                }
                SherpaJni.INSTANCE.decode(r);
                guard = guard2;
            }
            String text = SherpaJni.INSTANCE.resultText(st);
            this.onFinalText = text == null ? "" : text;
        }
        this.stream = null;
        this.recognizer = null;
        Function1<? super String, Unit> function1 = this.finalSink;
        if (function1 != null) {
            function1.invoke(this.onFinalText);
        }
        this.finalSink = null;
    }

    public final void onFinalSink(Function1<? super String, Unit> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.finalSink = sink;
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void cancel() {
        Unit unit;
        this.capturing = false;
        this.finalSink = null;
        AudioRecord rec = this.recorder;
        this.recorder = null;
        if (rec != null) {
            try {
                rec.stop();
            } catch (Throwable th) {
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaVoiceEngine sherpaVoiceEngine = this;
            if (rec != null) {
                rec.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        this.stream = null;
        this.recognizer = null;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.SherpaVoiceEngine$transcribeFile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SherpaVoiceEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.voice.SherpaVoiceEngine$transcribeFile$2", f = "SherpaVoiceEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16502 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $wavPath;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16502(String str, Continuation<? super C16502> continuation) {
            super(2, continuation);
            this.$wavPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16502 c16502 = SherpaVoiceEngine.this.new C16502(this.$wavPath, continuation);
            c16502.L$0 = obj;
            return c16502;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C16502) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float[] samples;
            Object rec;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!SherpaVoiceEngine.this.ensureNative() || (samples = WavUtil.INSTANCE.readMono16k(this.$wavPath)) == null || (rec = SherpaJni.INSTANCE.buildOfflineRecognizer(SherpaVoiceEngine.this.asrConfig(SherpaVoiceEngine.this.appContext))) == null) {
                        return null;
                    }
                    String text = SherpaJni.INSTANCE.recognizeOffline(rec, samples, 16000);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(SherpaJni.INSTANCE.releaseOffline(rec)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    return text;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public Object transcribeFile(String wavPath, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16502(wavPath, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.voice.SherpaVoiceEngine$synthesize$2, reason: invalid class name */
    /* JADX INFO: compiled from: SherpaVoiceEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.voice.SherpaVoiceEngine$synthesize$2", f = "SherpaVoiceEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ boolean $play;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$text = str;
            this.$play = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SherpaVoiceEngine.this.new AnonymousClass2(this.$text, this.$play, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!SherpaVoiceEngine.this.ensureNative() || !VoiceModelManager.INSTANCE.hasTtsModel(SherpaVoiceEngine.this.appContext)) {
                        return null;
                    }
                    Object engine = SherpaVoiceEngine.this.tts;
                    if (engine == null) {
                        engine = SherpaJni.INSTANCE.buildOfflineTts(SherpaVoiceEngine.this.ttsConfig(SherpaVoiceEngine.this.appContext));
                        if (engine != null) {
                            SherpaVoiceEngine.this.tts = engine;
                        } else {
                            engine = null;
                        }
                        if (engine == null) {
                            return null;
                        }
                    }
                    Pair<float[], Integer> pairGenerate = SherpaJni.INSTANCE.generate(engine, this.$text);
                    if (pairGenerate == null) {
                        return null;
                    }
                    float[] samples = pairGenerate.component1();
                    int rate = pairGenerate.component2().intValue();
                    byte[] wav = WavUtil.INSTANCE.encode(samples, rate);
                    if (this.$play) {
                        SherpaVoiceEngine.this.playPcm(samples, rate);
                    }
                    return wav;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public Object synthesize(String text, boolean play, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(text, play, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playPcm(float[] samples, int sampleRate) {
        stopSpeaking();
        byte[] bytes = WavUtil.INSTANCE.pcmBytes(samples);
        AudioTrack track = new AudioTrack(3, sampleRate, 4, 2, bytes.length, 0);
        track.write(bytes, 0, bytes.length);
        this.playback = track;
        track.play();
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void stopSpeaking() {
        Unit unit;
        AudioTrack t = this.playback;
        Unit unit2 = null;
        this.playback = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            SherpaVoiceEngine sherpaVoiceEngine = this;
            if (t != null) {
                t.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SherpaVoiceEngine sherpaVoiceEngine2 = this;
            if (t != null) {
                t.release();
                unit2 = Unit.INSTANCE;
            }
            Result.m13175constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // com.openminis.app.mikova.voice.VoiceEngine
    public void shutdown() {
        Object objM13175constructorimpl;
        cancel();
        stopSpeaking();
        Object it = this.tts;
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SherpaVoiceEngine sherpaVoiceEngine = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(SherpaJni.INSTANCE.releaseTts(it)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.tts = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> asrConfig(Context ctx) {
        File dir = VoiceModelManager.INSTANCE.asrModelDir(ctx);
        return MapsKt.mapOf(TuplesKt.to("dir", dir.getAbsolutePath()), TuplesKt.to("tokens", new File(dir, "tokens.txt").getAbsolutePath()), TuplesKt.to("encoder", findFile(dir, "encoder", CollectionsKt.listOf((Object[]) new String[]{".onnx", ".int8.onnx"}))), TuplesKt.to("decoder", findFile(dir, "decoder", CollectionsKt.listOf((Object[]) new String[]{".onnx", ".int8.onnx"}))), TuplesKt.to("joiner", findFile(dir, "joiner", CollectionsKt.listOf((Object[]) new String[]{".onnx", ".int8.onnx"}))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> ttsConfig(Context ctx) {
        File dir = VoiceModelManager.INSTANCE.ttsModelDir(ctx);
        return MapsKt.mapOf(TuplesKt.to("dir", dir.getAbsolutePath()), TuplesKt.to("model", findFile(dir, "", CollectionsKt.listOf(".onnx"))), TuplesKt.to("tokens", findFile(dir, "tokens", CollectionsKt.listOf(".txt"))), TuplesKt.to("lexicon", findFile(dir, "lexicon", CollectionsKt.listOf(".txt"))));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    private final String findFile(File dir, String prefix, List<String> suffixes) {
        String str;
        boolean z;
        if (!dir.isDirectory()) {
            return "";
        }
        String[] names = dir.list();
        if (names == null) {
            names = new String[0];
        }
        for (String suffix : suffixes) {
            String[] strArr = names;
            int length = strArr.length;
            int i = 0;
            while (true) {
                str = null;
                if (i >= length) {
                    break;
                }
                String str2 = strArr[i];
                Intrinsics.checkNotNull(str2);
                if (StringsKt.endsWith$default(str2, suffix, false, 2, (Object) null)) {
                    z = true;
                    if (!(prefix.length() == 0) && !StringsKt.startsWith$default(str2, prefix, false, 2, (Object) null)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    str = str2;
                    break;
                }
                i++;
            }
            String hit = str;
            if (hit != null) {
                String absolutePath = new File(dir, hit).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            }
        }
        return "";
    }

    /* JADX INFO: compiled from: SherpaVoiceEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/mikova/voice/SherpaVoiceEngine$Companion;", "", "<init>", "()V", "TAG", "", "isUsable", "", "context", "Landroid/content/Context;", "isNativeLoaded", "sdk", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final boolean isUsable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (SherpaJni.INSTANCE.load()) {
                VoiceModelManager voiceModelManager = VoiceModelManager.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                if (voiceModelManager.hasAsrModel(applicationContext)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isNativeLoaded() {
            return SherpaJni.INSTANCE.load();
        }

        public final int sdk() {
            return Build.VERSION.SDK_INT;
        }
    }

    @JvmStatic
    public static final boolean isUsable(Context context) {
        return INSTANCE.isUsable(context);
    }
}
