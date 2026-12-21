package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.mibot.MikaHost;
import com.mibot.core.access.AppAccessState;
import com.mibot.settings.AppAccessStore;
import com.omegabot.core.OmegaControl;
import com.omegabot.diag.OmegaDiagLog;
import com.openminis.app.MinisApp;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.module.ModuleManifest;
import com.openminis.app.mibot.module.ModuleRegistry;
import com.openminis.app.mibot.settings.MibotSettingsActions;
import com.openminis.app.offload.ShizukuManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a!\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0011\u001aU\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u0019H\u0007¢\u0006\u0002\u0010\u001a\u001a\u001b\u0010\u001b\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0002\u0010\u001c¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020 X\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010'X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020'X\u008a\u0084\u0002²\u0006\u0012\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,X\u008a\u0084\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002"}, d2 = {"rememberPhoneControlStatus", "Lcom/omegabot/ui/PhoneControlStatus;", "(Landroidx/compose/runtime/Composer;I)Lcom/omegabot/ui/PhoneControlStatus;", "PhoneControlCard", "", "nav", "Landroidx/navigation/NavController;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/navigation/NavController;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FixChip", "text", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaOnboardingScreen", "(Landroidx/navigation/NavController;Landroidx/compose/runtime/Composer;I)V", "OmegaSettingsScreen", "a", "Lcom/openminis/app/mibot/settings/MibotSettingsActions;", "onBack", "onControl", "onMagpie", "onRoute", "Lkotlin/Function1;", "(Lcom/openminis/app/mibot/settings/MibotSettingsActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "OmegaAppAccessScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "st", "hs", "Lcom/omegabot/ui/OmegaHelperLauncher$State;", "shizuku", "Lcom/openminis/app/offload/ShizukuManager$Snapshot;", "hasProvider", "", "helperState", "expandedStep", "", "progress", "", "autonomy", "apps", "", "Lcom/omegabot/ui/LaunchableApp;", "state", "Lcom/mibot/core/access/AppAccessState;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaSetupScreensKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FixChip$lambda$3(String str, Function0 function0, int i, Composer composer, int i2) {
        FixChip(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAppAccessScreen$lambda$68(Function0 function0, int i, Composer composer, int i2) {
        OmegaAppAccessScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAppAccessScreen$lambda$76(Function0 function0, int i, Composer composer, int i2) {
        OmegaAppAccessScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$36(NavController navController, int i, Composer composer, int i2) {
        OmegaOnboardingScreen(navController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSettingsScreen$lambda$61(MibotSettingsActions mibotSettingsActions, Function0 function0, Function0 function1, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        OmegaSettingsScreen(mibotSettingsActions, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneControlCard$lambda$2(NavController navController, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PhoneControlCard(navController, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final PhoneControlStatus rememberPhoneControlStatus(Composer $composer, int $changed) {
        $composer.startReplaceGroup(270955915);
        ComposerKt.sourceInformation($composer, "C(rememberPhoneControlStatus)119@5380L7,120@5504L145,120@5402L247:OmegaSetupScreens.kt#ekthvz");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(270955915, $changed, -1, "com.omegabot.ui.rememberPhoneControlStatus (OmegaSetupScreens.kt:118)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context ctx = (Context) objConsume;
        PhoneControlStatus phoneControlStatus = new PhoneControlStatus(false, false, false, false);
        $composer.startReplaceGroup(235607326);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(ctx);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (Function2) new OmegaSetupScreensKt$rememberPhoneControlStatus$st$2$1(ctx, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State st$delegate = SnapshotStateKt.produceState(phoneControlStatus, (Function2) it$iv, $composer, 0);
        PhoneControlStatus phoneControlStatusRememberPhoneControlStatus$lambda$1 = rememberPhoneControlStatus$lambda$1(st$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return phoneControlStatusRememberPhoneControlStatus$lambda$1;
    }

    private static final PhoneControlStatus rememberPhoneControlStatus$lambda$1(State<PhoneControlStatus> state) {
        Object thisObj$iv = state.getValue();
        return (PhoneControlStatus) thisObj$iv;
    }

    public static final void PhoneControlCard(final NavController nav, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(2030082811);
        ComposerKt.sourceInformation($composer2, "C(PhoneControlCard)P(1)135@5906L7,136@5941L7,137@5962L28,138@6007L24,139@6137L2307,139@6036L2408:OmegaSetupScreens.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(nav) ? 4 : 2;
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
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2030082811, $dirty2, -1, "com.omegabot.ui.PhoneControlCard (OmegaSetupScreens.kt:134)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume2;
            PhoneControlStatus st = rememberPhoneControlStatus($composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaComponentsKt.GlassCard(AnimationModifierKt.animateContentSize$default(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4(modifier3, Dp.constructor-impl(16), Dp.constructor-impl(8)), 0.0f, 1, (Object) null), (FiniteAnimationSpec) null, (Function2) null, 3, (Object) null), null, null, ComposableLambdaKt.rememberComposableLambda(1840292125, true, new AnonymousClass1(st, s, ctx, nav), $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetupScreensKt.PhoneControlCard$lambda$2(nav, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaSetupScreensKt$PhoneControlCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSetupScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ NavController $nav;
        final /* synthetic */ OmegaSkin $s;
        final /* synthetic */ PhoneControlStatus $st;

        AnonymousClass1(PhoneControlStatus phoneControlStatus, OmegaSkin omegaSkin, Context context, NavController navController) {
            this.$st = phoneControlStatus;
            this.$s = omegaSkin;
            this.$ctx = context;
            this.$nav = navController;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            String str;
            String str2;
            Function0 factory$iv$iv$iv3;
            ComposerKt.sourceInformation($composer, "C140@6147L2291:OmegaSetupScreens.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1840292125, $changed, -1, "com.omegabot.ui.PhoneControlCard.<anonymous> (OmegaSetupScreens.kt:140)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18));
            PhoneControlStatus phoneControlStatus = this.$st;
            OmegaSkin omegaSkin = this.$s;
            final Context context = this.$ctx;
            final NavController navController = this.$nav;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1682583572, "C141@6193L400:OmegaSetupScreens.kt#ekthvz");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1555496620, "C142@6263L71,143@6351L29,144@6397L182:OmegaSetupScreens.kt#ekthvz");
            OmegaComponentsKt.m94LiveDotooI7E80(phoneControlStatus.getReady() ? omegaSkin.m392getOk0d7_KjU() : omegaSkin.m396getWarn0d7_KjU(), null, !phoneControlStatus.getReady(), Dp.constructor-impl(8), 0L, $composer, 3072, 18);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
            if (phoneControlStatus.getReady()) {
                str = "手机控制：已就绪";
            } else {
                str = "手机控制：未就绪 · 还差 " + CollectionsKt.joinToString$default(phoneControlStatus.getMissing(), " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getRow(), $composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(499924199);
            ComposerKt.sourceInformation($composer, "150@6639L30,151@6686L685");
            if (!phoneControlStatus.getReady()) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv$iv = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1556002075, "C:OmegaSetupScreens.kt#ekthvz");
                $composer.startReplaceGroup(881477095);
                ComposerKt.sourceInformation($composer, "152@6795L45,152@6778L62");
                if (!phoneControlStatus.getA11y()) {
                    $composer.startReplaceGroup(881478056);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$PhoneControlCard$1$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return OmegaSetupScreensKt.AnonymousClass1.invoke$lambda$13$lambda$7$lambda$2$lambda$1(context);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    OmegaSetupScreensKt.FixChip("开启无障碍", (Function0) it$iv, $composer, 6);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(881480398);
                ComposerKt.sourceInformation($composer, "153@6914L222,153@6892L244");
                if (!phoneControlStatus.getShizuku() && !phoneControlStatus.getHelper()) {
                    $composer.startReplaceGroup(881482041);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(navController);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$PhoneControlCard$1$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return OmegaSetupScreensKt.AnonymousClass1.invoke$lambda$13$lambda$7$lambda$4$lambda$3(navController);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    OmegaSetupScreensKt.FixChip("授权 Shizuku", (Function0) it$iv2, $composer, 6);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(881489791);
                ComposerKt.sourceInformation($composer, "157@7195L158,157@7179L174");
                if (!phoneControlStatus.getAgentAllowed()) {
                    $composer.startReplaceGroup(881490969);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    Object it$iv3 = $composer.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$PhoneControlCard$1$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return OmegaSetupScreensKt.AnonymousClass1.invoke$lambda$13$lambda$7$lambda$6$lambda$5();
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    OmegaSetupScreensKt.FixChip("全部允许", (Function0) it$iv3, $composer, 54);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(499949794);
            ComposerKt.sourceInformation($composer, "164@7482L16,165@7515L30,173@7945L229,166@7562L631,*180@8279L29,181@8329L67");
            if (phoneControlStatus.getShizuku() && !phoneControlStatus.getHelper()) {
                State hs$delegate = SnapshotStateKt.collectAsState(OmegaHelperLauncher.INSTANCE.getState(), (CoroutineContext) null, $composer, 0, 1);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                OmegaHelperLauncher.State stateInvoke$lambda$13$lambda$8 = invoke$lambda$13$lambda$8(hs$delegate);
                if (Intrinsics.areEqual(stateInvoke$lambda$13$lambda$8, OmegaHelperLauncher.State.Starting.INSTANCE)) {
                    str2 = "正在启动手机助手…";
                } else {
                    str2 = stateInvoke$lambda$13$lambda$8 instanceof OmegaHelperLauncher.State.Failed ? "重试启动手机助手 ›" : "启动手机助手（虚拟屏运行其他应用需要它） ›";
                }
                TextStyle caption = OmegaType.INSTANCE.getCaption();
                long jM382getAccent0d7_KjU = omegaSkin.m382getAccent0d7_KjU();
                Modifier modifier = Modifier.Companion;
                $composer.startReplaceGroup(499966497);
                ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance(context);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$PhoneControlCard$1$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return OmegaSetupScreensKt.AnonymousClass1.invoke$lambda$13$lambda$11$lambda$10(context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                TextKt.Text--4IGK_g(str2, OmegaMotionKt.pressable$default(modifier, false, false, (Function0) it$iv4, 3, null), jM382getAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, caption, $composer, 0, 0, 65528);
                OmegaHelperLauncher.State stateInvoke$lambda$13$lambda$9 = invoke$lambda$13$lambda$8(hs$delegate);
                OmegaHelperLauncher.State.Failed it = stateInvoke$lambda$13$lambda$9 instanceof OmegaHelperLauncher.State.Failed ? (OmegaHelperLauncher.State.Failed) stateInvoke$lambda$13$lambda$9 : null;
                if (it != null) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                    TextKt.Text--4IGK_g("没能启动：" + it.getReason(), (Modifier) null, omegaSkin.m384getBad0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            $composer.endReplaceGroup();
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
        public static final Unit invoke$lambda$13$lambda$7$lambda$2$lambda$1(Context $ctx) {
            PhoneControlStatus.INSTANCE.openAccessibility($ctx);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$7$lambda$4$lambda$3(NavController $nav) {
            if (((ShizukuManager.Snapshot) ShizukuManager.INSTANCE.getSnapshot().getValue()).getState() == ShizukuManager.State.NEED_PERMISSION) {
                ShizukuManager.INSTANCE.requestPermission();
            } else if ($nav != null) {
                NavController.navigate$default($nav, "shizuku", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$7$lambda$6$lambda$5() {
            PhoneControlStatus.INSTANCE.allowAll();
            OmegaToast.INSTANCE.show("Agent 权限已全部允许", OmegaToastData.Tone.OK);
            return Unit.INSTANCE;
        }

        private static final OmegaHelperLauncher.State invoke$lambda$13$lambda$8(State<? extends OmegaHelperLauncher.State> state) {
            Object thisObj$iv = state.getValue();
            return (OmegaHelperLauncher.State) thisObj$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$11$lambda$10(Context $ctx) {
            OmegaHelperLauncher.INSTANCE.start($ctx, new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$PhoneControlCard$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return OmegaSetupScreensKt.AnonymousClass1.invoke$lambda$13$lambda$11$lambda$10$lambda$9((OmegaHelperLauncher.State) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$11$lambda$10$lambda$9(OmegaHelperLauncher.State r) {
            Intrinsics.checkNotNullParameter(r, "r");
            if (Intrinsics.areEqual(r, OmegaHelperLauncher.State.Ok.INSTANCE)) {
                OmegaToast.INSTANCE.show("手机助手已启动", OmegaToastData.Tone.OK);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FixChip(final String text, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-732682808);
        ComposerKt.sourceInformation($composer3, "C(FixChip)P(1)190@8544L7,191@8556L281:OmegaSetupScreens.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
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
                ComposerKt.traceEventStart(-732682808, $dirty2, -1, "com.omegabot.ui.FixChip (OmegaSetupScreens.kt:189)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.m268getSmallD9Ej5fM())), s.getAccentBrush(), (Shape) null, 0.0f, 6, (Object) null), false, false, function0, 3, null), Dp.constructor-impl(12), Dp.constructor-impl(7)), s.m393getOnAccent0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer2, $dirty2 & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetupScreensKt.FixChip$lambda$3(text, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:109:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:115:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:126:0x0479  */
    /* JADX WARN: Code duplicated, block: B:133:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:136:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:144:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:145:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:149:0x0536  */
    /* JADX WARN: Code duplicated, block: B:152:0x0545 A[LOOP:0: B:147:0x0530->B:152:0x0545, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0617  */
    /* JADX WARN: Code duplicated, block: B:177:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x054a A[EDGE_INSN: B:178:0x054a->B:154:0x054a BREAK  A[LOOP:0: B:147:0x0530->B:152:0x0545], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x04de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x04c9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0374  */
    public static final void OmegaOnboardingScreen(final NavController nav, Composer $composer, final int $changed) {
        Object value$iv;
        State shizuku$delegate;
        List listEmptyList;
        OmegaHelperLauncher.State stateOmegaOnboardingScreen$lambda$7;
        OmegaHelperLauncher.State.Failed failed;
        String str;
        boolean invalid$iv;
        Object it$iv;
        Object it$iv2;
        List $this$count$iv;
        int count$iv;
        OnbStep it;
        TweenSpec tweenSpecSpring$default;
        int index$iv;
        Iterator it2;
        boolean invalid$iv2;
        Object it$iv3;
        boolean invalid$iv3;
        Object it$iv4;
        OnbStep it3;
        String it4;
        boolean invalid$iv4;
        Object it$iv5;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Composer $composer2 = $composer.startRestartGroup(1520639881);
        ComposerKt.sourceInformation($composer2, "C(OmegaOnboardingScreen)268@12547L7,269@12582L7,270@12625L7,271@12651L22,272@12690L24,274@12778L28,275@12850L16,276@12910L152,276@12890L172,279@13112L16,281@13256L39,282@13313L135,289@13594L37,289@13648L36,291@13911L169,299@14372L400,311@15207L45,313@15380L83,316@15537L155,319@15775L12,319@15800L123,321@15925L3841,319@15748L4018:OmegaSetupScreens.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(nav) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1520639881, $dirty2, -1, "com.omegabot.ui.OmegaOnboardingScreen (OmegaSetupScreens.kt:267)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            CompositionLocal this_$iv3 = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean reduce = ((Boolean) objConsume3).booleanValue();
            final OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            MinisApp applicationContext = ctx.getApplicationContext();
            MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
            final PhoneControlStatus st = rememberPhoneControlStatus($composer2, 0);
            final State shizuku$delegate2 = SnapshotStateKt.collectAsState(ShizukuManager.INSTANCE.getSnapshot(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(1794314497);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changedInstance(app);
            OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1 value$iv2 = $composer2.rememberedValue();
            if (invalid$iv5 || value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new OmegaSetupScreensKt$OmegaOnboardingScreen$hasProvider$2$1(app, null);
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            State hasProvider$delegate = SnapshotStateKt.produceState(false, (Function2) value$iv2, $composer2, 6);
            final State helperState$delegate = SnapshotStateKt.collectAsState(OmegaHelperLauncher.INSTANCE.getState(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(1794325456);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            Object value$iv3 = $composer2.rememberedValue();
            if (value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
            }
            final MutableState expandedStep$delegate = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1794327376);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changedInstance(ctx) | $composer2.changedInstance(haptics) | $composer2.changedInstance(nav);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$12$lambda$11(ctx, haptics, nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            final Function0 finish = (Function0) it$iv6;
            $composer2.endReplaceGroup();
            OnbStep[] onbStepArr = new OnbStep[5];
            boolean zOmegaOnboardingScreen$lambda$6 = OmegaOnboardingScreen$lambda$6(hasProvider$delegate);
            Pair[] pairArr = new Pair[2];
            $composer2.startReplaceGroup(1794336270);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changedInstance(nav);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$14$lambda$13(nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv7;
            }
            $composer2.endReplaceGroup();
            pairArr[0] = TuplesKt.to("添加服务商", (Function0) value$iv);
            $composer2.startReplaceGroup(1794337997);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv8 = $composer2.changedInstance(nav);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$16$lambda$15(nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            $composer2.endReplaceGroup();
            pairArr[1] = TuplesKt.to("连接 magpie", (Function0) it$iv8);
            onbStepArr[0] = new OnbStep("连接一个模型", "Omega 需要一个模型来思考。可以直连服务商，或用本机 / VPS 上的 magpie 网关。", zOmegaOnboardingScreen$lambda$6, CollectionsKt.listOf(pairArr), null, 16, null);
            boolean z = st.getShizuku() || st.getHelper();
            String str2 = OmegaOnboardingScreen$lambda$4(shizuku$delegate2).getState() == ShizukuManager.State.NEED_PERMISSION ? "授权" : "去设置 Shizuku";
            $composer2.startReplaceGroup(1794346546);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv9 = $composer2.changed(shizuku$delegate2) | $composer2.changedInstance(nav);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$18$lambda$17(nav, shizuku$delegate2);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv9 = value$iv6;
            }
            $composer2.endReplaceGroup();
            onbStepArr[1] = new OnbStep("授权 Shizuku", "Shizuku 给 Omega 系统级能力，不需要 root。用无线调试启动 Shizuku，再允许 Omega。", z, CollectionsKt.listOf(TuplesKt.to(str2, (Function0) it$iv9)), null, 16, null);
            boolean helper = st.getHelper();
            OmegaHelperLauncher.State stateOmegaOnboardingScreen$lambda$8 = OmegaOnboardingScreen$lambda$7(helperState$delegate);
            String str3 = Intrinsics.areEqual(stateOmegaOnboardingScreen$lambda$8, OmegaHelperLauncher.State.Starting.INSTANCE) ? "启动中…" : stateOmegaOnboardingScreen$lambda$8 instanceof OmegaHelperLauncher.State.Failed ? "重试" : "一键启动";
            $composer2.startReplaceGroup(1794361529);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv10 = $composer2.changed(helperState$delegate) | $composer2.changed(st) | $composer2.changedInstance(ctx);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv10) {
                shizuku$delegate = shizuku$delegate2;
            } else {
                shizuku$delegate = shizuku$delegate2;
                if (it$iv10 == Composer.Companion.getEmpty()) {
                }
                $composer2.endReplaceGroup();
                List listListOf = CollectionsKt.listOf(TuplesKt.to(str3, (Function0) it$iv10));
                $composer2.startReplaceGroup(1794374308);
                ComposerKt.sourceInformation($composer2, "306@14849L129");
                if (OmegaOnboardingScreen$lambda$7(helperState$delegate) instanceof OmegaHelperLauncher.State.Failed) {
                    $composer2.startReplaceGroup(1794376522);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    invalid$iv4 = $composer2.changedInstance(ctx);
                    it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda14
                            public final Object invoke() {
                                return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$23$lambda$22(ctx);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        it$iv5 = value$iv7;
                    }
                    $composer2.endReplaceGroup();
                    listEmptyList = CollectionsKt.listOf(TuplesKt.to("导出诊断日志", (Function0) it$iv5));
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                $composer2.endReplaceGroup();
                List listPlus = CollectionsKt.plus(listListOf, listEmptyList);
                stateOmegaOnboardingScreen$lambda$7 = OmegaOnboardingScreen$lambda$7(helperState$delegate);
                if (stateOmegaOnboardingScreen$lambda$7 instanceof OmegaHelperLauncher.State.Failed) {
                    failed = (OmegaHelperLauncher.State.Failed) stateOmegaOnboardingScreen$lambda$7;
                } else {
                    failed = null;
                }
                if (failed != null || (it4 = failed.getReason()) == null) {
                    str = null;
                } else {
                    str = "没能启动：" + it4;
                }
                onbStepArr[2] = new OnbStep("启动手机助手", "手机助手以系统 shell 身份常驻，用来建虚拟屏、在后台运行其他应用。", helper, listPlus, str);
                boolean a11y = st.getA11y();
                $composer2.startReplaceGroup(1794387894);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(ctx);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$26$lambda$25(ctx);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv = value$iv8;
                }
                $composer2.endReplaceGroup();
                onbStepArr[3] = new OnbStep("开启无障碍", "让 Omega 看懂屏幕、点击和输入。系统设置里找到 Omega，打开开关。", a11y, CollectionsKt.listOf(TuplesKt.to("打开系统设置", (Function0) it$iv)), null, 16, null);
                boolean agentAllowed = st.getAgentAllowed();
                $composer2.startReplaceGroup(1794393468);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$28$lambda$27();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv2 = value$iv9;
                }
                $composer2.endReplaceGroup();
                onbStepArr[4] = new OnbStep("允许 Agent 操作", "按你的偏好默认最大权限：屏幕操作、系统命令、隐私数据都直接允许，随时可在「权限」里改。", agentAllowed, CollectionsKt.listOf(TuplesKt.to("全部允许", (Function0) it$iv2)), null, 16, null);
                final List steps = CollectionsKt.listOf(onbStepArr);
                $this$count$iv = steps;
                if (($this$count$iv instanceof Collection) || !$this$count$iv.isEmpty()) {
                    count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        it = (OnbStep) element$iv;
                        if (!it.getDone() && (count$iv = count$iv + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                } else {
                    count$iv = 0;
                }
                final int doneCount = count$iv;
                float size = doneCount / steps.size();
                if (reduce) {
                    tweenSpecSpring$default = AnimationSpecKt.tween$default(0, 0, (Easing) null, 6, (Object) null);
                } else {
                    tweenSpecSpring$default = AnimationSpecKt.spring$default(0.8f, 120.0f, (Object) null, 4, (Object) null);
                }
                final State progress$delegate = AnimateAsStateKt.animateFloatAsState(size, (FiniteAnimationSpec) tweenSpecSpring$default, 0.0f, "onb", (Function1) null, $composer2, 3072, 20);
                index$iv = 0;
                it2 = steps.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        index$iv = -1;
                        break;
                    }
                    Object item$iv = it2.next();
                    it3 = (OnbStep) item$iv;
                    if (!it3.getDone()) {
                        break;
                    } else {
                        index$iv++;
                    }
                }
                final int current = index$iv;
                $composer2.startReplaceGroup(1794406037);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                invalid$iv2 = $composer2.changed(finish);
                it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$33$lambda$32(finish);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv3 = value$iv10;
                }
                Function0 function0 = (Function0) it$iv3;
                $composer2.endReplaceGroup();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1772722554, true, new AnonymousClass2(s, finish), $composer2, 54);
                $composer2.startReplaceGroup(1794414666);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                invalid$iv3 = $composer2.changed(doneCount) | $composer2.changedInstance(steps) | $composer2.changed(s) | $composer2.changed(progress$delegate) | $composer2.changed(current) | $composer2.changed(finish);
                it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda18
                        public final Object invoke(Object obj) {
                            return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$35$lambda$34(steps, doneCount, s, progress$delegate, current, expandedStep$delegate, finish, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv4 = value$iv11;
                }
                $composer2.endReplaceGroup();
                OmegaScreensKt.OmegaPage("开始使用", function0, function2RememberComposableLambda, (Function1) it$iv4, $composer2, 390, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            Object value$iv12 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda13
                public final Object invoke() {
                    return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$21$lambda$20(st, ctx, helperState$delegate);
                }
            };
            $composer2.updateRememberedValue(value$iv12);
            it$iv10 = value$iv12;
            $composer2.endReplaceGroup();
            List listListOf2 = CollectionsKt.listOf(TuplesKt.to(str3, (Function0) it$iv10));
            $composer2.startReplaceGroup(1794374308);
            ComposerKt.sourceInformation($composer2, "306@14849L129");
            if (OmegaOnboardingScreen$lambda$7(helperState$delegate) instanceof OmegaHelperLauncher.State.Failed) {
                $composer2.startReplaceGroup(1794376522);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                invalid$iv4 = $composer2.changedInstance(ctx);
                it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                }
                Object value$iv13 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$23$lambda$22(ctx);
                    }
                };
                $composer2.updateRememberedValue(value$iv13);
                it$iv5 = value$iv13;
                $composer2.endReplaceGroup();
                listEmptyList = CollectionsKt.listOf(TuplesKt.to("导出诊断日志", (Function0) it$iv5));
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            $composer2.endReplaceGroup();
            List listPlus2 = CollectionsKt.plus(listListOf2, listEmptyList);
            stateOmegaOnboardingScreen$lambda$7 = OmegaOnboardingScreen$lambda$7(helperState$delegate);
            if (stateOmegaOnboardingScreen$lambda$7 instanceof OmegaHelperLauncher.State.Failed) {
                failed = (OmegaHelperLauncher.State.Failed) stateOmegaOnboardingScreen$lambda$7;
            } else {
                failed = null;
            }
            if (failed != null) {
                str = null;
            } else {
                str = null;
            }
            onbStepArr[2] = new OnbStep("启动手机助手", "手机助手以系统 shell 身份常驻，用来建虚拟屏、在后台运行其他应用。", helper, listPlus2, str);
            boolean a11y2 = st.getA11y();
            $composer2.startReplaceGroup(1794387894);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            invalid$iv = $composer2.changedInstance(ctx);
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv14 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda15
                public final Object invoke() {
                    return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$26$lambda$25(ctx);
                }
            };
            $composer2.updateRememberedValue(value$iv14);
            it$iv = value$iv14;
            $composer2.endReplaceGroup();
            onbStepArr[3] = new OnbStep("开启无障碍", "让 Omega 看懂屏幕、点击和输入。系统设置里找到 Omega，打开开关。", a11y2, CollectionsKt.listOf(TuplesKt.to("打开系统设置", (Function0) it$iv)), null, 16, null);
            boolean agentAllowed2 = st.getAgentAllowed();
            $composer2.startReplaceGroup(1794393468);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv15 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$28$lambda$27();
                    }
                };
                $composer2.updateRememberedValue(value$iv15);
                it$iv2 = value$iv15;
            }
            $composer2.endReplaceGroup();
            onbStepArr[4] = new OnbStep("允许 Agent 操作", "按你的偏好默认最大权限：屏幕操作、系统命令、隐私数据都直接允许，随时可在「权限」里改。", agentAllowed2, CollectionsKt.listOf(TuplesKt.to("全部允许", (Function0) it$iv2)), null, 16, null);
            final List steps2 = CollectionsKt.listOf(onbStepArr);
            $this$count$iv = steps2;
            if ($this$count$iv instanceof Collection) {
                count$iv = 0;
                while (r7.hasNext()) {
                    it = (OnbStep) element$iv;
                    if (!it.getDone()) {
                    }
                }
            } else {
                count$iv = 0;
                while (r7.hasNext()) {
                    it = (OnbStep) element$iv;
                    if (!it.getDone()) {
                    }
                }
            }
            final int doneCount2 = count$iv;
            float size2 = doneCount2 / steps2.size();
            if (reduce) {
                tweenSpecSpring$default = AnimationSpecKt.tween$default(0, 0, (Easing) null, 6, (Object) null);
            } else {
                tweenSpecSpring$default = AnimationSpecKt.spring$default(0.8f, 120.0f, (Object) null, 4, (Object) null);
            }
            final State progress$delegate2 = AnimateAsStateKt.animateFloatAsState(size2, (FiniteAnimationSpec) tweenSpecSpring$default, 0.0f, "onb", (Function1) null, $composer2, 3072, 20);
            index$iv = 0;
            it2 = steps2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    index$iv = -1;
                    break;
                }
                Object item$iv2 = it2.next();
                it3 = (OnbStep) item$iv2;
                if (!it3.getDone()) {
                    break;
                    break;
                }
                index$iv++;
            }
            final int current2 = index$iv;
            $composer2.startReplaceGroup(1794406037);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            invalid$iv2 = $composer2.changed(finish);
            it$iv3 = $composer2.rememberedValue();
            if (!invalid$iv2) {
            }
            Object value$iv16 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda17
                public final Object invoke() {
                    return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$33$lambda$32(finish);
                }
            };
            $composer2.updateRememberedValue(value$iv16);
            it$iv3 = value$iv16;
            Function0 function1 = (Function0) it$iv3;
            $composer2.endReplaceGroup();
            Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1772722554, true, new AnonymousClass2(s, finish), $composer2, 54);
            $composer2.startReplaceGroup(1794414666);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            invalid$iv3 = $composer2.changed(doneCount2) | $composer2.changedInstance(steps2) | $composer2.changed(s) | $composer2.changed(progress$delegate2) | $composer2.changed(current2) | $composer2.changed(finish);
            it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv3) {
            }
            Object value$iv17 = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj) {
                    return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$35$lambda$34(steps2, doneCount2, s, progress$delegate2, current2, expandedStep$delegate, finish, (LazyListScope) obj);
                }
            };
            $composer2.updateRememberedValue(value$iv17);
            it$iv4 = value$iv17;
            $composer2.endReplaceGroup();
            OmegaScreensKt.OmegaPage("开始使用", function1, function2RememberComposableLambda2, (Function1) it$iv4, $composer2, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$36(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ShizukuManager.Snapshot OmegaOnboardingScreen$lambda$4(State<ShizukuManager.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (ShizukuManager.Snapshot) thisObj$iv;
    }

    private static final boolean OmegaOnboardingScreen$lambda$6(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final OmegaHelperLauncher.State OmegaOnboardingScreen$lambda$7(State<? extends OmegaHelperLauncher.State> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaHelperLauncher.State) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer OmegaOnboardingScreen$lambda$9(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Integer) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$12$lambda$11(Context $ctx, OmegaHaptics $haptics, NavController $nav) {
        OmegaOnboarding.INSTANCE.markDone($ctx);
        $haptics.confirm();
        if (!$nav.popBackStack()) {
            NavController.navigate$default($nav, OmegaRoutes.HOME, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$14$lambda$13(NavController $nav) {
        NavController.navigate$default($nav, "add_provider", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$16$lambda$15(NavController $nav) {
        NavController.navigate$default($nav, OmegaRoutes.MAGPIE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$18$lambda$17(NavController $nav, State $shizuku$delegate) {
        if (OmegaOnboardingScreen$lambda$4($shizuku$delegate).getState() == ShizukuManager.State.NEED_PERMISSION) {
            ShizukuManager.INSTANCE.requestPermission();
        } else {
            NavController.navigate$default($nav, "shizuku", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$21$lambda$20(PhoneControlStatus $st, Context $ctx, State $helperState$delegate) {
        if (!Intrinsics.areEqual(OmegaOnboardingScreen$lambda$7($helperState$delegate), OmegaHelperLauncher.State.Starting.INSTANCE)) {
            if (!$st.getShizuku()) {
                OmegaToast.INSTANCE.show("先完成上一步：授权 Shizuku", OmegaToastData.Tone.WARN);
            }
            OmegaHelperLauncher.INSTANCE.start($ctx, new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$21$lambda$20$lambda$19((OmegaHelperLauncher.State) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$21$lambda$20$lambda$19(OmegaHelperLauncher.State r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual(r, OmegaHelperLauncher.State.Ok.INSTANCE)) {
            OmegaToast.INSTANCE.show("手机助手已启动", OmegaToastData.Tone.OK);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$23$lambda$22(Context $ctx) {
        if (!OmegaDiagLog.INSTANCE.export($ctx)) {
            OmegaToast.INSTANCE.show("导出失败", OmegaToastData.Tone.BAD);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$26$lambda$25(Context $ctx) {
        PhoneControlStatus.INSTANCE.openAccessibility($ctx);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$28$lambda$27() {
        PhoneControlStatus.INSTANCE.allowAll();
        OmegaToast.INSTANCE.show("已全部允许", OmegaToastData.Tone.OK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float OmegaOnboardingScreen$lambda$30(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaSetupScreens.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $finish;
        final /* synthetic */ OmegaSkin $s;

        AnonymousClass2(OmegaSkin omegaSkin, Function0<Unit> function0) {
            this.$s = omegaSkin;
            this.$finish = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 $finish) {
            $finish.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C320@15890L12,320@15810L107:OmegaSetupScreens.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1772722554, $changed, -1, "com.omegabot.ui.OmegaOnboardingScreen.<anonymous> (OmegaSetupScreens.kt:320)");
            }
            TextStyle row = OmegaType.INSTANCE.getRow();
            long jM390getInk20d7_KjU = this.$s.m390getInk20d7_KjU();
            Modifier modifier = Modifier.Companion;
            $composer.startReplaceGroup(-1907748492);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$finish);
            final Function0<Unit> function0 = this.$finish;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return OmegaSetupScreensKt.AnonymousClass2.invoke$lambda$1$lambda$0(function0);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            TextKt.Text--4IGK_g("跳过", PaddingKt.padding-3ABfNKs(OmegaMotionKt.pressable$default(modifier, false, false, (Function0) it$iv, 3, null), Dp.constructor-impl(8)), jM390getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, row, $composer, 6, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$33$lambda$32(Function0 $finish) {
        $finish.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaOnboardingScreen$lambda$35$lambda$34(final List $steps, final int $doneCount, final OmegaSkin $s, final State $progress$delegate, final int $current, final MutableState $expandedStep$delegate, Function0 $finish, LazyListScope $this$OmegaPage) {
        Intrinsics.checkNotNullParameter($this$OmegaPage, "$this$OmegaPage");
        LazyListScope.item$default($this$OmegaPage, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(125443612, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C323@15954L889:OmegaSetupScreens.kt#ekthvz");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(125443612, $changed, -1, "com.omegabot.ui.OmegaOnboardingScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:323)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(12), 5, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                int i = $doneCount;
                List<OnbStep> list = $steps;
                OmegaSkin omegaSkin = $s;
                State<Float> state = $progress$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i3 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 252597437, "C324@16092L103,325@16212L30,326@16259L99,327@16375L30,328@16422L267,331@16706L29,332@16752L77:OmegaSetupScreens.kt#ekthvz");
                OmegaComponentsKt.m96OmegaOrbmoGryEg(i == list.size() ? OrbState.SPEAKING : OrbState.IDLE, null, Dp.constructor-impl(88), 0.4f, null, null, 0, $composer, 3456, 114);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $composer, 6);
                TextKt.Text--4IGK_g(i == list.size() ? "都配好了" : "几步配好 Omega", (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getTitle(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer, 6);
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null), Dp.constructor-impl(6)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(3))), omegaSkin.m387getGlass0d7_KjU(), (Shape) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 509775509, "C329@16565L106:OmegaSetupScreens.kt#ekthvz");
                BoxKt.Box(BackgroundKt.background$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion, OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$30(state)), Dp.constructor-impl(6)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(3))), omegaSkin.getAccentBrush(), (Shape) null, 0.0f, 6, (Object) null), $composer, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                TextKt.Text--4IGK_g(i + " / " + list.size(), (Modifier) null, omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer, 0, 0, 65530);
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
        }), 3, (Object) null);
        LazyListScope.items$default($this$OmegaPage, $steps.size(), (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-213888027, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int i, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$items, "$this$items");
                ComposerKt.sourceInformation($composer, "C338@17086L2425,338@16985L2526:OmegaSetupScreens.kt#ekthvz");
                int $dirty = $changed;
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(i) ? 32 : 16;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 145) != 144 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-213888027, $dirty2, -1, "com.omegabot.ui.OmegaOnboardingScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:336)");
                    }
                    OnbStep step = $steps.get(i);
                    Integer numOmegaOnboardingScreen$lambda$9 = OmegaSetupScreensKt.OmegaOnboardingScreen$lambda$9($expandedStep$delegate);
                    if (numOmegaOnboardingScreen$lambda$9 == null) {
                        numOmegaOnboardingScreen$lambda$9 = Integer.valueOf($current);
                    }
                    boolean open = i == numOmegaOnboardingScreen$lambda$9.intValue();
                    OmegaComponentsKt.GlassCard(AnimationModifierKt.animateContentSize$default(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(5)), 0.0f, 1, (Object) null), (FiniteAnimationSpec) null, (Function2) null, 3, (Object) null), null, null, ComposableLambdaKt.rememberComposableLambda(-815076093, true, new AnonymousClass1(open, i, $expandedStep$delegate, step, $s), $composer, 54), $composer, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: renamed from: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: OmegaSetupScreens.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ MutableState<Integer> $expandedStep$delegate;
                final /* synthetic */ int $i;
                final /* synthetic */ boolean $open;
                final /* synthetic */ OmegaSkin $s;
                final /* synthetic */ OnbStep $step;

                AnonymousClass1(boolean z, int i, MutableState<Integer> mutableState, OnbStep onbStep, OmegaSkin omegaSkin) {
                    this.$open = z;
                    this.$i = i;
                    this.$expandedStep$delegate = mutableState;
                    this.$step = onbStep;
                    this.$s = omegaSkin;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:36:0x0223  */
                /* JADX WARN: Code duplicated, block: B:39:0x022f  */
                /* JADX WARN: Code duplicated, block: B:40:0x0235  */
                /* JADX WARN: Code duplicated, block: B:51:0x02f3  */
                /* JADX WARN: Code duplicated, block: B:52:0x0309 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:53:0x030b  */
                /* JADX WARN: Code duplicated, block: B:54:0x0321  */
                /* JADX WARN: Code duplicated, block: B:57:0x0396  */
                /* JADX WARN: Code duplicated, block: B:60:0x03a2  */
                /* JADX WARN: Code duplicated, block: B:61:0x03a8  */
                /* JADX WARN: Code duplicated, block: B:72:0x0447  */
                /* JADX WARN: Code duplicated, block: B:73:0x047e  */
                /* JADX WARN: Code duplicated, block: B:75:0x04a9  */
                /* JADX WARN: Code duplicated, block: B:76:0x04ae  */
                /* JADX WARN: Code duplicated, block: B:80:0x04fe  */
                /* JADX WARN: Code duplicated, block: B:81:0x0503  */
                /* JADX WARN: Code duplicated, block: B:84:0x0556  */
                /* JADX WARN: Code duplicated, block: B:87:0x0614  */
                /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
                public final void invoke(Composer $composer, int $changed) {
                    Function0 factory$iv$iv$iv;
                    MeasurePolicy measurePolicy$iv;
                    boolean invalid$iv;
                    Object it$iv;
                    int compositeKeyHash$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    Function0 factory$iv$iv$iv3;
                    Composer $this$Layout_u24lambda_u240$iv$iv;
                    long jM387getGlass0d7_KjU;
                    int compositeKeyHash$iv$iv2;
                    Function0 factory$iv$iv$iv4;
                    Function0 factory$iv$iv$iv5;
                    Composer $this$Layout_u24lambda_u240$iv$iv2;
                    long jM390getInk20d7_KjU;
                    long jM389getInk0d7_KjU;
                    ComposerKt.sourceInformation($composer, "C339@17104L2393:OmegaSetupScreens.kt#ekthvz");
                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-815076093, $changed, -1, "com.omegabot.ui.OmegaOnboardingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:339)");
                    }
                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                    final boolean z = this.$open;
                    final int i = this.$i;
                    final MutableState<Integer> mutableState = this.$expandedStep$delegate;
                    OnbStep onbStep = this.$step;
                    OmegaSkin omegaSkin = this.$s;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(factory$iv$iv$iv6);
                    } else {
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv6;
                        measurePolicy$iv = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        int $changed2 = ((6 >> 6) & 112) | 6;
                        ColumnScope $this$invoke_u24lambda_u244 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 510432430, "C340@17197L38,340@17158L999,352@18281L1198,352@18178L1301:OmegaSetupScreens.kt#ekthvz");
                        Modifier modifier = Modifier.Companion;
                        $composer.startReplaceGroup(-1230461462);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                        invalid$iv = $composer.changed(z) | $composer.changed(i);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0191: CONSTRUCTOR (r1v31 'value$iv' java.lang.Object) = 
                                  (r5v1 'z' boolean A[DONT_INLINE])
                                  (r6v1 'i' int A[DONT_INLINE])
                                  (r7v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.Integer> A[DONT_INLINE])
                                 A[DECLARE_VAR, MD:(boolean, int, androidx.compose.runtime.MutableState):void (m)] call: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$2$1$$ExternalSyntheticLambda0.<init>(boolean, int, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$2.1.invoke(androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes30.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 33 more
                                */
                            /*
                                Method dump skipped, instruction units count: 1560
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$2.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$1$lambda$0(boolean $open, int $i, MutableState $expandedStep$delegate) {
                            $expandedStep$delegate.setValue($open ? -1 : Integer.valueOf($i));
                            return Unit.INSTANCE;
                        }
                    }
                }), 6, (Object) null);
                LazyListScope.item$default($this$OmegaPage, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1668708397, true, new OmegaSetupScreensKt$OmegaOnboardingScreen$3$1$3($doneCount, $steps, $finish)), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public static final void OmegaSettingsScreen(final MibotSettingsActions a, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Function1<? super String, Unit> function3, Composer $composer, final int $changed, final int i) {
                Function1<? super String, Unit> function4;
                final Function1<? super String, Unit> function5;
                Object obj;
                Object obj2;
                ProviderRepository providerRepositoryOrNull;
                List instances;
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(function0, "onBack");
                Intrinsics.checkNotNullParameter(function1, "onControl");
                Intrinsics.checkNotNullParameter(function2, "onMagpie");
                Composer $composer2 = $composer.startRestartGroup(1100855444);
                ComposerKt.sourceInformation($composer2, "C(OmegaSettingsScreen)387@20174L2,388@20207L7,390@20285L96,391@20446L16,392@20481L131,419@22188L34,422@22451L32,426@22663L35,428@22842L35,433@23116L162,440@23454L197,440@23430L221:OmegaSetupScreens.kt#ekthvz");
                int $dirty = $changed;
                if ((i & 1) != 0) {
                    $dirty |= 6;
                } else if (($changed & 6) == 0) {
                    $dirty |= $composer2.changed(a) ? 4 : 2;
                }
                if ((i & 2) != 0) {
                    $dirty |= 48;
                } else if (($changed & 48) == 0) {
                    $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
                }
                if ((i & 8) != 0) {
                    $dirty |= 3072;
                } else if (($changed & 3072) == 0) {
                    $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
                }
                int i2 = i & 16;
                if (i2 != 0) {
                    $dirty |= 24576;
                    function4 = function3;
                } else if (($changed & 24576) == 0) {
                    function4 = function3;
                    $dirty |= $composer2.changedInstance(function4) ? 16384 : 8192;
                } else {
                    function4 = function3;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 9235) == 9234 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    function5 = function4;
                } else {
                    if (i2 != 0) {
                        $composer2.startReplaceGroup(726151923);
                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                        Object it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda23
                                public final Object invoke(Object obj3) {
                                    return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$38$lambda$37((String) obj3);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer2.endReplaceGroup();
                        function5 = (Function1) it$iv;
                    } else {
                        function5 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1100855444, $dirty2, -1, "com.omegabot.ui.OmegaSettingsScreen (OmegaSetupScreens.kt:387)");
                    }
                    CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    final Context ctx = (Context) objConsume;
                    MinisApp applicationContext = ctx.getApplicationContext();
                    MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
                    $composer2.startReplaceGroup(726155569);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    Object it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        try {
                            Result.Companion companion = Result.Companion;
                            obj2 = Result.constructor-impl(Integer.valueOf((app == null || (providerRepositoryOrNull = app.getProviderRepositoryOrNull()) == null || (instances = providerRepositoryOrNull.getInstances()) == null) ? 0 : instances.size()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = 0;
                        }
                        Object value$iv2 = Integer.valueOf(((Number) obj2).intValue());
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    int providers = ((Number) it$iv2).intValue();
                    $composer2.endReplaceGroup();
                    State autonomy$delegate = SnapshotStateKt.collectAsState(OmegaControl.INSTANCE.getAutonomyFlow(), (CoroutineContext) null, $composer2, 0, 1);
                    $composer2.startReplaceGroup(726161876);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    Object it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        try {
                            Result.Companion companion3 = Result.Companion;
                            int i3 = 0;
                            Iterable $this$filter$iv = ModuleRegistry.INSTANCE.all();
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                ModuleManifest it = (ModuleManifest) element$iv$iv;
                                if (it.getShowInGrid()) {
                                    Collection destination$iv$iv2 = destination$iv$iv;
                                    destination$iv$iv2.add(element$iv$iv);
                                    destination$iv$iv = destination$iv$iv2;
                                }
                                i3 = i3;
                            }
                            obj = Result.constructor-impl((List) destination$iv$iv);
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        List listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        Object value$iv3 = (List) obj;
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    List modules = (List) it$iv3;
                    $composer2.endReplaceGroup();
                    Pair[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("Omega", CollectionsKt.listOf(new OmegaRowSpec[]{new OmegaRowSpec("人格", null, null, false, a.getSoul(), 14, null), new OmegaRowSpec("记忆", null, null, false, a.getMemory(), 14, null)}));
                    String str = "CC(remember):OmegaSetupScreens.kt#9igjgp";
                    pairArr[1] = TuplesKt.to("模型", CollectionsKt.listOf(new OmegaRowSpec[]{new OmegaRowSpec("服务商", "API Key、一键登录、免费可用", providers + " 个", false, a.getProviders(), 8, null), new OmegaRowSpec("magpie 网关", "本机或 VPS 模型网关", null, false, function2, 12, null), new OmegaRowSpec("AI 网关", "账号池、故障切换、健康检查", null, false, a.getGateway(), 12, null), new OmegaRowSpec("模型组", "别名、回退与负载均衡", null, false, a.getModelGroups(), 12, null)}));
                    pairArr[2] = TuplesKt.to("账号", CollectionsKt.listOf(new OmegaRowSpec[]{new OmegaRowSpec("账号台账", "AI 服务、登录与密钥", null, false, a.getVault(), 12, null), new OmegaRowSpec("邮箱", "临时邮箱、验证码与 AI 邮箱", null, false, a.getMail(), 12, null)}));
                    List listListOf = CollectionsKt.listOf(new OmegaRowSpec[]{new OmegaRowSpec("技能", null, null, false, a.getSkills(), 14, null), new OmegaRowSpec("插件市场", "已装插件与 DSH 插件广场", null, false, a.getPlugins(), 12, null), new OmegaRowSpec("工具服务器（MCP）", null, null, false, a.getMcp(), 14, null), new OmegaRowSpec("工具开关", "浏览器、提问卡片等", null, false, a.getTools(), 12, null), new OmegaRowSpec("伙伴与子代理", null, null, false, a.getBots(), 14, null), new OmegaRowSpec("定时任务", null, null, false, a.getScheduled(), 14, null)});
                    $composer2.startReplaceGroup(726209040);
                    ComposerKt.sourceInformation($composer2, "*417@21999L18");
                    List $this$map$iv = modules;
                    int $i$f$map = 0;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        final ModuleManifest m = (ModuleManifest) item$iv$iv;
                        String name = m.getName();
                        $composer2.startReplaceGroup(-662104158);
                        String str2 = str;
                        ComposerKt.sourceInformation($composer2, str2);
                        List modules2 = modules;
                        Iterable $this$map$iv2 = $this$map$iv;
                        boolean invalid$iv = (($dirty2 & 14) == 4) | $composer2.changedInstance(m);
                        int $i$f$map2 = $i$f$map;
                        Object it$iv4 = $composer2.rememberedValue();
                        if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda24
                                public final Object invoke() {
                                    return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$47$lambda$46$lambda$45(a, m);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv4);
                            it$iv4 = value$iv4;
                        }
                        $composer2.endReplaceGroup();
                        destination$iv$iv3.add(new OmegaRowSpec(name, null, null, false, (Function0) it$iv4, 14, null));
                        modules = modules2;
                        $this$map$iv = $this$map$iv2;
                        str = str2;
                        $i$f$map = $i$f$map2;
                    }
                    String str3 = str;
                    $composer2.endReplaceGroup();
                    pairArr[3] = TuplesKt.to("能力", CollectionsKt.plus(listListOf, (List) destination$iv$iv3));
                    OmegaRowSpec[] omegaRowSpecArr = new OmegaRowSpec[5];
                    String str4 = (String) CollectionsKt.listOf(new String[]{"手动", "半自动", "全自动"}).get(RangesKt.coerceIn(OmegaSettingsScreen$lambda$41(autonomy$delegate), 0, 2));
                    $composer2.startReplaceGroup(726216403);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean invalid$iv2 = ($dirty2 & 57344) == 16384;
                    Object it$iv5 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda25
                            public final Object invoke() {
                                return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$49$lambda$48(function5);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        it$iv5 = value$iv5;
                    }
                    $composer2.endReplaceGroup();
                    omegaRowSpecArr[0] = new OmegaRowSpec("权限与自动化", "自治等级 · 系统授权 · 工具权限 · 应用接入", str4, false, (Function0) it$iv5, 8, null);
                    omegaRowSpecArr[1] = new OmegaRowSpec("权限", "手机控制、隐私数据（工具级 允许/询问/禁止）", null, false, a.getPermissions(), 12, null);
                    omegaRowSpecArr[2] = new OmegaRowSpec("后台运行", "电池优化与自启动", null, false, a.getBackground(), 12, null);
                    $composer2.startReplaceGroup(726224817);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean invalid$iv3 = ($dirty2 & 57344) == 16384;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda26
                            public final Object invoke() {
                                return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$51$lambda$50(function5);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        it$iv6 = value$iv6;
                    }
                    $composer2.endReplaceGroup();
                    omegaRowSpecArr[3] = new OmegaRowSpec("连接电脑", "USB、Wi-Fi / Tailscale、MCP", null, false, (Function0) it$iv6, 12, null);
                    omegaRowSpecArr[4] = new OmegaRowSpec("网络", "路由、Tailscale、代理", null, false, a.getNetwork(), 12, null);
                    pairArr[4] = TuplesKt.to("手机与电脑", CollectionsKt.listOf(omegaRowSpecArr));
                    OmegaRowSpec[] omegaRowSpecArr2 = new OmegaRowSpec[4];
                    $composer2.startReplaceGroup(726231604);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean invalid$iv4 = ($dirty2 & 57344) == 16384;
                    Object it$iv7 = $composer2.rememberedValue();
                    if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda27
                            public final Object invoke() {
                                return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$53$lambda$52(function5);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        it$iv7 = value$iv7;
                    }
                    $composer2.endReplaceGroup();
                    omegaRowSpecArr2[0] = new OmegaRowSpec("功能自检", "每项能力 通过 / 失败 / 未配置，一键修复", null, false, (Function0) it$iv7, 12, null);
                    omegaRowSpecArr2[1] = new OmegaRowSpec("沙箱 · 终端 · 文件", "Linux 环境、终端、文件、重置", null, false, a.getSandbox(), 12, null);
                    $composer2.startReplaceGroup(726237332);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean invalid$iv5 = ($dirty2 & 57344) == 16384;
                    Object it$iv8 = $composer2.rememberedValue();
                    if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$55$lambda$54(function5);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                        it$iv8 = value$iv8;
                    }
                    $composer2.endReplaceGroup();
                    omegaRowSpecArr2[2] = new OmegaRowSpec("外观", "皮肤、字体、导航栏、背景", null, false, (Function0) it$iv8, 12, null);
                    omegaRowSpecArr2[3] = new OmegaRowSpec("存储与备份", null, null, false, a.getBackup(), 14, null);
                    pairArr[5] = TuplesKt.to("系统", CollectionsKt.listOf(omegaRowSpecArr2));
                    OmegaRowSpec[] omegaRowSpecArr3 = new OmegaRowSpec[4];
                    omegaRowSpecArr3[0] = new OmegaRowSpec("诊断", "日志、测试与上报", null, false, a.getDiagnostics(), 12, null);
                    $composer2.startReplaceGroup(726246227);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean invalid$iv6 = $composer2.changedInstance(ctx);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$57$lambda$56(ctx);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv9 = value$iv9;
                    }
                    $composer2.endReplaceGroup();
                    omegaRowSpecArr3[1] = new OmegaRowSpec("诊断日志", "一键导出 zip：崩溃、日志、logcat 与沙箱体检", null, false, (Function0) it$iv9, 12, null);
                    omegaRowSpecArr3[2] = new OmegaRowSpec("反馈问题", null, null, false, a.getReportBug(), 14, null);
                    omegaRowSpecArr3[3] = new OmegaRowSpec("关于 Omega", "版本、更新与开源许可", null, false, a.getAbout(), 12, null);
                    pairArr[6] = TuplesKt.to("诊断与关于", CollectionsKt.listOf(omegaRowSpecArr3));
                    final List groups = CollectionsKt.listOf(pairArr);
                    $composer2.startReplaceGroup(726257078);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean invalid$iv7 = $composer2.changedInstance(groups);
                    Object it$iv10 = $composer2.rememberedValue();
                    if (invalid$iv7 || it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv10 = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj3) {
                                return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$60$lambda$59(groups, (LazyListScope) obj3);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                        it$iv10 = value$iv10;
                    }
                    $composer2.endReplaceGroup();
                    OmegaScreensKt.OmegaPage("设置", function0, null, (Function1) it$iv10, $composer2, ($dirty2 & 112) | 6, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1<? super String, Unit> function6 = function5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4) {
                            return OmegaSetupScreensKt.OmegaSettingsScreen$lambda$61(a, function0, function1, function2, function6, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$38$lambda$37(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.INSTANCE;
            }

            private static final int OmegaSettingsScreen$lambda$41(State<Integer> state) {
                Object thisObj$iv = state.getValue();
                return ((Number) thisObj$iv).intValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$47$lambda$46$lambda$45(MibotSettingsActions $a, ModuleManifest $m) {
                $a.getModule().invoke($m.getId());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$49$lambda$48(Function1 $onRoute) {
                $onRoute.invoke(OmegaRoutes.PERMS_HUB);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$51$lambda$50(Function1 $onRoute) {
                $onRoute.invoke(OmegaRoutes.PC_LINK);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$53$lambda$52(Function1 $onRoute) {
                $onRoute.invoke(OmegaRoutes.SELF_CHECK);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$55$lambda$54(Function1 $onRoute) {
                $onRoute.invoke(OmegaRoutes.APPEARANCE);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$57$lambda$56(Context $ctx) {
                if (OmegaDiagLog.INSTANCE.export($ctx)) {
                    OmegaToast.show$default(OmegaToast.INSTANCE, "正在打包诊断日志…", null, 2, null);
                } else {
                    OmegaToast.INSTANCE.show("导出失败", OmegaToastData.Tone.BAD);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaSettingsScreen$lambda$60$lambda$59(List $groups, LazyListScope $this$OmegaPage) {
                Intrinsics.checkNotNullParameter($this$OmegaPage, "$this$OmegaPage");
                List $this$forEach$iv = $groups;
                for (Object element$iv : $this$forEach$iv) {
                    Pair pair = (Pair) element$iv;
                    final String g = (String) pair.component1();
                    final List rows = (List) pair.component2();
                    LazyListScope.item$default($this$OmegaPage, "h" + g, (Object) null, ComposableLambdaKt.composableLambdaInstance(-364562294, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaSettingsScreen$2$1$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter($this$item, "$this$item");
                            ComposerKt.sourceInformation($composer, "C442@23526L53:OmegaSetupScreens.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-364562294, $changed, -1, "com.omegabot.ui.OmegaSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:442)");
                            }
                            OmegaComponentsKt.SectionLabel(g, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(20), 0.0f, 2, (Object) null), $composer, 48, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 2, (Object) null);
                    LazyListScope.item$default($this$OmegaPage, "g" + g, (Object) null, ComposableLambdaKt.composableLambdaInstance(1561535361, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaSettingsScreen$2$1$1$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter($this$item, "$this$item");
                            ComposerKt.sourceInformation($composer, "C443@23614L19:OmegaSetupScreens.kt#ekthvz");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1561535361, $changed, -1, "com.omegabot.ui.OmegaSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:443)");
                            }
                            OmegaShellKt.OmegaRowGroup(rows, null, $composer, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 2, (Object) null);
                }
                return Unit.INSTANCE;
            }

            public static final void OmegaAppAccessScreen(final Function0<Unit> function0, Composer $composer, final int $changed) {
                Object obj;
                Intrinsics.checkNotNullParameter(function0, "onBack");
                Composer $composer2 = $composer.startRestartGroup(1278936684);
                ComposerKt.sourceInformation($composer2, "C(OmegaAppAccessScreen)456@23966L7,457@24001L7,458@24025L99,459@24182L67,459@24141L108,466@24445L16,467@24492L1706,467@24466L1732:OmegaSetupScreens.kt#ekthvz");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1278936684, $dirty2, -1, "com.omegabot.ui.OmegaAppAccessScreen (OmegaSetupScreens.kt:455)");
                    }
                    CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Context ctx = (Context) objConsume;
                    CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalOmegaSkin();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer2.consume(this_$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    final OmegaSkin s = (OmegaSkin) objConsume2;
                    $composer2.startReplaceGroup(-855959374);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    Object it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        try {
                            Result.Companion companion = Result.Companion;
                            MikaHost applicationContext = ctx.getApplicationContext();
                            MikaHost mikaHost = applicationContext instanceof MikaHost ? applicationContext : null;
                            obj = Result.constructor-impl(mikaHost != null ? mikaHost.getAppAccess() : null);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        Object value$iv = (AppAccessStore) obj;
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    final AppAccessStore store = (AppAccessStore) it$iv;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-855954382);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    boolean invalid$iv = $composer2.changedInstance(ctx);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = (Function2) new OmegaSetupScreensKt$OmegaAppAccessScreen$apps$2$1(ctx, null);
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer2.endReplaceGroup();
                    final State apps$delegate = SnapshotStateKt.produceState((Object) null, (Function2) it$iv2, $composer2, 6);
                    $composer2.startReplaceGroup(-855951984);
                    ComposerKt.sourceInformation($composer2, "461@24309L85,461@24283L111");
                    if (store == null) {
                        $composer2.startReplaceGroup(-855950300);
                        ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                        Object it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda11
                                public final Object invoke(Object obj2) {
                                    return OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$67$lambda$66((LazyListScope) obj2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer2.endReplaceGroup();
                        OmegaScreensKt.OmegaPage("应用接入", function0, null, (Function1) it$iv3, $composer2, (($dirty2 << 3) & 112) | 3078, 4);
                        $composer2.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda20
                                public final Object invoke(Object obj2, Object obj3) {
                                    return OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$68(function0, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    $composer2.endReplaceGroup();
                    final State state$delegate = SnapshotStateKt.collectAsState(store.getState(), (CoroutineContext) null, $composer2, 0, 1);
                    $composer2.startReplaceGroup(-855942823);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                    boolean invalid$iv2 = $composer2.changed(s) | $composer2.changed(state$delegate) | $composer2.changedInstance(store) | $composer2.changed(apps$delegate);
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda21
                            public final Object invoke(Object obj2) {
                                return OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$75$lambda$74(s, state$delegate, store, apps$delegate, (LazyListScope) obj2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                        it$iv4 = value$iv4;
                    }
                    $composer2.endReplaceGroup();
                    OmegaScreensKt.OmegaPage("应用接入", function0, null, (Function1) it$iv4, $composer2, (($dirty2 << 3) & 112) | 6, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda22
                        public final Object invoke(Object obj2, Object obj3) {
                            return OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$76(function0, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }

            private static final List<LaunchableApp> OmegaAppAccessScreen$lambda$65(State<? extends List<LaunchableApp>> state) {
                Object thisObj$iv = state.getValue();
                return (List) thisObj$iv;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaAppAccessScreen$lambda$67$lambda$66(LazyListScope $this$OmegaPage) {
                Intrinsics.checkNotNullParameter($this$OmegaPage, "$this$OmegaPage");
                LazyListScope.item$default($this$OmegaPage, (Object) null, (Object) null, ComposableSingletons$OmegaSetupScreensKt.INSTANCE.m40getLambda1$app_githubDebug(), 3, (Object) null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final AppAccessState OmegaAppAccessScreen$lambda$69(State<AppAccessState> state) {
                Object thisObj$iv = state.getValue();
                return (AppAccessState) thisObj$iv;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit OmegaAppAccessScreen$lambda$75$lambda$74(final OmegaSkin $s, final State $state$delegate, final AppAccessStore $store, State $apps$delegate, LazyListScope $this$OmegaPage) {
                Intrinsics.checkNotNullParameter($this$OmegaPage, "$this$OmegaPage");
                LazyListScope.item$default($this$OmegaPage, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-684853255, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C469@24521L147:OmegaSetupScreens.kt#ekthvz");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-684853255, $changed, -1, "com.omegabot.ui.OmegaAppAccessScreen.<anonymous>.<anonymous>.<anonymous> (OmegaSetupScreens.kt:469)");
                            }
                            TextKt.Text--4IGK_g("关掉的应用，Agent 不会打开、读取或操作。默认全部允许。", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(24), Dp.constructor-impl(6)), $s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer, 54, 0, 65528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }), 3, (Object) null);
                if (!OmegaAppAccessScreen$lambda$69($state$delegate).getAvailable()) {
                    LazyListScope.item$default($this$OmegaPage, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1364057794, true, new OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$2($store)), 3, (Object) null);
                    return Unit.INSTANCE;
                }
                if (!OmegaAppAccessScreen$lambda$69($state$delegate).getBlocked().isEmpty()) {
                    LazyListScope.item$default($this$OmegaPage, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1540226073, true, new OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$3($s, $store, $state$delegate)), 3, (Object) null);
                }
                final List<LaunchableApp> listOmegaAppAccessScreen$lambda$65 = OmegaAppAccessScreen$lambda$65($apps$delegate);
                if (listOmegaAppAccessScreen$lambda$65 == null) {
                    LazyListScope.items$default($this$OmegaPage, 8, (Function1) null, (Function1) null, ComposableSingletons$OmegaSetupScreensKt.INSTANCE.m41getLambda2$app_githubDebug(), 6, (Object) null);
                } else {
                    final Function1 key$iv = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj) {
                            return OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$75$lambda$74$lambda$70((LaunchableApp) obj);
                        }
                    };
                    final Function1 contentType$iv = new Function1() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$lambda$75$lambda$74$$inlined$items$default$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return m328invoke((LaunchableApp) p1);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final Void m328invoke(LaunchableApp launchableApp) {
                            return null;
                        }
                    };
                    $this$OmegaPage.items(listOmegaAppAccessScreen$lambda$65.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$lambda$75$lambda$74$$inlined$items$default$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv.invoke(listOmegaAppAccessScreen$lambda$65.get(index));
                        }
                    }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$lambda$75$lambda$74$$inlined$items$default$3
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }

                        public final Object invoke(int index) {
                            return contentType$iv.invoke(listOmegaAppAccessScreen$lambda$65.get(index));
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$lambda$75$lambda$74$$inlined$items$default$4
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                            invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                            Function0 factory$iv$iv$iv;
                            ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                            int $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed($this$items) ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changed(it) ? 32 : 16;
                            }
                            if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                                }
                                int $changed2 = $dirty & 14;
                                final LaunchableApp a = (LaunchableApp) listOmegaAppAccessScreen$lambda$65.get(it);
                                $composer.startReplaceGroup(-1763615519);
                                ComposerKt.sourceInformation($composer, "C*489@25464L704:OmegaSetupScreens.kt#ekthvz");
                                boolean allowed = !OmegaSetupScreensKt.OmegaAppAccessScreen$lambda$69($state$delegate).getBlocked().contains(a.getPkg());
                                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24), Dp.constructor-impl(8));
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv = (390 << 3) & 112;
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
                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int $changed3 = ((390 >> 6) & 112) | 6;
                                final RowScope $this$OmegaAppAccessScreen_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473_u24lambda_u2472 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, -963124774, "C490@25608L18,491@25647L29,492@25697L131,495@25914L54,496@26018L109,493@25849L301:OmegaSetupScreens.kt#ekthvz");
                                OmegaDisplaysKt.AppIcon(a.getPkg(), 36, $composer, 48, 0);
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), $composer, 6);
                                TextKt.Text--4IGK_g(a.getLabel(), RowScope.weight$default($this$OmegaAppAccessScreen_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473_u24lambda_u2472, Modifier.Companion, 1.0f, false, 2, (Object) null), $s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, OmegaType.INSTANCE.getRow(), $composer, 0, 3120, 55288);
                                $composer.startReplaceGroup(-1970721887);
                                ComposerKt.sourceInformation($composer, "CC(remember):OmegaSetupScreens.kt#9igjgp");
                                boolean invalid$iv = (((($changed3 & 14) ^ 6) > 4 && $composer.changed($this$OmegaAppAccessScreen_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473_u24lambda_u2472)) || ($changed3 & 6) == 4) | $composer.changedInstance($store) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(a)) || ($changed2 & 48) == 32);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    final AppAccessStore appAccessStore = $store;
                                    Object value$iv = (Function1) new Function1<Boolean, Unit>() { // from class: com.omegabot.ui.OmegaSetupScreensKt$OmegaAppAccessScreen$3$1$5$1$1$1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            invoke(((Boolean) p1).booleanValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(boolean on) {
                                            RowScope rowScope = $this$OmegaAppAccessScreen_u24lambda_u2475_u24lambda_u2474_u24lambda_u2473_u24lambda_u2472;
                                            AppAccessStore appAccessStore2 = appAccessStore;
                                            LaunchableApp launchableApp = a;
                                            try {
                                                Result.Companion companion = Result.Companion;
                                                appAccessStore2.setBlocked(launchableApp.getPkg(), !on);
                                                Result.constructor-impl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                Result.Companion companion2 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                SwitchKt.Switch(allowed, (Function1) it$iv, (Modifier) null, (Function2) null, false, SwitchDefaults.INSTANCE.colors-V1nXRL4($s.m393getOnAccent0d7_KjU(), $s.m382getAccent0d7_KjU(), 0L, 0L, 0L, Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 196608, SwitchDefaults.$stable << 18, 65500), (MutableInteractionSource) null, $composer, 0, 92);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    }));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object OmegaAppAccessScreen$lambda$75$lambda$74$lambda$70(LaunchableApp it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getPkg();
            }
        }
