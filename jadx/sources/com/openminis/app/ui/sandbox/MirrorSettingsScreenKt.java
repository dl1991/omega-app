package com.openminis.app.ui.sandbox;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ListItemColors;
import androidx.compose.material3.ListItemDefaults;
import androidx.compose.material3.ListItemKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.mibot.cap.phone.a11y.WheelDriver;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.theme.ThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\n\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\fH\u0002\u001a\u001f\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a=\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010!¨\u0006\""}, d2 = {"MirrorsSectionView", "", "onNavigate", "Lkotlin/Function1;", "Lcom/openminis/app/ui/sandbox/MirrorCategory;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "MirrorCategoryRow", "category", "onClick", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/sandbox/MirrorCategory;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "widthIfShort", "Landroidx/compose/ui/Modifier;", "CircleIconBadge", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "CircleIconBadge-RPmYEkk", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLandroidx/compose/runtime/Composer;I)V", "LatencyBadge", "ms", "", "(ILandroidx/compose/runtime/Composer;I)V", "MirrorCategoryDetailScreen", "onBack", "MirrorRow", "mirror", "Lcom/openminis/app/ui/sandbox/MirrorEntry;", "latencyMs", "failed", "", "isSelected", "(Lcom/openminis/app/ui/sandbox/MirrorEntry;Ljava/lang/Integer;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class MirrorSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircleIconBadge_RPmYEkk$lambda$10(ImageVector imageVector, long j, int i, Composer composer, int i2) {
        m151CircleIconBadgeRPmYEkk(imageVector, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircleIconBadge_RPmYEkk$lambda$8(ImageVector imageVector, long j, int i, Composer composer, int i2) {
        m151CircleIconBadgeRPmYEkk(imageVector, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LatencyBadge$lambda$12(int i, int i2, Composer composer, int i3) {
        LatencyBadge(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorCategoryDetailScreen$lambda$13(MirrorCategory mirrorCategory, Function0 function0, int i, Composer composer, int i2) {
        MirrorCategoryDetailScreen(mirrorCategory, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorCategoryRow$lambda$7(MirrorCategory mirrorCategory, Function0 function0, int i, Composer composer, int i2) {
        MirrorCategoryRow(mirrorCategory, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorRow$lambda$18(MirrorEntry mirrorEntry, Integer num, boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        MirrorRow(mirrorEntry, num, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorsSectionView$lambda$6(Function1 function1, int i, Composer composer, int i2) {
        MirrorsSectionView(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MirrorsSectionView(final Function1<? super MirrorCategory, Unit> function1, Composer $composer, final int $changed) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(function1, "onNavigate");
        Composer $composer2 = $composer.startRestartGroup(2061870188);
        ComposerKt.sourceInformation($composer2, "C(MirrorsSectionView)498@20130L7,510@20641L27,504@20269L133,503@20233L442,*523@20977L61,524@21096L24,524@21047L74:MirrorSettingsScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2061870188, $dirty2, -1, "com.openminis.app.ui.sandbox.MirrorsSectionView (MirrorSettingsScreen.kt:497)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            MirrorSpeedTestViewModel.INSTANCE.ensureLoaded(context);
            final MirrorSpeedTestViewModel vm = MirrorSpeedTestViewModel.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean z2 = !vm.isTesting();
            $composer2.startReplaceGroup(666767420);
            ComposerKt.sourceInformation($composer2, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(vm) | $composer2.changedInstance(context);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return MirrorSettingsScreenKt.MirrorsSectionView$lambda$1$lambda$0(vm, context);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            ListItemKt.ListItem-HXNGIdc(ComposableLambdaKt.rememberComposableLambda(918518218, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorsSectionView.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    int i;
                    ComposerKt.sourceInformation($composer3, "C504@20271L129:MirrorSettingsScreen.kt#ov3rmr");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(918518218, $changed2, -1, "com.openminis.app.ui.sandbox.MirrorsSectionView.<anonymous> (MirrorSettingsScreen.kt:504)");
                    }
                    if (vm.isTesting()) {
                        $composer3.startReplaceGroup(-2112869006);
                        ComposerKt.sourceInformation($composer3, "504@20294L50");
                        i = R.string.mirror_test_speed_testing;
                    } else {
                        $composer3.startReplaceGroup(-2112867215);
                        ComposerKt.sourceInformation($composer3, "504@20350L49");
                        i = R.string.mirror_detect_fast_label;
                    }
                    String strStringResource = StringResources_androidKt.stringResource(i, $composer3, 0);
                    $composer3.endReplaceGroup();
                    TextKt.Text--4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, z2, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 14, (Object) null), (Function2) null, (Function2) null, ComposableSingletons$MirrorSettingsScreenKt.INSTANCE.m85getLambda1$app_githubDebug(), (Function2) null, (ListItemColors) null, 0.0f, 0.0f, $composer2, 24582, 492);
            $composer2.startReplaceGroup(666768912);
            ComposerKt.sourceInformation($composer2, "515@20757L19,514@20709L205");
            if (vm.isTesting()) {
                $composer2.startReplaceGroup(666771124);
                ComposerKt.sourceInformation($composer2, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changedInstance(vm);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return Float.valueOf(vm.getTestProgress());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                z = true;
                str = "CC(remember):MirrorSettingsScreen.kt#9igjgp";
                ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv2, PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(4)), 0L, 0L, 0, 0.0f, (Function1) null, $composer2, 48, 124);
            } else {
                str = "CC(remember):MirrorSettingsScreen.kt#9igjgp";
                z = true;
            }
            $composer2.endReplaceGroup();
            for (final MirrorCategory category : MirrorCategory.getEntries()) {
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(56), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 0L, $composer2, 6, 6);
                $composer2.startReplaceGroup(666781977);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv3 = (($dirty2 & 14) == 4 ? z : false) | $composer2.changed(category);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return MirrorSettingsScreenKt.MirrorsSectionView$lambda$5$lambda$4(function1, category);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                MirrorCategoryRow(category, (Function0) it$iv3, $composer2, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return MirrorSettingsScreenKt.MirrorsSectionView$lambda$6(function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorsSectionView$lambda$1$lambda$0(MirrorSpeedTestViewModel $vm, Context $context) {
        $vm.runAllTests($context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MirrorsSectionView$lambda$5$lambda$4(Function1 $onNavigate, MirrorCategory $category) {
        $onNavigate.invoke($category);
        return Unit.INSTANCE;
    }

    private static final void MirrorCategoryRow(final MirrorCategory category, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-858136065);
        ComposerKt.sourceInformation($composer3, "C(MirrorCategoryRow)536@21432L30,537@21489L88,540@21605L1014,535@21396L1303:MirrorSettingsScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(category) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858136065, $dirty2, -1, "com.openminis.app.ui.sandbox.MirrorCategoryRow (MirrorSettingsScreen.kt:529)");
            }
            MirrorSpeedTestViewModel vm = MirrorSpeedTestViewModel.INSTANCE;
            final MirrorEntry selected = vm.selectedMirror(category);
            final boolean active = vm.isActive(category);
            final MirrorTestResult fastest = vm.fastestResult(category);
            $composer2 = $composer3;
            ListItemKt.ListItem-HXNGIdc(ComposableLambdaKt.rememberComposableLambda(-420742435, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorCategoryRow.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C536@21434L26:MirrorSettingsScreen.kt#ov3rmr");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-420742435, $changed2, -1, "com.openminis.app.ui.sandbox.MirrorCategoryRow.<anonymous> (MirrorSettingsScreen.kt:536)");
                    }
                    TextKt.Text--4IGK_g(category.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1978120929, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorCategoryRow.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C538@21503L64:MirrorSettingsScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1978120929, $changed2, -1, "com.openminis.app.ui.sandbox.MirrorCategoryRow.<anonymous> (MirrorSettingsScreen.kt:538)");
                        }
                        MirrorSettingsScreenKt.m151CircleIconBadgeRPmYEkk(category.getIcon(), category.m147getIconColor0d7_KjU(), $composer4, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1504094946, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorCategoryRow.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer4, "C541@21619L990:MirrorSettingsScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1504094946, $changed2, -1, "com.openminis.app.ui.sandbox.MirrorCategoryRow.<anonymous> (MirrorSettingsScreen.kt:541)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        boolean z = active;
                        MirrorEntry mirrorEntry = selected;
                        MirrorTestResult mirrorTestResult = fastest;
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer4.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i2 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -145397111, "C560@22529L11,557@22369L226:MirrorSettingsScreen.kt#ov3rmr");
                        $composer4.startReplaceGroup(-558879970);
                        ComposerKt.sourceInformation($composer4, "545@21841L10,546@21909L11,543@21743L373,551@22137L28");
                        if (z && mirrorEntry != null) {
                            TextKt.Text--4IGK_g(mirrorEntry.getName(), MirrorSettingsScreenKt.widthIfShort(Modifier.Companion), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 3120, 55288);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer4, 6);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(-558863960);
                        ComposerKt.sourceInformation($composer4, "554@22254L31,555@22306L28");
                        if ((mirrorTestResult != null ? mirrorTestResult.getLatencyMs() : null) != null) {
                            MirrorSettingsScreenKt.LatencyBadge(mirrorTestResult.getLatencyMs().intValue(), $composer4, 0);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer4, 6);
                        }
                        $composer4.endReplaceGroup();
                        IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer4, 48, 4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), (ListItemColors) null, 0.0f, 0.0f, $composer2, 221190, 460);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return MirrorSettingsScreenKt.MirrorCategoryRow$lambda$7(category, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier widthIfShort(Modifier $this$widthIfShort) {
        return $this$widthIfShort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x022f  */
    /* JADX INFO: renamed from: CircleIconBadge-RPmYEkk, reason: not valid java name */
    public static final void m151CircleIconBadgeRPmYEkk(final ImageVector icon, final long tint, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1872869752);
        ComposerKt.sourceInformation($composer2, "C(CircleIconBadge)P(!,1:c#ui.graphics.Color)577@23063L336:MirrorSettingsScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1872869752, $dirty2, -1, "com.openminis.app.ui.sandbox.CircleIconBadge (MirrorSettingsScreen.kt:571)");
            }
            $composer2.startReplaceGroup(-1762674950);
            ComposerKt.sourceInformation($composer2, "573@22967L7,574@23017L20");
            CompositionLocal this_$iv = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (((Boolean) objConsume).booleanValue()) {
                MibotUiKt.IconChip-7njIho0(icon, tint, 0.0f, false, 0.0f, $composer2, ($dirty2 & 14) | ($dirty2 & 112), 28);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return MirrorSettingsScreenKt.CircleIconBadge_RPmYEkk$lambda$8(icon, tint, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), RoundedCornerShapeKt.getCircleShape()), tint, (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2027823424, "C584@23244L149:MirrorSettingsScreen.kt#ov3rmr");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), Color.Companion.getWhite-0d7_KjU(), $composer2, ($dirty2 & 14) | 3504, 0);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2027823424, "C584@23244L149:MirrorSettingsScreen.kt#ov3rmr");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), Color.Companion.getWhite-0d7_KjU(), $composer2, ($dirty2 & 14) | 3504, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return MirrorSettingsScreenKt.CircleIconBadge_RPmYEkk$lambda$10(icon, tint, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LatencyBadge(final int ms, Composer $composer, final int $changed) {
        long color;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(282083943);
        ComposerKt.sourceInformation($composer2, "C(LatencyBadge)600@23636L378:MirrorSettingsScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(ms) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(282083943, $dirty, -1, "com.openminis.app.ui.sandbox.LatencyBadge (MirrorSettingsScreen.kt:594)");
            }
            if (ms < 200) {
                color = OmegaTokens.INSTANCE.getOk-0d7_KjU();
            } else {
                color = ms < 500 ? OmegaTokens.INSTANCE.getWarn-0d7_KjU() : OmegaTokens.INSTANCE.getBad-0d7_KjU();
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Color.copy-wmQWz5c$default(color, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Box = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Box & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -890040149, "C608@23909L10,606@23839L169:MirrorSettingsScreen.kt#ov3rmr");
            TextKt.Text--4IGK_g(ms + "ms", (Modifier) null, color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return MirrorSettingsScreenKt.LatencyBadge$lambda$12(ms, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MirrorCategoryDetailScreen(final MirrorCategory category, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(884748408);
        ComposerKt.sourceInformation($composer3, "C(MirrorCategoryDetailScreen)620@24191L7,623@24304L24,629@24479L374,639@24861L5133,628@24452L5542:MirrorSettingsScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(category) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(884748408, $dirty2, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen (MirrorSettingsScreen.kt:619)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            MirrorSpeedTestViewModel.INSTANCE.ensureLoaded(context);
            MirrorSpeedTestViewModel vm = MirrorSpeedTestViewModel.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            List listEmptyList = (List) vm.getResults().get(category);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List sortedResults = listEmptyList;
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2033586124, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorCategoryDetailScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C631@24546L30,632@24611L217,630@24509L334:MirrorSettingsScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2033586124, $changed2, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous> (MirrorSettingsScreen.kt:630)");
                        }
                        final MirrorCategory mirrorCategory = category;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-495717524, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorCategoryDetailScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C631@24548L26:MirrorSettingsScreen.kt#ov3rmr");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-495717524, $changed3, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous>.<anonymous> (MirrorSettingsScreen.kt:631)");
                                }
                                TextKt.Text--4IGK_g(mirrorCategory.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function1 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2RememberComposableLambda, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(661814766, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt.MirrorCategoryDetailScreen.1.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C633@24633L177:MirrorSettingsScreen.kt#ov3rmr");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(661814766, $changed3, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous>.<anonymous> (MirrorSettingsScreen.kt:633)");
                                    }
                                    IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$MirrorSettingsScreenKt.INSTANCE.m86getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), (Function3) null, 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer4, 390, 250);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1570066377, true, new AnonymousClass2(vm, category, sortedResults, MirrorCatalog.INSTANCE.mirrors(category), scope, context), $composer3, 54), $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return MirrorSettingsScreenKt.MirrorCategoryDetailScreen$lambda$13(category, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: MirrorSettingsScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ List<MirrorEntry> $allForCategory;
        final /* synthetic */ MirrorCategory $category;
        final /* synthetic */ Context $context;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ List<MirrorTestResult> $sortedResults;
        final /* synthetic */ MirrorSpeedTestViewModel $vm;

        AnonymousClass2(MirrorSpeedTestViewModel mirrorSpeedTestViewModel, MirrorCategory mirrorCategory, List<MirrorTestResult> list, List<MirrorEntry> list2, CoroutineScope coroutineScope, Context context) {
            this.$vm = mirrorSpeedTestViewModel;
            this.$category = mirrorCategory;
            this.$sortedResults = list;
            this.$allForCategory = list2;
            this.$scope = coroutineScope;
            this.$context = context;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C644@25019L21,640@24882L5106:MirrorSettingsScreen.kt#ov3rmr");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1570066377, $dirty, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous> (MirrorSettingsScreen.kt:640)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            final MirrorSpeedTestViewModel mirrorSpeedTestViewModel = this.$vm;
            final MirrorCategory mirrorCategory = this.$category;
            List<MirrorTestResult> list = this.$sortedResults;
            List<MirrorEntry> list2 = this.$allForCategory;
            final CoroutineScope coroutineScope = this.$scope;
            final Context context = this.$context;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int $changed2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 698091768, "C648@25135L47,649@25222L10,650@25283L11,647@25106L293,658@25659L355,656@25520L509,669@26043L61,698@27268L19,701@27509L10,702@27570L11,699@27300L386,735@29022L19,743@29517L94,737@29098L132,736@29054L572,756@29948L30:MirrorSettingsScreen.kt#ov3rmr");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mirror_current_section, $composer, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 48, 0, 65528);
            final MirrorEntry selected = mirrorSpeedTestViewModel.selectedMirror(mirrorCategory);
            boolean useCustomEnabled = selected != null;
            ListItemKt.ListItem-HXNGIdc(ComposableSingletons$MirrorSettingsScreenKt.INSTANCE.m87getLambda3$app_githubDebug(), (Modifier) null, (Function2) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1160527010, true, new MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$1(mirrorSpeedTestViewModel, mirrorCategory, context, useCustomEnabled), $composer, 54), (ListItemColors) null, 0.0f, 0.0f, $composer, 196614, 478);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 0L, $composer, 6, 6);
            if (!mirrorSpeedTestViewModel.isActive(mirrorCategory) || selected == null) {
                $composer.startReplaceGroup(699717345);
                ComposerKt.sourceInformation($composer, "692@27121L11,691@27059L113,689@26905L286");
                ListItemKt.ListItem-HXNGIdc(ComposableSingletons$MirrorSettingsScreenKt.INSTANCE.m88getLambda4$app_githubDebug(), (Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, ListItemDefaults.INSTANCE.colors-J08w3-E(0L, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, ListItemDefaults.$stable << 27, 509), 0.0f, 0.0f, $composer, 6, 446);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(699012498);
                ComposerKt.sourceInformation($composer, "672@26230L195,678@26467L381,671@26182L685");
                ListItemKt.ListItem-HXNGIdc(ComposableLambdaKt.rememberComposableLambda(-1253734920, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed3) {
                        ComposerKt.sourceInformation($composer2, "C675@26355L10,673@26256L147:MirrorSettingsScreen.kt#ov3rmr");
                        if (($changed3 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1253734920, $changed3, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous>.<anonymous>.<anonymous> (MirrorSettingsScreen.kt:673)");
                            }
                            TextKt.Text--4IGK_g(selected.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Modifier) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(631065275, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed3) {
                        ComposerKt.sourceInformation($composer2, "C681@26595L10,682@26667L11,679@26493L333:MirrorSettingsScreen.kt#ov3rmr");
                        if (($changed3 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(631065275, $changed3, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous>.<anonymous>.<anonymous> (MirrorSettingsScreen.kt:679)");
                            }
                            TextKt.Text--4IGK_g(selected.getBaseURL(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 3120, 55290);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Function2) null, (Function2) null, (ListItemColors) null, 0.0f, 0.0f, $composer, 3078, 502);
                $composer.endReplaceGroup();
            }
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
            if (list.isEmpty()) {
                $composer.startReplaceGroup(1962248978);
                ComposerKt.sourceInformation($composer, "700@27358L47");
                i2 = R.string.mirror_mirrors_section;
                i = 0;
            } else {
                i = 0;
                $composer.startReplaceGroup(1962250685);
                ComposerKt.sourceInformation($composer, "700@27411L58");
                i2 = R.string.mirror_speed_test_results_section;
            }
            String strStringResource = StringResources_androidKt.stringResource(i2, $composer, i);
            $composer.endReplaceGroup();
            TextKt.Text--4IGK_g(strStringResource, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 48, 0, 65528);
            if (list.isEmpty()) {
                $composer.startReplaceGroup(700561165);
                ComposerKt.sourceInformation($composer, "*713@28065L36,708@27816L308");
                List<MirrorEntry> $this$forEachIndexed$iv = list2;
                int $i$f$forEachIndexed = 0;
                int index = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = index + 1;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    MirrorEntry selected2 = selected;
                    final MirrorEntry mirror = (MirrorEntry) item$iv;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    boolean zAreEqual = Intrinsics.areEqual(mirrorSpeedTestViewModel.getSelectedMirrorId().get(mirrorCategory), mirror.getId());
                    $composer.startReplaceGroup(1761249510);
                    ComposerKt.sourceInformation($composer, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(mirrorSpeedTestViewModel) | $composer.changedInstance(context) | $composer.changed(mirror);
                    int $changed3 = $changed2;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return MirrorSettingsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$2$lambda$1$lambda$0(mirrorSpeedTestViewModel, context, mirror);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MirrorSettingsScreenKt.MirrorRow(mirror, null, false, zAreEqual, (Function0) it$iv, $composer, 432);
                    $composer.startReplaceGroup(1962274261);
                    ComposerKt.sourceInformation($composer, "716@28208L61");
                    if (index < list2.size() - 1) {
                        DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 0L, $composer, 6, 6);
                    }
                    $composer.endReplaceGroup();
                    index = index$iv;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    selected = selected2;
                    $changed2 = $changed3;
                }
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(701157915);
                ComposerKt.sourceInformation($composer, "*726@28709L43,721@28415L360");
                List<MirrorTestResult> $this$forEachIndexed$iv3 = list;
                int $i$f$forEachIndexed3 = 0;
                int index2 = 0;
                Iterator it = $this$forEachIndexed$iv3.iterator();
                while (it.hasNext()) {
                    Object item$iv2 = it.next();
                    int index$iv2 = index2 + 1;
                    if (index2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterable $this$forEachIndexed$iv4 = $this$forEachIndexed$iv3;
                    final MirrorTestResult result = (MirrorTestResult) item$iv2;
                    MirrorEntry mirror2 = result.getMirror();
                    Integer latencyMs = result.getLatencyMs();
                    boolean z = result.getLatencyMs() == null;
                    int $i$f$forEachIndexed4 = $i$f$forEachIndexed3;
                    Iterator it2 = it;
                    boolean zAreEqual2 = Intrinsics.areEqual(mirrorSpeedTestViewModel.getSelectedMirrorId().get(mirrorCategory), result.getMirror().getId());
                    $composer.startReplaceGroup(1761270125);
                    ComposerKt.sourceInformation($composer, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(mirrorSpeedTestViewModel) | $composer.changedInstance(context) | $composer.changed(result);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return MirrorSettingsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$5$lambda$4$lambda$3(mirrorSpeedTestViewModel, context, result);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MirrorSettingsScreenKt.MirrorRow(mirror2, latencyMs, z, zAreEqual2, (Function0) it$iv2, $composer, 0);
                    $composer.startReplaceGroup(1962295092);
                    ComposerKt.sourceInformation($composer, "729@28858L61");
                    if (index2 < list.size() - 1) {
                        DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, 0L, $composer, 6, 6);
                    }
                    $composer.endReplaceGroup();
                    index2 = index$iv2;
                    $this$forEachIndexed$iv3 = $this$forEachIndexed$iv4;
                    $i$f$forEachIndexed3 = $i$f$forEachIndexed4;
                    it = it2;
                }
                $composer.endReplaceGroup();
            }
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean z2 = !mirrorSpeedTestViewModel.isTesting();
            $composer.startReplaceGroup(1962318113);
            ComposerKt.sourceInformation($composer, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(mirrorSpeedTestViewModel) | $composer.changedInstance(context) | $composer.changed(mirrorCategory);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return MirrorSettingsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$7$lambda$6(coroutineScope, mirrorSpeedTestViewModel, context, mirrorCategory);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            ListItemKt.ListItem-HXNGIdc(ComposableLambdaKt.rememberComposableLambda(-1269791788, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$7
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed4) {
                    int i4;
                    ComposerKt.sourceInformation($composer2, "C737@29100L128:MirrorSettingsScreen.kt#ov3rmr");
                    if (($changed4 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1269791788, $changed4, -1, "com.openminis.app.ui.sandbox.MirrorCategoryDetailScreen.<anonymous>.<anonymous>.<anonymous> (MirrorSettingsScreen.kt:737)");
                    }
                    if (mirrorSpeedTestViewModel.isTesting()) {
                        $composer2.startReplaceGroup(1761283380);
                        ComposerKt.sourceInformation($composer2, "737@29123L50");
                        i4 = R.string.mirror_test_speed_testing;
                    } else {
                        $composer2.startReplaceGroup(1761285170);
                        ComposerKt.sourceInformation($composer2, "737@29179L48");
                        i4 = R.string.mirror_test_speed_label;
                    }
                    String strStringResource2 = StringResources_androidKt.stringResource(i4, $composer2, 0);
                    $composer2.endReplaceGroup();
                    TextKt.Text--4IGK_g(strStringResource2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, z2, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv3, 14, (Object) null), (Function2) null, (Function2) null, ComposableSingletons$MirrorSettingsScreenKt.INSTANCE.m89getLambda5$app_githubDebug(), (Function2) null, (ListItemColors) null, 0.0f, 0.0f, $composer, 24582, 492);
            $composer.startReplaceGroup(1962322218);
            ComposerKt.sourceInformation($composer, "749@29731L19,748@29675L245");
            if (mirrorSpeedTestViewModel.isTesting()) {
                $composer.startReplaceGroup(1962324886);
                ComposerKt.sourceInformation($composer, "CC(remember):MirrorSettingsScreen.kt#9igjgp");
                boolean invalid$iv4 = $composer.changedInstance(mirrorSpeedTestViewModel);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return Float.valueOf(mirrorSpeedTestViewModel.getTestProgress());
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv4, PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(4)), 0L, 0L, 0, 0.0f, (Function1) null, $composer, 48, 124);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer, 6);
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
        public static final Unit invoke$lambda$10$lambda$2$lambda$1$lambda$0(MirrorSpeedTestViewModel $vm, Context $context, MirrorEntry $mirror) {
            $vm.selectMirror($context, $mirror);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$5$lambda$4$lambda$3(MirrorSpeedTestViewModel $vm, Context $context, MirrorTestResult $result) {
            $vm.selectMirror($context, $result.getMirror());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$7$lambda$6(CoroutineScope $scope, MirrorSpeedTestViewModel $vm, Context $context, MirrorCategory $category) {
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new MirrorSettingsScreenKt$MirrorCategoryDetailScreen$2$1$6$1$1($vm, $context, $category, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MirrorRow(final MirrorEntry mirror, final Integer latencyMs, final boolean failed, final boolean isSelected, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        long j;
        Composer $composer2;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $composer3 = $composer.startRestartGroup(-964669726);
        ComposerKt.sourceInformation($composer3, "C(MirrorRow)P(3,2)769@30158L2471:MirrorSettingsScreen.kt#ov3rmr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(mirror) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(latencyMs) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(failed) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(isSelected) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-964669726, $dirty2, -1, "com.openminis.app.ui.sandbox.MirrorRow (MirrorSettingsScreen.kt:768)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$MirrorRow_u24lambda_u2417 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -159678498, "C776@30393L348,783@30750L29,784@30788L1503:MirrorSettingsScreen.kt#ov3rmr");
            Icons.Filled filled = Icons.Filled.INSTANCE;
            ImageVector checkCircle = isSelected ? CheckCircleKt.getCheckCircle(filled) : RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
            if (isSelected) {
                $composer3.startReplaceGroup(410495222);
                ComposerKt.sourceInformation($composer3, "779@30580L11");
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer3.endReplaceGroup();
                j = j2;
            } else {
                $composer3.startReplaceGroup(410497633);
                ComposerKt.sourceInformation($composer3, "780@30638L11");
                long j3 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer3.endReplaceGroup();
                j = j3;
            }
            IconKt.Icon-ww6aTOc(checkCircle, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), j, $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$MirrorRow_u24lambda_u2417, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            $composer2 = $composer3;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1889797269, "C785@30841L1168,811@32098L10,812@32158L11,809@32022L259:MirrorSettingsScreen.kt#ov3rmr");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2082634650, "C786@30951L10,786@30911L62,802@31736L28,805@31864L10,806@31929L11,803@31781L214:MirrorSettingsScreen.kt#ov3rmr");
            TextKt.Text--4IGK_g(mirror.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65534);
            $composer3.startReplaceGroup(-1872478714);
            ComposerKt.sourceInformation($composer3, "788@31035L28,792@31247L11,789@31084L617");
            if (mirror.isOfficial()) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(5), Dp.constructor-impl(1));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1895493197, "C796@31453L46,797@31551L10,798@31624L11,795@31419L260:MirrorSettingsScreen.kt#ov3rmr");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mirror_official_badge, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            TextKt.Text--4IGK_g(mirror.getRegion(), (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.Text--4IGK_g(mirror.getBaseURL(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (latencyMs != null) {
                $composer3.startReplaceGroup(-157831612);
                ComposerKt.sourceInformation($composer3, "818@32337L23");
                LatencyBadge(latencyMs.intValue(), $composer3, ($dirty2 >> 3) & 14);
                $composer3.endReplaceGroup();
            } else if (failed) {
                $composer3.startReplaceGroup(-157761304);
                ComposerKt.sourceInformation($composer3, "821@32424L45,822@32509L10,823@32570L11,820@32402L211");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.mirror_timeout_label, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-157535469);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.MirrorSettingsScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return MirrorSettingsScreenKt.MirrorRow$lambda$18(mirror, latencyMs, failed, isSelected, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
