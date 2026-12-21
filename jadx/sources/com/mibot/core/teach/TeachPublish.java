package com.mibot.core.teach;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.skills.PersonalSkill;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.skills.SkillStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/teach/TeachPublish;", "", "<init>", "()V", "toPending", "", "store", "Lcom/mibot/core/skills/PersonalSkills;", "id", "", KnowledgeIndex.SKILL, "Lcom/mibot/core/skills/PersonalSkill;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachPublish {
    public static final TeachPublish INSTANCE = new TeachPublish();

    private TeachPublish() {
    }

    public final void toPending(PersonalSkills store, String id, PersonalSkill skill) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(skill, "skill");
        if (!(skill.getStatus() == SkillStatus.pending)) {
            throw new IllegalArgumentException("demonstrated skill must stay pending".toString());
        }
        if (!TeachSkill.INSTANCE.isDemonstrated(skill)) {
            throw new IllegalArgumentException("not a demonstrated skill".toString());
        }
        if (!(TeachSkill.INSTANCE.sessionId(skill.getLearnedFrom()) != null)) {
            throw new IllegalArgumentException("missing teach session".toString());
        }
        store.putPending(id, skill.copy((507 & 1) != 0 ? skill.name : null, (507 & 2) != 0 ? skill.markdown : null, (507 & 4) != 0 ? skill.status : SkillStatus.pending, (507 & 8) != 0 ? skill.learnedFrom : null, (507 & 16) != 0 ? skill.replacesDraftOf : null, (507 & 32) != 0 ? skill.createdAt : 0L, (507 & 64) != 0 ? skill.outcomes : null, (507 & 128) != 0 ? skill.baseHash : null, (507 & 256) != 0 ? skill.source : null));
    }
}
