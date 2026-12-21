package com.openminis.app.data;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ContextOffload.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J8\u0010\u0014\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005J.\u0010\u0018\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u001e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005J\u001e\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u0010\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/openminis/app/data/ContextOffload;", "", "<init>", "()V", "LINUX_OFFLOADS_DIR", "", "OFFLOADED_PREFIX", "SYSTEM_NOTICE_TAG", "LEGACY_SYSTEM_NOTICE_TAG", "SYSTEM_REMINDER_OPEN", "toolsDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "sessionId", "ensureToolsDir", "shortToolId", "toolId", "sanitize", HintConstants.AUTOFILL_HINT_NAME, "offloadContent", "content", "toolName", "ext", "offloadImage", "bytes", "", "mimeType", "stub", "approxTokens", "", "byteCount", "linuxPath", "prunedArgumentNotice", "isOffloadPlaceholder", "", "value", "placeholderWriteRefusal", "field", "path", "offloadReadbackPath", "TAG", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextOffload {
    public static final int $stable = 0;
    public static final ContextOffload INSTANCE = new ContextOffload();
    public static final String LEGACY_SYSTEM_NOTICE_TAG = "[Minis System Notice]";
    public static final String LINUX_OFFLOADS_DIR = "/var/minis/offloads";
    public static final String OFFLOADED_PREFIX = "[CONTEXT OFFLOADED]";
    public static final String SYSTEM_NOTICE_TAG = "[Omega System Notice]";
    public static final String SYSTEM_REMINDER_OPEN = "<system-reminder>";
    private static final String TAG = "ContextOffload";

    private ContextOffload() {
    }

    public final File toolsDir(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new File(context.getFilesDir(), "minis-sessions/" + sessionId + "/offloads/tools");
    }

    private final File ensureToolsDir(Context context, String sessionId) {
        File dir = toolsDir(context, sessionId);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    private final String shortToolId(String toolId) {
        return toolId.length() <= 12 ? toolId : StringsKt.takeLast(toolId, 12);
    }

    private final String sanitize(String name) {
        String str = name;
        if (str.length() == 0) {
            str = "tool";
        }
        return StringsKt.replace$default(str, IOUtils.DIR_SEPARATOR_UNIX, '_', false, 4, (Object) null);
    }

    public static /* synthetic */ String offloadContent$default(ContextOffload contextOffload, Context context, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        String str6;
        if ((i & 32) == 0) {
            str6 = str5;
        } else {
            str6 = "txt";
        }
        return contextOffload.offloadContent(context, str, str2, str3, str4, str6);
    }

    public final String offloadContent(Context context, String sessionId, String content, String toolId, String toolName, String ext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(toolId, "toolId");
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(ext, "ext");
        File dir = ensureToolsDir(context, sessionId);
        String fileName = sanitize(toolName) + "_" + shortToolId(toolId) + "." + ext;
        File file = new File(dir, fileName);
        try {
            FilesKt.writeText$default(file, content, null, 2, null);
            return "/var/minis/offloads/tools/" + fileName;
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "offloadContent failed: " + e.getMessage());
            return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public final String offloadImage(Context context, String sessionId, byte[] bytes, String toolId, String mimeType) {
        String ext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(toolId, "toolId");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        switch (mimeType) {
            case "image/jpeg":
                ext = "jpg";
                break;
            case "image/webp":
                ext = "webp";
                break;
            case "image/gif":
                ext = "gif";
                break;
            case "image/png":
                ext = "png";
                break;
            default:
                ext = "bin";
                break;
        }
        File dir = ensureToolsDir(context, sessionId);
        String fileName = "image_" + shortToolId(toolId) + "." + ext;
        File file = new File(dir, fileName);
        try {
            FilesKt.writeBytes(file, bytes);
            return "/var/minis/offloads/tools/" + fileName;
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "offloadImage failed: " + e.getMessage());
            return "";
        }
    }

    public final String stub(int approxTokens, int byteCount, String linuxPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        return "[CONTEXT OFFLOADED] Content (~" + approxTokens + " tokens, " + byteCount + " bytes) saved to: " + linuxPath + "\nUse file_read tool to retrieve if needed.";
    }

    public final String prunedArgumentNotice(int approxTokens, int byteCount, String linuxPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        return "<system-reminder>\n[Omega System Notice] The original content (~" + approxTokens + " tokens, " + byteCount + " bytes) of this tool argument has been pruned to save context and offloaded to: " + linuxPath + "\n\nCRITICAL: This is a placeholder notice, NOT actual file content. NEVER pass this placeholder or reuse it in subsequent file_write or file_edit calls. If you need the original content, call file_read on the offloaded path first.\n</system-reminder>";
    }

    public final boolean isOffloadPlaceholder(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String trimmed = StringsKt.trimStart((CharSequence) value).toString();
        if (StringsKt.startsWith$default(trimmed, SYSTEM_REMINDER_OPEN, false, 2, (Object) null) && (StringsKt.contains$default((CharSequence) trimmed, (CharSequence) SYSTEM_NOTICE_TAG, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) trimmed, (CharSequence) LEGACY_SYSTEM_NOTICE_TAG, false, 2, (Object) null))) {
            return true;
        }
        return StringsKt.startsWith$default(trimmed, OFFLOADED_PREFIX, false, 2, (Object) null);
    }

    public final String placeholderWriteRefusal(String field, String path) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(path, "path");
        return "Error: '" + field + "' is an offload placeholder, not real content — the original text was moved out of context to free tokens and only this reference remains in the conversation. Nothing was written to " + path + "; the file is unchanged. Use file_read on the path named inside the placeholder to recover the real content, then re-issue this write with it.";
    }

    public final String offloadReadbackPath(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!StringsKt.startsWith$default(content, "[", false, 2, (Object) null)) {
            return null;
        }
        int close = StringsKt.indexOf$default((CharSequence) content, AbstractJsonLexerKt.END_LIST, 0, false, 6, (Object) null);
        if (close <= 1) {
            return null;
        }
        String header = content.substring(1, close);
        Intrinsics.checkNotNullExpressionValue(header, "substring(...)");
        String path = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(header, '|', (String) null, 2, (Object) null)).toString();
        if (path.length() == 0) {
            return null;
        }
        if (Intrinsics.areEqual(path, LINUX_OFFLOADS_DIR) || StringsKt.startsWith$default(path, "/var/minis/offloads/", false, 2, (Object) null)) {
            return path;
        }
        return null;
    }
}
