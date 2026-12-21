package com.mibot.core.cap.web;

import com.mibot.core.cap.web.cdp.CdpSession;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/ElementProbe$Ref;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.ElementProbe$refs$2$3$1", f = "ElementProbe.kt", i = {0}, l = {178}, m = "invokeSuspend", n = {"oid"}, s = {"L$0"})
final class ElementProbe$refs$2$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ElementProbe.Ref>, Object> {
    final /* synthetic */ HashMap<Integer, String> $byIndex;
    final /* synthetic */ int $i;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ElementProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ElementProbe$refs$2$3$1(HashMap<Integer, String> map, int i, ElementProbe elementProbe, Continuation<? super ElementProbe$refs$2$3$1> continuation) {
        super(2, continuation);
        this.$byIndex = map;
        this.$i = i;
        this.this$0 = elementProbe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ElementProbe$refs$2$3$1 elementProbe$refs$2$3$1 = new ElementProbe$refs$2$3$1(this.$byIndex, this.$i, this.this$0, continuation);
        elementProbe$refs$2$3$1.L$0 = obj;
        return elementProbe$refs$2$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ElementProbe.Ref> continuation) {
        return ((ElementProbe$refs$2$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008a A[Catch: all -> 0x0093, TryCatch #1 {all -> 0x0093, blocks: (B:20:0x007e, B:22:0x008a, B:24:0x008e), top: B:44:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object $result;
        Object $result2;
        String oid;
        Object objM13175constructorimpl;
        JsonObject node;
        Integer numM8698int;
        Object obj2;
        JsonObject jsonObject;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                $result = obj;
                String oid2 = this.$byIndex.get(Boxing.boxInt(this.$i));
                if (oid2 == null) {
                    return new ElementProbe.Ref(null, null, null);
                }
                ElementProbe elementProbe = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    CdpSession cdpSession = elementProbe.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "objectId", oid2);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    long j = elementProbe.callTimeoutMs;
                    this.L$0 = oid2;
                    this.label = 1;
                    $result2 = cdpSession.send("DOM.describeNode", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : j, this);
                    if ($result2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    oid = oid2;
                    try {
                        obj2 = ((JsonObject) $result2).get((Object) "node");
                        if (obj2 instanceof JsonObject) {
                            jsonObject = (JsonObject) obj2;
                        } else {
                            jsonObject = null;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(jsonObject);
                        break;
                    } catch (Throwable th) {
                        th = th;
                        $result2 = $result;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    node = (JsonObject) objM13175constructorimpl;
                    if (node != null) {
                        numM8698int = ElementProbe.INSTANCE.m8698int(node, "backendNodeId");
                    } else {
                        numM8698int = null;
                    }
                    return new ElementProbe.Ref(oid, numM8698int, node != null ? ElementProbe.INSTANCE.str(node, "frameId") : null);
                } catch (Throwable th2) {
                    th = th2;
                    $result2 = $result;
                    oid = oid2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    node = (JsonObject) objM13175constructorimpl;
                    if (node != null) {
                        numM8698int = ElementProbe.INSTANCE.m8698int(node, "backendNodeId");
                    } else {
                        numM8698int = null;
                    }
                    return new ElementProbe.Ref(oid, numM8698int, node != null ? ElementProbe.INSTANCE.str(node, "frameId") : null);
                }
            case 1:
                $result2 = obj;
                oid = (String) this.L$0;
                try {
                    ResultKt.throwOnFailure($result2);
                    $result = $result2;
                    obj2 = ((JsonObject) $result2).get((Object) "node");
                    if (obj2 instanceof JsonObject) {
                        jsonObject = (JsonObject) obj2;
                    } else {
                        jsonObject = null;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(jsonObject);
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    node = (JsonObject) objM13175constructorimpl;
                    if (node != null) {
                        numM8698int = ElementProbe.INSTANCE.m8698int(node, "backendNodeId");
                    } else {
                        numM8698int = null;
                    }
                    return new ElementProbe.Ref(oid, numM8698int, node != null ? ElementProbe.INSTANCE.str(node, "frameId") : null);
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                node = (JsonObject) objM13175constructorimpl;
                if (node != null) {
                    numM8698int = ElementProbe.INSTANCE.m8698int(node, "backendNodeId");
                } else {
                    numM8698int = null;
                }
                return new ElementProbe.Ref(oid, numM8698int, node != null ? ElementProbe.INSTANCE.str(node, "frameId") : null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
