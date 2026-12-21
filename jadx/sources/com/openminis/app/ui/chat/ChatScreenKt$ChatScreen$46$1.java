package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.deeplink.DeepLinkCoordinator;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.preview.WebViewHolder;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$46$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$46$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $appCtx;
    final /* synthetic */ MutableState<String> $htmlPreviewFallbackTitle$delegate;
    final /* synthetic */ MutableState<Boolean> $htmlPreviewFullscreen$delegate;
    final /* synthetic */ MutableState<WebViewHolder> $htmlPreviewHolder$delegate;
    final /* synthetic */ String $sessionId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$46$1(String str, Context context, MutableState<WebViewHolder> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super ChatScreenKt$ChatScreen$46$1> continuation) {
        super(2, continuation);
        this.$sessionId = str;
        this.$appCtx = context;
        this.$htmlPreviewHolder$delegate = mutableState;
        this.$htmlPreviewFallbackTitle$delegate = mutableState2;
        this.$htmlPreviewFullscreen$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$46$1(this.$sessionId, this.$appCtx, this.$htmlPreviewHolder$delegate, this.$htmlPreviewFallbackTitle$delegate, this.$htmlPreviewFullscreen$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                DeepLinkCoordinator.HtmlPreview pending = (DeepLinkCoordinator.HtmlPreview) DeepLinkCoordinator.INSTANCE.getPendingHtmlPreview().getValue();
                if (pending == null) {
                    return Unit.INSTANCE;
                }
                if (!Intrinsics.areEqual(pending.getSessionId(), this.$sessionId)) {
                    return Unit.INSTANCE;
                }
                DeepLinkCoordinator.INSTANCE.consumePendingHtmlPreview();
                String absPath = "/var/minis" + pending.getResourcePath();
                File file = new File(absPath);
                if (!file.exists()) {
                    AppLogger.INSTANCE.warning("ChatScreen", "pinned HTML preview path missing: " + absPath);
                    return Unit.INSTANCE;
                }
                String url = "file://" + file.getAbsolutePath();
                WebViewHolder webViewHolderChatScreen$lambda$295 = ChatScreenKt.ChatScreen$lambda$295(this.$htmlPreviewHolder$delegate);
                if (webViewHolderChatScreen$lambda$295 != null) {
                    webViewHolderChatScreen$lambda$295.destroy();
                }
                MutableState<WebViewHolder> mutableState = this.$htmlPreviewHolder$delegate;
                Context context = this.$appCtx;
                Intrinsics.checkNotNull(context);
                ChatScreenKt.ChatScreen$lambda$296(mutableState, new WebViewHolder(context, url));
                ChatScreenKt.ChatScreen$lambda$299(this.$htmlPreviewFallbackTitle$delegate, pending.getTitle());
                ChatScreenKt.ChatScreen$lambda$302(this.$htmlPreviewFullscreen$delegate, true);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
