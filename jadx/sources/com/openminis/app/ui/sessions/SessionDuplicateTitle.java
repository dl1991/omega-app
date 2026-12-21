package com.openminis.app.ui.sessions;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SessionDuplicateTitle.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ*\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/sessions/SessionDuplicateTitle;", "", "<init>", "()V", "make", "", "sourceTitle", "existingTitles", "", "suffixWord", "knownSuffixWords", "", "untitledTitle", "format", "base", "word", "number", "", "recognizedWords", "known", "parse", "Lkotlin/Pair;", ChatSearchUnits.TITLE, "words", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionDuplicateTitle {
    public static final int $stable = 0;
    public static final SessionDuplicateTitle INSTANCE = new SessionDuplicateTitle();

    private SessionDuplicateTitle() {
    }

    public final String make(String sourceTitle, Collection<String> existingTitles, String suffixWord, List<String> knownSuffixWords, String untitledTitle) {
        String base;
        Intrinsics.checkNotNullParameter(existingTitles, "existingTitles");
        Intrinsics.checkNotNullParameter(suffixWord, "suffixWord");
        Intrinsics.checkNotNullParameter(knownSuffixWords, "knownSuffixWords");
        Intrinsics.checkNotNullParameter(untitledTitle, "untitledTitle");
        List<String> listRecognizedWords = recognizedWords(suffixWord, knownSuffixWords);
        String trimmed = StringsKt.trim((CharSequence) (sourceTitle == null ? "" : sourceTitle)).toString();
        if (trimmed.length() == 0) {
            base = untitledTitle;
        } else {
            Pair<String, Integer> pair = parse(trimmed, listRecognizedWords);
            if (pair == null || (base = pair.getFirst()) == null) {
                base = trimmed;
            }
        }
        HashSet taken = new HashSet();
        for (String title : existingTitles) {
            Pair<String, Integer> pair2 = parse(title, listRecognizedWords);
            if (pair2 != null && Intrinsics.areEqual(pair2.getFirst(), base)) {
                taken.add(pair2.getSecond());
            }
        }
        int number = 1;
        while (taken.contains(Integer.valueOf(number))) {
            number++;
        }
        return format(base, suffixWord, number);
    }

    public final String format(String base, String word, int number) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(word, "word");
        return (number <= 1 ? new StringBuilder().append(base).append(" (").append(word) : new StringBuilder().append(base).append(" (").append(word).append(StringUtils.SPACE).append(number)).append(")").toString();
    }

    public final List<String> recognizedWords(String suffixWord, List<String> known) {
        Intrinsics.checkNotNullParameter(suffixWord, "suffixWord");
        Intrinsics.checkNotNullParameter(known, "known");
        HashSet seen = new HashSet();
        ArrayList out = new ArrayList();
        for (String w : CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{suffixWord, "Copy"}), (Iterable) known)) {
            String t = StringsKt.trim((CharSequence) w).toString();
            if (!(t.length() == 0)) {
                String lowerCase = t.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (seen.add(lowerCase)) {
                    out.add(t);
                }
            }
        }
        return out;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Pair<String, Integer> parse(String title, List<String> words) {
        boolean z;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(words, "words");
        String string = StringsKt.trim((CharSequence) title).toString();
        Character chLastOrNull = StringsKt.lastOrNull(string);
        Object obj = null;
        if (chLastOrNull == null) {
            return null;
        }
        char cCharValue = chLastOrNull.charValue();
        if (cCharValue != ')' && cCharValue != 65289) {
            return null;
        }
        String str = string;
        int i = -1;
        int length = str.length() - 1;
        ?? r9 = 0;
        boolean z2 = true;
        if (length >= 0) {
            do {
                int i2 = length;
                length--;
                char cCharAt = str.charAt(i2);
                if (((cCharAt == '(' || cCharAt == 65288) ? (char) 1 : (char) 0) != 0) {
                    i = i2;
                    break;
                }
            } while (length >= 0);
        }
        int i3 = i;
        if (i3 < 0) {
            return null;
        }
        String strSubstring = string.substring(i3 + 1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring).toString();
        String strSubstring2 = string.substring(0, i3);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string3 = StringsKt.trim((CharSequence) strSubstring2).toString();
        if (string3.length() == 0) {
            return null;
        }
        for (String str2 : words) {
            if (StringsKt.equals(string2, str2, z2)) {
                return TuplesKt.to(string3, Integer.valueOf(z2 ? 1 : 0));
            }
            if (string2.length() <= str2.length()) {
                obj = null;
                r9 = 0;
                z2 = true;
            } else if (StringsKt.regionMatches(string2, 0, str2, 0, str2.length(), true)) {
                ?? Substring = string2.substring(str2.length());
                Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
                if (Substring.charAt(r9) == ' ' || Substring.charAt(r9) == 12288) {
                    String strSubstring3 = Substring.substring(z2 ? 1 : 0);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String string4 = StringsKt.trim((CharSequence) strSubstring3).toString();
                    if ((string4.length() == 0 ? z2 ? 1 : 0 : r9) == 0 && string4.length() <= 9 && !StringsKt.startsWith$default(string4, "0", (boolean) r9, 2, obj)) {
                        String str3 = string4;
                        ?? r10 = r9;
                        while (true) {
                            if (r10 >= str3.length()) {
                                z = true;
                                break;
                            }
                            char cCharAt2 = str3.charAt(r10);
                            if (!('0' <= cCharAt2 && cCharAt2 < ':')) {
                                z = false;
                                break;
                            }
                            r10++;
                        }
                        if (z) {
                            int i4 = Integer.parseInt(string4);
                            if (i4 >= 2) {
                                return TuplesKt.to(string3, Integer.valueOf(i4));
                            }
                            obj = null;
                            r9 = 0;
                            z2 = true;
                        }
                    }
                    obj = null;
                    r9 = 0;
                    z2 = true;
                }
            } else {
                continue;
            }
        }
        return null;
    }
}
