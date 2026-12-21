package com.openminis.app.ui.chat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingRowSettle.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/ThinkingRowSettle;", "", "<init>", "()V", "settled", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "messages", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThinkingRowSettle {
    public static final int $stable = 0;
    public static final ThinkingRowSettle INSTANCE = new ThinkingRowSettle();

    private ThinkingRowSettle() {
    }

    public final List<ChatMessage> settled(List<ChatMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<ChatMessage> $this$none$iv = messages;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                ChatMessage it = (ChatMessage) element$iv;
                if (it.isStreaming() || it.isAwaitingModelResponse()) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        List<ChatMessage> $this$map$iv = messages;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatMessage it2 = (ChatMessage) item$iv$iv;
            destination$iv$iv.add((it2.isStreaming() || it2.isAwaitingModelResponse()) ? it2.copy((122879 & 1) != 0 ? it2.id : null, (122879 & 2) != 0 ? it2.role : null, (122879 & 4) != 0 ? it2.content : null, (122879 & 8) != 0 ? it2.isStreaming : false, (122879 & 16) != 0 ? it2.isAwaitingModelResponse : false, (122879 & 32) != 0 ? it2.imageUris : null, (122879 & 64) != 0 ? it2.attachmentNames : null, (122879 & 128) != 0 ? it2.attachmentUris : null, (122879 & 256) != 0 ? it2.toolBlocks : null, (122879 & 512) != 0 ? it2.thinkingLevel : null, (122879 & 1024) != 0 ? it2.error : null, (122879 & 2048) != 0 ? it2.isQueued : false, (122879 & 4096) != 0 ? it2.queuedPromptId : null, (122879 & 8192) != 0 ? it2.isCompactedHistory : false, (122879 & 16384) != 0 ? it2.sourceDbIds : null, (122879 & 32768) != 0 ? it2.tokenUsage : null, (122879 & 65536) != 0 ? it2.completedAt : null) : it2);
        }
        return (List) destination$iv$iv;
    }
}
