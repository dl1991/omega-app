package com.mibot.core.usage;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/mibot/core/usage/UsageBucket;", "", RootControl.KEY_START, "Ljava/time/LocalDateTime;", "tokens", "", "byProvider", "", "", "lastDay", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDateTime;JLjava/util/Map;Ljava/time/LocalDate;)V", "getStart", "()Ljava/time/LocalDateTime;", "getTokens", "()J", "getByProvider", "()Ljava/util/Map;", "getLastDay", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageBucket {
    private final Map<String, Long> byProvider;
    private final LocalDate lastDay;
    private final LocalDateTime start;
    private final long tokens;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UsageBucket copy$default(UsageBucket usageBucket, LocalDateTime localDateTime, long j, Map map, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = usageBucket.start;
        }
        if ((i & 2) != 0) {
            j = usageBucket.tokens;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            map = usageBucket.byProvider;
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            localDate = usageBucket.lastDay;
        }
        return usageBucket.copy(localDateTime, j2, map2, localDate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTokens() {
        return this.tokens;
    }

    public final Map<String, Long> component3() {
        return this.byProvider;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getLastDay() {
        return this.lastDay;
    }

    public final UsageBucket copy(LocalDateTime start, long tokens, Map<String, Long> byProvider, LocalDate lastDay) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(byProvider, "byProvider");
        return new UsageBucket(start, tokens, byProvider, lastDay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageBucket)) {
            return false;
        }
        UsageBucket usageBucket = (UsageBucket) other;
        return Intrinsics.areEqual(this.start, usageBucket.start) && this.tokens == usageBucket.tokens && Intrinsics.areEqual(this.byProvider, usageBucket.byProvider) && Intrinsics.areEqual(this.lastDay, usageBucket.lastDay);
    }

    public int hashCode() {
        return (((((this.start.hashCode() * 31) + Long.hashCode(this.tokens)) * 31) + this.byProvider.hashCode()) * 31) + (this.lastDay == null ? 0 : this.lastDay.hashCode());
    }

    public String toString() {
        return "UsageBucket(start=" + this.start + ", tokens=" + this.tokens + ", byProvider=" + this.byProvider + ", lastDay=" + this.lastDay + ")";
    }

    public UsageBucket(LocalDateTime start, long tokens, Map<String, Long> byProvider, LocalDate lastDay) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(byProvider, "byProvider");
        this.start = start;
        this.tokens = tokens;
        this.byProvider = byProvider;
        this.lastDay = lastDay;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UsageBucket(LocalDateTime localDateTime, long j, Map map, LocalDate localDate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Map mapEmptyMap;
        LocalDate localDate2;
        if ((i & 4) == 0) {
            mapEmptyMap = map;
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if ((i & 8) == 0) {
            localDate2 = localDate;
        } else {
            localDate2 = null;
        }
        this(localDateTime, j, mapEmptyMap, localDate2);
    }

    public final LocalDateTime getStart() {
        return this.start;
    }

    public final long getTokens() {
        return this.tokens;
    }

    public final Map<String, Long> getByProvider() {
        return this.byProvider;
    }

    public final LocalDate getLastDay() {
        return this.lastDay;
    }
}
