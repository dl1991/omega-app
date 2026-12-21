package com.openminis.app.mibot.mail;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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
@DebugMetadata(c = "com.openminis.app.mibot.mail.MailScreensKt$MailBoxScreen$1$1", f = "MailScreens.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
final class MailScreensKt$MailBoxScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<String> $err$delegate;
    final /* synthetic */ String $id;
    final /* synthetic */ MutableState<List<MailMessage>> $msgs$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MailScreensKt$MailBoxScreen$1$1(Context context, String str, MutableState<List<MailMessage>> mutableState, MutableState<String> mutableState2, Continuation<? super MailScreensKt$MailBoxScreen$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$id = str;
        this.$msgs$delegate = mutableState;
        this.$err$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MailScreensKt$MailBoxScreen$1$1 mailScreensKt$MailBoxScreen$1$1 = new MailScreensKt$MailBoxScreen$1$1(this.$ctx, this.$id, this.$msgs$delegate, this.$err$delegate, continuation);
        mailScreensKt$MailBoxScreen$1$1.L$0 = obj;
        return mailScreensKt$MailBoxScreen$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MailScreensKt$MailBoxScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mailbox m = MailCore.INSTANCE.get(this.$ctx, this.$id);
                    if (m == null) {
                        return Unit.INSTANCE;
                    }
                    Context context = this.$ctx;
                    Result.Companion companion = Result.INSTANCE;
                    MailCore mailCore = MailCore.INSTANCE;
                    this.label = 1;
                    Object objInbox$default = MailCore.inbox$default(mailCore, context, m, false, this, 4, null);
                    if (objInbox$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInbox$default;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m13175constructorimpl((List) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        MutableState<List<MailMessage>> mutableState = this.$msgs$delegate;
        MutableState<String> mutableState2 = this.$err$delegate;
        if (Result.m13182isSuccessimpl($result)) {
            mutableState.setValue((List) $result);
            mutableState2.setValue(null);
        }
        MutableState<String> mutableState3 = this.$err$delegate;
        Throwable it = Result.m13178exceptionOrNullimpl($result);
        if (it != null) {
            mutableState3.setValue(it.getMessage());
        }
        return Unit.INSTANCE;
    }
}
