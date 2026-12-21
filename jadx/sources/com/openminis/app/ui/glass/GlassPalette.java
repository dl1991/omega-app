package com.openminis.app.ui.glass;

import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlassTheme.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007¨\u0006$"}, d2 = {"Lcom/openminis/app/ui/glass/GlassPalette;", "", "<init>", "()V", "DuskBackground", "Landroidx/compose/ui/graphics/Color;", "getDuskBackground-0d7_KjU", "()J", "J", "DuskSurface", "getDuskSurface-0d7_KjU", "DuskOn", "getDuskOn-0d7_KjU", "DuskOnMuted", "getDuskOnMuted-0d7_KjU", "DuskAccent", "getDuskAccent-0d7_KjU", "DuskTint", "getDuskTint-0d7_KjU", "WarmBackground", "getWarmBackground-0d7_KjU", "WarmSurface", "getWarmSurface-0d7_KjU", "WarmOn", "getWarmOn-0d7_KjU", "WarmOnMuted", "getWarmOnMuted-0d7_KjU", "WarmAccent", "getWarmAccent-0d7_KjU", "WarmTint", "getWarmTint-0d7_KjU", "scheme", "Landroidx/compose/material3/ColorScheme;", "base", "style", "Lcom/openminis/app/ui/glass/GlassStyle;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlassPalette {
    public static final int $stable = 0;
    public static final GlassPalette INSTANCE = new GlassPalette();
    private static final long DuskBackground = ColorKt.Color(4279374354L);
    private static final long DuskSurface = ColorKt.Color(4279966492L);
    private static final long DuskOn = ColorKt.Color(4294309366L);
    private static final long DuskOnMuted = ColorKt.Color(4288519587L);
    private static final long DuskAccent = ColorKt.Color(4291406069L);
    private static final long DuskTint = ColorKt.Color(4279637527L);
    private static final long WarmBackground = ColorKt.Color(4294243574L);
    private static final long WarmSurface = ColorKt.Color(4294967295L);
    private static final long WarmOn = ColorKt.Color(4279374356L);
    private static final long WarmOnMuted = ColorKt.Color(4285295730L);
    private static final long WarmAccent = ColorKt.Color(4286336475L);
    private static final long WarmTint = ColorKt.Color(4294506746L);

    /* JADX INFO: compiled from: GlassTheme.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlassStyle.values().length];
            try {
                iArr[GlassStyle.DUSK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GlassStyle.WARM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private GlassPalette() {
    }

    /* JADX INFO: renamed from: getDuskBackground-0d7_KjU, reason: not valid java name */
    public final long m11224getDuskBackground0d7_KjU() {
        return DuskBackground;
    }

    /* JADX INFO: renamed from: getDuskSurface-0d7_KjU, reason: not valid java name */
    public final long m11227getDuskSurface0d7_KjU() {
        return DuskSurface;
    }

    /* JADX INFO: renamed from: getDuskOn-0d7_KjU, reason: not valid java name */
    public final long m11225getDuskOn0d7_KjU() {
        return DuskOn;
    }

    /* JADX INFO: renamed from: getDuskOnMuted-0d7_KjU, reason: not valid java name */
    public final long m11226getDuskOnMuted0d7_KjU() {
        return DuskOnMuted;
    }

    /* JADX INFO: renamed from: getDuskAccent-0d7_KjU, reason: not valid java name */
    public final long m11223getDuskAccent0d7_KjU() {
        return DuskAccent;
    }

    /* JADX INFO: renamed from: getDuskTint-0d7_KjU, reason: not valid java name */
    public final long m11228getDuskTint0d7_KjU() {
        return DuskTint;
    }

    /* JADX INFO: renamed from: getWarmBackground-0d7_KjU, reason: not valid java name */
    public final long m11230getWarmBackground0d7_KjU() {
        return WarmBackground;
    }

    /* JADX INFO: renamed from: getWarmSurface-0d7_KjU, reason: not valid java name */
    public final long m11233getWarmSurface0d7_KjU() {
        return WarmSurface;
    }

    /* JADX INFO: renamed from: getWarmOn-0d7_KjU, reason: not valid java name */
    public final long m11231getWarmOn0d7_KjU() {
        return WarmOn;
    }

    /* JADX INFO: renamed from: getWarmOnMuted-0d7_KjU, reason: not valid java name */
    public final long m11232getWarmOnMuted0d7_KjU() {
        return WarmOnMuted;
    }

    /* JADX INFO: renamed from: getWarmAccent-0d7_KjU, reason: not valid java name */
    public final long m11229getWarmAccent0d7_KjU() {
        return WarmAccent;
    }

    /* JADX INFO: renamed from: getWarmTint-0d7_KjU, reason: not valid java name */
    public final long m11234getWarmTint0d7_KjU() {
        return WarmTint;
    }

    public final ColorScheme scheme(ColorScheme base, GlassStyle style) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(style, "style");
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                long j = DuskAccent;
                long jColor = ColorKt.Color(4279898148L);
                long jColor2 = ColorKt.Color(4282004294L);
                long j2 = DuskOn;
                long jColor3 = ColorKt.Color(4280558630L);
                long j3 = DuskOn;
                long j4 = DuskBackground;
                long j5 = DuskOn;
                long j6 = DuskSurface;
                long j7 = DuskOn;
                long jColor4 = ColorKt.Color(4280558630L);
                long j8 = DuskOnMuted;
                long jColor5 = ColorKt.Color(4279374354L);
                long jColor6 = ColorKt.Color(4279966492L);
                long jColor7 = ColorKt.Color(4279966492L);
                long jColor8 = ColorKt.Color(4280558630L);
                long jColor9 = ColorKt.Color(4281348147L);
                return ColorScheme.m2420copyCXl9yA$default(base, j, jColor, jColor2, j2, 0L, 0L, 0L, jColor3, j3, 0L, 0L, 0L, 0L, j4, j5, j6, j7, jColor4, j8, 0L, DuskOn, DuskBackground, 0L, 0L, 0L, 0L, ColorKt.Color(4288519587L), ColorKt.Color(4281348147L), 0L, 0L, 0L, jColor7, jColor8, jColor9, jColor6, jColor5, 1942494832, 0, null);
            case 2:
                long j9 = WarmAccent;
                long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                long jColor10 = ColorKt.Color(4293912827L);
                long j10 = WarmOn;
                long jColor11 = ColorKt.Color(4293585645L);
                long j11 = WarmOn;
                long j12 = WarmBackground;
                long j13 = WarmOn;
                long j14 = WarmSurface;
                long j15 = WarmOn;
                long jColor12 = ColorKt.Color(4293585645L);
                long j16 = WarmOnMuted;
                long jM5240getWhite0d7_KjU2 = Color.INSTANCE.m5240getWhite0d7_KjU();
                long jColor13 = ColorKt.Color(4294967295L);
                long jColor14 = ColorKt.Color(4293585645L);
                long jColor15 = ColorKt.Color(4293585645L);
                long jColor16 = ColorKt.Color(4292532959L);
                return ColorScheme.m2420copyCXl9yA$default(base, j9, jM5240getWhite0d7_KjU, jColor10, j10, 0L, 0L, 0L, jColor11, j11, 0L, 0L, 0L, 0L, j12, j13, j14, j15, jColor12, j16, 0L, WarmOn, WarmBackground, 0L, 0L, 0L, 0L, ColorKt.Color(4285295730L), ColorKt.Color(4292532959L), 0L, 0L, 0L, jColor14, jColor15, jColor16, jColor13, jM5240getWhite0d7_KjU2, 1942494832, 0, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
