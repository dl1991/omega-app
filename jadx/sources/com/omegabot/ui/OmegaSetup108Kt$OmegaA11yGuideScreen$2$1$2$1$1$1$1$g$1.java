package com.omegabot.ui;

import android.content.Context;
import com.omegabot.core.OmegaShizuku;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaSetup108.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/omegabot/core/OmegaShizuku$Grant;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2$1$1$1$1$g$1", f = "OmegaSetup108.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2$1$1$1$1$g$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OmegaShizuku.Grant>>, Object> {
    final /* synthetic */ Context $ctx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2$1$1$1$1$g$1(Context context, Continuation<? super OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2$1$1$1$1$g$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2$1$1$1$1$g$1(this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OmegaShizuku.Grant>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<OmegaShizuku.Grant>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<OmegaShizuku.Grant>> continuation) {
        return ((OmegaSetup108Kt$OmegaA11yGuideScreen$2$1$2$1$1$1$1$g$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return OmegaShizuku.INSTANCE.grantAll(this.$ctx);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
