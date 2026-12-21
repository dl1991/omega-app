package com.openminis.app.ui.chat;

import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ToolFoldRows.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001aD\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0000¨\u0006\f"}, d2 = {"foldBlockId", "", "Lcom/openminis/app/ui/chat/FlatChatItem;", "foldMessageId", "applyToolFolds", "", "rows", "runsByMessage", "", "Lcom/openminis/app/ui/chat/ToolFoldPlanner$FoldedRun;", UiStates.EXPANDED, "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolFoldRowsKt {
    public static final String foldBlockId(FlatChatItem $this$foldBlockId) {
        Intrinsics.checkNotNullParameter($this$foldBlockId, "<this>");
        if ($this$foldBlockId instanceof FlatChatItem.AssistantToolUse) {
            return ((FlatChatItem.AssistantToolUse) $this$foldBlockId).getBlock().getId();
        }
        if ($this$foldBlockId instanceof FlatChatItem.AssistantThinking) {
            return ((FlatChatItem.AssistantThinking) $this$foldBlockId).getBlock().getId();
        }
        if ($this$foldBlockId instanceof FlatChatItem.AssistantMarkdownBlock) {
            return ((FlatChatItem.AssistantMarkdownBlock) $this$foldBlockId).getParentBlockId();
        }
        if ($this$foldBlockId instanceof FlatChatItem.AssistantText) {
            return ((FlatChatItem.AssistantText) $this$foldBlockId).getBlock().getId();
        }
        return null;
    }

    public static final String foldMessageId(FlatChatItem $this$foldMessageId) {
        String messageId;
        Intrinsics.checkNotNullParameter($this$foldMessageId, "<this>");
        if ($this$foldMessageId instanceof FlatChatItem.AssistantToolUse) {
            messageId = ((FlatChatItem.AssistantToolUse) $this$foldMessageId).getMessageId();
        } else if ($this$foldMessageId instanceof FlatChatItem.AssistantThinking) {
            messageId = ((FlatChatItem.AssistantThinking) $this$foldMessageId).getMessageId();
        } else if ($this$foldMessageId instanceof FlatChatItem.AssistantMarkdownBlock) {
            messageId = ((FlatChatItem.AssistantMarkdownBlock) $this$foldMessageId).getMessageId();
        } else {
            messageId = $this$foldMessageId instanceof FlatChatItem.AssistantText ? ((FlatChatItem.AssistantText) $this$foldMessageId).getMessageId() : null;
        }
        if (messageId != null) {
            return StringsKt.substringBefore$default(messageId, '#', (String) null, 2, (Object) null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<FlatChatItem> applyToolFolds(List<? extends FlatChatItem> rows, Map<String, ? extends List<ToolFoldPlanner.FoldedRun>> runsByMessage, Set<String> expanded) {
        String it;
        HashMap map;
        Object answer$iv;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(runsByMessage, "runsByMessage");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        if (runsByMessage.isEmpty()) {
            return rows;
        }
        HashMap runOfBlock = new HashMap();
        for (Map.Entry<String, ? extends List<ToolFoldPlanner.FoldedRun>> entry : runsByMessage.entrySet()) {
            String mid = entry.getKey();
            List<ToolFoldPlanner.FoldedRun> value = entry.getValue();
            HashMap $this$getOrPut$iv = runOfBlock;
            Object value$iv = $this$getOrPut$iv.get(mid);
            if (value$iv == null) {
                answer$iv = new HashMap();
                $this$getOrPut$iv.put(mid, answer$iv);
            } else {
                answer$iv = value$iv;
            }
            HashMap byBlock = (HashMap) answer$iv;
            for (ToolFoldPlanner.FoldedRun run : value) {
                for (String id : run.getMemberIds()) {
                    byBlock.put(id, run);
                }
            }
        }
        HashSet emitted = new HashSet();
        ArrayList out = new ArrayList(rows.size());
        for (FlatChatItem row : rows) {
            String bid = foldBlockId(row);
            ToolFoldPlanner.FoldedRun run2 = null;
            if (bid != null && (it = foldMessageId(row)) != null && (map = (HashMap) runOfBlock.get(it)) != null) {
                run2 = (ToolFoldPlanner.FoldedRun) map.get(bid);
            }
            if (run2 == null) {
                out.add(row);
            } else {
                String messageId = foldMessageId(row);
                if (messageId == null) {
                    messageId = "";
                }
                boolean isExpanded = expanded.contains(run2.getKey());
                if (emitted.add(messageId + "\u0000" + run2.getKey())) {
                    out.add(new FlatChatItem.AssistantToolGroup(messageId, run2.getKey(), run2.getGroup().getToolCount(), run2.getGroup().getFailedCount(), run2.getGroup().getCancelledCount(), run2.getDurationMs(), isExpanded));
                }
                if (isExpanded) {
                    out.add(row);
                }
            }
        }
        return out;
    }
}
