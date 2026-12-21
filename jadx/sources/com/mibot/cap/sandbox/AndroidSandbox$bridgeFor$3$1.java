package com.mibot.cap.sandbox;

import com.mibot.core.cap.sandbox.PhoneCommandHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "tool", "", "args"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$bridgeFor$3$1", f = "AndroidSandbox.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$bridgeFor$3$1 extends SuspendLambda implements Function3<String, JsonObject, Continuation<? super JsonObject>, Object> {
    final /* synthetic */ PhoneCommandHandler $handler;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$bridgeFor$3$1(PhoneCommandHandler phoneCommandHandler, Continuation<? super AndroidSandbox$bridgeFor$3$1> continuation) {
        super(3, continuation);
        this.$handler = phoneCommandHandler;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        AndroidSandbox$bridgeFor$3$1 androidSandbox$bridgeFor$3$1 = new AndroidSandbox$bridgeFor$3$1(this.$handler, continuation);
        androidSandbox$bridgeFor$3$1.L$0 = str;
        androidSandbox$bridgeFor$3$1.L$1 = jsonObject;
        return androidSandbox$bridgeFor$3$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String tool = (String) this.L$0;
                JsonObject args = (JsonObject) this.L$1;
                this.L$0 = null;
                this.label = 1;
                Object objCall = this.$handler.call(tool, args, this);
                return objCall == coroutine_suspended ? coroutine_suspended : objCall;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
