package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.net.AwaitBodyKt;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HttpMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0095\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0016J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J\b\u0010.\u001a\u00020/H\u0016J\u001e\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020+H\u0082@¢\u0006\u0002\u0010,J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010'J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020+0\u00102\u0006\u00105\u001a\u00020\u0004H\u0002J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020+0\u00102\u0006\u00105\u001a\u00020\u0004H\u0002J\u0014\u00108\u001a\u000209*\u00020+2\u0006\u0010:\u001a\u00020;H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\b\"R\u000e\u0010#\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/mibot/core/cap/mcp/HttpMcpEndpoint;", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "Ljava/io/Closeable;", "serverId", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "protocolVersion", "sessionId", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "tools", "", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/mibot/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "timeoutSec", "", "serverName", "instructions", "<init>", "(Ljava/lang/String;Lokhttp3/HttpUrl;Lokhttp3/OkHttpClient;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getServerId", "()Ljava/lang/String;", "getServerName", "getInstructions", "json", "Lkotlinx/serialization/json/Json;", "json$1", "client", "readResource", "Lcom/mibot/core/cap/mcp/McpResult;", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrompt", HintConstants.AUTOFILL_HINT_NAME, "arguments", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_CALL, AppAfterTask.CLOSE, "", "rpc", "method", "params", "post", "Lcom/mibot/core/cap/mcp/HttpMcpEndpoint$Companion$RawResponse;", ChatSearchUnits.BODY, "sseMessages", "parseMessages", "matchesId", "", "id", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpMcpEndpoint implements McpEndpoint, Closeable {
    private static final int MAX_TOOL_PAGES = 20;
    public static final String PROTOCOL_VERSION = "2025-03-26";
    private final OkHttpClient client;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final AtomicLong ids;
    private final String instructions;

    /* JADX INFO: renamed from: json$1, reason: from kotlin metadata */
    private final Json json;
    private final List<McpPromptDescriptor> prompts;
    private final String protocolVersion;
    private final List<McpResourceDescriptor> resources;
    private final String serverId;
    private final String serverName;
    private final String sessionId;
    private final int timeoutSec;
    private final List<McpToolDescriptor> tools;
    private final HttpUrl url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HttpMcpEndpoint.json$lambda$15((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.HttpMcpEndpoint$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {}, l = {91}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.HttpMcpEndpoint$getPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {}, l = {78}, m = "getPrompt", n = {}, s = {})
    static final class C11501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11501(Continuation<? super C11501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.getPrompt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.HttpMcpEndpoint$readResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {}, l = {70}, m = "readResource", n = {}, s = {})
    static final class C11511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11511(Continuation<? super C11511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.readResource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.HttpMcpEndpoint$rpc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {0, 0, 0}, l = {132}, m = "rpc", n = {"this", "method", "id"}, s = {"L$0", "L$1", "J$0"})
    static final class C11521 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11521(Continuation<? super C11521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.rpc(null, null, this);
        }
    }

    public /* synthetic */ HttpMcpEndpoint(String str, HttpUrl httpUrl, OkHttpClient okHttpClient, Map map, String str2, String str3, AtomicLong atomicLong, List list, List list2, List list3, int i, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, httpUrl, okHttpClient, map, str2, str3, atomicLong, list, list2, list3, i, str4, str5);
    }

    private HttpMcpEndpoint(String serverId, HttpUrl url, OkHttpClient http, Map<String, String> map, String protocolVersion, String sessionId, AtomicLong ids, List<McpToolDescriptor> list, List<McpResourceDescriptor> list2, List<McpPromptDescriptor> list3, int timeoutSec, String serverName, String instructions) {
        this.serverId = serverId;
        this.url = url;
        this.http = http;
        this.headers = map;
        this.protocolVersion = protocolVersion;
        this.sessionId = sessionId;
        this.ids = ids;
        this.tools = list;
        this.resources = list2;
        this.prompts = list3;
        this.timeoutSec = timeoutSec;
        this.serverName = serverName;
        this.instructions = instructions;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpMcpEndpoint.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.client = this.http.newBuilder().followRedirects(false).followSslRedirects(false).build();
    }

    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public String getServerId() {
        return this.serverId;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public List<McpToolDescriptor> tools() {
        return this.tools;
    }

    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public List<McpResourceDescriptor> resources() {
        return this.resources;
    }

    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public List<McpPromptDescriptor> prompts() {
        return this.prompts;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public Object readResource(String uri, Continuation<? super McpResult> continuation) {
        C11511 c11511;
        Object objRpc;
        if (continuation instanceof C11511) {
            c11511 = (C11511) continuation;
            if ((c11511.label & Integer.MIN_VALUE) != 0) {
                c11511.label -= Integer.MIN_VALUE;
            } else {
                c11511 = new C11511(continuation);
            }
        } else {
            c11511 = new C11511(continuation);
        }
        Object $result = c11511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11511.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "uri", uri);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    c11511.label = 1;
                    objRpc = rpc("resources/read", jsonObjectBuild, c11511);
                    if (objRpc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objRpc = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return McpProtocolKt.mcpResourceResult((JsonObject) objRpc);
        } catch (McpClientException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new McpResult(message, true, 0L, 4, null);
        } catch (IOException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            return new McpResult("MCP server request failed: " + message2, true, 0L, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public Object getPrompt(String name, JsonObject arguments, Continuation<? super McpResult> continuation) {
        C11501 c11501;
        Object objRpc;
        if (continuation instanceof C11501) {
            c11501 = (C11501) continuation;
            if ((c11501.label & Integer.MIN_VALUE) != 0) {
                c11501.label -= Integer.MIN_VALUE;
            } else {
                c11501 = new C11501(continuation);
            }
        } else {
            c11501 = new C11501(continuation);
        }
        Object $result = c11501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11501.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, name);
                    builder$iv.put("arguments", arguments);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    c11501.label = 1;
                    objRpc = rpc("prompts/get", jsonObjectBuild, c11501);
                    if (objRpc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objRpc = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return McpProtocolKt.mcpPromptResult((JsonObject) objRpc);
        } catch (McpClientException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new McpResult(message, true, 0L, 4, null);
        } catch (IOException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            return new McpResult("MCP server request failed: " + message2, true, 0L, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public Object call(String name, JsonObject arguments, Continuation<? super McpResult> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean z;
        Object objRpc;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Iterable $this$none$iv = this.tools;
                    if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                McpToolDescriptor it2 = (McpToolDescriptor) element$iv;
                                if (Intrinsics.areEqual(it2.getName(), name)) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        return new McpResult("unknown MCP tool: " + name, true, 0L, 4, null);
                    }
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, name);
                    builder$iv.put("arguments", arguments);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    anonymousClass2.label = 1;
                    objRpc = rpc("tools/call", jsonObjectBuild, anonymousClass2);
                    if (objRpc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objRpc = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JsonObject result = (JsonObject) objRpc;
            try {
                return McpProtocolKt.mcpToolResult(result);
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                return new McpResult("MCP server returned an unreadable result: " + message, true, 0L, 4, null);
            }
        } catch (McpClientException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            return new McpResult(message2, true, 0L, 4, null);
        } catch (IOException e3) {
            String message3 = e3.getMessage();
            if (message3 == null) {
                message3 = e3.getClass().getSimpleName();
            }
            return new McpResult("MCP server request failed: " + message3, true, 0L, 4, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        String sid = this.sessionId;
        if (sid == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            HttpMcpEndpoint $this$close_u24lambda_u247 = this;
            Request.Builder $this$close_u24lambda_u247_u24lambda_u246 = Request.Builder.delete$default(new Request.Builder().url($this$close_u24lambda_u247.url), null, 1, null);
            for (Map.Entry<String, String> entry : $this$close_u24lambda_u247.headers.entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                $this$close_u24lambda_u247_u24lambda_u246.header(k, v);
            }
            Request request = $this$close_u24lambda_u247_u24lambda_u246.header("MCP-Session-Id", sid).header("MCP-Protocol-Version", $this$close_u24lambda_u247.protocolVersion).build();
            $this$close_u24lambda_u247.client.newCall(request).enqueue(new Callback() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$close$1$1
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    response.close();
                }
            });
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0124  */
    /* JADX WARN: Code duplicated, block: B:51:0x012e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object rpc(String str, JsonObject params, Continuation<? super JsonObject> continuation) throws McpClientException {
        C11521 c11521;
        HttpMcpEndpoint httpMcpEndpoint;
        String method;
        boolean z;
        Object obj;
        long id;
        Object element$iv;
        JsonObject message;
        JsonElement error;
        Object obj2;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        String msg;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        JsonObject it;
        if (continuation instanceof C11521) {
            c11521 = (C11521) continuation;
            if ((c11521.label & Integer.MIN_VALUE) != 0) {
                c11521.label -= Integer.MIN_VALUE;
            } else {
                c11521 = new C11521(continuation);
            }
        } else {
            c11521 = new C11521(continuation);
        }
        Object $result = c11521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11521.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                httpMcpEndpoint = this;
                method = str;
                long id2 = httpMcpEndpoint.ids.incrementAndGet();
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
                JsonElementBuildersKt.put(builder$iv, "id", Boxing.boxLong(id2));
                JsonElementBuildersKt.put(builder$iv, "method", method);
                builder$iv.put("params", params);
                JsonObject body = builder$iv.build();
                String string = body.toString();
                c11521.L$0 = httpMcpEndpoint;
                c11521.L$1 = method;
                c11521.J$0 = id2;
                z = true;
                c11521.label = 1;
                Object objPost = httpMcpEndpoint.post(string, c11521);
                if (objPost == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objPost;
                id = id2;
                break;
                break;
            case 1:
                id = c11521.J$0;
                method = (String) c11521.L$1;
                httpMcpEndpoint = (HttpMcpEndpoint) c11521.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                z = true;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Companion.RawResponse response = (Companion.RawResponse) obj;
        int code = response.getCode();
        boolean z2 = false;
        if (200 <= code && code < 300) {
            z2 = z;
        }
        if (!z2) {
            throw new McpClientException("MCP server returned HTTP " + response.getCode() + " for " + method, null, 2, null);
        }
        Iterable $this$firstOrNull$iv = httpMcpEndpoint.parseMessages(response.getBody());
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (it2.hasNext()) {
                element$iv = it2.next();
                it = (JsonObject) element$iv;
            } else {
                element$iv = null;
            }
            message = (JsonObject) element$iv;
            if (message != null) {
                throw new McpClientException("MCP server returned no response for " + method, null, 2, null);
            }
            error = (JsonElement) message.get((Object) "error");
            if (error != null) {
                if (error instanceof JsonObject) {
                    jsonObject2 = (JsonObject) error;
                } else {
                    jsonObject2 = null;
                }
                if (jsonObject2 != null || (jsonElement = (JsonElement) jsonObject2.get((Object) "message")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (msg = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                    msg = "JSON-RPC error";
                }
                throw new McpClientException("MCP server rejected " + method + ": " + msg, null, 2, null);
            }
            obj2 = message.get((Object) "result");
            if (obj2 instanceof JsonObject) {
                jsonObject = (JsonObject) obj2;
            } else {
                jsonObject = null;
            }
            if (jsonObject != null) {
                return jsonObject;
            }
            throw new McpClientException("MCP server returned no result for " + method, null, 2, null);
        } while (!httpMcpEndpoint.matchesId(it, id));
        message = (JsonObject) element$iv;
        if (message != null) {
            throw new McpClientException("MCP server returned no response for " + method, null, 2, null);
        }
        error = (JsonElement) message.get((Object) "error");
        if (error != null) {
            if (error instanceof JsonObject) {
                jsonObject2 = (JsonObject) error;
            } else {
                jsonObject2 = null;
            }
            if (jsonObject2 != null) {
                msg = "JSON-RPC error";
            } else {
                msg = "JSON-RPC error";
            }
            throw new McpClientException("MCP server rejected " + method + ": " + msg, null, 2, null);
        }
        obj2 = message.get((Object) "result");
        if (obj2 instanceof JsonObject) {
            jsonObject = (JsonObject) obj2;
        } else {
            jsonObject = null;
        }
        if (jsonObject != null) {
            return jsonObject;
        }
        throw new McpClientException("MCP server returned no result for " + method, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object post(String body, Continuation<? super Companion.RawResponse> continuation) {
        Request.Builder builder = new Request.Builder().url(this.url).header(HttpHeaders.CONTENT_TYPE, "application/json").header(HttpHeaders.ACCEPT, "application/json, text/event-stream").header("MCP-Protocol-Version", this.protocolVersion);
        String it = this.sessionId;
        if (it != null) {
            builder.header("MCP-Session-Id", it);
        }
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            if (!StringsKt.equals(k, HttpHeaders.CONTENT_TYPE, true) && !StringsKt.equals(k, HttpHeaders.ACCEPT, true)) {
                builder.header(k, v);
            }
        }
        Request request = builder.post(RequestBody.INSTANCE.create(body, HttpMcpClientKt.JSON_MEDIA)).build();
        return AwaitBodyKt.awaitBody(this.client.newCall(request), Boxing.boxInt(this.timeoutSec), new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpMcpEndpoint.post$lambda$12((Response) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Companion.RawResponse post$lambda$12(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        int iCode = response.code();
        String strHeader$default = Response.header$default(response, "Mcp-Session-Id", null, 2, null);
        ResponseBody responseBodyBody = response.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (strString == null) {
            strString = "";
        }
        return new Companion.RawResponse(iCode, strHeader$default, strString);
    }

    private final List<JsonObject> sseMessages(String body) {
        List out = new ArrayList();
        StringBuilder data = new StringBuilder();
        for (String line : StringsKt.lineSequence(body)) {
            if (StringsKt.isBlank(line)) {
                sseMessages$flush(data, this, out);
            } else if (StringsKt.startsWith$default(line, "data:", false, 2, (Object) null)) {
                data.append(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(line, (CharSequence) "data:")).toString());
            }
        }
        sseMessages$flush(data, this, out);
        return out;
    }

    private static final void sseMessages$flush(StringBuilder data, HttpMcpEndpoint this$0, List<JsonObject> list) {
        Object objM13175constructorimpl;
        if (data.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Json json2 = this$0.json;
                String string = data.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                JsonElement toJsonElement = json2.parseToJsonElement(string);
                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            JsonObject p0 = (JsonObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            if (p0 != null) {
                list.add(p0);
            }
            StringsKt.clear(data);
        }
    }

    private final List<JsonObject> parseMessages(String body) {
        Object objM13175constructorimpl;
        if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) body).toString(), "{", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                HttpMcpEndpoint $this$parseMessages_u24lambda_u2414 = this;
                JsonElement toJsonElement = $this$parseMessages_u24lambda_u2414.json.parseToJsonElement(body);
                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return CollectionsKt.listOfNotNull(Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
        return sseMessages(body);
    }

    private final boolean matchesId(JsonObject $this$matchesId, long id) {
        String contentOrNull;
        Long longOrNull;
        Object obj = $this$matchesId.get("id");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (longOrNull = StringsKt.toLongOrNull(contentOrNull)) == null || longOrNull.longValue() != id) ? false : true;
    }

    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002JZ\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u000e\u001a\u00020!2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%JZ\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001f2\u0006\u0010\u000e\u001a\u00020!2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010)\u001a\u00020\u0005H\u0002JZ\u0010*\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/mibot/core/cap/mcp/HttpMcpEndpoint$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "MAX_TOOL_PAGES", "", "json", "Lkotlinx/serialization/json/Json;", "connect", "Lkotlin/Result;", "Lcom/mibot/core/cap/mcp/HttpMcpEndpoint;", "serverId", ImagesContract.URL, ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "timeoutSec", "clientName", "clientVersion", "protocolVersion", "connect-tZkwj4A", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/Map;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matchesId", "", "Lkotlinx/serialization/json/JsonObject;", "id", "", "listResources", "", "Lcom/mibot/core/cap/mcp/McpResourceDescriptor;", "Lokhttp3/HttpUrl;", "session", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "(Lokhttp3/HttpUrl;Ljava/util/Map;ILokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listPrompts", "Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "parseMessages", ChatSearchUnits.BODY, "postRaw", "Lcom/mibot/core/cap/mcp/HttpMcpEndpoint$Companion$RawResponse;", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/util/Map;ILokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RawResponse", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0412 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:106:0x042a A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x042d  */
        /* JADX WARN: Code duplicated, block: B:109:0x0430 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x0439  */
        /* JADX WARN: Code duplicated, block: B:113:0x043e A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x0442  */
        /* JADX WARN: Code duplicated, block: B:116:0x0445 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x044a  */
        /* JADX WARN: Code duplicated, block: B:120:0x0458 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:121:0x045b  */
        /* JADX WARN: Code duplicated, block: B:123:0x045e A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:124:0x0463  */
        /* JADX WARN: Code duplicated, block: B:135:0x04ff A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:136:0x0500  */
        /* JADX WARN: Code duplicated, block: B:152:0x05f4 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:161:0x06c2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:162:0x06c3  */
        /* JADX WARN: Code duplicated, block: B:165:0x06f2  */
        /* JADX WARN: Code duplicated, block: B:168:0x06f9 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:171:0x06ff A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:174:0x0715 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:181:0x0732 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:183:0x073d A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:185:0x0741 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:186:0x0745  */
        /* JADX WARN: Code duplicated, block: B:188:0x0748 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:198:0x077e A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:200:0x078d A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:201:0x0791  */
        /* JADX WARN: Code duplicated, block: B:203:0x0794 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:205:0x07a0 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:206:0x07a3  */
        /* JADX WARN: Code duplicated, block: B:208:0x07a6 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:211:0x07b3 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:213:0x07c5 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:214:0x07c9  */
        /* JADX WARN: Code duplicated, block: B:216:0x07cc A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:217:0x07df  */
        /* JADX WARN: Code duplicated, block: B:220:0x07ee  */
        /* JADX WARN: Code duplicated, block: B:223:0x07fa A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:224:0x07fe  */
        /* JADX WARN: Code duplicated, block: B:226:0x0801 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:234:0x081a  */
        /* JADX WARN: Code duplicated, block: B:237:0x0823  */
        /* JADX WARN: Code duplicated, block: B:243:0x0855 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:244:0x0858  */
        /* JADX WARN: Code duplicated, block: B:247:0x085c A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:248:0x0865  */
        /* JADX WARN: Code duplicated, block: B:260:0x08ab A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:261:0x08ac  */
        /* JADX WARN: Code duplicated, block: B:286:0x0991  */
        /* JADX WARN: Code duplicated, block: B:291:0x09b6  */
        /* JADX WARN: Code duplicated, block: B:295:0x09c6  */
        /* JADX WARN: Code duplicated, block: B:301:0x0a08 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:302:0x0a09  */
        /* JADX WARN: Code duplicated, block: B:317:0x0a63 A[Catch: all -> 0x09c1, TRY_ENTER, TRY_LEAVE, TryCatch #20 {all -> 0x09c1, blocks: (B:292:0x09b8, B:296:0x09c9, B:298:0x09ce, B:317:0x0a63), top: B:377:0x09b8 }] */
        /* JADX WARN: Code duplicated, block: B:324:0x0ab5  */
        /* JADX WARN: Code duplicated, block: B:327:0x0ac5 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:329:0x0ad5 A[Catch: all -> 0x0b02, TryCatch #21 {all -> 0x0b02, blocks: (B:163:0x06e4, B:171:0x06ff, B:172:0x070f, B:174:0x0715, B:179:0x072e, B:181:0x0732, B:183:0x073d, B:185:0x0741, B:188:0x0748, B:190:0x0752, B:192:0x0758, B:196:0x0761, B:197:0x077d, B:198:0x077e, B:200:0x078d, B:203:0x0794, B:205:0x07a0, B:208:0x07a6, B:209:0x07ad, B:211:0x07b3, B:213:0x07c5, B:216:0x07cc, B:219:0x07e7, B:221:0x07f0, B:223:0x07fa, B:226:0x0801, B:228:0x0807, B:235:0x081b, B:241:0x084b, B:243:0x0855, B:247:0x085c, B:249:0x0866, B:251:0x086b, B:253:0x087d, B:255:0x0881, B:257:0x088c, B:287:0x0999, B:325:0x0abb, B:326:0x0ac4, B:327:0x0ac5, B:328:0x0ad4, B:329:0x0ad5, B:330:0x0b01), top: B:378:0x06e4 }] */
        /* JADX WARN: Code duplicated, block: B:335:0x0b0f  */
        /* JADX WARN: Code duplicated, block: B:338:0x0b27 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:340:0x0b3f A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:353:0x0bc2  */
        /* JADX WARN: Code duplicated, block: B:381:0x086b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:389:0x09ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:397:0x072d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:402:0x039a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x036c A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0382 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x039f A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x03a9 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x03ad A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x03b1  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:80:0x03b4 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:90:0x03ea A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:92:0x03f9 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x03fd  */
        /* JADX WARN: Code duplicated, block: B:95:0x0400 A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x040b A[Catch: all -> 0x0b6c, TryCatch #8 {all -> 0x0b6c, blocks: (B:150:0x05ee, B:152:0x05f4, B:155:0x05fa, B:156:0x05fb, B:149:0x05e4, B:55:0x0355, B:63:0x036c, B:64:0x037c, B:66:0x0382, B:71:0x039b, B:73:0x039f, B:75:0x03a9, B:77:0x03ad, B:80:0x03b4, B:82:0x03be, B:84:0x03c4, B:88:0x03cd, B:89:0x03e9, B:90:0x03ea, B:92:0x03f9, B:95:0x0400, B:97:0x040b, B:100:0x0412, B:104:0x041a, B:106:0x042a, B:109:0x0430, B:111:0x043a, B:113:0x043e, B:116:0x0445, B:118:0x044b, B:120:0x0458, B:123:0x045e, B:125:0x0464, B:336:0x0b1d, B:337:0x0b26, B:338:0x0b27, B:339:0x0b3e, B:340:0x0b3f, B:341:0x0b6b, B:51:0x02ba, B:344:0x0b72, B:345:0x0b8e, B:346:0x0b8f, B:347:0x0ba6), top: B:362:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x040f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 31, insn: 0x0b6f: MOVE (r15 I:??[OBJECT, ARRAY]) = (r31 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:343:0x0b6d */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x06c3 -> B:378:0x06e4). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: connect-tZkwj4A, reason: not valid java name */
        public final Object m8673connecttZkwj4A(String str, String str2, OkHttpClient okHttpClient, Map<String, String> map, int i, final String str3, final String str4, final String str5, Continuation<? super Result<HttpMcpEndpoint>> continuation) {
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$1;
            Continuation<? super Result<HttpMcpEndpoint>> continuation2;
            Object obj;
            Object objM13175constructorimpl;
            Throwable thM13178exceptionOrNullimpl;
            int i2;
            AtomicLong atomicLong;
            Object obj2;
            String str6;
            String str7;
            String str8;
            Object obj3;
            Object obj4;
            Object obj5;
            boolean z;
            Object objPostRaw$default;
            HttpUrl httpUrl;
            Companion companion;
            String str9;
            Map<String, String> map2;
            int i3;
            String str10;
            OkHttpClient okHttpClient2;
            long j;
            RawResponse rawResponse;
            int code;
            Iterator<T> it;
            Object next;
            JsonObject jsonObject;
            Object obj6;
            JsonElement jsonElement;
            Object obj7;
            Object obj8;
            Object obj9;
            JsonObject jsonObject2;
            JsonObject jsonObject3;
            Object obj10;
            JsonPrimitive jsonPrimitive;
            String str11;
            String sessionId;
            Object obj11;
            JsonObject jsonObject4;
            JsonElement jsonElement2;
            JsonPrimitive jsonPrimitive2;
            String contentOrNull;
            String str12;
            Object obj12;
            JsonPrimitive jsonPrimitive3;
            String contentOrNull2;
            String str13;
            String str14;
            String str15;
            String str16;
            String str17;
            Object obj13;
            JsonObject jsonObject5;
            String str18;
            Object obj14;
            Object obj15;
            String str19;
            String str20;
            Object obj16;
            String str21;
            String str22;
            Companion companion2;
            int i4;
            int i5;
            String str23;
            HttpUrl httpUrl2;
            Map<String, String> map3;
            AtomicLong atomicLong2;
            String str24;
            OkHttpClient okHttpClient3;
            AtomicLong atomicLong3;
            HttpUrl httpUrl3;
            Companion companion3;
            int i6;
            String str25;
            OkHttpClient okHttpClient4;
            Map<String, String> map4;
            Object objPostRaw;
            String contentOrNull3;
            JsonObject jsonObject6;
            JsonElement jsonElement3;
            JsonPrimitive jsonPrimitive4;
            String contentOrNull4;
            Object objM13175constructorimpl2;
            Throwable thM13178exceptionOrNullimpl2;
            Continuation<? super Result<HttpMcpEndpoint>> continuation3;
            Object obj17;
            int i7;
            int i8;
            String str26;
            String str27;
            AtomicLong atomicLong4;
            Companion companion4;
            OkHttpClient okHttpClient5;
            String str28;
            List arrayList;
            Map<String, String> map5;
            final Ref.ObjectRef objectRef;
            JsonObject jsonObject7;
            String str29;
            int i9;
            String str30;
            HttpUrl httpUrl4;
            long jIncrementAndGet;
            List list;
            String str31;
            String str32;
            String str33;
            String str34;
            String str35;
            AtomicLong atomicLong5;
            String str36;
            Ref.ObjectRef objectRef2;
            int i10;
            int i11;
            JsonObject jsonObject8;
            Object objPostRaw2;
            Object obj18;
            int i12;
            Object obj19;
            String str37;
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$2;
            AtomicLong atomicLong6;
            String str38;
            String str39;
            Companion companion5;
            HttpUrl httpUrl5;
            long j2;
            Object obj20;
            String str40;
            int i13;
            RawResponse rawResponse2;
            String str41;
            int code2;
            String str42;
            Iterator<T> it2;
            Object next2;
            JsonObject jsonObject9;
            JsonElement jsonElement4;
            Object obj21;
            Object obj22;
            Object obj23;
            JsonObject jsonObject10;
            Object obj24;
            Iterable<JsonElement> iterable;
            Object obj25;
            Object obj26;
            JsonPrimitive jsonPrimitive5;
            T t;
            Object obj27;
            Map map6;
            Map map7;
            JsonElement jsonElement5;
            Object obj28;
            Map<String, String> map8;
            OkHttpClient okHttpClient6;
            String str43;
            Companion companion6;
            Map map9;
            List list2;
            String str44;
            HttpUrl httpUrl6;
            String str45;
            int i14;
            AtomicLong atomicLong7;
            int i15;
            String str46;
            String str47;
            int i16;
            Object objListResources;
            Object obj29;
            String str48;
            int i17;
            List listEmptyList;
            Object obj30;
            HttpUrl httpUrl7;
            Map<String, String> map10;
            OkHttpClient okHttpClient7;
            String str49;
            AtomicLong atomicLong8;
            String contentOrNull5;
            int i18;
            JsonObject jsonObject11;
            JsonObject jsonObject12;
            JsonElement jsonElement6;
            JsonPrimitive jsonPrimitive6;
            String contentOrNull6;
            Object obj31;
            String str50;
            HttpUrl httpUrl8;
            JsonElement jsonElement7;
            HttpUrl httpUrl9;
            String str51;
            int i19;
            OkHttpClient okHttpClient8;
            List list3;
            Object objListPrompts;
            Object obj32;
            List list4;
            String str52;
            String str53;
            String str54;
            AtomicLong atomicLong9;
            Map<String, String> map11;
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$3;
            List list5;
            List listEmptyList2;
            HttpUrl httpUrl10;
            int i20;
            String str55;
            HttpUrl httpUrl11;
            List listEmptyList3;
            int i21;
            List list6;
            Continuation<? super Result<HttpMcpEndpoint>> continuation4 = continuation;
            if (continuation4 instanceof HttpMcpEndpoint$Companion$connect$1) {
                httpMcpEndpoint$Companion$connect$1 = (HttpMcpEndpoint$Companion$connect$1) continuation4;
                if ((httpMcpEndpoint$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    httpMcpEndpoint$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    httpMcpEndpoint$Companion$connect$1 = new HttpMcpEndpoint$Companion$connect$1(this, continuation4);
                }
            } else {
                httpMcpEndpoint$Companion$connect$1 = new HttpMcpEndpoint$Companion$connect$1(this, continuation4);
            }
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$1;
            Object obj33 = httpMcpEndpoint$Companion$connect$4.result;
            String str56 = "JSON-RPC error";
            String str57 = "id";
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        switch (httpMcpEndpoint$Companion$connect$4.label) {
                            case 0:
                                ResultKt.throwOnFailure(obj33);
                                try {
                                    Result.Companion companion7 = Result.INSTANCE;
                                    Companion companion8 = this;
                                    i2 = 0;
                                    HttpUrl httpUrl12 = HttpUrl.INSTANCE.parse(str2);
                                    if (httpUrl12 == null) {
                                        throw new McpClientException("invalid MCP server URL", null, 2, null);
                                    }
                                    if (!(1 <= i && i < 601)) {
                                        throw new IllegalArgumentException("timeoutSec must be 1..600".toString());
                                    }
                                    atomicLong = new AtomicLong(0L);
                                    long jIncrementAndGet2 = atomicLong.incrementAndGet();
                                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                    obj2 = obj33;
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet2));
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "method", "initialize");
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "params", new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj34) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$4$lambda$3(str5, str3, str4, (JsonObjectBuilder) obj34);
                                        }
                                    });
                                    String string = jsonObjectBuilder.build().toString();
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = str5;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = companion8;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = atomicLong;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = httpUrl12;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i;
                                    httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet2;
                                    httpMcpEndpoint$Companion$connect$4.label = 1;
                                    str6 = "jsonrpc";
                                    str7 = "2.0";
                                    str8 = "params";
                                    obj3 = "error";
                                    obj4 = "result";
                                    obj5 = coroutine_suspended;
                                    z = true;
                                    objPostRaw$default = postRaw$default(companion8, httpUrl12, string, map, i, okHttpClient, null, null, httpMcpEndpoint$Companion$connect$4, 96, null);
                                    if (objPostRaw$default == obj5) {
                                        return obj5;
                                    }
                                    httpUrl = httpUrl12;
                                    companion = companion8;
                                    str9 = str5;
                                    map2 = map;
                                    i3 = i;
                                    str10 = str;
                                    okHttpClient2 = okHttpClient;
                                    j = jIncrementAndGet2;
                                    rawResponse = (RawResponse) objPostRaw$default;
                                    code = rawResponse.getCode();
                                    if ((200 <= code || code >= 300) ? false : z) {
                                        throw new McpClientException("MCP initialize returned HTTP " + rawResponse.getCode(), null, 2, null);
                                    }
                                    it = companion.parseMessages(rawResponse.getBody()).iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = it.next();
                                        } else {
                                            next = null;
                                        }
                                        jsonObject = (JsonObject) next;
                                        if (jsonObject != null) {
                                            throw new McpClientException("MCP initialize returned no response", null, 2, null);
                                        }
                                        obj6 = obj3;
                                        jsonElement = (JsonElement) jsonObject.get(obj6);
                                        if (jsonElement != null) {
                                            if (jsonElement instanceof JsonObject) {
                                                jsonObject6 = (JsonObject) jsonElement;
                                            } else {
                                                jsonObject6 = null;
                                            }
                                            if (jsonObject6 != null && (jsonElement3 = (JsonElement) jsonObject6.get((Object) "message")) != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive4)) != null) {
                                                str56 = contentOrNull4;
                                            }
                                            throw new McpClientException("MCP initialize rejected: " + str56, null, 2, null);
                                        }
                                        obj7 = obj5;
                                        obj8 = obj4;
                                        obj9 = jsonObject.get(obj8);
                                        if (obj9 instanceof JsonObject) {
                                            jsonObject2 = (JsonObject) obj9;
                                        } else {
                                            jsonObject2 = null;
                                        }
                                        if (jsonObject2 != null) {
                                            throw new McpClientException("MCP initialize returned no result", null, 2, null);
                                        }
                                        jsonObject3 = jsonObject2;
                                        obj10 = jsonObject3.get("protocolVersion");
                                        if (obj10 instanceof JsonPrimitive) {
                                            jsonPrimitive = (JsonPrimitive) obj10;
                                        } else {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive != null && (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                                            str9 = contentOrNull3;
                                        }
                                        str11 = str9;
                                        sessionId = rawResponse.getSessionId();
                                        obj11 = jsonObject3.get("serverInfo");
                                        if (obj11 instanceof JsonObject) {
                                            jsonObject4 = (JsonObject) obj11;
                                        } else {
                                            jsonObject4 = null;
                                        }
                                        if (jsonObject4 != null) {
                                            jsonElement2 = (JsonElement) jsonObject4.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                                        } else {
                                            jsonElement2 = null;
                                        }
                                        if (jsonElement2 instanceof JsonPrimitive) {
                                            jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                                        } else {
                                            jsonPrimitive2 = null;
                                        }
                                        if (jsonPrimitive2 != null) {
                                            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                                        } else {
                                            contentOrNull = null;
                                        }
                                        str12 = contentOrNull;
                                        obj12 = jsonObject3.get("instructions");
                                        if (obj12 instanceof JsonPrimitive) {
                                            jsonPrimitive3 = (JsonPrimitive) obj12;
                                        } else {
                                            jsonPrimitive3 = null;
                                        }
                                        if (jsonPrimitive3 != null) {
                                            contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3);
                                        } else {
                                            contentOrNull2 = null;
                                        }
                                        str13 = contentOrNull2;
                                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                                        str14 = str6;
                                        str15 = str7;
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, str14, str15);
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, "method", "notifications/initialized");
                                        str16 = str8;
                                        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder2, str16, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj34) {
                                                return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$7$lambda$6((JsonObjectBuilder) obj34);
                                            }
                                        });
                                        JsonObject jsonObjectBuild = jsonObjectBuilder2.build();
                                        try {
                                            Result.Companion companion9 = Result.INSTANCE;
                                            str18 = str16;
                                            Companion companion10 = companion;
                                            try {
                                                String string2 = jsonObjectBuild.toString();
                                                httpMcpEndpoint$Companion$connect$4.L$0 = str10;
                                                httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient2;
                                                httpMcpEndpoint$Companion$connect$4.L$2 = map2;
                                                httpMcpEndpoint$Companion$connect$4.L$3 = companion;
                                                httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong;
                                                httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl;
                                                httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject3;
                                                httpMcpEndpoint$Companion$connect$4.L$7 = str11;
                                                httpMcpEndpoint$Companion$connect$4.L$8 = sessionId;
                                                httpMcpEndpoint$Companion$connect$4.L$9 = str12;
                                                httpMcpEndpoint$Companion$connect$4.L$10 = str13;
                                                httpMcpEndpoint$Companion$connect$4.I$0 = i3;
                                                atomicLong3 = atomicLong;
                                                try {
                                                    httpMcpEndpoint$Companion$connect$4.label = 2;
                                                    HttpUrl httpUrl13 = httpUrl;
                                                    httpUrl3 = httpUrl;
                                                    companion3 = companion;
                                                    jsonObject5 = jsonObject3;
                                                    str17 = str13;
                                                    str22 = str14;
                                                    obj16 = r19;
                                                    int i22 = i3;
                                                    i6 = i3;
                                                    obj13 = obj8;
                                                    obj15 = obj6;
                                                    str19 = str15;
                                                    str20 = "method";
                                                    str21 = str12;
                                                    str25 = str10;
                                                    okHttpClient4 = okHttpClient2;
                                                    map4 = map2;
                                                    try {
                                                        objPostRaw = companion10.postRaw(httpUrl13, string2, map2, i22, okHttpClient2, sessionId, str11, httpMcpEndpoint$Companion$connect$4);
                                                        obj14 = obj7;
                                                        if (objPostRaw == obj14) {
                                                            return obj14;
                                                        }
                                                        companion2 = companion3;
                                                        i4 = i2;
                                                        i5 = i6;
                                                        str23 = sessionId;
                                                        httpUrl2 = httpUrl3;
                                                        map3 = map4;
                                                        atomicLong2 = atomicLong3;
                                                        str24 = str25;
                                                        okHttpClient3 = okHttpClient4;
                                                        try {
                                                            objM13175constructorimpl2 = Result.m13175constructorimpl((RawResponse) objPostRaw);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            Result.Companion companion11 = Result.INSTANCE;
                                                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                        }
                                                        thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                                        if (thM13178exceptionOrNullimpl2 != null && (thM13178exceptionOrNullimpl2 instanceof CancellationException)) {
                                                            throw thM13178exceptionOrNullimpl2;
                                                        }
                                                        continuation3 = continuation;
                                                        obj17 = obj14;
                                                        i7 = 0;
                                                        i8 = i5;
                                                        str26 = str23;
                                                        str27 = str17;
                                                        atomicLong4 = atomicLong2;
                                                        companion4 = companion2;
                                                        okHttpClient5 = okHttpClient3;
                                                        str28 = str24;
                                                        arrayList = new ArrayList();
                                                        map5 = map3;
                                                        objectRef = new Ref.ObjectRef();
                                                        jsonObject7 = jsonObject5;
                                                        str29 = str11;
                                                        i9 = i4;
                                                        str30 = str21;
                                                        httpUrl4 = httpUrl2;
                                                        try {
                                                            jIncrementAndGet = atomicLong4.incrementAndGet();
                                                            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                                                            list = arrayList;
                                                            JsonElementBuildersKt.put(jsonObjectBuilder3, str22, str19);
                                                            str31 = str19;
                                                            str32 = str22;
                                                            str33 = str57;
                                                            JsonElementBuildersKt.put(jsonObjectBuilder3, str33, Boxing.boxLong(jIncrementAndGet));
                                                            JsonElementBuildersKt.put(jsonObjectBuilder3, str20, "tools/list");
                                                            str34 = str20;
                                                            str35 = str18;
                                                            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder3, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj34) {
                                                                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj34);
                                                                }
                                                            });
                                                            String string3 = jsonObjectBuilder3.build().toString();
                                                            httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                                            httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                                            httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                                            httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                                            atomicLong5 = atomicLong4;
                                                            httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                                            httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                                            httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                                            httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                                            httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                                            httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                                            httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                                            str36 = str30;
                                                            httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                                            httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                                            objectRef2 = objectRef;
                                                            i10 = i8;
                                                            httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                                            int i23 = i7;
                                                            httpMcpEndpoint$Companion$connect$4.I$1 = i23;
                                                            i11 = i23;
                                                            jsonObject8 = jsonObject7;
                                                            httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                                            httpMcpEndpoint$Companion$connect$4.label = 3;
                                                            objPostRaw2 = companion4.postRaw(httpUrl4, string3, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                                            obj18 = obj17;
                                                            if (objPostRaw2 == obj18) {
                                                                return obj18;
                                                            }
                                                            try {
                                                                i12 = i10;
                                                                obj19 = obj18;
                                                                str37 = str26;
                                                                str18 = str35;
                                                                httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                                                str57 = str33;
                                                                jsonObject7 = jsonObject8;
                                                                objectRef = objectRef2;
                                                                atomicLong6 = atomicLong5;
                                                                str38 = str28;
                                                                str39 = str27;
                                                                arrayList = list;
                                                                companion5 = companion4;
                                                                httpUrl5 = httpUrl4;
                                                                j2 = jIncrementAndGet;
                                                                Continuation<? super Result<HttpMcpEndpoint>> continuation5 = continuation3;
                                                                obj20 = objPostRaw2;
                                                                str40 = str36;
                                                                i13 = i9;
                                                                continuation2 = continuation5;
                                                                rawResponse2 = (RawResponse) obj20;
                                                                str41 = str39;
                                                                code2 = rawResponse2.getCode();
                                                                str42 = str40;
                                                                if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                                                }
                                                                it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                                                do {
                                                                    if (it2.hasNext()) {
                                                                        next2 = it2.next();
                                                                    } else {
                                                                        next2 = null;
                                                                    }
                                                                    jsonObject9 = (JsonObject) next2;
                                                                    if (jsonObject9 == null) {
                                                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                                                    }
                                                                    Object obj34 = obj15;
                                                                    jsonElement4 = (JsonElement) jsonObject9.get(obj34);
                                                                    if (jsonElement4 != null) {
                                                                        if (jsonElement4 instanceof JsonObject) {
                                                                            jsonObject12 = (JsonObject) jsonElement4;
                                                                        } else {
                                                                            jsonObject12 = null;
                                                                        }
                                                                        if (jsonObject12 != null && (jsonElement6 = (JsonElement) jsonObject12.get(obj16)) != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (contentOrNull6 = JsonElementKt.getContentOrNull(jsonPrimitive6)) != null) {
                                                                            str56 = contentOrNull6;
                                                                        }
                                                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                                                    }
                                                                    obj21 = obj16;
                                                                    obj22 = obj13;
                                                                    obj23 = jsonObject9.get(obj22);
                                                                    if (obj23 instanceof JsonObject) {
                                                                        jsonObject10 = (JsonObject) obj23;
                                                                    } else {
                                                                        jsonObject10 = null;
                                                                    }
                                                                    if (jsonObject10 == null) {
                                                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                                                    }
                                                                    obj24 = jsonObject10.get((Object) "tools");
                                                                    obj13 = obj22;
                                                                    if (obj24 instanceof JsonArray) {
                                                                        iterable = (JsonArray) obj24;
                                                                    } else {
                                                                        iterable = null;
                                                                    }
                                                                    if (iterable != null) {
                                                                        i18 = 0;
                                                                        for (JsonElement jsonElement8 : iterable) {
                                                                            int i24 = i18;
                                                                            if (jsonElement8 instanceof JsonObject) {
                                                                                jsonObject11 = (JsonObject) jsonElement8;
                                                                            } else {
                                                                                jsonObject11 = null;
                                                                            }
                                                                            if (jsonObject11 != null) {
                                                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                                                Unit unit = Unit.INSTANCE;
                                                                            }
                                                                            i18 = i24;
                                                                            obj21 = obj21;
                                                                        }
                                                                        obj25 = obj21;
                                                                        Unit unit2 = Unit.INSTANCE;
                                                                    } else {
                                                                        obj25 = obj21;
                                                                    }
                                                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                                                    if (obj26 instanceof JsonPrimitive) {
                                                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                                                    } else {
                                                                        jsonPrimitive5 = null;
                                                                    }
                                                                    if (jsonPrimitive5 != null || (contentOrNull5 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null) {
                                                                        t = 0;
                                                                    } else if (!StringsKt.isBlank(contentOrNull5) ? z : false) {
                                                                        t = contentOrNull5;
                                                                    } else {
                                                                        t = 0;
                                                                    }
                                                                    objectRef.element = t;
                                                                    int i25 = i11 + 1;
                                                                    if (objectRef.element != 0 || i25 >= 20) {
                                                                        obj27 = jsonObject7.get("capabilities");
                                                                        if (obj27 instanceof JsonObject) {
                                                                            map6 = (JsonObject) obj27;
                                                                        } else {
                                                                            map6 = null;
                                                                        }
                                                                        map7 = map6;
                                                                        if (map7 != null) {
                                                                            jsonElement5 = (JsonElement) map7.get("resources");
                                                                        } else {
                                                                            jsonElement5 = null;
                                                                        }
                                                                        if (jsonElement5 instanceof JsonObject) {
                                                                            try {
                                                                                try {
                                                                                    httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                                                                    httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                                                                    try {
                                                                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                                                                        try {
                                                                                            httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                                                                            httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                                                                            httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                                                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                                                            i16 = i12;
                                                                                            try {
                                                                                                httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                                                                                httpMcpEndpoint$Companion$connect$2.label = 4;
                                                                                                objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                                                                                obj29 = obj19;
                                                                                                if (objListResources == obj29) {
                                                                                                    return obj29;
                                                                                                }
                                                                                                coroutine_suspended = obj29;
                                                                                                map8 = map5;
                                                                                                okHttpClient6 = okHttpClient5;
                                                                                                companion6 = companion5;
                                                                                                map9 = map7;
                                                                                                list2 = arrayList;
                                                                                                httpUrl6 = httpUrl5;
                                                                                                str45 = str37;
                                                                                                atomicLong7 = atomicLong6;
                                                                                                continuation4 = continuation2;
                                                                                                i15 = i13;
                                                                                                obj33 = objListResources;
                                                                                                str48 = str38;
                                                                                                str44 = str29;
                                                                                                i14 = i16;
                                                                                                httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                                                str46 = str42;
                                                                                                str47 = str41;
                                                                                                try {
                                                                                                    try {
                                                                                                        listEmptyList = (List) obj33;
                                                                                                        httpUrl8 = httpUrl6;
                                                                                                        companion5 = companion6;
                                                                                                        obj31 = coroutine_suspended;
                                                                                                        str50 = str48;
                                                                                                        continuation2 = continuation4;
                                                                                                        map7 = map9;
                                                                                                    } catch (Throwable th2) {
                                                                                                        th = th2;
                                                                                                        continuation2 = continuation4;
                                                                                                        obj33 = obj2;
                                                                                                    }
                                                                                                } catch (CancellationException e) {
                                                                                                    throw e;
                                                                                                } catch (Exception e2) {
                                                                                                    obj28 = coroutine_suspended;
                                                                                                    str43 = str48;
                                                                                                    obj33 = obj2;
                                                                                                    continuation2 = continuation4;
                                                                                                    obj31 = obj28;
                                                                                                    obj2 = obj33;
                                                                                                    str50 = str43;
                                                                                                    listEmptyList = CollectionsKt.emptyList();
                                                                                                    map7 = map9;
                                                                                                    httpUrl8 = httpUrl6;
                                                                                                    companion5 = companion6;
                                                                                                }
                                                                                                i17 = i15;
                                                                                                atomicLong8 = atomicLong7;
                                                                                                map10 = map8;
                                                                                                okHttpClient7 = okHttpClient6;
                                                                                                str49 = str50;
                                                                                                httpUrl7 = httpUrl8;
                                                                                                obj30 = obj31;
                                                                                            } catch (Exception e3) {
                                                                                                obj28 = obj19;
                                                                                                map8 = map5;
                                                                                                okHttpClient6 = okHttpClient5;
                                                                                                str43 = str38;
                                                                                                companion6 = companion5;
                                                                                                map9 = map7;
                                                                                                list2 = arrayList;
                                                                                                str44 = str29;
                                                                                                httpUrl6 = httpUrl5;
                                                                                                str45 = str37;
                                                                                                i14 = i16;
                                                                                                atomicLong7 = atomicLong6;
                                                                                                i15 = i13;
                                                                                                obj33 = obj2;
                                                                                                httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                                                str46 = str42;
                                                                                                str47 = str41;
                                                                                                obj31 = obj28;
                                                                                                obj2 = obj33;
                                                                                                str50 = str43;
                                                                                                listEmptyList = CollectionsKt.emptyList();
                                                                                                map7 = map9;
                                                                                                httpUrl8 = httpUrl6;
                                                                                                companion5 = companion6;
                                                                                                i17 = i15;
                                                                                                atomicLong8 = atomicLong7;
                                                                                                map10 = map8;
                                                                                                okHttpClient7 = okHttpClient6;
                                                                                                str49 = str50;
                                                                                                httpUrl7 = httpUrl8;
                                                                                                obj30 = obj31;
                                                                                                if (map7 != null) {
                                                                                                    try {
                                                                                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                                                                                    } catch (Throwable th3) {
                                                                                                        th = th3;
                                                                                                        obj33 = obj2;
                                                                                                    }
                                                                                                } else {
                                                                                                    jsonElement7 = null;
                                                                                                }
                                                                                                if (jsonElement7 instanceof JsonObject) {
                                                                                                    try {
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                                                                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                                                                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                                                                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                                                                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                                                                                        obj32 = obj30;
                                                                                                        if (objListPrompts == obj32) {
                                                                                                            return obj32;
                                                                                                        }
                                                                                                        httpUrl9 = httpUrl7;
                                                                                                        str51 = str49;
                                                                                                        i19 = i17;
                                                                                                        continuation4 = continuation2;
                                                                                                        okHttpClient8 = okHttpClient7;
                                                                                                        list3 = listEmptyList;
                                                                                                        obj33 = objListPrompts;
                                                                                                        try {
                                                                                                            listEmptyList3 = (List) obj33;
                                                                                                            i21 = i19;
                                                                                                            httpUrl11 = httpUrl9;
                                                                                                            str49 = str51;
                                                                                                            list6 = list3;
                                                                                                            okHttpClient7 = okHttpClient8;
                                                                                                        } catch (CancellationException e4) {
                                                                                                            throw e4;
                                                                                                        } catch (Exception e5) {
                                                                                                            continuation2 = continuation4;
                                                                                                            obj33 = obj2;
                                                                                                            httpUrl11 = httpUrl9;
                                                                                                            obj2 = obj33;
                                                                                                            continuation4 = continuation2;
                                                                                                            listEmptyList3 = CollectionsKt.emptyList();
                                                                                                            i21 = i19;
                                                                                                            list6 = list3;
                                                                                                            okHttpClient7 = okHttpClient8;
                                                                                                            str49 = str51;
                                                                                                        }
                                                                                                        httpUrl10 = httpUrl11;
                                                                                                        list4 = list2;
                                                                                                        str52 = str47;
                                                                                                        str55 = str46;
                                                                                                        str53 = str45;
                                                                                                        str54 = str44;
                                                                                                        list5 = list6;
                                                                                                        atomicLong9 = atomicLong8;
                                                                                                        map11 = map10;
                                                                                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                                                        listEmptyList2 = listEmptyList3;
                                                                                                        i20 = i14;
                                                                                                    } catch (CancellationException e6) {
                                                                                                        throw e6;
                                                                                                    } catch (Exception e7) {
                                                                                                        httpUrl9 = httpUrl7;
                                                                                                        str51 = str49;
                                                                                                        i19 = i17;
                                                                                                        okHttpClient8 = okHttpClient7;
                                                                                                        list3 = listEmptyList;
                                                                                                        obj33 = obj2;
                                                                                                        httpUrl11 = httpUrl9;
                                                                                                        obj2 = obj33;
                                                                                                        continuation4 = continuation2;
                                                                                                        listEmptyList3 = CollectionsKt.emptyList();
                                                                                                        i21 = i19;
                                                                                                        list6 = list3;
                                                                                                        okHttpClient7 = okHttpClient8;
                                                                                                        str49 = str51;
                                                                                                        httpUrl10 = httpUrl11;
                                                                                                        list4 = list2;
                                                                                                        str52 = str47;
                                                                                                        str55 = str46;
                                                                                                        str53 = str45;
                                                                                                        str54 = str44;
                                                                                                        list5 = list6;
                                                                                                        atomicLong9 = atomicLong8;
                                                                                                        map11 = map10;
                                                                                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                                                        listEmptyList2 = listEmptyList3;
                                                                                                        i20 = i14;
                                                                                                        objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                                                                                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                                                                        if (thM13178exceptionOrNullimpl == null) {
                                                                                                        }
                                                                                                        return objM13175constructorimpl;
                                                                                                    }
                                                                                                } else {
                                                                                                    list4 = list2;
                                                                                                    str52 = str47;
                                                                                                    str53 = str45;
                                                                                                    str54 = str44;
                                                                                                    atomicLong9 = atomicLong8;
                                                                                                    map11 = map10;
                                                                                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                                                    list5 = listEmptyList;
                                                                                                    continuation4 = continuation2;
                                                                                                    listEmptyList2 = CollectionsKt.emptyList();
                                                                                                    httpUrl10 = httpUrl7;
                                                                                                    i20 = i14;
                                                                                                    str55 = str46;
                                                                                                }
                                                                                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                                                                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                                                                if (thM13178exceptionOrNullimpl == null) {
                                                                                                }
                                                                                                return objM13175constructorimpl;
                                                                                            }
                                                                                        } catch (Exception e8) {
                                                                                            obj28 = obj19;
                                                                                            map8 = map5;
                                                                                            okHttpClient6 = okHttpClient5;
                                                                                            str43 = str38;
                                                                                            companion6 = companion5;
                                                                                            map9 = map7;
                                                                                            list2 = arrayList;
                                                                                            str44 = str29;
                                                                                            httpUrl6 = httpUrl5;
                                                                                            str45 = str37;
                                                                                            i14 = i12;
                                                                                            atomicLong7 = atomicLong6;
                                                                                            i15 = i13;
                                                                                            obj33 = obj2;
                                                                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                                            str46 = str42;
                                                                                            str47 = str41;
                                                                                        }
                                                                                    } catch (Exception e9) {
                                                                                        obj28 = obj19;
                                                                                        map8 = map5;
                                                                                        okHttpClient6 = okHttpClient5;
                                                                                        str43 = str38;
                                                                                        companion6 = companion5;
                                                                                        map9 = map7;
                                                                                        list2 = arrayList;
                                                                                        str44 = str29;
                                                                                        httpUrl6 = httpUrl5;
                                                                                        str45 = str37;
                                                                                        i14 = i12;
                                                                                        atomicLong7 = atomicLong6;
                                                                                        i15 = i13;
                                                                                        obj33 = obj2;
                                                                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                                        str46 = str42;
                                                                                        str47 = str41;
                                                                                    }
                                                                                } catch (Exception e10) {
                                                                                    obj28 = obj19;
                                                                                    map8 = map5;
                                                                                    okHttpClient6 = okHttpClient5;
                                                                                    str43 = str38;
                                                                                    companion6 = companion5;
                                                                                    map9 = map7;
                                                                                    list2 = arrayList;
                                                                                    str44 = str29;
                                                                                    httpUrl6 = httpUrl5;
                                                                                    str45 = str37;
                                                                                    i14 = i12;
                                                                                    atomicLong7 = atomicLong6;
                                                                                    i15 = i13;
                                                                                    obj33 = obj2;
                                                                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                                    str46 = str42;
                                                                                    str47 = str41;
                                                                                }
                                                                            } catch (CancellationException e11) {
                                                                                throw e11;
                                                                            }
                                                                        } else {
                                                                            Object obj35 = obj19;
                                                                            int i26 = i12;
                                                                            i17 = i13;
                                                                            AtomicLong atomicLong10 = atomicLong6;
                                                                            listEmptyList = CollectionsKt.emptyList();
                                                                            obj30 = obj35;
                                                                            httpUrl7 = httpUrl5;
                                                                            str45 = str37;
                                                                            map10 = map5;
                                                                            okHttpClient7 = okHttpClient5;
                                                                            list2 = arrayList;
                                                                            str49 = str38;
                                                                            str44 = str29;
                                                                            i14 = i26;
                                                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                            atomicLong8 = atomicLong10;
                                                                            str46 = str42;
                                                                            str47 = str41;
                                                                        }
                                                                    } else {
                                                                        httpUrl4 = httpUrl5;
                                                                        str28 = str38;
                                                                        companion4 = companion5;
                                                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                        str26 = str37;
                                                                        continuation3 = continuation2;
                                                                        i9 = i13;
                                                                        str27 = str41;
                                                                        obj15 = obj34;
                                                                        str19 = str31;
                                                                        str20 = str34;
                                                                        obj16 = obj25;
                                                                        obj17 = obj19;
                                                                        i8 = i12;
                                                                        atomicLong4 = atomicLong6;
                                                                        str22 = str32;
                                                                        i7 = i25;
                                                                        str30 = str42;
                                                                        jIncrementAndGet = atomicLong4.incrementAndGet();
                                                                        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                                                                        list = arrayList;
                                                                        JsonElementBuildersKt.put(jsonObjectBuilder4, str22, str19);
                                                                        str31 = str19;
                                                                        str32 = str22;
                                                                        str33 = str57;
                                                                        JsonElementBuildersKt.put(jsonObjectBuilder4, str33, Boxing.boxLong(jIncrementAndGet));
                                                                        JsonElementBuildersKt.put(jsonObjectBuilder4, str20, "tools/list");
                                                                        str34 = str20;
                                                                        str35 = str18;
                                                                        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder4, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj36) {
                                                                                return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj36);
                                                                            }
                                                                        });
                                                                        String string4 = jsonObjectBuilder4.build().toString();
                                                                        httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                                                        httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                                                        httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                                                        atomicLong5 = atomicLong4;
                                                                        httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                                                        httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                                                        httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                                                        httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                                                        httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                                                        httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                                                        httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                                                        str36 = str30;
                                                                        httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                                                        httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                                                        objectRef2 = objectRef;
                                                                        i10 = i8;
                                                                        httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                                                        int i27 = i7;
                                                                        httpMcpEndpoint$Companion$connect$4.I$1 = i27;
                                                                        i11 = i27;
                                                                        jsonObject8 = jsonObject7;
                                                                        httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                                                        httpMcpEndpoint$Companion$connect$4.label = 3;
                                                                        objPostRaw2 = companion4.postRaw(httpUrl4, string4, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                                                        obj18 = obj17;
                                                                        if (objPostRaw2 == obj18) {
                                                                            return obj18;
                                                                        }
                                                                        i12 = i10;
                                                                        obj19 = obj18;
                                                                        str37 = str26;
                                                                        str18 = str35;
                                                                        httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                                                        str57 = str33;
                                                                        jsonObject7 = jsonObject8;
                                                                        objectRef = objectRef2;
                                                                        atomicLong6 = atomicLong5;
                                                                        str38 = str28;
                                                                        str39 = str27;
                                                                        arrayList = list;
                                                                        companion5 = companion4;
                                                                        httpUrl5 = httpUrl4;
                                                                        j2 = jIncrementAndGet;
                                                                        Continuation<? super Result<HttpMcpEndpoint>> continuation6 = continuation3;
                                                                        obj20 = objPostRaw2;
                                                                        str40 = str36;
                                                                        i13 = i9;
                                                                        continuation2 = continuation6;
                                                                        rawResponse2 = (RawResponse) obj20;
                                                                        str41 = str39;
                                                                        code2 = rawResponse2.getCode();
                                                                        str42 = str40;
                                                                        if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                                                            throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                                                        }
                                                                        it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                                                        if (it2.hasNext()) {
                                                                            next2 = it2.next();
                                                                        } else {
                                                                            next2 = null;
                                                                        }
                                                                        jsonObject9 = (JsonObject) next2;
                                                                        if (jsonObject9 == null) {
                                                                            throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                                                        }
                                                                        Object obj36 = obj15;
                                                                        jsonElement4 = (JsonElement) jsonObject9.get(obj36);
                                                                        if (jsonElement4 != null) {
                                                                            if (jsonElement4 instanceof JsonObject) {
                                                                                jsonObject12 = (JsonObject) jsonElement4;
                                                                            } else {
                                                                                jsonObject12 = null;
                                                                            }
                                                                            if (jsonObject12 != null) {
                                                                                str56 = contentOrNull6;
                                                                            }
                                                                            throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                                                        }
                                                                        obj21 = obj16;
                                                                        obj22 = obj13;
                                                                        obj23 = jsonObject9.get(obj22);
                                                                        if (obj23 instanceof JsonObject) {
                                                                            jsonObject10 = (JsonObject) obj23;
                                                                        } else {
                                                                            jsonObject10 = null;
                                                                        }
                                                                        if (jsonObject10 == null) {
                                                                            throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                                                        }
                                                                        obj24 = jsonObject10.get((Object) "tools");
                                                                        obj13 = obj22;
                                                                        if (obj24 instanceof JsonArray) {
                                                                            iterable = (JsonArray) obj24;
                                                                        } else {
                                                                            iterable = null;
                                                                        }
                                                                        if (iterable != null) {
                                                                            i18 = 0;
                                                                            while (r19.hasNext()) {
                                                                                int i28 = i18;
                                                                                if (jsonElement8 instanceof JsonObject) {
                                                                                    jsonObject11 = (JsonObject) jsonElement8;
                                                                                } else {
                                                                                    jsonObject11 = null;
                                                                                }
                                                                                if (jsonObject11 != null) {
                                                                                    arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                                                    Unit unit3 = Unit.INSTANCE;
                                                                                }
                                                                                i18 = i28;
                                                                                obj21 = obj21;
                                                                            }
                                                                            obj25 = obj21;
                                                                            Unit unit4 = Unit.INSTANCE;
                                                                        } else {
                                                                            obj25 = obj21;
                                                                        }
                                                                        obj26 = jsonObject10.get((Object) "nextCursor");
                                                                        if (obj26 instanceof JsonPrimitive) {
                                                                            jsonPrimitive5 = (JsonPrimitive) obj26;
                                                                        } else {
                                                                            jsonPrimitive5 = null;
                                                                        }
                                                                        if (jsonPrimitive5 != null) {
                                                                            t = 0;
                                                                        } else {
                                                                            t = 0;
                                                                        }
                                                                        objectRef.element = t;
                                                                        int i29 = i11 + 1;
                                                                        if (objectRef.element != 0) {
                                                                        }
                                                                        obj27 = jsonObject7.get("capabilities");
                                                                        if (obj27 instanceof JsonObject) {
                                                                            map6 = (JsonObject) obj27;
                                                                        } else {
                                                                            map6 = null;
                                                                        }
                                                                        map7 = map6;
                                                                        if (map7 != null) {
                                                                            jsonElement5 = (JsonElement) map7.get("resources");
                                                                        } else {
                                                                            jsonElement5 = null;
                                                                        }
                                                                        if (jsonElement5 instanceof JsonObject) {
                                                                            httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                                                            httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                                                            httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                                            httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                                                            httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                                                            httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                                                            httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                                                            httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                                                            httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                                                            httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                                                            httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                                                            httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                                            i16 = i12;
                                                                            httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                                                            httpMcpEndpoint$Companion$connect$2.label = 4;
                                                                            objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                                                            obj29 = obj19;
                                                                            if (objListResources == obj29) {
                                                                                return obj29;
                                                                            }
                                                                            coroutine_suspended = obj29;
                                                                            map8 = map5;
                                                                            okHttpClient6 = okHttpClient5;
                                                                            companion6 = companion5;
                                                                            map9 = map7;
                                                                            list2 = arrayList;
                                                                            httpUrl6 = httpUrl5;
                                                                            str45 = str37;
                                                                            atomicLong7 = atomicLong6;
                                                                            continuation4 = continuation2;
                                                                            i15 = i13;
                                                                            obj33 = objListResources;
                                                                            str48 = str38;
                                                                            str44 = str29;
                                                                            i14 = i16;
                                                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                            str46 = str42;
                                                                            str47 = str41;
                                                                            listEmptyList = (List) obj33;
                                                                            httpUrl8 = httpUrl6;
                                                                            companion5 = companion6;
                                                                            obj31 = coroutine_suspended;
                                                                            str50 = str48;
                                                                            continuation2 = continuation4;
                                                                            map7 = map9;
                                                                            i17 = i15;
                                                                            atomicLong8 = atomicLong7;
                                                                            map10 = map8;
                                                                            okHttpClient7 = okHttpClient6;
                                                                            str49 = str50;
                                                                            httpUrl7 = httpUrl8;
                                                                            obj30 = obj31;
                                                                        } else {
                                                                            Object obj37 = obj19;
                                                                            int i210 = i12;
                                                                            i17 = i13;
                                                                            AtomicLong atomicLong11 = atomicLong6;
                                                                            listEmptyList = CollectionsKt.emptyList();
                                                                            obj30 = obj37;
                                                                            httpUrl7 = httpUrl5;
                                                                            str45 = str37;
                                                                            map10 = map5;
                                                                            okHttpClient7 = okHttpClient5;
                                                                            list2 = arrayList;
                                                                            str49 = str38;
                                                                            str44 = str29;
                                                                            i14 = i210;
                                                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                            atomicLong8 = atomicLong11;
                                                                            str46 = str42;
                                                                            str47 = str41;
                                                                        }
                                                                    }
                                                                    if (map7 != null) {
                                                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                                                    } else {
                                                                        jsonElement7 = null;
                                                                    }
                                                                    if (jsonElement7 instanceof JsonObject) {
                                                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                                                        obj32 = obj30;
                                                                        if (objListPrompts == obj32) {
                                                                            return obj32;
                                                                        }
                                                                        httpUrl9 = httpUrl7;
                                                                        str51 = str49;
                                                                        i19 = i17;
                                                                        continuation4 = continuation2;
                                                                        okHttpClient8 = okHttpClient7;
                                                                        list3 = listEmptyList;
                                                                        obj33 = objListPrompts;
                                                                        listEmptyList3 = (List) obj33;
                                                                        i21 = i19;
                                                                        httpUrl11 = httpUrl9;
                                                                        str49 = str51;
                                                                        list6 = list3;
                                                                        okHttpClient7 = okHttpClient8;
                                                                        httpUrl10 = httpUrl11;
                                                                        list4 = list2;
                                                                        str52 = str47;
                                                                        str55 = str46;
                                                                        str53 = str45;
                                                                        str54 = str44;
                                                                        list5 = list6;
                                                                        atomicLong9 = atomicLong8;
                                                                        map11 = map10;
                                                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                        listEmptyList2 = listEmptyList3;
                                                                        i20 = i14;
                                                                    } else {
                                                                        list4 = list2;
                                                                        str52 = str47;
                                                                        str53 = str45;
                                                                        str54 = str44;
                                                                        atomicLong9 = atomicLong8;
                                                                        map11 = map10;
                                                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                        list5 = listEmptyList;
                                                                        continuation4 = continuation2;
                                                                        listEmptyList2 = CollectionsKt.emptyList();
                                                                        httpUrl10 = httpUrl7;
                                                                        i20 = i14;
                                                                        str55 = str46;
                                                                    }
                                                                    try {
                                                                        objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                                                        break;
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        continuation2 = continuation4;
                                                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$3;
                                                                        obj33 = obj2;
                                                                        Result.Companion companion12 = Result.INSTANCE;
                                                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                                    }
                                                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                                    if (thM13178exceptionOrNullimpl == null && (thM13178exceptionOrNullimpl instanceof CancellationException)) {
                                                                        throw thM13178exceptionOrNullimpl;
                                                                    }
                                                                    return objM13175constructorimpl;
                                                                } while (!companion5.matchesId((JsonObject) next2, j2));
                                                                jsonObject9 = (JsonObject) next2;
                                                                if (jsonObject9 == null) {
                                                                    throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                                                }
                                                                Object obj38 = obj15;
                                                                jsonElement4 = (JsonElement) jsonObject9.get(obj38);
                                                                if (jsonElement4 != null) {
                                                                    if (jsonElement4 instanceof JsonObject) {
                                                                        jsonObject12 = (JsonObject) jsonElement4;
                                                                    } else {
                                                                        jsonObject12 = null;
                                                                    }
                                                                    if (jsonObject12 != null) {
                                                                        str56 = contentOrNull6;
                                                                    }
                                                                    throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                                                }
                                                                obj21 = obj16;
                                                                obj22 = obj13;
                                                                obj23 = jsonObject9.get(obj22);
                                                                if (obj23 instanceof JsonObject) {
                                                                    jsonObject10 = (JsonObject) obj23;
                                                                } else {
                                                                    jsonObject10 = null;
                                                                }
                                                                if (jsonObject10 == null) {
                                                                    throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                                                }
                                                                obj24 = jsonObject10.get((Object) "tools");
                                                                obj13 = obj22;
                                                                if (obj24 instanceof JsonArray) {
                                                                    iterable = (JsonArray) obj24;
                                                                } else {
                                                                    iterable = null;
                                                                }
                                                                if (iterable != null) {
                                                                    i18 = 0;
                                                                    while (r19.hasNext()) {
                                                                        int i211 = i18;
                                                                        if (jsonElement8 instanceof JsonObject) {
                                                                            jsonObject11 = (JsonObject) jsonElement8;
                                                                        } else {
                                                                            jsonObject11 = null;
                                                                        }
                                                                        if (jsonObject11 != null) {
                                                                            arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                                            Unit unit5 = Unit.INSTANCE;
                                                                        }
                                                                        i18 = i211;
                                                                        obj21 = obj21;
                                                                    }
                                                                    obj25 = obj21;
                                                                    Unit unit6 = Unit.INSTANCE;
                                                                } else {
                                                                    obj25 = obj21;
                                                                }
                                                                obj26 = jsonObject10.get((Object) "nextCursor");
                                                                if (obj26 instanceof JsonPrimitive) {
                                                                    jsonPrimitive5 = (JsonPrimitive) obj26;
                                                                } else {
                                                                    jsonPrimitive5 = null;
                                                                }
                                                                if (jsonPrimitive5 != null) {
                                                                    t = 0;
                                                                } else {
                                                                    t = 0;
                                                                }
                                                                objectRef.element = t;
                                                                int i212 = i11 + 1;
                                                                if (objectRef.element != 0) {
                                                                }
                                                                obj27 = jsonObject7.get("capabilities");
                                                                if (obj27 instanceof JsonObject) {
                                                                    map6 = (JsonObject) obj27;
                                                                } else {
                                                                    map6 = null;
                                                                }
                                                                map7 = map6;
                                                                if (map7 != null) {
                                                                    jsonElement5 = (JsonElement) map7.get("resources");
                                                                } else {
                                                                    jsonElement5 = null;
                                                                }
                                                                if (jsonElement5 instanceof JsonObject) {
                                                                    httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                                                    httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                                                    httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                                    httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                                                    httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                                                    httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                                                    httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                                                    httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                                                    httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                                                    httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                                                    httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                                                    httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                                                    httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                                    i16 = i12;
                                                                    httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                                                    httpMcpEndpoint$Companion$connect$2.label = 4;
                                                                    objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                                                    obj29 = obj19;
                                                                    if (objListResources == obj29) {
                                                                        return obj29;
                                                                    }
                                                                    coroutine_suspended = obj29;
                                                                    map8 = map5;
                                                                    okHttpClient6 = okHttpClient5;
                                                                    companion6 = companion5;
                                                                    map9 = map7;
                                                                    list2 = arrayList;
                                                                    httpUrl6 = httpUrl5;
                                                                    str45 = str37;
                                                                    atomicLong7 = atomicLong6;
                                                                    continuation4 = continuation2;
                                                                    i15 = i13;
                                                                    obj33 = objListResources;
                                                                    str48 = str38;
                                                                    str44 = str29;
                                                                    i14 = i16;
                                                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                    str46 = str42;
                                                                    str47 = str41;
                                                                    listEmptyList = (List) obj33;
                                                                    httpUrl8 = httpUrl6;
                                                                    companion5 = companion6;
                                                                    obj31 = coroutine_suspended;
                                                                    str50 = str48;
                                                                    continuation2 = continuation4;
                                                                    map7 = map9;
                                                                    i17 = i15;
                                                                    atomicLong8 = atomicLong7;
                                                                    map10 = map8;
                                                                    okHttpClient7 = okHttpClient6;
                                                                    str49 = str50;
                                                                    httpUrl7 = httpUrl8;
                                                                    obj30 = obj31;
                                                                } else {
                                                                    Object obj39 = obj19;
                                                                    int i213 = i12;
                                                                    i17 = i13;
                                                                    AtomicLong atomicLong12 = atomicLong6;
                                                                    listEmptyList = CollectionsKt.emptyList();
                                                                    obj30 = obj39;
                                                                    httpUrl7 = httpUrl5;
                                                                    str45 = str37;
                                                                    map10 = map5;
                                                                    okHttpClient7 = okHttpClient5;
                                                                    list2 = arrayList;
                                                                    str49 = str38;
                                                                    str44 = str29;
                                                                    i14 = i213;
                                                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                    atomicLong8 = atomicLong12;
                                                                    str46 = str42;
                                                                    str47 = str41;
                                                                }
                                                                if (map7 != null) {
                                                                    jsonElement7 = (JsonElement) map7.get("prompts");
                                                                } else {
                                                                    jsonElement7 = null;
                                                                }
                                                                if (jsonElement7 instanceof JsonObject) {
                                                                    httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                                                    httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                                                    httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                                                    httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                                                    httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                                                    httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                                                    httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                                                    httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                                                    httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                                                    httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                                                    httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                                                    httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                                                    httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                                                    httpMcpEndpoint$Companion$connect$4.label = 5;
                                                                    objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                                                    obj32 = obj30;
                                                                    if (objListPrompts == obj32) {
                                                                        return obj32;
                                                                    }
                                                                    httpUrl9 = httpUrl7;
                                                                    str51 = str49;
                                                                    i19 = i17;
                                                                    continuation4 = continuation2;
                                                                    okHttpClient8 = okHttpClient7;
                                                                    list3 = listEmptyList;
                                                                    obj33 = objListPrompts;
                                                                    listEmptyList3 = (List) obj33;
                                                                    i21 = i19;
                                                                    httpUrl11 = httpUrl9;
                                                                    str49 = str51;
                                                                    list6 = list3;
                                                                    okHttpClient7 = okHttpClient8;
                                                                    httpUrl10 = httpUrl11;
                                                                    list4 = list2;
                                                                    str52 = str47;
                                                                    str55 = str46;
                                                                    str53 = str45;
                                                                    str54 = str44;
                                                                    list5 = list6;
                                                                    atomicLong9 = atomicLong8;
                                                                    map11 = map10;
                                                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                    listEmptyList2 = listEmptyList3;
                                                                    i20 = i14;
                                                                } else {
                                                                    list4 = list2;
                                                                    str52 = str47;
                                                                    str53 = str45;
                                                                    str54 = str44;
                                                                    atomicLong9 = atomicLong8;
                                                                    map11 = map10;
                                                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                    list5 = listEmptyList;
                                                                    continuation4 = continuation2;
                                                                    listEmptyList2 = CollectionsKt.emptyList();
                                                                    httpUrl10 = httpUrl7;
                                                                    i20 = i14;
                                                                    str55 = str46;
                                                                }
                                                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                                if (thM13178exceptionOrNullimpl == null) {
                                                                }
                                                                return objM13175constructorimpl;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                obj33 = obj2;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            continuation2 = continuation3;
                                                            obj33 = obj2;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        obj14 = obj7;
                                                        companion2 = companion3;
                                                        i4 = i2;
                                                        i5 = i6;
                                                        str23 = sessionId;
                                                        httpUrl2 = httpUrl3;
                                                        map3 = map4;
                                                        atomicLong2 = atomicLong3;
                                                        str24 = str25;
                                                        okHttpClient3 = okHttpClient4;
                                                        Result.Companion companion13 = Result.INSTANCE;
                                                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                        thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                                        if (thM13178exceptionOrNullimpl2 != null) {
                                                            throw thM13178exceptionOrNullimpl2;
                                                        }
                                                        continuation3 = continuation;
                                                        obj17 = obj14;
                                                        i7 = 0;
                                                        i8 = i5;
                                                        str26 = str23;
                                                        str27 = str17;
                                                        atomicLong4 = atomicLong2;
                                                        companion4 = companion2;
                                                        okHttpClient5 = okHttpClient3;
                                                        str28 = str24;
                                                        arrayList = new ArrayList();
                                                        map5 = map3;
                                                        objectRef = new Ref.ObjectRef();
                                                        jsonObject7 = jsonObject5;
                                                        str29 = str11;
                                                        i9 = i4;
                                                        str30 = str21;
                                                        httpUrl4 = httpUrl2;
                                                        jIncrementAndGet = atomicLong4.incrementAndGet();
                                                        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                                                        list = arrayList;
                                                        JsonElementBuildersKt.put(jsonObjectBuilder5, str22, str19);
                                                        str31 = str19;
                                                        str32 = str22;
                                                        str33 = str57;
                                                        JsonElementBuildersKt.put(jsonObjectBuilder5, str33, Boxing.boxLong(jIncrementAndGet));
                                                        JsonElementBuildersKt.put(jsonObjectBuilder5, str20, "tools/list");
                                                        str34 = str20;
                                                        str35 = str18;
                                                        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder5, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj310) {
                                                                return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj310);
                                                            }
                                                        });
                                                        String string5 = jsonObjectBuilder5.build().toString();
                                                        httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                                        httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                                        httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                                        atomicLong5 = atomicLong4;
                                                        httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                                        httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                                        httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                                        httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                                        httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                                        httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                                        httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                                        str36 = str30;
                                                        httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                                        httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                                        objectRef2 = objectRef;
                                                        i10 = i8;
                                                        httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                                        int i214 = i7;
                                                        httpMcpEndpoint$Companion$connect$4.I$1 = i214;
                                                        i11 = i214;
                                                        jsonObject8 = jsonObject7;
                                                        httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                                        httpMcpEndpoint$Companion$connect$4.label = 3;
                                                        objPostRaw2 = companion4.postRaw(httpUrl4, string5, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                                        obj18 = obj17;
                                                        if (objPostRaw2 == obj18) {
                                                            return obj18;
                                                        }
                                                        i12 = i10;
                                                        obj19 = obj18;
                                                        str37 = str26;
                                                        str18 = str35;
                                                        httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                                        str57 = str33;
                                                        jsonObject7 = jsonObject8;
                                                        objectRef = objectRef2;
                                                        atomicLong6 = atomicLong5;
                                                        str38 = str28;
                                                        str39 = str27;
                                                        arrayList = list;
                                                        companion5 = companion4;
                                                        httpUrl5 = httpUrl4;
                                                        j2 = jIncrementAndGet;
                                                        Continuation<? super Result<HttpMcpEndpoint>> continuation7 = continuation3;
                                                        obj20 = objPostRaw2;
                                                        str40 = str36;
                                                        i13 = i9;
                                                        continuation2 = continuation7;
                                                        rawResponse2 = (RawResponse) obj20;
                                                        str41 = str39;
                                                        code2 = rawResponse2.getCode();
                                                        str42 = str40;
                                                        if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                                            throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                                        }
                                                        it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                                        do {
                                                            if (it2.hasNext()) {
                                                                next2 = it2.next();
                                                            } else {
                                                                next2 = null;
                                                            }
                                                            jsonObject9 = (JsonObject) next2;
                                                            if (jsonObject9 == null) {
                                                                throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                                            }
                                                            Object obj310 = obj15;
                                                            jsonElement4 = (JsonElement) jsonObject9.get(obj310);
                                                            if (jsonElement4 != null) {
                                                                if (jsonElement4 instanceof JsonObject) {
                                                                    jsonObject12 = (JsonObject) jsonElement4;
                                                                } else {
                                                                    jsonObject12 = null;
                                                                }
                                                                if (jsonObject12 != null) {
                                                                    str56 = contentOrNull6;
                                                                }
                                                                throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                                            }
                                                            obj21 = obj16;
                                                            obj22 = obj13;
                                                            obj23 = jsonObject9.get(obj22);
                                                            if (obj23 instanceof JsonObject) {
                                                                jsonObject10 = (JsonObject) obj23;
                                                            } else {
                                                                jsonObject10 = null;
                                                            }
                                                            if (jsonObject10 == null) {
                                                                throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                                            }
                                                            obj24 = jsonObject10.get((Object) "tools");
                                                            obj13 = obj22;
                                                            if (obj24 instanceof JsonArray) {
                                                                iterable = (JsonArray) obj24;
                                                            } else {
                                                                iterable = null;
                                                            }
                                                            if (iterable != null) {
                                                                i18 = 0;
                                                                while (r19.hasNext()) {
                                                                    int i215 = i18;
                                                                    if (jsonElement8 instanceof JsonObject) {
                                                                        jsonObject11 = (JsonObject) jsonElement8;
                                                                    } else {
                                                                        jsonObject11 = null;
                                                                    }
                                                                    if (jsonObject11 != null) {
                                                                        arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                                        Unit unit7 = Unit.INSTANCE;
                                                                    }
                                                                    i18 = i215;
                                                                    obj21 = obj21;
                                                                }
                                                                obj25 = obj21;
                                                                Unit unit8 = Unit.INSTANCE;
                                                            } else {
                                                                obj25 = obj21;
                                                            }
                                                            obj26 = jsonObject10.get((Object) "nextCursor");
                                                            if (obj26 instanceof JsonPrimitive) {
                                                                jsonPrimitive5 = (JsonPrimitive) obj26;
                                                            } else {
                                                                jsonPrimitive5 = null;
                                                            }
                                                            if (jsonPrimitive5 != null) {
                                                                t = 0;
                                                            } else {
                                                                t = 0;
                                                            }
                                                            objectRef.element = t;
                                                            int i216 = i11 + 1;
                                                            if (objectRef.element != 0) {
                                                            }
                                                            obj27 = jsonObject7.get("capabilities");
                                                            if (obj27 instanceof JsonObject) {
                                                                map6 = (JsonObject) obj27;
                                                            } else {
                                                                map6 = null;
                                                            }
                                                            map7 = map6;
                                                            if (map7 != null) {
                                                                jsonElement5 = (JsonElement) map7.get("resources");
                                                            } else {
                                                                jsonElement5 = null;
                                                            }
                                                            if (jsonElement5 instanceof JsonObject) {
                                                                httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                                                httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                                                httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                                httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                                                httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                                                httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                                                httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                                                httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                                                httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                                                httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                                                httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                                                httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                                                httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                                i16 = i12;
                                                                httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                                                httpMcpEndpoint$Companion$connect$2.label = 4;
                                                                objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                                                obj29 = obj19;
                                                                if (objListResources == obj29) {
                                                                    return obj29;
                                                                }
                                                                coroutine_suspended = obj29;
                                                                map8 = map5;
                                                                okHttpClient6 = okHttpClient5;
                                                                companion6 = companion5;
                                                                map9 = map7;
                                                                list2 = arrayList;
                                                                httpUrl6 = httpUrl5;
                                                                str45 = str37;
                                                                atomicLong7 = atomicLong6;
                                                                continuation4 = continuation2;
                                                                i15 = i13;
                                                                obj33 = objListResources;
                                                                str48 = str38;
                                                                str44 = str29;
                                                                i14 = i16;
                                                                httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                str46 = str42;
                                                                str47 = str41;
                                                                listEmptyList = (List) obj33;
                                                                httpUrl8 = httpUrl6;
                                                                companion5 = companion6;
                                                                obj31 = coroutine_suspended;
                                                                str50 = str48;
                                                                continuation2 = continuation4;
                                                                map7 = map9;
                                                                i17 = i15;
                                                                atomicLong8 = atomicLong7;
                                                                map10 = map8;
                                                                okHttpClient7 = okHttpClient6;
                                                                str49 = str50;
                                                                httpUrl7 = httpUrl8;
                                                                obj30 = obj31;
                                                            } else {
                                                                Object obj311 = obj19;
                                                                int i217 = i12;
                                                                i17 = i13;
                                                                AtomicLong atomicLong13 = atomicLong6;
                                                                listEmptyList = CollectionsKt.emptyList();
                                                                obj30 = obj311;
                                                                httpUrl7 = httpUrl5;
                                                                str45 = str37;
                                                                map10 = map5;
                                                                okHttpClient7 = okHttpClient5;
                                                                list2 = arrayList;
                                                                str49 = str38;
                                                                str44 = str29;
                                                                i14 = i217;
                                                                httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                                atomicLong8 = atomicLong13;
                                                                str46 = str42;
                                                                str47 = str41;
                                                            }
                                                            if (map7 != null) {
                                                                jsonElement7 = (JsonElement) map7.get("prompts");
                                                            } else {
                                                                jsonElement7 = null;
                                                            }
                                                            if (jsonElement7 instanceof JsonObject) {
                                                                httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                                                httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                                                httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                                                httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                                                httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                                                httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                                                httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                                                httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                                                httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                                                httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                                                httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                                                httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                                                httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                                                httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                                                httpMcpEndpoint$Companion$connect$4.label = 5;
                                                                objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                                                obj32 = obj30;
                                                                if (objListPrompts == obj32) {
                                                                    return obj32;
                                                                }
                                                                httpUrl9 = httpUrl7;
                                                                str51 = str49;
                                                                i19 = i17;
                                                                continuation4 = continuation2;
                                                                okHttpClient8 = okHttpClient7;
                                                                list3 = listEmptyList;
                                                                obj33 = objListPrompts;
                                                                listEmptyList3 = (List) obj33;
                                                                i21 = i19;
                                                                httpUrl11 = httpUrl9;
                                                                str49 = str51;
                                                                list6 = list3;
                                                                okHttpClient7 = okHttpClient8;
                                                                httpUrl10 = httpUrl11;
                                                                list4 = list2;
                                                                str52 = str47;
                                                                str55 = str46;
                                                                str53 = str45;
                                                                str54 = str44;
                                                                list5 = list6;
                                                                atomicLong9 = atomicLong8;
                                                                map11 = map10;
                                                                httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                listEmptyList2 = listEmptyList3;
                                                                i20 = i14;
                                                            } else {
                                                                list4 = list2;
                                                                str52 = str47;
                                                                str53 = str45;
                                                                str54 = str44;
                                                                atomicLong9 = atomicLong8;
                                                                map11 = map10;
                                                                httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                                list5 = listEmptyList;
                                                                continuation4 = continuation2;
                                                                listEmptyList2 = CollectionsKt.emptyList();
                                                                httpUrl10 = httpUrl7;
                                                                i20 = i14;
                                                                str55 = str46;
                                                            }
                                                            objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                                            thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                            if (thM13178exceptionOrNullimpl == null) {
                                                            }
                                                            return objM13175constructorimpl;
                                                        } while (!companion5.matchesId((JsonObject) next2, j2));
                                                        jsonObject9 = (JsonObject) next2;
                                                        if (jsonObject9 == null) {
                                                            throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                                        }
                                                        Object obj312 = obj15;
                                                        jsonElement4 = (JsonElement) jsonObject9.get(obj312);
                                                        if (jsonElement4 != null) {
                                                            if (jsonElement4 instanceof JsonObject) {
                                                                jsonObject12 = (JsonObject) jsonElement4;
                                                            } else {
                                                                jsonObject12 = null;
                                                            }
                                                            if (jsonObject12 != null) {
                                                                str56 = contentOrNull6;
                                                            }
                                                            throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                                        }
                                                        obj21 = obj16;
                                                        obj22 = obj13;
                                                        obj23 = jsonObject9.get(obj22);
                                                        if (obj23 instanceof JsonObject) {
                                                            jsonObject10 = (JsonObject) obj23;
                                                        } else {
                                                            jsonObject10 = null;
                                                        }
                                                        if (jsonObject10 == null) {
                                                            throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                                        }
                                                        obj24 = jsonObject10.get((Object) "tools");
                                                        obj13 = obj22;
                                                        if (obj24 instanceof JsonArray) {
                                                            iterable = (JsonArray) obj24;
                                                        } else {
                                                            iterable = null;
                                                        }
                                                        if (iterable != null) {
                                                            i18 = 0;
                                                            while (r19.hasNext()) {
                                                                int i218 = i18;
                                                                if (jsonElement8 instanceof JsonObject) {
                                                                    jsonObject11 = (JsonObject) jsonElement8;
                                                                } else {
                                                                    jsonObject11 = null;
                                                                }
                                                                if (jsonObject11 != null) {
                                                                    arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                                    Unit unit9 = Unit.INSTANCE;
                                                                }
                                                                i18 = i218;
                                                                obj21 = obj21;
                                                            }
                                                            obj25 = obj21;
                                                            Unit unit10 = Unit.INSTANCE;
                                                        } else {
                                                            obj25 = obj21;
                                                        }
                                                        obj26 = jsonObject10.get((Object) "nextCursor");
                                                        if (obj26 instanceof JsonPrimitive) {
                                                            jsonPrimitive5 = (JsonPrimitive) obj26;
                                                        } else {
                                                            jsonPrimitive5 = null;
                                                        }
                                                        if (jsonPrimitive5 != null) {
                                                            t = 0;
                                                        } else {
                                                            t = 0;
                                                        }
                                                        objectRef.element = t;
                                                        int i219 = i11 + 1;
                                                        if (objectRef.element != 0) {
                                                        }
                                                        obj27 = jsonObject7.get("capabilities");
                                                        if (obj27 instanceof JsonObject) {
                                                            map6 = (JsonObject) obj27;
                                                        } else {
                                                            map6 = null;
                                                        }
                                                        map7 = map6;
                                                        if (map7 != null) {
                                                            jsonElement5 = (JsonElement) map7.get("resources");
                                                        } else {
                                                            jsonElement5 = null;
                                                        }
                                                        if (jsonElement5 instanceof JsonObject) {
                                                            httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                                            httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                                            httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                            httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                                            httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                                            httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                                            httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                                            httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                                            httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                                            httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                                            httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                                            httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                            i16 = i12;
                                                            httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                                            httpMcpEndpoint$Companion$connect$2.label = 4;
                                                            objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                                            obj29 = obj19;
                                                            if (objListResources == obj29) {
                                                                return obj29;
                                                            }
                                                            coroutine_suspended = obj29;
                                                            map8 = map5;
                                                            okHttpClient6 = okHttpClient5;
                                                            companion6 = companion5;
                                                            map9 = map7;
                                                            list2 = arrayList;
                                                            httpUrl6 = httpUrl5;
                                                            str45 = str37;
                                                            atomicLong7 = atomicLong6;
                                                            continuation4 = continuation2;
                                                            i15 = i13;
                                                            obj33 = objListResources;
                                                            str48 = str38;
                                                            str44 = str29;
                                                            i14 = i16;
                                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                            str46 = str42;
                                                            str47 = str41;
                                                            listEmptyList = (List) obj33;
                                                            httpUrl8 = httpUrl6;
                                                            companion5 = companion6;
                                                            obj31 = coroutine_suspended;
                                                            str50 = str48;
                                                            continuation2 = continuation4;
                                                            map7 = map9;
                                                            i17 = i15;
                                                            atomicLong8 = atomicLong7;
                                                            map10 = map8;
                                                            okHttpClient7 = okHttpClient6;
                                                            str49 = str50;
                                                            httpUrl7 = httpUrl8;
                                                            obj30 = obj31;
                                                        } else {
                                                            Object obj313 = obj19;
                                                            int i2110 = i12;
                                                            i17 = i13;
                                                            AtomicLong atomicLong14 = atomicLong6;
                                                            listEmptyList = CollectionsKt.emptyList();
                                                            obj30 = obj313;
                                                            httpUrl7 = httpUrl5;
                                                            str45 = str37;
                                                            map10 = map5;
                                                            okHttpClient7 = okHttpClient5;
                                                            list2 = arrayList;
                                                            str49 = str38;
                                                            str44 = str29;
                                                            i14 = i2110;
                                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                                            atomicLong8 = atomicLong14;
                                                            str46 = str42;
                                                            str47 = str41;
                                                        }
                                                        if (map7 != null) {
                                                            jsonElement7 = (JsonElement) map7.get("prompts");
                                                        } else {
                                                            jsonElement7 = null;
                                                        }
                                                        if (jsonElement7 instanceof JsonObject) {
                                                            httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                                            httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                                            httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                                            httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                                            httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                                            httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                                            httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                                            httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                                            httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                                            httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                                            httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                                            httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                                            httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                                            httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                                            httpMcpEndpoint$Companion$connect$4.label = 5;
                                                            objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                                            obj32 = obj30;
                                                            if (objListPrompts == obj32) {
                                                                return obj32;
                                                            }
                                                            httpUrl9 = httpUrl7;
                                                            str51 = str49;
                                                            i19 = i17;
                                                            continuation4 = continuation2;
                                                            okHttpClient8 = okHttpClient7;
                                                            list3 = listEmptyList;
                                                            obj33 = objListPrompts;
                                                            listEmptyList3 = (List) obj33;
                                                            i21 = i19;
                                                            httpUrl11 = httpUrl9;
                                                            str49 = str51;
                                                            list6 = list3;
                                                            okHttpClient7 = okHttpClient8;
                                                            httpUrl10 = httpUrl11;
                                                            list4 = list2;
                                                            str52 = str47;
                                                            str55 = str46;
                                                            str53 = str45;
                                                            str54 = str44;
                                                            list5 = list6;
                                                            atomicLong9 = atomicLong8;
                                                            map11 = map10;
                                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                            listEmptyList2 = listEmptyList3;
                                                            i20 = i14;
                                                        } else {
                                                            list4 = list2;
                                                            str52 = str47;
                                                            str53 = str45;
                                                            str54 = str44;
                                                            atomicLong9 = atomicLong8;
                                                            map11 = map10;
                                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                                            list5 = listEmptyList;
                                                            continuation4 = continuation2;
                                                            listEmptyList2 = CollectionsKt.emptyList();
                                                            httpUrl10 = httpUrl7;
                                                            i20 = i14;
                                                            str55 = str46;
                                                        }
                                                        objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                        if (thM13178exceptionOrNullimpl == null) {
                                                        }
                                                        return objM13175constructorimpl;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    obj13 = obj8;
                                                    jsonObject5 = jsonObject3;
                                                    str17 = str13;
                                                    int i30 = i3;
                                                    HttpUrl httpUrl14 = httpUrl;
                                                    Companion companion14 = companion;
                                                    obj14 = obj7;
                                                    obj15 = obj6;
                                                    str22 = str14;
                                                    str19 = str15;
                                                    str20 = "method";
                                                    obj16 = r19;
                                                    str21 = str12;
                                                    companion2 = companion14;
                                                    i4 = i2;
                                                    i5 = i30;
                                                    str23 = sessionId;
                                                    httpUrl2 = httpUrl14;
                                                    map3 = map2;
                                                    atomicLong2 = atomicLong3;
                                                    str24 = str10;
                                                    okHttpClient3 = okHttpClient2;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                AtomicLong atomicLong15 = atomicLong;
                                                obj13 = obj8;
                                                jsonObject5 = jsonObject3;
                                                str17 = str13;
                                                int i31 = i3;
                                                HttpUrl httpUrl15 = httpUrl;
                                                Companion companion15 = companion;
                                                obj14 = obj7;
                                                obj15 = obj6;
                                                str22 = str14;
                                                str19 = str15;
                                                str20 = "method";
                                                obj16 = r19;
                                                str21 = str12;
                                                companion2 = companion15;
                                                i4 = i2;
                                                i5 = i31;
                                                str23 = sessionId;
                                                httpUrl2 = httpUrl15;
                                                map3 = map2;
                                                atomicLong2 = atomicLong15;
                                                str24 = str10;
                                                okHttpClient3 = okHttpClient2;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            str17 = str13;
                                            AtomicLong atomicLong16 = atomicLong;
                                            obj13 = obj8;
                                            jsonObject5 = jsonObject3;
                                            str18 = str16;
                                            int i32 = i3;
                                            HttpUrl httpUrl16 = httpUrl;
                                            Companion companion16 = companion;
                                            obj14 = obj7;
                                            obj15 = obj6;
                                            str19 = str15;
                                            str20 = "method";
                                            obj16 = r19;
                                            str21 = str12;
                                            str22 = str14;
                                            companion2 = companion16;
                                            i4 = i2;
                                            i5 = i32;
                                            str23 = sessionId;
                                            httpUrl2 = httpUrl16;
                                            map3 = map2;
                                            atomicLong2 = atomicLong16;
                                            str24 = str10;
                                            okHttpClient3 = okHttpClient2;
                                        }
                                        break;
                                    } while (!companion.matchesId((JsonObject) next, j));
                                    jsonObject = (JsonObject) next;
                                    if (jsonObject != null) {
                                        throw new McpClientException("MCP initialize returned no response", null, 2, null);
                                    }
                                    obj6 = obj3;
                                    jsonElement = (JsonElement) jsonObject.get(obj6);
                                    if (jsonElement != null) {
                                        if (jsonElement instanceof JsonObject) {
                                            jsonObject6 = (JsonObject) jsonElement;
                                        } else {
                                            jsonObject6 = null;
                                        }
                                        if (jsonObject6 != null) {
                                            str56 = contentOrNull4;
                                        }
                                        throw new McpClientException("MCP initialize rejected: " + str56, null, 2, null);
                                    }
                                    obj7 = obj5;
                                    obj8 = obj4;
                                    obj9 = jsonObject.get(obj8);
                                    if (obj9 instanceof JsonObject) {
                                        jsonObject2 = (JsonObject) obj9;
                                    } else {
                                        jsonObject2 = null;
                                    }
                                    if (jsonObject2 != null) {
                                        throw new McpClientException("MCP initialize returned no result", null, 2, null);
                                    }
                                    jsonObject3 = jsonObject2;
                                    obj10 = jsonObject3.get("protocolVersion");
                                    if (obj10 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) obj10;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        str9 = contentOrNull3;
                                    }
                                    str11 = str9;
                                    sessionId = rawResponse.getSessionId();
                                    obj11 = jsonObject3.get("serverInfo");
                                    if (obj11 instanceof JsonObject) {
                                        jsonObject4 = (JsonObject) obj11;
                                    } else {
                                        jsonObject4 = null;
                                    }
                                    if (jsonObject4 != null) {
                                        jsonElement2 = (JsonElement) jsonObject4.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                                    } else {
                                        jsonElement2 = null;
                                    }
                                    if (jsonElement2 instanceof JsonPrimitive) {
                                        jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                                    } else {
                                        jsonPrimitive2 = null;
                                    }
                                    if (jsonPrimitive2 != null) {
                                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                                    } else {
                                        contentOrNull = null;
                                    }
                                    str12 = contentOrNull;
                                    obj12 = jsonObject3.get("instructions");
                                    if (obj12 instanceof JsonPrimitive) {
                                        jsonPrimitive3 = (JsonPrimitive) obj12;
                                    } else {
                                        jsonPrimitive3 = null;
                                    }
                                    if (jsonPrimitive3 != null) {
                                        contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3);
                                    } else {
                                        contentOrNull2 = null;
                                    }
                                    str13 = contentOrNull2;
                                    JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                                    str14 = str6;
                                    str15 = str7;
                                    JsonElementBuildersKt.put(jsonObjectBuilder6, str14, str15);
                                    JsonElementBuildersKt.put(jsonObjectBuilder6, "method", "notifications/initialized");
                                    str16 = str8;
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder6, str16, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj314) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$7$lambda$6((JsonObjectBuilder) obj314);
                                        }
                                    });
                                    JsonObject jsonObjectBuild2 = jsonObjectBuilder6.build();
                                    Result.Companion companion17 = Result.INSTANCE;
                                    str18 = str16;
                                    Companion companion18 = companion;
                                    String string6 = jsonObjectBuild2.toString();
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str10;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient2;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map2;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = companion;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject3;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str11;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = sessionId;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = str12;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = str13;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i3;
                                    atomicLong3 = atomicLong;
                                    httpMcpEndpoint$Companion$connect$4.label = 2;
                                    HttpUrl httpUrl17 = httpUrl;
                                    httpUrl3 = httpUrl;
                                    companion3 = companion;
                                    jsonObject5 = jsonObject3;
                                    str17 = str13;
                                    str22 = str14;
                                    obj16 = r19;
                                    int i220 = i3;
                                    i6 = i3;
                                    obj13 = obj8;
                                    obj15 = obj6;
                                    str19 = str15;
                                    str20 = "method";
                                    str21 = str12;
                                    str25 = str10;
                                    okHttpClient4 = okHttpClient2;
                                    map4 = map2;
                                    objPostRaw = companion18.postRaw(httpUrl17, string6, map2, i220, okHttpClient2, sessionId, str11, httpMcpEndpoint$Companion$connect$4);
                                    obj14 = obj7;
                                    if (objPostRaw == obj14) {
                                        return obj14;
                                    }
                                    companion2 = companion3;
                                    i4 = i2;
                                    i5 = i6;
                                    str23 = sessionId;
                                    httpUrl2 = httpUrl3;
                                    map3 = map4;
                                    atomicLong2 = atomicLong3;
                                    str24 = str25;
                                    okHttpClient3 = okHttpClient4;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl((RawResponse) objPostRaw);
                                    thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                    if (thM13178exceptionOrNullimpl2 != null) {
                                        throw thM13178exceptionOrNullimpl2;
                                    }
                                    continuation3 = continuation;
                                    obj17 = obj14;
                                    i7 = 0;
                                    i8 = i5;
                                    str26 = str23;
                                    str27 = str17;
                                    atomicLong4 = atomicLong2;
                                    companion4 = companion2;
                                    okHttpClient5 = okHttpClient3;
                                    str28 = str24;
                                    arrayList = new ArrayList();
                                    map5 = map3;
                                    objectRef = new Ref.ObjectRef();
                                    jsonObject7 = jsonObject5;
                                    str29 = str11;
                                    i9 = i4;
                                    str30 = str21;
                                    httpUrl4 = httpUrl2;
                                    jIncrementAndGet = atomicLong4.incrementAndGet();
                                    JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
                                    list = arrayList;
                                    JsonElementBuildersKt.put(jsonObjectBuilder7, str22, str19);
                                    str31 = str19;
                                    str32 = str22;
                                    str33 = str57;
                                    JsonElementBuildersKt.put(jsonObjectBuilder7, str33, Boxing.boxLong(jIncrementAndGet));
                                    JsonElementBuildersKt.put(jsonObjectBuilder7, str20, "tools/list");
                                    str34 = str20;
                                    str35 = str18;
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder7, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj314) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj314);
                                        }
                                    });
                                    String string7 = jsonObjectBuilder7.build().toString();
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                    atomicLong5 = atomicLong4;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                    str36 = str30;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                    objectRef2 = objectRef;
                                    i10 = i8;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                    int i2111 = i7;
                                    httpMcpEndpoint$Companion$connect$4.I$1 = i2111;
                                    i11 = i2111;
                                    jsonObject8 = jsonObject7;
                                    httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                    httpMcpEndpoint$Companion$connect$4.label = 3;
                                    objPostRaw2 = companion4.postRaw(httpUrl4, string7, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                    obj18 = obj17;
                                    if (objPostRaw2 == obj18) {
                                        return obj18;
                                    }
                                    i12 = i10;
                                    obj19 = obj18;
                                    str37 = str26;
                                    str18 = str35;
                                    httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                    str57 = str33;
                                    jsonObject7 = jsonObject8;
                                    objectRef = objectRef2;
                                    atomicLong6 = atomicLong5;
                                    str38 = str28;
                                    str39 = str27;
                                    arrayList = list;
                                    companion5 = companion4;
                                    httpUrl5 = httpUrl4;
                                    j2 = jIncrementAndGet;
                                    Continuation<? super Result<HttpMcpEndpoint>> continuation8 = continuation3;
                                    obj20 = objPostRaw2;
                                    str40 = str36;
                                    i13 = i9;
                                    continuation2 = continuation8;
                                    rawResponse2 = (RawResponse) obj20;
                                    str41 = str39;
                                    code2 = rawResponse2.getCode();
                                    str42 = str40;
                                    if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                        throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                    }
                                    it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                        } else {
                                            next2 = null;
                                        }
                                        jsonObject9 = (JsonObject) next2;
                                        if (jsonObject9 == null) {
                                            throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                        }
                                        Object obj314 = obj15;
                                        jsonElement4 = (JsonElement) jsonObject9.get(obj314);
                                        if (jsonElement4 != null) {
                                            if (jsonElement4 instanceof JsonObject) {
                                                jsonObject12 = (JsonObject) jsonElement4;
                                            } else {
                                                jsonObject12 = null;
                                            }
                                            if (jsonObject12 != null) {
                                                str56 = contentOrNull6;
                                            }
                                            throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                        }
                                        obj21 = obj16;
                                        obj22 = obj13;
                                        obj23 = jsonObject9.get(obj22);
                                        if (obj23 instanceof JsonObject) {
                                            jsonObject10 = (JsonObject) obj23;
                                        } else {
                                            jsonObject10 = null;
                                        }
                                        if (jsonObject10 == null) {
                                            throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                        }
                                        obj24 = jsonObject10.get((Object) "tools");
                                        obj13 = obj22;
                                        if (obj24 instanceof JsonArray) {
                                            iterable = (JsonArray) obj24;
                                        } else {
                                            iterable = null;
                                        }
                                        if (iterable != null) {
                                            i18 = 0;
                                            while (r19.hasNext()) {
                                                int i2112 = i18;
                                                if (jsonElement8 instanceof JsonObject) {
                                                    jsonObject11 = (JsonObject) jsonElement8;
                                                } else {
                                                    jsonObject11 = null;
                                                }
                                                if (jsonObject11 != null) {
                                                    arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                    Unit unit11 = Unit.INSTANCE;
                                                }
                                                i18 = i2112;
                                                obj21 = obj21;
                                            }
                                            obj25 = obj21;
                                            Unit unit12 = Unit.INSTANCE;
                                        } else {
                                            obj25 = obj21;
                                        }
                                        obj26 = jsonObject10.get((Object) "nextCursor");
                                        if (obj26 instanceof JsonPrimitive) {
                                            jsonPrimitive5 = (JsonPrimitive) obj26;
                                        } else {
                                            jsonPrimitive5 = null;
                                        }
                                        if (jsonPrimitive5 != null) {
                                            t = 0;
                                        } else {
                                            t = 0;
                                        }
                                        objectRef.element = t;
                                        int i2113 = i11 + 1;
                                        if (objectRef.element != 0) {
                                        }
                                        obj27 = jsonObject7.get("capabilities");
                                        if (obj27 instanceof JsonObject) {
                                            map6 = (JsonObject) obj27;
                                        } else {
                                            map6 = null;
                                        }
                                        map7 = map6;
                                        if (map7 != null) {
                                            jsonElement5 = (JsonElement) map7.get("resources");
                                        } else {
                                            jsonElement5 = null;
                                        }
                                        if (jsonElement5 instanceof JsonObject) {
                                            httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                            httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                            httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                            httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                            httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                            httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                            httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                            httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                            httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                            httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                            httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                            httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                            i16 = i12;
                                            httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                            httpMcpEndpoint$Companion$connect$2.label = 4;
                                            objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                            obj29 = obj19;
                                            if (objListResources == obj29) {
                                                return obj29;
                                            }
                                            coroutine_suspended = obj29;
                                            map8 = map5;
                                            okHttpClient6 = okHttpClient5;
                                            companion6 = companion5;
                                            map9 = map7;
                                            list2 = arrayList;
                                            httpUrl6 = httpUrl5;
                                            str45 = str37;
                                            atomicLong7 = atomicLong6;
                                            continuation4 = continuation2;
                                            i15 = i13;
                                            obj33 = objListResources;
                                            str48 = str38;
                                            str44 = str29;
                                            i14 = i16;
                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                            str46 = str42;
                                            str47 = str41;
                                            listEmptyList = (List) obj33;
                                            httpUrl8 = httpUrl6;
                                            companion5 = companion6;
                                            obj31 = coroutine_suspended;
                                            str50 = str48;
                                            continuation2 = continuation4;
                                            map7 = map9;
                                            i17 = i15;
                                            atomicLong8 = atomicLong7;
                                            map10 = map8;
                                            okHttpClient7 = okHttpClient6;
                                            str49 = str50;
                                            httpUrl7 = httpUrl8;
                                            obj30 = obj31;
                                        } else {
                                            Object obj315 = obj19;
                                            int i2114 = i12;
                                            i17 = i13;
                                            AtomicLong atomicLong17 = atomicLong6;
                                            listEmptyList = CollectionsKt.emptyList();
                                            obj30 = obj315;
                                            httpUrl7 = httpUrl5;
                                            str45 = str37;
                                            map10 = map5;
                                            okHttpClient7 = okHttpClient5;
                                            list2 = arrayList;
                                            str49 = str38;
                                            str44 = str29;
                                            i14 = i2114;
                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                            atomicLong8 = atomicLong17;
                                            str46 = str42;
                                            str47 = str41;
                                        }
                                        if (map7 != null) {
                                            jsonElement7 = (JsonElement) map7.get("prompts");
                                        } else {
                                            jsonElement7 = null;
                                        }
                                        if (jsonElement7 instanceof JsonObject) {
                                            httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                            httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                            httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                            httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                            httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                            httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                            httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                            httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                            httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                            httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                            httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                            httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                            httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                            httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                            httpMcpEndpoint$Companion$connect$4.label = 5;
                                            objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                            obj32 = obj30;
                                            if (objListPrompts == obj32) {
                                                return obj32;
                                            }
                                            httpUrl9 = httpUrl7;
                                            str51 = str49;
                                            i19 = i17;
                                            continuation4 = continuation2;
                                            okHttpClient8 = okHttpClient7;
                                            list3 = listEmptyList;
                                            obj33 = objListPrompts;
                                            listEmptyList3 = (List) obj33;
                                            i21 = i19;
                                            httpUrl11 = httpUrl9;
                                            str49 = str51;
                                            list6 = list3;
                                            okHttpClient7 = okHttpClient8;
                                            httpUrl10 = httpUrl11;
                                            list4 = list2;
                                            str52 = str47;
                                            str55 = str46;
                                            str53 = str45;
                                            str54 = str44;
                                            list5 = list6;
                                            atomicLong9 = atomicLong8;
                                            map11 = map10;
                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                            listEmptyList2 = listEmptyList3;
                                            i20 = i14;
                                        } else {
                                            list4 = list2;
                                            str52 = str47;
                                            str53 = str45;
                                            str54 = str44;
                                            atomicLong9 = atomicLong8;
                                            map11 = map10;
                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                            list5 = listEmptyList;
                                            continuation4 = continuation2;
                                            listEmptyList2 = CollectionsKt.emptyList();
                                            httpUrl10 = httpUrl7;
                                            i20 = i14;
                                            str55 = str46;
                                        }
                                        objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                        if (thM13178exceptionOrNullimpl == null) {
                                        }
                                        return objM13175constructorimpl;
                                    } while (!companion5.matchesId((JsonObject) next2, j2));
                                    jsonObject9 = (JsonObject) next2;
                                    if (jsonObject9 == null) {
                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                    }
                                    Object obj316 = obj15;
                                    jsonElement4 = (JsonElement) jsonObject9.get(obj316);
                                    if (jsonElement4 != null) {
                                        if (jsonElement4 instanceof JsonObject) {
                                            jsonObject12 = (JsonObject) jsonElement4;
                                        } else {
                                            jsonObject12 = null;
                                        }
                                        if (jsonObject12 != null) {
                                            str56 = contentOrNull6;
                                        }
                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                    }
                                    obj21 = obj16;
                                    obj22 = obj13;
                                    obj23 = jsonObject9.get(obj22);
                                    if (obj23 instanceof JsonObject) {
                                        jsonObject10 = (JsonObject) obj23;
                                    } else {
                                        jsonObject10 = null;
                                    }
                                    if (jsonObject10 == null) {
                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                    }
                                    obj24 = jsonObject10.get((Object) "tools");
                                    obj13 = obj22;
                                    if (obj24 instanceof JsonArray) {
                                        iterable = (JsonArray) obj24;
                                    } else {
                                        iterable = null;
                                    }
                                    if (iterable != null) {
                                        i18 = 0;
                                        while (r19.hasNext()) {
                                            int i2115 = i18;
                                            if (jsonElement8 instanceof JsonObject) {
                                                jsonObject11 = (JsonObject) jsonElement8;
                                            } else {
                                                jsonObject11 = null;
                                            }
                                            if (jsonObject11 != null) {
                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                Unit unit13 = Unit.INSTANCE;
                                            }
                                            i18 = i2115;
                                            obj21 = obj21;
                                        }
                                        obj25 = obj21;
                                        Unit unit14 = Unit.INSTANCE;
                                    } else {
                                        obj25 = obj21;
                                    }
                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                    if (obj26 instanceof JsonPrimitive) {
                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                    } else {
                                        jsonPrimitive5 = null;
                                    }
                                    if (jsonPrimitive5 != null) {
                                        t = 0;
                                    } else {
                                        t = 0;
                                    }
                                    objectRef.element = t;
                                    int i2116 = i11 + 1;
                                    if (objectRef.element != 0) {
                                    }
                                    obj27 = jsonObject7.get("capabilities");
                                    if (obj27 instanceof JsonObject) {
                                        map6 = (JsonObject) obj27;
                                    } else {
                                        map6 = null;
                                    }
                                    map7 = map6;
                                    if (map7 != null) {
                                        jsonElement5 = (JsonElement) map7.get("resources");
                                    } else {
                                        jsonElement5 = null;
                                    }
                                    if (jsonElement5 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        i16 = i12;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                        httpMcpEndpoint$Companion$connect$2.label = 4;
                                        objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                        obj29 = obj19;
                                        if (objListResources == obj29) {
                                            return obj29;
                                        }
                                        coroutine_suspended = obj29;
                                        map8 = map5;
                                        okHttpClient6 = okHttpClient5;
                                        companion6 = companion5;
                                        map9 = map7;
                                        list2 = arrayList;
                                        httpUrl6 = httpUrl5;
                                        str45 = str37;
                                        atomicLong7 = atomicLong6;
                                        continuation4 = continuation2;
                                        i15 = i13;
                                        obj33 = objListResources;
                                        str48 = str38;
                                        str44 = str29;
                                        i14 = i16;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        str46 = str42;
                                        str47 = str41;
                                        listEmptyList = (List) obj33;
                                        httpUrl8 = httpUrl6;
                                        companion5 = companion6;
                                        obj31 = coroutine_suspended;
                                        str50 = str48;
                                        continuation2 = continuation4;
                                        map7 = map9;
                                        i17 = i15;
                                        atomicLong8 = atomicLong7;
                                        map10 = map8;
                                        okHttpClient7 = okHttpClient6;
                                        str49 = str50;
                                        httpUrl7 = httpUrl8;
                                        obj30 = obj31;
                                    } else {
                                        Object obj317 = obj19;
                                        int i2117 = i12;
                                        i17 = i13;
                                        AtomicLong atomicLong18 = atomicLong6;
                                        listEmptyList = CollectionsKt.emptyList();
                                        obj30 = obj317;
                                        httpUrl7 = httpUrl5;
                                        str45 = str37;
                                        map10 = map5;
                                        okHttpClient7 = okHttpClient5;
                                        list2 = arrayList;
                                        str49 = str38;
                                        str44 = str29;
                                        i14 = i2117;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        atomicLong8 = atomicLong18;
                                        str46 = str42;
                                        str47 = str41;
                                    }
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                    }
                                    return objM13175constructorimpl;
                                } catch (Throwable th11) {
                                    th = th11;
                                    continuation2 = continuation;
                                }
                                Result.Companion companion19 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (thM13178exceptionOrNullimpl == null) {
                                }
                                return objM13175constructorimpl;
                            case 1:
                                j = httpMcpEndpoint$Companion$connect$4.J$0;
                                i3 = httpMcpEndpoint$Companion$connect$4.I$0;
                                httpUrl = (HttpUrl) httpMcpEndpoint$Companion$connect$4.L$6;
                                AtomicLong atomicLong19 = (AtomicLong) httpMcpEndpoint$Companion$connect$4.L$5;
                                Companion companion20 = (Companion) httpMcpEndpoint$Companion$connect$4.L$4;
                                String str58 = (String) httpMcpEndpoint$Companion$connect$4.L$3;
                                Map<String, String> map12 = (Map) httpMcpEndpoint$Companion$connect$4.L$2;
                                OkHttpClient okHttpClient9 = (OkHttpClient) httpMcpEndpoint$Companion$connect$4.L$1;
                                String str59 = (String) httpMcpEndpoint$Companion$connect$4.L$0;
                                ResultKt.throwOnFailure(obj33);
                                i2 = 0;
                                atomicLong = atomicLong19;
                                str6 = "jsonrpc";
                                str7 = "2.0";
                                str8 = "params";
                                obj3 = "error";
                                obj4 = "result";
                                objPostRaw$default = obj33;
                                obj2 = objPostRaw$default;
                                obj5 = coroutine_suspended;
                                z = true;
                                companion = companion20;
                                map2 = map12;
                                okHttpClient2 = okHttpClient9;
                                str10 = str59;
                                str9 = str58;
                                rawResponse = (RawResponse) objPostRaw$default;
                                code = rawResponse.getCode();
                                if (200 <= code) {
                                    break;
                                }
                                if ((200 <= code || code >= 300) ? false : z) {
                                    throw new McpClientException("MCP initialize returned HTTP " + rawResponse.getCode(), null, 2, null);
                                }
                                it = companion.parseMessages(rawResponse.getBody()).iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = it.next();
                                    } else {
                                        next = null;
                                    }
                                    jsonObject = (JsonObject) next;
                                    if (jsonObject != null) {
                                        throw new McpClientException("MCP initialize returned no response", null, 2, null);
                                    }
                                    obj6 = obj3;
                                    jsonElement = (JsonElement) jsonObject.get(obj6);
                                    if (jsonElement != null) {
                                        if (jsonElement instanceof JsonObject) {
                                            jsonObject6 = (JsonObject) jsonElement;
                                        } else {
                                            jsonObject6 = null;
                                        }
                                        if (jsonObject6 != null) {
                                            str56 = contentOrNull4;
                                        }
                                        throw new McpClientException("MCP initialize rejected: " + str56, null, 2, null);
                                    }
                                    obj7 = obj5;
                                    obj8 = obj4;
                                    obj9 = jsonObject.get(obj8);
                                    if (obj9 instanceof JsonObject) {
                                        jsonObject2 = (JsonObject) obj9;
                                    } else {
                                        jsonObject2 = null;
                                    }
                                    if (jsonObject2 != null) {
                                        throw new McpClientException("MCP initialize returned no result", null, 2, null);
                                    }
                                    jsonObject3 = jsonObject2;
                                    obj10 = jsonObject3.get("protocolVersion");
                                    if (obj10 instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) obj10;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        str9 = contentOrNull3;
                                    }
                                    str11 = str9;
                                    sessionId = rawResponse.getSessionId();
                                    obj11 = jsonObject3.get("serverInfo");
                                    if (obj11 instanceof JsonObject) {
                                        jsonObject4 = (JsonObject) obj11;
                                    } else {
                                        jsonObject4 = null;
                                    }
                                    if (jsonObject4 != null) {
                                        jsonElement2 = (JsonElement) jsonObject4.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                                    } else {
                                        jsonElement2 = null;
                                    }
                                    if (jsonElement2 instanceof JsonPrimitive) {
                                        jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                                    } else {
                                        jsonPrimitive2 = null;
                                    }
                                    if (jsonPrimitive2 != null) {
                                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                                    } else {
                                        contentOrNull = null;
                                    }
                                    str12 = contentOrNull;
                                    obj12 = jsonObject3.get("instructions");
                                    if (obj12 instanceof JsonPrimitive) {
                                        jsonPrimitive3 = (JsonPrimitive) obj12;
                                    } else {
                                        jsonPrimitive3 = null;
                                    }
                                    if (jsonPrimitive3 != null) {
                                        contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3);
                                    } else {
                                        contentOrNull2 = null;
                                    }
                                    str13 = contentOrNull2;
                                    JsonObjectBuilder jsonObjectBuilder8 = new JsonObjectBuilder();
                                    str14 = str6;
                                    str15 = str7;
                                    JsonElementBuildersKt.put(jsonObjectBuilder8, str14, str15);
                                    JsonElementBuildersKt.put(jsonObjectBuilder8, "method", "notifications/initialized");
                                    str16 = str8;
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder8, str16, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj318) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$7$lambda$6((JsonObjectBuilder) obj318);
                                        }
                                    });
                                    JsonObject jsonObjectBuild3 = jsonObjectBuilder8.build();
                                    Result.Companion companion110 = Result.INSTANCE;
                                    str18 = str16;
                                    Companion companion111 = companion;
                                    String string8 = jsonObjectBuild3.toString();
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str10;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient2;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map2;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = companion;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject3;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str11;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = sessionId;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = str12;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = str13;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i3;
                                    atomicLong3 = atomicLong;
                                    httpMcpEndpoint$Companion$connect$4.label = 2;
                                    HttpUrl httpUrl18 = httpUrl;
                                    httpUrl3 = httpUrl;
                                    companion3 = companion;
                                    jsonObject5 = jsonObject3;
                                    str17 = str13;
                                    str22 = str14;
                                    obj16 = r19;
                                    int i221 = i3;
                                    i6 = i3;
                                    obj13 = obj8;
                                    obj15 = obj6;
                                    str19 = str15;
                                    str20 = "method";
                                    str21 = str12;
                                    str25 = str10;
                                    okHttpClient4 = okHttpClient2;
                                    map4 = map2;
                                    objPostRaw = companion111.postRaw(httpUrl18, string8, map2, i221, okHttpClient2, sessionId, str11, httpMcpEndpoint$Companion$connect$4);
                                    obj14 = obj7;
                                    if (objPostRaw == obj14) {
                                        return obj14;
                                    }
                                    companion2 = companion3;
                                    i4 = i2;
                                    i5 = i6;
                                    str23 = sessionId;
                                    httpUrl2 = httpUrl3;
                                    map3 = map4;
                                    atomicLong2 = atomicLong3;
                                    str24 = str25;
                                    okHttpClient3 = okHttpClient4;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl((RawResponse) objPostRaw);
                                    thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                    if (thM13178exceptionOrNullimpl2 != null) {
                                        throw thM13178exceptionOrNullimpl2;
                                    }
                                    continuation3 = continuation;
                                    obj17 = obj14;
                                    i7 = 0;
                                    i8 = i5;
                                    str26 = str23;
                                    str27 = str17;
                                    atomicLong4 = atomicLong2;
                                    companion4 = companion2;
                                    okHttpClient5 = okHttpClient3;
                                    str28 = str24;
                                    arrayList = new ArrayList();
                                    map5 = map3;
                                    objectRef = new Ref.ObjectRef();
                                    jsonObject7 = jsonObject5;
                                    str29 = str11;
                                    i9 = i4;
                                    str30 = str21;
                                    httpUrl4 = httpUrl2;
                                    jIncrementAndGet = atomicLong4.incrementAndGet();
                                    JsonObjectBuilder jsonObjectBuilder9 = new JsonObjectBuilder();
                                    list = arrayList;
                                    JsonElementBuildersKt.put(jsonObjectBuilder9, str22, str19);
                                    str31 = str19;
                                    str32 = str22;
                                    str33 = str57;
                                    JsonElementBuildersKt.put(jsonObjectBuilder9, str33, Boxing.boxLong(jIncrementAndGet));
                                    JsonElementBuildersKt.put(jsonObjectBuilder9, str20, "tools/list");
                                    str34 = str20;
                                    str35 = str18;
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder9, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj318) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj318);
                                        }
                                    });
                                    String string9 = jsonObjectBuilder9.build().toString();
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                    atomicLong5 = atomicLong4;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                    str36 = str30;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                    objectRef2 = objectRef;
                                    i10 = i8;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                    int i2118 = i7;
                                    httpMcpEndpoint$Companion$connect$4.I$1 = i2118;
                                    i11 = i2118;
                                    jsonObject8 = jsonObject7;
                                    httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                    httpMcpEndpoint$Companion$connect$4.label = 3;
                                    objPostRaw2 = companion4.postRaw(httpUrl4, string9, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                    obj18 = obj17;
                                    if (objPostRaw2 == obj18) {
                                        return obj18;
                                    }
                                    i12 = i10;
                                    obj19 = obj18;
                                    str37 = str26;
                                    str18 = str35;
                                    httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                    str57 = str33;
                                    jsonObject7 = jsonObject8;
                                    objectRef = objectRef2;
                                    atomicLong6 = atomicLong5;
                                    str38 = str28;
                                    str39 = str27;
                                    arrayList = list;
                                    companion5 = companion4;
                                    httpUrl5 = httpUrl4;
                                    j2 = jIncrementAndGet;
                                    Continuation<? super Result<HttpMcpEndpoint>> continuation9 = continuation3;
                                    obj20 = objPostRaw2;
                                    str40 = str36;
                                    i13 = i9;
                                    continuation2 = continuation9;
                                    rawResponse2 = (RawResponse) obj20;
                                    str41 = str39;
                                    code2 = rawResponse2.getCode();
                                    str42 = str40;
                                    if (200 <= code2) {
                                        break;
                                    }
                                    if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                        throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                    }
                                    it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                        } else {
                                            next2 = null;
                                        }
                                        jsonObject9 = (JsonObject) next2;
                                        if (jsonObject9 == null) {
                                            throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                        }
                                        Object obj318 = obj15;
                                        jsonElement4 = (JsonElement) jsonObject9.get(obj318);
                                        if (jsonElement4 != null) {
                                            if (jsonElement4 instanceof JsonObject) {
                                                jsonObject12 = (JsonObject) jsonElement4;
                                            } else {
                                                jsonObject12 = null;
                                            }
                                            if (jsonObject12 != null) {
                                                str56 = contentOrNull6;
                                            }
                                            throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                        }
                                        obj21 = obj16;
                                        obj22 = obj13;
                                        obj23 = jsonObject9.get(obj22);
                                        if (obj23 instanceof JsonObject) {
                                            jsonObject10 = (JsonObject) obj23;
                                        } else {
                                            jsonObject10 = null;
                                        }
                                        if (jsonObject10 == null) {
                                            throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                        }
                                        obj24 = jsonObject10.get((Object) "tools");
                                        obj13 = obj22;
                                        if (obj24 instanceof JsonArray) {
                                            iterable = (JsonArray) obj24;
                                        } else {
                                            iterable = null;
                                        }
                                        if (iterable != null) {
                                            i18 = 0;
                                            while (r19.hasNext()) {
                                                int i2119 = i18;
                                                if (jsonElement8 instanceof JsonObject) {
                                                    jsonObject11 = (JsonObject) jsonElement8;
                                                } else {
                                                    jsonObject11 = null;
                                                }
                                                if (jsonObject11 != null) {
                                                    arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                    Unit unit15 = Unit.INSTANCE;
                                                }
                                                i18 = i2119;
                                                obj21 = obj21;
                                            }
                                            obj25 = obj21;
                                            Unit unit16 = Unit.INSTANCE;
                                        } else {
                                            obj25 = obj21;
                                        }
                                        obj26 = jsonObject10.get((Object) "nextCursor");
                                        if (obj26 instanceof JsonPrimitive) {
                                            jsonPrimitive5 = (JsonPrimitive) obj26;
                                        } else {
                                            jsonPrimitive5 = null;
                                        }
                                        if (jsonPrimitive5 != null) {
                                            t = 0;
                                        } else {
                                            t = 0;
                                        }
                                        objectRef.element = t;
                                        int i21110 = i11 + 1;
                                        if (objectRef.element != 0) {
                                        }
                                        obj27 = jsonObject7.get("capabilities");
                                        if (obj27 instanceof JsonObject) {
                                            map6 = (JsonObject) obj27;
                                        } else {
                                            map6 = null;
                                        }
                                        map7 = map6;
                                        if (map7 != null) {
                                            jsonElement5 = (JsonElement) map7.get("resources");
                                        } else {
                                            jsonElement5 = null;
                                        }
                                        if (jsonElement5 instanceof JsonObject) {
                                            httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                            httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                            httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                            httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                            httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                            httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                            httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                            httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                            httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                            httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                            httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                            httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                            i16 = i12;
                                            httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                            httpMcpEndpoint$Companion$connect$2.label = 4;
                                            objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                            obj29 = obj19;
                                            if (objListResources == obj29) {
                                                return obj29;
                                            }
                                            coroutine_suspended = obj29;
                                            map8 = map5;
                                            okHttpClient6 = okHttpClient5;
                                            companion6 = companion5;
                                            map9 = map7;
                                            list2 = arrayList;
                                            httpUrl6 = httpUrl5;
                                            str45 = str37;
                                            atomicLong7 = atomicLong6;
                                            continuation4 = continuation2;
                                            i15 = i13;
                                            obj33 = objListResources;
                                            str48 = str38;
                                            str44 = str29;
                                            i14 = i16;
                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                            str46 = str42;
                                            str47 = str41;
                                            listEmptyList = (List) obj33;
                                            httpUrl8 = httpUrl6;
                                            companion5 = companion6;
                                            obj31 = coroutine_suspended;
                                            str50 = str48;
                                            continuation2 = continuation4;
                                            map7 = map9;
                                            i17 = i15;
                                            atomicLong8 = atomicLong7;
                                            map10 = map8;
                                            okHttpClient7 = okHttpClient6;
                                            str49 = str50;
                                            httpUrl7 = httpUrl8;
                                            obj30 = obj31;
                                        } else {
                                            Object obj319 = obj19;
                                            int i21111 = i12;
                                            i17 = i13;
                                            AtomicLong atomicLong110 = atomicLong6;
                                            listEmptyList = CollectionsKt.emptyList();
                                            obj30 = obj319;
                                            httpUrl7 = httpUrl5;
                                            str45 = str37;
                                            map10 = map5;
                                            okHttpClient7 = okHttpClient5;
                                            list2 = arrayList;
                                            str49 = str38;
                                            str44 = str29;
                                            i14 = i21111;
                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                            atomicLong8 = atomicLong110;
                                            str46 = str42;
                                            str47 = str41;
                                        }
                                        if (map7 != null) {
                                            jsonElement7 = (JsonElement) map7.get("prompts");
                                        } else {
                                            jsonElement7 = null;
                                        }
                                        if (jsonElement7 instanceof JsonObject) {
                                            httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                            httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                            httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                            httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                            httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                            httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                            httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                            httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                            httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                            httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                            httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                            httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                            httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                            httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                            httpMcpEndpoint$Companion$connect$4.label = 5;
                                            objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                            obj32 = obj30;
                                            if (objListPrompts == obj32) {
                                                return obj32;
                                            }
                                            httpUrl9 = httpUrl7;
                                            str51 = str49;
                                            i19 = i17;
                                            continuation4 = continuation2;
                                            okHttpClient8 = okHttpClient7;
                                            list3 = listEmptyList;
                                            obj33 = objListPrompts;
                                            listEmptyList3 = (List) obj33;
                                            i21 = i19;
                                            httpUrl11 = httpUrl9;
                                            str49 = str51;
                                            list6 = list3;
                                            okHttpClient7 = okHttpClient8;
                                            httpUrl10 = httpUrl11;
                                            list4 = list2;
                                            str52 = str47;
                                            str55 = str46;
                                            str53 = str45;
                                            str54 = str44;
                                            list5 = list6;
                                            atomicLong9 = atomicLong8;
                                            map11 = map10;
                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                            listEmptyList2 = listEmptyList3;
                                            i20 = i14;
                                        } else {
                                            list4 = list2;
                                            str52 = str47;
                                            str53 = str45;
                                            str54 = str44;
                                            atomicLong9 = atomicLong8;
                                            map11 = map10;
                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                            list5 = listEmptyList;
                                            continuation4 = continuation2;
                                            listEmptyList2 = CollectionsKt.emptyList();
                                            httpUrl10 = httpUrl7;
                                            i20 = i14;
                                            str55 = str46;
                                        }
                                        objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                        if (thM13178exceptionOrNullimpl == null) {
                                            break;
                                        }
                                        return objM13175constructorimpl;
                                    } while (!companion5.matchesId((JsonObject) next2, j2));
                                    jsonObject9 = (JsonObject) next2;
                                    if (jsonObject9 == null) {
                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                    }
                                    Object obj3110 = obj15;
                                    jsonElement4 = (JsonElement) jsonObject9.get(obj3110);
                                    if (jsonElement4 != null) {
                                        if (jsonElement4 instanceof JsonObject) {
                                            jsonObject12 = (JsonObject) jsonElement4;
                                        } else {
                                            jsonObject12 = null;
                                        }
                                        if (jsonObject12 != null) {
                                            str56 = contentOrNull6;
                                        }
                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                    }
                                    obj21 = obj16;
                                    obj22 = obj13;
                                    obj23 = jsonObject9.get(obj22);
                                    if (obj23 instanceof JsonObject) {
                                        jsonObject10 = (JsonObject) obj23;
                                    } else {
                                        jsonObject10 = null;
                                    }
                                    if (jsonObject10 == null) {
                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                    }
                                    obj24 = jsonObject10.get((Object) "tools");
                                    obj13 = obj22;
                                    if (obj24 instanceof JsonArray) {
                                        iterable = (JsonArray) obj24;
                                    } else {
                                        iterable = null;
                                    }
                                    if (iterable != null) {
                                        i18 = 0;
                                        while (r19.hasNext()) {
                                            int i21112 = i18;
                                            if (jsonElement8 instanceof JsonObject) {
                                                jsonObject11 = (JsonObject) jsonElement8;
                                            } else {
                                                jsonObject11 = null;
                                            }
                                            if (jsonObject11 != null) {
                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                Unit unit17 = Unit.INSTANCE;
                                            }
                                            i18 = i21112;
                                            obj21 = obj21;
                                        }
                                        obj25 = obj21;
                                        Unit unit18 = Unit.INSTANCE;
                                    } else {
                                        obj25 = obj21;
                                    }
                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                    if (obj26 instanceof JsonPrimitive) {
                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                    } else {
                                        jsonPrimitive5 = null;
                                    }
                                    if (jsonPrimitive5 != null) {
                                        t = 0;
                                    } else {
                                        t = 0;
                                    }
                                    objectRef.element = t;
                                    int i21113 = i11 + 1;
                                    if (objectRef.element != 0) {
                                    }
                                    obj27 = jsonObject7.get("capabilities");
                                    if (obj27 instanceof JsonObject) {
                                        map6 = (JsonObject) obj27;
                                    } else {
                                        map6 = null;
                                    }
                                    map7 = map6;
                                    if (map7 != null) {
                                        jsonElement5 = (JsonElement) map7.get("resources");
                                    } else {
                                        jsonElement5 = null;
                                    }
                                    if (jsonElement5 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        i16 = i12;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                        httpMcpEndpoint$Companion$connect$2.label = 4;
                                        objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                        obj29 = obj19;
                                        if (objListResources == obj29) {
                                            return obj29;
                                        }
                                        coroutine_suspended = obj29;
                                        map8 = map5;
                                        okHttpClient6 = okHttpClient5;
                                        companion6 = companion5;
                                        map9 = map7;
                                        list2 = arrayList;
                                        httpUrl6 = httpUrl5;
                                        str45 = str37;
                                        atomicLong7 = atomicLong6;
                                        continuation4 = continuation2;
                                        i15 = i13;
                                        obj33 = objListResources;
                                        str48 = str38;
                                        str44 = str29;
                                        i14 = i16;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        str46 = str42;
                                        str47 = str41;
                                        listEmptyList = (List) obj33;
                                        httpUrl8 = httpUrl6;
                                        companion5 = companion6;
                                        obj31 = coroutine_suspended;
                                        str50 = str48;
                                        continuation2 = continuation4;
                                        map7 = map9;
                                        i17 = i15;
                                        atomicLong8 = atomicLong7;
                                        map10 = map8;
                                        okHttpClient7 = okHttpClient6;
                                        str49 = str50;
                                        httpUrl7 = httpUrl8;
                                        obj30 = obj31;
                                    } else {
                                        Object obj3111 = obj19;
                                        int i21114 = i12;
                                        i17 = i13;
                                        AtomicLong atomicLong111 = atomicLong6;
                                        listEmptyList = CollectionsKt.emptyList();
                                        obj30 = obj3111;
                                        httpUrl7 = httpUrl5;
                                        str45 = str37;
                                        map10 = map5;
                                        okHttpClient7 = okHttpClient5;
                                        list2 = arrayList;
                                        str49 = str38;
                                        str44 = str29;
                                        i14 = i21114;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        atomicLong8 = atomicLong111;
                                        str46 = str42;
                                        str47 = str41;
                                    }
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                } while (!companion.matchesId((JsonObject) next, j));
                                jsonObject = (JsonObject) next;
                                if (jsonObject != null) {
                                    throw new McpClientException("MCP initialize returned no response", null, 2, null);
                                }
                                obj6 = obj3;
                                jsonElement = (JsonElement) jsonObject.get(obj6);
                                if (jsonElement != null) {
                                    if (jsonElement instanceof JsonObject) {
                                        jsonObject6 = (JsonObject) jsonElement;
                                    } else {
                                        jsonObject6 = null;
                                    }
                                    if (jsonObject6 != null) {
                                        str56 = contentOrNull4;
                                    }
                                    throw new McpClientException("MCP initialize rejected: " + str56, null, 2, null);
                                }
                                obj7 = obj5;
                                obj8 = obj4;
                                obj9 = jsonObject.get(obj8);
                                if (obj9 instanceof JsonObject) {
                                    jsonObject2 = (JsonObject) obj9;
                                } else {
                                    jsonObject2 = null;
                                }
                                if (jsonObject2 != null) {
                                    throw new McpClientException("MCP initialize returned no result", null, 2, null);
                                }
                                jsonObject3 = jsonObject2;
                                obj10 = jsonObject3.get("protocolVersion");
                                if (obj10 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj10;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    str9 = contentOrNull3;
                                }
                                str11 = str9;
                                sessionId = rawResponse.getSessionId();
                                obj11 = jsonObject3.get("serverInfo");
                                if (obj11 instanceof JsonObject) {
                                    jsonObject4 = (JsonObject) obj11;
                                } else {
                                    jsonObject4 = null;
                                }
                                if (jsonObject4 != null) {
                                    jsonElement2 = (JsonElement) jsonObject4.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                                } else {
                                    jsonElement2 = null;
                                }
                                if (jsonElement2 instanceof JsonPrimitive) {
                                    jsonPrimitive2 = (JsonPrimitive) jsonElement2;
                                } else {
                                    jsonPrimitive2 = null;
                                }
                                if (jsonPrimitive2 != null) {
                                    contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                                } else {
                                    contentOrNull = null;
                                }
                                str12 = contentOrNull;
                                obj12 = jsonObject3.get("instructions");
                                if (obj12 instanceof JsonPrimitive) {
                                    jsonPrimitive3 = (JsonPrimitive) obj12;
                                } else {
                                    jsonPrimitive3 = null;
                                }
                                if (jsonPrimitive3 != null) {
                                    contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3);
                                } else {
                                    contentOrNull2 = null;
                                }
                                str13 = contentOrNull2;
                                JsonObjectBuilder jsonObjectBuilder10 = new JsonObjectBuilder();
                                str14 = str6;
                                str15 = str7;
                                JsonElementBuildersKt.put(jsonObjectBuilder10, str14, str15);
                                JsonElementBuildersKt.put(jsonObjectBuilder10, "method", "notifications/initialized");
                                str16 = str8;
                                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder10, str16, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3112) {
                                        return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$7$lambda$6((JsonObjectBuilder) obj3112);
                                    }
                                });
                                JsonObject jsonObjectBuild4 = jsonObjectBuilder10.build();
                                Result.Companion companion112 = Result.INSTANCE;
                                str18 = str16;
                                Companion companion113 = companion;
                                String string10 = jsonObjectBuild4.toString();
                                httpMcpEndpoint$Companion$connect$4.L$0 = str10;
                                httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient2;
                                httpMcpEndpoint$Companion$connect$4.L$2 = map2;
                                httpMcpEndpoint$Companion$connect$4.L$3 = companion;
                                httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong;
                                httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl;
                                httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject3;
                                httpMcpEndpoint$Companion$connect$4.L$7 = str11;
                                httpMcpEndpoint$Companion$connect$4.L$8 = sessionId;
                                httpMcpEndpoint$Companion$connect$4.L$9 = str12;
                                httpMcpEndpoint$Companion$connect$4.L$10 = str13;
                                httpMcpEndpoint$Companion$connect$4.I$0 = i3;
                                atomicLong3 = atomicLong;
                                httpMcpEndpoint$Companion$connect$4.label = 2;
                                HttpUrl httpUrl19 = httpUrl;
                                httpUrl3 = httpUrl;
                                companion3 = companion;
                                jsonObject5 = jsonObject3;
                                str17 = str13;
                                str22 = str14;
                                obj16 = r19;
                                int i222 = i3;
                                i6 = i3;
                                obj13 = obj8;
                                obj15 = obj6;
                                str19 = str15;
                                str20 = "method";
                                str21 = str12;
                                str25 = str10;
                                okHttpClient4 = okHttpClient2;
                                map4 = map2;
                                objPostRaw = companion113.postRaw(httpUrl19, string10, map2, i222, okHttpClient2, sessionId, str11, httpMcpEndpoint$Companion$connect$4);
                                obj14 = obj7;
                                if (objPostRaw == obj14) {
                                    return obj14;
                                }
                                companion2 = companion3;
                                i4 = i2;
                                i5 = i6;
                                str23 = sessionId;
                                httpUrl2 = httpUrl3;
                                map3 = map4;
                                atomicLong2 = atomicLong3;
                                str24 = str25;
                                okHttpClient3 = okHttpClient4;
                                objM13175constructorimpl2 = Result.m13175constructorimpl((RawResponse) objPostRaw);
                                thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                if (thM13178exceptionOrNullimpl2 != null) {
                                    throw thM13178exceptionOrNullimpl2;
                                }
                                continuation3 = continuation;
                                obj17 = obj14;
                                i7 = 0;
                                i8 = i5;
                                str26 = str23;
                                str27 = str17;
                                atomicLong4 = atomicLong2;
                                companion4 = companion2;
                                okHttpClient5 = okHttpClient3;
                                str28 = str24;
                                arrayList = new ArrayList();
                                map5 = map3;
                                objectRef = new Ref.ObjectRef();
                                jsonObject7 = jsonObject5;
                                str29 = str11;
                                i9 = i4;
                                str30 = str21;
                                httpUrl4 = httpUrl2;
                                jIncrementAndGet = atomicLong4.incrementAndGet();
                                JsonObjectBuilder jsonObjectBuilder11 = new JsonObjectBuilder();
                                list = arrayList;
                                JsonElementBuildersKt.put(jsonObjectBuilder11, str22, str19);
                                str31 = str19;
                                str32 = str22;
                                str33 = str57;
                                JsonElementBuildersKt.put(jsonObjectBuilder11, str33, Boxing.boxLong(jIncrementAndGet));
                                JsonElementBuildersKt.put(jsonObjectBuilder11, str20, "tools/list");
                                str34 = str20;
                                str35 = str18;
                                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder11, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3112) {
                                        return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj3112);
                                    }
                                });
                                String string11 = jsonObjectBuilder11.build().toString();
                                httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                atomicLong5 = atomicLong4;
                                httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                str36 = str30;
                                httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                objectRef2 = objectRef;
                                i10 = i8;
                                httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                int i21115 = i7;
                                httpMcpEndpoint$Companion$connect$4.I$1 = i21115;
                                i11 = i21115;
                                jsonObject8 = jsonObject7;
                                httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                httpMcpEndpoint$Companion$connect$4.label = 3;
                                objPostRaw2 = companion4.postRaw(httpUrl4, string11, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                obj18 = obj17;
                                if (objPostRaw2 == obj18) {
                                    return obj18;
                                }
                                i12 = i10;
                                obj19 = obj18;
                                str37 = str26;
                                str18 = str35;
                                httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                str57 = str33;
                                jsonObject7 = jsonObject8;
                                objectRef = objectRef2;
                                atomicLong6 = atomicLong5;
                                str38 = str28;
                                str39 = str27;
                                arrayList = list;
                                companion5 = companion4;
                                httpUrl5 = httpUrl4;
                                j2 = jIncrementAndGet;
                                Continuation<? super Result<HttpMcpEndpoint>> continuation10 = continuation3;
                                obj20 = objPostRaw2;
                                str40 = str36;
                                i13 = i9;
                                continuation2 = continuation10;
                                rawResponse2 = (RawResponse) obj20;
                                str41 = str39;
                                code2 = rawResponse2.getCode();
                                str42 = str40;
                                if (200 <= code2) {
                                    break;
                                }
                                if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                }
                                it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    jsonObject9 = (JsonObject) next2;
                                    if (jsonObject9 == null) {
                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                    }
                                    Object obj3112 = obj15;
                                    jsonElement4 = (JsonElement) jsonObject9.get(obj3112);
                                    if (jsonElement4 != null) {
                                        if (jsonElement4 instanceof JsonObject) {
                                            jsonObject12 = (JsonObject) jsonElement4;
                                        } else {
                                            jsonObject12 = null;
                                        }
                                        if (jsonObject12 != null) {
                                            str56 = contentOrNull6;
                                        }
                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                    }
                                    obj21 = obj16;
                                    obj22 = obj13;
                                    obj23 = jsonObject9.get(obj22);
                                    if (obj23 instanceof JsonObject) {
                                        jsonObject10 = (JsonObject) obj23;
                                    } else {
                                        jsonObject10 = null;
                                    }
                                    if (jsonObject10 == null) {
                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                    }
                                    obj24 = jsonObject10.get((Object) "tools");
                                    obj13 = obj22;
                                    if (obj24 instanceof JsonArray) {
                                        iterable = (JsonArray) obj24;
                                    } else {
                                        iterable = null;
                                    }
                                    if (iterable != null) {
                                        i18 = 0;
                                        while (r19.hasNext()) {
                                            int i21116 = i18;
                                            if (jsonElement8 instanceof JsonObject) {
                                                jsonObject11 = (JsonObject) jsonElement8;
                                            } else {
                                                jsonObject11 = null;
                                            }
                                            if (jsonObject11 != null) {
                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                Unit unit19 = Unit.INSTANCE;
                                            }
                                            i18 = i21116;
                                            obj21 = obj21;
                                        }
                                        obj25 = obj21;
                                        Unit unit110 = Unit.INSTANCE;
                                    } else {
                                        obj25 = obj21;
                                    }
                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                    if (obj26 instanceof JsonPrimitive) {
                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                    } else {
                                        jsonPrimitive5 = null;
                                    }
                                    if (jsonPrimitive5 != null) {
                                        t = 0;
                                    } else {
                                        t = 0;
                                    }
                                    objectRef.element = t;
                                    int i21117 = i11 + 1;
                                    if (objectRef.element != 0) {
                                    }
                                    obj27 = jsonObject7.get("capabilities");
                                    if (obj27 instanceof JsonObject) {
                                        map6 = (JsonObject) obj27;
                                    } else {
                                        map6 = null;
                                    }
                                    map7 = map6;
                                    if (map7 != null) {
                                        jsonElement5 = (JsonElement) map7.get("resources");
                                    } else {
                                        jsonElement5 = null;
                                    }
                                    if (jsonElement5 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        i16 = i12;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                        httpMcpEndpoint$Companion$connect$2.label = 4;
                                        objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                        obj29 = obj19;
                                        if (objListResources == obj29) {
                                            return obj29;
                                        }
                                        coroutine_suspended = obj29;
                                        map8 = map5;
                                        okHttpClient6 = okHttpClient5;
                                        companion6 = companion5;
                                        map9 = map7;
                                        list2 = arrayList;
                                        httpUrl6 = httpUrl5;
                                        str45 = str37;
                                        atomicLong7 = atomicLong6;
                                        continuation4 = continuation2;
                                        i15 = i13;
                                        obj33 = objListResources;
                                        str48 = str38;
                                        str44 = str29;
                                        i14 = i16;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        str46 = str42;
                                        str47 = str41;
                                        listEmptyList = (List) obj33;
                                        httpUrl8 = httpUrl6;
                                        companion5 = companion6;
                                        obj31 = coroutine_suspended;
                                        str50 = str48;
                                        continuation2 = continuation4;
                                        map7 = map9;
                                        i17 = i15;
                                        atomicLong8 = atomicLong7;
                                        map10 = map8;
                                        okHttpClient7 = okHttpClient6;
                                        str49 = str50;
                                        httpUrl7 = httpUrl8;
                                        obj30 = obj31;
                                    } else {
                                        Object obj3113 = obj19;
                                        int i21118 = i12;
                                        i17 = i13;
                                        AtomicLong atomicLong112 = atomicLong6;
                                        listEmptyList = CollectionsKt.emptyList();
                                        obj30 = obj3113;
                                        httpUrl7 = httpUrl5;
                                        str45 = str37;
                                        map10 = map5;
                                        okHttpClient7 = okHttpClient5;
                                        list2 = arrayList;
                                        str49 = str38;
                                        str44 = str29;
                                        i14 = i21118;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        atomicLong8 = atomicLong112;
                                        str46 = str42;
                                        str47 = str41;
                                    }
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                } while (!companion5.matchesId((JsonObject) next2, j2));
                                jsonObject9 = (JsonObject) next2;
                                if (jsonObject9 == null) {
                                    throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                }
                                Object obj3114 = obj15;
                                jsonElement4 = (JsonElement) jsonObject9.get(obj3114);
                                if (jsonElement4 != null) {
                                    if (jsonElement4 instanceof JsonObject) {
                                        jsonObject12 = (JsonObject) jsonElement4;
                                    } else {
                                        jsonObject12 = null;
                                    }
                                    if (jsonObject12 != null) {
                                        str56 = contentOrNull6;
                                    }
                                    throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                }
                                obj21 = obj16;
                                obj22 = obj13;
                                obj23 = jsonObject9.get(obj22);
                                if (obj23 instanceof JsonObject) {
                                    jsonObject10 = (JsonObject) obj23;
                                } else {
                                    jsonObject10 = null;
                                }
                                if (jsonObject10 == null) {
                                    throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                }
                                obj24 = jsonObject10.get((Object) "tools");
                                obj13 = obj22;
                                if (obj24 instanceof JsonArray) {
                                    iterable = (JsonArray) obj24;
                                } else {
                                    iterable = null;
                                }
                                if (iterable != null) {
                                    i18 = 0;
                                    while (r19.hasNext()) {
                                        int i21119 = i18;
                                        if (jsonElement8 instanceof JsonObject) {
                                            jsonObject11 = (JsonObject) jsonElement8;
                                        } else {
                                            jsonObject11 = null;
                                        }
                                        if (jsonObject11 != null) {
                                            arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                            Unit unit111 = Unit.INSTANCE;
                                        }
                                        i18 = i21119;
                                        obj21 = obj21;
                                    }
                                    obj25 = obj21;
                                    Unit unit112 = Unit.INSTANCE;
                                } else {
                                    obj25 = obj21;
                                }
                                obj26 = jsonObject10.get((Object) "nextCursor");
                                if (obj26 instanceof JsonPrimitive) {
                                    jsonPrimitive5 = (JsonPrimitive) obj26;
                                } else {
                                    jsonPrimitive5 = null;
                                }
                                if (jsonPrimitive5 != null) {
                                    t = 0;
                                } else {
                                    t = 0;
                                }
                                objectRef.element = t;
                                int i211110 = i11 + 1;
                                if (objectRef.element != 0) {
                                }
                                obj27 = jsonObject7.get("capabilities");
                                if (obj27 instanceof JsonObject) {
                                    map6 = (JsonObject) obj27;
                                } else {
                                    map6 = null;
                                }
                                map7 = map6;
                                if (map7 != null) {
                                    jsonElement5 = (JsonElement) map7.get("resources");
                                } else {
                                    jsonElement5 = null;
                                }
                                if (jsonElement5 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                    httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                    httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                    httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                    httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                    httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                    httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                    httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                    httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                    httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                    httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                    httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                    i16 = i12;
                                    httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                    httpMcpEndpoint$Companion$connect$2.label = 4;
                                    objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                    obj29 = obj19;
                                    if (objListResources == obj29) {
                                        return obj29;
                                    }
                                    coroutine_suspended = obj29;
                                    map8 = map5;
                                    okHttpClient6 = okHttpClient5;
                                    companion6 = companion5;
                                    map9 = map7;
                                    list2 = arrayList;
                                    httpUrl6 = httpUrl5;
                                    str45 = str37;
                                    atomicLong7 = atomicLong6;
                                    continuation4 = continuation2;
                                    i15 = i13;
                                    obj33 = objListResources;
                                    str48 = str38;
                                    str44 = str29;
                                    i14 = i16;
                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                    str46 = str42;
                                    str47 = str41;
                                    listEmptyList = (List) obj33;
                                    httpUrl8 = httpUrl6;
                                    companion5 = companion6;
                                    obj31 = coroutine_suspended;
                                    str50 = str48;
                                    continuation2 = continuation4;
                                    map7 = map9;
                                    i17 = i15;
                                    atomicLong8 = atomicLong7;
                                    map10 = map8;
                                    okHttpClient7 = okHttpClient6;
                                    str49 = str50;
                                    httpUrl7 = httpUrl8;
                                    obj30 = obj31;
                                } else {
                                    Object obj3115 = obj19;
                                    int i211111 = i12;
                                    i17 = i13;
                                    AtomicLong atomicLong113 = atomicLong6;
                                    listEmptyList = CollectionsKt.emptyList();
                                    obj30 = obj3115;
                                    httpUrl7 = httpUrl5;
                                    str45 = str37;
                                    map10 = map5;
                                    okHttpClient7 = okHttpClient5;
                                    list2 = arrayList;
                                    str49 = str38;
                                    str44 = str29;
                                    i14 = i211111;
                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                    atomicLong8 = atomicLong113;
                                    str46 = str42;
                                    str47 = str41;
                                }
                                if (map7 != null) {
                                    jsonElement7 = (JsonElement) map7.get("prompts");
                                } else {
                                    jsonElement7 = null;
                                }
                                if (jsonElement7 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                    httpMcpEndpoint$Companion$connect$4.label = 5;
                                    objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                    obj32 = obj30;
                                    if (objListPrompts == obj32) {
                                        return obj32;
                                    }
                                    httpUrl9 = httpUrl7;
                                    str51 = str49;
                                    i19 = i17;
                                    continuation4 = continuation2;
                                    okHttpClient8 = okHttpClient7;
                                    list3 = listEmptyList;
                                    obj33 = objListPrompts;
                                    listEmptyList3 = (List) obj33;
                                    i21 = i19;
                                    httpUrl11 = httpUrl9;
                                    str49 = str51;
                                    list6 = list3;
                                    okHttpClient7 = okHttpClient8;
                                    httpUrl10 = httpUrl11;
                                    list4 = list2;
                                    str52 = str47;
                                    str55 = str46;
                                    str53 = str45;
                                    str54 = str44;
                                    list5 = list6;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    listEmptyList2 = listEmptyList3;
                                    i20 = i14;
                                } else {
                                    list4 = list2;
                                    str52 = str47;
                                    str53 = str45;
                                    str54 = str44;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    list5 = listEmptyList;
                                    continuation4 = continuation2;
                                    listEmptyList2 = CollectionsKt.emptyList();
                                    httpUrl10 = httpUrl7;
                                    i20 = i14;
                                    str55 = str46;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (thM13178exceptionOrNullimpl == null) {
                                    break;
                                }
                                return objM13175constructorimpl;
                            case 2:
                                i4 = 0;
                                i5 = httpMcpEndpoint$Companion$connect$4.I$0;
                                String str60 = (String) httpMcpEndpoint$Companion$connect$4.L$10;
                                String str61 = (String) httpMcpEndpoint$Companion$connect$4.L$9;
                                str23 = (String) httpMcpEndpoint$Companion$connect$4.L$8;
                                String str62 = (String) httpMcpEndpoint$Companion$connect$4.L$7;
                                JsonObject jsonObject13 = (JsonObject) httpMcpEndpoint$Companion$connect$4.L$6;
                                httpUrl2 = (HttpUrl) httpMcpEndpoint$Companion$connect$4.L$5;
                                atomicLong2 = (AtomicLong) httpMcpEndpoint$Companion$connect$4.L$4;
                                companion2 = (Companion) httpMcpEndpoint$Companion$connect$4.L$3;
                                Map<String, String> map13 = (Map) httpMcpEndpoint$Companion$connect$4.L$2;
                                okHttpClient3 = (OkHttpClient) httpMcpEndpoint$Companion$connect$4.L$1;
                                str24 = (String) httpMcpEndpoint$Companion$connect$4.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj33);
                                    str18 = "params";
                                    str57 = "id";
                                    obj15 = "error";
                                    obj13 = "result";
                                    obj16 = "message";
                                    str11 = str62;
                                    jsonObject5 = jsonObject13;
                                    map3 = map13;
                                    str17 = str60;
                                    str21 = str61;
                                    obj2 = obj33;
                                    str19 = "2.0";
                                    str20 = "method";
                                    objPostRaw = obj2;
                                    str22 = "jsonrpc";
                                    obj14 = coroutine_suspended;
                                    z = true;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl((RawResponse) objPostRaw);
                                    break;
                                } catch (Throwable th12) {
                                    th = th12;
                                    str18 = "params";
                                    str57 = "id";
                                    obj15 = "error";
                                    obj13 = "result";
                                    obj16 = "message";
                                    str11 = str62;
                                    jsonObject5 = jsonObject13;
                                    map3 = map13;
                                    str17 = str60;
                                    str21 = str61;
                                    obj2 = obj33;
                                    str22 = "jsonrpc";
                                    str19 = "2.0";
                                    str20 = "method";
                                    obj14 = coroutine_suspended;
                                    z = true;
                                    Result.Companion companion114 = Result.INSTANCE;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                    if (thM13178exceptionOrNullimpl2 != null) {
                                        throw thM13178exceptionOrNullimpl2;
                                    }
                                    continuation3 = continuation;
                                    obj17 = obj14;
                                    i7 = 0;
                                    i8 = i5;
                                    str26 = str23;
                                    str27 = str17;
                                    atomicLong4 = atomicLong2;
                                    companion4 = companion2;
                                    okHttpClient5 = okHttpClient3;
                                    str28 = str24;
                                    arrayList = new ArrayList();
                                    map5 = map3;
                                    objectRef = new Ref.ObjectRef();
                                    jsonObject7 = jsonObject5;
                                    str29 = str11;
                                    i9 = i4;
                                    str30 = str21;
                                    httpUrl4 = httpUrl2;
                                    jIncrementAndGet = atomicLong4.incrementAndGet();
                                    JsonObjectBuilder jsonObjectBuilder12 = new JsonObjectBuilder();
                                    list = arrayList;
                                    JsonElementBuildersKt.put(jsonObjectBuilder12, str22, str19);
                                    str31 = str19;
                                    str32 = str22;
                                    str33 = str57;
                                    JsonElementBuildersKt.put(jsonObjectBuilder12, str33, Boxing.boxLong(jIncrementAndGet));
                                    JsonElementBuildersKt.put(jsonObjectBuilder12, str20, "tools/list");
                                    str34 = str20;
                                    str35 = str18;
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder12, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3116) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj3116);
                                        }
                                    });
                                    String string12 = jsonObjectBuilder12.build().toString();
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                    atomicLong5 = atomicLong4;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                    str36 = str30;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                    objectRef2 = objectRef;
                                    i10 = i8;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                    int i211112 = i7;
                                    httpMcpEndpoint$Companion$connect$4.I$1 = i211112;
                                    i11 = i211112;
                                    jsonObject8 = jsonObject7;
                                    httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                    httpMcpEndpoint$Companion$connect$4.label = 3;
                                    objPostRaw2 = companion4.postRaw(httpUrl4, string12, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                    obj18 = obj17;
                                    if (objPostRaw2 == obj18) {
                                        return obj18;
                                    }
                                    i12 = i10;
                                    obj19 = obj18;
                                    str37 = str26;
                                    str18 = str35;
                                    httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                    str57 = str33;
                                    jsonObject7 = jsonObject8;
                                    objectRef = objectRef2;
                                    atomicLong6 = atomicLong5;
                                    str38 = str28;
                                    str39 = str27;
                                    arrayList = list;
                                    companion5 = companion4;
                                    httpUrl5 = httpUrl4;
                                    j2 = jIncrementAndGet;
                                    Continuation<? super Result<HttpMcpEndpoint>> continuation11 = continuation3;
                                    obj20 = objPostRaw2;
                                    str40 = str36;
                                    i13 = i9;
                                    continuation2 = continuation11;
                                    rawResponse2 = (RawResponse) obj20;
                                    str41 = str39;
                                    code2 = rawResponse2.getCode();
                                    str42 = str40;
                                    if (200 <= code2) {
                                        break;
                                    }
                                    if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                        throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                    }
                                    it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                        } else {
                                            next2 = null;
                                        }
                                        jsonObject9 = (JsonObject) next2;
                                        if (jsonObject9 == null) {
                                            throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                        }
                                        Object obj3116 = obj15;
                                        jsonElement4 = (JsonElement) jsonObject9.get(obj3116);
                                        if (jsonElement4 != null) {
                                            if (jsonElement4 instanceof JsonObject) {
                                                jsonObject12 = (JsonObject) jsonElement4;
                                            } else {
                                                jsonObject12 = null;
                                            }
                                            if (jsonObject12 != null) {
                                                str56 = contentOrNull6;
                                            }
                                            throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                        }
                                        obj21 = obj16;
                                        obj22 = obj13;
                                        obj23 = jsonObject9.get(obj22);
                                        if (obj23 instanceof JsonObject) {
                                            jsonObject10 = (JsonObject) obj23;
                                        } else {
                                            jsonObject10 = null;
                                        }
                                        if (jsonObject10 == null) {
                                            throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                        }
                                        obj24 = jsonObject10.get((Object) "tools");
                                        obj13 = obj22;
                                        if (obj24 instanceof JsonArray) {
                                            iterable = (JsonArray) obj24;
                                        } else {
                                            iterable = null;
                                        }
                                        if (iterable != null) {
                                            i18 = 0;
                                            while (r19.hasNext()) {
                                                int i211113 = i18;
                                                if (jsonElement8 instanceof JsonObject) {
                                                    jsonObject11 = (JsonObject) jsonElement8;
                                                } else {
                                                    jsonObject11 = null;
                                                }
                                                if (jsonObject11 != null) {
                                                    arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                    Unit unit113 = Unit.INSTANCE;
                                                }
                                                i18 = i211113;
                                                obj21 = obj21;
                                            }
                                            obj25 = obj21;
                                            Unit unit114 = Unit.INSTANCE;
                                        } else {
                                            obj25 = obj21;
                                        }
                                        obj26 = jsonObject10.get((Object) "nextCursor");
                                        if (obj26 instanceof JsonPrimitive) {
                                            jsonPrimitive5 = (JsonPrimitive) obj26;
                                        } else {
                                            jsonPrimitive5 = null;
                                        }
                                        if (jsonPrimitive5 != null) {
                                            t = 0;
                                        } else {
                                            t = 0;
                                        }
                                        objectRef.element = t;
                                        int i211114 = i11 + 1;
                                        if (objectRef.element != 0) {
                                        }
                                        obj27 = jsonObject7.get("capabilities");
                                        if (obj27 instanceof JsonObject) {
                                            map6 = (JsonObject) obj27;
                                        } else {
                                            map6 = null;
                                        }
                                        map7 = map6;
                                        if (map7 != null) {
                                            jsonElement5 = (JsonElement) map7.get("resources");
                                        } else {
                                            jsonElement5 = null;
                                        }
                                        if (jsonElement5 instanceof JsonObject) {
                                            httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                            httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                            httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                            httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                            httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                            httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                            httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                            httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                            httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                            httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                            httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                            httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                            i16 = i12;
                                            httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                            httpMcpEndpoint$Companion$connect$2.label = 4;
                                            objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                            obj29 = obj19;
                                            if (objListResources == obj29) {
                                                return obj29;
                                            }
                                            coroutine_suspended = obj29;
                                            map8 = map5;
                                            okHttpClient6 = okHttpClient5;
                                            companion6 = companion5;
                                            map9 = map7;
                                            list2 = arrayList;
                                            httpUrl6 = httpUrl5;
                                            str45 = str37;
                                            atomicLong7 = atomicLong6;
                                            continuation4 = continuation2;
                                            i15 = i13;
                                            obj33 = objListResources;
                                            str48 = str38;
                                            str44 = str29;
                                            i14 = i16;
                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                            str46 = str42;
                                            str47 = str41;
                                            listEmptyList = (List) obj33;
                                            httpUrl8 = httpUrl6;
                                            companion5 = companion6;
                                            obj31 = coroutine_suspended;
                                            str50 = str48;
                                            continuation2 = continuation4;
                                            map7 = map9;
                                            i17 = i15;
                                            atomicLong8 = atomicLong7;
                                            map10 = map8;
                                            okHttpClient7 = okHttpClient6;
                                            str49 = str50;
                                            httpUrl7 = httpUrl8;
                                            obj30 = obj31;
                                        } else {
                                            Object obj3117 = obj19;
                                            int i211115 = i12;
                                            i17 = i13;
                                            AtomicLong atomicLong114 = atomicLong6;
                                            listEmptyList = CollectionsKt.emptyList();
                                            obj30 = obj3117;
                                            httpUrl7 = httpUrl5;
                                            str45 = str37;
                                            map10 = map5;
                                            okHttpClient7 = okHttpClient5;
                                            list2 = arrayList;
                                            str49 = str38;
                                            str44 = str29;
                                            i14 = i211115;
                                            httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                            atomicLong8 = atomicLong114;
                                            str46 = str42;
                                            str47 = str41;
                                        }
                                        if (map7 != null) {
                                            jsonElement7 = (JsonElement) map7.get("prompts");
                                        } else {
                                            jsonElement7 = null;
                                        }
                                        if (jsonElement7 instanceof JsonObject) {
                                            httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                            httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                            httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                            httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                            httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                            httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                            httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                            httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                            httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                            httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                            httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                            httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                            httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                            httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                            httpMcpEndpoint$Companion$connect$4.label = 5;
                                            objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                            obj32 = obj30;
                                            if (objListPrompts == obj32) {
                                                return obj32;
                                            }
                                            httpUrl9 = httpUrl7;
                                            str51 = str49;
                                            i19 = i17;
                                            continuation4 = continuation2;
                                            okHttpClient8 = okHttpClient7;
                                            list3 = listEmptyList;
                                            obj33 = objListPrompts;
                                            listEmptyList3 = (List) obj33;
                                            i21 = i19;
                                            httpUrl11 = httpUrl9;
                                            str49 = str51;
                                            list6 = list3;
                                            okHttpClient7 = okHttpClient8;
                                            httpUrl10 = httpUrl11;
                                            list4 = list2;
                                            str52 = str47;
                                            str55 = str46;
                                            str53 = str45;
                                            str54 = str44;
                                            list5 = list6;
                                            atomicLong9 = atomicLong8;
                                            map11 = map10;
                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                            listEmptyList2 = listEmptyList3;
                                            i20 = i14;
                                        } else {
                                            list4 = list2;
                                            str52 = str47;
                                            str53 = str45;
                                            str54 = str44;
                                            atomicLong9 = atomicLong8;
                                            map11 = map10;
                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                            list5 = listEmptyList;
                                            continuation4 = continuation2;
                                            listEmptyList2 = CollectionsKt.emptyList();
                                            httpUrl10 = httpUrl7;
                                            i20 = i14;
                                            str55 = str46;
                                        }
                                        objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                        if (thM13178exceptionOrNullimpl == null) {
                                            break;
                                        }
                                        return objM13175constructorimpl;
                                    } while (!companion5.matchesId((JsonObject) next2, j2));
                                    jsonObject9 = (JsonObject) next2;
                                    if (jsonObject9 == null) {
                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                    }
                                    Object obj3118 = obj15;
                                    jsonElement4 = (JsonElement) jsonObject9.get(obj3118);
                                    if (jsonElement4 != null) {
                                        if (jsonElement4 instanceof JsonObject) {
                                            jsonObject12 = (JsonObject) jsonElement4;
                                        } else {
                                            jsonObject12 = null;
                                        }
                                        if (jsonObject12 != null) {
                                            str56 = contentOrNull6;
                                        }
                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                    }
                                    obj21 = obj16;
                                    obj22 = obj13;
                                    obj23 = jsonObject9.get(obj22);
                                    if (obj23 instanceof JsonObject) {
                                        jsonObject10 = (JsonObject) obj23;
                                    } else {
                                        jsonObject10 = null;
                                    }
                                    if (jsonObject10 == null) {
                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                    }
                                    obj24 = jsonObject10.get((Object) "tools");
                                    obj13 = obj22;
                                    if (obj24 instanceof JsonArray) {
                                        iterable = (JsonArray) obj24;
                                    } else {
                                        iterable = null;
                                    }
                                    if (iterable != null) {
                                        i18 = 0;
                                        while (r19.hasNext()) {
                                            int i211116 = i18;
                                            if (jsonElement8 instanceof JsonObject) {
                                                jsonObject11 = (JsonObject) jsonElement8;
                                            } else {
                                                jsonObject11 = null;
                                            }
                                            if (jsonObject11 != null) {
                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                Unit unit115 = Unit.INSTANCE;
                                            }
                                            i18 = i211116;
                                            obj21 = obj21;
                                        }
                                        obj25 = obj21;
                                        Unit unit116 = Unit.INSTANCE;
                                    } else {
                                        obj25 = obj21;
                                    }
                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                    if (obj26 instanceof JsonPrimitive) {
                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                    } else {
                                        jsonPrimitive5 = null;
                                    }
                                    if (jsonPrimitive5 != null) {
                                        t = 0;
                                    } else {
                                        t = 0;
                                    }
                                    objectRef.element = t;
                                    int i211117 = i11 + 1;
                                    if (objectRef.element != 0) {
                                    }
                                    obj27 = jsonObject7.get("capabilities");
                                    if (obj27 instanceof JsonObject) {
                                        map6 = (JsonObject) obj27;
                                    } else {
                                        map6 = null;
                                    }
                                    map7 = map6;
                                    if (map7 != null) {
                                        jsonElement5 = (JsonElement) map7.get("resources");
                                    } else {
                                        jsonElement5 = null;
                                    }
                                    if (jsonElement5 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        i16 = i12;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                        httpMcpEndpoint$Companion$connect$2.label = 4;
                                        objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                        obj29 = obj19;
                                        if (objListResources == obj29) {
                                            return obj29;
                                        }
                                        coroutine_suspended = obj29;
                                        map8 = map5;
                                        okHttpClient6 = okHttpClient5;
                                        companion6 = companion5;
                                        map9 = map7;
                                        list2 = arrayList;
                                        httpUrl6 = httpUrl5;
                                        str45 = str37;
                                        atomicLong7 = atomicLong6;
                                        continuation4 = continuation2;
                                        i15 = i13;
                                        obj33 = objListResources;
                                        str48 = str38;
                                        str44 = str29;
                                        i14 = i16;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        str46 = str42;
                                        str47 = str41;
                                        listEmptyList = (List) obj33;
                                        httpUrl8 = httpUrl6;
                                        companion5 = companion6;
                                        obj31 = coroutine_suspended;
                                        str50 = str48;
                                        continuation2 = continuation4;
                                        map7 = map9;
                                        i17 = i15;
                                        atomicLong8 = atomicLong7;
                                        map10 = map8;
                                        okHttpClient7 = okHttpClient6;
                                        str49 = str50;
                                        httpUrl7 = httpUrl8;
                                        obj30 = obj31;
                                    } else {
                                        Object obj3119 = obj19;
                                        int i211118 = i12;
                                        i17 = i13;
                                        AtomicLong atomicLong115 = atomicLong6;
                                        listEmptyList = CollectionsKt.emptyList();
                                        obj30 = obj3119;
                                        httpUrl7 = httpUrl5;
                                        str45 = str37;
                                        map10 = map5;
                                        okHttpClient7 = okHttpClient5;
                                        list2 = arrayList;
                                        str49 = str38;
                                        str44 = str29;
                                        i14 = i211118;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        atomicLong8 = atomicLong115;
                                        str46 = str42;
                                        str47 = str41;
                                    }
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                }
                                thM13178exceptionOrNullimpl2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
                                if (thM13178exceptionOrNullimpl2 != null) {
                                    throw thM13178exceptionOrNullimpl2;
                                }
                                continuation3 = continuation;
                                obj17 = obj14;
                                i7 = 0;
                                i8 = i5;
                                str26 = str23;
                                str27 = str17;
                                atomicLong4 = atomicLong2;
                                companion4 = companion2;
                                okHttpClient5 = okHttpClient3;
                                str28 = str24;
                                arrayList = new ArrayList();
                                map5 = map3;
                                objectRef = new Ref.ObjectRef();
                                jsonObject7 = jsonObject5;
                                str29 = str11;
                                i9 = i4;
                                str30 = str21;
                                httpUrl4 = httpUrl2;
                                jIncrementAndGet = atomicLong4.incrementAndGet();
                                JsonObjectBuilder jsonObjectBuilder13 = new JsonObjectBuilder();
                                list = arrayList;
                                JsonElementBuildersKt.put(jsonObjectBuilder13, str22, str19);
                                str31 = str19;
                                str32 = str22;
                                str33 = str57;
                                JsonElementBuildersKt.put(jsonObjectBuilder13, str33, Boxing.boxLong(jIncrementAndGet));
                                JsonElementBuildersKt.put(jsonObjectBuilder13, str20, "tools/list");
                                str34 = str20;
                                str35 = str18;
                                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder13, str35, new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj31110) {
                                        return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj31110);
                                    }
                                });
                                String string13 = jsonObjectBuilder13.build().toString();
                                httpMcpEndpoint$Companion$connect$4.L$0 = str28;
                                httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient5;
                                httpMcpEndpoint$Companion$connect$4.L$2 = map5;
                                httpMcpEndpoint$Companion$connect$4.L$3 = companion4;
                                atomicLong5 = atomicLong4;
                                httpMcpEndpoint$Companion$connect$4.L$4 = atomicLong5;
                                httpMcpEndpoint$Companion$connect$4.L$5 = httpUrl4;
                                httpMcpEndpoint$Companion$connect$4.L$6 = jsonObject7;
                                httpMcpEndpoint$Companion$connect$4.L$7 = str29;
                                httpMcpEndpoint$Companion$connect$4.L$8 = str26;
                                httpMcpEndpoint$Companion$connect$4.L$9 = str30;
                                httpMcpEndpoint$Companion$connect$4.L$10 = str27;
                                str36 = str30;
                                httpMcpEndpoint$Companion$connect$4.L$11 = list;
                                httpMcpEndpoint$Companion$connect$4.L$12 = objectRef;
                                objectRef2 = objectRef;
                                i10 = i8;
                                httpMcpEndpoint$Companion$connect$4.I$0 = i10;
                                int i211119 = i7;
                                httpMcpEndpoint$Companion$connect$4.I$1 = i211119;
                                i11 = i211119;
                                jsonObject8 = jsonObject7;
                                httpMcpEndpoint$Companion$connect$4.J$0 = jIncrementAndGet;
                                httpMcpEndpoint$Companion$connect$4.label = 3;
                                objPostRaw2 = companion4.postRaw(httpUrl4, string13, map5, i10, okHttpClient5, str26, str29, httpMcpEndpoint$Companion$connect$4);
                                obj18 = obj17;
                                if (objPostRaw2 == obj18) {
                                    return obj18;
                                }
                                i12 = i10;
                                obj19 = obj18;
                                str37 = str26;
                                str18 = str35;
                                httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                str57 = str33;
                                jsonObject7 = jsonObject8;
                                objectRef = objectRef2;
                                atomicLong6 = atomicLong5;
                                str38 = str28;
                                str39 = str27;
                                arrayList = list;
                                companion5 = companion4;
                                httpUrl5 = httpUrl4;
                                j2 = jIncrementAndGet;
                                Continuation<? super Result<HttpMcpEndpoint>> continuation12 = continuation3;
                                obj20 = objPostRaw2;
                                str40 = str36;
                                i13 = i9;
                                continuation2 = continuation12;
                                rawResponse2 = (RawResponse) obj20;
                                str41 = str39;
                                code2 = rawResponse2.getCode();
                                str42 = str40;
                                if (200 <= code2) {
                                    break;
                                }
                                if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                }
                                it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    jsonObject9 = (JsonObject) next2;
                                    if (jsonObject9 == null) {
                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                    }
                                    Object obj31110 = obj15;
                                    jsonElement4 = (JsonElement) jsonObject9.get(obj31110);
                                    if (jsonElement4 != null) {
                                        if (jsonElement4 instanceof JsonObject) {
                                            jsonObject12 = (JsonObject) jsonElement4;
                                        } else {
                                            jsonObject12 = null;
                                        }
                                        if (jsonObject12 != null) {
                                            str56 = contentOrNull6;
                                        }
                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                    }
                                    obj21 = obj16;
                                    obj22 = obj13;
                                    obj23 = jsonObject9.get(obj22);
                                    if (obj23 instanceof JsonObject) {
                                        jsonObject10 = (JsonObject) obj23;
                                    } else {
                                        jsonObject10 = null;
                                    }
                                    if (jsonObject10 == null) {
                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                    }
                                    obj24 = jsonObject10.get((Object) "tools");
                                    obj13 = obj22;
                                    if (obj24 instanceof JsonArray) {
                                        iterable = (JsonArray) obj24;
                                    } else {
                                        iterable = null;
                                    }
                                    if (iterable != null) {
                                        i18 = 0;
                                        while (r19.hasNext()) {
                                            int i2111110 = i18;
                                            if (jsonElement8 instanceof JsonObject) {
                                                jsonObject11 = (JsonObject) jsonElement8;
                                            } else {
                                                jsonObject11 = null;
                                            }
                                            if (jsonObject11 != null) {
                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                Unit unit117 = Unit.INSTANCE;
                                            }
                                            i18 = i2111110;
                                            obj21 = obj21;
                                        }
                                        obj25 = obj21;
                                        Unit unit118 = Unit.INSTANCE;
                                    } else {
                                        obj25 = obj21;
                                    }
                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                    if (obj26 instanceof JsonPrimitive) {
                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                    } else {
                                        jsonPrimitive5 = null;
                                    }
                                    if (jsonPrimitive5 != null) {
                                        t = 0;
                                    } else {
                                        t = 0;
                                    }
                                    objectRef.element = t;
                                    int i2111111 = i11 + 1;
                                    if (objectRef.element != 0) {
                                    }
                                    obj27 = jsonObject7.get("capabilities");
                                    if (obj27 instanceof JsonObject) {
                                        map6 = (JsonObject) obj27;
                                    } else {
                                        map6 = null;
                                    }
                                    map7 = map6;
                                    if (map7 != null) {
                                        jsonElement5 = (JsonElement) map7.get("resources");
                                    } else {
                                        jsonElement5 = null;
                                    }
                                    if (jsonElement5 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        i16 = i12;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                        httpMcpEndpoint$Companion$connect$2.label = 4;
                                        objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                        obj29 = obj19;
                                        if (objListResources == obj29) {
                                            return obj29;
                                        }
                                        coroutine_suspended = obj29;
                                        map8 = map5;
                                        okHttpClient6 = okHttpClient5;
                                        companion6 = companion5;
                                        map9 = map7;
                                        list2 = arrayList;
                                        httpUrl6 = httpUrl5;
                                        str45 = str37;
                                        atomicLong7 = atomicLong6;
                                        continuation4 = continuation2;
                                        i15 = i13;
                                        obj33 = objListResources;
                                        str48 = str38;
                                        str44 = str29;
                                        i14 = i16;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        str46 = str42;
                                        str47 = str41;
                                        listEmptyList = (List) obj33;
                                        httpUrl8 = httpUrl6;
                                        companion5 = companion6;
                                        obj31 = coroutine_suspended;
                                        str50 = str48;
                                        continuation2 = continuation4;
                                        map7 = map9;
                                        i17 = i15;
                                        atomicLong8 = atomicLong7;
                                        map10 = map8;
                                        okHttpClient7 = okHttpClient6;
                                        str49 = str50;
                                        httpUrl7 = httpUrl8;
                                        obj30 = obj31;
                                    } else {
                                        Object obj31111 = obj19;
                                        int i2111112 = i12;
                                        i17 = i13;
                                        AtomicLong atomicLong116 = atomicLong6;
                                        listEmptyList = CollectionsKt.emptyList();
                                        obj30 = obj31111;
                                        httpUrl7 = httpUrl5;
                                        str45 = str37;
                                        map10 = map5;
                                        okHttpClient7 = okHttpClient5;
                                        list2 = arrayList;
                                        str49 = str38;
                                        str44 = str29;
                                        i14 = i2111112;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        atomicLong8 = atomicLong116;
                                        str46 = str42;
                                        str47 = str41;
                                    }
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                } while (!companion5.matchesId((JsonObject) next2, j2));
                                jsonObject9 = (JsonObject) next2;
                                if (jsonObject9 == null) {
                                    throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                }
                                Object obj31112 = obj15;
                                jsonElement4 = (JsonElement) jsonObject9.get(obj31112);
                                if (jsonElement4 != null) {
                                    if (jsonElement4 instanceof JsonObject) {
                                        jsonObject12 = (JsonObject) jsonElement4;
                                    } else {
                                        jsonObject12 = null;
                                    }
                                    if (jsonObject12 != null) {
                                        str56 = contentOrNull6;
                                    }
                                    throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                }
                                obj21 = obj16;
                                obj22 = obj13;
                                obj23 = jsonObject9.get(obj22);
                                if (obj23 instanceof JsonObject) {
                                    jsonObject10 = (JsonObject) obj23;
                                } else {
                                    jsonObject10 = null;
                                }
                                if (jsonObject10 == null) {
                                    throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                }
                                obj24 = jsonObject10.get((Object) "tools");
                                obj13 = obj22;
                                if (obj24 instanceof JsonArray) {
                                    iterable = (JsonArray) obj24;
                                } else {
                                    iterable = null;
                                }
                                if (iterable != null) {
                                    i18 = 0;
                                    while (r19.hasNext()) {
                                        int i2111113 = i18;
                                        if (jsonElement8 instanceof JsonObject) {
                                            jsonObject11 = (JsonObject) jsonElement8;
                                        } else {
                                            jsonObject11 = null;
                                        }
                                        if (jsonObject11 != null) {
                                            arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                            Unit unit119 = Unit.INSTANCE;
                                        }
                                        i18 = i2111113;
                                        obj21 = obj21;
                                    }
                                    obj25 = obj21;
                                    Unit unit1110 = Unit.INSTANCE;
                                } else {
                                    obj25 = obj21;
                                }
                                obj26 = jsonObject10.get((Object) "nextCursor");
                                if (obj26 instanceof JsonPrimitive) {
                                    jsonPrimitive5 = (JsonPrimitive) obj26;
                                } else {
                                    jsonPrimitive5 = null;
                                }
                                if (jsonPrimitive5 != null) {
                                    t = 0;
                                } else {
                                    t = 0;
                                }
                                objectRef.element = t;
                                int i2111114 = i11 + 1;
                                if (objectRef.element != 0) {
                                }
                                obj27 = jsonObject7.get("capabilities");
                                if (obj27 instanceof JsonObject) {
                                    map6 = (JsonObject) obj27;
                                } else {
                                    map6 = null;
                                }
                                map7 = map6;
                                if (map7 != null) {
                                    jsonElement5 = (JsonElement) map7.get("resources");
                                } else {
                                    jsonElement5 = null;
                                }
                                if (jsonElement5 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                    httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                    httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                    httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                    httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                    httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                    httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                    httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                    httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                    httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                    httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                    httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                    i16 = i12;
                                    httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                    httpMcpEndpoint$Companion$connect$2.label = 4;
                                    objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                    obj29 = obj19;
                                    if (objListResources == obj29) {
                                        return obj29;
                                    }
                                    coroutine_suspended = obj29;
                                    map8 = map5;
                                    okHttpClient6 = okHttpClient5;
                                    companion6 = companion5;
                                    map9 = map7;
                                    list2 = arrayList;
                                    httpUrl6 = httpUrl5;
                                    str45 = str37;
                                    atomicLong7 = atomicLong6;
                                    continuation4 = continuation2;
                                    i15 = i13;
                                    obj33 = objListResources;
                                    str48 = str38;
                                    str44 = str29;
                                    i14 = i16;
                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                    str46 = str42;
                                    str47 = str41;
                                    listEmptyList = (List) obj33;
                                    httpUrl8 = httpUrl6;
                                    companion5 = companion6;
                                    obj31 = coroutine_suspended;
                                    str50 = str48;
                                    continuation2 = continuation4;
                                    map7 = map9;
                                    i17 = i15;
                                    atomicLong8 = atomicLong7;
                                    map10 = map8;
                                    okHttpClient7 = okHttpClient6;
                                    str49 = str50;
                                    httpUrl7 = httpUrl8;
                                    obj30 = obj31;
                                } else {
                                    Object obj31113 = obj19;
                                    int i2111115 = i12;
                                    i17 = i13;
                                    AtomicLong atomicLong117 = atomicLong6;
                                    listEmptyList = CollectionsKt.emptyList();
                                    obj30 = obj31113;
                                    httpUrl7 = httpUrl5;
                                    str45 = str37;
                                    map10 = map5;
                                    okHttpClient7 = okHttpClient5;
                                    list2 = arrayList;
                                    str49 = str38;
                                    str44 = str29;
                                    i14 = i2111115;
                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                    atomicLong8 = atomicLong117;
                                    str46 = str42;
                                    str47 = str41;
                                }
                                if (map7 != null) {
                                    jsonElement7 = (JsonElement) map7.get("prompts");
                                } else {
                                    jsonElement7 = null;
                                }
                                if (jsonElement7 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                    httpMcpEndpoint$Companion$connect$4.label = 5;
                                    objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                    obj32 = obj30;
                                    if (objListPrompts == obj32) {
                                        return obj32;
                                    }
                                    httpUrl9 = httpUrl7;
                                    str51 = str49;
                                    i19 = i17;
                                    continuation4 = continuation2;
                                    okHttpClient8 = okHttpClient7;
                                    list3 = listEmptyList;
                                    obj33 = objListPrompts;
                                    listEmptyList3 = (List) obj33;
                                    i21 = i19;
                                    httpUrl11 = httpUrl9;
                                    str49 = str51;
                                    list6 = list3;
                                    okHttpClient7 = okHttpClient8;
                                    httpUrl10 = httpUrl11;
                                    list4 = list2;
                                    str52 = str47;
                                    str55 = str46;
                                    str53 = str45;
                                    str54 = str44;
                                    list5 = list6;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    listEmptyList2 = listEmptyList3;
                                    i20 = i14;
                                } else {
                                    list4 = list2;
                                    str52 = str47;
                                    str53 = str45;
                                    str54 = str44;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    list5 = listEmptyList;
                                    continuation4 = continuation2;
                                    listEmptyList2 = CollectionsKt.emptyList();
                                    httpUrl10 = httpUrl7;
                                    i20 = i14;
                                    str55 = str46;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (thM13178exceptionOrNullimpl == null) {
                                    break;
                                }
                                return objM13175constructorimpl;
                            case 3:
                                j2 = httpMcpEndpoint$Companion$connect$4.J$0;
                                int i33 = httpMcpEndpoint$Companion$connect$4.I$1;
                                int i34 = httpMcpEndpoint$Companion$connect$4.I$0;
                                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) httpMcpEndpoint$Companion$connect$4.L$12;
                                List list7 = (List) httpMcpEndpoint$Companion$connect$4.L$11;
                                String str63 = (String) httpMcpEndpoint$Companion$connect$4.L$10;
                                String str64 = (String) httpMcpEndpoint$Companion$connect$4.L$9;
                                String str65 = (String) httpMcpEndpoint$Companion$connect$4.L$8;
                                String str66 = (String) httpMcpEndpoint$Companion$connect$4.L$7;
                                JsonObject jsonObject14 = (JsonObject) httpMcpEndpoint$Companion$connect$4.L$6;
                                HttpUrl httpUrl20 = (HttpUrl) httpMcpEndpoint$Companion$connect$4.L$5;
                                AtomicLong atomicLong20 = (AtomicLong) httpMcpEndpoint$Companion$connect$4.L$4;
                                Companion companion21 = (Companion) httpMcpEndpoint$Companion$connect$4.L$3;
                                Map<String, String> map14 = (Map) httpMcpEndpoint$Companion$connect$4.L$2;
                                OkHttpClient okHttpClient10 = (OkHttpClient) httpMcpEndpoint$Companion$connect$4.L$1;
                                String str67 = (String) httpMcpEndpoint$Companion$connect$4.L$0;
                                ResultKt.throwOnFailure(obj33);
                                i13 = 0;
                                jsonObject7 = jsonObject14;
                                continuation2 = continuation4;
                                str32 = "jsonrpc";
                                str31 = "2.0";
                                str34 = "method";
                                str18 = "params";
                                str57 = "id";
                                obj15 = "error";
                                obj13 = "result";
                                i11 = i33;
                                i12 = i34;
                                httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                obj2 = obj33;
                                obj19 = coroutine_suspended;
                                obj16 = "message";
                                httpUrl5 = httpUrl20;
                                companion5 = companion21;
                                map5 = map14;
                                okHttpClient5 = okHttpClient10;
                                z = true;
                                arrayList = list7;
                                str39 = str63;
                                str40 = str64;
                                str37 = str65;
                                str29 = str66;
                                str38 = str67;
                                obj20 = obj2;
                                atomicLong6 = atomicLong20;
                                objectRef = objectRef3;
                                rawResponse2 = (RawResponse) obj20;
                                str41 = str39;
                                code2 = rawResponse2.getCode();
                                str42 = str40;
                                if (200 <= code2) {
                                    break;
                                }
                                if (!((200 <= code2 || code2 >= 300) ? false : z)) {
                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse2.getCode(), null, 2, null);
                                }
                                it2 = companion5.parseMessages(rawResponse2.getBody()).iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    } else {
                                        next2 = null;
                                    }
                                    jsonObject9 = (JsonObject) next2;
                                    if (jsonObject9 == null) {
                                        throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                    }
                                    Object obj31114 = obj15;
                                    jsonElement4 = (JsonElement) jsonObject9.get(obj31114);
                                    if (jsonElement4 != null) {
                                        if (jsonElement4 instanceof JsonObject) {
                                            jsonObject12 = (JsonObject) jsonElement4;
                                        } else {
                                            jsonObject12 = null;
                                        }
                                        if (jsonObject12 != null) {
                                            str56 = contentOrNull6;
                                        }
                                        throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                    }
                                    obj21 = obj16;
                                    obj22 = obj13;
                                    obj23 = jsonObject9.get(obj22);
                                    if (obj23 instanceof JsonObject) {
                                        jsonObject10 = (JsonObject) obj23;
                                    } else {
                                        jsonObject10 = null;
                                    }
                                    if (jsonObject10 == null) {
                                        throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                    }
                                    obj24 = jsonObject10.get((Object) "tools");
                                    obj13 = obj22;
                                    if (obj24 instanceof JsonArray) {
                                        iterable = (JsonArray) obj24;
                                    } else {
                                        iterable = null;
                                    }
                                    if (iterable != null) {
                                        i18 = 0;
                                        while (r19.hasNext()) {
                                            int i2111116 = i18;
                                            if (jsonElement8 instanceof JsonObject) {
                                                jsonObject11 = (JsonObject) jsonElement8;
                                            } else {
                                                jsonObject11 = null;
                                            }
                                            if (jsonObject11 != null) {
                                                arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                                Unit unit1111 = Unit.INSTANCE;
                                            }
                                            i18 = i2111116;
                                            obj21 = obj21;
                                        }
                                        obj25 = obj21;
                                        Unit unit1112 = Unit.INSTANCE;
                                    } else {
                                        obj25 = obj21;
                                    }
                                    obj26 = jsonObject10.get((Object) "nextCursor");
                                    if (obj26 instanceof JsonPrimitive) {
                                        jsonPrimitive5 = (JsonPrimitive) obj26;
                                    } else {
                                        jsonPrimitive5 = null;
                                    }
                                    if (jsonPrimitive5 != null) {
                                        t = 0;
                                    } else {
                                        t = 0;
                                    }
                                    objectRef.element = t;
                                    int i2111117 = i11 + 1;
                                    if (objectRef.element != 0) {
                                    }
                                    obj27 = jsonObject7.get("capabilities");
                                    if (obj27 instanceof JsonObject) {
                                        map6 = (JsonObject) obj27;
                                    } else {
                                        map6 = null;
                                    }
                                    map7 = map6;
                                    if (map7 != null) {
                                        jsonElement5 = (JsonElement) map7.get("resources");
                                    } else {
                                        jsonElement5 = null;
                                    }
                                    if (jsonElement5 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        i16 = i12;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                        httpMcpEndpoint$Companion$connect$2.label = 4;
                                        objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                        obj29 = obj19;
                                        if (objListResources == obj29) {
                                            return obj29;
                                        }
                                        coroutine_suspended = obj29;
                                        map8 = map5;
                                        okHttpClient6 = okHttpClient5;
                                        companion6 = companion5;
                                        map9 = map7;
                                        list2 = arrayList;
                                        httpUrl6 = httpUrl5;
                                        str45 = str37;
                                        atomicLong7 = atomicLong6;
                                        continuation4 = continuation2;
                                        i15 = i13;
                                        obj33 = objListResources;
                                        str48 = str38;
                                        str44 = str29;
                                        i14 = i16;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        str46 = str42;
                                        str47 = str41;
                                        listEmptyList = (List) obj33;
                                        httpUrl8 = httpUrl6;
                                        companion5 = companion6;
                                        obj31 = coroutine_suspended;
                                        str50 = str48;
                                        continuation2 = continuation4;
                                        map7 = map9;
                                        i17 = i15;
                                        atomicLong8 = atomicLong7;
                                        map10 = map8;
                                        okHttpClient7 = okHttpClient6;
                                        str49 = str50;
                                        httpUrl7 = httpUrl8;
                                        obj30 = obj31;
                                    } else {
                                        Object obj31115 = obj19;
                                        int i2111118 = i12;
                                        i17 = i13;
                                        AtomicLong atomicLong118 = atomicLong6;
                                        listEmptyList = CollectionsKt.emptyList();
                                        obj30 = obj31115;
                                        httpUrl7 = httpUrl5;
                                        str45 = str37;
                                        map10 = map5;
                                        okHttpClient7 = okHttpClient5;
                                        list2 = arrayList;
                                        str49 = str38;
                                        str44 = str29;
                                        i14 = i2111118;
                                        httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                        atomicLong8 = atomicLong118;
                                        str46 = str42;
                                        str47 = str41;
                                    }
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                } while (!companion5.matchesId((JsonObject) next2, j2));
                                jsonObject9 = (JsonObject) next2;
                                if (jsonObject9 == null) {
                                    throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                }
                                Object obj31116 = obj15;
                                jsonElement4 = (JsonElement) jsonObject9.get(obj31116);
                                if (jsonElement4 != null) {
                                    if (jsonElement4 instanceof JsonObject) {
                                        jsonObject12 = (JsonObject) jsonElement4;
                                    } else {
                                        jsonObject12 = null;
                                    }
                                    if (jsonObject12 != null) {
                                        str56 = contentOrNull6;
                                    }
                                    throw new McpClientException("MCP tools/list rejected: " + str56, null, 2, null);
                                }
                                obj21 = obj16;
                                obj22 = obj13;
                                obj23 = jsonObject9.get(obj22);
                                if (obj23 instanceof JsonObject) {
                                    jsonObject10 = (JsonObject) obj23;
                                } else {
                                    jsonObject10 = null;
                                }
                                if (jsonObject10 == null) {
                                    throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                }
                                obj24 = jsonObject10.get((Object) "tools");
                                obj13 = obj22;
                                if (obj24 instanceof JsonArray) {
                                    iterable = (JsonArray) obj24;
                                } else {
                                    iterable = null;
                                }
                                if (iterable != null) {
                                    i18 = 0;
                                    while (r19.hasNext()) {
                                        int i2111119 = i18;
                                        if (jsonElement8 instanceof JsonObject) {
                                            jsonObject11 = (JsonObject) jsonElement8;
                                        } else {
                                            jsonObject11 = null;
                                        }
                                        if (jsonObject11 != null) {
                                            arrayList.add(McpProtocolKt.mcpToolDescriptor(jsonObject11));
                                            Unit unit1113 = Unit.INSTANCE;
                                        }
                                        i18 = i2111119;
                                        obj21 = obj21;
                                    }
                                    obj25 = obj21;
                                    Unit unit1114 = Unit.INSTANCE;
                                } else {
                                    obj25 = obj21;
                                }
                                obj26 = jsonObject10.get((Object) "nextCursor");
                                if (obj26 instanceof JsonPrimitive) {
                                    jsonPrimitive5 = (JsonPrimitive) obj26;
                                } else {
                                    jsonPrimitive5 = null;
                                }
                                if (jsonPrimitive5 != null) {
                                    t = 0;
                                } else {
                                    t = 0;
                                }
                                objectRef.element = t;
                                int i21111110 = i11 + 1;
                                if (objectRef.element != 0) {
                                }
                                obj27 = jsonObject7.get("capabilities");
                                if (obj27 instanceof JsonObject) {
                                    map6 = (JsonObject) obj27;
                                } else {
                                    map6 = null;
                                }
                                map7 = map6;
                                if (map7 != null) {
                                    jsonElement5 = (JsonElement) map7.get("resources");
                                } else {
                                    jsonElement5 = null;
                                }
                                if (jsonElement5 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$2.L$0 = str38;
                                    httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                    httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$2.L$3 = companion5;
                                    httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong6;
                                    httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl5;
                                    httpMcpEndpoint$Companion$connect$2.L$6 = str29;
                                    httpMcpEndpoint$Companion$connect$2.L$7 = str37;
                                    httpMcpEndpoint$Companion$connect$2.L$8 = str42;
                                    httpMcpEndpoint$Companion$connect$2.L$9 = str41;
                                    httpMcpEndpoint$Companion$connect$2.L$10 = arrayList;
                                    httpMcpEndpoint$Companion$connect$2.L$11 = map7;
                                    httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                    i16 = i12;
                                    httpMcpEndpoint$Companion$connect$2.I$0 = i16;
                                    httpMcpEndpoint$Companion$connect$2.label = 4;
                                    objListResources = companion5.listResources(httpUrl5, map5, i16, okHttpClient5, str37, str29, atomicLong6, httpMcpEndpoint$Companion$connect$2);
                                    obj29 = obj19;
                                    if (objListResources == obj29) {
                                        return obj29;
                                    }
                                    coroutine_suspended = obj29;
                                    map8 = map5;
                                    okHttpClient6 = okHttpClient5;
                                    companion6 = companion5;
                                    map9 = map7;
                                    list2 = arrayList;
                                    httpUrl6 = httpUrl5;
                                    str45 = str37;
                                    atomicLong7 = atomicLong6;
                                    continuation4 = continuation2;
                                    i15 = i13;
                                    obj33 = objListResources;
                                    str48 = str38;
                                    str44 = str29;
                                    i14 = i16;
                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                    str46 = str42;
                                    str47 = str41;
                                    listEmptyList = (List) obj33;
                                    httpUrl8 = httpUrl6;
                                    companion5 = companion6;
                                    obj31 = coroutine_suspended;
                                    str50 = str48;
                                    continuation2 = continuation4;
                                    map7 = map9;
                                    i17 = i15;
                                    atomicLong8 = atomicLong7;
                                    map10 = map8;
                                    okHttpClient7 = okHttpClient6;
                                    str49 = str50;
                                    httpUrl7 = httpUrl8;
                                    obj30 = obj31;
                                } else {
                                    Object obj31117 = obj19;
                                    int i21111111 = i12;
                                    i17 = i13;
                                    AtomicLong atomicLong119 = atomicLong6;
                                    listEmptyList = CollectionsKt.emptyList();
                                    obj30 = obj31117;
                                    httpUrl7 = httpUrl5;
                                    str45 = str37;
                                    map10 = map5;
                                    okHttpClient7 = okHttpClient5;
                                    list2 = arrayList;
                                    str49 = str38;
                                    str44 = str29;
                                    i14 = i21111111;
                                    httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$2;
                                    atomicLong8 = atomicLong119;
                                    str46 = str42;
                                    str47 = str41;
                                }
                                if (map7 != null) {
                                    jsonElement7 = (JsonElement) map7.get("prompts");
                                } else {
                                    jsonElement7 = null;
                                }
                                if (jsonElement7 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                    httpMcpEndpoint$Companion$connect$4.label = 5;
                                    objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                    obj32 = obj30;
                                    if (objListPrompts == obj32) {
                                        return obj32;
                                    }
                                    httpUrl9 = httpUrl7;
                                    str51 = str49;
                                    i19 = i17;
                                    continuation4 = continuation2;
                                    okHttpClient8 = okHttpClient7;
                                    list3 = listEmptyList;
                                    obj33 = objListPrompts;
                                    listEmptyList3 = (List) obj33;
                                    i21 = i19;
                                    httpUrl11 = httpUrl9;
                                    str49 = str51;
                                    list6 = list3;
                                    okHttpClient7 = okHttpClient8;
                                    httpUrl10 = httpUrl11;
                                    list4 = list2;
                                    str52 = str47;
                                    str55 = str46;
                                    str53 = str45;
                                    str54 = str44;
                                    list5 = list6;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    listEmptyList2 = listEmptyList3;
                                    i20 = i14;
                                } else {
                                    list4 = list2;
                                    str52 = str47;
                                    str53 = str45;
                                    str54 = str44;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    list5 = listEmptyList;
                                    continuation4 = continuation2;
                                    listEmptyList2 = CollectionsKt.emptyList();
                                    httpUrl10 = httpUrl7;
                                    i20 = i14;
                                    str55 = str46;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (thM13178exceptionOrNullimpl == null) {
                                    break;
                                }
                                return objM13175constructorimpl;
                            case 4:
                                i15 = 0;
                                i14 = httpMcpEndpoint$Companion$connect$4.I$0;
                                map9 = (JsonObject) httpMcpEndpoint$Companion$connect$4.L$11;
                                list2 = (List) httpMcpEndpoint$Companion$connect$4.L$10;
                                str47 = (String) httpMcpEndpoint$Companion$connect$4.L$9;
                                str46 = (String) httpMcpEndpoint$Companion$connect$4.L$8;
                                str45 = (String) httpMcpEndpoint$Companion$connect$4.L$7;
                                str44 = (String) httpMcpEndpoint$Companion$connect$4.L$6;
                                httpUrl6 = (HttpUrl) httpMcpEndpoint$Companion$connect$4.L$5;
                                atomicLong7 = (AtomicLong) httpMcpEndpoint$Companion$connect$4.L$4;
                                companion6 = (Companion) httpMcpEndpoint$Companion$connect$4.L$3;
                                map8 = (Map) httpMcpEndpoint$Companion$connect$4.L$2;
                                okHttpClient6 = (OkHttpClient) httpMcpEndpoint$Companion$connect$4.L$1;
                                str48 = (String) httpMcpEndpoint$Companion$connect$4.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj33);
                                    obj2 = obj33;
                                    listEmptyList = (List) obj33;
                                    httpUrl8 = httpUrl6;
                                    companion5 = companion6;
                                    obj31 = coroutine_suspended;
                                    str50 = str48;
                                    continuation2 = continuation4;
                                    map7 = map9;
                                } catch (CancellationException e12) {
                                    throw e12;
                                } catch (Exception e13) {
                                    obj28 = coroutine_suspended;
                                    str43 = str48;
                                    continuation2 = continuation4;
                                    obj31 = obj28;
                                    obj2 = obj33;
                                    str50 = str43;
                                    listEmptyList = CollectionsKt.emptyList();
                                    map7 = map9;
                                    httpUrl8 = httpUrl6;
                                    companion5 = companion6;
                                    i17 = i15;
                                    atomicLong8 = atomicLong7;
                                    map10 = map8;
                                    okHttpClient7 = okHttpClient6;
                                    str49 = str50;
                                    httpUrl7 = httpUrl8;
                                    obj30 = obj31;
                                    if (map7 != null) {
                                        jsonElement7 = (JsonElement) map7.get("prompts");
                                    } else {
                                        jsonElement7 = null;
                                    }
                                    if (jsonElement7 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                        httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                        httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                        httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                        httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                        httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                        httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                        httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                        httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                        httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                        httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                        httpMcpEndpoint$Companion$connect$4.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                        obj32 = obj30;
                                        if (objListPrompts == obj32) {
                                            return obj32;
                                        }
                                        httpUrl9 = httpUrl7;
                                        str51 = str49;
                                        i19 = i17;
                                        continuation4 = continuation2;
                                        okHttpClient8 = okHttpClient7;
                                        list3 = listEmptyList;
                                        obj33 = objListPrompts;
                                        listEmptyList3 = (List) obj33;
                                        i21 = i19;
                                        httpUrl11 = httpUrl9;
                                        str49 = str51;
                                        list6 = list3;
                                        okHttpClient7 = okHttpClient8;
                                        httpUrl10 = httpUrl11;
                                        list4 = list2;
                                        str52 = str47;
                                        str55 = str46;
                                        str53 = str45;
                                        str54 = str44;
                                        list5 = list6;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        listEmptyList2 = listEmptyList3;
                                        i20 = i14;
                                    } else {
                                        list4 = list2;
                                        str52 = str47;
                                        str53 = str45;
                                        str54 = str44;
                                        atomicLong9 = atomicLong8;
                                        map11 = map10;
                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                        list5 = listEmptyList;
                                        continuation4 = continuation2;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        httpUrl10 = httpUrl7;
                                        i20 = i14;
                                        str55 = str46;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                }
                                i17 = i15;
                                atomicLong8 = atomicLong7;
                                map10 = map8;
                                okHttpClient7 = okHttpClient6;
                                str49 = str50;
                                httpUrl7 = httpUrl8;
                                obj30 = obj31;
                                if (map7 != null) {
                                    jsonElement7 = (JsonElement) map7.get("prompts");
                                } else {
                                    jsonElement7 = null;
                                }
                                if (jsonElement7 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$4.L$0 = str49;
                                    httpMcpEndpoint$Companion$connect$4.L$1 = okHttpClient7;
                                    httpMcpEndpoint$Companion$connect$4.L$2 = map10;
                                    httpMcpEndpoint$Companion$connect$4.L$3 = atomicLong8;
                                    httpMcpEndpoint$Companion$connect$4.L$4 = httpUrl7;
                                    httpMcpEndpoint$Companion$connect$4.L$5 = str44;
                                    httpMcpEndpoint$Companion$connect$4.L$6 = str45;
                                    httpMcpEndpoint$Companion$connect$4.L$7 = str46;
                                    httpMcpEndpoint$Companion$connect$4.L$8 = str47;
                                    httpMcpEndpoint$Companion$connect$4.L$9 = list2;
                                    httpMcpEndpoint$Companion$connect$4.L$10 = listEmptyList;
                                    httpMcpEndpoint$Companion$connect$4.L$11 = null;
                                    httpMcpEndpoint$Companion$connect$4.L$12 = null;
                                    httpMcpEndpoint$Companion$connect$4.I$0 = i14;
                                    httpMcpEndpoint$Companion$connect$4.label = 5;
                                    objListPrompts = companion5.listPrompts(httpUrl7, map10, i14, okHttpClient7, str45, str44, atomicLong8, httpMcpEndpoint$Companion$connect$4);
                                    obj32 = obj30;
                                    if (objListPrompts == obj32) {
                                        return obj32;
                                    }
                                    httpUrl9 = httpUrl7;
                                    str51 = str49;
                                    i19 = i17;
                                    continuation4 = continuation2;
                                    okHttpClient8 = okHttpClient7;
                                    list3 = listEmptyList;
                                    obj33 = objListPrompts;
                                    listEmptyList3 = (List) obj33;
                                    i21 = i19;
                                    httpUrl11 = httpUrl9;
                                    str49 = str51;
                                    list6 = list3;
                                    okHttpClient7 = okHttpClient8;
                                    httpUrl10 = httpUrl11;
                                    list4 = list2;
                                    str52 = str47;
                                    str55 = str46;
                                    str53 = str45;
                                    str54 = str44;
                                    list5 = list6;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    listEmptyList2 = listEmptyList3;
                                    i20 = i14;
                                } else {
                                    list4 = list2;
                                    str52 = str47;
                                    str53 = str45;
                                    str54 = str44;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    list5 = listEmptyList;
                                    continuation4 = continuation2;
                                    listEmptyList2 = CollectionsKt.emptyList();
                                    httpUrl10 = httpUrl7;
                                    i20 = i14;
                                    str55 = str46;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (thM13178exceptionOrNullimpl == null) {
                                    break;
                                }
                                return objM13175constructorimpl;
                            case 5:
                                i19 = 0;
                                i14 = httpMcpEndpoint$Companion$connect$4.I$0;
                                list3 = (List) httpMcpEndpoint$Companion$connect$4.L$10;
                                list2 = (List) httpMcpEndpoint$Companion$connect$4.L$9;
                                str47 = (String) httpMcpEndpoint$Companion$connect$4.L$8;
                                str46 = (String) httpMcpEndpoint$Companion$connect$4.L$7;
                                str45 = (String) httpMcpEndpoint$Companion$connect$4.L$6;
                                str44 = (String) httpMcpEndpoint$Companion$connect$4.L$5;
                                httpUrl9 = (HttpUrl) httpMcpEndpoint$Companion$connect$4.L$4;
                                atomicLong8 = (AtomicLong) httpMcpEndpoint$Companion$connect$4.L$3;
                                map10 = (Map) httpMcpEndpoint$Companion$connect$4.L$2;
                                okHttpClient8 = (OkHttpClient) httpMcpEndpoint$Companion$connect$4.L$1;
                                str51 = (String) httpMcpEndpoint$Companion$connect$4.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj33);
                                    obj2 = obj33;
                                    listEmptyList3 = (List) obj33;
                                    i21 = i19;
                                    httpUrl11 = httpUrl9;
                                    str49 = str51;
                                    list6 = list3;
                                    okHttpClient7 = okHttpClient8;
                                } catch (CancellationException e14) {
                                    throw e14;
                                } catch (Exception e15) {
                                    continuation2 = continuation4;
                                    httpUrl11 = httpUrl9;
                                    obj2 = obj33;
                                    continuation4 = continuation2;
                                    listEmptyList3 = CollectionsKt.emptyList();
                                    i21 = i19;
                                    list6 = list3;
                                    okHttpClient7 = okHttpClient8;
                                    str49 = str51;
                                    httpUrl10 = httpUrl11;
                                    list4 = list2;
                                    str52 = str47;
                                    str55 = str46;
                                    str53 = str45;
                                    str54 = str44;
                                    list5 = list6;
                                    atomicLong9 = atomicLong8;
                                    map11 = map10;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                    listEmptyList2 = listEmptyList3;
                                    i20 = i14;
                                    objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (thM13178exceptionOrNullimpl == null) {
                                        break;
                                    }
                                    return objM13175constructorimpl;
                                }
                                httpUrl10 = httpUrl11;
                                list4 = list2;
                                str52 = str47;
                                str55 = str46;
                                str53 = str45;
                                str54 = str44;
                                list5 = list6;
                                atomicLong9 = atomicLong8;
                                map11 = map10;
                                httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$4;
                                listEmptyList2 = listEmptyList3;
                                i20 = i14;
                                objM13175constructorimpl = Result.m13175constructorimpl(new HttpMcpEndpoint(str49, httpUrl10, okHttpClient7, map11, str54, str53, atomicLong9, list4, list5, listEmptyList2, i20, str55, str52, null));
                                thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (thM13178exceptionOrNullimpl == null) {
                                    break;
                                }
                                return objM13175constructorimpl;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        continuation2 = continuation4;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    continuation2 = continuation;
                    obj33 = obj;
                }
            } catch (Throwable th15) {
                th = th15;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$4$lambda$3(String $protocolVersion, final String $clientName, final String $clientVersion, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "protocolVersion", $protocolVersion);
            JsonElementBuildersKt.putJsonObject(putJsonObject, "capabilities", new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$1((JsonObjectBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(putJsonObject, "clientInfo", new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$2($clientName, $clientVersion, (JsonObjectBuilder) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$1(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$2(String $clientName, String $clientVersion, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, HintConstants.AUTOFILL_HINT_NAME, $clientName);
            JsonElementBuildersKt.put(putJsonObject, "version", $clientVersion);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$7$lambda$6(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$12$lambda$11(Ref.ObjectRef $cursor, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            String it = (String) $cursor.element;
            if (it != null) {
                JsonElementBuildersKt.put(putJsonObject, "cursor", it);
            }
            return Unit.INSTANCE;
        }

        private final boolean matchesId(JsonObject $this$matchesId, long id) {
            String contentOrNull;
            Long longOrNull;
            Object obj = $this$matchesId.get("id");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (longOrNull = StringsKt.toLongOrNull(contentOrNull)) == null || longOrNull.longValue() != id) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:28:0x0174  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:88:0x0187 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:0: B:26:0x016e->B:89:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0132 -> B:18:0x0147). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object listResources(okhttp3.HttpUrl r26, java.util.Map<java.lang.String, java.lang.String> r27, int r28, okhttp3.OkHttpClient r29, java.lang.String r30, java.lang.String r31, java.util.concurrent.atomic.AtomicLong r32, kotlin.coroutines.Continuation<? super java.util.List<com.mibot.core.cap.mcp.McpResourceDescriptor>> r33) {
            /*
                Method dump skipped, instruction units count: 682
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.mcp.HttpMcpEndpoint.Companion.listResources(okhttp3.HttpUrl, java.util.Map, int, okhttp3.OkHttpClient, java.lang.String, java.lang.String, java.util.concurrent.atomic.AtomicLong, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit listResources$lambda$21$lambda$20(Ref.ObjectRef $cursor, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            String it = (String) $cursor.element;
            if (it != null) {
                JsonElementBuildersKt.put(putJsonObject, "cursor", it);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:28:0x0174  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:88:0x0187 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:0: B:26:0x016e->B:89:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0132 -> B:18:0x0147). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object listPrompts(okhttp3.HttpUrl r26, java.util.Map<java.lang.String, java.lang.String> r27, int r28, okhttp3.OkHttpClient r29, java.lang.String r30, java.lang.String r31, java.util.concurrent.atomic.AtomicLong r32, kotlin.coroutines.Continuation<? super java.util.List<com.mibot.core.cap.mcp.McpPromptDescriptor>> r33) {
            /*
                Method dump skipped, instruction units count: 682
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.mcp.HttpMcpEndpoint.Companion.listPrompts(okhttp3.HttpUrl, java.util.Map, int, okhttp3.OkHttpClient, java.lang.String, java.lang.String, java.util.concurrent.atomic.AtomicLong, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit listPrompts$lambda$29$lambda$28(Ref.ObjectRef $cursor, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            String it = (String) $cursor.element;
            if (it != null) {
                JsonElementBuildersKt.put(putJsonObject, "cursor", it);
            }
            return Unit.INSTANCE;
        }

        private final List<JsonObject> parseMessages(String body) {
            Object objM13175constructorimpl;
            if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) body).toString(), "{", false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    JsonElement toJsonElement = HttpMcpEndpoint.json.parseToJsonElement(body);
                    objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return CollectionsKt.listOfNotNull(Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            }
            List out = new ArrayList();
            StringBuilder data = new StringBuilder();
            for (String line : StringsKt.lineSequence(body)) {
                if (StringsKt.isBlank(line)) {
                    parseMessages$flush(data, out);
                } else if (StringsKt.startsWith$default(line, "data:", false, 2, (Object) null)) {
                    data.append(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(line, (CharSequence) "data:")).toString());
                }
            }
            parseMessages$flush(data, out);
            return out;
        }

        private static final void parseMessages$flush(StringBuilder data, List<JsonObject> list) {
            Object objM13175constructorimpl;
            if (data.length() > 0) {
                Companion companion = HttpMcpEndpoint.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    Json json = HttpMcpEndpoint.json;
                    String string = data.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    JsonElement toJsonElement = json.parseToJsonElement(string);
                    objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                JsonObject p0 = (JsonObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                if (p0 != null) {
                    list.add(p0);
                }
                StringsKt.clear(data);
            }
        }

        static /* synthetic */ Object postRaw$default(Companion companion, HttpUrl httpUrl, String str, Map map, int i, OkHttpClient okHttpClient, String str2, String str3, Continuation continuation, int i2, Object obj) {
            String str4;
            String str5;
            if ((i2 & 32) == 0) {
                str4 = str2;
            } else {
                str4 = null;
            }
            if ((i2 & 64) == 0) {
                str5 = str3;
            } else {
                str5 = null;
            }
            return companion.postRaw(httpUrl, str, map, i, okHttpClient, str4, str5, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object postRaw(HttpUrl url, String body, Map<String, String> map, int timeoutSec, OkHttpClient http, String session, String protocolVersion, Continuation<? super RawResponse> continuation) {
            Request.Builder builder = new Request.Builder().url(url).header(HttpHeaders.CONTENT_TYPE, "application/json").header(HttpHeaders.ACCEPT, "application/json, text/event-stream");
            if (protocolVersion != null) {
                builder.header("MCP-Protocol-Version", protocolVersion);
            }
            if (session != null) {
                builder.header("MCP-Session-Id", session);
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                if (!StringsKt.equals(k, HttpHeaders.CONTENT_TYPE, true) && !StringsKt.equals(k, HttpHeaders.ACCEPT, true)) {
                    builder.header(k, v);
                }
            }
            Request request = builder.post(RequestBody.INSTANCE.create(body, HttpMcpClientKt.JSON_MEDIA)).build();
            OkHttpClient client = http.newBuilder().callTimeout(timeoutSec, TimeUnit.SECONDS).followRedirects(false).followSslRedirects(false).build();
            return AwaitBodyKt.awaitBody(client.newCall(request), Boxing.boxInt(timeoutSec), new Function1() { // from class: com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HttpMcpEndpoint.Companion.postRaw$lambda$38((Response) obj);
                }
            }, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RawResponse postRaw$lambda$38(Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            int iCode = response.code();
            String strHeader$default = Response.header$default(response, "Mcp-Session-Id", null, 2, null);
            ResponseBody responseBodyBody = response.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null) {
                strString = "";
            }
            return new RawResponse(iCode, strHeader$default, strString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: HttpMcpClient.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/cap/mcp/HttpMcpEndpoint$Companion$RawResponse;", "", "code", "", "sessionId", "", ChatSearchUnits.BODY, "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getSessionId", "()Ljava/lang/String;", "getBody", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        static final /* data */ class RawResponse {
            private final String body;
            private final int code;
            private final String sessionId;

            public static /* synthetic */ RawResponse copy$default(RawResponse rawResponse, int i, String str, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = rawResponse.code;
                }
                if ((i2 & 2) != 0) {
                    str = rawResponse.sessionId;
                }
                if ((i2 & 4) != 0) {
                    str2 = rawResponse.body;
                }
                return rawResponse.copy(i, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getBody() {
                return this.body;
            }

            public final RawResponse copy(int code, String sessionId, String body) {
                Intrinsics.checkNotNullParameter(body, "body");
                return new RawResponse(code, sessionId, body);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RawResponse)) {
                    return false;
                }
                RawResponse rawResponse = (RawResponse) other;
                return this.code == rawResponse.code && Intrinsics.areEqual(this.sessionId, rawResponse.sessionId) && Intrinsics.areEqual(this.body, rawResponse.body);
            }

            public int hashCode() {
                return (((Integer.hashCode(this.code) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + this.body.hashCode();
            }

            public String toString() {
                return "RawResponse(code=" + this.code + ", sessionId=" + this.sessionId + ", body=" + this.body + ")";
            }

            public RawResponse(int code, String sessionId, String body) {
                Intrinsics.checkNotNullParameter(body, "body");
                this.code = code;
                this.sessionId = sessionId;
                this.body = body;
            }

            public final String getBody() {
                return this.body;
            }

            public final int getCode() {
                return this.code;
            }

            public final String getSessionId() {
                return this.sessionId;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$15(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
