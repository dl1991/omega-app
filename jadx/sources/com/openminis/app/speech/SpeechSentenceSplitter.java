package com.openminis.app.speech;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SpeechSentenceSplitter.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\u0010\u0012\u001a\u00060\u0016j\u0002`\u00172\b\b\u0002\u0010\u0018\u001a\u00020\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/speech/SpeechSentenceSplitter;", "", "<init>", "()V", "SENTENCE_ENDERS", "", "", "getSENTENCE_ENDERS", "()Ljava/util/Set;", "SPEECH_PAUSES", "SOFT_LIMIT", "", "isIntraNumberSeparator", "", "text", "", "idx", "isFence", "buffer", "extractCompleteSentences", "", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "streaming", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechSentenceSplitter {
    private static final int SOFT_LIMIT = 60;
    public static final SpeechSentenceSplitter INSTANCE = new SpeechSentenceSplitter();
    private static final Set<Character> SENTENCE_ENDERS = ArraysKt.toSet(new char[]{12290, 65281, 65311, '.', '!', '?', '\n'});
    private static final Set<Character> SPEECH_PAUSES = ArraysKt.toSet(new char[]{65292, AbstractJsonLexerKt.COMMA, 12289, 65306, AbstractJsonLexerKt.COLON});
    public static final int $stable = 8;

    private SpeechSentenceSplitter() {
    }

    public final Set<Character> getSENTENCE_ENDERS() {
        return SENTENCE_ENDERS;
    }

    public final boolean isIntraNumberSeparator(CharSequence text, int idx) {
        Intrinsics.checkNotNullParameter(text, "text");
        char ch = text.charAt(idx);
        return (ch == '.' || ch == ',') && idx > 0 && idx + 1 < text.length() && Character.isDigit(text.charAt(idx + (-1))) && Character.isDigit(text.charAt(idx + 1));
    }

    private final boolean isFence(CharSequence buffer, int idx) {
        return idx + 2 < buffer.length() && buffer.charAt(idx) == '`' && buffer.charAt(idx + 1) == '`' && buffer.charAt(idx + 2) == '`';
    }

    public static /* synthetic */ List extractCompleteSentences$default(SpeechSentenceSplitter speechSentenceSplitter, StringBuilder sb, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return speechSentenceSplitter.extractCompleteSentences(sb, z);
    }

    public final List<String> extractCompleteSentences(StringBuilder buffer, boolean streaming) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        List sentences = new ArrayList();
        int lastBoundary = 0;
        int lastPause = -1;
        int i = 0;
        while (true) {
            if (i >= buffer.length()) {
                break;
            }
            if (isFence(buffer, i)) {
                int j = i + 3;
                boolean foundClose = false;
                while (j < buffer.length()) {
                    if (isFence(buffer, j)) {
                        foundClose = true;
                        break;
                    }
                    j++;
                }
                if (!foundClose) {
                    if (!streaming) {
                        String strSubstring = buffer.substring(lastBoundary, i);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String s = StringsKt.trim((CharSequence) strSubstring).toString();
                        if (s.length() > 0) {
                            sentences.add(s);
                        }
                        lastBoundary = buffer.length();
                        break;
                    }
                    break;
                }
                String strSubstring2 = buffer.substring(lastBoundary, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String s2 = StringsKt.trim((CharSequence) strSubstring2).toString();
                if (s2.length() > 0) {
                    sentences.add(s2);
                }
                i = j + 3;
                lastBoundary = i;
                lastPause = -1;
            } else {
                char ch = buffer.charAt(i);
                if (isIntraNumberSeparator(buffer, i)) {
                    i++;
                } else {
                    if (streaming && i == buffer.length() - 1 && ((ch == '.' || ch == ',') && i > 0 && Character.isDigit(buffer.charAt(i - 1)))) {
                        break;
                    }
                    if (SPEECH_PAUSES.contains(Character.valueOf(ch))) {
                        lastPause = i;
                    }
                    int runLen = (i - lastBoundary) + 1;
                    if (SENTENCE_ENDERS.contains(Character.valueOf(ch))) {
                        String strSubstring3 = buffer.substring(lastBoundary, i + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        String s3 = StringsKt.trim((CharSequence) strSubstring3).toString();
                        if (s3.length() > 0) {
                            sentences.add(s3);
                        }
                        lastBoundary = i + 1;
                        lastPause = -1;
                    } else if (runLen >= 60 && lastPause >= lastBoundary) {
                        String strSubstring4 = buffer.substring(lastBoundary, lastPause + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        String s4 = StringsKt.trim((CharSequence) strSubstring4).toString();
                        if (s4.length() > 0) {
                            sentences.add(s4);
                        }
                        lastBoundary = lastPause + 1;
                        lastPause = -1;
                    }
                    i++;
                }
            }
        }
        if (lastBoundary > 0) {
            buffer.delete(0, lastBoundary);
        }
        return sentences;
    }
}
