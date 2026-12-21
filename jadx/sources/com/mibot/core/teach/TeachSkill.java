package com.mibot.core.teach;

import com.mibot.core.knowledge.FrontMatter;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.skills.PersonalSkill;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/teach/TeachSkill;", "", "<init>", "()V", "SOURCE", "", "PREFIX", "NOT_TRIAL_RUN", "NOT_ABSENT", "STOP_IF_UNMATCHED", "USE_NOTE", "INDEX_NOTE", "sessionId", "learnedFrom", "isDemonstrated", "", KnowledgeIndex.SKILL, "Lcom/mibot/core/skills/PersonalSkill;", "retiresTrace", "traceId", "ID", "Lkotlin/text/Regex;", "getID", "()Lkotlin/text/Regex;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachSkill {
    public static final String INDEX_NOTE = "[demonstrated, not trial-run; stop if the screen does not match] ";
    public static final String NOT_ABSENT = "这次示范没走到的入口，不能据此认为那个入口不存在。";
    public static final String NOT_TRIAL_RUN = "Omega 还没有试跑成功。";
    public static final String PREFIX = "teach:";
    public static final String SOURCE = "demonstrated";
    public static final String STOP_IF_UNMATCHED = "当前界面看不出上面写的入口或前置条件时，停止套用这份技能，改用平常的查看和询问。";
    public static final String USE_NOTE = "[Demonstrated, not trial-run. Omega has not successfully replayed this. Apply it only when the current screen matches the entrance and preconditions written below. If they do not match, stop using this skill and explore or ask. An entrance that was not used in the demonstration is not evidence that it does not exist.]";
    public static final TeachSkill INSTANCE = new TeachSkill();
    private static final Regex ID = new Regex("[a-f0-9]{32}");

    private TeachSkill() {
    }

    public final String sessionId(String learnedFrom) {
        String it;
        if (learnedFrom != null) {
            String str = StringsKt.startsWith$default(learnedFrom, PREFIX, false, 2, (Object) null) ? learnedFrom : null;
            if (str == null || (it = StringsKt.removePrefix(str, (CharSequence) PREFIX)) == null || !ID.matches(it)) {
                return null;
            }
            return it;
        }
        return null;
    }

    public final boolean isDemonstrated(PersonalSkill skill) {
        Intrinsics.checkNotNullParameter(skill, "skill");
        if (Intrinsics.areEqual(skill.getSource(), SOURCE)) {
            return true;
        }
        return Intrinsics.areEqual(FrontMatter.INSTANCE.parse(skill.getMarkdown()).getFirst().get("source"), SOURCE);
    }

    public final boolean retiresTrace(PersonalSkill skill, String traceId) {
        Intrinsics.checkNotNullParameter(skill, "skill");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        return isDemonstrated(skill) && Intrinsics.areEqual(sessionId(skill.getLearnedFrom()), traceId);
    }

    public final Regex getID() {
        return ID;
    }
}
