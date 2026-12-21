package com.omegabot.ui;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.cap.phone.LaunchApp;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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

/* JADX INFO: compiled from: OmegaNav.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0002\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0002\u001a\u0012\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b\u001a\u0012\u0010\u0014\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017\u001a\u0014\u0010\u0018\u001a\u00020\u0015*\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a\u0017\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u001d\u001ac\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u00152\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010$2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010$H\u0007¢\u0006\u0002\u0010&\u001a#\u0010'\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+\u001a\r\u0010,\u001a\u00020-H\u0007¢\u0006\u0002\u0010.\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0001¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0004\"\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0004¨\u0006/²\u0006\n\u00100\u001a\u000201X\u008a\u0084\u0002²\u0006\f\u00102\u001a\u0004\u0018\u000103X\u008a\u0084\u0002"}, d2 = {"LocalOmegaNav", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/navigation/NavHostController;", "getLocalOmegaNav", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "hasHome", "", "goOmegaHome", "", "navigateToOmegaTab", "tab", "", "LocalOmegaSharedScope", "Landroidx/compose/animation/SharedTransitionScope;", "getLocalOmegaSharedScope$annotations", "()V", "getLocalOmegaSharedScope", "LocalOmegaNavScope", "Landroidx/compose/animation/AnimatedVisibilityScope;", "getLocalOmegaNavScope", "omegaShared", "Landroidx/compose/ui/Modifier;", "key", "", "omegaShimmer", "shape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "SkeletonRow", "modifier", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "OmegaEmptyState", ChatSearchUnits.TITLE, ChatSearchUnits.BODY, "action", "secondary", "onSecondary", "Lkotlin/Function0;", "onAction", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaToastHost", "bottomPadding", "Landroidx/compose/ui/unit/Dp;", "OmegaToastHost-rAjV9yQ", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "rememberOmegaHaptics", "Lcom/omegabot/ui/OmegaHaptics;", "(Landroidx/compose/runtime/Composer;I)Lcom/omegabot/ui/OmegaHaptics;", "app_githubDebug", "x", "", "data", "Lcom/omegabot/ui/OmegaToastData;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaNavKt {
    private static final ProvidableCompositionLocal<NavHostController> LocalOmegaNav = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmegaNavKt.LocalOmegaNav$lambda$0();
        }
    });
    private static final ProvidableCompositionLocal<SharedTransitionScope> LocalOmegaSharedScope = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmegaNavKt.LocalOmegaSharedScope$lambda$4();
        }
    });
    private static final ProvidableCompositionLocal<AnimatedVisibilityScope> LocalOmegaNavScope = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmegaNavKt.LocalOmegaNavScope$lambda$5();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaEmptyState$lambda$10(String str, String str2, String str3, Modifier modifier, String str4, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        OmegaEmptyState(str, str2, str3, modifier, str4, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaToastHost_rAjV9yQ$lambda$18(Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m9248OmegaToastHostrAjV9yQ(modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkeletonRow$lambda$8(Modifier modifier, int i, int i2, Composer composer, int i3) {
        SkeletonRow(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getLocalOmegaSharedScope$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavHostController LocalOmegaNav$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<NavHostController> getLocalOmegaNav() {
        return LocalOmegaNav;
    }

    private static final boolean hasHome(NavHostController $this$hasHome) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            $this$hasHome.getBackStackEntry(OmegaRoutes.HOME);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public static final void goOmegaHome(final NavHostController $this$goOmegaHome) {
        Intrinsics.checkNotNullParameter($this$goOmegaHome, "<this>");
        NavDestination currentDestination = $this$goOmegaHome.getCurrentDestination();
        if (Intrinsics.areEqual(currentDestination != null ? currentDestination.getRoute() : null, OmegaRoutes.HOME)) {
            return;
        }
        if (hasHome($this$goOmegaHome)) {
            NavController.popBackStack$default((NavController) $this$goOmegaHome, OmegaRoutes.HOME, false, false, 4, (Object) null);
        } else {
            $this$goOmegaHome.navigate(OmegaRoutes.HOME, new Function1() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaNavKt.goOmegaHome$lambda$3($this$goOmegaHome, (NavOptionsBuilder) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goOmegaHome$lambda$3(NavHostController $this_goOmegaHome, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo($this_goOmegaHome.getGraph().getId(), new Function1() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaNavKt.goOmegaHome$lambda$3$lambda$2((PopUpToBuilder) obj);
            }
        });
        navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goOmegaHome$lambda$3$lambda$2(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    public static final void navigateToOmegaTab(NavHostController $this$navigateToOmegaTab, int tab) {
        Intrinsics.checkNotNullParameter($this$navigateToOmegaTab, "<this>");
        OmegaShellState.INSTANCE.request(tab);
        goOmegaHome($this$navigateToOmegaTab);
    }

    public static final ProvidableCompositionLocal<SharedTransitionScope> getLocalOmegaSharedScope() {
        return LocalOmegaSharedScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedTransitionScope LocalOmegaSharedScope$lambda$4() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnimatedVisibilityScope LocalOmegaNavScope$lambda$5() {
        return null;
    }

    public static final ProvidableCompositionLocal<AnimatedVisibilityScope> getLocalOmegaNavScope() {
        return LocalOmegaNavScope;
    }

    public static final Modifier omegaShared(Modifier $this$omegaShared, final String key) {
        Intrinsics.checkNotNullParameter($this$omegaShared, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return ComposedModifierKt.composed$default($this$omegaShared, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.omegabot.ui.OmegaNavKt.omegaShared.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0081  */
            public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
                boolean z;
                Modifier.Companion companionSharedBounds$default;
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                $composer.startReplaceGroup(1412950600);
                ComposerKt.sourceInformation($composer, "C128@5356L7,129@5396L7,*133@5540L31:OmegaNav.kt#ekthvz");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1412950600, $changed, -1, "com.omegabot.ui.omegaShared.<anonymous> (OmegaNav.kt:128)");
                }
                ProvidableCompositionLocal<SharedTransitionScope> localOmegaSharedScope = OmegaNavKt.getLocalOmegaSharedScope();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(localOmegaSharedScope);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SharedTransitionScope st = (SharedTransitionScope) objConsume;
                ProvidableCompositionLocal<AnimatedVisibilityScope> localOmegaNavScope = OmegaNavKt.getLocalOmegaNavScope();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer.consume(localOmegaNavScope);
                ComposerKt.sourceInformationMarkerEnd($composer);
                AnimatedVisibilityScope av = (AnimatedVisibilityScope) objConsume2;
                $composer.startReplaceGroup(1115014139);
                ComposerKt.sourceInformation($composer, "130@5458L7");
                if (st == null || av == null) {
                    z = true;
                } else {
                    ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
                    ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer.consume(localReduceMotion);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (((Boolean) objConsume3).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                $composer.endReplaceGroup();
                if (z) {
                    companionSharedBounds$default = Modifier.INSTANCE;
                } else {
                    companionSharedBounds$default = SharedTransitionScope.sharedBounds$default(st, Modifier.INSTANCE, st.rememberSharedContentState(key, $composer, 0), av, null, null, null, null, null, false, 0.0f, null, PointerIconCompat.TYPE_GRAB, null);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return companionSharedBounds$default;
            }
        }, 1, null);
    }

    public static final Modifier omegaShimmer(Modifier $this$omegaShimmer, final RoundedCornerShape shape) {
        Intrinsics.checkNotNullParameter($this$omegaShimmer, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return ComposedModifierKt.composed$default($this$omegaShimmer, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.omegabot.ui.OmegaNavKt.omegaShimmer.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
                long jM5229getBlack0d7_KjU;
                int i;
                Object obj;
                float f;
                Modifier modifierBackground$default;
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                $composer.startReplaceGroup(-1631506246);
                ComposerKt.sourceInformation($composer, "C141@5875L7,142@5918L7,148@6205L45,149@6270L111:OmegaNav.kt#ekthvz");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1631506246, $changed, -1, "com.omegabot.ui.omegaShimmer.<anonymous> (OmegaNav.kt:141)");
                }
                ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(localOmegaSkin);
                ComposerKt.sourceInformationMarkerEnd($composer);
                OmegaSkin s = (OmegaSkin) objConsume;
                ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer.consume(localReduceMotion);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean reduce = ((Boolean) objConsume2).booleanValue();
                long jM5240getWhite0d7_KjU = s.getDark() ? Color.INSTANCE.m5240getWhite0d7_KjU() : Color.INSTANCE.m5229getBlack0d7_KjU();
                long base = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f);
                if (s.getDark()) {
                    jM5229getBlack0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                    i = 14;
                    obj = null;
                    f = 0.14f;
                } else {
                    jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                    i = 14;
                    obj = null;
                    f = 0.11f;
                }
                long hi = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
                if (reduce) {
                    modifierBackground$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(composed, shape), base, null, 2, null);
                } else {
                    InfiniteTransition t = InfiniteTransitionKt.rememberInfiniteTransition("shimmer", $composer, 6, 0);
                    State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(t, -1.0f, 2.0f, AnimationSpecKt.m154infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1300, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), "sx", $composer, InfiniteTransition.$stable | 24960 | (InfiniteRepeatableSpec.$stable << 9), 0);
                    Modifier modifierClip = ClipKt.clip(composed, shape);
                    Brush.Companion companion = Brush.INSTANCE;
                    List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(base), Color.m5193boximpl(hi), Color.m5193boximpl(base)});
                    float x$iv = (invoke$lambda$0(stateAnimateFloat) * 600.0f) - 300.0f;
                    long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                    long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                    long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                    float x$iv2 = (invoke$lambda$0(stateAnimateFloat) * 600.0f) + 300.0f;
                    long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                    long v2$iv$iv2 = Float.floatToRawIntBits(0.0f);
                    modifierBackground$default = BackgroundKt.background$default(modifierClip, companion.m5164linearGradientmHitzGk((List<Color>) listListOf, (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : jM4951constructorimpl, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), null, 0.0f, 6, null);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return modifierBackground$default;
            }

            private static final float invoke$lambda$0(State<Float> state) {
                Object thisObj$iv = state.getValue();
                return ((Number) thisObj$iv).floatValue();
            }
        }, 1, null);
    }

    public static /* synthetic */ Modifier omegaShimmer$default(Modifier modifier, RoundedCornerShape roundedCornerShape, int i, Object obj) {
        if ((i & 1) != 0) {
            roundedCornerShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
        }
        return omegaShimmer(modifier, roundedCornerShape);
    }

    public static final void SkeletonRow(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-882598745);
        ComposerKt.sourceInformation($composer2, "C(SkeletonRow)159@6709L481:OmegaNav.kt#ekthvz");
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
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-882598745, $dirty, -1, "com.omegabot.ui.SkeletonRow (OmegaNav.kt:158)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = modifier3;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$SkeletonRow_u24lambda_u247 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 373755903, "C160@6841L65,161@6915L29,162@6953L231:OmegaNav.kt#ekthvz");
            BoxKt.Box(omegaShimmer(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(38)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(19))), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$SkeletonRow_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 428313156, "C163@6995L62,164@7070L29,165@7112L62:OmegaNav.kt#ekthvz");
            BoxKt.Box(omegaShimmer$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.55f), Dp.m7946constructorimpl(14)), null, 1, null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            BoxKt.Box(omegaShimmer$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.85f), Dp.m7946constructorimpl(11)), null, 1, null), $composer2, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavKt.SkeletonRow$lambda$8(modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaEmptyState(final String title, final String body, String action, Modifier modifier, String secondary, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        String str;
        Modifier modifier2;
        String str2;
        Function0<Unit> function2;
        Function0<Unit> function3;
        String action2;
        String secondary2;
        Composer $composer2;
        Modifier modifier3;
        Object obj;
        float f;
        int i2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Composer $composer3 = $composer.startRestartGroup(-93879109);
        ComposerKt.sourceInformation($composer3, "C(OmegaEmptyState)P(6,1!2,5,4)183@7601L7,184@7613L785:OmegaNav.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(body) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            str = action;
        } else if (($changed & 384) == 0) {
            str = action;
            $dirty |= $composer3.changed(str) ? 256 : 128;
        } else {
            str = action;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            str2 = secondary;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            str2 = secondary;
            $dirty |= $composer3.changed(str2) ? 16384 : 8192;
        } else {
            str2 = secondary;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function2 = function0;
        } else if ((196608 & $changed) == 0) {
            function2 = function0;
            $dirty |= $composer3.changedInstance(function2) ? 131072 : 65536;
        } else {
            function2 = function0;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty |= 1572864;
            function3 = function1;
        } else if ((1572864 & $changed) == 0) {
            function3 = function1;
            $dirty |= $composer3.changedInstance(function3) ? 1048576 : 524288;
        } else {
            function3 = function1;
        }
        if (($dirty & 599187) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            action2 = str;
            modifier3 = modifier2;
            secondary2 = str2;
            $composer2 = $composer3;
        } else {
            action2 = i3 != 0 ? null : str;
            Modifier.Companion modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            secondary2 = i5 != 0 ? null : str2;
            Function0<Unit> function4 = i6 != 0 ? null : function2;
            Function0<Unit> function5 = i7 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-93879109, $dirty, -1, "com.omegabot.ui.OmegaEmptyState (OmegaNav.kt:182)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(28));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i9 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1424648530, "C185@7740L16,186@7765L30,187@7804L51,188@7864L29,189@7902L50:OmegaNav.kt#ekthvz");
            OmegaComponentsKt.m9139OmegaFaceKz89ssw(Dp.m7946constructorimpl(44), null, false, $composer3, 6, 6);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer3, 6);
            int $dirty2 = $dirty;
            $composer2 = $composer3;
            modifier3 = modifier4;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getTitle(), $composer3, $dirty2 & 14, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            TextKt.m3225Text4IGK_g(body, (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getBody(), $composer3, ($dirty2 >> 3) & 14, 0, 65530);
            $composer3.startReplaceGroup(1015794323);
            ComposerKt.sourceInformation($composer3, "191@8015L30,192@8058L67");
            if (action2 == null || function5 == null) {
                obj = null;
                f = 0.0f;
                i2 = 1;
            } else {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer3, 6);
                obj = null;
                f = 0.0f;
                i2 = 1;
                OmegaComponentsKt.GradientButton(action2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, function5, $composer3, (($dirty2 >> 6) & 14) | 48 | (($dirty2 >> 6) & 57344), 12);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1015800253);
            ComposerKt.sourceInformation($composer3, "195@8204L29,196@8246L136");
            if (secondary2 != null && function4 != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                TextKt.m3225Text4IGK_g(secondary2, PaddingKt.m837paddingVpY3zN4$default(OmegaMotionKt.pressable$default(Modifier.INSTANCE, false, false, function4, 3, null), f, Dp.m7946constructorimpl(10), i2, obj), s.m9377getAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, ($dirty2 >> 12) & 14, 0, 65528);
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
            function2 = function4;
            function3 = function5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str3 = action2;
            final Modifier modifier5 = modifier3;
            final String str4 = secondary2;
            final Function0<Unit> function6 = function2;
            final Function0<Unit> function7 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return OmegaNavKt.OmegaEmptyState$lambda$10(title, body, str3, modifier5, str4, function6, function7, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: OmegaToastHost-rAjV9yQ, reason: not valid java name */
    public static final void m9248OmegaToastHostrAjV9yQ(Modifier modifier, float bottomPadding, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        final float bottomPadding2;
        Function0<ComposeUiNode> function0;
        String str;
        Object it$iv;
        EnterTransition enterTransitionPlus;
        ExitTransition exitTransitionPlus;
        Composer $composer2 = $composer.startRestartGroup(1514844636);
        ComposerKt.sourceInformation($composer2, "C(OmegaToastHost)P(1,0:c#ui.unit.Dp)243@10095L16,244@10147L7,245@10192L7,246@10227L7,247@10264L164,247@10239L189,252@10433L2108:OmegaNav.kt#ekthvz");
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
            bottomPadding2 = bottomPadding;
        } else if (($changed & 48) == 0) {
            bottomPadding2 = bottomPadding;
            $dirty |= $composer2.changed(bottomPadding2) ? 32 : 16;
        } else {
            bottomPadding2 = bottomPadding;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            float bottomPadding3 = i3 != 0 ? Dp.m7946constructorimpl(84) : bottomPadding2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1514844636, $dirty, -1, "com.omegabot.ui.OmegaToastHost (OmegaNav.kt:242)");
            }
            State data$delegate = SnapshotStateKt.collectAsState(OmegaToast.INSTANCE.getCurrent(), null, $composer2, 0, 1);
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean reduce = ((Boolean) objConsume).booleanValue();
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            HapticFeedback haptic = (HapticFeedback) objConsume2;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume3;
            OmegaToastData omegaToastDataOmegaToastHost_rAjV9yQ$lambda$11 = OmegaToastHost_rAjV9yQ$lambda$11(data$delegate);
            Long lValueOf = omegaToastDataOmegaToastHost_rAjV9yQ$lambda$11 != null ? Long.valueOf(omegaToastDataOmegaToastHost_rAjV9yQ$lambda$11.getId()) : null;
            $composer2.startReplaceGroup(-881919855);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaNav.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(data$delegate);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new OmegaNavKt$OmegaToastHost$1$1(data$delegate, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer2, 0);
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null)), 0.0f, 0.0f, 0.0f, bottomPadding3, 7, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getBottomCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier4 = modifier3;
            float bottomPadding4 = bottomPadding3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1651106102, "C257@10894L1641,253@10570L1965:OmegaNav.kt#ekthvz");
            boolean z = OmegaToastHost_rAjV9yQ$lambda$11(data$delegate) != null;
            $composer2.startReplaceGroup(223833761);
            ComposerKt.sourceInformation($composer2, "255@10746L6");
            if (reduce) {
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(0, 0, null, 6, null), 0.0f, 2, null);
                str = "CC(remember):OmegaNav.kt#9igjgp";
            } else {
                SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.72f, 500.0f, null, 4, null);
                $composer2.startReplaceGroup(223836850);
                str = "CC(remember):OmegaNav.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(OmegaNavKt.OmegaToastHost_rAjV9yQ$lambda$17$lambda$14$lambda$13(((Integer) obj).intValue()));
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                } else {
                    it$iv = it$iv3;
                }
                $composer2.endReplaceGroup();
                enterTransitionPlus = EnterExitTransitionKt.slideInVertically(springSpecSpring$default, (Function1) it$iv).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(223838158);
            ComposerKt.sourceInformation($composer2, "256@10850L10");
            if (reduce) {
                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(0, 0, null, 6, null), 0.0f, 2, null);
            } else {
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(LaunchApp.MAX_WAIT_S, 0, null, 6, null);
                $composer2.startReplaceGroup(223840182);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(OmegaNavKt.OmegaToastHost_rAjV9yQ$lambda$17$lambda$16$lambda$15(((Integer) obj).intValue()));
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv4 = value$iv3;
                }
                $composer2.endReplaceGroup();
                exitTransitionPlus = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default, (Function1) it$iv4).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(LaunchApp.MAX_WAIT_S, 0, null, 6, null), 0.0f, 2, null));
            }
            ExitTransition exitTransition = exitTransitionPlus;
            $composer2.endReplaceGroup();
            AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, enterTransitionPlus, exitTransition, (String) null, ComposableLambdaKt.rememberComposableLambda(-993091010, true, new OmegaNavKt$OmegaToastHost$2$3(s, data$delegate, haptic), $composer2, 54), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            bottomPadding2 = bottomPadding4;
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaNavKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaNavKt.OmegaToastHost_rAjV9yQ$lambda$18(modifier2, bottomPadding2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaToastData OmegaToastHost_rAjV9yQ$lambda$11(State<OmegaToastData> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaToastData) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaToastHost_rAjV9yQ$lambda$17$lambda$14$lambda$13(int it) {
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaToastHost_rAjV9yQ$lambda$17$lambda$16$lambda$15(int it) {
        return it / 2;
    }

    public static final OmegaHaptics rememberOmegaHaptics(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1165859358);
        ComposerKt.sourceInformation($composer, "C(rememberOmegaHaptics)298@13016L7,299@13035L31:OmegaNav.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1165859358, $changed, -1, "com.omegabot.ui.rememberOmegaHaptics (OmegaNav.kt:297)");
        }
        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localHapticFeedback);
        ComposerKt.sourceInformationMarkerEnd($composer);
        HapticFeedback h = (HapticFeedback) objConsume;
        $composer.startReplaceGroup(1053103046);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaNav.kt#9igjgp");
        boolean invalid$iv = $composer.changed(h);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new OmegaHaptics(h);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        OmegaHaptics omegaHaptics = (OmegaHaptics) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return omegaHaptics;
    }
}
