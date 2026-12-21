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

/* JADX INFO: compiled from: ImageGalleryViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1", f = "ImageGalleryViewer.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {})
final class ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ImageGalleryItem $currentItem;
    final /* synthetic */ MutableState<Boolean> $sharing$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1(Context context, ImageGalleryItem imageGalleryItem, MutableState<Boolean> mutableState, Continuation<? super ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$currentItem = imageGalleryItem;
        this.$sharing$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1(this.$context, this.$currentItem, this.$sharing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FullscreenImageViewerKt.shareImage(this.$context, this.$currentItem.getModel(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$5(this.$sharing$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ImageGalleryViewerKt$ImageGalleryViewer$4$2$3.invoke$lambda$12$lambda$11$lambda$10$lambda$5(this.$sharing$delegate, false);
            throw th;
        }
    }
}
