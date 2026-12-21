package com.openminis.app.backup.remote;

import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.logging.AppLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RcloneRpcTracker.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001e0\u0018¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006#"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRpcTracker;", "", "<init>", "()V", "TAG", "", "nextToken", "Ljava/util/concurrent/atomic/AtomicLong;", "inFlight", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/backup/remote/RcloneRpcTracker$InFlight;", "inFlightCount", "", "getInFlightCount", "()I", "log", "Lkotlin/Function1;", "", "getLog$app_githubDebug", "()Lkotlin/jvm/functions/Function1;", "setLog$app_githubDebug", "(Lkotlin/jvm/functions/Function1;)V", "clock", "Lkotlin/Function0;", "getClock$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setClock$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "track", ExifInterface.GPS_DIRECTION_TRUE, "method", "block", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "InFlight", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneRpcTracker {
    private static final String TAG = "Rclone";
    public static final RcloneRpcTracker INSTANCE = new RcloneRpcTracker();
    private static final AtomicLong nextToken = new AtomicLong();
    private static final ConcurrentHashMap<Long, InFlight> inFlight = new ConcurrentHashMap<>();
    private static volatile Function1<? super String, Unit> log = new Function1() { // from class: com.openminis.app.backup.remote.RcloneRpcTracker$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RcloneRpcTracker.log$lambda$0((String) obj);
        }
    };
    private static volatile Function0<Long> clock = new Function0() { // from class: com.openminis.app.backup.remote.RcloneRpcTracker$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    };
    public static final int $stable = 8;

    private RcloneRpcTracker() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RcloneRpcTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneRpcTracker$InFlight;", "", "method", "", "startMs", "", "<init>", "(Ljava/lang/String;J)V", "getMethod", "()Ljava/lang/String;", "getStartMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class InFlight {
        private final String method;
        private final long startMs;

        public static /* synthetic */ InFlight copy$default(InFlight inFlight, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = inFlight.method;
            }
            if ((i & 2) != 0) {
                j = inFlight.startMs;
            }
            return inFlight.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getStartMs() {
            return this.startMs;
        }

        public final InFlight copy(String method, long startMs) {
            Intrinsics.checkNotNullParameter(method, "method");
            return new InFlight(method, startMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InFlight)) {
                return false;
            }
            InFlight inFlight = (InFlight) other;
            return Intrinsics.areEqual(this.method, inFlight.method) && this.startMs == inFlight.startMs;
        }

        public int hashCode() {
            return (this.method.hashCode() * 31) + Long.hashCode(this.startMs);
        }

        public String toString() {
            return "InFlight(method=" + this.method + ", startMs=" + this.startMs + ")";
        }

        public InFlight(String method, long startMs) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.method = method;
            this.startMs = startMs;
        }

        public final String getMethod() {
            return this.method;
        }

        public final long getStartMs() {
            return this.startMs;
        }
    }

    public final int getInFlightCount() {
        return inFlight.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit log$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(TAG, it);
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getLog$app_githubDebug() {
        return log;
    }

    public final void setLog$app_githubDebug(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        log = function1;
    }

    public final Function0<Long> getClock$app_githubDebug() {
        return clock;
    }

    public final void setClock$app_githubDebug(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        clock = function0;
    }

    public final <T> T track(String method, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(block, "block");
        long token = nextToken.incrementAndGet();
        final long start = clock.invoke().longValue();
        inFlight.put(Long.valueOf(token), new InFlight(method, start));
        Map $this$filterKeys$iv = inFlight;
        LinkedHashMap result$iv = new LinkedHashMap();
        Iterator<Map.Entry<Long, InFlight>> it = $this$filterKeys$iv.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Long, InFlight> next = it.next();
            long it2 = next.getKey().longValue();
            if (it2 != token) {
                result$iv.put(next.getKey(), next.getValue());
                $this$filterKeys$iv = $this$filterKeys$iv;
            }
        }
        Collection others = result$iv.values();
        boolean concurrent = !others.isEmpty();
        if (concurrent) {
            log.invoke("[Rclone] concurrent RPC enter: " + method + " with " + (others.size() + 1) + " in flight; others=" + CollectionsKt.joinToString$default(others, null, "[", "]", 0, null, new Function1() { // from class: com.openminis.app.backup.remote.RcloneRpcTracker$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RcloneRpcTracker.track$lambda$3(start, (RcloneRpcTracker.InFlight) obj);
                }
            }, 25, null));
        }
        try {
            return block.invoke();
        } finally {
            inFlight.remove(Long.valueOf(token));
            if (concurrent) {
                log.invoke("[Rclone] concurrent RPC exit: " + method + " after " + (clock.invoke().longValue() - start) + "ms; " + inFlight.size() + " still in flight");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence track$lambda$3(long $start, InFlight it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMethod() + StringUtils.SPACE + ($start - it.getStartMs()) + "ms";
    }
}
