package com.openminis.app.ui.chat.share;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatShareZoomViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareZoomViewerKt$ViewerPage$1$1", f = "ChatShareZoomViewer.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
final class ChatShareZoomViewerKt$ViewerPage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ Function3<Integer, Integer, Continuation<? super Bitmap>, Object> $render;
    final /* synthetic */ MutableState<Bitmap> $shown$delegate;
    final /* synthetic */ int $widthPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatShareZoomViewerKt$ViewerPage$1$1(Function3<? super Integer, ? super Integer, ? super Continuation<? super Bitmap>, ? extends Object> function3, int i, int i2, MutableState<Bitmap> mutableState, Continuation<? super ChatShareZoomViewerKt$ViewerPage$1$1> continuation) {
        super(2, continuation);
        this.$render = function3;
        this.$index = i;
        this.$widthPx = i2;
        this.$shown$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatShareZoomViewerKt$ViewerPage$1$1(this.$render, this.$index, this.$widthPx, this.$shown$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatShareZoomViewerKt$ViewerPage$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Function3<Integer, Integer, Continuation<? super Bitmap>, Object> function3 = this.$render;
                Integer numBoxInt = Boxing.boxInt(this.$index);
                Integer numBoxInt2 = Boxing.boxInt(this.$widthPx);
                this.label = 1;
                Object objInvoke = function3.invoke(numBoxInt, numBoxInt2, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objInvoke;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap it = (Bitmap) $result;
        if (it != null) {
            this.$shown$delegate.setValue(it);
        }
        return Unit.INSTANCE;
    }
}
