package com.mibot.core.mcp;

import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.core.oauth.OpenRouterAuth;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.HttpRequest;
import com.mibot.core.remote.HttpResponse;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.chat.share.ChatShareContent;
import java.net.InetAddress;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpRpc.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 ,2\u00020\u0001:\u0002+,BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012:\b\u0002\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J8\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J(\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0016H\u0002J\u001a\u0010'\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/mibot/core/mcp/McpRpc;", "", "tools", "Lcom/mibot/core/mcp/McpTaskTools;", "serverVersion", "", "onRequest", "Lkotlin/Function2;", "Ljava/net/InetAddress;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "remote", "clientName", "", "<init>", "(Lcom/mibot/core/mcp/McpTaskTools;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "handle", "Lcom/mibot/core/remote/HttpResponse;", "req", "Lcom/mibot/core/remote/HttpRequest;", "modern", "id", "Lkotlinx/serialization/json/JsonElement;", "method", "params", "Lkotlinx/serialization/json/JsonObject;", "meta", "version", ChatShareContent.LEGACY_BLOCK_ID, "callTool", "Lcom/mibot/core/mcp/McpRpc$Call;", "toolResult", "text", "structured", "isError", "", "capabilities", "serverInfo", "info", "unsupported", "requested", "ok", "result", "Call", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpRpc {
    public static final int HEADER_MISMATCH = -32020;
    public static final String INSTRUCTIONS = "Omega is an AI agent running on the user's Android phone. Hand it whole tasks with mika_run_task (it operates the phone's apps and browser itself), then follow them with mika_wait_task. Answer its questions with mika_answer. Payments, confirmations and steps handed to the user can only be done by the user on the phone.";
    public static final int INVALID_PARAMS = -32602;
    public static final int INVALID_REQUEST = -32600;
    public static final long LIST_TTL_MS = 300000;
    public static final String META_CAPABILITIES = "io.modelcontextprotocol/clientCapabilities";
    public static final String META_CLIENT = "io.modelcontextprotocol/clientInfo";
    public static final String META_SERVER = "io.modelcontextprotocol/serverInfo";
    public static final String META_VERSION = "io.modelcontextprotocol/protocolVersion";
    public static final int METHOD_NOT_FOUND = -32601;
    public static final int PARSE_ERROR = -32700;
    public static final String PATH = "/mcp";
    public static final int UNSUPPORTED_VERSION = -32022;
    private final Function2<InetAddress, String, Unit> onRequest;
    private final String serverVersion;
    private final McpTaskTools tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String MODERN = "2026-07-28";
    private static final List<String> MODERN_VERSIONS = CollectionsKt.listOf(MODERN);
    private static final List<String> LEGACY_VERSIONS = CollectionsKt.listOf((Object[]) new String[]{"2025-11-25", "2025-06-18", "2025-03-26"});
    private static final Set<String> CACHEABLE = SetsKt.setOf((Object[]) new String[]{"server/discover", "tools/list"});
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return McpRpc.json$lambda$28((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    public McpRpc(McpTaskTools tools, String serverVersion, Function2<? super InetAddress, ? super String, Unit> onRequest) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        Intrinsics.checkNotNullParameter(onRequest, "onRequest");
        this.tools = tools;
        this.serverVersion = serverVersion;
        this.onRequest = onRequest;
    }

    public /* synthetic */ McpRpc(McpTaskTools mcpTaskTools, String str, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mcpTaskTools, str, (i & 4) != 0 ? new Function2() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return McpRpc._init_$lambda$0((InetAddress) obj, (String) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(InetAddress inetAddress, String str) {
        Intrinsics.checkNotNullParameter(inetAddress, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x015f  */
    public final HttpResponse handle(HttpRequest req) {
        String lowerCase;
        Object objM13175constructorimpl;
        String content;
        JsonObject jsonObject;
        String strSubstringBefore$default;
        String string;
        Intrinsics.checkNotNullParameter(req, "req");
        if (!Intrinsics.areEqual(req.getMethod(), ShareTarget.METHOD_POST)) {
            return INSTANCE.transportError(405, "Only POST is supported on this endpoint", MapsKt.mapOf(TuplesKt.to(HttpHeaders.ALLOW, ShareTarget.METHOD_POST)));
        }
        String strHeader = req.header("content-type");
        if (strHeader == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strHeader, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String type = lowerCase;
        if (!Intrinsics.areEqual(type, "application/json")) {
            return Companion.transportError$default(INSTANCE, 415, "Content-Type must be application/json", null, 4, null);
        }
        String strHeader2 = req.header("accept");
        if (strHeader2 != null) {
            String a = strHeader2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(a, "toLowerCase(...)");
            if (a != null && !StringsKt.contains$default((CharSequence) a, (CharSequence) "application/json", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) a, (CharSequence) "*/*", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) a, (CharSequence) "application/*", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) a, (CharSequence) "text/event-stream", false, 2, (Object) null)) {
                return Companion.transportError$default(INSTANCE, 406, "Accept must include application/json", null, 4, null);
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            McpRpc mcpRpc = this;
            objM13175constructorimpl = Result.m13175constructorimpl(json.parseToJsonElement(new String(req.getBody(), Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Object obj = (JsonElement) objM13175constructorimpl;
        if (obj != null) {
            if (!(obj instanceof JsonArray)) {
                if (obj instanceof JsonObject) {
                    Object obj2 = ((JsonObject) obj).get((Object) "jsonrpc");
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, "2.0")) {
                        Object obj3 = ((JsonObject) obj).get((Object) "method");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive2 != null) {
                            JsonPrimitive it = jsonPrimitive2;
                            if (!it.getIsString()) {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 != null) {
                                content = jsonPrimitive2.getContent();
                            } else {
                                content = null;
                            }
                        } else {
                            content = null;
                        }
                        String method = content;
                        JsonElement id = (JsonElement) ((JsonObject) obj).get((Object) "id");
                        if (method == null) {
                            if (((Map) obj).containsKey("result") || ((Map) obj).containsKey("error")) {
                                return HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 202, null, 2, null);
                            }
                            return INSTANCE.error(400, null, INVALID_REQUEST, "Missing method");
                        }
                        if (id == null) {
                            this.onRequest.invoke(req.getRemote(), null);
                            return HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 202, null, 2, null);
                        }
                        if ((id instanceof JsonPrimitive) && !(id instanceof JsonNull) && (((JsonPrimitive) id).getIsString() || StringsKt.toLongOrNull(((JsonPrimitive) id).getContent()) != null || StringsKt.toDoubleOrNull(((JsonPrimitive) id).getContent()) != null)) {
                            JsonElement p = (JsonElement) ((JsonObject) obj).get((Object) "params");
                            if (p == null || Intrinsics.areEqual(p, JsonNull.INSTANCE)) {
                                jsonObject = new JsonObject(MapsKt.emptyMap());
                            } else {
                                if (!(p instanceof JsonObject)) {
                                    return INSTANCE.error(400, id, INVALID_PARAMS, "params must be an object");
                                }
                                jsonObject = (JsonObject) p;
                            }
                            JsonObject params = jsonObject;
                            Object obj4 = params.get("_meta");
                            JsonObject meta = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                            JsonElement jsonElement = meta != null ? (JsonElement) meta.get(META_VERSION) : null;
                            JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                            String bodyVersion = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                            return (bodyVersion == null || Intrinsics.areEqual(method, "initialize")) ? legacy(req, id, method, params) : modern(req, id, method, params, meta, bodyVersion);
                        }
                        return INSTANCE.error(400, null, INVALID_REQUEST, "id must be a string or a number");
                    }
                }
                return INSTANCE.error(400, null, INVALID_REQUEST, "Not a JSON-RPC 2.0 message");
            }
            return INSTANCE.error(400, null, INVALID_REQUEST, "Batches are not supported");
        }
        return INSTANCE.error(400, null, PARSE_ERROR, "Parse error");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:75:0x01d6 A[LOOP:0: B:73:0x01d0->B:75:0x01d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HttpResponse modern(HttpRequest req, JsonElement id, String method, JsonObject params, JsonObject meta, String version) {
        Map result;
        JsonObjectBuilder builder$iv;
        String p0;
        String headerVersion = req.header("mcp-protocol-version");
        if (headerVersion == null) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Missing MCP-Protocol-Version header");
        }
        if (!Intrinsics.areEqual(headerVersion, version)) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Header mismatch: MCP-Protocol-Version '" + headerVersion + "' does not match body '" + version + "'");
        }
        if (!MODERN_VERSIONS.contains(version)) {
            return unsupported(id, version);
        }
        String headerMethod = req.header("mcp-method");
        if (headerMethod == null) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Missing Mcp-Method header");
        }
        if (!Intrinsics.areEqual(headerMethod, method)) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Header mismatch: Mcp-Method '" + headerMethod + "' does not match body '" + method + "'");
        }
        if (Intrinsics.areEqual(method, "tools/call")) {
            Object obj = params.get(HintConstants.AUTOFILL_HINT_NAME);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String bodyName = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            String p1 = req.header("mcp-name");
            if (p1 == null || (p0 = INSTANCE.decodeHeader(p1)) == null) {
                return INSTANCE.error(400, id, HEADER_MISMATCH, "Missing Mcp-Name header");
            }
            if (!Intrinsics.areEqual(p0, bodyName)) {
                return INSTANCE.error(400, id, HEADER_MISMATCH, "Header mismatch: Mcp-Name does not match body");
            }
        }
        if (!(meta.get(META_CAPABILITIES) instanceof JsonObject)) {
            return INSTANCE.error(400, id, INVALID_PARAMS, "Missing io.modelcontextprotocol/clientCapabilities in _meta");
        }
        this.onRequest.invoke(req.getRemote(), clientName((JsonElement) meta.get(META_CLIENT)));
        switch (method.hashCode()) {
            case 3441010:
                if (method.equals("ping")) {
                    result = new JsonObject(MapsKt.emptyMap());
                    builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "resultType", "complete");
                    Map $this$forEach$iv = result;
                    for (Map.Entry<String, JsonElement> entry : $this$forEach$iv.entrySet()) {
                        String k = entry.getKey();
                        JsonElement v = entry.getValue();
                        builder$iv.put(k, v);
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(builder$iv, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(builder$iv, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(builder$iv, "_meta", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    JsonObject complete = builder$iv.build();
                    return ok(id, complete);
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 202646837:
                if (method.equals("server/discover")) {
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.putJsonArray(builder$iv2, "supportedVersions", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$6$lambda$5((JsonArrayBuilder) obj2);
                        }
                    });
                    builder$iv2.put("capabilities", capabilities());
                    JsonElementBuildersKt.put(builder$iv2, "instructions", INSTRUCTIONS);
                    result = builder$iv2.build();
                    builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "resultType", "complete");
                    Map $this$forEach$iv2 = result;
                    while (r16.hasNext()) {
                        String k2 = entry.getKey();
                        JsonElement v2 = entry.getValue();
                        builder$iv.put(k2, v2);
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(builder$iv, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(builder$iv, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(builder$iv, "_meta", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    JsonObject complete2 = builder$iv.build();
                    return ok(id, complete2);
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498659858:
                if (method.equals("tools/call")) {
                    Call r = callTool(params);
                    if (!(r instanceof Call.Done)) {
                        if (r instanceof Call.Bad) {
                            return INSTANCE.error(400, id, INVALID_PARAMS, ((Call.Bad) r).getMessage());
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    result = ((Call.Done) r).getResult();
                    builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "resultType", "complete");
                    Map $this$forEach$iv3 = result;
                    while (r16.hasNext()) {
                        String k3 = entry.getKey();
                        JsonElement v3 = entry.getValue();
                        builder$iv.put(k3, v3);
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(builder$iv, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(builder$iv, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(builder$iv, "_meta", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    JsonObject complete3 = builder$iv.build();
                    return ok(id, complete3);
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498935890:
                if (method.equals("tools/list")) {
                    JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                    builder$iv3.put("tools", this.tools.definitions());
                    result = builder$iv3.build();
                    builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "resultType", "complete");
                    Map $this$forEach$iv4 = result;
                    while (r16.hasNext()) {
                        String k4 = entry.getKey();
                        JsonElement v4 = entry.getValue();
                        builder$iv.put(k4, v4);
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(builder$iv, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(builder$iv, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(builder$iv, "_meta", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    JsonObject complete4 = builder$iv.build();
                    return ok(id, complete4);
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            default:
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modern$lambda$6$lambda$5(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterable $this$forEach$iv = CollectionsKt.plus((Collection) MODERN_VERSIONS, (Iterable) LEGACY_VERSIONS);
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            JsonElementBuildersKt.add(putJsonArray, it);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modern$lambda$10$lambda$9(McpRpc this$0, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        putJsonObject.put(META_SERVER, this$0.serverInfo());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HttpResponse legacy(HttpRequest req, JsonElement id, String method, JsonObject params) {
        JsonObject result;
        String str;
        String headerVersion = req.header("mcp-protocol-version");
        if (headerVersion != null && !Intrinsics.areEqual(method, "initialize") && !LEGACY_VERSIONS.contains(headerVersion)) {
            return MODERN_VERSIONS.contains(headerVersion) ? INSTANCE.error(400, id, INVALID_PARAMS, "Missing _meta.io.modelcontextprotocol/protocolVersion") : unsupported(id, headerVersion);
        }
        switch (method.hashCode()) {
            case 3441010:
                if (method.equals("ping")) {
                    this.onRequest.invoke(req.getRemote(), null);
                    result = new JsonObject(MapsKt.emptyMap());
                    return ok(id, result);
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498659858:
                if (method.equals("tools/call")) {
                    this.onRequest.invoke(req.getRemote(), null);
                    Call r = callTool(params);
                    if (r instanceof Call.Done) {
                        result = ((Call.Done) r).getResult();
                        return ok(id, result);
                    }
                    if (r instanceof Call.Bad) {
                        return INSTANCE.error(200, id, INVALID_PARAMS, ((Call.Bad) r).getMessage());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498935890:
                if (method.equals("tools/list")) {
                    this.onRequest.invoke(req.getRemote(), null);
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    builder$iv.put("tools", this.tools.definitions());
                    result = builder$iv.build();
                    return ok(id, result);
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 871091088:
                if (method.equals("initialize")) {
                    this.onRequest.invoke(req.getRemote(), clientName((JsonElement) params.get("clientInfo")));
                    Object obj = params.get("protocolVersion");
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    String asked = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    if (CollectionsKt.contains(LEGACY_VERSIONS, asked)) {
                        Intrinsics.checkNotNull(asked);
                        str = asked;
                    } else {
                        str = (String) CollectionsKt.first((List) LEGACY_VERSIONS);
                    }
                    JsonElementBuildersKt.put(builder$iv2, "protocolVersion", str);
                    builder$iv2.put("capabilities", capabilities());
                    builder$iv2.put("serverInfo", serverInfo());
                    JsonElementBuildersKt.put(builder$iv2, "instructions", INSTRUCTIONS);
                    result = builder$iv2.build();
                    return ok(id, result);
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            default:
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
        }
    }

    /* JADX INFO: compiled from: McpRpc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/mcp/McpRpc$Call;", "", "Done", "Bad", "Lcom/mibot/core/mcp/McpRpc$Call$Bad;", "Lcom/mibot/core/mcp/McpRpc$Call$Done;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Call {

        /* JADX INFO: compiled from: McpRpc.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/mcp/McpRpc$Call$Done;", "Lcom/mibot/core/mcp/McpRpc$Call;", "result", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lkotlinx/serialization/json/JsonObject;)V", "getResult", "()Lkotlinx/serialization/json/JsonObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements Call {
            private final JsonObject result;

            public static /* synthetic */ Done copy$default(Done done, JsonObject jsonObject, int i, Object obj) {
                if ((i & 1) != 0) {
                    jsonObject = done.result;
                }
                return done.copy(jsonObject);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final JsonObject getResult() {
                return this.result;
            }

            public final Done copy(JsonObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Done(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Done) && Intrinsics.areEqual(this.result, ((Done) other).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Done(result=" + this.result + ")";
            }

            public Done(JsonObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final JsonObject getResult() {
                return this.result;
            }
        }

        /* JADX INFO: compiled from: McpRpc.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/mcp/McpRpc$Call$Bad;", "Lcom/mibot/core/mcp/McpRpc$Call;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Bad implements Call {
            private final String message;

            public static /* synthetic */ Bad copy$default(Bad bad, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = bad.message;
                }
                return bad.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Bad copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Bad(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Bad) && Intrinsics.areEqual(this.message, ((Bad) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Bad(message=" + this.message + ")";
            }

            public Bad(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    private final Call callTool(JsonObject params) {
        String name;
        JsonObject jsonObject;
        Object obj = params.get(HintConstants.AUTOFILL_HINT_NAME);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            JsonPrimitive it = jsonPrimitive;
            if (!it.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null && (name = jsonPrimitive.getContent()) != null) {
                if (!this.tools.has(name)) {
                    return new Call.Bad("Unknown tool: " + name);
                }
                JsonElement a = (JsonElement) params.get("arguments");
                if (a == null || Intrinsics.areEqual(a, JsonNull.INSTANCE)) {
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                } else {
                    if (!(a instanceof JsonObject)) {
                        return new Call.Bad("params.arguments must be an object");
                    }
                    jsonObject = (JsonObject) a;
                }
                JsonObject args = jsonObject;
                try {
                    JsonObject out = (JsonObject) BuildersKt__BuildersKt.runBlocking$default(null, new McpRpc$callTool$out$1(this, name, args, null), 1, null);
                    return new Call.Done(toolResult(out.toString(), out, false));
                } catch (McpTaskTools.ToolError e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "error";
                    }
                    return new Call.Done(toolResult(message, null, true));
                } catch (Exception e2) {
                    String message2 = e2.getMessage();
                    if (message2 == null) {
                        message2 = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
                    }
                    return new Call.Done(toolResult("Omega could not do that: " + message2, null, true));
                }
            }
        }
        return new Call.Bad("params.name must be a string");
    }

    private final JsonObject toolResult(final String text, JsonObject structured, boolean isError) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonArray(builder$iv, "content", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.toolResult$lambda$17$lambda$15(text, (JsonArrayBuilder) obj);
            }
        });
        if (structured != null) {
            builder$iv.put("structuredContent", structured);
        }
        JsonElementBuildersKt.put(builder$iv, "isError", Boolean.valueOf(isError));
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolResult$lambda$17$lambda$15(String $text, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
        JsonElementBuildersKt.put(builder$iv, "text", $text);
        putJsonArray.add(builder$iv.build());
        return Unit.INSTANCE;
    }

    private final JsonObject capabilities() {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(builder$iv, "tools", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.capabilities$lambda$19$lambda$18((JsonObjectBuilder) obj);
            }
        });
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit capabilities$lambda$19$lambda$18(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "listChanged", (Boolean) false);
        return Unit.INSTANCE;
    }

    private final JsonObject serverInfo() {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, "mika");
        JsonElementBuildersKt.put(builder$iv, ChatSearchUnits.TITLE, OpenRouterAuth.KEY_LABEL);
        JsonElementBuildersKt.put(builder$iv, "version", this.serverVersion);
        return builder$iv.build();
    }

    private final String clientName(JsonElement info) {
        String contentOrNull;
        JsonObject jsonObject = info instanceof JsonObject ? (JsonObject) info : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) HintConstants.AUTOFILL_HINT_NAME) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.take(contentOrNull, 64);
    }

    private final HttpResponse unsupported(JsonElement id, final String requested) {
        HttpResponse.Companion companion = HttpResponse.INSTANCE;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
        if (id != null) {
            builder$iv.put("id", id);
        }
        JsonElementBuildersKt.putJsonObject(builder$iv, "error", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.unsupported$lambda$26$lambda$25(requested, (JsonObjectBuilder) obj);
            }
        });
        Unit unit = Unit.INSTANCE;
        return HttpResponse.Companion.json$default(companion, 400, builder$iv.build().toString(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unsupported$lambda$26$lambda$25(final String $requested, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "code", Integer.valueOf(UNSUPPORTED_VERSION));
        JsonElementBuildersKt.put(putJsonObject, "message", "Unsupported protocol version");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "data", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.unsupported$lambda$26$lambda$25$lambda$24($requested, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unsupported$lambda$26$lambda$25$lambda$24(String $requested, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonArray(putJsonObject, "supported", new Function1() { // from class: com.mibot.core.mcp.McpRpc$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.unsupported$lambda$26$lambda$25$lambda$24$lambda$23((JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(putJsonObject, "requested", $requested);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unsupported$lambda$26$lambda$25$lambda$24$lambda$23(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterable $this$forEach$iv = CollectionsKt.plus((Collection) MODERN_VERSIONS, (Iterable) LEGACY_VERSIONS);
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            JsonElementBuildersKt.add(putJsonArray, it);
        }
        return Unit.INSTANCE;
    }

    private final HttpResponse ok(JsonElement id, JsonObject result) {
        HttpResponse.Companion companion = HttpResponse.INSTANCE;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
        builder$iv.put("id", id);
        builder$iv.put("result", result);
        Unit unit = Unit.INSTANCE;
        return HttpResponse.Companion.json$default(companion, 200, builder$iv.build().toString(), null, 4, null);
    }

    /* JADX INFO: compiled from: McpRpc.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0005H\u0002J,\u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*J\u0010\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/mibot/core/mcp/McpRpc$Companion;", "", "<init>", "()V", "PATH", "", "MODERN", "MODERN_VERSIONS", "", "getMODERN_VERSIONS", "()Ljava/util/List;", "LEGACY_VERSIONS", "getLEGACY_VERSIONS", "CACHEABLE", "", "getCACHEABLE", "()Ljava/util/Set;", "LIST_TTL_MS", "", "PARSE_ERROR", "", "INVALID_REQUEST", "METHOD_NOT_FOUND", "INVALID_PARAMS", "HEADER_MISMATCH", "UNSUPPORTED_VERSION", "META_VERSION", "META_CLIENT", "META_CAPABILITIES", "META_SERVER", "INSTRUCTIONS", "json", "Lkotlinx/serialization/json/Json;", "error", "Lcom/mibot/core/remote/HttpResponse;", NotificationCompat.CATEGORY_STATUS, "id", "Lkotlinx/serialization/json/JsonElement;", "code", "message", "transportError", "headers", "", "decodeHeader", "v", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getMODERN_VERSIONS() {
            return McpRpc.MODERN_VERSIONS;
        }

        public final List<String> getLEGACY_VERSIONS() {
            return McpRpc.LEGACY_VERSIONS;
        }

        public final Set<String> getCACHEABLE() {
            return McpRpc.CACHEABLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HttpResponse error(int status, JsonElement id, final int code, final String message) {
            HttpResponse.Companion companion = HttpResponse.INSTANCE;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
            if (id != null) {
                builder$iv.put("id", id);
            }
            JsonElementBuildersKt.putJsonObject(builder$iv, "error", new Function1() { // from class: com.mibot.core.mcp.McpRpc$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpRpc.Companion.error$lambda$1$lambda$0(code, message, (JsonObjectBuilder) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            return HttpResponse.Companion.json$default(companion, status, builder$iv.build().toString(), null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit error$lambda$1$lambda$0(int $code, String $message, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "code", Integer.valueOf($code));
            JsonElementBuildersKt.put(putJsonObject, "message", $message);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpResponse transportError$default(Companion companion, int i, String str, Map map, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.transportError(i, str, map);
        }

        public final HttpResponse transportError(int status, final String message, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(headers, "headers");
            HttpResponse.Companion companion = HttpResponse.INSTANCE;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
            JsonElementBuildersKt.putJsonObject(builder$iv, "error", new Function1() { // from class: com.mibot.core.mcp.McpRpc$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpRpc.Companion.transportError$lambda$3$lambda$2(message, (JsonObjectBuilder) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            return companion.json(status, builder$iv.build().toString(), headers);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit transportError$lambda$3$lambda$2(String $message, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "code", Integer.valueOf(McpRpc.INVALID_REQUEST));
            JsonElementBuildersKt.put(putJsonObject, "message", $message);
            return Unit.INSTANCE;
        }

        public final String decodeHeader(String v) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(v, "v");
            if (StringsKt.startsWith$default(v, "=?base64?", false, 2, (Object) null) && StringsKt.endsWith$default(v, "?=", false, 2, (Object) null) && v.length() >= 11) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    Base64.Decoder decoder = Base64.getDecoder();
                    String strSubstring = v.substring(9, v.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    byte[] bArrDecode = decoder.decode(strSubstring);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    objM13175constructorimpl = Result.m13175constructorimpl(new String(bArrDecode, Charsets.UTF_8));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            }
            return v;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$28(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
