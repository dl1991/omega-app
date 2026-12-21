package com.openminis.app.ui.glass;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.ListItemDefaults;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RadioButtonColors;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BackdropSettingsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes19.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a;\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\r\u001a3\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002"}, d2 = {"BackdropSettingsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ModeRow", "mode", "Lcom/openminis/app/ui/glass/BackdropMode;", "title", "", "desc", "current", "onClick", "(Lcom/openminis/app/ui/glass/BackdropMode;IILcom/openminis/app/ui/glass/BackdropMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ChoiceRow", "selected", "", "(ZIILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "settings", "Lcom/openminis/app/ui/glass/GlassSettings;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackdropSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackdropSettingsScreen$lambda$6(Function0 function0, int i, Composer composer, int i2) {
        BackdropSettingsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChoiceRow$lambda$10(boolean z, int i, int i2, Function0 function0, int i3, Composer composer, int i4) {
        ChoiceRow(z, i, i2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModeRow$lambda$7(BackdropMode backdropMode, int i, int i2, BackdropMode backdropMode2, Function0 function0, int i3, Composer composer, int i4) {
        ModeRow(backdropMode, i, i2, backdropMode2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final void BackdropSettingsScreen(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-847241166);
        ComposerKt.sourceInformation($composer3, "C(BackdropSettingsScreen)62@2678L7,63@2706L46,63@2753L16,64@2786L24,65@2905L476,65@2828L553,76@3402L92,79@3527L367,89@3902L3354,78@3500L3756:BackdropSettingsScreen.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-847241166, $dirty2, -1, "com.openminis.app.ui.glass.BackdropSettingsScreen (BackdropSettingsScreen.kt:61)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(511083913);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(context);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = GlassPrefs.INSTANCE.flow(context);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            State settings$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv, (CoroutineContext) null, $composer3, 0, 1);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ActivityResultContract pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            $composer3.startReplaceGroup(511090711);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(scope) | $composer3.changedInstance(context);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$3$lambda$2(scope, context, (Uri) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            final ManagedActivityResultLauncher picker = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) it$iv2, $composer3, 0);
            $composer3.startReplaceGroup(511106231);
            ComposerKt.sourceInformation($composer3, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changedInstance(picker);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$5$lambda$4(picker);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 pickPhoto = (Function0) it$iv3;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(855171574, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt.BackdropSettingsScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C82@3684L185,80@3557L327:BackdropSettingsScreen.kt#ffyv6g");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(855171574, $changed2, -1, "com.openminis.app.ui.glass.BackdropSettingsScreen.<anonymous> (BackdropSettingsScreen.kt:80)");
                        }
                        Function2<Composer, Integer, Unit> function2M36getLambda1$app_githubDebug = ComposableSingletons$BackdropSettingsScreenKt.INSTANCE.m36getLambda1$app_githubDebug();
                        final Function0<Unit> function1 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M36getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1539995012, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt.BackdropSettingsScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C83@3706L145:BackdropSettingsScreen.kt#ffyv6g");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1539995012, $changed3, -1, "com.openminis.app.ui.glass.BackdropSettingsScreen.<anonymous>.<anonymous> (BackdropSettingsScreen.kt:83)");
                                    }
                                    IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BackdropSettingsScreenKt.INSTANCE.m37getLambda2$app_githubDebug(), $composer5, 196608, 30);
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
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1200936831, true, new AnonymousClass2(context, settings$delegate, pickPhoto), $composer3, 54), $composer3, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$6(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlassSettings BackdropSettingsScreen$lambda$1(State<GlassSettings> state) {
        Object thisObj$iv = state.getValue();
        return (GlassSettings) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackdropSettingsScreen$lambda$3$lambda$2(CoroutineScope $scope, Context $context, Uri uri) {
        if (uri == null) {
            return Unit.INSTANCE;
        }
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new BackdropSettingsScreenKt$BackdropSettingsScreen$picker$1$1$1($context, uri, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackdropSettingsScreen$lambda$5$lambda$4(ManagedActivityResultLauncher $picker) {
        $picker.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, (ActivityResultContracts.PickVisualMedia.DefaultTab) null, 14, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: BackdropSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $pickPhoto;
        final /* synthetic */ State<GlassSettings> $settings$delegate;

        AnonymousClass2(Context context, State<GlassSettings> state, Function0<Unit> function0) {
            this.$context = context;
            this.$settings$delegate = state;
            this.$pickPhoto = function0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(PaddingValues padding, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C94@4049L21,90@3923L3327:BackdropSettingsScreen.kt#ffyv6g");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200936831, $dirty, -1, "com.openminis.app.ui.glass.BackdropSettingsScreen.<anonymous> (BackdropSettingsScreen.kt:90)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            final Context context = this.$context;
            final State<GlassSettings> state = this.$settings$delegate;
            final Function0<Unit> function0 = this.$pickPhoto;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -50727459, "C98@4187L271,106@4471L29,107@4585L11,107@4547L61,109@4643L44,110@4727L10,111@4788L11,108@4621L289,114@5027L99,114@4923L203,117@5243L99,117@5139L203,121@5377L47,122@5464L10,123@5525L11,120@5355L292,126@5768L103,126@5660L211,129@5986L150,129@5884L252,132@6251L101,132@6149L203,135@6365L289,141@6689L34,142@6763L10,143@6824L11,140@6667L264,148@7022L56,146@6944L253,152@7210L30:BackdropSettingsScreen.kt#ffyv6g");
            Modifier modifier$iv2 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(180)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getLarge-D9Ej5fM()));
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
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1212761726, "C104@4403L41:BackdropSettingsScreen.kt#ffyv6g");
            GlassThemeKt.GlassStyleTheme(ComposableSingletons$BackdropSettingsScreenKt.INSTANCE.m38getLambda3$app_githubDebug(), $composer, 6);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            ListItemDefaults.INSTANCE.colors-J08w3-E(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, ListItemDefaults.$stable << 27, 510);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_section_style, $composer, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(4), 4, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 48, 0, 65528);
            boolean z = BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1(state).getStyle() == GlassStyle.DUSK;
            int i5 = R.string.glass_style_dusk;
            int i6 = R.string.glass_style_dusk_desc;
            $composer.startReplaceGroup(-278707108);
            ComposerKt.sourceInformation($composer, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(context);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$3$lambda$2(context);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            BackdropSettingsScreenKt.ChoiceRow(z, i5, i6, (Function0) it$iv, $composer, 0);
            boolean z2 = BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1(state).getStyle() == GlassStyle.WARM;
            int i7 = R.string.glass_style_warm;
            int i8 = R.string.glass_style_warm_desc;
            $composer.startReplaceGroup(-278700196);
            ComposerKt.sourceInformation($composer, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(context);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$6$lambda$5(context);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            BackdropSettingsScreenKt.ChoiceRow(z2, i7, i8, (Function0) it$iv2, $composer, 0);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_section_backdrop, $composer, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(4), 4, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 48, 0, 65528);
            BackdropMode backdropMode = BackdropMode.AMBIENT;
            int i9 = R.string.glass_mode_ambient;
            int i10 = R.string.glass_mode_ambient_desc;
            BackdropMode mode = BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1(state).getMode();
            $composer.startReplaceGroup(-278683392);
            ComposerKt.sourceInformation($composer, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(context);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$9$lambda$8(context);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            BackdropSettingsScreenKt.ModeRow(backdropMode, i9, i10, mode, (Function0) it$iv3, $composer, 6);
            BackdropMode backdropMode2 = BackdropMode.PHOTO;
            int i11 = R.string.glass_mode_photo;
            int i12 = R.string.glass_mode_photo_desc;
            BackdropMode mode2 = BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1(state).getMode();
            $composer.startReplaceGroup(-278676369);
            ComposerKt.sourceInformation($composer, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(state) | $composer.changed(function0) | $composer.changedInstance(context);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$12$lambda$11(function0, context, state);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            BackdropSettingsScreenKt.ModeRow(backdropMode2, i11, i12, mode2, (Function0) it$iv4, $composer, 6);
            BackdropMode backdropMode3 = BackdropMode.PLAIN;
            int i13 = R.string.glass_mode_plain;
            int i14 = R.string.glass_mode_plain_desc;
            BackdropMode mode3 = BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1(state).getMode();
            $composer.startReplaceGroup(-278667938);
            ComposerKt.sourceInformation($composer, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer.changedInstance(context);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$15$lambda$14(context);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            BackdropSettingsScreenKt.ModeRow(backdropMode3, i13, i14, mode3, (Function0) it$iv5, $composer, 6);
            ButtonKt.FilledTonalButton(function0, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4), 0.0f, 0.0f, 12, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackdropSettingsScreenKt.INSTANCE.m39getLambda4$app_githubDebug(), $composer, 805306416, 508);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.glass_dim, $composer, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(20), 0.0f, 0.0f, 12, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 48, 0, 65528);
            float dim = BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1(state).getDim();
            ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 0.9f);
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            $composer.startReplaceGroup(-278643311);
            ComposerKt.sourceInformation($composer, "CC(remember):BackdropSettingsScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer.changedInstance(context);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$18$lambda$17(context, ((Float) obj).floatValue());
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            SliderKt.Slider(dim, (Function1) it$iv6, modifier, false, closedFloatingPointRangeRangeTo, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 384, 488);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), $composer, 6);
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
        public static final Unit invoke$lambda$19$lambda$3$lambda$2(Context $context) {
            GlassPrefs.INSTANCE.update($context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$3$lambda$2$lambda$1((GlassSettings) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$19$lambda$3$lambda$2$lambda$1(GlassSettings s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return s.copy((254 & 1) != 0 ? s.enabled : false, (254 & 2) != 0 ? s.mode : null, (254 & 4) != 0 ? s.photoPath : null, (254 & 8) != 0 ? s.dim : 0.0f, (254 & 16) != 0 ? s.style : GlassStyle.DUSK, (254 & 32) != 0 ? s.solidColor : 0, (254 & 64) != 0 ? s.fogOverPhoto : false, (254 & 128) != 0 ? s.motion : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$6$lambda$5(Context $context) {
            GlassPrefs.INSTANCE.update($context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$6$lambda$5$lambda$4((GlassSettings) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$19$lambda$6$lambda$5$lambda$4(GlassSettings s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return s.copy((254 & 1) != 0 ? s.enabled : false, (254 & 2) != 0 ? s.mode : null, (254 & 4) != 0 ? s.photoPath : null, (254 & 8) != 0 ? s.dim : 0.0f, (254 & 16) != 0 ? s.style : GlassStyle.WARM, (254 & 32) != 0 ? s.solidColor : 0, (254 & 64) != 0 ? s.fogOverPhoto : false, (254 & 128) != 0 ? s.motion : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$9$lambda$8(Context $context) {
            GlassPrefs.INSTANCE.update($context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda11
                public final Object invoke(Object obj) {
                    return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$9$lambda$8$lambda$7((GlassSettings) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$19$lambda$9$lambda$8$lambda$7(GlassSettings s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return s.copy((254 & 1) != 0 ? s.enabled : false, (254 & 2) != 0 ? s.mode : BackdropMode.AMBIENT, (254 & 4) != 0 ? s.photoPath : null, (254 & 8) != 0 ? s.dim : 0.0f, (254 & 16) != 0 ? s.style : null, (254 & 32) != 0 ? s.solidColor : 0, (254 & 64) != 0 ? s.fogOverPhoto : false, (254 & 128) != 0 ? s.motion : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$12$lambda$11(Function0 $pickPhoto, Context $context, State $settings$delegate) {
            if (BackdropSettingsScreenKt.BackdropSettingsScreen$lambda$1($settings$delegate).getPhotoPath() == null) {
                $pickPhoto.invoke();
            } else {
                GlassPrefs.INSTANCE.update($context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj) {
                        return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$12$lambda$11$lambda$10((GlassSettings) obj);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$19$lambda$12$lambda$11$lambda$10(GlassSettings s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return s.copy((254 & 1) != 0 ? s.enabled : false, (254 & 2) != 0 ? s.mode : BackdropMode.PHOTO, (254 & 4) != 0 ? s.photoPath : null, (254 & 8) != 0 ? s.dim : 0.0f, (254 & 16) != 0 ? s.style : null, (254 & 32) != 0 ? s.solidColor : 0, (254 & 64) != 0 ? s.fogOverPhoto : false, (254 & 128) != 0 ? s.motion : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$15$lambda$14(Context $context) {
            GlassPrefs.INSTANCE.update($context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda9
                public final Object invoke(Object obj) {
                    return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$15$lambda$14$lambda$13((GlassSettings) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$19$lambda$15$lambda$14$lambda$13(GlassSettings s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return s.copy((254 & 1) != 0 ? s.enabled : false, (254 & 2) != 0 ? s.mode : BackdropMode.PLAIN, (254 & 4) != 0 ? s.photoPath : null, (254 & 8) != 0 ? s.dim : 0.0f, (254 & 16) != 0 ? s.style : null, (254 & 32) != 0 ? s.solidColor : 0, (254 & 64) != 0 ? s.fogOverPhoto : false, (254 & 128) != 0 ? s.motion : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$18$lambda$17(Context $context, final float v) {
            GlassPrefs.INSTANCE.update($context, new Function1() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$BackdropSettingsScreen$2$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return BackdropSettingsScreenKt.AnonymousClass2.invoke$lambda$19$lambda$18$lambda$17$lambda$16(v, (GlassSettings) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GlassSettings invoke$lambda$19$lambda$18$lambda$17$lambda$16(float $v, GlassSettings it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.copy((254 & 1) != 0 ? it.enabled : false, (254 & 2) != 0 ? it.mode : null, (254 & 4) != 0 ? it.photoPath : null, (254 & 8) != 0 ? it.dim : $v, (254 & 16) != 0 ? it.style : null, (254 & 32) != 0 ? it.solidColor : 0, (254 & 64) != 0 ? it.fogOverPhoto : false, (254 & 128) != 0 ? it.motion : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModeRow(final BackdropMode mode, final int title, final int desc, final BackdropMode current, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1651486942);
        ComposerKt.sourceInformation($composer2, "C(ModeRow)P(2,4,1)159@7385L48:BackdropSettingsScreen.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(mode) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(desc) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(current) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1651486942, $dirty2, -1, "com.openminis.app.ui.glass.ModeRow (BackdropSettingsScreen.kt:159)");
            }
            ChoiceRow(mode == current, title, desc, function0, $composer2, ($dirty2 & 112) | ($dirty2 & 896) | (($dirty2 >> 3) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return BackdropSettingsScreenKt.ModeRow$lambda$7(mode, title, desc, current, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChoiceRow(final boolean selected, final int title, final int desc, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(881334872);
        ComposerKt.sourceInformation($composer2, "C(ChoiceRow)P(2,3)163@7538L636:BackdropSettingsScreen.kt#ffyv6g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(desc) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(881334872, $dirty2, -1, "com.openminis.app.ui.glass.ChoiceRow (BackdropSettingsScreen.kt:162)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1485344334, "C171@7833L51,172@7893L28,173@7930L238:BackdropSettingsScreen.kt#ffyv6g");
            RadioButtonKt.RadioButton(selected, function0, (Modifier) null, false, (RadioButtonColors) null, (MutableInteractionSource) null, $composer2, ($dirty2 & 14) | (($dirty2 >> 6) & 112), 60);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1864350803, "C174@7956L21,174@8001L10,174@7951L71,175@8040L20,175@8084L10,175@8129L11,175@8035L123:BackdropSettingsScreen.kt#ffyv6g");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(title, $composer2, ($dirty2 >> 3) & 14), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 0, 65534);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(desc, $composer2, ($dirty2 >> 6) & 14), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.glass.BackdropSettingsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return BackdropSettingsScreenKt.ChoiceRow$lambda$10(selected, title, desc, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
