package com.openminis.app.agent;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolLoopDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/openminis/app/agent/ToolCallRecord;", "", "toolName", "", "argsHash", "resultHash", "unknownToolName", "toolCallId", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getToolName", "()Ljava/lang/String;", "getArgsHash", "getResultHash", "getUnknownToolName", "getToolCallId", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ToolCallRecord {
    public static final int $stable = 0;
    private final String argsHash;
    private final String resultHash;
    private final long timestamp;
    private final String toolCallId;
    private final String toolName;
    private final String unknownToolName;

    public static /* synthetic */ ToolCallRecord copy$default(ToolCallRecord toolCallRecord, String str, String str2, String str3, String str4, String str5, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toolCallRecord.toolName;
        }
        if ((i & 2) != 0) {
            str2 = toolCallRecord.argsHash;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = toolCallRecord.resultHash;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = toolCallRecord.unknownToolName;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = toolCallRecord.toolCallId;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            j = toolCallRecord.timestamp;
        }
        return toolCallRecord.copy(str, str6, str7, str8, str9, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolName() {
        return this.toolName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArgsHash() {
        return this.argsHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResultHash() {
        return this.resultHash;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnknownToolName() {
        return this.unknownToolName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToolCallId() {
        return this.toolCallId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final ToolCallRecord copy(String toolName, String argsHash, String resultHash, String unknownToolName, String toolCallId, long timestamp) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(argsHash, "argsHash");
        return new ToolCallRecord(toolName, argsHash, resultHash, unknownToolName, toolCallId, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolCallRecord)) {
            return false;
        }
        ToolCallRecord toolCallRecord = (ToolCallRecord) other;
        return Intrinsics.areEqual(this.toolName, toolCallRecord.toolName) && Intrinsics.areEqual(this.argsHash, toolCallRecord.argsHash) && Intrinsics.areEqual(this.resultHash, toolCallRecord.resultHash) && Intrinsics.areEqual(this.unknownToolName, toolCallRecord.unknownToolName) && Intrinsics.areEqual(this.toolCallId, toolCallRecord.toolCallId) && this.timestamp == toolCallRecord.timestamp;
    }

    public int hashCode() {
        return (((((((((this.toolName.hashCode() * 31) + this.argsHash.hashCode()) * 31) + (this.resultHash == null ? 0 : this.resultHash.hashCode())) * 31) + (this.unknownToolName == null ? 0 : this.unknownToolName.hashCode())) * 31) + (this.toolCallId != null ? this.toolCallId.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "ToolCallRecord(toolName=" + this.toolName + ", argsHash=" + this.argsHash + ", resultHash=" + this.resultHash + ", unknownToolName=" + this.unknownToolName + ", toolCallId=" + this.toolCallId + ", timestamp=" + this.timestamp + ")";
    }

    public ToolCallRecord(String toolName, String argsHash, String resultHash, String unknownToolName, String toolCallId, long timestamp) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(argsHash, "argsHash");
        this.toolName = toolName;
        this.argsHash = argsHash;
        this.resultHash = resultHash;
        this.unknownToolName = unknownToolName;
        this.toolCallId = toolCallId;
        this.timestamp = timestamp;
    }

    public /* synthetic */ ToolCallRecord(String str, String str2, String str3, String str4, String str5, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getToolName() {
        return this.toolName;
    }

    public final String getArgsHash() {
        return this.argsHash;
    }

    public final String getResultHash() {
        return this.resultHash;
    }

    public final String getUnknownToolName() {
        return this.unknownToolName;
    }

    public final String getToolCallId() {
        return this.toolCallId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
