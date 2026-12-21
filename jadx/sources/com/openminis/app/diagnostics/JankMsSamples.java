package com.openminis.app.diagnostics;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: JankDiagStats.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/diagnostics/JankMsSamples;", "", "capacity", "", "<init>", "(I)V", "values", "", "n", "value", "total", "getTotal", "()I", "", "sumMs", "getSumMs", "()D", "maxMs", "getMaxMs", "add", "", "ms", "percentile", "q", "reset", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JankMsSamples {
    public static final int $stable = 8;
    private final int capacity;
    private double maxMs;
    private int n;
    private double sumMs;
    private int total;
    private final double[] values;

    public JankMsSamples() {
        this(0, 1, null);
    }

    public JankMsSamples(int capacity) {
        this.capacity = capacity;
        this.values = new double[this.capacity];
    }

    public /* synthetic */ JankMsSamples(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 512 : i);
    }

    public final int getTotal() {
        return this.total;
    }

    public final double getSumMs() {
        return this.sumMs;
    }

    public final double getMaxMs() {
        return this.maxMs;
    }

    public final void add(double ms) {
        this.total++;
        this.sumMs += ms;
        if (ms > this.maxMs) {
            this.maxMs = ms;
        }
        if (this.n < this.capacity) {
            double[] dArr = this.values;
            int i = this.n;
            this.n = i + 1;
            dArr[i] = ms;
            return;
        }
        this.values[(this.total - 1) % this.capacity] = ms;
    }

    public final double percentile(double q) {
        if (this.n == 0) {
            return 0.0d;
        }
        double[] sorted = Arrays.copyOf(this.values, this.n);
        Intrinsics.checkNotNullExpressionValue(sorted, "copyOf(...)");
        ArraysKt.sort(sorted);
        return sorted[RangesKt.coerceIn((int) (((double) (this.n - 1)) * q), 0, this.n - 1)];
    }

    public final void reset() {
        this.n = 0;
        this.total = 0;
        this.sumMs = 0.0d;
        this.maxMs = 0.0d;
    }
}
