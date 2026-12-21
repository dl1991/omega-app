package com.openminis.app.quota;

import com.openminis.app.logging.AppLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuotaStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ,\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000eH\u0002¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/quota/QuotaObservationSink;", "", "<init>", "()V", "recordAnthropicResponse", "", "instanceId", "", "headers", "Lokhttp3/Headers;", "recordCodexResponse", "observe", "vendor", "Lcom/openminis/app/quota/QuotaVendor;", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaObservationSink {
    public static final int $stable = 0;
    public static final QuotaObservationSink INSTANCE = new QuotaObservationSink();

    private QuotaObservationSink() {
    }

    public final void recordAnthropicResponse(String instanceId, Headers headers) {
        boolean z;
        String it;
        HashMap map;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (instanceId == null) {
            return;
        }
        HashMap map2 = null;
        int i = 0;
        int size = headers.size();
        while (true) {
            z = false;
            if (i >= size) {
                break;
            }
            String key = headers.name(i).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
            if (StringsKt.startsWith$default(key, "anthropic-ratelimit-", false, 2, (Object) null)) {
                if (map2 == null) {
                    HashMap it2 = new HashMap();
                    map = it2;
                    map2 = it2;
                } else {
                    map = map2;
                }
                map2.put(key, headers.value(i));
                map2 = map;
            }
            i++;
        }
        if (map2 == null) {
            return;
        }
        HashMap h = map2;
        Iterable iterableKeySet = h.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$none$iv = iterableKeySet;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it3 = $this$none$iv.iterator();
            do {
                if (it3.hasNext()) {
                    Object element$iv = it3.next();
                    it = (String) element$iv;
                    Intrinsics.checkNotNull(it);
                } else {
                    z = true;
                    break;
                }
            } while (!StringsKt.startsWith$default(it, ClaudeSubscriptionQuotaAdapter.HEADER_PREFIX, false, 2, (Object) null));
        } else {
            z = true;
        }
        if (z) {
            return;
        }
        observe(instanceId, QuotaVendor.claudeSubscription, h);
    }

    public final void recordCodexResponse(String instanceId, Headers headers) {
        boolean z;
        String it;
        HashMap map;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (instanceId == null) {
            return;
        }
        HashMap map2 = null;
        int i = 0;
        int size = headers.size();
        while (true) {
            z = false;
            if (i >= size) {
                break;
            }
            String key = headers.name(i).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
            if (StringsKt.startsWith$default(key, CodexSubscriptionQuotaAdapter.HEADER_PREFIX, false, 2, (Object) null)) {
                if (map2 == null) {
                    HashMap it2 = new HashMap();
                    map = it2;
                    map2 = it2;
                } else {
                    map = map2;
                }
                map2.put(key, headers.value(i));
                map2 = map;
            }
            i++;
        }
        if (map2 == null) {
            return;
        }
        HashMap h = map2;
        Iterable iterableKeySet = h.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$none$iv = iterableKeySet;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it3 = $this$none$iv.iterator();
            do {
                if (it3.hasNext()) {
                    Object element$iv = it3.next();
                    it = (String) element$iv;
                    Intrinsics.checkNotNull(it);
                } else {
                    z = true;
                    break;
                }
            } while (!StringsKt.endsWith$default(it, "-used-percent", false, 2, (Object) null));
        } else {
            z = true;
        }
        if (z) {
            return;
        }
        observe(instanceId, QuotaVendor.codexSubscription, h);
    }

    private final void observe(String instanceId, QuotaVendor vendor, Map<String, String> headers) {
        try {
            QuotaStore.INSTANCE.observeSubscriptionHeaders(instanceId, vendor, headers);
        } catch (Exception e) {
            AppLogger.INSTANCE.warning("Quota", "[Quota] header observation dropped vendor=" + vendor.name() + ": " + e.getClass().getSimpleName() + StringUtils.SPACE + e.getMessage());
        }
    }
}
