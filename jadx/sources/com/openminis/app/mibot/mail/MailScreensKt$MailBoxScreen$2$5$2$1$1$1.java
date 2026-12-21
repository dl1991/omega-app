package com.openminis.app.mibot.mail;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MailScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$2$5$2$1$1$1", f = "MailScreens.kt", i = {}, l = {362}, m = "invokeSuspend", n = {}, s = {})
final class MailScreensKt$MailBoxScreen$2$5$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Mailbox $b;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MailMessage $m;
    final /* synthetic */ MutableState<Pair<MailMessage, String>> $opened$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MailScreensKt$MailBoxScreen$2$5$2$1$1$1(MailMessage mailMessage, Context context, Mailbox mailbox, MutableState<Pair<MailMessage, String>> mutableState, Continuation<? super MailScreensKt$MailBoxScreen$2$5$2$1$1$1> continuation) {
        super(2, continuation);
        this.$m = mailMessage;
        this.$ctx = context;
        this.$b = mailbox;
        this.$opened$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MailScreensKt$MailBoxScreen$2$5$2$1$1$1(this.$m, this.$ctx, this.$b, this.$opened$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MailScreensKt$MailBoxScreen$2$5$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableState<Pair<MailMessage, String>> mutableState;
        MailMessage mailMessage;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$opened$delegate;
                mailMessage = this.$m;
                this.L$0 = mutableState;
                this.L$1 = mailMessage;
                this.label = 1;
                Object obj = MailCore.INSTANCE.read(this.$ctx, this.$b, this.$m, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = obj;
                break;
            case 1:
                MailMessage mailMessage2 = (MailMessage) this.L$1;
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mailMessage = mailMessage2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState.setValue(TuplesKt.to(mailMessage, $result));
        return Unit.INSTANCE;
    }
}
