package com.mibot.core.cap.web.cdp;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/cdp/CdpEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt$mouseDrag$2$intercepted$1", f = "CdpInput.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
final class CdpInputKt$mouseDrag$2$intercepted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CdpEvent>, Object> {
    final /* synthetic */ InputTrack $this_mouseDrag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CdpInputKt$mouseDrag$2$intercepted$1(InputTrack inputTrack, Continuation<? super CdpInputKt$mouseDrag$2$intercepted$1> continuation) {
        super(2, continuation);
        this.$this_mouseDrag = inputTrack;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CdpInputKt$mouseDrag$2$intercepted$1(this.$this_mouseDrag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CdpEvent> continuation) {
        return ((CdpInputKt$mouseDrag$2$intercepted$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpInputKt$mouseDrag$2$intercepted$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mibot/core/cap/web/cdp/CdpEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt$mouseDrag$2$intercepted$1$1", f = "CdpInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CdpEvent, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CdpEvent cdpEvent, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(cdpEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CdpEvent it = (CdpEvent) this.L$0;
                    return Boxing.boxBoolean(Intrinsics.areEqual(it.getMethod(), "Input.dragIntercepted"));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objFirst = FlowKt.first(this.$this_mouseDrag.getSession().getEvents(), new AnonymousClass1(null), this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
