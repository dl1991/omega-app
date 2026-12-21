package com.openminis.app.tools;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.browser.BrowserAction;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserUseTool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/openminis/app/tools/BrowserUseTool;", "", "<init>", "()V", "NAME", "", "description", "getDescription", "()Ljava/lang/String;", "toolDefinition", "Lorg/json/JSONObject;", "anthropicToolDefinition", "openAIFunctionDefinition", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserUseTool {
    public static final int $stable = 0;
    public static final String NAME = "browser_use";
    public static final BrowserUseTool INSTANCE = new BrowserUseTool();
    private static final String description = "Control web browser with up to 3 tabs. Actions: navigate to URL, take screenshot, click elements, type text, get page text, scroll, get page info, execute JavaScript, find elements by selector, hover, get readable content, set user agent, get page backbone (DOM structure), fetch resource, manage tabs (new_tab, close_tab, list_tabs).";

    private BrowserUseTool() {
    }

    public final String getDescription() {
        return description;
    }

    public final JSONObject toolDefinition() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(HintConstants.AUTOFILL_HINT_NAME, NAME);
        jSONObject.put("description", description);
        JSONObject properties = new JSONObject();
        JSONObject $this$toolDefinition_u24lambda_u240 = new JSONObject();
        $this$toolDefinition_u24lambda_u240.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u240.put("description", "5-10 word summary of what this call does");
        Unit unit = Unit.INSTANCE;
        properties.put(DshToolRegistry.TITLE, $this$toolDefinition_u24lambda_u240);
        JSONObject $this$toolDefinition_u24lambda_u241 = new JSONObject();
        $this$toolDefinition_u24lambda_u241.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u241.put("description", "The browser action to perform");
        $this$toolDefinition_u24lambda_u241.put("enum", new JSONArray((Collection) BrowserAction.INSTANCE.getAllValues()));
        Unit unit2 = Unit.INSTANCE;
        properties.put("action", $this$toolDefinition_u24lambda_u241);
        JSONObject $this$toolDefinition_u24lambda_u242 = new JSONObject();
        $this$toolDefinition_u24lambda_u242.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u242.put("description", "URL to navigate to or fetch (for navigate/fetch/new_tab)");
        Unit unit3 = Unit.INSTANCE;
        properties.put(ImagesContract.URL, $this$toolDefinition_u24lambda_u242);
        JSONObject $this$toolDefinition_u24lambda_u243 = new JSONObject();
        $this$toolDefinition_u24lambda_u243.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u243.put("description", "CSS selector for element interaction (click/type/hover/find_elements/get_text/scroll)");
        Unit unit4 = Unit.INSTANCE;
        properties.put("selector", $this$toolDefinition_u24lambda_u243);
        JSONObject $this$toolDefinition_u24lambda_u244 = new JSONObject();
        $this$toolDefinition_u24lambda_u244.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u244.put("description", "Text to type into the selected element");
        Unit unit5 = Unit.INSTANCE;
        properties.put("text", $this$toolDefinition_u24lambda_u244);
        JSONObject $this$toolDefinition_u24lambda_u245 = new JSONObject();
        $this$toolDefinition_u24lambda_u245.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        $this$toolDefinition_u24lambda_u245.put("description", "X coordinate for click-by-position");
        Unit unit6 = Unit.INSTANCE;
        properties.put("coordinate_x", $this$toolDefinition_u24lambda_u245);
        JSONObject $this$toolDefinition_u24lambda_u246 = new JSONObject();
        $this$toolDefinition_u24lambda_u246.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        $this$toolDefinition_u24lambda_u246.put("description", "Y coordinate for click-by-position");
        Unit unit7 = Unit.INSTANCE;
        properties.put("coordinate_y", $this$toolDefinition_u24lambda_u246);
        JSONObject $this$toolDefinition_u24lambda_u247 = new JSONObject();
        $this$toolDefinition_u24lambda_u247.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u247.put("description", "Scroll direction");
        $this$toolDefinition_u24lambda_u247.put("enum", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new String[]{"up", "down"})));
        Unit unit8 = Unit.INSTANCE;
        properties.put("direction", $this$toolDefinition_u24lambda_u247);
        JSONObject $this$toolDefinition_u24lambda_u248 = new JSONObject();
        $this$toolDefinition_u24lambda_u248.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        $this$toolDefinition_u24lambda_u248.put("description", "Scroll amount in pixels (default 500)");
        Unit unit9 = Unit.INSTANCE;
        properties.put("amount", $this$toolDefinition_u24lambda_u248);
        JSONObject $this$toolDefinition_u24lambda_u249 = new JSONObject();
        $this$toolDefinition_u24lambda_u249.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u249.put("description", "JavaScript code to execute (for execute_js). The script runs inside an async function wrapper — await and top-level return are both supported.");
        Unit unit10 = Unit.INSTANCE;
        properties.put("script", $this$toolDefinition_u24lambda_u249);
        JSONObject $this$toolDefinition_u24lambda_u2410 = new JSONObject();
        $this$toolDefinition_u24lambda_u2410.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        $this$toolDefinition_u24lambda_u2410.put("description", "set_user_agent: profile for the target tab only (not saved; other tabs and the Browser Settings default are unchanged). Aliases: desktop, mobile.");
        $this$toolDefinition_u24lambda_u2410.put("enum", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new String[]{"desktop_chrome", "mobile_chrome"})));
        Unit unit11 = Unit.INSTANCE;
        properties.put("user_agent", $this$toolDefinition_u24lambda_u2410);
        JSONObject $this$toolDefinition_u24lambda_u2411 = new JSONObject();
        $this$toolDefinition_u24lambda_u2411.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        $this$toolDefinition_u24lambda_u2411.put("description", "Maximum DOM tree depth for get_backbone (default 5)");
        Unit unit12 = Unit.INSTANCE;
        properties.put("max_depth", $this$toolDefinition_u24lambda_u2411);
        JSONObject $this$toolDefinition_u24lambda_u2412 = new JSONObject();
        $this$toolDefinition_u24lambda_u2412.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "integer");
        $this$toolDefinition_u24lambda_u2412.put("description", "Tab ID for tab management actions");
        Unit unit13 = Unit.INSTANCE;
        properties.put("tab_id", $this$toolDefinition_u24lambda_u2412);
        JSONObject $this$toolDefinition_u24lambda_u2413 = new JSONObject();
        $this$toolDefinition_u24lambda_u2413.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "boolean");
        $this$toolDefinition_u24lambda_u2413.put("default", false);
        $this$toolDefinition_u24lambda_u2413.put("description", "When true on screenshot, capture the entire scrollable page by temporarily stretching the viewport to document.scrollHeight (height-capped at 32768 px). Default false captures only the current viewport.");
        Unit unit14 = Unit.INSTANCE;
        properties.put("full_page", $this$toolDefinition_u24lambda_u2413);
        JSONObject inputSchema = new JSONObject();
        inputSchema.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object");
        inputSchema.put("properties", properties);
        inputSchema.put("required", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "action"})));
        jSONObject.put("input_schema", inputSchema);
        return jSONObject;
    }

    public final JSONObject anthropicToolDefinition() {
        return toolDefinition();
    }

    public final JSONObject openAIFunctionDefinition() throws JSONException {
        JSONObject def = toolDefinition();
        JSONObject fn = new JSONObject();
        fn.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        JSONObject function = new JSONObject();
        function.put(HintConstants.AUTOFILL_HINT_NAME, def.getString(HintConstants.AUTOFILL_HINT_NAME));
        function.put("description", def.getString("description"));
        function.put("parameters", def.getJSONObject("input_schema"));
        fn.put("function", function);
        return fn;
    }
}
