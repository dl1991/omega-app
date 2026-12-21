package com.mibot.core.skills;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.Verb;
import com.openminis.app.backup.BackupHistory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/skills/Eligibility;", "", "<init>", "()V", "MIN_ACTIONS", "", "check", "", "events", "", "Lcom/mibot/core/record/RunEvent;", "followedPersonalSkill", "tools", "Lcom/mibot/core/tool/ToolIndex;", "done", "", BackupHistory.INTERRUPTED_MARKER, "DECLINED", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Eligibility {
    public static final int MIN_ACTIONS = 5;
    public static final Eligibility INSTANCE = new Eligibility();
    private static final Set<String> DECLINED = SetsKt.setOf((Object[]) new String[]{"declined", "declined_before"});

    private Eligibility() {
    }

    public final String check(List<? extends RunEvent> events, String followedPersonalSkill, ToolIndex tools, boolean done) {
        boolean z;
        int count$iv;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        List<? extends RunEvent> $this$filterIsInstance$iv = events;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof RunEvent.TaskEnded) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        RunEvent.TaskEnded ended = (RunEvent.TaskEnded) CollectionsKt.lastOrNull((List) destination$iv$iv);
        if (!Intrinsics.areEqual(ended != null ? ended.getOutcome() : null, "succeeded")) {
            return "not_succeeded";
        }
        if (!done) {
            return "not_done";
        }
        List<? extends RunEvent> $this$any$iv = events;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    RunEvent it2 = (RunEvent) element$iv;
                    if ((it2 instanceof RunEvent.ToolResult) && tools.verb(((RunEvent.ToolResult) it2).getTool()) == Verb.SkillSave && StringsKt.contains$default((CharSequence) ((RunEvent.ToolResult) it2).getResultJson(), (CharSequence) "\"ok\":true", false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return "skill_saved";
        }
        List<? extends RunEvent> $this$count$iv = events;
        if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv2 : $this$count$iv) {
                RunEvent it3 = (RunEvent) element$iv2;
                if (((it3 instanceof RunEvent.ToolResult) && CollectionsKt.contains(SkillDrafterKt.ACTION_VERBS, tools.verb(((RunEvent.ToolResult) it3).getTool())) && !StringsKt.contains$default((CharSequence) ((RunEvent.ToolResult) it3).getResultJson(), (CharSequence) "\"ok\":false", false, 2, (Object) null)) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (count$iv < 5) {
            return "too_few_actions";
        }
        String strInterrupted = interrupted(events);
        if (strInterrupted == null) {
            strInterrupted = "followed_personal_skill";
            if (!(followedPersonalSkill != null)) {
                return null;
            }
        }
        return strInterrupted;
    }

    public final String interrupted(List<? extends RunEvent> events) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(events, "events");
        List<? extends RunEvent> $this$any$iv = events;
        boolean z3 = true;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    RunEvent it2 = (RunEvent) element$iv;
                    if ((it2 instanceof RunEvent.Takeover) && Intrinsics.areEqual(((RunEvent.Takeover) it2).getOutcome(), "skipped")) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return "takeover_skipped";
        }
        List<? extends RunEvent> $this$any$iv2 = events;
        if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    Object element$iv2 = it3.next();
                    RunEvent it4 = (RunEvent) element$iv2;
                    if ((it4 instanceof RunEvent.Takeover) && Intrinsics.areEqual(((RunEvent.Takeover) it4).getOutcome(), "user_finished")) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return "takeover_user_finished";
        }
        List<? extends RunEvent> $this$any$iv3 = events;
        if (($this$any$iv3 instanceof Collection) && $this$any$iv3.isEmpty()) {
            z3 = false;
        } else {
            for (Object element$iv3 : $this$any$iv3) {
                RunEvent it5 = (RunEvent) element$iv3;
                if ((it5 instanceof RunEvent.Confirmation) && CollectionsKt.contains(DECLINED, ((RunEvent.Confirmation) it5).getDecision())) {
                }
            }
            z3 = false;
        }
        if (z3) {
            return "confirmation_declined";
        }
        return null;
    }
}
