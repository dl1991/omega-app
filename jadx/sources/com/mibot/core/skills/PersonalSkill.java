package com.mibot.core.skills;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalSkills.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 42\u00020\u0001:\u00014Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010$\u001a\u00020\u0006J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u00020\u001f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b#\u0010!¨\u00065"}, d2 = {"Lcom/mibot/core/skills/PersonalSkill;", "", HintConstants.AUTOFILL_HINT_NAME, "", "markdown", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/skills/SkillStatus;", "learnedFrom", "replacesDraftOf", "createdAt", "", "outcomes", "", "baseHash", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/skills/SkillStatus;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getMarkdown", "getStatus", "()Lcom/mibot/core/skills/SkillStatus;", "getLearnedFrom", "getReplacesDraftOf", "getCreatedAt", "()J", "getOutcomes", "()Ljava/util/List;", "getBaseHash", "getSource", "createdByUser", "", "getCreatedByUser", "()Z", PersonalSkill.SOURCE_IMPORTED, "getImported", "restoredStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PersonalSkill {
    public static final String SOURCE_IMPORTED = "imported";
    public static final String SOURCE_USER = "user";
    private final String baseHash;
    private final long createdAt;
    private final String learnedFrom;
    private final String markdown;
    private final String name;
    private final List<String> outcomes;
    private final String replacesDraftOf;
    private final String source;
    private final SkillStatus status;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMarkdown() {
        return this.markdown;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SkillStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLearnedFrom() {
        return this.learnedFrom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReplacesDraftOf() {
        return this.replacesDraftOf;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final List<String> component7() {
        return this.outcomes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBaseHash() {
        return this.baseHash;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final PersonalSkill copy(String name, String markdown, SkillStatus status, String learnedFrom, String replacesDraftOf, long createdAt, List<String> outcomes, String baseHash, String source) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        return new PersonalSkill(name, markdown, status, learnedFrom, replacesDraftOf, createdAt, outcomes, baseHash, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalSkill)) {
            return false;
        }
        PersonalSkill personalSkill = (PersonalSkill) other;
        return Intrinsics.areEqual(this.name, personalSkill.name) && Intrinsics.areEqual(this.markdown, personalSkill.markdown) && this.status == personalSkill.status && Intrinsics.areEqual(this.learnedFrom, personalSkill.learnedFrom) && Intrinsics.areEqual(this.replacesDraftOf, personalSkill.replacesDraftOf) && this.createdAt == personalSkill.createdAt && Intrinsics.areEqual(this.outcomes, personalSkill.outcomes) && Intrinsics.areEqual(this.baseHash, personalSkill.baseHash) && Intrinsics.areEqual(this.source, personalSkill.source);
    }

    public int hashCode() {
        return (((((((((((((((this.name.hashCode() * 31) + this.markdown.hashCode()) * 31) + this.status.hashCode()) * 31) + (this.learnedFrom == null ? 0 : this.learnedFrom.hashCode())) * 31) + (this.replacesDraftOf == null ? 0 : this.replacesDraftOf.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31) + this.outcomes.hashCode()) * 31) + (this.baseHash == null ? 0 : this.baseHash.hashCode())) * 31) + (this.source != null ? this.source.hashCode() : 0);
    }

    public String toString() {
        return "PersonalSkill(name=" + this.name + ", markdown=" + this.markdown + ", status=" + this.status + ", learnedFrom=" + this.learnedFrom + ", replacesDraftOf=" + this.replacesDraftOf + ", createdAt=" + this.createdAt + ", outcomes=" + this.outcomes + ", baseHash=" + this.baseHash + ", source=" + this.source + ")";
    }

    public PersonalSkill(String name, String markdown, SkillStatus status, String learnedFrom, String replacesDraftOf, long createdAt, List<String> outcomes, String baseHash, String source) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(outcomes, "outcomes");
        this.name = name;
        this.markdown = markdown;
        this.status = status;
        this.learnedFrom = learnedFrom;
        this.replacesDraftOf = replacesDraftOf;
        this.createdAt = createdAt;
        this.outcomes = outcomes;
        this.baseHash = baseHash;
        this.source = source;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PersonalSkill(String str, String str2, SkillStatus skillStatus, String str3, String str4, long j, List list, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i & 128) == 0) {
            str7 = str5;
        } else {
            str7 = null;
        }
        if ((i & 256) == 0) {
            str8 = str6;
        } else {
            str8 = null;
        }
        this(str, str2, skillStatus, str3, str4, j, list, str7, str8);
    }

    public final String getName() {
        return this.name;
    }

    public final String getMarkdown() {
        return this.markdown;
    }

    public final SkillStatus getStatus() {
        return this.status;
    }

    public final String getLearnedFrom() {
        return this.learnedFrom;
    }

    public final String getReplacesDraftOf() {
        return this.replacesDraftOf;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final List<String> getOutcomes() {
        return this.outcomes;
    }

    public final String getBaseHash() {
        return this.baseHash;
    }

    public final String getSource() {
        return this.source;
    }

    public final boolean getCreatedByUser() {
        return Intrinsics.areEqual(this.source, "user");
    }

    public final boolean getImported() {
        return Intrinsics.areEqual(this.source, SOURCE_IMPORTED);
    }

    public final SkillStatus restoredStatus() {
        return ((this.learnedFrom != null || getCreatedByUser() || getImported()) && !this.outcomes.contains("verified")) ? SkillStatus.trial : SkillStatus.active;
    }
}
