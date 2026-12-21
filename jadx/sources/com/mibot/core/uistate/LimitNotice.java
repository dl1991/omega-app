package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LimitNotice.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/uistate/LimitNotice;", "", "<init>", "()V", "WORDS", "", "", "getWORDS", "()Ljava/util/List;", "REACHED", "Lkotlin/text/Regex;", "MAX_CHARS", "", "find", "before", "Lcom/mibot/core/uistate/ScreenSnapshot;", "after", "texts", "s", "compact", "t", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LimitNotice {
    private static final int MAX_CHARS = 120;
    public static final LimitNotice INSTANCE = new LimitNotice();
    private static final List<String> WORDS = CollectionsKt.listOf((Object[]) new String[]{"次数已用完", "次数用完", "机会已用完", "额度已用完", "已达上限", "已达到上限", "达到上限", "超过上限", "超出上限", "明天再来", "明日再来", "明天再试", "明日再试", "操作过于频繁", "操作太频繁", "操作频繁", "请求过于频繁", "访问过于频繁", "limitreached", "reachedthelimit", "reachedyourlimit", "reachedthedailylimit", "reachedyourdailylimit", "dailylimit", "tryagaintomorrow", "comebacktomorrow", "toomanyrequests", "doingthattoooften"});
    private static final Regex REACHED = new Regex("(已达|达到|超过|超出)[^，,。.!！?？]{0,6}上限");

    private LimitNotice() {
    }

    public final List<String> getWORDS() {
        return WORDS;
    }

    public final String find(ScreenSnapshot before, ScreenSnapshot after) {
        Object element$iv;
        boolean z;
        boolean z2;
        if (after == null) {
            return null;
        }
        Iterable iterableTexts = before != null ? texts(before) : null;
        if (iterableTexts == null) {
            iterableTexts = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = iterableTexts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(compact(p0));
        }
        Set earlier = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$firstOrNull$iv = texts(after);
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            String t = (String) element$iv;
            String c = INSTANCE.compact(t);
            z = false;
            if (c.length() <= 120 && !earlier.contains(c)) {
                Iterable $this$any$iv = WORDS;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        String it3 = (String) element$iv2;
                        if (StringsKt.contains$default((CharSequence) c, (CharSequence) it3, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2 || REACHED.containsMatchIn(c)) {
                    z = true;
                }
            }
        } while (!z);
        String str = (String) element$iv;
        if (str != null) {
            return StringsKt.trim((CharSequence) str).toString();
        }
        return null;
    }

    private final List<String> texts(ScreenSnapshot s) {
        PageDialog dialog;
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement it = (UiElement) element$iv$iv;
            if ((it.getEditable() || it.getHint() || StringsKt.isBlank(it.getName())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((UiElement) item$iv$iv).getName());
        }
        Collection collection = (List) destination$iv$iv2;
        WebInfo web = s.getWeb();
        return CollectionsKt.plus(collection, (Iterable) CollectionsKt.listOfNotNull((web == null || (dialog = web.getDialog()) == null) ? null : dialog.getMessage()));
    }

    private final String compact(String t) throws IOException {
        String $this$filterNotTo$iv$iv = t;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String lowerCase = $this$filterNot$iv.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
