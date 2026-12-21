package com.openminis.app.mibot.groups;

import androidx.compose.foundation.lazy.LazyListState;
import com.mibot.cap.phone.a11y.AndroidScreen;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupChatScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.groups.GroupChatScreenKt$GroupChatScreen$1$1", f = "GroupChatScreen.kt", i = {}, l = {AndroidScreen.SYSTEM_ACTION_REQUEST}, m = "invokeSuspend", n = {}, s = {})
final class GroupChatScreenKt$GroupChatScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $list;
    final /* synthetic */ List<GroupMessage> $messages;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupChatScreenKt$GroupChatScreen$1$1(List<GroupMessage> list, LazyListState lazyListState, Continuation<? super GroupChatScreenKt$GroupChatScreen$1$1> continuation) {
        super(2, continuation);
        this.$messages = list;
        this.$list = lazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupChatScreenKt$GroupChatScreen$1$1(this.$messages, this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GroupChatScreenKt$GroupChatScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$messages.isEmpty()) {
                    this.label = 1;
                    if (LazyListState.animateScrollToItem$default(this.$list, this.$messages.size(), 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
