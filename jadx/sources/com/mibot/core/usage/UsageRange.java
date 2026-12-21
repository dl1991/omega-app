package com.mibot.core.usage;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/usage/UsageRange;", "", "Last24Hours", "LastDays", "Custom", "Lcom/mibot/core/usage/UsageRange$Custom;", "Lcom/mibot/core/usage/UsageRange$Last24Hours;", "Lcom/mibot/core/usage/UsageRange$LastDays;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UsageRange {

    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/usage/UsageRange$Last24Hours;", "Lcom/mibot/core/usage/UsageRange;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Last24Hours implements UsageRange {
        public static final Last24Hours INSTANCE = new Last24Hours();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Last24Hours)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1629088945;
        }

        public String toString() {
            return "Last24Hours";
        }

        private Last24Hours() {
        }
    }

    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/usage/UsageRange$LastDays;", "Lcom/mibot/core/usage/UsageRange;", "days", "", "<init>", "(I)V", "getDays", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LastDays implements UsageRange {
        private final int days;

        public static /* synthetic */ LastDays copy$default(LastDays lastDays, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = lastDays.days;
            }
            return lastDays.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDays() {
            return this.days;
        }

        public final LastDays copy(int days) {
            return new LastDays(days);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LastDays) && this.days == ((LastDays) other).days;
        }

        public int hashCode() {
            return Integer.hashCode(this.days);
        }

        public String toString() {
            return "LastDays(days=" + this.days + ")";
        }

        public LastDays(int days) {
            this.days = days;
        }

        public final int getDays() {
            return this.days;
        }
    }

    /* JADX INFO: compiled from: UsageQuery.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/usage/UsageRange$Custom;", "Lcom/mibot/core/usage/UsageRange;", MainScreenWatch.KEY_FROM, "Ljava/time/LocalDate;", "to", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "getFrom", "()Ljava/time/LocalDate;", "getTo", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Custom implements UsageRange {
        private final LocalDate from;
        private final LocalDate to;

        public static /* synthetic */ Custom copy$default(Custom custom, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = custom.from;
            }
            if ((i & 2) != 0) {
                localDate2 = custom.to;
            }
            return custom.copy(localDate, localDate2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getTo() {
            return this.to;
        }

        public final Custom copy(LocalDate from, LocalDate to) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            return new Custom(from, to);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custom)) {
                return false;
            }
            Custom custom = (Custom) other;
            return Intrinsics.areEqual(this.from, custom.from) && Intrinsics.areEqual(this.to, custom.to);
        }

        public int hashCode() {
            return (this.from.hashCode() * 31) + this.to.hashCode();
        }

        public String toString() {
            return "Custom(from=" + this.from + ", to=" + this.to + ")";
        }

        public Custom(LocalDate from, LocalDate to) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            this.from = from;
            this.to = to;
        }

        public final LocalDate getFrom() {
            return this.from;
        }

        public final LocalDate getTo() {
            return this.to;
        }
    }
}
