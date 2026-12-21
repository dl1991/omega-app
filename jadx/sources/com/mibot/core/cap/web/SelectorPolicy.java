package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SelectorPolicy.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\fJ$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\f\u0010\u0012\u001a\u00020\u0005*\u00020\u0013H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/cap/web/SelectorPolicy;", "", "<init>", "()V", "selectsByValue", "", "selector", "", "BY_VALUE", "Lkotlin/text/Regex;", "URL_FUNCTION", "plain", "plain$core", "escape", "Lkotlin/Pair;", "", "s", "i", "isHex", "", "JS", "getJS", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectorPolicy {
    public static final SelectorPolicy INSTANCE = new SelectorPolicy();
    private static final Regex BY_VALUE = new Regex("\\[[ \\t\\n]*(?:[^ \\t\\n\\[\\]|]*[ \\t\\n]*\\|[ \\t\\n]*)?value(?![\\w\\x{80}-\\x{10FFFF}-])", RegexOption.IGNORE_CASE);
    private static final Regex URL_FUNCTION = new Regex("url\\(", RegexOption.IGNORE_CASE);
    private static final String JS = "\n  const selectsByValue = (() => {\n    const HEX = /^[0-9a-fA-F]$/;\n    const escape = (s, i) => {\n      if (i + 1 >= s.length) return ['\\ufffd', s.length];\n      let j = i + 1;\n      while (j < s.length && j - i <= 6 && HEX.test(s[j])) j++;\n      if (j === i + 1) { const cp = s.codePointAt(j); return [String.fromCodePoint(cp), j + (cp > 0xffff ? 2 : 1)]; }\n      const n = parseInt(s.slice(i + 1, j), 16);\n      const ch = n === 0 || (n >= 0xd800 && n <= 0xdfff) || n > 0x10ffff ? '\\ufffd' : String.fromCodePoint(n);\n      return [ch, j < s.length && ' \\t\\n'.includes(s[j]) ? j + 1 : j];\n    };\n    const plain = (raw) => {\n      const s = raw.replace(/\\r\\n?|\\f/g, '\\n');\n      let out = '', i = 0;\n      while (i < s.length) {\n        const c = s[i];\n        if (c === '/' && s[i + 1] === '*') { const end = s.indexOf('*/', i + 2); i = end < 0 ? s.length : end + 2; out += ' '; }\n        else if (c === '\"' || c === \"'\") {\n          i++;\n          while (i < s.length && s[i] !== c && s[i] !== '\\n') i = s[i] !== '\\\\' ? i + 1 : s[i + 1] === '\\n' ? i + 2 : escape(s, i)[1];\n          if (s[i] === c) i++;\n          out += '\"\"';\n        } else if (c === '\\\\' && s[i + 1] !== '\\n') { const [ch, next] = escape(s, i); out += ch; i = next; }\n        else { out += c; i++; }\n      }\n      return out;\n    };\n    const BY_VALUE = /\\[[ \\t\\n]*(?:[^ \\t\\n\\[\\]|]*[ \\t\\n]*\\|[ \\t\\n]*)?value(?![\\w\\u0080-\\uffff-])/i;\n    const URL_FUNCTION = /url\\(/i;\n    return (s) => { const p = plain(s); return URL_FUNCTION.test(p) || BY_VALUE.test(p); };\n  })();\n";

    private SelectorPolicy() {
    }

    public final boolean selectsByValue(String selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        String it = plain$core(selector);
        return URL_FUNCTION.containsMatchIn(it) || BY_VALUE.containsMatchIn(it);
    }

    public final String plain$core(String selector) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(selector, "selector");
        String s = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(selector, "\r\n", StringUtils.LF, false, 4, (Object) null), CharUtils.CR, '\n', false, 4, (Object) null), '\f', '\n', false, 4, (Object) null);
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '/' && i + 1 < s.length() && s.charAt(i + 1) == '*') {
                int end = StringsKt.indexOf$default((CharSequence) s, "*/", i + 2, false, 4, (Object) null);
                i = end < 0 ? s.length() : end + 2;
                out.append(' ');
            } else if (c == '\"' || c == '\'') {
                i++;
                while (i < s.length() && s.charAt(i) != c && s.charAt(i) != '\n') {
                    if (s.charAt(i) != '\\') {
                        iIntValue = i + 1;
                    } else {
                        iIntValue = (i + 1 >= s.length() || s.charAt(i + 1) != '\n') ? escape(s, i).getSecond().intValue() : i + 2;
                    }
                    i = iIntValue;
                }
                if (i < s.length() && s.charAt(i) == c) {
                    i++;
                }
                out.append("\"\"");
            } else if (c == '\\' && (i + 1 >= s.length() || s.charAt(i + 1) != '\n')) {
                Pair<String, Integer> pairEscape = escape(s, i);
                String ch = pairEscape.component1();
                int next = pairEscape.component2().intValue();
                out.append(ch);
                i = next;
                Unit unit = Unit.INSTANCE;
            } else {
                out.append(c);
                Integer.valueOf(i);
                i++;
            }
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final Pair<String, Integer> escape(String s, int i) {
        String ch = "�";
        if (i + 1 >= s.length()) {
            return TuplesKt.to("�", Integer.valueOf(s.length()));
        }
        int j = i + 1;
        while (j < s.length() && j - i <= 6 && isHex(s.charAt(j))) {
            j++;
        }
        if (j == i + 1) {
            int cp = s.codePointAt(j);
            char[] chars = Character.toChars(cp);
            Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
            return TuplesKt.to(new String(chars), Integer.valueOf(Character.charCount(cp) + j));
        }
        String strSubstring = s.substring(i + 1, j);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int n = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        if (n != 0) {
            if (!(55296 <= n && n < 57344) && n <= 1114111) {
                char[] chars2 = Character.toChars(n);
                Intrinsics.checkNotNullExpressionValue(chars2, "toChars(...)");
                ch = new String(chars2);
            }
        }
        return TuplesKt.to(ch, Integer.valueOf((j >= s.length() || !StringsKt.contains$default((CharSequence) " \t\n", s.charAt(j), false, 2, (Object) null)) ? j : j + 1));
    }

    private final boolean isHex(char $this$isHex) {
        if ('0' <= $this$isHex && $this$isHex < ':') {
            return true;
        }
        if ('a' <= $this$isHex && $this$isHex < 'g') {
            return true;
        }
        return 'A' <= $this$isHex && $this$isHex < 'G';
    }

    public final String getJS() {
        return JS;
    }
}
