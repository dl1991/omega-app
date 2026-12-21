package com.openminis.app.service;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthWaitKeepAlive.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0012\u001a\u00020\u0003J\r\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/service/OAuthWaitFlows;", "", "maxHoldMs", "", "<init>", "(J)V", "flows", "Ljava/util/LinkedHashMap;", "", "Lcom/openminis/app/service/OAuthWaitFlows$Flow;", "Lkotlin/collections/LinkedHashMap;", "count", "", "getCount", "()I", "add", "id", HelperHandoff.KEY_REASON, MainScreenWatch.KEY_NOW, "remove", "", "prune", "", "nextDeadline", "()Ljava/lang/Long;", "clear", "Flow", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthWaitFlows {
    public static final int $stable = 8;
    private final LinkedHashMap<String, Flow> flows = new LinkedHashMap<>();
    private final long maxHoldMs;

    public OAuthWaitFlows(long maxHoldMs) {
        this.maxHoldMs = maxHoldMs;
    }

    /* JADX INFO: compiled from: OAuthWaitKeepAlive.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/service/OAuthWaitFlows$Flow;", "", HelperHandoff.KEY_REASON, "", "deadline", "", "<init>", "(Ljava/lang/String;J)V", "getReason", "()Ljava/lang/String;", "getDeadline", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Flow {
        private final long deadline;
        private final String reason;

        public static /* synthetic */ Flow copy$default(Flow flow, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = flow.reason;
            }
            if ((i & 2) != 0) {
                j = flow.deadline;
            }
            return flow.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDeadline() {
            return this.deadline;
        }

        public final Flow copy(String reason, long deadline) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Flow(reason, deadline);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flow)) {
                return false;
            }
            Flow flow = (Flow) other;
            return Intrinsics.areEqual(this.reason, flow.reason) && this.deadline == flow.deadline;
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + Long.hashCode(this.deadline);
        }

        public String toString() {
            return "Flow(reason=" + this.reason + ", deadline=" + this.deadline + ")";
        }

        public Flow(String reason, long deadline) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.deadline = deadline;
        }

        public final long getDeadline() {
            return this.deadline;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    public final int getCount() {
        return this.flows.size();
    }

    public final int add(String id, String reason, long now) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.flows.put(id, new Flow(reason, this.maxHoldMs + now));
        return this.flows.size();
    }

    public final boolean remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.flows.remove(id) != null;
    }

    public final List<String> prune(long now) {
        Map $this$filterValues$iv = this.flows;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, Flow> entry : $this$filterValues$iv.entrySet()) {
            Flow it = entry.getValue();
            if (it.getDeadline() <= now) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap expired = result$iv;
        Iterable $this$forEach$iv = expired.keySet();
        for (Object element$iv : $this$forEach$iv) {
            String it2 = (String) element$iv;
            this.flows.remove(it2);
        }
        Iterable $this$forEach$iv2 = expired.values();
        Iterable $this$map$iv = $this$forEach$iv2;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Flow it3 = (Flow) item$iv$iv;
            destination$iv$iv.add(it3.getReason());
        }
        return (List) destination$iv$iv;
    }

    public final Long nextDeadline() {
        Long l;
        Collection<Flow> collectionValues = this.flows.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        if (it.hasNext()) {
            Flow it2 = (Flow) it.next();
            Long lValueOf = Long.valueOf(it2.getDeadline());
            while (it.hasNext()) {
                Flow it3 = (Flow) it.next();
                Long lValueOf2 = Long.valueOf(it3.getDeadline());
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        return l;
    }

    public final int clear() {
        int n = this.flows.size();
        this.flows.clear();
        return n;
    }
}
