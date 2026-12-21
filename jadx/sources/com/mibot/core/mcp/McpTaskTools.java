package com.mibot.core.mcp;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.device.DeviceAccess;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteCancellation;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.remote.RemoteSteerReceipt;
import com.mibot.core.remote.RemoteTask;
import com.mibot.core.remote.RemoteTaskError;
import com.mibot.core.remote.RemoteTaskService;
import com.mibot.core.remote.RemoteTasks;
import com.mibot.core.remote.RemoteWait;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.scheduled.ScheduledTaskManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpTaskTools.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 *2\u00020\u0001:\u0003()*B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u001f\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006+"}, d2 = {"Lcom/mibot/core/mcp/McpTaskTools;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/core/remote/RemoteTaskService;", "device", "Lcom/mibot/core/device/DeviceAccess;", "<init>", "(Lcom/mibot/core/remote/RemoteTaskService;Lcom/mibot/core/device/DeviceAccess;)V", "tasks", "Lcom/mibot/core/remote/RemoteTasks;", "pollMs", "", "(Lcom/mibot/core/remote/RemoteTasks;JLcom/mibot/core/device/DeviceAccess;)V", "deviceTools", "Lcom/mibot/core/mcp/McpDeviceTools;", "tools", "", "Lcom/mibot/core/mcp/McpTaskTools$Tool;", "getTools", "()Ljava/util/List;", "definitions", "Lkotlinx/serialization/json/JsonArray;", "has", "", HintConstants.AUTOFILL_HINT_NAME, "", NotificationCompat.CATEGORY_CALL, "Lkotlinx/serialization/json/JsonObject;", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskId", "describe", MainScreenWatch.KEY_TASK, "Lcom/mibot/core/remote/RemoteTask;", "string", "key", "optString", "optInt", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "ToolError", "Tool", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpTaskTools {
    public static final String ANSWER = "mika_answer";
    public static final String CANCEL = "mika_cancel_task";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_LIST = 10;
    public static final int DEFAULT_WAIT_S = 30;
    public static final String LIST = "mika_list_tasks";
    public static final int MAX_ANSWER = 2000;
    public static final int MAX_GOAL = 4000;
    public static final int MAX_LIST = 50;
    public static final int MAX_WAIT_S = 50;
    private static final String ON_PHONE_NOTE = "This step needs the user on the phone and cannot be answered over MCP. Omega has shown its usual notification there; keep waiting with mika_wait_task or cancel the task.";
    public static final String RUN = "mika_run_task";
    public static final String STATUS = "mika_task_status";
    public static final String STEER = "mika_steer_task";
    public static final String WAIT = "mika_wait_task";
    private final McpDeviceTools deviceTools;
    private final RemoteTaskService service;
    private final List<Tool> tools;

    /* JADX INFO: renamed from: com.mibot.core.mcp.McpTaskTools$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.mcp.McpTaskTools", f = "McpTaskTools.kt", i = {0}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 135}, m = NotificationCompat.CATEGORY_CALL, n = {"this"}, s = {"L$0"})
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
            return McpTaskTools.this.call(null, null, this);
        }
    }

    public McpTaskTools(RemoteTaskService service, DeviceAccess device) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.deviceTools = device != null ? new McpDeviceTools(device) : null;
        List listListOf = CollectionsKt.listOf((Object[]) new Tool[]{new Tool(RUN, "Hand Omega a task to do on the Android phone. Omega runs its own agent on the phone (apps, web, files) and records the task in a conversation the user can see in the app. Returns a task_id right away; follow it with mika_wait_task. Payments and confirmations are never approved over MCP.", INSTANCE.schema(CollectionsKt.listOf("goal"), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$3((JsonObjectBuilder) obj);
            }
        }), false), new Tool(STATUS, "Current state of a task: status, latest progress note, the question it is waiting on, or the final answer.", INSTANCE.schema(CollectionsKt.listOf(ScheduledTaskManager.EXTRA_TASK_ID), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$4((JsonObjectBuilder) obj);
            }
        }), true), new Tool(WAIT, "Wait until the task's status changes or it finishes, up to timeout_s seconds (default 30, at most 50), then return its state. Call again to keep waiting.", INSTANCE.schema(CollectionsKt.listOf(ScheduledTaskManager.EXTRA_TASK_ID), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$6((JsonObjectBuilder) obj);
            }
        }), true), new Tool(ANSWER, "Answer the question Omega asked in this task (status waiting_for_answer). Cannot approve payments, confirmations or steps handed to the user; those stay on the phone.", INSTANCE.schema(CollectionsKt.listOf((Object[]) new String[]{ScheduledTaskManager.EXTRA_TASK_ID, "text"}), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$8((JsonObjectBuilder) obj);
            }
        }), false), new Tool(STEER, "Add instructions to a running remote task, keeping its task_id and context. Accepted means queued, not executed; check steers in mika_task_status for the message_id. Does not answer questions, approve payments, resume paused tasks, or start a new task.", INSTANCE.schema(CollectionsKt.listOf((Object[]) new String[]{ScheduledTaskManager.EXTRA_TASK_ID, "text"}), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$10((JsonObjectBuilder) obj);
            }
        }), false), new Tool(CANCEL, "Stop a remote task.", INSTANCE.schema(CollectionsKt.listOf(ScheduledTaskManager.EXTRA_TASK_ID), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$11((JsonObjectBuilder) obj);
            }
        }), false), new Tool(LIST, "Recent remote tasks, newest first.", INSTANCE.schema(CollectionsKt.emptyList(), new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$13((JsonObjectBuilder) obj);
            }
        }), true)});
        McpDeviceTools mcpDeviceTools = this.deviceTools;
        List<Tool> tools = mcpDeviceTools != null ? mcpDeviceTools.getTools() : null;
        this.tools = CollectionsKt.plus((Collection) listListOf, (Iterable) (tools == null ? CollectionsKt.emptyList() : tools));
    }

    public /* synthetic */ McpTaskTools(RemoteTaskService remoteTaskService, DeviceAccess deviceAccess, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTaskService, (i & 2) != 0 ? null : deviceAccess);
    }

    public /* synthetic */ McpTaskTools(RemoteTasks remoteTasks, long j, DeviceAccess deviceAccess, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTasks, (i & 2) != 0 ? 250L : j, (i & 4) != 0 ? null : deviceAccess);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public McpTaskTools(RemoteTasks tasks, long pollMs, DeviceAccess device) {
        this(new RemoteTaskService(tasks, pollMs, null, 4, null), device);
        Intrinsics.checkNotNullParameter(tasks, "tasks");
    }

    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/mcp/McpTaskTools$ToolError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ToolError extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolError(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/mcp/McpTaskTools$Tool;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "schema", "Lkotlinx/serialization/json/JsonObject;", "readOnly", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Z)V", "getName", "()Ljava/lang/String;", "getDescription", "getSchema", "()Lkotlinx/serialization/json/JsonObject;", "getReadOnly", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tool {
        private final String description;
        private final String name;
        private final boolean readOnly;
        private final JsonObject schema;

        public static /* synthetic */ Tool copy$default(Tool tool, String str, String str2, JsonObject jsonObject, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tool.name;
            }
            if ((i & 2) != 0) {
                str2 = tool.description;
            }
            if ((i & 4) != 0) {
                jsonObject = tool.schema;
            }
            if ((i & 8) != 0) {
                z = tool.readOnly;
            }
            return tool.copy(str, str2, jsonObject, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonObject getSchema() {
            return this.schema;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
        }

        public final Tool copy(String name, String description, JsonObject schema, boolean readOnly) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(schema, "schema");
            return new Tool(name, description, schema, readOnly);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tool)) {
                return false;
            }
            Tool tool = (Tool) other;
            return Intrinsics.areEqual(this.name, tool.name) && Intrinsics.areEqual(this.description, tool.description) && Intrinsics.areEqual(this.schema, tool.schema) && this.readOnly == tool.readOnly;
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.schema.hashCode()) * 31) + Boolean.hashCode(this.readOnly);
        }

        public String toString() {
            return "Tool(name=" + this.name + ", description=" + this.description + ", schema=" + this.schema + ", readOnly=" + this.readOnly + ")";
        }

        public Tool(String name, String description, JsonObject schema, boolean readOnly) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(schema, "schema");
            this.name = name;
            this.description = description;
            this.schema = schema;
            this.readOnly = readOnly;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getReadOnly() {
            return this.readOnly;
        }

        public final JsonObject getSchema() {
            return this.schema;
        }
    }

    public final List<Tool> getTools() {
        return this.tools;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$3(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        JsonElementBuildersKt.putJsonObject(schema, "goal", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$3$lambda$0((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(schema, "request_id", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$3$lambda$1((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(schema, "conversation", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$3$lambda$2((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$3$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "What to get done, in plain words, as you would tell a person.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$3$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(putJsonObject, "format", "uuid");
        JsonElementBuildersKt.put(putJsonObject, "description", "Choose a lowercase UUID before submitting. It is also the task_id for status after a lost reply. Reuse only for the same request.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$3$lambda$2(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "Optional: continue a conversation returned by an earlier task so Omega keeps its context.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$4(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$6(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        JsonElementBuildersKt.putJsonObject(schema, "timeout_s", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$6$lambda$5((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$6$lambda$5(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        JsonElementBuildersKt.put(putJsonObject, "minimum", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maximum", (Number) 50);
        JsonElementBuildersKt.put(putJsonObject, "description", "Longest wait in seconds.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$8(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        JsonElementBuildersKt.putJsonObject(schema, "text", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$8$lambda$7((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$8$lambda$7(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "The answer.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$10(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        JsonElementBuildersKt.putJsonObject(schema, "text", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$10$lambda$9((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$10$lambda$9(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(putJsonObject, "minLength", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maxLength", (Number) 4000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$11(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$13(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        JsonElementBuildersKt.putJsonObject(schema, "limit", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$13$lambda$12((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$13$lambda$12(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        JsonElementBuildersKt.put(putJsonObject, "minimum", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maximum", (Number) 50);
        JsonElementBuildersKt.put(putJsonObject, "description", "How many (default 10).");
        return Unit.INSTANCE;
    }

    public final JsonArray definitions() {
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        Iterable $this$forEach$iv = this.tools;
        for (Object element$iv : $this$forEach$iv) {
            final Tool t = (Tool) element$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, HintConstants.AUTOFILL_HINT_NAME, t.getName());
            JsonElementBuildersKt.put(builder$iv2, "description", t.getDescription());
            builder$iv2.put("inputSchema", t.getSchema());
            JsonElementBuildersKt.putJsonObject(builder$iv2, "annotations", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpTaskTools.definitions$lambda$17$lambda$16$lambda$15$lambda$14(t, (JsonObjectBuilder) obj);
                }
            });
            builder$iv.add(builder$iv2.build());
            $i$f$buildJsonArray = $i$f$buildJsonArray;
        }
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit definitions$lambda$17$lambda$16$lambda$15$lambda$14(Tool $t, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "readOnlyHint", Boolean.valueOf($t.getReadOnly()));
        boolean z = true;
        if (!$t.getReadOnly()) {
            JsonElementBuildersKt.put(putJsonObject, "destructiveHint", Boolean.valueOf(!Intrinsics.areEqual($t.getName(), ANSWER)));
        }
        if (!Intrinsics.areEqual($t.getName(), RUN) && !Intrinsics.areEqual($t.getName(), STEER)) {
            z = false;
        }
        JsonElementBuildersKt.put(putJsonObject, "openWorldHint", Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final boolean has(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable $this$any$iv = this.tools;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Tool it = (Tool) element$iv;
            if (Intrinsics.areEqual(it.getName(), name)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0263  */
    /* JADX WARN: Code duplicated, block: B:104:0x0266 A[Catch: RemoteTaskError -> 0x003c, TryCatch #0 {RemoteTaskError -> 0x003c, blocks: (B:12:0x0036, B:107:0x0272, B:17:0x0043, B:55:0x014e, B:56:0x016d, B:58:0x0173, B:59:0x0190, B:20:0x0053, B:24:0x0063, B:27:0x006c, B:30:0x0079, B:31:0x00a6, B:34:0x00af, B:37:0x00c4, B:38:0x00db, B:41:0x00e5, B:43:0x0112, B:44:0x011a, B:45:0x0123, B:48:0x012d, B:50:0x013b, B:52:0x0142, B:60:0x01a7, B:63:0x01b1, B:64:0x01c1, B:67:0x01cb, B:68:0x01e5, B:71:0x01ef, B:73:0x01f8, B:78:0x0202, B:82:0x020f, B:83:0x0222, B:85:0x0227, B:87:0x022d, B:89:0x0234, B:104:0x0266, B:110:0x0277, B:111:0x028f, B:92:0x023f, B:93:0x0243, B:95:0x0249), top: B:140:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0277 A[Catch: RemoteTaskError -> 0x003c, TryCatch #0 {RemoteTaskError -> 0x003c, blocks: (B:12:0x0036, B:107:0x0272, B:17:0x0043, B:55:0x014e, B:56:0x016d, B:58:0x0173, B:59:0x0190, B:20:0x0053, B:24:0x0063, B:27:0x006c, B:30:0x0079, B:31:0x00a6, B:34:0x00af, B:37:0x00c4, B:38:0x00db, B:41:0x00e5, B:43:0x0112, B:44:0x011a, B:45:0x0123, B:48:0x012d, B:50:0x013b, B:52:0x0142, B:60:0x01a7, B:63:0x01b1, B:64:0x01c1, B:67:0x01cb, B:68:0x01e5, B:71:0x01ef, B:73:0x01f8, B:78:0x0202, B:82:0x020f, B:83:0x0222, B:85:0x0227, B:87:0x022d, B:89:0x0234, B:104:0x0266, B:110:0x0277, B:111:0x028f, B:92:0x023f, B:93:0x0243, B:95:0x0249), top: B:140:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0173 A[Catch: RemoteTaskError -> 0x003c, LOOP:0: B:56:0x016d->B:58:0x0173, LOOP_END, TryCatch #0 {RemoteTaskError -> 0x003c, blocks: (B:12:0x0036, B:107:0x0272, B:17:0x0043, B:55:0x014e, B:56:0x016d, B:58:0x0173, B:59:0x0190, B:20:0x0053, B:24:0x0063, B:27:0x006c, B:30:0x0079, B:31:0x00a6, B:34:0x00af, B:37:0x00c4, B:38:0x00db, B:41:0x00e5, B:43:0x0112, B:44:0x011a, B:45:0x0123, B:48:0x012d, B:50:0x013b, B:52:0x0142, B:60:0x01a7, B:63:0x01b1, B:64:0x01c1, B:67:0x01cb, B:68:0x01e5, B:71:0x01ef, B:73:0x01f8, B:78:0x0202, B:82:0x020f, B:83:0x0222, B:85:0x0227, B:87:0x022d, B:89:0x0234, B:104:0x0266, B:110:0x0277, B:111:0x028f, B:92:0x023f, B:93:0x0243, B:95:0x0249), top: B:140:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x020c  */
    /* JADX WARN: Code duplicated, block: B:81:0x020e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0227 A[Catch: RemoteTaskError -> 0x003c, TryCatch #0 {RemoteTaskError -> 0x003c, blocks: (B:12:0x0036, B:107:0x0272, B:17:0x0043, B:55:0x014e, B:56:0x016d, B:58:0x0173, B:59:0x0190, B:20:0x0053, B:24:0x0063, B:27:0x006c, B:30:0x0079, B:31:0x00a6, B:34:0x00af, B:37:0x00c4, B:38:0x00db, B:41:0x00e5, B:43:0x0112, B:44:0x011a, B:45:0x0123, B:48:0x012d, B:50:0x013b, B:52:0x0142, B:60:0x01a7, B:63:0x01b1, B:64:0x01c1, B:67:0x01cb, B:68:0x01e5, B:71:0x01ef, B:73:0x01f8, B:78:0x0202, B:82:0x020f, B:83:0x0222, B:85:0x0227, B:87:0x022d, B:89:0x0234, B:104:0x0266, B:110:0x0277, B:111:0x028f, B:92:0x023f, B:93:0x0243, B:95:0x0249), top: B:140:0x002b }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object call(String name, final JsonObject args, Continuation<? super JsonObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        final McpTaskTools mcpTaskTools;
        McpDeviceTools mcpDeviceTools;
        boolean z;
        Object objCall;
        Iterable tools;
        boolean z2;
        String strString;
        String requestId;
        String strString2;
        String str;
        Object objWait;
        JsonObjectBuilder builder$iv;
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
        String str2 = "";
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    mcpTaskTools = this;
                    switch (name.hashCode()) {
                        case -1222938522:
                            if (name.equals(RUN)) {
                                if (args.containsKey((Object) "request_id")) {
                                    strString = mcpTaskTools.string(args, "request_id");
                                    if (strString == null) {
                                        requestId = "";
                                    }
                                    RemoteTaskService remoteTaskService = mcpTaskTools.service;
                                    strString2 = mcpTaskTools.string(args, "goal");
                                    if (strString2 == null) {
                                        str = "";
                                    } else {
                                        str = strString2;
                                    }
                                    return mcpTaskTools.describe(RemoteTaskService.start$default(remoteTaskService, str, mcpTaskTools.optString(args, "conversation"), requestId, null, 8, null));
                                }
                                strString = null;
                                requestId = strString;
                                RemoteTaskService remoteTaskService2 = mcpTaskTools.service;
                                strString2 = mcpTaskTools.string(args, "goal");
                                if (strString2 == null) {
                                    str = "";
                                } else {
                                    str = strString2;
                                }
                                return mcpTaskTools.describe(RemoteTaskService.start$default(remoteTaskService2, str, mcpTaskTools.optString(args, "conversation"), requestId, null, 8, null));
                            }
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null || (tools = mcpDeviceTools.getTools()) == null) {
                                z = false;
                            } else {
                                Iterable $this$any$iv = tools;
                                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                    z2 = false;
                                } else {
                                    Iterator it = $this$any$iv.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Object element$iv = it.next();
                                            if (Intrinsics.areEqual(((Tool) element$iv).getName(), name)) {
                                                z2 = true;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                }
                                if (z2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools2 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools2.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                        case -326514918:
                            if (name.equals(LIST)) {
                                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                                JsonElementBuildersKt.putJsonArray(builder$iv2, "tasks", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return McpTaskTools.call$lambda$31$lambda$30(this.f$0, args, (JsonArrayBuilder) obj);
                                    }
                                });
                                return builder$iv2.build();
                            }
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools3 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools3.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                        case 32337695:
                            if (name.equals(STATUS)) {
                                return mcpTaskTools.describe(mcpTaskTools.service.get(mcpTaskTools.taskId(args)));
                            }
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools4 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools4.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                        case 239621634:
                            if (!name.equals(WAIT)) {
                                mcpDeviceTools = mcpTaskTools.deviceTools;
                                if (mcpDeviceTools != null) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    throw new ToolError("Unknown tool: " + name);
                                }
                                McpDeviceTools mcpDeviceTools5 = mcpTaskTools.deviceTools;
                                anonymousClass1.label = 2;
                                objCall = mcpDeviceTools5.call(name, args, anonymousClass1);
                                if (objCall == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return (JsonObject) objCall;
                            }
                            RemoteTaskService remoteTaskService3 = mcpTaskTools.service;
                            String strTaskId = mcpTaskTools.taskId(args);
                            Integer numOptInt = mcpTaskTools.optInt(args, "timeout_s");
                            int iIntValue = numOptInt != null ? numOptInt.intValue() : 30;
                            anonymousClass1.L$0 = mcpTaskTools;
                            anonymousClass1.label = 1;
                            objWait = remoteTaskService3.wait(strTaskId, iIntValue, anonymousClass1);
                            if (objWait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            RemoteWait r = (RemoteWait) objWait;
                            builder$iv = new JsonObjectBuilder();
                            Map $this$forEach$iv = mcpTaskTools.describe(r.getTask());
                            for (Map.Entry<String, JsonElement> entry : $this$forEach$iv.entrySet()) {
                                String k = entry.getKey();
                                JsonElement v = entry.getValue();
                                builder$iv.put(k, v);
                            }
                            JsonElementBuildersKt.put(builder$iv, "changed", Boxing.boxBoolean(r.getChanged()));
                            return builder$iv.build();
                        case 716301149:
                            if (name.equals(CANCEL)) {
                                RemoteCancellation r2 = mcpTaskTools.service.cancel(mcpTaskTools.taskId(args));
                                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv3, ScheduledTaskManager.EXTRA_TASK_ID, r2.getTaskId());
                                JsonElementBuildersKt.put(builder$iv3, RemoteStatus.CANCELLED, Boxing.boxBoolean(r2.getAccepted()));
                                String it2 = r2.getStatus();
                                if (it2 != null) {
                                    JsonElementBuildersKt.put(builder$iv3, NotificationCompat.CATEGORY_STATUS, it2);
                                }
                                return builder$iv3.build();
                            }
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools6 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools6.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                        case 967189675:
                            if (name.equals(ANSWER)) {
                                JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                                RemoteTaskService remoteTaskService4 = mcpTaskTools.service;
                                String strTaskId2 = mcpTaskTools.taskId(args);
                                String strString3 = mcpTaskTools.string(args, "text");
                                if (strString3 == null) {
                                    strString3 = "";
                                }
                                JsonElementBuildersKt.put(builder$iv4, ScheduledTaskManager.EXTRA_TASK_ID, remoteTaskService4.answer(strTaskId2, strString3));
                                JsonElementBuildersKt.put(builder$iv4, HelperHandoff.KEY_ACCEPTED, Boxing.boxBoolean(true));
                                return builder$iv4.build();
                            }
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools7 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools7.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                        case 1358642592:
                            if (name.equals(STEER)) {
                                RemoteTaskService remoteTaskService5 = mcpTaskTools.service;
                                String strTaskId3 = mcpTaskTools.taskId(args);
                                String strString4 = mcpTaskTools.string(args, "text");
                                if (strString4 == null) {
                                    strString4 = "";
                                }
                                RemoteSteerReceipt r3 = remoteTaskService5.steer(strTaskId3, strString4);
                                JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv5, ScheduledTaskManager.EXTRA_TASK_ID, r3.getTaskId());
                                JsonElementBuildersKt.put(builder$iv5, "message_id", r3.getMessageId());
                                JsonElementBuildersKt.put(builder$iv5, HelperHandoff.KEY_ACCEPTED, Boxing.boxBoolean(true));
                                return builder$iv5.build();
                            }
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools8 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools8.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                        default:
                            mcpDeviceTools = mcpTaskTools.deviceTools;
                            if (mcpDeviceTools != null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                throw new ToolError("Unknown tool: " + name);
                            }
                            McpDeviceTools mcpDeviceTools9 = mcpTaskTools.deviceTools;
                            anonymousClass1.label = 2;
                            objCall = mcpDeviceTools9.call(name, args, anonymousClass1);
                            if (objCall == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (JsonObject) objCall;
                    }
                case 1:
                    McpTaskTools mcpTaskTools2 = (McpTaskTools) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    mcpTaskTools = mcpTaskTools2;
                    objWait = $result;
                    RemoteWait r4 = (RemoteWait) objWait;
                    builder$iv = new JsonObjectBuilder();
                    Map $this$forEach$iv2 = mcpTaskTools.describe(r4.getTask());
                    while (r13.hasNext()) {
                        String k2 = entry.getKey();
                        JsonElement v2 = entry.getValue();
                        builder$iv.put(k2, v2);
                    }
                    JsonElementBuildersKt.put(builder$iv, "changed", Boxing.boxBoolean(r4.getChanged()));
                    return builder$iv.build();
                case 2:
                    ResultKt.throwOnFailure($result);
                    objCall = $result;
                    return (JsonObject) objCall;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (RemoteTaskError e) {
            if (e instanceof RemoteTaskError.NoSuchTask) {
                str2 = "No MCP task with id " + ((RemoteTaskError.NoSuchTask) e).getId();
            } else if (e instanceof RemoteTaskError.NoSuchRecord) {
                String message = e.getMessage();
                if (message != null) {
                    str2 = message;
                }
            } else if (e instanceof RemoteTaskError.BadConversation) {
                str2 = "conversation must be one returned by an earlier MCP task (looks like mcp-<uuid>)";
            } else if (e instanceof RemoteTaskError.NeedsPhone) {
                str2 = ON_PHONE_NOTE;
            } else if (e instanceof RemoteTaskError.QuestionClosed) {
                str2 = "The question is no longer open; check mika_task_status.";
            } else {
                if (!(e instanceof RemoteTaskError.General)) {
                    throw new NoWhenBranchMatchedException();
                }
                String message2 = e.getMessage();
                if (message2 != null) {
                    str2 = message2;
                }
            }
            throw new ToolError(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$31$lambda$30(McpTaskTools this$0, JsonObject $args, JsonArrayBuilder putJsonArray) throws RemoteTaskError.General, ToolError {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        RemoteTaskService remoteTaskService = this$0.service;
        Integer numOptInt = this$0.optInt($args, "limit");
        Iterable $this$forEach$iv = remoteTaskService.list(numOptInt != null ? numOptInt.intValue() : 10);
        for (Object element$iv : $this$forEach$iv) {
            RemoteTask t = (RemoteTask) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ScheduledTaskManager.EXTRA_TASK_ID, t.getId());
            JsonElementBuildersKt.put(builder$iv, NotificationCompat.CATEGORY_STATUS, RemoteStatus.INSTANCE.of(t.getState()));
            JsonElementBuildersKt.put(builder$iv, "goal", t.getGoal());
            JsonElementBuildersKt.put(builder$iv, "conversation", t.getConversation());
            JsonElementBuildersKt.put(builder$iv, "started_at_ms", Long.valueOf(t.getCreatedAtMs()));
            putJsonArray.add(builder$iv.build());
        }
        return Unit.INSTANCE;
    }

    private final String taskId(JsonObject args) throws ToolError {
        String strString = string(args, ScheduledTaskManager.EXTRA_TASK_ID);
        return strString == null ? "" : strString;
    }

    private final JsonObject describe(RemoteTask task) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        Map $this$forEach$iv = RemoteStatus.INSTANCE.describe(task);
        for (Map.Entry<String, JsonElement> entry : $this$forEach$iv.entrySet()) {
            String k = entry.getKey();
            JsonElement v = entry.getValue();
            builder$iv.put(k, v);
        }
        String strOf = RemoteStatus.INSTANCE.of(task.getState());
        if (!Intrinsics.areEqual(strOf, RemoteStatus.WAITING_ON_PHONE)) {
            if (Intrinsics.areEqual(strOf, RemoteStatus.WAITING_FOR_ANSWER)) {
                JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_NOTE, "Omega is asking a question. Reply with mika_answer; the user can also answer on the phone.");
            }
        } else {
            JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
        }
        return builder$iv.build();
    }

    private final String string(JsonObject args, String key) throws ToolError {
        JsonElement v = (JsonElement) args.get((Object) key);
        if (v == null || Intrinsics.areEqual(v, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(v instanceof JsonPrimitive)) {
            throw new ToolError(key + " must be a string");
        }
        if (((JsonPrimitive) v).getIsString()) {
            return ((JsonPrimitive) v).getContent();
        }
        throw new ToolError(key + " must be a string");
    }

    private final String optString(JsonObject args, String key) {
        return string(args, key);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    private final Integer optInt(JsonObject args, String key) throws ToolError {
        int iIntValue;
        Double doubleOrNull;
        boolean z;
        JsonElement v = (JsonElement) args.get((Object) key);
        Integer numValueOf = null;
        if (v == null || Intrinsics.areEqual(v, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(v instanceof JsonPrimitive)) {
            throw new ToolError(key + " must be an integer");
        }
        if (((JsonPrimitive) v).getIsString()) {
            throw new ToolError(key + " must be an integer");
        }
        Integer intOrNull = JsonElementKt.getIntOrNull((JsonPrimitive) v);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            String contentOrNull = JsonElementKt.getContentOrNull((JsonPrimitive) v);
            if (contentOrNull != null && (doubleOrNull = StringsKt.toDoubleOrNull(contentOrNull)) != null) {
                double it = doubleOrNull.doubleValue();
                if (it % 1.0d == 0.0d) {
                    z = ((-1.0E9d) > it ? 1 : ((-1.0E9d) == it ? 0 : -1)) <= 0 && (it > 1.0E9d ? 1 : (it == 1.0E9d ? 0 : -1)) <= 0;
                }
                if (!z) {
                    doubleOrNull = null;
                }
                if (doubleOrNull != null) {
                    numValueOf = Integer.valueOf((int) doubleOrNull.doubleValue());
                }
            }
            if (numValueOf == null) {
                throw new ToolError(key + " must be an integer");
            }
            iIntValue = numValueOf.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J/\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d¢\u0006\u0002\b H\u0002J\u000e\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/mcp/McpTaskTools$Companion;", "", "<init>", "()V", "RUN", "", "STEER", "STATUS", "WAIT", "ANSWER", "CANCEL", "LIST", "DEFAULT_WAIT_S", "", "MAX_WAIT_S", "DEFAULT_LIST", "MAX_LIST", "MAX_GOAL", "MAX_ANSWER", "ON_PHONE_NOTE", "newConversation", "isConversation", "", "id", "schema", "Lkotlinx/serialization/json/JsonObject;", "required", "", "props", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "taskIdProp", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String newConversation() {
            return RemoteTaskService.INSTANCE.newConversation();
        }

        public final boolean isConversation(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return RemoteTaskService.INSTANCE.isConversation(id);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonObject schema(final List<String> required, Function1<? super JsonObjectBuilder, Unit> props) {
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
            JsonElementBuildersKt.putJsonObject(builder$iv, "properties", props);
            JsonElementBuildersKt.putJsonArray(builder$iv, "required", new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpTaskTools.Companion.schema$lambda$2$lambda$1(required, (JsonArrayBuilder) obj);
                }
            });
            JsonElementBuildersKt.put(builder$iv, "additionalProperties", (Boolean) false);
            return builder$iv.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit schema$lambda$2$lambda$1(List $required, JsonArrayBuilder putJsonArray) {
            Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
            List $this$forEach$iv = $required;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                JsonElementBuildersKt.add(putJsonArray, it);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonElement taskIdProp(JsonObjectBuilder $this$taskIdProp) {
            return JsonElementBuildersKt.putJsonObject($this$taskIdProp, ScheduledTaskManager.EXTRA_TASK_ID, new Function1() { // from class: com.mibot.core.mcp.McpTaskTools$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpTaskTools.Companion.taskIdProp$lambda$3((JsonObjectBuilder) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit taskIdProp$lambda$3(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
            JsonElementBuildersKt.put(putJsonObject, "description", "The task_id returned by mika_run_task.");
            return Unit.INSTANCE;
        }
    }
}
