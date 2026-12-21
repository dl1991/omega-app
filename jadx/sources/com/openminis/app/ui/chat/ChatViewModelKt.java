package com.openminis.app.ui.chat;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"warmUpBudget", "", "window", "compactThreshold", "ratio", "", "fixedTokens", "(Ljava/lang/Integer;Ljava/lang/Integer;DI)Ljava/lang/Integer;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatViewModelKt {
    public static final Integer warmUpBudget(Integer window, Integer compactThreshold, double ratio, int fixedTokens) {
        if (window != null) {
            int it = window.intValue();
            Integer num = it > 0 ? window : null;
            if (num != null) {
                int w = num.intValue();
                if (compactThreshold == null) {
                    return null;
                }
                int threshold = compactThreshold.intValue();
                if (fixedTokens <= 0) {
                    return null;
                }
                int line = threshold > 0 ? threshold : w;
                return Integer.valueOf(((int) (((double) line) / ratio)) - fixedTokens);
            }
        }
        return null;
    }
}
