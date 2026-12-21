package com.mibot.core.agent;

import com.mibot.core.model.Message;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextCompressor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/agent/Compressed;", "", "messages", "", "Lcom/mibot/core/model/Message;", "foldedSteps", "", "estimate", "rewritten", "", "<init>", "(Ljava/util/List;IIZ)V", "getMessages", "()Ljava/util/List;", "getFoldedSteps", "()I", "getEstimate", "getRewritten", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Compressed {
    private final int estimate;
    private final int foldedSteps;
    private final List<Message> messages;
    private final boolean rewritten;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Compressed copy$default(Compressed compressed, List list, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = compressed.messages;
        }
        if ((i3 & 2) != 0) {
            i = compressed.foldedSteps;
        }
        if ((i3 & 4) != 0) {
            i2 = compressed.estimate;
        }
        if ((i3 & 8) != 0) {
            z = compressed.rewritten;
        }
        return compressed.copy(list, i, i2, z);
    }

    public final List<Message> component1() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFoldedSteps() {
        return this.foldedSteps;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEstimate() {
        return this.estimate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRewritten() {
        return this.rewritten;
    }

    public final Compressed copy(List<Message> messages, int foldedSteps, int estimate, boolean rewritten) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new Compressed(messages, foldedSteps, estimate, rewritten);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Compressed)) {
            return false;
        }
        Compressed compressed = (Compressed) other;
        return Intrinsics.areEqual(this.messages, compressed.messages) && this.foldedSteps == compressed.foldedSteps && this.estimate == compressed.estimate && this.rewritten == compressed.rewritten;
    }

    public int hashCode() {
        return (((((this.messages.hashCode() * 31) + Integer.hashCode(this.foldedSteps)) * 31) + Integer.hashCode(this.estimate)) * 31) + Boolean.hashCode(this.rewritten);
    }

    public String toString() {
        return "Compressed(messages=" + this.messages + ", foldedSteps=" + this.foldedSteps + ", estimate=" + this.estimate + ", rewritten=" + this.rewritten + ")";
    }

    public Compressed(List<Message> messages, int foldedSteps, int estimate, boolean rewritten) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.messages = messages;
        this.foldedSteps = foldedSteps;
        this.estimate = estimate;
        this.rewritten = rewritten;
    }

    public /* synthetic */ Compressed(List list, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, (i3 & 4) != 0 ? TokenEstimate.INSTANCE.of((List<Message>) list) : i2, (i3 & 8) != 0 ? false : z);
    }

    public final List<Message> getMessages() {
        return this.messages;
    }

    public final int getFoldedSteps() {
        return this.foldedSteps;
    }

    public final int getEstimate() {
        return this.estimate;
    }

    public final boolean getRewritten() {
        return this.rewritten;
    }
}
