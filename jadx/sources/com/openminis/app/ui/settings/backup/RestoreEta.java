package com.openminis.app.ui.settings.backup;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RestoreEta.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0003\u0014\u0015\u0016B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta;", "", "windowSize", "", "nowMs", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "samples", "Lkotlin/collections/ArrayDeque;", "Lcom/openminis/app/ui/settings/backup/RestoreEta$Sample;", "categoryKey", "", "update", "done", "total", "(Ljava/lang/String;ILjava/lang/Integer;)Ljava/lang/Long;", "reset", "", "Sample", "Companion", "EtaBucket", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestoreEta {
    private String categoryKey;
    private final Function0<Long> nowMs;
    private final ArrayDeque<Sample> samples;
    private final int windowSize;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public RestoreEta() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public RestoreEta(int windowSize, Function0<Long> nowMs) {
        Intrinsics.checkNotNullParameter(nowMs, "nowMs");
        this.windowSize = windowSize;
        this.nowMs = nowMs;
        this.samples = new ArrayDeque<>();
    }

    public /* synthetic */ RestoreEta(int i, AnonymousClass1 anonymousClass1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 8 : i, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RestoreEta$1, reason: invalid class name */
    /* JADX INFO: compiled from: RestoreEta.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: RestoreEta.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta$Sample;", "", "atMs", "", "done", "", "<init>", "(JI)V", "getAtMs", "()J", "getDone", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Sample {
        private final long atMs;
        private final int done;

        public static /* synthetic */ Sample copy$default(Sample sample, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = sample.atMs;
            }
            if ((i2 & 2) != 0) {
                i = sample.done;
            }
            return sample.copy(j, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDone() {
            return this.done;
        }

        public final Sample copy(long atMs, int done) {
            return new Sample(atMs, done);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sample)) {
                return false;
            }
            Sample sample = (Sample) other;
            return this.atMs == sample.atMs && this.done == sample.done;
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + Integer.hashCode(this.done);
        }

        public String toString() {
            return "Sample(atMs=" + this.atMs + ", done=" + this.done + ")";
        }

        public Sample(long atMs, int done) {
            this.atMs = atMs;
            this.done = done;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final int getDone() {
            return this.done;
        }
    }

    public final Long update(String categoryKey, int done, Integer total) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (!Intrinsics.areEqual(categoryKey, this.categoryKey)) {
            this.categoryKey = categoryKey;
            this.samples.clear();
        }
        Sample last = this.samples.lastOrNull();
        if (last != null && done < last.getDone()) {
            this.samples.clear();
        }
        this.samples.addLast(new Sample(this.nowMs.invoke().longValue(), done));
        while (this.samples.size() > this.windowSize) {
            this.samples.removeFirst();
        }
        if (total == null || total.intValue() <= 0) {
            return null;
        }
        int remaining = total.intValue() - done;
        if (remaining <= 0) {
            return 0L;
        }
        Sample first = this.samples.first();
        Sample cur = this.samples.last();
        long elapsedMs = cur.getAtMs() - first.getAtMs();
        int progressed = cur.getDone() - first.getDone();
        if (this.samples.size() < 2 || elapsedMs <= 0 || progressed <= 0) {
            return null;
        }
        double perMs = ((double) progressed) / elapsedMs;
        if (perMs <= 0.0d) {
            return null;
        }
        return Long.valueOf(RangesKt.coerceAtLeast(Math.round((((double) remaining) / perMs) / 1000.0d), 0L));
    }

    public final void reset() {
        this.samples.clear();
        this.categoryKey = null;
    }

    /* JADX INFO: compiled from: RestoreEta.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta$Companion;", "", "<init>", "()V", "bucket", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket;", "seconds", "", "(Ljava/lang/Long;)Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EtaBucket bucket(Long seconds) {
            if (seconds == null) {
                return null;
            }
            if (seconds.longValue() <= 3) {
                return EtaBucket.AlmostDone.INSTANCE;
            }
            return seconds.longValue() < 60 ? new EtaBucket.Seconds(seconds.longValue()) : new EtaBucket.MinutesSeconds(seconds.longValue() / 60, seconds.longValue() % 60);
        }
    }

    /* JADX INFO: compiled from: RestoreEta.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket;", "", "<init>", "()V", "AlmostDone", "Seconds", "MinutesSeconds", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket$AlmostDone;", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket$MinutesSeconds;", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket$Seconds;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class EtaBucket {
        public static final int $stable = 0;

        public /* synthetic */ EtaBucket(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private EtaBucket() {
        }

        /* JADX INFO: compiled from: RestoreEta.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket$AlmostDone;", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AlmostDone extends EtaBucket {
            public static final int $stable = 0;
            public static final AlmostDone INSTANCE = new AlmostDone();

            private AlmostDone() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: RestoreEta.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket$Seconds;", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket;", "seconds", "", "<init>", "(J)V", "getSeconds", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Seconds extends EtaBucket {
            public static final int $stable = 0;
            private final long seconds;

            public static /* synthetic */ Seconds copy$default(Seconds seconds, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = seconds.seconds;
                }
                return seconds.copy(j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getSeconds() {
                return this.seconds;
            }

            public final Seconds copy(long seconds) {
                return new Seconds(seconds);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Seconds) && this.seconds == ((Seconds) other).seconds;
            }

            public int hashCode() {
                return Long.hashCode(this.seconds);
            }

            public String toString() {
                return "Seconds(seconds=" + this.seconds + ")";
            }

            public Seconds(long seconds) {
                super(null);
                this.seconds = seconds;
            }

            public final long getSeconds() {
                return this.seconds;
            }
        }

        /* JADX INFO: compiled from: RestoreEta.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket$MinutesSeconds;", "Lcom/openminis/app/ui/settings/backup/RestoreEta$EtaBucket;", "minutes", "", "seconds", "<init>", "(JJ)V", "getMinutes", "()J", "getSeconds", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class MinutesSeconds extends EtaBucket {
            public static final int $stable = 0;
            private final long minutes;
            private final long seconds;

            public static /* synthetic */ MinutesSeconds copy$default(MinutesSeconds minutesSeconds, long j, long j2, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = minutesSeconds.minutes;
                }
                if ((i & 2) != 0) {
                    j2 = minutesSeconds.seconds;
                }
                return minutesSeconds.copy(j, j2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getMinutes() {
                return this.minutes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getSeconds() {
                return this.seconds;
            }

            public final MinutesSeconds copy(long minutes, long seconds) {
                return new MinutesSeconds(minutes, seconds);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MinutesSeconds)) {
                    return false;
                }
                MinutesSeconds minutesSeconds = (MinutesSeconds) other;
                return this.minutes == minutesSeconds.minutes && this.seconds == minutesSeconds.seconds;
            }

            public int hashCode() {
                return (Long.hashCode(this.minutes) * 31) + Long.hashCode(this.seconds);
            }

            public String toString() {
                return "MinutesSeconds(minutes=" + this.minutes + ", seconds=" + this.seconds + ")";
            }

            public MinutesSeconds(long minutes, long seconds) {
                super(null);
                this.minutes = minutes;
                this.seconds = seconds;
            }

            public final long getMinutes() {
                return this.minutes;
            }

            public final long getSeconds() {
                return this.seconds;
            }
        }
    }
}
