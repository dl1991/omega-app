package com.openminis.app.mibot.vault;

import android.content.Context;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.ShellExecutor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VaultOffloadHandler.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/ShellExecutor$ShellResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultOffloadHandler$use$result$1", f = "VaultOffloadHandler.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
final class VaultOffloadHandler$use$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShellExecutor.ShellResult>, Object> {
    final /* synthetic */ String $command;
    final /* synthetic */ Map<String, String> $env;
    final /* synthetic */ NativeOffloadRequest $request;
    int label;
    final /* synthetic */ VaultOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultOffloadHandler$use$result$1(VaultOffloadHandler vaultOffloadHandler, NativeOffloadRequest nativeOffloadRequest, String str, Map<String, String> map, Continuation<? super VaultOffloadHandler$use$result$1> continuation) {
        super(2, continuation);
        this.this$0 = vaultOffloadHandler;
        this.$request = nativeOffloadRequest;
        this.$command = str;
        this.$env = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultOffloadHandler$use$result$1(this.this$0, this.$request, this.$command, this.$env, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShellExecutor.ShellResult> continuation) {
        return ((VaultOffloadHandler$use$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ShellExecutor shellExecutor = ShellExecutor.INSTANCE;
                Context context = this.this$0.context;
                String str = "cd " + this.this$0.shellQuote(this.$request.getCwd()) + " 2>/dev/null; " + this.$command;
                Map<String, String> map = this.$env;
                this.label = 1;
                Object objExecute = shellExecutor.execute(context, str, (16 & 4) != 0 ? 600000L : 600000L, (16 & 8) != 0 ? MapsKt.emptyMap() : map, (16 & 16) != 0 ? null : null, this);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objExecute;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
