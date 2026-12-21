package com.openminis.app.tools;

import android.content.Context;
import com.openminis.app.data.ContextOffload;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.PRootKernel;
import java.io.File;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: FileWriteTool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/tools/FileWriteTool;", "", "<init>", "()V", "NAME", "", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "argsJson", "sessionId", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileWriteTool {
    public static final int $stable = 0;
    public static final FileWriteTool INSTANCE = new FileWriteTool();
    public static final String NAME = "file_write";

    private FileWriteTool() {
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(NAME, "Write content to a file on the Linux filesystem. Faster than shell_execute for writing files. Creates the file if it doesn't exist. Use append mode to add to existing files.\n\nIMPORTANT for large files (roughly >8KB): do NOT emit it as one call. Every byte of `content` is generated and streamed as tool arguments, so one huge call is slow and frequently dies mid-request. Instead either (a) write the first chunk, then extend it with further calls using append: true, or (b) when the content is repetitive or computable (SVG charts, generated tables, boilerplate), write a short script and run it with shell_execute — generating 2KB of code that emits 100KB beats transcribing 100KB.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary of what this tool call does, shown to the user (e.g. 'Create Python statistics script', 'Write configuration file'). Use the same language as the user.", null, null, 12, null)), TuplesKt.to("path", new AgentToolParam("string", "Absolute Linux path to write (e.g. /root/test.txt)", null, null, 12, null)), TuplesKt.to("content", new AgentToolParam("string", "The text content to write to the file. For large content prefer several appending calls over one huge one — see the tool description.", null, null, 12, null)), TuplesKt.to("append", new AgentToolParam("boolean", "If true, append to existing file instead of overwriting (default: false)", null, null, 12, null)), TuplesKt.to("create_dirs", new AgentToolParam("boolean", "If true, create parent directories if they don't exist (default: false)", null, null, 12, null))), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path", "content"}), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path", "content", "append", "create_dirs"}));
    }

    public final ToolExecutionResult execute(String argsJson, String sessionId, Context context) {
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject args = new JSONObject(argsJson);
            String path = args.optString("path", "");
            final String content = args.optString("content", "");
            boolean z = false;
            final boolean append = args.optBoolean("append", false);
            final boolean createDirs = args.optBoolean("create_dirs", false);
            String toolTitle = args.optString(DshToolRegistry.TITLE, NAME);
            Intrinsics.checkNotNull(path);
            if (StringsKt.isBlank(path)) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: 'path' is required", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            ContextOffload contextOffload = ContextOffload.INSTANCE;
            Intrinsics.checkNotNull(content);
            if (contextOffload.isOffloadPlaceholder(content)) {
                AppLogger.INSTANCE.warning("FileWrite", "REFUSED offload-placeholder write path=" + path + " bytes=" + content.length());
                String strPlaceholderWriteRefusal = ContextOffload.INSTANCE.placeholderWriteRefusal("content", path);
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(strPlaceholderWriteRefusal, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            if (PRootKernel.INSTANCE.isLinuxPathUnderReadOnlyMount(path)) {
                String str = "Error: " + path + " is inside a read-only mounted folder and cannot be modified. Toggle writability in Settings → Mount External Folders if this is a mistake.";
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            final File file = PRootKernel.INSTANCE.resolveSessionHostPath(sessionId, path, context);
            if (file == null) {
                String str2 = "Error: Cannot resolve path: " + path;
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str2, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            try {
                Intrinsics.checkNotNullExpressionValue(content.getBytes(Charsets.UTF_8), "getBytes(...)");
                try {
                    FileToolIO.run$default(FileToolIO.INSTANCE, "Writing " + path, true, 0L, new Function0() { // from class: com.openminis.app.tools.FileWriteTool$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileWriteTool.execute$lambda$0(file, createDirs, append, content);
                        }
                    }, 4, null);
                    long bytes = file.length();
                    if (StringsKt.startsWith$default(path, "/var/minis/mounts/", false, 2, (Object) null)) {
                        if (file.exists() && file.length() == bytes) {
                            z = true;
                        }
                        boolean landed = z;
                        AppLogger.INSTANCE.info("FileWrite", "mount write path=" + path + " host=" + file.getAbsolutePath() + " bytes=" + bytes + " exists=" + file.exists() + " landedOk=" + landed);
                        if (!landed) {
                            AppLogger.INSTANCE.warning("FileWrite", "mount write to " + path + " reported success but did NOT persist to " + file.getAbsolutePath() + " — likely missing WRITE_EXTERNAL_STORAGE / shadowed FUSE view on this device");
                        }
                    }
                    String str3 = "Wrote to " + path + " (" + bytes + " bytes)";
                    Intrinsics.checkNotNull(toolTitle);
                    return new ToolExecutionResult(str3, true, null, null, toolTitle, null, null, null, false, 492, null);
                } catch (FileToolIO.TimedOut e) {
                    String str4 = "Error: " + e.getMessage();
                    Intrinsics.checkNotNull(toolTitle);
                    return new ToolExecutionResult(str4, false, null, null, toolTitle, null, null, null, true, 236, null);
                }
            } catch (Exception e2) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: Content is not valid UTF-8", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
        } catch (Exception e3) {
            return new ToolExecutionResult("Error writing file: " + e3.getMessage(), false, null, null, null, null, null, null, false, TarConstants.XSTAR_MAGIC_OFFSET, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$0(File $file, boolean $createDirs, boolean $append, String $content) {
        File parent = $file.getParentFile();
        if (parent != null && ($createDirs || !parent.exists())) {
            parent.mkdirs();
        }
        if ($append) {
            Intrinsics.checkNotNull($content);
            FilesKt.appendText$default($file, $content, null, 2, null);
        } else {
            Intrinsics.checkNotNull($content);
            FilesKt.writeText$default($file, $content, null, 2, null);
        }
        return Unit.INSTANCE;
    }
}
