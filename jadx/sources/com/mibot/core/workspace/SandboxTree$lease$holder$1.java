package com.mibot.core.workspace;

import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SandboxTree.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.workspace.SandboxTree$lease$holder$1", f = "SandboxTree.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
final class SandboxTree$lease$holder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<Boolean> $acquired;
    final /* synthetic */ SandboxTree.Lease $lease;
    int label;
    final /* synthetic */ SandboxTree this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTree$lease$holder$1(SandboxTree sandboxTree, CompletableDeferred<Boolean> completableDeferred, SandboxTree.Lease lease, Continuation<? super SandboxTree$lease$holder$1> continuation) {
        super(2, continuation);
        this.this$0 = sandboxTree;
        this.$acquired = completableDeferred;
        this.$lease = lease;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SandboxTree$lease$holder$1(this.this$0, this.$acquired, this.$lease, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SandboxTree$lease$holder$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (this.this$0.shared(new AnonymousClass1(this.$acquired, this.$lease, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LinkedHashSet linkedHashSet = this.this$0.leases;
            SandboxTree sandboxTree = this.this$0;
            SandboxTree.Lease lease = this.$lease;
            synchronized (linkedHashSet) {
                sandboxTree.leases.remove(lease);
                Unit unit = Unit.INSTANCE;
            }
            this.$acquired.complete(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            LinkedHashSet linkedHashSet2 = this.this$0.leases;
            SandboxTree sandboxTree2 = this.this$0;
            SandboxTree.Lease lease2 = this.$lease;
            synchronized (linkedHashSet2) {
                sandboxTree2.leases.remove(lease2);
                Unit unit2 = Unit.INSTANCE;
                this.$acquired.complete(Boxing.boxBoolean(false));
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$lease$holder$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree$lease$holder$1$1", f = "SandboxTree.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<Boolean> $acquired;
        final /* synthetic */ SandboxTree.Lease $lease;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CompletableDeferred<Boolean> completableDeferred, SandboxTree.Lease lease, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$acquired = completableDeferred;
            this.$lease = lease;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$acquired, this.$lease, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.$acquired.complete(Boxing.boxBoolean(this.$lease.markHeld$core()));
                    this.label = 1;
                    if (this.$lease.getReleased$core().await(this) == coroutine_suspended) {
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
}
