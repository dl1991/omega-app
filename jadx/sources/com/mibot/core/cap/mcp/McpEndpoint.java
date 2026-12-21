package com.mibot.core.cap.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0016J\u0016\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007H\u0016J\u001e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/cap/mcp/McpEndpoint;", "", "serverId", "", "getServerId", "()Ljava/lang/String;", "tools", "", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/cap/mcp/McpResult;", HintConstants.AUTOFILL_HINT_NAME, "arguments", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resources", "Lcom/mibot/core/cap/mcp/McpResourceDescriptor;", "readResource", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prompts", "Lcom/mibot/core/cap/mcp/McpPromptDescriptor;", "getPrompt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpEndpoint {
    Object call(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation);

    Object getPrompt(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation);

    String getServerId();

    List<McpPromptDescriptor> prompts();

    Object readResource(String str, Continuation<? super McpResult> continuation);

    List<McpResourceDescriptor> resources();

    List<McpToolDescriptor> tools();

    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static List<McpResourceDescriptor> resources(McpEndpoint $this) {
            return CollectionsKt.emptyList();
        }

        public static Object readResource(McpEndpoint $this, String uri, Continuation<? super McpResult> continuation) {
            return new McpResult("MCP server does not support resources", true, 0L, 4, null);
        }

        public static List<McpPromptDescriptor> prompts(McpEndpoint $this) {
            return CollectionsKt.emptyList();
        }

        public static Object getPrompt(McpEndpoint $this, String name, JsonObject arguments, Continuation<? super McpResult> continuation) {
            return new McpResult("MCP server does not support prompts", true, 0L, 4, null);
        }
    }
}
