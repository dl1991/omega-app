package com.omegabot.ui;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.State;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaAppearance.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaAppearanceKt$OmegaAppearancePage$4$1", f = "OmegaAppearance.kt", i = {0}, l = {80, 81}, m = "invokeSuspend", n = {"a"}, s = {"L$0"})
final class OmegaAppearanceKt$OmegaAppearancePage$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<String> $anchor$delegate;
    final /* synthetic */ Map<String, Integer> $anchors;
    final /* synthetic */ ScrollState $scroll;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaAppearanceKt$OmegaAppearancePage$4$1(Map<String, Integer> map, State<String> state, ScrollState scrollState, Continuation<? super OmegaAppearanceKt$OmegaAppearancePage$4$1> continuation) {
        super(2, continuation);
        this.$anchors = map;
        this.$anchor$delegate = state;
        this.$scroll = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaAppearanceKt$OmegaAppearancePage$4$1(this.$anchors, this.$anchor$delegate, this.$scroll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaAppearanceKt$OmegaAppearancePage$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String a;
        Integer num;
        Object objScrollTo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                a = OmegaAppearanceKt.OmegaAppearancePage$lambda$12(this.$anchor$delegate);
                if (a == null) {
                    return Unit.INSTANCE;
                }
                this.L$0 = a;
                this.label = 1;
                if (DelayKt.delay(700L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                num = this.$anchors.get(a);
                if (num != null) {
                    ScrollState scrollState = this.$scroll;
                    int it = num.intValue();
                    this.L$0 = null;
                    this.label = 2;
                    objScrollTo = scrollState.scrollTo(it, this);
                    if (objScrollTo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objScrollTo;
                    Boxing.boxFloat(((Number) $result).floatValue());
                }
                OmegaShellDebug.INSTANCE.getAppearanceAnchor().setValue(null);
                return Unit.INSTANCE;
            case 1:
                a = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                num = this.$anchors.get(a);
                if (num != null) {
                    ScrollState scrollState2 = this.$scroll;
                    int it2 = num.intValue();
                    this.L$0 = null;
                    this.label = 2;
                    objScrollTo = scrollState2.scrollTo(it2, this);
                    if (objScrollTo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objScrollTo;
                    Boxing.boxFloat(((Number) $result).floatValue());
                }
                OmegaShellDebug.INSTANCE.getAppearanceAnchor().setValue(null);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                Boxing.boxFloat(((Number) $result).floatValue());
                OmegaShellDebug.INSTANCE.getAppearanceAnchor().setValue(null);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
