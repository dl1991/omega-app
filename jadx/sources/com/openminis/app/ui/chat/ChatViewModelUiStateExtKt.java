package com.openminis.app.ui.chat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ChatViewModelUiStateExt.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0000\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0004H\u0000\u001a\f\u0010\u0011\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0012"}, d2 = {"openToolDetail", "", "Lcom/openminis/app/ui/chat/ChatViewModel;", "toolBlockId", "", "closeToolDetail", "toggleBrowserSheet", "dismissBrowserSheet", "openBrowserSheetForUrl", "url", "toggleMemorySheet", "dismissMemorySheet", "addAttachment", "attachment", "Lcom/openminis/app/ui/chat/InputAttachment;", "removeAttachment", "id", "clearAttachments", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ChatViewModelUiStateExtKt {
    public static final void openToolDetail(ChatViewModel $this$openToolDetail, String toolBlockId) {
        Intrinsics.checkNotNullParameter($this$openToolDetail, "<this>");
        Intrinsics.checkNotNullParameter(toolBlockId, "toolBlockId");
        $this$openToolDetail.get_selectedToolDetailId$app_githubDebug().setValue(toolBlockId);
    }

    public static final void closeToolDetail(ChatViewModel $this$closeToolDetail) {
        Intrinsics.checkNotNullParameter($this$closeToolDetail, "<this>");
        $this$closeToolDetail.get_selectedToolDetailId$app_githubDebug().setValue((Object) null);
    }

    public static final void toggleBrowserSheet(ChatViewModel $this$toggleBrowserSheet) {
        Intrinsics.checkNotNullParameter($this$toggleBrowserSheet, "<this>");
        boolean opening = !((Boolean) $this$toggleBrowserSheet.get_showBrowserSheet$app_githubDebug().getValue()).booleanValue();
        if (opening) {
            $this$toggleBrowserSheet.getBrowserTabPool().ensureTabForUI();
        }
        $this$toggleBrowserSheet.get_showBrowserSheet$app_githubDebug().setValue(Boolean.valueOf(opening));
    }

    public static final void dismissBrowserSheet(ChatViewModel $this$dismissBrowserSheet) {
        Intrinsics.checkNotNullParameter($this$dismissBrowserSheet, "<this>");
        $this$dismissBrowserSheet.get_showBrowserSheet$app_githubDebug().setValue(false);
    }

    public static final void openBrowserSheetForUrl(ChatViewModel $this$openBrowserSheetForUrl, String url) {
        Intrinsics.checkNotNullParameter($this$openBrowserSheetForUrl, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.isBlank(url)) {
            $this$openBrowserSheetForUrl.getBrowserTabPool().ensureTabForUI();
        } else {
            $this$openBrowserSheetForUrl.getBrowserTabPool().selectOrCreateTabForURL(url);
        }
        $this$openBrowserSheetForUrl.get_showBrowserSheet$app_githubDebug().setValue(true);
    }

    public static final void toggleMemorySheet(ChatViewModel $this$toggleMemorySheet) {
        Intrinsics.checkNotNullParameter($this$toggleMemorySheet, "<this>");
        $this$toggleMemorySheet.get_showMemorySheet$app_githubDebug().setValue(Boolean.valueOf(!((Boolean) $this$toggleMemorySheet.get_showMemorySheet$app_githubDebug().getValue()).booleanValue()));
    }

    public static final void dismissMemorySheet(ChatViewModel $this$dismissMemorySheet) {
        Intrinsics.checkNotNullParameter($this$dismissMemorySheet, "<this>");
        $this$dismissMemorySheet.get_showMemorySheet$app_githubDebug().setValue(false);
    }

    public static final void addAttachment(ChatViewModel $this$addAttachment, InputAttachment attachment) {
        Intrinsics.checkNotNullParameter($this$addAttachment, "<this>");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        $this$addAttachment.get_attachments$app_githubDebug().setValue(CollectionsKt.plus((Collection) $this$addAttachment.get_attachments$app_githubDebug().getValue(), attachment));
    }

    public static final void removeAttachment(ChatViewModel $this$removeAttachment, String id) {
        Intrinsics.checkNotNullParameter($this$removeAttachment, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<List<InputAttachment>> mutableStateFlow = $this$removeAttachment.get_attachments$app_githubDebug();
        Iterable $this$filter$iv = (Iterable) $this$removeAttachment.get_attachments$app_githubDebug().getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            InputAttachment it = (InputAttachment) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    public static final void clearAttachments(ChatViewModel $this$clearAttachments) {
        Intrinsics.checkNotNullParameter($this$clearAttachments, "<this>");
        $this$clearAttachments.get_attachments$app_githubDebug().setValue(CollectionsKt.emptyList());
    }
}
