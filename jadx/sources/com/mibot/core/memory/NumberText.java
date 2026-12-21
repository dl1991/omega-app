package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: NumberText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/memory/NumberText;", "", "<init>", "()V", "CN_DIGIT", "", "", "CN_RUN", "Lkotlin/text/Regex;", "getCN_RUN", "()Lkotlin/text/Regex;", "SEPARATED", "MIN_SEPARATED", "", "collapse", "", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NumberText {
    private static final int MIN_SEPARATED = 3;
    public static final NumberText INSTANCE = new NumberText();
    private static final Map<Character, Character> CN_DIGIT = MapsKt.mapOf(TuplesKt.to((char) 38646, '0'), TuplesKt.to((char) 12295, '0'), TuplesKt.to((char) 19968, '1'), TuplesKt.to((char) 20108, '2'), TuplesKt.to((char) 19977, '3'), TuplesKt.to((char) 22235, '4'), TuplesKt.to((char) 20116, '5'), TuplesKt.to((char) 20845, '6'), TuplesKt.to((char) 19971, '7'), TuplesKt.to((char) 20843, '8'), TuplesKt.to((char) 20061, '9'));
    private static final Regex CN_RUN = new Regex("[零〇一二三四五六七八九十百千]{3,}");
    private static final Regex SEPARATED = new Regex("\\d(?:[\\s\\-.,]*\\d)+");

    private NumberText() {
    }

    public final Regex getCN_RUN() {
        return CN_RUN;
    }

    public final String collapse(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Regex regex = CN_RUN;
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        String t = regex.replace(strNormalize, new Function1() { // from class: com.mibot.core.memory.NumberText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NumberText.collapse$lambda$2((MatchResult) obj);
            }
        });
        return SEPARATED.replace(t, new Function1() { // from class: com.mibot.core.memory.NumberText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NumberText.collapse$lambda$3((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence collapse$lambda$2(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        CharSequence $this$mapNotNull$iv = m.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (int i = 0; i < $this$mapNotNull$iv.length(); i++) {
            char element$iv$iv$iv = $this$mapNotNull$iv.charAt(i);
            Character ch = CN_DIGIT.get(Character.valueOf(element$iv$iv$iv));
            if (ch != null) {
                destination$iv$iv.add(ch);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = m.getValue();
        }
        return strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence collapse$lambda$3(MatchResult m) throws IOException {
        Intrinsics.checkNotNullParameter(m, "m");
        CharSequence $this$filterTo$iv$iv = m.getValue();
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
        return $this$filter$iv.length() >= 3 ? $this$filter$iv : m.getValue();
    }
}
