package com.openminis.app.tools;

import android.content.Context;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.offload.ModelUseOffloadHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ImageGenerateTool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0005J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/tools/ImageGenerateTool;", "", "<init>", "()V", "NAME", "", "PREFS", "PREF_KEY", "SETTINGS_LINK", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "preferredEntryId", "ctx", "Landroid/content/Context;", "setPreferredEntryId", "", "id", "promptLine", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "noModelMessage", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "sessionId", "argsJson", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageGenerateTool {
    public static final int $stable = 0;
    public static final ImageGenerateTool INSTANCE = new ImageGenerateTool();
    public static final String NAME = "image_generate";
    public static final String PREFS = "omega_ui";
    public static final String PREF_KEY = "image_model_entry";
    public static final String SETTINGS_LINK = "minis://settings/providers";

    private ImageGenerateTool() {
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(NAME, "Generate an image from a text prompt (optionally from reference images) with the user's own image model, and get back markdown that shows it in the chat. Call this IMMEDIATELY whenever the user asks to draw / paint / generate / design a picture, poster, avatar, wallpaper, logo, illustration (画/生成/做一张图/海报/头像/壁纸). Do NOT ask the user to choose a model, do NOT tell them to generate it in another app, and do NOT invent model names — the tool picks the right model itself. After it succeeds, put the returned `markdown` line in your reply verbatim. If it reports no image model, relay its message including the 去配置 link.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary shown to the user, in the user's language (e.g. '生成橘猫插画').", null, null, 12, null)), TuplesKt.to(PageDialog.PROMPT, new AgentToolParam("string", "Detailed image prompt: subject, scene, style, lighting, composition. Write it in the language the image model handles best (English is safe); keep any text that must appear in the image verbatim.", null, null, 12, null)), TuplesKt.to("size", new AgentToolParam("string", "Optional. '1024x1024' style pixels, or a tier like '1K'/'2K' for models that use tiers. Omit for the model default.", null, null, 12, null)), TuplesKt.to("ratio", new AgentToolParam("string", "Optional aspect ratio such as '1:1', '3:4', '16:9', '9:16'.", null, null, 12, null)), TuplesKt.to("n", new AgentToolParam("integer", "Optional number of images (1-4, default 1).", null, null, 12, null)), TuplesKt.to("reference_images", new AgentToolParam("string", "Optional. Comma-separated /var/minis/... paths or minis:// URLs of images to edit or use as references.", null, null, 12, null)), TuplesKt.to("model", new AgentToolParam("string", "Optional. Only when the user explicitly names one of THEIR image models; otherwise omit.", null, null, 12, null))), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, PageDialog.PROMPT}), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, PageDialog.PROMPT, "size", "ratio", "n", "reference_images", "model"}));
    }

    public final String preferredEntryId(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getSharedPreferences(PREFS, 0).getString(PREF_KEY, null);
    }

    public final void setPreferredEntryId(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getSharedPreferences(PREFS, 0).edit().putString(PREF_KEY, id).apply();
    }

    public final String promptLine(Context ctx, ProviderRepository repo) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(repo, "repo");
        try {
            Result.Companion companion = Result.INSTANCE;
            ImageGenerateTool $this$promptLine_u24lambda_u240 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(repo.imageGenerationEntries($this$promptLine_u24lambda_u240.preferredEntryId(ctx)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List list = (List) objM13175constructorimpl;
        return list.isEmpty() ? "none configured (image_generate will return a 去配置 link)" : CollectionsKt.joinToString$default(CollectionsKt.take(list, 6), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.tools.ImageGenerateTool$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageGenerateTool.promptLine$lambda$1((ModelEntry) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence promptLine$lambda$1(ModelEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getModel().getId();
    }

    public final String noModelMessage() {
        return "NO_IMAGE_MODEL: 用户还没有可用的生图模型。请用中文告诉用户：在 OmegaBot「我的 › 模型与服务商」添加一个支持生图的服务商并加入它的生图模型（例如 Agnes AI 的 agnes-image-2.1-flash，或 OpenAI 兼容服务的 gpt-image-1 / dall-e-3 / flux 等），添加后直接再说一次即可，并附上这个可点的链接：[去配置](minis://settings/providers)。不要编造模型名，不要让用户去别的 App 生成。";
    }

    /* JADX WARN: Code duplicated, block: B:127:0x03db  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:136:0x0431  */
    /* JADX WARN: Code duplicated, block: B:137:0x0436  */
    /* JADX WARN: Code duplicated, block: B:150:0x0481  */
    public final ToolExecutionResult execute(Context ctx, ProviderRepository repo, String sessionId, String argsJson) throws JSONException {
        Object objM13175constructorimpl;
        ModelEntry modelEntry;
        String str;
        Object objM13175constructorimpl2;
        String strTake;
        String strOptString;
        File hostFile;
        String it;
        String str2;
        String absolutePath;
        String it2;
        JSONObject jSONObjectOptJSONObject;
        Object element$iv;
        ModelEntry it3;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            ImageGenerateTool imageGenerateTool = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(argsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = new JSONObject();
        }
        JSONObject args = (JSONObject) objM13175constructorimpl;
        String str3 = "生成图片";
        String strOptString2 = args.optString(DshToolRegistry.TITLE, "生成图片");
        if (!StringsKt.isBlank(strOptString2)) {
            str3 = strOptString2;
        }
        String title = str3;
        String str4 = "";
        String strOptString3 = args.optString(PageDialog.PROMPT, "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String prompt = StringsKt.trim((CharSequence) strOptString3).toString();
        if (prompt.length() == 0) {
            Intrinsics.checkNotNull(title);
            return new ToolExecutionResult("Error: 'prompt' is required", false, null, null, title, null, null, null, false, 492, null);
        }
        List<ModelEntry> listImageGenerationEntries = repo.imageGenerationEntries(preferredEntryId(ctx));
        String strOptString4 = args.optString("model", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String wanted = StringsKt.trim((CharSequence) strOptString4).toString();
        if (wanted.length() > 0) {
            List<ModelEntry> $this$firstOrNull$iv = listImageGenerationEntries;
            Iterator it4 = $this$firstOrNull$iv.iterator();
            do {
                if (!it4.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it4.next();
                it3 = (ModelEntry) element$iv;
            } while (!(StringsKt.equals(it3.getModel().getId(), wanted, true) || StringsKt.equals(it3.getModel().getDisplayName(), wanted, true)));
            modelEntry = (ModelEntry) element$iv;
        } else {
            modelEntry = null;
        }
        if (modelEntry == null && (modelEntry = (ModelEntry) CollectionsKt.firstOrNull((List) listImageGenerationEntries)) == null) {
            String strNoModelMessage = noModelMessage();
            Intrinsics.checkNotNull(title);
            return new ToolExecutionResult(strNoModelMessage, false, null, null, title, null, null, null, false, 492, null);
        }
        ModelEntry entry = modelEntry;
        JSONObject input = new JSONObject().put(PageDialog.PROMPT, prompt);
        String it5 = args.optString("size", "");
        Intrinsics.checkNotNull(it5);
        if (StringsKt.isBlank(it5)) {
            it5 = null;
        }
        if (it5 != null) {
            input.put("size", it5);
        }
        String it6 = args.optString("ratio", "");
        Intrinsics.checkNotNull(it6);
        if (StringsKt.isBlank(it6)) {
            it6 = null;
        }
        if (it6 != null) {
            input.put("ratio", it6);
        }
        int n = RangesKt.coerceIn(args.optInt("n", 1), 1, 4);
        if (n > 1) {
            input.put("n", n);
        }
        String strOptString5 = args.optString("reference_images", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) strOptString5, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((CharSequence) item$iv$iv).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable refs = (List) destination$iv$iv2;
        if (((Collection) refs).isEmpty()) {
            str = "";
        } else {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            String str5 = ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY;
            JSONArray content = jSONArray.put(jSONObject.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text").put("text", prompt));
            Iterable $this$forEach$iv = refs;
            for (Object element$iv2 : $this$forEach$iv) {
                String r = (String) element$iv2;
                content.put(new JSONObject().put(str5, "image_url").put("image_url", new JSONObject().put(ImagesContract.URL, r)));
                args = args;
                str4 = str4;
                $this$forEach$iv = $this$forEach$iv;
                str5 = str5;
            }
            str = str4;
            input.put("messages", new JSONArray().put(new JSONObject().put(InterfacesKt.DESCRIBED_ROLE, "user").put("content", content)));
        }
        ModelUseOffloadHandler handler = new ModelUseOffloadHandler(ctx, repo);
        String id = entry.getId();
        String string = input.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        NativeOffloadResult res = handler.runForTool(sessionId, id, null, string);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ImageGenerateTool imageGenerateTool2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(new JSONObject(StringsKt.trim((CharSequence) res.getOutput()).toString()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        JSONObject out = (JSONObject) objM13175constructorimpl2;
        ProviderInstance providerInstanceInstance = repo.instance(entry.getProviderInstanceId());
        String label = providerInstanceInstance != null ? providerInstanceInstance.getLabel() : null;
        if (label == null) {
            label = str;
        }
        String label2 = label;
        if (res.getExitCode() != 0 || out == null || !out.has("markdown")) {
            if (out == null || (strOptString = out.optString("message")) == null) {
                strTake = StringsKt.take(res.getOutput(), 1500);
            } else {
                String str6 = strOptString;
                strTake = StringsKt.isBlank(str6) ? null : str6;
                if (strTake == null) {
                    strTake = StringsKt.take(res.getOutput(), 1500);
                }
            }
            String msg = strTake;
            String str7 = "IMAGE_FAILED model=" + entry.getModel().getId() + " provider=" + label2 + StringUtils.LF + msg + "\nTell the user in Chinese that generation failed and the reason above (e.g. key invalid, quota, content policy, network). If it looks like a configuration problem, add the link [检查模型与服务商](minis://settings/providers). Do not claim an image exists.";
            Intrinsics.checkNotNull(title);
            return new ToolExecutionResult(str7, false, null, null, title, null, null, null, false, 492, null);
        }
        String md = out.optString("markdown");
        JSONArray jSONArrayOptJSONArray = out.optJSONArray("media_files");
        String firstPath = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optString("path");
        if (firstPath != null) {
            hostFile = sessionId != null ? new File(ctx.getFilesDir(), "minis-sessions/" + sessionId + "/" + StringsKt.removePrefix(firstPath, (CharSequence) "/var/minis/")) : null;
            if (hostFile == null || !hostFile.isFile()) {
                hostFile = null;
            }
            String id2 = entry.getModel().getId();
            it = out.optString("text");
            Intrinsics.checkNotNull(it);
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null || (it2 = "Revised prompt: " + it) == null) {
                str2 = str;
            } else {
                str2 = it2;
            }
            String str8 = "OK model=" + id2 + " provider=" + label2 + "\nmarkdown:\n" + md + "\nPut the markdown line above in your reply exactly as-is so the user sees the image, then one short sentence. " + str2;
            Intrinsics.checkNotNull(title);
            if (hostFile != null) {
                absolutePath = hostFile.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            return new ToolExecutionResult(str8, true, null, null, title, null, absolutePath, firstPath, false, 300, null);
        }
        hostFile = null;
        String id3 = entry.getModel().getId();
        it = out.optString("text");
        Intrinsics.checkNotNull(it);
        if (StringsKt.isBlank(it)) {
            it = null;
        }
        if (it != null) {
            str2 = str;
        } else {
            str2 = str;
        }
        String str9 = "OK model=" + id3 + " provider=" + label2 + "\nmarkdown:\n" + md + "\nPut the markdown line above in your reply exactly as-is so the user sees the image, then one short sentence. " + str2;
        Intrinsics.checkNotNull(title);
        if (hostFile != null) {
            absolutePath = hostFile.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        return new ToolExecutionResult(str9, true, null, null, title, null, absolutePath, firstPath, false, 300, null);
    }
}
