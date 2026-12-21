package com.mibot.cap.phone.setup;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$userUnlocked$2$1", f = "BuiltinShellRecovery.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
final class BuiltinShellRecovery$userUnlocked$2$1 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BuiltinShellRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellRecovery$userUnlocked$2$1(BuiltinShellRecovery builtinShellRecovery, Continuation<? super BuiltinShellRecovery$userUnlocked$2$1> continuation) {
        super(2, continuation);
        this.this$0 = builtinShellRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BuiltinShellRecovery$userUnlocked$2$1 builtinShellRecovery$userUnlocked$2$1 = new BuiltinShellRecovery$userUnlocked$2$1(this.this$0, continuation);
        builtinShellRecovery$userUnlocked$2$1.L$0 = obj;
        return builtinShellRecovery$userUnlocked$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
        return ((BuiltinShellRecovery$userUnlocked$2$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.mibot.cap.phone.setup.BuiltinShellRecovery$userUnlocked$2$1$receiver$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final ProducerScope $this$callbackFlow = (ProducerScope) this.L$0;
                final BuiltinShellRecovery builtinShellRecovery = this.this$0;
                final ?? r2 = new BroadcastReceiver() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$userUnlocked$2$1$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        $this$callbackFlow.mo14678trySendJP2dKIU(Boolean.valueOf(BuiltinShellRecovery.userUnlocked_delegate$lambda$7$read(builtinShellRecovery)));
                    }
                };
                IntentFilter filter = new IntentFilter("android.intent.action.USER_UNLOCKED");
                if (Build.VERSION.SDK_INT >= 33) {
                    this.this$0.app.registerReceiver((BroadcastReceiver) r2, filter, 4);
                } else {
                    this.this$0.app.registerReceiver((BroadcastReceiver) r2, filter);
                }
                $this$callbackFlow.mo14678trySendJP2dKIU(Boxing.boxBoolean(BuiltinShellRecovery.userUnlocked_delegate$lambda$7$read(this.this$0)));
                final BuiltinShellRecovery builtinShellRecovery2 = this.this$0;
                this.label = 1;
                if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$userUnlocked$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BuiltinShellRecovery$userUnlocked$2$1.invokeSuspend$lambda$1($this$callbackFlow, builtinShellRecovery2, r2);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ProducerScope $$this$callbackFlow, BuiltinShellRecovery this$0, BuiltinShellRecovery$userUnlocked$2$1$receiver$1 $receiver) {
        try {
            Result.Companion companion = Result.INSTANCE;
            this$0.app.unregisterReceiver($receiver);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
