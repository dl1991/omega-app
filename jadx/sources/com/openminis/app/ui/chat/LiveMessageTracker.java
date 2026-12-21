package com.openminis.app.ui.chat;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatFlatItems.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/LiveMessageTracker;", "", "<init>", "()V", "ids", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "seeded", "", "update", "", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "streamingIds", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveMessageTracker {
    public static final int $stable = 8;
    private final HashSet<String> ids = new HashSet<>();
    private boolean seeded;

    public final Set<String> update(List<ChatMessage> messages, Collection<String> streamingIds) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(streamingIds, "streamingIds");
        if (!this.seeded && !messages.isEmpty()) {
            this.seeded = true;
            ListIterator<ChatMessage> listIterator = messages.listIterator(messages.size());
            do {
                if (!listIterator.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = listIterator.previous();
            } while (!Intrinsics.areEqual(((ChatMessage) element$iv).getRole(), "assistant"));
            ChatMessage it = (ChatMessage) element$iv;
            if (it != null) {
                this.ids.add(it.getId());
            }
        }
        ChatMessage it2 = (ChatMessage) CollectionsKt.lastOrNull((List) messages);
        if (it2 != null) {
            ChatMessage it3 = it2.isStreaming() ? it2 : null;
            if (it3 != null) {
                this.ids.add(it3.getId());
            }
        }
        this.ids.addAll(streamingIds);
        return new HashSet(this.ids);
    }
}
