package com.openminis.app.ui.sandbox;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1", f = "MirrorSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MirrorCategory $category;
    final /* synthetic */ Context $context;
    final /* synthetic */ MirrorSpeedTestViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1(MirrorSpeedTestViewModel mirrorSpeedTestViewModel, Context context, MirrorCategory mirrorCategory, Continuation<? super MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1> continuation) {
        super(2, continuation);
        this.$vm = mirrorSpeedTestViewModel;
        this.$context = context;
        this.$category = mirrorCategory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1(this.$vm, this.$context, this.$category, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$vm.runTest(this.$context, this.$category);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
