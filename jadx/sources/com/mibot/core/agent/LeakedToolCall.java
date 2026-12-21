package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LeakedToolCall.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/agent/LeakedToolCall;", "", "<init>", "()V", "MARKERS", "", "", "find", "text", "toolNames", "", "wholeWord", "Lkotlin/text/Regex;", HintConstants.AUTOFILL_HINT_NAME, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeakedToolCall {
    public static final LeakedToolCall INSTANCE = new LeakedToolCall();
    private static final List<String> MARKERS = CollectionsKt.listOf((Object[]) new String[]{"<tool_call>", "<function=", "<|python_tag|>", "[TOOL_CALLS]", "<｜tool▁calls▁begin｜>", "<｜tool▁call▁begin｜>", "<|tool_calls_section_begin|>", "<|tool_call_begin|>"});

    private LeakedToolCall() {
    }

    public final String find(String text, Collection<String> toolNames) {
        Object minElem$iv;
        Object text2 = text;
        Intrinsics.checkNotNullParameter(text2, "text");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Iterable $this$mapNotNull$iv = MARKERS;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            String m = (String) element$iv$iv$iv;
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) text2, m, 0, false, 6, (Object) null));
            int it2 = numValueOf.intValue();
            Integer num = it2 >= 0 ? numValueOf : null;
            if (num != null) {
                destination$iv$iv.add(num);
            }
        }
        Integer num2 = (Integer) CollectionsKt.minOrNull(destination$iv$iv);
        if (num2 == null) {
            return null;
        }
        int start = num2.intValue();
        Collection<String> $this$filter$iv = toolNames;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it3 = (String) element$iv$iv;
            if (it3.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
            String name = (String) element$iv$iv$iv2;
            MatchResult it4 = INSTANCE.wholeWord(name).find((CharSequence) text2, start);
            Pair pair = it4 != null ? TuplesKt.to(name, Integer.valueOf(it4.getRange().getFirst())) : null;
            if (pair != null) {
                destination$iv$iv3.add(pair);
            }
            text2 = text;
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv3;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Pair it5 = (Pair) minElem$iv;
                int minValue$iv = ((Number) it5.getSecond()).intValue();
                do {
                    Object e$iv = iterator$iv.next();
                    Pair it6 = (Pair) e$iv;
                    int v$iv = ((Number) it6.getSecond()).intValue();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Pair pair2 = (Pair) minElem$iv;
        if (pair2 != null) {
            return (String) pair2.getFirst();
        }
        return null;
    }

    private final Regex wholeWord(String name) {
        return new Regex("(?<![A-Za-z0-9_])" + Regex.INSTANCE.escape(name) + "(?![A-Za-z0-9_])");
    }
}
