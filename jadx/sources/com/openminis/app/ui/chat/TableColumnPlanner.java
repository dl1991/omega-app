package com.openminis.app.ui.chat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TableColumnPlanner.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003\u001f !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0005J&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005J \u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/chat/TableColumnPlanner;", "", "<init>", "()V", "FLOOR_WIDTH", "", "COMFORT_FRACTION", "SCROLL_CAP_FRACTION", "PEEK_MIN", "plan", "Lcom/openminis/app/ui/chat/TableColumnPlanner$Plan;", "columns", "", "Lcom/openminis/app/ui/chat/TableColumnPlanner$Column;", "availableWidth", "applyPeek", "", "widths", "", "natural", "comfort", "viewport", "applyingStreamingFloor", "previous", "longestUnbreakableRun", "", "text", "isCjk", "", "cp", "", "Column", "Mode", "Plan", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TableColumnPlanner {
    public static final int $stable = 0;
    public static final float COMFORT_FRACTION = 0.35f;
    public static final float FLOOR_WIDTH = 80.0f;
    public static final TableColumnPlanner INSTANCE = new TableColumnPlanner();
    public static final float PEEK_MIN = 24.0f;
    public static final float SCROLL_CAP_FRACTION = 0.7f;

    private TableColumnPlanner() {
    }

    /* JADX INFO: compiled from: TableColumnPlanner.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/TableColumnPlanner$Column;", "", "natural", "", "minUnbreakable", "hardMin", "<init>", "(FFF)V", "getNatural", "()F", "getMinUnbreakable", "getHardMin", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Column {
        public static final int $stable = 0;
        private final float hardMin;
        private final float minUnbreakable;
        private final float natural;

        public static /* synthetic */ Column copy$default(Column column, float f, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = column.natural;
            }
            if ((i & 2) != 0) {
                f2 = column.minUnbreakable;
            }
            if ((i & 4) != 0) {
                f3 = column.hardMin;
            }
            return column.copy(f, f2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getNatural() {
            return this.natural;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getMinUnbreakable() {
            return this.minUnbreakable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getHardMin() {
            return this.hardMin;
        }

        public final Column copy(float natural, float minUnbreakable, float hardMin) {
            return new Column(natural, minUnbreakable, hardMin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Column)) {
                return false;
            }
            Column column = (Column) other;
            return Float.compare(this.natural, column.natural) == 0 && Float.compare(this.minUnbreakable, column.minUnbreakable) == 0 && Float.compare(this.hardMin, column.hardMin) == 0;
        }

        public int hashCode() {
            return (((Float.hashCode(this.natural) * 31) + Float.hashCode(this.minUnbreakable)) * 31) + Float.hashCode(this.hardMin);
        }

        public String toString() {
            return "Column(natural=" + this.natural + ", minUnbreakable=" + this.minUnbreakable + ", hardMin=" + this.hardMin + ")";
        }

        public Column(float natural, float minUnbreakable, float hardMin) {
            this.natural = natural;
            this.minUnbreakable = minUnbreakable;
            this.hardMin = hardMin;
        }

        public /* synthetic */ Column(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, f2, (i & 4) != 0 ? 0.0f : f3);
        }

        public final float getHardMin() {
            return this.hardMin;
        }

        public final float getMinUnbreakable() {
            return this.minUnbreakable;
        }

        public final float getNatural() {
            return this.natural;
        }
    }

    /* JADX INFO: compiled from: TableColumnPlanner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/TableColumnPlanner$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "NATURAL", "WRAPPED", "SCROLLS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        NATURAL,
        WRAPPED,
        SCROLLS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TableColumnPlanner.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/TableColumnPlanner$Plan;", "", "widths", "", "tableWidth", "", "mode", "Lcom/openminis/app/ui/chat/TableColumnPlanner$Mode;", "<init>", "([FFLcom/openminis/app/ui/chat/TableColumnPlanner$Mode;)V", "getWidths", "()[F", "getTableWidth", "()F", "getMode", "()Lcom/openminis/app/ui/chat/TableColumnPlanner$Mode;", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Plan {
        public static final int $stable = 8;
        private final Mode mode;
        private final float tableWidth;
        private final float[] widths;

        public static /* synthetic */ Plan copy$default(Plan plan, float[] fArr, float f, Mode mode, int i, Object obj) {
            if ((i & 1) != 0) {
                fArr = plan.widths;
            }
            if ((i & 2) != 0) {
                f = plan.tableWidth;
            }
            if ((i & 4) != 0) {
                mode = plan.mode;
            }
            return plan.copy(fArr, f, mode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float[] getWidths() {
            return this.widths;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getTableWidth() {
            return this.tableWidth;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        public final Plan copy(float[] widths, float tableWidth, Mode mode) {
            Intrinsics.checkNotNullParameter(widths, "widths");
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Plan(widths, tableWidth, mode);
        }

        public String toString() {
            return "Plan(widths=" + Arrays.toString(this.widths) + ", tableWidth=" + this.tableWidth + ", mode=" + this.mode + ")";
        }

        public Plan(float[] widths, float tableWidth, Mode mode) {
            Intrinsics.checkNotNullParameter(widths, "widths");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.widths = widths;
            this.tableWidth = tableWidth;
            this.mode = mode;
        }

        public final Mode getMode() {
            return this.mode;
        }

        public final float getTableWidth() {
            return this.tableWidth;
        }

        public final float[] getWidths() {
            return this.widths;
        }

        public boolean equals(Object other) {
            if ((other instanceof Plan) && Arrays.equals(this.widths, ((Plan) other).widths)) {
                return ((this.tableWidth > ((Plan) other).tableWidth ? 1 : (this.tableWidth == ((Plan) other).tableWidth ? 0 : -1)) == 0) && this.mode == ((Plan) other).mode;
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.widths);
        }
    }

    public final Plan plan(List<Column> columns, float availableWidth) {
        Object maxElem$iv;
        Intrinsics.checkNotNullParameter(columns, "columns");
        int n = columns.size();
        float w = Math.max(availableWidth, 0.0f);
        int i = 0;
        if (n == 0 || w <= 0.0f) {
            return new Plan(new float[0], w, Mode.NATURAL);
        }
        float floorW = Math.min(80.0f, w);
        float scrollCap = (float) Math.floor(0.7f * w);
        float comfortW = (float) Math.floor(0.35f * w);
        float[] natural = new float[n];
        for (int i2 = 0; i2 < n; i2++) {
            natural[i2] = Math.max(floorW, (float) Math.ceil(columns.get(i2).getNatural()));
        }
        float[] hard = new float[n];
        for (int i3 = 0; i3 < n; i3++) {
            hard[i3] = Math.min(natural[i3], Math.max(floorW, Math.max(Math.min((float) Math.ceil(columns.get(i3).getMinUnbreakable()), scrollCap), (float) Math.ceil(columns.get(i3).getHardMin()))));
        }
        float[] comfort = new float[n];
        for (int i4 = 0; i4 < n; i4++) {
            comfort[i4] = Math.min(natural[i4], Math.max(hard[i4], comfortW));
        }
        float sumNatural = ArraysKt.sum(natural);
        float sumComfort = ArraysKt.sum(comfort);
        if (sumNatural <= w) {
            float[] fArr = new float[n];
            while (i < n) {
                fArr[i] = (natural[i] * w) / sumNatural;
                i++;
            }
            return new Plan(fArr, w, Mode.NATURAL);
        }
        if (sumComfort > w) {
            float[] widths = new float[n];
            while (i < n) {
                widths[i] = Math.max(comfort[i], Math.min(natural[i], scrollCap));
                i++;
            }
            applyPeek(widths, natural, comfort, w);
            return new Plan(widths, Math.max(ArraysKt.sum(widths), w), Mode.SCROLLS);
        }
        float lo = 0.0f;
        float hi = 1.0f;
        while (i < 40) {
            float mid = (lo + hi) / 2;
            if (ArraysKt.sum(plan$widths(n, hard, natural, comfortW, mid)) < w) {
                lo = mid;
            } else {
                hi = mid;
            }
            i++;
        }
        float[] result = plan$widths(n, hard, natural, comfortW, hi);
        Iterable $this$maxByOrNull$iv = ArraysKt.getIndices(natural);
        Iterator<Integer> it = $this$maxByOrNull$iv.iterator();
        if (it.hasNext()) {
            maxElem$iv = it.next();
            if (it.hasNext()) {
                int it2 = ((Number) maxElem$iv).intValue();
                float maxValue$iv = natural[it2];
                do {
                    Object e$iv = it.next();
                    int it3 = ((Number) e$iv).intValue();
                    float f = natural[it3];
                    if (Float.compare(maxValue$iv, f) < 0) {
                        maxElem$iv = e$iv;
                        maxValue$iv = f;
                    }
                } while (it.hasNext());
            }
        } else {
            maxElem$iv = null;
        }
        Intrinsics.checkNotNull(maxElem$iv);
        int widest = ((Number) maxElem$iv).intValue();
        result[widest] = result[widest] + (w - ArraysKt.sum(result));
        return new Plan(result, w, Mode.WRAPPED);
    }

    private static final float[] plan$widths(int n, float[] hard, float[] natural, float comfortW, float t) {
        float[] fArr = new float[n];
        for (int i = 0; i < n; i++) {
            fArr[i] = Math.max(hard[i], Math.min(natural[i], ((natural[i] - comfortW) * t) + comfortW));
        }
        return fArr;
    }

    public final void applyPeek(float[] widths, float[] natural, float[] comfort, float viewport) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(widths, "widths");
        Intrinsics.checkNotNullParameter(natural, "natural");
        Intrinsics.checkNotNullParameter(comfort, "comfort");
        float x = 0.0f;
        int length = widths.length;
        for (int k = 0; k < length; k++) {
            if (widths[k] + x > viewport) {
                float visible = viewport - x;
                if (k < 1 || visible >= 24.0f) {
                    return;
                }
                int j = k - 1;
                Iterable $this$filter$iv = ArraysKt.getIndices(widths);
                Collection destination$iv$iv = new ArrayList();
                for (Integer num : $this$filter$iv) {
                    int it = num.intValue();
                    if (it != j && natural[it] <= natural[j]) {
                        destination$iv$iv.add(num);
                    }
                }
                Iterator it2 = ((List) destination$iv$iv).iterator();
                if (it2.hasNext()) {
                    int it3 = ((Number) it2.next()).intValue();
                    float fMax = widths[it3];
                    while (it2.hasNext()) {
                        int it4 = ((Number) it2.next()).intValue();
                        fMax = Math.max(fMax, widths[it4]);
                    }
                    fValueOf = Float.valueOf(fMax);
                } else {
                    fValueOf = null;
                }
                float lessText = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                float give = Math.min(24.0f - visible, widths[j] - Math.max(comfort[j], lessText));
                if (give > 0.0f) {
                    widths[j] = widths[j] - give;
                    return;
                }
                return;
            }
            x += widths[k];
        }
    }

    public final Plan applyingStreamingFloor(Plan plan, float[] previous, float availableWidth) {
        Object maxElem$iv;
        Intrinsics.checkNotNullParameter(plan, "plan");
        if (previous != null && previous.length == plan.getWidths().length) {
            if (!(plan.getWidths().length == 0)) {
                int length = plan.getWidths().length;
                float[] widths = new float[length];
                for (int i = 0; i < length; i++) {
                    widths[i] = Math.max(plan.getWidths()[i], previous[i]);
                }
                if (plan.getMode() != Mode.SCROLLS) {
                    float over = ArraysKt.sum(widths) - Math.max(availableWidth, ArraysKt.sum(plan.getWidths()));
                    while (over >= 0.5f) {
                        Iterable $this$maxByOrNull$iv = ArraysKt.getIndices(widths);
                        Iterator<Integer> it = $this$maxByOrNull$iv.iterator();
                        if (it.hasNext()) {
                            maxElem$iv = it.next();
                            if (it.hasNext()) {
                                int it2 = ((Number) maxElem$iv).intValue();
                                float maxValue$iv = widths[it2] - plan.getWidths()[it2];
                                do {
                                    Object e$iv = it.next();
                                    int it3 = ((Number) e$iv).intValue();
                                    float v$iv = widths[it3] - plan.getWidths()[it3];
                                    if (Float.compare(maxValue$iv, v$iv) < 0) {
                                        maxElem$iv = e$iv;
                                        maxValue$iv = v$iv;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            maxElem$iv = null;
                        }
                        Integer num = (Integer) maxElem$iv;
                        if (num == null) {
                            break;
                        }
                        int i2 = num.intValue();
                        float lifted = widths[i2] - plan.getWidths()[i2];
                        if (lifted <= 0.0f) {
                            break;
                        }
                        float take = Math.min(over, lifted);
                        widths[i2] = widths[i2] - take;
                        over -= take;
                    }
                }
                return new Plan(widths, Math.max(ArraysKt.sum(widths), availableWidth), plan.getMode());
            }
        }
        return plan;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String longestUnbreakableRun(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Ref.ObjectRef best = new Ref.ObjectRef();
        Ref.IntRef start = new Ref.IntRef();
        start.element = -1;
        int i = 0;
        while (true) {
            boolean breaks = true;
            if (i >= text.length()) {
                break;
            }
            int cp = text.codePointAt(i);
            if (!Character.isWhitespace(cp) && !isCjk(cp)) {
                breaks = false;
            }
            if (breaks) {
                longestUnbreakableRun$close(start, text, best, i);
            } else if (start.element < 0) {
                start.element = i;
            }
            i += Character.charCount(cp);
        }
        longestUnbreakableRun$close(start, text, best, text.length());
        String b = (String) best.element;
        if (b != null && b.codePointCount(0, b.length()) > 1) {
            return b;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, java.lang.String] */
    private static final void longestUnbreakableRun$close(Ref.IntRef start, String $text, Ref.ObjectRef<String> objectRef, int end) {
        if (start.element < 0) {
            return;
        }
        ?? Substring = $text.substring(start.element, end);
        Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
        int iCodePointCount = Substring.codePointCount(0, Substring.length());
        String it = objectRef.element;
        if (iCodePointCount > (it != null ? it.codePointCount(0, it.length()) : 0)) {
            objectRef.element = Substring;
        }
        start.element = -1;
    }

    private final boolean isCjk(int cp) {
        if (4352 <= cp && cp < 4608) {
            return true;
        }
        if (11904 <= cp && cp < 12256) {
            return true;
        }
        if (12288 <= cp && cp < 12352) {
            return true;
        }
        if (12352 <= cp && cp < 12544) {
            return true;
        }
        if (12544 <= cp && cp < 12800) {
            return true;
        }
        if (13312 <= cp && cp < 19904) {
            return true;
        }
        if (19968 <= cp && cp < 40960) {
            return true;
        }
        if (44032 <= cp && cp < 55216) {
            return true;
        }
        if (63744 <= cp && cp < 64256) {
            return true;
        }
        if (65072 <= cp && cp < 65104) {
            return true;
        }
        if (65280 <= cp && cp < 65520) {
            return true;
        }
        return 131072 <= cp && cp < 195104;
    }
}
