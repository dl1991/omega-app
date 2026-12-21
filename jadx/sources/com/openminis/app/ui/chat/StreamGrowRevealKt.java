package com.openminis.app.ui.chat;

import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamGrowReveal.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\nH\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"streamGrowReveal", "Landroidx/compose/ui/Modifier;", "STREAM_GROW_DURATION_MS", "", "STREAM_GROW_EASE_OUT", "Landroidx/compose/animation/core/CubicBezierEasing;", "getSTREAM_GROW_EASE_OUT", "()Landroidx/compose/animation/core/CubicBezierEasing;", "growOwnerMessageId", "", "Lcom/openminis/app/ui/chat/FlatChatItem;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StreamGrowRevealKt {
    public static final int STREAM_GROW_DURATION_MS = 200;
    private static final CubicBezierEasing STREAM_GROW_EASE_OUT = new CubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f);

    public static final Modifier streamGrowReveal(Modifier $this$streamGrowReveal) {
        Intrinsics.checkNotNullParameter($this$streamGrowReveal, "<this>");
        return AnimationModifierKt.animateContentSize$default(ClipKt.clipToBounds($this$streamGrowReveal), AnimationSpecKt.tween$default(200, 0, STREAM_GROW_EASE_OUT, 2, null), Alignment.INSTANCE.getTopStart(), null, 4, null);
    }

    public static final CubicBezierEasing getSTREAM_GROW_EASE_OUT() {
        return STREAM_GROW_EASE_OUT;
    }

    public static final String growOwnerMessageId(FlatChatItem $this$growOwnerMessageId) {
        String messageId;
        Intrinsics.checkNotNullParameter($this$growOwnerMessageId, "<this>");
        if (($this$growOwnerMessageId instanceof FlatChatItem.UserBubble) || ($this$growOwnerMessageId instanceof FlatChatItem.AgentCallbackCard) || ($this$growOwnerMessageId instanceof FlatChatItem.ScheduledTaskCardItem)) {
            messageId = null;
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantHeader) {
            messageId = ((FlatChatItem.AssistantHeader) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantText) {
            messageId = ((FlatChatItem.AssistantText) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantMarkdownBlock) {
            messageId = ((FlatChatItem.AssistantMarkdownBlock) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantThinking) {
            messageId = ((FlatChatItem.AssistantThinking) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantToolUse) {
            messageId = ((FlatChatItem.AssistantToolUse) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantToolGroup) {
            messageId = ((FlatChatItem.AssistantToolGroup) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantInfo) {
            messageId = ((FlatChatItem.AssistantInfo) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantTyping) {
            messageId = ((FlatChatItem.AssistantTyping) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantError) {
            messageId = ((FlatChatItem.AssistantError) $this$growOwnerMessageId).getMessageId();
        } else if ($this$growOwnerMessageId instanceof FlatChatItem.AssistantUsage) {
            messageId = ((FlatChatItem.AssistantUsage) $this$growOwnerMessageId).getMessageId();
        } else {
            if (!($this$growOwnerMessageId instanceof FlatChatItem.AssistantLegacyContent)) {
                throw new NoWhenBranchMatchedException();
            }
            messageId = ((FlatChatItem.AssistantLegacyContent) $this$growOwnerMessageId).getMessageId();
        }
        if (messageId != null) {
            return StringsKt.substringBefore$default(messageId, '#', (String) null, 2, (Object) null);
        }
        return null;
    }
}
