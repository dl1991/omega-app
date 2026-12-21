package com.openminis.app.ui.chat;

import com.mibot.cap.phone.setup.RootControl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ToolTextTail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0005J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u0005J0\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/ToolTextTail;", "", "<init>", "()V", "MAX_LINE_CHARS", "", "MAX_SCAN_CHARS", "ELLIPSIS", "", "DETAIL_MAX_LINE_CHARS", "lastLines", "text", "n", "maxLineChars", "maxScanChars", "head", "maxChars", "capLongLines", "tailOf", RootControl.KEY_START, "stop", "cutBefore", "", "surrogateSafeStart", "i", "limit", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolTextTail {
    public static final int $stable = 0;
    public static final int DETAIL_MAX_LINE_CHARS = 4000;
    public static final String ELLIPSIS = "…";
    public static final ToolTextTail INSTANCE = new ToolTextTail();
    public static final int MAX_LINE_CHARS = 400;
    public static final int MAX_SCAN_CHARS = 8000;

    private ToolTextTail() {
    }

    public static /* synthetic */ String lastLines$default(ToolTextTail toolTextTail, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 400;
        }
        if ((i4 & 8) != 0) {
            i3 = 8000;
        }
        return toolTextTail.lastLines(str, i, i2, i3);
    }

    public final String lastLines(String text, int n, int maxLineChars, int maxScanChars) {
        Intrinsics.checkNotNullParameter(text, "text");
        boolean z = false;
        if (!(text.length() == 0) && n > 0) {
            int end = text.length();
            if (text.charAt(end - 1) == '\n') {
                end--;
            }
            int end2 = end;
            int floor = surrogateSafeStart(text, RangesKt.coerceAtLeast(end2 - maxScanChars, 0), end2);
            ArrayList lines = new ArrayList(n);
            int lineEnd = end2;
            while (lines.size() < n) {
                int nl = lineEnd - 1;
                while (nl >= floor && text.charAt(nl) != '\n') {
                    nl--;
                }
                boolean hitFloor = nl < floor ? true : z;
                int start = hitFloor ? floor : nl + 1;
                int stop = lineEnd;
                int nl2 = nl;
                lines.add(tailOf(text, start, (stop <= start || text.charAt(stop + (-1)) != '\r') ? stop : stop - 1, maxLineChars, (!hitFloor || floor <= 0) ? z : true));
                if (hitFloor) {
                    break;
                }
                lineEnd = nl2;
                z = false;
            }
            CollectionsKt.reverse(lines);
            return CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
        }
        return "";
    }

    public static /* synthetic */ String head$default(ToolTextTail toolTextTail, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 400;
        }
        return toolTextTail.head(str, i);
    }

    public final String head(String text, int maxChars) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() <= maxChars) {
            return text;
        }
        int e = maxChars;
        if (e > 0 && Character.isHighSurrogate(text.charAt(e - 1))) {
            e--;
        }
        String strSubstring = text.substring(0, e);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + ELLIPSIS;
    }

    public static /* synthetic */ String capLongLines$default(ToolTextTail toolTextTail, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4000;
        }
        return toolTextTail.capLongLines(str, i);
    }

    public final String capLongLines(String text, int maxLineChars) {
        int stop;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder b = null;
        int copied = 0;
        for (int start = 0; start <= start; start = stop + 1) {
            stop = StringsKt.indexOf$default((CharSequence) text, '\n', start, false, 4, (Object) null);
            if (stop < 0) {
                stop = text.length();
            }
            if (stop - start > maxLineChars) {
                if (b == null) {
                    StringBuilder it = new StringBuilder(RangesKt.coerceAtMost(text.length(), 65536));
                    sb = it;
                    b = it;
                } else {
                    sb = b;
                }
                int half = maxLineChars / 2;
                int headEnd = start + half;
                if (Character.isHighSurrogate(text.charAt(headEnd - 1))) {
                    headEnd--;
                }
                int tailStart = surrogateSafeStart(text, stop - half, stop);
                b.append((CharSequence) text, copied, headEnd).append(' ').append(ELLIPSIS).append(' ');
                b = sb;
                copied = tailStart;
            }
        }
        if (b == null) {
            return text;
        }
        String string = b.append((CharSequence) text, copied, text.length()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String tailOf(String text, int start, int stop, int maxChars, boolean cutBefore) {
        if (stop - start <= maxChars) {
            String line = text.substring(start, stop);
            Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
            return cutBefore ? ELLIPSIS + line : line;
        }
        String strSubstring = text.substring(surrogateSafeStart(text, stop - maxChars, stop), stop);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return ELLIPSIS + strSubstring;
    }

    private final int surrogateSafeStart(String text, int i, int limit) {
        boolean z = false;
        if (1 <= i && i < limit) {
            z = true;
        }
        return (z && Character.isLowSurrogate(text.charAt(i))) ? i + 1 : i;
    }
}
