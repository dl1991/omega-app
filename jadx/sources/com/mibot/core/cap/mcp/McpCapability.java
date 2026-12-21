package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.capability.Capability;
import com.mibot.core.capability.CapabilityStatus;
import com.mibot.core.capability.Paced;
import com.mibot.core.capability.PromptEnv;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.Surface;
import com.openminis.app.config.readable.ReadableCore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fH\u0016J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/cap/mcp/McpCapability;", "Lcom/mibot/core/capability/Capability;", "connection", "Lcom/mibot/core/cap/mcp/McpConnection;", "id", "", "<init>", "(Lcom/mibot/core/cap/mcp/McpConnection;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "endpoint", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "budget", "Lcom/mibot/core/cap/mcp/McpBudget;", "listed", "", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "descriptors", "toolNames", "serverToolNames", "", "assemblyFailures", "", "tools", "Lcom/mibot/core/tool/AgentTool;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/capability/CapabilityStatus;", "sections", "env", "Lcom/mibot/core/capability/PromptEnv;", "resourceTool", "promptTool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpCapability implements Capability {
    private final List<String> assemblyFailures;
    private final McpBudget budget;
    private final List<McpToolDescriptor> descriptors;
    private final McpEndpoint endpoint;
    private final String id;
    private final List<McpToolDescriptor> listed;
    private final Set<String> serverToolNames;
    private final List<String> toolNames;
    private final List<AgentTool> tools;

    public McpCapability(final McpConnection connection, String id) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.endpoint = connection.getEndpoint();
        this.budget = new McpBudget(connection.getMaxCostUnits());
        Iterable $this$filter$iv = this.endpoint.tools();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            McpToolDescriptor it2 = (McpToolDescriptor) element$iv$iv;
            if (connection.getAllowedTools() == null || connection.getAllowedTools().contains(it2.getName())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        this.listed = (List) destination$iv$iv;
        Iterable $this$distinctBy$iv = this.listed;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            McpToolDescriptor it3 = (McpToolDescriptor) e$iv;
            if (set$iv.add(it3.getName())) {
                list$iv.add(e$iv);
            }
        }
        this.descriptors = list$iv;
        String serverId = this.endpoint.getServerId();
        Iterable $this$map$iv = this.descriptors;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            McpToolDescriptor it4 = (McpToolDescriptor) item$iv$iv;
            destination$iv$iv2.add(it4.getName());
        }
        this.toolNames = McpClientKt.mcpToolNames(serverId, (List) destination$iv$iv2);
        Iterable $this$map$iv2 = this.descriptors;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            McpToolDescriptor it5 = (McpToolDescriptor) item$iv$iv2;
            destination$iv$iv3.add(McpClientKt.mcpSafe(it5.getName()));
        }
        this.serverToolNames = CollectionsKt.toSet((List) destination$iv$iv3);
        this.assemblyFailures = new ArrayList();
        List $this$tools_u24lambda_u2411 = CollectionsKt.createListBuilder();
        final Iterable $this$groupingBy$iv = this.listed;
        Map $this$filterValues$iv = GroupingKt.eachCount(new Grouping<McpToolDescriptor, String>() { // from class: com.mibot.core.cap.mcp.McpCapability$tools$lambda$11$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<McpToolDescriptor> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(McpToolDescriptor element) {
                McpToolDescriptor it6 = element;
                return it6.getName();
            }
        });
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterValues$iv.entrySet()) {
            int it6 = ((Number) entry$iv.getValue()).intValue();
            int it7 = it6 > 1 ? 1 : 0;
            if (it7 != 0) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$forEach$iv = result$iv;
        for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
            String name = (String) element$iv.getKey();
            int count = ((Number) element$iv.getValue()).intValue();
            this.assemblyFailures.add("tool '" + name + "': listed " + count + " times, only the first is used");
        }
        Iterable $this$forEachIndexed$iv = this.descriptors;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final McpToolDescriptor descriptor = (McpToolDescriptor) item$iv;
            final String name2 = this.toolNames.get(index$iv);
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            McpToolAssembly assembled = McpClientKt.assembleMcpTool(getId(), this.endpoint, descriptor, name2, new Function0() { // from class: com.mibot.core.cap.mcp.McpCapability$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpCapability.tools$lambda$11$lambda$8$lambda$7(this.f$0, descriptor, name2, connection);
                }
            });
            $this$tools_u24lambda_u2411.add(assembled.getTool());
            String p0 = assembled.getFailure();
            if (p0 != null) {
                this.assemblyFailures.add(p0);
            }
            index$iv = index$iv2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
        }
        try {
            AgentTool p1 = resourceTool(connection);
            if (p1 != null) {
                $this$tools_u24lambda_u2411.add(p1);
            }
        } catch (Exception e) {
            this.assemblyFailures.add("resource_read: " + McpClientKt.mcpAssemblyReason(e));
        }
        try {
            AgentTool p2 = promptTool(connection);
            if (p2 != null) {
                $this$tools_u24lambda_u2411.add(p2);
            }
        } catch (Exception e2) {
            this.assemblyFailures.add("prompt_get: " + McpClientKt.mcpAssemblyReason(e2));
        }
        this.tools = CollectionsKt.build($this$tools_u24lambda_u2411);
    }

    @Override // com.mibot.core.capability.Capability
    public void afterWrite(ToolContext ctx, Verb verb, JsonObject result) {
        Capability.DefaultImpls.afterWrite(this, ctx, verb, result);
    }

    @Override // com.mibot.core.capability.Capability
    public Object beforeWrite(ToolContext ctx, Verb verb, boolean outward, Continuation<? super Paced> continuation) {
        return Capability.DefaultImpls.beforeWrite(this, ctx, verb, outward, continuation);
    }

    @Override // com.mibot.core.capability.Capability
    public Object freshLook(ToolContext ctx, boolean withImage, Continuation<? super Look> continuation) {
        return Capability.DefaultImpls.freshLook(this, ctx, withImage, continuation);
    }

    @Override // com.mibot.core.capability.Capability
    public ScreenFamily getFamily() {
        return Capability.DefaultImpls.getFamily(this);
    }

    @Override // com.mibot.core.capability.Capability
    public boolean getFolds() {
        return Capability.DefaultImpls.getFolds(this);
    }

    @Override // com.mibot.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.mibot.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.mibot.core.capability.Capability
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
    }

    @Override // com.mibot.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardEnd(ToolContext ctx, String site, boolean done) {
        Capability.DefaultImpls.onOutwardEnd(this, ctx, site, done);
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardStart(ToolContext ctx, String site) {
        Capability.DefaultImpls.onOutwardStart(this, ctx, site);
    }

    @Override // com.mibot.core.capability.Capability
    public void onTaskStart(ToolContext ctx) {
        Capability.DefaultImpls.onTaskStart(this, ctx);
    }

    @Override // com.mibot.core.capability.Capability
    public void onUserAnswered(ToolContext ctx) {
        Capability.DefaultImpls.onUserAnswered(this, ctx);
    }

    @Override // com.mibot.core.capability.Capability
    public boolean preload(String task) {
        return Capability.DefaultImpls.preload(this, task);
    }

    @Override // com.mibot.core.capability.Capability
    public String userWords(String text) {
        return Capability.DefaultImpls.userWords(this, text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentTool tools$lambda$11$lambda$8$lambda$7(McpCapability this$0, McpToolDescriptor $descriptor, String $name, McpConnection $connection) {
        return new McpClientTool(this$0.getId(), this$0.endpoint, $descriptor, $name, this$0.budget, $connection.getResultStore(), $connection.getPreviewChars(), $connection.getTrust());
    }

    @Override // com.mibot.core.capability.Capability
    public CapabilityStatus status() {
        return this.assemblyFailures.isEmpty() ? CapabilityStatus.Available.INSTANCE : new CapabilityStatus.Degraded(CollectionsKt.joinToString$default(this.assemblyFailures, ReadableCore.clauseSeparatorKey, null, null, 0, null, null, 62, null));
    }

    @Override // com.mibot.core.capability.Capability
    public List<AgentTool> tools() {
        return this.tools;
    }

    @Override // com.mibot.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (this.assemblyFailures.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf("MCP server '" + this.endpoint.getServerId() + "' was only partially assembled. Other tools remain available.\n" + CollectionsKt.joinToString$default(this.assemblyFailures, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.mcp.McpCapability$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCapability.sections$lambda$12((String) obj);
            }
        }, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sections$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "- " + it;
    }

    private final AgentTool resourceTool(McpConnection connection) {
        List<McpResourceDescriptor> listResources = this.endpoint.resources();
        if (listResources.isEmpty() || this.serverToolNames.contains("resource_read")) {
            return null;
        }
        String available = CollectionsKt.joinToString$default(CollectionsKt.take(listResources, 30), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.mcp.McpCapability$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCapability.resourceTool$lambda$13((McpResourceDescriptor) obj);
            }
        }, 30, null);
        String id = getId();
        String serverId = this.endpoint.getServerId();
        String strMcpToolName$default = McpClientKt.mcpToolName$default(this.endpoint.getServerId(), "resource_read", false, 4, null);
        String strTake = StringsKt.take("Read a resource from the MCP server. Available: " + available, 4000);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(builder$iv, "description", StringsKt.take("Resource URI from the list: " + available, 4000));
        Unit unit = Unit.INSTANCE;
        return new McpSyntheticTool(id, serverId, new ToolDef(strMcpToolName$default, strTake, MapsKt.mapOf(TuplesKt.to("uri", builder$iv.build())), CollectionsKt.listOf("uri")), this.budget, connection.getResultStore(), connection.getPreviewChars(), "resource_read", new AnonymousClass2(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resourceTool$lambda$13(McpResourceDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUri();
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpCapability$resourceTool$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/mcp/McpResult;", "args", "Lkotlinx/serialization/json/JsonObject;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpCapability$resourceTool$2", f = "McpClient.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<JsonObject, Continuation<? super McpResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = McpCapability.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JsonObject jsonObject, Continuation<? super McpResult> continuation) {
            return ((AnonymousClass2) create(jsonObject, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            JsonPrimitive jsonPrimitive;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObject args = (JsonObject) this.L$0;
                    McpEndpoint mcpEndpoint = McpCapability.this.endpoint;
                    JsonElement jsonElement = (JsonElement) args.get((Object) "uri");
                    String contentOrNull = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
                    if (contentOrNull == null) {
                        contentOrNull = "";
                    }
                    this.label = 1;
                    Object resource = mcpEndpoint.readResource(contentOrNull, this);
                    return resource == coroutine_suspended ? coroutine_suspended : resource;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final AgentTool promptTool(McpConnection connection) {
        List<McpPromptDescriptor> listPrompts = this.endpoint.prompts();
        if (listPrompts.isEmpty() || this.serverToolNames.contains("prompt_get")) {
            return null;
        }
        String names = CollectionsKt.joinToString$default(CollectionsKt.take(listPrompts, 30), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.mcp.McpCapability$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCapability.promptTool$lambda$15((McpPromptDescriptor) obj);
            }
        }, 30, null);
        String id = getId();
        String serverId = this.endpoint.getServerId();
        String strMcpToolName$default = McpClientKt.mcpToolName$default(this.endpoint.getServerId(), "prompt_get", false, 4, null);
        String strTake = StringsKt.take("Get a prompt template from the MCP server. Available: " + names, 4000);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(builder$iv, "description", StringsKt.take("Prompt name: " + names, 4000));
        Unit unit = Unit.INSTANCE;
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        JsonElementBuildersKt.put(builder$iv2, "description", "Prompt arguments (see the prompt description on the server)");
        Unit unit2 = Unit.INSTANCE;
        return new McpSyntheticTool(id, serverId, new ToolDef(strMcpToolName$default, strTake, MapsKt.mapOf(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, builder$iv.build()), TuplesKt.to("arguments", builder$iv2.build())), CollectionsKt.listOf(HintConstants.AUTOFILL_HINT_NAME)), this.budget, connection.getResultStore(), connection.getPreviewChars(), "prompt_get", new AnonymousClass3(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence promptTool$lambda$15(McpPromptDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpCapability$promptTool$3, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/mcp/McpResult;", "args", "Lkotlinx/serialization/json/JsonObject;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpCapability$promptTool$3", f = "McpClient.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<JsonObject, Continuation<? super McpResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = McpCapability.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JsonObject jsonObject, Continuation<? super McpResult> continuation) {
            return ((AnonymousClass3) create(jsonObject, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            JsonPrimitive jsonPrimitive;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    JsonObject args = (JsonObject) this.L$0;
                    JsonElement jsonElement = (JsonElement) args.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                    String name = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
                    if (name == null) {
                        name = "";
                    }
                    McpEndpoint mcpEndpoint = McpCapability.this.endpoint;
                    Object obj = args.get((Object) "arguments");
                    JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                    if (jsonObject == null) {
                        jsonObject = new JsonObject(MapsKt.emptyMap());
                    }
                    this.label = 1;
                    Object prompt = mcpEndpoint.getPrompt(name, jsonObject, this);
                    if (prompt == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return prompt;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
