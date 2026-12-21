package com.openminis.app.ui.chat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QueuedPromptBatching.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/QueuedPromptBatching;", "", "<init>", "()V", "nextInsertBatch", "", "Lcom/openminis/app/ui/chat/QueuedPrompt;", "queue", "nextDrainBatch", "supersededBy", "", "taskId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueuedPromptBatching {
    public static final int $stable = 0;
    public static final QueuedPromptBatching INSTANCE = new QueuedPromptBatching();

    private QueuedPromptBatching() {
    }

    public final List<QueuedPrompt> nextInsertBatch(List<QueuedPrompt> queue) {
        Object element$iv;
        QueuedPrompt it;
        Intrinsics.checkNotNullParameter(queue, "queue");
        List<QueuedPrompt> $this$firstOrNull$iv = queue;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (QueuedPrompt) element$iv;
        } while (!(it.isScheduledFire() || it.getOrigin() == QueuedPromptOrigin.USER));
        QueuedPrompt first = (QueuedPrompt) element$iv;
        if (first == null) {
            return CollectionsKt.emptyList();
        }
        if (first.isScheduledFire()) {
            return CollectionsKt.listOf(first);
        }
        List<QueuedPrompt> $this$filterNot$iv = queue;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            if (!((QueuedPrompt) element$iv$iv).isScheduledFire()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<QueuedPrompt> nextDrainBatch(List<QueuedPrompt> queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        QueuedPrompt first = (QueuedPrompt) CollectionsKt.firstOrNull((List) queue);
        if (first == null) {
            return CollectionsKt.emptyList();
        }
        if (first.isScheduledFire()) {
            return CollectionsKt.listOf(first);
        }
        List<QueuedPrompt> $this$filterNot$iv = queue;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            QueuedPrompt it = (QueuedPrompt) element$iv$iv;
            if (!it.isScheduledFire()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<String> supersededBy(List<QueuedPrompt> queue, String taskId) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        List<QueuedPrompt> $this$filter$iv = queue;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            QueuedPrompt it = (QueuedPrompt) element$iv$iv;
            if (Intrinsics.areEqual(it.getScheduledTaskId(), taskId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            QueuedPrompt it2 = (QueuedPrompt) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        return (List) destination$iv$iv2;
    }
}
