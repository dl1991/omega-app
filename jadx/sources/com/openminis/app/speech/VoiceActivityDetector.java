package com.openminis.app.speech;

import android.content.Context;
import android.media.AudioRecord;
import android.util.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.provider.voice.VoiceProvider;
import io.codeconcept.realtimecutvadlibrary.VADCallback;
import io.codeconcept.realtimecutvadlibrary.VADWrapper;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: VoiceActivityDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\b\n*\u0001L\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001TB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010>\u001a\u0004\u0018\u00010?J\u0010\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u0018H\u0002J\u0010\u0010B\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\"H\u0002J \u0010D\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020.2\u0006\u0010F\u001a\u00020\u00112\u0006\u0010G\u001a\u00020(H\u0002J\u0018\u0010H\u001a\u00020(2\u0006\u0010E\u001a\u00020.2\u0006\u0010F\u001a\u00020\u0011H\u0002J\b\u0010N\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010O\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001bH\u0002J\u0006\u0010Q\u001a\u00020\u001cJ\u0006\u0010R\u001a\u00020\u001cJ\b\u0010S\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010:\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u000e\"\u0004\b;\u0010<R\u000e\u0010=\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0004\n\u0002\u0010M¨\u0006U"}, d2 = {"Lcom/openminis/app/speech/VoiceActivityDetector;", "", "context", "Landroid/content/Context;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/speech/VoiceActivityListener;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/speech/VoiceActivityListener;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", RemoteStatus.CANCELLED, "value", "", "isSpeaking", "()Z", "isRunning", "maxSegmentSeconds", "", "getMaxSegmentSeconds", "()I", "setMaxSegmentSeconds", "(I)V", "vad", "Lcom/openminis/app/speech/ReentrantSafeRelease;", "Lio/codeconcept/realtimecutvadlibrary/VADWrapper;", "rawAudioSink", "Lkotlin/Function2;", "", "", "getRawAudioSink", "()Lkotlin/jvm/functions/Function2;", "setRawAudioSink", "(Lkotlin/jvm/functions/Function2;)V", "recorder", "Landroid/media/AudioRecord;", "captureJob", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "smoothedGain", "", "noiseFloorRms", "segmentSamples", "", "backfill", "Lkotlin/collections/ArrayDeque;", "", "backfillSamples", "backfillCapacity", "openSegment", "Ljava/io/ByteArrayOutputStream;", "openLock", "preroll", "prerollBytes", "prerollCapacityBytes", "tailFramesRemaining", "captureStartedAtMs", "lastSpeechAtMs", "isBackgrounded", "setBackgrounded", "(Z)V", "backgroundedAtMs", RootControl.KEY_START, "", "applyThresholds", "w", "captureLoop", "rec", "applyAgc", "buf", "n", "rms", "levelFor", "pendingReason", "Lcom/openminis/app/speech/SegmentEndReason;", "vadCallback", "com/openminis/app/speech/VoiceActivityDetector$vadCallback$1", "Lcom/openminis/app/speech/VoiceActivityDetector$vadCallback$1;", "flush", "downsampleTo16k", "pcm48", "stop", "cancel", "stopInternal", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceActivityDetector {
    private static final float AGC_TARGET_RMS = 0.12f;
    public static final long BACKGROUND_TIMEOUT_MS = 15000;
    private static final float END_FALSE_RATIO = 0.95f;
    private static final int END_FRAMES = 156;
    private static final float END_PROBABILITY = 0.5f;
    private static final int FRAME_SAMPLES = 512;
    private static final float GAIN_SMOOTHING = 0.3f;
    private static final float GATE_RATIO = 2.5f;
    public static final long IDLE_TIMEOUT_MS = 30000;
    private static final float INITIAL_NOISE_FLOOR = 0.003f;
    private static final float LEVEL_FLOOR = 0.04f;
    private static final float LEVEL_GAIN = 14.0f;
    private static final float LEVEL_SCALE = 0.95f;
    private static final float MAX_GAIN = 6.0f;
    public static final long MAX_TOTAL_RECORDING_MS = 300000;
    private static final float NOISE_ADAPT_DOWN = 0.05f;
    private static final float NOISE_ADAPT_UP = 0.005f;
    private static final float NOISE_FLOOR_MAX = 0.02f;
    private static final float NOISE_FLOOR_MIN = 5.0E-4f;
    private static final float PREROLL_SECONDS = 1.0f;
    private static final long SILENCE_CHECK_FIRST_MS = 400;
    private static final long SILENCE_CHECK_INTERVAL_MS = 1000;
    private static final float START_BACKFILL_SECONDS = 1.5f;
    private static final int START_FRAMES = 10;
    private static final float START_PROBABILITY = 0.5f;
    private static final float START_TRUE_RATIO = 0.5f;
    private static final String TAG = "VAD";
    private static final float TAIL_SECONDS = 1.0f;
    public static final int WAV_HEADER_BYTES = 44;
    public static final int WAV_SAMPLE_RATE = 16000;
    private final ArrayDeque<float[]> backfill;
    private final int backfillCapacity;
    private int backfillSamples;
    private volatile long backgroundedAtMs;
    private final AtomicBoolean cancelled;
    private Job captureJob;
    private volatile long captureStartedAtMs;
    private final Context context;
    private volatile boolean isBackgrounded;
    private volatile boolean isSpeaking;
    private volatile long lastSpeechAtMs;
    private final VoiceActivityListener listener;
    private volatile int maxSegmentSeconds;
    private float noiseFloorRms;
    private final Object openLock;
    private final ByteArrayOutputStream openSegment;
    private volatile SegmentEndReason pendingReason;
    private final ArrayDeque<byte[]> preroll;
    private int prerollBytes;
    private final int prerollCapacityBytes;
    private volatile Function2<? super byte[], ? super Integer, Unit> rawAudioSink;
    private AudioRecord recorder;
    private final AtomicBoolean running;
    private final CoroutineScope scope;
    private long segmentSamples;
    private float smoothedGain;
    private int tailFramesRemaining;
    private final ReentrantSafeRelease<VADWrapper> vad;
    private final VoiceActivityDetector$vadCallback$1 vadCallback;
    public static final int $stable = 8;
    public static final int SAMPLE_RATE = 48000;
    private static final int TAIL_FRAMES = VadCaptureWindow.INSTANCE.tailFrames(SAMPLE_RATE, 512, 1.0f);

    /* JADX WARN: Type inference failed for: r0v11, types: [com.openminis.app.speech.VoiceActivityDetector$vadCallback$1] */
    public VoiceActivityDetector(Context context, VoiceActivityListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.context = context;
        this.listener = listener;
        this.running = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        this.maxSegmentSeconds = 59;
        this.vad = new ReentrantSafeRelease<>(new Function1() { // from class: com.openminis.app.speech.VoiceActivityDetector$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceActivityDetector.vad$lambda$0((VADWrapper) obj);
            }
        });
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.smoothedGain = 1.0f;
        this.noiseFloorRms = INITIAL_NOISE_FLOOR;
        this.backfill = new ArrayDeque<>();
        this.backfillCapacity = 72000;
        this.openSegment = new ByteArrayOutputStream();
        this.openLock = new Object();
        this.preroll = new ArrayDeque<>();
        this.prerollCapacityBytes = VadCaptureWindow.INSTANCE.prerollCapacityBytes(SAMPLE_RATE, 1.0f);
        this.vadCallback = new VADCallback() { // from class: com.openminis.app.speech.VoiceActivityDetector$vadCallback$1
            @Override // io.codeconcept.realtimecutvadlibrary.VADCallback
            public void onVoiceStart() {
                this.this$0.segmentSamples = 0L;
                Object obj = this.this$0.openLock;
                VoiceActivityDetector voiceActivityDetector = this.this$0;
                synchronized (obj) {
                    voiceActivityDetector.openSegment.reset();
                    for (byte[] chunk : voiceActivityDetector.preroll) {
                        voiceActivityDetector.openSegment.write(chunk, 0, chunk.length);
                    }
                    voiceActivityDetector.preroll.clear();
                    voiceActivityDetector.prerollBytes = 0;
                    voiceActivityDetector.tailFramesRemaining = 0;
                    voiceActivityDetector.isSpeaking = true;
                    Unit unit = Unit.INSTANCE;
                }
                this.this$0.listener.onVoiceStart();
            }

            @Override // io.codeconcept.realtimecutvadlibrary.VADCallback
            public void onVoiceEnd(byte[] wav) {
                this.this$0.isSpeaking = false;
                this.this$0.segmentSamples = 0L;
                Object obj = this.this$0.openLock;
                VoiceActivityDetector voiceActivityDetector = this.this$0;
                synchronized (obj) {
                    voiceActivityDetector.openSegment.reset();
                    voiceActivityDetector.preroll.clear();
                    voiceActivityDetector.prerollBytes = 0;
                    voiceActivityDetector.tailFramesRemaining = VoiceActivityDetector.TAIL_FRAMES;
                    Unit unit = Unit.INSTANCE;
                }
                this.this$0.lastSpeechAtMs = System.currentTimeMillis();
                SegmentEndReason reason = this.this$0.pendingReason;
                if (reason == null) {
                    reason = SegmentEndReason.SILENCE_DETECTED;
                }
                this.this$0.pendingReason = null;
                if (wav != null) {
                    if (wav.length == 0) {
                        return;
                    }
                    float spoken = Math.max(0, wav.length - 44) / 32000.0f;
                    this.this$0.listener.onVoiceEnd(wav, reason, spoken);
                }
            }

            @Override // io.codeconcept.realtimecutvadlibrary.VADCallback
            public void onVoiceDidContinue(byte[] pcm) {
            }
        };
    }

    /* JADX INFO: renamed from: isSpeaking, reason: from getter */
    public final boolean getIsSpeaking() {
        return this.isSpeaking;
    }

    public final boolean isRunning() {
        return this.running.get();
    }

    public final int getMaxSegmentSeconds() {
        return this.maxSegmentSeconds;
    }

    public final void setMaxSegmentSeconds(int i) {
        this.maxSegmentSeconds = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit vad$lambda$0(VADWrapper it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.release();
        return Unit.INSTANCE;
    }

    public final Function2<byte[], Integer, Unit> getRawAudioSink() {
        return this.rawAudioSink;
    }

    public final void setRawAudioSink(Function2<? super byte[], ? super Integer, Unit> function2) {
        this.rawAudioSink = function2;
    }

    /* JADX INFO: renamed from: isBackgrounded, reason: from getter */
    public final boolean getIsBackgrounded() {
        return this.isBackgrounded;
    }

    public final void setBackgrounded(boolean value) {
        this.isBackgrounded = value;
        this.backgroundedAtMs = value ? System.currentTimeMillis() : 0L;
    }

    public final String start() {
        if (this.running.getAndSet(true)) {
            return null;
        }
        this.cancelled.set(false);
        this.smoothedGain = 1.0f;
        this.noiseFloorRms = INITIAL_NOISE_FLOOR;
        this.segmentSamples = 0L;
        this.isSpeaking = false;
        try {
            VADWrapper wrapper = new VADWrapper(this.context);
            wrapper.setVADModel(VADWrapper.SileroModelVersion.V5);
            wrapper.setVADSampleRate(VADWrapper.SampleRate.SAMPLERATE_48);
            applyThresholds(wrapper);
            wrapper.setVADCallback(this.vadCallback);
            this.vad.attach(wrapper);
            int minBuf = AudioRecord.getMinBufferSize(SAMPLE_RATE, 16, 2);
            if (minBuf <= 0) {
                stopInternal();
                return "AudioRecord unsupported buffer size.";
            }
            try {
                AudioRecord rec = new AudioRecord(6, SAMPLE_RATE, 16, 2, Math.max(minBuf * 4, 8192));
                if (rec.getState() != 1) {
                    rec.release();
                    stopInternal();
                    return "AudioRecord not initialized.";
                }
                this.recorder = rec;
                this.captureJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(rec, null), 3, null);
                return null;
            } catch (Throwable t) {
                stopInternal();
                return "AudioRecord init failed: " + t.getMessage();
            }
        } catch (Throwable t2) {
            this.running.set(false);
            Log.e(TAG, "VAD init failed", t2);
            return "Voice detection unavailable: " + t2.getClass().getSimpleName();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.VoiceActivityDetector$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceActivityDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.VoiceActivityDetector$start$1", f = "VoiceActivityDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AudioRecord $rec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AudioRecord audioRecord, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$rec = audioRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceActivityDetector.this.new AnonymousClass1(this.$rec, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    VoiceActivityDetector.this.captureLoop(this.$rec);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void applyThresholds(VADWrapper w) {
        w.setVADThreshold(0.5f, 0.5f, 0.5f, 0.95f, 10, 156);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0253  */
    /* JADX WARN: Code duplicated, block: B:107:0x028c  */
    /* JADX WARN: Code duplicated, block: B:109:0x029c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1 A[PHI: r6
      0x00e1: PHI (r6v3 'nextSilenceCheckAtMs' long) = (r6v2 'nextSilenceCheckAtMs' long), (r6v28 'nextSilenceCheckAtMs' long) binds: [B:25:0x00b5, B:27:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f5 A[LOOP:1: B:34:0x00f3->B:35:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x013d  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f A[Catch: all -> 0x019a, TryCatch #2 {all -> 0x019a, blocks: (B:62:0x0185, B:64:0x018f, B:65:0x0195, B:55:0x0155, B:56:0x0162, B:58:0x0168, B:60:0x0172), top: B:131:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7 A[LOOP:2: B:76:0x01a5->B:77:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x023c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0244  */
    /* JADX WARN: Code duplicated, block: B:99:0x024d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void captureLoop(AudioRecord rec) throws Throwable {
        int n;
        float[] floats;
        byte[] sinkBytes;
        int staged;
        int staged2;
        Function2<? super byte[], ? super Integer, Unit> function2;
        float sumSq;
        int i;
        float rms;
        final float[] frame;
        final Ref.ObjectRef failure;
        boolean alive;
        Throwable err;
        boolean alive2;
        Object objM13175constructorimpl;
        int i2 = 512;
        short[] shorts = new short[512];
        float[] floats2 = new float[512];
        byte[] sinkBytes2 = new byte[1024];
        try {
            rec.startRecording();
            long nextSilenceCheckAtMs = System.currentTimeMillis() + 400;
            long maxSamples = ((long) this.maxSegmentSeconds) * 48000;
            this.captureStartedAtMs = System.currentTimeMillis();
            this.lastSpeechAtMs = this.captureStartedAtMs;
            while (true) {
                if (!this.running.get() || this.cancelled.get()) {
                    break;
                }
                long now = System.currentTimeMillis();
                if (now - this.captureStartedAtMs >= 300000) {
                    Log.i(TAG, "session hit 300s cap — stopping");
                    this.listener.onSessionLimit(SessionLimit.MAX_DURATION);
                    break;
                }
                if (!this.isSpeaking && now - this.lastSpeechAtMs >= 30000) {
                    Log.i(TAG, "no speech for 30s — stopping");
                    this.listener.onSessionLimit(SessionLimit.IDLE);
                    break;
                }
                if (this.isBackgrounded && this.backgroundedAtMs > 0 && now - this.backgroundedAtMs >= 15000) {
                    Log.i(TAG, "backgrounded 15s — stopping");
                    this.listener.onSessionLimit(SessionLimit.BACKGROUNDED);
                    break;
                }
                if (now >= nextSilenceCheckAtMs) {
                    nextSilenceCheckAtMs = now + 1000;
                    if (MicInUse.INSTANCE.isSilenced(this.context, rec.getAudioSessionId())) {
                        Log.w(TAG, "recording silenced by the system — another app holds the microphone");
                        this.listener.onMicInUse("Recording silenced by the system (another app holds the microphone)");
                        break;
                    }
                    try {
                        n = rec.read(shorts, 0, i2);
                        if (n > 0) {
                            shorts = shorts;
                            floats = floats2;
                            sinkBytes = sinkBytes2;
                            nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                        } else {
                            staged = 0;
                            for (staged2 = 0; staged2 < n; staged2++) {
                                short s = shorts[staged2];
                                int staged3 = staged + 1;
                                sinkBytes2[staged] = (byte) (s & 255);
                                staged = staged3 + 1;
                                sinkBytes2[staged3] = (byte) ((s >> 8) & 255);
                            }
                            function2 = this.rawAudioSink;
                            if (function2 != null) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    VoiceActivityDetector voiceActivityDetector = this;
                                    function2.invoke(sinkBytes2, Integer.valueOf(staged));
                                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                Result.m13174boximpl(objM13175constructorimpl);
                            }
                            if (staged > 0) {
                                nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                            } else {
                                synchronized (this.openLock) {
                                    try {
                                        if (!this.isSpeaking || this.tailFramesRemaining > 0) {
                                            try {
                                                this.openSegment.write(sinkBytes2, 0, staged);
                                                if (!this.isSpeaking) {
                                                    this.tailFramesRemaining--;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                throw th;
                                            }
                                        } else {
                                            ArrayDeque<byte[]> arrayDeque = this.preroll;
                                            byte[] bArrCopyOf = Arrays.copyOf(sinkBytes2, staged);
                                            nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                                            arrayDeque.addLast(bArrCopyOf);
                                            this.prerollBytes += staged;
                                            while (this.prerollBytes > this.prerollCapacityBytes && !this.preroll.isEmpty()) {
                                                this.prerollBytes -= this.preroll.removeFirst().length;
                                            }
                                        }
                                        Unit unit = Unit.INSTANCE;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            }
                            sumSq = 0.0f;
                            for (i = 0; i < n; i++) {
                                float f = shorts[i] / 32768.0f;
                                floats2[i] = f;
                                sumSq += f * f;
                            }
                            if (n > 0) {
                                rms = (float) Math.sqrt(sumSq / n);
                            } else {
                                rms = 0.0f;
                            }
                            applyAgc(floats2, n, rms);
                            this.listener.onLevel(levelFor(floats2, n));
                            if (n == 512) {
                                frame = floats2;
                            } else {
                                frame = Arrays.copyOf(floats2, n);
                                Intrinsics.checkNotNullExpressionValue(frame, "copyOf(...)");
                            }
                            this.backfill.addLast(frame);
                            this.backfillSamples += n;
                            while (this.backfillSamples > this.backfillCapacity && !this.backfill.isEmpty()) {
                                this.backfillSamples -= this.backfill.removeFirst().length;
                            }
                            failure = new Ref.ObjectRef();
                            alive = this.vad.call(new Function1() { // from class: com.openminis.app.speech.VoiceActivityDetector$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VoiceActivityDetector.captureLoop$lambda$5(frame, failure, (VADWrapper) obj);
                                }
                            });
                            if (!alive) {
                                err = (Throwable) failure.element;
                                if (err != null) {
                                    alive2 = this.isSpeaking;
                                    if (alive2) {
                                        this.lastSpeechAtMs = System.currentTimeMillis();
                                    }
                                    if (this.isSpeaking) {
                                        floats = floats2;
                                        sinkBytes = sinkBytes2;
                                        this.segmentSamples += (long) n;
                                        if (this.segmentSamples < maxSamples && this.pendingReason == null) {
                                            Log.w(TAG, "segment exceeded " + this.maxSegmentSeconds + "s — will report MAX_LENGTH_REACHED");
                                            this.pendingReason = SegmentEndReason.MAX_LENGTH_REACHED;
                                        }
                                    } else {
                                        floats = floats2;
                                        sinkBytes = sinkBytes2;
                                    }
                                } else {
                                    Log.e(TAG, "processAudio failed", err);
                                    this.listener.onCaptureError("Voice detection failed");
                                }
                            }
                            break;
                        }
                        nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                        shorts = shorts;
                        floats2 = floats;
                        sinkBytes2 = sinkBytes;
                        i2 = 512;
                    } catch (Throwable t) {
                        nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                        Log.e(TAG, "read failed", t);
                        this.listener.onCaptureError("Microphone read failed");
                    }
                } else {
                    n = rec.read(shorts, 0, i2);
                    if (n > 0) {
                        shorts = shorts;
                        floats = floats2;
                        sinkBytes = sinkBytes2;
                        nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                    } else {
                        staged = 0;
                        while (staged2 < n) {
                            short s2 = shorts[staged2];
                            int staged4 = staged + 1;
                            sinkBytes2[staged] = (byte) (s2 & 255);
                            staged = staged4 + 1;
                            sinkBytes2[staged4] = (byte) ((s2 >> 8) & 255);
                        }
                        function2 = this.rawAudioSink;
                        if (function2 != null) {
                            Result.Companion companion3 = Result.INSTANCE;
                            VoiceActivityDetector voiceActivityDetector2 = this;
                            function2.invoke(sinkBytes2, Integer.valueOf(staged));
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            Result.m13174boximpl(objM13175constructorimpl);
                        }
                        if (staged > 0) {
                            nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                        } else {
                            synchronized (this.openLock) {
                                if (!this.isSpeaking) {
                                }
                                this.openSegment.write(sinkBytes2, 0, staged);
                                if (!this.isSpeaking) {
                                    this.tailFramesRemaining--;
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                        sumSq = 0.0f;
                        while (i < n) {
                            float f2 = shorts[i] / 32768.0f;
                            floats2[i] = f2;
                            sumSq += f2 * f2;
                        }
                        if (n > 0) {
                            rms = (float) Math.sqrt(sumSq / n);
                        } else {
                            rms = 0.0f;
                        }
                        applyAgc(floats2, n, rms);
                        this.listener.onLevel(levelFor(floats2, n));
                        if (n == 512) {
                            frame = floats2;
                        } else {
                            frame = Arrays.copyOf(floats2, n);
                            Intrinsics.checkNotNullExpressionValue(frame, "copyOf(...)");
                        }
                        this.backfill.addLast(frame);
                        this.backfillSamples += n;
                        while (this.backfillSamples > this.backfillCapacity) {
                            this.backfillSamples -= this.backfill.removeFirst().length;
                        }
                        failure = new Ref.ObjectRef();
                        alive = this.vad.call(new Function1() { // from class: com.openminis.app.speech.VoiceActivityDetector$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VoiceActivityDetector.captureLoop$lambda$5(frame, failure, (VADWrapper) obj);
                            }
                        });
                        if (!alive) {
                            err = (Throwable) failure.element;
                            if (err != null) {
                                alive2 = this.isSpeaking;
                                if (alive2) {
                                    this.lastSpeechAtMs = System.currentTimeMillis();
                                }
                                if (this.isSpeaking) {
                                    floats = floats2;
                                    sinkBytes = sinkBytes2;
                                    this.segmentSamples += (long) n;
                                    if (this.segmentSamples < maxSamples) {
                                    }
                                } else {
                                    floats = floats2;
                                    sinkBytes = sinkBytes2;
                                }
                            } else {
                                Log.e(TAG, "processAudio failed", err);
                                this.listener.onCaptureError("Voice detection failed");
                            }
                        }
                        break;
                        break;
                    }
                    nextSilenceCheckAtMs = nextSilenceCheckAtMs;
                    shorts = shorts;
                    floats2 = floats;
                    sinkBytes2 = sinkBytes;
                    i2 = 512;
                }
            }
            try {
                rec.stop();
            } catch (Throwable th4) {
            }
            rec.release();
        } catch (Throwable t2) {
            Log.e(TAG, "startRecording failed", t2);
            String detail = "Microphone unavailable: " + t2.getMessage();
            if (MicInUse.INSTANCE.captureFailure(this.context, Integer.valueOf(rec.getAudioSessionId())) == RecognitionError.MIC_IN_USE) {
                this.listener.onMicInUse(detail);
            } else {
                this.listener.onCaptureError(detail);
            }
            stopInternal();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit captureLoop$lambda$5(float[] $frame, Ref.ObjectRef $failure, VADWrapper w) {
        Intrinsics.checkNotNullParameter(w, "w");
        try {
            w.processAudio($frame);
        } catch (Throwable th) {
            $failure.element = th;
        }
        return Unit.INSTANCE;
    }

    private final void applyAgc(float[] buf, int n, float rms) {
        float targetGain;
        float gate = this.noiseFloorRms * GATE_RATIO;
        if (rms < gate) {
            targetGain = 1.0f;
            if (!this.isSpeaking) {
                float rate = rms < this.noiseFloorRms ? 0.05f : NOISE_ADAPT_UP;
                this.noiseFloorRms += (rms - this.noiseFloorRms) * rate;
                this.noiseFloorRms = Math.max(NOISE_FLOOR_MIN, Math.min(NOISE_FLOOR_MAX, this.noiseFloorRms));
            }
        } else {
            targetGain = Math.min(MAX_GAIN, Math.max(1.0f, 0.12f / Math.max(rms, 1.0E-4f)));
        }
        this.smoothedGain += (targetGain - this.smoothedGain) * 0.3f;
        if (this.smoothedGain > 1.01f) {
            for (int i = 0; i < n; i++) {
                buf[i] = (float) Math.tanh(buf[i] * this.smoothedGain);
            }
        }
    }

    private final float levelFor(float[] buf, int n) {
        float sumSq = 0.0f;
        for (int i = 0; i < n; i++) {
            sumSq += buf[i] * buf[i];
        }
        float rms = n > 0 ? (float) Math.sqrt(sumSq / n) : 0.0f;
        float level = ((float) Math.sqrt(Math.min(1.0f, LEVEL_GAIN * rms))) * 0.95f;
        return Math.min(1.0f, Math.max(LEVEL_FLOOR, level));
    }

    public final byte[] flush() {
        byte[] pcm;
        synchronized (this.openLock) {
            pcm = this.openSegment.toByteArray();
            this.openSegment.reset();
        }
        Intrinsics.checkNotNull(pcm);
        if (pcm.length == 0) {
            return null;
        }
        this.isSpeaking = false;
        this.segmentSamples = 0L;
        return VoiceProvider.INSTANCE.wrapPcm16InWav(downsampleTo16k(pcm), 16000);
    }

    private final byte[] downsampleTo16k(byte[] pcm48) {
        int inSamples = pcm48.length / 2;
        int outSamples = inSamples / 3;
        byte[] out = new byte[outSamples * 2];
        int si = 0;
        for (int o = 0; o < outSamples; o++) {
            int acc = 0;
            for (int k = 0; k < 3; k++) {
                int b = si * 2;
                acc += (short) ((pcm48[b + 1] << 8) | (pcm48[b] & 255));
                si++;
            }
            int k2 = acc / 3;
            int v = RangesKt.coerceIn(k2, -32768, 32767);
            out[o * 2] = (byte) (v & 255);
            out[(o * 2) + 1] = (byte) ((v >> 8) & 255);
        }
        return out;
    }

    public final void stop() {
        stopInternal();
    }

    public final void cancel() {
        this.cancelled.set(true);
        stopInternal();
    }

    private final void stopInternal() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        this.running.set(false);
        this.isSpeaking = false;
        synchronized (this.openLock) {
            this.openSegment.reset();
            this.preroll.clear();
            this.prerollBytes = 0;
            this.tailFramesRemaining = 0;
            Unit unit = Unit.INSTANCE;
        }
        this.backfill.clear();
        this.backfillSamples = 0;
        this.captureStartedAtMs = 0L;
        this.lastSpeechAtMs = 0L;
        this.backgroundedAtMs = 0L;
        Job it = this.captureJob;
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                VoiceActivityDetector voiceActivityDetector = this;
                Job.DefaultImpls.cancel$default(it, (CancellationException) null, 1, (Object) null);
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl2);
        }
        this.captureJob = null;
        AudioRecord rec = this.recorder;
        if (rec != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                VoiceActivityDetector voiceActivityDetector2 = this;
                rec.stop();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                VoiceActivityDetector voiceActivityDetector3 = this;
                rec.release();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.recorder = null;
        this.vad.tearDown();
    }
}
