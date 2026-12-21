package com.mibot.core.agent;

import com.mibot.core.model.Message;
import com.mibot.core.model.Role;
import com.mibot.core.model.Usage;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageMeter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/agent/UsageMeter;", "", "<init>", "()V", "of", "", "messages", "", "Lcom/mibot/core/model/Message;", "overhead", "scale", "", "anchorOf", "Lkotlin/Function1;", "Lcom/mibot/core/agent/UsageMeter$Anchor;", "resent", "u", "Lcom/mibot/core/model/Usage;", "estimate", "tokens", "Anchor", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageMeter {
    public static final UsageMeter INSTANCE = new UsageMeter();

    private UsageMeter() {
    }

    /* JADX INFO: compiled from: UsageMeter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/agent/UsageMeter$Anchor;", "", "usage", "Lcom/mibot/core/model/Usage;", "overhead", "", "<init>", "(Lcom/mibot/core/model/Usage;I)V", "getUsage", "()Lcom/mibot/core/model/Usage;", "getOverhead", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Anchor {
        private final int overhead;
        private final Usage usage;

        public static /* synthetic */ Anchor copy$default(Anchor anchor, Usage usage, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                usage = anchor.usage;
            }
            if ((i2 & 2) != 0) {
                i = anchor.overhead;
            }
            return anchor.copy(usage, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Usage getUsage() {
            return this.usage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOverhead() {
            return this.overhead;
        }

        public final Anchor copy(Usage usage, int overhead) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            return new Anchor(usage, overhead);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anchor)) {
                return false;
            }
            Anchor anchor = (Anchor) other;
            return Intrinsics.areEqual(this.usage, anchor.usage) && this.overhead == anchor.overhead;
        }

        public int hashCode() {
            return (this.usage.hashCode() * 31) + Integer.hashCode(this.overhead);
        }

        public String toString() {
            return "Anchor(usage=" + this.usage + ", overhead=" + this.overhead + ")";
        }

        public Anchor(Usage usage, int overhead) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            this.usage = usage;
            this.overhead = overhead;
        }

        public final int getOverhead() {
            return this.overhead;
        }

        public final Usage getUsage() {
            return this.usage;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int of$default(UsageMeter usageMeter, List list, int i, double d, Function1 function1, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            function1 = new Function1() { // from class: com.mibot.core.agent.UsageMeter.of.1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(Message it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return usageMeter.of(list, i, d, function1);
    }

    public final int of(List<Message> messages, int overhead, double scale, Function1<? super Message, Anchor> anchorOf) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(anchorOf, "anchorOf");
        ListIterator<Message> listIterator = messages.listIterator(messages.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                Message it = listIterator.previous();
                if (it.getRole() == Role.Assistant && anchorOf.invoke(it) != null) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int at = iNextIndex;
        if (at < 0) {
            return estimate(TokenEstimate.INSTANCE.of(messages) + overhead, scale);
        }
        Anchor anchorInvoke = anchorOf.invoke(messages.get(at));
        Intrinsics.checkNotNull(anchorInvoke);
        Anchor a = anchorInvoke;
        int later = TokenEstimate.INSTANCE.of(messages.subList(at + 1, messages.size())) + (overhead - a.getOverhead());
        return a.getUsage().getInputTokens() + resent(a.getUsage()) + estimate(later, scale);
    }

    public final int resent(Usage u) {
        Intrinsics.checkNotNullParameter(u, "u");
        return RangesKt.coerceAtLeast(u.getOutputTokens() - u.getReasoningTokens(), 0);
    }

    public final int estimate(int tokens, double scale) {
        return (int) Math.ceil(((double) tokens) * scale);
    }
}
