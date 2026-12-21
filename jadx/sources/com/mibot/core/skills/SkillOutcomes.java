package com.mibot.core.skills;

import com.mibot.core.agent.FailKind;
import com.mibot.core.agent.LearnGate;
import com.mibot.core.agent.RunOutcome;
import com.mibot.core.agent.TaskState;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkillOutcomes.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00132\u0006\u0010\u0014\u001a\u00020\u0010J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/skills/SkillOutcomes;", "", "<init>", "()V", "KEEP", "", "WINDOW", "BAD_IN_WINDOW", "VERIFIER_REJECTED_MARK", "", "record", "Lcom/mibot/core/skills/PersonalSkill;", "s", "r", "Lcom/mibot/core/skills/SkillResult;", "followed", "", "shouldSuspend", "all", "", "lastFollowedRejected", "resultOf", "end", "Lcom/mibot/core/agent/TaskState;", "outcome", "Lcom/mibot/core/agent/RunOutcome;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillOutcomes {
    private static final int BAD_IN_WINDOW = 2;
    public static final SkillOutcomes INSTANCE = new SkillOutcomes();
    public static final int KEEP = 5;
    public static final String VERIFIER_REJECTED_MARK = "核查未通过";
    private static final int WINDOW = 3;

    /* JADX INFO: compiled from: SkillOutcomes.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SkillResult.values().length];
            try {
                iArr[SkillResult.verified.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SkillResult.failed.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SkillResult.verifier_rejected.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SkillOutcomes() {
    }

    public final PersonalSkill record(PersonalSkill s, SkillResult r, boolean followed) {
        SkillStatus skillStatus;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(r, "r");
        List<String> listTakeLast = CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends String>) s.getOutcomes(), r.name()), 5);
        if (s.getStatus() == SkillStatus.trial) {
            switch (WhenMappings.$EnumSwitchMapping$0[r.ordinal()]) {
                case 1:
                    skillStatus = SkillStatus.active;
                    break;
                case 2:
                case 3:
                    skillStatus = SkillStatus.suspended;
                    break;
                default:
                    skillStatus = SkillStatus.trial;
                    break;
            }
            return s.copy((507 & 1) != 0 ? s.name : null, (507 & 2) != 0 ? s.markdown : null, (507 & 4) != 0 ? s.status : skillStatus, (507 & 8) != 0 ? s.learnedFrom : null, (507 & 16) != 0 ? s.replacesDraftOf : null, (507 & 32) != 0 ? s.createdAt : 0L, (507 & 64) != 0 ? s.outcomes : listTakeLast, (507 & 128) != 0 ? s.baseHash : null, (507 & 256) != 0 ? s.source : null);
        }
        boolean z = false;
        if (s.getStatus() == SkillStatus.active) {
            if (shouldSuspend(listTakeLast, followed && r == SkillResult.verifier_rejected)) {
                z = true;
            }
        }
        boolean suspend = z;
        return s.copy((507 & 1) != 0 ? s.name : null, (507 & 2) != 0 ? s.markdown : null, (507 & 4) != 0 ? s.status : suspend ? SkillStatus.suspended : s.getStatus(), (507 & 8) != 0 ? s.learnedFrom : null, (507 & 16) != 0 ? s.replacesDraftOf : null, (507 & 32) != 0 ? s.createdAt : 0L, (507 & 64) != 0 ? s.outcomes : listTakeLast, (507 & 128) != 0 ? s.baseHash : null, (507 & 256) != 0 ? s.source : null);
    }

    public final boolean shouldSuspend(List<String> all, boolean lastFollowedRejected) {
        int count$iv;
        Intrinsics.checkNotNullParameter(all, "all");
        List<String> $this$filter$iv = all;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!Intrinsics.areEqual(it, "unreviewed")) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List outcomes = (List) destination$iv$iv;
        if (!lastFollowedRejected) {
            Iterable $this$count$iv = CollectionsKt.takeLast(outcomes, 3);
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    String it2 = (String) element$iv;
                    if (!Intrinsics.areEqual(it2, "verified") && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (count$iv < 2) {
                return false;
            }
        }
        return true;
    }

    public final SkillResult resultOf(TaskState end, RunOutcome outcome) {
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (end instanceof TaskState.Succeeded) {
            if (outcome == RunOutcome.Partial || outcome == RunOutcome.NotPossible) {
                return SkillResult.failed;
            }
            if (!((TaskState.Succeeded) end).getUnconfirmed().isEmpty()) {
                return SkillResult.verifier_rejected;
            }
            if (outcome == RunOutcome.Unknown) {
                return SkillResult.unreviewed;
            }
            return LearnGate.INSTANCE.done(end, outcome) ? SkillResult.verified : SkillResult.unverified;
        }
        if (!(end instanceof TaskState.Failed)) {
            return null;
        }
        if (StringsKt.contains$default((CharSequence) ((TaskState.Failed) end).getReason(), (CharSequence) "核查未通过", false, 2, (Object) null)) {
            return SkillResult.verifier_rejected;
        }
        if (((TaskState.Failed) end).getKind() == FailKind.GaveUp || ((TaskState.Failed) end).getKind() == FailKind.StepLimit) {
            return SkillResult.failed;
        }
        return SkillResult.unreviewed;
    }
}
