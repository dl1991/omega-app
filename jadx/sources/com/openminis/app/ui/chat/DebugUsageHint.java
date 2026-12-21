package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DebugUsageHint.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/DebugUsageHint;", "", "<init>", "()V", "SAMPLE_QUOTA", "Lcom/openminis/app/ui/chat/DebugUsageHint$Quota;", "getSAMPLE_QUOTA", "()Lcom/openminis/app/ui/chat/DebugUsageHint$Quota;", "build", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "generation", "", "percent", "windowTokens", "quota", "tierOf", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", HintConstants.AUTOFILL_HINT_NAME, "", "Quota", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugUsageHint {
    public static final int $stable = 0;
    public static final DebugUsageHint INSTANCE = new DebugUsageHint();
    private static final Quota SAMPLE_QUOTA = new Quota("Quota 5h 14% / 7d 32% used", "14%", ContextUsage.Tier.NORMAL);

    private DebugUsageHint() {
    }

    /* JADX INFO: compiled from: DebugUsageHint.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/DebugUsageHint$Quota;", "", "text", "", "highlight", "tier", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/chat/ContextUsage$Tier;)V", "getText", "()Ljava/lang/String;", "getHighlight", "getTier", "()Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Quota {
        public static final int $stable = 0;
        private final String highlight;
        private final String text;
        private final ContextUsage.Tier tier;

        public static /* synthetic */ Quota copy$default(Quota quota, String str, String str2, ContextUsage.Tier tier, int i, Object obj) {
            if ((i & 1) != 0) {
                str = quota.text;
            }
            if ((i & 2) != 0) {
                str2 = quota.highlight;
            }
            if ((i & 4) != 0) {
                tier = quota.tier;
            }
            return quota.copy(str, str2, tier);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHighlight() {
            return this.highlight;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ContextUsage.Tier getTier() {
            return this.tier;
        }

        public final Quota copy(String text, String highlight, ContextUsage.Tier tier) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(tier, "tier");
            return new Quota(text, highlight, tier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Quota)) {
                return false;
            }
            Quota quota = (Quota) other;
            return Intrinsics.areEqual(this.text, quota.text) && Intrinsics.areEqual(this.highlight, quota.highlight) && this.tier == quota.tier;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + (this.highlight == null ? 0 : this.highlight.hashCode())) * 31) + this.tier.hashCode();
        }

        public String toString() {
            return "Quota(text=" + this.text + ", highlight=" + this.highlight + ", tier=" + this.tier + ")";
        }

        public Quota(String text, String highlight, ContextUsage.Tier tier) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(tier, "tier");
            this.text = text;
            this.highlight = highlight;
            this.tier = tier;
        }

        public final String getHighlight() {
            return this.highlight;
        }

        public final String getText() {
            return this.text;
        }

        public final ContextUsage.Tier getTier() {
            return this.tier;
        }
    }

    public final Quota getSAMPLE_QUOTA() {
        return SAMPLE_QUOTA;
    }

    public final ContextUsageHint build(int generation, int percent, int windowTokens, Quota quota) {
        ContextUsage.Tier tier;
        int window = RangesKt.coerceAtLeast(windowTokens, 1);
        int used = RangesKt.coerceAtLeast((int) ((((long) window) * ((long) RangesKt.coerceIn(percent, 1, 100))) / ((long) 100)), 1);
        ContextUsage usage = new ContextUsage(used, window);
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{usage.getPercent() + "%", TokenCountFormatter.INSTANCE.sizePair(usage)});
        ContextUsage.Tier tier2 = usage.getTier();
        String text = quota != null ? quota.getText() : null;
        String highlight = quota != null ? quota.getHighlight() : null;
        if (quota == null || (tier = quota.getTier()) == null) {
            tier = ContextUsage.Tier.NORMAL;
        }
        return new ContextUsageHint(generation, "", listListOf, tier2, text, highlight, tier);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r0.equals("critical") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r0.equals("warning") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r0.equals("depleted") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r0.equals("low") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return com.openminis.app.ui.chat.ContextUsage.Tier.CRITICAL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return com.openminis.app.ui.chat.ContextUsage.Tier.WARNING;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ContextUsage.Tier tierOf(String name) {
        String lowerCase;
        if (name != null) {
            lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case 107348:
                    break;
                case 940261707:
                    break;
                case 1124446108:
                    break;
                case 1952151455:
                    break;
            }
        }
        return ContextUsage.Tier.NORMAL;
    }
}
