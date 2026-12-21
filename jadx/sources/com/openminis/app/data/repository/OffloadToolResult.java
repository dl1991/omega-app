package com.openminis.app.data.repository;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/data/repository/OffloadToolResult;", "", "toolUseId", "", "success", "", "output", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getToolUseId", "()Ljava/lang/String;", "getSuccess", "()Z", "getOutput", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OffloadToolResult {
    public static final int $stable = 0;
    private final String output;
    private final boolean success;
    private final String toolUseId;

    public static /* synthetic */ OffloadToolResult copy$default(OffloadToolResult offloadToolResult, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = offloadToolResult.toolUseId;
        }
        if ((i & 2) != 0) {
            z = offloadToolResult.success;
        }
        if ((i & 4) != 0) {
            str2 = offloadToolResult.output;
        }
        return offloadToolResult.copy(str, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolUseId() {
        return this.toolUseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOutput() {
        return this.output;
    }

    public final OffloadToolResult copy(String toolUseId, boolean success, String output) {
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(output, "output");
        return new OffloadToolResult(toolUseId, success, output);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffloadToolResult)) {
            return false;
        }
        OffloadToolResult offloadToolResult = (OffloadToolResult) other;
        return Intrinsics.areEqual(this.toolUseId, offloadToolResult.toolUseId) && this.success == offloadToolResult.success && Intrinsics.areEqual(this.output, offloadToolResult.output);
    }

    public int hashCode() {
        return (((this.toolUseId.hashCode() * 31) + Boolean.hashCode(this.success)) * 31) + this.output.hashCode();
    }

    public String toString() {
        return "OffloadToolResult(toolUseId=" + this.toolUseId + ", success=" + this.success + ", output=" + this.output + ")";
    }

    public OffloadToolResult(String toolUseId, boolean success, String output) {
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(output, "output");
        this.toolUseId = toolUseId;
        this.success = success;
        this.output = output;
    }

    public final String getOutput() {
        return this.output;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getToolUseId() {
        return this.toolUseId;
    }
}
