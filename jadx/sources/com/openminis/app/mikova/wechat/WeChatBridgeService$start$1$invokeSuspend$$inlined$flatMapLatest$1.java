package com.openminis.app.mikova.wechat;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.core.uistate.ScreenEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0015\u0010\u0005\u001a\u0011H\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH\n¨\u0006\t"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "value", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mikova.wechat.WeChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1", f = "WeChatBridgeService.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class WeChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super ScreenEvent>, ScreenAccessibility, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public WeChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super ScreenEvent> flowCollector, ScreenAccessibility screenAccessibility, Continuation<? super Unit> continuation) {
        WeChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1 weChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1 = new WeChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1(continuation);
        weChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = flowCollector;
        weChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = screenAccessibility;
        return weChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $completion) {
        Flow<ScreenEvent> flowEmptyFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($completion);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object it = this.L$1;
                ScreenAccessibility svc = (ScreenAccessibility) it;
                if (svc == null || (flowEmptyFlow = svc.notificationEvents()) == null) {
                    flowEmptyFlow = FlowKt.emptyFlow();
                }
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, flowEmptyFlow, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($completion);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
