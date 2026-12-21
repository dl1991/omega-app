package com.openminis.app.webapp;

import android.content.Context;
import android.graphics.Bitmap;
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

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1$iconBitmap$1", f = "AddToHomeSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1$iconBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $finalTitle;
    final /* synthetic */ MutableState<IconChoice> $selectedIcon$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1$iconBitmap$1(Context context, String str, MutableState<IconChoice> mutableState, Continuation<? super AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1$iconBitmap$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$finalTitle = str;
        this.$selectedIcon$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1$iconBitmap$1(this.$context, this.$finalTitle, this.$selectedIcon$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((AddToHomeSheetKt$AddToHomeSheet$4$1$4$1$1$1$iconBitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return AddToHomeSheetKt.renderIconBitmap(this.$context, AddToHomeSheetKt.AddToHomeSheet$lambda$19(this.$selectedIcon$delegate), this.$finalTitle);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
