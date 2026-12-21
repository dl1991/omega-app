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
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: FileEditTool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ=\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/tools/FileEditTool;", "", "<init>", "()V", "NAME", "", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "argsJson", "sessionId", "context", "Landroid/content/Context;", "edit", "file", "Ljava/io/File;", "path", "oldString", "newString", "replaceAll", "", "toolTitle", "edit$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileEditTool {
    public static final int $stable = 0;
    public static final FileEditTool INSTANCE = new FileEditTool();
    public static final String NAME = "file_edit";

    private FileEditTool() {
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(NAME, "Make targeted edits to an existing file using exact string replacement. ALWAYS use file_read first to see the current file contents before editing. Prefer file_edit over file_write when modifying existing files — only the changed part needs to be specified. The old_string must match exactly one location in the file (including whitespace/indentation), unless replace_all is true.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary of what this tool call does, shown to the user (e.g. 'Fix typo in Python script', 'Update config value'). Use the same language as the user.", null, null, 12, null)), TuplesKt.to("path", new AgentToolParam("string", "Absolute Linux path to the file to edit (e.g. /root/script.py)", null, null, 12, null)), TuplesKt.to("old_string", new AgentToolParam("string", "The exact text to find in the file. Must match precisely including whitespace and indentation. Must be unique in the file unless replace_all is true.", null, null, 12, null)), TuplesKt.to("new_string", new AgentToolParam("string", "The replacement text. Use empty string to delete old_string.", null, null, 12, null)), TuplesKt.to("replace_all", new AgentToolParam("boolean", "If true, replace ALL occurrences of old_string (default: false)", null, null, 12, null))), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path", "old_string", "new_string"}), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path", "old_string", "new_string", "replace_all"}));
    }

    public final ToolExecutionResult execute(String argsJson, String sessionId, Context context) {
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject args = new JSONObject(argsJson);
            final String path = args.optString("path", "");
            final String oldString = args.optString("old_string", "");
            final String newString = args.optString("new_string", "");
            final boolean replaceAll = args.optBoolean("replace_all", false);
            final String toolTitle = args.optString(DshToolRegistry.TITLE, NAME);
            Intrinsics.checkNotNull(path);
            if (StringsKt.isBlank(path)) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: 'path' is required", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            Intrinsics.checkNotNull(oldString);
            if (oldString.length() == 0) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: 'old_string' is required and cannot be empty", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            ContextOffload contextOffload = ContextOffload.INSTANCE;
            Intrinsics.checkNotNull(newString);
            if (contextOffload.isOffloadPlaceholder(newString)) {
                AppLogger.INSTANCE.warning("FileEdit", "REFUSED offload-placeholder edit path=" + path + " bytes=" + newString.length());
                String strPlaceholderWriteRefusal = ContextOffload.INSTANCE.placeholderWriteRefusal("new_string", path);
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
            if (!file.exists()) {
                String str3 = "Error: File not found: " + path;
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str3, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            try {
                return (ToolExecutionResult) FileToolIO.run$default(FileToolIO.INSTANCE, "Editing " + path, true, 0L, new Function0() { // from class: com.openminis.app.tools.FileEditTool$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileEditTool.execute$lambda$0(file, path, oldString, newString, replaceAll, toolTitle);
                    }
                }, 4, null);
            } catch (FileToolIO.OutOfMemory e) {
                String str4 = "Error: " + e.getMessage() + " Use the shell (e.g. sed or a script) for large files.";
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str4, false, null, null, toolTitle, null, null, null, false, 492, null);
            } catch (FileToolIO.TimedOut e2) {
                String str5 = "Error: " + e2.getMessage();
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str5, false, null, null, toolTitle, null, null, null, true, 236, null);
            }
        } catch (Exception e3) {
            return new ToolExecutionResult("Error editing file: " + e3.getMessage(), false, null, null, null, null, null, null, false, TarConstants.XSTAR_MAGIC_OFFSET, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecutionResult execute$lambda$0(File $file, String $path, String $oldString, String $newString, boolean $replaceAll, String $toolTitle) {
        FileEditTool fileEditTool = INSTANCE;
        Intrinsics.checkNotNull($path);
        Intrinsics.checkNotNull($oldString);
        Intrinsics.checkNotNull($newString);
        Intrinsics.checkNotNull($toolTitle);
        return fileEditTool.edit$app_githubDebug($file, $path, $oldString, $newString, $replaceAll, $toolTitle);
    }

    public final ToolExecutionResult edit$app_githubDebug(File file, String path, String oldString, String newString, boolean replaceAll, String toolTitle) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(oldString, "oldString");
        Intrinsics.checkNotNullParameter(newString, "newString");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        long size = file.length();
        if (size > FileToolIO.MAX_EDIT_BYTES) {
            return new ToolExecutionResult("Error: " + path + " is " + size + " bytes; file_edit handles files up to 8388608 bytes. Use the shell (e.g. sed or a script) for larger files.", false, null, null, toolTitle, null, null, null, false, 492, null);
        }
        String content = FilesKt.readText$default(file, null, 1, null);
        int count = 0;
        int searchFrom = 0;
        while (true) {
            long size2 = size;
            int idx = StringsKt.indexOf$default((CharSequence) content, oldString, searchFrom, false, 4, (Object) null);
            if (idx < 0) {
                break;
            }
            count++;
            searchFrom = idx + oldString.length();
            size = size2;
        }
        if (count == 0) {
            return new ToolExecutionResult("Error: old_string not found in " + path, false, null, null, toolTitle, null, null, null, false, 492, null);
        }
        int count2 = count;
        if (count2 > 1 && !replaceAll) {
            return new ToolExecutionResult("Error: old_string found " + count2 + " times in " + path + ". Use replace_all=true to replace all occurrences, or provide a more specific old_string that matches exactly once.", false, null, null, toolTitle, null, null, null, false, 492, null);
        }
        String newContent = replaceAll ? StringsKt.replace$default(content, oldString, newString, false, 4, (Object) null) : StringsKt.replaceFirst$default(content, oldString, newString, false, 4, (Object) null);
        FilesKt.writeText$default(file, newContent, null, 2, null);
        int replacements = replaceAll ? count2 : 1;
        return new ToolExecutionResult("Edited " + path + " (" + replacements + " replacement(s), " + newContent.length() + " bytes)", true, null, null, toolTitle, null, null, null, false, 492, null);
    }
}
