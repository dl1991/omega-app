package com.openminis.app.ui.chat.share;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ChatSharePreviewControls.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$ChatShareToast$1$1", f = "ChatSharePreviewControls.kt", i = {}, l = {196, 198}, m = "invokeSuspend", n = {}, s = {})
final class ChatSharePreviewControlsKt$ChatShareToast$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatShareToastMessage $message;
    final /* synthetic */ Function1<ChatShareToastMessage, Unit> $onDone;
    final /* synthetic */ MutableState<ChatShareToastMessage> $shown$delegate;
    final /* synthetic */ MutableState<Boolean> $visible$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatSharePreviewControlsKt$ChatShareToast$1$1(ChatShareToastMessage chatShareToastMessage, Function1<? super ChatShareToastMessage, Unit> function1, MutableState<ChatShareToastMessage> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatSharePreviewControlsKt$ChatShareToast$1$1> continuation) {
        super(2, continuation);
        this.$message = chatShareToastMessage;
        this.$onDone = function1;
        this.$shown$delegate = mutableState;
        this.$visible$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatSharePreviewControlsKt$ChatShareToast$1$1(this.$message, this.$onDone, this.$shown$delegate, this.$visible$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatSharePreviewControlsKt$ChatShareToast$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$message == null) {
                    return Unit.INSTANCE;
                }
                this.$shown$delegate.setValue(this.$message);
                ChatSharePreviewControlsKt.ChatShareToast$lambda$28(this.$visible$delegate, true);
                this.label = 1;
                if (DelayKt.delay(1600L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ChatSharePreviewControlsKt.ChatShareToast$lambda$28(this.$visible$delegate, false);
                this.label = 2;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onDone.invoke(this.$message);
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                ChatSharePreviewControlsKt.ChatShareToast$lambda$28(this.$visible$delegate, false);
                this.label = 2;
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onDone.invoke(this.$message);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.$onDone.invoke(this.$message);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
