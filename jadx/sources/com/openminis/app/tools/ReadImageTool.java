package com.openminis.app.tools;

import android.content.Context;
import android.os.Build;
import coil.util.Utils;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.provider.ImageCodec;
import com.openminis.app.sandbox.PRootKernel;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReadImageTool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ1\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0015J%\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/tools/ReadImageTool;", "", "<init>", "()V", "NAME", "", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "argsJson", "sessionId", "context", "Landroid/content/Context;", "failureText", "path", "resolved", "", "file", "Ljava/io/File;", "heif", "failureText$app_githubDebug", "imageResult", "toolTitle", "imageResult$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadImageTool {
    public static final int $stable = 0;
    public static final ReadImageTool INSTANCE = new ReadImageTool();
    public static final String NAME = "read_image";

    private ReadImageTool() {
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(NAME, "Read an image file from the Linux filesystem and return it for visual analysis. Supports PNG, JPEG, GIF, WEBP, and other common image formats. Use this to inspect generated charts, downloaded images, screenshots, or any visual output. If you natively support vision the image is returned directly for your analysis; if you do not, it is routed through a configured Vision Group that returns a text description — in that case pass a `prompt` to focus the description on what you actually need (you cannot see the pixels yourself, so this is how you 'ask' about the image). Metadata (dimensions, file size) is always included.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary of what this tool call does, shown to the user (e.g. 'View generated bar chart', 'Inspect downloaded screenshot'). Use the same language as the user.", null, null, 12, null)), TuplesKt.to("path", new AgentToolParam("string", "Linux path (e.g. /var/minis/attachments/chart.png) or minis:// URL (e.g. minis://attachments/chart.png)", null, null, 12, null)), TuplesKt.to(PageDialog.PROMPT, new AgentToolParam("string", "Optional. A custom instruction describing what you want to understand from the image (e.g. 'transcribe the table text', 'describe the people and their expressions', 'what error message is in this screenshot'). Most useful when you lack native vision and the image is described by a Vision Group — it steers that description toward your question. If omitted, a generic 'describe this image in detail' instruction is used.", null, null, 12, null))), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path"}), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path", PageDialog.PROMPT}));
    }

    public static /* synthetic */ ToolExecutionResult execute$default(ReadImageTool readImageTool, String str, String str2, Context context, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            context = null;
        }
        return readImageTool.execute(str, str2, context);
    }

    public final ToolExecutionResult execute(String argsJson, String sessionId, Context context) {
        String path;
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        try {
            JSONObject args = new JSONObject(argsJson);
            String rawPath = args.optString("path", "");
            String toolTitle = args.optString(DshToolRegistry.TITLE, NAME);
            Intrinsics.checkNotNull(rawPath);
            if (StringsKt.isBlank(rawPath)) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: 'path' is required", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            File file = null;
            if (StringsKt.startsWith$default(rawPath, "minis://", false, 2, (Object) null)) {
                path = "/var/minis/" + URLDecoder.decode(StringsKt.removePrefix(rawPath, (CharSequence) "minis://"), ACRAConstants.UTF8);
            } else {
                path = rawPath;
            }
            if (sessionId != null && context != null) {
                PRootKernel pRootKernel = PRootKernel.INSTANCE;
                Intrinsics.checkNotNull(path);
                file = pRootKernel.resolveSessionHostPath(sessionId, path, context);
            }
            if (file == null) {
                PRootKernel pRootKernel2 = PRootKernel.INSTANCE;
                Intrinsics.checkNotNull(path);
                file = pRootKernel2.resolveHostPath(path);
                if (file == null) {
                    String strFailureText$app_githubDebug$default = failureText$app_githubDebug$default(this, path, false, null, false, 8, null);
                    Intrinsics.checkNotNull(toolTitle);
                    return new ToolExecutionResult(strFailureText$app_githubDebug$default, false, null, null, toolTitle, null, null, null, false, 492, null);
                }
            }
            if (file.exists()) {
                try {
                    if (!file.isDirectory()) {
                        Intrinsics.checkNotNull(path);
                        Intrinsics.checkNotNull(toolTitle);
                        return imageResult$app_githubDebug(file, path, toolTitle);
                    }
                } catch (Exception e) {
                    e = e;
                    return new ToolExecutionResult("Error reading image: " + e.getMessage(), false, null, null, null, null, null, null, false, TarConstants.XSTAR_MAGIC_OFFSET, null);
                }
            }
            Intrinsics.checkNotNull(path);
            String strFailureText$app_githubDebug$default2 = failureText$app_githubDebug$default(this, path, true, file, false, 8, null);
            Intrinsics.checkNotNull(toolTitle);
            return new ToolExecutionResult(strFailureText$app_githubDebug$default2, false, null, null, toolTitle, null, null, null, false, 492, null);
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static /* synthetic */ String failureText$app_githubDebug$default(ReadImageTool readImageTool, String str, boolean z, File file, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = Build.VERSION.SDK_INT >= 28;
        }
        return readImageTool.failureText$app_githubDebug(str, z, file, z2);
    }

    public final String failureText$app_githubDebug(String path, boolean resolved, File file, boolean heif) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!resolved || file == null) {
            return "Error: '" + path + "' is not a readable Omega path. Use a path under /var/minis/ (e.g. /var/minis/workspace/chart.png) or a minis:// URL.";
        }
        if (!file.exists()) {
            return "Error: No file at '" + path + "'. If a command in this same turn creates it, read it in the next turn after that command has finished.";
        }
        if (file.isDirectory()) {
            return "Error: '" + path + "' is a folder, not an image file.";
        }
        long size = file.length();
        if (size == 0) {
            return "Error: '" + path + "' exists but is empty (0 bytes) - it may still be being written.";
        }
        String formats = heif ? "PNG, JPEG, GIF, WebP, BMP, HEIF" : "PNG, JPEG, GIF, WebP, BMP";
        return "Error: '" + path + "' exists (" + size + " bytes) but is not a decodable image. Supported: " + formats + ".";
    }

    public final ToolExecutionResult imageResult$app_githubDebug(File file, String path, String toolTitle) {
        Object scaled;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        ImageCodec codec = ImageBudget.INSTANCE.getCodec$app_githubDebug();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        Object original = codec.decodeFile(absolutePath);
        if (original == null) {
            return new ToolExecutionResult(failureText$app_githubDebug$default(this, path, true, file, false, 8, null), false, null, null, toolTitle, null, null, null, false, 492, null);
        }
        if (codec.width(original) > 2000 || codec.height(original) > 2000) {
            float scale = 2000 / Math.max(codec.width(original), codec.height(original));
            int w = (int) (codec.width(original) * scale);
            int h = (int) (codec.height(original) * scale);
            scaled = codec.scale(original, w, h);
        } else {
            scaled = original;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        codec.compress(scaled, false, 85, out);
        byte[] imageBytes = out.toByteArray();
        if (scaled != original) {
            codec.recycle(scaled);
        }
        codec.recycle(original);
        String metadata = "[" + path + " | " + codec.width(original) + "x" + codec.height(original) + " | " + file.length() + " bytes]";
        return new ToolExecutionResult(metadata, true, imageBytes, Utils.MIME_TYPE_JPEG, toolTitle, null, file.getAbsolutePath(), null, false, 416, null);
    }
}
