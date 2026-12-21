package com.openminis.app.ui.chat;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ContextUsageHint.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/TokenCountFormatter;", "", "<init>", "()V", "short", "", "count", "", "sizePair", "usage", "Lcom/openminis/app/ui/chat/ContextUsage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenCountFormatter {
    public static final int $stable = 0;
    public static final TokenCountFormatter INSTANCE = new TokenCountFormatter();

    private TokenCountFormatter() {
    }

    /* JADX INFO: renamed from: short, reason: not valid java name */
    public final String m10918short(int count) {
        if (count < 1000) {
            return String.valueOf(count);
        }
        double k = ((double) count) / 1000.0d;
        if (k % 1.0d == 0.0d) {
            return ((int) k) + "k";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(k)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String sizePair(ContextUsage usage) {
        Intrinsics.checkNotNullParameter(usage, "usage");
        return m10918short(usage.getUsedTokens()) + " / " + m10918short(usage.getWindowTokens());
    }
}
