package com.omegabot.ui;

import android.os.Build;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OmegaNavBars.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u0007*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\u0083\u0001\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001c\u001a[\u0010\u001d\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001f\u001aS\u0010&\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010'\u001aS\u0010(\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010'\u001ao\u0010)\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010*\u001a7\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00192\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0015H\u0007¢\u0006\u0002\u0010/\u001aS\u00100\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010'\u001a\u001f\u00101\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u00102\"\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%¨\u00063²\u0006\n\u00104\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u000206X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u000206X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u00108\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u000206X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020$X\u008a\u0084\u0002"}, d2 = {"badgeText", "", "n", "", "OmegaBadge", "", "modifier", "Landroidx/compose/ui/Modifier;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "tap", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "OmegaNavBar", "style", "Lcom/omegabot/ui/OmegaNavStyle;", "items", "", "Lcom/omegabot/ui/OmegaTabItem;", "selected", "onSelect", "Lkotlin/Function1;", "badges", "", "postOpen", "", "onPostOpen", "preview", "(Lcom/omegabot/ui/OmegaNavStyle;Ljava/util/List;ILkotlin/jvm/functions/Function1;Ljava/util/Map;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "OpenBotFlatBar", "insets", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Ljava/util/Map;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;I)V", "capsuleBorder", "Landroidx/compose/ui/graphics/Brush;", "capsuleFill", "capsulePill", "Landroidx/compose/ui/graphics/Color;", "J", "GradientCapsuleBar", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Ljava/util/Map;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "MinimalDarkBar", "FloatingCapsuleBar", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Ljava/util/Map;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "OmegaPostPanel", "visible", "onDismiss", "onPost", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SlidingLineBar", "OmegaNavStylePreview", "(Lcom/omegabot/ui/OmegaNavStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "col", "pw", "Landroidx/compose/ui/unit/Dp;", "x", "text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaNavBarsKt {
    private static final Brush capsuleBorder = Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4286417832L)), Color.box-impl(ColorKt.Color(4289307558L)), Color.box-impl(ColorKt.Color(4293237346L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    private static final Brush capsuleFill = Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279967527L)), Color.box-impl(ColorKt.Color(4280624426L)), Color.box-impl(ColorKt.Color(4282001953L))}), 0.0f, 0.0f, 0, 14, (Object) null);
    private static final long capsulePill = ColorKt.Color(4293717230L);

    /* JADX INFO: compiled from: OmegaNavBars.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OmegaNavStyle.values().length];
            try {
                iArr[OmegaNavStyle.OPENBOT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OmegaNavStyle.GRADIENT_CAPSULE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OmegaNavStyle.GLASS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OmegaNavStyle.MINIMAL_DARK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[OmegaNavStyle.FLOATING_CAPSULE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[OmegaNavStyle.SLIDING_LINE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingCapsuleBar$lambda$38(List list, int i, Function1 function1, Map map, boolean z, Function1 function2, Modifier modifier, int i2, Composer composer, int i3) {
        FloatingCapsuleBar(list, i, function1, map, z, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientCapsuleBar$lambda$17(List list, int i, Function1 function1, Map map, Modifier modifier, int i2, Composer composer, int i3) {
        GradientCapsuleBar(list, i, function1, map, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinimalDarkBar$lambda$25(List list, int i, Function1 function1, Map map, Modifier modifier, int i2, Composer composer, int i3) {
        MinimalDarkBar(list, i, function1, map, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaBadge$lambda$0(int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        OmegaBadge(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaBadge$lambda$2(int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        OmegaBadge(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OmegaNavBar$lambda$5(OmegaNavStyle omegaNavStyle, List list, int i, Function1 function1, Map map, boolean z, Function1 function2, Modifier modifier, boolean z2, int i2, int i3, Composer composer, int i4) throws NoWhenBranchMatchedException {
        OmegaNavBar(omegaNavStyle, list, i, function1, map, z, function2, modifier, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OmegaNavStylePreview$lambda$46(OmegaNavStyle omegaNavStyle, Modifier modifier, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        OmegaNavStylePreview(omegaNavStyle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaPostPanel$lambda$39(boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        OmegaPostPanel(z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenBotFlatBar$lambda$15(List list, int i, Function1 function1, Map map, Modifier modifier, boolean z, int i2, Composer composer, int i3) {
        OpenBotFlatBar(list, i, function1, map, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SlidingLineBar$lambda$40(List list, int i, Function1 function1, Map map, Modifier modifier, int i2, Composer composer, int i3) {
        SlidingLineBar(list, i, function1, map, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final String badgeText(int n) {
        return n > 99 ? "99+" : String.valueOf(n);
    }

    public static final void OmegaBadge(final int n, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-857102317);
        ComposerKt.sourceInformation($composer2, "C(OmegaBadge)P(1)151@6782L322:OmegaNavBars.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(n) ? 4 : 2;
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
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            final Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-857102317, $dirty, -1, "com.omegabot.ui.OmegaBadge (OmegaNavBars.kt:149)");
            }
            if (n <= 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj, Object obj2) {
                            return OmegaNavBarsKt.OmegaBadge$lambda$0(n, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(modifier3, Dp.constructor-impl(16), 0.0f, 2, (Object) null), Dp.constructor-impl(16)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), ColorKt.Color(4294916912L), (Shape) null, 2, (Object) null), Dp.constructor-impl(4), 0.0f, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Modifier modifier4 = modifier3;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1769252714, "C154@6981L121:OmegaNavBars.kt#ekthvz");
            TextKt.Text--4IGK_g(badgeText(n), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 200064, 3078, 121810);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.OmegaBadge$lambda$2(n, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier tap(Modifier $this$tap, Function0<Unit> function0, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-216229378);
        ComposerKt.sourceInformation($composer, "C(tap)159@7217L39:OmegaNavBars.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-216229378, $changed, -1, "com.omegabot.ui.tap (OmegaNavBars.kt:159)");
        }
        $composer.startReplaceGroup(1114835531);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaNavBars.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = InteractionSourceKt.MutableInteractionSource();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        Modifier modifier = ClickableKt.clickable-O2vRcR0$default($this$tap, (MutableInteractionSource) it$iv, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return modifier;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OmegaNavBar(final OmegaNavStyle style, final List<OmegaTabItem> list, final int selected, final Function1<? super Integer, Unit> function1, final Map<Integer, Integer> map, final boolean postOpen, final Function1<? super Boolean, Unit> function2, Modifier modifier, boolean preview, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        boolean z;
        boolean preview2;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Intrinsics.checkNotNullParameter(map, "badges");
        Intrinsics.checkNotNullParameter(function2, "onPostOpen");
        Composer $composer2 = $composer.startRestartGroup(1905431997);
        ComposerKt.sourceInformation($composer2, "C(OmegaNavBar)P(8,1,7,4!1,5,3):OmegaNavBars.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(style) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(map) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(postOpen) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        int i2 = i & 128;
        if (i2 != 0) {
            $dirty |= 12582912;
        } else if ((12582912 & $changed) == 0) {
            $dirty |= $composer2.changed(modifier) ? 8388608 : 4194304;
        }
        int i3 = i & 256;
        if (i3 != 0) {
            $dirty |= 100663296;
            z = preview;
        } else if ((100663296 & $changed) == 0) {
            z = preview;
            $dirty |= $composer2.changed(z) ? 67108864 : 33554432;
        } else {
            z = preview;
        }
        if (($dirty & 38347923) == 38347922 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
            preview2 = z;
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
            preview2 = i3 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1905431997, $dirty, -1, "com.omegabot.ui.OmegaNavBar (OmegaNavBars.kt:176)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
                case 1:
                    int $dirty2 = $dirty;
                    Modifier modifier4 = modifier3;
                    $composer2.startReplaceGroup(1909427968);
                    ComposerKt.sourceInformation($composer2, "178@7794L78");
                    modifier2 = modifier4;
                    OpenBotFlatBar(list, selected, function1, map, modifier4, !preview2, $composer2, (($dirty2 >> 3) & 14) | (($dirty2 >> 3) & 112) | (($dirty2 >> 3) & 896) | (($dirty2 >> 3) & 7168) | (($dirty2 >> 9) & 57344));
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    int $dirty3 = $dirty;
                    Modifier modifier5 = modifier3;
                    $composer2.startReplaceGroup(1909431825);
                    ComposerKt.sourceInformation($composer2, "179@7915L63");
                    GradientCapsuleBar(list, selected, function1, map, modifier5, $composer2, (($dirty3 >> 3) & 14) | (($dirty3 >> 3) & 112) | (($dirty3 >> 3) & 896) | (($dirty3 >> 3) & 7168) | (($dirty3 >> 9) & 57344));
                    $composer2.endReplaceGroup();
                    modifier2 = modifier5;
                    break;
                case 3:
                    int $dirty4 = $dirty;
                    Modifier modifier6 = modifier3;
                    $composer2.startReplaceGroup(1909434885);
                    ComposerKt.sourceInformation($composer2, "180@8010L83");
                    Modifier modifier$iv = TestTagKt.testTag(modifier6, "omega_nav_glass");
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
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
                    int i4 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i5 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1405677740, "C180@8053L38:OmegaNavBars.kt#ekthvz");
                    OmegaComponentsKt.OmegaTabBar(list, selected, function1, null, $composer2, (($dirty4 >> 3) & 14) | (($dirty4 >> 3) & 112) | (($dirty4 >> 3) & 896), 8);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                    modifier2 = modifier6;
                    break;
                case OLayer.INNER /* 4 */:
                    int $dirty5 = $dirty;
                    Modifier modifier7 = modifier3;
                    $composer2.startReplaceGroup(1909438765);
                    ComposerKt.sourceInformation($composer2, "181@8132L59");
                    MinimalDarkBar(list, selected, function1, map, modifier7, $composer2, (($dirty5 >> 3) & 14) | (($dirty5 >> 3) & 112) | (($dirty5 >> 3) & 896) | (($dirty5 >> 3) & 7168) | (($dirty5 >> 9) & 57344));
                    $composer2.endReplaceGroup();
                    modifier2 = modifier7;
                    break;
                case OLayer.ACCENT /* 5 */:
                    int $dirty6 = $dirty;
                    Modifier modifier8 = modifier3;
                    $composer2.startReplaceGroup(1909442055);
                    ComposerKt.sourceInformation($composer2, "182@8234L85");
                    FloatingCapsuleBar(list, selected, function1, map, postOpen, function2, modifier8, $composer2, (($dirty6 >> 3) & 14) | (($dirty6 >> 3) & 112) | (($dirty6 >> 3) & 896) | (($dirty6 >> 3) & 7168) | (($dirty6 >> 3) & 57344) | (($dirty6 >> 3) & 458752) | (($dirty6 >> 3) & 3670016));
                    $composer2.endReplaceGroup();
                    modifier2 = modifier8;
                    $composer2 = $composer2;
                    break;
                case 6:
                    $composer2.startReplaceGroup(1909445997);
                    ComposerKt.sourceInformation($composer2, "183@8358L59");
                    Modifier modifier9 = modifier3;
                    SlidingLineBar(list, selected, function1, map, modifier9, $composer2, (($dirty >> 3) & 14) | (($dirty >> 3) & 112) | (($dirty >> 3) & 896) | (($dirty >> 3) & 7168) | (57344 & ($dirty >> 9)));
                    $composer2.endReplaceGroup();
                    modifier2 = modifier9;
                    break;
                default:
                    $composer2.startReplaceGroup(1909427031);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier10 = modifier2;
            final boolean z2 = preview2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.OmegaNavBar$lambda$5(style, list, selected, function1, map, postOpen, function2, modifier10, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void OpenBotFlatBar(final List<OmegaTabItem> list, final int selected, final Function1<? super Integer, Unit> function1, final Map<Integer, Integer> map, final Modifier modifier, final boolean insets, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        int $dirty;
        Composer $composer2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        int i = selected;
        final Function1<? super Integer, Unit> function2 = function1;
        Composer $composer3 = $composer.startRestartGroup(541413419);
        ComposerKt.sourceInformation($composer3, "C(OpenBotFlatBar)P(2,5,4!1,3)191@8676L7,194@8775L1456:OmegaNavBars.kt#ekthvz");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(i) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(map) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer3.changed(insets) ? 131072 : 65536;
        }
        int $dirty3 = $dirty2;
        if ((74899 & $dirty3) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty3;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(541413419, $dirty3, -1, "com.omegabot.ui.OpenBotFlatBar (OmegaNavBars.kt:190)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            long bg = OmegaComponentsKt.omegaCanvasColor(s);
            s.getDark();
            long pill = s.m395getSurface20d7_KjU();
            Modifier modifier$iv = TestTagKt.testTag(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), bg, (Shape) null, 2, (Object) null), "omega_nav_openbot");
            String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 627800020, "C195@8861L81,196@8951L1213:OmegaNavBars.kt#ekthvz");
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.6d)), Color.copy-wmQWz5c$default(s.m386getEdge0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer3, 0);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(62)), Dp.constructor-impl(6), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            String str2 = "C89@4557L9:Column.kt#2w3rfo";
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
            int i5 = 0;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changed2 = ((390 >> 6) & 112) | 6;
            RowScope $this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1434226950, "C:OmegaNavBars.kt#ekthvz");
            $composer3.startReplaceGroup(-1570285853);
            ComposerKt.sourceInformation($composer3, "*199@9182L75,200@9284L72,201@9420L15,201@9416L19,201@9373L767");
            List<OmegaTabItem> $this$forEachIndexed$iv = list;
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OmegaTabItem it = (OmegaTabItem) item$iv;
                final int i6 = index$iv;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                boolean sel = i6 == i;
                OmegaSkin s2 = s;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                State col$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(sel ? s.m389getInk0d7_KjU() : s.m390getInk20d7_KjU(), AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), "ob" + i6, (Function1) null, $composer3, 48, 8);
                int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                State pw$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(sel ? Dp.constructor-impl(54) : Dp.constructor-impl(30), AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), "obw" + i6, (Function1) null, $composer3, 48, 8);
                RowScope $this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2414 = $this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2413;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                $composer3.startReplaceGroup(-1411406040);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaNavBars.kt#9igjgp");
                boolean invalid$iv = (($dirty3 & 896) == 256) | $composer3.changed(i6);
                Object it$iv = $composer3.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return OmegaNavBarsKt.OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8(function2, i6);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv = tap(modifierFillMaxHeight$default, (Function0) it$iv, $composer3, 0);
                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                int $dirty4 = $dirty3;
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, str);
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                String str5 = str;
                String str6 = str3;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str6);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                int i7 = i5;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                String str7 = str4;
                int $changed3 = $changed2;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str7);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv7;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv7;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Composer $composer4 = $composer3;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                String str8 = str2;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, str8);
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i9 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1218408370, "C202@9553L434,207@10008L29,208@10058L64:OmegaNavBars.kt#ekthvz");
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv4 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str6);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str7);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv8;
                    $composer3.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv8;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i11 = ((48 >> 6) & 112) | 6;
                BoxScope $this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -716883437, "C203@9620L118,204@9763L87,205@9875L90:OmegaNavBars.kt#ekthvz");
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$7(pw$delegate)), Dp.constructor-impl(30)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(15))), sel ? pill : Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
                OmegaIconsKt.m173OmegaGlyphvibLBgY(it.getGlyph(), it.getLabel(), null, Dp.constructor-impl(22), OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$6(col$delegate), sel, pill, null, false, $composer3, 3072, 388);
                Integer num = map.get(Integer.valueOf(i6));
                OmegaBadge(num != null ? num.intValue() : 0, OffsetKt.offset-VpY3zN4($this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412_u24lambda_u2411_u24lambda_u2410.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(6), Dp.constructor-impl(-4)), $composer3, 0, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), $composer3, 6);
                TextKt.Text--4IGK_g(it.getLabel(), (Modifier) null, OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$6(col$delegate), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer3, 0, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                i = selected;
                function2 = function1;
                $dirty3 = $dirty4;
                $this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2413 = $this$OpenBotFlatBar_u24lambda_u2414_u24lambda_u2414;
                str = str5;
                $changed2 = $changed3;
                $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                i5 = i7;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                s = s2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $composer3 = $composer4;
                str3 = str6;
                str2 = str8;
                str4 = str7;
            }
            $dirty = $dirty3;
            $composer2 = $composer3;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1682860271);
            ComposerKt.sourceInformation($composer3, "212@10185L40");
            if (insets) {
                SpacerKt.Spacer(WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.Companion), $composer3, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.OpenBotFlatBar$lambda$15(list, selected, function1, map, modifier, insets, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$6(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).unbox-impl();
    }

    private static final float OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$7(State<Dp> state) {
        Object thisObj$iv = state.getValue();
        return ((Dp) thisObj$iv).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenBotFlatBar$lambda$14$lambda$13$lambda$12$lambda$9$lambda$8(Function1 $onSelect, int $i) {
        $onSelect.invoke(Integer.valueOf($i));
        return Unit.INSTANCE;
    }

    private static final void GradientCapsuleBar(final List<OmegaTabItem> list, final int selected, final Function1<? super Integer, Unit> function1, final Map<Integer, Integer> map, final Modifier modifier, Composer $composer, final int $changed) {
        int $dirty;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-2020207096);
        ComposerKt.sourceInformation($composer2, "C(GradientCapsuleBar)P(1,4,3)224@10787L7,226@10841L1854:OmegaNavBars.kt#ekthvz");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(map) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2020207096, $dirty2, -1, "com.omegabot.ui.GradientCapsuleBar (OmegaNavBars.kt:223)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(34));
            Modifier modifier$iv = TestTagKt.testTag(BackgroundKt.background$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(BackgroundKt.background$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), Dp.constructor-impl(66)), Dp.constructor-impl(14), shape, false, 0L, 0L, 24, (Object) null), shape), capsuleBorder, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(2)), shape), capsuleFill, (Shape) null, 0.0f, 6, (Object) null), "omega_nav_gradient_capsule");
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $dirty = $dirty2;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 786614706, "C231@11211L1478,231@11124L1565:OmegaNavBars.kt#ekthvz");
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(6)), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-267407700, true, new OmegaNavBarsKt$GradientCapsuleBar$1$1(list, selected, reduce, function1, map), $composer2, 54), $composer2, 3078, 6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.GradientCapsuleBar$lambda$17(list, selected, function1, map, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void MinimalDarkBar(final List<OmegaTabItem> list, final int selected, final Function1<? super Integer, Unit> function1, final Map<Integer, Integer> map, final Modifier modifier, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        int i = selected;
        final Function1<? super Integer, Unit> function2 = function1;
        Map<Integer, Integer> map2 = map;
        Composer $composer2 = $composer.startRestartGroup(-1298620306);
        ComposerKt.sourceInformation($composer2, "C(MinimalDarkBar)P(1,4,3)266@12930L1064:OmegaNavBars.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(i) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(map2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1298620306, $dirty2, -1, "com.omegabot.ui.MinimalDarkBar (OmegaNavBars.kt:264)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24));
            Modifier modifier$iv$iv = TestTagKt.testTag(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 2, (Object) null), Dp.constructor-impl(64)), Dp.constructor-impl(12), shape, false, 0L, 0L, 28, (Object) null), shape), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.6d), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape), "omega_nav_minimal_dark");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            int $changed$iv = 384;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            int i3 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changed2 = ((384 >> 6) & 112) | 6;
            RowScope $this$MinimalDarkBar_u24lambda_u2424 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -510684194, "C:OmegaNavBars.kt#ekthvz");
            $composer2.startReplaceGroup(814810495);
            ComposerKt.sourceInformation($composer2, "*273@13332L80,274@13472L15,274@13468L19,274@13425L553");
            List<OmegaTabItem> $this$forEachIndexed$iv = list;
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OmegaTabItem it = (OmegaTabItem) item$iv;
                final int i4 = index$iv;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                boolean sel = i4 == i;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                int $changed$iv2 = $changed$iv;
                State col$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(sel ? Color.Companion.getWhite-0d7_KjU() : ColorKt.Color(4287532691L), (AnimationSpec) null, "md" + i4, (Function1) null, $composer2, 0, 10);
                int i5 = i3;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$MinimalDarkBar_u24lambda_u2424, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                $composer2.startReplaceGroup(70130120);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaNavBars.kt#9igjgp");
                boolean invalid$iv = (($dirty2 & 896) == 256) | $composer2.changed(i4);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return OmegaNavBarsKt.MinimalDarkBar$lambda$24$lambda$23$lambda$20$lambda$19(function2, i4);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv$iv2 = tap(modifierFillMaxHeight$default, (Function0) it$iv, $composer2, 0);
                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                int $changed3 = $changed2;
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                int $dirty3 = $dirty2;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                MeasurePolicy measurePolicy$iv3 = measurePolicy$iv;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i7 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -28551008, "C275@13601L250,279@13868L29,280@13914L50:OmegaNavBars.kt#ekthvz");
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                String str3 = str;
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer2.useNode();
                }
                String str4 = str2;
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i9 = ((0 >> 6) & 112) | 6;
                BoxScope $this$MinimalDarkBar_u24lambda_u2424_u24lambda_u2423_u24lambda_u2422_u24lambda_u2421 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1154923582, "C276@13627L94,277@13742L91:OmegaNavBars.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(it.getGlyph(), it.getLabel(), null, Dp.constructor-impl(24), MinimalDarkBar$lambda$24$lambda$23$lambda$18(col$delegate), sel, Color.Companion.getBlack-0d7_KjU(), null, false, $composer2, 1575936, 388);
                Integer num = map2.get(Integer.valueOf(i4));
                OmegaBadge(num != null ? num.intValue() : 0, OffsetKt.offset-VpY3zN4($this$MinimalDarkBar_u24lambda_u2424_u24lambda_u2423_u24lambda_u2422_u24lambda_u2421.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(10), Dp.constructor-impl(-6)), $composer2, 0, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), $composer2, 6);
                TextKt.Text--4IGK_g(it.getLabel(), (Modifier) null, MinimalDarkBar$lambda$24$lambda$23$lambda$18(col$delegate), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer2, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                i = selected;
                function2 = function1;
                map2 = map;
                $changed2 = $changed3;
                i3 = i5;
                $dirty2 = $dirty3;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $changed$iv = $changed$iv2;
                measurePolicy$iv = measurePolicy$iv3;
                str = str3;
                str2 = str4;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.MinimalDarkBar$lambda$25(list, selected, function1, map, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long MinimalDarkBar$lambda$24$lambda$23$lambda$18(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinimalDarkBar$lambda$24$lambda$23$lambda$20$lambda$19(Function1 $onSelect, int $i) {
        $onSelect.invoke(Integer.valueOf($i));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x041f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0425  */
    /* JADX WARN: Code duplicated, block: B:105:0x0485  */
    /* JADX WARN: Code duplicated, block: B:106:0x0487  */
    /* JADX WARN: Code duplicated, block: B:109:0x049a  */
    /* JADX WARN: Code duplicated, block: B:113:0x04ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x0541  */
    /* JADX WARN: Code duplicated, block: B:120:0x054d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0553  */
    /* JADX WARN: Code duplicated, block: B:124:0x0586  */
    /* JADX WARN: Code duplicated, block: B:128:0x059c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x065e  */
    /* JADX WARN: Code duplicated, block: B:135:0x066a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0670  */
    /* JADX WARN: Code duplicated, block: B:139:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:143:0x06b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0741  */
    /* JADX WARN: Code duplicated, block: B:148:0x0746  */
    /* JADX WARN: Code duplicated, block: B:153:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:154:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:157:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:158:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:161:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:165:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:168:0x096a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0976  */
    /* JADX WARN: Code duplicated, block: B:172:0x097c  */
    /* JADX WARN: Code duplicated, block: B:175:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:179:0x09c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:184:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:188:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:191:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:77:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x032d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0340  */
    /* JADX WARN: Code duplicated, block: B:88:0x0343  */
    /* JADX WARN: Code duplicated, block: B:93:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:95:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0403  */
    /* JADX WARN: Code duplicated, block: B:98:0x041a  */
    /* JADX WARN: Code duplicated, block: B:99:0x041c  */
    private static final void FloatingCapsuleBar(final List<OmegaTabItem> list, final int selected, final Function1<? super Integer, Unit> function1, final Map<Integer, Integer> map, final boolean postOpen, final Function1<? super Boolean, Unit> function2, final Modifier modifier, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Modifier materialized$iv$iv;
        Composer $composer2;
        int $changed$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        int $changed$iv$iv$iv;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String str;
        Composer $composer$iv;
        int i;
        int $changed2;
        RowScope $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433;
        List $this$forEach$iv;
        int $i$f$forEach;
        Composer $composer3;
        Composer $composer4;
        int $dirty;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object it$iv;
        final boolean z3;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        OmegaIcons omegaIcons;
        OmegaGlyphDef plus;
        String str2;
        final int idx;
        boolean sel;
        long j;
        int $dirty2;
        boolean z4;
        boolean invalid$iv2;
        Object value$iv;
        int compositeKeyHash$iv$iv3;
        int $dirty3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str3;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Integer num;
        int iIntValue;
        List<OmegaTabItem> list2 = list;
        int i2 = selected;
        Composer $composer5 = $composer.startRestartGroup(1273718229);
        ComposerKt.sourceInformation($composer5, "C(FloatingCapsuleBar)P(1,6,4!1,5,3)297@14468L1837:OmegaNavBars.kt#ekthvz");
        int $dirty4 = $changed;
        if (($changed & 6) == 0) {
            $dirty4 |= $composer5.changedInstance(list2) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty4 |= $composer5.changed(i2) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty4 |= $composer5.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty4 |= $composer5.changedInstance(map) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty4 |= $composer5.changed(postOpen) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty4 |= $composer5.changedInstance(function2) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty4 |= $composer5.changed(modifier) ? 1048576 : 524288;
        }
        int $dirty5 = $dirty4;
        if ((599187 & $dirty5) != 599186 || !$composer5.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1273718229, $dirty5, -1, "com.omegabot.ui.FloatingCapsuleBar (OmegaNavBars.kt:292)");
            }
            List slots = CollectionsKt.toMutableList(CollectionsKt.getIndices(list2));
            slots.add(Math.min(2, slots.size()), -1);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(32));
            long bg = ColorKt.Color(4294243574L);
            Modifier modifier$iv = TestTagKt.testTag(SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(18), 0.0f, 2, (Object) null), Dp.constructor-impl(76)), "omega_nav_floating_capsule");
            Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
            ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            String str4 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            String str5 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            int $changed$iv$iv$iv2 = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv10;
                $composer5.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv10;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer5);
            int $dirty6 = $dirty5;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i4 = ((48 >> 6) & 112) | 6;
                BoxScope $this$FloatingCapsuleBar_u24lambda_u2437 = BoxScopeInstance.INSTANCE;
                materialized$iv$iv = materialized$iv$iv2;
                $composer2 = $composer5;
                ComposerKt.sourceInformationMarkerStart($composer2, 343757812, "C298@14630L1187,323@16058L25,323@16054L29,321@15897L402:OmegaNavBars.kt#ekthvz");
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(62)), Dp.constructor-impl(14), shape, false, 0L, 0L, 28, (Object) null), shape), bg, (Shape) null, 2, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                $changed$iv = 384;
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $changed$iv$iv$iv = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                } else {
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv >> 6) & 14;
                    $composer$iv = $composer2;
                    i = 0;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    $changed2 = ((384 >> 6) & 112) | 6;
                    $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -124541187, "C:OmegaNavBars.kt#ekthvz");
                    $composer$iv.startReplaceGroup(-281111936);
                    ComposerKt.sourceInformation($composer$iv, "");
                    $this$forEach$iv = slots;
                    $i$f$forEach = 0;
                    for (Object element$iv : $this$forEach$iv) {
                        List slots2 = slots;
                        idx = ((Number) element$iv).intValue();
                        if (idx < 0) {
                            $composer$iv.startReplaceGroup(1652458551);
                            ComposerKt.sourceInformation($composer$iv, "304@14892L27");
                            SpacerKt.Spacer(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer$iv, 0);
                            $composer$iv.endReplaceGroup();
                            $changed$iv = $changed$iv;
                            str3 = str5;
                            $dirty3 = $dirty6;
                        } else {
                            $composer$iv.startReplaceGroup(1652555240);
                            ComposerKt.sourceInformation($composer$iv, "308@15062L88,309@15218L17,309@15214L21,309@15171L604");
                            OmegaTabItem it = list2.get(idx);
                            if (idx == i2) {
                                sel = true;
                            } else {
                                sel = false;
                            }
                            if (sel) {
                                j = 4279308561L;
                            } else {
                                j = 4288322208L;
                            }
                            State col$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(ColorKt.Color(j), (AnimationSpec) null, "fc" + idx, (Function1) null, $composer$iv, 0, 10);
                            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                            $composer$iv.startReplaceGroup(607505529);
                            ComposerKt.sourceInformation($composer$iv, "CC(remember):OmegaNavBars.kt#9igjgp");
                            $dirty2 = $dirty6;
                            if (($dirty2 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            invalid$iv2 = z4 | $composer5.changed(idx);
                            Object it$iv2 = $composer$iv.rememberedValue();
                            if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda12
                                    public final Object invoke() {
                                        return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$29$lambda$28(function1, idx);
                                    }
                                };
                                $composer$iv.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv2;
                            }
                            $composer$iv.endReplaceGroup();
                            Modifier modifier$iv$iv = tap(modifierFillMaxHeight$default, (Function0) value$iv, $composer$iv, 0);
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv3 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                            $dirty3 = $dirty2;
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv);
                            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                            if (!($composer$iv.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv.startReusableNode();
                            if ($composer$iv.getInserting()) {
                                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                                $composer$iv.createNode(factory$iv$iv$iv7);
                            } else {
                                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                                $composer$iv.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i7 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1452702448, "C310@15357L267,314@15649L29,315@15703L50:OmegaNavBars.kt#ekthvz");
                            String str6 = str5;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, str6);
                            Modifier modifier$iv3 = Modifier.Companion;
                            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                            str3 = str6;
                            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                            int $changed$iv$iv4 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer$iv.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                            factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                            if (!($composer$iv.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv.startReusableNode();
                            if ($composer$iv.getInserting()) {
                                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                                $composer$iv.createNode(factory$iv$iv$iv9);
                            } else {
                                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                                $composer$iv.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                            int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            int i9 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1124639310, "C311@15391L85,312@15505L93:OmegaNavBars.kt#ekthvz");
                            OmegaIconsKt.m173OmegaGlyphvibLBgY(it.getGlyph(), it.getLabel(), null, Dp.constructor-impl(23), FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate), sel, bg, null, false, $composer$iv, 1575936, 388);
                            num = map.get(Integer.valueOf(idx));
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            OmegaBadge(iIntValue, OffsetKt.offset-VpY3zN4($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2430.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(10), Dp.constructor-impl(-6)), $composer$iv, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer$iv, 6);
                            TextKt.Text--4IGK_g(it.getLabel(), (Modifier) null, FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer$iv, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endReplaceGroup();
                        }
                        list2 = list;
                        i2 = selected;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        materialized$iv$iv = materialized$iv$iv;
                        $changed2 = $changed2;
                        $changed$iv$iv$iv = $changed$iv$iv$iv;
                        $i$f$forEach = $i$f$forEach;
                        i = i;
                        $changed$iv = $changed$iv;
                        slots = slots2;
                        $this$forEach$iv = $this$forEach$iv;
                        $composer5 = $composer5;
                        $dirty6 = $dirty3;
                        $composer2 = $composer2;
                        str5 = str3;
                        str4 = str4;
                        $composer$iv = $composer$iv;
                        str = str;
                    }
                    String str7 = str4;
                    $composer3 = $composer5;
                    $composer4 = $composer2;
                    String str8 = str;
                    String str9 = str5;
                    $dirty = $dirty6;
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-3ABfNKs($this$FloatingCapsuleBar_u24lambda_u2437.align(Modifier.Companion, Alignment.Companion.getTopCenter()), Dp.constructor-impl(58)), Dp.constructor-impl(10), RoundedCornerShapeKt.getCircleShape(), false, 0L, 0L, 28, (Object) null), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4279308561L), (Shape) null, 2, (Object) null);
                    $composer4.startReplaceGroup(1535153667);
                    ComposerKt.sourceInformation($composer4, "CC(remember):OmegaNavBars.kt#9igjgp");
                    if (($dirty & 458752) == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (($dirty & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z | z2;
                    it$iv = $composer4.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        z3 = postOpen;
                        Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                            public final Object invoke() {
                                return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    } else {
                        z3 = postOpen;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv4 = TestTagKt.testTag(tap(modifier2, (Function0) it$iv, $composer4, 0), "omega_nav_plus");
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, str9);
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv5 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str7);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str8);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer4.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i11 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -123224803, "C325@16172L125:OmegaNavBars.kt#ekthvz");
                    omegaIcons = OmegaIcons.INSTANCE;
                    if (z3) {
                        plus = omegaIcons.getX();
                    } else {
                        plus = omegaIcons.getPlus();
                    }
                    OmegaGlyphDef omegaGlyphDef = plus;
                    if (z3) {
                        str2 = "收起";
                    } else {
                        str2 = "发起任务";
                    }
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef, str2, null, Dp.constructor-impl(28), Color.Companion.getWhite-0d7_KjU(), false, 0L, null, false, $composer4, 27648, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i12 = ($changed$iv$iv$iv >> 6) & 14;
                $composer$iv = $composer2;
                i = 0;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                $changed2 = ((384 >> 6) & 112) | 6;
                $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -124541187, "C:OmegaNavBars.kt#ekthvz");
                $composer$iv.startReplaceGroup(-281111936);
                ComposerKt.sourceInformation($composer$iv, "");
                $this$forEach$iv = slots;
                $i$f$forEach = 0;
                while (r79.hasNext()) {
                    List slots3 = slots;
                    idx = ((Number) element$iv).intValue();
                    if (idx < 0) {
                        $composer$iv.startReplaceGroup(1652458551);
                        ComposerKt.sourceInformation($composer$iv, "304@14892L27");
                        SpacerKt.Spacer(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer$iv, 0);
                        $composer$iv.endReplaceGroup();
                        $changed$iv = $changed$iv;
                        str3 = str5;
                        $dirty3 = $dirty6;
                    } else {
                        $composer$iv.startReplaceGroup(1652555240);
                        ComposerKt.sourceInformation($composer$iv, "308@15062L88,309@15218L17,309@15214L21,309@15171L604");
                        OmegaTabItem it2 = list2.get(idx);
                        if (idx == i2) {
                            sel = true;
                        } else {
                            sel = false;
                        }
                        if (sel) {
                            j = 4279308561L;
                        } else {
                            j = 4288322208L;
                        }
                        State col$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(ColorKt.Color(j), (AnimationSpec) null, "fc" + idx, (Function1) null, $composer$iv, 0, 10);
                        Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                        $composer$iv.startReplaceGroup(607505529);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):OmegaNavBars.kt#9igjgp");
                        $dirty2 = $dirty6;
                        if (($dirty2 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv2 = z4 | $composer5.changed(idx);
                        Object it$iv3 = $composer$iv.rememberedValue();
                        if (!invalid$iv2) {
                        }
                        value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda12
                            public final Object invoke() {
                                return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$29$lambda$28(function1, idx);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv);
                        $composer$iv.endReplaceGroup();
                        Modifier modifier$iv$iv2 = tap(modifierFillMaxHeight$default2, (Function0) value$iv, $composer$iv, 0);
                        Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv6 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer$iv.getCurrentCompositionLocalMap();
                        $dirty3 = $dirty2;
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv2);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer$iv.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i14 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1452702448, "C310@15357L267,314@15649L29,315@15703L50:OmegaNavBars.kt#ekthvz");
                        String str10 = str5;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, str10);
                        Modifier modifier$iv5 = Modifier.Companion;
                        Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
                        str3 = str10;
                        MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv7 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv5);
                        factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer$iv.createNode(factory$iv$iv$iv9);
                        } else {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv7);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i16 = ((0 >> 6) & 112) | 6;
                        BoxScope $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2431 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1124639310, "C311@15391L85,312@15505L93:OmegaNavBars.kt#ekthvz");
                        OmegaIconsKt.m173OmegaGlyphvibLBgY(it2.getGlyph(), it2.getLabel(), null, Dp.constructor-impl(23), FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate2), sel, bg, null, false, $composer$iv, 1575936, 388);
                        num = map.get(Integer.valueOf(idx));
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        OmegaBadge(iIntValue, OffsetKt.offset-VpY3zN4($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2431.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(10), Dp.constructor-impl(-6)), $composer$iv, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer$iv, 6);
                        TextKt.Text--4IGK_g(it2.getLabel(), (Modifier) null, FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate2), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer$iv, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endReplaceGroup();
                    }
                    list2 = list;
                    i2 = selected;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    materialized$iv$iv = materialized$iv$iv;
                    $changed2 = $changed2;
                    $changed$iv$iv$iv = $changed$iv$iv$iv;
                    $i$f$forEach = $i$f$forEach;
                    i = i;
                    $changed$iv = $changed$iv;
                    slots = slots3;
                    $this$forEach$iv = $this$forEach$iv;
                    $composer5 = $composer5;
                    $dirty6 = $dirty3;
                    $composer2 = $composer2;
                    str5 = str3;
                    str4 = str4;
                    $composer$iv = $composer$iv;
                    str = str;
                }
                String str11 = str4;
                $composer3 = $composer5;
                $composer4 = $composer2;
                String str12 = str;
                String str13 = str5;
                $dirty = $dirty6;
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-3ABfNKs($this$FloatingCapsuleBar_u24lambda_u2437.align(Modifier.Companion, Alignment.Companion.getTopCenter()), Dp.constructor-impl(58)), Dp.constructor-impl(10), RoundedCornerShapeKt.getCircleShape(), false, 0L, 0L, 28, (Object) null), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4279308561L), (Shape) null, 2, (Object) null);
                $composer4.startReplaceGroup(1535153667);
                ComposerKt.sourceInformation($composer4, "CC(remember):OmegaNavBars.kt#9igjgp");
                if (($dirty & 458752) == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                if (($dirty & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z | z2;
                it$iv = $composer4.rememberedValue();
                if (!invalid$iv) {
                    z3 = postOpen;
                    Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                } else {
                    z3 = postOpen;
                    Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv6 = TestTagKt.testTag(tap(modifier3, (Function0) it$iv, $composer4, 0), "omega_nav_plus");
                Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, str13);
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str11);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer4, modifier$iv6);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str12);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i18 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -123224803, "C325@16172L125:OmegaNavBars.kt#ekthvz");
                omegaIcons = OmegaIcons.INSTANCE;
                if (z3) {
                    plus = omegaIcons.getX();
                } else {
                    plus = omegaIcons.getPlus();
                }
                OmegaGlyphDef omegaGlyphDef2 = plus;
                if (z3) {
                    str2 = "收起";
                } else {
                    str2 = "发起任务";
                }
                OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef2, str2, null, Dp.constructor-impl(28), Color.Companion.getWhite-0d7_KjU(), false, 0L, null, false, $composer4, 27648, 484);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i19 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i20 = ((48 >> 6) & 112) | 6;
            BoxScope $this$FloatingCapsuleBar_u24lambda_u2438 = BoxScopeInstance.INSTANCE;
            materialized$iv$iv = materialized$iv$iv2;
            $composer2 = $composer5;
            ComposerKt.sourceInformationMarkerStart($composer2, 343757812, "C298@14630L1187,323@16058L25,323@16054L29,321@15897L402:OmegaNavBars.kt#ekthvz");
            Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(62)), Dp.constructor-impl(14), shape, false, 0L, 0L, 28, (Object) null), shape), bg, (Shape) null, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            $changed$iv = 384;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv9 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $changed$iv$iv$iv = (($changed$iv$iv9 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                int i110 = ($changed$iv$iv$iv >> 6) & 14;
                $composer$iv = $composer2;
                i = 0;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                $changed2 = ((384 >> 6) & 112) | 6;
                $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -124541187, "C:OmegaNavBars.kt#ekthvz");
                $composer$iv.startReplaceGroup(-281111936);
                ComposerKt.sourceInformation($composer$iv, "");
                $this$forEach$iv = slots;
                $i$f$forEach = 0;
                while (r79.hasNext()) {
                    List slots4 = slots;
                    idx = ((Number) element$iv).intValue();
                    if (idx < 0) {
                        $composer$iv.startReplaceGroup(1652458551);
                        ComposerKt.sourceInformation($composer$iv, "304@14892L27");
                        SpacerKt.Spacer(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer$iv, 0);
                        $composer$iv.endReplaceGroup();
                        $changed$iv = $changed$iv;
                        str3 = str5;
                        $dirty3 = $dirty6;
                    } else {
                        $composer$iv.startReplaceGroup(1652555240);
                        ComposerKt.sourceInformation($composer$iv, "308@15062L88,309@15218L17,309@15214L21,309@15171L604");
                        OmegaTabItem it3 = list2.get(idx);
                        if (idx == i2) {
                            sel = true;
                        } else {
                            sel = false;
                        }
                        if (sel) {
                            j = 4279308561L;
                        } else {
                            j = 4288322208L;
                        }
                        State col$delegate3 = SingleValueAnimationKt.animateColorAsState-euL9pac(ColorKt.Color(j), (AnimationSpec) null, "fc" + idx, (Function1) null, $composer$iv, 0, 10);
                        Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                        $composer$iv.startReplaceGroup(607505529);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):OmegaNavBars.kt#9igjgp");
                        $dirty2 = $dirty6;
                        if (($dirty2 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv2 = z4 | $composer5.changed(idx);
                        Object it$iv4 = $composer$iv.rememberedValue();
                        if (!invalid$iv2) {
                        }
                        value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda12
                            public final Object invoke() {
                                return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$29$lambda$28(function1, idx);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv);
                        $composer$iv.endReplaceGroup();
                        Modifier modifier$iv$iv3 = tap(modifierFillMaxHeight$default3, (Function0) value$iv, $composer$iv, 0);
                        Alignment.Horizontal centerHorizontally3 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical center3 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(center3, centerHorizontally3, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv10 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer$iv.getCurrentCompositionLocalMap();
                        $dirty3 = $dirty2;
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv3);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer$iv.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv10);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i112 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1452702448, "C310@15357L267,314@15649L29,315@15703L50:OmegaNavBars.kt#ekthvz");
                        String str14 = str5;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, str14);
                        Modifier modifier$iv8 = Modifier.Companion;
                        Alignment contentAlignment$iv6 = Alignment.Companion.getTopStart();
                        str3 = str14;
                        MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                        int $changed$iv$iv11 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv8);
                        factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer$iv.createNode(factory$iv$iv$iv9);
                        } else {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                        int i113 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i114 = ((0 >> 6) & 112) | 6;
                        BoxScope $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2432 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1124639310, "C311@15391L85,312@15505L93:OmegaNavBars.kt#ekthvz");
                        OmegaIconsKt.m173OmegaGlyphvibLBgY(it3.getGlyph(), it3.getLabel(), null, Dp.constructor-impl(23), FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate3), sel, bg, null, false, $composer$iv, 1575936, 388);
                        num = map.get(Integer.valueOf(idx));
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        OmegaBadge(iIntValue, OffsetKt.offset-VpY3zN4($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2432.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(10), Dp.constructor-impl(-6)), $composer$iv, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer$iv, 6);
                        TextKt.Text--4IGK_g(it3.getLabel(), (Modifier) null, FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate3), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer$iv, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endReplaceGroup();
                    }
                    list2 = list;
                    i2 = selected;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    materialized$iv$iv = materialized$iv$iv;
                    $changed2 = $changed2;
                    $changed$iv$iv$iv = $changed$iv$iv$iv;
                    $i$f$forEach = $i$f$forEach;
                    i = i;
                    $changed$iv = $changed$iv;
                    slots = slots4;
                    $this$forEach$iv = $this$forEach$iv;
                    $composer5 = $composer5;
                    $dirty6 = $dirty3;
                    $composer2 = $composer2;
                    str5 = str3;
                    str4 = str4;
                    $composer$iv = $composer$iv;
                    str = str;
                }
                String str15 = str4;
                $composer3 = $composer5;
                $composer4 = $composer2;
                String str16 = str;
                String str17 = str5;
                $dirty = $dirty6;
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                Modifier modifier4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-3ABfNKs($this$FloatingCapsuleBar_u24lambda_u2438.align(Modifier.Companion, Alignment.Companion.getTopCenter()), Dp.constructor-impl(58)), Dp.constructor-impl(10), RoundedCornerShapeKt.getCircleShape(), false, 0L, 0L, 28, (Object) null), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4279308561L), (Shape) null, 2, (Object) null);
                $composer4.startReplaceGroup(1535153667);
                ComposerKt.sourceInformation($composer4, "CC(remember):OmegaNavBars.kt#9igjgp");
                if (($dirty & 458752) == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                if (($dirty & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z | z2;
                it$iv = $composer4.rememberedValue();
                if (!invalid$iv) {
                    z3 = postOpen;
                    Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                } else {
                    z3 = postOpen;
                    Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv6);
                    it$iv = value$iv6;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv9 = TestTagKt.testTag(tap(modifier4, (Function0) it$iv, $composer4, 0), "omega_nav_plus");
                Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, str17);
                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv12 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str15);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer4, modifier$iv9);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv12 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str16);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv12);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                int i115 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i116 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -123224803, "C325@16172L125:OmegaNavBars.kt#ekthvz");
                omegaIcons = OmegaIcons.INSTANCE;
                if (z3) {
                    plus = omegaIcons.getX();
                } else {
                    plus = omegaIcons.getPlus();
                }
                OmegaGlyphDef omegaGlyphDef3 = plus;
                if (z3) {
                    str2 = "收起";
                } else {
                    str2 = "发起任务";
                }
                OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef3, str2, null, Dp.constructor-impl(28), Color.Companion.getWhite-0d7_KjU(), false, 0L, null, false, $composer4, 27648, 484);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv9);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i117 = ($changed$iv$iv$iv >> 6) & 14;
            $composer$iv = $composer2;
            i = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            $changed2 = ((384 >> 6) & 112) | 6;
            $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -124541187, "C:OmegaNavBars.kt#ekthvz");
            $composer$iv.startReplaceGroup(-281111936);
            ComposerKt.sourceInformation($composer$iv, "");
            $this$forEach$iv = slots;
            $i$f$forEach = 0;
            while (r79.hasNext()) {
                List slots5 = slots;
                idx = ((Number) element$iv).intValue();
                if (idx < 0) {
                    $composer$iv.startReplaceGroup(1652458551);
                    ComposerKt.sourceInformation($composer$iv, "304@14892L27");
                    SpacerKt.Spacer(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer$iv, 0);
                    $composer$iv.endReplaceGroup();
                    $changed$iv = $changed$iv;
                    str3 = str5;
                    $dirty3 = $dirty6;
                } else {
                    $composer$iv.startReplaceGroup(1652555240);
                    ComposerKt.sourceInformation($composer$iv, "308@15062L88,309@15218L17,309@15214L21,309@15171L604");
                    OmegaTabItem it4 = list2.get(idx);
                    if (idx == i2) {
                        sel = true;
                    } else {
                        sel = false;
                    }
                    if (sel) {
                        j = 4279308561L;
                    } else {
                        j = 4288322208L;
                    }
                    State col$delegate4 = SingleValueAnimationKt.animateColorAsState-euL9pac(ColorKt.Color(j), (AnimationSpec) null, "fc" + idx, (Function1) null, $composer$iv, 0, 10);
                    Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    $composer$iv.startReplaceGroup(607505529);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):OmegaNavBars.kt#9igjgp");
                    $dirty2 = $dirty6;
                    if (($dirty2 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = z4 | $composer5.changed(idx);
                    Object it$iv5 = $composer$iv.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$29$lambda$28(function1, idx);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv);
                    $composer$iv.endReplaceGroup();
                    Modifier modifier$iv$iv4 = tap(modifierFillMaxHeight$default4, (Function0) value$iv, $composer$iv, 0);
                    Alignment.Horizontal centerHorizontally4 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical center4 = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(center4, centerHorizontally4, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv13 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer$iv.getCurrentCompositionLocalMap();
                    $dirty3 = $dirty2;
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv4);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv13 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer$iv.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv13);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    int i118 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    int i119 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1452702448, "C310@15357L267,314@15649L29,315@15703L50:OmegaNavBars.kt#ekthvz");
                    String str18 = str5;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, str18);
                    Modifier modifier$iv10 = Modifier.Companion;
                    Alignment contentAlignment$iv8 = Alignment.Companion.getTopStart();
                    str3 = str18;
                    MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                    int $changed$iv$iv14 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str4);
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv10);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer$iv.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv14);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    int i1110 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i1111 = ((0 >> 6) & 112) | 6;
                    BoxScope $this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2433 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1124639310, "C311@15391L85,312@15505L93:OmegaNavBars.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(it4.getGlyph(), it4.getLabel(), null, Dp.constructor-impl(23), FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate4), sel, bg, null, false, $composer$iv, 1575936, 388);
                    num = map.get(Integer.valueOf(idx));
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    OmegaBadge(iIntValue, OffsetKt.offset-VpY3zN4($this$FloatingCapsuleBar_u24lambda_u2437_u24lambda_u2433_u24lambda_u2432_u24lambda_u2431_u24lambda_u2433.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(10), Dp.constructor-impl(-6)), $composer$iv, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer$iv, 6);
                    TextKt.Text--4IGK_g(it4.getLabel(), (Modifier) null, FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(col$delegate4), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer$iv, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endReplaceGroup();
                }
                list2 = list;
                i2 = selected;
                measurePolicy$iv2 = measurePolicy$iv2;
                materialized$iv$iv = materialized$iv$iv;
                $changed2 = $changed2;
                $changed$iv$iv$iv = $changed$iv$iv$iv;
                $i$f$forEach = $i$f$forEach;
                i = i;
                $changed$iv = $changed$iv;
                slots = slots5;
                $this$forEach$iv = $this$forEach$iv;
                $composer5 = $composer5;
                $dirty6 = $dirty3;
                $composer2 = $composer2;
                str5 = str3;
                str4 = str4;
                $composer$iv = $composer$iv;
                str = str;
            }
            String str19 = str4;
            $composer3 = $composer5;
            $composer4 = $composer2;
            String str110 = str;
            String str111 = str5;
            $dirty = $dirty6;
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Modifier modifier5 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.size-3ABfNKs($this$FloatingCapsuleBar_u24lambda_u2438.align(Modifier.Companion, Alignment.Companion.getTopCenter()), Dp.constructor-impl(58)), Dp.constructor-impl(10), RoundedCornerShapeKt.getCircleShape(), false, 0L, 0L, 28, (Object) null), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4279308561L), (Shape) null, 2, (Object) null);
            $composer4.startReplaceGroup(1535153667);
            ComposerKt.sourceInformation($composer4, "CC(remember):OmegaNavBars.kt#9igjgp");
            if (($dirty & 458752) == 131072) {
                z = true;
            } else {
                z = false;
            }
            if (($dirty & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z | z2;
            it$iv = $composer4.rememberedValue();
            if (!invalid$iv) {
                z3 = postOpen;
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                    }
                };
                $composer4.updateRememberedValue(value$iv7);
                it$iv = value$iv7;
            } else {
                z3 = postOpen;
                Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return OmegaNavBarsKt.FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(function2, z3);
                    }
                };
                $composer4.updateRememberedValue(value$iv8);
                it$iv = value$iv8;
            }
            $composer4.endReplaceGroup();
            Modifier modifier$iv11 = TestTagKt.testTag(tap(modifier5, (Function0) it$iv, $composer4, 0), "omega_nav_plus");
            Alignment contentAlignment$iv9 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, str111);
            MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
            int $changed$iv$iv15 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str19);
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer4, modifier$iv11);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv14 = (($changed$iv$iv15 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str110);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer4.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv15);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
            int i1112 = ($changed$iv$iv$iv14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i1113 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -123224803, "C325@16172L125:OmegaNavBars.kt#ekthvz");
            omegaIcons = OmegaIcons.INSTANCE;
            if (z3) {
                plus = omegaIcons.getX();
            } else {
                plus = omegaIcons.getPlus();
            }
            OmegaGlyphDef omegaGlyphDef4 = plus;
            if (z3) {
                str2 = "收起";
            } else {
                str2 = "发起任务";
            }
            OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef4, str2, null, Dp.constructor-impl(28), Color.Companion.getWhite-0d7_KjU(), false, 0L, null, false, $composer4, 27648, 484);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer5.skipToGroupEnd();
            $dirty = $dirty5;
            $composer3 = $composer5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.FloatingCapsuleBar$lambda$38(list, selected, function1, map, postOpen, function2, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$27(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingCapsuleBar$lambda$37$lambda$33$lambda$32$lambda$29$lambda$28(Function1 $onSelect, int $idx) {
        $onSelect.invoke(Integer.valueOf($idx));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingCapsuleBar$lambda$37$lambda$35$lambda$34(Function1 $onPostOpen, boolean $postOpen) {
        $onPostOpen.invoke(Boolean.valueOf(!$postOpen));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaNavBarsKt$OmegaPostPanel$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaNavBars.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<String, Unit> $onPost;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.$onDismiss = function0;
            this.$onPost = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Object value$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
            ComposerKt.sourceInformation($composer, "C339@16870L14,338@16763L2511:OmegaNavBars.kt#ekthvz");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1016354343, $changed, -1, "com.omegabot.ui.OmegaPostPanel.<anonymous> (OmegaNavBars.kt:337)");
            }
            boolean blurOk = Build.VERSION.SDK_INT >= 31;
            Modifier modifier$iv = OmegaNavBarsKt.tap(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), blurOk ? 0.1f : 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), this.$onDismiss, $composer, 0);
            Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
            Function0<Unit> function0 = this.$onDismiss;
            final Function1<String, Unit> function1 = this.$onPost;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 2058184136, "C342@16994L22,342@16977L39,348@17416L17,348@17412L21,344@17079L2185:OmegaNavBars.kt#ekthvz");
            Object[] objArr = new Object[0];
            $composer.startReplaceGroup(-1596176298);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaNavBars.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$OmegaPostPanel$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return OmegaNavBarsKt.AnonymousClass1.invoke$lambda$12$lambda$1$lambda$0();
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            final MutableState text$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) value$iv, $composer, 48);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28));
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.imePadding(Modifier.Companion)), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(16), Dp.constructor-impl(100), 2, (Object) null), 0.0f, 1, (Object) null), shape), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), blurOk ? 0.72f : 0.94f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape);
            $composer.startReplaceGroup(-1596162799);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaNavBars.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$OmegaPostPanel$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv2 = TestTagKt.testTag(PaddingKt.padding-3ABfNKs(OmegaNavBarsKt.tap(modifier, (Function0) it$iv2, $composer, 48), Dp.constructor-impl(18)), "omega_post_panel");
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 953089410, "C352@17552L66,353@17635L30,355@17748L13,359@18118L188,354@17682L643,364@18342L30,365@18389L861:OmegaNavBars.kt#ekthvz");
            TextKt.Text--4IGK_g("交给 Omega", (Modifier) null, ColorKt.Color(4279308561L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getRow(), $composer, 390, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
            String strInvoke$lambda$12$lambda$2 = invoke$lambda$12$lambda$2(text$delegate);
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), ColorKt.Color(4279308561L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (Object) null);
            Brush solidColor = new SolidColor(ColorKt.Color(4279308561L), (DefaultConstructorMarker) null);
            Modifier modifier2 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(12));
            $composer.startReplaceGroup(1554770060);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaNavBars.kt#9igjgp");
            boolean invalid$iv = $composer.changed(text$delegate);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaNavBarsKt$OmegaPostPanel$1$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return OmegaNavBarsKt.AnonymousClass1.invoke$lambda$12$lambda$11$lambda$7$lambda$6(text$delegate, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strInvoke$lambda$12$lambda$2, (Function1) it$iv3, modifier2, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, false, 6, 3, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, ComposableLambdaKt.rememberComposableLambda(-1558133120, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaNavBarsKt$OmegaPostPanel$1$1$2$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(function2, "inner");
                    ComposerKt.sourceInformation($composer2, "C361@18277L7:OmegaNavBars.kt#ekthvz");
                    int $dirty = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1558133120, $dirty2, -1, "com.omegabot.ui.OmegaPostPanel.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaNavBars.kt:360)");
                        }
                        $composer2.startReplaceGroup(-1289398527);
                        ComposerKt.sourceInformation($composer2, "360@18173L79");
                        if (OmegaNavBarsKt.AnonymousClass1.invoke$lambda$12$lambda$2(text$delegate).length() == 0) {
                            TextKt.Text--4IGK_g("写一个任务，会在对话里交给 Omega…", (Modifier) null, ColorKt.Color(4287532691L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer2, 390, 0, 65530);
                        }
                        $composer2.endReplaceGroup();
                        function2.invoke($composer2, Integer.valueOf($dirty2 & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 805306368, 221190, 14808);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv3 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i6 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1316256954, "C366@18642L14,366@18529L173,367@18723L28,372@19106L58,372@19102L62,369@18820L412:OmegaNavBars.kt#ekthvz");
            TextKt.Text--4IGK_g("取消", PaddingKt.padding-VpY3zN4(OmegaNavBarsKt.tap(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), function0, $composer, 0), Dp.constructor-impl(14), Dp.constructor-impl(8)), ColorKt.Color(4285427315L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getRow(), $composer, 390, 0, 65528);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            final boolean can = !StringsKt.isBlank(invoke$lambda$12$lambda$2(text$delegate));
            TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
            long j = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), can ? ColorKt.Color(4279308561L) : ColorKt.Color(4290624962L), (Shape) null, 2, (Object) null);
            $composer.startReplaceGroup(-1289368072);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaNavBars.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(can) | $composer.changed(text$delegate) | $composer.changed(function1);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$OmegaPostPanel$1$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return OmegaNavBarsKt.AnonymousClass1.invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(can, function1, text$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            TextKt.Text--4IGK_g("发起", PaddingKt.padding-VpY3zN4(OmegaNavBarsKt.tap(modifier3, (Function0) it$iv4, $composer, 0), Dp.constructor-impl(18), Dp.constructor-impl(8)), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle2, $composer, 390, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MutableState invoke$lambda$12$lambda$1$lambda$0() {
            return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$12$lambda$2(MutableState<String> mutableState) {
            State $this$getValue$iv = (State) mutableState;
            return (String) $this$getValue$iv.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11$lambda$7$lambda$6(MutableState $text$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $text$delegate.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(boolean $can, Function1 $onPost, MutableState $text$delegate) {
            if ($can) {
                String t = StringsKt.trim(invoke$lambda$12$lambda$2($text$delegate)).toString();
                $text$delegate.setValue("");
                $onPost.invoke(t);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void OmegaPostPanel(final boolean visible, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onPost");
        Composer $composer2 = $composer.startRestartGroup(501994929);
        ComposerKt.sourceInformation($composer2, "C(OmegaPostPanel)P(2)336@16693L2587,336@16609L2671:OmegaNavBars.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(501994929, $dirty2, -1, "com.omegabot.ui.OmegaPostPanel (OmegaNavBars.kt:335)");
            }
            AnimatedVisibilityKt.AnimatedVisibility(visible, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(MikovaDisplayManager.SCREEN_DPI, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(-1016354343, true, new AnonymousClass1(function0, function1), $composer2, 54), $composer2, ($dirty2 & 14) | 200064, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.OmegaPostPanel$lambda$39(visible, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SlidingLineBar(final List<OmegaTabItem> list, final int selected, final Function1<? super Integer, Unit> function1, final Map<Integer, Integer> map, final Modifier modifier, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1538533699);
        ComposerKt.sourceInformation($composer2, "C(SlidingLineBar)P(1,4,3)384@19499L7,391@19911L1218,388@19680L1449:OmegaNavBars.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(map) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1538533699, $dirty, -1, "com.omegabot.ui.SlidingLineBar (OmegaNavBars.kt:383)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22));
            long bg = ColorKt.Color(s.getDark() ? 4278979598L : 4294638330L);
            long ink = s.getDark() ? Color.Companion.getWhite-0d7_KjU() : ColorKt.Color(4280032286L);
            BoxWithConstraintsKt.BoxWithConstraints(TestTagKt.testTag(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 2, (Object) null), Dp.constructor-impl(64)), Dp.constructor-impl(10), shape, false, 0L, 0L, 28, (Object) null), shape), bg, (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.6d), s.m388getGlassEdge0d7_KjU(), shape), "omega_nav_sliding_line"), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(2006453549, true, new C00151(list, selected, s, ink, function1, bg, map), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.SlidingLineBar$lambda$40(list, selected, function1, map, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaNavBarsKt$SlidingLineBar$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaNavBars.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00151 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ Map<Integer, Integer> $badges;
        final /* synthetic */ long $bg;
        final /* synthetic */ long $ink;
        final /* synthetic */ List<OmegaTabItem> $items;
        final /* synthetic */ Function1<Integer, Unit> $onSelect;
        final /* synthetic */ OmegaSkin $s;
        final /* synthetic */ int $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C00151(List<OmegaTabItem> list, int i, OmegaSkin omegaSkin, long j, Function1<? super Integer, Unit> function1, long j2, Map<Integer, Integer> map) {
            this.$items = list;
            this.$selected = i;
            this.$s = omegaSkin;
            this.$ink = j;
            this.$onSelect = function1;
            this.$bg = j2;
            this.$badges = map;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C394@20002L110,395@20121L107,396@20237L886:OmegaNavBars.kt#ekthvz");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2006453549, $dirty2, -1, "com.omegabot.ui.SlidingLineBar.<anonymous> (OmegaNavBars.kt:392)");
            }
            float arg0$iv = $this$BoxWithConstraints.getMaxWidth-D9Ej5fM();
            int other$iv = this.$items.size();
            float arg0$iv2 = Dp.constructor-impl(arg0$iv / other$iv);
            float other$iv2 = Dp.constructor-impl(arg0$iv2 * 0.42f);
            float lineW = other$iv2;
            int other$iv3 = this.$selected;
            State x$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(Dp.constructor-impl(other$iv3 * arg0$iv2) + Dp.constructor-impl(Dp.constructor-impl(arg0$iv2 - lineW) / 2)), AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), "line", (Function1) null, $composer, 384, 8);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(OffsetKt.offset-VpY3zN4$default(Modifier.Companion, invoke$lambda$0(x$delegate), 0.0f, 2, (Object) null), lineW), Dp.constructor-impl((float) 2.5d)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(2))), this.$s.m382getAccent0d7_KjU(), (Shape) null, 2, (Object) null), $composer, 0);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Iterable iterable = this.$items;
            int i = this.$selected;
            long j = this.$ink;
            final Function1<Integer, Unit> function1 = this.$onSelect;
            long j2 = this.$bg;
            Map<Integer, Integer> map = this.$badges;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv = $composer;
            int i3 = 0;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changed2 = ((390 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u247 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -816361213, "C:OmegaNavBars.kt#ekthvz");
            $composer$iv.startReplaceGroup(804949946);
            ComposerKt.sourceInformation($composer$iv, "*399@20426L84,400@20574L15,400@20570L19,400@20527L572");
            Iterable $this$forEachIndexed$iv = iterable;
            int $i$f$forEachIndexed = 0;
            final int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OmegaTabItem it = (OmegaTabItem) item$iv;
                boolean sel = index$iv == i;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                int i4 = i;
                int i5 = i3;
                State col$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(sel ? j : ColorKt.Color(4288322208L), AnimationSpecKt.tween$default(320, 0, (Easing) null, 6, (Object) null), "sl" + index$iv, (Function1) null, $composer$iv, 48, 8);
                RowScope $this$invoke_u24lambda_u248 = $this$invoke_u24lambda_u247;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$invoke_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                $composer$iv.startReplaceGroup(-1709717540);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):OmegaNavBars.kt#9igjgp");
                boolean invalid$iv = $composer$iv.changed(function1) | $composer$iv.changed(index$iv);
                Object it$iv = $composer$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaNavBarsKt$SlidingLineBar$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return OmegaNavBarsKt.C00151.invoke$lambda$7$lambda$6$lambda$3$lambda$2(function1, index$iv);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer$iv.endReplaceGroup();
                Modifier modifier$iv$iv = OmegaNavBarsKt.tap(modifierFillMaxHeight$default, (Function0) it$iv, $composer$iv, 0);
                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                Function1<Integer, Unit> function2 = function1;
                int $changed3 = $changed2;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
                float lineW2 = lineW;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str2);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer$iv.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                Composer $composer$iv2 = $composer$iv;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i7 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1814062111, "C401@20707L253,405@20981L29,406@21031L50:OmegaNavBars.kt#ekthvz");
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                String str3 = str;
                CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str2);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer$iv.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer$iv.useNode();
                }
                String str4 = str2;
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i9 = ((0 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u245_u24lambda_u244 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1895049999, "C402@20737L85,403@20847L91:OmegaNavBars.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(it.getGlyph(), it.getLabel(), null, Dp.constructor-impl(23), invoke$lambda$7$lambda$6$lambda$1(col$delegate), sel, j2, null, false, $composer$iv, 3072, 388);
                Integer num = map.get(Integer.valueOf(index$iv));
                OmegaNavBarsKt.OmegaBadge(num != null ? num.intValue() : 0, OffsetKt.offset-VpY3zN4($this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u245_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(10), Dp.constructor-impl(-6)), $composer$iv, 0, 0);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), $composer$iv, 6);
                TextKt.Text--4IGK_g(it.getLabel(), (Modifier) null, invoke$lambda$7$lambda$6$lambda$1(col$delegate), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTab(), $composer$iv, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $this$invoke_u24lambda_u247 = $this$invoke_u24lambda_u248;
                map = map;
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                i = i4;
                i3 = i5;
                function1 = function2;
                $changed2 = $changed3;
                lineW = lineW2;
                $composer$iv = $composer$iv2;
                str = str3;
                str2 = str4;
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        private static final float invoke$lambda$0(State<Dp> state) {
            Object thisObj$iv = state.getValue();
            return ((Dp) thisObj$iv).unbox-impl();
        }

        private static final long invoke$lambda$7$lambda$6$lambda$1(State<Color> state) {
            Object thisObj$iv = state.getValue();
            return ((Color) thisObj$iv).unbox-impl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(Function1 $onSelect, int $i) {
            $onSelect.invoke(Integer.valueOf($i));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OmegaNavStylePreview(final OmegaNavStyle style, Modifier modifier, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        final Modifier modifier2;
        Object it$iv;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer $composer2 = $composer.startRestartGroup(817323996);
        ComposerKt.sourceInformation($composer2, "C(OmegaNavStylePreview)P(1)416@21290L204:OmegaNavBars.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(style) ? 4 : 2;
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
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(817323996, $dirty2, -1, "com.omegabot.ui.OmegaNavStylePreview (OmegaNavBars.kt:415)");
            }
            Modifier modifier$iv = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), Dp.constructor-impl(84));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, 353798304, "C417@21419L2,417@21459L2,417@21380L108:OmegaNavBars.kt#ekthvz");
            List<OmegaTabItem> items = OmegaTabs.INSTANCE.getItems();
            $composer2.startReplaceGroup(-1512606663);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaNavBars.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return OmegaNavBarsKt.OmegaNavStylePreview$lambda$45$lambda$42$lambda$41(((Integer) obj).intValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            } else {
                it$iv = it$iv2;
            }
            Function1 function1 = (Function1) it$iv;
            $composer2.endReplaceGroup();
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(1, 3));
            $composer2.startReplaceGroup(-1512605383);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaNavBars.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return OmegaNavBarsKt.OmegaNavStylePreview$lambda$45$lambda$44$lambda$43(((Boolean) obj).booleanValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier4 = modifier3;
            OmegaNavBar(style, items, 0, function1, mapMapOf, false, (Function1) it$iv3, Modifier.Companion, true, $composer2, ($dirty2 & 14) | 115043712, 0);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavBarsKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavBarsKt.OmegaNavStylePreview$lambda$46(style, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaNavStylePreview$lambda$45$lambda$42$lambda$41(int it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaNavStylePreview$lambda$45$lambda$44$lambda$43(boolean it) {
        return Unit.INSTANCE;
    }
}
