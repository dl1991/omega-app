package com.openminis.app.ui.components;

import android.content.Context;
import android.widget.Toast;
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
@DebugMetadata(c = "com.openminis.app.ui.components.ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1", f = "ImageGalleryViewer.kt", i = {}, l = {313}, m = "invokeSuspend", n = {}, s = {})
final class ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ImageGalleryItem $currentItem;
    final /* synthetic */ String $saveFailedMsg;
    final /* synthetic */ String $savedToAlbumMsg;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1(Context context, ImageGalleryItem imageGalleryItem, String str, String str2, Continuation<? super ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$currentItem = imageGalleryItem;
        this.$savedToAlbumMsg = str;
        this.$saveFailedMsg = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1(this.$context, this.$currentItem, this.$savedToAlbumMsg, this.$saveFailedMsg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageGalleryViewerKt$ImageGalleryViewer$4$2$3$1$1$2$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objSaveImageToGallery = FullscreenImageViewerKt.saveImageToGallery(this.$context, this.$currentItem.getModel(), this);
                if (objSaveImageToGallery == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objSaveImageToGallery;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean saved = ((Boolean) $result).booleanValue();
        String msg = saved ? this.$savedToAlbumMsg : this.$saveFailedMsg;
        Toast.makeText(this.$context, msg, 0).show();
        return Unit.INSTANCE;
    }
}
