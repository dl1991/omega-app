package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDrawerKt$OmegaDrawer$7$1", f = "OmegaDrawer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaDrawerKt$OmegaDrawer$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $openRow$delegate;
    final /* synthetic */ MutableState<Set<String>> $selected$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;
    final /* synthetic */ boolean $visible;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaDrawerKt$OmegaDrawer$7$1(boolean z, MutableState<Boolean> mutableState, MutableState<Set<String>> mutableState2, MutableState<String> mutableState3, Continuation<? super OmegaDrawerKt$OmegaDrawer$7$1> continuation) {
        super(2, continuation);
        this.$visible = z;
        this.$selecting$delegate = mutableState;
        this.$selected$delegate = mutableState2;
        this.$openRow$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaDrawerKt$OmegaDrawer$7$1(this.$visible, this.$selecting$delegate, this.$selected$delegate, this.$openRow$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaDrawerKt$OmegaDrawer$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (!this.$visible) {
                    OmegaDrawerKt.OmegaDrawer_EputwDU$lambda$29(this.$selecting$delegate, false);
                    this.$selected$delegate.setValue(SetsKt.emptySet());
                    this.$openRow$delegate.setValue(null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
