package com.openminis.app.mibot.mail;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MailScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.mail.MailScreensKt$MailLedgerScreen$2$2$1$1$1", f = "MailScreens.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
final class MailScreensKt$MailLedgerScreen$2$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $busy$delegate;
    final /* synthetic */ Context $ctx;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MailScreensKt$MailLedgerScreen$2$2$1$1$1(Context context, MutableState<String> mutableState, Continuation<? super MailScreensKt$MailLedgerScreen$2$2$1$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$busy$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MailScreensKt$MailLedgerScreen$2$2$1$1$1 mailScreensKt$MailLedgerScreen$2$2$1$1$1 = new MailScreensKt$MailLedgerScreen$2$2$1$1$1(this.$ctx, this.$busy$delegate, continuation);
        mailScreensKt$MailLedgerScreen$2$2$1$1$1.L$0 = obj;
        return mailScreensKt$MailLedgerScreen$2$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MailScreensKt$MailLedgerScreen$2$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context context = this.$ctx;
                    Result.Companion companion = Result.INSTANCE;
                    MailCore mailCore = MailCore.INSTANCE;
                    this.label = 1;
                    Object objCreate = mailCore.create(context, (16 & 2) != 0 ? null : null, (16 & 4) != 0 ? null : null, (16 & 8) != 0 ? false : false, (16 & 16) != 0 ? SetsKt.emptySet() : null, this);
                    if (objCreate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCreate;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m13175constructorimpl((Mailbox) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Context context2 = this.$ctx;
        Throwable it = Result.m13178exceptionOrNullimpl($result);
        if (it != null) {
            Toast.makeText(context2, it.getMessage(), 1).show();
        }
        MailScreensKt.MailLedgerScreen$lambda$9(this.$busy$delegate, null);
        return Unit.INSTANCE;
    }
}
