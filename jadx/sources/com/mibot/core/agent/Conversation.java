package com.mibot.core.agent;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.model.Author;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ*\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ \u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002J\u0014\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/agent/Conversation;", "", "<init>", "()V", "HEADER", "", "CANCELLED_OUTCOME", "stopSummary", "t", "Lcom/mibot/core/agent/Turn;", "context", "Lcom/mibot/core/model/Message;", "turns", "", "maxTurns", "", "maxTokens", "line", "n", "clip", "max", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Conversation {
    public static final String CANCELLED_OUTCOME = "已取消";
    public static final String HEADER = "Earlier turns of this conversation (for reference; what you read this time shows the current state):";
    public static final Conversation INSTANCE = new Conversation();

    private Conversation() {
    }

    public final String stopSummary(Turn t) {
        Intrinsics.checkNotNullParameter(t, "t");
        String it = StringsKt.trim((CharSequence) t.getOutcome()).toString();
        boolean z = false;
        if (Intrinsics.areEqual(t.getStatus(), RemoteStatus.CANCELLED)) {
            if ((it.length() > 0) && !Intrinsics.areEqual(it, CANCELLED_OUTCOME)) {
                z = true;
            }
        }
        if (z) {
            return it;
        }
        return null;
    }

    public static /* synthetic */ Message context$default(Conversation conversation, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 5;
        }
        if ((i3 & 4) != 0) {
            i2 = KnowledgeIndex.BODY_LIMIT;
        }
        return conversation.context(list, i, i2);
    }

    public final Message context(List<Turn> turns, int maxTurns, int maxTokens) {
        Intrinsics.checkNotNullParameter(turns, "turns");
        List recent = CollectionsKt.takeLast(turns, RangesKt.coerceAtLeast(maxTurns, 0));
        if (recent.isEmpty()) {
            return null;
        }
        while (recent.size() > 1) {
            if (TokenEstimate.INSTANCE.of("Earlier turns of this conversation (for reference; what you read this time shows the current state):\n" + context$render(recent, Integer.MAX_VALUE)) <= maxTokens) {
                break;
            }
            recent = CollectionsKt.drop(recent, 1);
        }
        String body = context$render(recent, Integer.MAX_VALUE);
        int room = RangesKt.coerceAtLeast(maxTokens - TokenEstimate.INSTANCE.of("Earlier turns of this conversation (for reference; what you read this time shows the current state):\n"), 20);
        if (TokenEstimate.INSTANCE.of("Earlier turns of this conversation (for reference; what you read this time shows the current state):\n" + body) > maxTokens) {
            body = context$render(recent, room / 3);
            if (TokenEstimate.INSTANCE.of("Earlier turns of this conversation (for reference; what you read this time shows the current state):\n" + body) > maxTokens) {
                body = TokenEstimate.INSTANCE.clip(body, room, ToolTextTail.ELLIPSIS);
            }
        }
        return new Message(Role.User, CollectionsKt.listOf(new Part.Text("Earlier turns of this conversation (for reference; what you read this time shows the current state):\n" + body)), Author.Mika);
    }

    private static final String context$render(List<Turn> list, int clip) {
        List<Turn> $this$mapIndexed$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Turn t = (Turn) item$iv$iv;
            destination$iv$iv.add(INSTANCE.line(index$iv$iv + 1, t, clip));
            index$iv$iv = index$iv$iv2;
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00f5  */
    private final String line(int n, Turn t, int clip) {
        String result;
        String str;
        boolean answered = Intrinsics.areEqual(t.getStatus(), "succeeded") || Intrinsics.areEqual(t.getStatus(), "unverified");
        if (answered && Intrinsics.areEqual(t.getResult(), RunOutcome.Partial.getWire())) {
            result = "only partly done: " + clip(t.getOutcome(), clip);
        } else if (answered && Intrinsics.areEqual(t.getResult(), RunOutcome.NotPossible.getWire())) {
            result = "not done: " + clip(t.getOutcome(), clip);
        } else if (Intrinsics.areEqual(t.getStatus(), "succeeded")) {
            result = "result: " + clip(t.getOutcome(), clip);
        } else if (Intrinsics.areEqual(t.getStatus(), "unverified")) {
            result = "result (could not be verified): " + clip(t.getOutcome(), clip);
        } else if (Intrinsics.areEqual(t.getStatus(), RemoteStatus.CANCELLED)) {
            String it = stopSummary(t);
            if (it != null) {
                result = "the user stopped this task partway; before the stop: " + INSTANCE.clip(it, clip);
                if (result == null) {
                    result = "the user cancelled this task";
                }
            } else {
                result = "the user cancelled this task";
            }
        } else {
            result = "not finished, reason: " + clip(t.getOutcome(), clip);
        }
        String host = t.getKeptPage();
        if (host != null) {
            str = t.getKeptPageClosed() == null ? "; after it Omega kept the page on " + host + " running in the background" : "; Omega kept the page on " + host + " running after it, and that page has since been closed";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String kept = str;
        return n + ". The user said: " + clip(t.getUserText(), clip) + ReadableCore.clauseSeparatorKey + result + kept;
    }

    private final String clip(String $this$clip, int max) {
        return (max == Integer.MAX_VALUE || TokenEstimate.INSTANCE.of($this$clip) <= max) ? $this$clip : TokenEstimate.INSTANCE.clip($this$clip, max, ToolTextTail.ELLIPSIS);
    }
}
