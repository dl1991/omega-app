package com.openminis.app.ui.sandbox;

import android.content.Context;
import android.text.format.Formatter;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CancelKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.mibot.cap.phone.a11y.WheelDriver;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SettingsSectionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: RootfsManagementScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\r\u001a$\u0010\u000e\u001a\u00020\u000f*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0002¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"RootfsManagementScreen", "", "onBack", "Lkotlin/Function0;", "onBrowseFiles", "onMirrorCategoryClick", "Lkotlin/Function1;", "Lcom/openminis/app/ui/sandbox/MirrorCategory;", "viewModel", "Lcom/openminis/app/ui/sandbox/RootfsManagementViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/openminis/app/ui/sandbox/RootfsManagementViewModel;Landroidx/compose/runtime/Composer;II)V", "transparentListItemColors", "Landroidx/compose/material3/ListItemColors;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ListItemColors;", "clickableListItem", "Landroidx/compose/ui/Modifier;", "enabled", "", "onClick", "app_githubDebug", "state", "Lcom/openminis/app/ui/sandbox/RootfsManagementUiState;", "showResetDialog", "showResetBackupDialog"}, k = 2, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class RootfsManagementScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootfsManagementScreen$lambda$14(Function0 function0, Function0 function1, Function1 function2, RootfsManagementViewModel rootfsManagementViewModel, int i, int i2, Composer composer, int i3) {
        RootfsManagementScreen(function0, function1, function2, rootfsManagementViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootfsManagementScreen$lambda$1$lambda$0(MirrorCategory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void RootfsManagementScreen(final Function0<Unit> function0, final Function0<Unit> function1, Function1<? super MirrorCategory, Unit> function2, RootfsManagementViewModel viewModel, Composer $composer, final int $changed, final int i) {
        Function1<? super MirrorCategory, Unit> function3;
        RootfsManagementViewModel viewModel2;
        Function1<? super MirrorCategory, Unit> function4;
        RootfsManagementViewModel viewModel3;
        String str;
        Context context;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onBrowseFiles");
        Composer $composer2 = $composer.startRestartGroup(678701782);
        ComposerKt.sourceInformation($composer2, "C(RootfsManagementScreen)66@2980L16,67@3028L7,69@3064L34,70@3132L34,72@3193L42,72@3172L63,79@3478L11,81@3544L490,93@4078L10631,80@3517L11192,342@15632L33,347@15904L347,355@16281L177,341@15588L881:RootfsManagementScreen.kt#ov3rmr");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function3 = function2;
        } else if (($changed & 384) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        } else {
            function3 = function2;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                viewModel2 = viewModel;
                int i3 = $composer2.changedInstance(viewModel2) ? 2048 : 1024;
                $dirty |= i3;
            } else {
                viewModel2 = viewModel;
            }
            $dirty |= i3;
        } else {
            viewModel2 = viewModel;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "63@2881L2,64@2928L11");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if (i2 != 0) {
                    $composer2.startReplaceGroup(1674177675);
                    ComposerKt.sourceInformation($composer2, "CC(remember):RootfsManagementScreen.kt#9igjgp");
                    Object it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return RootfsManagementScreenKt.RootfsManagementScreen$lambda$1$lambda$0((MirrorCategory) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    function4 = (Function1) it$iv;
                    $composer2.endReplaceGroup();
                } else {
                    function4 = function3;
                }
                if ((i & 8) != 0) {
                    ComposerKt.sourceInformationMarkerStart($composer2, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
                    HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, 6);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras extras$iv = current instanceof HasDefaultViewModelProviderFactory ? current.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
                    ViewModel viewModel4 = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(RootfsManagementViewModel.class), current, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer2, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | ((0 << 3) & 57344), 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    viewModel3 = (RootfsManagementViewModel) viewModel4;
                    $dirty &= -7169;
                } else {
                    viewModel3 = viewModel;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                }
                function4 = function3;
                viewModel3 = viewModel2;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(678701782, $dirty, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen (RootfsManagementScreen.kt:65)");
            }
            final State state$delegate = SnapshotStateKt.collectAsState(viewModel3.getUiState(), (CoroutineContext) null, $composer2, 0, 1);
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context2 = (Context) objConsume;
            $composer2.startReplaceGroup(1674183563);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState showResetDialog$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1674185739);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState showResetBackupDialog$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1674187699);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(viewModel3) | $composer2.changedInstance(context2);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new RootfsManagementScreenKt$RootfsManagementScreen$2$1(viewModel3, context2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv4, $composer2, 6);
            final long groupedBg = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLowest-0d7_KjU();
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(543216794, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt.RootfsManagementScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C84@3704L217,89@3966L43,82@3574L450:RootfsManagementScreen.kt#ov3rmr");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(543216794, $changed2, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous> (RootfsManagementScreen.kt:82)");
                        }
                        Function2<Composer, Integer, Unit> function2M90getLambda1$app_githubDebug = ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m90getLambda1$app_githubDebug();
                        final Function0<Unit> function5 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M90getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1196156640, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt.RootfsManagementScreen.3.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C85@3726L177:RootfsManagementScreen.kt#ov3rmr");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1196156640, $changed3, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous> (RootfsManagementScreen.kt:85)");
                                    }
                                    IconButtonKt.IconButton(function5, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m101getLambda2$app_githubDebug(), $composer4, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(groupedBg, 0L, 0L, 0L, 0L, $composer3, TopAppBarDefaults.$stable << 15, 30), (TopAppBarScrollBehavior) null, $composer3, 390, 186);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54);
            final Function1<? super MirrorCategory, Unit> function5 = function4;
            final RootfsManagementViewModel rootfsManagementViewModel = viewModel3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, function2RememberComposableLambda, (Function2) null, (Function2) null, (Function2) null, 0, groupedBg, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1717192411, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt.RootfsManagementScreen.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PaddingValues padding, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    ComposerKt.sourceInformation($composer3, "C99@4275L21,94@4099L10604:RootfsManagementScreen.kt#ov3rmr");
                    int $dirty2 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty2 |= $composer3.changed(padding) ? 4 : 2;
                    }
                    if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1717192411, $dirty2, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous> (RootfsManagementScreen.kt:94)");
                        }
                        Modifier modifier$iv = ScrollKt.verticalScroll$default(BackgroundKt.background-bw27NRU$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), groupedBg, (Shape) null, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        final State<RootfsManagementUiState> state = state$delegate;
                        final Context context3 = context2;
                        final Function0<Unit> function6 = function1;
                        final Function1<MirrorCategory, Unit> function7 = function5;
                        RootfsManagementViewModel rootfsManagementViewModel2 = rootfsManagementViewModel;
                        MutableState<Boolean> mutableState = showResetDialog$delegate;
                        MutableState<Boolean> mutableState2 = showResetBackupDialog$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv);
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
                        int i4 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i5 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1634689702, "C101@4323L40,104@4439L46,104@4487L2220,104@4415L2292,182@8262L47,182@8238L130,187@8445L47,187@8494L3269,187@8421L3342,289@13385L44,289@13361L1277,314@14652L41:RootfsManagementScreen.kt#ov3rmr");
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_status_section, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(306726282, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer4, "C107@4650L458,117@5139L27,105@4505L680,120@5247L20,123@5436L510,133@5981L27,121@5288L743,135@6052L20,138@6243L347,146@6625L27,136@6093L582:RootfsManagementScreen.kt#ov3rmr");
                                if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(306726282, $changed3, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:105)");
                                    }
                                    Function2<Composer, Integer, Unit> function2M112getLambda3$app_githubDebug = ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m112getLambda3$app_githubDebug();
                                    final State<RootfsManagementUiState> state2 = state;
                                    ListItemKt.ListItem-HXNGIdc(function2M112getLambda3$app_githubDebug, (Modifier) null, (Function2) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(423263533, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$1.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            invoke((Composer) p1, ((Number) p2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer5, int $changed4) {
                                            long j;
                                            ComposerKt.sourceInformation($composer5, "C108@4676L410:RootfsManagementScreen.kt#ov3rmr");
                                            if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(423263533, $changed4, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:108)");
                                                }
                                                ImageVector checkCircle = RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state2).isInstalled() ? CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE) : CancelKt.getCancel(Icons.Filled.INSTANCE);
                                                if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state2).isInstalled()) {
                                                    $composer5.startReplaceGroup(-2030372148);
                                                    ComposerKt.sourceInformation($composer5, "112@4943L11");
                                                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                                    $composer5.endReplaceGroup();
                                                    j = j2;
                                                } else {
                                                    $composer5.startReplaceGroup(-2030368982);
                                                    ComposerKt.sourceInformation($composer5, "114@5042L11");
                                                    long j3 = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getError-0d7_KjU();
                                                    $composer5.endReplaceGroup();
                                                    j = j3;
                                                }
                                                IconKt.Icon-ww6aTOc(checkCircle, (String) null, (Modifier) null, j, $composer5, 48, 4);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer5.skipToGroupEnd();
                                        }
                                    }, $composer4, 54), RootfsManagementScreenKt.transparentListItemColors($composer4, 0), 0.0f, 0.0f, $composer4, 196614, 414);
                                    if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state).isInstalled()) {
                                        SettingsSectionKt.SettingsRowDivider((Modifier) null, $composer4, 0, 1);
                                        Function2<Composer, Integer, Unit> function2M114getLambda4$app_githubDebug = ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m114getLambda4$app_githubDebug();
                                        final Context context4 = context3;
                                        final State<RootfsManagementUiState> state3 = state;
                                        ListItemKt.ListItem-HXNGIdc(function2M114getLambda4$app_githubDebug, (Modifier) null, (Function2) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1579634680, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$1.2
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer5, int $changed4) {
                                                ComposerKt.sourceInformation($composer5, "C:RootfsManagementScreen.kt#ov3rmr");
                                                if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-1579634680, $changed4, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:124)");
                                                    }
                                                    if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state3).getRootfsSize() > 0) {
                                                        $composer5.startReplaceGroup(1483514021);
                                                        ComposerKt.sourceInformation($composer5, "127@5679L11,125@5526L216");
                                                        String fileSize = Formatter.formatFileSize(context4, RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state3).getRootfsSize());
                                                        Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
                                                        TextKt.Text--4IGK_g(fileSize, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 0, 0, 131066);
                                                        $composer5.endReplaceGroup();
                                                    } else {
                                                        $composer5.startReplaceGroup(1483793455);
                                                        ComposerKt.sourceInformation($composer5, "130@5812L78");
                                                        ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, Dp.constructor-impl(2), 0L, 0, $composer5, 390, 26);
                                                        $composer5.endReplaceGroup();
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer5.skipToGroupEnd();
                                            }
                                        }, $composer4, 54), RootfsManagementScreenKt.transparentListItemColors($composer4, 0), 0.0f, 0.0f, $composer4, 196614, 414);
                                        SettingsSectionKt.SettingsRowDivider((Modifier) null, $composer4, 0, 1);
                                        Function2<Composer, Integer, Unit> function2M115getLambda5$app_githubDebug = ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m115getLambda5$app_githubDebug();
                                        final State<RootfsManagementUiState> state4 = state;
                                        ListItemKt.ListItem-HXNGIdc(function2M115getLambda5$app_githubDebug, (Modifier) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1185714051, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$1.3
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer5, int $changed4) {
                                                ComposerKt.sourceInformation($composer5, "C141@6383L10,142@6459L11,139@6273L291:RootfsManagementScreen.kt#ov3rmr");
                                                if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-1185714051, $changed4, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:139)");
                                                    }
                                                    TextKt.Text--4IGK_g(RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state4).getRootfsPath(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodySmall(), $composer5, 0, 3072, 57338);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer5.skipToGroupEnd();
                                            }
                                        }, $composer4, 54), (Function2) null, (Function2) null, RootfsManagementScreenKt.transparentListItemColors($composer4, 0), 0.0f, 0.0f, $composer4, 3078, 438);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 384, 2);
                        $composer3.startReplaceGroup(-1161042925);
                        ComposerKt.sourceInformation($composer3, "153@6828L46,153@6876L895,153@6804L967,174@7856L47,174@7905L94,174@7832L167");
                        if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state).isInstalled()) {
                            SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_browse_section, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1864751951, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed3) {
                                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer4, "C169@7703L27,154@6898L855:RootfsManagementScreen.kt#ov3rmr");
                                    if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1864751951, $changed3, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:154)");
                                        }
                                        ListItemKt.ListItem-HXNGIdc(ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m116getLambda6$app_githubDebug(), RootfsManagementScreenKt.clickableListItem$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, function6, 1, null), (Function2) null, (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m117getLambda7$app_githubDebug(), ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m118getLambda8$app_githubDebug(), RootfsManagementScreenKt.transparentListItemColors($composer4, 0), 0.0f, 0.0f, $composer4, 221190, 396);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 384, 2);
                            SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_mirrors_section, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1316940408, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$3
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed3) {
                                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer4, "C175@7927L54:RootfsManagementScreen.kt#ov3rmr");
                                    if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                        $composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1316940408, $changed3, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:175)");
                                    }
                                    MirrorSettingsScreenKt.MirrorsSectionView(function7, $composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer3, 54), $composer3, 384, 2);
                        }
                        $composer3.endReplaceGroup();
                        SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_network_section, $composer3, 0), (Modifier) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m119getLambda9$app_githubDebug(), $composer3, 384, 2);
                        SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_actions_section, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(2046826578, true, new RootfsManagementScreenKt$RootfsManagementScreen$4$1$4(rootfsManagementViewModel2, context3, state, mutableState, mutableState2), $composer3, 54), $composer3, 384, 2);
                        $composer3.startReplaceGroup(-1160880218);
                        ComposerKt.sourceInformation($composer3, "255@11884L48,255@11934L765,255@11860L839");
                        if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state).isProcessing()) {
                            SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_progress_section, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-979846024, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$5
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed3) {
                                    Function2 function2RememberComposableLambda2;
                                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer4, "C257@12008L29,269@12631L27,256@11956L725:RootfsManagementScreen.kt#ov3rmr");
                                    if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-979846024, $changed3, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:256)");
                                        }
                                        final State<RootfsManagementUiState> state2 = state;
                                        Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1727296554, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$5.1
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer $composer5, int $changed4) {
                                                ComposerKt.sourceInformation($composer5, "C257@12010L25:RootfsManagementScreen.kt#ov3rmr");
                                                if (($changed4 & 3) == 2 && $composer5.getSkipping()) {
                                                    $composer5.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1727296554, $changed4, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:257)");
                                                }
                                                TextKt.Text--4IGK_g(RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state2).getStatusMessage(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, $composer4, 54);
                                        Float installProgress = RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state).getInstallProgress();
                                        $composer4.startReplaceGroup(851550431);
                                        ComposerKt.sourceInformation($composer4, "*259@12145L248");
                                        if (installProgress == null) {
                                            function2RememberComposableLambda2 = null;
                                        } else {
                                            float p = installProgress.floatValue();
                                            function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1840680531, true, new RootfsManagementScreenKt$RootfsManagementScreen$4$1$5$2$1(p), $composer4, 54);
                                        }
                                        $composer4.endReplaceGroup();
                                        ListItemKt.ListItem-HXNGIdc(function2RememberComposableLambda3, (Modifier) null, (Function2) null, function2RememberComposableLambda2, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m103getLambda21$app_githubDebug(), (Function2) null, RootfsManagementScreenKt.transparentListItemColors($composer4, 0), 0.0f, 0.0f, $composer4, 24582, 422);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 384, 2);
                        }
                        $composer3.endReplaceGroup();
                        final String msg = RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state).getResultMessage();
                        $composer3.startReplaceGroup(-1160850790);
                        ComposerKt.sourceInformation($composer3, "*275@12801L46,275@12849L448,275@12777L520");
                        if (msg != null) {
                            SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_result_section, $composer3, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-464741518, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$6$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer4, int $changed3) {
                                    long j;
                                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer4, "C278@12959L10,276@12871L408:RootfsManagementScreen.kt#ov3rmr");
                                    if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-464741518, $changed3, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:276)");
                                        }
                                        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium();
                                        if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(state).getLastOperationSuccess()) {
                                            $composer4.startReplaceGroup(-2030111508);
                                            ComposerKt.sourceInformation($composer4, "280@13088L11");
                                            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                            $composer4.endReplaceGroup();
                                            j = j2;
                                        } else {
                                            $composer4.startReplaceGroup(-2030108598);
                                            ComposerKt.sourceInformation($composer4, "282@13179L11");
                                            long j3 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU();
                                            $composer4.endReplaceGroup();
                                            j = j3;
                                        }
                                        TextKt.Text--4IGK_g(msg, PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodyMedium, $composer4, 48, 0, 65528);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 384, 2);
                        }
                        $composer3.endReplaceGroup();
                        SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_info_section, $composer3, 0), (Modifier) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m104getLambda22$app_githubDebug(), $composer3, 384, 2);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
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
            }, $composer2, 54), $composer2, 805306416, 445);
            $composer2.startReplaceGroup(1674557904);
            ComposerKt.sourceInformation($composer2, "321@14813L27,324@15037L290,332@15357L171,320@14769L770");
            if (RootfsManagementScreen$lambda$4(showResetDialog$delegate)) {
                $composer2.startReplaceGroup(1674559524);
                str = "CC(remember):RootfsManagementScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return RootfsManagementScreenKt.RootfsManagementScreen$lambda$11$lambda$10(showResetDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer2.endReplaceGroup();
                context = context2;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv5, ComposableLambdaKt.rememberComposableLambda(1716318505, true, new AnonymousClass6(viewModel3, context2, showResetDialog$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2106309145, true, new AnonymousClass7(showResetDialog$delegate), $composer2, 54), (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m107getLambda25$app_githubDebug(), ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m108getLambda26$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                str = "CC(remember):RootfsManagementScreen.kt#9igjgp";
                context = context2;
            }
            $composer2.endReplaceGroup();
            if (RootfsManagementScreen$lambda$7(showResetBackupDialog$delegate)) {
                $composer2.startReplaceGroup(1674585738);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return RootfsManagementScreenKt.RootfsManagementScreen$lambda$13$lambda$12(showResetBackupDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv6 = value$iv6;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv6, ComposableLambdaKt.rememberComposableLambda(-466304288, true, new AnonymousClass9(viewModel3, context, showResetBackupDialog$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1814437858, true, new AnonymousClass10(showResetBackupDialog$delegate), $composer2, 54), (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m111getLambda29$app_githubDebug(), ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m113getLambda30$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
            viewModel2 = viewModel3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super MirrorCategory, Unit> function6 = function3;
            final RootfsManagementViewModel rootfsManagementViewModel2 = viewModel2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return RootfsManagementScreenKt.RootfsManagementScreen$lambda$14(function0, function1, function6, rootfsManagementViewModel2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RootfsManagementUiState RootfsManagementScreen$lambda$2(State<RootfsManagementUiState> state) {
        Object thisObj$iv = state.getValue();
        return (RootfsManagementUiState) thisObj$iv;
    }

    private static final boolean RootfsManagementScreen$lambda$4(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RootfsManagementScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean RootfsManagementScreen$lambda$7(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RootfsManagementScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootfsManagementScreen$lambda$11$lambda$10(MutableState $showResetDialog$delegate) {
        RootfsManagementScreen$lambda$5($showResetDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsManagementScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $showResetDialog$delegate;
        final /* synthetic */ RootfsManagementViewModel $viewModel;

        AnonymousClass6(RootfsManagementViewModel rootfsManagementViewModel, Context context, MutableState<Boolean> mutableState) {
            this.$viewModel = rootfsManagementViewModel;
            this.$context = context;
            this.$showResetDialog$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C325@15081L136,325@15055L258:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1716318505, $changed, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous> (RootfsManagementScreen.kt:325)");
            }
            $composer.startReplaceGroup(-1060057456);
            ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changedInstance(this.$context);
            final RootfsManagementViewModel rootfsManagementViewModel = this.$viewModel;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$showResetDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$6$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return RootfsManagementScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(rootfsManagementViewModel, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m105getLambda23$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RootfsManagementViewModel $viewModel, Context $context, MutableState $showResetDialog$delegate) {
            RootfsManagementScreenKt.RootfsManagementScreen$lambda$5($showResetDialog$delegate, false);
            $viewModel.resetRootfs($context, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsManagementScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showResetDialog$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$showResetDialog$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showResetDialog$delegate) {
            RootfsManagementScreenKt.RootfsManagementScreen$lambda$5($showResetDialog$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C333@15401L27,333@15375L139:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2106309145, $changed, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous> (RootfsManagementScreen.kt:333)");
            }
            $composer.startReplaceGroup(-1060047325);
            ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showResetDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$7$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return RootfsManagementScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m106getLambda24$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootfsManagementScreen$lambda$13$lambda$12(MutableState $showResetBackupDialog$delegate) {
        RootfsManagementScreen$lambda$8($showResetBackupDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsManagementScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $showResetBackupDialog$delegate;
        final /* synthetic */ RootfsManagementViewModel $viewModel;

        AnonymousClass9(RootfsManagementViewModel rootfsManagementViewModel, Context context, MutableState<Boolean> mutableState) {
            this.$viewModel = rootfsManagementViewModel;
            this.$context = context;
            this.$showResetBackupDialog$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C348@15948L141,348@15922L315:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466304288, $changed, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous> (RootfsManagementScreen.kt:348)");
            }
            $composer.startReplaceGroup(-1060029707);
            ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changedInstance(this.$context);
            final RootfsManagementViewModel rootfsManagementViewModel = this.$viewModel;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$showResetBackupDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$9$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return RootfsManagementScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(rootfsManagementViewModel, context, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m109getLambda27$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RootfsManagementViewModel $viewModel, Context $context, MutableState $showResetBackupDialog$delegate) {
            RootfsManagementScreenKt.RootfsManagementScreen$lambda$8($showResetBackupDialog$delegate, false);
            $viewModel.resetRootfs($context, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsManagementScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showResetBackupDialog$delegate;

        AnonymousClass10(MutableState<Boolean> mutableState) {
            this.$showResetBackupDialog$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showResetBackupDialog$delegate) {
            RootfsManagementScreenKt.RootfsManagementScreen$lambda$8($showResetBackupDialog$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C356@16325L33,356@16299L145:RootfsManagementScreen.kt#ov3rmr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1814437858, $changed, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous> (RootfsManagementScreen.kt:356)");
            }
            $composer.startReplaceGroup(-1060017751);
            ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showResetBackupDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$10$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return RootfsManagementScreenKt.AnonymousClass10.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m110getLambda28$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListItemColors transparentListItemColors(Composer $composer, int $changed) {
        $composer.startReplaceGroup(732017003);
        ComposerKt.sourceInformation($composer, "C(transparentListItemColors)373@16919L42:RootfsManagementScreen.kt#ov3rmr");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(732017003, $changed, -1, "com.openminis.app.ui.sandbox.transparentListItemColors (RootfsManagementScreen.kt:373)");
        }
        ListItemColors listItemColors = ListItemDefaults.INSTANCE.colors-J08w3-E(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, (ListItemDefaults.$stable << 27) | 6, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return listItemColors;
    }

    static /* synthetic */ Modifier clickableListItem$default(Modifier modifier, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return clickableListItem(modifier, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier clickableListItem(Modifier $this$clickableListItem, boolean enabled, Function0<Unit> function0) {
        if (enabled) {
            return $this$clickableListItem.then(ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null));
        }
        return $this$clickableListItem;
    }
}
