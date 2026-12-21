package com.openminis.app.ui.chat.share;

import com.mibot.core.mcp.McpRpc;
import com.openminis.app.debug.RPCException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatShareDebug.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareDebugRpc;", "", "<init>", "()V", "sessionOnScreen", "", "params", "Lorg/json/JSONObject;", "openPicker", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "render", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareDebugRpc {
    public static final int $stable = 0;
    public static final ChatShareDebugRpc INSTANCE = new ChatShareDebugRpc();

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareDebugRpc$openPicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareDebugRpc", f = "ChatShareDebug.kt", i = {0}, l = {TarConstants.LF_OFFSET, 159}, m = "openPicker", n = {"reply"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatShareDebugRpc.this.openPicker(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareDebugRpc$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareDebugRpc", f = "ChatShareDebug.kt", i = {0}, l = {167, 169}, m = "render", n = {"reply"}, s = {"L$0"})
    static final class C18741 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18741(Continuation<? super C18741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatShareDebugRpc.this.render(null, this);
        }
    }

    private ChatShareDebugRpc() {
    }

    private final String sessionOnScreen(JSONObject params) throws RPCException {
        String sid = params.optString("sessionId");
        Intrinsics.checkNotNull(sid);
        if (sid.length() == 0) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Missing required param: sessionId");
        }
        if (!ChatShareDebugBridge.INSTANCE.getOnScreen().contains(sid)) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "session " + sid + " is not on screen - open it in the app first");
        }
        return sid;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openPicker(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        AnonymousClass1 anonymousClass1;
        CompletableDeferred reply;
        Object objWithTimeout;
        Object obj;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strSessionOnScreen = sessionOnScreen(params);
                CompletableDeferred reply2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                MutableSharedFlow<ChatShareDebugBridge.Event> events = ChatShareDebugBridge.INSTANCE.getEvents();
                String strOptString = params.optString("messageId");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                ChatShareDebugBridge.OpenPicker openPicker = new ChatShareDebugBridge.OpenPicker(strSessionOnScreen, strOptString, reply2);
                anonymousClass1.L$0 = reply2;
                anonymousClass1.label = 1;
                if (events.emit(openPicker, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                reply = reply2;
                ChatShareDebugRpc$openPicker$target$1 chatShareDebugRpc$openPicker$target$1 = new ChatShareDebugRpc$openPicker$target$1(reply, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                objWithTimeout = TimeoutKt.withTimeout(10000L, chatShareDebugRpc$openPicker$target$1, anonymousClass1);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = (String) objWithTimeout;
                JSONObject jSONObjectPut = new JSONObject().put("ok", true);
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("messageId", obj);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                return jSONObjectPut2;
            case 1:
                reply = (CompletableDeferred) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ChatShareDebugRpc$openPicker$target$1 chatShareDebugRpc$openPicker$target$2 = new ChatShareDebugRpc$openPicker$target$1(reply, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                objWithTimeout = TimeoutKt.withTimeout(10000L, chatShareDebugRpc$openPicker$target$2, anonymousClass1);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = (String) objWithTimeout;
                JSONObject jSONObjectPut3 = new JSONObject().put("ok", true);
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("messageId", obj);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                return jSONObjectPut4;
            case 2:
                ResultKt.throwOnFailure($result);
                objWithTimeout = $result;
                obj = (String) objWithTimeout;
                JSONObject jSONObjectPut5 = new JSONObject().put("ok", true);
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                JSONObject jSONObjectPut6 = jSONObjectPut5.put("messageId", obj);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
                return jSONObjectPut6;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object render(JSONObject params, Continuation<? super JSONObject> continuation) throws RPCException {
        C18741 c18741;
        CompletableDeferred reply;
        Object objWithTimeout;
        if (continuation instanceof C18741) {
            c18741 = (C18741) continuation;
            if ((c18741.label & Integer.MIN_VALUE) != 0) {
                c18741.label -= Integer.MIN_VALUE;
            } else {
                c18741 = new C18741(continuation);
            }
        } else {
            c18741 = new C18741(continuation);
        }
        Object $result = c18741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c18741.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String sid = sessionOnScreen(params);
                    CompletableDeferred reply2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    MutableSharedFlow<ChatShareDebugBridge.Event> events = ChatShareDebugBridge.INSTANCE.getEvents();
                    ChatShareDebugBridge.Render render = new ChatShareDebugBridge.Render(sid, params, reply2);
                    c18741.L$0 = reply2;
                    c18741.label = 1;
                    if (events.emit(render, c18741) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    reply = reply2;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(reply, null);
                    c18741.L$0 = null;
                    c18741.label = 2;
                    objWithTimeout = TimeoutKt.withTimeout(180000L, anonymousClass2, c18741);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (JSONObject) objWithTimeout;
                case 1:
                    reply = (CompletableDeferred) c18741.L$0;
                    ResultKt.throwOnFailure($result);
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(reply, null);
                    c18741.L$0 = null;
                    c18741.label = 2;
                    objWithTimeout = TimeoutKt.withTimeout(180000L, anonymousClass3, c18741);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (JSONObject) objWithTimeout;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objWithTimeout = $result;
                    return (JSONObject) objWithTimeout;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (ChatExportError e) {
            throw new RPCException(-32000, "export failed: " + Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName());
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatShareDebugRpc$render$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatShareDebug.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatShareDebugRpc$render$2", f = "ChatShareDebug.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ CompletableDeferred<JSONObject> $reply;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CompletableDeferred<JSONObject> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$reply = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$reply, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$reply.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
