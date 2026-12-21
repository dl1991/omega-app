package com.openminis.app.ui.terminal.canvas;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.ui.terminal.TerminalFontsKt;
import com.openminis.app.ui.terminal.emulator.CursorShape;
import com.openminis.app.ui.terminal.emulator.TerminalCell;
import com.openminis.app.ui.terminal.emulator.TerminalEmulator;
import com.openminis.app.ui.terminal.emulator.TerminalPalette;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: TerminalCanvasView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001aH\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¨\u0006\u001e²\u0006\n\u0010\r\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"TerminalCanvasView", "", "emulator", "Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;", "modifier", "Landroidx/compose/ui/Modifier;", "fontSizeSp", "", "onResize", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "cols", "rows", "onTap", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/terminal/emulator/TerminalEmulator;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "drawCell", "canvas", "Landroid/graphics/Canvas;", "basePaint", "Landroid/graphics/Paint;", "cell", "Lcom/openminis/app/ui/terminal/emulator/TerminalCell;", "x", "y", "w", "h", "baselineOffset", "app_githubDebug", "cursorVisible", "", "version", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalCanvasViewKt {

    /* JADX INFO: compiled from: TerminalCanvasView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CursorShape.values().length];
            try {
                iArr[CursorShape.BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[CursorShape.UNDERLINE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[CursorShape.BAR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalCanvasView$lambda$32(TerminalEmulator terminalEmulator, Modifier modifier, float f, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        TerminalCanvasView(terminalEmulator, modifier, f, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TerminalCanvasView(final TerminalEmulator emulator, Modifier modifier, float fontSizeSp, final Function2<? super Integer, ? super Integer, Unit> onResize, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        Function0<Unit> function1;
        float fontSizeSp2;
        Object it$iv;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(emulator, "emulator");
        Intrinsics.checkNotNullParameter(onResize, "onResize");
        Composer $composer2 = $composer.startRestartGroup(216804632);
        ComposerKt.sourceInformation($composer2, "C(TerminalCanvasView)P(!1,2)52@2323L2,54@2362L7,61@2765L31,62@2813L219,71@3054L47,72@3115L42,73@3179L43,74@3248L32,76@3298L45,77@3360L45,80@3472L33,81@3531L106,81@3510L127,98@4307L31,99@4381L564,115@4962L24,124@5389L1146,146@6568L70,149@6646L4507,117@4992L6161:TerminalCanvasView.kt#g7ctne");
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
            f = fontSizeSp;
        } else if (($changed & 384) == 0) {
            f = fontSizeSp;
            $dirty |= $composer2.changed(f) ? 256 : 128;
        } else {
            f = fontSizeSp;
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
            fontSizeSp2 = f;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            fontSizeSp2 = i3 != 0 ? 13.0f : f;
            if (i4 != 0) {
                $composer2.startReplaceGroup(-1870563069);
                ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv2 = value$iv;
                }
                $composer2.endReplaceGroup();
                function1 = (Function0) it$iv2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(216804632, $dirty2, -1, "com.openminis.app.ui.terminal.canvas.TerminalCanvasView (TerminalCanvasView.kt:53)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            float fontSizePx = density.mo421toPxR2X_6o(TextUnitKt.getSp(fontSizeSp2));
            Typeface terminalTypeface = TerminalFontsKt.rememberJetBrainsMonoTypeface(false, $composer2, 0, 1);
            $composer2.startReplaceGroup(-1870547172);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(fontSizePx) | $composer2.changed(terminalTypeface);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Paint $this$TerminalCanvasView_u24lambda_u244_u24lambda_u243 = new Paint();
                $this$TerminalCanvasView_u24lambda_u244_u24lambda_u243.setTypeface(terminalTypeface);
                $this$TerminalCanvasView_u24lambda_u244_u24lambda_u243.setTextSize(fontSizePx);
                $this$TerminalCanvasView_u24lambda_u244_u24lambda_u243.setAntiAlias(true);
                $this$TerminalCanvasView_u24lambda_u244_u24lambda_u243.setSubpixelText(true);
                $composer2.updateRememberedValue($this$TerminalCanvasView_u24lambda_u244_u24lambda_u243);
                it$iv3 = $this$TerminalCanvasView_u24lambda_u244_u24lambda_u243;
            }
            final Paint paint = (Paint) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870539632);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(fontSizePx);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = Float.valueOf(paint.measureText("M"));
                $composer2.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            }
            final float cellWidth = ((Number) it$iv4).floatValue();
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870537685);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(fontSizePx);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = paint.getFontMetrics();
                $composer2.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            Paint.FontMetrics fm = (Paint.FontMetrics) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870535636);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(fontSizePx);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = Float.valueOf(fm.bottom - fm.top);
                $composer2.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            final float cellHeight = ((Number) it$iv6).floatValue();
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870533439);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(fontSizePx);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = Float.valueOf(-fm.top);
                $composer2.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            final float baselineOffset = ((Number) it$iv7).floatValue();
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870531826);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotIntStateKt.mutableIntStateOf(emulator.getCols());
                $composer2.updateRememberedValue(value$iv6);
                it$iv8 = value$iv6;
            }
            final MutableIntState cols$delegate = (MutableIntState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870529842);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = SnapshotIntStateKt.mutableIntStateOf(emulator.getRows());
                $composer2.updateRememberedValue(value$iv7);
                it$iv9 = value$iv7;
            }
            final MutableIntState rows$delegate = (MutableIntState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870526270);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            Object value$iv8 = $composer2.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer2.updateRememberedValue(value$iv8);
            }
            final MutableState cursorVisible$delegate = (MutableState) value$iv8;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1870524309);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = (Function2) new TerminalCanvasViewKt$TerminalCanvasView$2$1(cursorVisible$delegate, null);
                $composer2.updateRememberedValue(value$iv9);
                it$iv = value$iv9;
            } else {
                it$iv = it$iv10;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, 6);
            final State<Long> version = emulator.getVersion();
            $composer2.startReplaceGroup(-1870499552);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            Object value$iv10 = $composer2.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                $composer2.updateRememberedValue(value$iv10);
            }
            final MutableState scrollAccumPx = (MutableState) value$iv10;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1870496651);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changed(cellHeight) | $composer2.changedInstance(emulator);
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(TerminalCanvasViewKt.TerminalCanvasView$lambda$22$lambda$21(scrollAccumPx, cellHeight, emulator, ((Float) obj).floatValue()));
                    }
                };
                $composer2.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            Function1 applyScroll = (Function1) it$iv11;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer2.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU(), null, 2, null);
            Float fValueOf = Float.valueOf(cellHeight);
            $composer2.startReplaceGroup(-1870463813);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changedInstance(scope) | $composer2.changed(applyScroll);
            modifier3 = modifier4;
            Object it$iv12 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = (PointerInputEventHandler) new TerminalCanvasViewKt$TerminalCanvasView$3$1(scrollAccumPx, scope, applyScroll);
                $composer2.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            $composer2.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM260backgroundbw27NRU$default, fValueOf, (PointerInputEventHandler) it$iv12);
            Unit unit2 = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1870427161);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv8 = (57344 & $dirty2) == 16384;
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv13 = (PointerInputEventHandler) new TerminalCanvasViewKt$TerminalCanvasView$4$1(function1);
                $composer2.updateRememberedValue(value$iv13);
                it$iv13 = value$iv13;
            }
            $composer2.endReplaceGroup();
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, unit2, (PointerInputEventHandler) it$iv13);
            $composer2.startReplaceGroup(-1870420228);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalCanvasView.kt#9igjgp");
            boolean invalid$iv9 = $composer2.changed(cellWidth) | $composer2.changed(cellHeight) | (($dirty2 & 7168) == 2048) | $composer2.changed(version) | $composer2.changedInstance(emulator) | $composer2.changedInstance(paint) | $composer2.changed(baselineOffset);
            Object value$iv14 = $composer2.rememberedValue();
            if (invalid$iv9 || value$iv14 == Composer.INSTANCE.getEmpty()) {
                value$iv14 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalCanvasViewKt.TerminalCanvasView$lambda$31$lambda$30(cellWidth, cellHeight, onResize, emulator, cols$delegate, rows$delegate, version, paint, baselineOffset, cursorVisible$delegate, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv14);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierPointerInput2, (Function1) value$iv14, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f2 = fontSizeSp2;
            final Function0<Unit> function2 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalCanvasViewKt.TerminalCanvasView$lambda$32(emulator, modifier5, f2, onResize, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int TerminalCanvasView$lambda$10(MutableIntState $cols$delegate) {
        MutableIntState $this$getValue$iv = $cols$delegate;
        return $this$getValue$iv.getIntValue();
    }

    private static final int TerminalCanvasView$lambda$13(MutableIntState $rows$delegate) {
        MutableIntState $this$getValue$iv = $rows$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TerminalCanvasView$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TerminalCanvasView$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final long TerminalCanvasView$lambda$19(State<Long> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TerminalCanvasView$lambda$22$lambda$21(MutableState $scrollAccumPx, float $cellHeight, TerminalEmulator $emulator, float delta) {
        $scrollAccumPx.setValue(Float.valueOf(((Number) $scrollAccumPx.getValue()).floatValue() + delta));
        int rowDelta = (int) (((Number) $scrollAccumPx.getValue()).floatValue() / $cellHeight);
        if (rowDelta == 0) {
            return true;
        }
        int before = $emulator.getScrollOffset();
        $emulator.setScrollOffset(RangesKt.coerceAtLeast(before + rowDelta, 0));
        int applied = $emulator.getScrollOffset() - before;
        $scrollAccumPx.setValue(Float.valueOf(((Number) $scrollAccumPx.getValue()).floatValue() - (applied * $cellHeight)));
        if (applied == rowDelta) {
            return true;
        }
        $scrollAccumPx.setValue(Float.valueOf(0.0f));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:88:0x031f  */
    public static final Unit TerminalCanvasView$lambda$31$lambda$30(float $cellWidth, float $cellHeight, Function2 $onResize, TerminalEmulator $emulator, MutableIntState $cols$delegate, MutableIntState $rows$delegate, State $version$delegate, Paint $paint, float $baselineOffset, MutableState $cursorVisible$delegate, DrawScope Canvas) {
        int[] it;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        int newCols = Math.max(1, (int) (Float.intBitsToFloat(bits$iv$iv$iv) / $cellWidth));
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
        int newRows = Math.max(1, (int) (Float.intBitsToFloat(bits$iv$iv$iv2) / $cellHeight));
        if (newCols != TerminalCanvasView$lambda$10($cols$delegate) || newRows != TerminalCanvasView$lambda$13($rows$delegate)) {
            $cols$delegate.setIntValue(newCols);
            $rows$delegate.setIntValue(newRows);
            $onResize.invoke(Integer.valueOf(newCols), Integer.valueOf(newRows));
        }
        TerminalCanvasView$lambda$19($version$delegate);
        List<TerminalCell[]> listVisibleLines = $emulator.visibleLines();
        TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU();
        Canvas canvas = Canvas.getDrawContext().getCanvas();
        android.graphics.Canvas nc = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        int size = listVisibleLines.size();
        int r = 0;
        while (r < size) {
            TerminalCell[] row = listVisibleLines.get(r);
            float y = r * $cellHeight;
            int length = row.length;
            int c = 0;
            while (c < length) {
                TerminalCell cell = row[c];
                if (!cell.isWideTrailer()) {
                    drawCell(nc, $paint, cell, c * $cellWidth, y, $cellWidth, $cellHeight, $baselineOffset);
                }
                c++;
                listVisibleLines = listVisibleLines;
                r = r;
                length = length;
                row = row;
                size = size;
                nc = nc;
            }
            r++;
        }
        android.graphics.Canvas nc2 = nc;
        List<TerminalCell[]> list = listVisibleLines;
        int[] sel = $emulator.getSelectionRect().getValue();
        if (sel != null) {
            if (sel[1] < sel[3] || (sel[1] == sel[3] && sel[0] <= sel[2])) {
                it = new int[]{sel[0], sel[1], sel[2], sel[3]};
            } else {
                it = new int[]{sel[2], sel[3], sel[0], sel[1]};
            }
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(it[0]), Integer.valueOf(it[1]), Integer.valueOf(it[2]), Integer.valueOf(it[3])});
            int sx = ((Number) listListOf.get(0)).intValue();
            int sy = ((Number) listListOf.get(1)).intValue();
            int ex = ((Number) listListOf.get(2)).intValue();
            int ey = ((Number) listListOf.get(3)).intValue();
            Paint selPaint = new Paint();
            selPaint.setColor(Color.argb(102, 51, 153, 255));
            selPaint.setStyle(Paint.Style.FILL);
            if (sy <= ey) {
                int r2 = sy;
                while (true) {
                    if (r2 >= 0 && r2 < TerminalCanvasView$lambda$13($rows$delegate)) {
                        int cStart = r2 == sy ? sx : 0;
                        int cEnd = r2 == ey ? ex + 1 : TerminalCanvasView$lambda$10($cols$delegate);
                        if (cEnd > cStart) {
                            nc2.drawRect(cStart * $cellWidth, r2 * $cellHeight, cEnd * $cellWidth, (r2 + 1) * $cellHeight, selPaint);
                        }
                    }
                    if (r2 == ey) {
                        break;
                    }
                    r2++;
                    ey = ey;
                    sy = sy;
                    sel = sel;
                }
            }
        }
        if ($emulator.getCursorVisible() && TerminalCanvasView$lambda$16($cursorVisible$delegate)) {
            Pair<Integer, Integer> pairCursorPos = $emulator.cursorPos();
            int cc = pairCursorPos.component1().intValue();
            int cr = pairCursorPos.component2().intValue();
            if ($emulator.getScrollOffset() == 0) {
                if (cr >= 0 && cr < TerminalCanvasView$lambda$13($rows$delegate)) {
                    if (cc >= 0 && cc < TerminalCanvasView$lambda$10($cols$delegate)) {
                        float cx = cc * $cellWidth;
                        float cy = cr * $cellHeight;
                        Paint cursorPaint = new Paint();
                        cursorPaint.setColor(ColorKt.m5257toArgb8_81llA(TerminalPalette.INSTANCE.m12674getDefaultForeground0d7_KjU()));
                        cursorPaint.setStyle(Paint.Style.FILL);
                        switch (WhenMappings.$EnumSwitchMapping$0[$emulator.getCursorShape().ordinal()]) {
                            case 1:
                                nc2.drawRect(cx, cy, cx + $cellWidth, cy + $cellHeight, cursorPaint);
                                TerminalCell[] terminalCellArr = (TerminalCell[]) CollectionsKt.getOrNull(list, cr);
                                TerminalCell cell2 = terminalCellArr != null ? (TerminalCell) ArraysKt.getOrNull(terminalCellArr, cc) : null;
                                if (cell2 != null && cell2.getChar() != 32) {
                                    Paint textPaint = new Paint($paint);
                                    textPaint.setColor(ColorKt.m5257toArgb8_81llA(TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU()));
                                    nc2.drawText(new String(new int[]{cell2.getChar()}, 0, 1), cx, cy + $baselineOffset, textPaint);
                                }
                                break;
                            case 2:
                                nc2.drawRect(cx, (cy + $cellHeight) - 2.0f, cx + $cellWidth, cy + $cellHeight, cursorPaint);
                                break;
                            case 3:
                                nc2.drawRect(cx, cy, cx + 2.0f, cy + $cellHeight, cursorPaint);
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final void drawCell(android.graphics.Canvas canvas, Paint basePaint, TerminalCell cell, float x, float y, float w, float h, float baselineOffset) {
        Typeface typefaceCreate;
        int attrs = cell.m12670getAttributes7VLhiaI();
        boolean inverse = TextAttributes.m12681hasimpl(attrs, 32);
        boolean bold = TextAttributes.m12681hasimpl(attrs, 1);
        long fgColor = TerminalPalette.INSTANCE.m12675resolveXeAY9LY(inverse ? cell.getBackground() : cell.getForeground(), true, bold);
        long bgColor = TerminalPalette.m12672resolveXeAY9LY$default(TerminalPalette.INSTANCE, inverse ? cell.getForeground() : cell.getBackground(), false, false, 4, null);
        float cellW = cell.getWidth() == 2 ? 2 * w : w;
        if (!androidx.compose.ui.graphics.Color.m5204equalsimpl0(bgColor, TerminalPalette.INSTANCE.m12673getDefaultBackground0d7_KjU())) {
            Paint bgPaint = new Paint();
            bgPaint.setColor(ColorKt.m5257toArgb8_81llA(bgColor));
            bgPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(x, y, x + cellW, y + h, bgPaint);
        }
        int ch = cell.getChar();
        if (ch == 32 && !TextAttributes.m12681hasimpl(attrs, 8) && !TextAttributes.m12681hasimpl(attrs, 128)) {
            return;
        }
        Paint $this$drawCell_u24lambda_u2434 = new Paint(basePaint);
        $this$drawCell_u24lambda_u2434.setColor(ColorKt.m5257toArgb8_81llA(fgColor));
        $this$drawCell_u24lambda_u2434.setFakeBoldText(bold);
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
        $this$drawCell_u24lambda_u2434.setTypeface(typefaceCreate);
        if (TextAttributes.m12681hasimpl(attrs, 8)) {
            $this$drawCell_u24lambda_u2434.setUnderlineText(true);
        }
        if (TextAttributes.m12681hasimpl(attrs, 128)) {
            $this$drawCell_u24lambda_u2434.setStrikeThruText(true);
        }
        if (TextAttributes.m12681hasimpl(attrs, 2)) {
            $this$drawCell_u24lambda_u2434.setAlpha(128);
        }
        if (TextAttributes.m12681hasimpl(attrs, 64)) {
            $this$drawCell_u24lambda_u2434.setAlpha(0);
        }
        String s = new String(new int[]{ch}, 0, 1);
        canvas.drawText(s, x, y + baselineOffset, $this$drawCell_u24lambda_u2434);
    }
}
