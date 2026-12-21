package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/model/ModelReply;", "", "parts", "", "Lcom/mibot/core/model/Part;", "stopReason", "Lcom/mibot/core/model/StopReason;", "usage", "Lcom/mibot/core/model/Usage;", "<init>", "(Ljava/util/List;Lcom/mibot/core/model/StopReason;Lcom/mibot/core/model/Usage;)V", "getParts", "()Ljava/util/List;", "getStopReason", "()Lcom/mibot/core/model/StopReason;", "getUsage", "()Lcom/mibot/core/model/Usage;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelReply {
    private final List<Part> parts;
    private final StopReason stopReason;
    private final Usage usage;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelReply copy$default(ModelReply modelReply, List list, StopReason stopReason, Usage usage, int i, Object obj) {
        if ((i & 1) != 0) {
            list = modelReply.parts;
        }
        if ((i & 2) != 0) {
            stopReason = modelReply.stopReason;
        }
        if ((i & 4) != 0) {
            usage = modelReply.usage;
        }
        return modelReply.copy(list, stopReason, usage);
    }

    public final List<Part> component1() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StopReason getStopReason() {
        return this.stopReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Usage getUsage() {
        return this.usage;
    }

    public final ModelReply copy(List<? extends Part> parts, StopReason stopReason, Usage usage) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        return new ModelReply(parts, stopReason, usage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelReply)) {
            return false;
        }
        ModelReply modelReply = (ModelReply) other;
        return Intrinsics.areEqual(this.parts, modelReply.parts) && this.stopReason == modelReply.stopReason && Intrinsics.areEqual(this.usage, modelReply.usage);
    }

    public int hashCode() {
        return (((this.parts.hashCode() * 31) + this.stopReason.hashCode()) * 31) + (this.usage == null ? 0 : this.usage.hashCode());
    }

    public String toString() {
        return "ModelReply(parts=" + this.parts + ", stopReason=" + this.stopReason + ", usage=" + this.usage + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelReply(List<? extends Part> parts, StopReason stopReason, Usage usage) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        this.parts = parts;
        this.stopReason = stopReason;
        this.usage = usage;
    }

    public final List<Part> getParts() {
        return this.parts;
    }

    public final StopReason getStopReason() {
        return this.stopReason;
    }

    public final Usage getUsage() {
        return this.usage;
    }
}
