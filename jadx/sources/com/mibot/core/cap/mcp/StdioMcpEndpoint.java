package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0089\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011H\u0016J\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010%J\u001e\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010%J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0004H\u0002J\b\u00100\u001a\u00020.H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u00062"}, d2 = {"Lcom/mibot/core/cap/mcp/StdioMcpEndpoint;", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "Ljava/io/Closeable;", "serverId", "", "process", "Lcom/mibot/core/cap/mcp/McpStdioProcess;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tools", "", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/mibot/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "timeoutSec", "", "serverName", "instructions", "<init>", "(Ljava/lang/String;Lcom/mibot/core/cap/mcp/McpStdioProcess;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/concurrent/atomic/AtomicLong;Lkotlinx/coroutines/CoroutineScope;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getServerId", "()Ljava/lang/String;", "getServerName", "getInstructions", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/cap/mcp/McpResult;", HintConstants.AUTOFILL_HINT_NAME, "arguments", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readResource", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrompt", "rpc", "method", "params", "write", "", "text", AppAfterTask.CLOSE, "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StdioMcpEndpoint implements McpEndpoint, Closeable {
    private static final int MAX_LINE_CHARS = 4194304;
    public static final String PROTOCOL_VERSION = "2025-03-26";
    private final AtomicLong ids;
    private final String instructions;
    private final ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> pending;
    private final McpStdioProcess process;
    private final List<McpPromptDescriptor> prompts;
    private final List<McpResourceDescriptor> resources;
    private final CoroutineScope scope;
    private final String serverId;
    private final String serverName;
    private final int timeoutSec;
    private final List<McpToolDescriptor> tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.cap.mcp.StdioMcpEndpoint$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return StdioMcpEndpoint.json$lambda$11((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.StdioMcpEndpoint$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {0}, l = {68}, m = NotificationCompat.CATEGORY_CALL, n = {"this"}, s = {"L$0"})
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
            return StdioMcpEndpoint.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.StdioMcpEndpoint$getPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {}, l = {AndroidScreen.SYSTEM_ACTION_REQUEST}, m = "getPrompt", n = {}, s = {})
    static final class C11641 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11641(Continuation<? super C11641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StdioMcpEndpoint.this.getPrompt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.StdioMcpEndpoint$readResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {}, l = {82}, m = "readResource", n = {}, s = {})
    static final class C11651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11651(Continuation<? super C11651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StdioMcpEndpoint.this.readResource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.StdioMcpEndpoint$rpc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {0, 0, 0}, l = {111}, m = "rpc", n = {"this", "method", "id"}, s = {"L$0", "L$1", "J$0"})
    static final class C11661 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11661(Continuation<? super C11661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StdioMcpEndpoint.this.rpc(null, null, this);
        }
    }

    public /* synthetic */ StdioMcpEndpoint(String str, McpStdioProcess mcpStdioProcess, ConcurrentHashMap concurrentHashMap, AtomicLong atomicLong, CoroutineScope coroutineScope, List list, List list2, List list3, int i, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mcpStdioProcess, concurrentHashMap, atomicLong, coroutineScope, list, list2, list3, i, str2, str3);
    }

    private StdioMcpEndpoint(String serverId, McpStdioProcess process, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, AtomicLong ids, CoroutineScope scope, List<McpToolDescriptor> list, List<McpResourceDescriptor> list2, List<McpPromptDescriptor> list3, int timeoutSec, String serverName, String instructions) {
        this.serverId = serverId;
        this.process = process;
        this.pending = concurrentHashMap;
        this.ids = ids;
        this.scope = scope;
        this.tools = list;
        this.resources = list2;
        this.prompts = list3;
        this.timeoutSec = timeoutSec;
        this.serverName = serverName;
        this.instructions = instructions;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public Object call(String name, JsonObject arguments, Continuation<? super McpResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        boolean z;
        Object objRpc;
        StdioMcpEndpoint stdioMcpEndpoint;
        Object objM13175constructorimpl;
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
                                if (Intrinsics.areEqual(((McpToolDescriptor) element$iv).getName(), name)) {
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
                    anonymousClass2.L$0 = this;
                    anonymousClass2.label = 1;
                    objRpc = rpc("tools/call", jsonObjectBuild, anonymousClass2);
                    if (objRpc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stdioMcpEndpoint = this;
                    break;
                case 1:
                    stdioMcpEndpoint = (StdioMcpEndpoint) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objRpc = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JsonObject result = (JsonObject) objRpc;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(McpProtocolKt.mcpToolResult(result));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it2 == null) {
                return objM13175constructorimpl;
            }
            String message = it2.getMessage();
            if (message == null) {
                message = it2.getClass().getSimpleName();
            }
            return new McpResult("MCP server returned an unreadable result: " + message, true, 0L, 4, null);
        } catch (McpClientException e) {
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            return new McpResult(message2, true, 0L, 4, null);
        } catch (IOException e2) {
            String message3 = e2.getMessage();
            if (message3 == null) {
                message3 = e2.getClass().getSimpleName();
            }
            return new McpResult("MCP server request failed: " + message3, true, 0L, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public Object readResource(String uri, Continuation<? super McpResult> continuation) throws Throwable {
        C11651 c11651;
        Object objRpc;
        if (continuation instanceof C11651) {
            c11651 = (C11651) continuation;
            if ((c11651.label & Integer.MIN_VALUE) != 0) {
                c11651.label -= Integer.MIN_VALUE;
            } else {
                c11651 = new C11651(continuation);
            }
        } else {
            c11651 = new C11651(continuation);
        }
        Object $result = c11651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11651.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "uri", uri);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    c11651.label = 1;
                    objRpc = rpc("resources/read", jsonObjectBuild, c11651);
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
    public Object getPrompt(String name, JsonObject arguments, Continuation<? super McpResult> continuation) throws Throwable {
        C11641 c11641;
        Object objRpc;
        if (continuation instanceof C11641) {
            c11641 = (C11641) continuation;
            if ((c11641.label & Integer.MIN_VALUE) != 0) {
                c11641.label -= Integer.MIN_VALUE;
            } else {
                c11641 = new C11641(continuation);
            }
        } else {
            c11641 = new C11641(continuation);
        }
        Object $result = c11641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11641.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, name);
                    builder$iv.put("arguments", arguments);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    c11641.label = 1;
                    objRpc = rpc("prompts/get", jsonObjectBuild, c11641);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00c1 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:22:0x00bc, B:24:0x00c1, B:26:0x00cb, B:28:0x00d5, B:34:0x00e6, B:35:0x00ff, B:36:0x0100, B:37:0x012a, B:38:0x012b, B:39:0x014a), top: B:44:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00cb A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:22:0x00bc, B:24:0x00c1, B:26:0x00cb, B:28:0x00d5, B:34:0x00e6, B:35:0x00ff, B:36:0x0100, B:37:0x012a, B:38:0x012b, B:39:0x014a), top: B:44:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:22:0x00bc, B:24:0x00c1, B:26:0x00cb, B:28:0x00d5, B:34:0x00e6, B:35:0x00ff, B:36:0x0100, B:37:0x012a, B:38:0x012b, B:39:0x014a), top: B:44:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:22:0x00bc, B:24:0x00c1, B:26:0x00cb, B:28:0x00d5, B:34:0x00e6, B:35:0x00ff, B:36:0x0100, B:37:0x012a, B:38:0x012b, B:39:0x014a), top: B:44:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0100 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:22:0x00bc, B:24:0x00c1, B:26:0x00cb, B:28:0x00d5, B:34:0x00e6, B:35:0x00ff, B:36:0x0100, B:37:0x012a, B:38:0x012b, B:39:0x014a), top: B:44:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:38:0x012b A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:22:0x00bc, B:24:0x00c1, B:26:0x00cb, B:28:0x00d5, B:34:0x00e6, B:35:0x00ff, B:36:0x0100, B:37:0x012a, B:38:0x012b, B:39:0x014a), top: B:44:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object rpc(String method, JsonObject params, Continuation<? super JsonObject> continuation) throws Throwable {
        C11661 c11661;
        StdioMcpEndpoint stdioMcpEndpoint;
        long id;
        Object objWithTimeoutOrNull;
        String method2;
        JsonObject message;
        JsonElement it;
        Object obj;
        JsonObject jsonObject;
        if (continuation instanceof C11661) {
            c11661 = (C11661) continuation;
            if ((c11661.label & Integer.MIN_VALUE) != 0) {
                c11661.label -= Integer.MIN_VALUE;
            } else {
                c11661 = new C11661(continuation);
            }
        } else {
            c11661 = new C11661(continuation);
        }
        C11661 c11662 = c11661;
        Object $result = c11662.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11662.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                stdioMcpEndpoint = this;
                long id2 = stdioMcpEndpoint.ids.incrementAndGet();
                CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                stdioMcpEndpoint.pending.put(Boxing.boxLong(id2), completableDeferredCompletableDeferred$default);
                try {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
                    JsonElementBuildersKt.put(builder$iv, "id", Boxing.boxLong(id2));
                    JsonElementBuildersKt.put(builder$iv, "method", method);
                    builder$iv.put("params", params);
                    stdioMcpEndpoint.write(builder$iv.build().toString());
                    long j = ((long) stdioMcpEndpoint.timeoutSec) * 1000;
                    StdioMcpEndpoint$rpc$message$1 stdioMcpEndpoint$rpc$message$1 = new StdioMcpEndpoint$rpc$message$1(completableDeferredCompletableDeferred$default, null);
                    c11662.L$0 = stdioMcpEndpoint;
                    c11662.L$1 = method;
                    c11662.J$0 = id2;
                    c11662.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, stdioMcpEndpoint$rpc$message$1, c11662);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    method2 = method;
                    id = id2;
                    message = (JsonObject) objWithTimeoutOrNull;
                    if (message != null) {
                        throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                    }
                    it = (JsonElement) message.get((Object) "error");
                    if (it == null) {
                        throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                    }
                    obj = message.get((Object) "result");
                    if (obj instanceof JsonObject) {
                        jsonObject = (JsonObject) obj;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                    }
                    stdioMcpEndpoint.pending.remove(Boxing.boxLong(id));
                    return jsonObject;
                } catch (Throwable th) {
                    th = th;
                    id = id2;
                    stdioMcpEndpoint.pending.remove(Boxing.boxLong(id));
                    throw th;
                }
            case 1:
                id = c11662.J$0;
                method2 = (String) c11662.L$1;
                stdioMcpEndpoint = (StdioMcpEndpoint) c11662.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    message = (JsonObject) objWithTimeoutOrNull;
                    if (message != null) {
                        throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                    }
                    it = (JsonElement) message.get((Object) "error");
                    if (it == null) {
                        throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                    }
                    obj = message.get((Object) "result");
                    if (obj instanceof JsonObject) {
                        jsonObject = (JsonObject) obj;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                    }
                    stdioMcpEndpoint.pending.remove(Boxing.boxLong(id));
                    return jsonObject;
                } catch (Throwable th2) {
                    th = th2;
                    stdioMcpEndpoint.pending.remove(Boxing.boxLong(id));
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void write(String text) throws McpClientException {
        try {
            synchronized (this.process.getStdin()) {
                OutputStream stdin = this.process.getStdin();
                byte[] bytes = (text + StringUtils.LF).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                stdin.write(bytes);
                this.process.getStdin().flush();
                Unit unit = Unit.INSTANCE;
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new McpClientException("MCP stdio process is not accepting input: " + message, null, 2, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            StdioMcpEndpoint $this$close_u24lambda_u249 = this;
            $this$close_u24lambda_u249.process.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        IOException error = new IOException("MCP stdio connection closed");
        Iterable iterableValues = this.pending.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            CompletableDeferred it = (CompletableDeferred) element$iv;
            it.completeExceptionally(error);
        }
        this.pending.clear();
    }

    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018JT\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0018J0\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001fH\u0082@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mibot/core/cap/mcp/StdioMcpEndpoint$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "MAX_LINE_CHARS", "", "json", "Lkotlinx/serialization/json/Json;", "connect", "Lkotlin/Result;", "Lcom/mibot/core/cap/mcp/StdioMcpEndpoint;", "serverId", DshToolRegistry.COMMAND_TOOL, "", "launcher", "Lcom/mibot/core/cap/mcp/McpStdioLauncher;", "workspace", "timeoutSec", "clientName", "clientVersion", "protocolVersion", "connect-tZkwj4A", "(Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/cap/mcp/McpStdioLauncher;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectUnsafe", "readMessages", "", "input", "Ljava/io/InputStream;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/io/InputStream;Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drainQuietly", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readLine", "reader", "Ljava/io/Reader;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX INFO: renamed from: connect-tZkwj4A, reason: not valid java name */
        public final Object m8683connecttZkwj4A(String serverId, List<String> list, McpStdioLauncher launcher, String workspace, int timeoutSec, String clientName, String clientVersion, String protocolVersion, Continuation<? super Result<StdioMcpEndpoint>> continuation) {
            StdioMcpEndpoint$Companion$connect$1 stdioMcpEndpoint$Companion$connect$1;
            Object objConnectUnsafe;
            if (continuation instanceof StdioMcpEndpoint$Companion$connect$1) {
                stdioMcpEndpoint$Companion$connect$1 = (StdioMcpEndpoint$Companion$connect$1) continuation;
                if ((stdioMcpEndpoint$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    stdioMcpEndpoint$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    stdioMcpEndpoint$Companion$connect$1 = new StdioMcpEndpoint$Companion$connect$1(this, continuation);
                }
            } else {
                stdioMcpEndpoint$Companion$connect$1 = new StdioMcpEndpoint$Companion$connect$1(this, continuation);
            }
            StdioMcpEndpoint$Companion$connect$1 stdioMcpEndpoint$Companion$connect$2 = stdioMcpEndpoint$Companion$connect$1;
            Object $result = stdioMcpEndpoint$Companion$connect$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (stdioMcpEndpoint$Companion$connect$2.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (list.isEmpty()) {
                            throw new IllegalArgumentException("stdio command is empty".toString());
                        }
                        if (!(1 <= timeoutSec && timeoutSec < 3601)) {
                            throw new IllegalArgumentException("timeoutSec must be 1..3600".toString());
                        }
                        Result.Companion companion = Result.INSTANCE;
                        stdioMcpEndpoint$Companion$connect$2.label = 1;
                        objConnectUnsafe = connectUnsafe(serverId, list, launcher, workspace, timeoutSec, clientName, clientVersion, protocolVersion, stdioMcpEndpoint$Companion$connect$2);
                        if (objConnectUnsafe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objConnectUnsafe = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Result.m13175constructorimpl(objConnectUnsafe);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(e2));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:25:0x013e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x013f  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final Object connectUnsafe(String serverId, List<String> list, McpStdioLauncher launcher, String workspace, int i, String str, String str2, String protocolVersion, Continuation<? super StdioMcpEndpoint> continuation) throws Throwable {
            StdioMcpEndpoint$Companion$connectUnsafe$1 stdioMcpEndpoint$Companion$connectUnsafe$1;
            String clientVersion;
            String clientVersion2;
            int timeoutSec;
            Companion companion;
            Object obj;
            String protocolVersion2;
            String protocolVersion3;
            McpStdioProcess process;
            CoroutineScope scope;
            ConcurrentHashMap pending;
            CoroutineScope scope2;
            AtomicLong ids;
            Object objMcpHandshake;
            AtomicLong ids2;
            String serverId2;
            ConcurrentHashMap pending2;
            int timeoutSec2;
            Throwable e;
            if (continuation instanceof StdioMcpEndpoint$Companion$connectUnsafe$1) {
                stdioMcpEndpoint$Companion$connectUnsafe$1 = (StdioMcpEndpoint$Companion$connectUnsafe$1) continuation;
                if ((stdioMcpEndpoint$Companion$connectUnsafe$1.label & Integer.MIN_VALUE) != 0) {
                    stdioMcpEndpoint$Companion$connectUnsafe$1.label -= Integer.MIN_VALUE;
                } else {
                    stdioMcpEndpoint$Companion$connectUnsafe$1 = new StdioMcpEndpoint$Companion$connectUnsafe$1(this, continuation);
                }
            } else {
                stdioMcpEndpoint$Companion$connectUnsafe$1 = new StdioMcpEndpoint$Companion$connectUnsafe$1(this, continuation);
            }
            StdioMcpEndpoint$Companion$connectUnsafe$1 stdioMcpEndpoint$Companion$connectUnsafe$2 = stdioMcpEndpoint$Companion$connectUnsafe$1;
            Object $result = stdioMcpEndpoint$Companion$connectUnsafe$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (stdioMcpEndpoint$Companion$connectUnsafe$2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    clientVersion = str;
                    clientVersion2 = str2;
                    timeoutSec = i;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$0 = this;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$1 = serverId;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$2 = clientVersion;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$3 = clientVersion2;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$4 = protocolVersion;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.I$0 = timeoutSec;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.label = 1;
                    Object objLaunch = launcher.launch(workspace, list, stdioMcpEndpoint$Companion$connectUnsafe$2);
                    if (objLaunch == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    companion = this;
                    obj = objLaunch;
                    protocolVersion2 = protocolVersion;
                    protocolVersion3 = serverId;
                    process = (McpStdioProcess) obj;
                    scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
                    pending = new ConcurrentHashMap();
                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new StdioMcpEndpoint$Companion$connectUnsafe$2(process, pending, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new StdioMcpEndpoint$Companion$connectUnsafe$3(process, null), 3, null);
                    try {
                        ids = new AtomicLong(0L);
                        StdioMcpEndpoint$Companion$connectUnsafe$handshake$1 stdioMcpEndpoint$Companion$connectUnsafe$handshake$1 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$1(ids, pending, timeoutSec, process, null);
                        StdioMcpEndpoint$Companion$connectUnsafe$handshake$2 stdioMcpEndpoint$Companion$connectUnsafe$handshake$2 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$2(process, null);
                        stdioMcpEndpoint$Companion$connectUnsafe$2.L$0 = companion;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.L$1 = protocolVersion3;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.L$2 = process;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.L$3 = scope;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.L$4 = pending;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.L$5 = ids;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.I$0 = timeoutSec;
                        stdioMcpEndpoint$Companion$connectUnsafe$2.label = 2;
                        objMcpHandshake = McpHandshakeKt.mcpHandshake(protocolVersion2, clientVersion, clientVersion2, stdioMcpEndpoint$Companion$connectUnsafe$handshake$1, stdioMcpEndpoint$Companion$connectUnsafe$handshake$2, stdioMcpEndpoint$Companion$connectUnsafe$2);
                        if (objMcpHandshake == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        scope2 = scope;
                        ids2 = ids;
                        serverId2 = protocolVersion3;
                        pending2 = pending;
                        timeoutSec2 = timeoutSec;
                        McpHandshakeInfo handshake = (McpHandshakeInfo) objMcpHandshake;
                        return new StdioMcpEndpoint(serverId2, process, pending2, ids2, scope2, handshake.getTools(), handshake.getResources(), handshake.getPrompts(), timeoutSec2, handshake.getServerName(), handshake.getInstructions(), null);
                    } catch (Throwable th) {
                        th = th;
                        scope2 = scope;
                        e = th;
                        CoroutineScopeKt.cancel$default(scope2, null, 1, null);
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            process.close();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            throw e;
                        } catch (Throwable th2) {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            throw e;
                        }
                    }
                case 1:
                    int timeoutSec3 = stdioMcpEndpoint$Companion$connectUnsafe$2.I$0;
                    protocolVersion2 = (String) stdioMcpEndpoint$Companion$connectUnsafe$2.L$4;
                    String clientVersion3 = (String) stdioMcpEndpoint$Companion$connectUnsafe$2.L$3;
                    String clientName = (String) stdioMcpEndpoint$Companion$connectUnsafe$2.L$2;
                    protocolVersion3 = (String) stdioMcpEndpoint$Companion$connectUnsafe$2.L$1;
                    companion = (Companion) stdioMcpEndpoint$Companion$connectUnsafe$2.L$0;
                    ResultKt.throwOnFailure($result);
                    timeoutSec = timeoutSec3;
                    clientVersion2 = clientVersion3;
                    clientVersion = clientName;
                    obj = $result;
                    process = (McpStdioProcess) obj;
                    scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
                    pending = new ConcurrentHashMap();
                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new StdioMcpEndpoint$Companion$connectUnsafe$2(process, pending, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new StdioMcpEndpoint$Companion$connectUnsafe$3(process, null), 3, null);
                    ids = new AtomicLong(0L);
                    StdioMcpEndpoint$Companion$connectUnsafe$handshake$1 stdioMcpEndpoint$Companion$connectUnsafe$handshake$3 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$1(ids, pending, timeoutSec, process, null);
                    StdioMcpEndpoint$Companion$connectUnsafe$handshake$2 stdioMcpEndpoint$Companion$connectUnsafe$handshake$4 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$2(process, null);
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$0 = companion;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$1 = protocolVersion3;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$2 = process;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$3 = scope;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$4 = pending;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.L$5 = ids;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.I$0 = timeoutSec;
                    stdioMcpEndpoint$Companion$connectUnsafe$2.label = 2;
                    objMcpHandshake = McpHandshakeKt.mcpHandshake(protocolVersion2, clientVersion, clientVersion2, stdioMcpEndpoint$Companion$connectUnsafe$handshake$3, stdioMcpEndpoint$Companion$connectUnsafe$handshake$4, stdioMcpEndpoint$Companion$connectUnsafe$2);
                    if (objMcpHandshake == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scope2 = scope;
                    ids2 = ids;
                    serverId2 = protocolVersion3;
                    pending2 = pending;
                    timeoutSec2 = timeoutSec;
                    McpHandshakeInfo handshake2 = (McpHandshakeInfo) objMcpHandshake;
                    return new StdioMcpEndpoint(serverId2, process, pending2, ids2, scope2, handshake2.getTools(), handshake2.getResources(), handshake2.getPrompts(), timeoutSec2, handshake2.getServerName(), handshake2.getInstructions(), null);
                case 2:
                    int timeoutSec4 = stdioMcpEndpoint$Companion$connectUnsafe$2.I$0;
                    ids2 = (AtomicLong) stdioMcpEndpoint$Companion$connectUnsafe$2.L$5;
                    ConcurrentHashMap pending3 = (ConcurrentHashMap) stdioMcpEndpoint$Companion$connectUnsafe$2.L$4;
                    scope2 = (CoroutineScope) stdioMcpEndpoint$Companion$connectUnsafe$2.L$3;
                    process = (McpStdioProcess) stdioMcpEndpoint$Companion$connectUnsafe$2.L$2;
                    String serverId3 = (String) stdioMcpEndpoint$Companion$connectUnsafe$2.L$1;
                    try {
                        ResultKt.throwOnFailure($result);
                        timeoutSec2 = timeoutSec4;
                        objMcpHandshake = $result;
                        pending2 = pending3;
                        serverId2 = serverId3;
                        McpHandshakeInfo handshake3 = (McpHandshakeInfo) objMcpHandshake;
                        return new StdioMcpEndpoint(serverId2, process, pending2, ids2, scope2, handshake3.getTools(), handshake3.getResources(), handshake3.getPrompts(), timeoutSec2, handshake3.getServerName(), handshake3.getInstructions(), null);
                    } catch (Throwable th3) {
                        th = th3;
                        e = th;
                        CoroutineScopeKt.cancel$default(scope2, null, 1, null);
                        Result.Companion companion4 = Result.INSTANCE;
                        process.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        throw e;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object connectUnsafe$write(McpStdioProcess process, String text, Continuation<? super Unit> continuation) throws McpClientException {
            try {
                synchronized (process.getStdin()) {
                    OutputStream stdin = process.getStdin();
                    byte[] bytes = (text + StringUtils.LF).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    stdin.write(bytes);
                    process.getStdin().flush();
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } catch (IOException e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                throw new McpClientException("MCP stdio process is not accepting input: " + message, null, 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:30:0x00ec A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f3 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003a, B:32:0x00ef, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:44:0x0116, B:45:0x0130, B:46:0x0131, B:47:0x015d, B:48:0x015e, B:49:0x017e), top: B:56:0x003a }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00fd A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003a, B:32:0x00ef, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:44:0x0116, B:45:0x0130, B:46:0x0131, B:47:0x015d, B:48:0x015e, B:49:0x017e), top: B:56:0x003a }] */
        /* JADX WARN: Code duplicated, block: B:38:0x0107 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003a, B:32:0x00ef, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:44:0x0116, B:45:0x0130, B:46:0x0131, B:47:0x015d, B:48:0x015e, B:49:0x017e), top: B:56:0x003a }] */
        /* JADX WARN: Code duplicated, block: B:40:0x010b  */
        /* JADX WARN: Code duplicated, block: B:42:0x010e  */
        /* JADX WARN: Code duplicated, block: B:44:0x0116 A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003a, B:32:0x00ef, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:44:0x0116, B:45:0x0130, B:46:0x0131, B:47:0x015d, B:48:0x015e, B:49:0x017e), top: B:56:0x003a }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0131 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003a, B:32:0x00ef, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:44:0x0116, B:45:0x0130, B:46:0x0131, B:47:0x015d, B:48:0x015e, B:49:0x017e), top: B:56:0x003a }] */
        /* JADX WARN: Code duplicated, block: B:48:0x015e A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:13:0x003a, B:32:0x00ef, B:34:0x00f3, B:36:0x00fd, B:38:0x0107, B:44:0x0116, B:45:0x0130, B:46:0x0131, B:47:0x015d, B:48:0x015e, B:49:0x017e), top: B:56:0x003a }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        public static final Object connectUnsafe$request(AtomicLong ids, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, int $timeoutSec, McpStdioProcess mcpStdioProcess, String method, JsonObject params, Continuation<? super JsonObject> continuation) throws Throwable {
            StdioMcpEndpoint$Companion$connectUnsafe$request$1 stdioMcpEndpoint$Companion$connectUnsafe$request$1;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap2;
            CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap3;
            long id;
            int $timeoutSec2;
            String method2;
            Object objWithTimeoutOrNull;
            String method3;
            JsonObject message;
            JsonElement it;
            Object obj;
            JsonObject jsonObject;
            if (continuation instanceof StdioMcpEndpoint$Companion$connectUnsafe$request$1) {
                stdioMcpEndpoint$Companion$connectUnsafe$request$1 = (StdioMcpEndpoint$Companion$connectUnsafe$request$1) continuation;
                if ((stdioMcpEndpoint$Companion$connectUnsafe$request$1.label & Integer.MIN_VALUE) != 0) {
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.label -= Integer.MIN_VALUE;
                } else {
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1 = new StdioMcpEndpoint$Companion$connectUnsafe$request$1(continuation);
                }
            } else {
                stdioMcpEndpoint$Companion$connectUnsafe$request$1 = new StdioMcpEndpoint$Companion$connectUnsafe$request$1(continuation);
            }
            StdioMcpEndpoint$Companion$connectUnsafe$request$1 stdioMcpEndpoint$Companion$connectUnsafe$request$2 = stdioMcpEndpoint$Companion$connectUnsafe$request$1;
            Object $result = stdioMcpEndpoint$Companion$connectUnsafe$request$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (stdioMcpEndpoint$Companion$connectUnsafe$request$2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    concurrentHashMap2 = concurrentHashMap;
                    long id2 = ids.incrementAndGet();
                    completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    concurrentHashMap2.put(Boxing.boxLong(id2), completableDeferredCompletableDeferred$default);
                    try {
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
                        JsonElementBuildersKt.put(builder$iv, "id", Boxing.boxLong(id2));
                        JsonElementBuildersKt.put(builder$iv, "method", method);
                        builder$iv.put("params", params);
                        String string = builder$iv.build().toString();
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$0 = concurrentHashMap2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$1 = method;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$2 = completableDeferredCompletableDeferred$default;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.I$0 = $timeoutSec;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.J$0 = id2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.label = 1;
                        if (connectUnsafe$write(mcpStdioProcess, string, stdioMcpEndpoint$Companion$connectUnsafe$request$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $timeoutSec2 = $timeoutSec;
                        method2 = method;
                        id = id2;
                        long j = ((long) $timeoutSec2) * 1000;
                        try {
                            StdioMcpEndpoint$Companion$connectUnsafe$request$message$1 stdioMcpEndpoint$Companion$connectUnsafe$request$message$1 = new StdioMcpEndpoint$Companion$connectUnsafe$request$message$1(completableDeferredCompletableDeferred$default, null);
                            stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$0 = concurrentHashMap2;
                            stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$1 = method2;
                            stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$2 = null;
                            stdioMcpEndpoint$Companion$connectUnsafe$request$2.J$0 = id;
                            stdioMcpEndpoint$Companion$connectUnsafe$request$2.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, stdioMcpEndpoint$Companion$connectUnsafe$request$message$1, stdioMcpEndpoint$Companion$connectUnsafe$request$2);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            concurrentHashMap3 = concurrentHashMap2;
                            method3 = method2;
                            message = (JsonObject) objWithTimeoutOrNull;
                            if (message == null) {
                                throw new McpClientException("MCP server did not answer " + method3 + " in time", null, 2, null);
                            }
                            it = (JsonElement) message.get((Object) "error");
                            if (it != null) {
                                throw new McpClientException("MCP server rejected " + method3 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                            }
                            obj = message.get((Object) "result");
                            if (obj instanceof JsonObject) {
                                jsonObject = (JsonObject) obj;
                            } else {
                                jsonObject = null;
                            }
                            if (jsonObject == null) {
                                throw new McpClientException("MCP server returned no result for " + method3, null, 2, null);
                            }
                            concurrentHashMap3.remove(Boxing.boxLong(id));
                            return jsonObject;
                        } catch (Throwable th) {
                            th = th;
                            concurrentHashMap3 = concurrentHashMap2;
                            concurrentHashMap3.remove(Boxing.boxLong(id));
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        concurrentHashMap3 = concurrentHashMap2;
                        id = id2;
                        concurrentHashMap3.remove(Boxing.boxLong(id));
                        throw th;
                    }
                case 1:
                    id = stdioMcpEndpoint$Companion$connectUnsafe$request$2.J$0;
                    $timeoutSec2 = stdioMcpEndpoint$Companion$connectUnsafe$request$2.I$0;
                    CompletableDeferred<JsonObject> completableDeferred = (CompletableDeferred) stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$2;
                    method2 = (String) stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$1;
                    ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap4 = (ConcurrentHashMap) stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        completableDeferredCompletableDeferred$default = completableDeferred;
                        concurrentHashMap2 = concurrentHashMap4;
                        long j2 = ((long) $timeoutSec2) * 1000;
                        StdioMcpEndpoint$Companion$connectUnsafe$request$message$1 stdioMcpEndpoint$Companion$connectUnsafe$request$message$2 = new StdioMcpEndpoint$Companion$connectUnsafe$request$message$1(completableDeferredCompletableDeferred$default, null);
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$0 = concurrentHashMap2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$1 = method2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$2 = null;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.J$0 = id;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$2.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, stdioMcpEndpoint$Companion$connectUnsafe$request$message$2, stdioMcpEndpoint$Companion$connectUnsafe$request$2);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        concurrentHashMap3 = concurrentHashMap2;
                        method3 = method2;
                        message = (JsonObject) objWithTimeoutOrNull;
                        if (message == null) {
                            throw new McpClientException("MCP server did not answer " + method3 + " in time", null, 2, null);
                        }
                        it = (JsonElement) message.get((Object) "error");
                        if (it != null) {
                            throw new McpClientException("MCP server rejected " + method3 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                        }
                        obj = message.get((Object) "result");
                        if (obj instanceof JsonObject) {
                            jsonObject = (JsonObject) obj;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            throw new McpClientException("MCP server returned no result for " + method3, null, 2, null);
                        }
                        concurrentHashMap3.remove(Boxing.boxLong(id));
                        return jsonObject;
                    } catch (Throwable th3) {
                        th = th3;
                        concurrentHashMap3 = concurrentHashMap4;
                        concurrentHashMap3.remove(Boxing.boxLong(id));
                        throw th;
                    }
                case 2:
                    id = stdioMcpEndpoint$Companion$connectUnsafe$request$2.J$0;
                    method3 = (String) stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$1;
                    concurrentHashMap3 = (ConcurrentHashMap) stdioMcpEndpoint$Companion$connectUnsafe$request$2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        message = (JsonObject) objWithTimeoutOrNull;
                        if (message == null) {
                            throw new McpClientException("MCP server did not answer " + method3 + " in time", null, 2, null);
                        }
                        it = (JsonElement) message.get((Object) "error");
                        if (it != null) {
                            throw new McpClientException("MCP server rejected " + method3 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                        }
                        obj = message.get((Object) "result");
                        if (obj instanceof JsonObject) {
                            jsonObject = (JsonObject) obj;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            throw new McpClientException("MCP server returned no result for " + method3, null, 2, null);
                        }
                        concurrentHashMap3.remove(Boxing.boxLong(id));
                        return jsonObject;
                    } catch (Throwable th4) {
                        th = th4;
                        concurrentHashMap3.remove(Boxing.boxLong(id));
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object connectUnsafe$notify(McpStdioProcess process, String method, Continuation<? super Unit> continuation) throws McpClientException {
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
            JsonElementBuildersKt.put(builder$iv, "method", method);
            JsonElementBuildersKt.putJsonObject(builder$iv, "params", new Function1() { // from class: com.mibot.core.cap.mcp.StdioMcpEndpoint$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StdioMcpEndpoint.Companion.connectUnsafe$notify$lambda$6$lambda$5((JsonObjectBuilder) obj);
                }
            });
            Object objConnectUnsafe$write = connectUnsafe$write(process, builder$iv.build().toString(), continuation);
            return objConnectUnsafe$write == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objConnectUnsafe$write : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connectUnsafe$notify$lambda$6$lambda$5(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[LOOP:1: B:39:0x00ab->B:41:0x00b1, LOOP_END] */
        public final Object readMessages(InputStream input, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, Continuation<? super Unit> continuation) {
            Object objM13175constructorimpl;
            String contentOrNull;
            Long longOrNull;
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(input, Charsets.UTF_8);
                BufferedReader reader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                while (true) {
                    String line = readLine(reader);
                    if (line != null) {
                        if (!StringsKt.isBlank(line)) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Companion companion2 = this;
                                JsonElement toJsonElement = StdioMcpEndpoint.json.parseToJsonElement(line);
                                objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            JsonObject message = (JsonObject) objM13175constructorimpl;
                            if (message != null) {
                                Object obj = message.get("id");
                                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                                if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (longOrNull = StringsKt.toLongOrNull(contentOrNull)) != null) {
                                    long id = longOrNull.longValue();
                                    CompletableDeferred<JsonObject> completableDeferredRemove = concurrentHashMap.remove(Boxing.boxLong(id));
                                    if (completableDeferredRemove != null) {
                                        Boxing.boxBoolean(completableDeferredRemove.complete(message));
                                    }
                                }
                            }
                        }
                    } else {
                        throw new McpClientException("MCP stdio server closed its output", null, 2, null);
                    }
                    Iterable iterableValues = concurrentHashMap.values();
                    Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
                    Iterable $this$forEach$iv = iterableValues;
                    for (Object element$iv : $this$forEach$iv) {
                        CompletableDeferred it = (CompletableDeferred) element$iv;
                        it.completeExceptionally(e);
                    }
                    concurrentHashMap.clear();
                    return Unit.INSTANCE;
                }
            } catch (Throwable e) {
                Iterable iterableValues2 = concurrentHashMap.values();
                Intrinsics.checkNotNullExpressionValue(iterableValues2, "<get-values>(...)");
                Iterable $this$forEach$iv2 = iterableValues2;
                while (r3.hasNext()) {
                    CompletableDeferred it2 = (CompletableDeferred) element$iv;
                    it2.completeExceptionally(e);
                }
                concurrentHashMap.clear();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object drainQuietly(InputStream input, Continuation<? super Unit> continuation) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion $this$drainQuietly_u24lambda_u2410 = this;
                InputStreamReader inputStreamReader = new InputStreamReader(input, Charsets.UTF_8);
                BufferedReader reader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                while ($this$drainQuietly_u24lambda_u2410.readLine(reader) != null) {
                }
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        private final String readLine(Reader reader) throws IOException {
            StringBuilder out = new StringBuilder();
            boolean any = false;
            while (true) {
                int c = reader.read();
                if (c < 0) {
                    if (any) {
                        return out.toString();
                    }
                    return null;
                }
                any = true;
                if (c == 10) {
                    return out.toString();
                }
                if (c != 13) {
                    if (out.length() >= 4194304) {
                        throw new IOException("MCP stdio line too long");
                    }
                    out.append((char) c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$11(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
