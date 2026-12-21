package com.mibot.core.usage;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModelHttpAttempts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/mibot/core/usage/ModelHttpAttempts;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "<init>", "()V", "count", "Ljava/util/concurrent/atomic/AtomicInteger;", "started", "", "getStarted", "()I", RootControl.KEY_START, "", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelHttpAttempts extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AtomicInteger count;

    /* JADX INFO: renamed from: com.mibot.core.usage.ModelHttpAttempts$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ModelHttpAttempts.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/usage/ModelHttpAttempts$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/mibot/core/usage/ModelHttpAttempts;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<ModelHttpAttempts> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ModelHttpAttempts() {
        super(INSTANCE);
        this.count = new AtomicInteger();
    }

    public final int getStarted() {
        return this.count.get();
    }

    public final void start() {
        this.count.incrementAndGet();
    }
}
