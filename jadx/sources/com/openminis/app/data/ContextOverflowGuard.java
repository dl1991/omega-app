package com.openminis.app.data;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContextOverflowGuard.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/data/ContextOverflowGuard;", "", "<init>", "()V", "OVERFLOW_STATUSES", "", "", "OVERFLOW_MARKERS", "", "", "BYTE_AMBIGUOUS_MARKERS", "isContextOverflow", "", NotificationCompat.CATEGORY_STATUS, "detail", "(Ljava/lang/Integer;Ljava/lang/String;)Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextOverflowGuard {
    public static final ContextOverflowGuard INSTANCE = new ContextOverflowGuard();
    private static final Set<Integer> OVERFLOW_STATUSES = SetsKt.setOf((Object[]) new Integer[]{400, 413});
    private static final List<String> OVERFLOW_MARKERS = CollectionsKt.listOf((Object[]) new String[]{"maximum context length", "context length exceeded", "context_length_exceeded", "reduce the length of the messages", "too many tokens", "prompt is too long", "request too large", "exceeds the maximum", "input is too long", "exceeds the context window", "input exceeds the context", "exceed context limit", "上下文长度", "超出最大长度", "内容过长"});
    private static final Set<String> BYTE_AMBIGUOUS_MARKERS = SetsKt.setOf((Object[]) new String[]{"exceeds the maximum", "request too large"});
    public static final int $stable = 8;

    private ContextOverflowGuard() {
    }

    public final boolean isContextOverflow(Integer status, String detail) {
        if (status != null && OVERFLOW_STATUSES.contains(status) && detail != null) {
            String text = detail.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
            if (text != null) {
                Iterable $this$filter$iv = OVERFLOW_MARKERS;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (StringsKt.contains$default((CharSequence) text, (CharSequence) it, false, 2, (Object) null)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List hits = (List) destination$iv$iv;
                if (hits.isEmpty()) {
                    return false;
                }
                if (!StringsKt.contains$default((CharSequence) text, (CharSequence) "bytes", false, 2, (Object) null)) {
                    return true;
                }
                List $this$any$iv = hits;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    return false;
                }
                for (Object element$iv : $this$any$iv) {
                    String it2 = (String) element$iv;
                    if (!BYTE_AMBIGUOUS_MARKERS.contains(it2)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }
}
