package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutputClip.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/mibot/core/tool/OutputClip;", "", "<init>", "()V", "clip", "Lkotlin/Pair;", "", "", "s", "head", "", "tail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OutputClip {
    public static final OutputClip INSTANCE = new OutputClip();

    private OutputClip() {
    }

    public static /* synthetic */ Pair clip$default(OutputClip outputClip, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 4000;
        }
        if ((i3 & 4) != 0) {
            i2 = 12000;
        }
        return outputClip.clip(str, i, i2);
    }

    public final Pair<String, Boolean> clip(String s, int head, int tail) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.length() <= head + tail) {
            return TuplesKt.to(s, false);
        }
        int h = (head <= 0 || !Character.isHighSurrogate(s.charAt(head + (-1)))) ? head : head - 1;
        int start = s.length() - tail;
        if (start < s.length() && Character.isLowSurrogate(s.charAt(start))) {
            start++;
        }
        String strSubstring = s.substring(0, h);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = s.substring(start);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring + "\n…(" + (start - h) + " characters omitted)…\n" + strSubstring2, true);
    }
}
