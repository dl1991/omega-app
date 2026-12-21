package com.mibot.core.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.device.DeviceAccess;
import com.mibot.core.device.DeviceAccessJsonKt;
import com.mibot.core.device.DeviceAccessResult;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: McpDeviceTools.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/mcp/McpDeviceTools;", "", "device", "Lcom/mibot/core/device/DeviceAccess;", "<init>", "(Lcom/mibot/core/device/DeviceAccess;)V", "schema", "Lkotlinx/serialization/json/JsonObject;", "tools", "", "Lcom/mibot/core/mcp/McpTaskTools$Tool;", "getTools", "()Ljava/util/List;", NotificationCompat.CATEGORY_CALL, HintConstants.AUTOFILL_HINT_NAME, "", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpDeviceTools {
    public static final String STATE = "mika_device_state";
    public static final String UNLOCK = "mika_unlock_device";
    public static final String WAKE = "mika_wake_device";
    private final DeviceAccess device;
    private final JsonObject schema;
    private final List<McpTaskTools.Tool> tools;

    /* JADX INFO: renamed from: com.mibot.core.mcp.McpDeviceTools$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpDeviceTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.mcp.McpDeviceTools", f = "McpDeviceTools.kt", i = {}, l = {27, MotionEventCompat.AXIS_RELATIVE_Y, 29}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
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
            return McpDeviceTools.this.call(null, null, this);
        }
    }

    public McpDeviceTools(DeviceAccess device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.device = device;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        builder$iv.put("properties", new JsonObject(MapsKt.emptyMap()));
        JsonArrayBuilder builder$iv2 = new JsonArrayBuilder();
        Unit unit = Unit.INSTANCE;
        builder$iv.put("required", builder$iv2.build());
        JsonElementBuildersKt.put(builder$iv, "additionalProperties", (Boolean) false);
        this.schema = builder$iv.build();
        this.tools = CollectionsKt.listOf((Object[]) new McpTaskTools.Tool[]{new McpTaskTools.Tool(STATE, "Read phone screen/lock state and whether local remote-unlock permission is enabled. No credentials are returned.", this.schema, true), new McpTaskTools.Tool(WAKE, "Wake the main phone screen. Requires the phone's remote wake/unlock setting. Does not unlock it.", this.schema, false), new McpTaskTools.Tool(UNLOCK, "Wake and unlock the phone using only permission and credentials configured locally on the phone. Call before mika_run_task, or when a task is paused because the phone is locked. A failed credential attempt blocks further attempts until reconfigured on the phone. Cannot approve payments or bypass authentication.", this.schema, false)});
    }

    public final List<McpTaskTools.Tool> getTools() {
        return this.tools;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object call(String name, JsonObject args, Continuation<? super JsonObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objWake;
        Object objUnlock;
        Object objState;
        DeviceAccessResult r;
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
                if (!args.isEmpty()) {
                    throw new McpTaskTools.ToolError("Device tools accept no arguments; configure credentials on the phone.");
                }
                switch (name.hashCode()) {
                    case -1798418300:
                        if (name.equals(WAKE)) {
                            DeviceAccess deviceAccess = this.device;
                            anonymousClass1.label = 2;
                            objWake = deviceAccess.wake(anonymousClass1);
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r = (DeviceAccessResult) objWake;
                            return DeviceAccessJsonKt.toJson(r);
                        }
                        throw new McpTaskTools.ToolError("Unknown tool: " + name);
                    case 221015588:
                        if (name.equals(UNLOCK)) {
                            DeviceAccess deviceAccess2 = this.device;
                            anonymousClass1.label = 3;
                            objUnlock = deviceAccess2.unlock(anonymousClass1);
                            if (objUnlock == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r = (DeviceAccessResult) objUnlock;
                            return DeviceAccessJsonKt.toJson(r);
                        }
                        throw new McpTaskTools.ToolError("Unknown tool: " + name);
                    case 1621191829:
                        if (name.equals(STATE)) {
                            DeviceAccess deviceAccess3 = this.device;
                            anonymousClass1.label = 1;
                            objState = deviceAccess3.state(anonymousClass1);
                            if (objState == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r = (DeviceAccessResult) objState;
                            return DeviceAccessJsonKt.toJson(r);
                        }
                        throw new McpTaskTools.ToolError("Unknown tool: " + name);
                    default:
                        throw new McpTaskTools.ToolError("Unknown tool: " + name);
                }
            case 1:
                ResultKt.throwOnFailure($result);
                objState = $result;
                r = (DeviceAccessResult) objState;
                return DeviceAccessJsonKt.toJson(r);
            case 2:
                ResultKt.throwOnFailure($result);
                objWake = $result;
                r = (DeviceAccessResult) objWake;
                return DeviceAccessJsonKt.toJson(r);
            case 3:
                ResultKt.throwOnFailure($result);
                objUnlock = $result;
                r = (DeviceAccessResult) objUnlock;
                return DeviceAccessJsonKt.toJson(r);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
