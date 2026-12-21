package com.openminis.app.ui.glass;

import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.ui.theme.ThemeKt;
import dev.chrisbanes.haze.HazeChildKt;
import dev.chrisbanes.haze.HazeEffectScope;
import dev.chrisbanes.haze.HazeKt;
import dev.chrisbanes.haze.HazeState;
import dev.chrisbanes.haze.HazeStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: Frost.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a*\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0010*\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001aQ\u0010\u0012\u001a\u00020\u0010*\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a_\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"¢\u0006\u0002\b\r¢\u0006\u0002\b$H\u0007¢\u0006\u0004\b%\u0010&\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006'"}, d2 = {"LocalFrost", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/glass/FrostEnv;", "getLocalFrost", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "frostIsDark", "", "(Landroidx/compose/runtime/Composer;I)Z", "FrostHost", "", "enabled", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "frostSource", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "frosted", "shape", "Landroidx/compose/ui/graphics/Shape;", "level", "Lcom/openminis/app/ui/glass/FrostLevel;", OutlinedTextFieldKt.BorderId, "elevation", "Landroidx/compose/ui/unit/Dp;", "haze", "Ldev/chrisbanes/haze/HazeState;", "tint", "Landroidx/compose/ui/graphics/Color;", "frosted-vM50KUM", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Lcom/openminis/app/ui/glass/FrostLevel;ZFLdev/chrisbanes/haze/HazeState;JLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "FrostedSurface", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "FrostedSurface-WH-ejsw", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Lcom/openminis/app/ui/glass/FrostLevel;ZFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FrostKt {
    private static final ProvidableCompositionLocal<FrostEnv> LocalFrost = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.glass.FrostKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FrostKt.LocalFrost$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FrostHost$lambda$3(boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        FrostHost(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FrostedSurface_WH_ejsw$lambda$7(Modifier modifier, Shape shape, FrostLevel frostLevel, boolean z, float f, Function3 function3, int i, int i2, Composer composer, int i3) {
        m11206FrostedSurfaceWHejsw(modifier, shape, frostLevel, z, f, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrostEnv LocalFrost$lambda$0() {
        return new FrostEnv(null, null, false);
    }

    public static final ProvidableCompositionLocal<FrostEnv> getLocalFrost() {
        return LocalFrost;
    }

    public static final boolean frostIsDark(Composer $composer, int $changed) {
        boolean zBooleanValue;
        ComposerKt.sourceInformationMarkerStart($composer, -1678650996, "C(frostIsDark)140@5823L7:Frost.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1678650996, $changed, -1, "com.openminis.app.ui.glass.frostIsDark (Frost.kt:140)");
        }
        ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotActive);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (((Boolean) objConsume).booleanValue()) {
            $composer.startReplaceGroup(1650316149);
            ComposerKt.sourceInformation($composer, "140@5847L7");
            ProvidableCompositionLocal<Boolean> localMibotDark = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(localMibotDark);
            ComposerKt.sourceInformationMarkerEnd($composer);
            zBooleanValue = ((Boolean) objConsume2).booleanValue();
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(1650316765);
            ComposerKt.sourceInformation($composer, "141@5905L11");
            zBooleanValue = ColorKt.m5255luminance8_81llA(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface()) < 0.5f;
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return zBooleanValue;
    }

    public static final void FrostHost(boolean enabled, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        boolean z;
        final boolean enabled2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-832979123);
        ComposerKt.sourceInformation($composer2, "C(FrostHost)P(1)149@6205L19,150@6250L7,151@6289L7,152@6316L46,152@6363L16,154@6482L91,155@6628L13,155@6578L63:Frost.kt#ffyv6g");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            z = enabled;
        } else if (($changed & 6) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 4 : 2;
        } else {
            z = enabled;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            enabled2 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-832979123, $dirty, -1, "com.openminis.app.ui.glass.FrostHost (Frost.kt:148)");
            }
            HazeState haze = HazeKt.rememberHazeState(false, $composer2, 0, 1);
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            View view = (View) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume2;
            $composer2.startReplaceGroup(1674633604);
            ComposerKt.sourceInformation($composer2, "CC(remember):Frost.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(context);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = GlassPrefs.INSTANCE.flow(context);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            GlassSettings settings = (GlassSettings) SnapshotStateKt.collectAsState((StateFlow) it$iv, null, $composer2, 0, 1).getValue();
            boolean photo = settings.getMode() == BackdropMode.PHOTO && settings.getPhotoPath() != null;
            $composer2.startReplaceGroup(1674638961);
            ComposerKt.sourceInformation($composer2, "CC(remember):Frost.kt#9igjgp");
            boolean invalid$iv2 = (($dirty & 14) == 4) | $composer2.changed(haze) | $composer2.changed(view) | $composer2.changed(photo);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new FrostEnv(enabled2 ? haze : null, view, photo);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            FrostEnv env = (FrostEnv) it$iv2;
            $composer2.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(LocalFrost.provides(env), ComposableLambdaKt.rememberComposableLambda(962823181, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.FrostKt.FrostHost.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C155@6630L9:Frost.kt#ffyv6g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(962823181, $changed2, -1, "com.openminis.app.ui.glass.FrostHost.<anonymous> (Frost.kt:155)");
                    }
                    content.invoke($composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            enabled2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.FrostKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FrostKt.FrostHost$lambda$3(enabled2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Modifier frostSource(Modifier $this$frostSource, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$frostSource, "<this>");
        $composer.startReplaceGroup(866047599);
        ComposerKt.sourceInformation($composer, "C(frostSource)161@6803L7:Frost.kt#ffyv6g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(866047599, $changed, -1, "com.openminis.app.ui.glass.frostSource (Frost.kt:160)");
        }
        ProvidableCompositionLocal<FrostEnv> providableCompositionLocal = LocalFrost;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        HazeState haze = ((FrostEnv) objConsume).getHaze();
        if (haze == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return $this$frostSource;
        }
        Modifier modifierHazeSource$default = HazeKt.hazeSource$default($this$frostSource, haze, 0.0f, null, 6, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return modifierHazeSource$default;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX INFO: renamed from: frosted-vM50KUM, reason: not valid java name */
    public static final Modifier m11207frostedvM50KUM(Modifier frosted, Shape shape, FrostLevel level, boolean border, float elevation, HazeState haze, long tint, Composer $composer, int $changed, int i) {
        HazeState haze2;
        Modifier modifierM260backgroundbw27NRU$default;
        Intrinsics.checkNotNullParameter(frosted, "$this$frosted");
        $composer.startReplaceGroup(1651848088);
        ComposerKt.sourceInformation($composer, "C(frosted)P(4,3!1,1:c#ui.unit.Dp!,5:c#ui.graphics.Color)180@7446L13,181@7485L7,182@7518L7,192@8012L22:Frost.kt#ffyv6g");
        Shape shape2 = (i & 1) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        FrostLevel level2 = (i & 2) != 0 ? FrostLevel.Card : level;
        boolean border2 = (i & 4) != 0 ? true : border;
        float elevation2 = (i & 8) != 0 ? Dp.m7946constructorimpl(0) : elevation;
        HazeState haze3 = (i & 16) != 0 ? null : haze;
        long tint2 = (i & 32) != 0 ? Color.INSTANCE.m5238getTransparent0d7_KjU() : tint;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1651848088, $changed, -1, "com.openminis.app.ui.glass.frosted (Frost.kt:179)");
        }
        boolean dark = frostIsDark($composer, 0);
        ProvidableCompositionLocal<FrostEnv> providableCompositionLocal = LocalFrost;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        FrostEnv env = (FrostEnv) objConsume;
        ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(localView);
        ComposerKt.sourceInformationMarkerEnd($composer);
        View view = (View) objConsume2;
        if (haze3 == null) {
            haze2 = env.getHaze();
            if (haze2 == null) {
                haze2 = null;
            } else {
                if (!(env.getHostView() == null || env.getHostView() == view)) {
                    haze2 = null;
                }
            }
        } else {
            haze2 = haze3;
        }
        HazeState state = haze2;
        boolean blur = state != null && Build.VERSION.SDK_INT >= 31;
        Modifier m = frosted;
        int $this$dp$iv = Dp.m7945compareTo0680j_4(elevation2, Dp.m7946constructorimpl(0));
        if ($this$dp$iv > 0) {
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            long c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : dark ? 0.3f : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
            m = ShadowKt.m4805shadows4CzXII(m, elevation2, shape2, false, c, c);
        }
        Modifier m2 = ClipKt.clip(m, shape2);
        if (blur) {
            HazeStyle hazeStyleStyle = FrostTokens.INSTANCE.style(dark, level2, env.getPhoto());
            $composer.startReplaceGroup(1475971619);
            ComposerKt.sourceInformation($composer, "CC(remember):Frost.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.glass.FrostKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FrostKt.frosted_vM50KUM$lambda$6$lambda$5((HazeEffectScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            modifierM260backgroundbw27NRU$default = HazeChildKt.hazeEffect(m2, state, hazeStyleStyle, (Function1) it$iv);
        } else {
            modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(m2, FrostTokens.INSTANCE.m11211flatXeAY9LY(dark, level2, env.getPhoto()), null, 2, null);
        }
        Modifier m3 = modifierM260backgroundbw27NRU$default;
        Modifier m4 = Color.m5205getAlphaimpl(tint2) > 0.0f ? BackgroundKt.m260backgroundbw27NRU$default(m3, tint2, null, 2, null) : m3;
        if (border2) {
            m4 = BorderKt.m274borderziNgDLE(m4, Dp.m7946constructorimpl(1), FrostTokens.INSTANCE.rim(dark), shape2);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return m4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit frosted_vM50KUM$lambda$6$lambda$5(HazeEffectScope hazeEffect) {
        Intrinsics.checkNotNullParameter(hazeEffect, "$this$hazeEffect");
        hazeEffect.setBlurEnabled(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0255  */
    /* JADX INFO: renamed from: FrostedSurface-WH-ejsw, reason: not valid java name */
    public static final void m11206FrostedSurfaceWHejsw(Modifier modifier, Shape shape, FrostLevel level, boolean border, float elevation, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Shape shape2;
        FrostLevel level2;
        boolean z;
        float elevation2;
        Function0<ComposeUiNode> function0;
        FrostLevel level3;
        boolean border2;
        Shape shape3;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-427258916);
        ComposerKt.sourceInformation($composer2, "C(FrostedSurface)P(4,5,3!1,2:c#ui.unit.Dp)211@8584L40,211@8571L73:Frost.kt#ffyv6g");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            shape2 = shape;
        } else if (($changed & 48) == 0) {
            shape2 = shape;
            $dirty |= $composer2.changed(shape2) ? 32 : 16;
        } else {
            shape2 = shape;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            level2 = level;
        } else if (($changed & 384) == 0) {
            level2 = level;
            $dirty |= $composer2.changed(level2) ? 256 : 128;
        } else {
            level2 = level;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            z = border;
        } else if (($changed & 3072) == 0) {
            z = border;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = border;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            elevation2 = elevation;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            elevation2 = elevation;
            $dirty |= $composer2.changed(elevation2) ? 16384 : 8192;
        } else {
            elevation2 = elevation;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 131072 : 65536;
        }
        if ((74899 & $dirty) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            level3 = level2;
            border2 = z;
            shape3 = shape2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            Shape shape4 = i3 != 0 ? RectangleShapeKt.getRectangleShape() : shape2;
            if (i4 != 0) {
                level2 = FrostLevel.Card;
            }
            boolean border3 = i5 != 0 ? true : z;
            float elevation3 = i6 != 0 ? Dp.m7946constructorimpl(0) : elevation2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-427258916, $dirty, -1, "com.openminis.app.ui.glass.FrostedSurface (Frost.kt:210)");
            }
            Modifier modifier$iv = m11207frostedvM50KUM(modifier4, shape4, level2, border3, elevation3, null, 0L, $composer2, ($dirty & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (57344 & $dirty), 48);
            int $changed$iv = ($dirty >> 6) & 7168;
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            Modifier modifier5 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Shape shape5 = shape4;
            boolean border4 = border3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            float elevation4 = elevation3;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                level3 = level2;
            } else {
                level3 = level2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                content.invoke(BoxScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                border2 = border4;
                shape3 = shape5;
                elevation2 = elevation4;
                modifier3 = modifier5;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            content.invoke(BoxScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            border2 = border4;
            shape3 = shape5;
            elevation2 = elevation4;
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            final Shape shape6 = shape3;
            final FrostLevel frostLevel = level3;
            final boolean z2 = border2;
            final float f = elevation2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.FrostKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FrostKt.FrostedSurface_WH_ejsw$lambda$7(modifier6, shape6, frostLevel, z2, f, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
