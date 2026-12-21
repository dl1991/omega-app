package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Args.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"REF_RE", "Lkotlin/text/Regex;", "PAGE_REF_RE", "getPAGE_REF_RE", "()Lkotlin/text/Regex;", "LOCATED_REF", "getLOCATED_REF", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ArgsKt {
    private static final Regex REF_RE = new Regex("^@[ev][1-9]\\d*$");
    private static final Regex PAGE_REF_RE = new Regex("^@e[1-9]\\d*$");
    private static final Regex LOCATED_REF = new Regex("^@v[1-9]\\d*$");

    public static final Regex getPAGE_REF_RE() {
        return PAGE_REF_RE;
    }

    public static final Regex getLOCATED_REF() {
        return LOCATED_REF;
    }
}
