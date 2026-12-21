package com.omegabot.ui;

import android.os.SystemClock;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.RippleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Dp;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.uistate.UiStates;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: OmegaMotion.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\t\u001a,\u0010\n\u001a\u00020\u000b*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u001a&\u0010\u0011\u001a\u00020\u000b*\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u001a)\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001e\u0010\u001c\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u001a-\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0012\u0010)\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001f\u001a\u00020&¨\u0006*²\u0006\n\u0010+\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0019X\u008a\u0084\u0002"}, d2 = {"animatedScheme", "Landroidx/compose/material3/ColorScheme;", "target", "reduceMotion", "", "(Landroidx/compose/material3/ColorScheme;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;", "animatedSkin", "Lcom/omegabot/ui/OmegaSkin;", "s", "(Lcom/omegabot/ui/OmegaSkin;Landroidx/compose/runtime/Composer;I)Lcom/omegabot/ui/OmegaSkin;", "pressable", "Landroidx/compose/ui/Modifier;", "enabled", "haptic", "onClick", "Lkotlin/Function0;", "", "pressableLong", "onLongClick", "rememberShimmerBrush", "Landroidx/compose/ui/graphics/Brush;", "base", "Landroidx/compose/ui/graphics/Color;", "highlight", "widthPx", "", "rememberShimmerBrush-Klgx-Pg", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/Brush;", "staggerIn", "index", "", "key", "", "ac", "c", "spec", "Landroidx/compose/animation/core/AnimationSpec;", "label", "", "ac-3J-VO9M", "(JLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)J", "omegaMessageEnter", "app_githubDebug", UiStates.PRESSED, "scale", "x", "shown", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaMotionKt {
    public static final ColorScheme animatedScheme(ColorScheme target, boolean reduceMotion, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(target, "target");
        $composer.startReplaceGroup(-1786829518);
        ComposerKt.sourceInformation($composer, "C(animatedScheme)P(1)34@1566L29,35@1617L32,36@1678L39,37@1739L31,38@1801L41,39@1863L30,40@1918L35,41@1973L30,42@2025L32,43@2084L37,44@2150L40,45@2219L40,46@2292L44,47@2363L37:OmegaMotion.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1786829518, $changed, -1, "com.omegabot.ui.animatedScheme (OmegaMotion.kt:31)");
        }
        TweenSpec spec = AnimationSpecKt.tween$default(reduceMotion ? 0 : 520, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
        ColorScheme colorSchemeM2420copyCXl9yA$default = ColorScheme.m2420copyCXl9yA$default(target, m9242ac3JVO9M(target.getPrimary(), spec, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, $composer, 384), m9242ac3JVO9M(target.getOnPrimary(), spec, "op", $composer, 384), m9242ac3JVO9M(target.getPrimaryContainer(), spec, "pc", $composer, 384), 0L, 0L, m9242ac3JVO9M(target.getSecondary(), spec, "s", $composer, 384), 0L, m9242ac3JVO9M(target.getSecondaryContainer(), spec, "sc", $composer, 384), 0L, m9242ac3JVO9M(target.getTertiary(), spec, "t", $composer, 384), 0L, 0L, 0L, 0L, m9242ac3JVO9M(target.getOnBackground(), spec, "ob", $composer, 384), m9242ac3JVO9M(target.getSurface(), spec, "su", $composer, 384), m9242ac3JVO9M(target.getOnSurface(), spec, "os", $composer, 384), m9242ac3JVO9M(target.getSurfaceVariant(), spec, "sv", $composer, 384), m9242ac3JVO9M(target.getOnSurfaceVariant(), spec, "osv", $composer, 384), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, m9242ac3JVO9M(target.getOutlineVariant(), spec, "ov", $composer, 384), 0L, 0L, 0L, m9242ac3JVO9M(target.getSurfaceContainer(), spec, "scn", $composer, 384), m9242ac3JVO9M(target.getSurfaceContainerHigh(), spec, "sch", $composer, 384), 0L, 0L, 0L, 2012757336, 14, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return colorSchemeM2420copyCXl9yA$default;
    }

    public static final OmegaSkin animatedSkin(OmegaSkin s, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(s, "s");
        $composer.startReplaceGroup(-2094279334);
        ComposerKt.sourceInformation($composer, "C(animatedSkin)54@2572L7,57@2694L20,57@2726L25,57@2764L27,57@2800L21,58@2837L20,58@2866L22,58@2897L22,59@2938L23,59@2973L25,59@3011L26:OmegaMotion.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2094279334, $changed, -1, "com.omegabot.ui.animatedSkin (OmegaMotion.kt:53)");
        }
        ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localReduceMotion);
        ComposerKt.sourceInformationMarkerEnd($composer);
        boolean reduce = ((Boolean) objConsume).booleanValue();
        TweenSpec spec = AnimationSpecKt.tween$default(reduce ? 0 : 520, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
        OmegaSkin omegaSkinM9376copymzUxJcs = s.m9376copymzUxJcs((114703 & 1) != 0 ? s.id : null, (114703 & 2) != 0 ? s.name : null, (114703 & 4) != 0 ? s.tagline : null, (114703 & 8) != 0 ? s.dark : false, (114703 & 16) != 0 ? s.bg : m9242ac3JVO9M(s.m9380getBg0d7_KjU(), spec, "bg", $composer, 384), (114703 & 32) != 0 ? s.surface : m9242ac3JVO9M(s.m9389getSurface0d7_KjU(), spec, "su", $composer, 384), (114703 & 64) != 0 ? s.surface2 : m9242ac3JVO9M(s.m9390getSurface20d7_KjU(), spec, "su2", $composer, 384), (114703 & 128) != 0 ? s.edge : m9242ac3JVO9M(s.m9381getEdge0d7_KjU(), spec, "e", $composer, 384), (114703 & 256) != 0 ? s.ink : m9242ac3JVO9M(s.m9384getInk0d7_KjU(), spec, "i", $composer, 384), (114703 & 512) != 0 ? s.ink2 : m9242ac3JVO9M(s.m9385getInk20d7_KjU(), spec, "i2", $composer, 384), (114703 & 1024) != 0 ? s.ink3 : m9242ac3JVO9M(s.m9386getInk30d7_KjU(), spec, "i3", $composer, 384), (114703 & 2048) != 0 ? s.accent : m9242ac3JVO9M(s.m9377getAccent0d7_KjU(), spec, "a", $composer, 384), (114703 & 4096) != 0 ? s.accent2 : m9242ac3JVO9M(s.m9378getAccent20d7_KjU(), spec, "a2", $composer, 384), (114703 & 8192) != 0 ? s.onAccent : m9242ac3JVO9M(s.m9388getOnAccent0d7_KjU(), spec, "oa", $composer, 384), (114703 & 16384) != 0 ? s.ok : 0L, (114703 & 32768) != 0 ? s.warn : 0L, (114703 & 65536) != 0 ? s.bad : 0L);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return omegaSkinM9376copymzUxJcs;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaMotionKt$pressable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaMotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C13791 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ boolean $haptic;
        final /* synthetic */ Function0<Unit> $onClick;

        C13791(boolean z, boolean z2, Function0<Unit> function0) {
            this.$enabled = z;
            this.$haptic = z2;
            this.$onClick = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            $composer.startReplaceGroup(-873842659);
            ComposerKt.sourceInformation($composer, "C70@3518L39,71@3589L25,72@3650L7,73@3675L193,77@3901L7,79@3941L34,80@4097L116:OmegaMotion.kt#ekthvz");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-873842659, $changed, -1, "com.omegabot.ui.pressable.<anonymous> (OmegaMotion.kt:70)");
            }
            $composer.startReplaceGroup(1104731684);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableInteractionSource interaction = (MutableInteractionSource) it$iv;
            $composer.endReplaceGroup();
            State<Boolean> stateCollectIsPressedAsState = PressInteractionKt.collectIsPressedAsState(interaction, $composer, 6);
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState((!invoke$lambda$1(stateCollectIsPressedAsState) || reduce) ? 1.0f : 0.96f, AnimationSpecKt.spring$default(0.5f, 400.0f, null, 4, null), 0.0f, "press", null, $composer, 3120, 20);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer);
            final HapticFeedback h = (HapticFeedback) objConsume2;
            $composer.startReplaceGroup(1104745215);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv = $composer.changed(stateAnimateFloatAsState);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaMotionKt$pressable$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaMotionKt.C13791.invoke$lambda$4$lambda$3(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(composed, (Function1) it$iv2);
            IndicationNodeFactory indicationNodeFactoryM2936rippleH2RKhps$default = RippleKt.m2936rippleH2RKhps$default(false, 0.0f, 0L, 7, null);
            boolean z = this.$enabled;
            $composer.startReplaceGroup(1104750289);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$haptic) | $composer.changedInstance(h) | $composer.changed(this.$onClick);
            final boolean z2 = this.$haptic;
            final Function0<Unit> function0 = this.$onClick;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaMotionKt$pressable$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaMotionKt.C13791.invoke$lambda$6$lambda$5(z2, h, function0);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            Modifier modifierM296clickableO2vRcR0 = ClickableKt.m296clickableO2vRcR0(modifierGraphicsLayer, interaction, indicationNodeFactoryM2936rippleH2RKhps$default, (24 & 4) != 0 ? true : z, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierM296clickableO2vRcR0;
        }

        private static final boolean invoke$lambda$1(State<Boolean> state) {
            Object thisObj$iv = state.getValue();
            return ((Boolean) thisObj$iv).booleanValue();
        }

        private static final float invoke$lambda$2(State<Float> state) {
            Object thisObj$iv = state.getValue();
            return ((Number) thisObj$iv).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(State $scale$delegate, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.setScaleX(invoke$lambda$2($scale$delegate));
            graphicsLayer.setScaleY(invoke$lambda$2($scale$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(boolean $haptic, HapticFeedback $h, Function0 $onClick) {
            if ($haptic) {
                $h.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5994getTextHandleMove5zf0vsI());
            }
            $onClick.invoke();
            return Unit.INSTANCE;
        }
    }

    public static final Modifier pressable(Modifier $this$pressable, boolean enabled, boolean haptic, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter($this$pressable, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return ComposedModifierKt.composed$default($this$pressable, null, new C13791(enabled, haptic, onClick), 1, null);
    }

    public static /* synthetic */ Modifier pressable$default(Modifier modifier, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return pressable(modifier, z, z2, function0);
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaMotionKt$pressableLong$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaMotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C13801 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ Function0<Unit> $onLongClick;

        C13801(Function0<Unit> function0, Function0<Unit> function1) {
            this.$onLongClick = function0;
            this.$onClick = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            $composer.startReplaceGroup(927856813);
            ComposerKt.sourceInformation($composer, "C89@4497L39,90@4568L25,91@4629L7,92@4654L195,96@4882L7,98@4922L34,101@5106L72,102@5202L73:OmegaMotion.kt#ekthvz");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(927856813, $changed, -1, "com.omegabot.ui.pressableLong.<anonymous> (OmegaMotion.kt:89)");
            }
            $composer.startReplaceGroup(2090631968);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableInteractionSource interaction = (MutableInteractionSource) it$iv;
            $composer.endReplaceGroup();
            State<Boolean> stateCollectIsPressedAsState = PressInteractionKt.collectIsPressedAsState(interaction, $composer, 6);
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState((!invoke$lambda$1(stateCollectIsPressedAsState) || reduce) ? 1.0f : 0.975f, AnimationSpecKt.spring$default(0.5f, 400.0f, null, 4, null), 0.0f, "pressL", null, $composer, 3120, 20);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer);
            final HapticFeedback h = (HapticFeedback) objConsume2;
            $composer.startReplaceGroup(2090645563);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv = $composer.changed(stateAnimateFloatAsState);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaMotionKt$pressableLong$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaMotionKt.C13801.invoke$lambda$4$lambda$3(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(composed, (Function1) it$iv2);
            IndicationNodeFactory indicationNodeFactoryM2936rippleH2RKhps$default = RippleKt.m2936rippleH2RKhps$default(false, 0.0f, 0L, 7, null);
            $composer.startReplaceGroup(2090651489);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(h) | $composer.changed(this.$onLongClick);
            final Function0<Unit> function0 = this.$onLongClick;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaMotionKt$pressableLong$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaMotionKt.C13801.invoke$lambda$6$lambda$5(h, function0);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 function1 = (Function0) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(2090654562);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(h) | $composer.changed(this.$onClick);
            final Function0<Unit> function2 = this.$onClick;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaMotionKt$pressableLong$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaMotionKt.C13801.invoke$lambda$8$lambda$7(h, function2);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            Modifier modifierM304combinedClickableauXiCPI = ClickableKt.m304combinedClickableauXiCPI(modifierGraphicsLayer, interaction, indicationNodeFactoryM2936rippleH2RKhps$default, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function1, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierM304combinedClickableauXiCPI;
        }

        private static final boolean invoke$lambda$1(State<Boolean> state) {
            Object thisObj$iv = state.getValue();
            return ((Boolean) thisObj$iv).booleanValue();
        }

        private static final float invoke$lambda$2(State<Float> state) {
            Object thisObj$iv = state.getValue();
            return ((Number) thisObj$iv).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(State $scale$delegate, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.setScaleX(invoke$lambda$2($scale$delegate));
            graphicsLayer.setScaleY(invoke$lambda$2($scale$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(HapticFeedback $h, Function0 $onLongClick) {
            $h.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
            $onLongClick.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(HapticFeedback $h, Function0 $onClick) {
            $h.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5994getTextHandleMove5zf0vsI());
            $onClick.invoke();
            return Unit.INSTANCE;
        }
    }

    public static final Modifier pressableLong(Modifier $this$pressableLong, Function0<Unit> onLongClick, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter($this$pressableLong, "<this>");
        Intrinsics.checkNotNullParameter(onLongClick, "onLongClick");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return ComposedModifierKt.composed$default($this$pressableLong, null, new C13801(onLongClick, onClick), 1, null);
    }

    /* JADX INFO: renamed from: rememberShimmerBrush-Klgx-Pg, reason: not valid java name */
    public static final Brush m9243rememberShimmerBrushKlgxPg(long base, long highlight, float widthPx, Composer $composer, int $changed, int i) {
        $composer.startReplaceGroup(1400651272);
        ComposerKt.sourceInformation($composer, "C(rememberShimmerBrush)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color)109@5562L7,111@5683L45,112@5744L251:OmegaMotion.kt#ekthvz");
        float widthPx2 = (i & 4) != 0 ? 600.0f : widthPx;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1400651272, $changed, -1, "com.omegabot.ui.rememberShimmerBrush (OmegaMotion.kt:108)");
        }
        ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localReduceMotion);
        ComposerKt.sourceInformationMarkerEnd($composer);
        boolean reduce = ((Boolean) objConsume).booleanValue();
        if (reduce) {
            SolidColor solidColor = new SolidColor(base, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return solidColor;
        }
        InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("shimmer", $composer, 6, 0);
        State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, -widthPx2, 2 * widthPx2, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1300, 0, EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), "shimmerX", $composer, InfiniteTransition.$stable | CpioConstants.C_ISBLK | (InfiniteRepeatableSpec.$stable << 9), 0);
        Brush.Companion companion = Brush.INSTANCE;
        List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(base), Color.m5193boximpl(highlight), Color.m5193boximpl(base)});
        float x$iv = rememberShimmerBrush_Klgx_Pg$lambda$0(stateAnimateFloat);
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv2 = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float x$iv2 = rememberShimmerBrush_Klgx_Pg$lambda$0(stateAnimateFloat) + widthPx2;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv3 = Float.floatToRawIntBits(0.0f);
        Brush brushM5164linearGradientmHitzGk = companion.m5164linearGradientmHitzGk((List<Color>) listListOf, (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : v2$iv$iv2, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv3 & 4294967295L)), (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return brushM5164linearGradientmHitzGk;
    }

    private static final float rememberShimmerBrush_Klgx_Pg$lambda$0(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaMotionKt$staggerIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaMotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C13811 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ int $index;
        final /* synthetic */ Object $key;

        C13811(Object obj, int i) {
            this.$key = obj;
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            $composer.startReplaceGroup(1869060233);
            ComposerKt.sourceInformation($composer, "C126@6423L7,127@6448L40,128@6513L83,128@6493L103,131@6610L147,135@6781L131:OmegaMotion.kt#ekthvz");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1869060233, $changed, -1, "com.omegabot.ui.staggerIn.<anonymous> (OmegaMotion.kt:126)");
            }
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            $composer.startReplaceGroup(-366025414);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$key);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(reduce), null, 2, null);
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState shown$delegate = (MutableState) it$iv;
            $composer.endReplaceGroup();
            Object obj = this.$key;
            $composer.startReplaceGroup(-366023291);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(shown$delegate) | $composer.changed(this.$index);
            int i = this.$index;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaMotionKt$staggerIn$1$1$1(i, shown$delegate, null);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(obj, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer, 0);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(invoke$lambda$1(shown$delegate) ? 1.0f : 0.0f, AnimationSpecKt.spring$default(0.82f, 200.0f, null, 4, null), 0.0f, "stagger", null, $composer, 3120, 20);
            $composer.startReplaceGroup(-366014667);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(stateAnimateFloatAsState);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaMotionKt$staggerIn$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OmegaMotionKt.C13811.invoke$lambda$6$lambda$5(stateAnimateFloatAsState, (GraphicsLayerScope) obj2);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(composed, (Function1) it$iv3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierGraphicsLayer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$1(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        private static final float invoke$lambda$4(State<Float> state) {
            Object thisObj$iv = state.getValue();
            return ((Number) thisObj$iv).floatValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(State $p$delegate, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.setAlpha(invoke$lambda$4($p$delegate));
            graphicsLayer.setTranslationY((1.0f - invoke$lambda$4($p$delegate)) * 36.0f);
            float sc = (invoke$lambda$4($p$delegate) * 0.04f) + 0.96f;
            graphicsLayer.setScaleX(sc);
            graphicsLayer.setScaleY(sc);
            return Unit.INSTANCE;
        }
    }

    public static final Modifier staggerIn(Modifier $this$staggerIn, int index, Object key) {
        Intrinsics.checkNotNullParameter($this$staggerIn, "<this>");
        return ComposedModifierKt.composed$default($this$staggerIn, null, new C13811(key, index), 1, null);
    }

    public static /* synthetic */ Modifier staggerIn$default(Modifier modifier, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = Unit.INSTANCE;
        }
        return staggerIn(modifier, i, obj);
    }

    /* JADX INFO: renamed from: ac-3J-VO9M, reason: not valid java name */
    private static final long m9242ac3JVO9M(long c, AnimationSpec<Color> animationSpec, String label, Composer $composer, int $changed) {
        $composer.startReplaceGroup(37106554);
        ComposerKt.sourceInformation($composer, "C(ac)P(0:c#ui.graphics.Color,2)145@7041L43:OmegaMotion.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(37106554, $changed, -1, "com.omegabot.ui.ac (OmegaMotion.kt:145)");
        }
        long jM5213unboximpl = SingleValueAnimationKt.m123animateColorAsStateeuL9pac(c, animationSpec, label, null, $composer, ($changed & 14) | ($changed & 112) | ($changed & 896), 8).getValue().m5213unboximpl();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jM5213unboximpl;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaMotionKt$omegaMessageEnter$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaMotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ String $key;

        AnonymousClass1(String str) {
            this.$key = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            $composer.startReplaceGroup(-1449782119);
            ComposerKt.sourceInformation($composer, "C160@7753L7,161@7779L161,166@7992L64,167@8081L88,167@8061L108,168@8193L164:OmegaMotion.kt#ekthvz");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1449782119, $changed, -1, "com.omegabot.ui.omegaMessageEnter.<anonymous> (OmegaMotion.kt:160)");
            }
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            $composer.startReplaceGroup(-1296046989);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$key);
            String str = this.$key;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                boolean fresh = OmegaEnterMemo.INSTANCE.getSeen$app_githubDebug().add(str);
                Object value$iv = Boolean.valueOf(fresh && !reduce && SystemClock.uptimeMillis() > OmegaEnterMemo.INSTANCE.getArmedAt$app_githubDebug());
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            boolean animate = ((Boolean) it$iv).booleanValue();
            $composer.endReplaceGroup();
            if (!animate) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return composed;
            }
            $composer.startReplaceGroup(-1296040270);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$key);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final Animatable p = (Animatable) it$iv2;
            $composer.endReplaceGroup();
            String str2 = this.$key;
            $composer.startReplaceGroup(-1296037398);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(p);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new OmegaMotionKt$omegaMessageEnter$1$1$1(p, null);
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(str2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer, 0);
            $composer.startReplaceGroup(-1296033738);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaMotion.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(p);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaMotionKt$omegaMessageEnter$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaMotionKt.AnonymousClass1.invoke$lambda$4$lambda$3(p, (GraphicsLayerScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(composed, (Function1) it$iv4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return modifierGraphicsLayer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Animatable $p, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            float v = ((Number) $p.getValue()).floatValue();
            graphicsLayer.setAlpha(v);
            graphicsLayer.setTranslationY((1.0f - v) * graphicsLayer.mo422toPx0680j_4(Dp.m7946constructorimpl(14)));
            float sc = (0.02f * v) + 0.98f;
            graphicsLayer.setScaleX(sc);
            graphicsLayer.setScaleY(sc);
            return Unit.INSTANCE;
        }
    }

    public static final Modifier omegaMessageEnter(Modifier $this$omegaMessageEnter, String key) {
        Intrinsics.checkNotNullParameter($this$omegaMessageEnter, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return ComposedModifierKt.composed$default($this$omegaMessageEnter, null, new AnonymousClass1(key), 1, null);
    }
}
