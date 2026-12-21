package com.openminis.app.speech.correction;

import android.content.Context;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.Scopes;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.ProviderFactory;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.TitleCandidates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CorrectionStrategy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u007f\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0013\u0010\u0019J4\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020!0\u00042\u0006\u0010\u0015\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010$R\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RP\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/openminis/app/speech/correction/LlmCorrectionStrategy;", "Lcom/openminis/app/speech/correction/CorrectionStrategy;", "candidates", "Lkotlin/Function0;", "", "Lcom/openminis/app/speech/correction/CorrectionModel;", "callModel", "Lkotlin/Function3;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "model", "Lcom/openminis/app/speech/correction/LlmCorrectionStrategy$CorrectionRequest;", "request", "Lkotlin/coroutines/Continuation;", "", "", "callBudgetMs", "", "retryDelaysMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;JLjava/util/List;)V", "context", "Landroid/content/Context;", "repository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;)V", "Lkotlin/jvm/functions/Function3;", "strategyIdentifier", "getStrategyIdentifier", "()Ljava/lang/String;", "correct", "Lcom/openminis/app/speech/correction/CorrectionOutcome;", "transcript", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "Lcom/openminis/app/speech/correction/ConversationContext;", "locale", "(Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/speech/correction/ConversationContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CorrectionRequest", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LlmCorrectionStrategy implements CorrectionStrategy {
    public static final int MIN_OUTPUT_TOKENS = 4096;
    private static final String ROUTER_SESSION = "voice-correction";
    private static final String TAG = "CorrectionStrategy";
    private final long callBudgetMs;
    private final Function3<CorrectionModel, CorrectionRequest, Continuation<? super String>, Object> callModel;
    private final Function0<List<CorrectionModel>> candidates;
    private final List<Long> retryDelaysMs;
    private final String strategyIdentifier;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"修正后的文本：", "修正后：", "修正：", "Corrected:", "Output:"});
    private static final List<Pair<Character, Character>> QUOTE_PAIRS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to('\"', '\"'), TuplesKt.to(Character.valueOf(Typography.leftDoubleQuote), Character.valueOf(Typography.rightDoubleQuote)), TuplesKt.to((char) 12300, (char) 12301), TuplesKt.to('\'', '\'')});

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.LlmCorrectionStrategy$correct$1, reason: invalid class name */
    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.LlmCorrectionStrategy", f = "CorrectionStrategy.kt", i = {0}, l = {100}, m = "correct", n = {"started"}, s = {"J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LlmCorrectionStrategy.this.correct(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LlmCorrectionStrategy(Function0<? extends List<CorrectionModel>> candidates, Function3<? super CorrectionModel, ? super CorrectionRequest, ? super Continuation<? super String>, ? extends Object> callModel, long callBudgetMs, List<Long> retryDelaysMs) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(callModel, "callModel");
        Intrinsics.checkNotNullParameter(retryDelaysMs, "retryDelaysMs");
        this.candidates = candidates;
        this.callModel = callModel;
        this.callBudgetMs = callBudgetMs;
        this.retryDelaysMs = retryDelaysMs;
        this.strategyIdentifier = "llm";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LlmCorrectionStrategy(Function0 function0, Function3 function3, long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        List same_model_retry_delays_ms;
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = 15000;
        }
        if ((i & 8) == 0) {
            same_model_retry_delays_ms = list;
        } else {
            same_model_retry_delays_ms = CorrectionFallback.INSTANCE.getSAME_MODEL_RETRY_DELAYS_MS();
        }
        this(function0, function3, j2, same_model_retry_delays_ms);
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/correction/LlmCorrectionStrategy$CorrectionRequest;", "", PageDialog.PROMPT, "", "systemPrompt", "transcriptChars", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getPrompt", "()Ljava/lang/String;", "getSystemPrompt", "getTranscriptChars", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CorrectionRequest {
        public static final int $stable = 0;
        private final String prompt;
        private final String systemPrompt;
        private final int transcriptChars;

        public static /* synthetic */ CorrectionRequest copy$default(CorrectionRequest correctionRequest, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = correctionRequest.prompt;
            }
            if ((i2 & 2) != 0) {
                str2 = correctionRequest.systemPrompt;
            }
            if ((i2 & 4) != 0) {
                i = correctionRequest.transcriptChars;
            }
            return correctionRequest.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSystemPrompt() {
            return this.systemPrompt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getTranscriptChars() {
            return this.transcriptChars;
        }

        public final CorrectionRequest copy(String prompt, String systemPrompt, int transcriptChars) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
            return new CorrectionRequest(prompt, systemPrompt, transcriptChars);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CorrectionRequest)) {
                return false;
            }
            CorrectionRequest correctionRequest = (CorrectionRequest) other;
            return Intrinsics.areEqual(this.prompt, correctionRequest.prompt) && Intrinsics.areEqual(this.systemPrompt, correctionRequest.systemPrompt) && this.transcriptChars == correctionRequest.transcriptChars;
        }

        public int hashCode() {
            return (((this.prompt.hashCode() * 31) + this.systemPrompt.hashCode()) * 31) + Integer.hashCode(this.transcriptChars);
        }

        public String toString() {
            return "CorrectionRequest(prompt=" + this.prompt + ", systemPrompt=" + this.systemPrompt + ", transcriptChars=" + this.transcriptChars + ")";
        }

        public CorrectionRequest(String prompt, String systemPrompt, int transcriptChars) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
            this.prompt = prompt;
            this.systemPrompt = systemPrompt;
            this.transcriptChars = transcriptChars;
        }

        public final String getPrompt() {
            return this.prompt;
        }

        public final String getSystemPrompt() {
            return this.systemPrompt;
        }

        public final int getTranscriptChars() {
            return this.transcriptChars;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LlmCorrectionStrategy(Context context, final ProviderRepository repository) {
        this(new Function0() { // from class: com.openminis.app.speech.correction.LlmCorrectionStrategy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LlmCorrectionStrategy._init_$lambda$0(repository);
            }
        }, new AnonymousClass2(context, repository, null), 0L, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.LlmCorrectionStrategy$2, reason: invalid class name */
    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "model", "Lcom/openminis/app/speech/correction/CorrectionModel;", "request", "Lcom/openminis/app/speech/correction/LlmCorrectionStrategy$CorrectionRequest;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.LlmCorrectionStrategy$2", f = "CorrectionStrategy.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<CorrectionModel, CorrectionRequest, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ProviderRepository $repository;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, ProviderRepository providerRepository, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$context = context;
            this.$repository = providerRepository;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(CorrectionModel correctionModel, CorrectionRequest correctionRequest, Continuation<? super String> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, this.$repository, continuation);
            anonymousClass2.L$0 = correctionModel;
            anonymousClass2.L$1 = correctionRequest;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CorrectionModel model = (CorrectionModel) this.L$0;
                    CorrectionRequest request = (CorrectionRequest) this.L$1;
                    this.L$0 = null;
                    this.label = 1;
                    Object objSendViaProvider = LlmCorrectionStrategy.INSTANCE.sendViaProvider(this.$context, this.$repository, model, request, this);
                    return objSendViaProvider == coroutine_suspended ? coroutine_suspended : objSendViaProvider;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$0(ProviderRepository $repository) {
        return INSTANCE.resolveCandidates$app_githubDebug($repository);
    }

    @Override // com.openminis.app.speech.correction.CorrectionStrategy
    public String getStrategyIdentifier() {
        return this.strategyIdentifier;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.speech.correction.CorrectionStrategy
    public Object correct(String transcript, List<CorrectionCandidate> list, ConversationContext context, String locale, Continuation<? super CorrectionOutcome> continuation) throws CorrectionError.NoModelAvailable, CorrectionError.AllModelsFailed {
        AnonymousClass1 anonymousClass1;
        long started;
        Object objRun;
        String groupKind;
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
                long started2 = System.currentTimeMillis();
                List<CorrectionModel> listInvoke = this.candidates.invoke();
                if (listInvoke.isEmpty()) {
                    Log.e(TAG, "[VoiceCorrection][Correct] no correction model available (neither sub nor primary group resolves)");
                    throw CorrectionError.NoModelAvailable.INSTANCE;
                }
                CorrectionLanguageProfile profile = CorrectionLanguageProfile.INSTANCE.resolve(locale, transcript);
                CorrectionRequest request = new CorrectionRequest(INSTANCE.buildPrompt(transcript, list, context, profile), INSTANCE.systemPrompt(profile), transcript.length());
                CorrectionFallback correctionFallback = CorrectionFallback.INSTANCE;
                long j = this.callBudgetMs;
                List<Long> list2 = this.retryDelaysMs;
                C17362 c17362 = new C17362(request, null);
                anonymousClass1.J$0 = started2;
                anonymousClass1.label = 1;
                started = started2;
                objRun = correctionFallback.run(listInvoke, (2 & 2) != 0 ? 3 : 0, (2 & 4) != 0 ? 15000L : j, (2 & 8) != 0 ? CorrectionFallback.SAME_MODEL_RETRY_DELAYS_MS : list2, c17362, anonymousClass1);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                long started3 = anonymousClass1.J$0;
                ResultKt.throwOnFailure($result);
                started = started3;
                objRun = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Triple triple = (Triple) objRun;
        String str = (String) triple.component1();
        CorrectionModel model = (CorrectionModel) triple.component2();
        int attempt = ((Number) triple.component3()).intValue();
        if (attempt > 1) {
            groupKind = model.getGroupKind() + "+fallback" + attempt;
        } else {
            groupKind = model.getGroupKind();
        }
        return new CorrectionOutcome(str, groupKind, (int) (System.currentTimeMillis() - started));
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.LlmCorrectionStrategy$correct$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "m", "Lcom/openminis/app/speech/correction/CorrectionModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.LlmCorrectionStrategy$correct$2", f = "CorrectionStrategy.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class C17362 extends SuspendLambda implements Function2<CorrectionModel, Continuation<? super String>, Object> {
        final /* synthetic */ CorrectionRequest $request;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17362(CorrectionRequest correctionRequest, Continuation<? super C17362> continuation) {
            super(2, continuation);
            this.$request = correctionRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17362 c17362 = LlmCorrectionStrategy.this.new C17362(this.$request, continuation);
            c17362.L$0 = obj;
            return c17362;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CorrectionModel correctionModel, Continuation<? super String> continuation) {
            return ((C17362) create(correctionModel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws CorrectionError.EmptyResponse {
            Companion companion;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CorrectionModel m = (CorrectionModel) this.L$0;
                    companion = LlmCorrectionStrategy.INSTANCE;
                    Function3 function3 = LlmCorrectionStrategy.this.callModel;
                    CorrectionRequest correctionRequest = this.$request;
                    this.L$0 = companion;
                    this.label = 1;
                    Object objInvoke = function3.invoke(m, correctionRequest, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInvoke;
                    break;
                case 1:
                    Companion companion2 = (Companion) this.L$0;
                    ResultKt.throwOnFailure($result);
                    companion = companion2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String strCleanResponse = companion.cleanResponse((String) $result);
            if (strCleanResponse.length() == 0) {
                throw CorrectionError.EmptyResponse.INSTANCE;
            }
            return strCleanResponse;
        }
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ.\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010\u001cJ.\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\b2\u0006\u0010\u000e\u001a\u00020!2\b\b\u0002\u0010\u0015\u001a\u00020\u0016J&\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010$\u001a\u00020\u0018H\u0002J\u000e\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0'0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/speech/correction/LlmCorrectionStrategy$Companion;", "", "<init>", "()V", "TAG", "", "ROUTER_SESSION", "resolveCandidates", "", "Lcom/openminis/app/speech/correction/CorrectionModel;", "repository", "Lcom/openminis/app/data/repository/ProviderRepository;", "resolveCandidates$app_githubDebug", "sendViaProvider", "context", "Landroid/content/Context;", "model", "request", "Lcom/openminis/app/speech/correction/LlmCorrectionStrategy$CorrectionRequest;", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ProviderRepository;Lcom/openminis/app/speech/correction/CorrectionModel;Lcom/openminis/app/speech/correction/LlmCorrectionStrategy$CorrectionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemPrompt", Scopes.PROFILE, "Lcom/openminis/app/speech/correction/CorrectionLanguageProfile;", "MIN_OUTPUT_TOKENS", "", "correctionMaxTokens", "transcriptChars", "modelCap", "(ILjava/lang/Integer;)I", "buildPrompt", "transcript", "candidates", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "Lcom/openminis/app/speech/correction/ConversationContext;", "packed", "items", "budget", "PREFIXES", "QUOTE_PAIRS", "Lkotlin/Pair;", "", "cleanResponse", "raw", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private static final List<ModelEntry> resolveCandidates$ring(ProviderRepository $repository, String groupId) {
            ModelGroup group;
            if (groupId == null || (group = $repository.group(groupId)) == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$filter$iv = TitleCandidates.expandGroup$default(TitleCandidates.INSTANCE, group, $repository.availableMemberEntries(group), LlmCorrectionStrategy.ROUTER_SESSION, null, 8, null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry it = (ModelEntry) element$iv$iv;
                if (TitleCandidates.INSTANCE.isTitleEligible(it)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        }

        private static final FallbackStrategy resolveCandidates$strategy(ProviderRepository $repository, String groupId) {
            ModelGroup modelGroupGroup;
            FallbackStrategy fallbackStrategy;
            return (groupId == null || (modelGroupGroup = $repository.group(groupId)) == null || (fallbackStrategy = modelGroupGroup.getFallbackStrategy()) == null) ? FallbackStrategy.f142default : fallbackStrategy;
        }

        public final List<CorrectionModel> resolveCandidates$app_githubDebug(ProviderRepository repository) {
            Intrinsics.checkNotNullParameter(repository, "repository");
            return CorrectionFallback.INSTANCE.order(resolveCandidates$ring(repository, repository.getDefaultSubGroupId()), resolveCandidates$ring(repository, repository.getDefaultPrimaryGroupId()), resolveCandidates$strategy(repository, repository.getDefaultSubGroupId()), resolveCandidates$strategy(repository, repository.getDefaultPrimaryGroupId()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:22:0x009a  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:25:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:28:0x0181 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0189  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final Object sendViaProvider(Context context, ProviderRepository repository, CorrectionModel model, CorrectionRequest request, Continuation<? super String> continuation) {
            LlmCorrectionStrategy$Companion$sendViaProvider$1 llmCorrectionStrategy$Companion$sendViaProvider$1;
            Object objRequestCredential;
            ModelEntry entry;
            CorrectionRequest request2;
            CorrectionModel model2;
            Companion companion;
            ProviderInstance instance;
            Context context2;
            String apiKey;
            boolean z;
            Object objSendMessage$default;
            if (continuation instanceof LlmCorrectionStrategy$Companion$sendViaProvider$1) {
                llmCorrectionStrategy$Companion$sendViaProvider$1 = (LlmCorrectionStrategy$Companion$sendViaProvider$1) continuation;
                if ((llmCorrectionStrategy$Companion$sendViaProvider$1.label & Integer.MIN_VALUE) != 0) {
                    llmCorrectionStrategy$Companion$sendViaProvider$1.label -= Integer.MIN_VALUE;
                } else {
                    llmCorrectionStrategy$Companion$sendViaProvider$1 = new LlmCorrectionStrategy$Companion$sendViaProvider$1(this, continuation);
                }
            } else {
                llmCorrectionStrategy$Companion$sendViaProvider$1 = new LlmCorrectionStrategy$Companion$sendViaProvider$1(this, continuation);
            }
            Object $result = llmCorrectionStrategy$Companion$sendViaProvider$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (llmCorrectionStrategy$Companion$sendViaProvider$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ModelEntry entry2 = model.getEntry();
                    ProviderInstance instance2 = repository.instance(entry2.getProviderInstanceId());
                    if (instance2 == null) {
                        throw new IllegalStateException("provider instance " + entry2.getProviderInstanceId() + " not found");
                    }
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$0 = this;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$1 = context;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$2 = model;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$3 = request;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$4 = entry2;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$5 = instance2;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.label = 1;
                    objRequestCredential = repository.requestCredential(instance2, llmCorrectionStrategy$Companion$sendViaProvider$1);
                    if (objRequestCredential == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    entry = entry2;
                    request2 = request;
                    model2 = model;
                    companion = this;
                    instance = instance2;
                    context2 = context;
                    apiKey = (String) objRequestCredential;
                    if (apiKey != null) {
                        throw new IllegalStateException("no credential for " + instance.getLabel());
                    }
                    Companion companion2 = companion;
                    LLMProvider lLMProviderCreate = ProviderFactory.INSTANCE.create(instance, apiKey, entry.getModel(), context2, ProviderFactory.INSTANCE.oneOffSessionId(), entry.getOverrides());
                    String label = instance.getLabel();
                    String id = instance.getId();
                    ProviderType providerType = instance.getProviderType();
                    String id2 = entry.getModel().getId();
                    String groupKind = model2.getGroupKind();
                    if (StringsKt.isBlank(apiKey)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    Log.i(LlmCorrectionStrategy.TAG, "[correction] resolved instance=" + label + " (" + id + ") type=" + providerType + " model=" + id2 + " group=" + groupKind + " hasKey=" + z);
                    List listListOf = CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, request2.getPrompt(), null, null, null, null, null, ConfigOffloadHandler.EXIT_TIMEOUT, null));
                    String systemPrompt = request2.getSystemPrompt();
                    int iCorrectionMaxTokens = companion2.correctionMaxTokens(request2.getTranscriptChars(), entry.getModel().getMaxOutputTokens());
                    ThinkingLevel thinkingLevel = ThinkingLevel.OFF;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$0 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$1 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$2 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$3 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$4 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$5 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.label = 2;
                    objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(lLMProviderCreate, listListOf, systemPrompt, iCorrectionMaxTokens, null, null, null, thinkingLevel, llmCorrectionStrategy$Companion$sendViaProvider$1, 56, null);
                    if (objSendMessage$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LLMResponse response = (LLMResponse) objSendMessage$default;
                    return response.getText();
                case 1:
                    ProviderInstance instance3 = (ProviderInstance) llmCorrectionStrategy$Companion$sendViaProvider$1.L$5;
                    ModelEntry entry3 = (ModelEntry) llmCorrectionStrategy$Companion$sendViaProvider$1.L$4;
                    CorrectionRequest request3 = (CorrectionRequest) llmCorrectionStrategy$Companion$sendViaProvider$1.L$3;
                    CorrectionModel model3 = (CorrectionModel) llmCorrectionStrategy$Companion$sendViaProvider$1.L$2;
                    Context context3 = (Context) llmCorrectionStrategy$Companion$sendViaProvider$1.L$1;
                    Companion companion3 = (Companion) llmCorrectionStrategy$Companion$sendViaProvider$1.L$0;
                    ResultKt.throwOnFailure($result);
                    instance = instance3;
                    entry = entry3;
                    request2 = request3;
                    model2 = model3;
                    companion = companion3;
                    objRequestCredential = $result;
                    context2 = context3;
                    apiKey = (String) objRequestCredential;
                    if (apiKey != null) {
                        throw new IllegalStateException("no credential for " + instance.getLabel());
                    }
                    Companion companion4 = companion;
                    LLMProvider lLMProviderCreate2 = ProviderFactory.INSTANCE.create(instance, apiKey, entry.getModel(), context2, ProviderFactory.INSTANCE.oneOffSessionId(), entry.getOverrides());
                    String label2 = instance.getLabel();
                    String id3 = instance.getId();
                    ProviderType providerType2 = instance.getProviderType();
                    String id4 = entry.getModel().getId();
                    String groupKind2 = model2.getGroupKind();
                    if (StringsKt.isBlank(apiKey)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Log.i(LlmCorrectionStrategy.TAG, "[correction] resolved instance=" + label2 + " (" + id3 + ") type=" + providerType2 + " model=" + id4 + " group=" + groupKind2 + " hasKey=" + z);
                    List listListOf2 = CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, request2.getPrompt(), null, null, null, null, null, ConfigOffloadHandler.EXIT_TIMEOUT, null));
                    String systemPrompt2 = request2.getSystemPrompt();
                    int iCorrectionMaxTokens2 = companion4.correctionMaxTokens(request2.getTranscriptChars(), entry.getModel().getMaxOutputTokens());
                    ThinkingLevel thinkingLevel2 = ThinkingLevel.OFF;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$0 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$1 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$2 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$3 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$4 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.L$5 = null;
                    llmCorrectionStrategy$Companion$sendViaProvider$1.label = 2;
                    objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(lLMProviderCreate2, listListOf2, systemPrompt2, iCorrectionMaxTokens2, null, null, null, thinkingLevel2, llmCorrectionStrategy$Companion$sendViaProvider$1, 56, null);
                    if (objSendMessage$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    LLMResponse response2 = (LLMResponse) objSendMessage$default;
                    return response2.getText();
                case 2:
                    ResultKt.throwOnFailure($result);
                    objSendMessage$default = $result;
                    LLMResponse response3 = (LLMResponse) objSendMessage$default;
                    return response3.getText();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final String systemPrompt(CorrectionLanguageProfile profile) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            return "You fix speech-recognition errors in transcribed text. Output ONLY the corrected text, with no explanation, no quotes, and no preamble. If the text needs no correction, output it unchanged.\n\nThe situation: the user is talking to an AI agent in a chat app by voice, and the transcript is the message they are about to send it. Read the transcript as one whole message to that agent and work out what the user most likely means by it, given the conversation. Most of the time they are answering or acting on what the agent just said: picking one of the options it offered, naming something it mentioned (a noun, a file, an item in a list, an issue number, a step), or referring to content it described. Those names and options are the likeliest words in the transcript, so a misheard span that sounds like one of them almost certainly is that one.\n\nHow recognition goes wrong for this user:\n" + profile.getFailureModes() + "\n\nHow to fix it:\n- A span that reads oddly in its sentence is a suspect. Sound it out and compare it with the terms in the reference material: what is on screen, the recent conversation, the rare terms, the user's vocabulary and their past corrections. If a term there, in any language, sounds like the span and fits the sentence, replace the span with that term, written exactly as the reference material writes it (same spelling, letter case and script).\n- Restore the term itself; never translate it into another language or swap it for a word that merely means the same.\n- Use only terms supported by the reference material or common knowledge. Leave natural, plausible wording alone, and do not rephrase or polish.";
        }

        public final int correctionMaxTokens(int transcriptChars, Integer modelCap) {
            int target = Math.max(4096, (int) Math.ceil(((double) transcriptChars) * 1.2d));
            if (modelCap == null || modelCap.intValue() <= 0) {
                return target;
            }
            return Math.min(target, modelCap.intValue());
        }

        public static /* synthetic */ String buildPrompt$default(Companion companion, String str, List list, ConversationContext conversationContext, CorrectionLanguageProfile correctionLanguageProfile, int i, Object obj) {
            if ((i & 8) != 0) {
                correctionLanguageProfile = CorrectionLanguageProfile.INSTANCE.resolve("zh", str);
            }
            return companion.buildPrompt(str, list, conversationContext, correctionLanguageProfile);
        }

        public final String buildPrompt(String transcript, List<CorrectionCandidate> candidates, ConversationContext context, CorrectionLanguageProfile profile) {
            Intrinsics.checkNotNullParameter(transcript, "transcript");
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(profile, "profile");
            List blocks = new ArrayList();
            List<CorrectionCandidate> $this$filter$iv = candidates;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                CorrectionCandidate it = (CorrectionCandidate) element$iv$iv;
                if (Intrinsics.areEqual(it.getSourceIdentifier(), "typed_vocabulary")) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                CorrectionCandidate it2 = (CorrectionCandidate) item$iv$iv;
                destination$iv$iv2.add(it2.getTerm());
            }
            List<String> listPacked = packed(CollectionsKt.distinct((List) destination$iv$iv2), 400);
            if (listPacked != null) {
                blocks.add("以下是该用户的常用词汇（来自历史文字输入，仅供参考）：\n" + CollectionsKt.joinToString$default(listPacked, "、", null, null, 0, null, null, 62, null));
            }
            List<CorrectionCandidate> $this$filter$iv2 = candidates;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                CorrectionCandidate it3 = (CorrectionCandidate) element$iv$iv2;
                if (Intrinsics.areEqual(it3.getSourceIdentifier(), "confusion_dictionary")) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            Iterable $this$map$iv2 = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                CorrectionCandidate it4 = (CorrectionCandidate) item$iv$iv2;
                destination$iv$iv4.add(it4.getEvidence());
            }
            List<String> listPacked2 = packed(CollectionsKt.distinct((List) destination$iv$iv4), 800);
            if (listPacked2 != null) {
                blocks.add("以下是该用户过去的语音识别纠错记录（原文→修正，按可信度排序）：\n" + CollectionsKt.joinToString$default(listPacked2, StringUtils.LF, null, null, 0, null, null, 62, null));
            }
            String digest = context.getRareTermsDigest();
            if (digest != null) {
                if (!(digest.length() > 0)) {
                    digest = null;
                }
                if (digest != null) {
                    blocks.add("以下是近期对话中出现的少见词/专有名词（语音识别容易听错，供参考）：\n" + StringsKt.take(digest, 200));
                }
            }
            if (!context.getRecentExcerpts().isEmpty()) {
                blocks.add("以下是当前对话的最近上下文（供理解语境使用，不是需要处理的内容）：\n" + CollectionsKt.joinToString$default(context.getRecentExcerpts(), StringUtils.LF, null, null, 0, null, null, 62, null));
            }
            ScreenContext screen = context.getScreen();
            if (screen != null && !screen.getViewportLines().isEmpty()) {
                blocks.add("以下是用户说话时屏幕上可见的对话内容（以屏幕中心为基准由近到远选取，按时间顺序排列；供理解语境使用，不是需要处理的内容）：\n" + CollectionsKt.joinToString$default(screen.getViewportLines(), StringUtils.LF, null, null, 0, null, null, 62, null));
            }
            if ((screen != null ? screen.getLatestReply() : null) != null) {
                String where = screen.getLatestReplyOnScreen() ? "，此刻也显示在屏幕上" : "，此刻不在屏幕可见范围内";
                blocks.add("以下是本会话最新一条 AI 回复" + where + "（供理解语境使用，不是需要处理的内容）：\n" + screen.getLatestReply());
            }
            String evidence = blocks.isEmpty() ? "" : CollectionsKt.joinToString$default(blocks, "\n\n", null, null, 0, null, null, 62, null) + "\n\n";
            String errorKinds = profile.getErrorKinds();
            String lead = (screen == null || screen.getViewportLines().isEmpty()) ? "请结合以上参考信息和对话上下文，推断用户这句要发给 AI 的话的整体意图，判断并修正下面这段语音转录文本中可能的" + errorKinds + "。" : "请结合以上参考信息，尤其是用户说话时屏幕上可见的对话内容，推断用户这句要发给 AI 的话的整体意图（常常是在回应、选择或提及 AI 刚提到的名词、内容或选项），据此判断并修正下面这段语音转录文本中可能的" + errorKinds + "。";
            String lowerCase = profile.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Log.i(LlmCorrectionStrategy.TAG, "[CorrectionPrompt] profile=" + lowerCase + " evidenceBlocks=" + blocks.size() + " transcript=" + transcript.length());
            return evidence + lead + "如果转录内容本身已经正确、或者是无法用参考信息判断的正常表达，请不要修改。只输出修正后的文本，不要输出任何解释。\n\n原文：" + transcript;
        }

        private final List<String> packed(List<String> items, int budget) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (String str : items) {
                int length = str.length() + (!arrayList.isEmpty() ? 1 : 0);
                if (i + length > budget) {
                    break;
                }
                arrayList.add(str);
                i += length;
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            return arrayList2;
        }

        public final String cleanResponse(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String t = StringsKt.trim((CharSequence) raw).toString();
            if (StringsKt.startsWith$default(t, "```", false, 2, (Object) null)) {
                Iterable $this$dropWhile$iv = StringsKt.split$default((CharSequence) t, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
                boolean yielding$iv = false;
                ArrayList list$iv = new ArrayList();
                for (Object item$iv : $this$dropWhile$iv) {
                    if (yielding$iv) {
                        list$iv.add(item$iv);
                    } else {
                        String it = (String) item$iv;
                        if (!StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) it).toString(), "```", false, 2, (Object) null)) {
                            list$iv.add(item$iv);
                            yielding$iv = true;
                        }
                    }
                }
                ArrayList $this$takeWhile$iv = list$iv;
                ArrayList list$iv2 = new ArrayList();
                for (Object item$iv2 : $this$takeWhile$iv) {
                    String it2 = (String) item$iv2;
                    if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) it2).toString(), "```", false, 2, (Object) null)) {
                        break;
                    }
                    list$iv2.add(item$iv2);
                }
                ArrayList lines = list$iv2;
                t = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null)).toString();
            }
            List<String> lines2 = LlmCorrectionStrategy.PREFIXES;
            for (String p : lines2) {
                if (StringsKt.startsWith$default(t, p, false, 2, (Object) null)) {
                    t = StringsKt.trim((CharSequence) StringsKt.removePrefix(t, (CharSequence) p)).toString();
                }
            }
            for (Pair pair : LlmCorrectionStrategy.QUOTE_PAIRS) {
                char open = ((Character) pair.component1()).charValue();
                char close = ((Character) pair.component2()).charValue();
                if (t.length() >= 2 && StringsKt.first(t) == open && StringsKt.last(t) == close) {
                    String strSubstring = t.substring(1, t.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    t = strSubstring;
                }
            }
            return StringsKt.trim((CharSequence) t).toString();
        }
    }
}
