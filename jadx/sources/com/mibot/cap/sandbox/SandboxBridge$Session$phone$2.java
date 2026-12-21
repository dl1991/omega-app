package com.mibot.cap.sandbox;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxBridge.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.SandboxBridge$Session$phone$2", f = "SandboxBridge.kt", i = {0, 1}, l = {151, 118}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
final class SandboxBridge$Session$phone$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ Function3<String, JsonObject, Continuation<? super JsonObject>, Object> $handler;
    final /* synthetic */ String $tool;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SandboxBridge.Session this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SandboxBridge$Session$phone$2(SandboxBridge.Session session, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, String str, JsonObject jsonObject, Continuation<? super SandboxBridge$Session$phone$2> continuation) {
        super(2, continuation);
        this.this$0 = session;
        this.$handler = function3;
        this.$tool = str;
        this.$args = jsonObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SandboxBridge$Session$phone$2(this.this$0, this.$handler, this.$tool, this.$args, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
        return ((SandboxBridge$Session$phone$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Function3<String, JsonObject, Continuation<? super JsonObject>, Object> function3;
        String str;
        JsonObject jsonObject;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Mutex $this$withLock_u24default$iv3;
        Throwable th;
        Object objInvoke;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object owner$iv2 = null;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex $this$withLock_u24default$iv4 = this.this$0.phoneLock;
                function3 = this.$handler;
                str = this.$tool;
                jsonObject = this.$args;
                owner$iv = null;
                this.L$0 = $this$withLock_u24default$iv4;
                this.L$1 = function3;
                this.L$2 = str;
                this.L$3 = jsonObject;
                this.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                $this$withLock_u24default$iv2 = null;
                try {
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 2;
                    objInvoke = function3.invoke(str, jsonObject, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInvoke;
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    try {
                        Object $result2 = (JsonObject) $result;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        return $result2;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    th = th3;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                $this$withLock_u24default$iv2 = null;
                jsonObject = (JsonObject) this.L$3;
                str = (String) this.L$2;
                function3 = (Function3) this.L$1;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = $this$withLock_u24default$iv;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                objInvoke = function3.invoke(str, jsonObject, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objInvoke;
                owner$iv2 = owner$iv;
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                Object $result3 = (JsonObject) $result;
                $this$withLock_u24default$iv3.unlock(owner$iv2);
                return $result3;
            case 2:
                $this$withLock_u24default$iv3 = (Mutex) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv2 = null;
                    Object $result4 = (JsonObject) $result;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    return $result4;
                } catch (Throwable th4) {
                    th = th4;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
