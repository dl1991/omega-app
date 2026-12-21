package com.openminis.app.ui.glass;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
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
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.navigation.NavHostController;
import com.omegabot.ui.OmegaComponentsKt;
import com.omegabot.ui.OmegaNavKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTabItem;
import com.omegabot.ui.OmegaTabs;
import com.openminis.app.mibot.design.LineGlyph;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.ui.theme.ThemeKt;
import dev.chrisbanes.haze.HazeKt;
import dev.chrisbanes.haze.HazeState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: GlassTabBar.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aY\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0002\u0010\u001a\u001a\f\u0010\u001b\u001a\u00020\u001c*\u00020\u0010H\u0002\u001a\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\u0014\u0010&\u001a\u00020\u000e*\u00020'2\u0006\u0010(\u001a\u00020\u001cH\u0002\u001a4\u0010)\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00122\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u000e0*¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010+\u001a\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010.\u001a\r\u0010/\u001a\u00020\u000eH\u0007¢\u0006\u0002\u00100\u001a\f\u00101\u001a\u000202*\u00020\u0010H\u0002\u001aC\u00103\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\b\b\u0002\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u00108\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u00069²\u0006\n\u0010:\u001a\u00020;X\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020=X\u008a\u0084\u0002"}, d2 = {"GlassTabBarCapsule", "Landroidx/compose/ui/unit/Dp;", "getGlassTabBarCapsule", "()F", "F", "GlassTabBarMargin", "getGlassTabBarMargin", "GlassTabBarHeight", "getGlassTabBarHeight", "LocalGlassBottomInset", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalGlassBottomInset", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "GlassTabShell", "", "current", "Lcom/openminis/app/ui/glass/GlassTab;", "onSelect", "Lkotlin/Function1;", "scrollUnder", "", "showBackdrop", "content", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/openminis/app/ui/glass/GlassTab;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "omegaIndex", "", "omegaBarItems", "", "Lcom/omegabot/ui/OmegaTabItem;", "getOmegaBarItems", "()Ljava/util/List;", "OmegaGlassBar", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/openminis/app/ui/glass/GlassTab;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "navigateToOmegaTabCompat", "Landroidx/navigation/NavHostController;", "i", "GlassChatTabFrame", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "GlassSystemBars", "lightIcons", "(ZLandroidx/compose/runtime/Composer;I)V", "GlassScreenBackdrop", "(Landroidx/compose/runtime/Composer;I)V", "glyph", "Lcom/openminis/app/mibot/design/LineGlyph;", "GlassTabBar", "style", "Lcom/openminis/app/ui/glass/GlassStyle;", "haze", "Ldev/chrisbanes/haze/HazeState;", "(Lcom/openminis/app/ui/glass/GlassTab;Lkotlin/jvm/functions/Function1;Lcom/openminis/app/ui/glass/GlassStyle;Ldev/chrisbanes/haze/HazeState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "settings", "Lcom/openminis/app/ui/glass/GlassSettings;", "color", "Landroidx/compose/ui/graphics/Color;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GlassTabBarKt {
    private static final float GlassTabBarHeight;
    private static final ProvidableCompositionLocal<Dp> LocalGlassBottomInset;
    private static final float GlassTabBarCapsule = Dp.constructor-impl(62);
    private static final float GlassTabBarMargin = Dp.constructor-impl(10);

    /* JADX INFO: compiled from: GlassTabBar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlassTab.values().length];
            try {
                iArr[GlassTab.CHATS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GlassTab.FEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[GlassTab.IDEAS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[GlassTab.GROUPS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[GlassTab.SETTINGS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassChatTabFrame$lambda$9(Function1 function1, Function2 function2, int i, Composer composer, int i2) {
        GlassChatTabFrame(function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassScreenBackdrop$lambda$19(int i, Composer composer, int i2) {
        GlassScreenBackdrop(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSystemBars$lambda$10(boolean z, int i, Composer composer, int i2) {
        GlassSystemBars(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassSystemBars$lambda$15(boolean z, int i, Composer composer, int i2) {
        GlassSystemBars(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassTabBar$lambda$32(GlassTab glassTab, Function1 function1, GlassStyle glassStyle, HazeState hazeState, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GlassTabBar(glassTab, function1, glassStyle, hazeState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit GlassTabShell$lambda$1(GlassTab glassTab, Function1 function1, boolean z, boolean z2, Function3 function3, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        GlassTabShell(glassTab, function1, z, z2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaGlassBar$lambda$6(GlassTab glassTab, Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaGlassBar(glassTab, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static {
        float arg0$iv = GlassTabBarCapsule;
        float other$iv = GlassTabBarMargin;
        GlassTabBarHeight = Dp.constructor-impl(arg0$iv + other$iv);
        LocalGlassBottomInset = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda6
            public final Object invoke() {
                return GlassTabBarKt.LocalGlassBottomInset$lambda$0();
            }
        }, 1, (Object) null);
    }

    public static final float getGlassTabBarCapsule() {
        return GlassTabBarCapsule;
    }

    public static final float getGlassTabBarMargin() {
        return GlassTabBarMargin;
    }

    public static final float getGlassTabBarHeight() {
        return GlassTabBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Dp LocalGlassBottomInset$lambda$0() {
        return Dp.box-impl(Dp.constructor-impl(0));
    }

    public static final ProvidableCompositionLocal<Dp> getLocalGlassBottomInset() {
        return LocalGlassBottomInset;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void GlassTabShell(final GlassTab current, final Function1<? super GlassTab, Unit> function1, final boolean scrollUnder, boolean showBackdrop, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
        boolean z;
        boolean showBackdrop2;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer $composer2 = $composer.startRestartGroup(1924403415);
        ComposerKt.sourceInformation($composer2, "C(GlassTabShell)P(1,2,3,4)111@5390L1205,111@5374L1221:GlassTabBar.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(current) ? 4 : 2;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(scrollUnder) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            z = showBackdrop;
        } else if (($changed & 3072) == 0) {
            z = showBackdrop;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = showBackdrop;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9347) == 9346 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            showBackdrop2 = z;
        } else {
            final boolean showBackdrop3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1924403415, $dirty2, -1, "com.openminis.app.ui.glass.GlassTabShell (GlassTabBar.kt:110)");
            }
            GlassThemeKt.GlassStyleTheme(ComposableLambdaKt.rememberComposableLambda(-452304402, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassTabBarKt.GlassTabShell.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    ComposerKt.sourceInformation($composer3, "C112@5407L19,113@5459L7,114@5471L54,116@5564L1027:GlassTabBar.kt#ffyv6g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-452304402, $changed2, -1, "com.openminis.app.ui.glass.GlassTabShell.<anonymous> (GlassTabBar.kt:112)");
                        }
                        HazeState haze = HazeKt.rememberHazeState(false, $composer3, 0, 1);
                        CompositionLocal this_$iv = GlassThemeKt.getLocalGlassStyle();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer3.consume(this_$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        GlassStyle style = (GlassStyle) objConsume;
                        GlassTabBarKt.GlassSystemBars(style == GlassStyle.DUSK, $composer3, 0);
                        float inset = GlassTabBarKt.getGlassTabBarHeight();
                        Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        GlassTab glassTab = current;
                        boolean z2 = showBackdrop3;
                        boolean z3 = scrollUnder;
                        final Function3<BoxScope, Composer, Integer, Unit> function4 = function3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv3);
                        } else {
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
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i4 = ((6 >> 6) & 112) | 6;
                        BoxScope $this$invoke_u24lambda_u242 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2079554413, "C117@5602L698,136@6523L62:GlassTabBar.kt#ffyv6g");
                        Modifier modifier$iv$iv = HazeKt.hazeSource$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), haze, 0.0f, (Object) null, 6, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv2 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 412048, "C119@5713L577:GlassTabBar.kt#ffyv6g");
                        $composer3.startReplaceGroup(-831271291);
                        ComposerKt.sourceInformation($composer3, "118@5679L21");
                        if (z2) {
                            GlassTabBarKt.GlassScreenBackdrop($composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer3.startReplaceGroup(-831265818);
                        ComposerKt.sourceInformation($composer3, "124@5926L14");
                        Modifier modifier = z3 ? (Modifier) Modifier.Companion : PaddingKt.padding-qDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.Companion, WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6)), 0.0f, 0.0f, 0.0f, inset, 7, (Object) null);
                        r15.endReplaceGroup();
                        Modifier modifier$iv2 = modifierFillMaxSize$default.then(modifier);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv5;
                            $composer3.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv5;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i8 = ((0 >> 6) & 112) | 6;
                        final BoxScope $this$invoke_u24lambda_u242_u24lambda_u241_u24lambda_u240 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1790632472, "C127@6051L14,127@6066L17,128@6227L49,128@6125L151:GlassTabBar.kt#ffyv6g");
                        float navBottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6), $composer3, 0).calculateBottomPadding-D9Ej5fM();
                        CompositionLocalKt.CompositionLocalProvider(GlassTabBarKt.getLocalGlassBottomInset().provides(Dp.box-impl(z3 ? Dp.constructor-impl(inset + navBottom) : Dp.constructor-impl(0))), ComposableLambdaKt.rememberComposableLambda(1336199232, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$GlassTabShell$1$1$1$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C129@6249L9:GlassTabBar.kt#ffyv6g");
                                if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1336199232, $changed3, -1, "com.openminis.app.ui.glass.GlassTabShell.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GlassTabBar.kt:129)");
                                }
                                function4.invoke($this$invoke_u24lambda_u242_u24lambda_u241_u24lambda_u240, $composer4, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        GlassTabBarKt.OmegaGlassBar(glassTab, $this$invoke_u24lambda_u242.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), $composer3, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            showBackdrop2 = showBackdrop3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = showBackdrop2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return GlassTabBarKt.GlassTabShell$lambda$1(current, function1, scrollUnder, z2, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int omegaIndex(GlassTab $this$omegaIndex) {
        return $this$omegaIndex == GlassTab.CHATS ? 0 : 3;
    }

    private static final List<OmegaTabItem> getOmegaBarItems() {
        return OmegaTabs.INSTANCE.getItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaGlassBar(final GlassTab current, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(-5349626);
        ComposerKt.sourceInformation($composer2, "C(OmegaGlassBar)149@7061L7,158@7487L41,159@7591L14,155@7395L254:GlassTabBar.kt#ffyv6g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(current) ? 4 : 2;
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
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-5349626, $dirty2, -1, "com.openminis.app.ui.glass.OmegaGlassBar (GlassTabBar.kt:148)");
            }
            CompositionLocal this_$iv = OmegaNavKt.getLocalOmegaNav();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final NavHostController nav = (NavHostController) objConsume;
            final int selected = omegaIndex(current);
            $composer2.startReplaceGroup(-2031288263);
            ComposerKt.sourceInformation($composer2, "153@7326L42,153@7314L54");
            if (nav != null && nav.getPreviousBackStackEntry() == null) {
                $composer2.startReplaceGroup(-2031285076);
                ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(nav) | $composer2.changed(selected);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return GlassTabBarKt.OmegaGlassBar$lambda$3$lambda$2(nav, selected);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) it$iv, $composer2, 0, 1);
            }
            $composer2.endReplaceGroup();
            List<OmegaTabItem> omegaBarItems = getOmegaBarItems();
            $composer2.startReplaceGroup(-2031279925);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(nav);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return GlassTabBarKt.OmegaGlassBar$lambda$5$lambda$4(nav, ((Integer) obj).intValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            OmegaComponentsKt.OmegaTabBar(omegaBarItems, selected, (Function1) it$iv2, PaddingKt.padding-qDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(modifier3, WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer2, 6)), 0.0f, 0.0f, 0.0f, GlassTabBarMargin, 7, (Object) null), $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return GlassTabBarKt.OmegaGlassBar$lambda$6(current, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaGlassBar$lambda$3$lambda$2(NavHostController $nav, int $selected) {
        navigateToOmegaTabCompat($nav, $selected);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaGlassBar$lambda$5$lambda$4(NavHostController $nav, int i) {
        if ($nav != null) {
            navigateToOmegaTabCompat($nav, i);
        }
        return Unit.INSTANCE;
    }

    private static final void navigateToOmegaTabCompat(NavHostController $this$navigateToOmegaTabCompat, int i) {
        OmegaNavKt.navigateToOmegaTab($this$navigateToOmegaTabCompat, i);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x023f  */
    /* JADX WARN: Code duplicated, block: B:42:0x024b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0251  */
    /* JADX WARN: Code duplicated, block: B:54:0x0318  */
    /* JADX WARN: Code duplicated, block: B:57:0x034d  */
    public static final void GlassChatTabFrame(final Function1<? super GlassTab, Unit> function1, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        boolean propagateMinConstraints$iv;
        BoxScope $this$GlassChatTabFrame_u24lambda_u248;
        Modifier modifier;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-1432914040);
        ComposerKt.sourceInformation($composer2, "C(GlassChatTabFrame)P(1)176@8210L12,177@8238L19,178@8262L484:GlassTabBar.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 17) != 16 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1432914040, $dirty, -1, "com.openminis.app.ui.glass.GlassChatTabFrame (GlassTabBar.kt:175)");
            }
            boolean imeVisible = WindowInsets_androidKt.isImeVisible(WindowInsets.Companion, $composer2, 6);
            HazeState haze = HazeKt.rememberHazeState(false, $composer2, 0, 1);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                propagateMinConstraints$iv = false;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                $this$GlassChatTabFrame_u24lambda_u248 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1076488758, "C179@8300L321:GlassTabBar.kt#ffyv6g");
                Modifier modifierHazeSource$default = HazeKt.hazeSource$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), haze, 0.0f, (Object) null, 6, (Object) null);
                $composer2.startReplaceGroup(1420202756);
                ComposerKt.sourceInformation($composer2, "185@8526L14");
                if (imeVisible) {
                    modifier = (Modifier) Modifier.Companion;
                } else {
                    modifier = PaddingKt.padding-qDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.Companion, WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer2, 6)), 0.0f, 0.0f, 0.0f, GlassTabBarHeight, 7, (Object) null);
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv2 = modifierHazeSource$default.then(modifier);
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1554390182, "C187@8610L9:GlassTabBar.kt#ffyv6g");
                function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(1420208995);
                ComposerKt.sourceInformation($composer2, "189@8661L69");
                if (!imeVisible) {
                    OmegaGlassBar(GlassTab.CHATS, $this$GlassChatTabFrame_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), $composer2, 6, 0);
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
            } else {
                propagateMinConstraints$iv = false;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i6 = ((6 >> 6) & 112) | 6;
            $this$GlassChatTabFrame_u24lambda_u248 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1076488758, "C179@8300L321:GlassTabBar.kt#ffyv6g");
            Modifier modifierHazeSource$default2 = HazeKt.hazeSource$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), haze, 0.0f, (Object) null, 6, (Object) null);
            $composer2.startReplaceGroup(1420202756);
            ComposerKt.sourceInformation($composer2, "185@8526L14");
            if (imeVisible) {
                modifier = (Modifier) Modifier.Companion;
            } else {
                modifier = PaddingKt.padding-qDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.Companion, WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer2, 6)), 0.0f, 0.0f, 0.0f, GlassTabBarHeight, 7, (Object) null);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv3 = modifierHazeSource$default2.then(modifier);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1554390182, "C187@8610L9:GlassTabBar.kt#ffyv6g");
            function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(1420208995);
            ComposerKt.sourceInformation($composer2, "189@8661L69");
            if (!imeVisible) {
                OmegaGlassBar(GlassTab.CHATS, $this$GlassChatTabFrame_u24lambda_u248.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), $composer2, 6, 0);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return GlassTabBarKt.GlassChatTabFrame$lambda$9(function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GlassSystemBars(final boolean lightIcons, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(254377239);
        ComposerKt.sourceInformation($composer2, "C(GlassSystemBars)197@8955L7,202@9298L7,203@9373L432,203@9335L470:GlassTabBar.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(lightIcons) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(254377239, $dirty, -1, "com.openminis.app.ui.glass.GlassSystemBars (GlassTabBar.kt:196)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume;
            if (view.isInEditMode()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return GlassTabBarKt.GlassSystemBars$lambda$10(lightIcons, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            CompositionLocal this_$iv2 = ThemeKt.getLocalMibotDark();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean appDark = ((Boolean) objConsume2).booleanValue();
            Boolean boolValueOf = Boolean.valueOf(lightIcons);
            Boolean boolValueOf2 = Boolean.valueOf(appDark);
            $composer2.startReplaceGroup(-1411725947);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | $composer2.changedInstance(view) | $composer2.changed(appDark);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return GlassTabBarKt.GlassSystemBars$lambda$14$lambda$13(view, lightIcons, appDark, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(boolValueOf, boolValueOf2, (Function1) it$iv, $composer2, $dirty & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return GlassTabBarKt.GlassSystemBars$lambda$15(lightIcons, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult GlassSystemBars$lambda$14$lambda$13(View $view, boolean $lightIcons, final boolean $appDark, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        Context context = $view.getContext();
        WindowInsetsControllerCompat insetsController = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            Window it = window;
            insetsController = WindowCompat.getInsetsController(it, $view);
        }
        final WindowInsetsControllerCompat ctl = insetsController;
        if (ctl != null) {
            ctl.setAppearanceLightStatusBars(!$lightIcons);
        }
        if (ctl != null) {
            ctl.setAppearanceLightNavigationBars(!$lightIcons);
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$GlassSystemBars$lambda$14$lambda$13$$inlined$onDispose$1
            public void dispose() {
                if (ctl != null) {
                    ctl.setAppearanceLightStatusBars(!$appDark);
                }
                if (ctl != null) {
                    ctl.setAppearanceLightNavigationBars(!$appDark);
                }
            }
        };
    }

    public static final void GlassScreenBackdrop(Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-2031615854);
        ComposerKt.sourceInformation($composer2, "C(GlassScreenBackdrop)218@9988L7,219@10016L46,219@10063L16,220@10084L255:GlassTabBar.kt#ffyv6g");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2031615854, $changed, -1, "com.openminis.app.ui.glass.GlassScreenBackdrop (GlassTabBar.kt:217)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(1818758134);
            ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(context);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = GlassPrefs.INSTANCE.flow(context);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            State settings$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, (CoroutineContext) null, $composer2, 0, 1);
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1554904215, "C221@10122L34:GlassTabBar.kt#ffyv6g");
            GlassBackdropKt.GlassBackdrop(null, GlassScreenBackdrop$lambda$17(settings$delegate), $composer2, 0, 1);
            $composer2.startReplaceGroup(-1574177521);
            ComposerKt.sourceInformation($composer2, "223@10272L11,223@10220L103");
            if (GlassScreenBackdrop$lambda$17(settings$delegate).getMode() != BackdropMode.PLAIN) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getBackground-0d7_KjU(), GlassScreenBackdrop$lambda$17(settings$delegate).getDim(), 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return GlassTabBarKt.GlassScreenBackdrop$lambda$19($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final GlassSettings GlassScreenBackdrop$lambda$17(State<GlassSettings> state) {
        Object thisObj$iv = state.getValue();
        return (GlassSettings) thisObj$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final LineGlyph glyph(GlassTab $this$glyph) throws NoWhenBranchMatchedException {
        LineIcons $this$glyph_u24lambda_u2420 = LineIcons.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[$this$glyph.ordinal()]) {
            case 1:
                return $this$glyph_u24lambda_u2420.getMessageCircle();
            case 2:
                return $this$glyph_u24lambda_u2420.getNewspaper();
            case 3:
                return $this$glyph_u24lambda_u2420.getLightbulb();
            case 4:
                return $this$glyph_u24lambda_u2420.getUsers();
            case 5:
                return $this$glyph_u24lambda_u2420.getSettings();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0399  */
    /* JADX WARN: Code duplicated, block: B:102:0x039c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0405  */
    /* JADX WARN: Code duplicated, block: B:109:0x0411  */
    /* JADX WARN: Code duplicated, block: B:110:0x0414  */
    /* JADX WARN: Code duplicated, block: B:113:0x0429  */
    /* JADX WARN: Code duplicated, block: B:114:0x042c  */
    /* JADX WARN: Code duplicated, block: B:117:0x047f  */
    /* JADX WARN: Code duplicated, block: B:121:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:129:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:133:0x050f  */
    /* JADX WARN: Code duplicated, block: B:137:0x051b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:144:0x05af  */
    /* JADX WARN: Code duplicated, block: B:145:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:148:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:151:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:152:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x0679 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x067b  */
    /* JADX WARN: Code duplicated, block: B:158:0x067f  */
    /* JADX WARN: Code duplicated, block: B:160:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:163:0x0732  */
    /* JADX WARN: Code duplicated, block: B:166:0x073e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0744  */
    /* JADX WARN: Code duplicated, block: B:170:0x0777  */
    /* JADX WARN: Code duplicated, block: B:173:0x078a  */
    /* JADX WARN: Code duplicated, block: B:174:0x078d  */
    /* JADX WARN: Code duplicated, block: B:178:0x082c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0831  */
    /* JADX WARN: Code duplicated, block: B:183:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x0341  */
    /* JADX WARN: Code duplicated, block: B:94:0x034d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0353  */
    /* JADX WARN: Code duplicated, block: B:98:0x0386  */
    private static final void GlassTabBar(final GlassTab current, final Function1<? super GlassTab, Unit> function1, final GlassStyle style, final HazeState haze, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        Alignment contentAlignment$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Modifier materialized$iv$iv;
        Function0 factory$iv$iv$iv2;
        int $changed$iv$iv$iv;
        Arrangement.Horizontal horizontalArrangement$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Alignment.Vertical verticalAlignment$iv;
        MeasurePolicy measurePolicy$iv2;
        Composer $composer$iv;
        RowScope $this$GlassTabBar_u24lambda_u2431_u24lambda_u2430;
        Composer $composer2;
        Iterable $this$forEach$iv;
        int $dirty;
        final GlassTab tab;
        boolean z;
        final boolean selected;
        long j;
        Composer $this$cache$iv;
        Object it$iv;
        boolean z2;
        boolean invalid$iv;
        Object it$iv2;
        int $dirty2;
        boolean invalid$iv2;
        Object it$iv3;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        GlassTab tab2;
        Composer $composer$iv2;
        long j2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv7;
        Function0 factory$iv$iv$iv8;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str;
        FontWeight.Companion companion;
        FontWeight normal;
        float f;
        GlassTab glassTab = current;
        final Function1<? super GlassTab, Unit> function2 = function1;
        Composer $composer3 = $composer.startRestartGroup(1636284061);
        ComposerKt.sourceInformation($composer3, "C(GlassTabBar)P(!1,3,4)253@11277L11,254@11331L11,266@11748L14,263@11652L2757:GlassTabBar.kt#ffyv6g");
        int $dirty3 = $changed;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(glassTab) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty3 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty3 |= $composer3.changed(style) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty3 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty3 |= $composer3.changed(haze) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty3 |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty3 |= $composer3.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty4 = $dirty3;
        if (($dirty4 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $dirty = $dirty4;
        } else {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1636284061, $dirty4, -1, "com.openminis.app.ui.glass.GlassTabBar (GlassTabBar.kt:252)");
            }
            long selectedColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
            long idleColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
            boolean dark = style == GlassStyle.DUSK;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getLarge-D9Ej5fM());
            Brush.Companion companion2 = Brush.Companion;
            Color[] colorArr = new Color[2];
            colorArr[0] = Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), dark ? 0.22f : 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            colorArr[1] = Color.box-impl(GlassStyles.INSTANCE.m86hairlinevNxB06k(style));
            Brush rim = Brush.Companion.verticalGradient-8A-3gB4$default(companion2, CollectionsKt.listOf(colorArr), 0.0f, 0.0f, 0, 14, (Object) null);
            Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, (Object) null), WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6)), Dp.constructor-impl(12), 0.0f, Dp.constructor-impl(12), GlassTabBarMargin, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv = (0 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            modifier3 = modifier4;
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv << 6) & 896) | 6;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv9;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv9;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                contentAlignment$iv = contentAlignment$iv2;
            } else {
                contentAlignment$iv = contentAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -128515025, "C275@12139L77,269@11858L2545:GlassTabBar.kt#ffyv6g");
                int $this$dp$iv = $dirty4 << 6;
                Modifier modifier$iv$iv2 = BorderKt.border-ziNgDLE(FrostKt.m47frostedvM50KUM(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), GlassTabBarCapsule), shape, FrostLevel.Bar, false, Dp.constructor-impl(8), haze, 0L, $composer3, ($this$dp$iv & 458752) | 28038, 32), Dp.constructor-impl(1), rim, shape);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $changed$iv$iv$iv = (($changed$iv$iv2 << 6) & 896) | 6;
                horizontalArrangement$iv = horizontalArrangement$iv2;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                verticalAlignment$iv = verticalAlignment$iv2;
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv >> 6) & 14;
                    $composer$iv = $composer3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i6 = ((384 >> 6) & 112) | 6;
                    $this$GlassTabBar_u24lambda_u2431_u24lambda_u2430 = RowScopeInstance.INSTANCE;
                    $composer2 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1175802432, "C:GlassTabBar.kt#ffyv6g");
                    $composer2.startReplaceGroup(1901734066);
                    ComposerKt.sourceInformation($composer2, "*281@12452L28,282@12510L83,288@12808L39,291@12967L17,292@13020L135,283@12610L1769");
                    $this$forEach$iv = GlassTab.getEntries();
                    for (Object element$iv : $this$forEach$iv) {
                        tab = (GlassTab) element$iv;
                        if (tab == glassTab) {
                            z = true;
                        } else {
                            z = false;
                        }
                        selected = z;
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        int $changed$iv$iv$iv3 = $changed$iv$iv$iv;
                        final String label = StringResources_androidKt.stringResource(tab.getLabelRes(), $composer2, 0);
                        if (selected) {
                            j = selectedColor;
                        } else {
                            j = idleColor;
                        }
                        State color$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, (AnimationSpec) null, "tabColor", (Function1) null, $composer2, 384, 10);
                        int compositeKeyHash$iv$iv5 = compositeKeyHash$iv$iv;
                        Modifier materialized$iv$iv3 = materialized$iv$iv;
                        Composer composer = $composer$iv;
                        Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$GlassTabBar_u24lambda_u2431_u24lambda_u2430, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                        $composer2.startReplaceGroup(767768520);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                        $this$cache$iv = $composer2;
                        it$iv = $this$cache$iv.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = InteractionSourceKt.MutableInteractionSource();
                            $this$cache$iv.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv;
                        $composer2.endReplaceGroup();
                        Role role = Role.box-impl(Role.Companion.getTab-o7Vup1c());
                        $composer2.startReplaceGroup(767773586);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                        if (($dirty4 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2 | $composer3.changed(tab);
                        Composer $this$cache$iv2 = $composer2;
                        it$iv2 = $this$cache$iv2.rememberedValue();
                        if (invalid$iv) {
                            $dirty2 = $dirty4;
                        } else {
                            $dirty2 = $dirty4;
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                            }
                            $composer2.endReplaceGroup();
                            Modifier modifier5 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default, mutableInteractionSource, (Indication) null, false, (String) null, role, (Function0) it$iv2, 12, (Object) null);
                            $composer2.startReplaceGroup(767775400);
                            ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                            invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label);
                            Composer $this$cache$iv3 = $composer2;
                            it$iv3 = $this$cache$iv3.rememberedValue();
                            if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                                    public final Object invoke(Object obj) {
                                        return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label, (SemanticsPropertyReceiver) obj);
                                    }
                                };
                                $this$cache$iv3.updateRememberedValue(value$iv2);
                                it$iv3 = value$iv2;
                            }
                            $composer2.endReplaceGroup();
                            Modifier modifier$iv$iv3 = SemanticsModifierKt.semantics$default(modifier5, false, (Function1) it$iv3, 1, (Object) null);
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv3 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
                            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                                $composer2.createNode(factory$iv$iv$iv6);
                            } else {
                                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                tab2 = tab;
                            } else {
                                tab2 = tab;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                $composer$iv2 = $composer2;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                int i8 = ((432 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                                Modifier modifierClip = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                                if (selected) {
                                    if (dark) {
                                        f = 0.2f;
                                    } else {
                                        f = 0.12f;
                                    }
                                    j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                } else {
                                    j2 = Color.Companion.getTransparent-0d7_KjU();
                                }
                                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(modifierClip, j2, (Shape) null, 2, (Object) null);
                                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                                int $changed$iv$iv4 = (48 << 3) & 112;
                                boolean dark2 = dark;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                                CompositionLocalMap localMap$iv$iv4 = $composer$iv2.getCurrentCompositionLocalMap();
                                String str4 = str2;
                                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv);
                                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                                if (!($composer$iv2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer$iv2.startReusableNode();
                                if ($composer$iv2.getInserting()) {
                                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                    $composer$iv2.createNode(factory$iv$iv$iv8);
                                } else {
                                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                    $composer$iv2.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                    str = str3;
                                } else {
                                    str = str3;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                                    int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                                    int i10 = ((48 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                                    MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer$iv2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    long sp = TextUnitKt.getSp(11);
                                    long sp2 = TextUnitKt.getSp(13);
                                    long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                                    companion = FontWeight.Companion;
                                    if (selected) {
                                        normal = companion.getSemiBold();
                                    } else {
                                        normal = companion.getNormal();
                                    }
                                    TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21, sp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp2, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    glassTab = current;
                                    function2 = function1;
                                    dark = dark2;
                                    horizontalArrangement$iv = horizontalArrangement$iv;
                                    materialized$iv$iv = materialized$iv$iv3;
                                    $dirty4 = $dirty2;
                                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                                    $this$forEach$iv = $this$forEach$iv2;
                                    $changed$iv$iv$iv = $changed$iv$iv$iv3;
                                    measurePolicy$iv2 = measurePolicy$iv2;
                                    factory$iv$iv$iv4 = factory$iv$iv$iv4;
                                    $composer2 = $composer2;
                                    str2 = str4;
                                    verticalAlignment$iv = verticalAlignment$iv;
                                    $composer$iv = composer;
                                    str3 = str;
                                }
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                                int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                                int i12 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                                MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                long sp3 = TextUnitKt.getSp(11);
                                long sp4 = TextUnitKt.getSp(13);
                                long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$22 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                                companion = FontWeight.Companion;
                                if (selected) {
                                    normal = companion.getSemiBold();
                                } else {
                                    normal = companion.getNormal();
                                }
                                TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$22, sp3, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp4, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                glassTab = current;
                                function2 = function1;
                                dark = dark2;
                                horizontalArrangement$iv = horizontalArrangement$iv;
                                materialized$iv$iv = materialized$iv$iv3;
                                $dirty4 = $dirty2;
                                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                                $this$forEach$iv = $this$forEach$iv2;
                                $changed$iv$iv$iv = $changed$iv$iv$iv3;
                                measurePolicy$iv2 = measurePolicy$iv2;
                                factory$iv$iv$iv4 = factory$iv$iv$iv4;
                                $composer2 = $composer2;
                                str2 = str4;
                                verticalAlignment$iv = verticalAlignment$iv;
                                $composer$iv = composer;
                                str3 = str;
                            }
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                            int i13 = ($changed$iv$iv$iv4 >> 6) & 14;
                            $composer$iv2 = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                            int i14 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                            Modifier modifierClip2 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                            if (selected) {
                                if (dark) {
                                    f = 0.2f;
                                } else {
                                    f = 0.12f;
                                }
                                j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j2 = Color.Companion.getTransparent-0d7_KjU();
                            }
                            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(modifierClip2, j2, (Shape) null, 2, (Object) null);
                            Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                            int $changed$iv$iv5 = (48 << 3) & 112;
                            boolean dark3 = dark;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer$iv2.getCurrentCompositionLocalMap();
                            String str5 = str2;
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv2);
                            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.createNode(factory$iv$iv$iv8);
                            } else {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                str = str3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                                int i16 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                                MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                long sp5 = TextUnitKt.getSp(11);
                                long sp6 = TextUnitKt.getSp(13);
                                long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$23 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                                companion = FontWeight.Companion;
                                if (selected) {
                                    normal = companion.getSemiBold();
                                } else {
                                    normal = companion.getNormal();
                                }
                                TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$23, sp5, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp6, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                glassTab = current;
                                function2 = function1;
                                dark = dark3;
                                horizontalArrangement$iv = horizontalArrangement$iv;
                                materialized$iv$iv = materialized$iv$iv3;
                                $dirty4 = $dirty2;
                                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                                $this$forEach$iv = $this$forEach$iv2;
                                $changed$iv$iv$iv = $changed$iv$iv$iv3;
                                measurePolicy$iv2 = measurePolicy$iv2;
                                factory$iv$iv$iv4 = factory$iv$iv$iv4;
                                $composer2 = $composer2;
                                str2 = str5;
                                verticalAlignment$iv = verticalAlignment$iv;
                                $composer$iv = composer;
                                str3 = str;
                            } else {
                                str = str3;
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv5);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                            int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                            int i18 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp7 = TextUnitKt.getSp(11);
                            long sp8 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24, sp7, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp8, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark3;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv3;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                            $this$forEach$iv = $this$forEach$iv2;
                            $changed$iv$iv$iv = $changed$iv$iv$iv3;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str5;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer;
                            str3 = str;
                        }
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda11
                            public final Object invoke() {
                                return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23(function2, tab);
                            }
                        };
                        $this$cache$iv2.updateRememberedValue(value$iv3);
                        it$iv2 = value$iv3;
                        $composer2.endReplaceGroup();
                        Modifier modifier6 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default, mutableInteractionSource, (Indication) null, false, (String) null, role, (Function0) it$iv2, 12, (Object) null);
                        $composer2.startReplaceGroup(767775400);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                        invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label);
                        Composer $this$cache$iv4 = $composer2;
                        it$iv3 = $this$cache$iv4.rememberedValue();
                        if (!invalid$iv2) {
                        }
                        Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                            public final Object invoke(Object obj) {
                                return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $this$cache$iv4.updateRememberedValue(value$iv4);
                        it$iv3 = value$iv4;
                        $composer2.endReplaceGroup();
                        Modifier modifier$iv$iv4 = SemanticsModifierKt.semantics$default(modifier6, false, (Function1) it$iv3, 1, (Object) null);
                        Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical center2 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv6 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv4);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.createNode(factory$iv$iv$iv6);
                        } else {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            tab2 = tab;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                            int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
                            $composer$iv2 = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                            int i110 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                            Modifier modifierClip3 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                            if (selected) {
                                if (dark) {
                                    f = 0.2f;
                                } else {
                                    f = 0.12f;
                                }
                                j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j2 = Color.Companion.getTransparent-0d7_KjU();
                            }
                            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(modifierClip3, j2, (Shape) null, 2, (Object) null);
                            Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                            int $changed$iv$iv7 = (48 << 3) & 112;
                            boolean dark4 = dark;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            CompositionLocalMap localMap$iv$iv7 = $composer$iv2.getCurrentCompositionLocalMap();
                            String str6 = str2;
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv3);
                            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv8 = (($changed$iv$iv7 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.createNode(factory$iv$iv$iv8);
                            } else {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                str = str3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                                int i111 = ($changed$iv$iv$iv8 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                                int i112 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                                MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                long sp9 = TextUnitKt.getSp(11);
                                long sp10 = TextUnitKt.getSp(13);
                                long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$25 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                                companion = FontWeight.Companion;
                                if (selected) {
                                    normal = companion.getSemiBold();
                                } else {
                                    normal = companion.getNormal();
                                }
                                TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$25, sp9, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp10, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                glassTab = current;
                                function2 = function1;
                                dark = dark4;
                                horizontalArrangement$iv = horizontalArrangement$iv;
                                materialized$iv$iv = materialized$iv$iv3;
                                $dirty4 = $dirty2;
                                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                                $this$forEach$iv = $this$forEach$iv2;
                                $changed$iv$iv$iv = $changed$iv$iv$iv3;
                                measurePolicy$iv2 = measurePolicy$iv2;
                                factory$iv$iv$iv4 = factory$iv$iv$iv4;
                                $composer2 = $composer2;
                                str2 = str6;
                                verticalAlignment$iv = verticalAlignment$iv;
                                $composer$iv = composer;
                                str3 = str;
                            } else {
                                str = str3;
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv7);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                            int i113 = ($changed$iv$iv$iv8 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                            int i114 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp11 = TextUnitKt.getSp(11);
                            long sp12 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26, sp11, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp12, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark4;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv3;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                            $this$forEach$iv = $this$forEach$iv2;
                            $changed$iv$iv$iv = $changed$iv$iv$iv3;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str6;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer;
                            str3 = str;
                        } else {
                            tab2 = tab;
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        int i115 = ($changed$iv$iv$iv7 >> 6) & 14;
                        $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                        int i116 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                        Modifier modifierClip4 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (selected) {
                            if (dark) {
                                f = 0.2f;
                            } else {
                                f = 0.12f;
                            }
                            j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.Companion.getTransparent-0d7_KjU();
                        }
                        Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(modifierClip4, j2, (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                        int $changed$iv$iv8 = (48 << 3) & 112;
                        boolean dark5 = dark;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str7 = str2;
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv4);
                        factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                            int i117 = ($changed$iv$iv$iv9 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                            int i118 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp13 = TextUnitKt.getSp(11);
                            long sp14 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$27 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$27, sp13, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp14, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark5;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv3;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                            $this$forEach$iv = $this$forEach$iv2;
                            $changed$iv$iv$iv = $changed$iv$iv$iv3;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str7;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer;
                            str3 = str;
                        } else {
                            str = str3;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv8);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int i119 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        int i1110 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp15 = TextUnitKt.getSp(11);
                        long sp16 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$28 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$28, sp15, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp16, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark5;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv3;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                        $this$forEach$iv = $this$forEach$iv2;
                        $changed$iv$iv$iv = $changed$iv$iv$iv3;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str7;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer;
                        str3 = str;
                    }
                    $dirty = $dirty4;
                    Composer $composer4 = $composer2;
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i20 = ($changed$iv$iv$iv >> 6) & 14;
                $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i21 = ((384 >> 6) & 112) | 6;
                $this$GlassTabBar_u24lambda_u2431_u24lambda_u2430 = RowScopeInstance.INSTANCE;
                $composer2 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer2, -1175802432, "C:GlassTabBar.kt#ffyv6g");
                $composer2.startReplaceGroup(1901734066);
                ComposerKt.sourceInformation($composer2, "*281@12452L28,282@12510L83,288@12808L39,291@12967L17,292@13020L135,283@12610L1769");
                $this$forEach$iv = GlassTab.getEntries();
                while (r80.hasNext()) {
                    tab = (GlassTab) element$iv;
                    if (tab == glassTab) {
                        z = true;
                    } else {
                        z = false;
                    }
                    selected = z;
                    Iterable $this$forEach$iv3 = $this$forEach$iv;
                    int $changed$iv$iv$iv10 = $changed$iv$iv$iv;
                    final String label2 = StringResources_androidKt.stringResource(tab.getLabelRes(), $composer2, 0);
                    if (selected) {
                        j = selectedColor;
                    } else {
                        j = idleColor;
                    }
                    State color$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, (AnimationSpec) null, "tabColor", (Function1) null, $composer2, 384, 10);
                    int compositeKeyHash$iv$iv6 = compositeKeyHash$iv$iv;
                    Modifier materialized$iv$iv10 = materialized$iv$iv;
                    Composer composer2 = $composer$iv;
                    Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$GlassTabBar_u24lambda_u2431_u24lambda_u2430, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    $composer2.startReplaceGroup(767768520);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    $this$cache$iv = $composer2;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                        $this$cache$iv.updateRememberedValue(value$iv5);
                        it$iv = value$iv5;
                    }
                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) it$iv;
                    $composer2.endReplaceGroup();
                    Role role2 = Role.box-impl(Role.Companion.getTab-o7Vup1c());
                    $composer2.startReplaceGroup(767773586);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    if (($dirty4 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer3.changed(tab);
                    Composer $this$cache$iv5 = $composer2;
                    it$iv2 = $this$cache$iv5.rememberedValue();
                    if (invalid$iv) {
                        $dirty2 = $dirty4;
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer2.endReplaceGroup();
                        Modifier modifier7 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default2, mutableInteractionSource2, (Indication) null, false, (String) null, role2, (Function0) it$iv2, 12, (Object) null);
                        $composer2.startReplaceGroup(767775400);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                        invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label2);
                        Composer $this$cache$iv6 = $composer2;
                        it$iv3 = $this$cache$iv6.rememberedValue();
                        if (!invalid$iv2) {
                        }
                        Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                            public final Object invoke(Object obj) {
                                return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $this$cache$iv6.updateRememberedValue(value$iv6);
                        it$iv3 = value$iv6;
                        $composer2.endReplaceGroup();
                        Modifier modifier$iv$iv5 = SemanticsModifierKt.semantics$default(modifier7, false, (Function1) it$iv3, 1, (Object) null);
                        Alignment.Horizontal centerHorizontally3 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical center3 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(center3, centerHorizontally3, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv9 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv5);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.createNode(factory$iv$iv$iv6);
                        } else {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            tab2 = tab;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                            int i1111 = ($changed$iv$iv$iv11 >> 6) & 14;
                            $composer$iv2 = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                            int i1112 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                            Modifier modifierClip5 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                            if (selected) {
                                if (dark) {
                                    f = 0.2f;
                                } else {
                                    f = 0.12f;
                                }
                                j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j2 = Color.Companion.getTransparent-0d7_KjU();
                            }
                            Modifier modifier$iv5 = BackgroundKt.background-bw27NRU$default(modifierClip5, j2, (Shape) null, 2, (Object) null);
                            Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                            int $changed$iv$iv10 = (48 << 3) & 112;
                            boolean dark6 = dark;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            CompositionLocalMap localMap$iv$iv10 = $composer$iv2.getCurrentCompositionLocalMap();
                            String str8 = str2;
                            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv5);
                            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv12 = (($changed$iv$iv10 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.createNode(factory$iv$iv$iv8);
                            } else {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                str = str3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                                int i1113 = ($changed$iv$iv$iv12 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                                int i1114 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                                MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                long sp17 = TextUnitKt.getSp(11);
                                long sp18 = TextUnitKt.getSp(13);
                                long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$29 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                                companion = FontWeight.Companion;
                                if (selected) {
                                    normal = companion.getSemiBold();
                                } else {
                                    normal = companion.getNormal();
                                }
                                TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$29, sp17, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp18, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                glassTab = current;
                                function2 = function1;
                                dark = dark6;
                                horizontalArrangement$iv = horizontalArrangement$iv;
                                materialized$iv$iv = materialized$iv$iv10;
                                $dirty4 = $dirty2;
                                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                                $this$forEach$iv = $this$forEach$iv3;
                                $changed$iv$iv$iv = $changed$iv$iv$iv10;
                                measurePolicy$iv2 = measurePolicy$iv2;
                                factory$iv$iv$iv4 = factory$iv$iv$iv4;
                                $composer2 = $composer2;
                                str2 = str8;
                                verticalAlignment$iv = verticalAlignment$iv;
                                $composer$iv = composer2;
                                str3 = str;
                            } else {
                                str = str3;
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv10);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                            int i1115 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                            int i1116 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp19 = TextUnitKt.getSp(11);
                            long sp110 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$210 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$210, sp19, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp110, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark6;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv10;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                            $this$forEach$iv = $this$forEach$iv3;
                            $changed$iv$iv$iv = $changed$iv$iv$iv10;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str8;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer2;
                            str3 = str;
                        } else {
                            tab2 = tab;
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv9);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        int i1117 = ($changed$iv$iv$iv11 >> 6) & 14;
                        $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                        int i1118 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                        Modifier modifierClip6 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (selected) {
                            if (dark) {
                                f = 0.2f;
                            } else {
                                f = 0.12f;
                            }
                            j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.Companion.getTransparent-0d7_KjU();
                        }
                        Modifier modifier$iv6 = BackgroundKt.background-bw27NRU$default(modifierClip6, j2, (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                        int $changed$iv$iv11 = (48 << 3) & 112;
                        boolean dark7 = dark;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str9 = str2;
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv6);
                        factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv13 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                            int i1119 = ($changed$iv$iv$iv13 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                            int i11110 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp111 = TextUnitKt.getSp(11);
                            long sp112 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$211 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$211, sp111, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp112, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark7;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv10;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                            $this$forEach$iv = $this$forEach$iv3;
                            $changed$iv$iv$iv = $changed$iv$iv$iv10;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str9;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer2;
                            str3 = str;
                        } else {
                            str = str3;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                        int i11111 = ($changed$iv$iv$iv13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                        int i11112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp113 = TextUnitKt.getSp(11);
                        long sp114 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$212 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$212, sp113, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp114, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark7;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv10;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                        $this$forEach$iv = $this$forEach$iv3;
                        $changed$iv$iv$iv = $changed$iv$iv$iv10;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str9;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer2;
                        str3 = str;
                    } else {
                        $dirty2 = $dirty4;
                    }
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23(function2, tab);
                        }
                    };
                    $this$cache$iv5.updateRememberedValue(value$iv7);
                    it$iv2 = value$iv7;
                    $composer2.endReplaceGroup();
                    Modifier modifier8 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default2, mutableInteractionSource2, (Indication) null, false, (String) null, role2, (Function0) it$iv2, 12, (Object) null);
                    $composer2.startReplaceGroup(767775400);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label2);
                    Composer $this$cache$iv7 = $composer2;
                    it$iv3 = $this$cache$iv7.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                        public final Object invoke(Object obj) {
                            return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $this$cache$iv7.updateRememberedValue(value$iv8);
                    it$iv3 = value$iv8;
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv$iv6 = SemanticsModifierKt.semantics$default(modifier8, false, (Function1) it$iv3, 1, (Object) null);
                    Alignment.Horizontal centerHorizontally4 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical center4 = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(center4, centerHorizontally4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv12 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv6);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        tab2 = tab;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                        int i11113 = ($changed$iv$iv$iv14 >> 6) & 14;
                        $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                        int i11114 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                        Modifier modifierClip7 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (selected) {
                            if (dark) {
                                f = 0.2f;
                            } else {
                                f = 0.12f;
                            }
                            j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.Companion.getTransparent-0d7_KjU();
                        }
                        Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(modifierClip7, j2, (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv9 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                        int $changed$iv$iv13 = (48 << 3) & 112;
                        boolean dark8 = dark;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str10 = str2;
                        Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv7);
                        factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv15 = (($changed$iv$iv13 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                            int i11115 = ($changed$iv$iv$iv15 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                            int i11116 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp115 = TextUnitKt.getSp(11);
                            long sp116 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$213 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$213, sp115, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp116, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark8;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv10;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                            $this$forEach$iv = $this$forEach$iv3;
                            $changed$iv$iv$iv = $changed$iv$iv$iv10;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str10;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer2;
                            str3 = str;
                        } else {
                            str = str3;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv13);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                        int i11117 = ($changed$iv$iv$iv15 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                        int i11118 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp117 = TextUnitKt.getSp(11);
                        long sp118 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$214 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$214, sp117, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp118, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark8;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv10;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                        $this$forEach$iv = $this$forEach$iv3;
                        $changed$iv$iv$iv = $changed$iv$iv$iv10;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str10;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer2;
                        str3 = str;
                    } else {
                        tab2 = tab;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv12);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    int i11119 = ($changed$iv$iv$iv14 >> 6) & 14;
                    $composer$iv2 = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                    int i111110 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                    Modifier modifierClip8 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (selected) {
                        if (dark) {
                            f = 0.2f;
                        } else {
                            f = 0.12f;
                        }
                        j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.Companion.getTransparent-0d7_KjU();
                    }
                    Modifier modifier$iv8 = BackgroundKt.background-bw27NRU$default(modifierClip8, j2, (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv10 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                    int $changed$iv$iv14 = (48 << 3) & 112;
                    boolean dark9 = dark;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer$iv2.getCurrentCompositionLocalMap();
                    String str11 = str2;
                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv8);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv16 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.createNode(factory$iv$iv$iv8);
                    } else {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        str = str3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                        int i111111 = ($changed$iv$iv$iv16 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
                        int i111112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp119 = TextUnitKt.getSp(11);
                        long sp1110 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$215 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$215, sp119, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1110, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark9;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv10;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                        $this$forEach$iv = $this$forEach$iv3;
                        $changed$iv$iv$iv = $changed$iv$iv$iv10;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str11;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer2;
                        str3 = str;
                    } else {
                        str = str3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv14);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                    int i111113 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope17 = BoxScopeInstance.INSTANCE;
                    int i111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                    MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2), selected, (String) null, $composer$iv2, 384, 34);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    long sp1111 = TextUnitKt.getSp(11);
                    long sp1112 = TextUnitKt.getSp(13);
                    long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$216 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate2);
                    companion = FontWeight.Companion;
                    if (selected) {
                        normal = companion.getSemiBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    TextKt.Text--4IGK_g(label2, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$216, sp1111, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1112, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    glassTab = current;
                    function2 = function1;
                    dark = dark9;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    materialized$iv$iv = materialized$iv$iv10;
                    $dirty4 = $dirty2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                    $this$forEach$iv = $this$forEach$iv3;
                    $changed$iv$iv$iv = $changed$iv$iv$iv10;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    factory$iv$iv$iv4 = factory$iv$iv$iv4;
                    $composer2 = $composer2;
                    str2 = str11;
                    verticalAlignment$iv = verticalAlignment$iv;
                    $composer$iv = composer2;
                    str3 = str;
                }
                $dirty = $dirty4;
                Composer $composer5 = $composer2;
                $composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i22 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope18 = BoxScopeInstance.INSTANCE;
            int i23 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -128515025, "C275@12139L77,269@11858L2545:GlassTabBar.kt#ffyv6g");
            int $this$dp$iv2 = $dirty4 << 6;
            Modifier modifier$iv$iv7 = BorderKt.border-ziNgDLE(FrostKt.m47frostedvM50KUM(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), GlassTabBarCapsule), shape, FrostLevel.Bar, false, Dp.constructor-impl(8), haze, 0L, $composer3, ($this$dp$iv2 & 458752) | 28038, 32), Dp.constructor-impl(1), rim, shape);
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv15 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $changed$iv$iv$iv = (($changed$iv$iv15 << 6) & 896) | 6;
            horizontalArrangement$iv = horizontalArrangement$iv3;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            factory$iv$iv$iv4 = factory$iv$iv$iv3;
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            verticalAlignment$iv = verticalAlignment$iv3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i24 = ($changed$iv$iv$iv >> 6) & 14;
                $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i25 = ((384 >> 6) & 112) | 6;
                $this$GlassTabBar_u24lambda_u2431_u24lambda_u2430 = RowScopeInstance.INSTANCE;
                $composer2 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer2, -1175802432, "C:GlassTabBar.kt#ffyv6g");
                $composer2.startReplaceGroup(1901734066);
                ComposerKt.sourceInformation($composer2, "*281@12452L28,282@12510L83,288@12808L39,291@12967L17,292@13020L135,283@12610L1769");
                $this$forEach$iv = GlassTab.getEntries();
                while (r80.hasNext()) {
                    tab = (GlassTab) element$iv;
                    if (tab == glassTab) {
                        z = true;
                    } else {
                        z = false;
                    }
                    selected = z;
                    Iterable $this$forEach$iv4 = $this$forEach$iv;
                    int $changed$iv$iv$iv17 = $changed$iv$iv$iv;
                    final String label3 = StringResources_androidKt.stringResource(tab.getLabelRes(), $composer2, 0);
                    if (selected) {
                        j = selectedColor;
                    } else {
                        j = idleColor;
                    }
                    State color$delegate3 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, (AnimationSpec) null, "tabColor", (Function1) null, $composer2, 384, 10);
                    int compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv;
                    Modifier materialized$iv$iv17 = materialized$iv$iv;
                    Composer composer3 = $composer$iv;
                    Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$GlassTabBar_u24lambda_u2431_u24lambda_u2430, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                    $composer2.startReplaceGroup(767768520);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    $this$cache$iv = $composer2;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv9 = InteractionSourceKt.MutableInteractionSource();
                        $this$cache$iv.updateRememberedValue(value$iv9);
                        it$iv = value$iv9;
                    }
                    MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) it$iv;
                    $composer2.endReplaceGroup();
                    Role role3 = Role.box-impl(Role.Companion.getTab-o7Vup1c());
                    $composer2.startReplaceGroup(767773586);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    if (($dirty4 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer3.changed(tab);
                    Composer $this$cache$iv8 = $composer2;
                    it$iv2 = $this$cache$iv8.rememberedValue();
                    if (invalid$iv) {
                        $dirty2 = $dirty4;
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                        }
                        $composer2.endReplaceGroup();
                        Modifier modifier9 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default3, mutableInteractionSource3, (Indication) null, false, (String) null, role3, (Function0) it$iv2, 12, (Object) null);
                        $composer2.startReplaceGroup(767775400);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                        invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label3);
                        Composer $this$cache$iv9 = $composer2;
                        it$iv3 = $this$cache$iv9.rememberedValue();
                        if (!invalid$iv2) {
                        }
                        Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                            public final Object invoke(Object obj) {
                                return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label3, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $this$cache$iv9.updateRememberedValue(value$iv10);
                        it$iv3 = value$iv10;
                        $composer2.endReplaceGroup();
                        Modifier modifier$iv$iv8 = SemanticsModifierKt.semantics$default(modifier9, false, (Function1) it$iv3, 1, (Object) null);
                        Alignment.Horizontal centerHorizontally5 = Alignment.Companion.getCenterHorizontally();
                        Arrangement.Vertical center5 = Arrangement.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(center5, centerHorizontally5, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv16 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv8);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv18 = (($changed$iv$iv16 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.createNode(factory$iv$iv$iv6);
                        } else {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                            tab2 = tab;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                            int i111115 = ($changed$iv$iv$iv18 >> 6) & 14;
                            $composer$iv2 = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                            int i111116 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                            Modifier modifierClip9 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                            if (selected) {
                                if (dark) {
                                    f = 0.2f;
                                } else {
                                    f = 0.12f;
                                }
                                j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j2 = Color.Companion.getTransparent-0d7_KjU();
                            }
                            Modifier modifier$iv9 = BackgroundKt.background-bw27NRU$default(modifierClip9, j2, (Shape) null, 2, (Object) null);
                            Alignment contentAlignment$iv11 = Alignment.Companion.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                            int $changed$iv$iv17 = (48 << 3) & 112;
                            boolean dark10 = dark;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            CompositionLocalMap localMap$iv$iv17 = $composer$iv2.getCurrentCompositionLocalMap();
                            String str12 = str2;
                            Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv9);
                            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv19 = (($changed$iv$iv17 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.createNode(factory$iv$iv$iv8);
                            } else {
                                factory$iv$iv$iv8 = factory$iv$iv$iv7;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                str = str3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                                int i111117 = ($changed$iv$iv$iv19 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScope boxScope19 = BoxScopeInstance.INSTANCE;
                                int i111118 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                                MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer$iv2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                long sp1113 = TextUnitKt.getSp(11);
                                long sp1114 = TextUnitKt.getSp(13);
                                long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$217 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                                companion = FontWeight.Companion;
                                if (selected) {
                                    normal = companion.getSemiBold();
                                } else {
                                    normal = companion.getNormal();
                                }
                                TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$217, sp1113, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1114, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                glassTab = current;
                                function2 = function1;
                                dark = dark10;
                                horizontalArrangement$iv = horizontalArrangement$iv;
                                materialized$iv$iv = materialized$iv$iv17;
                                $dirty4 = $dirty2;
                                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                                $this$forEach$iv = $this$forEach$iv4;
                                $changed$iv$iv$iv = $changed$iv$iv$iv17;
                                measurePolicy$iv2 = measurePolicy$iv2;
                                factory$iv$iv$iv4 = factory$iv$iv$iv4;
                                $composer2 = $composer2;
                                str2 = str12;
                                verticalAlignment$iv = verticalAlignment$iv;
                                $composer$iv = composer3;
                                str3 = str;
                            } else {
                                str = str3;
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv17);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                            int i111119 = ($changed$iv$iv$iv19 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope110 = BoxScopeInstance.INSTANCE;
                            int i1111110 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp1115 = TextUnitKt.getSp(11);
                            long sp1116 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$218 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$218, sp1115, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1116, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark10;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv17;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                            $this$forEach$iv = $this$forEach$iv4;
                            $changed$iv$iv$iv = $changed$iv$iv$iv17;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str12;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer3;
                            str3 = str;
                        } else {
                            tab2 = tab;
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv16);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        int i1111111 = ($changed$iv$iv$iv18 >> 6) & 14;
                        $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                        int i1111112 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                        Modifier modifierClip10 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (selected) {
                            if (dark) {
                                f = 0.2f;
                            } else {
                                f = 0.12f;
                            }
                            j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.Companion.getTransparent-0d7_KjU();
                        }
                        Modifier modifier$iv10 = BackgroundKt.background-bw27NRU$default(modifierClip10, j2, (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv12 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv18 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                        int $changed$iv$iv18 = (48 << 3) & 112;
                        boolean dark11 = dark;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str13 = str2;
                        Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv10);
                        factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv110 = (($changed$iv$iv18 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                            int i1111113 = ($changed$iv$iv$iv110 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope111 = BoxScopeInstance.INSTANCE;
                            int i1111114 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp1117 = TextUnitKt.getSp(11);
                            long sp1118 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$219 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$219, sp1117, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1118, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark11;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv17;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                            $this$forEach$iv = $this$forEach$iv4;
                            $changed$iv$iv$iv = $changed$iv$iv$iv17;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str13;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer3;
                            str3 = str;
                        } else {
                            str = str3;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv18);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                        int i1111115 = ($changed$iv$iv$iv110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope112 = BoxScopeInstance.INSTANCE;
                        int i1111116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp1119 = TextUnitKt.getSp(11);
                        long sp11110 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2110 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2110, sp1119, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp11110, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark11;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv17;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                        $this$forEach$iv = $this$forEach$iv4;
                        $changed$iv$iv$iv = $changed$iv$iv$iv17;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str13;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer3;
                        str3 = str;
                    } else {
                        $dirty2 = $dirty4;
                    }
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23(function2, tab);
                        }
                    };
                    $this$cache$iv8.updateRememberedValue(value$iv11);
                    it$iv2 = value$iv11;
                    $composer2.endReplaceGroup();
                    Modifier modifier10 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default3, mutableInteractionSource3, (Indication) null, false, (String) null, role3, (Function0) it$iv2, 12, (Object) null);
                    $composer2.startReplaceGroup(767775400);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label3);
                    Composer $this$cache$iv10 = $composer2;
                    it$iv3 = $this$cache$iv10.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    Object value$iv12 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                        public final Object invoke(Object obj) {
                            return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $this$cache$iv10.updateRememberedValue(value$iv12);
                    it$iv3 = value$iv12;
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv$iv9 = SemanticsModifierKt.semantics$default(modifier10, false, (Function1) it$iv3, 1, (Object) null);
                    Alignment.Horizontal centerHorizontally6 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical center6 = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv19 = ColumnKt.columnMeasurePolicy(center6, centerHorizontally6, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv19 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv9);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv111 = (($changed$iv$iv19 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        tab2 = tab;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                        int i1111117 = ($changed$iv$iv$iv111 >> 6) & 14;
                        $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                        int i1111118 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                        Modifier modifierClip11 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (selected) {
                            if (dark) {
                                f = 0.2f;
                            } else {
                                f = 0.12f;
                            }
                            j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.Companion.getTransparent-0d7_KjU();
                        }
                        Modifier modifier$iv11 = BackgroundKt.background-bw27NRU$default(modifierClip11, j2, (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv13 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                        int $changed$iv$iv110 = (48 << 3) & 112;
                        boolean dark12 = dark;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv110 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str14 = str2;
                        Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv11);
                        factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv112 = (($changed$iv$iv110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                            int i1111119 = ($changed$iv$iv$iv112 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope113 = BoxScopeInstance.INSTANCE;
                            int i11111110 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp11111 = TextUnitKt.getSp(11);
                            long sp11112 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2111 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2111, sp11111, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp11112, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark12;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv17;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                            $this$forEach$iv = $this$forEach$iv4;
                            $changed$iv$iv$iv = $changed$iv$iv$iv17;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str14;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer3;
                            str3 = str;
                        } else {
                            str = str3;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv110);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                        int i11111111 = ($changed$iv$iv$iv112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope114 = BoxScopeInstance.INSTANCE;
                        int i11111112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp11113 = TextUnitKt.getSp(11);
                        long sp11114 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2112 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2112, sp11113, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp11114, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark12;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv17;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                        $this$forEach$iv = $this$forEach$iv4;
                        $changed$iv$iv$iv = $changed$iv$iv$iv17;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str14;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer3;
                        str3 = str;
                    } else {
                        tab2 = tab;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv19);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                    int i11111113 = ($changed$iv$iv$iv111 >> 6) & 14;
                    $composer$iv2 = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                    int i11111114 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                    Modifier modifierClip12 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (selected) {
                        if (dark) {
                            f = 0.2f;
                        } else {
                            f = 0.12f;
                        }
                        j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.Companion.getTransparent-0d7_KjU();
                    }
                    Modifier modifier$iv12 = BackgroundKt.background-bw27NRU$default(modifierClip12, j2, (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv14 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                    int $changed$iv$iv111 = (48 << 3) & 112;
                    boolean dark13 = dark;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer$iv2.getCurrentCompositionLocalMap();
                    String str15 = str2;
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv12);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv113 = (($changed$iv$iv111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.createNode(factory$iv$iv$iv8);
                    } else {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        str = str3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                        int i11111115 = ($changed$iv$iv$iv113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope115 = BoxScopeInstance.INSTANCE;
                        int i11111116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp11115 = TextUnitKt.getSp(11);
                        long sp11116 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2113 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2113, sp11115, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp11116, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark13;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv17;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                        $this$forEach$iv = $this$forEach$iv4;
                        $changed$iv$iv$iv = $changed$iv$iv$iv17;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str15;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer3;
                        str3 = str;
                    } else {
                        str = str3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv111);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                    int i11111117 = ($changed$iv$iv$iv113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope116 = BoxScopeInstance.INSTANCE;
                    int i11111118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                    MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3), selected, (String) null, $composer$iv2, 384, 34);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    long sp11117 = TextUnitKt.getSp(11);
                    long sp11118 = TextUnitKt.getSp(13);
                    long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2114 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate3);
                    companion = FontWeight.Companion;
                    if (selected) {
                        normal = companion.getSemiBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    TextKt.Text--4IGK_g(label3, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2114, sp11117, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp11118, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    glassTab = current;
                    function2 = function1;
                    dark = dark13;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    materialized$iv$iv = materialized$iv$iv17;
                    $dirty4 = $dirty2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv7;
                    $this$forEach$iv = $this$forEach$iv4;
                    $changed$iv$iv$iv = $changed$iv$iv$iv17;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    factory$iv$iv$iv4 = factory$iv$iv$iv4;
                    $composer2 = $composer2;
                    str2 = str15;
                    verticalAlignment$iv = verticalAlignment$iv;
                    $composer$iv = composer3;
                    str3 = str;
                }
                $dirty = $dirty4;
                Composer $composer6 = $composer2;
                $composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv15);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i26 = ($changed$iv$iv$iv >> 6) & 14;
            $composer$iv = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i27 = ((384 >> 6) & 112) | 6;
            $this$GlassTabBar_u24lambda_u2431_u24lambda_u2430 = RowScopeInstance.INSTANCE;
            $composer2 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer2, -1175802432, "C:GlassTabBar.kt#ffyv6g");
            $composer2.startReplaceGroup(1901734066);
            ComposerKt.sourceInformation($composer2, "*281@12452L28,282@12510L83,288@12808L39,291@12967L17,292@13020L135,283@12610L1769");
            $this$forEach$iv = GlassTab.getEntries();
            while (r80.hasNext()) {
                tab = (GlassTab) element$iv;
                if (tab == glassTab) {
                    z = true;
                } else {
                    z = false;
                }
                selected = z;
                Iterable $this$forEach$iv5 = $this$forEach$iv;
                int $changed$iv$iv$iv114 = $changed$iv$iv$iv;
                final String label4 = StringResources_androidKt.stringResource(tab.getLabelRes(), $composer2, 0);
                if (selected) {
                    j = selectedColor;
                } else {
                    j = idleColor;
                }
                State color$delegate4 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, (AnimationSpec) null, "tabColor", (Function1) null, $composer2, 384, 10);
                int compositeKeyHash$iv$iv8 = compositeKeyHash$iv$iv;
                Modifier materialized$iv$iv114 = materialized$iv$iv;
                Composer composer4 = $composer$iv;
                Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$GlassTabBar_u24lambda_u2431_u24lambda_u2430, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                $composer2.startReplaceGroup(767768520);
                ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                $this$cache$iv = $composer2;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv13 = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue(value$iv13);
                    it$iv = value$iv13;
                }
                MutableInteractionSource mutableInteractionSource4 = (MutableInteractionSource) it$iv;
                $composer2.endReplaceGroup();
                Role role4 = Role.box-impl(Role.Companion.getTab-o7Vup1c());
                $composer2.startReplaceGroup(767773586);
                ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                if (($dirty4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer3.changed(tab);
                Composer $this$cache$iv11 = $composer2;
                it$iv2 = $this$cache$iv11.rememberedValue();
                if (invalid$iv) {
                    $dirty2 = $dirty4;
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                    }
                    $composer2.endReplaceGroup();
                    Modifier modifier11 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default4, mutableInteractionSource4, (Indication) null, false, (String) null, role4, (Function0) it$iv2, 12, (Object) null);
                    $composer2.startReplaceGroup(767775400);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                    invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label4);
                    Composer $this$cache$iv12 = $composer2;
                    it$iv3 = $this$cache$iv12.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    Object value$iv14 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                        public final Object invoke(Object obj) {
                            return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label4, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $this$cache$iv12.updateRememberedValue(value$iv14);
                    it$iv3 = value$iv14;
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv$iv10 = SemanticsModifierKt.semantics$default(modifier11, false, (Function1) it$iv3, 1, (Object) null);
                    Alignment.Horizontal centerHorizontally7 = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical center7 = Arrangement.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv112 = ColumnKt.columnMeasurePolicy(center7, centerHorizontally7, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv112 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv10);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv115 = (($changed$iv$iv112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        tab2 = tab;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                        int i11111119 = ($changed$iv$iv$iv115 >> 6) & 14;
                        $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                        int i111111110 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                        Modifier modifierClip13 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (selected) {
                            if (dark) {
                                f = 0.2f;
                            } else {
                                f = 0.12f;
                            }
                            j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j2 = Color.Companion.getTransparent-0d7_KjU();
                        }
                        Modifier modifier$iv13 = BackgroundKt.background-bw27NRU$default(modifierClip13, j2, (Shape) null, 2, (Object) null);
                        Alignment contentAlignment$iv15 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                        int $changed$iv$iv113 = (48 << 3) & 112;
                        boolean dark14 = dark;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv113 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str16 = str2;
                        Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv13);
                        factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv116 = (($changed$iv$iv113 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.createNode(factory$iv$iv$iv8);
                        } else {
                            factory$iv$iv$iv8 = factory$iv$iv$iv7;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            str = str3;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                            int i111111111 = ($changed$iv$iv$iv116 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope117 = BoxScopeInstance.INSTANCE;
                            int i111111112 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                            MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            long sp11119 = TextUnitKt.getSp(11);
                            long sp111110 = TextUnitKt.getSp(13);
                            long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2115 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                            companion = FontWeight.Companion;
                            if (selected) {
                                normal = companion.getSemiBold();
                            } else {
                                normal = companion.getNormal();
                            }
                            TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2115, sp11119, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp111110, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            glassTab = current;
                            function2 = function1;
                            dark = dark14;
                            horizontalArrangement$iv = horizontalArrangement$iv;
                            materialized$iv$iv = materialized$iv$iv114;
                            $dirty4 = $dirty2;
                            compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                            $this$forEach$iv = $this$forEach$iv5;
                            $changed$iv$iv$iv = $changed$iv$iv$iv114;
                            measurePolicy$iv2 = measurePolicy$iv2;
                            factory$iv$iv$iv4 = factory$iv$iv$iv4;
                            $composer2 = $composer2;
                            str2 = str16;
                            verticalAlignment$iv = verticalAlignment$iv;
                            $composer$iv = composer4;
                            str3 = str;
                        } else {
                            str = str3;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv113);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                        int i111111113 = ($changed$iv$iv$iv116 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope118 = BoxScopeInstance.INSTANCE;
                        int i111111114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp111111 = TextUnitKt.getSp(11);
                        long sp111112 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2116 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2116, sp111111, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp111112, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark14;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv114;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                        $this$forEach$iv = $this$forEach$iv5;
                        $changed$iv$iv$iv = $changed$iv$iv$iv114;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str16;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer4;
                        str3 = str;
                    } else {
                        tab2 = tab;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                    int i111111115 = ($changed$iv$iv$iv115 >> 6) & 14;
                    $composer$iv2 = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                    int i111111116 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                    Modifier modifierClip14 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (selected) {
                        if (dark) {
                            f = 0.2f;
                        } else {
                            f = 0.12f;
                        }
                        j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.Companion.getTransparent-0d7_KjU();
                    }
                    Modifier modifier$iv14 = BackgroundKt.background-bw27NRU$default(modifierClip14, j2, (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv16 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
                    int $changed$iv$iv114 = (48 << 3) & 112;
                    boolean dark15 = dark;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                    CompositionLocalMap localMap$iv$iv114 = $composer$iv2.getCurrentCompositionLocalMap();
                    String str17 = str2;
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv14);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv117 = (($changed$iv$iv114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.createNode(factory$iv$iv$iv8);
                    } else {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        str = str3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                        int i111111117 = ($changed$iv$iv$iv117 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope119 = BoxScopeInstance.INSTANCE;
                        int i111111118 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp111113 = TextUnitKt.getSp(11);
                        long sp111114 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2117 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2117, sp111113, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp111114, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark15;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv114;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                        $this$forEach$iv = $this$forEach$iv5;
                        $changed$iv$iv$iv = $changed$iv$iv$iv114;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str17;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer4;
                        str3 = str;
                    } else {
                        str = str3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv114);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    int i111111119 = ($changed$iv$iv$iv117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope1110 = BoxScopeInstance.INSTANCE;
                    int i1111111110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                    MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    long sp111115 = TextUnitKt.getSp(11);
                    long sp111116 = TextUnitKt.getSp(13);
                    long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2118 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                    companion = FontWeight.Companion;
                    if (selected) {
                        normal = companion.getSemiBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2118, sp111115, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp111116, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    glassTab = current;
                    function2 = function1;
                    dark = dark15;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    materialized$iv$iv = materialized$iv$iv114;
                    $dirty4 = $dirty2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                    $this$forEach$iv = $this$forEach$iv5;
                    $changed$iv$iv$iv = $changed$iv$iv$iv114;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    factory$iv$iv$iv4 = factory$iv$iv$iv4;
                    $composer2 = $composer2;
                    str2 = str17;
                    verticalAlignment$iv = verticalAlignment$iv;
                    $composer$iv = composer4;
                    str3 = str;
                } else {
                    $dirty2 = $dirty4;
                }
                Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23(function2, tab);
                    }
                };
                $this$cache$iv11.updateRememberedValue(value$iv15);
                it$iv2 = value$iv15;
                $composer2.endReplaceGroup();
                Modifier modifier12 = ClickableKt.clickable-O2vRcR0$default(modifierFillMaxHeight$default4, mutableInteractionSource4, (Indication) null, false, (String) null, role4, (Function0) it$iv2, 12, (Object) null);
                $composer2.startReplaceGroup(767775400);
                ComposerKt.sourceInformation($composer2, "CC(remember):GlassTabBar.kt#9igjgp");
                invalid$iv2 = $composer2.changed(selected) | $composer2.changed(label4);
                Composer $this$cache$iv13 = $composer2;
                it$iv3 = $this$cache$iv13.rememberedValue();
                if (!invalid$iv2) {
                }
                Object value$iv16 = new Function1() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj) {
                        return GlassTabBarKt.GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(selected, label4, (SemanticsPropertyReceiver) obj);
                    }
                };
                $this$cache$iv13.updateRememberedValue(value$iv16);
                it$iv3 = value$iv16;
                $composer2.endReplaceGroup();
                Modifier modifier$iv$iv11 = SemanticsModifierKt.semantics$default(modifier12, false, (Function1) it$iv3, 1, (Object) null);
                Alignment.Horizontal centerHorizontally8 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical center8 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(center8, centerHorizontally8, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv115 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv11);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv118 = (($changed$iv$iv115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str3);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    tab2 = tab;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                    int i1111111111 = ($changed$iv$iv$iv118 >> 6) & 14;
                    $composer$iv2 = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                    int i1111111112 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                    Modifier modifierClip15 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (selected) {
                        if (dark) {
                            f = 0.2f;
                        } else {
                            f = 0.12f;
                        }
                        j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j2 = Color.Companion.getTransparent-0d7_KjU();
                    }
                    Modifier modifier$iv15 = BackgroundKt.background-bw27NRU$default(modifierClip15, j2, (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv17 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv17, false);
                    int $changed$iv$iv116 = (48 << 3) & 112;
                    boolean dark16 = dark;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer$iv2.getCurrentCompositionLocalMap();
                    String str18 = str2;
                    Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv15);
                    factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv119 = (($changed$iv$iv116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.createNode(factory$iv$iv$iv8);
                    } else {
                        factory$iv$iv$iv8 = factory$iv$iv$iv7;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        str = str3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                        int i1111111113 = ($changed$iv$iv$iv119 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope1111 = BoxScopeInstance.INSTANCE;
                        int i1111111114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                        MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        long sp111117 = TextUnitKt.getSp(11);
                        long sp111118 = TextUnitKt.getSp(13);
                        long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2119 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                        companion = FontWeight.Companion;
                        if (selected) {
                            normal = companion.getSemiBold();
                        } else {
                            normal = companion.getNormal();
                        }
                        TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$2119, sp111117, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp111118, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        glassTab = current;
                        function2 = function1;
                        dark = dark16;
                        horizontalArrangement$iv = horizontalArrangement$iv;
                        materialized$iv$iv = materialized$iv$iv114;
                        $dirty4 = $dirty2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                        $this$forEach$iv = $this$forEach$iv5;
                        $changed$iv$iv$iv = $changed$iv$iv$iv114;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        factory$iv$iv$iv4 = factory$iv$iv$iv4;
                        $composer2 = $composer2;
                        str2 = str18;
                        verticalAlignment$iv = verticalAlignment$iv;
                        $composer$iv = composer4;
                        str3 = str;
                    } else {
                        str = str3;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv116);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                    int i1111111115 = ($changed$iv$iv$iv119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope1112 = BoxScopeInstance.INSTANCE;
                    int i1111111116 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                    MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    long sp111119 = TextUnitKt.getSp(11);
                    long sp1111110 = TextUnitKt.getSp(13);
                    long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21110 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                    companion = FontWeight.Companion;
                    if (selected) {
                        normal = companion.getSemiBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21110, sp111119, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1111110, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    glassTab = current;
                    function2 = function1;
                    dark = dark16;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    materialized$iv$iv = materialized$iv$iv114;
                    $dirty4 = $dirty2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                    $this$forEach$iv = $this$forEach$iv5;
                    $changed$iv$iv$iv = $changed$iv$iv$iv114;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    factory$iv$iv$iv4 = factory$iv$iv$iv4;
                    $composer2 = $composer2;
                    str2 = str18;
                    verticalAlignment$iv = verticalAlignment$iv;
                    $composer$iv = composer4;
                    str3 = str;
                } else {
                    tab2 = tab;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv115);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                int i1111111117 = ($changed$iv$iv$iv118 >> 6) & 14;
                $composer$iv2 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
                int i1111111118 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -2012751043, "C299@13331L693,313@14045L316:GlassTabBar.kt#ffyv6g");
                Modifier modifierClip16 = ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(48), Dp.constructor-impl(28)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                if (selected) {
                    if (dark) {
                        f = 0.2f;
                    } else {
                        f = 0.12f;
                    }
                    j2 = Color.copy-wmQWz5c$default(selectedColor, f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.Companion.getTransparent-0d7_KjU();
                }
                Modifier modifier$iv16 = BackgroundKt.background-bw27NRU$default(modifierClip16, j2, (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv18 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv117 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv18, false);
                int $changed$iv$iv117 = (48 << 3) & 112;
                boolean dark17 = dark;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str2);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                CompositionLocalMap localMap$iv$iv117 = $composer$iv2.getCurrentCompositionLocalMap();
                String str19 = str2;
                Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv16);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1110 = (($changed$iv$iv117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str3);
                if (!($composer$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv2.startReusableNode();
                if ($composer$iv2.getInserting()) {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer$iv2.createNode(factory$iv$iv$iv8);
                } else {
                    factory$iv$iv$iv8 = factory$iv$iv$iv7;
                    $composer$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    str = str3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                    int i1111111119 = ($changed$iv$iv$iv1110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope1113 = BoxScopeInstance.INSTANCE;
                    int i11111111110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                    MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    long sp1111111 = TextUnitKt.getSp(11);
                    long sp1111112 = TextUnitKt.getSp(13);
                    long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21111 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                    companion = FontWeight.Companion;
                    if (selected) {
                        normal = companion.getSemiBold();
                    } else {
                        normal = companion.getNormal();
                    }
                    TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21111, sp1111111, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1111112, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    glassTab = current;
                    function2 = function1;
                    dark = dark17;
                    horizontalArrangement$iv = horizontalArrangement$iv;
                    materialized$iv$iv = materialized$iv$iv114;
                    $dirty4 = $dirty2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                    $this$forEach$iv = $this$forEach$iv5;
                    $changed$iv$iv$iv = $changed$iv$iv$iv114;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    factory$iv$iv$iv4 = factory$iv$iv$iv4;
                    $composer2 = $composer2;
                    str2 = str19;
                    verticalAlignment$iv = verticalAlignment$iv;
                    $composer$iv = composer4;
                    str3 = str;
                } else {
                    str = str3;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv117);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                int i11111111111 = ($changed$iv$iv$iv1110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope1114 = BoxScopeInstance.INSTANCE;
                int i11111111112 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1580514968, "C306@13797L205:GlassTabBar.kt#ffyv6g");
                MibotIconsKt.Glyph-1WOgKVk(glyph(tab2), (Modifier) null, Dp.constructor-impl(22), GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4), selected, (String) null, $composer$iv2, 384, 34);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer$iv2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                long sp1111113 = TextUnitKt.getSp(11);
                long sp1111114 = TextUnitKt.getSp(13);
                long jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21112 = GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(color$delegate4);
                companion = FontWeight.Companion;
                if (selected) {
                    normal = companion.getSemiBold();
                } else {
                    normal = companion.getNormal();
                }
                TextKt.Text--4IGK_g(label4, (Modifier) null, jGlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21112, sp1111113, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp1111114, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv2, 3072, 3078, 121810);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                glassTab = current;
                function2 = function1;
                dark = dark17;
                horizontalArrangement$iv = horizontalArrangement$iv;
                materialized$iv$iv = materialized$iv$iv114;
                $dirty4 = $dirty2;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv8;
                $this$forEach$iv = $this$forEach$iv5;
                $changed$iv$iv$iv = $changed$iv$iv$iv114;
                measurePolicy$iv2 = measurePolicy$iv2;
                factory$iv$iv$iv4 = factory$iv$iv$iv4;
                $composer2 = $composer2;
                str2 = str19;
                verticalAlignment$iv = verticalAlignment$iv;
                $composer$iv = composer4;
                str3 = str;
            }
            $dirty = $dirty4;
            Composer $composer7 = $composer2;
            $composer7.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier13 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.GlassTabBarKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return GlassTabBarKt.GlassTabBar$lambda$32(current, function1, style, haze, modifier13, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$21(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$24$lambda$23(Function1 $onSelect, GlassTab $tab) {
        $onSelect.invoke($tab);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassTabBar$lambda$31$lambda$30$lambda$29$lambda$26$lambda$25(boolean $selected, String $label, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setSelected($this$semantics, $selected);
        SemanticsPropertiesKt.setContentDescription($this$semantics, $label);
        return Unit.INSTANCE;
    }
}
