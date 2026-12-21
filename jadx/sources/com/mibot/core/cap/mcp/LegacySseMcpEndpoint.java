package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.agent.userask.UserAskDeferred;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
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
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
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
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u00ad\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u0012\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001a\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010!J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u0016J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010.J\u001e\u0010/\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010.J\u001e\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010.J\b\u00103\u001a\u000204H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#¨\u00066"}, d2 = {"Lcom/mibot/core/cap/mcp/LegacySseMcpEndpoint;", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "Ljava/io/Closeable;", "serverId", "", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "timeoutSec", "", "sseCall", "Lokhttp3/Call;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tools", "", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/mibot/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "post", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lokhttp3/Response;", "", "serverName", "instructions", "<init>", "(Ljava/lang/String;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/concurrent/atomic/AtomicLong;ILokhttp3/Call;Lkotlinx/coroutines/CoroutineScope;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "getServerId", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function2;", "getServerName", "getInstructions", "readResource", "Lcom/mibot/core/cap/mcp/McpResult;", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrompt", HintConstants.AUTOFILL_HINT_NAME, "arguments", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_CALL, "rpc", "method", "params", AppAfterTask.CLOSE, "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacySseMcpEndpoint implements McpEndpoint, Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MediaType JSON_MEDIA = MediaType.INSTANCE.get("application/json");
    public static final String PROTOCOL_VERSION = "2024-11-05";
    private final AtomicLong ids;
    private final String instructions;
    private final ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> pending;
    private final Function2<String, Continuation<? super Response>, Object> post;
    private final List<McpPromptDescriptor> prompts;
    private final List<McpResourceDescriptor> resources;
    private final CoroutineScope scope;
    private final String serverId;
    private final String serverName;
    private final Call sseCall;
    private final int timeoutSec;
    private final List<McpToolDescriptor> tools;

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {}, l = {84}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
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
            return LegacySseMcpEndpoint.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$getPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {}, l = {71}, m = "getPrompt", n = {}, s = {})
    static final class C11531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11531(Continuation<? super C11531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacySseMcpEndpoint.this.getPrompt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$readResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {}, l = {63}, m = "readResource", n = {}, s = {})
    static final class C11541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11541(Continuation<? super C11541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacySseMcpEndpoint.this.readResource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$rpc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {111, 114}, m = "rpc", n = {"this", "method", UserAskDeferred.STATUS, "id", "this", "method", "id"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0"})
    static final class C11551 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11551(Continuation<? super C11551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacySseMcpEndpoint.this.rpc(null, null, this);
        }
    }

    public /* synthetic */ LegacySseMcpEndpoint(String str, ConcurrentHashMap concurrentHashMap, AtomicLong atomicLong, int i, Call call, CoroutineScope coroutineScope, List list, List list2, List list3, Function2 function2, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, concurrentHashMap, atomicLong, i, call, coroutineScope, list, list2, list3, function2, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LegacySseMcpEndpoint(String serverId, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, AtomicLong ids, int timeoutSec, Call sseCall, CoroutineScope scope, List<McpToolDescriptor> list, List<McpResourceDescriptor> list2, List<McpPromptDescriptor> list3, Function2<? super String, ? super Continuation<? super Response>, ? extends Object> function2, String serverName, String instructions) {
        this.serverId = serverId;
        this.pending = concurrentHashMap;
        this.ids = ids;
        this.timeoutSec = timeoutSec;
        this.sseCall = sseCall;
        this.scope = scope;
        this.tools = list;
        this.resources = list2;
        this.prompts = list3;
        this.post = function2;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.cap.mcp.McpEndpoint
    public Object readResource(String uri, Continuation<? super McpResult> continuation) throws Throwable {
        C11541 c11541;
        Object obj;
        LegacyResultReader legacyResultReader;
        if (continuation instanceof C11541) {
            c11541 = (C11541) continuation;
            if ((c11541.label & Integer.MIN_VALUE) != 0) {
                c11541.label -= Integer.MIN_VALUE;
            } else {
                c11541 = new C11541(continuation);
            }
        } else {
            c11541 = new C11541(continuation);
        }
        Object $result = c11541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11541.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    LegacyResultReader legacyResultReader2 = LegacyResultReader.INSTANCE;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "uri", uri);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    c11541.L$0 = legacyResultReader2;
                    c11541.label = 1;
                    Object objRpc = rpc("resources/read", jsonObjectBuild, c11541);
                    if (objRpc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objRpc;
                    legacyResultReader = legacyResultReader2;
                    break;
                case 1:
                    legacyResultReader = (LegacyResultReader) c11541.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return legacyResultReader.resultToResource((JsonObject) obj);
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
        C11531 c11531;
        Object obj;
        LegacyResultReader legacyResultReader;
        if (continuation instanceof C11531) {
            c11531 = (C11531) continuation;
            if ((c11531.label & Integer.MIN_VALUE) != 0) {
                c11531.label -= Integer.MIN_VALUE;
            } else {
                c11531 = new C11531(continuation);
            }
        } else {
            c11531 = new C11531(continuation);
        }
        Object $result = c11531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11531.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    LegacyResultReader legacyResultReader2 = LegacyResultReader.INSTANCE;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, name);
                    builder$iv.put("arguments", arguments);
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    c11531.L$0 = legacyResultReader2;
                    c11531.label = 1;
                    Object objRpc = rpc("prompts/get", jsonObjectBuild, c11531);
                    if (objRpc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objRpc;
                    legacyResultReader = legacyResultReader2;
                    break;
                    break;
                case 1:
                    legacyResultReader = (LegacyResultReader) c11531.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return legacyResultReader.resultToPrompt((JsonObject) obj);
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
    public Object call(String name, JsonObject arguments, Continuation<? super McpResult> continuation) throws Throwable {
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
                return LegacyResultReader.INSTANCE.resultToMcpResult(result);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00ed A[Catch: all -> 0x01d2, TRY_LEAVE, TryCatch #0 {all -> 0x01d2, blocks: (B:28:0x00d6, B:34:0x00ed, B:58:0x01a9, B:59:0x01d1), top: B:71:0x00d6, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0114  */
    /* JADX WARN: Code duplicated, block: B:42:0x011b A[Catch: all -> 0x0045, TryCatch #3 {all -> 0x0045, blocks: (B:13:0x003f, B:40:0x0117, B:42:0x011b, B:44:0x0125, B:46:0x012f, B:52:0x0140, B:53:0x015a, B:54:0x015b, B:55:0x0187, B:56:0x0188, B:57:0x01a8), top: B:76:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0125 A[Catch: all -> 0x0045, TryCatch #3 {all -> 0x0045, blocks: (B:13:0x003f, B:40:0x0117, B:42:0x011b, B:44:0x0125, B:46:0x012f, B:52:0x0140, B:53:0x015a, B:54:0x015b, B:55:0x0187, B:56:0x0188, B:57:0x01a8), top: B:76:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x012f A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #3 {all -> 0x0045, blocks: (B:13:0x003f, B:40:0x0117, B:42:0x011b, B:44:0x0125, B:46:0x012f, B:52:0x0140, B:53:0x015a, B:54:0x015b, B:55:0x0187, B:56:0x0188, B:57:0x01a8), top: B:76:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0133  */
    /* JADX WARN: Code duplicated, block: B:50:0x0136  */
    /* JADX WARN: Code duplicated, block: B:52:0x0140 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #3 {all -> 0x0045, blocks: (B:13:0x003f, B:40:0x0117, B:42:0x011b, B:44:0x0125, B:46:0x012f, B:52:0x0140, B:53:0x015a, B:54:0x015b, B:55:0x0187, B:56:0x0188, B:57:0x01a8), top: B:76:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015b A[Catch: all -> 0x0045, TryCatch #3 {all -> 0x0045, blocks: (B:13:0x003f, B:40:0x0117, B:42:0x011b, B:44:0x0125, B:46:0x012f, B:52:0x0140, B:53:0x015a, B:54:0x015b, B:55:0x0187, B:56:0x0188, B:57:0x01a8), top: B:76:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0188 A[Catch: all -> 0x0045, TryCatch #3 {all -> 0x0045, blocks: (B:13:0x003f, B:40:0x0117, B:42:0x011b, B:44:0x0125, B:46:0x012f, B:52:0x0140, B:53:0x015a, B:54:0x015b, B:55:0x0187, B:56:0x0188, B:57:0x01a8), top: B:76:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a9 A[Catch: all -> 0x01d2, TRY_ENTER, TryCatch #0 {all -> 0x01d2, blocks: (B:28:0x00d6, B:34:0x00ed, B:58:0x01a9, B:59:0x01d1), top: B:71:0x00d6, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object rpc(String str, final JsonObject params, Continuation<? super JsonObject> continuation) throws Throwable {
        C11551 c11551;
        LegacySseMcpEndpoint legacySseMcpEndpoint;
        String method;
        long id;
        boolean z;
        Object objInvoke;
        CompletableDeferred<JsonObject> completableDeferred;
        long id2;
        Closeable closeable;
        Response response;
        int iCode;
        boolean z2;
        Object objWithTimeoutOrNull;
        Object obj;
        String method2;
        JsonObject message;
        JsonElement it;
        Object obj2;
        JsonObject jsonObject;
        if (continuation instanceof C11551) {
            c11551 = (C11551) continuation;
            if ((c11551.label & Integer.MIN_VALUE) != 0) {
                c11551.label -= Integer.MIN_VALUE;
            } else {
                c11551 = new C11551(continuation);
            }
        } else {
            c11551 = new C11551(continuation);
        }
        C11551 c11552 = c11551;
        Object $result = c11552.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11552.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                legacySseMcpEndpoint = this;
                method = str;
                id = legacySseMcpEndpoint.ids.incrementAndGet();
                CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                legacySseMcpEndpoint.pending.put(Boxing.boxLong(id), completableDeferredCompletableDeferred$default);
                try {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
                    JsonElementBuildersKt.put(builder$iv, "id", Boxing.boxLong(id));
                    JsonElementBuildersKt.put(builder$iv, "method", method);
                    JsonElementBuildersKt.putJsonObject(builder$iv, "params", new Function1() { // from class: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return LegacySseMcpEndpoint.rpc$lambda$6$lambda$5(params, (JsonObjectBuilder) obj3);
                        }
                    });
                    JsonObject body = builder$iv.build();
                    Function2<String, Continuation<? super Response>, Object> function2 = legacySseMcpEndpoint.post;
                    String string = body.toString();
                    c11552.L$0 = legacySseMcpEndpoint;
                    c11552.L$1 = method;
                    c11552.L$2 = completableDeferredCompletableDeferred$default;
                    c11552.J$0 = id;
                    z = true;
                    c11552.label = 1;
                    objInvoke = function2.invoke(string, c11552);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    completableDeferred = completableDeferredCompletableDeferred$default;
                    closeable = (Closeable) objInvoke;
                    try {
                        response = (Response) closeable;
                        iCode = response.code();
                        z2 = false;
                        if (200 <= iCode && iCode < 300) {
                            z2 = z;
                        }
                        if (z2) {
                            throw new McpClientException("MCP server returned HTTP " + response.code() + " for " + method, null, 2, null);
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(closeable, null);
                        long j = ((long) legacySseMcpEndpoint.timeoutSec) * 1000;
                        LegacySseMcpEndpoint$rpc$message$1 legacySseMcpEndpoint$rpc$message$1 = new LegacySseMcpEndpoint$rpc$message$1(completableDeferred, null);
                        c11552.L$0 = legacySseMcpEndpoint;
                        c11552.L$1 = method;
                        c11552.L$2 = null;
                        c11552.J$0 = id;
                        c11552.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, legacySseMcpEndpoint$rpc$message$1, c11552);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objWithTimeoutOrNull;
                        method2 = method;
                        id2 = id;
                        message = (JsonObject) obj;
                        if (message == null) {
                            throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                        }
                        it = (JsonElement) message.get((Object) "error");
                        if (it != null) {
                            throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                        }
                        obj2 = message.get((Object) "result");
                        if (obj2 instanceof JsonObject) {
                            jsonObject = (JsonObject) obj2;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                        }
                        legacySseMcpEndpoint.pending.remove(Boxing.boxLong(id2));
                        return jsonObject;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    id2 = id;
                    legacySseMcpEndpoint.pending.remove(Boxing.boxLong(id2));
                    throw th;
                }
            case 1:
                long id3 = c11552.J$0;
                completableDeferred = (CompletableDeferred) c11552.L$2;
                String method3 = (String) c11552.L$1;
                LegacySseMcpEndpoint legacySseMcpEndpoint2 = (LegacySseMcpEndpoint) c11552.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    z = true;
                    objInvoke = $result;
                    method = method3;
                    legacySseMcpEndpoint = legacySseMcpEndpoint2;
                    id = id3;
                    closeable = (Closeable) objInvoke;
                    response = (Response) closeable;
                    iCode = response.code();
                    z2 = false;
                    if (200 <= iCode) {
                        z2 = z;
                    }
                    if (z2) {
                        throw new McpClientException("MCP server returned HTTP " + response.code() + " for " + method, null, 2, null);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, null);
                    long j2 = ((long) legacySseMcpEndpoint.timeoutSec) * 1000;
                    LegacySseMcpEndpoint$rpc$message$1 legacySseMcpEndpoint$rpc$message$2 = new LegacySseMcpEndpoint$rpc$message$1(completableDeferred, null);
                    c11552.L$0 = legacySseMcpEndpoint;
                    c11552.L$1 = method;
                    c11552.L$2 = null;
                    c11552.J$0 = id;
                    c11552.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, legacySseMcpEndpoint$rpc$message$2, c11552);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objWithTimeoutOrNull;
                    method2 = method;
                    id2 = id;
                    message = (JsonObject) obj;
                    if (message == null) {
                        throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                    }
                    it = (JsonElement) message.get((Object) "error");
                    if (it != null) {
                        throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                    }
                    obj2 = message.get((Object) "result");
                    if (obj2 instanceof JsonObject) {
                        jsonObject = (JsonObject) obj2;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                    }
                    legacySseMcpEndpoint.pending.remove(Boxing.boxLong(id2));
                    return jsonObject;
                } catch (Throwable th4) {
                    th = th4;
                    id2 = id3;
                    legacySseMcpEndpoint = legacySseMcpEndpoint2;
                    legacySseMcpEndpoint.pending.remove(Boxing.boxLong(id2));
                    throw th;
                }
            case 2:
                id2 = c11552.J$0;
                method2 = (String) c11552.L$1;
                legacySseMcpEndpoint = (LegacySseMcpEndpoint) c11552.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    message = (JsonObject) obj;
                    if (message == null) {
                        throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                    }
                    it = (JsonElement) message.get((Object) "error");
                    if (it != null) {
                        throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                    }
                    obj2 = message.get((Object) "result");
                    if (obj2 instanceof JsonObject) {
                        jsonObject = (JsonObject) obj2;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null) {
                        throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                    }
                    legacySseMcpEndpoint.pending.remove(Boxing.boxLong(id2));
                    return jsonObject;
                } catch (Throwable th5) {
                    th = th5;
                    legacySseMcpEndpoint.pending.remove(Boxing.boxLong(id2));
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rpc$lambda$6$lambda$5(JsonObject $params, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonObject $this$forEach$iv = $params;
        for (Map.Entry<String, JsonElement> entry : $this$forEach$iv.entrySet()) {
            String k = entry.getKey();
            JsonElement v = entry.getValue();
            putJsonObject.put(k, v);
        }
        return Unit.INSTANCE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.sseCall.cancel();
        IOException error = new IOException("MCP SSE connection closed");
        Iterable iterableValues = this.pending.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            CompletableDeferred it = (CompletableDeferred) element$iv;
            it.completeExceptionally(error);
        }
        this.pending.clear();
    }

    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001f0!H\u0082@¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mibot/core/cap/mcp/LegacySseMcpEndpoint$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "JSON_MEDIA", "Lokhttp3/MediaType;", "connect", "Lkotlin/Result;", "Lcom/mibot/core/cap/mcp/LegacySseMcpEndpoint;", "serverId", ImagesContract.URL, ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "timeoutSec", "", "clientName", "clientVersion", "protocolVersion", "connect-tZkwj4A", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/Map;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readEvents", "", "base", "Lokhttp3/HttpUrl;", ChatSearchUnits.BODY, "Lokhttp3/ResponseBody;", "endpointUrl", "Lkotlinx/coroutines/CompletableDeferred;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/serialization/json/JsonObject;", "(Lokhttp3/HttpUrl;Lokhttp3/ResponseBody;Lkotlinx/coroutines/CompletableDeferred;Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveEndpoint", "payload", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:114:0x03cc A[Catch: all -> 0x0400, TryCatch #0 {all -> 0x0400, blocks: (B:88:0x0352, B:112:0x03be, B:113:0x03cb, B:51:0x01c2, B:58:0x01d8, B:60:0x01de, B:114:0x03cc, B:115:0x03d9, B:116:0x03da, B:117:0x03ff, B:42:0x0178, B:44:0x017e, B:47:0x018b, B:120:0x0402, B:121:0x0412, B:122:0x0413, B:123:0x0420), top: B:128:0x0029 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x03da A[Catch: all -> 0x0400, TryCatch #0 {all -> 0x0400, blocks: (B:88:0x0352, B:112:0x03be, B:113:0x03cb, B:51:0x01c2, B:58:0x01d8, B:60:0x01de, B:114:0x03cc, B:115:0x03d9, B:116:0x03da, B:117:0x03ff, B:42:0x0178, B:44:0x017e, B:47:0x018b, B:120:0x0402, B:121:0x0412, B:122:0x0413, B:123:0x0420), top: B:128:0x0029 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:58:0x01d8 A[Catch: all -> 0x0400, TryCatch #0 {all -> 0x0400, blocks: (B:88:0x0352, B:112:0x03be, B:113:0x03cb, B:51:0x01c2, B:58:0x01d8, B:60:0x01de, B:114:0x03cc, B:115:0x03d9, B:116:0x03da, B:117:0x03ff, B:42:0x0178, B:44:0x017e, B:47:0x018b, B:120:0x0402, B:121:0x0412, B:122:0x0413, B:123:0x0420), top: B:128:0x0029 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x01de A[Catch: all -> 0x0400, TRY_LEAVE, TryCatch #0 {all -> 0x0400, blocks: (B:88:0x0352, B:112:0x03be, B:113:0x03cb, B:51:0x01c2, B:58:0x01d8, B:60:0x01de, B:114:0x03cc, B:115:0x03d9, B:116:0x03da, B:117:0x03ff, B:42:0x0178, B:44:0x017e, B:47:0x018b, B:120:0x0402, B:121:0x0412, B:122:0x0413, B:123:0x0420), top: B:128:0x0029 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x027e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:72:0x027f  */
        /* JADX WARN: Code duplicated, block: B:75:0x0298  */
        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        /* JADX WARN: Code duplicated, block: B:84:0x0309 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:85:0x030a  */
        /* JADX WARN: Code duplicated, block: B:96:0x036d  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r20v4 */
        /* JADX WARN: Type inference failed for: r20v5 */
        /* JADX WARN: Type inference failed for: r20v6 */
        /* JADX WARN: Type inference failed for: r20v7, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r8v10 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v15 */
        /* JADX WARN: Type inference failed for: r8v17, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r8v18, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r8v19 */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* JADX WARN: Type inference failed for: r8v21, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r8v22 */
        /* JADX WARN: Type inference failed for: r8v23 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v9 */
        /* JADX INFO: renamed from: connect-tZkwj4A, reason: not valid java name */
        public final Object m8677connecttZkwj4A(String str, String str2, OkHttpClient okHttpClient, Map<String, String> map, int i, String str3, String str4, String str5, Continuation<? super Result<LegacySseMcpEndpoint>> continuation) {
            LegacySseMcpEndpoint$Companion$connect$1 legacySseMcpEndpoint$Companion$connect$1;
            String str6;
            Map<String, String> map2;
            String str7;
            String str8;
            String str9;
            Companion companion;
            Object objAwaitStream;
            HttpUrl httpUrl;
            int i2;
            int i3;
            OkHttpClient okHttpClient2;
            Call call;
            Response response;
            int iCode;
            boolean z;
            ResponseBody responseBodyBody;
            int i4;
            CoroutineScope CoroutineScope;
            ConcurrentHashMap concurrentHashMap;
            Job jobLaunch$default;
            int i5;
            ResponseBody responseBody;
            CoroutineScope coroutineScope;
            Call call2;
            ?? r8;
            Object objWithTimeoutOrNull;
            Object obj;
            int i6;
            ConcurrentHashMap concurrentHashMap2;
            int i7;
            String str10;
            String str11;
            ResponseBody responseBody2;
            String str12;
            OkHttpClient okHttpClient3;
            Map<String, String> map3;
            HttpUrl httpUrl2;
            AtomicLong atomicLong;
            ?? r20;
            ConcurrentHashMap concurrentHashMap3;
            ConcurrentHashMap concurrentHashMap4;
            HttpUrl httpUrl3;
            int i8;
            String str13;
            AtomicLong atomicLong2;
            if (continuation instanceof LegacySseMcpEndpoint$Companion$connect$1) {
                legacySseMcpEndpoint$Companion$connect$1 = (LegacySseMcpEndpoint$Companion$connect$1) continuation;
                if ((legacySseMcpEndpoint$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    legacySseMcpEndpoint$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    legacySseMcpEndpoint$Companion$connect$1 = new LegacySseMcpEndpoint$Companion$connect$1(this, continuation);
                }
            } else {
                legacySseMcpEndpoint$Companion$connect$1 = new LegacySseMcpEndpoint$Companion$connect$1(this, continuation);
            }
            Object objMcpHandshake = legacySseMcpEndpoint$Companion$connect$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (legacySseMcpEndpoint$Companion$connect$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(objMcpHandshake);
                        str6 = str3;
                        map2 = map;
                        str7 = str5;
                        str8 = str;
                        str9 = str4;
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            companion = this;
                            int i9 = 0;
                            HttpUrl httpUrl4 = HttpUrl.INSTANCE.parse(str2);
                            if (httpUrl4 == null) {
                                throw new McpClientException("invalid MCP server URL", null, 2, null);
                            }
                            if (!(1 <= i && i < 601)) {
                                throw new IllegalArgumentException("timeoutSec must be 1..600".toString());
                            }
                            OkHttpClient okHttpClientBuild = okHttpClient.newBuilder().followRedirects(false).followSslRedirects(false).build();
                            Request.Builder builderHeader = new Request.Builder().url(httpUrl4).header(HttpHeaders.ACCEPT, "text/event-stream");
                            for (Map.Entry<String, String> entry : map2.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                Object obj2 = objMcpHandshake;
                                int i10 = i9;
                                if (!StringsKt.equals(key, HttpHeaders.ACCEPT, true)) {
                                    builderHeader.header(key, value);
                                }
                                i9 = i10;
                                objMcpHandshake = obj2;
                            }
                            int i11 = i9;
                            Call callNewCall = okHttpClientBuild.newCall(builderHeader.get().build());
                            legacySseMcpEndpoint$Companion$connect$1.L$0 = str8;
                            legacySseMcpEndpoint$Companion$connect$1.L$1 = map2;
                            legacySseMcpEndpoint$Companion$connect$1.L$2 = str6;
                            legacySseMcpEndpoint$Companion$connect$1.L$3 = str9;
                            legacySseMcpEndpoint$Companion$connect$1.L$4 = str7;
                            legacySseMcpEndpoint$Companion$connect$1.L$5 = companion;
                            legacySseMcpEndpoint$Companion$connect$1.L$6 = okHttpClientBuild;
                            legacySseMcpEndpoint$Companion$connect$1.L$7 = httpUrl4;
                            legacySseMcpEndpoint$Companion$connect$1.L$8 = callNewCall;
                            legacySseMcpEndpoint$Companion$connect$1.I$0 = i;
                            legacySseMcpEndpoint$Companion$connect$1.label = 1;
                            objAwaitStream = HttpMcpClientKt.awaitStream(callNewCall, legacySseMcpEndpoint$Companion$connect$1);
                            if (objAwaitStream == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            httpUrl = httpUrl4;
                            i2 = i;
                            i3 = i11;
                            okHttpClient2 = okHttpClientBuild;
                            call = callNewCall;
                            response = (Response) objAwaitStream;
                            iCode = response.code();
                            if (200 <= iCode || iCode >= 300) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                response.close();
                                throw new McpClientException("legacy MCP SSE returned HTTP " + response.code(), null, 2, null);
                            }
                            responseBodyBody = response.body();
                            if (responseBodyBody != null) {
                                throw new McpClientException("legacy MCP SSE returned no body", null, 2, null);
                            }
                            i4 = i3;
                            CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
                            concurrentHashMap = new ConcurrentHashMap();
                            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new LegacySseMcpEndpoint$Companion$connect$2$reader$1(companion, httpUrl, responseBodyBody, completableDeferredCompletableDeferred$default, concurrentHashMap, null), 3, null);
                            i5 = i2;
                            try {
                                long jMin = Math.min(((long) i2) * 1000, 15000L);
                                LegacySseMcpEndpoint$Companion$connect$2$postUrl$1 legacySseMcpEndpoint$Companion$connect$2$postUrl$1 = new LegacySseMcpEndpoint$Companion$connect$2$postUrl$1(completableDeferredCompletableDeferred$default, null);
                                legacySseMcpEndpoint$Companion$connect$1.L$0 = str8;
                                legacySseMcpEndpoint$Companion$connect$1.L$1 = map2;
                                legacySseMcpEndpoint$Companion$connect$1.L$2 = str6;
                                legacySseMcpEndpoint$Companion$connect$1.L$3 = str9;
                                legacySseMcpEndpoint$Companion$connect$1.L$4 = str7;
                                legacySseMcpEndpoint$Companion$connect$1.L$5 = okHttpClient2;
                                legacySseMcpEndpoint$Companion$connect$1.L$6 = call;
                                legacySseMcpEndpoint$Companion$connect$1.L$7 = responseBodyBody;
                                try {
                                    legacySseMcpEndpoint$Companion$connect$1.L$8 = CoroutineScope;
                                    legacySseMcpEndpoint$Companion$connect$1.L$9 = concurrentHashMap;
                                    try {
                                        legacySseMcpEndpoint$Companion$connect$1.L$10 = jobLaunch$default;
                                        try {
                                            legacySseMcpEndpoint$Companion$connect$1.I$0 = i5;
                                            legacySseMcpEndpoint$Companion$connect$1.label = 2;
                                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jMin, legacySseMcpEndpoint$Companion$connect$2$postUrl$1, legacySseMcpEndpoint$Companion$connect$1);
                                            obj = coroutine_suspended;
                                            if (objWithTimeoutOrNull == obj) {
                                                return obj;
                                            }
                                            i6 = i4;
                                            concurrentHashMap2 = concurrentHashMap;
                                            i7 = i5;
                                            str10 = str8;
                                            r8 = jobLaunch$default;
                                            str11 = str7;
                                            coroutineScope = CoroutineScope;
                                            responseBody2 = responseBodyBody;
                                            String str14 = str6;
                                            call2 = call;
                                            str12 = str14;
                                            Map<String, String> map4 = map2;
                                            okHttpClient3 = okHttpClient2;
                                            map3 = map4;
                                            try {
                                                httpUrl2 = (HttpUrl) objWithTimeoutOrNull;
                                                try {
                                                    if (httpUrl2 == null) {
                                                        throw new McpClientException("legacy MCP SSE did not provide an endpoint", null, 2, null);
                                                    }
                                                    try {
                                                        String str15 = str12;
                                                        r20 = r8;
                                                        atomicLong = new AtomicLong(0L);
                                                        LegacySseMcpEndpoint$Companion$connect$2$handshake$1 legacySseMcpEndpoint$Companion$connect$2$handshake$1 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$1(atomicLong, concurrentHashMap2, i7, httpUrl2, map3, okHttpClient3, null);
                                                        LegacySseMcpEndpoint$Companion$connect$2$handshake$2 legacySseMcpEndpoint$Companion$connect$2$handshake$2 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$2(httpUrl2, map3, okHttpClient3, i7, null);
                                                        legacySseMcpEndpoint$Companion$connect$1.L$0 = str10;
                                                        legacySseMcpEndpoint$Companion$connect$1.L$1 = map3;
                                                        legacySseMcpEndpoint$Companion$connect$1.L$2 = okHttpClient3;
                                                        legacySseMcpEndpoint$Companion$connect$1.L$3 = call2;
                                                        legacySseMcpEndpoint$Companion$connect$1.L$4 = responseBody2;
                                                        legacySseMcpEndpoint$Companion$connect$1.L$5 = coroutineScope;
                                                        legacySseMcpEndpoint$Companion$connect$1.L$6 = concurrentHashMap2;
                                                        concurrentHashMap3 = concurrentHashMap2;
                                                        try {
                                                            legacySseMcpEndpoint$Companion$connect$1.L$7 = r20;
                                                            legacySseMcpEndpoint$Companion$connect$1.L$8 = httpUrl2;
                                                            legacySseMcpEndpoint$Companion$connect$1.L$9 = atomicLong;
                                                            legacySseMcpEndpoint$Companion$connect$1.L$10 = null;
                                                            legacySseMcpEndpoint$Companion$connect$1.I$0 = i7;
                                                            legacySseMcpEndpoint$Companion$connect$1.label = 3;
                                                            objMcpHandshake = McpHandshakeKt.mcpHandshake(str11, str15, str9, legacySseMcpEndpoint$Companion$connect$2$handshake$1, legacySseMcpEndpoint$Companion$connect$2$handshake$2, legacySseMcpEndpoint$Companion$connect$1);
                                                            if (objMcpHandshake == obj) {
                                                                return obj;
                                                            }
                                                            concurrentHashMap4 = concurrentHashMap3;
                                                            httpUrl3 = httpUrl2;
                                                            i8 = i7;
                                                            responseBody = responseBody2;
                                                            str13 = str10;
                                                            r8 = r20;
                                                            atomicLong2 = atomicLong;
                                                            try {
                                                                McpHandshakeInfo mcpHandshakeInfo = (McpHandshakeInfo) objMcpHandshake;
                                                                return Result.m13175constructorimpl(new LegacySseMcpEndpoint(str13, concurrentHashMap4, atomicLong2, i8, call2, coroutineScope, mcpHandshakeInfo.getTools(), mcpHandshakeInfo.getResources(), mcpHandshakeInfo.getPrompts(), new LegacySseMcpEndpoint$Companion$connect$2$2(httpUrl3, map3, okHttpClient3, i8), mcpHandshakeInfo.getServerName(), mcpHandshakeInfo.getInstructions(), null));
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                Job.DefaultImpls.cancel$default((Job) r8, (CancellationException) null, 1, (Object) null);
                                                                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                                                                call2.cancel();
                                                                responseBody.close();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            responseBody = responseBody2;
                                                            r8 = r20;
                                                            Job.DefaultImpls.cancel$default((Job) r8, (CancellationException) null, 1, (Object) null);
                                                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                                                            call2.cancel();
                                                            responseBody.close();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        responseBody = responseBody2;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    responseBody = responseBody2;
                                                    r8 = 1000;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                responseBody = responseBody2;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            responseBody = responseBodyBody;
                                            coroutineScope = CoroutineScope;
                                            call2 = call;
                                            r8 = jobLaunch$default;
                                            Job.DefaultImpls.cancel$default((Job) r8, (CancellationException) null, 1, (Object) null);
                                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                                            call2.cancel();
                                            responseBody.close();
                                            throw th;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        responseBody = responseBodyBody;
                                        coroutineScope = CoroutineScope;
                                        call2 = call;
                                        r8 = jobLaunch$default;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    responseBody = responseBodyBody;
                                    coroutineScope = CoroutineScope;
                                    call2 = call;
                                    r8 = jobLaunch$default;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                responseBody = responseBodyBody;
                                coroutineScope = CoroutineScope;
                                call2 = call;
                                r8 = jobLaunch$default;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            Result.Companion companion3 = Result.INSTANCE;
                            return Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        break;
                    case 1:
                        i2 = legacySseMcpEndpoint$Companion$connect$1.I$0;
                        call = (Call) legacySseMcpEndpoint$Companion$connect$1.L$8;
                        httpUrl = (HttpUrl) legacySseMcpEndpoint$Companion$connect$1.L$7;
                        okHttpClient2 = (OkHttpClient) legacySseMcpEndpoint$Companion$connect$1.L$6;
                        companion = (Companion) legacySseMcpEndpoint$Companion$connect$1.L$5;
                        str7 = (String) legacySseMcpEndpoint$Companion$connect$1.L$4;
                        str9 = (String) legacySseMcpEndpoint$Companion$connect$1.L$3;
                        str6 = (String) legacySseMcpEndpoint$Companion$connect$1.L$2;
                        map2 = (Map) legacySseMcpEndpoint$Companion$connect$1.L$1;
                        str8 = (String) legacySseMcpEndpoint$Companion$connect$1.L$0;
                        try {
                            ResultKt.throwOnFailure(objMcpHandshake);
                            i3 = 0;
                            objAwaitStream = objMcpHandshake;
                            response = (Response) objAwaitStream;
                            iCode = response.code();
                            if (200 <= iCode) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                response.close();
                                throw new McpClientException("legacy MCP SSE returned HTTP " + response.code(), null, 2, null);
                            }
                            responseBodyBody = response.body();
                            if (responseBodyBody != null) {
                                throw new McpClientException("legacy MCP SSE returned no body", null, 2, null);
                            }
                            i4 = i3;
                            CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
                            concurrentHashMap = new ConcurrentHashMap();
                            CompletableDeferred completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new LegacySseMcpEndpoint$Companion$connect$2$reader$1(companion, httpUrl, responseBodyBody, completableDeferredCompletableDeferred$default2, concurrentHashMap, null), 3, null);
                            i5 = i2;
                            long jMin2 = Math.min(((long) i2) * 1000, 15000L);
                            LegacySseMcpEndpoint$Companion$connect$2$postUrl$1 legacySseMcpEndpoint$Companion$connect$2$postUrl$2 = new LegacySseMcpEndpoint$Companion$connect$2$postUrl$1(completableDeferredCompletableDeferred$default2, null);
                            legacySseMcpEndpoint$Companion$connect$1.L$0 = str8;
                            legacySseMcpEndpoint$Companion$connect$1.L$1 = map2;
                            legacySseMcpEndpoint$Companion$connect$1.L$2 = str6;
                            legacySseMcpEndpoint$Companion$connect$1.L$3 = str9;
                            legacySseMcpEndpoint$Companion$connect$1.L$4 = str7;
                            legacySseMcpEndpoint$Companion$connect$1.L$5 = okHttpClient2;
                            legacySseMcpEndpoint$Companion$connect$1.L$6 = call;
                            legacySseMcpEndpoint$Companion$connect$1.L$7 = responseBodyBody;
                            legacySseMcpEndpoint$Companion$connect$1.L$8 = CoroutineScope;
                            legacySseMcpEndpoint$Companion$connect$1.L$9 = concurrentHashMap;
                            legacySseMcpEndpoint$Companion$connect$1.L$10 = jobLaunch$default;
                            legacySseMcpEndpoint$Companion$connect$1.I$0 = i5;
                            legacySseMcpEndpoint$Companion$connect$1.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jMin2, legacySseMcpEndpoint$Companion$connect$2$postUrl$2, legacySseMcpEndpoint$Companion$connect$1);
                            obj = coroutine_suspended;
                            if (objWithTimeoutOrNull == obj) {
                                return obj;
                            }
                            i6 = i4;
                            concurrentHashMap2 = concurrentHashMap;
                            i7 = i5;
                            str10 = str8;
                            r8 = jobLaunch$default;
                            str11 = str7;
                            coroutineScope = CoroutineScope;
                            responseBody2 = responseBodyBody;
                            String str16 = str6;
                            call2 = call;
                            str12 = str16;
                            Map<String, String> map5 = map2;
                            okHttpClient3 = okHttpClient2;
                            map3 = map5;
                            httpUrl2 = (HttpUrl) objWithTimeoutOrNull;
                            if (httpUrl2 == null) {
                                throw new McpClientException("legacy MCP SSE did not provide an endpoint", null, 2, null);
                            }
                            String str17 = str12;
                            r20 = r8;
                            atomicLong = new AtomicLong(0L);
                            LegacySseMcpEndpoint$Companion$connect$2$handshake$1 legacySseMcpEndpoint$Companion$connect$2$handshake$3 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$1(atomicLong, concurrentHashMap2, i7, httpUrl2, map3, okHttpClient3, null);
                            LegacySseMcpEndpoint$Companion$connect$2$handshake$2 legacySseMcpEndpoint$Companion$connect$2$handshake$4 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$2(httpUrl2, map3, okHttpClient3, i7, null);
                            legacySseMcpEndpoint$Companion$connect$1.L$0 = str10;
                            legacySseMcpEndpoint$Companion$connect$1.L$1 = map3;
                            legacySseMcpEndpoint$Companion$connect$1.L$2 = okHttpClient3;
                            legacySseMcpEndpoint$Companion$connect$1.L$3 = call2;
                            legacySseMcpEndpoint$Companion$connect$1.L$4 = responseBody2;
                            legacySseMcpEndpoint$Companion$connect$1.L$5 = coroutineScope;
                            legacySseMcpEndpoint$Companion$connect$1.L$6 = concurrentHashMap2;
                            concurrentHashMap3 = concurrentHashMap2;
                            legacySseMcpEndpoint$Companion$connect$1.L$7 = r20;
                            legacySseMcpEndpoint$Companion$connect$1.L$8 = httpUrl2;
                            legacySseMcpEndpoint$Companion$connect$1.L$9 = atomicLong;
                            legacySseMcpEndpoint$Companion$connect$1.L$10 = null;
                            legacySseMcpEndpoint$Companion$connect$1.I$0 = i7;
                            legacySseMcpEndpoint$Companion$connect$1.label = 3;
                            objMcpHandshake = McpHandshakeKt.mcpHandshake(str11, str17, str9, legacySseMcpEndpoint$Companion$connect$2$handshake$3, legacySseMcpEndpoint$Companion$connect$2$handshake$4, legacySseMcpEndpoint$Companion$connect$1);
                            if (objMcpHandshake == obj) {
                                return obj;
                            }
                            concurrentHashMap4 = concurrentHashMap3;
                            httpUrl3 = httpUrl2;
                            i8 = i7;
                            responseBody = responseBody2;
                            str13 = str10;
                            r8 = r20;
                            atomicLong2 = atomicLong;
                            McpHandshakeInfo mcpHandshakeInfo2 = (McpHandshakeInfo) objMcpHandshake;
                            return Result.m13175constructorimpl(new LegacySseMcpEndpoint(str13, concurrentHashMap4, atomicLong2, i8, call2, coroutineScope, mcpHandshakeInfo2.getTools(), mcpHandshakeInfo2.getResources(), mcpHandshakeInfo2.getPrompts(), new LegacySseMcpEndpoint$Companion$connect$2$2(httpUrl3, map3, okHttpClient3, i8), mcpHandshakeInfo2.getServerName(), mcpHandshakeInfo2.getInstructions(), null));
                        } catch (Throwable th11) {
                            th = th11;
                            Result.Companion companion4 = Result.INSTANCE;
                            return Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    case 2:
                        int i12 = legacySseMcpEndpoint$Companion$connect$1.I$0;
                        r8 = (Job) legacySseMcpEndpoint$Companion$connect$1.L$10;
                        ConcurrentHashMap concurrentHashMap5 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$1.L$9;
                        coroutineScope = (CoroutineScope) legacySseMcpEndpoint$Companion$connect$1.L$8;
                        responseBody = (ResponseBody) legacySseMcpEndpoint$Companion$connect$1.L$7;
                        call2 = (Call) legacySseMcpEndpoint$Companion$connect$1.L$6;
                        OkHttpClient okHttpClient4 = (OkHttpClient) legacySseMcpEndpoint$Companion$connect$1.L$5;
                        str11 = (String) legacySseMcpEndpoint$Companion$connect$1.L$4;
                        String str18 = (String) legacySseMcpEndpoint$Companion$connect$1.L$3;
                        str12 = (String) legacySseMcpEndpoint$Companion$connect$1.L$2;
                        Map<String, String> map6 = (Map) legacySseMcpEndpoint$Companion$connect$1.L$1;
                        String str19 = (String) legacySseMcpEndpoint$Companion$connect$1.L$0;
                        try {
                            ResultKt.throwOnFailure(objMcpHandshake);
                            i7 = i12;
                            obj = coroutine_suspended;
                            i6 = 0;
                            responseBody2 = responseBody;
                            str9 = str18;
                            okHttpClient3 = okHttpClient4;
                            map3 = map6;
                            concurrentHashMap2 = concurrentHashMap5;
                            str10 = str19;
                            objWithTimeoutOrNull = objMcpHandshake;
                            r8 = r8;
                            httpUrl2 = (HttpUrl) objWithTimeoutOrNull;
                            if (httpUrl2 == null) {
                                throw new McpClientException("legacy MCP SSE did not provide an endpoint", null, 2, null);
                            }
                            String str110 = str12;
                            r20 = r8;
                            atomicLong = new AtomicLong(0L);
                            LegacySseMcpEndpoint$Companion$connect$2$handshake$1 legacySseMcpEndpoint$Companion$connect$2$handshake$5 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$1(atomicLong, concurrentHashMap2, i7, httpUrl2, map3, okHttpClient3, null);
                            LegacySseMcpEndpoint$Companion$connect$2$handshake$2 legacySseMcpEndpoint$Companion$connect$2$handshake$6 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$2(httpUrl2, map3, okHttpClient3, i7, null);
                            legacySseMcpEndpoint$Companion$connect$1.L$0 = str10;
                            legacySseMcpEndpoint$Companion$connect$1.L$1 = map3;
                            legacySseMcpEndpoint$Companion$connect$1.L$2 = okHttpClient3;
                            legacySseMcpEndpoint$Companion$connect$1.L$3 = call2;
                            legacySseMcpEndpoint$Companion$connect$1.L$4 = responseBody2;
                            legacySseMcpEndpoint$Companion$connect$1.L$5 = coroutineScope;
                            legacySseMcpEndpoint$Companion$connect$1.L$6 = concurrentHashMap2;
                            concurrentHashMap3 = concurrentHashMap2;
                            legacySseMcpEndpoint$Companion$connect$1.L$7 = r20;
                            legacySseMcpEndpoint$Companion$connect$1.L$8 = httpUrl2;
                            legacySseMcpEndpoint$Companion$connect$1.L$9 = atomicLong;
                            legacySseMcpEndpoint$Companion$connect$1.L$10 = null;
                            legacySseMcpEndpoint$Companion$connect$1.I$0 = i7;
                            legacySseMcpEndpoint$Companion$connect$1.label = 3;
                            objMcpHandshake = McpHandshakeKt.mcpHandshake(str11, str110, str9, legacySseMcpEndpoint$Companion$connect$2$handshake$5, legacySseMcpEndpoint$Companion$connect$2$handshake$6, legacySseMcpEndpoint$Companion$connect$1);
                            if (objMcpHandshake == obj) {
                                return obj;
                            }
                            concurrentHashMap4 = concurrentHashMap3;
                            httpUrl3 = httpUrl2;
                            i8 = i7;
                            responseBody = responseBody2;
                            str13 = str10;
                            r8 = r20;
                            atomicLong2 = atomicLong;
                            McpHandshakeInfo mcpHandshakeInfo3 = (McpHandshakeInfo) objMcpHandshake;
                            return Result.m13175constructorimpl(new LegacySseMcpEndpoint(str13, concurrentHashMap4, atomicLong2, i8, call2, coroutineScope, mcpHandshakeInfo3.getTools(), mcpHandshakeInfo3.getResources(), mcpHandshakeInfo3.getPrompts(), new LegacySseMcpEndpoint$Companion$connect$2$2(httpUrl3, map3, okHttpClient3, i8), mcpHandshakeInfo3.getServerName(), mcpHandshakeInfo3.getInstructions(), null));
                        } catch (Throwable th12) {
                            th = th12;
                            Job.DefaultImpls.cancel$default((Job) r8, (CancellationException) null, 1, (Object) null);
                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                            call2.cancel();
                            responseBody.close();
                            throw th;
                        }
                    case 3:
                        i8 = legacySseMcpEndpoint$Companion$connect$1.I$0;
                        atomicLong2 = (AtomicLong) legacySseMcpEndpoint$Companion$connect$1.L$9;
                        httpUrl3 = (HttpUrl) legacySseMcpEndpoint$Companion$connect$1.L$8;
                        r8 = (Job) legacySseMcpEndpoint$Companion$connect$1.L$7;
                        ConcurrentHashMap concurrentHashMap6 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$1.L$6;
                        coroutineScope = (CoroutineScope) legacySseMcpEndpoint$Companion$connect$1.L$5;
                        responseBody = (ResponseBody) legacySseMcpEndpoint$Companion$connect$1.L$4;
                        call2 = (Call) legacySseMcpEndpoint$Companion$connect$1.L$3;
                        okHttpClient3 = (OkHttpClient) legacySseMcpEndpoint$Companion$connect$1.L$2;
                        map3 = (Map) legacySseMcpEndpoint$Companion$connect$1.L$1;
                        String str20 = (String) legacySseMcpEndpoint$Companion$connect$1.L$0;
                        try {
                            ResultKt.throwOnFailure(objMcpHandshake);
                            str13 = str20;
                            concurrentHashMap4 = concurrentHashMap6;
                            r8 = r8;
                            McpHandshakeInfo mcpHandshakeInfo4 = (McpHandshakeInfo) objMcpHandshake;
                            return Result.m13175constructorimpl(new LegacySseMcpEndpoint(str13, concurrentHashMap4, atomicLong2, i8, call2, coroutineScope, mcpHandshakeInfo4.getTools(), mcpHandshakeInfo4.getResources(), mcpHandshakeInfo4.getPrompts(), new LegacySseMcpEndpoint$Companion$connect$2$2(httpUrl3, map3, okHttpClient3, i8), mcpHandshakeInfo4.getServerName(), mcpHandshakeInfo4.getInstructions(), null));
                        } catch (Throwable th13) {
                            th = th13;
                            Job.DefaultImpls.cancel$default((Job) r8, (CancellationException) null, 1, (Object) null);
                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                            call2.cancel();
                            responseBody.close();
                            throw th;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th14) {
                th = th14;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object connect_tZkwj4A$lambda$11$postRaw(HttpUrl postUrl, Map<String, String> map, OkHttpClient client, int $timeoutSec, String text, Continuation<? super Response> continuation) {
            Request.Builder builder = new Request.Builder().url(postUrl).header(HttpHeaders.CONTENT_TYPE, "application/json").header(HttpHeaders.ACCEPT, "application/json, text/event-stream");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                if (!StringsKt.equals(k, HttpHeaders.CONTENT_TYPE, true) && !StringsKt.equals(k, HttpHeaders.ACCEPT, true)) {
                    builder.header(k, v);
                }
            }
            return HttpMcpClientKt.await(client.newBuilder().callTimeout($timeoutSec, TimeUnit.SECONDS).build().newCall(builder.post(RequestBody.INSTANCE.create(text, LegacySseMcpEndpoint.JSON_MEDIA)).build()), $timeoutSec, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:35:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f9 A[Catch: all -> 0x01d8, TRY_LEAVE, TryCatch #3 {all -> 0x01d8, blocks: (B:30:0x00e3, B:37:0x00f9, B:61:0x01af, B:62:0x01d7), top: B:81:0x00e3, outer: #5 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x011c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x011d  */
        /* JADX WARN: Code duplicated, block: B:45:0x0123 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003b, B:43:0x011f, B:45:0x0123, B:47:0x012d, B:49:0x0137, B:55:0x0146, B:56:0x0160, B:57:0x0161, B:58:0x018d, B:59:0x018e, B:60:0x01ae), top: B:78:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:47:0x012d A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003b, B:43:0x011f, B:45:0x0123, B:47:0x012d, B:49:0x0137, B:55:0x0146, B:56:0x0160, B:57:0x0161, B:58:0x018d, B:59:0x018e, B:60:0x01ae), top: B:78:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0137 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003b, B:43:0x011f, B:45:0x0123, B:47:0x012d, B:49:0x0137, B:55:0x0146, B:56:0x0160, B:57:0x0161, B:58:0x018d, B:59:0x018e, B:60:0x01ae), top: B:78:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:51:0x013b  */
        /* JADX WARN: Code duplicated, block: B:53:0x013e  */
        /* JADX WARN: Code duplicated, block: B:55:0x0146 A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003b, B:43:0x011f, B:45:0x0123, B:47:0x012d, B:49:0x0137, B:55:0x0146, B:56:0x0160, B:57:0x0161, B:58:0x018d, B:59:0x018e, B:60:0x01ae), top: B:78:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0161 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003b, B:43:0x011f, B:45:0x0123, B:47:0x012d, B:49:0x0137, B:55:0x0146, B:56:0x0160, B:57:0x0161, B:58:0x018d, B:59:0x018e, B:60:0x01ae), top: B:78:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:59:0x018e A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003b, B:43:0x011f, B:45:0x0123, B:47:0x012d, B:49:0x0137, B:55:0x0146, B:56:0x0160, B:57:0x0161, B:58:0x018d, B:59:0x018e, B:60:0x01ae), top: B:78:0x003b }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01af A[Catch: all -> 0x01d8, TRY_ENTER, TryCatch #3 {all -> 0x01d8, blocks: (B:30:0x00e3, B:37:0x00f9, B:61:0x01af, B:62:0x01d7), top: B:81:0x00e3, outer: #5 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        public static final Object connect_tZkwj4A$lambda$11$request(AtomicLong ids, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, int $timeoutSec, HttpUrl postUrl, Map<String, String> map, OkHttpClient client, String str, final JsonObject params, Continuation<? super JsonObject> continuation) throws Throwable {
            LegacySseMcpEndpoint$Companion$connect$2$request$2 legacySseMcpEndpoint$Companion$connect$2$request$2;
            String method;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap2;
            long id;
            Object objConnect_tZkwj4A$lambda$11$postRaw;
            CompletableDeferred<JsonObject> completableDeferred;
            int $timeoutSec2;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap3;
            Closeable closeable;
            Response r;
            int iCode;
            Object objWithTimeoutOrNull;
            String method2;
            JsonObject message;
            JsonElement it;
            Object obj;
            JsonObject jsonObject;
            if (continuation instanceof LegacySseMcpEndpoint$Companion$connect$2$request$2) {
                legacySseMcpEndpoint$Companion$connect$2$request$2 = (LegacySseMcpEndpoint$Companion$connect$2$request$2) continuation;
                if ((legacySseMcpEndpoint$Companion$connect$2$request$2.label & Integer.MIN_VALUE) != 0) {
                    legacySseMcpEndpoint$Companion$connect$2$request$2.label -= Integer.MIN_VALUE;
                } else {
                    legacySseMcpEndpoint$Companion$connect$2$request$2 = new LegacySseMcpEndpoint$Companion$connect$2$request$2(continuation);
                }
            } else {
                legacySseMcpEndpoint$Companion$connect$2$request$2 = new LegacySseMcpEndpoint$Companion$connect$2$request$2(continuation);
            }
            LegacySseMcpEndpoint$Companion$connect$2$request$2 legacySseMcpEndpoint$Companion$connect$2$request$3 = legacySseMcpEndpoint$Companion$connect$2$request$2;
            Object $result = legacySseMcpEndpoint$Companion$connect$2$request$3.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z = true;
            switch (legacySseMcpEndpoint$Companion$connect$2$request$3.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    method = str;
                    long id2 = ids.incrementAndGet();
                    CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    concurrentHashMap.put(Boxing.boxLong(id2), completableDeferredCompletableDeferred$default);
                    try {
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
                        JsonElementBuildersKt.put(builder$iv, "id", Boxing.boxLong(id2));
                        JsonElementBuildersKt.put(builder$iv, "method", method);
                        JsonElementBuildersKt.putJsonObject(builder$iv, "params", new Function1() { // from class: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$Companion$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$request$lambda$6$lambda$5(params, (JsonObjectBuilder) obj2);
                            }
                        });
                        String text = builder$iv.build().toString();
                        legacySseMcpEndpoint$Companion$connect$2$request$3.L$0 = concurrentHashMap;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.L$1 = method;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.L$2 = completableDeferredCompletableDeferred$default;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.I$0 = $timeoutSec;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.J$0 = id2;
                        z = true;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.label = 1;
                        try {
                            objConnect_tZkwj4A$lambda$11$postRaw = connect_tZkwj4A$lambda$11$postRaw(postUrl, map, client, $timeoutSec, text, legacySseMcpEndpoint$Companion$connect$2$request$3);
                            if (objConnect_tZkwj4A$lambda$11$postRaw == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            completableDeferred = completableDeferredCompletableDeferred$default;
                            $timeoutSec2 = $timeoutSec;
                            concurrentHashMap3 = concurrentHashMap;
                            id = id2;
                            closeable = (Closeable) objConnect_tZkwj4A$lambda$11$postRaw;
                            try {
                                r = (Response) closeable;
                                iCode = r.code();
                                if (200 <= iCode || iCode >= 300) {
                                    z = false;
                                }
                                if (z) {
                                    throw new McpClientException("MCP server returned HTTP " + r.code() + " for " + method, null, 2, null);
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(closeable, null);
                                LegacySseMcpEndpoint$Companion$connect$2$request$message$1 legacySseMcpEndpoint$Companion$connect$2$request$message$1 = new LegacySseMcpEndpoint$Companion$connect$2$request$message$1(completableDeferred, null);
                                legacySseMcpEndpoint$Companion$connect$2$request$3.L$0 = concurrentHashMap3;
                                legacySseMcpEndpoint$Companion$connect$2$request$3.L$1 = method;
                                legacySseMcpEndpoint$Companion$connect$2$request$3.L$2 = null;
                                legacySseMcpEndpoint$Companion$connect$2$request$3.J$0 = id;
                                legacySseMcpEndpoint$Companion$connect$2$request$3.label = 2;
                                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(((long) $timeoutSec2) * 1000, legacySseMcpEndpoint$Companion$connect$2$request$message$1, legacySseMcpEndpoint$Companion$connect$2$request$3);
                                if (objWithTimeoutOrNull == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                concurrentHashMap2 = concurrentHashMap3;
                                method2 = method;
                                message = (JsonObject) objWithTimeoutOrNull;
                                if (message == null) {
                                    throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                                }
                                it = (JsonElement) message.get((Object) "error");
                                if (it != null) {
                                    throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                                }
                                obj = message.get((Object) "result");
                                if (obj instanceof JsonObject) {
                                    jsonObject = (JsonObject) obj;
                                } else {
                                    jsonObject = null;
                                }
                                if (jsonObject == null) {
                                    throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                                }
                                concurrentHashMap2.remove(Boxing.boxLong(id));
                                return jsonObject;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(closeable, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            concurrentHashMap2 = concurrentHashMap;
                            id = id2;
                            concurrentHashMap2.remove(Boxing.boxLong(id));
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        concurrentHashMap2 = concurrentHashMap;
                        id = id2;
                    }
                    break;
                case 1:
                    id = legacySseMcpEndpoint$Companion$connect$2$request$3.J$0;
                    $timeoutSec2 = legacySseMcpEndpoint$Companion$connect$2$request$3.I$0;
                    completableDeferred = (CompletableDeferred) legacySseMcpEndpoint$Companion$connect$2$request$3.L$2;
                    String method3 = (String) legacySseMcpEndpoint$Companion$connect$2$request$3.L$1;
                    concurrentHashMap3 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$2$request$3.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        method = method3;
                        objConnect_tZkwj4A$lambda$11$postRaw = $result;
                        closeable = (Closeable) objConnect_tZkwj4A$lambda$11$postRaw;
                        r = (Response) closeable;
                        iCode = r.code();
                        if (200 <= iCode) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            throw new McpClientException("MCP server returned HTTP " + r.code() + " for " + method, null, 2, null);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(closeable, null);
                        LegacySseMcpEndpoint$Companion$connect$2$request$message$1 legacySseMcpEndpoint$Companion$connect$2$request$message$2 = new LegacySseMcpEndpoint$Companion$connect$2$request$message$1(completableDeferred, null);
                        legacySseMcpEndpoint$Companion$connect$2$request$3.L$0 = concurrentHashMap3;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.L$1 = method;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.L$2 = null;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.J$0 = id;
                        legacySseMcpEndpoint$Companion$connect$2$request$3.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(((long) $timeoutSec2) * 1000, legacySseMcpEndpoint$Companion$connect$2$request$message$2, legacySseMcpEndpoint$Companion$connect$2$request$3);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        concurrentHashMap2 = concurrentHashMap3;
                        method2 = method;
                        message = (JsonObject) objWithTimeoutOrNull;
                        if (message == null) {
                            throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                        }
                        it = (JsonElement) message.get((Object) "error");
                        if (it != null) {
                            throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                        }
                        obj = message.get((Object) "result");
                        if (obj instanceof JsonObject) {
                            jsonObject = (JsonObject) obj;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                        }
                        concurrentHashMap2.remove(Boxing.boxLong(id));
                        return jsonObject;
                    } catch (Throwable th5) {
                        th = th5;
                        concurrentHashMap2 = concurrentHashMap3;
                        concurrentHashMap2.remove(Boxing.boxLong(id));
                        throw th;
                    }
                case 2:
                    id = legacySseMcpEndpoint$Companion$connect$2$request$3.J$0;
                    method2 = (String) legacySseMcpEndpoint$Companion$connect$2$request$3.L$1;
                    concurrentHashMap2 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$2$request$3.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        message = (JsonObject) objWithTimeoutOrNull;
                        if (message == null) {
                            throw new McpClientException("MCP server did not answer " + method2 + " in time", null, 2, null);
                        }
                        it = (JsonElement) message.get((Object) "error");
                        if (it != null) {
                            throw new McpClientException("MCP server rejected " + method2 + ": " + McpProtocolKt.mcpErrorMessage$default(it, null, 2, null), null, 2, null);
                        }
                        obj = message.get((Object) "result");
                        if (obj instanceof JsonObject) {
                            jsonObject = (JsonObject) obj;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            throw new McpClientException("MCP server returned no result for " + method2, null, 2, null);
                        }
                        concurrentHashMap2.remove(Boxing.boxLong(id));
                        return jsonObject;
                    } catch (Throwable th6) {
                        th = th6;
                        concurrentHashMap2.remove(Boxing.boxLong(id));
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$11$request$lambda$6$lambda$5(JsonObject $params, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonObject $this$forEach$iv = $params;
            for (Map.Entry<String, JsonElement> entry : $this$forEach$iv.entrySet()) {
                String k = entry.getKey();
                JsonElement v = entry.getValue();
                putJsonObject.put(k, v);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static final Object connect_tZkwj4A$lambda$11$notify(HttpUrl postUrl, Map<String, String> map, OkHttpClient client, int $timeoutSec, String method, Continuation<? super Unit> continuation) {
            LegacySseMcpEndpoint$Companion$connect$2$notify$1 legacySseMcpEndpoint$Companion$connect$2$notify$1;
            Object objConnect_tZkwj4A$lambda$11$postRaw;
            if (continuation instanceof LegacySseMcpEndpoint$Companion$connect$2$notify$1) {
                legacySseMcpEndpoint$Companion$connect$2$notify$1 = (LegacySseMcpEndpoint$Companion$connect$2$notify$1) continuation;
                if ((legacySseMcpEndpoint$Companion$connect$2$notify$1.label & Integer.MIN_VALUE) != 0) {
                    legacySseMcpEndpoint$Companion$connect$2$notify$1.label -= Integer.MIN_VALUE;
                } else {
                    legacySseMcpEndpoint$Companion$connect$2$notify$1 = new LegacySseMcpEndpoint$Companion$connect$2$notify$1(continuation);
                }
            } else {
                legacySseMcpEndpoint$Companion$connect$2$notify$1 = new LegacySseMcpEndpoint$Companion$connect$2$notify$1(continuation);
            }
            Object $result = legacySseMcpEndpoint$Companion$connect$2$notify$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (legacySseMcpEndpoint$Companion$connect$2$notify$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "jsonrpc", "2.0");
                    JsonElementBuildersKt.put(builder$iv, "method", method);
                    JsonElementBuildersKt.putJsonObject(builder$iv, "params", new Function1() { // from class: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$notify$lambda$10$lambda$9((JsonObjectBuilder) obj);
                        }
                    });
                    String text = builder$iv.build().toString();
                    legacySseMcpEndpoint$Companion$connect$2$notify$1.label = 1;
                    objConnect_tZkwj4A$lambda$11$postRaw = connect_tZkwj4A$lambda$11$postRaw(postUrl, map, client, $timeoutSec, text, legacySseMcpEndpoint$Companion$connect$2$notify$1);
                    if (objConnect_tZkwj4A$lambda$11$postRaw == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objConnect_tZkwj4A$lambda$11$postRaw = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ((Response) objConnect_tZkwj4A$lambda$11$postRaw).close();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$11$notify$lambda$10$lambda$9(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r5v19, types: [T, java.lang.String] */
        public final Object readEvents(HttpUrl base, ResponseBody body, CompletableDeferred<HttpUrl> completableDeferred, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, Continuation<? super Unit> continuation) {
            Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.cap.mcp.LegacySseMcpEndpoint$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacySseMcpEndpoint.Companion.readEvents$lambda$12((JsonBuilder) obj);
                }
            }, 1, null);
            BufferedSource source = body.getSource();
            Ref.ObjectRef event = new Ref.ObjectRef();
            event.element = "";
            StringBuilder data = new StringBuilder();
            while (true) {
                try {
                    String line = source.readUtf8Line();
                    if (line != null) {
                        if (line.length() == 0) {
                            readEvents$dispatch(event, data, base, concurrentHashMap, completableDeferred, json);
                        } else if (!StringsKt.startsWith$default(line, ":", false, 2, (Object) null)) {
                            if (StringsKt.startsWith$default(line, "event:", false, 2, (Object) null)) {
                                event.element = StringsKt.trim((CharSequence) StringsKt.removePrefix(line, (CharSequence) "event:")).toString();
                            } else if (StringsKt.startsWith$default(line, "data:", false, 2, (Object) null)) {
                                if (data.length() > 0) {
                                    data.append('\n');
                                }
                                data.append(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(line, (CharSequence) "data:")).toString());
                            }
                        }
                    } else {
                        throw new IOException("MCP SSE stream ended");
                    }
                } catch (Throwable e) {
                    try {
                        completableDeferred.completeExceptionally(e);
                        Iterable iterableValues = concurrentHashMap.values();
                        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
                        Iterable $this$forEach$iv = iterableValues;
                        for (Object element$iv : $this$forEach$iv) {
                            CompletableDeferred it = (CompletableDeferred) element$iv;
                            it.completeExceptionally(e);
                        }
                        concurrentHashMap.clear();
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        body.close();
                        return Unit.INSTANCE;
                    } catch (Throwable e2) {
                        body.close();
                        throw e2;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit readEvents$lambda$12(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }

        private static final void readEvents$dispatch(Ref.ObjectRef<String> objectRef, StringBuilder data, HttpUrl $base, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, CompletableDeferred<HttpUrl> completableDeferred, Json json) {
            Object objM13175constructorimpl;
            String contentOrNull;
            Long longOrNull;
            String str = objectRef.element;
            if (str.length() == 0) {
                str = "message";
            }
            String name = str;
            String payload = data.toString();
            Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
            objectRef.element = "";
            StringsKt.clear(data);
            if (payload.length() == 0) {
                return;
            }
            if (Intrinsics.areEqual(name, "endpoint")) {
                HttpUrl it = LegacySseMcpEndpoint.INSTANCE.resolveEndpoint($base, payload);
                if (it != null) {
                    completableDeferred.complete(it);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(name, "message")) {
                Companion companion = LegacySseMcpEndpoint.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    JsonElement toJsonElement = json.parseToJsonElement(payload);
                    objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                JsonObject message = (JsonObject) objM13175constructorimpl;
                if (message == null) {
                    return;
                }
                Object obj = message.get("id");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (longOrNull = StringsKt.toLongOrNull(contentOrNull)) == null) {
                    return;
                }
                long id = longOrNull.longValue();
                CompletableDeferred<JsonObject> completableDeferredRemove = concurrentHashMap.remove(Long.valueOf(id));
                if (completableDeferredRemove != null) {
                    completableDeferredRemove.complete(message);
                }
            }
        }

        private final HttpUrl resolveEndpoint(HttpUrl base, String payload) {
            HttpUrl url = base.resolve(StringsKt.trim((CharSequence) payload).toString());
            if (url == null) {
                return null;
            }
            if (!Intrinsics.areEqual(url.scheme(), ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(url.scheme(), ProxyConfig.MATCH_HTTPS)) {
                return null;
            }
            if (base.getIsHttps() && !url.getIsHttps()) {
                return null;
            }
            if (!(url.username().length() > 0)) {
                if (!(url.password().length() > 0) && Intrinsics.areEqual(url.host(), base.host())) {
                    return url;
                }
                return null;
            }
            return null;
        }
    }
}
