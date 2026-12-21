package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/StreamingDelta;", "", "content", "", "toolBlocks", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "isAwaitingModelResponse", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getContent", "()Ljava/lang/String;", "getToolBlocks", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StreamingDelta {
    public static final int $stable = 8;
    private final String content;
    private final boolean isAwaitingModelResponse;
    private final List<AssistantBlock> toolBlocks;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StreamingDelta copy$default(StreamingDelta streamingDelta, String str, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = streamingDelta.content;
        }
        if ((i & 2) != 0) {
            list = streamingDelta.toolBlocks;
        }
        if ((i & 4) != 0) {
            z = streamingDelta.isAwaitingModelResponse;
        }
        return streamingDelta.copy(str, list, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<AssistantBlock> component2() {
        return this.toolBlocks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAwaitingModelResponse() {
        return this.isAwaitingModelResponse;
    }

    public final StreamingDelta copy(String content, List<AssistantBlock> toolBlocks, boolean isAwaitingModelResponse) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolBlocks, "toolBlocks");
        return new StreamingDelta(content, toolBlocks, isAwaitingModelResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreamingDelta)) {
            return false;
        }
        StreamingDelta streamingDelta = (StreamingDelta) other;
        return Intrinsics.areEqual(this.content, streamingDelta.content) && Intrinsics.areEqual(this.toolBlocks, streamingDelta.toolBlocks) && this.isAwaitingModelResponse == streamingDelta.isAwaitingModelResponse;
    }

    public int hashCode() {
        return (((this.content.hashCode() * 31) + this.toolBlocks.hashCode()) * 31) + Boolean.hashCode(this.isAwaitingModelResponse);
    }

    public String toString() {
        return "StreamingDelta(content=" + this.content + ", toolBlocks=" + this.toolBlocks + ", isAwaitingModelResponse=" + this.isAwaitingModelResponse + ")";
    }

    public StreamingDelta(String content, List<AssistantBlock> toolBlocks, boolean isAwaitingModelResponse) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolBlocks, "toolBlocks");
        this.content = content;
        this.toolBlocks = toolBlocks;
        this.isAwaitingModelResponse = isAwaitingModelResponse;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<AssistantBlock> getToolBlocks() {
        return this.toolBlocks;
    }

    public final boolean isAwaitingModelResponse() {
        return this.isAwaitingModelResponse;
    }
}
