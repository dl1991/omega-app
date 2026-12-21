package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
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

/* JADX INFO: compiled from: OmegaScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaScreensKt$OmegaControlScreen$1$1$5$2$1$1$2", f = "OmegaScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaScreensKt$OmegaControlScreen$1$1$5$2$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<List<OmegaShizuku.Grant>> $grants$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaScreensKt$OmegaControlScreen$1$1$5$2$1$1$2(Context context, MutableState<List<OmegaShizuku.Grant>> mutableState, Continuation<? super OmegaScreensKt$OmegaControlScreen$1$1$5$2$1$1$2> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$grants$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaScreensKt$OmegaControlScreen$1$1$5$2$1$1$2(this.$ctx, this.$grants$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaScreensKt$OmegaControlScreen$1$1$5$2$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.$grants$delegate.setValue(OmegaShizuku.INSTANCE.grantAll(this.$ctx));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
