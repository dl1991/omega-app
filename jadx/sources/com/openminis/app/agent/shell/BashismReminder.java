package com.openminis.app.agent.shell;

import com.openminis.app.data.ContextOffload;
import com.openminis.app.ui.chat.ToolTextTail;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BashismReminder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J \u0010\u0007\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/shell/BashismReminder;", "", "<init>", "()V", "sanitize", "", "line", "build", "hits", "", "Lcom/openminis/app/agent/shell/BashismDetector$Hit;", "installFailure", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BashismReminder {
    public static final int $stable = 0;
    public static final BashismReminder INSTANCE = new BashismReminder();

    private BashismReminder() {
    }

    public final String sanitize(String line) throws IOException {
        Intrinsics.checkNotNullParameter(line, "line");
        CharSequence s = StringsKt.replace$default(StringsKt.replace$default(line, "<", "‹", false, 4, (Object) null), ">", "›", false, 4, (Object) null);
        CharSequence $this$filterTo$iv$iv = s;
        Appendable destination$iv$iv = new StringBuilder();
        int index$iv$iv = 0;
        int length = $this$filterTo$iv$iv.length();
        while (true) {
            if (index$iv$iv >= length) {
                break;
            }
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (element$iv$iv >= ' ' || element$iv$iv == ' ') {
                destination$iv$iv.append(element$iv$iv);
            }
            index$iv$iv++;
        }
        String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
        if ($this$filter$iv.length() > 120) {
            String strSubstring = $this$filter$iv.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String s2 = strSubstring + ToolTextTail.ELLIPSIS;
            return s2;
        }
        return $this$filter$iv;
    }

    public final String build(List<BashismDetector.Hit> hits, String installFailure) {
        Intrinsics.checkNotNullParameter(hits, "hits");
        if (hits.isEmpty()) {
            return null;
        }
        HashSet seen = new HashSet();
        ArrayList unique = new ArrayList();
        for (BashismDetector.Hit h : hits) {
            if (seen.add(h.getLine() + ":" + h.getRuleName())) {
                unique.add(h);
            }
        }
        int overflow = RangesKt.coerceAtLeast(unique.size() - 8, 0);
        List<BashismDetector.Hit> shown = CollectionsKt.take(unique, 8);
        StringBuilder sb = new StringBuilder();
        sb.append(ContextOffload.SYSTEM_REMINDER_OPEN).append('\n');
        if (installFailure != null) {
            sb.append("This command was executed by busybox sh (NOT bash), because bash installation failed: " + sanitize(installFailure) + ".").append('\n');
        } else {
            sb.append("This command was executed by busybox sh (NOT bash).").append('\n');
        }
        sb.append("The script contains bash-only syntax that busybox sh handles incorrectly, which is").append('\n');
        sb.append("likely (part of) why it failed or produced a wrong result. Detected:").append('\n');
        sb.append('\n');
        for (BashismDetector.Hit h2 : shown) {
            sb.append("  - line " + h2.getLine() + ": `" + sanitize(h2.getMatchedText()) + "`").append('\n');
            sb.append("    rule: " + h2.getRuleName() + " — " + h2.getBehaviorNote()).append('\n');
            sb.append("    fix:  " + h2.getFixHint()).append('\n');
        }
        if (overflow > 0) {
            sb.append("  … and " + overflow + " more.").append('\n');
        }
        sb.append('\n');
        sb.append("Detected lines are quoted from the submitted script, for locating only.").append('\n');
        sb.append("Either rewrite using the POSIX forms above and retry with sh, or retry unchanged").append('\n');
        sb.append("later (bash may become installable when the network recovers).\n</system-reminder>");
        return sb.toString();
    }
}
