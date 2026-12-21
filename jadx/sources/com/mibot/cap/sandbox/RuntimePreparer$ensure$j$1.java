package com.mibot.cap.sandbox;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RuntimePreparer.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.RuntimePreparer$ensure$j$1", f = "RuntimePreparer.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
final class RuntimePreparer$ensure$j$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $app;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RuntimePreparer$ensure$j$1(Context context, Continuation<? super RuntimePreparer$ensure$j$1> continuation) {
        super(2, continuation);
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RuntimePreparer$ensure$j$1(this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RuntimePreparer$ensure$j$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    RootfsInstaller.Companion companion = RootfsInstaller.INSTANCE;
                    Context context = this.$app;
                    Intrinsics.checkNotNull(context);
                    this.label = 1;
                    if (companion.create(context).install(new Function2() { // from class: com.mibot.cap.sandbox.RuntimePreparer$ensure$j$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RuntimePreparer$ensure$j$1.invokeSuspend$lambda$0((InstallStep) obj, ((Integer) obj2).intValue());
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RuntimePreparer runtimePreparer = RuntimePreparer.INSTANCE;
            RuntimePreparer.failed = false;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            RuntimePreparer runtimePreparer2 = RuntimePreparer.INSTANCE;
            RuntimePreparer.failed = true;
            Log.w("RuntimePreparer", "runtime preparation failed", e2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(InstallStep installStep, int i) {
        return Unit.INSTANCE;
    }
}
