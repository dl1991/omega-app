package com.openminis.app.ui.chat;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.State;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.share.PendingShare;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.share.SharedShareStore;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$15$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$15$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ State<String> $inputText$delegate;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ State<Integer> $shareBufferVersion$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PendingShare.Item.Kind.values().length];
            try {
                iArr[PendingShare.Item.Kind.INLINE_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PendingShare.Item.Kind.ATTACHMENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$15$1(Context context, String str, ChatViewModel chatViewModel, State<Integer> state, State<String> state2, Continuation<? super ChatScreenKt$ChatScreen$15$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$sessionId = str;
        this.$viewModel = chatViewModel;
        this.$shareBufferVersion$delegate = state;
        this.$inputText$delegate = state2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$15$1(this.$context, this.$sessionId, this.$viewModel, this.$shareBufferVersion$delegate, this.$inputText$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        String string;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (ChatScreenKt.ChatScreen$lambda$60(this.$shareBufferVersion$delegate) == 0) {
                    return Unit.INSTANCE;
                }
                PendingShare pending = ShareCoordinator.INSTANCE.consumeBuffer(this.$context, this.$sessionId);
                if (pending == null) {
                    return Unit.INSTANCE;
                }
                AppLogger.INSTANCE.info("ChatScreen", "[Share] injecting " + pending.getItems().size() + " item(s) into chat session=" + this.$sessionId);
                File sharedDir = SharedShareStore.INSTANCE.sharedFileDirectory(this.$context);
                String draft = ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate);
                Iterator it = pending.getItems().iterator();
                while (true) {
                    boolean needsTrailingSpace = true;
                    if (it.hasNext()) {
                        PendingShare.Item item = (PendingShare.Item) it.next();
                        switch (WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()]) {
                            case SendReturnMode.PREF_SEND /* 1 */:
                                String sep = draft.length() > 0 ? "\n" : "";
                                if (!StringsKt.startsWith$default(item.getValue(), "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(item.getValue(), "https://", false, 2, (Object) null)) {
                                    needsTrailingSpace = false;
                                }
                                draft = draft + sep + item.getValue() + (needsTrailingSpace ? " " : "");
                                this.$viewModel.setInputText(draft);
                                break;
                            case 2:
                                this.$viewModel.addAttachmentFromStagedShare(new File(sharedDir, item.getValue()));
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        AppLogger.INSTANCE.info("XSessionDiag", "[XSessionDiag] share/injected: session=" + StringsKt.take(this.$sessionId, 8) + " items=" + pending.getItems().size() + " draftLen=" + draft.length() + " draftHead=\"" + StringsKt.replace$default(StringsKt.take(draft, 200), "\n", "\\n", false, 4, (Object) null) + "\"");
                        this.$viewModel.markShareInjected();
                        SharedShareStore.cleanSharedFiles$default(SharedShareStore.INSTANCE, this.$context, (Set) null, 2, (Object) null);
                        boolean isEmptyChat = ((List) this.$viewModel.getMessages().getValue()).isEmpty();
                        Object value = this.$viewModel.getSessionTitle().getValue();
                        String it2 = (String) value;
                        needsTrailingSpace = (StringsKt.isBlank(it2) || Intrinsics.areEqual(it2, ChatViewModel.UNTITLED_SESSION_TITLE)) ? false : true;
                        String title = (String) (needsTrailingSpace ? value : null);
                        Context context = this.$context;
                        if (isEmptyChat) {
                            string = this.$context.getString(R.string.share_added_new_chat);
                        } else {
                            string = title != null ? this.$context.getString(R.string.share_added_to_chat, title) : this.$context.getString(R.string.share_added_this_chat);
                        }
                        Toast.makeText(context, string, 0).show();
                        return Unit.INSTANCE;
                    }
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
