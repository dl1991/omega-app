package com.openminis.app.ui.chat;

import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolTitleReminder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/ToolTitleReminder;", "", "<init>", "()V", "MARKER", "", "TEXT", "isMissingTitle", "", "args", "Lorg/json/JSONObject;", "declaresTitle", "parameterNames", "", "appending", "content", "displayRe", "Lkotlin/text/Regex;", "stripForDisplay", "text", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolTitleReminder {
    public static final String MARKER = "[minis:tool-title-reminder]";
    public static final String TEXT = "<system-reminder>[minis:tool-title-reminder] This is a soft reminder. This tool call has no `tool_title`; please include a short one next time.</system-reminder>";
    public static final ToolTitleReminder INSTANCE = new ToolTitleReminder();
    private static final Regex displayRe = new Regex("\\n*<system-reminder>\\[minis:tool-title-reminder\\][\\s\\S]*?</system-reminder>");
    public static final int $stable = 8;

    private ToolTitleReminder() {
    }

    public final boolean isMissingTitle(JSONObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Object objOpt = args.opt(DshToolRegistry.TITLE);
        String v = objOpt instanceof String ? (String) objOpt : null;
        if (v == null) {
            return true;
        }
        return StringsKt.isBlank(v);
    }

    public final boolean declaresTitle(Collection<String> parameterNames) {
        Intrinsics.checkNotNullParameter(parameterNames, "parameterNames");
        return parameterNames.contains(DshToolRegistry.TITLE);
    }

    public final String appending(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return content.length() == 0 ? TEXT : content + "\n\n<system-reminder>[minis:tool-title-reminder] This is a soft reminder. This tool call has no `tool_title`; please include a short one next time.</system-reminder>";
    }

    public final String stripForDisplay(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return !StringsKt.contains$default((CharSequence) text, (CharSequence) MARKER, false, 2, (Object) null) ? text : displayRe.replace(text, "");
    }
}
