package com.openminis.app.ui.settings;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UsageStatsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/settings/SegmentColors;", "", "input", "Landroidx/compose/ui/graphics/Color;", "cacheWrite", "cacheRead", "output", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getInput-0d7_KjU", "()J", "J", "getCacheWrite-0d7_KjU", "getCacheRead-0d7_KjU", "getOutput-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/openminis/app/ui/settings/SegmentColors;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class SegmentColors {
    private final long cacheRead;
    private final long cacheWrite;
    private final long input;
    private final long output;

    public /* synthetic */ SegmentColors(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getCacheWrite() {
        return this.cacheWrite;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getCacheRead() {
        return this.cacheRead;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final SegmentColors m12351copyjRlVdoo(long input, long cacheWrite, long cacheRead, long output) {
        return new SegmentColors(input, cacheWrite, cacheRead, output, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentColors)) {
            return false;
        }
        SegmentColors segmentColors = (SegmentColors) other;
        return Color.m5204equalsimpl0(this.input, segmentColors.input) && Color.m5204equalsimpl0(this.cacheWrite, segmentColors.cacheWrite) && Color.m5204equalsimpl0(this.cacheRead, segmentColors.cacheRead) && Color.m5204equalsimpl0(this.output, segmentColors.output);
    }

    public int hashCode() {
        return (((((Color.m5210hashCodeimpl(this.input) * 31) + Color.m5210hashCodeimpl(this.cacheWrite)) * 31) + Color.m5210hashCodeimpl(this.cacheRead)) * 31) + Color.m5210hashCodeimpl(this.output);
    }

    public String toString() {
        return "SegmentColors(input=" + Color.m5211toStringimpl(this.input) + ", cacheWrite=" + Color.m5211toStringimpl(this.cacheWrite) + ", cacheRead=" + Color.m5211toStringimpl(this.cacheRead) + ", output=" + Color.m5211toStringimpl(this.output) + ")";
    }

    private SegmentColors(long input, long cacheWrite, long cacheRead, long output) {
        this.input = input;
        this.cacheWrite = cacheWrite;
        this.cacheRead = cacheRead;
        this.output = output;
    }

    /* JADX INFO: renamed from: getCacheRead-0d7_KjU, reason: not valid java name */
    public final long m12352getCacheRead0d7_KjU() {
        return this.cacheRead;
    }

    /* JADX INFO: renamed from: getCacheWrite-0d7_KjU, reason: not valid java name */
    public final long m12353getCacheWrite0d7_KjU() {
        return this.cacheWrite;
    }

    /* JADX INFO: renamed from: getInput-0d7_KjU, reason: not valid java name */
    public final long m12354getInput0d7_KjU() {
        return this.input;
    }

    /* JADX INFO: renamed from: getOutput-0d7_KjU, reason: not valid java name */
    public final long m12355getOutput0d7_KjU() {
        return this.output;
    }
}
