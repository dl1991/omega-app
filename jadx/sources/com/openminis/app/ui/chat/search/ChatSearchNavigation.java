package com.openminis.app.ui.chat.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ChatSearchEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J'\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ/\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\u0002\u0010\u0014J%\u0010\u0015\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\f¢\u0006\u0002\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchNavigation;", "", "<init>", "()V", "initialIndex", "", "count", "(I)Ljava/lang/Integer;", "step", "Lcom/openminis/app/ui/chat/search/ChatSearchNavigation$Step;", "index", "forward", "", "(Ljava/lang/Integer;IZ)Lcom/openminis/app/ui/chat/search/ChatSearchNavigation$Step;", "relocate", "previous", "Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "previousIndex", "matches", "", "(Lcom/openminis/app/ui/chat/search/ChatSearchMatch;Ljava/lang/Integer;Ljava/util/List;)Ljava/lang/Integer;", "counterText", "", "truncated", "(Ljava/lang/Integer;IZ)Ljava/lang/String;", "Step", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchNavigation {
    public static final int $stable = 0;
    public static final ChatSearchNavigation INSTANCE = new ChatSearchNavigation();

    /* JADX INFO: compiled from: ChatSearchEngine.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchNavigation$Step;", "", "index", "", "wrapped", "", "<init>", "(IZ)V", "getIndex", "()I", "getWrapped", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Step {
        public static final int $stable = 0;
        private final int index;
        private final boolean wrapped;

        public static /* synthetic */ Step copy$default(Step step, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = step.index;
            }
            if ((i2 & 2) != 0) {
                z = step.wrapped;
            }
            return step.copy(i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getWrapped() {
            return this.wrapped;
        }

        public final Step copy(int index, boolean wrapped) {
            return new Step(index, wrapped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return this.index == step.index && this.wrapped == step.wrapped;
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + Boolean.hashCode(this.wrapped);
        }

        public String toString() {
            return "Step(index=" + this.index + ", wrapped=" + this.wrapped + ")";
        }

        public Step(int index, boolean wrapped) {
            this.index = index;
            this.wrapped = wrapped;
        }

        public final int getIndex() {
            return this.index;
        }

        public final boolean getWrapped() {
            return this.wrapped;
        }
    }

    private ChatSearchNavigation() {
    }

    public final Integer initialIndex(int count) {
        if (count > 0) {
            return Integer.valueOf(count - 1);
        }
        return null;
    }

    public final Step step(Integer index, int count, boolean forward) {
        if (count <= 0) {
            return null;
        }
        boolean z = false;
        if (index == null || index.intValue() < 0 || index.intValue() >= count) {
            return new Step(forward ? 0 : count - 1, false);
        }
        boolean z2 = true;
        if (forward) {
            if (index.intValue() + 1 < count) {
                return new Step(index.intValue() + 1, false);
            }
            if (count <= 1) {
                z2 = false;
            }
            return new Step(0, z2);
        }
        if (index.intValue() > 0) {
            return new Step(index.intValue() - 1, false);
        }
        int i = count - 1;
        if (count > 1) {
            z = true;
        }
        return new Step(i, z);
    }

    public final Integer relocate(ChatSearchMatch previous, Integer previousIndex, List<ChatSearchMatch> matches) {
        int i;
        Intrinsics.checkNotNullParameter(matches, "matches");
        if (matches.isEmpty()) {
            return null;
        }
        if (previous != null && (i = matches.indexOf(previous)) >= 0) {
            return Integer.valueOf(i);
        }
        if (previousIndex == null) {
            return null;
        }
        return Integer.valueOf(RangesKt.coerceIn(previousIndex.intValue(), 0, matches.size() - 1));
    }

    public final String counterText(Integer index, int count, boolean truncated) {
        String total = truncated ? count + "+" : String.valueOf(count);
        if (index == null || count <= 0) {
            return "0/" + total;
        }
        return (index.intValue() + 1) + "/" + total;
    }
}
