package com.openminis.app.ui.glass;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Atmosphere.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u001f\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/glass/AtmospherePalette;", "", "<init>", "()V", "base", "Lcom/openminis/app/ui/glass/Atmos;", "dark", "", "phase", "Lcom/openminis/app/ui/glass/DayPhase;", "desat", "Landroidx/compose/ui/graphics/Color;", "c", "k", "", "desat-5vOe2sY", "(JF)J", "desaturated", "of", "hour", "", "kind", "Lcom/openminis/app/ui/glass/WeatherKind;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtmospherePalette {
    public static final int $stable = 0;
    public static final AtmospherePalette INSTANCE = new AtmospherePalette();

    /* JADX INFO: compiled from: Atmosphere.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DayPhase.values().length];
            try {
                iArr[DayPhase.DAWN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[DayPhase.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[DayPhase.DUSK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[DayPhase.NIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WeatherKind.values().length];
            try {
                iArr2[WeatherKind.CLOUDY.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[WeatherKind.FOG.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[WeatherKind.RAIN.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[WeatherKind.SNOW.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[WeatherKind.STORM.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private AtmospherePalette() {
    }

    private final Atmos base(boolean dark, DayPhase phase) {
        if (dark) {
            switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
                case 1:
                    return new Atmos(ColorKt.Color(4279111700L), ColorKt.Color(4279572252L), ColorKt.Color(4280163101L), ColorKt.Color(4287403686L), 0.06f, ColorKt.Color(4282264617L), 0.18f, 0.92f, 0.55f, 0.0f, 0.0f, 0.0f, true, null);
                case 2:
                    return new Atmos(ColorKt.Color(4279375130L), ColorKt.Color(4279638560L), ColorKt.Color(4279967267L), ColorKt.Color(4287403686L), 0.06f, ColorKt.Color(4281021762L), 0.82f, 0.05f, 0.45f, 0.0f, 0.0f, 0.0f, true, null);
                case 3:
                    return new Atmos(ColorKt.Color(4279177494L), ColorKt.Color(4279637788L), ColorKt.Color(4280425499L), ColorKt.Color(4287403686L), 0.06f, ColorKt.Color(4282197795L), 0.85f, 0.95f, 0.55f, 0.35f, 0.0f, 0.0f, true, null);
                case 4:
                    return new Atmos(ColorKt.Color(4278848528L), ColorKt.Color(4279111700L), ColorKt.Color(4279506716L), ColorKt.Color(4286548635L), 0.055f, ColorKt.Color(4280100404L), 0.85f, 0.04f, 0.6f, 1.0f, 0.0f, 0.0f, true, null);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 1:
                return new Atmos(ColorKt.Color(4293518819L), ColorKt.Color(4294044903L), ColorKt.Color(4294373350L), Color.INSTANCE.m5240getWhite0d7_KjU(), 0.12f, ColorKt.Color(4294105286L), 0.12f, 0.9f, 0.45f, 0.0f, 0.0f, 0.0f, false, null);
            case 2:
                return new Atmos(ColorKt.Color(4293126380L), ColorKt.Color(4293848811L), ColorKt.Color(4294308330L), Color.INSTANCE.m5240getWhite0d7_KjU(), 0.12f, ColorKt.Color(4294967295L), 0.85f, 0.04f, 0.5f, 0.0f, 0.0f, 0.0f, false, null);
            case 3:
                return new Atmos(ColorKt.Color(4293255652L), ColorKt.Color(4293912803L), ColorKt.Color(4294239962L), Color.INSTANCE.m5240getWhite0d7_KjU(), 0.12f, ColorKt.Color(4293906362L), 0.88f, 0.92f, 0.45f, 0.0f, 0.0f, 0.0f, false, null);
            case 4:
                return new Atmos(ColorKt.Color(4292796902L), ColorKt.Color(4293519848L), ColorKt.Color(4294045159L), Color.INSTANCE.m5240getWhite0d7_KjU(), 0.1f, ColorKt.Color(4293455090L), 0.85f, 0.05f, 0.35f, 0.0f, 0.0f, 0.0f, false, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: desat-5vOe2sY, reason: not valid java name */
    private final long m11192desat5vOe2sY(long c, float k) {
        float l = (Color.m5209getRedimpl(c) * 0.299f) + (Color.m5208getGreenimpl(c) * 0.587f) + (Color.m5206getBlueimpl(c) * 0.114f);
        return AmbientPalette.INSTANCE.m11176lerp2_19RoU$app_githubDebug(c, ColorKt.Color$default(l, l, l, 0.0f, null, 24, null), k);
    }

    private final Atmos desaturated(Atmos $this$desaturated, float k) {
        return $this$desaturated.m11183copyHJUTxJo((7896 & 1) != 0 ? $this$desaturated.top : m11192desat5vOe2sY($this$desaturated.m11188getTop0d7_KjU(), k), (7896 & 2) != 0 ? $this$desaturated.mid : m11192desat5vOe2sY($this$desaturated.m11187getMid0d7_KjU(), k), (7896 & 4) != 0 ? $this$desaturated.bottom : m11192desat5vOe2sY($this$desaturated.m11184getBottom0d7_KjU(), k), (7896 & 8) != 0 ? $this$desaturated.haze : 0L, (7896 & 16) != 0 ? $this$desaturated.hazeAmount : 0.0f, (7896 & 32) != 0 ? $this$desaturated.glow : m11192desat5vOe2sY($this$desaturated.m11185getGlow0d7_KjU(), k), (7896 & 64) != 0 ? $this$desaturated.glowX : 0.0f, (7896 & 128) != 0 ? $this$desaturated.glowY : 0.0f, (7896 & 256) != 0 ? $this$desaturated.glowAmount : $this$desaturated.getGlowAmount() * (1.0f - (0.6f * k)), (7896 & 512) != 0 ? $this$desaturated.stars : 0.0f, (7896 & 1024) != 0 ? $this$desaturated.rain : 0.0f, (7896 & 2048) != 0 ? $this$desaturated.snow : 0.0f, (7896 & 4096) != 0 ? $this$desaturated.dark : false);
    }

    public final Atmos of(boolean dark, int hour, WeatherKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Atmos b = base(dark, AmbientPalette.INSTANCE.phaseFor(hour));
        switch (WhenMappings.$EnumSwitchMapping$1[kind.ordinal()]) {
            case 1:
                Atmos atmosDesaturated = desaturated(b, 0.6f);
                return atmosDesaturated.m11183copyHJUTxJo((7896 & 1) != 0 ? atmosDesaturated.top : 0L, (7896 & 2) != 0 ? atmosDesaturated.mid : 0L, (7896 & 4) != 0 ? atmosDesaturated.bottom : 0L, (7896 & 8) != 0 ? atmosDesaturated.haze : 0L, (7896 & 16) != 0 ? atmosDesaturated.hazeAmount : b.getHazeAmount() + 0.02f, (7896 & 32) != 0 ? atmosDesaturated.glow : 0L, (7896 & 64) != 0 ? atmosDesaturated.glowX : 0.0f, (7896 & 128) != 0 ? atmosDesaturated.glowY : 0.0f, (7896 & 256) != 0 ? atmosDesaturated.glowAmount : 0.0f, (7896 & 512) != 0 ? atmosDesaturated.stars : b.getStars() * 0.3f, (7896 & 1024) != 0 ? atmosDesaturated.rain : 0.0f, (7896 & 2048) != 0 ? atmosDesaturated.snow : 0.0f, (7896 & 4096) != 0 ? atmosDesaturated.dark : false);
            case 2:
                Atmos atmosDesaturated2 = desaturated(b, 0.4f);
                return atmosDesaturated2.m11183copyHJUTxJo((7896 & 1) != 0 ? atmosDesaturated2.top : 0L, (7896 & 2) != 0 ? atmosDesaturated2.mid : 0L, (7896 & 4) != 0 ? atmosDesaturated2.bottom : 0L, (7896 & 8) != 0 ? atmosDesaturated2.haze : 0L, (7896 & 16) != 0 ? atmosDesaturated2.hazeAmount : dark ? 0.1f : 0.16f, (7896 & 32) != 0 ? atmosDesaturated2.glow : 0L, (7896 & 64) != 0 ? atmosDesaturated2.glowX : 0.0f, (7896 & 128) != 0 ? atmosDesaturated2.glowY : 0.0f, (7896 & 256) != 0 ? atmosDesaturated2.glowAmount : 0.0f, (7896 & 512) != 0 ? atmosDesaturated2.stars : b.getStars() * 0.15f, (7896 & 1024) != 0 ? atmosDesaturated2.rain : 0.0f, (7896 & 2048) != 0 ? atmosDesaturated2.snow : 0.0f, (7896 & 4096) != 0 ? atmosDesaturated2.dark : false);
            case 3:
                Atmos atmosDesaturated3 = desaturated(b, 0.5f);
                return atmosDesaturated3.m11183copyHJUTxJo((7896 & 1) != 0 ? atmosDesaturated3.top : 0L, (7896 & 2) != 0 ? atmosDesaturated3.mid : 0L, (7896 & 4) != 0 ? atmosDesaturated3.bottom : 0L, (7896 & 8) != 0 ? atmosDesaturated3.haze : 0L, (7896 & 16) != 0 ? atmosDesaturated3.hazeAmount : 0.0f, (7896 & 32) != 0 ? atmosDesaturated3.glow : 0L, (7896 & 64) != 0 ? atmosDesaturated3.glowX : 0.0f, (7896 & 128) != 0 ? atmosDesaturated3.glowY : 0.0f, (7896 & 256) != 0 ? atmosDesaturated3.glowAmount : 0.0f, (7896 & 512) != 0 ? atmosDesaturated3.stars : 0.0f, (7896 & 1024) != 0 ? atmosDesaturated3.rain : 1.0f, (7896 & 2048) != 0 ? atmosDesaturated3.snow : 0.0f, (7896 & 4096) != 0 ? atmosDesaturated3.dark : false);
            case 4:
                Atmos atmosDesaturated4 = desaturated(b, 0.3f);
                return atmosDesaturated4.m11183copyHJUTxJo((7896 & 1) != 0 ? atmosDesaturated4.top : 0L, (7896 & 2) != 0 ? atmosDesaturated4.mid : 0L, (7896 & 4) != 0 ? atmosDesaturated4.bottom : 0L, (7896 & 8) != 0 ? atmosDesaturated4.haze : 0L, (7896 & 16) != 0 ? atmosDesaturated4.hazeAmount : 0.0f, (7896 & 32) != 0 ? atmosDesaturated4.glow : 0L, (7896 & 64) != 0 ? atmosDesaturated4.glowX : 0.0f, (7896 & 128) != 0 ? atmosDesaturated4.glowY : 0.0f, (7896 & 256) != 0 ? atmosDesaturated4.glowAmount : 0.0f, (7896 & 512) != 0 ? atmosDesaturated4.stars : b.getStars() * 0.3f, (7896 & 1024) != 0 ? atmosDesaturated4.rain : 0.0f, (7896 & 2048) != 0 ? atmosDesaturated4.snow : 1.0f, (7896 & 4096) != 0 ? atmosDesaturated4.dark : false);
            case 5:
                Atmos atmosDesaturated5 = desaturated(b, 0.7f);
                return atmosDesaturated5.m11183copyHJUTxJo((7896 & 1) != 0 ? atmosDesaturated5.top : AmbientPalette.INSTANCE.m11176lerp2_19RoU$app_githubDebug(b.m11188getTop0d7_KjU(), dark ? Color.INSTANCE.m5229getBlack0d7_KjU() : ColorKt.Color(4291678678L), 0.25f), (7896 & 2) != 0 ? atmosDesaturated5.mid : 0L, (7896 & 4) != 0 ? atmosDesaturated5.bottom : 0L, (7896 & 8) != 0 ? atmosDesaturated5.haze : 0L, (7896 & 16) != 0 ? atmosDesaturated5.hazeAmount : 0.0f, (7896 & 32) != 0 ? atmosDesaturated5.glow : 0L, (7896 & 64) != 0 ? atmosDesaturated5.glowX : 0.0f, (7896 & 128) != 0 ? atmosDesaturated5.glowY : 0.0f, (7896 & 256) != 0 ? atmosDesaturated5.glowAmount : 0.0f, (7896 & 512) != 0 ? atmosDesaturated5.stars : 0.0f, (7896 & 1024) != 0 ? atmosDesaturated5.rain : 1.4f, (7896 & 2048) != 0 ? atmosDesaturated5.snow : 0.0f, (7896 & 4096) != 0 ? atmosDesaturated5.dark : false);
            default:
                return b;
        }
    }
}
