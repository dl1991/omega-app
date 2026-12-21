package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: QueuedCallbackReminder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J$\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\f\u001a\u00020\rJ\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/QueuedCallbackReminder;", "", "<init>", "()V", "pending", "", "Lkotlin/Pair;", "Lcom/openminis/app/ui/chat/QueuedPrompt;", "Lcom/openminis/app/agent/jobs/AgentCallback;", "queue", "plan", "Lcom/openminis/app/ui/chat/QueuedCallbackReminder$Plan;", "text", "", "callbacks", "inject", "Lcom/openminis/app/data/model/LLMMessage;", "messages", "markSent", "Plan", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueuedCallbackReminder {
    public static final int $stable = 0;
    public static final QueuedCallbackReminder INSTANCE = new QueuedCallbackReminder();

    private QueuedCallbackReminder() {
    }

    /* JADX INFO: compiled from: QueuedCallbackReminder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/QueuedCallbackReminder$Plan;", "", "promptIds", "", "", "text", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getPromptIds", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Plan {
        public static final int $stable = 8;
        private final List<String> promptIds;
        private final String text;

        public Plan(List<String> promptIds, String text) {
            Intrinsics.checkNotNullParameter(promptIds, "promptIds");
            Intrinsics.checkNotNullParameter(text, "text");
            this.promptIds = promptIds;
            this.text = text;
        }

        public final List<String> getPromptIds() {
            return this.promptIds;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final List<Pair<QueuedPrompt, AgentCallback>> pending(List<QueuedPrompt> queue) {
        AgentCallback callback;
        Intrinsics.checkNotNullParameter(queue, "queue");
        List<QueuedPrompt> $this$mapNotNull$iv = queue;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            QueuedPrompt prompt = (QueuedPrompt) element$iv$iv$iv;
            Pair pair = (prompt.getReminderSent() || prompt.isScheduledFire() || prompt.getOrigin() != QueuedPromptOrigin.PROGRAMMATIC || (callback = AgentCallback.INSTANCE.parse(prompt.getText())) == null || callback.getKind() != AgentCallback.Kind.FINISHED) ? null : TuplesKt.to(prompt, callback);
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
        }
        return (List) destination$iv$iv;
    }

    public final Plan plan(List<QueuedPrompt> queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        List<Pair<QueuedPrompt, AgentCallback>> listPending = pending(queue);
        if (listPending.isEmpty()) {
            return null;
        }
        List<Pair<QueuedPrompt, AgentCallback>> $this$map$iv = listPending;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add(((QueuedPrompt) it.getFirst()).getId());
        }
        ArrayList arrayList = (List) destination$iv$iv;
        List<Pair<QueuedPrompt, AgentCallback>> $this$map$iv2 = listPending;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair it2 = (Pair) item$iv$iv2;
            destination$iv$iv2.add((AgentCallback) it2.getSecond());
        }
        return new Plan(arrayList, text((List) destination$iv$iv2));
    }

    public final String text(List<AgentCallback> callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        String jobs = CollectionsKt.joinToString$default(callbacks, ReadableCore.clauseSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.QueuedCallbackReminder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QueuedCallbackReminder.text$lambda$4((AgentCallback) obj);
            }
        }, 30, null);
        return "<system-reminder>\nBackground update: sub agent(s) you delegated have finished, and the result is queued for this conversation: " + jobs + "\n\nIt has NOT been delivered to you yet. It arrives as a new message only after your current turn ends, i.e. when you reply without calling more tools. Your call:\n- If the result could change what you do next, or your remaining work is short or non-essential, wrap up now and end the turn with a brief summary. The result will then arrive.\n- If your current work is independent of it and must finish first, keep going. The result stays queued and won't be lost.\n\nDon't poll for it, re-delegate, or mention this reminder to the user.\n</system-reminder>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence text$lambda$4(AgentCallback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        if (StringsKt.isBlank(title)) {
            title = "sub agent";
        }
        return ((Object) title) + " (job " + it.getJobId() + ReadableCore.listSeparatorKey + it.getStatus() + ")";
    }

    public final List<LLMMessage> inject(List<LLMMessage> messages, String text) {
        LLMMessage newTail;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(text, "text");
        LLMMessage tail = (LLMMessage) CollectionsKt.lastOrNull((List) messages);
        if (tail == null || tail.getRole() != LLMMessage.Role.USER) {
            return null;
        }
        String suffix = "\n\n" + text;
        List<AgentContentPart> contentParts = tail.getContentParts();
        AgentContentPart last = (AgentContentPart) CollectionsKt.lastOrNull((List) contentParts);
        if (last == null) {
            newTail = LLMMessage.copy$default(tail, null, tail.getContent() + suffix, null, null, null, null, null, ConfigOffloadHandler.EXIT_USER_REJECTED, null);
        } else if (last instanceof AgentContentPart.Text) {
            newTail = LLMMessage.copy$default(tail, null, null, null, null, CollectionsKt.plus((Collection<? extends AgentContentPart.Text>) CollectionsKt.dropLast(contentParts, 1), new AgentContentPart.Text(((AgentContentPart.Text) last).getText() + suffix)), null, null, 111, null);
        } else if (last instanceof AgentContentPart.ToolResult) {
            newTail = LLMMessage.copy$default(tail, null, null, null, null, CollectionsKt.plus((Collection<? extends AgentContentPart.ToolResult>) CollectionsKt.dropLast(contentParts, 1), AgentContentPart.ToolResult.copy$default((AgentContentPart.ToolResult) last, null, null, ((AgentContentPart.ToolResult) last).getContent() + suffix, false, null, null, null, 123, null)), null, null, 111, null);
        } else {
            newTail = LLMMessage.copy$default(tail, null, null, null, null, CollectionsKt.plus((Collection<? extends AgentContentPart.Text>) contentParts, new AgentContentPart.Text(text)), null, null, 111, null);
        }
        return CollectionsKt.plus((Collection<? extends LLMMessage>) CollectionsKt.dropLast(messages, 1), newTail);
    }

    public final List<QueuedPrompt> markSent(List<QueuedPrompt> queue, Plan plan) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Set ids = CollectionsKt.toSet(plan.getPromptIds());
        List<QueuedPrompt> $this$map$iv = queue;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            QueuedPrompt it = (QueuedPrompt) item$iv$iv;
            destination$iv$iv.add((!ids.contains(it.getId()) || it.getReminderSent()) ? it : QueuedPrompt.copy$default(it, null, null, null, null, null, null, true, 63, null));
        }
        return (List) destination$iv$iv;
    }
}
