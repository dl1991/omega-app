package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopScope.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/chat/StopSummary;", "", "runningTools", "", "", "subAgentsRunning", "", "subAgentsQueued", "scheduledTasks", "<init>", "(Ljava/util/List;III)V", "getRunningTools", "()Ljava/util/List;", "getSubAgentsRunning", "()I", "getSubAgentsQueued", "getScheduledTasks", "hasBackground", "", "getHasBackground", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StopSummary {
    public static final int $stable = 8;
    private final List<String> runningTools;
    private final int scheduledTasks;
    private final int subAgentsQueued;
    private final int subAgentsRunning;

    public StopSummary() {
        this(null, 0, 0, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StopSummary copy$default(StopSummary stopSummary, List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = stopSummary.runningTools;
        }
        if ((i4 & 2) != 0) {
            i = stopSummary.subAgentsRunning;
        }
        if ((i4 & 4) != 0) {
            i2 = stopSummary.subAgentsQueued;
        }
        if ((i4 & 8) != 0) {
            i3 = stopSummary.scheduledTasks;
        }
        return stopSummary.copy(list, i, i2, i3);
    }

    public final List<String> component1() {
        return this.runningTools;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSubAgentsRunning() {
        return this.subAgentsRunning;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSubAgentsQueued() {
        return this.subAgentsQueued;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getScheduledTasks() {
        return this.scheduledTasks;
    }

    public final StopSummary copy(List<String> runningTools, int subAgentsRunning, int subAgentsQueued, int scheduledTasks) {
        Intrinsics.checkNotNullParameter(runningTools, "runningTools");
        return new StopSummary(runningTools, subAgentsRunning, subAgentsQueued, scheduledTasks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopSummary)) {
            return false;
        }
        StopSummary stopSummary = (StopSummary) other;
        return Intrinsics.areEqual(this.runningTools, stopSummary.runningTools) && this.subAgentsRunning == stopSummary.subAgentsRunning && this.subAgentsQueued == stopSummary.subAgentsQueued && this.scheduledTasks == stopSummary.scheduledTasks;
    }

    public int hashCode() {
        return (((((this.runningTools.hashCode() * 31) + Integer.hashCode(this.subAgentsRunning)) * 31) + Integer.hashCode(this.subAgentsQueued)) * 31) + Integer.hashCode(this.scheduledTasks);
    }

    public String toString() {
        return "StopSummary(runningTools=" + this.runningTools + ", subAgentsRunning=" + this.subAgentsRunning + ", subAgentsQueued=" + this.subAgentsQueued + ", scheduledTasks=" + this.scheduledTasks + ")";
    }

    public StopSummary(List<String> runningTools, int subAgentsRunning, int subAgentsQueued, int scheduledTasks) {
        Intrinsics.checkNotNullParameter(runningTools, "runningTools");
        this.runningTools = runningTools;
        this.subAgentsRunning = subAgentsRunning;
        this.subAgentsQueued = subAgentsQueued;
        this.scheduledTasks = scheduledTasks;
    }

    public /* synthetic */ StopSummary(List list, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? CollectionsKt.emptyList() : list, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    public final List<String> getRunningTools() {
        return this.runningTools;
    }

    public final int getSubAgentsRunning() {
        return this.subAgentsRunning;
    }

    public final int getSubAgentsQueued() {
        return this.subAgentsQueued;
    }

    public final int getScheduledTasks() {
        return this.scheduledTasks;
    }

    public final boolean getHasBackground() {
        return this.subAgentsRunning > 0 || this.subAgentsQueued > 0 || this.scheduledTasks > 0;
    }
}
