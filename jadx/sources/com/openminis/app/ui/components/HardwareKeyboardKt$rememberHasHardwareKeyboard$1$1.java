package com.openminis.app.ui.components;

import android.content.Context;
import android.content.res.Configuration;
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

/* JADX INFO: compiled from: HardwareKeyboard.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1", f = "HardwareKeyboard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $attached$delegate;
    final /* synthetic */ Configuration $configuration;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1(Context context, Configuration configuration, MutableState<Boolean> mutableState, Continuation<? super HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$configuration = configuration;
        this.$attached$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1(this.$context, this.$configuration, this.$attached$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                HardwareKeyboardKt.rememberHasHardwareKeyboard$lambda$2(this.$attached$delegate, HardwareKeyboard.INSTANCE.isAttached(this.$context, this.$configuration));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
