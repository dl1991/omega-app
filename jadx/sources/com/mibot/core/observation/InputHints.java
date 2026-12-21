package com.mibot.core.observation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Observation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/observation/InputHints;", "", "names", "", "", "focused", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getNames", "()Ljava/util/List;", "getFocused", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InputHints {
    private final String focused;
    private final List<String> names;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InputHints copy$default(InputHints inputHints, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = inputHints.names;
        }
        if ((i & 2) != 0) {
            str = inputHints.focused;
        }
        return inputHints.copy(list, str);
    }

    public final List<String> component1() {
        return this.names;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFocused() {
        return this.focused;
    }

    public final InputHints copy(List<String> names, String focused) {
        Intrinsics.checkNotNullParameter(names, "names");
        return new InputHints(names, focused);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputHints)) {
            return false;
        }
        InputHints inputHints = (InputHints) other;
        return Intrinsics.areEqual(this.names, inputHints.names) && Intrinsics.areEqual(this.focused, inputHints.focused);
    }

    public int hashCode() {
        return (this.names.hashCode() * 31) + (this.focused == null ? 0 : this.focused.hashCode());
    }

    public String toString() {
        return "InputHints(names=" + this.names + ", focused=" + this.focused + ")";
    }

    public InputHints(List<String> names, String focused) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.names = names;
        this.focused = focused;
    }

    public /* synthetic */ InputHints(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str);
    }

    public final String getFocused() {
        return this.focused;
    }

    public final List<String> getNames() {
        return this.names;
    }
}
