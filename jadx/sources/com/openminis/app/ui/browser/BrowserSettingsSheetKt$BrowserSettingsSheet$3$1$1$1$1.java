package com.openminis.app.ui.browser;

import androidx.compose.runtime.MutableIntState;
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

/* JADX INFO: compiled from: BrowserSettingsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1", f = "BrowserSettingsSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $cookieDeleteFailed$delegate;
    final /* synthetic */ MutableIntState $cookieRevision$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1(MutableState<String> mutableState, MutableIntState mutableIntState, Continuation<? super BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1> continuation) {
        super(2, continuation);
        this.$cookieDeleteFailed$delegate = mutableState;
        this.$cookieRevision$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1(this.$cookieDeleteFailed$delegate, this.$cookieRevision$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserSettingsSheetKt$BrowserSettingsSheet$3$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$cookieDeleteFailed$delegate.setValue(null);
                this.$cookieRevision$delegate.setIntValue(BrowserSettingsSheetKt.BrowserSettingsSheet$lambda$32(this.$cookieRevision$delegate) + 1);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
