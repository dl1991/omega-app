package com.openminis.app.mikova.vd;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VdPoolScreen.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$1$1", f = "VdPoolScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VdPoolScreenKt$VdPoolScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $focusedId$delegate;
    final /* synthetic */ State<List<VdScreen>> $screens$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VdPoolScreenKt$VdPoolScreen$1$1(MutableState<Integer> mutableState, State<? extends List<VdScreen>> state, Continuation<? super VdPoolScreenKt$VdPoolScreen$1$1> continuation) {
        super(2, continuation);
        this.$focusedId$delegate = mutableState;
        this.$screens$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VdPoolScreenKt$VdPoolScreen$1$1(this.$focusedId$delegate, this.$screens$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VdPoolScreenKt$VdPoolScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (VdPoolScreenKt.VdPoolScreen$lambda$3(this.$focusedId$delegate) != null) {
                    Iterable $this$none$iv = VdPoolScreenKt.VdPoolScreen$lambda$0(this.$screens$delegate);
                    MutableState<Integer> mutableState = this.$focusedId$delegate;
                    boolean z = true;
                    if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        for (Object element$iv : $this$none$iv) {
                            VdScreen it = (VdScreen) element$iv;
                            int displayId = it.getDisplayId();
                            Integer numVdPoolScreen$lambda$3 = VdPoolScreenKt.VdPoolScreen$lambda$3(mutableState);
                            if (numVdPoolScreen$lambda$3 != null && displayId == numVdPoolScreen$lambda$3.intValue()) {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        VdPoolScreenKt.VdPoolScreen$lambda$4(this.$focusedId$delegate, null);
                    }
                }
                if (VdPoolScreenKt.VdPoolScreen$lambda$3(this.$focusedId$delegate) == null) {
                    MutableState<Integer> mutableState2 = this.$focusedId$delegate;
                    VdScreen vdScreen = (VdScreen) CollectionsKt.firstOrNull(VdPoolScreenKt.VdPoolScreen$lambda$0(this.$screens$delegate));
                    VdPoolScreenKt.VdPoolScreen$lambda$4(mutableState2, vdScreen != null ? Boxing.boxInt(vdScreen.getDisplayId()) : null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
