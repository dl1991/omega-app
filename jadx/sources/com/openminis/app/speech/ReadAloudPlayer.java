package com.openminis.app.speech;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.widget.Toast;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.voice.VoiceProvider;
import com.openminis.app.provider.voice.VoiceProviderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: ReadAloudPlayer.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001]B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010 \u001a\u00020\u001dH\u0002J\u000e\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u000fJ\u0006\u00107\u001a\u00020\u001bJ\u000e\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u000fJ\u000e\u0010:\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u000fJ\u0010\u0010;\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020\u000fH\u0002J\u0006\u0010=\u001a\u00020\u001bJ\u0006\u0010>\u001a\u00020\u001bJ\u0006\u0010?\u001a\u00020\u001bJ\u0006\u0010@\u001a\u00020\u001bJ\u0016\u0010A\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010BJ\u0010\u0010D\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020\u001dH\u0002J&\u0010F\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u00109\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020NH\u0082@¢\u0006\u0002\u0010OJ\u0016\u0010P\u001a\u00020\u001d2\u0006\u00109\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010BJ\u0010\u0010Q\u001a\u00020R2\u0006\u00109\u001a\u00020\u000fH\u0002J\u0018\u0010V\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020UH\u0002J\b\u0010Y\u001a\u00020\u001bH\u0002J\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000f0[2\n\u0010\\\u001a\u00060*j\u0002`+H\u0002R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$¢\u0006\b\n\u0000\u001a\u0004\b#\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00060*j\u0002`+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b1\u00102R\u000e\u0010C\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020U\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/openminis/app/speech/ReadAloudPlayer;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "system", "Lcom/openminis/app/speech/TextToSpeechManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "queue", "Lkotlinx/coroutines/channels/Channel;", "", "worker", "Lkotlinx/coroutines/Job;", "player", "Landroid/media/MediaPlayer;", "playerBoost", "Lcom/openminis/app/speech/ReadAloudBoost;", "systemSessionId", "", "systemBoost", "playbackFinisher", "Lkotlin/Function0;", "", "progressListenerBroken", "", "pending", "Ljava/util/concurrent/atomic/AtomicInteger;", "ownsCapsule", "_isSpeaking", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isSpeaking", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "focus", "Lcom/openminis/app/speech/ReadAloudAudioFocus;", "onFocusLost", "sentenceBuffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "heldForCapture", "", "capturePaused", "linkPhrases", "Lcom/openminis/app/speech/VoiceTextSanitizer$LinkPhrases;", "getLinkPhrases", "()Lcom/openminis/app/speech/VoiceTextSanitizer$LinkPhrases;", "linkPhrases$delegate", "Lkotlin/Lazy;", "appendText", "chunk", "flush", "speak", "text", "speakQueued", "enqueue", "raw", "suspendForCapture", "resumeAfterCapture", "stop", "shutdown", "speakOne", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unavailableNotified", "notifySpeechUnavailable", "providerConfigured", "speakViaProvider", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "modelEntry", "Lcom/openminis/app/data/model/ModelEntry;", "(Lcom/openminis/app/data/model/ProviderInstance;Lcom/openminis/app/data/model/ModelEntry;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playBytes", "data", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speakViaSystem", "estimatedSpeechMs", "", "lastVolumeLog", "Lkotlin/Pair;", "", "logVolume", "path", "volume", "releasePlayer", "extractCompleteSentences", "", "buffer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadAloudPlayer {
    private static final long POLL_MS = 80;
    private static final String TAG = "ReadAloud";
    private final MutableStateFlow<Boolean> _isSpeaking;
    private final Context appContext;
    private volatile boolean capturePaused;
    private final ReadAloudAudioFocus focus;
    private final List<String> heldForCapture;
    private final StateFlow<Boolean> isSpeaking;
    private Pair<String, Float> lastVolumeLog;

    /* JADX INFO: renamed from: linkPhrases$delegate, reason: from kotlin metadata */
    private final Lazy linkPhrases;
    private final Function0<Unit> onFocusLost;
    private final AtomicInteger pending;
    private Function0<Unit> playbackFinisher;
    private MediaPlayer player;
    private ReadAloudBoost playerBoost;
    private volatile boolean progressListenerBroken;
    private final Channel<String> queue;
    private final CoroutineScope scope;
    private final StringBuilder sentenceBuffer;
    private final TextToSpeechManager system;
    private final ReadAloudBoost systemBoost;
    private final int systemSessionId;
    private boolean unavailableNotified;
    private Job worker;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudPlayer$playBytes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadAloudPlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer", f = "ReadAloudPlayer.kt", i = {0, 1, 1}, l = {511, 712}, m = "playBytes", n = {"this", "this", "file"}, s = {"L$0", "L$0", "L$1"})
    static final class C17291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17291(Continuation<? super C17291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadAloudPlayer.this.playBytes(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudPlayer$speakOne$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadAloudPlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer", f = "ReadAloudPlayer.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {409, StatusLine.HTTP_MISDIRECTED_REQUEST}, m = "speakOne", n = {"this", "text", "entry", "instance", "modelEntry", "this", "entry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
    static final class C17301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C17301(Continuation<? super C17301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadAloudPlayer.this.speakOne(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudPlayer$speakViaProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadAloudPlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer", f = "ReadAloudPlayer.kt", i = {0, 0}, l = {482, 502}, m = "speakViaProvider", n = {"this", "modelEntry"}, s = {"L$0", "L$1"})
    static final class C17311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17311(Continuation<? super C17311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadAloudPlayer.this.speakViaProvider(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudPlayer$speakViaSystem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadAloudPlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer", f = "ReadAloudPlayer.kt", i = {0, 0, 2, 2, 2, 2, 2}, l = {592, 637, 653}, m = "speakViaSystem", n = {"this", "text", "this", "text", "budgetMs", "deadline", "timedOut"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0", "J$1", "I$0"})
    static final class C17321 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17321(Continuation<? super C17321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadAloudPlayer.this.speakViaSystem(null, this);
        }
    }

    public ReadAloudPlayer(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        TextToSpeechManager it = new TextToSpeechManager();
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        it.init(appContext);
        this.system = it;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.queue = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ReadAloudPlayer $this$systemSessionId_u24lambda_u241 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(((AudioManager) $this$systemSessionId_u24lambda_u241.appContext.getSystemService(AudioManager.class)).generateAudioSessionId()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.systemSessionId = RangesKt.coerceAtLeast(((Number) (Result.m13181isFailureimpl(objM13175constructorimpl) ? 0 : objM13175constructorimpl)).intValue(), 0);
        this.systemBoost = new ReadAloudBoost(this.systemSessionId);
        this.pending = new AtomicInteger(0);
        this._isSpeaking = StateFlowKt.MutableStateFlow(false);
        this.isSpeaking = FlowKt.asStateFlow(this._isSpeaking);
        ReadAloudAudioFocus.Companion companion3 = ReadAloudAudioFocus.INSTANCE;
        Context appContext2 = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext2, "appContext");
        this.focus = companion3.shared(appContext2);
        this.onFocusLost = new Function0() { // from class: com.openminis.app.speech.ReadAloudPlayer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReadAloudPlayer.onFocusLost$lambda$2(this.f$0);
            }
        };
        this.sentenceBuffer = new StringBuilder();
        this.heldForCapture = new ArrayList();
        this.linkPhrases = LazyKt.lazy(new Function0() { // from class: com.openminis.app.speech.ReadAloudPlayer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReadAloudPlayer.linkPhrases_delegate$lambda$3(this.f$0);
            }
        });
        VoiceOutputState voiceOutputState = VoiceOutputState.INSTANCE;
        Context appContext3 = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext3, "appContext");
        voiceOutputState.init(appContext3);
        VoiceOutputState.INSTANCE.registerPlayer(this);
        this.worker = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ownsCapsule() {
        return VoiceOutputState.INSTANCE.isActivePlayer(this);
    }

    public final StateFlow<Boolean> isSpeaking() {
        return this.isSpeaking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFocusLost$lambda$2(ReadAloudPlayer this$0) {
        AppLogger.INSTANCE.info(TAG, "audio focus lost — stopping read-aloud");
        this$0.stop();
        return Unit.INSTANCE;
    }

    private final VoiceTextSanitizer.LinkPhrases getLinkPhrases() {
        return (VoiceTextSanitizer.LinkPhrases) this.linkPhrases.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceTextSanitizer.LinkPhrases linkPhrases_delegate$lambda$3(ReadAloudPlayer this$0) {
        String string = this$0.appContext.getString(R.string.voice_link_to_host);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this$0.appContext.getString(R.string.voice_bare_link);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new VoiceTextSanitizer.LinkPhrases(string, string2);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudPlayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadAloudPlayer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer$1", f = "ReadAloudPlayer.kt", i = {0, 1}, l = {168, 170}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ReadAloudPlayer.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0063 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0064  */
        /* JADX WARN: Code duplicated, block: B:19:0x0072  */
        /* JADX WARN: Code duplicated, block: B:23:0x008b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x008c  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a5 A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #0 {all -> 0x0113, blocks: (B:29:0x009f, B:31:0x00a5, B:20:0x0079, B:28:0x0095), top: B:57:0x0095 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:44:0x0102  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008c -> B:59:0x008d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 320
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.speech.ReadAloudPlayer.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudPlayer$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReadAloudPlayer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ReadAloudPlayer$2", f = "ReadAloudPlayer.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReadAloudPlayer.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<Float> volume = VoiceOutputState.INSTANCE.getVolume();
                    final ReadAloudPlayer readAloudPlayer = ReadAloudPlayer.this;
                    this.label = 1;
                    if (volume.collect(new FlowCollector() { // from class: com.openminis.app.speech.ReadAloudPlayer.2.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Number) value).floatValue(), (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(float v, Continuation<? super Unit> continuation) {
                            Object objM13175constructorimpl;
                            float gain = ReadAloudBoost.INSTANCE.linearGain(v);
                            MediaPlayer $this$emit_u24lambda_u240 = readAloudPlayer.player;
                            if ($this$emit_u24lambda_u240 != null) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    $this$emit_u24lambda_u240.setVolume(gain, gain);
                                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                Result.m13174boximpl(objM13175constructorimpl);
                            }
                            ReadAloudBoost readAloudBoost = readAloudPlayer.playerBoost;
                            if (readAloudBoost != null) {
                                readAloudBoost.apply(v);
                            }
                            readAloudPlayer.systemBoost.apply(v);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void appendText(String chunk) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        if (chunk.length() == 0) {
            return;
        }
        this.sentenceBuffer.append(chunk);
        for (String sentence : extractCompleteSentences(this.sentenceBuffer)) {
            enqueue(sentence);
        }
    }

    public final void flush() {
        if (this.sentenceBuffer.length() == 0) {
            return;
        }
        for (String s : SpeechSentenceSplitter.INSTANCE.extractCompleteSentences(this.sentenceBuffer, false)) {
            enqueue(s);
        }
        String string = this.sentenceBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String tail = StringsKt.trim((CharSequence) string).toString();
        this.sentenceBuffer.setLength(0);
        if (tail.length() > 0) {
            enqueue(tail);
        }
    }

    public final void speak(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        stop();
        this.sentenceBuffer.append(text);
        flush();
    }

    public final void speakQueued(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        enqueue(text);
    }

    private final void enqueue(String raw) {
        if (VoiceOutputState.INSTANCE.getCanPlay()) {
            RecognitionState recState = SpeechRecognitionManager.INSTANCE.getState().getValue();
            if (recState == RecognitionState.RECORDING || recState == RecognitionState.STARTING) {
                AppLogger.INSTANCE.info(TAG, "enqueue dropped — mic capturing (state=" + recState + ")");
                return;
            }
            String clean = VoiceTextSanitizer.INSTANCE.sanitize(raw, getLinkPhrases());
            if (StringsKt.isBlank(clean)) {
                return;
            }
            this.pending.incrementAndGet();
            this._isSpeaking.setValue(true);
            if (ownsCapsule()) {
                VoiceOutputState.INSTANCE.isSpeaking().setValue(true);
            }
            this.queue.mo14678trySendJP2dKIU(clean);
        }
    }

    public final void suspendForCapture() {
        if (this.capturePaused) {
            return;
        }
        this.capturePaused = true;
        List held = new ArrayList();
        while (true) {
            Object r = this.queue.mo14686tryReceivePtdJZtk();
            if (!ChannelResult.m14703isSuccessimpl(r)) {
                break;
            } else {
                held.add(ChannelResult.m14699getOrThrowimpl(r));
            }
        }
        String string = this.sentenceBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String tail = StringsKt.trim((CharSequence) string).toString();
        this.sentenceBuffer.setLength(0);
        if (tail.length() > 0) {
            held.add(tail);
        }
        this.heldForCapture.addAll(held);
        Function0<Unit> function0 = this.playbackFinisher;
        if (function0 != null) {
            function0.invoke();
        }
        releasePlayer();
        this.system.stop();
        this.focus.releaseNow(this);
        this.pending.set(0);
        this._isSpeaking.setValue(false);
        if (ownsCapsule()) {
            VoiceOutputState.INSTANCE.isSpeaking().setValue(false);
            VoiceOutputState.INSTANCE.isSynthesizing().setValue(false);
        }
        AppLogger.INSTANCE.info(TAG, "suspended for mic capture — held " + this.heldForCapture.size() + " utterance(s)");
    }

    public final void resumeAfterCapture() {
        if (this.capturePaused) {
            this.capturePaused = false;
            if (this.heldForCapture.isEmpty()) {
                return;
            }
            List toSpeak = CollectionsKt.toList(this.heldForCapture);
            this.heldForCapture.clear();
            List $this$forEach$iv = toSpeak;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                enqueue(it);
            }
            AppLogger.INSTANCE.info(TAG, "resumed after mic capture — re-queued " + toSpeak.size() + " utterance(s)");
        }
    }

    public final void stop() {
        this.capturePaused = false;
        this.heldForCapture.clear();
        this.sentenceBuffer.setLength(0);
        while (ChannelResult.m14703isSuccessimpl(this.queue.mo14686tryReceivePtdJZtk())) {
        }
        Function0<Unit> function0 = this.playbackFinisher;
        if (function0 != null) {
            function0.invoke();
        }
        releasePlayer();
        this.system.stop();
        this.focus.releaseNow(this);
        this.pending.set(0);
        this._isSpeaking.setValue(false);
        if (ownsCapsule()) {
            VoiceOutputState.INSTANCE.isSpeaking().setValue(false);
            if (ownsCapsule()) {
                VoiceOutputState.INSTANCE.isSynthesizing().setValue(false);
            }
        }
    }

    public final void shutdown() {
        stop();
        Job job = this.worker;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        SendChannel.DefaultImpls.close$default(this.queue, null, 1, null);
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.system.shutdown();
        this.systemBoost.release();
        VoiceOutputState.INSTANCE.unregisterPlayer(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0162  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0197  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object speakOne(String str, Continuation<? super Unit> continuation) {
        C17301 c17301;
        Object objM13175constructorimpl;
        ReadAloudPlayer readAloudPlayer;
        String text;
        boolean z;
        Pair entry;
        Object obj;
        Object objSpeakViaSystem;
        ReadAloudPlayer readAloudPlayer2;
        Throwable it;
        boolean ok;
        Object objM13175constructorimpl2;
        Pair entry2;
        ProviderInstance instance;
        ModelEntry modelEntry;
        Object objSpeakViaProvider;
        ProviderRepository providerRepository;
        if (continuation instanceof C17301) {
            c17301 = (C17301) continuation;
            if ((c17301.label & Integer.MIN_VALUE) != 0) {
                c17301.label -= Integer.MIN_VALUE;
            } else {
                c17301 = new C17301(continuation);
            }
        } else {
            c17301 = new C17301(continuation);
        }
        C17301 c17302 = c17301;
        Object $result = c17302.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c17302.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    readAloudPlayer = this;
                    text = str;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ReadAloudPlayer $this$speakOne_u24lambda_u245 = readAloudPlayer;
                        Context context = $this$speakOne_u24lambda_u245.appContext;
                        MinisApp minisApp = context instanceof MinisApp ? (MinisApp) context : null;
                        objM13175constructorimpl2 = Result.m13175constructorimpl((minisApp == null || (providerRepository = minisApp.getProviderRepository()) == null) ? null : providerRepository.resolveVoiceOutputEntry());
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = null;
                    }
                    entry2 = (Pair) objM13175constructorimpl2;
                    if (entry2 != null) {
                        instance = (ProviderInstance) entry2.component1();
                        modelEntry = (ModelEntry) entry2.component2();
                        if (readAloudPlayer.ownsCapsule()) {
                            MutableStateFlow<String> activeModelLabel = VoiceOutputState.INSTANCE.getActiveModelLabel();
                            String displayName = modelEntry.getModel().getDisplayName();
                            if (StringsKt.isBlank(displayName)) {
                                displayName = modelEntry.getModel().getId();
                            }
                            activeModelLabel.setValue(displayName);
                        }
                        Result.Companion companion3 = Result.INSTANCE;
                        ReadAloudPlayer $this$speakOne_u24lambda_u247 = readAloudPlayer;
                        c17302.L$0 = readAloudPlayer;
                        c17302.L$1 = text;
                        c17302.L$2 = entry2;
                        c17302.L$3 = instance;
                        c17302.L$4 = modelEntry;
                        c17302.label = 1;
                        objSpeakViaProvider = $this$speakOne_u24lambda_u247.speakViaProvider(instance, modelEntry, text, c17302);
                        if (objSpeakViaProvider == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(((Boolean) objSpeakViaProvider).booleanValue()));
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it == null) {
                            z = false;
                        } else {
                            AppLogger.INSTANCE.error(TAG, "provider TTS failed (model=" + modelEntry.getModel().getId() + " vendor=" + instance.getProviderType() + "), falling back to system engine: " + it);
                            z = false;
                            objM13175constructorimpl = Boxing.boxBoolean(false);
                        }
                        ok = ((Boolean) objM13175constructorimpl).booleanValue();
                        if (ok) {
                            return Unit.INSTANCE;
                        }
                        entry = entry2;
                    } else {
                        z = false;
                        entry = entry2;
                    }
                    if (readAloudPlayer.ownsCapsule()) {
                        obj = null;
                        VoiceOutputState.INSTANCE.getActiveModelLabel().setValue(null);
                    } else {
                        obj = null;
                    }
                    c17302.L$0 = readAloudPlayer;
                    c17302.L$1 = entry;
                    c17302.L$2 = obj;
                    c17302.L$3 = obj;
                    c17302.L$4 = obj;
                    c17302.label = 2;
                    objSpeakViaSystem = readAloudPlayer.speakViaSystem(text, c17302);
                    if (objSpeakViaSystem == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    readAloudPlayer2 = readAloudPlayer;
                    if (!((Boolean) objSpeakViaSystem).booleanValue()) {
                        if (entry != null) {
                            z = true;
                        }
                        readAloudPlayer2.notifySpeechUnavailable(z);
                    }
                    return Unit.INSTANCE;
                case 1:
                    modelEntry = (ModelEntry) c17302.L$4;
                    instance = (ProviderInstance) c17302.L$3;
                    entry2 = (Pair) c17302.L$2;
                    text = (String) c17302.L$1;
                    readAloudPlayer = (ReadAloudPlayer) c17302.L$0;
                    ResultKt.throwOnFailure($result);
                    objSpeakViaProvider = $result;
                    objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(((Boolean) objSpeakViaProvider).booleanValue()));
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it == null) {
                        z = false;
                    } else {
                        AppLogger.INSTANCE.error(TAG, "provider TTS failed (model=" + modelEntry.getModel().getId() + " vendor=" + instance.getProviderType() + "), falling back to system engine: " + it);
                        z = false;
                        objM13175constructorimpl = Boxing.boxBoolean(false);
                    }
                    ok = ((Boolean) objM13175constructorimpl).booleanValue();
                    if (ok) {
                        return Unit.INSTANCE;
                    }
                    entry = entry2;
                    if (readAloudPlayer.ownsCapsule()) {
                        obj = null;
                        VoiceOutputState.INSTANCE.getActiveModelLabel().setValue(null);
                    } else {
                        obj = null;
                    }
                    c17302.L$0 = readAloudPlayer;
                    c17302.L$1 = entry;
                    c17302.L$2 = obj;
                    c17302.L$3 = obj;
                    c17302.L$4 = obj;
                    c17302.label = 2;
                    objSpeakViaSystem = readAloudPlayer.speakViaSystem(text, c17302);
                    if (objSpeakViaSystem == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    readAloudPlayer2 = readAloudPlayer;
                    if (!((Boolean) objSpeakViaSystem).booleanValue()) {
                        if (entry != null) {
                            z = true;
                        }
                        readAloudPlayer2.notifySpeechUnavailable(z);
                    }
                    return Unit.INSTANCE;
                case 2:
                    entry = (Pair) c17302.L$1;
                    readAloudPlayer2 = (ReadAloudPlayer) c17302.L$0;
                    ResultKt.throwOnFailure($result);
                    objSpeakViaSystem = $result;
                    z = false;
                    if (!((Boolean) objSpeakViaSystem).booleanValue()) {
                        if (entry != null) {
                            z = true;
                        }
                        readAloudPlayer2.notifySpeechUnavailable(z);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
    }

    private final void notifySpeechUnavailable(boolean providerConfigured) {
        AppLogger.INSTANCE.error(TAG, "read-aloud produced NO audio: providerConfigured=" + providerConfigured + " systemEngine=" + (this.system.getInitFailed() ? "init-failed" : "unavailable"));
        if (this.unavailableNotified) {
            return;
        }
        this.unavailableNotified = true;
        Toast.makeText(this.appContext, this.appContext.getString(R.string.read_aloud_unavailable), 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object speakViaProvider(ProviderInstance instance, ModelEntry modelEntry, String text, Continuation<? super Boolean> continuation) {
        C17311 c17311;
        ProviderRepository repo;
        Object objWithContext;
        ModelEntry modelEntry2;
        ReadAloudPlayer readAloudPlayer;
        byte[] data;
        boolean z;
        if (continuation instanceof C17311) {
            c17311 = (C17311) continuation;
            if ((c17311.label & Integer.MIN_VALUE) != 0) {
                c17311.label -= Integer.MIN_VALUE;
            } else {
                c17311 = new C17311(continuation);
            }
        } else {
            c17311 = new C17311(continuation);
        }
        Object $result = c17311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c17311.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context context = this.appContext;
                    MinisApp minisApp = context instanceof MinisApp ? (MinisApp) context : null;
                    if (minisApp != null) {
                        MinisApp it = minisApp;
                        if (!it.subsystemsReady()) {
                            minisApp = null;
                        }
                        if (minisApp != null && (repo = minisApp.getProviderRepository()) != null) {
                            String apiKey = repo.loadApiKey(instance.getId());
                            if (apiKey == null) {
                                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                boolBoxBoolean.booleanValue();
                                AppLogger.INSTANCE.error(TAG, "provider TTS skipped: no API key for " + instance.getId());
                                return boolBoxBoolean;
                            }
                            VoiceProvider voice = VoiceProviderFactory.INSTANCE.make(instance, apiKey);
                            if (voice == null) {
                                Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                                boolBoxBoolean2.booleanValue();
                                AppLogger.INSTANCE.error(TAG, "provider TTS skipped: no voice adapter for " + instance.getProviderType() + "/" + instance.getCustomBaseURL());
                                return boolBoxBoolean2;
                            }
                            if (!voice.getSupportsVoiceOutput()) {
                                AppLogger.INSTANCE.error(TAG, "provider TTS skipped: " + voice.getClass().getSimpleName() + " does not support output");
                                return Boxing.boxBoolean(false);
                            }
                            if (ownsCapsule()) {
                                VoiceOutputState.INSTANCE.isSynthesizing().setValue(Boxing.boxBoolean(true));
                            }
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            ReadAloudPlayer$speakViaProvider$data$1 readAloudPlayer$speakViaProvider$data$1 = new ReadAloudPlayer$speakViaProvider$data$1(voice, text, modelEntry, null);
                            c17311.L$0 = this;
                            c17311.L$1 = modelEntry;
                            c17311.label = 1;
                            objWithContext = BuildersKt.withContext(io2, readAloudPlayer$speakViaProvider$data$1, c17311);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            modelEntry2 = modelEntry;
                            readAloudPlayer = this;
                            data = (byte[]) objWithContext;
                            VoiceOutputState.INSTANCE.isSynthesizing().setValue(Boxing.boxBoolean(false));
                            if (data.length == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                AppLogger.INSTANCE.error(TAG, "provider TTS returned empty audio (model=" + modelEntry2.getModel().getId() + ")");
                                return Boxing.boxBoolean(false);
                            }
                            c17311.L$0 = null;
                            c17311.L$1 = null;
                            c17311.label = 2;
                            if (readAloudPlayer.playBytes(data, c17311) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Boxing.boxBoolean(true);
                        }
                    }
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(false);
                    boolBoxBoolean3.booleanValue();
                    AppLogger.INSTANCE.error(TAG, "provider TTS skipped: repository unavailable");
                    return boolBoxBoolean3;
                case 1:
                    modelEntry2 = (ModelEntry) c17311.L$1;
                    readAloudPlayer = (ReadAloudPlayer) c17311.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    data = (byte[]) objWithContext;
                    VoiceOutputState.INSTANCE.isSynthesizing().setValue(Boxing.boxBoolean(false));
                    if (data.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        AppLogger.INSTANCE.error(TAG, "provider TTS returned empty audio (model=" + modelEntry2.getModel().getId() + ")");
                        return Boxing.boxBoolean(false);
                    }
                    c17311.L$0 = null;
                    c17311.L$1 = null;
                    c17311.label = 2;
                    if (readAloudPlayer.playBytes(data, c17311) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Boxing.boxBoolean(true);
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Boxing.boxBoolean(true);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            VoiceOutputState.INSTANCE.isSynthesizing().setValue(Boxing.boxBoolean(false));
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x012c  */
    /* JADX WARN: Code duplicated, block: B:23:0x012e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0159 A[Catch: all -> 0x0188, TryCatch #1 {all -> 0x0188, blocks: (B:19:0x00a9, B:29:0x0153, B:31:0x0159, B:32:0x0180, B:28:0x0149, B:25:0x0132), top: B:49:0x00a9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0199  */
    /* JADX WARN: Code duplicated, block: B:41:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:43:0x01d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object playBytes(byte[] data, Continuation<? super Unit> continuation) {
        C17291 c17291;
        final ReadAloudPlayer readAloudPlayer;
        Object obj;
        final CancellableContinuationImpl cont;
        MediaPlayer mp;
        final Ref.BooleanRef resumed;
        Object objM13175constructorimpl;
        Throwable it;
        Object result;
        float speed;
        boolean z;
        Object objM13175constructorimpl2;
        Throwable it2;
        if (continuation instanceof C17291) {
            c17291 = (C17291) continuation;
            if ((c17291.label & Integer.MIN_VALUE) != 0) {
                c17291.label -= Integer.MIN_VALUE;
            } else {
                c17291 = new C17291(continuation);
            }
        } else {
            c17291 = new C17291(continuation);
        }
        C17291 c17292 = c17291;
        Object $result = c17292.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17292.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ReadAloudPlayer$playBytes$file$1 readAloudPlayer$playBytes$file$1 = new ReadAloudPlayer$playBytes$file$1(this, data, null);
                c17292.L$0 = this;
                c17292.label = 1;
                Object objWithContext = BuildersKt.withContext(io2, readAloudPlayer$playBytes$file$1, c17292);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                readAloudPlayer = this;
                obj = objWithContext;
                File file = (File) obj;
                c17292.L$0 = readAloudPlayer;
                c17292.L$1 = file;
                c17292.label = 2;
                C17291 uCont$iv = c17292;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                cont = cancellable$iv;
                mp = new MediaPlayer();
                readAloudPlayer.player = mp;
                resumed = new Ref.BooleanRef();
                readAloudPlayer.playbackFinisher = new ReadAloudPlayer$playBytes$2$1(resumed, readAloudPlayer, cont);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ReadAloudPlayer $this$playBytes_u24lambda_u2418_u24lambda_u2416 = readAloudPlayer;
                    mp.setAudioAttributes(ReadAloudAudioFocus.INSTANCE.getATTRIBUTES());
                    mp.setDataSource(file.getAbsolutePath());
                    mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.speech.ReadAloudPlayer$playBytes$2$2$1
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer it3) {
                            ReadAloudPlayer.playBytes$lambda$18$finish(resumed, readAloudPlayer, cont);
                        }
                    });
                    mp.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.openminis.app.speech.ReadAloudPlayer$playBytes$2$2$2
                        @Override // android.media.MediaPlayer.OnErrorListener
                        public final boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
                            AppLogger.INSTANCE.error("ReadAloud", "MediaPlayer error what=" + what + " extra=" + extra);
                            ReadAloudPlayer.playBytes$lambda$18$finish(resumed, readAloudPlayer, cont);
                            return true;
                        }
                    });
                    mp.prepare();
                    float volume = VoiceOutputState.INSTANCE.getVolume().getValue().floatValue();
                    float gain = ReadAloudBoost.INSTANCE.linearGain(volume);
                    mp.setVolume(gain, gain);
                    ReadAloudBoost it3 = new ReadAloudBoost(mp.getAudioSessionId());
                    it3.apply(volume);
                    $this$playBytes_u24lambda_u2418_u24lambda_u2416.playerBoost = it3;
                    $this$playBytes_u24lambda_u2418_u24lambda_u2416.logVolume("provider", volume);
                    $this$playBytes_u24lambda_u2418_u24lambda_u2416.focus.acquire(readAloudPlayer, $this$playBytes_u24lambda_u2418_u24lambda_u2416.onFocusLost);
                    mp.start();
                    speed = VoiceOutputState.INSTANCE.getSpeed().getValue().floatValue();
                    if (speed == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            mp.setPlaybackParams(mp.getPlaybackParams().setSpeed(speed));
                            objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                        if (it2 != null) {
                            AppLogger.INSTANCE.error(TAG, "playback speed " + speed + " rejected by this ROM's MediaPlayer, playing at 1×: " + it2);
                        }
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    break;
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    AppLogger.INSTANCE.error(TAG, "MediaPlayer setup failed: " + it);
                    playBytes$lambda$18$finish(resumed, readAloudPlayer, cont);
                }
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.speech.ReadAloudPlayer$playBytes$2$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th3) {
                        invoke2(th3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it4) {
                        this.this$0.releasePlayer();
                    }
                });
                result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(c17292);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                ReadAloudPlayer readAloudPlayer2 = (ReadAloudPlayer) c17292.L$0;
                ResultKt.throwOnFailure($result);
                readAloudPlayer = readAloudPlayer2;
                obj = $result;
                File file2 = (File) obj;
                c17292.L$0 = readAloudPlayer;
                c17292.L$1 = file2;
                c17292.label = 2;
                C17291 uCont$iv2 = c17292;
                CancellableContinuationImpl cancellable$iv2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv2), 1);
                cancellable$iv2.initCancellability();
                cont = cancellable$iv2;
                mp = new MediaPlayer();
                readAloudPlayer.player = mp;
                resumed = new Ref.BooleanRef();
                readAloudPlayer.playbackFinisher = new ReadAloudPlayer$playBytes$2$1(resumed, readAloudPlayer, cont);
                Result.Companion companion5 = Result.INSTANCE;
                ReadAloudPlayer $this$playBytes_u24lambda_u2418_u24lambda_u2417 = readAloudPlayer;
                mp.setAudioAttributes(ReadAloudAudioFocus.INSTANCE.getATTRIBUTES());
                mp.setDataSource(file2.getAbsolutePath());
                mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.speech.ReadAloudPlayer$playBytes$2$2$1
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer it4) {
                        ReadAloudPlayer.playBytes$lambda$18$finish(resumed, readAloudPlayer, cont);
                    }
                });
                mp.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.openminis.app.speech.ReadAloudPlayer$playBytes$2$2$2
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
                        AppLogger.INSTANCE.error("ReadAloud", "MediaPlayer error what=" + what + " extra=" + extra);
                        ReadAloudPlayer.playBytes$lambda$18$finish(resumed, readAloudPlayer, cont);
                        return true;
                    }
                });
                mp.prepare();
                float volume2 = VoiceOutputState.INSTANCE.getVolume().getValue().floatValue();
                float gain2 = ReadAloudBoost.INSTANCE.linearGain(volume2);
                mp.setVolume(gain2, gain2);
                ReadAloudBoost it4 = new ReadAloudBoost(mp.getAudioSessionId());
                it4.apply(volume2);
                $this$playBytes_u24lambda_u2418_u24lambda_u2417.playerBoost = it4;
                $this$playBytes_u24lambda_u2418_u24lambda_u2417.logVolume("provider", volume2);
                $this$playBytes_u24lambda_u2418_u24lambda_u2417.focus.acquire(readAloudPlayer, $this$playBytes_u24lambda_u2418_u24lambda_u2417.onFocusLost);
                mp.start();
                speed = VoiceOutputState.INSTANCE.getSpeed().getValue().floatValue();
                if (speed == 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    Result.Companion companion6 = Result.INSTANCE;
                    mp.setPlaybackParams(mp.getPlaybackParams().setSpeed(speed));
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                    it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                    if (it2 != null) {
                        AppLogger.INSTANCE.error(TAG, "playback speed " + speed + " rejected by this ROM's MediaPlayer, playing at 1×: " + it2);
                    }
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    AppLogger.INSTANCE.error(TAG, "MediaPlayer setup failed: " + it);
                    playBytes$lambda$18$finish(resumed, readAloudPlayer, cont);
                }
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.speech.ReadAloudPlayer$playBytes$2$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th3) {
                        invoke2(th3);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it5) {
                        this.this$0.releasePlayer();
                    }
                });
                result = cancellable$iv2.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(c17292);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playBytes$lambda$18$finish(Ref.BooleanRef resumed, ReadAloudPlayer this$0, CancellableContinuation<? super Unit> cancellableContinuation) {
        if (resumed.element) {
            return;
        }
        resumed.element = true;
        this$0.playbackFinisher = null;
        this$0.releasePlayer();
        if (cancellableContinuation.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x015e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0166  */
    /* JADX WARN: Code duplicated, block: B:43:0x0197  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01aa -> B:46:0x01ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object speakViaSystem(java.lang.String r19, kotlin.coroutines.Continuation<? super java.lang.Boolean> r20) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.speech.ReadAloudPlayer.speakViaSystem(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final long estimatedSpeechMs(String text) {
        return RangesKt.coerceIn((((long) text.length()) * 90) + 400, 600L, 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logVolume(String path, float volume) {
        if (Intrinsics.areEqual(this.lastVolumeLog, TuplesKt.to(path, Float.valueOf(volume)))) {
            return;
        }
        this.lastVolumeLog = TuplesKt.to(path, Float.valueOf(volume));
        AppLogger.INSTANCE.info(TAG, "read-aloud volume=" + volume + " path=" + path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releasePlayer() {
        Object objM13175constructorimpl;
        ReadAloudBoost readAloudBoost = this.playerBoost;
        if (readAloudBoost != null) {
            readAloudBoost.release();
        }
        this.playerBoost = null;
        MediaPlayer $this$releasePlayer_u24lambda_u2419 = this.player;
        if ($this$releasePlayer_u24lambda_u2419 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                if ($this$releasePlayer_u24lambda_u2419.isPlaying()) {
                    $this$releasePlayer_u24lambda_u2419.stop();
                }
                $this$releasePlayer_u24lambda_u2419.release();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.player = null;
    }

    private final List<String> extractCompleteSentences(StringBuilder buffer) {
        return SpeechSentenceSplitter.extractCompleteSentences$default(SpeechSentenceSplitter.INSTANCE, buffer, false, 2, null);
    }
}
