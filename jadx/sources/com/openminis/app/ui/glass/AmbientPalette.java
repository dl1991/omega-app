package com.openminis.app.ui.glass;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AmbientPalette.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u001e\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\tJ'\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\tJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t¨\u0006#"}, d2 = {"Lcom/openminis/app/ui/glass/AmbientPalette;", "", "<init>", "()V", "phaseFor", "Lcom/openminis/app/ui/glass/DayPhase;", "hourOfDay", "", "kindForWmo", "Lcom/openminis/app/ui/glass/WeatherKind;", "code", "base", "", "Landroidx/compose/ui/graphics/Color;", "phase", "weatherPull", "Lkotlin/Pair;", "", "kind", "colors", "lerp", "a", "b", "t", "lerp-2_19RoU$app_githubDebug", "(JJF)J", "styled", "style", "Lcom/openminis/app/ui/glass/GlassStyle;", "isDark", "", "sky", "Lcom/openminis/app/ui/glass/SkyColors;", "dark", "hour", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmbientPalette {
    public static final int $stable = 0;
    public static final AmbientPalette INSTANCE = new AmbientPalette();

    /* JADX INFO: compiled from: AmbientPalette.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
            try {
                iArr2[WeatherKind.CLEAR.ordinal()] = 6;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[WeatherKind.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError e11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[GlassStyle.values().length];
            try {
                iArr3[GlassStyle.DUSK.ordinal()] = 1;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr3[GlassStyle.WARM.ordinal()] = 2;
            } catch (NoSuchFieldError e13) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private AmbientPalette() {
    }

    public final DayPhase phaseFor(int hourOfDay) {
        if (5 <= hourOfDay && hourOfDay < 8) {
            return DayPhase.DAWN;
        }
        if (8 <= hourOfDay && hourOfDay < 17) {
            return DayPhase.DAY;
        }
        return 17 <= hourOfDay && hourOfDay < 20 ? DayPhase.DUSK : DayPhase.NIGHT;
    }

    public final WeatherKind kindForWmo(int code) {
        if (code != 0) {
            if (code != 1) {
                if (code == 2 || code == 3) {
                    return WeatherKind.CLOUDY;
                }
                if (code == 45 || code == 48) {
                    return WeatherKind.FOG;
                }
                if (!(51 <= code && code < 68)) {
                    if (!(80 <= code && code < 83)) {
                        if ((71 <= code && code < 78) || code == 85 || code == 86) {
                            return WeatherKind.SNOW;
                        }
                        if (code == 95 || code == 96 || code == 99) {
                            return WeatherKind.STORM;
                        }
                        return WeatherKind.UNKNOWN;
                    }
                }
                return WeatherKind.RAIN;
            }
        }
        return WeatherKind.CLEAR;
    }

    private final List<Color> base(DayPhase phase) {
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 1:
                return CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4294947225L)), Color.m5193boximpl(ColorKt.Color(4294428896L)), Color.m5193boximpl(ColorKt.Color(4288657653L)), Color.m5193boximpl(ColorKt.Color(4294960051L))});
            case 2:
                return CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4286564600L)), Color.m5193boximpl(ColorKt.Color(4290044415L)), Color.m5193boximpl(ColorKt.Color(4288735205L)), Color.m5193boximpl(ColorKt.Color(4293325055L))});
            case 3:
                return CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4294937705L)), Color.m5193boximpl(ColorKt.Color(4289751731L)), Color.m5193boximpl(ColorKt.Color(4282738908L)), Color.m5193boximpl(ColorKt.Color(4294951793L))});
            case 4:
                return CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ColorKt.Color(4279508528L)), Color.m5193boximpl(ColorKt.Color(4280564565L)), Color.m5193boximpl(ColorKt.Color(4282002795L)), Color.m5193boximpl(ColorKt.Color(4279181351L))});
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final Pair<Color, Float> weatherPull(WeatherKind kind) {
        int i = WhenMappings.$EnumSwitchMapping$1[kind.ordinal()];
        Float fValueOf = Float.valueOf(0.5f);
        switch (i) {
            case 1:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4288325041L)), Float.valueOf(0.35f));
            case 2:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4291415766L)), fValueOf);
            case 3:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4283131268L)), Float.valueOf(0.45f));
            case 4:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4293456378L)), fValueOf);
            case 5:
                return TuplesKt.to(Color.m5193boximpl(ColorKt.Color(4281088583L)), Float.valueOf(0.6f));
            case 6:
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final List<Color> colors(DayPhase phase, WeatherKind kind) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Pair<Color, Float> pairWeatherPull = weatherPull(kind);
        if (pairWeatherPull == null) {
            return base(phase);
        }
        Iterable $this$map$iv = base(phase);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            long it = ((Color) item$iv$iv).m5213unboximpl();
            destination$iv$iv.add(Color.m5193boximpl(INSTANCE.m11176lerp2_19RoU$app_githubDebug(it, pairWeatherPull.getFirst().m5213unboximpl(), pairWeatherPull.getSecond().floatValue())));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: renamed from: lerp-2_19RoU$app_githubDebug, reason: not valid java name */
    public final long m11176lerp2_19RoU$app_githubDebug(long a, long b, float t) {
        return ColorKt.Color$default(Color.m5209getRedimpl(a) + ((Color.m5209getRedimpl(b) - Color.m5209getRedimpl(a)) * t), Color.m5208getGreenimpl(a) + ((Color.m5208getGreenimpl(b) - Color.m5208getGreenimpl(a)) * t), Color.m5206getBlueimpl(a) + ((Color.m5206getBlueimpl(b) - Color.m5206getBlueimpl(a)) * t), 1.0f, null, 16, null);
    }

    public final List<Color> styled(List<Color> colors, GlassStyle style) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(style, "style");
        switch (WhenMappings.$EnumSwitchMapping$2[style.ordinal()]) {
            case 1:
                List<Color> $this$mapIndexed$iv = colors;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                int index$iv$iv = 0;
                for (Object item$iv$iv : $this$mapIndexed$iv) {
                    int index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    long c = ((Color) item$iv$iv).m5213unboximpl();
                    destination$iv$iv.add(Color.m5193boximpl(INSTANCE.m11176lerp2_19RoU$app_githubDebug(c, ColorKt.Color(index$iv$iv % 2 == 0 ? 4280950597L : 4284103262L), 0.45f)));
                    index$iv$iv = index$iv$iv2;
                }
                return (List) destination$iv$iv;
            case 2:
                List<Color> $this$map$iv = colors;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv2 : $this$map$iv) {
                    long it = ((Color) item$iv$iv2).m5213unboximpl();
                    destination$iv$iv2.add(Color.m5193boximpl(INSTANCE.m11176lerp2_19RoU$app_githubDebug(it, ColorKt.Color(4294438884L), 0.65f)));
                }
                return (List) destination$iv$iv2;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isDark(DayPhase phase, WeatherKind kind) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return phase == DayPhase.NIGHT || kind == WeatherKind.STORM || (phase == DayPhase.DUSK && kind == WeatherKind.RAIN);
    }

    public final SkyColors sky(boolean dark, int hour, WeatherKind kind) {
        SkyColors s;
        SkyColors it;
        Intrinsics.checkNotNullParameter(kind, "kind");
        DayPhase phase = phaseFor(hour);
        SkyColors s2 = dark ? new SkyColors(ColorKt.Color(4278717980L), ColorKt.Color(4279376690L), ColorKt.Color(4280428866L), ColorKt.Color(4282206824L), ColorKt.Color(4283061618L), 1.0f, 0.45f, 0.45f, null) : new SkyColors(ColorKt.Color(4288461270L), ColorKt.Color(4291352034L), ColorKt.Color(4293451990L), ColorKt.Color(4294441468L), ColorKt.Color(4294964200L), 0.0f, 0.45f, 0.5f, null);
        if (dark || !(phase == DayPhase.DAWN || phase == DayPhase.DUSK)) {
            s = s2;
        } else {
            long warm = ColorKt.Color(4294100912L);
            s = s2.m11254copyzjMxDiM((249 & 1) != 0 ? s2.top : 0L, (249 & 2) != 0 ? s2.mid : m11176lerp2_19RoU$app_githubDebug(s2.m11258getMid0d7_KjU(), warm, 0.35f), (249 & 4) != 0 ? s2.bottom : m11176lerp2_19RoU$app_githubDebug(s2.m11255getBottom0d7_KjU(), ColorKt.Color(4294370262L), 0.4f), (249 & 8) != 0 ? s2.cloud : 0L, (249 & 16) != 0 ? s2.fog : 0L, (249 & 32) != 0 ? s2.stars : 0.0f, (249 & 64) != 0 ? s2.cover : 0.0f, (249 & 128) != 0 ? s2.fogAmount : 0.0f);
        }
        switch (WhenMappings.$EnumSwitchMapping$1[kind.ordinal()]) {
            case 1:
                SkyColors skyColors = s;
                it = skyColors.m11254copyzjMxDiM((249 & 1) != 0 ? skyColors.top : m11176lerp2_19RoU$app_githubDebug(s.m11259getTop0d7_KjU(), s.m11257getFog0d7_KjU(), 0.35f), (249 & 2) != 0 ? skyColors.mid : 0L, (249 & 4) != 0 ? skyColors.bottom : 0L, (249 & 8) != 0 ? skyColors.cloud : 0L, (249 & 16) != 0 ? skyColors.fog : 0L, (249 & 32) != 0 ? skyColors.stars : s.getStars() * 0.4f, (249 & 64) != 0 ? skyColors.cover : s.getCover() + 0.25f, (249 & 128) != 0 ? skyColors.fogAmount : 0.0f);
                break;
            case 2:
                SkyColors skyColors2 = s;
                it = skyColors2.m11254copyzjMxDiM((249 & 1) != 0 ? skyColors2.top : m11176lerp2_19RoU$app_githubDebug(s.m11259getTop0d7_KjU(), s.m11257getFog0d7_KjU(), 0.5f), (249 & 2) != 0 ? skyColors2.mid : 0L, (249 & 4) != 0 ? skyColors2.bottom : 0L, (249 & 8) != 0 ? skyColors2.cloud : 0L, (249 & 16) != 0 ? skyColors2.fog : 0L, (249 & 32) != 0 ? skyColors2.stars : s.getStars() * 0.2f, (249 & 64) != 0 ? skyColors2.cover : 0.0f, (249 & 128) != 0 ? skyColors2.fogAmount : 0.9f);
                break;
            case 3:
                SkyColors skyColors3 = s;
                it = skyColors3.m11254copyzjMxDiM((249 & 1) != 0 ? skyColors3.top : m11176lerp2_19RoU$app_githubDebug(s.m11259getTop0d7_KjU(), ColorKt.Color(dark ? 4278915616L : 4287536042L), 0.5f), (249 & 2) != 0 ? skyColors3.mid : m11176lerp2_19RoU$app_githubDebug(s.m11258getMid0d7_KjU(), ColorKt.Color(dark ? 4279640112L : 4290101452L), 0.4f), (249 & 4) != 0 ? skyColors3.bottom : 0L, (249 & 8) != 0 ? skyColors3.cloud : m11176lerp2_19RoU$app_githubDebug(s.m11256getCloud0d7_KjU(), ColorKt.Color(4288325300L), dark ? 0.2f : 0.35f), (249 & 16) != 0 ? skyColors3.fog : 0L, (249 & 32) != 0 ? skyColors3.stars : 0.0f, (249 & 64) != 0 ? skyColors3.cover : s.getCover() + 0.35f, (249 & 128) != 0 ? skyColors3.fogAmount : 0.0f);
                break;
            case 4:
                SkyColors skyColors4 = s;
                it = skyColors4.m11254copyzjMxDiM((249 & 1) != 0 ? skyColors4.top : m11176lerp2_19RoU$app_githubDebug(s.m11259getTop0d7_KjU(), ColorKt.Color(4292667119L), dark ? 0.1f : 0.45f), (249 & 2) != 0 ? skyColors4.mid : 0L, (249 & 4) != 0 ? skyColors4.bottom : 0L, (249 & 8) != 0 ? skyColors4.cloud : 0L, (249 & 16) != 0 ? skyColors4.fog : 0L, (249 & 32) != 0 ? skyColors4.stars : s.getStars() * 0.3f, (249 & 64) != 0 ? skyColors4.cover : s.getCover() + 0.3f, (249 & 128) != 0 ? skyColors4.fogAmount : 0.0f);
                break;
            case 5:
                SkyColors skyColors5 = s;
                it = skyColors5.m11254copyzjMxDiM((249 & 1) != 0 ? skyColors5.top : m11176lerp2_19RoU$app_githubDebug(s.m11259getTop0d7_KjU(), ColorKt.Color(4281088583L), dark ? 0.3f : 0.55f), (249 & 2) != 0 ? skyColors5.mid : 0L, (249 & 4) != 0 ? skyColors5.bottom : 0L, (249 & 8) != 0 ? skyColors5.cloud : m11176lerp2_19RoU$app_githubDebug(s.m11256getCloud0d7_KjU(), ColorKt.Color(4285232772L), 0.5f), (249 & 16) != 0 ? skyColors5.fog : 0L, (249 & 32) != 0 ? skyColors5.stars : 0.0f, (249 & 64) != 0 ? skyColors5.cover : s.getCover() + 0.45f, (249 & 128) != 0 ? skyColors5.fogAmount : 0.0f);
                break;
            default:
                it = s;
                break;
        }
        return it.m11254copyzjMxDiM((249 & 1) != 0 ? it.top : 0L, (249 & 2) != 0 ? it.mid : 0L, (249 & 4) != 0 ? it.bottom : 0L, (249 & 8) != 0 ? it.cloud : 0L, (249 & 16) != 0 ? it.fog : 0L, (249 & 32) != 0 ? it.stars : 0.0f, (249 & 64) != 0 ? it.cover : RangesKt.coerceIn(it.getCover(), 0.0f, 1.0f), (249 & 128) != 0 ? it.fogAmount : 0.0f);
    }
}
