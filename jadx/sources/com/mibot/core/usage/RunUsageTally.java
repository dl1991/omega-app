package com.mibot.core.usage;

import androidx.core.app.NotificationCompat;
import com.mibot.core.model.Usage;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RunUsageTally.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/usage/RunUsageTally;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "<init>", "()V", "logicalCalls", "Ljava/util/concurrent/atomic/AtomicInteger;", "calls", "unreported", "httpUnreported", "input", "Ljava/util/concurrent/atomic/AtomicLong;", "output", "cached", "add", "", "usage", "Lcom/mibot/core/model/Usage;", "httpAttempts", "", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/record/RunEvent$ModelCalls;", "atMs", "", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunUsageTally extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AtomicLong cached;
    private final AtomicInteger calls;
    private final AtomicInteger httpUnreported;
    private final AtomicLong input;
    private final AtomicInteger logicalCalls;
    private final AtomicLong output;
    private final AtomicInteger unreported;

    /* JADX INFO: renamed from: com.mibot.core.usage.RunUsageTally$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RunUsageTally.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/usage/RunUsageTally$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/mibot/core/usage/RunUsageTally;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<RunUsageTally> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public RunUsageTally() {
        super(INSTANCE);
        this.logicalCalls = new AtomicInteger();
        this.calls = new AtomicInteger();
        this.unreported = new AtomicInteger();
        this.httpUnreported = new AtomicInteger();
        this.input = new AtomicLong();
        this.output = new AtomicLong();
        this.cached = new AtomicLong();
    }

    public final void add(Usage usage, int httpAttempts) {
        this.logicalCalls.incrementAndGet();
        if (usage == null) {
            this.unreported.incrementAndGet();
        }
        int attempts = RangesKt.coerceAtLeast(httpAttempts, 0);
        this.calls.addAndGet(attempts);
        this.httpUnreported.addAndGet(RangesKt.coerceAtLeast(attempts - (usage == null ? 0 : 1), 0));
        if (usage == null) {
            return;
        }
        this.input.addAndGet(usage.getInputTokens());
        this.output.addAndGet(usage.getOutputTokens());
        this.cached.addAndGet(usage.getCachedInputTokens());
    }

    public final RunEvent.ModelCalls event(long atMs) {
        return new RunEvent.ModelCalls(atMs, this.logicalCalls.get(), this.unreported.get(), this.input.get(), this.output.get(), this.cached.get(), Integer.valueOf(this.calls.get()), Integer.valueOf(this.httpUnreported.get()));
    }
}
