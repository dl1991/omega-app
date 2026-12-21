package com.openminis.app.ui.chat;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingFade.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fJ\r\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/FadeShownText;", "", "<init>", "()V", "MAX_FRAGMENTS", "", "TEXTS_PER_FRAGMENT", "shown", "com/openminis/app/ui/chat/FadeShownText$shown$1", "Lcom/openminis/app/ui/chat/FadeShownText$shown$1;", "get", "", "", "key", "put", "", "text", "clearForTests", "clearForTests$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FadeShownText {
    public static final int $stable = 0;
    private static final int MAX_FRAGMENTS = 64;
    private static final int TEXTS_PER_FRAGMENT = 6;
    public static final FadeShownText INSTANCE = new FadeShownText();
    private static final FadeShownText$shown$1 shown = new FadeShownText$shown$1();

    private FadeShownText() {
    }

    public final List<String> get(String key) {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (shown) {
            ArrayDeque arrayDeque = (ArrayDeque) shown.get((Object) key);
            if (arrayDeque == null || (listEmptyList = CollectionsKt.toList(arrayDeque)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        return listEmptyList;
    }

    public final void put(String key, String text) {
        ArrayDeque<String> arrayDeque;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return;
        }
        synchronized (shown) {
            Map $this$getOrPut$iv = shown;
            ArrayDeque<String> arrayDeque2 = $this$getOrPut$iv.get(key);
            if (arrayDeque2 == null) {
                arrayDeque = new ArrayDeque<>();
                $this$getOrPut$iv.put(key, arrayDeque);
            } else {
                arrayDeque = arrayDeque2;
            }
            ArrayDeque<String> arrayDeque3 = arrayDeque;
            String head = arrayDeque3.firstOrNull();
            if (head != null && (StringsKt.startsWith$default(text, head, false, 2, (Object) null) || StringsKt.startsWith$default(head, text, false, 2, (Object) null))) {
                if (text.length() >= head.length()) {
                    arrayDeque3.set(0, text);
                }
            } else {
                arrayDeque3.addFirst(text);
                while (arrayDeque3.size() > 6) {
                    arrayDeque3.removeLast();
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clearForTests$app_githubDebug() {
        synchronized (shown) {
            shown.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
