package com.openminis.app.ui.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: FileBrowserScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/sandbox/BreadcrumbSlot;", "", "Component", "Collapsed", "Lcom/openminis/app/ui/sandbox/BreadcrumbSlot$Collapsed;", "Lcom/openminis/app/ui/sandbox/BreadcrumbSlot$Component;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BreadcrumbSlot {

    /* JADX INFO: compiled from: FileBrowserScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/sandbox/BreadcrumbSlot$Component;", "Lcom/openminis/app/ui/sandbox/BreadcrumbSlot;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Component implements BreadcrumbSlot {
        public static final int $stable = 0;
        private final int index;

        public static /* synthetic */ Component copy$default(Component component, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = component.index;
            }
            return component.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final Component copy(int index) {
            return new Component(index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Component) && this.index == ((Component) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        public String toString() {
            return "Component(index=" + this.index + ")";
        }

        public Component(int index) {
            this.index = index;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX INFO: compiled from: FileBrowserScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/sandbox/BreadcrumbSlot$Collapsed;", "Lcom/openminis/app/ui/sandbox/BreadcrumbSlot;", "indices", "Lkotlin/ranges/IntRange;", "<init>", "(Lkotlin/ranges/IntRange;)V", "getIndices", "()Lkotlin/ranges/IntRange;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Collapsed implements BreadcrumbSlot {
        public static final int $stable = 8;
        private final IntRange indices;

        public static /* synthetic */ Collapsed copy$default(Collapsed collapsed, IntRange intRange, int i, Object obj) {
            if ((i & 1) != 0) {
                intRange = collapsed.indices;
            }
            return collapsed.copy(intRange);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IntRange getIndices() {
            return this.indices;
        }

        public final Collapsed copy(IntRange indices) {
            Intrinsics.checkNotNullParameter(indices, "indices");
            return new Collapsed(indices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Collapsed) && Intrinsics.areEqual(this.indices, ((Collapsed) other).indices);
        }

        public int hashCode() {
            return this.indices.hashCode();
        }

        public String toString() {
            return "Collapsed(indices=" + this.indices + ")";
        }

        public Collapsed(IntRange indices) {
            Intrinsics.checkNotNullParameter(indices, "indices");
            this.indices = indices;
        }

        public final IntRange getIndices() {
            return this.indices;
        }
    }
}
