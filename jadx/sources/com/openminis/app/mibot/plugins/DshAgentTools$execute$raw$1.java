package com.openminis.app.mibot.plugins;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshAgentTools.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.DshAgentTools$execute$raw$1", f = "DshAgentTools.kt", i = {}, l = {135, 138}, m = "invokeSuspend", n = {}, s = {})
final class DshAgentTools$execute$raw$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
    final /* synthetic */ JSONObject $args;
    final /* synthetic */ String $callId;
    final /* synthetic */ JSONObject $sendArgs;
    final /* synthetic */ long $timeout;
    final /* synthetic */ DshAgentTool $tool;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DshAgentTools$execute$raw$1(DshAgentTool dshAgentTool, JSONObject jSONObject, JSONObject jSONObject2, String str, long j, Continuation<? super DshAgentTools$execute$raw$1> continuation) {
        super(2, continuation);
        this.$tool = dshAgentTool;
        this.$args = jSONObject;
        this.$sendArgs = jSONObject2;
        this.$callId = str;
        this.$timeout = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DshAgentTools$execute$raw$1(this.$tool, this.$args, this.$sendArgs, this.$callId, this.$timeout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
        return ((DshAgentTools$execute$raw$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$tool.isCommand()) {
                    DshHostManager dshHostManager = DshHostManager.INSTANCE;
                    String pluginFullName = this.$tool.getPluginFullName();
                    String hostTool = this.$tool.getHostTool();
                    Intrinsics.checkNotNull(hostTool);
                    this.label = 2;
                    Object objExecuteTool = dshHostManager.executeTool(pluginFullName, hostTool, this.$sendArgs, this.$callId, this.$timeout, this);
                    if (objExecuteTool == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objExecuteTool;
                    return (JSONObject) $result;
                }
                String cmd = this.$args.optString(DshToolRegistry.COMMAND_TOOL);
                JSONObject cmdArgs = this.$sendArgs.optJSONObject("args");
                if (cmdArgs == null) {
                    cmdArgs = new JSONObject();
                }
                DshHostManager dshHostManager2 = DshHostManager.INSTANCE;
                String pluginFullName2 = this.$tool.getPluginFullName();
                Intrinsics.checkNotNull(cmd);
                this.label = 1;
                Object objRunCommand = dshHostManager2.runCommand(pluginFullName2, cmd, cmdArgs, this);
                if (objRunCommand == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRunCommand;
                String out = (String) $result;
                return new JSONObject().put("ok", true).put("output", out);
            case 1:
                ResultKt.throwOnFailure($result);
                String out2 = (String) $result;
                return new JSONObject().put("ok", true).put("output", out2);
            case 2:
                ResultKt.throwOnFailure($result);
                return (JSONObject) $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
