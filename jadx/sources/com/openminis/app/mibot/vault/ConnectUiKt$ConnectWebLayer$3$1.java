package com.openminis.app.mibot.vault;

import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import com.mibot.cap.phone.a11y.StillFrameRead;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ConnectUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.ConnectUiKt$ConnectWebLayer$3$1", f = "ConnectUi.kt", i = {}, l = {240, 240}, m = "invokeSuspend", n = {}, s = {})
final class ConnectUiKt$ConnectWebLayer$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableIntState $resumes$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectUiKt$ConnectWebLayer$3$1(Context context, MutableIntState mutableIntState, Continuation<? super ConnectUiKt$ConnectWebLayer$3$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$resumes$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectUiKt$ConnectWebLayer$3$1(this.$ctx, this.$resumes$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConnectUiKt$ConnectWebLayer$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (ConnectUiKt.ConnectWebLayer$lambda$9(this.$resumes$delegate) > 0) {
                    this.label = 1;
                    if (DelayKt.delay(450L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AutoKey.INSTANCE.onAppResume(this.$ctx);
                    this.label = 2;
                    if (DelayKt.delay(StillFrameRead.STILL_CAP_MS, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AutoKey.INSTANCE.onAppResume(this.$ctx);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                AutoKey.INSTANCE.onAppResume(this.$ctx);
                this.label = 2;
                if (DelayKt.delay(StillFrameRead.STILL_CAP_MS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AutoKey.INSTANCE.onAppResume(this.$ctx);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                AutoKey.INSTANCE.onAppResume(this.$ctx);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
