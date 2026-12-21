package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Described.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/uistate/DescribedMatch;", "", "Found", "Ambiguous", "None", "Lcom/mibot/core/uistate/DescribedMatch$Ambiguous;", "Lcom/mibot/core/uistate/DescribedMatch$Found;", "Lcom/mibot/core/uistate/DescribedMatch$None;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DescribedMatch {

    /* JADX INFO: compiled from: Described.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/uistate/DescribedMatch$Found;", "Lcom/mibot/core/uistate/DescribedMatch;", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/mibot/core/uistate/UiElement;", "exact", "", "<init>", "(Lcom/mibot/core/uistate/UiElement;Z)V", "getElement", "()Lcom/mibot/core/uistate/UiElement;", "getExact", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Found implements DescribedMatch {
        private final UiElement element;
        private final boolean exact;

        public static /* synthetic */ Found copy$default(Found found, UiElement uiElement, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                uiElement = found.element;
            }
            if ((i & 2) != 0) {
                z = found.exact;
            }
            return found.copy(uiElement, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UiElement getElement() {
            return this.element;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getExact() {
            return this.exact;
        }

        public final Found copy(UiElement element, boolean exact) {
            Intrinsics.checkNotNullParameter(element, "element");
            return new Found(element, exact);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Found)) {
                return false;
            }
            Found found = (Found) other;
            return Intrinsics.areEqual(this.element, found.element) && this.exact == found.exact;
        }

        public int hashCode() {
            return (this.element.hashCode() * 31) + Boolean.hashCode(this.exact);
        }

        public String toString() {
            return "Found(element=" + this.element + ", exact=" + this.exact + ")";
        }

        public Found(UiElement element, boolean exact) {
            Intrinsics.checkNotNullParameter(element, "element");
            this.element = element;
            this.exact = exact;
        }

        public final UiElement getElement() {
            return this.element;
        }

        public final boolean getExact() {
            return this.exact;
        }
    }

    /* JADX INFO: compiled from: Described.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/uistate/DescribedMatch$Ambiguous;", "Lcom/mibot/core/uistate/DescribedMatch;", "candidates", "", "Lcom/mibot/core/uistate/UiElement;", "<init>", "(Ljava/util/List;)V", "getCandidates", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ambiguous implements DescribedMatch {
        private final List<UiElement> candidates;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Ambiguous copy$default(Ambiguous ambiguous, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = ambiguous.candidates;
            }
            return ambiguous.copy(list);
        }

        public final List<UiElement> component1() {
            return this.candidates;
        }

        public final Ambiguous copy(List<UiElement> candidates) {
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            return new Ambiguous(candidates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ambiguous) && Intrinsics.areEqual(this.candidates, ((Ambiguous) other).candidates);
        }

        public int hashCode() {
            return this.candidates.hashCode();
        }

        public String toString() {
            return "Ambiguous(candidates=" + this.candidates + ")";
        }

        public Ambiguous(List<UiElement> candidates) {
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            this.candidates = candidates;
        }

        public final List<UiElement> getCandidates() {
            return this.candidates;
        }
    }

    /* JADX INFO: compiled from: Described.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/uistate/DescribedMatch$None;", "Lcom/mibot/core/uistate/DescribedMatch;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class None implements DescribedMatch {
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1859746506;
        }

        public String toString() {
            return "None";
        }

        private None() {
        }
    }
}
