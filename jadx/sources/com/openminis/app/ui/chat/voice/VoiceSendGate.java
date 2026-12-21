package com.openminis.app.ui.chat.voice;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.speech.RecognitionState;
import com.openminis.app.speech.RetryPromptQueue;
import com.openminis.app.speech.SpeechRecognitionManager;
import com.openminis.app.speech.VoiceFinishTracker;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceSendGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005J\u0006\u0010/\u001a\u00020(J\u0006\u00100\u001a\u00020\u0016J\u0016\u00101\u001a\u00020(2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001cJ\b\u00105\u001a\u0004\u0018\u00010\u000eJ\u000e\u00106\u001a\u00020(2\u0006\u00107\u001a\u00020\u000eJ\u0006\u00108\u001a\u00020(J$\u00109\u001a\u00020\u00162\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020(0?J&\u0010@\u001a\u00020(2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020(0?H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010$\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0004\n\u0002\u0010&R\u001a\u0010*\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006B"}, d2 = {"Lcom/openminis/app/ui/chat/voice/VoiceSendGate;", "", "<init>", "()V", "TAG", "", "mainHandler", "Landroid/os/Handler;", "nextId", "Ljava/util/concurrent/atomic/AtomicLong;", "failureCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "<set-?>", "Lcom/openminis/app/speech/RetryPromptQueue;", "Lcom/openminis/app/ui/chat/voice/VoiceSendGate$FailedUtterance;", "queue", "getQueue", "()Lcom/openminis/app/speech/RetryPromptQueue;", "setQueue", "(Lcom/openminis/app/speech/RetryPromptQueue;)V", "queue$delegate", "Landroidx/compose/runtime/MutableState;", "", "isFinishingForSend", "()Z", "setFinishingForSend", "(Z)V", "isFinishingForSend$delegate", "", "generation", "getGeneration", "()I", "setGeneration", "(I)V", "generation$delegate", "Landroidx/compose/runtime/MutableIntState;", "attempts", "pendingAttempt", "Ljava/lang/Integer;", "abandonFinishForSend", "", HelperHandoff.KEY_REASON, "transcript", "getTranscript", "()Ljava/lang/String;", "setTranscript", "(Ljava/lang/String;)V", "bumpGeneration", "owesText", "recordFailure", "failed", "Lcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;", "captureGeneration", "takeForRetry", "requeue", "item", "discardCurrent", "deferSendIfOwed", "scope", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "onReady", "Lkotlin/Function0;", "finishCaptureForSend", "FailedUtterance", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceSendGate {
    private static final String TAG = "VoiceSend";
    private static int attempts;
    private static Integer pendingAttempt;
    public static final VoiceSendGate INSTANCE = new VoiceSendGate();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static final AtomicLong nextId = new AtomicLong(1);
    private static final AtomicInteger failureCount = new AtomicInteger(0);

    /* JADX INFO: renamed from: queue$delegate, reason: from kotlin metadata */
    private static final MutableState queue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new RetryPromptQueue(), null, 2, null);

    /* JADX INFO: renamed from: isFinishingForSend$delegate, reason: from kotlin metadata */
    private static final MutableState isFinishingForSend = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: generation$delegate, reason: from kotlin metadata */
    private static final MutableIntState generation = SnapshotIntStateKt.mutableIntStateOf(0);
    private static volatile String transcript = "";
    public static final int $stable = 8;

    private VoiceSendGate() {
    }

    /* JADX INFO: compiled from: VoiceSendGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/voice/VoiceSendGate$FailedUtterance;", "", "id", "", "audio", "Lcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;", "<init>", "(JLcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;)V", "getId", "()J", "getAudio", "()Lcom/openminis/app/speech/SpeechRecognitionManager$FailedAudio;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FailedUtterance {
        public static final int $stable = 8;
        private final SpeechRecognitionManager.FailedAudio audio;
        private final long id;

        public FailedUtterance(long id, SpeechRecognitionManager.FailedAudio audio) {
            Intrinsics.checkNotNullParameter(audio, "audio");
            this.id = id;
            this.audio = audio;
        }

        public final long getId() {
            return this.id;
        }

        public final SpeechRecognitionManager.FailedAudio getAudio() {
            return this.audio;
        }
    }

    private final void setQueue(RetryPromptQueue<FailedUtterance> retryPromptQueue) {
        MutableState $this$setValue$iv = queue;
        $this$setValue$iv.setValue(retryPromptQueue);
    }

    public final RetryPromptQueue<FailedUtterance> getQueue() {
        State $this$getValue$iv = queue;
        return (RetryPromptQueue) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFinishingForSend(boolean z) {
        MutableState $this$setValue$iv = isFinishingForSend;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isFinishingForSend() {
        State $this$getValue$iv = isFinishingForSend;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private final void setGeneration(int i) {
        MutableIntState $this$setValue$iv = generation;
        $this$setValue$iv.setIntValue(i);
    }

    public final int getGeneration() {
        IntState $this$getValue$iv = generation;
        return $this$getValue$iv.getIntValue();
    }

    public final void abandonFinishForSend(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (pendingAttempt == null) {
            return;
        }
        AppLogger.INSTANCE.info(TAG, "✋ [voice-send] pending send abandoned (" + reason + ") — not sending");
        pendingAttempt = null;
        setFinishingForSend(false);
    }

    public final String getTranscript() {
        return transcript;
    }

    public final void setTranscript(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        transcript = str;
    }

    public final void bumpGeneration() {
        setGeneration(getGeneration() + 1);
    }

    public final boolean owesText() {
        return VoiceModePrefs.INSTANCE.isVoiceActive() && (isFinishingForSend() || SpeechRecognitionManager.INSTANCE.getState().getValue() != RecognitionState.IDLE);
    }

    public final void recordFailure(SpeechRecognitionManager.FailedAudio failed, int captureGeneration) {
        Intrinsics.checkNotNullParameter(failed, "failed");
        if (captureGeneration != getGeneration()) {
            AppLogger appLogger = AppLogger.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(failed.getSeconds())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appLogger.info(TAG, "[voice-failure] " + str + "s failed after the composition was sent/cleared — not prompting (" + failed.getError() + ")");
            return;
        }
        failureCount.incrementAndGet();
        AppLogger appLogger2 = AppLogger.INSTANCE;
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(failed.getSeconds())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        appLogger2.info(TAG, "⚠️ [voice-failure] " + str2 + "s kept for retry (" + failed.getError() + ")");
        final FailedUtterance item = new FailedUtterance(nextId.getAndIncrement(), failed);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            setQueue(getQueue().enqueue(item));
        } else {
            mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.voice.VoiceSendGate$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceSendGate.recordFailure$lambda$0(item);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordFailure$lambda$0(FailedUtterance $item) {
        INSTANCE.setQueue(INSTANCE.getQueue().enqueue($item));
    }

    public final FailedUtterance takeForRetry() {
        Pair<FailedUtterance, RetryPromptQueue<FailedUtterance>> pairTakeForRetry = getQueue().takeForRetry();
        FailedUtterance item = pairTakeForRetry.component1();
        setQueue(pairTakeForRetry.component2());
        if (item != null) {
            AppLogger appLogger = AppLogger.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(item.getAudio().getSeconds())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appLogger.info(TAG, "🔁 [voice-failure] retry requested (" + str + "s)");
        }
        return item;
    }

    public final void requeue(FailedUtterance item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setQueue(getQueue().enqueue(item));
    }

    public final void discardCurrent() {
        FailedUtterance it = getQueue().getCurrent();
        if (it != null) {
            AppLogger appLogger = AppLogger.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(it.getAudio().getSeconds())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appLogger.info(TAG, "🗑️ [voice-failure] discarded by user (" + str + "s)");
        }
        setQueue(getQueue().discard());
    }

    public final boolean deferSendIfOwed(CoroutineScope scope, Context context, Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        if (!owesText()) {
            return false;
        }
        finishCaptureForSend(scope, context, onReady);
        return true;
    }

    private final void finishCaptureForSend(CoroutineScope scope, Context context, Function0<Unit> onReady) {
        if (isFinishingForSend()) {
            AppLogger.INSTANCE.info(TAG, "[voice-send] finish already pending — ignoring repeated send");
            return;
        }
        setFinishingForSend(true);
        attempts++;
        int attempt = attempts;
        pendingAttempt = Integer.valueOf(attempt);
        int failuresBefore = failureCount.get();
        RecognitionState state = SpeechRecognitionManager.INSTANCE.getState().getValue();
        AppLogger.INSTANCE.info(TAG, "🎙️ [voice-send] send while state=" + state + " — finishing recognition first");
        if (state == RecognitionState.RECORDING || state == RecognitionState.STARTING) {
            SpeechRecognitionManager.INSTANCE.stopRecording();
        }
        Context app = context.getApplicationContext();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(attempt, failuresBefore, onReady, app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.voice.VoiceSendGate$finishCaptureForSend$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceSendGate.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.voice.VoiceSendGate$finishCaptureForSend$1", f = "VoiceSendGate.kt", i = {0, 0}, l = {213}, m = "invokeSuspend", n = {"tracker", "started"}, s = {"L$0", "J$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ int $attempt;
        final /* synthetic */ int $failuresBefore;
        final /* synthetic */ Function0<Unit> $onReady;
        long J$0;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.voice.VoiceSendGate$finishCaptureForSend$1$WhenMappings */
        /* JADX INFO: compiled from: VoiceSendGate.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VoiceFinishTracker.Step.values().length];
                try {
                    iArr[VoiceFinishTracker.Step.SEND.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[VoiceFinishTracker.Step.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[VoiceFinishTracker.Step.TIMED_OUT.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[VoiceFinishTracker.Step.WAIT.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, int i2, Function0<Unit> function0, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$attempt = i;
            this.$failuresBefore = i2;
            this.$onReady = function0;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$attempt, this.$failuresBefore, this.$onReady, this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0054 A[Catch: all -> 0x0159, TryCatch #0 {all -> 0x0159, blocks: (B:15:0x004b, B:21:0x005b, B:18:0x0054, B:30:0x0078, B:34:0x0089, B:38:0x0098, B:12:0x0039), top: B:63:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0086  */
        /* JADX WARN: Code duplicated, block: B:33:0x0088  */
        /* JADX WARN: Code duplicated, block: B:36:0x0095  */
        /* JADX WARN: Code duplicated, block: B:37:0x0097  */
        /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:52:0x0114  */
        /* JADX WARN: Code duplicated, block: B:53:0x011c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0048 -> B:63:0x004b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x00a5
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.voice.VoiceSendGate.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
