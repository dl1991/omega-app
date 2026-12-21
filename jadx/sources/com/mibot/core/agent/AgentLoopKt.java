package com.mibot.core.agent;

import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"batchViewNote", "", "content", "cleanReplyParts", "", "Lcom/mibot/core/model/Part;", "parts", "text", "MEMORY_VERBS", "", "Lcom/mibot/core/tool/Verb;", "DISCUSSION_LOOKUP_VERBS", "WEB_CHANNEL_PREFIX", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentLoopKt {
    private static final String WEB_CHANNEL_PREFIX = "用网页";
    private static final Set<Verb> MEMORY_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.MemorySearch, Verb.MemorySave, Verb.MemoryEdit});
    private static final Set<Verb> DISCUSSION_LOOKUP_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.MemorySearch, Verb.KnowledgeSearch, Verb.KnowledgeRead, Verb.SkillSearch, Verb.SkillRead, Verb.HistoryRead});

    /* JADX INFO: Access modifiers changed from: private */
    public static final String batchViewNote(String content) {
        return Feedback.INSTANCE.format("batch_view_note", TuplesKt.to("screen", content));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Part> cleanReplyParts(List<? extends Part> list, String text) {
        Part.Text text2;
        boolean textWritten = false;
        List<? extends Part> $this$mapNotNull$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part part = (Part) element$iv$iv$iv;
            if (!(part instanceof Part.Text)) {
                text2 = part;
            } else if (textWritten) {
                text2 = null;
            } else {
                textWritten = true;
                Part.Text text3 = new Part.Text(text);
                if (!(text.length() > 0)) {
                    text3 = null;
                }
                text2 = text3;
            }
            if (text2 != null) {
                destination$iv$iv.add(text2);
            }
        }
        return (List) destination$iv$iv;
    }
}
