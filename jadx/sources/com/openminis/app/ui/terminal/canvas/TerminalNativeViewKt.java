package com.openminis.app.ui.terminal.canvas;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.openminis.app.ui.terminal.TerminalFontsKt;
import com.openminis.app.ui.terminal.emulator.TerminalCell;
import com.openminis.app.ui.terminal.emulator.TerminalEmulator;
import com.openminis.app.ui.terminal.emulator.TerminalPalette;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: TerminalNativeView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\n*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001aH\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002¨\u0006\""}, d2 = {"TerminalNativeViewCompose", "", "emulator", "Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;", "modifier", "Landroidx/compose/ui/Modifier;", "fontSizeSp", "", "onResize", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "cols", "rows", "onTap", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "toArgbInt", "Landroidx/compose/ui/graphics/Color;", "toArgbInt-8_81llA", "(J)I", "drawCellNative", "canvas", "Landroid/graphics/Canvas;", "basePaint", "Landroid/graphics/Paint;", "cell", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "x", "y", "w", "h", "baselineOffset", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalNativeViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalNativeViewCompose$lambda$7(TerminalEmulator terminalEmulator, Modifier modifier, float f, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        TerminalNativeViewCompose(terminalEmulator, modifier, f, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TerminalNativeViewCompose(final TerminalEmulator emulator, Modifier modifier, float fontSizeSp, final Function2<? super Integer, ? super Integer, Unit> onResize, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float fontSizeSp2;
        final Function0<Unit> function1;
        Modifier modifier3;
        final float fontSizeSp3;
        Intrinsics.checkNotNullParameter(emulator, "emulator");
        Intrinsics.checkNotNullParameter(onResize, "onResize");
        Composer $composer2 = $composer.startRestartGroup(-1366106636);
        ComposerKt.sourceInformation($composer2, "C(TerminalNativeViewCompose)P(!1,2)54@2367L2,56@2394L31,59@2490L186,65@2695L121,57@2430L393:TerminalNativeView.kt#g7ctne");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(emulator) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            fontSizeSp2 = fontSizeSp;
        } else if (($changed & 384) == 0) {
            fontSizeSp2 = fontSizeSp;
            $dirty |= $composer2.changed(fontSizeSp2) ? 256 : 128;
        } else {
            fontSizeSp2 = fontSizeSp;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onResize) ? 2048 : 1024;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function1 = function0;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            fontSizeSp3 = fontSizeSp2;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (i3 != 0) {
                fontSizeSp2 = 13.0f;
            }
            if (i4 != 0) {
                $composer2.startReplaceGroup(1207472820);
                ComposerKt.sourceInformation($composer2, "CC(remember):TerminalNativeView.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function1 = (Function0) it$iv;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1366106636, $dirty2, -1, "com.openminis.app.ui.terminal.canvas.TerminalNativeViewCompose (TerminalNativeView.kt:55)");
            }
            final Typeface typeface = TerminalFontsKt.rememberJetBrainsMonoTypeface(false, $composer2, 0, 1);
            $composer2.startReplaceGroup(1207476940);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalNativeView.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(typeface) | (($dirty2 & 896) == 256) | $composer2.changedInstance(emulator) | (($dirty2 & 7168) == 2048) | (($dirty2 & 57344) == 16384);
            Object value$iv2 = $composer2.rememberedValue();
            if (invalid$iv || value$iv2 == Composer.INSTANCE.getEmpty()) {
                final float f = fontSizeSp2;
                final Function0<Unit> function2 = function1;
                value$iv2 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalNativeViewKt.TerminalNativeViewCompose$lambda$4$lambda$3(typeface, f, emulator, onResize, function2, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            }
            Function1 function3 = (Function1) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1207483435);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalNativeView.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 896) == 256) | $composer2.changedInstance(emulator) | (($dirty2 & 7168) == 2048) | (($dirty2 & 57344) == 16384);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                fontSizeSp3 = fontSizeSp2;
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalNativeViewKt.TerminalNativeViewCompose$lambda$6$lambda$5(fontSizeSp3, emulator, onResize, function1, (TerminalNativeView) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            } else {
                fontSizeSp3 = fontSizeSp2;
            }
            $composer2.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function3, modifier3, (Function1) it$iv2, $composer2, $dirty2 & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final float f2 = fontSizeSp3;
            final Function0<Unit> function4 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.canvas.TerminalNativeViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalNativeViewKt.TerminalNativeViewCompose$lambda$7(emulator, modifier4, f2, onResize, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TerminalNativeView TerminalNativeViewCompose$lambda$4$lambda$3(Typeface $typeface, float $fontSizeSp, TerminalEmulator $emulator, Function2 $onResize, Function0 $onTap, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        TerminalNativeView $this$TerminalNativeViewCompose_u24lambda_u244_u24lambda_u243_u24lambda_u242 = new TerminalNativeView(ctx, $typeface);
        $this$TerminalNativeViewCompose_u24lambda_u244_u24lambda_u243_u24lambda_u242.setFontSizeSp($fontSizeSp);
        $this$TerminalNativeViewCompose_u24lambda_u244_u24lambda_u243_u24lambda_u242.attachEmulator($emulator, $onResize, $onTap);
        return $this$TerminalNativeViewCompose_u24lambda_u244_u24lambda_u243_u24lambda_u242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalNativeViewCompose$lambda$6$lambda$5(float $fontSizeSp, TerminalEmulator $emulator, Function2 $onResize, Function0 $onTap, TerminalNativeView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontSizeSp($fontSizeSp);
        view.attachEmulator($emulator, $onResize, $onTap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toArgbInt-8_81llA, reason: not valid java name */
    public static final int m12661toArgbInt8_81llA(long $this$toArgbInt_u2d8_81llA) {
        return Color.argb((int) (androidx.compose.ui.graphics.Color.m5205getAlphaimpl($this$toArgbInt_u2d8_81llA) * 255.0f), (int) (androidx.compose.ui.graphics.Color.m5209getRedimpl($this$toArgbInt_u2d8_81llA) * 255.0f), (int) (androidx.compose.ui.graphics.Color.m5208getGreenimpl($this$toArgbInt_u2d8_81llA) * 255.0f), (int) (androidx.compose.ui.graphics.Color.m5206getBlueimpl($this$toArgbInt_u2d8_81llA) * 255.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawCellNative(Canvas canvas, Paint basePaint, TerminalCell cell, float x, float y, float w, float h, float baselineOffset) {
        Typeface typefaceCreate;
        int attrs = cell.m12670getAttributes7VLhiaI();
        boolean inverse = TextAttributes.m12681hasimpl(attrs, 32);
        boolean bold = TextAttributes.m12681hasimpl(attrs, 1);
        long fgColor = TerminalPalette.INSTANCE.m12675resolveXeAY9LY(inverse ? cell.getBackground() : cell.getForeground(), true, bold);
        long bgColor = TerminalPalette.m12672resolveXeAY9LY$default(TerminalPalette.INSTANCE, inverse ? cell.getForeground() : cell.getBackground(), false, false, 4, null);
        float cellW = cell.getWidth() == 2 ? 2 * w : w;
        if (!androidx.compose.ui.graphics.Color.m5204equalsimpl0(bgColor, TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU())) {
            Paint bgPaint = new Paint();
            bgPaint.setColor(m12661toArgbInt8_81llA(bgColor));
            bgPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(x, y, x + cellW, y + h, bgPaint);
        }
        int ch = cell.getChar();
        if (ch == 32 && !TextAttributes.m12681hasimpl(attrs, 8) && !TextAttributes.m12681hasimpl(attrs, 128)) {
            return;
        }
        Paint $this$drawCellNative_u24lambda_u249 = new Paint(basePaint);
        $this$drawCellNative_u24lambda_u249.setColor(m12661toArgbInt8_81llA(fgColor));
        $this$drawCellNative_u24lambda_u249.setFakeBoldText(bold);
        boolean italic = TextAttributes.m12681hasimpl(attrs, 4);
        Typeface typeface = basePaint.getTypeface();
        if (typeface == null) {
            typeface = Typeface.MONOSPACE;
        }
        Typeface base = typeface;
        if (bold && italic) {
            typefaceCreate = Typeface.create(base, 3);
        } else if (bold) {
            typefaceCreate = Typeface.create(base, 1);
        } else {
            typefaceCreate = italic ? Typeface.create(base, 2) : base;
        }
        $this$drawCellNative_u24lambda_u249.setTypeface(typefaceCreate);
        if (TextAttributes.m12681hasimpl(attrs, 8)) {
            $this$drawCellNative_u24lambda_u249.setUnderlineText(true);
        }
        if (TextAttributes.m12681hasimpl(attrs, 128)) {
            $this$drawCellNative_u24lambda_u249.setStrikeThruText(true);
        }
        if (TextAttributes.m12681hasimpl(attrs, 2)) {
            $this$drawCellNative_u24lambda_u249.setAlpha(128);
        }
        if (TextAttributes.m12681hasimpl(attrs, 64)) {
            $this$drawCellNative_u24lambda_u249.setAlpha(0);
        }
        canvas.drawText(new String(new int[]{ch}, 0, 1), x, y + baselineOffset, $this$drawCellNative_u24lambda_u249);
    }
}
