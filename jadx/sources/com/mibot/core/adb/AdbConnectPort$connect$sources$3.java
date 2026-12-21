package com.mibot.core.adb;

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
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/adb/AdbEndpoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.adb.AdbConnectPort$connect$sources$3", f = "AdbConnectPort.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
final class AdbConnectPort$connect$sources$3 extends SuspendLambda implements Function1<Continuation<? super List<? extends AdbEndpoint>>, Object> {
    int label;
    final /* synthetic */ AdbConnectPort this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdbConnectPort$connect$sources$3(AdbConnectPort adbConnectPort, Continuation<? super AdbConnectPort$connect$sources$3> continuation) {
        super(1, continuation);
        this.this$0 = adbConnectPort;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AdbConnectPort$connect$sources$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AdbEndpoint>> continuation) {
        return invoke2((Continuation<? super List<AdbEndpoint>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<AdbEndpoint>> continuation) {
        return ((AdbConnectPort$connect$sources$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objFindPorts = this.this$0.finder.findPorts(AdbServiceTypes.CONNECT, this.this$0.mdnsTimeoutMs, this);
                if (objFindPorts == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objFindPorts;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable $this$map$iv = (Iterable) $result;
        AdbConnectPort adbConnectPort = this.this$0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            int it = ((Number) item$iv$iv).intValue();
            destination$iv$iv.add(new AdbEndpoint(adbConnectPort.localHost, it));
        }
        return (List) destination$iv$iv;
    }
}
