package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "q", "", "cap"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2$driver$1", f = "AndroidScreen.kt", i = {}, l = {1381}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$setWheel$2$driver$1 extends SuspendLambda implements Function3<Long, Long, Continuation<? super Unit>, Object> {
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$setWheel$2$driver$1(AndroidScreen androidScreen, Continuation<? super AndroidScreen$setWheel$2$driver$1> continuation) {
        super(3, continuation);
        this.this$0 = androidScreen;
    }

    public final Object invoke(long j, long j2, Continuation<? super Unit> continuation) {
        AndroidScreen$setWheel$2$driver$1 androidScreen$setWheel$2$driver$1 = new AndroidScreen$setWheel$2$driver$1(this.this$0, continuation);
        androidScreen$setWheel$2$driver$1.J$0 = j;
        androidScreen$setWheel$2$driver$1.J$1 = j2;
        return androidScreen$setWheel$2$driver$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Long l, Long l2, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), l2.longValue(), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2$driver$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2$driver$1$1", f = "AndroidScreen.kt", i = {}, l = {1381}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $cap;
        final /* synthetic */ long $q;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, long j2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$q = j;
            this.$cap = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$q, this.$cap, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AndroidScreen.EventClock it = (AndroidScreen.EventClock) this.L$0;
                    this.label = 1;
                    if (it.awaitQuiet(this.$q, this.$cap, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long q = this.J$0;
                long cap = this.J$1;
                this.label = 1;
                if (this.this$0.withEventClock(new AnonymousClass1(q, cap, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
