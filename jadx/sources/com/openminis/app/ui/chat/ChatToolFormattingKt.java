package com.openminis.app.ui.chat;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.NoteAddKt;
import androidx.compose.material.icons.filled.BrushKt;
import androidx.compose.material.icons.filled.BuildKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.EditNoteKt;
import androidx.compose.material.icons.filled.ImageKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.TerminalKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.mibot.core.oauth.OpenRouterAuth;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.userask.UserAskPromptText;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.tools.FileEditTool;
import com.openminis.app.tools.FileReadTool;
import com.openminis.app.tools.FileWriteTool;
import com.openminis.app.tools.ImageGenerateTool;
import com.openminis.app.tools.ReadImageTool;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ChatToolFormatting.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\u0010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005H\u0000\u001a\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0001\u001a\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0001\u001a\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u001a"}, d2 = {"stepTimestampFormatter", "Ljava/text/SimpleDateFormat;", "getStepTimestampFormatter", "()Ljava/text/SimpleDateFormat;", "formatStepTimestamp", "", "epochMs", "", "formatStepDuration", "seconds", "stillRunning", "", "toolAccentColor", "Landroidx/compose/ui/graphics/Color;", "toolName", "(Ljava/lang/String;)J", "toolIconFor", "Landroidx/compose/ui/graphics/vector/ImageVector;", "toolIconResFor", "", "toolAccentColorInt", "friendlyToolTitleFor", "toolDisplayName", "toolTitleLabel", "formatToolDuration", "ms", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatToolFormattingKt {
    private static final SimpleDateFormat stepTimestampFormatter = new SimpleDateFormat("HH:mm:ss", Locale.US);

    public static final SimpleDateFormat getStepTimestampFormatter() {
        return stepTimestampFormatter;
    }

    public static final String formatStepTimestamp(long epochMs) {
        String str = stepTimestampFormatter.format(new Date(epochMs));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String formatStepDuration(long seconds, boolean stillRunning) {
        String base;
        long safe = RangesKt.coerceAtLeast(seconds, 0L);
        if (safe < 60) {
            base = safe + "s";
        } else if (safe < 3600) {
            long m = safe / 60;
            long s = safe % 60;
            base = s == 0 ? m + "m" : m + "m" + s + "s";
        } else {
            long h = safe / 3600;
            long m2 = (safe % 3600) / 60;
            base = (m2 == 0 ? new StringBuilder().append(h).append("h") : new StringBuilder().append(h).append("h").append(m2).append("m")).toString();
        }
        return stillRunning ? base + ToolTextTail.ELLIPSIS : base;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (r2.equals("subagent_task") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r2.equals("memory_write") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r2.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return androidx.compose.ui.graphics.ColorKt.Color(4294913365L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return com.openminis.app.ui.chat.HelperUiKt.getHelperAccentStatic();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r2.equals("memory_get") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r2.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_STATUS_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long toolAccentColor(String toolName) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        switch (toolName.hashCode()) {
            case -2146983076:
                if (toolName.equals(FileWriteTool.NAME)) {
                    return OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case -1316733203:
                if (toolName.equals(FileEditTool.NAME)) {
                    return OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case -1316345223:
                if (toolName.equals(FileReadTool.NAME)) {
                    return OmegaTokens.INSTANCE.m9410getAccent20d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case -774747152:
                if (toolName.equals(BrowserUseTool.NAME)) {
                    return OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case -698616871:
                if (toolName.equals(ImageGenerateTool.NAME)) {
                    return OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case -586888090:
                if (toolName.equals(PrefilledToolCall.SHELL_TOOL)) {
                    return OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case -166961806:
                if (toolName.equals(ReadImageTool.NAME)) {
                    return OmegaTokens.INSTANCE.m9410getAccent20d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case 330415103:
                break;
            case 1019277555:
                if (toolName.equals("web_search")) {
                    return OmegaTokens.INSTANCE.m9410getAccent20d7_KjU();
                }
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            case 1036383009:
                break;
            case 1646048447:
                break;
            case 1727728236:
                break;
            case 1985418008:
                break;
            default:
                return OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (r1.equals("subagent_task") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r1.equals("memory_write") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return androidx.compose.material.icons.filled.PsychologyKt.getPsychology(androidx.compose.material.icons.Icons.INSTANCE.getDefault());
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return androidx.compose.material.icons.filled.GroupsKt.getGroups(androidx.compose.material.icons.Icons.INSTANCE.getDefault());
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r1.equals("memory_get") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_STATUS_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImageVector toolIconFor(String toolName) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        switch (toolName.hashCode()) {
            case -2146983076:
                if (toolName.equals(FileWriteTool.NAME)) {
                    return NoteAddKt.getNoteAdd(Icons.AutoMirrored.Filled.INSTANCE);
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case -1316733203:
                if (toolName.equals(FileEditTool.NAME)) {
                    return EditNoteKt.getEditNote(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case -1316345223:
                if (toolName.equals(FileReadTool.NAME)) {
                    return DescriptionKt.getDescription(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case -774747152:
                if (toolName.equals(BrowserUseTool.NAME)) {
                    return LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case -698616871:
                if (toolName.equals(ImageGenerateTool.NAME)) {
                    return BrushKt.getBrush(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case -586888090:
                if (toolName.equals(PrefilledToolCall.SHELL_TOOL)) {
                    return TerminalKt.getTerminal(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case -166961806:
                if (toolName.equals(ReadImageTool.NAME)) {
                    return ImageKt.getImage(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case 330415103:
                break;
            case 1019277555:
                if (toolName.equals("web_search")) {
                    return SearchKt.getSearch(Icons.INSTANCE.getDefault());
                }
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
            case 1036383009:
                break;
            case 1646048447:
                break;
            case 1727728236:
                break;
            case 1985418008:
                break;
            default:
                return BuildKt.getBuild(Icons.INSTANCE.getDefault());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_STATUS_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r1.equals("subagent_task") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r1.equals("memory_write") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (r1.equals(com.openminis.app.tools.ReadImageTool.NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (r1.equals(com.openminis.app.tools.ImageGenerateTool.NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return com.openminis.app.R.drawable.ic_tool_psychology;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return com.openminis.app.R.drawable.ic_tool_groups;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return com.openminis.app.R.drawable.ic_tool_image;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r1.equals("memory_get") == false) goto L54;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int toolIconResFor(String toolName) {
        if (toolName != null) {
            switch (toolName.hashCode()) {
                case -2146983076:
                    if (toolName.equals(FileWriteTool.NAME)) {
                        return R.drawable.ic_tool_note_add;
                    }
                    break;
                case -1316733203:
                    if (toolName.equals(FileEditTool.NAME)) {
                        return R.drawable.ic_tool_edit_note;
                    }
                    break;
                case -1316345223:
                    if (toolName.equals(FileReadTool.NAME)) {
                        return R.drawable.ic_tool_description;
                    }
                    break;
                case -774747152:
                    if (toolName.equals(BrowserUseTool.NAME)) {
                        return R.drawable.ic_tool_globe;
                    }
                    break;
                case -698616871:
                    break;
                case -586888090:
                    if (toolName.equals(PrefilledToolCall.SHELL_TOOL)) {
                        return R.drawable.ic_tool_terminal;
                    }
                    break;
                case -166961806:
                    break;
                case 330415103:
                    break;
                case 1019277555:
                    if (toolName.equals("web_search")) {
                        return R.drawable.ic_tool_search;
                    }
                    break;
                case 1036383009:
                    break;
                case 1646048447:
                    break;
                case 1727728236:
                    break;
                case 1985418008:
                    break;
            }
        }
        return R.drawable.ic_tool_build;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x003c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int toolAccentColorInt(String toolName) {
        if (toolName != null) {
            switch (toolName.hashCode()) {
                case -2146983076:
                    if (toolName.equals(FileWriteTool.NAME)) {
                        return -16745729;
                    }
                    break;
                case -1316733203:
                    if (toolName.equals(FileEditTool.NAME)) {
                        return -27392;
                    }
                    break;
                case -1316345223:
                    if (toolName.equals(FileReadTool.NAME)) {
                        return -13455898;
                    }
                    break;
                case -774747152:
                    if (toolName.equals(BrowserUseTool.NAME)) {
                        return -16745729;
                    }
                    break;
                case -698616871:
                    if (toolName.equals(ImageGenerateTool.NAME)) {
                        return -5287202;
                    }
                    break;
                case -586888090:
                    if (toolName.equals(PrefilledToolCall.SHELL_TOOL)) {
                        return -13318311;
                    }
                    break;
                case -166961806:
                    if (toolName.equals(ReadImageTool.NAME)) {
                        return -5287202;
                    }
                    break;
                case 330415103:
                    if (toolName.equals(HelperRunner.LEGACY_TOOL_NAME)) {
                        return -5287202;
                    }
                    break;
                case 1019277555:
                    if (toolName.equals("web_search")) {
                        return -13455898;
                    }
                    break;
                case 1036383009:
                    if (toolName.equals("memory_write")) {
                        return -53931;
                    }
                    break;
                case 1646048447:
                    if (toolName.equals("subagent_task")) {
                        return -5287202;
                    }
                    break;
                case 1727728236:
                    if (toolName.equals(HelperRunner.LEGACY_STATUS_TOOL_NAME)) {
                        return -5287202;
                    }
                    break;
                case 1985418008:
                    if (toolName.equals("memory_get")) {
                        return -53931;
                    }
                    break;
            }
        }
        return -7434605;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (r2.equals("subagent_task") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r2.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
    
        return "委派给伙伴";
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
    
        if (r2.equals("") == false) goto L64;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String friendlyToolTitleFor(String toolName) {
        if (toolName != null) {
            switch (toolName.hashCode()) {
                case -2146983076:
                    if (toolName.equals(FileWriteTool.NAME)) {
                        return "写入文件";
                    }
                    return "调用 " + toolName;
                case -1316733203:
                    if (toolName.equals(FileEditTool.NAME)) {
                        return "编辑文件";
                    }
                    return "调用 " + toolName;
                case -1316345223:
                    if (toolName.equals(FileReadTool.NAME)) {
                        return "读取文件";
                    }
                    return "调用 " + toolName;
                case -774747152:
                    if (toolName.equals(BrowserUseTool.NAME)) {
                        return "浏览网页";
                    }
                    return "调用 " + toolName;
                case -698616871:
                    if (toolName.equals(ImageGenerateTool.NAME)) {
                        return "生成图片";
                    }
                    return "调用 " + toolName;
                case -586888090:
                    if (toolName.equals(PrefilledToolCall.SHELL_TOOL)) {
                        return "执行命令";
                    }
                    return "调用 " + toolName;
                case -266160123:
                    if (toolName.equals(UserAskPromptText.TOOL_NAME)) {
                        return "向你提问";
                    }
                    return "调用 " + toolName;
                case -166961806:
                    if (toolName.equals(ReadImageTool.NAME)) {
                        return "查看图片";
                    }
                    return "调用 " + toolName;
                case 0:
                    break;
                case 330415103:
                    break;
                case 1019277555:
                    if (toolName.equals("web_search")) {
                        return "搜索网页";
                    }
                    return "调用 " + toolName;
                case 1036383009:
                    if (toolName.equals("memory_write")) {
                        return "写入记忆";
                    }
                    return "调用 " + toolName;
                case 1646048447:
                    break;
                case 1727728236:
                    if (toolName.equals(HelperRunner.LEGACY_STATUS_TOOL_NAME)) {
                        return "查看伙伴进度";
                    }
                    return "调用 " + toolName;
                case 1985418008:
                    if (toolName.equals("memory_get")) {
                        return "读取记忆";
                    }
                    return "调用 " + toolName;
                default:
                    return "调用 " + toolName;
            }
        }
        return OpenRouterAuth.KEY_LABEL;
    }

    public static final String toolDisplayName(String toolName) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        switch (toolName.hashCode()) {
            case -2146983076:
                return !toolName.equals(FileWriteTool.NAME) ? toolName : "文件写入";
            case -1316733203:
                return !toolName.equals(FileEditTool.NAME) ? toolName : "文件编辑";
            case -1316345223:
                return !toolName.equals(FileReadTool.NAME) ? toolName : "文件读取";
            case -774747152:
                return !toolName.equals(BrowserUseTool.NAME) ? toolName : "浏览器";
            case -698616871:
                return !toolName.equals(ImageGenerateTool.NAME) ? toolName : "生图";
            case -586888090:
                return !toolName.equals(PrefilledToolCall.SHELL_TOOL) ? toolName : "终端";
            case -166961806:
                return !toolName.equals(ReadImageTool.NAME) ? toolName : "图片查看";
            case 330415103:
                if (!toolName.equals(HelperRunner.LEGACY_TOOL_NAME)) {
                    return toolName;
                }
                return "伙伴";
            case 1019277555:
                return !toolName.equals("web_search") ? toolName : "搜索";
            case 1036383009:
                return !toolName.equals("memory_write") ? toolName : "记忆";
            case 1646048447:
                if (!toolName.equals("subagent_task")) {
                    return toolName;
                }
                return "伙伴";
            case 1727728236:
                if (!toolName.equals(HelperRunner.LEGACY_STATUS_TOOL_NAME)) {
                    return toolName;
                }
                return "伙伴";
            case 1985418008:
                return !toolName.equals("memory_get") ? toolName : "记忆";
            default:
                return toolName;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (r3.equals("subagent_task") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r3.equals("memory_write") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        return "Omega 正在使用记忆";
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        if (r3.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        return "Omega 正在调用伙伴";
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r3.equals("memory_get") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r3.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_STATUS_TOOL_NAME) == false) goto L54;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String toolTitleLabel(String toolName) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        switch (toolName.hashCode()) {
            case -2146983076:
                if (toolName.equals(FileWriteTool.NAME)) {
                    return "Omega 正在使用编辑器";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case -1316733203:
                if (toolName.equals(FileEditTool.NAME)) {
                    return "Omega 正在编辑文件";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case -1316345223:
                if (toolName.equals(FileReadTool.NAME)) {
                    return "Omega 正在读取文件";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case -774747152:
                if (toolName.equals(BrowserUseTool.NAME)) {
                    return "Omega 正在使用浏览器";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case -698616871:
                if (toolName.equals(ImageGenerateTool.NAME)) {
                    return "Omega 正在生成图片";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case -586888090:
                if (toolName.equals(PrefilledToolCall.SHELL_TOOL)) {
                    return "Omega 正在使用终端";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case -166961806:
                if (toolName.equals(ReadImageTool.NAME)) {
                    return "Omega 正在查看图片";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case 330415103:
                break;
            case 1019277555:
                if (toolName.equals("web_search")) {
                    return "Omega 正在搜索";
                }
                return "Omega 正在使用 " + toolDisplayName(toolName);
            case 1036383009:
                break;
            case 1646048447:
                break;
            case 1727728236:
                break;
            case 1985418008:
                break;
            default:
                return "Omega 正在使用 " + toolDisplayName(toolName);
        }
    }

    public static final String formatToolDuration(long ms) {
        double seconds = ms / 1000.0d;
        if (seconds < 1.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(seconds)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (seconds < 60.0d) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.0fs", Arrays.copyOf(new Object[]{Double.valueOf(seconds)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        double d = 60;
        int m = (int) (seconds / d);
        int s = (int) (seconds % d);
        return m + "m " + s + "s";
    }
}
