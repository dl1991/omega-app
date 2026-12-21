package com.mibot.core.agent;

import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.verify.AnswerSource;
import com.mibot.core.verify.AnswerSources;
import com.mibot.core.verify.Criteria;
import com.mibot.core.verify.CriterionCheck;
import com.mibot.core.verify.Evidence;
import com.mibot.core.verify.Grounding;
import com.mibot.core.verify.Verdict;
import com.mibot.core.verify.Verification;
import com.mibot.core.verify.Verifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: AnswerReview.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001'B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ>\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00100\u0016H\u0086@¢\u0006\u0002\u0010\u0018Jd\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00100\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0086@¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/mibot/core/agent/AnswerReview;", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "verifier", "Lcom/mibot/core/verify/Verifier;", "emit", "Lkotlin/Function1;", "Lcom/mibot/core/record/RunEvent;", "", "now", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/verify/Verifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "sourcesOnly", "", "Lcom/mibot/core/verify/AnswerSource;", "goal", "", "answer", "media", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "review", "Lcom/mibot/core/agent/AnswerReview$Review;", "step", "facts", "Lcom/mibot/core/agent/ReviewFacts;", "earlierGoals", "verifying", "(Ljava/lang/String;Ljava/lang/String;ILcom/mibot/core/agent/ReviewFacts;Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detail", "s", "detailOf", "Lkotlinx/serialization/json/JsonObject;", "v", "Lcom/mibot/core/verify/Verification;", "Review", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerReview {
    private final Function1<RunEvent, Unit> emit;
    private final Function0<Long> now;
    private final ToolDispatcher tools;
    private final Verifier verifier;

    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.mibot.core.agent.AnswerReview$review$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AnswerReview", f = "AnswerReview.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {66, 76, 77}, m = "review", n = {"this", "goal", "answer", "facts", "earlierGoals", "media", "verifying", "v", "step", "this", "goal", "answer", "facts", "earlierGoals", "v", "sources", "gaps", "step", "this", "sources", "gaps", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerReview.this.review(null, null, 0, null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.AnswerReview$sourcesOnly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.AnswerReview", f = "AnswerReview.kt", i = {0, 0, 0}, l = {45}, m = "sourcesOnly", n = {"goal", "answer", "media"}, s = {"L$0", "L$1", "L$2"})
    static final class C00191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00191(Continuation<? super C00191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerReview.this.sourcesOnly(null, null, null, (Continuation) this);
        }
    }

    public AnswerReview(ToolDispatcher tools, Verifier verifier, Function1<? super RunEvent, Unit> function1, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(function1, "emit");
        Intrinsics.checkNotNullParameter(function0, "now");
        this.tools = tools;
        this.verifier = verifier;
        this.emit = function1;
        this.now = function0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object sourcesOnly(String goal, String answer, Map<Integer, ? extends List<Integer>> map, Continuation<? super List<AnswerSource>> continuation) {
        C00191 c00191;
        Map<Integer, ? extends List<Integer>> map2;
        Object obj;
        String answer2;
        String goal2;
        AnswerSources answerSources;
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
            case 0:
                ResultKt.throwOnFailure($result);
                map2 = map;
                AnswerSources answerSources2 = AnswerSources.INSTANCE;
                ToolDispatcher toolDispatcher = this.tools;
                c00191.L$0 = goal;
                c00191.L$1 = answer;
                c00191.L$2 = map2;
                c00191.L$3 = answerSources2;
                c00191.label = 1;
                Object objEvidence$default = ToolDispatcher.evidence$default(toolDispatcher, false, false, c00191, 1, (Object) null);
                if (objEvidence$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objEvidence$default;
                answer2 = answer;
                goal2 = goal;
                answerSources = answerSources2;
                break;
                break;
            case 1:
                answerSources = (AnswerSources) c00191.L$3;
                Map<Integer, ? extends List<Integer>> map3 = (Map) c00191.L$2;
                answer2 = (String) c00191.L$1;
                goal2 = (String) c00191.L$0;
                ResultKt.throwOnFailure($result);
                map2 = map3;
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return answerSources.of(((Evidence) obj).getLedger(), goal2, answer2, map2);
    }

    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001Bc\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/agent/AnswerReview$Review;", "", "gaps", "", "", "objections", "sources", "Lcom/mibot/core/verify/AnswerSource;", "reviewed", "", "verified", "note", "verdict", "Lcom/mibot/core/verify/Verdict;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Lcom/mibot/core/verify/Verdict;)V", "getGaps", "()Ljava/util/List;", "getObjections", "getSources", "getReviewed", "()Z", "getVerified", "getNote", "()Ljava/lang/String;", "getVerdict", "()Lcom/mibot/core/verify/Verdict;", "unconfirmed", "getUnconfirmed", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Review {
        private final List<String> gaps;
        private final String note;
        private final List<String> objections;
        private final boolean reviewed;
        private final List<AnswerSource> sources;
        private final Verdict verdict;
        private final boolean verified;

        public Review() {
            this(null, null, null, false, false, null, null, 127, null);
        }

        public Review(List<String> list, List<String> list2, List<AnswerSource> list3, boolean reviewed, boolean verified, String note, Verdict verdict) {
            Intrinsics.checkNotNullParameter(list, "gaps");
            Intrinsics.checkNotNullParameter(list2, "objections");
            Intrinsics.checkNotNullParameter(list3, "sources");
            this.gaps = list;
            this.objections = list2;
            this.sources = list3;
            this.reviewed = reviewed;
            this.verified = verified;
            this.note = note;
            this.verdict = verdict;
        }

        public /* synthetic */ Review(List list, List list2, List list3, boolean z, boolean z2, String str, Verdict verdict, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : verdict);
        }

        public final List<String> getGaps() {
            return this.gaps;
        }

        public final List<String> getObjections() {
            return this.objections;
        }

        public final List<AnswerSource> getSources() {
            return this.sources;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getReviewed() {
            return this.reviewed;
        }

        public final Verdict getVerdict() {
            return this.verdict;
        }

        public final boolean getVerified() {
            return this.verified;
        }

        public final List<String> getUnconfirmed() {
            return CollectionsKt.distinct(CollectionsKt.plus(this.gaps, this.objections));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:104:0x03a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0155 A[LOOP:1: B:24:0x014f->B:26:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0183  */
    /* JADX WARN: Code duplicated, block: B:37:0x01bd A[LOOP:2: B:35:0x01b7->B:37:0x01bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x01de  */
    /* JADX WARN: Code duplicated, block: B:44:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0203  */
    /* JADX WARN: Code duplicated, block: B:47:0x0205  */
    /* JADX WARN: Code duplicated, block: B:49:0x0208  */
    /* JADX WARN: Code duplicated, block: B:50:0x020a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0239  */
    /* JADX WARN: Code duplicated, block: B:66:0x023d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0246  */
    /* JADX WARN: Code duplicated, block: B:69:0x0248  */
    /* JADX WARN: Code duplicated, block: B:72:0x024c  */
    /* JADX WARN: Code duplicated, block: B:73:0x024f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0253  */
    /* JADX WARN: Code duplicated, block: B:76:0x0256  */
    /* JADX WARN: Code duplicated, block: B:79:0x026c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x02a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0336  */
    /* JADX WARN: Code duplicated, block: B:91:0x033c  */
    /* JADX WARN: Code duplicated, block: B:92:0x036e  */
    /* JADX WARN: Code duplicated, block: B:95:0x038b  */
    /* JADX WARN: Code duplicated, block: B:97:0x039c  */
    /* JADX WARN: Code duplicated, block: B:98:0x039e  */
    public final Object review(String goal, String answer, int step, ReviewFacts facts, List<String> list, Map<Integer, ? extends List<Integer>> map, Function0<Unit> function0, Continuation<? super Review> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        AnswerReview answerReview;
        Map<Integer, ? extends List<Integer>> map2;
        Object objEvidence$default;
        String answer2;
        int step2;
        List<String> list2;
        ReviewFacts facts2;
        Verifier v;
        String goal2;
        Function0<Unit> function1;
        List sources;
        Grounding.Result g;
        Collection destination$iv$iv;
        List gaps;
        boolean risky;
        List<String> list3;
        ReviewFacts facts3;
        Collection destination$iv$iv2;
        int $i$f$mapTo;
        boolean z;
        boolean literalOk;
        ReviewFacts facts4;
        List<String> list4;
        Object objEvidence$default2;
        List sources2;
        Verifier v2;
        List gaps2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objVerify;
        int step3;
        List gaps3;
        List gaps4;
        AnswerReview answerReview2;
        Verification r;
        Collection destination$iv$iv3;
        String p0;
        boolean z6;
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
                answerReview = this;
                map2 = map;
                if (!facts.getActed()) {
                    return new Review(null, null, null, false, false, null, null, 103, null);
                }
                Verifier v3 = answerReview.verifier;
                ToolDispatcher toolDispatcher = answerReview.tools;
                anonymousClass1.L$0 = answerReview;
                anonymousClass1.L$1 = goal;
                anonymousClass1.L$2 = answer;
                anonymousClass1.L$3 = facts;
                anonymousClass1.L$4 = list;
                anonymousClass1.L$5 = map2;
                anonymousClass1.L$6 = function0;
                anonymousClass1.L$7 = v3;
                anonymousClass1.I$0 = step;
                anonymousClass1.label = 1;
                objEvidence$default = ToolDispatcher.evidence$default(toolDispatcher, false, false, anonymousClass1, 1, (Object) null);
                if (objEvidence$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answer2 = answer;
                step2 = step;
                list2 = list;
                facts2 = facts;
                v = v3;
                goal2 = goal;
                function1 = function0;
                Evidence read = (Evidence) objEvidence$default;
                sources = AnswerSources.INSTANCE.of(read.getLedger(), goal2, answer2, map2);
                g = Grounding.INSTANCE.check(goal2, answer2, read.sources(read.getLedger().forAnswer(goal2, answer2)), read.getToday());
                Iterable $this$map$iv = g.getUnmatched();
                int $i$f$map = CollectionsKt.collectionSizeOrDefault($this$map$iv, 10);
                destination$iv$iv = new ArrayList($i$f$map);
                for (Object item$iv$iv : $this$map$iv) {
                    Grounding.Claim it = (Grounding.Claim) item$iv$iv;
                    destination$iv$iv.add(it.getText());
                }
                gaps = CollectionsKt.distinct((List) destination$iv$iv);
                if (!facts2.getOutward() || facts2.getUnreadChange()) {
                    risky = true;
                } else {
                    risky = false;
                }
                Function1<RunEvent, Unit> function2 = answerReview.emit;
                long jLongValue = ((Number) answerReview.now.invoke()).longValue();
                int size = g.getClaims().size();
                List $this$map$iv2 = gaps;
                list3 = list2;
                facts3 = facts2;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                $i$f$mapTo = 0;
                for (Object item$iv$iv2 : $this$map$iv2) {
                    int $i$f$mapTo2 = $i$f$mapTo;
                    String p1 = (String) item$iv$iv2;
                    destination$iv$iv2.add(answerReview.detail(p1));
                    $i$f$mapTo = $i$f$mapTo2;
                }
                ArrayList arrayList = (List) destination$iv$iv2;
                if (risky) {
                    z = true;
                } else {
                    z = false;
                }
                function2.invoke(new RunEvent.AnswerCheck(jLongValue, step2, size, arrayList, z));
                if (gaps.isEmpty()) {
                    if (g.getClaims().isEmpty()) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        literalOk = true;
                    } else {
                        literalOk = false;
                    }
                } else {
                    literalOk = false;
                }
                if (risky && gaps.isEmpty()) {
                    return new Review(null, null, sources, literalOk, literalOk, null, null, 99, null);
                }
                if (v == null) {
                    if (literalOk) {
                        z2 = true;
                    } else {
                        if (gaps.isEmpty()) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (literalOk) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    return new Review(gaps, null, sources, z2, z3, null, null, 98, null);
                }
                function1.invoke();
                ToolDispatcher toolDispatcher2 = answerReview.tools;
                boolean wantsImage = v.getWantsImage();
                anonymousClass1.L$0 = answerReview;
                anonymousClass1.L$1 = goal2;
                anonymousClass1.L$2 = answer2;
                facts4 = facts3;
                anonymousClass1.L$3 = facts4;
                list4 = list3;
                anonymousClass1.L$4 = list4;
                anonymousClass1.L$5 = v;
                anonymousClass1.L$6 = sources;
                anonymousClass1.L$7 = gaps;
                anonymousClass1.I$0 = step2;
                anonymousClass1.label = 2;
                objEvidence$default2 = ToolDispatcher.evidence$default(toolDispatcher2, wantsImage, false, anonymousClass1, 2, (Object) null);
                if (objEvidence$default2 == coroutine_suspended) {
                    coroutine_suspended = coroutine_suspended;
                    return coroutine_suspended;
                }
                coroutine_suspended = coroutine_suspended;
                sources2 = sources;
                v2 = v;
                gaps2 = gaps;
                Evidence ev = (Evidence) objEvidence$default2;
                Criteria criteriaOf = Criteria.Companion.of(goal2, facts4.getOutward());
                anonymousClass1.L$0 = answerReview;
                anonymousClass1.L$1 = sources2;
                anonymousClass1.L$2 = gaps2;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.I$0 = step2;
                anonymousClass1.label = 3;
                objVerify = v2.verify(goal2, criteriaOf, answer2, ev, list4, anonymousClass1);
                if (objVerify == coroutine_suspended) {
                    return coroutine_suspended;
                }
                step3 = step2;
                gaps3 = gaps2;
                gaps4 = sources2;
                answerReview2 = answerReview;
                r = (Verification) objVerify;
                answerReview2.emit.invoke(new RunEvent.Verifier(((Number) answerReview2.now.invoke()).longValue(), r.getVerdict().getWire(), RunEvent.Companion.clip(Redactor.INSTANCE.text(answerReview2.detailOf(r).toString())), Boxing.boxInt(step3)));
                switch (WhenMappings.$EnumSwitchMapping$0[r.getVerdict().ordinal()]) {
                    case 1:
                        return new Review(null, null, gaps4, false, false, null, r.getVerdict(), 59, null);
                    case 2:
                        Iterable $this$filterTo$iv$iv = CollectionsKt.listOf(r.getReason());
                        destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            p0 = (String) element$iv$iv;
                            if (StringsKt.isBlank(p0)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (z6) {
                                destination$iv$iv3.add(element$iv$iv);
                            }
                        }
                        return new Review(gaps3, (List) destination$iv$iv3, gaps4, false, false, null, r.getVerdict(), 40, null);
                    case 3:
                        List missing = CollectionsKt.distinct(CollectionsKt.plus(gaps3, r.getNotFound()));
                        return new Review(missing, null, gaps4, false, false, r.getReason(), r.getVerdict(), 10, null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                step2 = anonymousClass1.I$0;
                v = (Verifier) anonymousClass1.L$7;
                function1 = (Function0) anonymousClass1.L$6;
                map2 = (Map) anonymousClass1.L$5;
                list2 = (List) anonymousClass1.L$4;
                facts2 = (ReviewFacts) anonymousClass1.L$3;
                answer2 = (String) anonymousClass1.L$2;
                goal2 = (String) anonymousClass1.L$1;
                answerReview = (AnswerReview) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objEvidence$default = $result;
                Evidence read2 = (Evidence) objEvidence$default;
                sources = AnswerSources.INSTANCE.of(read2.getLedger(), goal2, answer2, map2);
                g = Grounding.INSTANCE.check(goal2, answer2, read2.sources(read2.getLedger().forAnswer(goal2, answer2)), read2.getToday());
                Iterable $this$map$iv3 = g.getUnmatched();
                int $i$f$map2 = CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10);
                destination$iv$iv = new ArrayList($i$f$map2);
                while (r18.hasNext()) {
                    Grounding.Claim it2 = (Grounding.Claim) item$iv$iv;
                    destination$iv$iv.add(it2.getText());
                }
                gaps = CollectionsKt.distinct((List) destination$iv$iv);
                if (facts2.getOutward()) {
                    risky = true;
                } else {
                    risky = true;
                }
                Function1<RunEvent, Unit> function3 = answerReview.emit;
                long jLongValue2 = ((Number) answerReview.now.invoke()).longValue();
                int size2 = g.getClaims().size();
                List $this$map$iv4 = gaps;
                list3 = list2;
                facts3 = facts2;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                $i$f$mapTo = 0;
                while (r24.hasNext()) {
                    int $i$f$mapTo3 = $i$f$mapTo;
                    String p2 = (String) item$iv$iv2;
                    destination$iv$iv2.add(answerReview.detail(p2));
                    $i$f$mapTo = $i$f$mapTo3;
                }
                ArrayList arrayList2 = (List) destination$iv$iv2;
                if (risky) {
                    z = true;
                } else {
                    z = false;
                }
                function3.invoke(new RunEvent.AnswerCheck(jLongValue2, step2, size2, arrayList2, z));
                if (gaps.isEmpty()) {
                    literalOk = false;
                } else {
                    if (g.getClaims().isEmpty()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        literalOk = true;
                    } else {
                        literalOk = false;
                    }
                }
                if (risky) {
                }
                if (v == null) {
                    if (literalOk) {
                        z2 = true;
                    } else {
                        if (gaps.isEmpty()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (literalOk) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    return new Review(gaps, null, sources, z2, z3, null, null, 98, null);
                }
                function1.invoke();
                ToolDispatcher toolDispatcher3 = answerReview.tools;
                boolean wantsImage2 = v.getWantsImage();
                anonymousClass1.L$0 = answerReview;
                anonymousClass1.L$1 = goal2;
                anonymousClass1.L$2 = answer2;
                facts4 = facts3;
                anonymousClass1.L$3 = facts4;
                list4 = list3;
                anonymousClass1.L$4 = list4;
                anonymousClass1.L$5 = v;
                anonymousClass1.L$6 = sources;
                anonymousClass1.L$7 = gaps;
                anonymousClass1.I$0 = step2;
                anonymousClass1.label = 2;
                objEvidence$default2 = ToolDispatcher.evidence$default(toolDispatcher3, wantsImage2, false, anonymousClass1, 2, (Object) null);
                if (objEvidence$default2 == coroutine_suspended) {
                    coroutine_suspended = coroutine_suspended;
                    return coroutine_suspended;
                }
                coroutine_suspended = coroutine_suspended;
                sources2 = sources;
                v2 = v;
                gaps2 = gaps;
                Evidence ev2 = (Evidence) objEvidence$default2;
                Criteria criteriaOf2 = Criteria.Companion.of(goal2, facts4.getOutward());
                anonymousClass1.L$0 = answerReview;
                anonymousClass1.L$1 = sources2;
                anonymousClass1.L$2 = gaps2;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.I$0 = step2;
                anonymousClass1.label = 3;
                objVerify = v2.verify(goal2, criteriaOf2, answer2, ev2, list4, anonymousClass1);
                if (objVerify == coroutine_suspended) {
                    return coroutine_suspended;
                }
                step3 = step2;
                gaps3 = gaps2;
                gaps4 = sources2;
                answerReview2 = answerReview;
                r = (Verification) objVerify;
                answerReview2.emit.invoke(new RunEvent.Verifier(((Number) answerReview2.now.invoke()).longValue(), r.getVerdict().getWire(), RunEvent.Companion.clip(Redactor.INSTANCE.text(answerReview2.detailOf(r).toString())), Boxing.boxInt(step3)));
                switch (WhenMappings.$EnumSwitchMapping$0[r.getVerdict().ordinal()]) {
                    case 1:
                        return new Review(null, null, gaps4, false, false, null, r.getVerdict(), 59, null);
                    case 2:
                        Iterable $this$filterTo$iv$iv2 = CollectionsKt.listOf(r.getReason());
                        destination$iv$iv3 = new ArrayList();
                        while (r7.hasNext()) {
                            p0 = (String) element$iv$iv;
                            if (StringsKt.isBlank(p0)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv3.add(element$iv$iv);
                            }
                        }
                        return new Review(gaps3, (List) destination$iv$iv3, gaps4, false, false, null, r.getVerdict(), 40, null);
                    case 3:
                        List missing2 = CollectionsKt.distinct(CollectionsKt.plus(gaps3, r.getNotFound()));
                        return new Review(missing2, null, gaps4, false, false, r.getReason(), r.getVerdict(), 10, null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 2:
                step2 = anonymousClass1.I$0;
                gaps2 = (List) anonymousClass1.L$7;
                sources2 = (List) anonymousClass1.L$6;
                v2 = (Verifier) anonymousClass1.L$5;
                list4 = (List) anonymousClass1.L$4;
                facts4 = (ReviewFacts) anonymousClass1.L$3;
                answer2 = (String) anonymousClass1.L$2;
                goal2 = (String) anonymousClass1.L$1;
                answerReview = (AnswerReview) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objEvidence$default2 = $result;
                Evidence ev3 = (Evidence) objEvidence$default2;
                Criteria criteriaOf3 = Criteria.Companion.of(goal2, facts4.getOutward());
                anonymousClass1.L$0 = answerReview;
                anonymousClass1.L$1 = sources2;
                anonymousClass1.L$2 = gaps2;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.I$0 = step2;
                anonymousClass1.label = 3;
                objVerify = v2.verify(goal2, criteriaOf3, answer2, ev3, list4, anonymousClass1);
                if (objVerify == coroutine_suspended) {
                    return coroutine_suspended;
                }
                step3 = step2;
                gaps3 = gaps2;
                gaps4 = sources2;
                answerReview2 = answerReview;
                r = (Verification) objVerify;
                answerReview2.emit.invoke(new RunEvent.Verifier(((Number) answerReview2.now.invoke()).longValue(), r.getVerdict().getWire(), RunEvent.Companion.clip(Redactor.INSTANCE.text(answerReview2.detailOf(r).toString())), Boxing.boxInt(step3)));
                switch (WhenMappings.$EnumSwitchMapping$0[r.getVerdict().ordinal()]) {
                    case 1:
                        return new Review(null, null, gaps4, false, false, null, r.getVerdict(), 59, null);
                    case 2:
                        Iterable $this$filterTo$iv$iv3 = CollectionsKt.listOf(r.getReason());
                        destination$iv$iv3 = new ArrayList();
                        while (r7.hasNext()) {
                            p0 = (String) element$iv$iv;
                            if (StringsKt.isBlank(p0)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv3.add(element$iv$iv);
                            }
                        }
                        return new Review(gaps3, (List) destination$iv$iv3, gaps4, false, false, null, r.getVerdict(), 40, null);
                    case 3:
                        List missing3 = CollectionsKt.distinct(CollectionsKt.plus(gaps3, r.getNotFound()));
                        return new Review(missing3, null, gaps4, false, false, r.getReason(), r.getVerdict(), 10, null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 3:
                step3 = anonymousClass1.I$0;
                List gaps5 = (List) anonymousClass1.L$2;
                gaps4 = (List) anonymousClass1.L$1;
                answerReview2 = (AnswerReview) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objVerify = $result;
                gaps3 = gaps5;
                r = (Verification) objVerify;
                answerReview2.emit.invoke(new RunEvent.Verifier(((Number) answerReview2.now.invoke()).longValue(), r.getVerdict().getWire(), RunEvent.Companion.clip(Redactor.INSTANCE.text(answerReview2.detailOf(r).toString())), Boxing.boxInt(step3)));
                switch (WhenMappings.$EnumSwitchMapping$0[r.getVerdict().ordinal()]) {
                    case 1:
                        return new Review(null, null, gaps4, false, false, null, r.getVerdict(), 59, null);
                    case 2:
                        Iterable $this$filterTo$iv$iv4 = CollectionsKt.listOf(r.getReason());
                        destination$iv$iv3 = new ArrayList();
                        while (r7.hasNext()) {
                            p0 = (String) element$iv$iv;
                            if (StringsKt.isBlank(p0)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv3.add(element$iv$iv);
                            }
                        }
                        return new Review(gaps3, (List) destination$iv$iv3, gaps4, false, false, null, r.getVerdict(), 40, null);
                    case 3:
                        List missing4 = CollectionsKt.distinct(CollectionsKt.plus(gaps3, r.getNotFound()));
                        return new Review(missing4, null, gaps4, false, false, r.getReason(), r.getVerdict(), 10, null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String detail(String s) {
        return RunEvent.Companion.clip(Redactor.INSTANCE.text(s));
    }

    private final JsonObject detailOf(Verification v) {
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i = 0;
        JsonElementBuildersKt.put(builder$iv, "reason", v.getReason());
        String it = v.getGroundedBy();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "groundedBy", it);
        }
        if (!v.getNotFound().isEmpty()) {
            Iterable $this$map$iv = v.getNotFound();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            builder$iv.put("notFound", new JsonArray((List) destination$iv$iv));
        }
        Iterable $this$map$iv2 = v.getChecks();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            CriterionCheck c = (CriterionCheck) item$iv$iv2;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
            int i2 = i;
            JsonElementBuildersKt.put(builder$iv2, "criterion", c.getCriterion());
            JsonElementBuildersKt.put(builder$iv2, "status", c.getStatus());
            String it2 = c.getQuote();
            if (it2 != null) {
                JsonElementBuildersKt.put(builder$iv2, "quote", it2);
            }
            destination$iv$iv2.add(builder$iv2.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject2;
            i = i2;
        }
        builder$iv.put("checks", new JsonArray((List) destination$iv$iv2));
        return builder$iv.build();
    }
}
