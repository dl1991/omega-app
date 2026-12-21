package com.openminis.app.usage;

import androidx.collection.SieveCacheKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProviderUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toIntSaturated", "", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderUsageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int toIntSaturated(long $this$toIntSaturated) {
        return (int) RangesKt.coerceIn($this$toIntSaturated, 0L, SieveCacheKt.NodeLinkMask);
    }
}
