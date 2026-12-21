package com.openminis.app.notification;

import com.openminis.app.data.db.MessageHeadRow;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BackgroundTaskNotifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/db/MessageHeadRow;", "offset", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.notification.BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1", f = "BackgroundTaskNotifier.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
final class BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1 extends SuspendLambda implements Function2<Integer, Continuation<? super MessageHeadRow>, Object> {
    final /* synthetic */ String $sessionId;
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ BackgroundTaskNotifier this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1(BackgroundTaskNotifier backgroundTaskNotifier, String str, Continuation<? super BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1> continuation) {
        super(2, continuation);
        this.this$0 = backgroundTaskNotifier;
        this.$sessionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1 backgroundTaskNotifier$notifyTaskCompleted$1$taskId$1 = new BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1(this.this$0, this.$sessionId, continuation);
        backgroundTaskNotifier$notifyTaskCompleted$1$taskId$1.I$0 = ((Number) obj).intValue();
        return backgroundTaskNotifier$notifyTaskCompleted$1$taskId$1;
    }

    public final Object invoke(int i, Continuation<? super MessageHeadRow> continuation) {
        return ((BackgroundTaskNotifier$notifyTaskCompleted$1$taskId$1) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super MessageHeadRow> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int offset = this.I$0;
                this.label = 1;
                Object objMessageHeadNewestFirst = this.this$0.chatRepository.getDao().messageHeadNewestFirst(this.$sessionId, offset, this);
                if (objMessageHeadNewestFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objMessageHeadNewestFirst;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
