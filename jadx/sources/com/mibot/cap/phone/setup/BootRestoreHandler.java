package com.mibot.cap.phone.setup;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.mibot.cap.phone.PhoneServices;
import com.mibot.core.shell.RestoreOutcome;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BootRestoreHandler.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/mibot/cap/phone/setup/BootRestoreHandler;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BootRestoreHandler extends BroadcastReceiver {
    public static final int $stable = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            BroadcastReceiver.PendingResult pending = goAsync();
            PhoneServices phone = PhoneServices.INSTANCE.of(context);
            BuildersKt__Builders_commonKt.launch$default(phone.getPairing().getScope(), null, null, new AnonymousClass1(pending, phone, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BootRestoreHandler$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: BootRestoreHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BootRestoreHandler$onReceive$1", f = "BootRestoreHandler.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BroadcastReceiver.PendingResult $pending;
        final /* synthetic */ PhoneServices $phone;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BroadcastReceiver.PendingResult pendingResult, PhoneServices phoneServices, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pending = pendingResult;
            this.$phone = phoneServices;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pending, this.$phone, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            PhoneServices phoneServices = this.$phone;
                            Result.Companion companion = Result.INSTANCE;
                            BuiltinShellRecovery recovery = phoneServices.getRecovery();
                            this.label = 1;
                            Object objRestoreAfterBoot = recovery.restoreAfterBoot(this);
                            if (objRestoreAfterBoot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objRestoreAfterBoot;
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        $result = (RestoreOutcome) $result;
                        Result.m13175constructorimpl($result);
                    } catch (Throwable th) {
                        th = th;
                        $result = $result;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    this.$pending.finish();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            this.$pending.finish();
            return Unit.INSTANCE;
        }
    }
}
