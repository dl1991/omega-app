package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemoryIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/memory/Tokenize;", "", "<init>", "()V", "WORD", "Lkotlin/text/Regex;", "terms", "", "", "text", "withUnigrams", "", "isHan", "c", "", "isHan$core", "isUnigram", "term", "isUnigram$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tokenize {
    public static final Tokenize INSTANCE = new Tokenize();
    private static final Regex WORD = new Regex("[A-Za-z0-9]+");

    private Tokenize() {
    }

    public static /* synthetic */ List terms$default(Tokenize tokenize, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return tokenize.terms(str, z);
    }

    public final List<String> terms(String text, boolean withUnigrams) {
        Intrinsics.checkNotNullParameter(text, "text");
        List out = new ArrayList();
        StringBuilder han = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            char c = text.charAt(i);
            if (isHan$core(c)) {
                han.append(c);
                i++;
            } else {
                terms$flushHan(han, out, withUnigrams);
                MatchResult m = WORD.matchAt(text, i);
                if (m != null) {
                    String lowerCase = m.getValue().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    out.add(lowerCase);
                    i = m.getRange().getLast() + 1;
                } else {
                    i++;
                }
            }
        }
        terms$flushHan(han, out, withUnigrams);
        return out;
    }

    private static final void terms$flushHan(StringBuilder han, List<String> list, boolean $withUnigrams) {
        if (han.length() == 1) {
            list.add(han.toString());
        } else {
            int length = han.length() - 1;
            for (int i = 0; i < length; i++) {
                list.add(han.substring(i, i + 2));
            }
            if ($withUnigrams) {
                StringBuilder $this$forEach$iv = han;
                for (int i2 = 0; i2 < $this$forEach$iv.length(); i2++) {
                    char element$iv = $this$forEach$iv.charAt(i2);
                    list.add(String.valueOf(element$iv));
                }
            }
        }
        StringsKt.clear(han);
    }

    public final boolean isHan$core(char c) {
        return Character.UnicodeScript.of(c) == Character.UnicodeScript.HAN;
    }

    public final boolean isUnigram$core(String term) {
        Intrinsics.checkNotNullParameter(term, "term");
        return term.length() == 1 && isHan$core(term.charAt(0));
    }
}
