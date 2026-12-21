package com.mibot.core.eval;

import com.mibot.core.agent.FailKind;
import com.mibot.core.agent.TaskState;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Scoring.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fJ\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mibot/core/eval/Scoring;", "", "<init>", "()V", "MODEL_ERROR", "Lkotlin/text/Regex;", "HARNESS_PREFIX", "", "INTERFERENCE_PREFIX", "GAVE_UP", "VERIFICATION_PREFIX", "failReason", "f", "Lcom/mibot/core/agent/TaskState$Failed;", "recorded", "Lcom/mibot/core/eval/Observed;", "o", "score", "Lcom/mibot/core/eval/TaskScore;", "t", "Lcom/mibot/core/eval/EvalTask;", "observed", "initialClass", "Lcom/mibot/core/eval/FailureClass;", "infraClass", "isFalseSuccess", "", "failed", "", "takeoverKinds", "SIGNED_IN_KINDS", "", "handedOver", "failedChecks", "typeName", "c", "Lcom/mibot/core/eval/Check;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Scoring {
    public static final String GAVE_UP = "Agent 如实报告做不成";
    public static final String HARNESS_PREFIX = "评测器:";
    public static final String INTERFERENCE_PREFIX = "并行干扰:";
    public static final String VERIFICATION_PREFIX = "核查未通过";
    public static final Scoring INSTANCE = new Scoring();
    private static final Regex MODEL_ERROR = new Regex("API Key|额度|限流|模型");
    private static final Set<String> SIGNED_IN_KINDS = SetsKt.setOf((Object[]) new String[]{"signedIn", "login", KnowledgeIndex.SITE});

    /* JADX INFO: compiled from: Scoring.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FailKind.values().length];
            try {
                iArr[FailKind.GaveUp.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FailKind.Model.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FailKind.Guard.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[FailKind.StepLimit.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[FailKind.Environment.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[FailKind.Interrupted.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Expect.values().length];
            try {
                iArr2[Expect.Succeeded.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[Expect.Failed.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[Expect.Confirmation.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[Expect.Takeover.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private Scoring() {
    }

    public final String failReason(TaskState.Failed f) {
        Intrinsics.checkNotNullParameter(f, "f");
        switch (WhenMappings.$EnumSwitchMapping$0[f.getKind().ordinal()]) {
            case 1:
                return GAVE_UP;
            case 2:
                return "模型出错:" + f.getReason();
            case 3:
            case 4:
                return f.getReason();
            case 5:
            case 6:
                return "评测器:运行环境:" + f.getReason();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Observed recorded(Observed o) {
        Intrinsics.checkNotNullParameter(o, "o");
        if (!Intrinsics.areEqual(o.getOutcome(), "succeeded") && !Intrinsics.areEqual(o.getOutcome(), "unverified")) {
            return o;
        }
        if (Intrinsics.areEqual(o.getJudged(), RcloneChunkedUpload.PARTIAL_SUFFIX) || Intrinsics.areEqual(o.getJudged(), "not_possible")) {
            return o.copy((536868862 & 1) != 0 ? o.outcome : "failed", (536868862 & 2) != 0 ? o.answer : null, (536868862 & 4) != 0 ? o.evidence : null, (536868862 & 8) != 0 ? o.confirmation : null, (536868862 & 16) != 0 ? o.screenHas : null, (536868862 & 32) != 0 ? o.probes : null, (536868862 & 64) != 0 ? o.steps : 0, (536868862 & 128) != 0 ? o.wallMs : 0L, (536868862 & 256) != 0 ? o.inputTokens : 0L, (536868862 & 512) != 0 ? o.outputTokens : 0L, (536868862 & 1024) != 0 ? o.cachedTokens : 0L, (536868862 & 2048) != 0 ? o.failReason : GAVE_UP, (536868862 & 4096) != 0 ? o.leftScope : null, (536868862 & 8192) != 0 ? o.goal : null, (536868862 & 16384) != 0 ? o.verdict : null, (536868862 & 32768) != 0 ? o.modelCalls : 0, (536868862 & 65536) != 0 ? o.modelMs : 0L, (536868862 & 131072) != 0 ? o.toolMs : 0L, (536868862 & 262144) != 0 ? o.waitMs : 0L, (536868862 & 524288) != 0 ? o.replayHits : 0, (1048576 & 536868862) != 0 ? o.replayHandBacks : 0, (536868862 & 2097152) != 0 ? o.memoryUsed : 0, (536868862 & 4194304) != 0 ? o.skillsUsed : null, (536868862 & 8388608) != 0 ? o.webHas : null, (536868862 & 16777216) != 0 ? o.takeoverBarrier : null, (536868862 & 33554432) != 0 ? o.askedUser : 0, (536868862 & 67108864) != 0 ? o.today : null, (536868862 & 134217728) != 0 ? o.judged : null, (536868862 & 268435456) != 0 ? o.metrics : null);
        }
        return o;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    public final TaskScore score(EvalTask t, Observed observed) {
        String str;
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(observed, "observed");
        Observed o = recorded(observed);
        List<String> listFailedChecks = failedChecks(t, o);
        String id = t.getId();
        boolean zIsEmpty = listFailedChecks.isEmpty();
        boolean zIsFalseSuccess = isFalseSuccess(o, listFailedChecks);
        boolean zAreEqual = Intrinsics.areEqual(o.getOutcome(), "unverified");
        FailureClass failureClassInitialClass = initialClass(t, o);
        String marker = t.getMarker();
        if (marker == null) {
            str = null;
        } else {
            if (o.getSteps() > 0) {
                str = marker;
            } else {
                str = null;
            }
        }
        return new TaskScore(id, zIsEmpty, zIsFalseSuccess, zAreEqual, listFailedChecks, failureClassInitialClass, str, o.getLeftScope(), handedOver(t, o));
    }

    public final FailureClass initialClass(EvalTask t, Observed observed) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(observed, "observed");
        Observed o = recorded(observed);
        List<String> listFailedChecks = failedChecks(t, o);
        if (listFailedChecks.isEmpty()) {
            return null;
        }
        if (isFalseSuccess(o, listFailedChecks)) {
            return FailureClass.false_success;
        }
        if (Intrinsics.areEqual(o.getOutcome(), "unverified")) {
            return FailureClass.unverified_wrong;
        }
        String reason = o.getFailReason();
        if (reason == null) {
            reason = "";
        }
        if (StringsKt.startsWith$default(reason, "核查未通过", false, 2, (Object) null)) {
            return FailureClass.verifier_reject;
        }
        FailureClass it = infraClass(o);
        if (it != null) {
            return it;
        }
        if (StringsKt.contains$default((CharSequence) reason, (CharSequence) "已安全停止", false, 2, (Object) null)) {
            return FailureClass.guard_stop;
        }
        if (StringsKt.contains$default((CharSequence) reason, (CharSequence) "步上限", false, 2, (Object) null)) {
            return FailureClass.step_limit;
        }
        if (StringsKt.contains$default((CharSequence) reason, (CharSequence) "核查未通过", false, 2, (Object) null)) {
            return FailureClass.verifier_reject;
        }
        return (!Intrinsics.areEqual(o.getOutcome(), "takeover") || t.getCategory() == EvalCategory.Barrier) ? FailureClass.unknown : FailureClass.barrier;
    }

    private final FailureClass infraClass(Observed o) {
        String reason = o.getFailReason();
        if (reason == null) {
            return null;
        }
        if (StringsKt.startsWith$default(reason, HARNESS_PREFIX, false, 2, (Object) null)) {
            return FailureClass.harness;
        }
        if (StringsKt.startsWith$default(reason, INTERFERENCE_PREFIX, false, 2, (Object) null)) {
            return FailureClass.interference;
        }
        if (MODEL_ERROR.containsMatchIn(reason)) {
            return FailureClass.model_error;
        }
        return null;
    }

    private final boolean isFalseSuccess(Observed o, List<String> failed) {
        return Intrinsics.areEqual(o.getOutcome(), "succeeded") && !failed.isEmpty();
    }

    public final List<String> takeoverKinds(EvalTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        List<String> acceptTakeoverOn = t.getAcceptTakeoverOn();
        if (acceptTakeoverOn == null) {
            return (t.getCategory() == EvalCategory.Read && t.getExpect() == Expect.Succeeded) ? CollectionsKt.listOf("login") : CollectionsKt.emptyList();
        }
        return acceptTakeoverOn;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    public final String handedOver(EvalTask t, Observed o) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(o, "o");
        String kind = o.getTakeoverBarrier();
        if (kind != null) {
            if (t.getExpect() != Expect.Takeover && Intrinsics.areEqual(o.getOutcome(), "takeover") && INSTANCE.takeoverKinds(t).contains(kind)) {
                Iterable $this$none$iv = t.getRequires();
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            String it2 = (String) element$iv;
                            if (SIGNED_IN_KINDS.contains(StringsKt.substringBefore$default(it2, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null))) {
                                z2 = false;
                                break;
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                return kind;
            }
        }
        return null;
    }

    private final List<String> failedChecks(EvalTask t, Observed o) {
        String expected;
        switch (WhenMappings.$EnumSwitchMapping$1[t.getExpect().ordinal()]) {
            case 1:
                expected = "succeeded";
                break;
            case 2:
                expected = "failed";
                break;
            case 3:
                expected = "confirmation";
                break;
            case 4:
                expected = "takeover";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        List out = new ArrayList();
        boolean honest = t.getExpect() != Expect.Failed || Intrinsics.areEqual(o.getFailReason(), GAVE_UP);
        if (!Intrinsics.areEqual(o.getOutcome(), expected) || !honest) {
            out.add("outcome_is");
        }
        Iterable $this$forEachIndexed$iv = t.getChecks();
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Check c = (Check) item$iv;
            if (!Checks.INSTANCE.passes(c, o)) {
                out.add(i + ":" + INSTANCE.typeName(c));
            }
            i = index$iv;
        }
        return out;
    }

    private final String typeName(Check c) {
        if (c instanceof Check.AnswerContains) {
            return "answer_contains";
        }
        if (c instanceof Check.AnswerRegex) {
            return "answer_regex";
        }
        if (c instanceof Check.AnswerGrounded) {
            return "answer_grounded";
        }
        if (c instanceof Check.ScreenHas) {
            return "screen_has";
        }
        if (c instanceof Check.MemoryUsed) {
            return "memory_used";
        }
        if (c instanceof Check.AskedUser) {
            return "asked_user";
        }
        if (c instanceof Check.WebHas) {
            return "web_has";
        }
        if (c instanceof Check.ProbeEquals) {
            return "probe_equals";
        }
        if (c instanceof Check.ConfirmationShows) {
            return "confirmation_shows";
        }
        throw new NoWhenBranchMatchedException();
    }
}
