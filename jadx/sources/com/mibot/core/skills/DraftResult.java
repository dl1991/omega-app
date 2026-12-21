package com.mibot.core.skills;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/skills/DraftResult;", "", "Draft", "Dropped", "Lcom/mibot/core/skills/DraftResult$Draft;", "Lcom/mibot/core/skills/DraftResult$Dropped;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DraftResult {

    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/skills/DraftResult$Draft;", "Lcom/mibot/core/skills/DraftResult;", KnowledgeIndex.SKILL, "Lcom/mibot/core/skills/PersonalSkill;", "isUpdateOf", "", "replacesPending", "<init>", "(Lcom/mibot/core/skills/PersonalSkill;Ljava/lang/String;Ljava/lang/String;)V", "getSkill", "()Lcom/mibot/core/skills/PersonalSkill;", "()Ljava/lang/String;", "getReplacesPending", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Draft implements DraftResult {
        private final String isUpdateOf;
        private final String replacesPending;
        private final PersonalSkill skill;

        public static /* synthetic */ Draft copy$default(Draft draft, PersonalSkill personalSkill, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                personalSkill = draft.skill;
            }
            if ((i & 2) != 0) {
                str = draft.isUpdateOf;
            }
            if ((i & 4) != 0) {
                str2 = draft.replacesPending;
            }
            return draft.copy(personalSkill, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PersonalSkill getSkill() {
            return this.skill;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIsUpdateOf() {
            return this.isUpdateOf;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReplacesPending() {
            return this.replacesPending;
        }

        public final Draft copy(PersonalSkill skill, String isUpdateOf, String replacesPending) {
            Intrinsics.checkNotNullParameter(skill, "skill");
            return new Draft(skill, isUpdateOf, replacesPending);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Draft)) {
                return false;
            }
            Draft draft = (Draft) other;
            return Intrinsics.areEqual(this.skill, draft.skill) && Intrinsics.areEqual(this.isUpdateOf, draft.isUpdateOf) && Intrinsics.areEqual(this.replacesPending, draft.replacesPending);
        }

        public int hashCode() {
            return (((this.skill.hashCode() * 31) + (this.isUpdateOf == null ? 0 : this.isUpdateOf.hashCode())) * 31) + (this.replacesPending != null ? this.replacesPending.hashCode() : 0);
        }

        public String toString() {
            return "Draft(skill=" + this.skill + ", isUpdateOf=" + this.isUpdateOf + ", replacesPending=" + this.replacesPending + ")";
        }

        public Draft(PersonalSkill skill, String isUpdateOf, String replacesPending) {
            Intrinsics.checkNotNullParameter(skill, "skill");
            this.skill = skill;
            this.isUpdateOf = isUpdateOf;
            this.replacesPending = replacesPending;
        }

        public /* synthetic */ Draft(PersonalSkill personalSkill, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(personalSkill, str, (i & 4) != 0 ? null : str2);
        }

        public final String getReplacesPending() {
            return this.replacesPending;
        }

        public final PersonalSkill getSkill() {
            return this.skill;
        }

        public final String isUpdateOf() {
            return this.isUpdateOf;
        }
    }

    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/skills/DraftResult$Dropped;", "Lcom/mibot/core/skills/DraftResult;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Dropped implements DraftResult {
        private final String reason;

        public static /* synthetic */ Dropped copy$default(Dropped dropped, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dropped.reason;
            }
            return dropped.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Dropped copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Dropped(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dropped) && Intrinsics.areEqual(this.reason, ((Dropped) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Dropped(reason=" + this.reason + ")";
        }

        public Dropped(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }
}
