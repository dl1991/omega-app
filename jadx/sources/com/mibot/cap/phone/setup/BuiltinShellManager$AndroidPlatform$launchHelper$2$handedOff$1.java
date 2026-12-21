package com.mibot.cap.phone.setup;

import com.mibot.shell.IMikaShell;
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
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/shell/IMikaShell;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1", f = "BuiltinShellManager.kt", i = {}, l = {412}, m = "invokeSuspend", n = {}, s = {})
final class BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMikaShell>, Object> {
    final /* synthetic */ IMikaShell $before;
    int label;
    final /* synthetic */ BuiltinShellManager.AndroidPlatform this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1(BuiltinShellManager.AndroidPlatform androidPlatform, IMikaShell iMikaShell, Continuation<? super BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1> continuation) {
        super(2, continuation);
        this.this$0 = androidPlatform;
        this.$before = iMikaShell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1(this.this$0, this.$before, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMikaShell> continuation) {
        return ((BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "s", "Lcom/mibot/shell/IMikaShell;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1$1", f = "BuiltinShellManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<IMikaShell, Continuation<? super Boolean>, Object> {
        final /* synthetic */ IMikaShell $before;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(IMikaShell iMikaShell, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$before = iMikaShell;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$before, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IMikaShell iMikaShell, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(iMikaShell, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    IMikaShell s = (IMikaShell) this.L$0;
                    return Boxing.boxBoolean((s == null || s == this.$before) ? false : true);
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
                Object objFirst = FlowKt.first(this.this$0.hub.getShell(), new AnonymousClass1(this.$before, null), this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
