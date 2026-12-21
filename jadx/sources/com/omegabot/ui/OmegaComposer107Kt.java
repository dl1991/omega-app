package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.tools.AgentToolSwitch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaComposer107.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a%\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"OmegaInlineComposer", "", "inline", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "OmegaPopInModifier", "Landroidx/compose/ui/Modifier;", "key", "", "OmegaComposerPlus", "modifier", "onClick", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaComposerMenuToggles", "thinkingOn", "thinkingSupported", "onThinking", "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "web"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaComposer107Kt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerMenuToggles$lambda$11(boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        OmegaComposerMenuToggles(z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerPlus$lambda$3(Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        OmegaComposerPlus(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaInlineComposer$lambda$1(boolean z, Function2 function2, int i, Composer composer, int i2) {
        OmegaInlineComposer(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OmegaInlineComposer(final boolean inline, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(1897766141);
        ComposerKt.sourceInformation($composer2, "C(OmegaInlineComposer)P(1)42@1856L1095,42@1830L1121:OmegaComposer107.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(inline) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1897766141, $dirty, -1, "com.omegabot.ui.OmegaInlineComposer (OmegaComposer107.kt:41)");
            }
            $composer2.startReplaceGroup(-1393397918);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaComposer107.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (MeasurePolicy) new OmegaComposer107Kt$OmegaInlineComposer$1$1(inline);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MeasurePolicy measurePolicy$iv = (MeasurePolicy) it$iv;
            $composer2.endReplaceGroup();
            int $changed$iv = ($dirty >> 3) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            Modifier modifier$iv = Modifier.Companion;
            int compositeKeyHash$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv = (($changed$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv, localMap$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv))) {
                $this$Layout_u24lambda_u240$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv));
                $this$Layout_u24lambda_u240$iv.apply(Integer.valueOf(compositeKeyHash$iv), block$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv, materialized$iv, ComposeUiNode.Companion.getSetModifier());
            function2.invoke($composer2, Integer.valueOf(($changed$iv$iv >> 6) & 14));
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComposer107Kt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComposer107Kt.OmegaInlineComposer$lambda$1(inline, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaComposer107Kt$OmegaPopInModifier$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaComposer107.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00061 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ Object $key;

        C00061(Object obj) {
            this.$key = obj;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            return invoke((Modifier) p1, (Composer) p2, ((Number) p3).intValue());
        }

        public final Modifier invoke(Modifier $this$composed, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$composed, "$this$composed");
            $composer.startReplaceGroup(641463109);
            ComposerKt.sourceInformation($composer, "C68@3172L7,69@3192L52,70@3269L124,70@3249L144,71@3412L82:OmegaComposer107.kt#ekthvz");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(641463109, $changed, -1, "com.omegabot.ui.OmegaPopInModifier.<anonymous> (OmegaComposer107.kt:68)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            $composer.startReplaceGroup(976316158);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaComposer107.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$key);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = AnimatableKt.Animatable$default(reduce ? 1.0f : 0.0f, 0.0f, 2, (Object) null);
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final Animatable p = (Animatable) it$iv;
            $composer.endReplaceGroup();
            Object obj = this.$key;
            $composer.startReplaceGroup(976318694);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaComposer107.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(reduce) | $composer.changedInstance(p);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaComposer107Kt$OmegaPopInModifier$1$1$1(reduce, p, null);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(obj, (Function2) it$iv2, $composer, 0);
            $composer.startReplaceGroup(976323228);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaComposer107.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(p);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaComposer107Kt$OmegaPopInModifier$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj2) {
                        return OmegaComposer107Kt.C00061.invoke$lambda$3$lambda$2(p, (GraphicsLayerScope) obj2);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer($this$composed, (Function1) it$iv3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierGraphicsLayer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Animatable $p, GraphicsLayerScope $this$graphicsLayer) {
            Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
            float v = ((Number) $p.getValue()).floatValue();
            $this$graphicsLayer.setAlpha(v);
            float sc = (0.4f * v) + 0.6f;
            $this$graphicsLayer.setScaleX(sc);
            $this$graphicsLayer.setScaleY(sc);
            return Unit.INSTANCE;
        }
    }

    public static final Modifier OmegaPopInModifier(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ComposedModifierKt.composed$default(Modifier.Companion, (Function1) null, new C00061(key), 1, (Object) null);
    }

    public static final void OmegaComposerPlus(Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1745575184);
        ComposerKt.sourceInformation($composer2, "C(OmegaComposerPlus)77@3706L7,78@3718L333:OmegaComposer107.kt#ekthvz");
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
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1745575184, $dirty2, -1, "com.omegabot.ui.OmegaComposerPlus (OmegaComposer107.kt:76)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = TestTagKt.testTag(OmegaMotionKt.pressable$default(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(modifier3, Dp.constructor-impl(42)), RoundedCornerShapeKt.getCircleShape()), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.8d), Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), false, false, function0, 3, null), "omega_composer_plus");
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Modifier modifier4 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 691954923, "C83@3988L61:OmegaComposer107.kt#ekthvz");
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPlus(), "添加", null, Dp.constructor-impl(20), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComposer107Kt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComposer107Kt.OmegaComposerPlus$lambda$3(modifier2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaComposerMenuToggles(final boolean thinkingOn, final boolean thinkingSupported, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function0, "onThinking");
        Composer $composer3 = $composer.startRestartGroup(2003736967);
        ComposerKt.sourceInformation($composer3, "C(OmegaComposerMenuToggles)P(1,2)89@4300L7,90@4335L7,91@4377L7,92@4400L67,94@4505L54,96@4693L288,95@4583L90,93@4472L570,105@5080L65,107@5284L137,106@5169L95,104@5047L437:OmegaComposer107.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(thinkingOn) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(thinkingSupported) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2003736967, $dirty2, -1, "com.omegabot.ui.OmegaComposerMenuToggles (OmegaComposer107.kt:88)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final HapticFeedback hap = (HapticFeedback) objConsume3;
            $composer3.startReplaceGroup(-1665835775);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComposer107.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(AgentToolSwitch.BROWSER.isEnabled(ctx)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState web$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.Companion, "omega_menu_联网");
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-304889929, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaComposer107Kt.OmegaComposerMenuToggles.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C94@4507L50:OmegaComposer107.kt#ekthvz");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-304889929, $changed2, -1, "com.omegabot.ui.OmegaComposerMenuToggles.<anonymous> (OmegaComposer107.kt:94)");
                    }
                    TextKt.Text--4IGK_g(OmegaComposer107Kt.OmegaComposerMenuToggles$lambda$5(web$delegate) ? "联网：已开" : "联网：已关", (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54);
            $composer3.startReplaceGroup(-1665826178);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComposer107.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(hap) | $composer3.changedInstance(ctx);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaComposer107Kt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return OmegaComposer107Kt.OmegaComposerMenuToggles$lambda$8$lambda$7(hap, ctx, web$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv2, modifierTestTag, ComposableLambdaKt.rememberComposableLambda(-1182047404, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaComposer107Kt.OmegaComposerMenuToggles.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C95@4585L86:OmegaComposer107.kt#ekthvz");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1182047404, $changed2, -1, "com.omegabot.ui.OmegaComposerMenuToggles.<anonymous> (OmegaComposer107.kt:95)");
                    }
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getGlobe(), null, null, Dp.constructor-impl(18), OmegaComposer107Kt.OmegaComposerMenuToggles$lambda$5(web$delegate) ? s.m382getAccent0d7_KjU() : s.m390getInk20d7_KjU(), false, 0L, null, false, $composer4, 3126, 484);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer3, 3462, 496);
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.Companion, "omega_menu_深度思考");
            Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1118961184, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaComposer107Kt.OmegaComposerMenuToggles.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C105@5082L61:OmegaComposer107.kt#ekthvz");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1118961184, $changed2, -1, "com.omegabot.ui.OmegaComposerMenuToggles.<anonymous> (OmegaComposer107.kt:105)");
                    }
                    TextKt.Text--4IGK_g(thinkingOn ? "深度思考：已开" : "深度思考：已关", (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54);
            $composer3.startReplaceGroup(-1665807417);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaComposer107.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 112) == 32) | (($dirty2 & 896) == 256);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaComposer107Kt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return OmegaComposer107Kt.OmegaComposerMenuToggles$lambda$10$lambda$9(thinkingSupported, function0);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv3, modifierTestTag2, ComposableLambdaKt.rememberComposableLambda(-15782275, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaComposer107Kt.OmegaComposerMenuToggles.6
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C106@5171L91:OmegaComposer107.kt#ekthvz");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-15782275, $changed2, -1, "com.omegabot.ui.OmegaComposerMenuToggles.<anonymous> (OmegaComposer107.kt:106)");
                    }
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getZap(), null, null, Dp.constructor-impl(18), thinkingOn ? s.m382getAccent0d7_KjU() : s.m390getInk20d7_KjU(), false, 0L, null, false, $composer4, 3126, 484);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer3, 3462, 496);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaComposer107Kt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaComposer107Kt.OmegaComposerMenuToggles$lambda$11(thinkingOn, thinkingSupported, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaComposerMenuToggles$lambda$5(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void OmegaComposerMenuToggles$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerMenuToggles$lambda$8$lambda$7(HapticFeedback $hap, Context $ctx, MutableState $web$delegate) {
        OmegaComposerMenuToggles$lambda$6($web$delegate, !OmegaComposerMenuToggles$lambda$5($web$delegate));
        $hap.performHapticFeedback-CdsT49E(OmegaComposerMenuToggles$lambda$5($web$delegate) ? HapticFeedbackType.Companion.getToggleOn-5zf0vsI() : HapticFeedbackType.Companion.getToggleOff-5zf0vsI());
        AgentToolSwitch.BROWSER.setEnabled($ctx, OmegaComposerMenuToggles$lambda$5($web$delegate));
        OmegaToast.show$default(OmegaToast.INSTANCE, OmegaComposerMenuToggles$lambda$5($web$delegate) ? "联网已开：Omega 可以打开网页查资料" : "联网已关：本轮只用已有知识和本机工具", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaComposerMenuToggles$lambda$10$lambda$9(boolean $thinkingSupported, Function0 $onThinking) {
        if ($thinkingSupported) {
            $onThinking.invoke();
        } else {
            OmegaToast.INSTANCE.show("当前模型不支持深度思考，可以在模型选择里换一个推理模型", OmegaToastData.Tone.WARN);
        }
        return Unit.INSTANCE;
    }
}
