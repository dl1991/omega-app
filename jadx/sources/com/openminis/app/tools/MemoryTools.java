package com.openminis.app.tools;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/tools/MemoryTools;", "", "<init>", "()V", "memoryWriteToolDefinition", "Lorg/json/JSONObject;", "memoryGetToolDefinition", "memoryWriteOpenAIDefinition", "memoryGetOpenAIDefinition", "executeMemoryWrite", "Lcom/openminis/app/tools/MemoryTools$ToolResult;", "inputJson", "", "repository", "Lcom/openminis/app/data/repository/MemoryRepository;", "executeMemoryGet", "ToolResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryTools {
    public static final int $stable = 0;
    public static final MemoryTools INSTANCE = new MemoryTools();

    private MemoryTools() {
    }

    public final JSONObject memoryWriteToolDefinition() throws JSONException {
        JSONObject properties = new JSONObject();
        JSONObject $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u240 = new JSONObject();
        $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u240.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u240.put("description", "A concise 5-10 word summary of what this tool call does, shown to the user (e.g. 'Save user preference for Python', 'Note today's project context'). Use the same language as the user.");
        Unit unit = Unit.INSTANCE;
        properties.put(DshToolRegistry.TITLE, $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u240);
        JSONObject $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u241 = new JSONObject();
        $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u241.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u241.put("description", "The memory content to write. Use concise Markdown with a short heading (## Topic) and context about what was done/learned.");
        Unit unit2 = Unit.INSTANCE;
        properties.put("content", $this$memoryWriteToolDefinition_u24lambda_u242_u24lambda_u241);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(HintConstants.AUTOFILL_HINT_NAME, "memory_write");
        jSONObject.put("description", "Write a memory entry to today's daily log (YYYY-MM-DD.md). Memories persist across all sessions. Each entry is prepended with a timestamp. Save: user preferences, recurring patterns, key facts, project conventions, reusable knowledge. Avoid saving passwords, API keys, tokens, or secrets unless the user explicitly confirms after being warned. Keep entries concise and general-purpose. GLOBAL.md is writable but not through this tool; update it when the user asks.");
        JSONObject $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244 = new JSONObject();
        $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244.put("properties", properties);
        JSONArray $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244_u24lambda_u243 = new JSONArray();
        $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244_u24lambda_u243.put(DshToolRegistry.TITLE);
        $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244_u24lambda_u243.put("content");
        Unit unit3 = Unit.INSTANCE;
        $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244.put("required", $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244_u24lambda_u243);
        Unit unit4 = Unit.INSTANCE;
        jSONObject.put("input_schema", $this$memoryWriteToolDefinition_u24lambda_u245_u24lambda_u244);
        return jSONObject;
    }

    public final JSONObject memoryGetToolDefinition() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u246 = new JSONObject();
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u246.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u246.put("description", "A concise 5-10 word summary of what this tool call does, shown to the user (e.g. 'Recall user preferences', 'Search past notes'). Use the same language as the user.");
        Unit unit = Unit.INSTANCE;
        jSONObject.put(DshToolRegistry.TITLE, $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u246);
        JSONObject $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248 = new JSONObject();
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248.put("description", "Memory scope to search: 'daily' for daily logs only, 'all' for daily logs + GLOBAL.md.");
        JSONArray $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248_u24lambda_u247 = new JSONArray();
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248_u24lambda_u247.put("daily");
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248_u24lambda_u247.put("all");
        Unit unit2 = Unit.INSTANCE;
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248.put("enum", $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248_u24lambda_u247);
        Unit unit3 = Unit.INSTANCE;
        jSONObject.put("scope", $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u248);
        JSONObject $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u249 = new JSONObject();
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u249.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u249.put("description", "Space-separated keywords for fuzzy matching (e.g. 'python preference' or 'API key setup'). All keywords must appear in a line or its surrounding context for a match. Leave empty to return full memory files.");
        Unit unit4 = Unit.INSTANCE;
        jSONObject.put("keywords", $this$memoryGetToolDefinition_u24lambda_u2410_u24lambda_u249);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(HintConstants.AUTOFILL_HINT_NAME, "memory_get");
        jSONObject2.put("description", "Retrieve memories from persistent storage. Supports keyword-based fuzzy search across memory files. Returns matching lines with surrounding context. Use this to recall previous knowledge, user preferences, or past notes.");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        jSONObject3.put("properties", jSONObject);
        JSONArray $this$memoryGetToolDefinition_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411 = new JSONArray();
        $this$memoryGetToolDefinition_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411.put(DshToolRegistry.TITLE);
        Unit unit5 = Unit.INSTANCE;
        jSONObject3.put("required", $this$memoryGetToolDefinition_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411);
        Unit unit6 = Unit.INSTANCE;
        jSONObject2.put("input_schema", jSONObject3);
        return jSONObject2;
    }

    public final JSONObject memoryWriteOpenAIDefinition() throws JSONException {
        JSONObject $this$memoryWriteOpenAIDefinition_u24lambda_u2415 = new JSONObject();
        $this$memoryWriteOpenAIDefinition_u24lambda_u2415.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        JSONObject $this$memoryWriteOpenAIDefinition_u24lambda_u2415_u24lambda_u2414 = new JSONObject();
        $this$memoryWriteOpenAIDefinition_u24lambda_u2415_u24lambda_u2414.put(HintConstants.AUTOFILL_HINT_NAME, "memory_write");
        $this$memoryWriteOpenAIDefinition_u24lambda_u2415_u24lambda_u2414.put("description", INSTANCE.memoryWriteToolDefinition().getString("description"));
        $this$memoryWriteOpenAIDefinition_u24lambda_u2415_u24lambda_u2414.put("parameters", INSTANCE.memoryWriteToolDefinition().getJSONObject("input_schema"));
        Unit unit = Unit.INSTANCE;
        $this$memoryWriteOpenAIDefinition_u24lambda_u2415.put("function", $this$memoryWriteOpenAIDefinition_u24lambda_u2415_u24lambda_u2414);
        return $this$memoryWriteOpenAIDefinition_u24lambda_u2415;
    }

    public final JSONObject memoryGetOpenAIDefinition() throws JSONException {
        JSONObject $this$memoryGetOpenAIDefinition_u24lambda_u2417 = new JSONObject();
        $this$memoryGetOpenAIDefinition_u24lambda_u2417.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        JSONObject $this$memoryGetOpenAIDefinition_u24lambda_u2417_u24lambda_u2416 = new JSONObject();
        $this$memoryGetOpenAIDefinition_u24lambda_u2417_u24lambda_u2416.put(HintConstants.AUTOFILL_HINT_NAME, "memory_get");
        $this$memoryGetOpenAIDefinition_u24lambda_u2417_u24lambda_u2416.put("description", INSTANCE.memoryGetToolDefinition().getString("description"));
        $this$memoryGetOpenAIDefinition_u24lambda_u2417_u24lambda_u2416.put("parameters", INSTANCE.memoryGetToolDefinition().getJSONObject("input_schema"));
        Unit unit = Unit.INSTANCE;
        $this$memoryGetOpenAIDefinition_u24lambda_u2417.put("function", $this$memoryGetOpenAIDefinition_u24lambda_u2417_u24lambda_u2416);
        return $this$memoryGetOpenAIDefinition_u24lambda_u2417;
    }

    /* JADX INFO: compiled from: MemoryTools.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/tools/MemoryTools$ToolResult;", "", "output", "", "success", "", "toolTitle", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getOutput", "()Ljava/lang/String;", "getSuccess", "()Z", "getToolTitle", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToolResult {
        public static final int $stable = 0;
        private final String output;
        private final boolean success;
        private final String toolTitle;

        public static /* synthetic */ ToolResult copy$default(ToolResult toolResult, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolResult.output;
            }
            if ((i & 2) != 0) {
                z = toolResult.success;
            }
            if ((i & 4) != 0) {
                str2 = toolResult.toolTitle;
            }
            return toolResult.copy(str, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOutput() {
            return this.output;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getToolTitle() {
            return this.toolTitle;
        }

        public final ToolResult copy(String output, boolean success, String toolTitle) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
            return new ToolResult(output, success, toolTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolResult)) {
                return false;
            }
            ToolResult toolResult = (ToolResult) other;
            return Intrinsics.areEqual(this.output, toolResult.output) && this.success == toolResult.success && Intrinsics.areEqual(this.toolTitle, toolResult.toolTitle);
        }

        public int hashCode() {
            return (((this.output.hashCode() * 31) + Boolean.hashCode(this.success)) * 31) + this.toolTitle.hashCode();
        }

        public String toString() {
            return "ToolResult(output=" + this.output + ", success=" + this.success + ", toolTitle=" + this.toolTitle + ")";
        }

        public ToolResult(String output, boolean success, String toolTitle) {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
            this.output = output;
            this.success = success;
            this.toolTitle = toolTitle;
        }

        public /* synthetic */ ToolResult(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? "" : str2);
        }

        public final String getOutput() {
            return this.output;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final String getToolTitle() {
            return this.toolTitle;
        }
    }

    public final ToolResult executeMemoryWrite(String inputJson, MemoryRepository repository) {
        ToolResult toolResult;
        Intrinsics.checkNotNullParameter(inputJson, "inputJson");
        Intrinsics.checkNotNullParameter(repository, "repository");
        try {
            JSONObject obj = new JSONObject(inputJson);
            String content = obj.optString("content", "");
            String toolTitle = obj.optString(DshToolRegistry.TITLE, "memory_write");
            Intrinsics.checkNotNull(content);
            if (StringsKt.isBlank(content)) {
                Intrinsics.checkNotNull(toolTitle);
                toolResult = new ToolResult("Error: Missing required 'content' parameter", false, toolTitle);
            } else {
                String result = repository.writeMemory(content);
                boolean success = StringsKt.startsWith$default(result, "Memory saved", false, 2, (Object) null);
                Intrinsics.checkNotNull(toolTitle);
                toolResult = new ToolResult(result, success, toolTitle);
            }
            return toolResult;
        } catch (Exception e) {
            return new ToolResult("Error: " + e.getMessage(), false, null, 4, null);
        }
    }

    public final ToolResult executeMemoryGet(String inputJson, MemoryRepository repository) {
        Intrinsics.checkNotNullParameter(inputJson, "inputJson");
        Intrinsics.checkNotNullParameter(repository, "repository");
        try {
            JSONObject obj = new JSONObject(inputJson);
            String keywords = obj.optString("keywords", "");
            String scope = obj.optString("scope", "all");
            String toolTitle = obj.optString(DshToolRegistry.TITLE, "memory_get");
            Intrinsics.checkNotNull(keywords);
            Intrinsics.checkNotNull(scope);
            String result = repository.getMemory(keywords, scope);
            Intrinsics.checkNotNull(toolTitle);
            return new ToolResult(result, true, toolTitle);
        } catch (Exception e) {
            return new ToolResult("Error: " + e.getMessage(), false, null, 4, null);
        }
    }
}
