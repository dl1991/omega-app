package com.openminis.app.tools;

import android.content.Context;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: FileReadTool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJI\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/tools/FileReadTool;", "", "<init>", "()V", "NAME", "", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "argsJson", "sessionId", "context", "Landroid/content/Context;", "read", "file", "Ljava/io/File;", "path", "offset", "", "requestedLines", "maxLength", "direction", "toolTitle", "read$app_githubDebug", "(Ljava/io/File;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)Lcom/openminis/app/tools/ToolExecutionResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileReadTool {
    public static final int $stable = 0;
    public static final FileReadTool INSTANCE = new FileReadTool();
    public static final String NAME = "file_read";

    private FileReadTool() {
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(NAME, "Read a file from the Linux filesystem. Faster than shell_execute for reading files — no shell overhead. Returns file content with metadata. Rejects binary files.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary of what this tool call does, shown to the user (e.g. 'Read Python script contents', 'Check system configuration file'). Use the same language as the user.", null, null, 12, null)), TuplesKt.to("path", new AgentToolParam("string", "Absolute Linux path to read (e.g. /var/minis/workspace/data.csv)", null, null, 12, null)), TuplesKt.to("offset", new AgentToolParam("integer", "1-based line number to start reading from (default: 1). Ignored when direction is 'tail'. If a previous read was truncated, its header ends with next_offset=N — pass that as offset to continue from where it stopped.", null, null, 12, null)), TuplesKt.to("lines", new AgentToolParam("integer", "Maximum number of lines to return (default: all lines up to max_length)", null, null, 12, null)), TuplesKt.to("max_length", new AgentToolParam("integer", "Maximum character length of returned content (default: 15000)", null, null, 12, null)), TuplesKt.to("direction", new AgentToolParam("string", "Read direction: 'head' (from start, default) or 'tail' (from end of file)", null, null, 12, null))), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path"}), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "path", "offset", "lines", "direction", "max_length"}));
    }

    public final ToolExecutionResult execute(String argsJson, String sessionId, Context context) {
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject args = new JSONObject(argsJson);
            final String path = args.optString("path", "");
            final String toolTitle = args.optString(DshToolRegistry.TITLE, NAME);
            final int offset = RangesKt.coerceAtLeast(args.optInt("offset", 1), 1);
            final int maxLength = RangesKt.coerceAtMost(args.optInt("max_length", PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD), 80000);
            final String direction = args.optString("direction", "head");
            Intrinsics.checkNotNull(path);
            if (StringsKt.isBlank(path)) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: 'path' is required", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            final File file = PRootKernel.INSTANCE.resolveSessionHostPath(sessionId, path, context);
            if (file == null) {
                String str = "Error: Cannot resolve path: " + path;
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            if (!file.exists()) {
                String str2 = "Error: File not found: " + path;
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str2, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            if (file.isDirectory()) {
                String str3 = "Error: Path is a directory: " + path;
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult(str3, false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            final Integer requestedLines = args.has("lines") ? Integer.valueOf(args.optInt("lines")) : null;
            if (requestedLines != null && requestedLines.intValue() < 0) {
                Intrinsics.checkNotNull(toolTitle);
                return new ToolExecutionResult("Error: 'lines' must not be negative", false, null, null, toolTitle, null, null, null, false, 492, null);
            }
            try {
                try {
                    return (ToolExecutionResult) FileToolIO.run$default(FileToolIO.INSTANCE, "Reading " + path, false, 0L, new Function0() { // from class: com.openminis.app.tools.FileReadTool$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FileReadTool.execute$lambda$0(file, path, offset, requestedLines, maxLength, direction, toolTitle);
                        }
                    }, 6, null);
                } catch (FileToolIO.OutOfMemory e) {
                    e = e;
                    String str4 = "Error: " + e.getMessage() + " Read a smaller range with offset/lines or direction='tail', or use the shell (head / tail / grep).";
                    Intrinsics.checkNotNull(toolTitle);
                    return new ToolExecutionResult(str4, false, null, null, toolTitle, null, null, null, false, 492, null);
                } catch (FileToolIO.TimedOut e2) {
                    e = e2;
                    String str5 = "Error: " + e.getMessage();
                    Intrinsics.checkNotNull(toolTitle);
                    return new ToolExecutionResult(str5, false, null, null, toolTitle, null, null, null, true, 236, null);
                }
            } catch (FileToolIO.OutOfMemory e3) {
                e = e3;
            } catch (FileToolIO.TimedOut e4) {
                e = e4;
            }
        } catch (Exception e5) {
            return new ToolExecutionResult("Error reading file: " + e5.getMessage(), false, null, null, null, null, null, null, false, TarConstants.XSTAR_MAGIC_OFFSET, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecutionResult execute$lambda$0(File $file, String $path, int $offset, Integer $requestedLines, int $maxLength, String $direction, String $toolTitle) {
        FileReadTool fileReadTool = INSTANCE;
        Intrinsics.checkNotNull($path);
        Intrinsics.checkNotNull($direction);
        Intrinsics.checkNotNull($toolTitle);
        return fileReadTool.read$app_githubDebug($file, $path, $offset, $requestedLines, $maxLength, $direction, $toolTitle);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0157  */
    /* JADX WARN: Code duplicated, block: B:51:0x0167  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176 A[EDGE_INSN: B:97:0x0176->B:56:0x0176 BREAK  A[LOOP:0: B:47:0x014f->B:55:0x016f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x016f A[SYNTHETIC] */
    public final ToolExecutionResult read$app_githubDebug(File file, String path, int offset, Integer requestedLines, int maxLength, String direction, String toolTitle) {
        Throwable th;
        boolean isBinary;
        int effectiveStart;
        int effectiveEnd;
        Integer nextOffset;
        boolean wasTruncated;
        int i;
        char c;
        boolean isBinary2;
        CharSequence $this$count$iv;
        int count$iv;
        int i2;
        int selectedCount;
        char element$iv;
        char it;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        long size = file.length();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream input = fileInputStream;
            byte[] buf = new byte[(int) Math.min(8192L, size)];
            int read = input.read(buf);
            if (read > 0) {
                try {
                    Iterable $this$any$iv = ArraysKt.take(buf, read);
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it2 = $this$any$iv.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                isBinary = false;
                                break;
                            }
                            Object element$iv2 = it2.next();
                            byte it3 = ((Number) element$iv2).byteValue();
                            byte it4 = it3 == 0 ? (byte) 1 : (byte) 0;
                            if (it4 != 0) {
                                isBinary = true;
                                break;
                            }
                        }
                    } else {
                        isBinary = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th3;
                    }
                }
            } else {
                isBinary = false;
            }
            CloseableKt.closeFinally(fileInputStream, null);
            if (isBinary) {
                return new ToolExecutionResult("[" + path + " | " + size + " bytes | binary file — cannot display contents]", true, null, null, toolTitle, null, null, null, false, 492, null);
            }
            FileToolIO.LineWindow window = FileToolIO.INSTANCE.scanLines(file, Intrinsics.areEqual(direction, "tail"), offset, requestedLines, maxLength);
            int totalLines = window.getTotalLines();
            int selectedCount2 = window.getSelectedCount();
            int showStart = Intrinsics.areEqual(direction, "tail") ? (totalLines - selectedCount2) + 1 : offset;
            int showEnd = (showStart + selectedCount2) - 1;
            String content = window.getContent();
            int effectiveStart2 = showStart;
            if (content.length() <= maxLength) {
                effectiveStart = effectiveStart2;
                effectiveEnd = showEnd;
                nextOffset = null;
                wasTruncated = false;
            } else if (Intrinsics.areEqual(direction, "tail")) {
                content = StringsKt.takeLast(content, maxLength);
                int firstNewline = StringsKt.indexOf$default((CharSequence) content, '\n', 0, false, 6, (Object) null);
                if (firstNewline >= 0) {
                    c = 1;
                    isBinary2 = firstNewline < content.length() + (-1);
                    if (isBinary2) {
                        String strSubstring = content.substring(firstNewline + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        content = strSubstring;
                    }
                    $this$count$iv = content;
                    count$iv = 0;
                    i2 = 0;
                    while (true) {
                        selectedCount = selectedCount2;
                        if (i2 < $this$count$iv.length()) {
                            break;
                        }
                        element$iv = $this$count$iv.charAt(i2);
                        CharSequence $this$count$iv2 = $this$count$iv;
                        if (element$iv == '\n') {
                            it = c;
                        } else {
                            it = 0;
                        }
                        if (it != 0) {
                            count$iv++;
                        }
                        i2++;
                        selectedCount2 = selectedCount;
                        $this$count$iv = $this$count$iv2;
                    }
                    effectiveStart = showEnd - count$iv;
                    effectiveEnd = showEnd;
                    nextOffset = null;
                    wasTruncated = true;
                } else {
                    c = 1;
                }
                if (isBinary2) {
                    String strSubstring2 = content.substring(firstNewline + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    content = strSubstring2;
                }
                $this$count$iv = content;
                count$iv = 0;
                i2 = 0;
                while (true) {
                    selectedCount = selectedCount2;
                    if (i2 < $this$count$iv.length()) {
                        break;
                        break;
                    }
                    element$iv = $this$count$iv.charAt(i2);
                    CharSequence $this$count$iv3 = $this$count$iv;
                    if (element$iv == '\n') {
                        it = c;
                    } else {
                        it = 0;
                    }
                    if (it != 0) {
                        count$iv++;
                    }
                    i2++;
                    selectedCount2 = selectedCount;
                    $this$count$iv = $this$count$iv3;
                }
                effectiveStart = showEnd - count$iv;
                effectiveEnd = showEnd;
                nextOffset = null;
                wasTruncated = true;
            } else {
                String content2 = StringsKt.take(content, maxLength);
                int lastNewline = StringsKt.lastIndexOf$default((CharSequence) content2, '\n', 0, false, 6, (Object) null);
                if (lastNewline > 0) {
                    i = 0;
                    content = content2.substring(0, lastNewline);
                    Intrinsics.checkNotNullExpressionValue(content, "substring(...)");
                } else {
                    i = 0;
                    content = content2;
                }
                CharSequence $this$count$iv4 = content;
                int count$iv2 = 0;
                while (true) {
                    int lastNewline2 = lastNewline;
                    if (i >= $this$count$iv4.length()) {
                        break;
                    }
                    char element$iv3 = $this$count$iv4.charAt(i);
                    CharSequence $this$count$iv5 = $this$count$iv4;
                    char it5 = element$iv3 == '\n' ? (char) 1 : (char) 0;
                    if (it5 != 0) {
                        count$iv2++;
                    }
                    i++;
                    lastNewline = lastNewline2;
                    $this$count$iv4 = $this$count$iv5;
                }
                int effectiveEnd2 = showStart + count$iv2;
                Integer nextOffset2 = effectiveEnd2 < totalLines ? Integer.valueOf(effectiveEnd2 + 1) : null;
                effectiveEnd = effectiveEnd2;
                effectiveStart = effectiveStart2;
                nextOffset = nextOffset2;
                wasTruncated = true;
            }
            String header = "[" + path + " | " + size + " bytes | " + totalLines + " lines | showing " + effectiveStart + "-" + effectiveEnd + " of " + totalLines;
            if (wasTruncated) {
                header = (header + " | truncated at " + maxLength + " chars") + (nextOffset != null ? ", next_offset=" + nextOffset : ", retry with a smaller lines value");
            }
            return new ToolExecutionResult((header + "]") + StringUtils.LF + content, true, null, null, toolTitle, null, null, null, false, 492, null);
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
