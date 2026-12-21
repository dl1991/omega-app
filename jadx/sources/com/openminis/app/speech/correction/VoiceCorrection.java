package com.openminis.app.speech.correction;

import android.content.Context;
import android.util.Log;
import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.BuildConfig;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.AppDatabase;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.shared.TextSegmenter;
import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.SessionEnteringDots;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoiceCorrection.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!J\u001d\u0010\"\u001a\u0004\u0018\u00010#2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0014H\u0000¢\u0006\u0002\b$J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010 \u001a\u00020&H\u0002J!\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0014H\u0000¢\u0006\u0002\b)J(\u0010*\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u0005J(\u0010.\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u0005J&\u0010/\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u00104\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016062\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrection;", "", "<init>", "()V", "TAG", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "initialized", "", "db", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "recorder", "Lcom/openminis/app/speech/correction/VoiceCorrectionRecorder;", "engine", "Lcom/openminis/app/speech/correction/VoiceCorrectionEngine;", "vocabularyBuilder", "Lcom/openminis/app/speech/correction/TypedVocabularyBuilder;", "segment", "Lkotlin/Function1;", "", "rank", "", "ensureInitialized", "", "context", "Landroid/content/Context;", "warmUp", "buildConversationContext", "Lcom/openminis/app/speech/correction/ConversationContext;", "messages", "Lcom/openminis/app/ui/chat/ChatMessage;", "screen", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Snapshot;", "latestReply", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$LatestReply;", "latestReply$app_githubDebug", "logScreenContext", "Lcom/openminis/app/speech/correction/ScreenContext;", "toSourceMessages", "Lcom/openminis/app/speech/correction/CorrectionSourceMessage;", "toSourceMessages$app_githubDebug", "captureTranscriptEdit", "before", "after", "locale", "captureTextInputEdit", "captureSuggestionAccepted", "original", "corrected", ShellService.KEY_COPY_SUMMARY, "mineVocabularyIfNeeded", "clearAllData", "counts", "", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCorrection {
    private static final String TAG = "VoiceCorrection";
    private static VoiceCorrectionDb db;
    private static VoiceCorrectionEngine engine;
    private static volatile boolean initialized;
    private static Function1<? super String, Integer> rank;
    private static VoiceCorrectionRecorder recorder;
    private static Function1<? super String, ? extends List<String>> segment;
    private static TypedVocabularyBuilder vocabularyBuilder;
    public static final VoiceCorrection INSTANCE = new VoiceCorrection();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    private VoiceCorrection() {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    public final synchronized void ensureInitialized(Context context) {
        ProviderRepository repository;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (initialized) {
            return;
        }
        final Context app = context.getApplicationContext();
        initialized = true;
        VoiceCorrectionDb.Companion companion = VoiceCorrectionDb.INSTANCE;
        Intrinsics.checkNotNull(app);
        db = companion.getInstance(app);
        VoiceCorrectionDb database = db;
        if (database == null) {
            Log.w(TAG, "database unavailable — correction disabled for this process");
            return;
        }
        final TextSegmenter segmenter = TextSegmenter.INSTANCE.getInstance(app);
        Function1<? super String, ? extends List<String>> function1 = new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrection$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCorrection.ensureInitialized$lambda$0(segmenter, (String) obj);
            }
        };
        Function1 posTag = new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrection$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCorrection.ensureInitialized$lambda$1(segmenter, (String) obj);
            }
        };
        final BackgroundWordFrequency background = BackgroundWordFrequency.INSTANCE.getInstance(app);
        Function1<? super String, Integer> function2 = new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrection$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCorrection.ensureInitialized$lambda$2(background, (String) obj);
            }
        };
        segment = function1;
        rank = function2;
        recorder = new VoiceCorrectionRecorder(app, database, function1);
        Object obj = null;
        MinisApp minisApp = app instanceof MinisApp ? (MinisApp) app : null;
        if (minisApp != null) {
            MinisApp it = minisApp;
            if (!it.subsystemsReady()) {
                minisApp = null;
            }
            if (minisApp != null) {
                repository = minisApp.getProviderRepository();
            } else {
                repository = null;
            }
        } else {
            repository = null;
        }
        if (repository != null) {
            engine = new VoiceCorrectionEngine(CollectionsKt.listOf((Object[]) new CorrectionSignalSource[]{new ConfusionDictionarySource(database, 0.0d, 2, null), new TypedVocabularySource(database)}), new LlmCorrectionStrategy(app, repository), database, function1, new Function0() { // from class: com.openminis.app.speech.correction.VoiceCorrection$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(VoiceCorrection.ensureInitialized$lambda$4(app));
                }
            });
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            VoiceCorrection voiceCorrection = this;
            objM13175constructorimpl = Result.m13175constructorimpl(AppDatabase.INSTANCE.getInstance(app).chatDao());
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
            obj = objM13175constructorimpl;
        }
        ChatDao dao = (ChatDao) obj;
        if (dao != null) {
            vocabularyBuilder = new TypedVocabularyBuilder(app, database, dao, posTag, function1, function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ensureInitialized$lambda$0(TextSegmenter $segmenter, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $segmenter.segment(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List ensureInitialized$lambda$1(TextSegmenter $segmenter, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $segmenter.posTag(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer ensureInitialized$lambda$2(BackgroundWordFrequency $background, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $background.rank(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureInitialized$lambda$4(Context $app) {
        return VoiceCorrectionConsent.INSTANCE.isEnabled($app);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrection$warmUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrection$warmUp$1", f = "VoiceCorrection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17411(Continuation<? super C17411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17411(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    VoiceCorrectionEngine voiceCorrectionEngine = VoiceCorrection.engine;
                    if (voiceCorrectionEngine != null) {
                        voiceCorrectionEngine.warmUp();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void warmUp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ensureInitialized(context);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C17411(null), 3, null);
    }

    public final VoiceCorrectionEngine engine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ensureInitialized(context);
        return engine;
    }

    public static /* synthetic */ ConversationContext buildConversationContext$default(VoiceCorrection voiceCorrection, Context context, List list, ScreenContextBuilder.Snapshot snapshot, int i, Object obj) {
        if ((i & 4) != 0) {
            snapshot = null;
        }
        return voiceCorrection.buildConversationContext(context, list, snapshot);
    }

    public final ConversationContext buildConversationContext(Context context, List<ChatMessage> messages, ScreenContextBuilder.Snapshot screen) {
        Function1<? super String, Integer> function1;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messages, "messages");
        ensureInitialized(context);
        Function1<? super String, ? extends List<String>> function2 = segment;
        if (function2 != null && (function1 = rank) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                VoiceCorrection $this$buildConversationContext_u24lambda_u246 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(ScreenContextBuilder.INSTANCE.build(screen, $this$buildConversationContext_u24lambda_u246.latestReply$app_githubDebug(messages)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(TAG, "screen context failed", it);
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            ScreenContext screenContext = (ScreenContext) objM13175constructorimpl;
            if (screenContext != null) {
                INSTANCE.logScreenContext(screenContext);
            }
            List<CorrectionSourceMessage> sourceMessages$app_githubDebug = toSourceMessages$app_githubDebug(messages);
            if (sourceMessages$app_githubDebug.isEmpty()) {
                return screenContext == null ? ConversationContext.INSTANCE.getEMPTY() : new ConversationContext(null, null, screenContext, 3, null);
            }
            return ConversationContext.copy$default(CorrectionContextBuilder.INSTANCE.build(sourceMessages$app_githubDebug, function2, function1), null, null, screenContext, 3, null);
        }
        return ConversationContext.INSTANCE.getEMPTY();
    }

    public final ScreenContextBuilder.LatestReply latestReply$app_githubDebug(List<ChatMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        for (ChatMessage msg : CollectionsKt.asReversed(messages)) {
            if (Intrinsics.areEqual(msg.getRole(), "assistant")) {
                String text = msg.getContent();
                if (!msg.getToolBlocks().isEmpty()) {
                    Iterable $this$filter$iv = msg.getToolBlocks();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        AssistantBlock it = (AssistantBlock) element$iv$iv;
                        if (it.isText()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    String blockText = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrection$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCorrection.latestReply$lambda$10((AssistantBlock) obj);
                        }
                    }, 30, null);
                    if (!StringsKt.isBlank(blockText)) {
                        text = blockText;
                    }
                }
                String stripped = StringsKt.trim((CharSequence) TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(text)).toString();
                if (stripped.length() > 0) {
                    return new ScreenContextBuilder.LatestReply(msg.getId(), stripped);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence latestReply$lambda$10(AssistantBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContent();
    }

    private final void logScreenContext(ScreenContext screen) {
        if (BuildConfig.DEBUG) {
            Iterable $this$forEachIndexed$iv = screen.getViewportLines();
            int i = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String line = (String) item$iv;
                logScreenContext$chunked("[Screen:viewport] #" + (i + 1) + "/" + screen.getViewportLines().size() + " len=" + line.length(), line);
                i = index$iv;
            }
            String it = screen.getLatestReply();
            if (it != null) {
                logScreenContext$chunked("[Screen:latest] onScreen=" + screen.getLatestReplyOnScreen() + " len=" + it.length(), it);
            }
        }
    }

    private static final void logScreenContext$chunked(String prefix, String text) {
        Iterable $this$forEachIndexed$iv = StringsKt.chunked(text, 800);
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String part = (String) item$iv;
            Log.d("CorrectionContext", prefix + (i > 0 ? " (cont.)" : "") + StringUtils.SPACE + part);
            i = index$iv;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6 A[SYNTHETIC] */
    public final List<CorrectionSourceMessage> toSourceMessages$app_githubDebug(List<ChatMessage> messages) {
        Collection $this$mapNotNull$iv;
        CorrectionSourceMessage.Role role;
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<ChatMessage> destination$iv$iv = messages;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : destination$iv$iv) {
            ChatMessage msg = (ChatMessage) element$iv$iv$iv;
            String role2 = msg.getRole();
            CorrectionSourceMessage correctionSourceMessage = null;
            if (Intrinsics.areEqual(role2, "user")) {
                role = CorrectionSourceMessage.Role.USER;
            } else {
                if (Intrinsics.areEqual(role2, "assistant")) {
                    role = CorrectionSourceMessage.Role.ASSISTANT;
                } else {
                    $this$mapNotNull$iv = destination$iv$iv;
                }
                if (correctionSourceMessage != null) {
                    destination$iv$iv2.add(correctionSourceMessage);
                }
                destination$iv$iv = $this$mapNotNull$iv;
            }
            String text = msg.getContent();
            if (role != CorrectionSourceMessage.Role.ASSISTANT || msg.getToolBlocks().isEmpty()) {
                $this$mapNotNull$iv = destination$iv$iv;
            } else {
                Iterable $this$filter$iv = msg.getToolBlocks();
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    AssistantBlock it = (AssistantBlock) element$iv$iv;
                    if (it.isText()) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv2;
                    destination$iv$iv = destination$iv$iv;
                }
                $this$mapNotNull$iv = destination$iv$iv;
                String blockText = CollectionsKt.joinToString$default((List) destination$iv$iv3, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrection$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCorrection.toSourceMessages$lambda$16$lambda$15((AssistantBlock) obj);
                    }
                }, 30, null);
                if (!StringsKt.isBlank(blockText)) {
                    text = blockText;
                }
            }
            String stripped = TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(text);
            if (!StringsKt.isBlank(stripped)) {
                correctionSourceMessage = new CorrectionSourceMessage(role, stripped);
            }
            if (correctionSourceMessage != null) {
                destination$iv$iv2.add(correctionSourceMessage);
            }
            destination$iv$iv = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toSourceMessages$lambda$16$lambda$15(AssistantBlock it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContent();
    }

    public static /* synthetic */ void captureTranscriptEdit$default(VoiceCorrection voiceCorrection, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "zh";
        }
        voiceCorrection.captureTranscriptEdit(context, str, str2, str3);
    }

    public final void captureTranscriptEdit(Context context, String before, String after, String locale) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (Intrinsics.areEqual(before, after)) {
            return;
        }
        ensureInitialized(context);
        VoiceCorrectionRecorder r = recorder;
        if (r == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C17381(r, before, after, locale, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrection$captureTranscriptEdit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrection$captureTranscriptEdit$1", f = "VoiceCorrection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $after;
        final /* synthetic */ String $before;
        final /* synthetic */ String $locale;
        final /* synthetic */ VoiceCorrectionRecorder $r;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17381(VoiceCorrectionRecorder voiceCorrectionRecorder, String str, String str2, String str3, Continuation<? super C17381> continuation) {
            super(2, continuation);
            this.$r = voiceCorrectionRecorder;
            this.$before = str;
            this.$after = str2;
            this.$locale = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17381 c17381 = new C17381(this.$r, this.$before, this.$after, this.$locale, continuation);
            c17381.L$0 = obj;
            return c17381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    VoiceCorrectionRecorder voiceCorrectionRecorder = this.$r;
                    String str = this.$before;
                    String str2 = this.$after;
                    String str3 = this.$locale;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        VoiceCorrectionRecorder.recordTranscriptEdit$default(voiceCorrectionRecorder, str, str2, str3, null, 8, null);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        Log.w(VoiceCorrection.TAG, "transcript capture failed", it);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ void captureTextInputEdit$default(VoiceCorrection voiceCorrection, Context context, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "zh";
        }
        voiceCorrection.captureTextInputEdit(context, str, str2, str3);
    }

    public final void captureTextInputEdit(Context context, String before, String after, String locale) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (Intrinsics.areEqual(before, after)) {
            return;
        }
        ensureInitialized(context);
        VoiceCorrectionRecorder r = recorder;
        if (r == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C17371(r, before, after, locale, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrection$captureTextInputEdit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrection$captureTextInputEdit$1", f = "VoiceCorrection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $after;
        final /* synthetic */ String $before;
        final /* synthetic */ String $locale;
        final /* synthetic */ VoiceCorrectionRecorder $r;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17371(VoiceCorrectionRecorder voiceCorrectionRecorder, String str, String str2, String str3, Continuation<? super C17371> continuation) {
            super(2, continuation);
            this.$r = voiceCorrectionRecorder;
            this.$before = str;
            this.$after = str2;
            this.$locale = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17371 c17371 = new C17371(this.$r, this.$before, this.$after, this.$locale, continuation);
            c17371.L$0 = obj;
            return c17371;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    VoiceCorrectionRecorder voiceCorrectionRecorder = this.$r;
                    String str = this.$before;
                    String str2 = this.$after;
                    String str3 = this.$locale;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        voiceCorrectionRecorder.recordTextInputEdit(str, str2, str3);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        Log.w(VoiceCorrection.TAG, "text-input capture failed", it);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void captureSuggestionAccepted(Context context, String original, String corrected, String summary) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(corrected, "corrected");
        Intrinsics.checkNotNullParameter(summary, "summary");
        ensureInitialized(context);
        VoiceCorrectionRecorder r = recorder;
        if (r == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(r, original, corrected, summary, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrection$captureSuggestionAccepted$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCorrection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrection$captureSuggestionAccepted$1", f = "VoiceCorrection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $corrected;
        final /* synthetic */ String $original;
        final /* synthetic */ VoiceCorrectionRecorder $r;
        final /* synthetic */ String $summary;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VoiceCorrectionRecorder voiceCorrectionRecorder, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$r = voiceCorrectionRecorder;
            this.$original = str;
            this.$corrected = str2;
            this.$summary = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$r, this.$original, this.$corrected, this.$summary, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    VoiceCorrectionRecorder voiceCorrectionRecorder = this.$r;
                    String str = this.$original;
                    String str2 = this.$corrected;
                    String str3 = this.$summary;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        voiceCorrectionRecorder.recordSuggestionAccepted(str, str2, str3);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        Log.w(VoiceCorrection.TAG, "accept capture failed", it);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void mineVocabularyIfNeeded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ensureInitialized(context);
        TypedVocabularyBuilder b = vocabularyBuilder;
        if (b == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C17401(b, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrection$mineVocabularyIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrection$mineVocabularyIfNeeded$1", f = "VoiceCorrection.kt", i = {}, l = {SessionEnteringDots.EXIT_MS}, m = "invokeSuspend", n = {}, s = {})
    static final class C17401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TypedVocabularyBuilder $b;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17401(TypedVocabularyBuilder typedVocabularyBuilder, Continuation<? super C17401> continuation) {
            super(2, continuation);
            this.$b = typedVocabularyBuilder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17401 c17401 = new C17401(this.$b, continuation);
            c17401.L$0 = obj;
            return c17401;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        TypedVocabularyBuilder typedVocabularyBuilder = this.$b;
                        Result.Companion companion = Result.INSTANCE;
                        this.label = 1;
                        if (TypedVocabularyBuilder.buildIfNeeded$default(typedVocabularyBuilder, false, this, 1, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(VoiceCorrection.TAG, "vocabulary build failed", it);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrection$clearAllData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrection$clearAllData$1", f = "VoiceCorrection.kt", i = {}, l = {290}, m = "invokeSuspend", n = {}, s = {})
    static final class C17391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17391(Continuation<? super C17391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17391(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    VoiceCorrectionDb voiceCorrectionDb = VoiceCorrection.db;
                    if (voiceCorrectionDb != null) {
                        voiceCorrectionDb.clearAll();
                    }
                    VoiceCorrectionEngine voiceCorrectionEngine = VoiceCorrection.engine;
                    if (voiceCorrectionEngine != null) {
                        this.label = 1;
                        if (voiceCorrectionEngine.clearCache(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

    public final void clearAllData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ensureInitialized(context);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C17391(null), 3, null);
    }

    public final Object counts(Context context, Continuation<? super Map<String, Integer>> continuation) {
        Map<String, Integer> mapCounts;
        ensureInitialized(context);
        VoiceCorrectionDb voiceCorrectionDb = db;
        return (voiceCorrectionDb == null || (mapCounts = voiceCorrectionDb.counts()) == null) ? MapsKt.emptyMap() : mapCounts;
    }
}
