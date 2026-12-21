package com.openminis.app.mikova.vd;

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

/* JADX INFO: compiled from: VdPoolScreen.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.vd.VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1", f = "VdPoolScreen.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
final class VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikovaVdController $controller;
    final /* synthetic */ Integer $id;
    final /* synthetic */ MutableState<String> $launchPackage$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1(MikovaVdController mikovaVdController, Integer num, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$controller = mikovaVdController;
        this.$id = num;
        this.$launchPackage$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1(this.$controller, this.$id, this.$launchPackage$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VdPoolScreenKt$VdPoolScreen$2$3$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objStartApp = this.$controller.startApp(this.$id.intValue(), StringsKt.trim((CharSequence) VdPoolScreenKt.VdPoolScreen$lambda$9(this.$launchPackage$delegate)).toString(), this);
                if (objStartApp == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objStartApp;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int code = ((Number) $result).intValue();
        MutableState<String> mutableState = this.$message$delegate;
        switch (code) {
            case 0:
                str = "已在 d" + this.$id + " 启动 " + StringsKt.trim((CharSequence) VdPoolScreenKt.VdPoolScreen$lambda$9(this.$launchPackage$delegate)).toString();
                break;
            case 1:
                str = "用户正在主屏用这个 App,没启动(不打扰主屏)";
                break;
            case 2:
                str = "没找到可启动入口";
                break;
            default:
                str = "启动失败(code=" + code + ");本进程屏不能跑第三方 App";
                break;
        }
        VdPoolScreenKt.VdPoolScreen$lambda$13(mutableState, str);
        return Unit.INSTANCE;
    }
}
