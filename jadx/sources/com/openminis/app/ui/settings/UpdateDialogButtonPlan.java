package com.openminis.app.ui.settings;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/settings/UpdateDialogButtonPlan;", "", "singleRow", "", "lines", "", "", "<init>", "(ZLjava/util/List;)V", "getSingleRow", "()Z", "getLines", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpdateDialogButtonPlan {
    private final List<List<Integer>> lines;
    private final boolean singleRow;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateDialogButtonPlan copy$default(UpdateDialogButtonPlan updateDialogButtonPlan, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = updateDialogButtonPlan.singleRow;
        }
        if ((i & 2) != 0) {
            list = updateDialogButtonPlan.lines;
        }
        return updateDialogButtonPlan.copy(z, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSingleRow() {
        return this.singleRow;
    }

    public final List<List<Integer>> component2() {
        return this.lines;
    }

    public final UpdateDialogButtonPlan copy(boolean singleRow, List<? extends List<Integer>> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        return new UpdateDialogButtonPlan(singleRow, lines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateDialogButtonPlan)) {
            return false;
        }
        UpdateDialogButtonPlan updateDialogButtonPlan = (UpdateDialogButtonPlan) other;
        return this.singleRow == updateDialogButtonPlan.singleRow && Intrinsics.areEqual(this.lines, updateDialogButtonPlan.lines);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.singleRow) * 31) + this.lines.hashCode();
    }

    public String toString() {
        return "UpdateDialogButtonPlan(singleRow=" + this.singleRow + ", lines=" + this.lines + ")";
    }

    /* JADX INFO: compiled from: CheckUpdateSection.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/settings/UpdateDialogButtonPlan$Companion;", "", "<init>", "()V", "of", "Lcom/openminis/app/ui/settings/UpdateDialogButtonPlan;", "natural", "", "", "width", "gap", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UpdateDialogButtonPlan of(List<Integer> natural, int width, int gap) {
            Intrinsics.checkNotNullParameter(natural, "natural");
            int skip = natural.get(0).intValue();
            int later = natural.get(1).intValue();
            int primary = natural.get(2).intValue();
            if (skip + later + primary + (gap * 2) <= width) {
                return new UpdateDialogButtonPlan(true, CollectionsKt.listOf(CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2})));
            }
            List secondaries = (skip + later) + gap <= width ? CollectionsKt.listOf(CollectionsKt.listOf((Object[]) new Integer[]{0, 1})) : CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf(0), CollectionsKt.listOf(1)});
            return new UpdateDialogButtonPlan(false, CollectionsKt.plus((Collection) secondaries, (Iterable) CollectionsKt.listOf(CollectionsKt.listOf(2))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UpdateDialogButtonPlan(boolean singleRow, List<? extends List<Integer>> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.singleRow = singleRow;
        this.lines = lines;
    }

    public final List<List<Integer>> getLines() {
        return this.lines;
    }

    public final boolean getSingleRow() {
        return this.singleRow;
    }
}
