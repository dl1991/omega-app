package com.mibot.core.verify;

import com.mibot.core.cap.web.PageDigest;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelJson;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.vision.ImageOps;
import com.mibot.core.vision.ModelImage;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Verifier.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\u0018\u0000 -2\u00020\u0001:\u0002,-B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0010H\u0002Jd\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\u0006\u0010 \u001a\u00020!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\b\u0010\"\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002J\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0017H\u0002JD\u0010)\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006."}, d2 = {"Lcom/mibot/core/verify/Verifier;", "", "textModel", "Lcom/mibot/core/model/ChatModel;", "visionModel", "ops", "Lcom/mibot/core/vision/ImageOps;", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/vision/ImageOps;)V", "wantsImage", "", "getWantsImage", "()Z", "verify", "Lcom/mibot/core/verify/Verification;", "goal", "", "criteria", "Lcom/mibot/core/verify/Criteria;", "answer", "evidence", "Lcom/mibot/core/verify/Evidence;", "earlierGoals", "", "(Ljava/lang/String;Lcom/mibot/core/verify/Criteria;Ljava/lang/String;Lcom/mibot/core/verify/Evidence;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cannot", "reason", "ask", "Lcom/mibot/core/verify/Verifier$Asked;", "model", "chosen", "Lcom/mibot/core/observation/Observation;", "budget", "", Verifier.IMAGE, "", "(Lcom/mibot/core/model/ChatModel;Ljava/lang/String;Lcom/mibot/core/verify/Criteria;Ljava/lang/String;Lcom/mibot/core/verify/Evidence;Ljava/util/List;ILjava/util/List;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trimmed", "e", "trimmedFresh", "fresh", "request", "c", "shown", "Asked", "Companion", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class Verifier {
    public static final String FAIL_WITHOUT_REASON = "核查器认为没有做成,但没有指出哪条标准没满足";
    public static final String FOLLOW_UP_UNCLEAR = "这是接着上文的追问,没能列出具体标准,核查判不准";
    private static final int FRESH_CHARS = 4000;
    public static final String IMAGE = "image";
    public static final long MAX_TIMEOUT_MS = 150000;
    public static final String NOTHING_READ = "本次任务没有打开 App,也没有读到任何材料";
    public static final String NOT_EVERY_CRITERION = "核查器没有逐条核对每一条标准";
    public static final String NOT_IN_READS = "回答的依据在读到的界面、网页或命令输出里都找不到";
    private static final long PER_IMAGE_MS = 20000;
    private static final long PER_KB_MS = 1000;
    public static final long TIMEOUT_MS = 60000;
    private static final int TRIM_ACTIONS = 10;
    private static final int TRIM_CHARS = 3000;
    private static final int TRIM_EXCERPT_CHARS = 3000;
    private static final int TRIM_FRESH_CHARS = 6000;
    public static final String TRUNCATED = "回答依据的是屏上被截断的文字(以…结尾),只看到了一部分,没能完整核实";
    private final ImageOps ops;
    private final ChatModel textModel;
    private final ChatModel visionModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> STATUSES = SetsKt.setOf(new String[]{"met", "unmet", "unknown"});
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.verify.Verifier$$ExternalSyntheticLambda0
        public final Object invoke() {
            return Verifier.PROMPT_delegate$lambda$17();
        }
    });

    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verdict.values().length];
            try {
                iArr[Verdict.Pass.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Verdict.Fail.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Verdict.CannotVerify.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.verify.Verifier$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.verify.Verifier", f = "Verifier.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {164}, m = "ask", n = {"unparsed"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Verifier.this.ask(null, null, null, null, null, null, 0, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.verify.Verifier$verify$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.verify.Verifier", f = "Verifier.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, 1, 1, 1, 1, 1, 1, 1, 1}, l = {124, 128}, m = "verify", n = {"this", "goal", "criteria", "answer", "evidence", "earlierGoals", "chosen", "reads", Verifier.IMAGE, "model", "this", "goal", "criteria", "answer", "evidence", "earlierGoals", "reads", Verifier.IMAGE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class C00191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00191(Continuation<? super C00191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Verifier.this.verify(null, null, null, null, null, (Continuation) this);
        }
    }

    public Verifier(ChatModel textModel, ChatModel visionModel, ImageOps ops) {
        Intrinsics.checkNotNullParameter(textModel, "textModel");
        this.textModel = textModel;
        this.visionModel = visionModel;
        this.ops = ops;
    }

    public /* synthetic */ Verifier(ChatModel chatModel, ChatModel chatModel2, ImageOps imageOps, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, chatModel2, (i & 4) != 0 ? null : imageOps);
    }

    public final boolean getWantsImage() {
        return this.visionModel != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object verify$default(Verifier verifier, String str, Criteria criteria, String str2, Evidence evidence, List list, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            list = CollectionsKt.emptyList();
        }
        return verifier.verify(str, criteria, str2, evidence, list, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:30:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:41:0x014e  */
    /* JADX WARN: Code duplicated, block: B:42:0x015c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0160  */
    /* JADX WARN: Code duplicated, block: B:46:0x016c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0174  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0204  */
    /* JADX WARN: Code duplicated, block: B:66:0x0209  */
    /* JADX WARN: Code duplicated, block: B:69:0x0228  */
    /* JADX WARN: Code duplicated, block: B:71:0x0239  */
    /* JADX WARN: Code duplicated, block: B:73:0x024c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0261  */
    /* JADX WARN: Code duplicated, block: B:76:0x0267  */
    /* JADX WARN: Code duplicated, block: B:77:0x026a  */
    /* JADX WARN: Code duplicated, block: B:79:0x026e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0271  */
    /* JADX WARN: Code duplicated, block: B:83:0x027e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0282  */
    /* JADX WARN: Code duplicated, block: B:87:0x028e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0296  */
    /* JADX WARN: Code duplicated, block: B:91:0x029d  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[SYNTHETIC] */
    public final Object verify(String goal, Criteria criteria, String answer, Evidence evidence, List<String> list, Continuation<? super Verification> continuation) throws NoWhenBranchMatchedException {
        C00191 c00191;
        ChatModel chatModel;
        ChatModel model;
        List<Observation> list2;
        boolean z;
        Object objAsk;
        Verifier verifier;
        Criteria criteria2;
        byte[] image;
        List<String> list3;
        List<String> list4;
        String answer2;
        String goal2;
        Evidence evidence2;
        Asked first;
        Verifier verifier2;
        String goal3;
        Criteria criteria3;
        String answer3;
        Evidence evidence3;
        List<String> list5;
        List<String> list6;
        byte[] image2;
        Object objAsk2;
        List<String> list7;
        List<String> list8;
        Verifier verifier3;
        String answer4;
        String goal4;
        Evidence evidence4;
        Verification v;
        String str;
        String str2;
        List<String> list9;
        boolean z2;
        Asked second;
        if (continuation instanceof C00191) {
            c00191 = (C00191) continuation;
            if ((c00191.label & Integer.MIN_VALUE) != 0) {
                c00191.label -= Integer.MIN_VALUE;
            } else {
                c00191 = new C00191(continuation);
            }
        } else {
            c00191 = new C00191(continuation);
        }
        Object $result = c00191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00191.label) {
            case SPAN_FLAGS_DO_NOT_USE_VALUE:
                ResultKt.throwOnFailure($result);
                List<Observation> listForAnswer = evidence.getLedger().forAnswer(goal, answer);
                List<String> listSources = evidence.sources(listForAnswer);
                if (evidence.getProtected() && listSources.isEmpty()) {
                    return cannot("结果页受系统防截屏保护,看不到画面,没法核实");
                }
                byte[] freshImage = evidence.getFreshImage();
                if (freshImage == null) {
                    freshImage = null;
                } else {
                    if (((this.visionModel == null || evidence.getProtected()) ? 0 : 1) == 0) {
                        freshImage = null;
                    }
                }
                byte[] image3 = freshImage;
                if (image3 != null) {
                    chatModel = this.visionModel;
                    Intrinsics.checkNotNull(chatModel);
                } else {
                    chatModel = this.textModel;
                }
                ChatModel model2 = chatModel;
                c00191.L$0 = this;
                c00191.L$1 = goal;
                c00191.L$2 = criteria;
                c00191.L$3 = answer;
                c00191.L$4 = evidence;
                c00191.L$5 = list;
                c00191.L$6 = listForAnswer;
                c00191.L$7 = listSources;
                c00191.L$8 = image3;
                c00191.L$9 = model2;
                c00191.label = 1;
                model = model2;
                list2 = listForAnswer;
                z = true;
                objAsk = ask(model2, goal, criteria, answer, evidence, list2, 6000, list, image3, c00191);
                if (objAsk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                verifier = this;
                criteria2 = criteria;
                image = image3;
                list3 = listSources;
                list4 = list;
                answer2 = answer;
                goal2 = goal;
                evidence2 = evidence;
                first = (Asked) objAsk;
                if (first instanceof Asked.Done) {
                    v = ((Asked.Done) first).getV();
                    str = goal2;
                    str2 = answer2;
                    list9 = list3;
                } else {
                    if (first instanceof Asked.Failed) {
                        return verifier.cannot(((Asked.Failed) first).getReason());
                    }
                    if (Intrinsics.areEqual(first, Asked.TimedOut.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Evidence evidenceTrimmed = verifier.trimmed(evidence2);
                    c00191.L$0 = verifier;
                    c00191.L$1 = goal2;
                    c00191.L$2 = criteria2;
                    c00191.L$3 = answer2;
                    c00191.L$4 = evidence2;
                    c00191.L$5 = list4;
                    c00191.L$6 = list3;
                    c00191.L$7 = image;
                    c00191.L$8 = null;
                    c00191.L$9 = null;
                    c00191.label = 2;
                    verifier2 = verifier;
                    goal3 = goal2;
                    criteria3 = criteria2;
                    answer3 = answer2;
                    evidence3 = evidence2;
                    list5 = list4;
                    list6 = list3;
                    image2 = image;
                    objAsk2 = verifier.ask(model, goal2, criteria2, answer2, evidenceTrimmed, list2, 3000, list4, image, c00191);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list7 = list5;
                    list8 = list6;
                    verifier3 = verifier2;
                    criteria2 = criteria3;
                    answer4 = answer3;
                    goal4 = goal3;
                    evidence4 = evidence3;
                    second = (Asked) objAsk2;
                    if (!(second instanceof Asked.Done)) {
                        if (second instanceof Asked.Failed) {
                            return verifier3.cannot(((Asked.Failed) second).getReason());
                        }
                        if (Intrinsics.areEqual(second, Asked.TimedOut.INSTANCE)) {
                            return verifier3.cannot("核查超时");
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    evidence2 = evidence4;
                    str2 = answer4;
                    v = ((Asked.Done) second).getV();
                    image = image2;
                    list9 = list8;
                    list4 = list7;
                    str = goal4;
                }
                switch (WhenMappings.$EnumSwitchMapping$0[v.getVerdict().ordinal()]) {
                    case 1:
                        if (v.getChecks().size() < criteria2.getItems().size()) {
                            return Verification.copy$default(v, Verdict.CannotVerify, null, NOT_EVERY_CRITERION, null, null, 26, null);
                        }
                        if (evidence2.getNothingRead()) {
                            return v;
                        }
                        Companion companion = INSTANCE;
                        if (image != null) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        return companion.backstop$core(v, str, str2, list9, z2, evidence2.getToday());
                    case 2:
                        if (criteria2.getFallback()) {
                            if (list4.isEmpty() ? false : z) {
                                return Verification.copy$default(v, Verdict.CannotVerify, null, FOLLOW_UP_UNCLEAR, null, null, 26, null);
                            }
                        }
                        return StringsKt.isBlank(v.getReason()) ? Verification.copy$default(v, null, null, FAIL_WITHOUT_REASON, null, null, 27, null) : v;
                    case 3:
                        return v;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                ChatModel model3 = (ChatModel) c00191.L$9;
                byte[] image4 = (byte[]) c00191.L$8;
                List<String> list10 = (List) c00191.L$7;
                List<Observation> list11 = (List) c00191.L$6;
                List<String> list12 = (List) c00191.L$5;
                Evidence evidence5 = (Evidence) c00191.L$4;
                answer2 = (String) c00191.L$3;
                Criteria criteria4 = (Criteria) c00191.L$2;
                String goal5 = (String) c00191.L$1;
                Verifier verifier4 = (Verifier) c00191.L$0;
                ResultKt.throwOnFailure($result);
                model = model3;
                image = image4;
                list2 = list11;
                verifier = verifier4;
                objAsk = $result;
                z = true;
                list3 = list10;
                list4 = list12;
                goal2 = goal5;
                evidence2 = evidence5;
                criteria2 = criteria4;
                first = (Asked) objAsk;
                if (first instanceof Asked.Done) {
                    v = ((Asked.Done) first).getV();
                    str = goal2;
                    str2 = answer2;
                    list9 = list3;
                } else {
                    if (first instanceof Asked.Failed) {
                        return verifier.cannot(((Asked.Failed) first).getReason());
                    }
                    if (Intrinsics.areEqual(first, Asked.TimedOut.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Evidence evidenceTrimmed2 = verifier.trimmed(evidence2);
                    c00191.L$0 = verifier;
                    c00191.L$1 = goal2;
                    c00191.L$2 = criteria2;
                    c00191.L$3 = answer2;
                    c00191.L$4 = evidence2;
                    c00191.L$5 = list4;
                    c00191.L$6 = list3;
                    c00191.L$7 = image;
                    c00191.L$8 = null;
                    c00191.L$9 = null;
                    c00191.label = 2;
                    verifier2 = verifier;
                    goal3 = goal2;
                    criteria3 = criteria2;
                    answer3 = answer2;
                    evidence3 = evidence2;
                    list5 = list4;
                    list6 = list3;
                    image2 = image;
                    objAsk2 = verifier.ask(model, goal2, criteria2, answer2, evidenceTrimmed2, list2, 3000, list4, image, c00191);
                    if (objAsk2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list7 = list5;
                    list8 = list6;
                    verifier3 = verifier2;
                    criteria2 = criteria3;
                    answer4 = answer3;
                    goal4 = goal3;
                    evidence4 = evidence3;
                    second = (Asked) objAsk2;
                    if (!(second instanceof Asked.Done)) {
                        if (second instanceof Asked.Failed) {
                            return verifier3.cannot(((Asked.Failed) second).getReason());
                        }
                        if (Intrinsics.areEqual(second, Asked.TimedOut.INSTANCE)) {
                            return verifier3.cannot("核查超时");
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    evidence2 = evidence4;
                    str2 = answer4;
                    v = ((Asked.Done) second).getV();
                    image = image2;
                    list9 = list8;
                    list4 = list7;
                    str = goal4;
                }
                switch (WhenMappings.$EnumSwitchMapping$0[v.getVerdict().ordinal()]) {
                    case 1:
                        if (v.getChecks().size() < criteria2.getItems().size()) {
                            return Verification.copy$default(v, Verdict.CannotVerify, null, NOT_EVERY_CRITERION, null, null, 26, null);
                        }
                        if (evidence2.getNothingRead()) {
                            return v;
                        }
                        Companion companion2 = INSTANCE;
                        if (image != null) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        return companion2.backstop$core(v, str, str2, list9, z2, evidence2.getToday());
                    case 2:
                        if (criteria2.getFallback()) {
                            if (list4.isEmpty() ? false : z) {
                                return Verification.copy$default(v, Verdict.CannotVerify, null, FOLLOW_UP_UNCLEAR, null, null, 26, null);
                            }
                        }
                        if (StringsKt.isBlank(v.getReason())) {
                        }
                    case 3:
                        return v;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 2:
                byte[] image5 = (byte[]) c00191.L$7;
                list8 = (List) c00191.L$6;
                list7 = (List) c00191.L$5;
                evidence4 = (Evidence) c00191.L$4;
                answer4 = (String) c00191.L$3;
                criteria2 = (Criteria) c00191.L$2;
                goal4 = (String) c00191.L$1;
                verifier3 = (Verifier) c00191.L$0;
                ResultKt.throwOnFailure($result);
                image2 = image5;
                objAsk2 = $result;
                z = true;
                second = (Asked) objAsk2;
                if (!(second instanceof Asked.Done)) {
                    if (second instanceof Asked.Failed) {
                        return verifier3.cannot(((Asked.Failed) second).getReason());
                    }
                    if (Intrinsics.areEqual(second, Asked.TimedOut.INSTANCE)) {
                        return verifier3.cannot("核查超时");
                    }
                    throw new NoWhenBranchMatchedException();
                }
                evidence2 = evidence4;
                str2 = answer4;
                v = ((Asked.Done) second).getV();
                image = image2;
                list9 = list8;
                list4 = list7;
                str = goal4;
                switch (WhenMappings.$EnumSwitchMapping$0[v.getVerdict().ordinal()]) {
                    case 1:
                        if (v.getChecks().size() < criteria2.getItems().size()) {
                            return Verification.copy$default(v, Verdict.CannotVerify, null, NOT_EVERY_CRITERION, null, null, 26, null);
                        }
                        if (evidence2.getNothingRead()) {
                            return v;
                        }
                        Companion companion3 = INSTANCE;
                        if (image != null) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        return companion3.backstop$core(v, str, str2, list9, z2, evidence2.getToday());
                    case 2:
                        if (criteria2.getFallback()) {
                            if (list4.isEmpty() ? false : z) {
                                return Verification.copy$default(v, Verdict.CannotVerify, null, FOLLOW_UP_UNCLEAR, null, null, 26, null);
                            }
                        }
                        if (StringsKt.isBlank(v.getReason())) {
                        }
                    case 3:
                        return v;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final Verification cannot(String reason) {
        return new Verification(Verdict.CannotVerify, CollectionsKt.emptyList(), reason, null, null, 24, null);
    }

    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/verify/Verifier$Asked;", "", "Done", "Failed", "TimedOut", "Lcom/mibot/core/verify/Verifier$Asked$Done;", "Lcom/mibot/core/verify/Verifier$Asked$Failed;", "Lcom/mibot/core/verify/Verifier$Asked$TimedOut;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    private interface Asked {

        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/verify/Verifier$Asked$Done;", "Lcom/mibot/core/verify/Verifier$Asked;", "v", "Lcom/mibot/core/verify/Verification;", "<init>", "(Lcom/mibot/core/verify/Verification;)V", "getV", "()Lcom/mibot/core/verify/Verification;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        public static final class Done implements Asked {
            private final Verification v;

            public Done(Verification v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.v = v;
            }

            public final Verification getV() {
                return this.v;
            }
        }

        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/verify/Verifier$Asked$Failed;", "Lcom/mibot/core/verify/Verifier$Asked;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        public static final class Failed implements Asked {
            private final String reason;

            public Failed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/verify/Verifier$Asked$TimedOut;", "Lcom/mibot/core/verify/Verifier$Asked;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        public static final /* data */ class TimedOut implements Asked {
            public static final TimedOut INSTANCE = new TimedOut();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TimedOut)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 489853679;
            }

            public String toString() {
                return "TimedOut";
            }

            private TimedOut() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ask(ChatModel model, String goal, Criteria criteria, String answer, Evidence evidence, List<Observation> list, int budget, List<String> list2, byte[] image, Continuation<? super Asked> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
        Ref.BooleanRef unparsed;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    String body = request(goal, criteria, answer, evidence, INSTANCE.excerpts$core(goal, answer, list, budget, evidence.getToday()), list2);
                    Part[] partArr = new Part[2];
                    partArr[0] = new Part.Text(body);
                    partArr[1] = image != null ? ModelImage.part$default(ModelImage.INSTANCE, image, this.ops, (Integer) null, 4, (Object) null) : null;
                    List parts = CollectionsKt.listOfNotNull(partArr);
                    Ref.BooleanRef unparsed2 = new Ref.BooleanRef();
                    long jTimeoutMs = INSTANCE.timeoutMs(body.length(), image != null ? 1 : 0);
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(model, parts, unparsed2, null);
                    anonymousClass2.L$0 = unparsed2;
                    anonymousClass2.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jTimeoutMs, anonymousClass3, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unparsed = unparsed2;
                    break;
                case 1:
                    unparsed = (Ref.BooleanRef) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Verification it = (Verification) objWithTimeoutOrNull;
            if (it != null) {
                return new Asked.Done(it);
            }
            return unparsed.element ? new Asked.Failed("核查器的回复无法解析") : Asked.TimedOut.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
            }
            return new Asked.Failed("核查器出错:" + message);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.verify.Verifier$ask$2, reason: invalid class name */
    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/verify/Verification;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.verify.Verifier$ask$2", f = "Verifier.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Verification>, Object> {
        final /* synthetic */ ChatModel $model;
        final /* synthetic */ List<Part> $parts;
        final /* synthetic */ Ref.BooleanRef $unparsed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ChatModel chatModel, List<? extends Part> list, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$model = chatModel;
            this.$parts = list;
            this.$unparsed = booleanRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$model, this.$parts, this.$unparsed, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Verification> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objCompleteParsed = ModelJson.INSTANCE.completeParsed(this.$model, Verifier.INSTANCE.getPROMPT(), CollectionsKt.listOf(new Message(Role.User, this.$parts, Author.Mika)), new AnonymousClass1(Verifier.INSTANCE), (Continuation) this);
                    if (objCompleteParsed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCompleteParsed;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Verification it = (Verification) $result;
            this.$unparsed.element = it == null;
            return $result;
        }

        /* JADX INFO: renamed from: com.mibot.core.verify.Verifier$ask$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Verifier.kt */
        @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Verification> {
            AnonymousClass1(Object obj) {
                super(1, obj, Companion.class, "parse", "parse$core(Ljava/lang/String;)Lcom/mibot/core/verify/Verification;", 0);
            }

            public final Verification invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Companion) this.receiver).parse$core(p0);
            }
        }
    }

    private final Evidence trimmed(Evidence e) {
        List<Observation> listTrimmedFresh = trimmedFresh(e.getFresh());
        byte[] freshImage = e.getFreshImage();
        EvidenceLedger ledger = e.getLedger();
        List listTakeLast = CollectionsKt.takeLast(e.getActions(), 10);
        boolean z = e.getProtected();
        boolean appOpened = e.getAppOpened();
        List<String> takeovers = e.getTakeovers();
        Iterable $this$map$iv = e.getUserFacts();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.take(it, 3000));
            $this$map$iv = $this$map$iv;
        }
        return new Evidence(listTrimmedFresh, freshImage, ledger, listTakeLast, z, appOpened, takeovers, (List) destination$iv$iv, e.getNowMs(), e.getZone());
    }

    private final List<Observation> trimmedFresh(List<Observation> fresh) {
        Observation it;
        int room = 6000;
        List<Observation> $this$mapNotNull$iv = fresh;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Observation o = (Observation) element$iv$iv$iv;
            if (room <= 0) {
                it = null;
            } else {
                it = Observation.copy$default(o, (ObsKind) null, StringsKt.take(o.getText(), room), (String) null, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4093, (Object) null);
                room -= it.getText().length() + 1;
            }
            if (it != null) {
                destination$iv$iv.add(it);
            }
        }
        return (List) destination$iv$iv;
    }

    private final String request(String goal, Criteria c, String answer, Evidence e, List<Observation> shown, List<String> earlierGoals) {
        String str;
        JsonObjectBuilder $this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411;
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "goal", goal);
        if (!earlierGoals.isEmpty()) {
            List<String> $this$map$iv = earlierGoals;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            builder$iv.put("earlierGoals", new JsonArray((List) destination$iv$iv));
        }
        Iterable $this$map$iv2 = c.getItems();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String p1 = (String) item$iv$iv2;
            destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p1));
        }
        builder$iv.put("criteria", new JsonArray((List) destination$iv$iv2));
        if (c.getFallback()) {
            JsonElementBuildersKt.put(builder$iv, "criteriaNote", "没有另列标准,criteria 只是用户原话本身,请对照用户的目标核对");
        }
        JsonElementBuildersKt.put(builder$iv, "kind", c.getKind());
        JsonElementBuildersKt.put(builder$iv, "answer", answer);
        if (e.getNothingRead()) {
            str = NOTHING_READ;
        } else {
            String strFreshShown = INSTANCE.freshShown(goal, answer, e);
            if (StringsKt.isBlank(strFreshShown)) {
                strFreshShown = e.getProtected() ? "(页面受防截屏保护,读不到)" : "(没读到文字)";
            }
            str = strFreshShown;
        }
        JsonElementBuildersKt.put(builder$iv, "freshLook", str);
        List<Observation> $this$map$iv3 = shown;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            Observation r = (Observation) item$iv$iv3;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            if (r.getStep() > 0) {
                $this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411 = builder$iv2;
                JsonElementBuildersKt.put($this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411, "step", Integer.valueOf(r.getStep()));
            } else {
                $this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411 = builder$iv2;
            }
            JsonElementBuildersKt.put($this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411, "kind", r.getKind().getWire());
            String it = r.getSource();
            if (it != null) {
                JsonElementBuildersKt.put($this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411, "source", it);
            }
            String it2 = r.getWhere();
            if (it2 != null) {
                JsonElementBuildersKt.put($this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411, "where", it2);
            }
            String it3 = r.getTitle();
            if (it3 != null) {
                JsonElementBuildersKt.put($this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411, "title", it3);
            }
            JsonElementBuildersKt.put($this$request_u24lambda_u2416_u24lambda_u2412_u24lambda_u2411, "text", r.getText());
            destination$iv$iv3.add(builder$iv2.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject;
        }
        builder$iv.put("ledger", new JsonArray((List) destination$iv$iv3));
        Iterable $this$map$iv4 = e.getActions();
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv4 : $this$map$iv4) {
            String p2 = (String) item$iv$iv4;
            destination$iv$iv4.add(JsonElementKt.JsonPrimitive(p2));
        }
        builder$iv.put("actions", new JsonArray((List) destination$iv$iv4));
        if (!e.getTakeovers().isEmpty()) {
            Iterable $this$map$iv5 = e.getTakeovers();
            Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
            for (Object item$iv$iv5 : $this$map$iv5) {
                String p3 = (String) item$iv$iv5;
                destination$iv$iv5.add(JsonElementKt.JsonPrimitive(p3));
            }
            builder$iv.put("takeovers", new JsonArray((List) destination$iv$iv5));
        }
        if (!e.getUserFacts().isEmpty()) {
            Iterable $this$map$iv6 = e.getUserFacts();
            Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
            for (Object item$iv$iv6 : $this$map$iv6) {
                String p4 = (String) item$iv$iv6;
                destination$iv$iv6.add(JsonElementKt.JsonPrimitive(p4));
            }
            builder$iv.put("userFacts", new JsonArray((List) destination$iv$iv6));
        }
        JsonObject material = builder$iv.build();
        return "下面是待核对的材料(JSON,字段说明见系统提示):\n" + material;
    }

    /* JADX INFO: compiled from: Verifier.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nJE\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010'\u001a\u00020\n2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0002\b*J \u0010+\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-H\u0002JG\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100\"2\u0006\u00102\u001a\u0002032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0002\b4J\u0017\u00105\u001a\u0004\u0018\u00010/2\u0006\u00106\u001a\u00020\u0010H\u0000¢\u0006\u0002\b7R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u00068"}, d2 = {"Lcom/mibot/core/verify/Verifier$Companion;", "", "<init>", "()V", "TIMEOUT_MS", "", "MAX_TIMEOUT_MS", "PER_IMAGE_MS", "PER_KB_MS", "TRIM_FRESH_CHARS", "", "TRIM_CHARS", "TRIM_ACTIONS", "TRIM_EXCERPT_CHARS", "FRESH_CHARS", "IMAGE", "", "timeoutMs", "textChars", "images", "NOT_IN_READS", "NOT_EVERY_CRITERION", "FAIL_WITHOUT_REASON", "FOLLOW_UP_UNCLEAR", "NOTHING_READ", "TRUNCATED", "STATUSES", "", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "excerpts", "", "Lcom/mibot/core/observation/Observation;", "goal", "answer", "chosen", "budget", "today", "Ljava/time/LocalDate;", "excerpts$core", "freshShown", "e", "Lcom/mibot/core/verify/Evidence;", "backstop", "Lcom/mibot/core/verify/Verification;", "v", "screens", "imageSent", "", "backstop$core", "parse", "text", "parse$core", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long timeoutMs(int textChars, int images) {
            return Math.min(Verifier.MAX_TIMEOUT_MS, (((long) images) * Verifier.PER_IMAGE_MS) + Verifier.TIMEOUT_MS + (((long) (textChars / 1024)) * 1000));
        }

        public final String getPROMPT() {
            return (String) Verifier.PROMPT$delegate.getValue();
        }

        public static /* synthetic */ List excerpts$core$default(Companion companion, String str, String str2, List list, int i, LocalDate localDate, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                localDate = null;
            }
            return companion.excerpts$core(str, str2, list, i, localDate);
        }

        public final List<Observation> excerpts$core(String goal, String answer, List<Observation> chosen, int budget, LocalDate today) {
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(chosen, "chosen");
            List<Observation> $this$map$iv = chosen;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Observation it = (Observation) item$iv$iv;
                destination$iv$iv.add(Grounding.INSTANCE.hitLines(goal, answer, it.getText(), today));
            }
            List hits = (List) destination$iv$iv;
            for (int ctx = 2; -1 < ctx; ctx--) {
                List<Observation> $this$mapIndexed$iv = chosen;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                int index$iv$iv = 0;
                for (Object item$iv$iv2 : $this$mapIndexed$iv) {
                    int index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    int i = index$iv$iv;
                    Collection destination$iv$iv3 = destination$iv$iv2;
                    destination$iv$iv3.add(EvidenceLedger.Companion.excerpt$default(EvidenceLedger.INSTANCE, ((Observation) item$iv$iv2).getText(), (Set) hits.get(i), ctx, 0, false, 24, null));
                    destination$iv$iv2 = destination$iv$iv3;
                    index$iv$iv = index$iv$iv2;
                }
                List<String> ex = (List) destination$iv$iv2;
                int length = 0;
                for (String it2 : ex) {
                    length += it2.length();
                }
                if (length <= budget) {
                    List<Observation> $this$mapIndexed$iv2 = chosen;
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                    int index$iv$iv3 = 0;
                    for (Object item$iv$iv3 : $this$mapIndexed$iv2) {
                        int index$iv$iv4 = index$iv$iv3 + 1;
                        if (index$iv$iv3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        destination$iv$iv4.add(Observation.copy$default((Observation) item$iv$iv3, (ObsKind) null, (String) ex.get(index$iv$iv3), (String) null, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4093, (Object) null));
                        index$iv$iv3 = index$iv$iv4;
                    }
                    return (List) destination$iv$iv4;
                }
            }
            int cap = Math.max(EvidenceLedger.MIN_EXCERPT, budget / RangesKt.coerceAtLeast(chosen.size(), 1));
            List<Observation> $this$mapIndexed$iv3 = chosen;
            Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv3, 10));
            int index$iv$iv5 = 0;
            for (Object item$iv$iv4 : $this$mapIndexed$iv3) {
                int index$iv$iv6 = index$iv$iv5 + 1;
                if (index$iv$iv5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Observation r = (Observation) item$iv$iv4;
                int i2 = index$iv$iv5;
                int i3 = cap;
                int cap2 = cap;
                Collection destination$iv$iv6 = destination$iv$iv5;
                destination$iv$iv6.add(Observation.copy$default(r, (ObsKind) null, EvidenceLedger.Companion.excerpt$default(EvidenceLedger.INSTANCE, r.getText(), (Set) hits.get(i2), 0, i3, false, 16, null), (String) null, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4093, (Object) null));
                destination$iv$iv5 = destination$iv$iv6;
                index$iv$iv5 = index$iv$iv6;
                cap = cap2;
            }
            return (List) destination$iv$iv5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String freshShown(String goal, String answer, Evidence e) {
            String t = e.getFreshText();
            return t.length() <= 4000 ? t : EvidenceLedger.INSTANCE.excerpt(t, Grounding.INSTANCE.hitLines(goal, answer, t, e.getToday()), 1, 4000, true);
        }

        public static /* synthetic */ Verification backstop$core$default(Companion companion, Verification verification, String str, String str2, List list, boolean z, LocalDate localDate, int i, Object obj) {
            if ((i & 32) != 0) {
                localDate = null;
            }
            return companion.backstop$core(verification, str, str2, list, z, localDate);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:69:0x0158  */
        public final Verification backstop$core(Verification v, String goal, String answer, List<String> screens, boolean imageSent, LocalDate today) throws NoWhenBranchMatchedException, IOException {
            boolean z;
            Verification result;
            boolean z2;
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(screens, "screens");
            Grounding.Result g = Grounding.INSTANCE.check(goal, answer, screens, today);
            Boolean found = g.getFound();
            boolean z3 = true;
            if (Intrinsics.areEqual(found, true)) {
                z = true;
            } else if (Intrinsics.areEqual(found, false)) {
                z = false;
            } else {
                if (found != null) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterable $this$any$iv = v.getChecks();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it.next();
                        CriterionCheck it2 = (CriterionCheck) element$iv;
                        if (Intrinsics.areEqual(it2.getStatus(), "met") && it2.getQuote() != null && Grounding.INSTANCE.quoteInReads(it2.getQuote(), screens)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
            }
            boolean ok = z;
            Iterable $this$map$iv = g.getUnmatched();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((Grounding.Claim) item$iv$iv).getText());
            }
            List missing = (List) destination$iv$iv;
            if (ok) {
                result = v;
            } else if (imageSent) {
                Iterable $this$all$iv = g.getUnmatched();
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    Iterator it3 = $this$all$iv.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object element$iv2 = it3.next();
                        if (!((Grounding.Claim) element$iv2).getVisualOnly()) {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (z2) {
                    if (!g.getAnchored()) {
                        Iterable $this$none$iv = g.getUnmatched();
                        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                            Iterator it4 = $this$none$iv.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    z3 = true;
                                    break;
                                }
                                Object element$iv3 = it4.next();
                                if (((Grounding.Claim) element$iv3).getKind() == Grounding.Kind.Quote) {
                                    z3 = false;
                                    break;
                                }
                            }
                        }
                        if (!z3) {
                            result = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, missing, 10, null);
                        }
                    }
                    result = Verification.copy$default(v, null, null, null, Verifier.IMAGE, missing, 7, null);
                } else {
                    result = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, missing, 10, null);
                }
            } else {
                result = Verification.copy$default(v, Verdict.CannotVerify, null, Verifier.NOT_IN_READS, null, missing, 10, null);
            }
            return (result.getVerdict() == Verdict.Pass && Grounding.INSTANCE.builtOnTruncated(answer, screens)) ? Verification.copy$default(result, Verdict.CannotVerify, null, Verifier.TRUNCATED, null, null, 26, null) : result;
        }

        /* JADX WARN: Code duplicated, block: B:115:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:117:0x0204  */
        /* JADX WARN: Code duplicated, block: B:120:0x0209  */
        /* JADX WARN: Code duplicated, block: B:124:0x0236  */
        /* JADX WARN: Code duplicated, block: B:125:0x0239  */
        /* JADX WARN: Code duplicated, block: B:127:0x023c  */
        /* JADX WARN: Code duplicated, block: B:130:0x024d  */
        /* JADX WARN: Code duplicated, block: B:132:0x0250  */
        /* JADX WARN: Code duplicated, block: B:135:0x025c  */
        /* JADX WARN: Code duplicated, block: B:138:0x0267  */
        /* JADX WARN: Code duplicated, block: B:141:0x0271  */
        /* JADX WARN: Code duplicated, block: B:146:0x028b  */
        /* JADX WARN: Code duplicated, block: B:147:0x028f  */
        /* JADX WARN: Code duplicated, block: B:149:0x0293  */
        /* JADX WARN: Code duplicated, block: B:151:0x029b  */
        /* JADX WARN: Code duplicated, block: B:154:0x02a6  */
        /* JADX WARN: Code duplicated, block: B:157:0x02b0  */
        /* JADX WARN: Code duplicated, block: B:162:0x02c8  */
        /* JADX WARN: Code duplicated, block: B:163:0x02cc  */
        /* JADX WARN: Code duplicated, block: B:170:0x020e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:171:0x02c5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:172:0x02c2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:173:? A[LOOP:1: B:155:0x02aa->B:173:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:174:0x0288 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:175:0x0285 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:176:? A[LOOP:2: B:139:0x026b->B:176:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:20:0x006e  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:55:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:59:0x0106  */
        /* JADX WARN: Code duplicated, block: B:61:0x0118  */
        /* JADX WARN: Code duplicated, block: B:62:0x011c  */
        /* JADX WARN: Code duplicated, block: B:64:0x011f  */
        /* JADX WARN: Code duplicated, block: B:65:0x0122  */
        /* JADX WARN: Code duplicated, block: B:67:0x013e  */
        /* JADX WARN: Code duplicated, block: B:68:0x0141  */
        /* JADX WARN: Code duplicated, block: B:70:0x0144  */
        /* JADX WARN: Code duplicated, block: B:99:0x01be  */
        public final Verification parse$core(String text) {
            String strReplace$default;
            Verdict verdict;
            JsonArray jsonArrayField;
            JsonArray jsonArray;
            Iterable iterableEmptyList;
            Collection destination$iv$iv;
            List checks;
            JsonPrimitive jsonPrimitiveField;
            JsonPrimitive jsonPrimitive;
            String string;
            List $this$any$iv;
            Iterator it;
            boolean z;
            CriterionCheck it2;
            Verdict effective;
            List $this$any$iv2;
            Iterator it3;
            boolean z2;
            CriterionCheck it4;
            String contentOrNull;
            JsonObject jsonObject;
            JsonObject o;
            JsonPrimitive jsonPrimitiveField2;
            JsonPrimitive jsonPrimitive2;
            CriterionCheck criterionCheck;
            String contentOrNull2;
            String criterion;
            String status;
            String p0;
            String contentOrNull3;
            String string2;
            String contentOrNull4;
            String string3;
            String strReplace$default2;
            Intrinsics.checkNotNullParameter(text, "text");
            JsonObject obj = ModelJson.INSTANCE.firstObject(text);
            if (obj == null) {
                return null;
            }
            int i = 3;
            char c = 0;
            JsonPrimitive jsonPrimitiveField3 = ModelJson.INSTANCE.field(obj, new String[]{"verdict", "result", "conclusion"});
            JsonPrimitive jsonPrimitive3 = jsonPrimitiveField3 instanceof JsonPrimitive ? jsonPrimitiveField3 : null;
            if (jsonPrimitive3 == null || (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null || (string3 = StringsKt.trim(contentOrNull4).toString()) == null) {
                strReplace$default = null;
            } else {
                String lowerCase = string3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null || (strReplace$default2 = StringsKt.replace$default(lowerCase, '-', '_', false, 4, (Object) null)) == null) {
                    strReplace$default = null;
                } else {
                    strReplace$default = StringsKt.replace$default(strReplace$default2, ' ', '_', false, 4, (Object) null);
                }
            }
            if (strReplace$default == null) {
                return null;
            }
            switch (strReplace$default) {
                case "failed":
                    if (!strReplace$default.equals("failed")) {
                        return null;
                    }
                    verdict = Verdict.Fail;
                    jsonArrayField = ModelJson.INSTANCE.field(obj, new String[]{"checks", "criteria_checks", "results"});
                    if (jsonArrayField instanceof JsonArray) {
                        jsonArray = jsonArrayField;
                    } else {
                        jsonArray = null;
                    }
                    iterableEmptyList = (List) jsonArray;
                    if (iterableEmptyList == null) {
                        iterableEmptyList = CollectionsKt.emptyList();
                    }
                    Iterable $this$mapNotNull$iv = iterableEmptyList;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        jsonObject = (JsonElement) element$iv$iv$iv;
                        if (jsonObject instanceof JsonObject) {
                            o = jsonObject;
                        } else {
                            o = null;
                        }
                        if (o == null) {
                            criterionCheck = null;
                        } else {
                            ModelJson modelJson = ModelJson.INSTANCE;
                            String[] strArr = new String[i];
                            strArr[c] = "criterion";
                            strArr[1] = "criteria";
                            strArr[2] = "item";
                            jsonPrimitiveField2 = modelJson.field(o, strArr);
                            if (jsonPrimitiveField2 instanceof JsonPrimitive) {
                                jsonPrimitive2 = jsonPrimitiveField2;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 == null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && (criterion = StringsKt.trim(contentOrNull2).toString()) != null) {
                                if ((criterion.length() > 0 ? (char) 1 : c) == 0) {
                                    criterion = null;
                                }
                                if (criterion != null) {
                                    ModelJson modelJson2 = ModelJson.INSTANCE;
                                    String[] strArr2 = new String[2];
                                    strArr2[c] = "status";
                                    strArr2[1] = "state";
                                    JsonPrimitive jsonPrimitiveField4 = modelJson2.field(o, strArr2);
                                    JsonPrimitive jsonPrimitive4 = jsonPrimitiveField4 instanceof JsonPrimitive ? jsonPrimitiveField4 : null;
                                    if (jsonPrimitive4 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null || (string2 = StringsKt.trim(contentOrNull3).toString()) == null) {
                                        status = "unknown";
                                    } else {
                                        status = string2.toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(status, "toLowerCase(...)");
                                        if (status == null) {
                                            status = "unknown";
                                        } else {
                                            if (!Verifier.STATUSES.contains(status)) {
                                                status = null;
                                            }
                                            if (status == null) {
                                                status = "unknown";
                                            }
                                        }
                                    }
                                    JsonPrimitive jsonPrimitiveField5 = ModelJson.INSTANCE.field(o, new String[]{"quote", "evidence"});
                                    JsonPrimitive jsonPrimitive5 = jsonPrimitiveField5 instanceof JsonPrimitive ? jsonPrimitiveField5 : null;
                                    if (jsonPrimitive5 != null) {
                                        JsonPrimitive it5 = jsonPrimitive5;
                                        if (!it5.isString()) {
                                            jsonPrimitive5 = null;
                                        }
                                        if (jsonPrimitive5 == null || (p0 = jsonPrimitive5.getContent()) == null || StringsKt.isBlank(p0)) {
                                            p0 = null;
                                        }
                                    } else {
                                        p0 = null;
                                    }
                                    criterionCheck = new CriterionCheck(criterion, status, p0);
                                }
                            }
                        }
                        if (criterionCheck != null) {
                            destination$iv$iv.add(criterionCheck);
                        }
                        i = 3;
                        c = 0;
                    }
                    checks = (List) destination$iv$iv;
                    jsonPrimitiveField = ModelJson.INSTANCE.field(obj, new String[]{"reason", "explanation"});
                    if (jsonPrimitiveField instanceof JsonPrimitive) {
                        jsonPrimitive = jsonPrimitiveField;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                        string = null;
                    } else {
                        string = StringsKt.trim(contentOrNull).toString();
                    }
                    if (string == null) {
                        string = "";
                    }
                    String reason = string;
                    $this$any$iv = checks;
                    if (($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                it2 = (CriterionCheck) element$iv;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        effective = Verdict.Fail;
                    } else if (verdict == Verdict.Pass) {
                        $this$any$iv2 = checks;
                        if (($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv2 = it3.next();
                                    it4 = (CriterionCheck) element$iv2;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            effective = Verdict.CannotVerify;
                        } else {
                            effective = verdict;
                        }
                    } else {
                        effective = verdict;
                    }
                    return new Verification(effective, checks, reason, null, null, 24, null);
                case "passed":
                    if (!strReplace$default.equals("passed")) {
                        return null;
                    }
                    verdict = Verdict.Pass;
                    jsonArrayField = ModelJson.INSTANCE.field(obj, new String[]{"checks", "criteria_checks", "results"});
                    if (jsonArrayField instanceof JsonArray) {
                        jsonArray = jsonArrayField;
                    } else {
                        jsonArray = null;
                    }
                    iterableEmptyList = (List) jsonArray;
                    if (iterableEmptyList == null) {
                        iterableEmptyList = CollectionsKt.emptyList();
                    }
                    Iterable $this$mapNotNull$iv2 = iterableEmptyList;
                    destination$iv$iv = new ArrayList();
                    while (r17.hasNext()) {
                        jsonObject = (JsonElement) element$iv$iv$iv;
                        if (jsonObject instanceof JsonObject) {
                            o = jsonObject;
                        } else {
                            o = null;
                        }
                        if (o == null) {
                            criterionCheck = null;
                        } else {
                            ModelJson modelJson3 = ModelJson.INSTANCE;
                            String[] strArr3 = new String[i];
                            strArr3[c] = "criterion";
                            strArr3[1] = "criteria";
                            strArr3[2] = "item";
                            jsonPrimitiveField2 = modelJson3.field(o, strArr3);
                            if (jsonPrimitiveField2 instanceof JsonPrimitive) {
                                jsonPrimitive2 = jsonPrimitiveField2;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            criterionCheck = jsonPrimitive2 == null ? null : null;
                        }
                        if (criterionCheck != null) {
                            destination$iv$iv.add(criterionCheck);
                        }
                        i = 3;
                        c = 0;
                    }
                    checks = (List) destination$iv$iv;
                    jsonPrimitiveField = ModelJson.INSTANCE.field(obj, new String[]{"reason", "explanation"});
                    if (jsonPrimitiveField instanceof JsonPrimitive) {
                        jsonPrimitive = jsonPrimitiveField;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    String reason2 = string;
                    $this$any$iv = checks;
                    if ($this$any$iv instanceof Collection) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv3 = it.next();
                                it2 = (CriterionCheck) element$iv3;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv4 = it.next();
                                it2 = (CriterionCheck) element$iv4;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        effective = Verdict.Fail;
                    } else if (verdict == Verdict.Pass) {
                        $this$any$iv2 = checks;
                        if ($this$any$iv2 instanceof Collection) {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv5 = it3.next();
                                    it4 = (CriterionCheck) element$iv5;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv6 = it3.next();
                                    it4 = (CriterionCheck) element$iv6;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z2) {
                            effective = Verdict.CannotVerify;
                        } else {
                            effective = verdict;
                        }
                    } else {
                        effective = verdict;
                    }
                    return new Verification(effective, checks, reason2, null, null, 24, null);
                case "cannotverify":
                case "cannot_verify":
                case "unknown":
                    if (!strReplace$default.equals("cannotverify")) {
                        return null;
                    }
                    verdict = Verdict.CannotVerify;
                    jsonArrayField = ModelJson.INSTANCE.field(obj, new String[]{"checks", "criteria_checks", "results"});
                    if (jsonArrayField instanceof JsonArray) {
                        jsonArray = jsonArrayField;
                    } else {
                        jsonArray = null;
                    }
                    iterableEmptyList = (List) jsonArray;
                    if (iterableEmptyList == null) {
                        iterableEmptyList = CollectionsKt.emptyList();
                    }
                    Iterable $this$mapNotNull$iv3 = iterableEmptyList;
                    destination$iv$iv = new ArrayList();
                    while (r17.hasNext()) {
                        jsonObject = (JsonElement) element$iv$iv$iv;
                        if (jsonObject instanceof JsonObject) {
                            o = jsonObject;
                        } else {
                            o = null;
                        }
                        if (o == null) {
                            criterionCheck = null;
                        } else {
                            ModelJson modelJson4 = ModelJson.INSTANCE;
                            String[] strArr4 = new String[i];
                            strArr4[c] = "criterion";
                            strArr4[1] = "criteria";
                            strArr4[2] = "item";
                            jsonPrimitiveField2 = modelJson4.field(o, strArr4);
                            if (jsonPrimitiveField2 instanceof JsonPrimitive) {
                                jsonPrimitive2 = jsonPrimitiveField2;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 == null) {
                            }
                        }
                        if (criterionCheck != null) {
                            destination$iv$iv.add(criterionCheck);
                        }
                        i = 3;
                        c = 0;
                    }
                    checks = (List) destination$iv$iv;
                    jsonPrimitiveField = ModelJson.INSTANCE.field(obj, new String[]{"reason", "explanation"});
                    if (jsonPrimitiveField instanceof JsonPrimitive) {
                        jsonPrimitive = jsonPrimitiveField;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    String reason3 = string;
                    $this$any$iv = checks;
                    if ($this$any$iv instanceof Collection) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv7 = it.next();
                                it2 = (CriterionCheck) element$iv7;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv8 = it.next();
                                it2 = (CriterionCheck) element$iv8;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        effective = Verdict.Fail;
                    } else if (verdict == Verdict.Pass) {
                        $this$any$iv2 = checks;
                        if ($this$any$iv2 instanceof Collection) {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv9 = it3.next();
                                    it4 = (CriterionCheck) element$iv9;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv10 = it3.next();
                                    it4 = (CriterionCheck) element$iv10;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z2) {
                            effective = Verdict.CannotVerify;
                        } else {
                            effective = verdict;
                        }
                    } else {
                        effective = verdict;
                    }
                    return new Verification(effective, checks, reason3, null, null, 24, null);
                case "fail":
                    if (!strReplace$default.equals("failed")) {
                        return null;
                    }
                    verdict = Verdict.Fail;
                    jsonArrayField = ModelJson.INSTANCE.field(obj, new String[]{"checks", "criteria_checks", "results"});
                    if (jsonArrayField instanceof JsonArray) {
                        jsonArray = jsonArrayField;
                    } else {
                        jsonArray = null;
                    }
                    iterableEmptyList = (List) jsonArray;
                    if (iterableEmptyList == null) {
                        iterableEmptyList = CollectionsKt.emptyList();
                    }
                    Iterable $this$mapNotNull$iv4 = iterableEmptyList;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv2 : $this$mapNotNull$iv4) {
                        jsonObject = (JsonElement) element$iv$iv$iv2;
                        if (jsonObject instanceof JsonObject) {
                            o = jsonObject;
                        } else {
                            o = null;
                        }
                        if (o == null) {
                            criterionCheck = null;
                        } else {
                            ModelJson modelJson5 = ModelJson.INSTANCE;
                            String[] strArr5 = new String[i];
                            strArr5[c] = "criterion";
                            strArr5[1] = "criteria";
                            strArr5[2] = "item";
                            jsonPrimitiveField2 = modelJson5.field(o, strArr5);
                            if (jsonPrimitiveField2 instanceof JsonPrimitive) {
                                jsonPrimitive2 = jsonPrimitiveField2;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 == null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && (criterion = StringsKt.trim(contentOrNull2).toString()) != null) {
                                if ((criterion.length() > 0 ? (char) 1 : c) == 0) {
                                    criterion = null;
                                }
                                if (criterion != null) {
                                    ModelJson modelJson6 = ModelJson.INSTANCE;
                                    String[] strArr6 = new String[2];
                                    strArr6[c] = "status";
                                    strArr6[1] = "state";
                                    JsonPrimitive jsonPrimitiveField6 = modelJson6.field(o, strArr6);
                                    JsonPrimitive jsonPrimitive6 = jsonPrimitiveField6 instanceof JsonPrimitive ? jsonPrimitiveField6 : null;
                                    if (jsonPrimitive6 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive6)) == null || (string2 = StringsKt.trim(contentOrNull3).toString()) == null) {
                                        status = "unknown";
                                    } else {
                                        status = string2.toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(status, "toLowerCase(...)");
                                        if (status == null) {
                                            status = "unknown";
                                        } else {
                                            if (!Verifier.STATUSES.contains(status)) {
                                                status = null;
                                            }
                                            if (status == null) {
                                                status = "unknown";
                                            }
                                        }
                                    }
                                    JsonPrimitive jsonPrimitiveField7 = ModelJson.INSTANCE.field(o, new String[]{"quote", "evidence"});
                                    JsonPrimitive jsonPrimitive7 = jsonPrimitiveField7 instanceof JsonPrimitive ? jsonPrimitiveField7 : null;
                                    if (jsonPrimitive7 != null) {
                                        JsonPrimitive it6 = jsonPrimitive7;
                                        if (!it6.isString()) {
                                            jsonPrimitive7 = null;
                                        }
                                        if (jsonPrimitive7 == null || (p0 = jsonPrimitive7.getContent()) == null || StringsKt.isBlank(p0)) {
                                            p0 = null;
                                        }
                                    } else {
                                        p0 = null;
                                    }
                                    criterionCheck = new CriterionCheck(criterion, status, p0);
                                }
                            }
                        }
                        if (criterionCheck != null) {
                            destination$iv$iv.add(criterionCheck);
                        }
                        i = 3;
                        c = 0;
                    }
                    checks = (List) destination$iv$iv;
                    jsonPrimitiveField = ModelJson.INSTANCE.field(obj, new String[]{"reason", "explanation"});
                    if (jsonPrimitiveField instanceof JsonPrimitive) {
                        jsonPrimitive = jsonPrimitiveField;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                        string = null;
                    } else {
                        string = StringsKt.trim(contentOrNull).toString();
                    }
                    if (string == null) {
                        string = "";
                    }
                    String reason4 = string;
                    $this$any$iv = checks;
                    if (($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv11 = it.next();
                                it2 = (CriterionCheck) element$iv11;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        effective = Verdict.Fail;
                    } else if (verdict == Verdict.Pass) {
                        $this$any$iv2 = checks;
                        if (($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv12 = it3.next();
                                    it4 = (CriterionCheck) element$iv12;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            effective = Verdict.CannotVerify;
                        } else {
                            effective = verdict;
                        }
                    } else {
                        effective = verdict;
                    }
                    return new Verification(effective, checks, reason4, null, null, 24, null);
                case "pass":
                    if (!strReplace$default.equals("passed")) {
                        return null;
                    }
                    verdict = Verdict.Pass;
                    jsonArrayField = ModelJson.INSTANCE.field(obj, new String[]{"checks", "criteria_checks", "results"});
                    if (jsonArrayField instanceof JsonArray) {
                        jsonArray = jsonArrayField;
                    } else {
                        jsonArray = null;
                    }
                    iterableEmptyList = (List) jsonArray;
                    if (iterableEmptyList == null) {
                        iterableEmptyList = CollectionsKt.emptyList();
                    }
                    Iterable $this$mapNotNull$iv5 = iterableEmptyList;
                    destination$iv$iv = new ArrayList();
                    while (r17.hasNext()) {
                        jsonObject = (JsonElement) element$iv$iv$iv2;
                        if (jsonObject instanceof JsonObject) {
                            o = jsonObject;
                        } else {
                            o = null;
                        }
                        if (o == null) {
                            criterionCheck = null;
                        } else {
                            ModelJson modelJson7 = ModelJson.INSTANCE;
                            String[] strArr7 = new String[i];
                            strArr7[c] = "criterion";
                            strArr7[1] = "criteria";
                            strArr7[2] = "item";
                            jsonPrimitiveField2 = modelJson7.field(o, strArr7);
                            if (jsonPrimitiveField2 instanceof JsonPrimitive) {
                                jsonPrimitive2 = jsonPrimitiveField2;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            criterionCheck = jsonPrimitive2 == null ? null : null;
                        }
                        if (criterionCheck != null) {
                            destination$iv$iv.add(criterionCheck);
                        }
                        i = 3;
                        c = 0;
                    }
                    checks = (List) destination$iv$iv;
                    jsonPrimitiveField = ModelJson.INSTANCE.field(obj, new String[]{"reason", "explanation"});
                    if (jsonPrimitiveField instanceof JsonPrimitive) {
                        jsonPrimitive = jsonPrimitiveField;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    String reason5 = string;
                    $this$any$iv = checks;
                    if ($this$any$iv instanceof Collection) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv13 = it.next();
                                it2 = (CriterionCheck) element$iv13;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv14 = it.next();
                                it2 = (CriterionCheck) element$iv14;
                                if (Intrinsics.areEqual(it2.getStatus(), "unmet")) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        effective = Verdict.Fail;
                    } else if (verdict == Verdict.Pass) {
                        $this$any$iv2 = checks;
                        if ($this$any$iv2 instanceof Collection) {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv15 = it3.next();
                                    it4 = (CriterionCheck) element$iv15;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv16 = it3.next();
                                    it4 = (CriterionCheck) element$iv16;
                                    if (Intrinsics.areEqual(it4.getStatus(), "unknown")) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (z2) {
                            effective = Verdict.CannotVerify;
                        } else {
                            effective = verdict;
                        }
                    } else {
                        effective = verdict;
                    }
                    return new Verification(effective, checks, reason5, null, null, 24, null);
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$17() {
        return Prompts.INSTANCE.role("verifier");
    }
}
