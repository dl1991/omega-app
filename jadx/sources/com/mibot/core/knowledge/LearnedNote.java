package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/knowledge/LearnedNote;", "", "text", "", "trial", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getTrial", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LearnedNote {
    private final String text;
    private final boolean trial;

    public static /* synthetic */ LearnedNote copy$default(LearnedNote learnedNote, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = learnedNote.text;
        }
        if ((i & 2) != 0) {
            z = learnedNote.trial;
        }
        return learnedNote.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getTrial() {
        return this.trial;
    }

    public final LearnedNote copy(String text, boolean trial) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new LearnedNote(text, trial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearnedNote)) {
            return false;
        }
        LearnedNote learnedNote = (LearnedNote) other;
        return Intrinsics.areEqual(this.text, learnedNote.text) && this.trial == learnedNote.trial;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Boolean.hashCode(this.trial);
    }

    public String toString() {
        return "LearnedNote(text=" + this.text + ", trial=" + this.trial + ")";
    }

    public LearnedNote(String text, boolean trial) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.trial = trial;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getTrial() {
        return this.trial;
    }
}
