package com.openminis.app.sandbox;

import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.data.repository.ChatRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TerminalSanitizer.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002J$\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/sandbox/TerminalSanitizer;", "", "<init>", "()V", "ANSI_REGEX", "Lkotlin/text/Regex;", "PRE_SANITIZE_MAX_CHARS", "", "sanitize", "", "raw", "truncateIfNeeded", "output", "maxChars", "foldCarriageReturns", "text", "eraseInLine", "", "buffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cursor", "param", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalSanitizer {
    private static final int PRE_SANITIZE_MAX_CHARS = 400000;
    public static final TerminalSanitizer INSTANCE = new TerminalSanitizer();
    private static final Regex ANSI_REGEX = new Regex("\\x1B(?:\\[[0-9;]*[A-Za-z]|\\][^\\x07]*(?:\\x07|\\x1B\\\\)|\\[[0-9;]*m|[()][0-2AB]|[A-Za-z])");
    public static final int $stable = 8;

    private TerminalSanitizer() {
    }

    public final String sanitize(String raw) throws IOException {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (raw.length() == 0) {
            return raw;
        }
        String pre = truncateIfNeeded(raw, 400000);
        String crFolded = foldCarriageReturns(pre);
        CharSequence stripped = ANSI_REGEX.replace(crFolded, "");
        CharSequence $this$filterTo$iv$iv = stripped;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (element$iv$iv == '\n' || element$iv$iv == '\t' || element$iv$iv >= ' ') {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String cleaned = ((StringBuilder) destination$iv$iv).toString();
        Iterable $this$filter$iv = StringsKt.lines(cleaned);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            String it = (String) element$iv$iv2;
            if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) it).toString(), AbstractJsonLexerKt.NULL)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        String noNullLines = new Regex("(?:null){2,}").replace(CollectionsKt.joinToString$default((List) destination$iv$iv2, StringUtils.LF, null, null, 0, null, null, 62, null), "");
        return StringsKt.trim((CharSequence) new Regex("\n{3,}").replace(noNullLines, "\n\n")).toString();
    }

    public static /* synthetic */ String truncateIfNeeded$default(TerminalSanitizer terminalSanitizer, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = ChatRepository.MESSAGE_TEXT_MAX_FULL;
        }
        return terminalSanitizer.truncateIfNeeded(str, i);
    }

    public final String truncateIfNeeded(String output, int maxChars) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (output.length() <= maxChars) {
            return output;
        }
        int keepEach = maxChars / 2;
        String head = output.substring(0, keepEach);
        Intrinsics.checkNotNullExpressionValue(head, "substring(...)");
        String tail = output.substring(output.length() - keepEach);
        Intrinsics.checkNotNullExpressionValue(tail, "substring(...)");
        int omitted = output.length() - maxChars;
        return head + "\n\n[... " + omitted + " characters omitted ...]\n\n" + tail;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    private final String foldCarriageReturns(String text) {
        boolean z = false;
        char c = '\n';
        List<String> lines = StringsKt.split$default((CharSequence) text, new char[]{'\n'}, false, 0, 6, (Object) null);
        StringBuilder result = new StringBuilder();
        Matcher matcher = ANSI_REGEX.getNativePattern().matcher("");
        int i = 0;
        for (String line : lines) {
            int index = i;
            i++;
            if (index > 0) {
                result.append(c);
            }
            char c2 = CharUtils.CR;
            if (!StringsKt.contains$default(line, CharUtils.CR, z, 2, (Object) null)) {
                result.append(line);
            } else {
                matcher.reset(line);
                StringBuilder buffer = new StringBuilder(line.length());
                int cursor = 0;
                int i2 = 0;
                while (i2 < line.length()) {
                    char c3 = line.charAt(i2);
                    if (c3 == c2) {
                        cursor = 0;
                        i2++;
                    } else if (c3 == 27) {
                        matcher.region(i2, line.length());
                        if (matcher.lookingAt()) {
                            String seq = matcher.group();
                            if (seq.length() >= 3 && seq.charAt(1) == '[') {
                                Intrinsics.checkNotNull(seq);
                                if (StringsKt.last(seq) == 'K') {
                                    String strSubstring = seq.substring(2, seq.length() - 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    eraseInLine(buffer, cursor, strSubstring);
                                }
                            }
                            i2 = matcher.end();
                        } else {
                            i2++;
                        }
                        c2 = CharUtils.CR;
                    } else if (c3 != '\t' && c3 < ' ') {
                        i2++;
                        c2 = CharUtils.CR;
                    } else {
                        if (cursor < buffer.length()) {
                            buffer.setCharAt(cursor, c3);
                        } else {
                            buffer.append(c3);
                        }
                        cursor++;
                        i2++;
                        c2 = CharUtils.CR;
                    }
                }
                result.append((CharSequence) buffer);
            }
            z = false;
            c = '\n';
        }
        String string = result.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void eraseInLine(StringBuilder buffer, int cursor, String param) {
        switch (param.hashCode()) {
            case 0:
                if (!param.equals("")) {
                    return;
                }
                break;
            case 48:
                if (!param.equals("0")) {
                    return;
                }
                break;
            case 49:
                if (param.equals("1")) {
                    int k = 0;
                    int iMin = Math.min(cursor, buffer.length() - 1);
                    if (0 > iMin) {
                        return;
                    }
                    while (true) {
                        buffer.setCharAt(k, ' ');
                        if (k == iMin) {
                            return;
                        } else {
                            k++;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 50:
                if (param.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    int keep = Math.min(cursor, buffer.length());
                    buffer.setLength(keep);
                    for (int k2 = 0; k2 < keep; k2++) {
                        buffer.setCharAt(k2, ' ');
                    }
                    return;
                }
                return;
            default:
                return;
        }
        if (cursor < buffer.length()) {
            buffer.setLength(cursor);
        }
    }
}
