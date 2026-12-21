package com.openminis.app.ui.glass;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import dev.chrisbanes.haze.HazeStyle;
import dev.chrisbanes.haze.HazeTint;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Frost.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0012J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0012J\u0015\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b#\u0010\u0014J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u0012J \u0010&\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0012R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006("}, d2 = {"Lcom/openminis/app/ui/glass/FrostTokens;", "", "<init>", "()V", "DarkBase", "Landroidx/compose/ui/graphics/Color;", "J", "LightBase", "skinDarkBase", "getSkinDarkBase-QN2ZGVo", "()Landroidx/compose/ui/graphics/Color;", "setSkinDarkBase-Y2TPw74", "(Landroidx/compose/ui/graphics/Color;)V", "skinLightBase", "getSkinLightBase-QN2ZGVo", "setSkinLightBase-Y2TPw74", "base", "dark", "", "base-vNxB06k", "(Z)J", "scrimAlpha", "", "level", "Lcom/openminis/app/ui/glass/FrostLevel;", "photo", "fallbackAlpha", "blurRadius", "Landroidx/compose/ui/unit/Dp;", "blurRadius-u2uoSUM", "(Lcom/openminis/app/ui/glass/FrostLevel;)F", "flat", "flat-XeAY9LY", "(ZLcom/openminis/app/ui/glass/FrostLevel;Z)J", "hairline", "hairline-vNxB06k", "rim", "Landroidx/compose/ui/graphics/Brush;", "style", "Ldev/chrisbanes/haze/HazeStyle;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrostTokens {
    private static volatile Color skinDarkBase;
    private static volatile Color skinLightBase;
    public static final FrostTokens INSTANCE = new FrostTokens();
    private static final long DarkBase = ColorKt.Color(4279966492L);
    private static final long LightBase = ColorKt.Color(4294967295L);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Frost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FrostLevel.values().length];
            try {
                iArr[FrostLevel.Card.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FrostLevel.Bar.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FrostLevel.Sheet.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FrostTokens() {
    }

    /* JADX INFO: renamed from: getSkinDarkBase-QN2ZGVo, reason: not valid java name */
    public final Color m11212getSkinDarkBaseQN2ZGVo() {
        return skinDarkBase;
    }

    /* JADX INFO: renamed from: setSkinDarkBase-Y2TPw74, reason: not valid java name */
    public final void m11215setSkinDarkBaseY2TPw74(Color color) {
        skinDarkBase = color;
    }

    /* JADX INFO: renamed from: getSkinLightBase-QN2ZGVo, reason: not valid java name */
    public final Color m11213getSkinLightBaseQN2ZGVo() {
        return skinLightBase;
    }

    /* JADX INFO: renamed from: setSkinLightBase-Y2TPw74, reason: not valid java name */
    public final void m11216setSkinLightBaseY2TPw74(Color color) {
        skinLightBase = color;
    }

    /* JADX INFO: renamed from: base-vNxB06k, reason: not valid java name */
    public final long m11209basevNxB06k(boolean dark) {
        Color color;
        if (dark) {
            color = skinDarkBase;
            if (color == null) {
                return DarkBase;
            }
        } else {
            color = skinLightBase;
            if (color == null) {
                return LightBase;
            }
        }
        return color.m5213unboximpl();
    }

    public static /* synthetic */ float scrimAlpha$default(FrostTokens frostTokens, boolean z, FrostLevel frostLevel, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return frostTokens.scrimAlpha(z, frostLevel, z2);
    }

    public final float scrimAlpha(boolean dark, FrostLevel level, boolean photo) {
        Intrinsics.checkNotNullParameter(level, "level");
        float f = 0.72f;
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
            case 2:
                if (dark) {
                    f = 0.62f;
                }
                break;
            case 3:
                if (!dark) {
                    f = 0.8f;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        float a = f;
        if (photo) {
            return Math.max(a, dark ? 0.84f : 0.86f);
        }
        return a;
    }

    public static /* synthetic */ float fallbackAlpha$default(FrostTokens frostTokens, FrostLevel frostLevel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return frostTokens.fallbackAlpha(frostLevel, z);
    }

    public final float fallbackAlpha(FrostLevel level, boolean photo) {
        Intrinsics.checkNotNullParameter(level, "level");
        if (photo) {
            return 0.93f;
        }
        return level == FrostLevel.Sheet ? 0.94f : 0.88f;
    }

    /* JADX INFO: renamed from: blurRadius-u2uoSUM, reason: not valid java name */
    public final float m11210blurRadiusu2uoSUM(FrostLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
            case 1:
                return Dp.m7946constructorimpl(24);
            case 2:
                return Dp.m7946constructorimpl(28);
            case 3:
                return Dp.m7946constructorimpl(32);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: flat-XeAY9LY$default, reason: not valid java name */
    public static /* synthetic */ long m11208flatXeAY9LY$default(FrostTokens frostTokens, boolean z, FrostLevel frostLevel, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            frostLevel = FrostLevel.Card;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return frostTokens.m11211flatXeAY9LY(z, frostLevel, z2);
    }

    /* JADX INFO: renamed from: flat-XeAY9LY, reason: not valid java name */
    public final long m11211flatXeAY9LY(boolean dark, FrostLevel level, boolean photo) {
        Intrinsics.checkNotNullParameter(level, "level");
        long jM11209basevNxB06k = m11209basevNxB06k(dark);
        return Color.m5201copywmQWz5c(jM11209basevNxB06k, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM11209basevNxB06k) : fallbackAlpha(level, photo), (14 & 2) != 0 ? Color.m5209getRedimpl(jM11209basevNxB06k) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM11209basevNxB06k) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM11209basevNxB06k) : 0.0f);
    }

    /* JADX INFO: renamed from: hairline-vNxB06k, reason: not valid java name */
    public final long m11214hairlinevNxB06k(boolean dark) {
        if (dark) {
            long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
            return Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
        }
        long jColor = ColorKt.Color(4279374356L);
        return Color.m5201copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jColor) : 0.09f, (14 & 2) != 0 ? Color.m5209getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jColor) : 0.0f);
    }

    public final Brush rim(boolean dark) {
        Brush.Companion companion = Brush.INSTANCE;
        Color[] colorArr = new Color[2];
        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
        colorArr[0] = Color.m5193boximpl(Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : dark ? 0.16f : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f));
        colorArr[1] = Color.m5193boximpl(m11214hairlinevNxB06k(dark));
        return Brush.Companion.m5159verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) colorArr), 0.0f, 0.0f, 0, 14, (Object) null);
    }

    public static /* synthetic */ HazeStyle style$default(FrostTokens frostTokens, boolean z, FrostLevel frostLevel, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return frostTokens.style(z, frostLevel, z2);
    }

    public final HazeStyle style(boolean dark, FrostLevel level, boolean photo) {
        Intrinsics.checkNotNullParameter(level, "level");
        long jM11209basevNxB06k = m11209basevNxB06k(dark);
        long jM11209basevNxB06k2 = m11209basevNxB06k(dark);
        return new HazeStyle(jM11209basevNxB06k, CollectionsKt.listOf(new HazeTint(Color.m5201copywmQWz5c(jM11209basevNxB06k2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM11209basevNxB06k2) : scrimAlpha(dark, level, photo), (14 & 2) != 0 ? Color.m5209getRedimpl(jM11209basevNxB06k2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM11209basevNxB06k2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM11209basevNxB06k2) : 0.0f), 0, 2, (DefaultConstructorMarker) null)), m11210blurRadiusu2uoSUM(level), dark ? 0.035f : 0.045f, new HazeTint(m11211flatXeAY9LY(dark, level, photo), 0, 2, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
    }
}
