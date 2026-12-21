package com.openminis.app.ui.components;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: DecorativeAnimation.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\u0013\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n\u001a\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007\u001a?\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"animationLayer", "Landroidx/compose/ui/Modifier;", "rememberDecorativeTick", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "decorativePhase", "", "nanos", "periodMs", "", "offsetMs", "decorativePingPong", "phase", "DecorativeSpinner", "", "color", "Landroidx/compose/ui/graphics/Color;", "modifier", "strokeWidth", "Landroidx/compose/ui/unit/Dp;", "sweepFraction", "DecorativeSpinner-eYu-_1M", "(JLandroidx/compose/ui/Modifier;FFILandroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DecorativeAnimationKt {

    /* JADX INFO: compiled from: DecorativeAnimation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DecorativeSpinner_eYu__1M$lambda$8(long j, Modifier modifier, float f, float f2, int i, int i2, int i3, Composer composer, int i4) {
        m11092DecorativeSpinnereYu_1M(j, modifier, f, f2, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final Modifier animationLayer(Modifier $this$animationLayer) {
        Intrinsics.checkNotNullParameter($this$animationLayer, "<this>");
        return GraphicsLayerModifierKt.m5369graphicsLayer_6ThJ44$default($this$animationLayer, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null);
    }

    public static final State<Long> rememberDecorativeTick(Composer $composer, int $changed) {
        $composer.startReplaceGroup(196217527);
        ComposerKt.sourceInformation($composer, "C(rememberDecorativeTick)136@5810L7,137@5846L693,137@5822L717:DecorativeAnimation.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(196217527, $changed, -1, "com.openminis.app.ui.components.rememberDecorativeTick (DecorativeAnimation.kt:127)");
        }
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final LifecycleOwner owner = (LifecycleOwner) objConsume;
        $composer.startReplaceGroup(-1646905645);
        ComposerKt.sourceInformation($composer, "CC(remember):DecorativeAnimation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(owner);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.DecorativeAnimationKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DecorativeAnimationKt.rememberDecorativeTick$lambda$3$lambda$2(owner, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(owner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv, $composer, 0);
        State<Long> nanos = DecorativeClock.INSTANCE.getNanos();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return nanos;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberDecorativeTick$lambda$3$lambda$2(final LifecycleOwner $owner, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.BooleanRef held = new Ref.BooleanRef();
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.components.DecorativeAnimationKt$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                DecorativeAnimationKt.rememberDecorativeTick$lambda$3$lambda$2$lambda$0(held, lifecycleOwner, event);
            }
        };
        $owner.getLifecycle().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.DecorativeAnimationKt$rememberDecorativeTick$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $owner.getLifecycle().removeObserver(observer);
                DecorativeAnimationKt.rememberDecorativeTick$lambda$3$lambda$2$drop(held);
            }
        };
    }

    private static final void rememberDecorativeTick$lambda$3$lambda$2$hold(Ref.BooleanRef held) {
        if (held.element) {
            return;
        }
        held.element = true;
        DecorativeClock.INSTANCE.acquire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberDecorativeTick$lambda$3$lambda$2$drop(Ref.BooleanRef held) {
        if (held.element) {
            held.element = false;
            DecorativeClock.INSTANCE.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberDecorativeTick$lambda$3$lambda$2$lambda$0(Ref.BooleanRef $held, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                rememberDecorativeTick$lambda$3$lambda$2$hold($held);
                break;
            case 2:
                rememberDecorativeTick$lambda$3$lambda$2$drop($held);
                break;
        }
    }

    public static /* synthetic */ float decorativePhase$default(long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return decorativePhase(j, i, i2);
    }

    public static final float decorativePhase(long nanos, int periodMs, int offsetMs) {
        if (periodMs <= 0) {
            return 0.0f;
        }
        long periodNs = ((long) periodMs) * 1000000;
        long shifted = nanos - (((long) offsetMs) * 1000000);
        long m = shifted % periodNs;
        long pos = m < 0 ? m + periodNs : m;
        float r = pos / periodNs;
        if (r >= 1.0f) {
            return 0.0f;
        }
        return r;
    }

    public static final float decorativePingPong(float phase) {
        float p = phase - ((float) Math.floor(phase));
        return p < 0.5f ? 2.0f * p : 2.0f * (1.0f - p);
    }

    /* JADX INFO: renamed from: DecorativeSpinner-eYu-_1M, reason: not valid java name */
    public static final void m11092DecorativeSpinnereYu_1M(final long color, Modifier modifier, float strokeWidth, float sweepFraction, int periodMs, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final float strokeWidth2;
        final float sweepFraction2;
        final int periodMs2;
        Modifier modifier3;
        int periodMs3;
        float sweepFraction3;
        float sweepFraction4;
        Composer $composer2 = $composer.startRestartGroup(57571518);
        ComposerKt.sourceInformation($composer2, "C(DecorativeSpinner)P(0:c#ui.graphics.Color!1,3:c#ui.unit.Dp,4)214@8988L24,216@9067L80,219@9155L399,215@9017L537:DecorativeAnimation.kt#dpus3e");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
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
            strokeWidth2 = strokeWidth;
        } else if (($changed & 384) == 0) {
            strokeWidth2 = strokeWidth;
            $dirty |= $composer2.changed(strokeWidth2) ? 256 : 128;
        } else {
            strokeWidth2 = strokeWidth;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            sweepFraction2 = sweepFraction;
        } else if (($changed & 3072) == 0) {
            sweepFraction2 = sweepFraction;
            $dirty |= $composer2.changed(sweepFraction2) ? 2048 : 1024;
        } else {
            sweepFraction2 = sweepFraction;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            periodMs2 = periodMs;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            periodMs2 = periodMs;
            $dirty |= $composer2.changed(periodMs2) ? 16384 : 8192;
        } else {
            periodMs2 = periodMs;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            periodMs3 = periodMs2;
            modifier3 = modifier2;
            sweepFraction3 = sweepFraction2;
            sweepFraction4 = strokeWidth2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (i3 != 0) {
                strokeWidth2 = Dp.m7946constructorimpl(2);
            }
            if (i4 != 0) {
                sweepFraction2 = 0.75f;
            }
            if (i5 != 0) {
                periodMs2 = 900;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(57571518, $dirty, -1, "com.openminis.app.ui.components.DecorativeSpinner (DecorativeAnimation.kt:213)");
            }
            final State<Long> stateRememberDecorativeTick = rememberDecorativeTick($composer2, 0);
            $composer2.startReplaceGroup(-641157483);
            ComposerKt.sourceInformation($composer2, "CC(remember):DecorativeAnimation.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(stateRememberDecorativeTick) | ((57344 & $dirty) == 16384);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.DecorativeAnimationKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DecorativeAnimationKt.DecorativeSpinner_eYu__1M$lambda$5$lambda$4(stateRememberDecorativeTick, periodMs2, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier4, (Function1) it$iv);
            $composer2.startReplaceGroup(-641154348);
            ComposerKt.sourceInformation($composer2, "CC(remember):DecorativeAnimation.kt#9igjgp");
            boolean invalid$iv2 = (($dirty & 896) == 256) | (($dirty & 14) == 4) | (($dirty & 7168) == 2048);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.components.DecorativeAnimationKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DecorativeAnimationKt.DecorativeSpinner_eYu__1M$lambda$7$lambda$6(strokeWidth2, color, sweepFraction2, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierGraphicsLayer, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            periodMs3 = periodMs2;
            sweepFraction3 = sweepFraction2;
            sweepFraction4 = strokeWidth2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f = sweepFraction4;
            final float f2 = sweepFraction3;
            final int i6 = periodMs3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.DecorativeAnimationKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DecorativeAnimationKt.DecorativeSpinner_eYu__1M$lambda$8(color, modifier5, f, f2, i6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DecorativeSpinner_eYu__1M$lambda$5$lambda$4(State $tick, int $periodMs, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(decorativePhase$default(((Number) $tick.getValue()).longValue(), $periodMs, 0, 4, null) * 360.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DecorativeSpinner_eYu__1M$lambda$7$lambda$6(float $strokeWidth, long $color, float $sweepFraction, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float px = Canvas.mo422toPx0680j_4($strokeWidth);
        float inset = px / 2.0f;
        long v1$iv$iv = Float.floatToRawIntBits(inset);
        long v2$iv$iv = Float.floatToRawIntBits(inset);
        long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float width$iv = Float.intBitsToFloat(bits$iv$iv$iv) - px;
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2) - px;
        long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
        DrawScope.m5761drawArcyD3GUKo$default(Canvas, $color, 0.0f, $sweepFraction * 360.0f, false, jM4951constructorimpl, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(px, 0.0f, StrokeCap.INSTANCE.m5574getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        return Unit.INSTANCE;
    }
}
