package com.openminis.app.speech;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.MinisApp;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.voice.VoiceProvider;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0002]^B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u00108\u001a\u0004\u0018\u000109H\u0002J\b\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020;H\u0016J\u0018\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020@H\u0017J:\u0010A\u001a\u00020;2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010B\u001a\u0002092\u0018\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207050\u00122\u0006\u0010?\u001a\u00020@H\u0002JH\u0010D\u001a\u00020;2\u0006\u0010E\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010B\u001a\u0002092\u0018\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207050\u00122\u0006\u0010?\u001a\u00020@H\u0082@¢\u0006\u0002\u0010FJP\u0010G\u001a\u00020;2\u0006\u0010E\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010B\u001a\u0002092\u0018\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207050\u00122\u0006\u0010?\u001a\u00020@2\u0006\u0010H\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010IJ \u0010J\u001a\u00020;2\u0006\u0010E\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020@H\u0002J\b\u0010K\u001a\u00020;H\u0002J\n\u0010L\u001a\u0004\u0018\u00010MH\u0002J\u0018\u0010N\u001a\u0004\u0018\u00010\u00072\u0006\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u0007J \u0010Q\u001a\u00020;2\u0006\u0010E\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020@H\u0016J\b\u0010R\u001a\u00020;H\u0002J\b\u0010S\u001a\u00020;H\u0002J\u000e\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020\rJ\b\u0010V\u001a\u00020;H\u0016J\b\u0010W\u001a\u00020;H\u0016J\u0018\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\\H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010/\u001a\u000200¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u000e\u00103\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R \u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207050\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/openminis/app/speech/ProviderSpeechRecognitionEngine;", "Lcom/openminis/app/speech/SpeechRecognitionEngine;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "id", "", "getId", "()Ljava/lang/String;", "displayName", "getDisplayName", "supportsPartialResults", "", "getSupportsPartialResults", "()Z", "isAvailable", "supportedLocales", "", "Ljava/util/Locale;", "getSupportedLocales", "()Ljava/util/List;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "captureJob", "Lkotlinx/coroutines/Job;", "transcribeJob", "pendingSegments", "", "", "holdFlushJob", "recording", "Ljava/util/concurrent/atomic/AtomicBoolean;", RemoteStatus.CANCELLED, "degraded", "takeGeneration", "Ljava/util/concurrent/atomic/AtomicInteger;", "systemReplayGeneration", "detector", "Lcom/openminis/app/speech/VoiceActivityDetector;", "vadSession", "Lcom/openminis/app/speech/ProviderSpeechRecognitionEngine$VadSession;", "useVad", "getUseVad", "setUseVad", "(Z)V", "stickyEntryId", "asrAttempts", "Lcom/openminis/app/speech/SkippableAsrAttempts;", "getAsrAttempts", "()Lcom/openminis/app/speech/SkippableAsrAttempts;", "systemAsrPinned", "currentCandidates", "Lkotlin/Pair;", "Lcom/openminis/app/data/model/ProviderInstance;", "Lcom/openminis/app/data/model/ModelEntry;", "repository", "Lcom/openminis/app/data/repository/ProviderRepository;", "markDegraded", "", "clearDegraded", RootControl.KEY_START, "locale", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", "startVadCapture", "repo", "candidates", "transcribeSegment", "wav", "([BLjava/util/Locale;Lcom/openminis/app/data/repository/ProviderRepository;Ljava/util/List;Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcribeAndDeliver", "logEvents", "([BLjava/util/Locale;Lcom/openminis/app/data/repository/ProviderRepository;Ljava/util/List;Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcribeWithSystem", "supersedeTake", "systemEngine", "Lcom/openminis/app/speech/SystemSpeechRecognitionEngine;", "skipStalledTranscription", "systemName", "genericName", "transcribeRetained", "stopVad", "flushVadOnManualStop", "setBackgrounded", "backgrounded", "stop", "cancel", "rmsDb", "", "buf", "len", "", "Companion", "VadSession", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderSpeechRecognitionEngine implements SpeechRecognitionEngine {
    public static final long ASR_STALL_THRESHOLD_MS = 5000;
    private static final int CLOUD_MAX_SEGMENT_SECONDS = 300;
    private static final long HOLD_FLUSH_MS = 5000;
    private static final int MAX_RECORD_SECONDS = 60;
    private static final float MIN_SEGMENT_SECONDS = 2.0f;
    private static final int SAMPLE_RATE = 16000;
    private static final String SYSTEM_NEXT = "__system_asr__";
    private static final String TAG = "ProviderASR";
    private static final float TOO_SHORT_TOAST_FLOOR = 0.3f;
    private final Context appContext;
    private final SkippableAsrAttempts asrAttempts;
    private final AtomicBoolean cancelled;
    private Job captureJob;
    private volatile List<Pair<ProviderInstance, ModelEntry>> currentCandidates;
    private boolean degraded;
    private volatile VoiceActivityDetector detector;
    private final String displayName;
    private Job holdFlushJob;
    private final String id;
    private final List<byte[]> pendingSegments;
    private final AtomicBoolean recording;
    private final CoroutineScope scope;
    private volatile String stickyEntryId;
    private final List<Locale> supportedLocales;
    private final boolean supportsPartialResults;
    private volatile boolean systemAsrPinned;
    private final AtomicInteger systemReplayGeneration;
    private final AtomicInteger takeGeneration;
    private Job transcribeJob;
    private volatile boolean useVad;
    private volatile VadSession vadSession;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.speech.ProviderSpeechRecognitionEngine$transcribeAndDeliver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine", f = "ProviderSpeechRecognitionEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {558}, m = "transcribeAndDeliver", n = {"this", "wav", "locale", "repo", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ordered", "entry", "logEvents", "systemAvailable", "userSkipped", "i", "tryStartedMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "Z$0", "I$0", "I$1", "I$3", "J$0"})
    static final class C17261 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C17261(Continuation<? super C17261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderSpeechRecognitionEngine.this.transcribeAndDeliver(null, null, null, null, null, false, this);
        }
    }

    public ProviderSpeechRecognitionEngine(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.id = "provider";
        this.displayName = "Provider transcription";
        this.supportedLocales = CollectionsKt.emptyList();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.pendingSegments = new ArrayList();
        this.recording = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        this.takeGeneration = new AtomicInteger(0);
        this.systemReplayGeneration = new AtomicInteger(-1);
        this.useVad = true;
        SkippableAsrAttempts a = new SkippableAsrAttempts(5000L, null, 2, null);
        a.setLog(new Function1() { // from class: com.openminis.app.speech.ProviderSpeechRecognitionEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderSpeechRecognitionEngine.asrAttempts$lambda$1$lambda$0((String) obj);
            }
        });
        this.asrAttempts = a;
        this.currentCandidates = CollectionsKt.emptyList();
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public String getId() {
        return this.id;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public boolean getSupportsPartialResults() {
        return this.supportsPartialResults;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public boolean isAvailable() {
        if (!this.degraded) {
            ProviderRepository providerRepositoryRepository = repository();
            if ((providerRepositoryRepository != null ? providerRepositoryRepository.resolveVoiceInputEntry() : null) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public List<Locale> getSupportedLocales() {
        return this.supportedLocales;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/ProviderSpeechRecognitionEngine$VadSession;", "", "locale", "Ljava/util/Locale;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "candidates", "", "Lkotlin/Pair;", "Lcom/openminis/app/data/model/ProviderInstance;", "Lcom/openminis/app/data/model/ModelEntry;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", "<init>", "(Ljava/util/Locale;Lcom/openminis/app/data/repository/ProviderRepository;Ljava/util/List;Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;)V", "getLocale", "()Ljava/util/Locale;", "getRepo", "()Lcom/openminis/app/data/repository/ProviderRepository;", "getCandidates", "()Ljava/util/List;", "getListener", "()Lcom/openminis/app/speech/SpeechRecognitionEngine$Listener;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class VadSession {
        private final List<Pair<ProviderInstance, ModelEntry>> candidates;
        private final SpeechRecognitionEngine.Listener listener;
        private final Locale locale;
        private final ProviderRepository repo;

        public VadSession(Locale locale, ProviderRepository repo, List<Pair<ProviderInstance, ModelEntry>> candidates, SpeechRecognitionEngine.Listener listener) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(repo, "repo");
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.locale = locale;
            this.repo = repo;
            this.candidates = candidates;
            this.listener = listener;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final ProviderRepository getRepo() {
            return this.repo;
        }

        public final List<Pair<ProviderInstance, ModelEntry>> getCandidates() {
            return this.candidates;
        }

        public final SpeechRecognitionEngine.Listener getListener() {
            return this.listener;
        }
    }

    public final boolean getUseVad() {
        return this.useVad;
    }

    public final void setUseVad(boolean z) {
        this.useVad = z;
    }

    public final SkippableAsrAttempts getAsrAttempts() {
        return this.asrAttempts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit asrAttempts$lambda$1$lambda$0(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.i(TAG, msg);
        VoicePipelineLog.INSTANCE.event("engine.asr.stall", TuplesKt.to(NotificationCompat.CATEGORY_MESSAGE, StringsKt.take(msg, 80)));
        return Unit.INSTANCE;
    }

    private final ProviderRepository repository() {
        Context applicationContext = this.appContext.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
        if (minisApp == null) {
            return null;
        }
        MinisApp it = minisApp;
        if (!it.subsystemsReady()) {
            minisApp = null;
        }
        if (minisApp != null) {
            return minisApp.getProviderRepository();
        }
        return null;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void markDegraded() {
        this.degraded = true;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void clearDegraded() {
        this.degraded = false;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void start(Locale locale, SpeechRecognitionEngine.Listener listener) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ProviderRepository repo = repository();
        List<Pair<ProviderInstance, ModelEntry>> listResolveVoiceInputCandidates = repo != null ? repo.resolveVoiceInputCandidates(Random.INSTANCE.nextInt(Integer.MAX_VALUE)) : null;
        if (listResolveVoiceInputCandidates == null) {
            listResolveVoiceInputCandidates = CollectionsKt.emptyList();
        }
        List<Pair<ProviderInstance, ModelEntry>> list = listResolveVoiceInputCandidates;
        this.systemAsrPinned = false;
        this.currentCandidates = list;
        if (repo == null || list.isEmpty()) {
            listener.onError(RecognitionError.OEM_NO_SERVICE, "No provider voice-input model configured. Add an ASR model to the Voice Input group.");
            return;
        }
        if (this.recording.getAndSet(true)) {
            listener.onError(RecognitionError.RECOGNIZER_BUSY, "A capture is already in flight.");
            return;
        }
        supersedeTake();
        this.cancelled.set(false);
        this.pendingSegments.clear();
        Job job = this.holdFlushJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.holdFlushJob = null;
        if (!this.useVad) {
            this.captureJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17251(listener, list, locale, repo, null), 3, null);
        } else {
            startVadCapture(locale, repo, list, listener);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ProviderSpeechRecognitionEngine$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine$start$1", f = "ProviderSpeechRecognitionEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Pair<ProviderInstance, ModelEntry>> $candidates;
        final /* synthetic */ SpeechRecognitionEngine.Listener $listener;
        final /* synthetic */ Locale $locale;
        final /* synthetic */ ProviderRepository $repo;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17251(SpeechRecognitionEngine.Listener listener, List<Pair<ProviderInstance, ModelEntry>> list, Locale locale, ProviderRepository providerRepository, Continuation<? super C17251> continuation) {
            super(2, continuation);
            this.$listener = listener;
            this.$candidates = list;
            this.$locale = locale;
            this.$repo = providerRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17251 c17251 = ProviderSpeechRecognitionEngine.this.new C17251(this.$listener, this.$candidates, this.$locale, this.$repo, continuation);
            c17251.L$0 = obj;
            return c17251;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    int minBuf = AudioRecord.getMinBufferSize(16000, 16, 2);
                    if (minBuf <= 0) {
                        ProviderSpeechRecognitionEngine.this.recording.set(false);
                        this.$listener.onError(RecognitionError.AUDIO_ERROR, "AudioRecord unsupported buffer size.");
                        return Unit.INSTANCE;
                    }
                    try {
                        AudioRecord recorder = new AudioRecord(1, 16000, 16, 2, minBuf * 4);
                        if (recorder.getState() != 1) {
                            recorder.release();
                            ProviderSpeechRecognitionEngine.this.recording.set(false);
                            this.$listener.onError(MicInUse.captureFailure$default(MicInUse.INSTANCE, ProviderSpeechRecognitionEngine.this.appContext, null, 2, null), "AudioRecord not initialized.");
                            return Unit.INSTANCE;
                        }
                        ByteArrayOutputStream pcm = new ByteArrayOutputStream();
                        byte[] buf = new byte[minBuf];
                        try {
                            try {
                                recorder.startRecording();
                                this.$listener.onReadyForSpeech();
                                long nextSilenceCheckAtMs = System.currentTimeMillis() + 400;
                                while (ProviderSpeechRecognitionEngine.this.recording.get() && pcm.size() < 1920000) {
                                    long now = System.currentTimeMillis();
                                    if (now >= nextSilenceCheckAtMs) {
                                        long nextSilenceCheckAtMs2 = 1000 + now;
                                        if (MicInUse.INSTANCE.isSilenced(ProviderSpeechRecognitionEngine.this.appContext, recorder.getAudioSessionId())) {
                                            ProviderSpeechRecognitionEngine.this.recording.set(false);
                                            this.$listener.onError(RecognitionError.MIC_IN_USE, "Recording silenced by the system");
                                            Unit unit = Unit.INSTANCE;
                                            try {
                                                Result.Companion companion = Result.INSTANCE;
                                                recorder.stop();
                                                Result.m13175constructorimpl(Unit.INSTANCE);
                                                break;
                                            } catch (Throwable th) {
                                                Result.Companion companion2 = Result.INSTANCE;
                                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            }
                                            recorder.release();
                                            return unit;
                                        }
                                        nextSilenceCheckAtMs = nextSilenceCheckAtMs2;
                                    }
                                    int n = recorder.read(buf, 0, buf.length);
                                    if (n > 0) {
                                        pcm.write(buf, 0, n);
                                        this.$listener.onRmsDb(ProviderSpeechRecognitionEngine.this.rmsDb(buf, n));
                                    }
                                }
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    recorder.stop();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    break;
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                }
                                recorder.release();
                                if (ProviderSpeechRecognitionEngine.this.cancelled.get()) {
                                    VoicePipelineLog.INSTANCE.event("engine.capture.cancelled", new Pair[0]);
                                    return Unit.INSTANCE;
                                }
                                byte[] audio = pcm.toByteArray();
                                VoicePipelineLog.INSTANCE.event("engine.capture.end", TuplesKt.to("bytes", Boxing.boxInt(audio.length)));
                                Intrinsics.checkNotNull(audio);
                                if (audio.length == 0) {
                                    this.$listener.onError(RecognitionError.NO_MATCH, "No audio captured.");
                                    return Unit.INSTANCE;
                                }
                                ProviderSpeechRecognitionEngine.this.transcribeJob = BuildersKt__Builders_commonKt.launch$default(ProviderSpeechRecognitionEngine.this.scope, null, null, new AnonymousClass2(this.$candidates, audio, ProviderSpeechRecognitionEngine.this, this.$locale, this.$repo, this.$listener, null), 3, null);
                                return Unit.INSTANCE;
                            } catch (Throwable th3) {
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    recorder.stop();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    break;
                                } catch (Throwable th4) {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th4));
                                }
                                recorder.release();
                                throw th3;
                            }
                        } catch (Exception e) {
                            Log.e(ProviderSpeechRecognitionEngine.TAG, "capture failed: " + e.getMessage(), e);
                            ProviderSpeechRecognitionEngine.this.recording.set(false);
                            this.$listener.onError(MicInUse.INSTANCE.captureFailure(ProviderSpeechRecognitionEngine.this.appContext, Boxing.boxInt(recorder.getAudioSessionId())), e.getMessage());
                            Unit unit2 = Unit.INSTANCE;
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                recorder.stop();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th5) {
                                Result.Companion companion8 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th5));
                            }
                            recorder.release();
                            return unit2;
                        }
                    } catch (Exception e2) {
                        ProviderSpeechRecognitionEngine.this.recording.set(false);
                        this.$listener.onError(MicInUse.captureFailure$default(MicInUse.INSTANCE, ProviderSpeechRecognitionEngine.this.appContext, null, 2, null), "AudioRecord init failed: " + e2.getMessage());
                        return Unit.INSTANCE;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.speech.ProviderSpeechRecognitionEngine$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine$start$1$2", f = "ProviderSpeechRecognitionEngine.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ byte[] $audio;
            final /* synthetic */ List<Pair<ProviderInstance, ModelEntry>> $candidates;
            final /* synthetic */ SpeechRecognitionEngine.Listener $listener;
            final /* synthetic */ Locale $locale;
            final /* synthetic */ ProviderRepository $repo;
            int label;
            final /* synthetic */ ProviderSpeechRecognitionEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(List<Pair<ProviderInstance, ModelEntry>> list, byte[] bArr, ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine, Locale locale, ProviderRepository providerRepository, SpeechRecognitionEngine.Listener listener, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$candidates = list;
                this.$audio = bArr;
                this.this$0 = providerSpeechRecognitionEngine;
                this.$locale = locale;
                this.$repo = providerRepository;
                this.$listener = listener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$candidates, this.$audio, this.this$0, this.$locale, this.$repo, this.$listener, continuation);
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
                        VoicePipelineLog.INSTANCE.event("engine.transcribe.begin", TuplesKt.to("candidates", Boxing.boxInt(this.$candidates.size())));
                        VoiceProvider.Companion companion = VoiceProvider.INSTANCE;
                        byte[] bArr = this.$audio;
                        Intrinsics.checkNotNull(bArr);
                        byte[] wav = companion.wrapPcm16InWav(bArr, 16000);
                        this.label = 1;
                        if (this.this$0.transcribeAndDeliver(wav, this.$locale, this.$repo, this.$candidates, this.$listener, true, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
    }

    private final void startVadCapture(final Locale locale, final ProviderRepository repo, final List<Pair<ProviderInstance, ModelEntry>> candidates, final SpeechRecognitionEngine.Listener listener) {
        VoiceActivityDetector det = new VoiceActivityDetector(this.appContext, new VoiceActivityListener() { // from class: com.openminis.app.speech.ProviderSpeechRecognitionEngine$startVadCapture$det$1
            @Override // com.openminis.app.speech.VoiceActivityListener
            public void onVoiceStart() {
                Log.i("ProviderASR", "[vad] speech start");
            }

            @Override // com.openminis.app.speech.VoiceActivityListener
            public void onLevel(float level) {
                listener.onRmsDb(12.0f * level);
            }

            @Override // com.openminis.app.speech.VoiceActivityListener
            public void onVoiceEnd(byte[] wav, SegmentEndReason reason, float spokenSeconds) {
                Intrinsics.checkNotNullParameter(wav, "wav");
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (this.cancelled.get()) {
                    return;
                }
                this.pendingSegments.add(wav);
                float heldSeconds = WavSegmentMerger.totalSeconds$default(WavSegmentMerger.INSTANCE, this.pendingSegments, 0, 2, null);
                if (reason != SegmentEndReason.SILENCE_DETECTED || heldSeconds >= 2.0f) {
                    Job job = this.holdFlushJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.holdFlushJob = null;
                    byte[] bArrMerge = WavSegmentMerger.INSTANCE.merge(this.pendingSegments);
                    byte[] merged = bArrMerge == null ? wav : bArrMerge;
                    if (this.pendingSegments.size() > 1) {
                        int size = this.pendingSegments.size();
                        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(heldSeconds)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        Log.i("ProviderASR", "[vad] merged " + size + " segments → " + str + "s");
                    }
                    this.pendingSegments.clear();
                    if (reason == SegmentEndReason.SILENCE_DETECTED) {
                        this.vadSession = null;
                        this.stopVad();
                    }
                    this.transcribeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$2(this, merged, locale, repo, candidates, listener, null), 3, null);
                    return;
                }
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(spokenSeconds)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(heldSeconds)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                Log.i("ProviderASR", "[vad] holding " + str2 + "s segment (total " + str3 + "s < 2.0s)");
                Job job2 = this.holdFlushJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                this.holdFlushJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProviderSpeechRecognitionEngine$startVadCapture$det$1$onVoiceEnd$1(this, listener, null), 3, null);
            }

            @Override // com.openminis.app.speech.VoiceActivityListener
            public void onSessionLimit(SessionLimit limit) {
                Intrinsics.checkNotNullParameter(limit, "limit");
                Log.i("ProviderASR", "[vad] session limit " + limit + " — stopping");
                VoicePipelineLog.INSTANCE.event("engine.sessionLimit", TuplesKt.to("limit", limit.name()));
                this.stopVad();
                this.flushVadOnManualStop();
            }

            @Override // com.openminis.app.speech.VoiceActivityListener
            public void onCaptureError(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.stopVad();
                this.recording.set(false);
                listener.onError(RecognitionError.AUDIO_ERROR, message);
            }

            @Override // com.openminis.app.speech.VoiceActivityListener
            public void onMicInUse(String detail) {
                Intrinsics.checkNotNullParameter(detail, "detail");
                Log.w("ProviderASR", "[vad] microphone in use by another app: " + detail);
                this.stopVad();
                this.recording.set(false);
                listener.onError(RecognitionError.MIC_IN_USE, detail);
            }
        });
        det.setMaxSegmentSeconds(300);
        String err = det.start();
        if (err != null) {
            this.recording.set(false);
            listener.onError(MicInUse.captureFailure$default(MicInUse.INSTANCE, this.appContext, null, 2, null), err);
        } else {
            this.detector = det;
            this.vadSession = new VadSession(locale, repo, candidates, listener);
            listener.onReadyForSpeech();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object transcribeSegment(byte[] wav, Locale locale, ProviderRepository repo, List<Pair<ProviderInstance, ModelEntry>> list, SpeechRecognitionEngine.Listener listener, Continuation<? super Unit> continuation) {
        Object objTranscribeAndDeliver = transcribeAndDeliver(wav, locale, repo, list, listener, false, continuation);
        return objTranscribeAndDeliver == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTranscribeAndDeliver : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x033a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0375  */
    /* JADX WARN: Code duplicated, block: B:117:0x039e  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b6 A[Catch: Exception -> 0x0444, Skipped -> 0x045f, CancellationException -> 0x0475, TRY_LEAVE, TryCatch #25 {CancellationException -> 0x0475, blocks: (B:105:0x0345, B:111:0x0379, B:118:0x03a2, B:120:0x03b6, B:122:0x03bd, B:124:0x03dd, B:130:0x040d, B:135:0x041b, B:137:0x0426, B:136:0x0423), top: B:240:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0407  */
    /* JADX WARN: Code duplicated, block: B:132:0x0416  */
    /* JADX WARN: Code duplicated, block: B:133:0x0418  */
    /* JADX WARN: Code duplicated, block: B:135:0x041b A[Catch: Exception -> 0x0429, Skipped -> 0x0440, CancellationException -> 0x0475, TryCatch #25 {CancellationException -> 0x0475, blocks: (B:105:0x0345, B:111:0x0379, B:118:0x03a2, B:120:0x03b6, B:122:0x03bd, B:124:0x03dd, B:130:0x040d, B:135:0x041b, B:137:0x0426, B:136:0x0423), top: B:240:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0423 A[Catch: Exception -> 0x0429, Skipped -> 0x0440, CancellationException -> 0x0475, TryCatch #25 {CancellationException -> 0x0475, blocks: (B:105:0x0345, B:111:0x0379, B:118:0x03a2, B:120:0x03b6, B:122:0x03bd, B:124:0x03dd, B:130:0x040d, B:135:0x041b, B:137:0x0426, B:136:0x0423), top: B:240:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:189:0x071f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0802  */
    /* JADX WARN: Code duplicated, block: B:209:0x0805  */
    /* JADX WARN: Code duplicated, block: B:210:0x0807 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x081d  */
    /* JADX WARN: Code duplicated, block: B:218:0x083f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0842  */
    /* JADX WARN: Code duplicated, block: B:221:0x0846  */
    /* JADX WARN: Code duplicated, block: B:222:0x0849  */
    /* JADX WARN: Code duplicated, block: B:225:0x0851  */
    /* JADX WARN: Code duplicated, block: B:227:0x0857  */
    /* JADX WARN: Code duplicated, block: B:257:0x033c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x07ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x020e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0232  */
    /* JADX WARN: Code duplicated, block: B:69:0x0266  */
    /* JADX WARN: Code duplicated, block: B:70:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x027b  */
    /* JADX WARN: Code duplicated, block: B:72:0x027e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0288  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x031b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x031c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x04c5 -> B:194:0x076c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x0504 -> B:194:0x076c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x0528 -> B:194:0x076c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x0572 -> B:194:0x076c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x05c2 -> B:194:0x076c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x0618 -> B:194:0x076c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x031c -> B:238:0x032f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:207:0x0802
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object transcribeAndDeliver(byte[] r41, java.util.Locale r42, com.openminis.app.data.repository.ProviderRepository r43, java.util.List<kotlin.Pair<com.openminis.app.data.model.ProviderInstance, com.openminis.app.data.model.ModelEntry>> r44, com.openminis.app.speech.SpeechRecognitionEngine.Listener r45, boolean r46, kotlin.coroutines.Continuation<? super kotlin.Unit> r47) {
        /*
            Method dump skipped, instruction units count: 2152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.speech.ProviderSpeechRecognitionEngine.transcribeAndDeliver(byte[], java.util.Locale, com.openminis.app.data.repository.ProviderRepository, java.util.List, com.openminis.app.speech.SpeechRecognitionEngine$Listener, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void transcribeWithSystem(byte[] wav, Locale locale, final SpeechRecognitionEngine.Listener listener) {
        SystemSpeechRecognitionEngine system = systemEngine();
        if (system == null) {
            listener.onRetainedAudio(wav);
            listener.onError(RecognitionError.OEM_NO_SERVICE, "System speech recognition is not available.");
        } else {
            final int gen = this.takeGeneration.get();
            this.systemReplayGeneration.set(gen);
            system.transcribeRetained(wav, locale, new SpeechRecognitionEngine.Listener() { // from class: com.openminis.app.speech.ProviderSpeechRecognitionEngine.transcribeWithSystem.1
                private final boolean live(String what) {
                    boolean z = ProviderSpeechRecognitionEngine.this.takeGeneration.get() == gen;
                    boolean it = z;
                    if (!it) {
                        Log.i(ProviderSpeechRecognitionEngine.TAG, "ASR: dropped stale System " + what + " (take superseded)");
                    }
                    return z;
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onPartial(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (live(RcloneChunkedUpload.PARTIAL_SUFFIX)) {
                        listener.onPartial(text);
                    }
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onFinal(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (live("final")) {
                        listener.onFinal(text);
                    }
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onError(RecognitionError error, String message) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (live("error")) {
                        listener.onError(error, message);
                    }
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onRmsDb(float rms) {
                    if (ProviderSpeechRecognitionEngine.this.takeGeneration.get() == gen) {
                        listener.onRmsDb(rms);
                    }
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onReadyForSpeech() {
                    if (ProviderSpeechRecognitionEngine.this.takeGeneration.get() == gen) {
                        listener.onReadyForSpeech();
                    }
                }

                @Override // com.openminis.app.speech.SpeechRecognitionEngine.Listener
                public void onRetainedAudio(byte[] wav2) {
                    Intrinsics.checkNotNullParameter(wav2, "wav");
                    if (live("audio")) {
                        listener.onRetainedAudio(wav2);
                    }
                }
            });
        }
    }

    private final void supersedeTake() {
        int old = this.takeGeneration.getAndIncrement();
        if (this.systemReplayGeneration.compareAndSet(old, -1)) {
            Log.i(TAG, "ASR: take superseded — cancelling its System recognition fallback");
            SystemSpeechRecognitionEngine systemSpeechRecognitionEngineSystemEngine = systemEngine();
            if (systemSpeechRecognitionEngineSystemEngine != null) {
                systemSpeechRecognitionEngineSystemEngine.cancel();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    private final SystemSpeechRecognitionEngine systemEngine() {
        Object element$iv;
        SpeechRecognitionEngine it;
        Iterable $this$firstOrNull$iv = SpeechRecognitionManager.INSTANCE.availableEngines();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (SpeechRecognitionEngine) element$iv;
        } while (!((it instanceof SystemSpeechRecognitionEngine) && ((SystemSpeechRecognitionEngine) it).isAvailable()));
        SpeechRecognitionEngine speechRecognitionEngine = (SpeechRecognitionEngine) element$iv;
        if (speechRecognitionEngine == null) {
            speechRecognitionEngine = null;
        } else {
            if (!(Build.VERSION.SDK_INT >= 33)) {
                speechRecognitionEngine = null;
            }
        }
        if (speechRecognitionEngine instanceof SystemSpeechRecognitionEngine) {
            return (SystemSpeechRecognitionEngine) speechRecognitionEngine;
        }
        return null;
    }

    public final String skipStalledTranscription(String systemName, String genericName) {
        Object next;
        String displayName;
        Intrinsics.checkNotNullParameter(systemName, "systemName");
        Intrinsics.checkNotNullParameter(genericName, "genericName");
        List<String> listSkipStalled = this.asrAttempts.skipStalled();
        Pair pair = null;
        Object obj = null;
        if (listSkipStalled.isEmpty()) {
            return null;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(listSkipStalled);
        Iterator it = listFilterNotNull.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (Intrinsics.areEqual((String) next, SYSTEM_NEXT));
        String str = (String) next;
        if (str != null) {
            for (Object obj2 : this.currentCandidates) {
                if (Intrinsics.areEqual(((ModelEntry) ((Pair) obj2).getSecond()).getId(), str)) {
                    obj = obj2;
                    break;
                }
            }
            pair = (Pair) obj;
        }
        if (pair != null) {
            this.stickyEntryId = ((ModelEntry) pair.getSecond()).getId();
            displayName = ((ModelEntry) pair.getSecond()).getModel().getDisplayName();
        } else if (listFilterNotNull.contains(SYSTEM_NEXT)) {
            this.systemAsrPinned = true;
            displayName = systemName;
        } else {
            displayName = genericName;
        }
        Log.i(TAG, "ASR stall: skip → next segments start on " + displayName);
        return displayName;
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void transcribeRetained(byte[] wav, Locale locale, SpeechRecognitionEngine.Listener listener) {
        Intrinsics.checkNotNullParameter(wav, "wav");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ProviderRepository repo = repository();
        List<Pair<ProviderInstance, ModelEntry>> listResolveVoiceInputCandidates = repo != null ? repo.resolveVoiceInputCandidates(Random.INSTANCE.nextInt(Integer.MAX_VALUE)) : null;
        if (listResolveVoiceInputCandidates == null) {
            listResolveVoiceInputCandidates = CollectionsKt.emptyList();
        }
        List<Pair<ProviderInstance, ModelEntry>> list = listResolveVoiceInputCandidates;
        if (repo == null || list.isEmpty()) {
            listener.onRetainedAudio(wav);
            listener.onError(RecognitionError.OEM_NO_SERVICE, "No provider voice-input model configured. Add an ASR model to the Voice Input group.");
            return;
        }
        supersedeTake();
        this.cancelled.set(false);
        this.currentCandidates = list;
        this.systemAsrPinned = false;
        VoicePipelineLog.INSTANCE.event("engine.retry.begin", TuplesKt.to("candidates", Integer.valueOf(list.size())));
        this.transcribeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17271(wav, locale, repo, list, listener, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ProviderSpeechRecognitionEngine$transcribeRetained$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine$transcribeRetained$1", f = "ProviderSpeechRecognitionEngine.kt", i = {}, l = {748}, m = "invokeSuspend", n = {}, s = {})
    static final class C17271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Pair<ProviderInstance, ModelEntry>> $candidates;
        final /* synthetic */ SpeechRecognitionEngine.Listener $listener;
        final /* synthetic */ Locale $locale;
        final /* synthetic */ ProviderRepository $repo;
        final /* synthetic */ byte[] $wav;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17271(byte[] bArr, Locale locale, ProviderRepository providerRepository, List<Pair<ProviderInstance, ModelEntry>> list, SpeechRecognitionEngine.Listener listener, Continuation<? super C17271> continuation) {
            super(2, continuation);
            this.$wav = bArr;
            this.$locale = locale;
            this.$repo = providerRepository;
            this.$candidates = list;
            this.$listener = listener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderSpeechRecognitionEngine.this.new C17271(this.$wav, this.$locale, this.$repo, this.$candidates, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ProviderSpeechRecognitionEngine.this.transcribeSegment(this.$wav, this.$locale, this.$repo, this.$candidates, this.$listener, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopVad() {
        Object objM13175constructorimpl;
        VoiceActivityDetector it = this.detector;
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine = this;
                it.stop();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.detector = null;
        this.recording.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushVadOnManualStop() {
        byte[] merged;
        VadSession session = this.vadSession;
        this.vadSession = null;
        Job job = this.holdFlushJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.holdFlushJob = null;
        if (session == null) {
            return;
        }
        List<byte[]> list = CollectionsKt.toList(this.pendingSegments);
        this.pendingSegments.clear();
        if (list.isEmpty()) {
            merged = null;
        } else {
            merged = WavSegmentMerger.INSTANCE.merge(list);
            if (merged == null) {
                merged = (byte[]) CollectionsKt.firstOrNull((List) list);
            }
        }
        float seconds = list.isEmpty() ? 0.0f : WavSegmentMerger.totalSeconds$default(WavSegmentMerger.INSTANCE, list, 0, 2, null);
        VoicePipelineLog voicePipelineLog = VoicePipelineLog.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(seconds)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        voicePipelineLog.event("engine.manualStop.flush", TuplesKt.to("segments", Integer.valueOf(list.size())), TuplesKt.to("seconds", str));
        VadManualStopOutcome outcome = VadManualStopOutcome.INSTANCE.decide(true, merged != null ? seconds : 0.0f, 0.3f);
        if (outcome == VadManualStopOutcome.TRANSCRIBE && merged != null) {
            this.transcribeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(merged, session, null), 3, null);
        } else {
            session.getListener().onError(RecognitionError.NO_MATCH, "Too short — hold the mic and speak.");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ProviderSpeechRecognitionEngine$flushVadOnManualStop$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderSpeechRecognitionEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.ProviderSpeechRecognitionEngine$flushVadOnManualStop$1", f = "ProviderSpeechRecognitionEngine.kt", i = {}, l = {805}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $merged;
        final /* synthetic */ VadSession $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(byte[] bArr, VadSession vadSession, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$merged = bArr;
            this.$session = vadSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderSpeechRecognitionEngine.this.new AnonymousClass1(this.$merged, this.$session, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ProviderSpeechRecognitionEngine.this.transcribeSegment(this.$merged, this.$session.getLocale(), this.$session.getRepo(), this.$session.getCandidates(), this.$session.getListener(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void setBackgrounded(boolean backgrounded) {
        VoiceActivityDetector voiceActivityDetector = this.detector;
        if (voiceActivityDetector != null) {
            voiceActivityDetector.setBackgrounded(backgrounded);
        }
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void stop() {
        byte[] bArr;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        this.recording.set(false);
        VoiceActivityDetector det = this.detector;
        boolean wasVad = det != null;
        if (det != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(det.flush());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            bArr = (byte[]) objM13175constructorimpl2;
        } else {
            bArr = null;
        }
        byte[] openSegment = bArr;
        if (openSegment != null) {
            this.pendingSegments.add(openSegment);
        }
        if (det != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ProviderSpeechRecognitionEngine providerSpeechRecognitionEngine2 = this;
                det.stop();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.detector = null;
        if (wasVad) {
            flushVadOnManualStop();
        }
    }

    @Override // com.openminis.app.speech.SpeechRecognitionEngine
    public void cancel() {
        supersedeTake();
        this.cancelled.set(true);
        this.recording.set(false);
        Job job = this.transcribeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.holdFlushJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.holdFlushJob = null;
        this.vadSession = null;
        this.pendingSegments.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float rmsDb(byte[] buf, int len) {
        double sum = 0.0d;
        int count = 0;
        for (int i = 0; i + 1 < len; i += 2) {
            int sample = (short) ((buf[i + 1] << 8) | (buf[i] & 255));
            sum += ((double) sample) * ((double) sample);
            count++;
        }
        if (count == 0) {
            return 0.0f;
        }
        double rms = Math.sqrt(sum / ((double) count));
        if (rms <= 1.0d) {
            return 0.0f;
        }
        return RangesKt.coerceIn((float) ((((double) 20) * Math.log10(rms / 32768.0d)) + ((double) 50)), 0.0f, 12.0f);
    }
}
