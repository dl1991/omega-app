package com.openminis.app.ui.settings;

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

/* JADX INFO: compiled from: AddProviderScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.AddProviderScreenKt$ConfigureProviderScreen$1$1", f = "AddProviderScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AddProviderScreenKt$ConfigureProviderScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $defaultLabel;
    final /* synthetic */ MutableState<String> $label$delegate;
    final /* synthetic */ MutableState<Boolean> $labelEdited$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddProviderScreenKt$ConfigureProviderScreen$1$1(String str, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super AddProviderScreenKt$ConfigureProviderScreen$1$1> continuation) {
        super(2, continuation);
        this.$defaultLabel = str;
        this.$labelEdited$delegate = mutableState;
        this.$label$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddProviderScreenKt$ConfigureProviderScreen$1$1(this.$defaultLabel, this.$labelEdited$delegate, this.$label$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddProviderScreenKt$ConfigureProviderScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (!AddProviderScreenKt.ConfigureProviderScreen$lambda$41(this.$labelEdited$delegate)) {
                    AddProviderScreenKt.ConfigureProviderScreen$lambda$39(this.$label$delegate, this.$defaultLabel);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
