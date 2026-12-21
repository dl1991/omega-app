package com.omegabot.ui;

import com.openminis.app.ui.chat.ToolTextTail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/omegabot/ui/OmegaTitleKeywords;", "", "<init>", "()V", "fillers", "", "", "enFillers", "", "extract", "raw", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaTitleKeywords {
    public static final OmegaTitleKeywords INSTANCE = new OmegaTitleKeywords();
    private static final List<String> fillers = CollectionsKt.listOf((Object[]) new String[]{"请问", "请你", "请", "帮我", "帮忙", "麻烦", "能不能", "可不可以", "可以", "一下", "我想要", "我想", "我要", "你能", "你可以", "你", "给我", "怎么样", "好吗", "吗", "呢", "吧", "呀", "啊", "嗯", "哦", "那个", "这个", "一个"});
    private static final Set<String> enFillers = SetsKt.setOf((Object[]) new String[]{"please", "can", "could", "you", "help", "me", "i", "want", "to", "the", "a", "an", "would", "like", "pls", "hey", "hi"});
    public static final int $stable = 8;

    private OmegaTitleKeywords() {
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01ac  */
    public final String extract(String raw) {
        Object element$iv;
        String string;
        String string2;
        boolean z;
        if (raw == null) {
            return null;
        }
        String t = raw;
        int tag = StringsKt.indexOf$default((CharSequence) t, "<user-attached-files>", 0, false, 6, (Object) null);
        if (tag >= 0) {
            String strSubstring = t.substring(0, tag);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            t = strSubstring;
        }
        String t2 = StringsKt.trim((CharSequence) new Regex("\\s+").replace(new Regex("[`*#>\\[\\]()_~|]").replace(new Regex("https?://\\S+").replace(t, StringUtils.SPACE), StringUtils.SPACE), StringUtils.SPACE)).toString();
        if (t2.length() == 0) {
            return null;
        }
        Iterable $this$firstOrNull$iv = new Regex("[。！？!?；;\\n]").split(t2, 0);
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (StringsKt.isBlank((String) element$iv));
        String str = (String) element$iv;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            string = t2;
        }
        String t3 = string;
        String $this$count$iv = t3;
        int count$iv = 0;
        for (int i = 0; i < $this$count$iv.length(); i++) {
            char element$iv2 = $this$count$iv.charAt(i);
            if (((19968 > element$iv2 || element$iv2 >= 40960) ? (char) 0 : (char) 1) != 0) {
                count$iv++;
            }
        }
        int cjk = count$iv;
        if (cjk >= 2) {
            String strReplace$default = t3;
            Iterable $this$forEach$iv = fillers;
            for (Object element$iv3 : $this$forEach$iv) {
                String f = (String) element$iv3;
                strReplace$default = StringsKt.replace$default(strReplace$default, f, "", false, 4, (Object) null);
            }
            String string3 = StringsKt.trim((CharSequence) new Regex("[，,、]+").replace(new Regex("^[，,、：:\\s]+|[，,、：:\\s]+$").replace(strReplace$default, ""), StringUtils.SPACE)).toString();
            if (string3.length() < 2) {
                string3 = t3;
            }
            return string3.length() > 14 ? StringsKt.trimEnd((CharSequence) StringsKt.take(string3, 14)).toString() + ToolTextTail.ELLIPSIS : string3;
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) t3, new char[]{' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (StringsKt.isBlank(it2)) {
                z = false;
            } else {
                Set<String> set = enFillers;
                String lowerCase = it2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (set.contains(StringsKt.trim(lowerCase, AbstractJsonLexerKt.COMMA, '.', AbstractJsonLexerKt.COLON))) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List words = (List) destination$iv$iv;
        String pick = StringsKt.trim(CollectionsKt.joinToString$default(CollectionsKt.take(words.isEmpty() ? StringsKt.split$default((CharSequence) t3, new char[]{' '}, false, 0, 6, (Object) null) : words, 5), StringUtils.SPACE, null, null, 0, null, null, 62, null), AbstractJsonLexerKt.COMMA, '.', AbstractJsonLexerKt.COLON, ' ');
        if (pick.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(pick.charAt(0));
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            StringBuilder sbAppend = sb.append((Object) upperCase);
            String strSubstring2 = pick.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            string2 = sbAppend.append(strSubstring2).toString();
        } else {
            string2 = pick;
        }
        String strTake = StringsKt.take(string2, 40);
        return StringsKt.isBlank(strTake) ? null : strTake;
    }
}
