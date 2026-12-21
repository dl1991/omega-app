package com.mibot.core.adb;

import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/adb/AdbEndpoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.adb.AdbConnectPort$connect$sources$4", f = "AdbConnectPort.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
final class AdbConnectPort$connect$sources$4 extends SuspendLambda implements Function1<Continuation<? super List<? extends AdbEndpoint>>, Object> {
    final /* synthetic */ Integer $manualPort;
    final /* synthetic */ Ref.ObjectRef<AdbConnectionException> $rejected;
    final /* synthetic */ Ref.ObjectRef<ScanResult> $scanResult;
    final /* synthetic */ HashSet<Integer> $triedPorts;
    int label;
    final /* synthetic */ AdbConnectPort this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdbConnectPort$connect$sources$4(AdbConnectPort adbConnectPort, Integer num, Ref.ObjectRef<AdbConnectionException> objectRef, HashSet<Integer> hashSet, Ref.ObjectRef<ScanResult> objectRef2, Continuation<? super AdbConnectPort$connect$sources$4> continuation) {
        super(1, continuation);
        this.this$0 = adbConnectPort;
        this.$manualPort = num;
        this.$rejected = objectRef;
        this.$triedPorts = hashSet;
        this.$scanResult = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AdbConnectPort$connect$sources$4(this.this$0, this.$manualPort, this.$rejected, this.$triedPorts, this.$scanResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AdbEndpoint>> continuation) {
        return invoke2((Continuation<? super List<AdbEndpoint>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<AdbEndpoint>> continuation) {
        return ((AdbConnectPort$connect$sources$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.mibot.core.adb.ScanResult] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.this$0.scan == null || this.$manualPort != null || this.$rejected.element != null) {
                        return CollectionsKt.emptyList();
                    }
                    this.this$0.scanning.invoke(Boxing.boxBoolean(true));
                    this.label = 1;
                    Object objScan = this.this$0.scan.scan(this.$triedPorts, this);
                    if (objScan == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objScan;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                this.$scanResult.element = (ScanResult) $result;
                List<AdbEndpoint> endpoints = ((ScanResult) $result).getEndpoints();
                this.this$0.scanning.invoke(Boxing.boxBoolean(false));
                return endpoints;
            } catch (Throwable th) {
                th = th;
                this.this$0.scanning.invoke(Boxing.boxBoolean(false));
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
