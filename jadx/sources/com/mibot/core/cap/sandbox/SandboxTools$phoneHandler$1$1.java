package com.mibot.core.cap.sandbox;

import com.mibot.core.model.Part;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolInfo;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SandboxTools$phoneHandler$1$1 implements PhoneCommandHandler {
    final /* synthetic */ String $callId;
    final /* synthetic */ SubActions $runner;
    final /* synthetic */ AtomicInteger $sequence;
    final /* synthetic */ ToolIndex $tools;

    SandboxTools$phoneHandler$1$1(ToolIndex toolIndex, SubActions subActions, String str, AtomicInteger atomicInteger) {
        this.$tools = toolIndex;
        this.$runner = subActions;
        this.$callId = str;
        this.$sequence = atomicInteger;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.cap.sandbox.PhoneCommandHandler
    public final Object call(String requested, JsonObject args, Continuation<? super JsonObject> continuation) {
        SandboxTools$phoneHandler$1$1$call$1 sandboxTools$phoneHandler$1$1$call$1;
        String requested2;
        Object objRun;
        ToolInfo toolInfo;
        if (continuation instanceof SandboxTools$phoneHandler$1$1$call$1) {
            sandboxTools$phoneHandler$1$1$call$1 = (SandboxTools$phoneHandler$1$1$call$1) continuation;
            if ((sandboxTools$phoneHandler$1$1$call$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$phoneHandler$1$1$call$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$phoneHandler$1$1$call$1 = new SandboxTools$phoneHandler$1$1$call$1(this, continuation);
            }
        } else {
            sandboxTools$phoneHandler$1$1$call$1 = new SandboxTools$phoneHandler$1$1$call$1(this, continuation);
        }
        Object $result = sandboxTools$phoneHandler$1$1$call$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (sandboxTools$phoneHandler$1$1$call$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                switch (StringsKt.removePrefix(requested, (CharSequence) "phone_")) {
                    case "launch":
                        requested2 = "phone_launch_app";
                        break;
                    case "key":
                        requested2 = "phone_press_key";
                        break;
                    case "dump":
                        requested2 = "phone_list_elements";
                        break;
                    case "type":
                        requested2 = "phone_type_text";
                        break;
                    case "clear":
                        requested2 = "phone_clear_text";
                        break;
                    default:
                        requested2 = "phone_" + StringsKt.removePrefix(requested, (CharSequence) "phone_");
                        break;
                }
                ToolIndex toolIndex = this.$tools;
                if (!((toolIndex == null || (toolInfo = toolIndex.get(requested2)) == null || !toolInfo.getSandboxCallable()) ? false : true)) {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv, "error", "unknown_phone_command");
                    return builder$iv.build();
                }
                SubActions subActions = this.$runner;
                Part.ToolCall toolCall = new Part.ToolCall(this.$callId + ".phone" + this.$sequence.incrementAndGet(), requested2, args.toString(), (String) null, 8, (DefaultConstructorMarker) null);
                sandboxTools$phoneHandler$1$1$call$1.label = 1;
                objRun = subActions.run(toolCall, sandboxTools$phoneHandler$1$1$call$1);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objRun = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((ToolExecution) objRun).getContent();
    }
}
