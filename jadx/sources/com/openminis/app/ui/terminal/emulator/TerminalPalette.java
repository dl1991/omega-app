package com.openminis.app.ui.terminal.emulator;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TerminalTypes.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0002\u0010\tJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0013\u0010\n\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u000e\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/terminal/emulator/TerminalPalette;", "", "<init>", "()V", "palette", "", "Landroidx/compose/ui/graphics/Color;", "[Landroidx/compose/ui/graphics/Color;", "buildPalette", "()[Landroidx/compose/ui/graphics/Color;", "defaultForeground", "getDefaultForeground-0d7_KjU", "()J", "J", "defaultBackground", "getDefaultBackground-0d7_KjU", "resolve", "color", "Lcom/openminis/app/ui/terminal/emulator/TerminalColor;", "isForeground", "", "bold", "resolve-XeAY9LY", "(Lcom/openminis/app/ui/terminal/emulator/TerminalColor;ZZ)J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalPalette {
    public static final TerminalPalette INSTANCE = new TerminalPalette();
    private static final Color[] palette = INSTANCE.buildPalette();
    private static final long defaultForeground = ColorKt.Color$default(204, 204, 204, 0, 8, null);
    private static final long defaultBackground = Color.INSTANCE.m5229getBlack0d7_KjU();
    public static final int $stable = 8;

    private TerminalPalette() {
    }

    private final Color[] buildPalette() {
        Color[] p = new Color[256];
        for (int i = 0; i < 256; i++) {
            p[i] = Color.m5193boximpl(Color.INSTANCE.m5229getBlack0d7_KjU());
        }
        p[0] = Color.m5193boximpl(ColorKt.Color$default(0, 0, 0, 0, 8, null));
        p[1] = Color.m5193boximpl(ColorKt.Color$default(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 0, 0, 0, 8, null));
        p[2] = Color.m5193boximpl(ColorKt.Color$default(0, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 0, 0, 8, null));
        p[3] = Color.m5193boximpl(ColorKt.Color$default(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 0, 0, 8, null));
        p[4] = Color.m5193boximpl(ColorKt.Color$default(0, 0, 238, 0, 8, null));
        p[5] = Color.m5193boximpl(ColorKt.Color$default(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 0, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 0, 8, null));
        p[6] = Color.m5193boximpl(ColorKt.Color$default(0, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 0, 8, null));
        p[7] = Color.m5193boximpl(ColorKt.Color$default(229, 229, 229, 0, 8, null));
        p[8] = Color.m5193boximpl(ColorKt.Color$default(127, 127, 127, 0, 8, null));
        p[9] = Color.m5193boximpl(ColorKt.Color$default(255, 0, 0, 0, 8, null));
        p[10] = Color.m5193boximpl(ColorKt.Color$default(0, 255, 0, 0, 8, null));
        p[11] = Color.m5193boximpl(ColorKt.Color$default(255, 255, 0, 0, 8, null));
        p[12] = Color.m5193boximpl(ColorKt.Color$default(92, 92, 255, 0, 8, null));
        p[13] = Color.m5193boximpl(ColorKt.Color$default(255, 0, 255, 0, 8, null));
        p[14] = Color.m5193boximpl(ColorKt.Color$default(0, 255, 255, 0, 8, null));
        p[15] = Color.m5193boximpl(ColorKt.Color$default(255, 255, 255, 0, 8, null));
        int idx = 16;
        int r = 0;
        while (r < 6) {
            int g = 0;
            while (g < 6) {
                int b = 0;
                while (b < 6) {
                    int rv = r == 0 ? 0 : (r * 40) + 55;
                    int gv = g == 0 ? 0 : (g * 40) + 55;
                    int bv = b == 0 ? 0 : (b * 40) + 55;
                    p[idx] = Color.m5193boximpl(ColorKt.Color$default(rv, gv, bv, 0, 8, null));
                    b++;
                    idx++;
                }
                g++;
            }
            r++;
        }
        int i2 = 0;
        while (i2 < 24) {
            int v = (i2 * 10) + 8;
            p[idx] = Color.m5193boximpl(ColorKt.Color$default(v, v, v, 0, 8, null));
            i2++;
            idx++;
        }
        return p;
    }

    /* JADX INFO: renamed from: getDefaultForeground-0d7_KjU, reason: not valid java name */
    public final long m12674getDefaultForeground0d7_KjU() {
        return defaultForeground;
    }

    /* JADX INFO: renamed from: getDefaultBackground-0d7_KjU, reason: not valid java name */
    public final long m12673getDefaultBackground0d7_KjU() {
        return defaultBackground;
    }

    /* JADX INFO: renamed from: resolve-XeAY9LY$default, reason: not valid java name */
    public static /* synthetic */ long m12672resolveXeAY9LY$default(TerminalPalette terminalPalette, TerminalColor terminalColor, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return terminalPalette.m12675resolveXeAY9LY(terminalColor, z, z2);
    }

    /* JADX INFO: renamed from: resolve-XeAY9LY, reason: not valid java name */
    public final long m12675resolveXeAY9LY(TerminalColor color, boolean isForeground, boolean bold) {
        Intrinsics.checkNotNullParameter(color, "color");
        if (color instanceof TerminalColor.Default) {
            return isForeground ? defaultForeground : defaultBackground;
        }
        if (color instanceof TerminalColor.Indexed) {
            return (bold && isForeground && ((TerminalColor.Indexed) color).getIndex() < 8) ? palette[((TerminalColor.Indexed) color).getIndex() + 8].m5213unboximpl() : palette[RangesKt.coerceIn(((TerminalColor.Indexed) color).getIndex(), 0, 255)].m5213unboximpl();
        }
        if (color instanceof TerminalColor.Rgb) {
            return ColorKt.Color$default(((TerminalColor.Rgb) color).getR(), ((TerminalColor.Rgb) color).getG(), ((TerminalColor.Rgb) color).getB(), 0, 8, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
