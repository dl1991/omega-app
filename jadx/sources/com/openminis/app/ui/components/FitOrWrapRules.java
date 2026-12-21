package com.openminis.app.ui.components;

import kotlin.Metadata;

/* JADX INFO: compiled from: FitOrWrapLine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/components/FitOrWrapRules;", "", "<init>", "()V", "fitsOnOneLine", "", "maxWidth", "", "leadWidth", "separatorWidth", "tagsWidth", "gap", "(Ljava/lang/Integer;ILjava/lang/Integer;II)Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FitOrWrapRules {
    public static final int $stable = 0;
    public static final FitOrWrapRules INSTANCE = new FitOrWrapRules();

    private FitOrWrapRules() {
    }

    public final boolean fitsOnOneLine(Integer maxWidth, int leadWidth, Integer separatorWidth, int tagsWidth, int gap) {
        int it;
        if (tagsWidth <= 0 || maxWidth == null) {
            return true;
        }
        int i = leadWidth + gap;
        if (separatorWidth != null) {
            int it2 = separatorWidth.intValue();
            it = it2 + gap;
        } else {
            it = 0;
        }
        int needed = i + it + tagsWidth;
        return needed <= maxWidth.intValue();
    }
}
