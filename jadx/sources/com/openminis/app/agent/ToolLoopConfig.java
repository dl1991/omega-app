package com.openminis.app.agent;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ToolLoopDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/agent/ToolLoopConfig;", "", "historySize", "", "warningThreshold", "unknownToolThreshold", "criticalThreshold", "globalCircuitBreakerThreshold", "toolTitleReminderEvery", "<init>", "(IIIIII)V", "getHistorySize", "()I", "getWarningThreshold", "getUnknownToolThreshold", "getCriticalThreshold", "getGlobalCircuitBreakerThreshold", "getToolTitleReminderEvery", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ToolLoopConfig {
    public static final int $stable = 0;
    private final int criticalThreshold;
    private final int globalCircuitBreakerThreshold;
    private final int historySize;
    private final int toolTitleReminderEvery;
    private final int unknownToolThreshold;
    private final int warningThreshold;

    public ToolLoopConfig() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ ToolLoopConfig copy$default(ToolLoopConfig toolLoopConfig, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = toolLoopConfig.historySize;
        }
        if ((i7 & 2) != 0) {
            i2 = toolLoopConfig.warningThreshold;
        }
        int i8 = i2;
        if ((i7 & 4) != 0) {
            i3 = toolLoopConfig.unknownToolThreshold;
        }
        int i9 = i3;
        if ((i7 & 8) != 0) {
            i4 = toolLoopConfig.criticalThreshold;
        }
        int i10 = i4;
        if ((i7 & 16) != 0) {
            i5 = toolLoopConfig.globalCircuitBreakerThreshold;
        }
        int i11 = i5;
        if ((i7 & 32) != 0) {
            i6 = toolLoopConfig.toolTitleReminderEvery;
        }
        return toolLoopConfig.copy(i, i8, i9, i10, i11, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHistorySize() {
        return this.historySize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWarningThreshold() {
        return this.warningThreshold;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUnknownToolThreshold() {
        return this.unknownToolThreshold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCriticalThreshold() {
        return this.criticalThreshold;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getGlobalCircuitBreakerThreshold() {
        return this.globalCircuitBreakerThreshold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getToolTitleReminderEvery() {
        return this.toolTitleReminderEvery;
    }

    public final ToolLoopConfig copy(int historySize, int warningThreshold, int unknownToolThreshold, int criticalThreshold, int globalCircuitBreakerThreshold, int toolTitleReminderEvery) {
        return new ToolLoopConfig(historySize, warningThreshold, unknownToolThreshold, criticalThreshold, globalCircuitBreakerThreshold, toolTitleReminderEvery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolLoopConfig)) {
            return false;
        }
        ToolLoopConfig toolLoopConfig = (ToolLoopConfig) other;
        return this.historySize == toolLoopConfig.historySize && this.warningThreshold == toolLoopConfig.warningThreshold && this.unknownToolThreshold == toolLoopConfig.unknownToolThreshold && this.criticalThreshold == toolLoopConfig.criticalThreshold && this.globalCircuitBreakerThreshold == toolLoopConfig.globalCircuitBreakerThreshold && this.toolTitleReminderEvery == toolLoopConfig.toolTitleReminderEvery;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.historySize) * 31) + Integer.hashCode(this.warningThreshold)) * 31) + Integer.hashCode(this.unknownToolThreshold)) * 31) + Integer.hashCode(this.criticalThreshold)) * 31) + Integer.hashCode(this.globalCircuitBreakerThreshold)) * 31) + Integer.hashCode(this.toolTitleReminderEvery);
    }

    public String toString() {
        return "ToolLoopConfig(historySize=" + this.historySize + ", warningThreshold=" + this.warningThreshold + ", unknownToolThreshold=" + this.unknownToolThreshold + ", criticalThreshold=" + this.criticalThreshold + ", globalCircuitBreakerThreshold=" + this.globalCircuitBreakerThreshold + ", toolTitleReminderEvery=" + this.toolTitleReminderEvery + ")";
    }

    public ToolLoopConfig(int historySize, int warningThreshold, int unknownToolThreshold, int criticalThreshold, int globalCircuitBreakerThreshold, int toolTitleReminderEvery) {
        this.historySize = historySize;
        this.warningThreshold = warningThreshold;
        this.unknownToolThreshold = unknownToolThreshold;
        this.criticalThreshold = criticalThreshold;
        this.globalCircuitBreakerThreshold = globalCircuitBreakerThreshold;
        this.toolTitleReminderEvery = toolTitleReminderEvery;
        if (!(this.warningThreshold > 0)) {
            throw new IllegalArgumentException("warningThreshold must be positive".toString());
        }
        if (!(this.toolTitleReminderEvery > 0)) {
            throw new IllegalArgumentException("toolTitleReminderEvery must be positive".toString());
        }
        if (!(this.warningThreshold < this.criticalThreshold)) {
            throw new IllegalArgumentException(("warningThreshold (" + this.warningThreshold + ") must be < criticalThreshold (" + this.criticalThreshold + ")").toString());
        }
        if (!(this.criticalThreshold < this.globalCircuitBreakerThreshold)) {
            throw new IllegalArgumentException(("criticalThreshold (" + this.criticalThreshold + ") must be < globalCircuitBreakerThreshold (" + this.globalCircuitBreakerThreshold + ")").toString());
        }
        if (this.historySize >= this.globalCircuitBreakerThreshold) {
            return;
        }
        throw new IllegalArgumentException(("historySize (" + this.historySize + ") must be >= globalCircuitBreakerThreshold (" + this.globalCircuitBreakerThreshold + ")").toString());
    }

    public /* synthetic */ ToolLoopConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 30 : i, (i7 & 2) != 0 ? 10 : i2, (i7 & 4) != 0 ? 10 : i3, (i7 & 8) != 0 ? 20 : i4, (i7 & 16) == 0 ? i5 : 30, (i7 & 32) != 0 ? 10 : i6);
    }

    public final int getHistorySize() {
        return this.historySize;
    }

    public final int getWarningThreshold() {
        return this.warningThreshold;
    }

    public final int getUnknownToolThreshold() {
        return this.unknownToolThreshold;
    }

    public final int getCriticalThreshold() {
        return this.criticalThreshold;
    }

    public final int getGlobalCircuitBreakerThreshold() {
        return this.globalCircuitBreakerThreshold;
    }

    public final int getToolTitleReminderEvery() {
        return this.toolTitleReminderEvery;
    }
}
