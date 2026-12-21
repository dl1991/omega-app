package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import com.openminis.app.speech.correction.ScreenContextBuilder;
import com.openminis.app.speech.correction.TypedVocabularyBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceScreenContext.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a(\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¨\u0006\u000b"}, d2 = {"toScreenSegment", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Segment;", "Lcom/openminis/app/ui/chat/FlatChatItem;", "captureVoiceScreenSnapshot", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Snapshot;", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "items", "", "reverseLayout", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceScreenContextKt {
    public static final ScreenContextBuilder.Segment toScreenSegment(FlatChatItem $this$toScreenSegment) {
        Intrinsics.checkNotNullParameter($this$toScreenSegment, "<this>");
        if ($this$toScreenSegment instanceof FlatChatItem.UserBubble) {
            return new ScreenContextBuilder.Segment(((FlatChatItem.UserBubble) $this$toScreenSegment).getKey(), ((FlatChatItem.UserBubble) $this$toScreenSegment).getMessage().getId(), ScreenContextBuilder.Kind.USER, TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(((FlatChatItem.UserBubble) $this$toScreenSegment).getMessage().getContent()));
        }
        if ($this$toScreenSegment instanceof FlatChatItem.AssistantText) {
            return new ScreenContextBuilder.Segment(((FlatChatItem.AssistantText) $this$toScreenSegment).getKey(), ((FlatChatItem.AssistantText) $this$toScreenSegment).getMessageId(), ScreenContextBuilder.Kind.ASSISTANT, ((FlatChatItem.AssistantText) $this$toScreenSegment).getBlock().getContent());
        }
        if ($this$toScreenSegment instanceof FlatChatItem.AssistantMarkdownBlock) {
            return new ScreenContextBuilder.Segment(((FlatChatItem.AssistantMarkdownBlock) $this$toScreenSegment).getKey(), ((FlatChatItem.AssistantMarkdownBlock) $this$toScreenSegment).getMessageId(), ScreenContextBuilder.Kind.ASSISTANT, ((FlatChatItem.AssistantMarkdownBlock) $this$toScreenSegment).getRawText());
        }
        if ($this$toScreenSegment instanceof FlatChatItem.AssistantLegacyContent) {
            return new ScreenContextBuilder.Segment(((FlatChatItem.AssistantLegacyContent) $this$toScreenSegment).getKey(), ((FlatChatItem.AssistantLegacyContent) $this$toScreenSegment).getMessageId(), ScreenContextBuilder.Kind.ASSISTANT, ((FlatChatItem.AssistantLegacyContent) $this$toScreenSegment).getContent());
        }
        if ($this$toScreenSegment instanceof FlatChatItem.AssistantToolUse) {
            String key = ((FlatChatItem.AssistantToolUse) $this$toScreenSegment).getKey();
            String messageId = ((FlatChatItem.AssistantToolUse) $this$toScreenSegment).getMessageId();
            ScreenContextBuilder.Kind kind = ScreenContextBuilder.Kind.TOOL;
            String toolTitle = ((FlatChatItem.AssistantToolUse) $this$toScreenSegment).getBlock().getToolTitle();
            if (StringsKt.isBlank(toolTitle)) {
                toolTitle = ((FlatChatItem.AssistantToolUse) $this$toScreenSegment).getBlock().getToolName();
            }
            return new ScreenContextBuilder.Segment(key, messageId, kind, toolTitle);
        }
        return new ScreenContextBuilder.Segment($this$toScreenSegment.getKey(), "", null, "");
    }

    public static final ScreenContextBuilder.Snapshot captureVoiceScreenSnapshot(LazyListState listState, List<? extends FlatChatItem> items, boolean reverseLayout) {
        ScreenContextBuilder.VisibleItem visibleItem;
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(items, "items");
        LazyListLayoutInfo info = listState.getLayoutInfo();
        if (items.isEmpty() || info.getVisibleItemsInfo().isEmpty()) {
            return null;
        }
        List<? extends FlatChatItem> $this$map$iv = items;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            FlatChatItem it = (FlatChatItem) item$iv$iv;
            destination$iv$iv.add(toScreenSegment(it));
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Iterable $this$mapNotNull$iv = info.getVisibleItemsInfo();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            LazyListItemInfo v = (LazyListItemInfo) element$iv$iv$iv;
            Object key = v.getKey();
            String str = key instanceof String ? (String) key : null;
            if (str != null) {
                String it2 = str;
                visibleItem = new ScreenContextBuilder.VisibleItem(it2, v.getOffset(), v.getSize());
            } else {
                visibleItem = null;
            }
            if (visibleItem != null) {
                destination$iv$iv2.add(visibleItem);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return new ScreenContextBuilder.Snapshot(arrayList, (List) destination$iv$iv2, info.getViewportStartOffset(), info.getViewportEndOffset(), reverseLayout);
    }
}
