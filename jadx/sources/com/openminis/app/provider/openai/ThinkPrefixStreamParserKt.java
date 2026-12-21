package com.openminis.app.provider.openai;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ThinkPrefixStreamParser.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0000\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0082\b¨\u0006\u0007"}, d2 = {"indexOfFirst", "", "", "predicate", "Lkotlin/Function1;", "", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThinkPrefixStreamParserKt {
    private static final int indexOfFirst(CharSequence $this$indexOfFirst, Function1<? super Character, Boolean> function1) {
        int length = $this$indexOfFirst.length();
        for (int i = 0; i < length; i++) {
            if (function1.invoke(Character.valueOf($this$indexOfFirst.charAt(i))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }
}
