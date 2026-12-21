package com.openminis.app.ui.settings;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StorageUsageViewModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$clearLogsAndCaches$2$size$1", f = "StorageUsageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StorageUsageViewModel$clearLogsAndCaches$2$size$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    int label;
    final /* synthetic */ StorageUsageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StorageUsageViewModel$clearLogsAndCaches$2$size$1(StorageUsageViewModel storageUsageViewModel, Continuation<? super StorageUsageViewModel$clearLogsAndCaches$2$size$1> continuation) {
        super(2, continuation);
        this.this$0 = storageUsageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorageUsageViewModel$clearLogsAndCaches$2$size$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((StorageUsageViewModel$clearLogsAndCaches$2$size$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                LogsAndCachesCleaner logsAndCachesCleaner = LogsAndCachesCleaner.INSTANCE;
                Context context = this.this$0.appContext;
                Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
                logsAndCachesCleaner.clear(context);
                LogsAndCachesCleaner logsAndCachesCleaner2 = LogsAndCachesCleaner.INSTANCE;
                Context context2 = this.this$0.appContext;
                Intrinsics.checkNotNullExpressionValue(context2, "access$getAppContext$p(...)");
                return Boxing.boxLong(logsAndCachesCleaner2.size(context2));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
