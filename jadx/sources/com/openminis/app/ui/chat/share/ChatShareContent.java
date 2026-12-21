package com.openminis.app.ui.chat.share;

import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.AssistantBlock;
import com.openminis.app.ui.chat.AssistantHeaderRule;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import com.openminis.app.ui.chat.ToolBlockStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareContent.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u0010\u001a\u001a\u00020\u0012J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ4\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00140\u00142\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareContent;", "", "<init>", "()V", "LEGACY_BLOCK_ID", "", "source", "Lcom/openminis/app/ui/chat/share/ChatShareUnitSource;", "m", "Lcom/openminis/app/ui/chat/ChatMessage;", "spacingEdge", "Lcom/openminis/app/ui/chat/share/ChatShareSpacing$Edge;", "cell", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "message", "speaker", "Lcom/openminis/app/ui/chat/share/ChatShareSpacing$Speaker;", "hasUsageRow", "", "textFragments", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "toolTitle", "cells", "messages", "currentThinkingEnabled", "estimateInputs", "Lcom/openminis/app/ui/chat/share/ChatShareEstimateInput;", "groups", "byId", "", "app_githubDebug"}, k = VoiceCorrectionDb.SCHEMA_VERSION, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatShareContent {
    public static final int $stable = 0;
    public static final ChatShareContent INSTANCE = new ChatShareContent();
    public static final String LEGACY_BLOCK_ID = "legacy";

    /* JADX INFO: compiled from: ChatShareContent.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatShareCell.Kind.values().length];
            try {
                iArr[ChatShareCell.Kind.USER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareCell.Kind.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChatShareCell.Kind.THINKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChatShareCell.Kind.TOOL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ChatShareCell.Kind.CALLBACK.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ChatShareCell.Kind.NOTE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ChatShareContent() {
    }

    public final ChatShareUnitSource source(ChatMessage m) {
        ChatShareUnitSource.Role role;
        Intrinsics.checkNotNullParameter(m, "m");
        boolean callback = Intrinsics.areEqual(m.getRole(), "user") && AgentCallback.Companion.isCallbackText(m.getContent()) && AgentCallback.Companion.parse(m.getContent()) != null;
        String role2 = m.getRole();
        if (Intrinsics.areEqual(role2, "user")) {
            role = ChatShareUnitSource.Role.USER;
        } else {
            role = Intrinsics.areEqual(role2, "assistant") ? ChatShareUnitSource.Role.ASSISTANT : ChatShareUnitSource.Role.OTHER;
        }
        return new ChatShareUnitSource(m.getId(), role, callback, m.isQueued());
    }

    public final ChatShareSpacing.Edge spacingEdge(ChatShareCell cell, ChatMessage message) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(message, "message");
        return ChatShareSpacing.INSTANCE.edge(cell.getKind(), cell.getKind() == ChatShareCell.Kind.USER && ScheduledTaskMarker.Companion.parse(message.getContent()) != null);
    }

    public final ChatShareSpacing.Speaker speaker(ChatMessage m) {
        Intrinsics.checkNotNullParameter(m, "m");
        if (Intrinsics.areEqual(m.getRole(), "system") || AssistantHeaderRule.INSTANCE.isSystemWrittenTurn(m)) {
            return ChatShareSpacing.Speaker.SKIPPED;
        }
        return Intrinsics.areEqual(m.getRole(), "assistant") ? ChatShareSpacing.Speaker.ASSISTANT : ChatShareSpacing.Speaker.USER;
    }

    public final boolean hasUsageRow(ChatMessage m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return (!Intrinsics.areEqual(m.getRole(), "assistant") || m.getTokenUsage() == null || m.isStreaming()) ? false : true;
    }

    public final List<String> textFragments(AssistantBlock block) {
        Intrinsics.checkNotNullParameter(block, "block");
        String content = block.getContent();
        if (Intrinsics.areEqual(block.getId(), LEGACY_BLOCK_ID) || content.length() > 32000) {
            return CollectionsKt.listOf(content);
        }
        List<String> listCoalesceMarkdownFragments$default = StreamingMarkdownTextKt.coalesceMarkdownFragments$default(StreamingMarkdownTextKt.splitMarkdownIntoBlockTexts(content), 0, 2, (Object) null);
        if (listCoalesceMarkdownFragments$default.isEmpty()) {
            listCoalesceMarkdownFragments$default = CollectionsKt.listOf(content);
        }
        return listCoalesceMarkdownFragments$default;
    }

    public final String toolTitle(AssistantBlock block) {
        Intrinsics.checkNotNullParameter(block, "block");
        String toolTitle = block.getToolTitle();
        if (toolTitle.length() == 0) {
            toolTitle = block.getToolName();
        }
        return toolTitle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    public final java.util.List<com.openminis.app.ui.chat.share.ChatShareCell> cells(java.util.List<com.openminis.app.ui.chat.ChatMessage> r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.share.ChatShareContent.cells(java.util.List, boolean):java.util.List");
    }

    public final AssistantBlock block(ChatShareCell cell, ChatMessage message) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(message, "message");
        String id = cell.getBlockId();
        Object obj = null;
        if (id == null) {
            return null;
        }
        if (Intrinsics.areEqual(id, LEGACY_BLOCK_ID)) {
            Iterable<AssistantBlock> $this$none$iv = message.getToolBlocks();
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                for (AssistantBlock it : $this$none$iv) {
                    if (Intrinsics.areEqual(it.getId(), id)) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                return new AssistantBlock(LEGACY_BLOCK_ID, "text", message.getContent(), (ToolBlockStatus) null, (String) null, (String) null, (String) null, 0L, 0L, (String) null, (String) null, (String) null, 4088, (DefaultConstructorMarker) null);
            }
        }
        Iterable $this$firstOrNull$iv = message.getToolBlocks();
        for (Object element$iv : $this$firstOrNull$iv) {
            AssistantBlock it2 = (AssistantBlock) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                obj = element$iv;
                break;
            }
        }
        return (AssistantBlock) obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<ChatShareEstimateInput> estimateInputs(List<? extends List<ChatShareCell>> groups, Map<String, ChatMessage> byId) throws NoWhenBranchMatchedException {
        String content;
        ChatShareEstimateInput chatShareEstimateInput;
        Map<String, ChatMessage> map = byId;
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(map, "byId");
        Iterable $this$mapNotNull$iv = CollectionsKt.flatten(groups);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ChatShareCell cell = (ChatShareCell) element$iv$iv$iv;
            ChatMessage m = map.get(cell.getMessageId());
            if (m == null) {
                chatShareEstimateInput = null;
            } else {
                String content2 = "";
                switch (WhenMappings.$EnumSwitchMapping$0[cell.getKind().ordinal()]) {
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        content2 = m.getContent();
                        break;
                    case 2:
                    case 3:
                    case 4:
                        AssistantBlock assistantBlockBlock = INSTANCE.block(cell, m);
                        content = assistantBlockBlock != null ? assistantBlockBlock.getContent() : null;
                        if (content != null) {
                            content2 = content;
                        }
                        break;
                    case 5:
                        AgentCallback agentCallback = AgentCallback.Companion.parse(m.getContent());
                        content = agentCallback != null ? agentCallback.getTitle() : null;
                        if (content != null) {
                            content2 = content;
                        }
                        break;
                    case 6:
                        String error = m.getError();
                        if (error != null) {
                            content2 = error;
                        }
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                String text = content2;
                chatShareEstimateInput = new ChatShareEstimateInput(cell.getKind(), text);
            }
            if (chatShareEstimateInput != null) {
                destination$iv$iv.add(chatShareEstimateInput);
            }
            map = byId;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv;
    }
}
