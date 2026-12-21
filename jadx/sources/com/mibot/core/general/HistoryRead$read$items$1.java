package com.mibot.core.general;

import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunRecords;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: HistoryRead.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/record/RunEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.general.HistoryRead$read$items$1", f = "HistoryRead.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
final class HistoryRead$read$items$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends RunEvent>>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ RunRecords $records;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HistoryRead$read$items$1(RunRecords runRecords, String str, Continuation<? super HistoryRead$read$items$1> continuation) {
        super(1, continuation);
        this.$records = runRecords;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HistoryRead$read$items$1(this.$records, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<? extends RunEvent>> continuation) {
        return ((HistoryRead$read$items$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objEvents = this.$records.events(this.$id, this);
                return objEvents == coroutine_suspended ? coroutine_suspended : objEvents;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
