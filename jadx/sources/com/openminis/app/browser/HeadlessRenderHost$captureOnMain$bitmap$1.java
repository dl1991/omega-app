package com.openminis.app.browser;

import android.graphics.Bitmap;
import android.media.Image;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HeadlessRenderHost.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.HeadlessRenderHost$captureOnMain$bitmap$1", f = "HeadlessRenderHost.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HeadlessRenderHost$captureOnMain$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ int $h;
    final /* synthetic */ Image $owned;
    final /* synthetic */ int $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HeadlessRenderHost$captureOnMain$bitmap$1(Image image, int i, int i2, Continuation<? super HeadlessRenderHost$captureOnMain$bitmap$1> continuation) {
        super(2, continuation);
        this.$owned = image;
        this.$w = i;
        this.$h = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeadlessRenderHost$captureOnMain$bitmap$1(this.$owned, this.$w, this.$h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((HeadlessRenderHost$captureOnMain$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return HeadlessRenderHost.INSTANCE.toBitmap(this.$owned, this.$w, this.$h);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
