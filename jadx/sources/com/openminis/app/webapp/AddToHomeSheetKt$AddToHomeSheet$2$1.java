package com.openminis.app.webapp;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.webapp.AddToHomeSheetKt$AddToHomeSheet$2$1", f = "AddToHomeSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AddToHomeSheetKt$AddToHomeSheet$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fileName;
    final /* synthetic */ MutableState<String> $parsedTitle$delegate;
    final /* synthetic */ MutableState<String> $titleText$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddToHomeSheetKt$AddToHomeSheet$2$1(String str, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super AddToHomeSheetKt$AddToHomeSheet$2$1> continuation) {
        super(2, continuation);
        this.$fileName = str;
        this.$titleText$delegate = mutableState;
        this.$parsedTitle$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddToHomeSheetKt$AddToHomeSheet$2$1(this.$fileName, this.$titleText$delegate, this.$parsedTitle$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddToHomeSheetKt$AddToHomeSheet$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (StringsKt.isBlank(AddToHomeSheetKt.AddToHomeSheet$lambda$15(this.$titleText$delegate))) {
                    MutableState<String> mutableState = this.$titleText$delegate;
                    String it = AddToHomeSheetKt.AddToHomeSheet$lambda$8(this.$parsedTitle$delegate);
                    if (it != null) {
                        if (!(!StringsKt.isBlank(it))) {
                            it = null;
                        }
                        if (it == null) {
                            it = StringsKt.removeSuffix(StringsKt.removeSuffix(this.$fileName, (CharSequence) ".html"), (CharSequence) ".htm");
                        }
                    } else {
                        it = StringsKt.removeSuffix(StringsKt.removeSuffix(this.$fileName, (CharSequence) ".html"), (CharSequence) ".htm");
                    }
                    AddToHomeSheetKt.AddToHomeSheet$lambda$16(mutableState, it);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
