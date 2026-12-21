package com.openminis.app.shared;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: SentenceSplitter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/shared/SentenceSplitter;", "", "<init>", "()V", "TERMINATORS", "", "", "getTERMINATORS", "()Ljava/util/Set;", "isTerminator", "", "c", "split", "", "", "text", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SentenceSplitter {
    public static final SentenceSplitter INSTANCE = new SentenceSplitter();
    private static final Set<Character> TERMINATORS = SetsKt.setOf((Object[]) new Character[]{(char) 12290, (char) 65281, (char) 65311, (char) 65307, Character.valueOf(Typography.ellipsis), '.', '!', '?', ';'});
    public static final int $stable = 8;

    private SentenceSplitter() {
    }

    public final Set<Character> getTERMINATORS() {
        return TERMINATORS;
    }

    public final boolean isTerminator(char c) {
        return TERMINATORS.contains(Character.valueOf(c));
    }

    public final List<String> split(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List sentences = new ArrayList();
        StringBuilder current = new StringBuilder();
        int length = text.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char ch = text.charAt(i);
            current.append(ch);
            if (isTerminator(ch)) {
                String string = current.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String trimmed = StringsKt.trim((CharSequence) string).toString();
                if (trimmed.length() > 0) {
                    sentences.add(trimmed);
                }
                current.setLength(0);
            }
            i++;
        }
        String string2 = current.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String tail = StringsKt.trim((CharSequence) string2).toString();
        if (tail.length() > 0) {
            sentences.add(tail);
        }
        return sentences;
    }
}
