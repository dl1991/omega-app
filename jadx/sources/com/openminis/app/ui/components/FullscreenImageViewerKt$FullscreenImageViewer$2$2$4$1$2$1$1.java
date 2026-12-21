package com.openminis.app.ui.components;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FullscreenImageViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1", f = "FullscreenImageViewer.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
final class FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Object $model;
    final /* synthetic */ MutableState<Boolean> $sharing$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1(Context context, Object obj, MutableState<Boolean> mutableState, Continuation<? super FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$model = obj;
        this.$sharing$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1(this.$context, this.$model, this.$sharing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullscreenImageViewerKt$FullscreenImageViewer$2$2$4$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FullscreenImageViewerKt.shareImage(this.$context, this.$model, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FullscreenImageViewerKt$FullscreenImageViewer$2$2$4.invoke$lambda$9$lambda$4(this.$sharing$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            FullscreenImageViewerKt$FullscreenImageViewer$2$2$4.invoke$lambda$9$lambda$4(this.$sharing$delegate, false);
            throw th;
        }
    }
}
