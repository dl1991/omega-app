package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.sandbox.HandlerStub;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpHandshake.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001at\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\fH\u0080@¢\u0006\u0002\u0010\u000e\u001ap\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u00112(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00110\u0017H\u0082@¢\u0006\u0002\u0010\u0018\u001ah\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u00112(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00110\u0017H\u0082@¢\u0006\u0002\u0010\u001a\"\u000e\u0010\u001b\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"mcpHandshake", "Lcom/mibot/core/cap/mcp/McpHandshakeInfo;", "requestedProtocol", "", "clientName", "clientVersion", "request", "Lkotlin/Function3;", "Lkotlinx/serialization/json/JsonObject;", "Lkotlin/coroutines/Continuation;", "", "notify", "Lkotlin/Function2;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mcPages", "", ExifInterface.GPS_DIRECTION_TRUE, "method", "key", "maxPages", "", "parse", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "optionalPages", "(Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_PAGES", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpHandshakeKt {
    private static final int MAX_PAGES = 20;

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpHandshakeKt$mcPages$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpHandshake.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpHandshakeKt", f = "McpHandshake.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {HandlerStub.EXIT_UNAVAILABLE}, m = "mcPages", n = {"request", "method", "key", "parse", "out", "cursor", "maxPages", "pages"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpHandshakeKt.mcPages(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpHandshakeKt$mcpHandshake$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpHandshake.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpHandshakeKt", f = "McpHandshake.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {32, 44, MotionEventCompat.AXIS_GENERIC_15, 49, 52}, m = "mcpHandshake", n = {"requestedProtocol", "request", "notify", "request", "init", "negotiated", "serverName", "instructions", "request", "init", "negotiated", "serverName", "instructions", "request", "negotiated", "serverName", "instructions", "tools", "caps", "negotiated", "serverName", "instructions", "tools", "resources"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C11561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C11561(Continuation<? super C11561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpHandshakeKt.mcpHandshake(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpHandshakeKt$optionalPages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpHandshake.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpHandshakeKt", f = "McpHandshake.kt", i = {}, l = {86}, m = "optionalPages", n = {}, s = {})
    static final class C11571<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11571(Continuation<? super C11571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpHandshakeKt.optionalPages(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0109  */
    /* JADX WARN: Code duplicated, block: B:24:0x010c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0122  */
    /* JADX WARN: Code duplicated, block: B:33:0x0125  */
    /* JADX WARN: Code duplicated, block: B:35:0x0128  */
    /* JADX WARN: Code duplicated, block: B:36:0x0131  */
    /* JADX WARN: Code duplicated, block: B:39:0x0136  */
    /* JADX WARN: Code duplicated, block: B:40:0x0139  */
    /* JADX WARN: Code duplicated, block: B:42:0x013c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0141  */
    /* JADX WARN: Code duplicated, block: B:46:0x014c  */
    /* JADX WARN: Code duplicated, block: B:47:0x014f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0152  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0193 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0194  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x020c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0211  */
    public static final Object mcpHandshake(String str, final String clientName, final String clientVersion, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super McpHandshakeInfo> continuation) {
        C11561 c11561;
        String requestedProtocol;
        Object objInvoke;
        Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function4;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function5;
        JsonObject init;
        Object obj;
        JsonPrimitive jsonPrimitive;
        String negotiated;
        Object obj2;
        JsonObject serverInfo;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive2;
        String serverName;
        Object obj3;
        JsonPrimitive jsonPrimitive3;
        String instructions;
        JsonObject init2;
        String serverName2;
        String negotiated2;
        String instructions2;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function6;
        String contentOrNull;
        Object objMcPages;
        String instructions3;
        String negotiated3;
        JsonObject init3;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function7;
        List tools;
        Object obj4;
        JsonObject jsonObject;
        JsonObject caps;
        JsonElement jsonElement2;
        List resources;
        String serverName3;
        Object objOptionalPages;
        JsonElement jsonElement3;
        List prompts;
        Object objOptionalPages2;
        if (continuation instanceof C11561) {
            c11561 = (C11561) continuation;
            if ((c11561.label & Integer.MIN_VALUE) != 0) {
                c11561.label -= Integer.MIN_VALUE;
            } else {
                c11561 = new C11561(continuation);
            }
        } else {
            c11561 = new C11561(continuation);
        }
        Object $result = c11561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11561.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                requestedProtocol = str;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "protocolVersion", requestedProtocol);
                JsonElementBuildersKt.putJsonObject(builder$iv, "capabilities", new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return McpHandshakeKt.mcpHandshake$lambda$2$lambda$0((JsonObjectBuilder) obj5);
                    }
                });
                JsonElementBuildersKt.putJsonObject(builder$iv, "clientInfo", new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return McpHandshakeKt.mcpHandshake$lambda$2$lambda$1(clientName, clientVersion, (JsonObjectBuilder) obj5);
                    }
                });
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                c11561.L$0 = requestedProtocol;
                c11561.L$1 = function3;
                c11561.L$2 = function2;
                c11561.label = 1;
                objInvoke = function3.invoke("initialize", jsonObjectBuild, c11561);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function4 = function2;
                function5 = function3;
                init = (JsonObject) objInvoke;
                obj = init.get((Object) "protocolVersion");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                    requestedProtocol = contentOrNull;
                }
                negotiated = requestedProtocol;
                obj2 = init.get((Object) "serverInfo");
                if (obj2 instanceof JsonObject) {
                    serverInfo = (JsonObject) obj2;
                } else {
                    serverInfo = null;
                }
                if (serverInfo != null) {
                    jsonElement = (JsonElement) serverInfo.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    serverName = JsonElementKt.getContentOrNull(jsonPrimitive2);
                } else {
                    serverName = null;
                }
                obj3 = init.get((Object) "instructions");
                if (obj3 instanceof JsonPrimitive) {
                    jsonPrimitive3 = (JsonPrimitive) obj3;
                } else {
                    jsonPrimitive3 = null;
                }
                if (jsonPrimitive3 != null) {
                    instructions = JsonElementKt.getContentOrNull(jsonPrimitive3);
                } else {
                    instructions = null;
                }
                c11561.L$0 = function5;
                c11561.L$1 = init;
                c11561.L$2 = negotiated;
                c11561.L$3 = serverName;
                c11561.L$4 = instructions;
                c11561.label = 2;
                if (function4.invoke("notifications/initialized", c11561) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                init2 = init;
                serverName2 = serverName;
                negotiated2 = negotiated;
                instructions2 = instructions;
                function6 = function5;
                Function1 function1 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return McpHandshakeKt.mcpHandshake$lambda$3((JsonObject) obj5);
                    }
                };
                c11561.L$0 = function6;
                c11561.L$1 = init2;
                c11561.L$2 = negotiated2;
                c11561.L$3 = serverName2;
                c11561.L$4 = instructions2;
                c11561.label = 3;
                objMcPages = mcPages(function6, "tools/list", "tools", 20, function1, c11561);
                if (objMcPages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instructions3 = instructions2;
                negotiated3 = negotiated2;
                init3 = init2;
                function7 = function6;
                tools = (List) objMcPages;
                obj4 = init3.get((Object) "capabilities");
                if (obj4 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj4;
                } else {
                    jsonObject = null;
                }
                caps = jsonObject;
                if (caps != null) {
                    jsonElement2 = (JsonElement) caps.get((Object) "resources");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonObject) {
                    Function1 function8 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = function7;
                    c11561.L$1 = negotiated3;
                    c11561.L$2 = serverName2;
                    c11561.L$3 = instructions3;
                    c11561.L$4 = tools;
                    c11561.L$5 = caps;
                    c11561.label = 4;
                    objOptionalPages = optionalPages(function7, "resources/list", "resources", function8, c11561);
                    if (objOptionalPages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    serverName3 = serverName2;
                    resources = (List) objOptionalPages;
                } else {
                    resources = CollectionsKt.emptyList();
                    serverName3 = serverName2;
                }
                if (caps != null) {
                    jsonElement3 = (JsonElement) caps.get((Object) "prompts");
                } else {
                    jsonElement3 = null;
                }
                if (jsonElement3 instanceof JsonObject) {
                    Function1 function9 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = negotiated3;
                    c11561.L$1 = serverName3;
                    c11561.L$2 = instructions3;
                    c11561.L$3 = tools;
                    c11561.L$4 = resources;
                    c11561.L$5 = null;
                    c11561.label = 5;
                    objOptionalPages2 = optionalPages(function7, "prompts/list", "prompts", function9, c11561);
                    if (objOptionalPages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prompts = (List) objOptionalPages2;
                } else {
                    prompts = CollectionsKt.emptyList();
                }
                return new McpHandshakeInfo(negotiated3, serverName3, instructions3, tools, resources, prompts);
            case 1:
                function4 = (Function2) c11561.L$2;
                Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function10 = (Function3) c11561.L$1;
                requestedProtocol = (String) c11561.L$0;
                ResultKt.throwOnFailure($result);
                function5 = function10;
                objInvoke = $result;
                init = (JsonObject) objInvoke;
                obj = init.get((Object) "protocolVersion");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    requestedProtocol = contentOrNull;
                }
                negotiated = requestedProtocol;
                obj2 = init.get((Object) "serverInfo");
                if (obj2 instanceof JsonObject) {
                    serverInfo = (JsonObject) obj2;
                } else {
                    serverInfo = null;
                }
                if (serverInfo != null) {
                    jsonElement = (JsonElement) serverInfo.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                } else {
                    jsonElement = null;
                }
                if (jsonElement instanceof JsonPrimitive) {
                    jsonPrimitive2 = (JsonPrimitive) jsonElement;
                } else {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    serverName = JsonElementKt.getContentOrNull(jsonPrimitive2);
                } else {
                    serverName = null;
                }
                obj3 = init.get((Object) "instructions");
                if (obj3 instanceof JsonPrimitive) {
                    jsonPrimitive3 = (JsonPrimitive) obj3;
                } else {
                    jsonPrimitive3 = null;
                }
                if (jsonPrimitive3 != null) {
                    instructions = JsonElementKt.getContentOrNull(jsonPrimitive3);
                } else {
                    instructions = null;
                }
                c11561.L$0 = function5;
                c11561.L$1 = init;
                c11561.L$2 = negotiated;
                c11561.L$3 = serverName;
                c11561.L$4 = instructions;
                c11561.label = 2;
                if (function4.invoke("notifications/initialized", c11561) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                init2 = init;
                serverName2 = serverName;
                negotiated2 = negotiated;
                instructions2 = instructions;
                function6 = function5;
                Function1 function11 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return McpHandshakeKt.mcpHandshake$lambda$3((JsonObject) obj5);
                    }
                };
                c11561.L$0 = function6;
                c11561.L$1 = init2;
                c11561.L$2 = negotiated2;
                c11561.L$3 = serverName2;
                c11561.L$4 = instructions2;
                c11561.label = 3;
                objMcPages = mcPages(function6, "tools/list", "tools", 20, function11, c11561);
                if (objMcPages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instructions3 = instructions2;
                negotiated3 = negotiated2;
                init3 = init2;
                function7 = function6;
                tools = (List) objMcPages;
                obj4 = init3.get((Object) "capabilities");
                if (obj4 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj4;
                } else {
                    jsonObject = null;
                }
                caps = jsonObject;
                if (caps != null) {
                    jsonElement2 = (JsonElement) caps.get((Object) "resources");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonObject) {
                    Function1 function12 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = function7;
                    c11561.L$1 = negotiated3;
                    c11561.L$2 = serverName2;
                    c11561.L$3 = instructions3;
                    c11561.L$4 = tools;
                    c11561.L$5 = caps;
                    c11561.label = 4;
                    objOptionalPages = optionalPages(function7, "resources/list", "resources", function12, c11561);
                    if (objOptionalPages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    serverName3 = serverName2;
                    resources = (List) objOptionalPages;
                } else {
                    resources = CollectionsKt.emptyList();
                    serverName3 = serverName2;
                }
                if (caps != null) {
                    jsonElement3 = (JsonElement) caps.get((Object) "prompts");
                } else {
                    jsonElement3 = null;
                }
                if (jsonElement3 instanceof JsonObject) {
                    Function1 function13 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = negotiated3;
                    c11561.L$1 = serverName3;
                    c11561.L$2 = instructions3;
                    c11561.L$3 = tools;
                    c11561.L$4 = resources;
                    c11561.L$5 = null;
                    c11561.label = 5;
                    objOptionalPages2 = optionalPages(function7, "prompts/list", "prompts", function13, c11561);
                    if (objOptionalPages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prompts = (List) objOptionalPages2;
                } else {
                    prompts = CollectionsKt.emptyList();
                }
                return new McpHandshakeInfo(negotiated3, serverName3, instructions3, tools, resources, prompts);
            case 2:
                String instructions4 = (String) c11561.L$4;
                String serverName4 = (String) c11561.L$3;
                String negotiated4 = (String) c11561.L$2;
                JsonObject init4 = (JsonObject) c11561.L$1;
                Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function14 = (Function3) c11561.L$0;
                ResultKt.throwOnFailure($result);
                instructions2 = instructions4;
                serverName2 = serverName4;
                negotiated2 = negotiated4;
                init2 = init4;
                function6 = function14;
                Function1 function15 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return McpHandshakeKt.mcpHandshake$lambda$3((JsonObject) obj5);
                    }
                };
                c11561.L$0 = function6;
                c11561.L$1 = init2;
                c11561.L$2 = negotiated2;
                c11561.L$3 = serverName2;
                c11561.L$4 = instructions2;
                c11561.label = 3;
                objMcPages = mcPages(function6, "tools/list", "tools", 20, function15, c11561);
                if (objMcPages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instructions3 = instructions2;
                negotiated3 = negotiated2;
                init3 = init2;
                function7 = function6;
                tools = (List) objMcPages;
                obj4 = init3.get((Object) "capabilities");
                if (obj4 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj4;
                } else {
                    jsonObject = null;
                }
                caps = jsonObject;
                if (caps != null) {
                    jsonElement2 = (JsonElement) caps.get((Object) "resources");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonObject) {
                    Function1 function16 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = function7;
                    c11561.L$1 = negotiated3;
                    c11561.L$2 = serverName2;
                    c11561.L$3 = instructions3;
                    c11561.L$4 = tools;
                    c11561.L$5 = caps;
                    c11561.label = 4;
                    objOptionalPages = optionalPages(function7, "resources/list", "resources", function16, c11561);
                    if (objOptionalPages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    serverName3 = serverName2;
                    resources = (List) objOptionalPages;
                } else {
                    resources = CollectionsKt.emptyList();
                    serverName3 = serverName2;
                }
                if (caps != null) {
                    jsonElement3 = (JsonElement) caps.get((Object) "prompts");
                } else {
                    jsonElement3 = null;
                }
                if (jsonElement3 instanceof JsonObject) {
                    Function1 function17 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = negotiated3;
                    c11561.L$1 = serverName3;
                    c11561.L$2 = instructions3;
                    c11561.L$3 = tools;
                    c11561.L$4 = resources;
                    c11561.L$5 = null;
                    c11561.label = 5;
                    objOptionalPages2 = optionalPages(function7, "prompts/list", "prompts", function17, c11561);
                    if (objOptionalPages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prompts = (List) objOptionalPages2;
                } else {
                    prompts = CollectionsKt.emptyList();
                }
                return new McpHandshakeInfo(negotiated3, serverName3, instructions3, tools, resources, prompts);
            case 3:
                String instructions5 = (String) c11561.L$4;
                String serverName5 = (String) c11561.L$3;
                String negotiated5 = (String) c11561.L$2;
                init3 = (JsonObject) c11561.L$1;
                Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function18 = (Function3) c11561.L$0;
                ResultKt.throwOnFailure($result);
                serverName2 = serverName5;
                function7 = function18;
                negotiated3 = negotiated5;
                instructions3 = instructions5;
                objMcPages = $result;
                tools = (List) objMcPages;
                obj4 = init3.get((Object) "capabilities");
                if (obj4 instanceof JsonObject) {
                    jsonObject = (JsonObject) obj4;
                } else {
                    jsonObject = null;
                }
                caps = jsonObject;
                if (caps != null) {
                    jsonElement2 = (JsonElement) caps.get((Object) "resources");
                } else {
                    jsonElement2 = null;
                }
                if (jsonElement2 instanceof JsonObject) {
                    Function1 function19 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = function7;
                    c11561.L$1 = negotiated3;
                    c11561.L$2 = serverName2;
                    c11561.L$3 = instructions3;
                    c11561.L$4 = tools;
                    c11561.L$5 = caps;
                    c11561.label = 4;
                    objOptionalPages = optionalPages(function7, "resources/list", "resources", function19, c11561);
                    if (objOptionalPages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    serverName3 = serverName2;
                    resources = (List) objOptionalPages;
                } else {
                    resources = CollectionsKt.emptyList();
                    serverName3 = serverName2;
                }
                if (caps != null) {
                    jsonElement3 = (JsonElement) caps.get((Object) "prompts");
                } else {
                    jsonElement3 = null;
                }
                if (jsonElement3 instanceof JsonObject) {
                    Function1 function110 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = negotiated3;
                    c11561.L$1 = serverName3;
                    c11561.L$2 = instructions3;
                    c11561.L$3 = tools;
                    c11561.L$4 = resources;
                    c11561.L$5 = null;
                    c11561.label = 5;
                    objOptionalPages2 = optionalPages(function7, "prompts/list", "prompts", function110, c11561);
                    if (objOptionalPages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prompts = (List) objOptionalPages2;
                } else {
                    prompts = CollectionsKt.emptyList();
                }
                return new McpHandshakeInfo(negotiated3, serverName3, instructions3, tools, resources, prompts);
            case 4:
                caps = (JsonObject) c11561.L$5;
                tools = (List) c11561.L$4;
                instructions3 = (String) c11561.L$3;
                serverName3 = (String) c11561.L$2;
                negotiated3 = (String) c11561.L$1;
                function7 = (Function3) c11561.L$0;
                ResultKt.throwOnFailure($result);
                objOptionalPages = $result;
                resources = (List) objOptionalPages;
                if (caps != null) {
                    jsonElement3 = (JsonElement) caps.get((Object) "prompts");
                } else {
                    jsonElement3 = null;
                }
                if (jsonElement3 instanceof JsonObject) {
                    Function1 function111 = new Function1() { // from class: com.mibot.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj5);
                        }
                    };
                    c11561.L$0 = negotiated3;
                    c11561.L$1 = serverName3;
                    c11561.L$2 = instructions3;
                    c11561.L$3 = tools;
                    c11561.L$4 = resources;
                    c11561.L$5 = null;
                    c11561.label = 5;
                    objOptionalPages2 = optionalPages(function7, "prompts/list", "prompts", function111, c11561);
                    if (objOptionalPages2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prompts = (List) objOptionalPages2;
                } else {
                    prompts = CollectionsKt.emptyList();
                }
                return new McpHandshakeInfo(negotiated3, serverName3, instructions3, tools, resources, prompts);
            case 5:
                List resources2 = (List) c11561.L$4;
                tools = (List) c11561.L$3;
                instructions3 = (String) c11561.L$2;
                serverName3 = (String) c11561.L$1;
                negotiated3 = (String) c11561.L$0;
                ResultKt.throwOnFailure($result);
                resources = resources2;
                objOptionalPages2 = $result;
                prompts = (List) objOptionalPages2;
                return new McpHandshakeInfo(negotiated3, serverName3, instructions3, tools, resources, prompts);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mcpHandshake$lambda$2$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mcpHandshake$lambda$2$lambda$1(String $clientName, String $clientVersion, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, HintConstants.AUTOFILL_HINT_NAME, $clientName);
        JsonElementBuildersKt.put(putJsonObject, "version", $clientVersion);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpToolDescriptor mcpHandshake$lambda$3(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return McpProtocolKt.mcpToolDescriptor(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpResourceDescriptor mcpHandshake$lambda$4(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return McpProtocolKt.mcpResourceDescriptor(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpPromptDescriptor mcpHandshake$lambda$5(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return McpProtocolKt.mcpPromptDescriptor(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0089  */
    /* JADX WARN: Code duplicated, block: B:17:0x0093  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x010c  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0120  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00b6 -> B:22:0x00bc). Please report as a decompilation issue!!! */
    public static final <T> Object mcPages(Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, String str, String str2, int i, Function1<? super JsonObject, ? extends T> function1, Continuation<? super List<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function4;
        String str3;
        int i2;
        Function1<? super JsonObject, ? extends T> function2;
        Ref.ObjectRef objectRef;
        String str4;
        List list;
        int i3;
        Object obj;
        Object obj2;
        Object obj3;
        Iterable<JsonElement> iterable;
        Continuation<? super List<? extends T>> continuation2;
        AnonymousClass1 anonymousClass2;
        Object obj4;
        JsonPrimitive jsonPrimitive;
        T t;
        String contentOrNull;
        JsonObject jsonObject;
        Continuation<? super List<? extends T>> continuation3 = continuation;
        if (continuation3 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation3;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation3);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation3);
        }
        Object obj5 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj5);
                ArrayList arrayList = new ArrayList();
                function4 = function3;
                int i4 = 0;
                str3 = str2;
                i2 = i;
                function2 = function1;
                objectRef = new Ref.ObjectRef();
                str4 = str;
                list = arrayList;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                String str5 = (String) objectRef.element;
                if (str5 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "cursor", str5);
                }
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                anonymousClass1.L$0 = function4;
                anonymousClass1.L$1 = str4;
                anonymousClass1.L$2 = str3;
                anonymousClass1.L$3 = function2;
                anonymousClass1.L$4 = list;
                anonymousClass1.L$5 = objectRef;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = i4;
                anonymousClass1.label = 1;
                Object objInvoke = function4.invoke(str4, jsonObjectBuild, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i4;
                obj = coroutine_suspended;
                obj2 = obj5;
                obj5 = objInvoke;
                continuation3 = continuation3;
                JsonObject jsonObject2 = (JsonObject) obj5;
                obj3 = jsonObject2.get((Object) str3);
                if (obj3 instanceof JsonArray) {
                    iterable = (JsonArray) obj3;
                } else {
                    iterable = null;
                }
                if (iterable != null) {
                    for (JsonElement jsonElement : iterable) {
                        if (jsonElement instanceof JsonObject) {
                            jsonObject = (JsonObject) jsonElement;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            list.add(function2.invoke(jsonObject));
                        }
                        continuation3 = continuation3;
                        anonymousClass1 = anonymousClass1;
                    }
                    continuation2 = continuation3;
                    anonymousClass2 = anonymousClass1;
                } else {
                    continuation2 = continuation3;
                    anonymousClass2 = anonymousClass1;
                }
                obj4 = jsonObject2.get((Object) "nextCursor");
                if (obj4 instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj4;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                    t = null;
                } else if (!StringsKt.isBlank(contentOrNull)) {
                    t = (T) contentOrNull;
                } else {
                    t = null;
                }
                objectRef.element = t;
                int i5 = i3 + 1;
                if (objectRef.element != null || i5 >= i2) {
                    return list;
                }
                continuation3 = continuation2;
                obj5 = obj2;
                coroutine_suspended = obj;
                i4 = i5;
                anonymousClass1 = anonymousClass2;
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                String str6 = (String) objectRef.element;
                if (str6 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "cursor", str6);
                }
                Unit unit2 = Unit.INSTANCE;
                JsonObject jsonObjectBuild2 = jsonObjectBuilder2.build();
                anonymousClass1.L$0 = function4;
                anonymousClass1.L$1 = str4;
                anonymousClass1.L$2 = str3;
                anonymousClass1.L$3 = function2;
                anonymousClass1.L$4 = list;
                anonymousClass1.L$5 = objectRef;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = i4;
                anonymousClass1.label = 1;
                Object objInvoke2 = function4.invoke(str4, jsonObjectBuild2, anonymousClass1);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i4;
                obj = coroutine_suspended;
                obj2 = obj5;
                obj5 = objInvoke2;
                continuation3 = continuation3;
                JsonObject jsonObject3 = (JsonObject) obj5;
                obj3 = jsonObject3.get((Object) str3);
                if (obj3 instanceof JsonArray) {
                    iterable = (JsonArray) obj3;
                } else {
                    iterable = null;
                }
                if (iterable != null) {
                    while (r16.hasNext()) {
                        if (jsonElement instanceof JsonObject) {
                            jsonObject = (JsonObject) jsonElement;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            list.add(function2.invoke(jsonObject));
                        }
                        continuation3 = continuation3;
                        anonymousClass1 = anonymousClass1;
                    }
                    continuation2 = continuation3;
                    anonymousClass2 = anonymousClass1;
                } else {
                    continuation2 = continuation3;
                    anonymousClass2 = anonymousClass1;
                }
                obj4 = jsonObject3.get((Object) "nextCursor");
                if (obj4 instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj4;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    t = null;
                } else {
                    t = null;
                }
                objectRef.element = t;
                int i6 = i3 + 1;
                if (objectRef.element != null) {
                }
                return list;
            case 1:
                int i7 = anonymousClass1.I$1;
                i2 = anonymousClass1.I$0;
                objectRef = (Ref.ObjectRef) anonymousClass1.L$5;
                list = (List) anonymousClass1.L$4;
                function2 = (Function1) anonymousClass1.L$3;
                str3 = (String) anonymousClass1.L$2;
                str4 = (String) anonymousClass1.L$1;
                function4 = (Function3) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj5);
                i3 = i7;
                obj = coroutine_suspended;
                obj2 = obj5;
                JsonObject jsonObject4 = (JsonObject) obj5;
                obj3 = jsonObject4.get((Object) str3);
                if (obj3 instanceof JsonArray) {
                    iterable = (JsonArray) obj3;
                } else {
                    iterable = null;
                }
                if (iterable != null) {
                    while (r16.hasNext()) {
                        if (jsonElement instanceof JsonObject) {
                            jsonObject = (JsonObject) jsonElement;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            list.add(function2.invoke(jsonObject));
                        }
                        continuation3 = continuation3;
                        anonymousClass1 = anonymousClass1;
                    }
                    continuation2 = continuation3;
                    anonymousClass2 = anonymousClass1;
                } else {
                    continuation2 = continuation3;
                    anonymousClass2 = anonymousClass1;
                }
                obj4 = jsonObject4.get((Object) "nextCursor");
                if (obj4 instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj4;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    t = null;
                } else {
                    t = null;
                }
                objectRef.element = t;
                int i8 = i3 + 1;
                if (objectRef.element != null) {
                }
                return list;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object optionalPages(Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, String method, String key, Function1<? super JsonObject, ? extends T> function1, Continuation<? super List<? extends T>> continuation) {
        C11571 c11571;
        Object objMcPages;
        if (continuation instanceof C11571) {
            c11571 = (C11571) continuation;
            if ((c11571.label & Integer.MIN_VALUE) != 0) {
                c11571.label -= Integer.MIN_VALUE;
            } else {
                c11571 = new C11571(continuation);
            }
        } else {
            c11571 = new C11571(continuation);
        }
        Object $result = c11571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11571.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c11571.label = 1;
                    objMcPages = mcPages(function3, method, key, 20, function1, c11571);
                    if (objMcPages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objMcPages = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (List) objMcPages;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return CollectionsKt.emptyList();
        }
    }
}
