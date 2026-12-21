package com.omegabot.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaLibraryPages.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b \b\u0082\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u00110\b¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u001b\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\bHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J!\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u00110\bHÆ\u0003J\u0099\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u00110\bHÆ\u0001J\u0013\u0010.\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR)\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001b¨\u00062"}, d2 = {"Lcom/omegabot/ui/MemoryStats;", "", "coreFiles", "", "dailyCount", "totalBytes", "", "week", "", "Lkotlin/Pair;", "", "globalPreview", "globalBytes", "soulBytes", "soulModified", "lastDaily", "recent", "Lkotlin/Triple;", "", "<init>", "(IIJLjava/util/List;Ljava/lang/String;JJJLjava/lang/String;Ljava/util/List;)V", "getCoreFiles", "()I", "getDailyCount", "getTotalBytes", "()J", "getWeek", "()Ljava/util/List;", "getGlobalPreview", "()Ljava/lang/String;", "getGlobalBytes", "getSoulBytes", "getSoulModified", "getLastDaily", "getRecent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MemoryStats {
    private final int coreFiles;
    private final int dailyCount;
    private final long globalBytes;
    private final String globalPreview;
    private final String lastDaily;
    private final List<Triple<String, String, Boolean>> recent;
    private final long soulBytes;
    private final long soulModified;
    private final long totalBytes;
    private final List<Pair<String, Long>> week;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCoreFiles() {
        return this.coreFiles;
    }

    public final List<Triple<String, String, Boolean>> component10() {
        return this.recent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDailyCount() {
        return this.dailyCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final List<Pair<String, Long>> component4() {
        return this.week;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGlobalPreview() {
        return this.globalPreview;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getGlobalBytes() {
        return this.globalBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getSoulBytes() {
        return this.soulBytes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getSoulModified() {
        return this.soulModified;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastDaily() {
        return this.lastDaily;
    }

    public final MemoryStats copy(int coreFiles, int dailyCount, long totalBytes, List<Pair<String, Long>> week, String globalPreview, long globalBytes, long soulBytes, long soulModified, String lastDaily, List<Triple<String, String, Boolean>> recent) {
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(globalPreview, "globalPreview");
        Intrinsics.checkNotNullParameter(recent, "recent");
        return new MemoryStats(coreFiles, dailyCount, totalBytes, week, globalPreview, globalBytes, soulBytes, soulModified, lastDaily, recent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryStats)) {
            return false;
        }
        MemoryStats memoryStats = (MemoryStats) other;
        return this.coreFiles == memoryStats.coreFiles && this.dailyCount == memoryStats.dailyCount && this.totalBytes == memoryStats.totalBytes && Intrinsics.areEqual(this.week, memoryStats.week) && Intrinsics.areEqual(this.globalPreview, memoryStats.globalPreview) && this.globalBytes == memoryStats.globalBytes && this.soulBytes == memoryStats.soulBytes && this.soulModified == memoryStats.soulModified && Intrinsics.areEqual(this.lastDaily, memoryStats.lastDaily) && Intrinsics.areEqual(this.recent, memoryStats.recent);
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.coreFiles) * 31) + Integer.hashCode(this.dailyCount)) * 31) + Long.hashCode(this.totalBytes)) * 31) + this.week.hashCode()) * 31) + this.globalPreview.hashCode()) * 31) + Long.hashCode(this.globalBytes)) * 31) + Long.hashCode(this.soulBytes)) * 31) + Long.hashCode(this.soulModified)) * 31) + (this.lastDaily == null ? 0 : this.lastDaily.hashCode())) * 31) + this.recent.hashCode();
    }

    public String toString() {
        return "MemoryStats(coreFiles=" + this.coreFiles + ", dailyCount=" + this.dailyCount + ", totalBytes=" + this.totalBytes + ", week=" + this.week + ", globalPreview=" + this.globalPreview + ", globalBytes=" + this.globalBytes + ", soulBytes=" + this.soulBytes + ", soulModified=" + this.soulModified + ", lastDaily=" + this.lastDaily + ", recent=" + this.recent + ")";
    }

    public MemoryStats(int coreFiles, int dailyCount, long totalBytes, List<Pair<String, Long>> week, String globalPreview, long globalBytes, long soulBytes, long soulModified, String lastDaily, List<Triple<String, String, Boolean>> recent) {
        Intrinsics.checkNotNullParameter(week, "week");
        Intrinsics.checkNotNullParameter(globalPreview, "globalPreview");
        Intrinsics.checkNotNullParameter(recent, "recent");
        this.coreFiles = coreFiles;
        this.dailyCount = dailyCount;
        this.totalBytes = totalBytes;
        this.week = week;
        this.globalPreview = globalPreview;
        this.globalBytes = globalBytes;
        this.soulBytes = soulBytes;
        this.soulModified = soulModified;
        this.lastDaily = lastDaily;
        this.recent = recent;
    }

    public final int getCoreFiles() {
        return this.coreFiles;
    }

    public final int getDailyCount() {
        return this.dailyCount;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final List<Pair<String, Long>> getWeek() {
        return this.week;
    }

    public final String getGlobalPreview() {
        return this.globalPreview;
    }

    public final long getGlobalBytes() {
        return this.globalBytes;
    }

    public final long getSoulBytes() {
        return this.soulBytes;
    }

    public final long getSoulModified() {
        return this.soulModified;
    }

    public final String getLastDaily() {
        return this.lastDaily;
    }

    public final List<Triple<String, String, Boolean>> getRecent() {
        return this.recent;
    }
}
