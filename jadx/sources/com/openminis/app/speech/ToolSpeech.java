package com.openminis.app.speech;

import androidx.autofill.HintConstants;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.tools.FileEditTool;
import com.openminis.app.tools.FileReadTool;
import com.openminis.app.tools.FileWriteTool;
import com.openminis.app.tools.ReadImageTool;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolSpeech.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tJ\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/speech/ToolSpeech;", "", "<init>", "()V", "DETAIL_MAX", "", "HAN", "Lkotlin/text/Regex;", "announcement", "", HintConstants.AUTOFILL_HINT_NAME, "argsJson", ChatSearchUnits.TITLE, "parseArgs", "Lorg/json/JSONObject;", "clip", "s", "fileName", "path", "zh", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolSpeech {
    private static final int DETAIL_MAX = 40;
    public static final ToolSpeech INSTANCE = new ToolSpeech();
    private static final Regex HAN = new Regex("\\p{IsHan}");
    public static final int $stable = 8;

    private ToolSpeech() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String announcement(String name, String argsJson, String title) {
        StringBuilder sb;
        String str;
        String d;
        String d2;
        String d3;
        String d4;
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject args = parseArgs(argsJson);
        boolean zh = title != null ? HAN.containsMatchIn(title) : false;
        String detail = clip(title);
        String str2 = "";
        switch (name.hashCode()) {
            case -2146983076:
                if (name.equals(FileWriteTool.NAME)) {
                    if (detail == null) {
                        d = fileName(args != null ? args.optString("path") : null, zh);
                    } else {
                        d = detail;
                    }
                    return zh ? "正在写入文件:" + d : "Writing file: " + d;
                }
                break;
            case -1316733203:
                if (name.equals(FileEditTool.NAME)) {
                    if (detail == null) {
                        d2 = fileName(args != null ? args.optString("path") : null, zh);
                    } else {
                        d2 = detail;
                    }
                    return zh ? "正在编辑文件:" + d2 : "Editing file: " + d2;
                }
                break;
            case -1316345223:
                if (name.equals(FileReadTool.NAME)) {
                    if (detail == null) {
                        d3 = fileName(args != null ? args.optString("path") : null, zh);
                    } else {
                        d3 = detail;
                    }
                    return zh ? "正在读取文件:" + d3 : "Reading file: " + d3;
                }
                break;
            case -774747152:
                if (name.equals(BrowserUseTool.NAME)) {
                    if (detail == null) {
                        String strClip = clip(args != null ? args.optString("action") : null);
                        if (strClip != null) {
                            str2 = strClip;
                        }
                    } else {
                        str2 = detail;
                    }
                    String d5 = str2;
                    return zh ? "正在操作浏览器:" + d5 : "Using browser: " + d5;
                }
                break;
            case -586888090:
                if (name.equals(PrefilledToolCall.SHELL_TOOL)) {
                    if (detail == null) {
                        String strClip2 = clip(args != null ? args.optString(DshToolRegistry.COMMAND_TOOL) : null);
                        if (strClip2 != null) {
                            str2 = strClip2;
                        }
                    } else {
                        str2 = detail;
                    }
                    String d6 = str2;
                    return zh ? "正在执行脚本:" + d6 : "Executing script: " + d6;
                }
                break;
            case -166961806:
                if (name.equals(ReadImageTool.NAME)) {
                    if (detail == null) {
                        d4 = fileName(args != null ? args.optString("path") : null, zh);
                    } else {
                        d4 = detail;
                    }
                    return zh ? "正在读取图片:" + d4 : "Reading image: " + d4;
                }
                break;
        }
        String d7 = detail == null ? name : detail;
        if (zh) {
            sb = new StringBuilder();
            str = "正在执行:";
        } else {
            sb = new StringBuilder();
            str = "Running: ";
        }
        return sb.append(str).append(d7).toString();
    }

    private final JSONObject parseArgs(String argsJson) {
        Object objM13175constructorimpl;
        String str = argsJson;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ToolSpeech toolSpeech = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(argsJson));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JSONObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final String clip(String s) {
        String it;
        if (s != null && (it = StringsKt.trim((CharSequence) s).toString()) != null) {
            if (!((it.length() > 0) && !Intrinsics.areEqual(it, AbstractJsonLexerKt.NULL))) {
                it = null;
            }
            if (it != null) {
                String t = it;
                return t.length() > 40 ? StringsKt.take(t, 40) + ToolTextTail.ELLIPSIS : t;
            }
        }
        return null;
    }

    private final String fileName(String path, boolean zh) {
        String p;
        if (path != null && (p = StringsKt.trim((CharSequence) path).toString()) != null) {
            if (!((p.length() > 0) && !Intrinsics.areEqual(p, AbstractJsonLexerKt.NULL))) {
                p = null;
            }
            if (p != null) {
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.trimEnd(p, IOUtils.DIR_SEPARATOR_UNIX), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                if (strSubstringAfterLast$default.length() == 0) {
                    strSubstringAfterLast$default = p;
                }
                return strSubstringAfterLast$default;
            }
        }
        return zh ? "文件" : "a file";
    }
}
