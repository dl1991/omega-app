package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchChooser.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/uistate/ChoiceOption;", "", "label", "", "clone", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getLabel", "()Ljava/lang/String;", "getClone", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/mibot/core/uistate/ChoiceOption;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChoiceOption {
    private final Boolean clone;
    private final String label;

    public static /* synthetic */ ChoiceOption copy$default(ChoiceOption choiceOption, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = choiceOption.label;
        }
        if ((i & 2) != 0) {
            bool = choiceOption.clone;
        }
        return choiceOption.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getClone() {
        return this.clone;
    }

    public final ChoiceOption copy(String label, Boolean clone) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new ChoiceOption(label, clone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChoiceOption)) {
            return false;
        }
        ChoiceOption choiceOption = (ChoiceOption) other;
        return Intrinsics.areEqual(this.label, choiceOption.label) && Intrinsics.areEqual(this.clone, choiceOption.clone);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + (this.clone == null ? 0 : this.clone.hashCode());
    }

    public String toString() {
        return "ChoiceOption(label=" + this.label + ", clone=" + this.clone + ")";
    }

    public ChoiceOption(String label, Boolean clone) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.clone = clone;
    }

    public final Boolean getClone() {
        return this.clone;
    }

    public final String getLabel() {
        return this.label;
    }
}
