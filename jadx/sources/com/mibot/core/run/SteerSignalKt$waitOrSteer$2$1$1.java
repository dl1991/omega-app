package com.mibot.core.run;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SteerSignal.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.run.SteerSignalKt$waitOrSteer$2$1$1", f = "SteerSignal.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SteerSignalKt$waitOrSteer$2$1$1<T> extends SuspendLambda implements Function2<T, Continuation<? super T>, Object> {
    final /* synthetic */ Deferred<Boolean> $steer;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SteerSignalKt$waitOrSteer$2$1$1(Deferred<Boolean> deferred, Continuation<? super SteerSignalKt$waitOrSteer$2$1$1> continuation) {
        super(2, continuation);
        this.$steer = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SteerSignalKt$waitOrSteer$2$1$1 steerSignalKt$waitOrSteer$2$1$1 = new SteerSignalKt$waitOrSteer$2$1$1(this.$steer, continuation);
        steerSignalKt$waitOrSteer$2$1$1.L$0 = obj;
        return steerSignalKt$waitOrSteer$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(T t, Continuation<? super T> continuation) {
        return ((SteerSignalKt$waitOrSteer$2$1$1) create(t, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Object it = this.L$0;
                Job.DefaultImpls.cancel$default((Job) this.$steer, (CancellationException) null, 1, (Object) null);
                return it;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
