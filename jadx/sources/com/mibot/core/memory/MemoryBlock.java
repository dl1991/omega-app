package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/memory/MemoryBlock;", "", "message", "", "usedIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getMessage", "()Ljava/lang/String;", "getUsedIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemoryBlock {
    private final String message;
    private final List<String> usedIds;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MemoryBlock copy$default(MemoryBlock memoryBlock, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memoryBlock.message;
        }
        if ((i & 2) != 0) {
            list = memoryBlock.usedIds;
        }
        return memoryBlock.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<String> component2() {
        return this.usedIds;
    }

    public final MemoryBlock copy(String message, List<String> usedIds) {
        Intrinsics.checkNotNullParameter(usedIds, "usedIds");
        return new MemoryBlock(message, usedIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryBlock)) {
            return false;
        }
        MemoryBlock memoryBlock = (MemoryBlock) other;
        return Intrinsics.areEqual(this.message, memoryBlock.message) && Intrinsics.areEqual(this.usedIds, memoryBlock.usedIds);
    }

    public int hashCode() {
        return ((this.message == null ? 0 : this.message.hashCode()) * 31) + this.usedIds.hashCode();
    }

    public String toString() {
        return "MemoryBlock(message=" + this.message + ", usedIds=" + this.usedIds + ")";
    }

    public MemoryBlock(String message, List<String> usedIds) {
        Intrinsics.checkNotNullParameter(usedIds, "usedIds");
        this.message = message;
        this.usedIds = usedIds;
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<String> getUsedIds() {
        return this.usedIds;
    }
}
