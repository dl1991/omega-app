package com.openminis.app.usage;

import com.openminis.app.data.db.UsageRowRecord;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UsageReportLoader.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/usage/UsageRow;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.usage.UsageReportLoader$load$rows$2", f = "UsageReportLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UsageReportLoader$load$rows$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends UsageRow>>, Object> {
    final /* synthetic */ List<UsageRowRecord> $records;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageReportLoader$load$rows$2(List<UsageRowRecord> list, Continuation<? super UsageReportLoader$load$rows$2> continuation) {
        super(2, continuation);
        this.$records = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageReportLoader$load$rows$2(this.$records, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends UsageRow>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<UsageRow>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<UsageRow>> continuation) {
        return ((UsageReportLoader$load$rows$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Iterable $this$map$iv = this.$records;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    UsageRowRecord it = (UsageRowRecord) item$iv$iv;
                    destination$iv$iv.add(UsageReportLoader.INSTANCE.toUsageRow$app_githubDebug(it));
                }
                return (List) destination$iv$iv;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
