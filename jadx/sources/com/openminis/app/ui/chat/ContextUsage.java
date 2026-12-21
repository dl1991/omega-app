package com.openminis.app.ui.chat;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ContextUsageHint.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/ui/chat/ContextUsage;", "", "usedTokens", "", "windowTokens", "<init>", "(II)V", "getUsedTokens", "()I", "getWindowTokens", "fraction", "", "getFraction", "()D", "percent", "getPercent", "tier", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "getTier", "()Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Tier", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContextUsage {
    public static final int $stable = 0;
    public static final double CRITICAL_FRACTION = 0.8d;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final double WARNING_FRACTION = 0.7d;
    private final int usedTokens;
    private final int windowTokens;

    public static /* synthetic */ ContextUsage copy$default(ContextUsage contextUsage, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = contextUsage.usedTokens;
        }
        if ((i3 & 2) != 0) {
            i2 = contextUsage.windowTokens;
        }
        return contextUsage.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUsedTokens() {
        return this.usedTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWindowTokens() {
        return this.windowTokens;
    }

    public final ContextUsage copy(int usedTokens, int windowTokens) {
        return new ContextUsage(usedTokens, windowTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextUsage)) {
            return false;
        }
        ContextUsage contextUsage = (ContextUsage) other;
        return this.usedTokens == contextUsage.usedTokens && this.windowTokens == contextUsage.windowTokens;
    }

    public int hashCode() {
        return (Integer.hashCode(this.usedTokens) * 31) + Integer.hashCode(this.windowTokens);
    }

    public String toString() {
        return "ContextUsage(usedTokens=" + this.usedTokens + ", windowTokens=" + this.windowTokens + ")";
    }

    public ContextUsage(int usedTokens, int windowTokens) {
        this.usedTokens = usedTokens;
        this.windowTokens = windowTokens;
    }

    public final int getUsedTokens() {
        return this.usedTokens;
    }

    public final int getWindowTokens() {
        return this.windowTokens;
    }

    public final double getFraction() {
        if (this.windowTokens > 0) {
            return ((double) this.usedTokens) / ((double) this.windowTokens);
        }
        return 0.0d;
    }

    public final int getPercent() {
        return (int) Math.round(getFraction() * ((double) 100));
    }

    public final Tier getTier() {
        if (getFraction() >= 0.8d) {
            return Tier.CRITICAL;
        }
        return getFraction() >= 0.7d ? Tier.WARNING : Tier.NORMAL;
    }

    /* JADX INFO: compiled from: ContextUsageHint.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "", "rank", "", "<init>", "(Ljava/lang/String;II)V", "getRank", "()I", "NORMAL", "WARNING", "CRITICAL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Tier {
        NORMAL(0),
        WARNING(1),
        CRITICAL(2);

        private final int rank;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Tier(int rank) {
            this.rank = rank;
        }

        public final int getRank() {
            return this.rank;
        }

        public static EnumEntries<Tier> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ContextUsageHint.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/ContextUsage$Companion;", "", "<init>", "()V", "WARNING_FRACTION", "", "CRITICAL_FRACTION", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/ui/chat/ContextUsage;", "usedTokens", "", "windowTokens", "(ILjava/lang/Integer;)Lcom/openminis/app/ui/chat/ContextUsage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ContextUsage from(int usedTokens, Integer windowTokens) {
            if (usedTokens <= 0 || windowTokens == null || windowTokens.intValue() <= 0) {
                return null;
            }
            return new ContextUsage(usedTokens, windowTokens.intValue());
        }
    }
}
