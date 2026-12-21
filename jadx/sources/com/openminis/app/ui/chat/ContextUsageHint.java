package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextUsageHint.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/ContextUsageHint;", "", "generation", "", "text", "", "highlights", "", "tier", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "quotaText", "quotaHighlight", "quotaTier", "<init>", "(ILjava/lang/String;Ljava/util/List;Lcom/openminis/app/ui/chat/ContextUsage$Tier;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/chat/ContextUsage$Tier;)V", "getGeneration", "()I", "getText", "()Ljava/lang/String;", "getHighlights", "()Ljava/util/List;", "getTier", "()Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "getQuotaText", "getQuotaHighlight", "getQuotaTier", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContextUsageHint {
    public static final int $stable = 8;
    private final int generation;
    private final List<String> highlights;
    private final String quotaHighlight;
    private final String quotaText;
    private final ContextUsage.Tier quotaTier;
    private final String text;
    private final ContextUsage.Tier tier;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContextUsageHint copy$default(ContextUsageHint contextUsageHint, int i, String str, List list, ContextUsage.Tier tier, String str2, String str3, ContextUsage.Tier tier2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = contextUsageHint.generation;
        }
        if ((i2 & 2) != 0) {
            str = contextUsageHint.text;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            list = contextUsageHint.highlights;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            tier = contextUsageHint.tier;
        }
        ContextUsage.Tier tier3 = tier;
        if ((i2 & 16) != 0) {
            str2 = contextUsageHint.quotaText;
        }
        String str5 = str2;
        if ((i2 & 32) != 0) {
            str3 = contextUsageHint.quotaHighlight;
        }
        String str6 = str3;
        if ((i2 & 64) != 0) {
            tier2 = contextUsageHint.quotaTier;
        }
        return contextUsageHint.copy(i, str4, list2, tier3, str5, str6, tier2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGeneration() {
        return this.generation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<String> component3() {
        return this.highlights;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContextUsage.Tier getTier() {
        return this.tier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQuotaText() {
        return this.quotaText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuotaHighlight() {
        return this.quotaHighlight;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ContextUsage.Tier getQuotaTier() {
        return this.quotaTier;
    }

    public final ContextUsageHint copy(int generation, String text, List<String> highlights, ContextUsage.Tier tier, String quotaText, String quotaHighlight, ContextUsage.Tier quotaTier) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(highlights, "highlights");
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(quotaTier, "quotaTier");
        return new ContextUsageHint(generation, text, highlights, tier, quotaText, quotaHighlight, quotaTier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextUsageHint)) {
            return false;
        }
        ContextUsageHint contextUsageHint = (ContextUsageHint) other;
        return this.generation == contextUsageHint.generation && Intrinsics.areEqual(this.text, contextUsageHint.text) && Intrinsics.areEqual(this.highlights, contextUsageHint.highlights) && this.tier == contextUsageHint.tier && Intrinsics.areEqual(this.quotaText, contextUsageHint.quotaText) && Intrinsics.areEqual(this.quotaHighlight, contextUsageHint.quotaHighlight) && this.quotaTier == contextUsageHint.quotaTier;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.generation) * 31) + this.text.hashCode()) * 31) + this.highlights.hashCode()) * 31) + this.tier.hashCode()) * 31) + (this.quotaText == null ? 0 : this.quotaText.hashCode())) * 31) + (this.quotaHighlight != null ? this.quotaHighlight.hashCode() : 0)) * 31) + this.quotaTier.hashCode();
    }

    public String toString() {
        return "ContextUsageHint(generation=" + this.generation + ", text=" + this.text + ", highlights=" + this.highlights + ", tier=" + this.tier + ", quotaText=" + this.quotaText + ", quotaHighlight=" + this.quotaHighlight + ", quotaTier=" + this.quotaTier + ")";
    }

    public ContextUsageHint(int generation, String text, List<String> highlights, ContextUsage.Tier tier, String quotaText, String quotaHighlight, ContextUsage.Tier quotaTier) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(highlights, "highlights");
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(quotaTier, "quotaTier");
        this.generation = generation;
        this.text = text;
        this.highlights = highlights;
        this.tier = tier;
        this.quotaText = quotaText;
        this.quotaHighlight = quotaHighlight;
        this.quotaTier = quotaTier;
    }

    public /* synthetic */ ContextUsageHint(int i, String str, List list, ContextUsage.Tier tier, String str2, String str3, ContextUsage.Tier tier2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, list, tier, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? ContextUsage.Tier.NORMAL : tier2);
    }

    public final int getGeneration() {
        return this.generation;
    }

    public final String getText() {
        return this.text;
    }

    public final List<String> getHighlights() {
        return this.highlights;
    }

    public final ContextUsage.Tier getTier() {
        return this.tier;
    }

    public final String getQuotaText() {
        return this.quotaText;
    }

    public final String getQuotaHighlight() {
        return this.quotaHighlight;
    }

    public final ContextUsage.Tier getQuotaTier() {
        return this.quotaTier;
    }
}
