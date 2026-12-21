package com.mibot.cap.web.cdp;

import com.mibot.core.cap.web.cdp.CdpTargetInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TargetMatch.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J2\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/web/cdp/TargetMatch;", "", "<init>", "()V", "KEY", "", "markScript", "marker", "READ_SCRIPT", "CLEAR_SCRIPT", "candidates", "", "Lcom/mibot/core/cap/web/cdp/CdpTargetInfo;", "targets", "claimed", "", "tabUrl", "isMarker", "", "value", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TargetMatch {
    public static final int $stable = 0;
    public static final String CLEAR_SCRIPT = "delete window['__mikaDevtoolsMark'];1";
    public static final TargetMatch INSTANCE = new TargetMatch();
    public static final String KEY = "__mikaDevtoolsMark";
    public static final String READ_SCRIPT = "window['__mikaDevtoolsMark']||''";

    private TargetMatch() {
    }

    public final String markScript(String marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return "window['__mikaDevtoolsMark']='" + marker + "';1";
    }

    public final List<CdpTargetInfo> candidates(List<CdpTargetInfo> targets, Set<String> claimed, final String tabUrl) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(claimed, "claimed");
        List<CdpTargetInfo> $this$filter$iv = targets;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            CdpTargetInfo it = (CdpTargetInfo) element$iv$iv;
            if ((!Intrinsics.areEqual(it.getType(), "page") || it.getWebSocketDebuggerUrl() == null || claimed.contains(it.getId())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.web.cdp.TargetMatch$candidates$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                CdpTargetInfo it2 = (CdpTargetInfo) t;
                String str = tabUrl;
                Integer numValueOf = Integer.valueOf(((str == null || str.length() == 0) || !Intrinsics.areEqual(it2.getUrl(), tabUrl)) ? 1 : 0);
                CdpTargetInfo it3 = (CdpTargetInfo) t2;
                String str2 = tabUrl;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((str2 == null || str2.length() == 0) || !Intrinsics.areEqual(it3.getUrl(), tabUrl)) ? 1 : 0));
            }
        });
    }

    public final boolean isMarker(String value, String marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return (marker.length() > 0) && Intrinsics.areEqual(value, marker);
    }
}
