package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.Magpie;
import com.openminis.app.data.model.ProviderInstance;
import kotlin.Metadata;
import kotlin.Result;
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
@DebugMetadata(c = "com.omegabot.ui.OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$2$1$1", f = "OmegaScreens.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
final class OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<String> $key$delegate;
    final /* synthetic */ MutableState<String> $saved$delegate;
    final /* synthetic */ MutableState<String> $url$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$2$1$1(Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$2$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$url$delegate = mutableState;
        this.$key$delegate = mutableState2;
        this.$saved$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$2$1$1(this.$ctx, this.$url$delegate, this.$key$delegate, this.$saved$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaScreensKt$OmegaMagpieScreen$1$1$2$3$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<String> mutableState;
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MutableState<String> mutableState2 = this.$saved$delegate;
                this.L$0 = mutableState2;
                this.label = 1;
                Object objM9028saveBWLJW6A = Magpie.INSTANCE.m9028saveBWLJW6A(this.$ctx, OmegaScreensKt.OmegaMagpieScreen$lambda$42(this.$url$delegate), OmegaScreensKt.OmegaMagpieScreen$lambda$45(this.$key$delegate), this);
                if (objM9028saveBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState = mutableState2;
                value = objM9028saveBWLJW6A;
                break;
            case 1:
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                value = ((Result) $result).getValue();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Throwable it = Result.m13178exceptionOrNullimpl(value);
        mutableState.setValue(it == null ? "已保存：" + ((ProviderInstance) value).getLabel() + "（OpenAI 兼容）" : "保存失败：" + it.getMessage());
        OmegaScreensKt.OmegaMagpieScreen$lambda$55(this.$busy$delegate, false);
        return Unit.INSTANCE;
    }
}
