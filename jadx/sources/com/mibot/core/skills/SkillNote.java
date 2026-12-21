package com.mibot.core.skills;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillOutcomes.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/skills/SkillNote;", "", "text", "", "draftId", "suspended", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getDraftId", "getSuspended", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SkillNote {
    private final String draftId;
    private final String suspended;
    private final String text;

    public static /* synthetic */ SkillNote copy$default(SkillNote skillNote, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = skillNote.text;
        }
        if ((i & 2) != 0) {
            str2 = skillNote.draftId;
        }
        if ((i & 4) != 0) {
            str3 = skillNote.suspended;
        }
        return skillNote.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDraftId() {
        return this.draftId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuspended() {
        return this.suspended;
    }

    public final SkillNote copy(String text, String draftId, String suspended) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new SkillNote(text, draftId, suspended);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkillNote)) {
            return false;
        }
        SkillNote skillNote = (SkillNote) other;
        return Intrinsics.areEqual(this.text, skillNote.text) && Intrinsics.areEqual(this.draftId, skillNote.draftId) && Intrinsics.areEqual(this.suspended, skillNote.suspended);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + (this.draftId == null ? 0 : this.draftId.hashCode())) * 31) + (this.suspended != null ? this.suspended.hashCode() : 0);
    }

    public String toString() {
        return "SkillNote(text=" + this.text + ", draftId=" + this.draftId + ", suspended=" + this.suspended + ")";
    }

    public SkillNote(String text, String draftId, String suspended) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.draftId = draftId;
        this.suspended = suspended;
    }

    public /* synthetic */ SkillNote(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public final String getDraftId() {
        return this.draftId;
    }

    public final String getSuspended() {
        return this.suspended;
    }

    public final String getText() {
        return this.text;
    }
}
