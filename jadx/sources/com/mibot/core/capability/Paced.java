package com.mibot.core.capability;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Capability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/capability/Paced;", "", "waitMs", "", "idleScrolls", "", "stop", "Lcom/mibot/core/tool/ToolExecution;", "<init>", "(JILcom/mibot/core/tool/ToolExecution;)V", "getWaitMs", "()J", "getIdleScrolls", "()I", "getStop", "()Lcom/mibot/core/tool/ToolExecution;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Paced {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Paced NONE = new Paced(0, 0, null, 7, null);
    private final int idleScrolls;
    private final ToolExecution stop;
    private final long waitMs;

    public Paced() {
        this(0L, 0, null, 7, null);
    }

    /* JADX INFO: compiled from: Capability.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/capability/Paced$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/mibot/core/capability/Paced;", "getNONE", "()Lcom/mibot/core/capability/Paced;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Paced getNONE() {
            return Paced.NONE;
        }
    }

    public Paced(long waitMs, int idleScrolls, ToolExecution stop) {
        this.waitMs = waitMs;
        this.idleScrolls = idleScrolls;
        this.stop = stop;
    }

    public /* synthetic */ Paced(long j, int i, ToolExecution toolExecution, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : toolExecution);
    }

    public final int getIdleScrolls() {
        return this.idleScrolls;
    }

    public final ToolExecution getStop() {
        return this.stop;
    }

    public final long getWaitMs() {
        return this.waitMs;
    }
}
