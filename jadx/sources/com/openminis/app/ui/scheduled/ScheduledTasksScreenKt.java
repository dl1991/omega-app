package com.openminis.app.ui.scheduled;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ScheduleKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScheduledTriggerKind;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ScheduledTasksScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032#\u0010\u0004\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001aa\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u001a\u001a\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¨\u0006\u001f²\u0006\u0010\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140!X\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"ScheduledTasksScreen", UsageReportBuilder.UNKNOWN_MODEL, "onBack", "Lkotlin/Function0;", "onEditTask", "Lkotlin/Function1;", UsageReportBuilder.UNKNOWN_MODEL, "Lkotlin/ParameterName;", "name", "taskId", "onViewRuns", "onOpenSession", "sessionId", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EmptyState", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)V", "ScheduledTaskRow", "task", "Lcom/openminis/app/scheduled/ScheduledTask;", "onClick", "onToggle", UsageReportBuilder.UNKNOWN_MODEL, "onEdit", "onDelete", "(Lcom/openminis/app/scheduled/ScheduledTask;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "formatScheduleSummary", "dowShort", "dow", UsageReportBuilder.UNKNOWN_MODEL, "app_githubDebug", "tasks", UsageReportBuilder.UNKNOWN_MODEL, "pendingDelete", "showHomeBadge", "showMenu", "menuExpanded"}, k = 2, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
public final class ScheduledTasksScreenKt {

    /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScheduledTriggerKind.values().length];
            try {
                iArr[ScheduledTriggerKind.AFTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTriggerKind.INTERVAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTriggerKind.CALENDAR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScheduledRepeatMode.values().length];
            try {
                iArr2[ScheduledRepeatMode.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ScheduledRepeatMode.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ScheduledRepeatMode.WEEKDAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ScheduledRepeatMode.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyState$lambda$13(PaddingValues paddingValues, int i, Composer composer, int i2) {
        EmptyState(paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskRow$lambda$26(ScheduledTask scheduledTask, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        ScheduledTaskRow(scheduledTask, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTasksScreen$lambda$10(Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i, Composer composer, int i2) {
        ScheduledTasksScreen(function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ScheduledTasksScreen(final Function0<Unit> function0, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super String, Unit> function3, Composer $composer, final int $changed) {
        CreationExtras extras$iv;
        boolean z;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onEditTask");
        Intrinsics.checkNotNullParameter(function2, "onViewRuns");
        Intrinsics.checkNotNullParameter(function3, "onOpenSession");
        Composer $composer3 = $composer.startRestartGroup(211979338);
        ComposerKt.sourceInformation($composer3, "C(ScheduledTasksScreen)P(!2,3)80@3571L7,81@3654L76,84@3757L16,85@3799L49,86@3891L16,87@3928L34,90@3995L2186,138@6214L218,143@6440L758,89@3968L3230,170@7340L24,173@7576L285,181@7891L183,172@7469L77,169@7296L789:ScheduledTasksScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(211979338, $dirty2, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen (ScheduledTasksScreen.kt:79)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            ViewModelProvider.Factory factory$iv = ScheduledTasksViewModel.INSTANCE.factory(context);
            ComposerKt.sourceInformationMarkerStart($composer3, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer3, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            if (current instanceof HasDefaultViewModelProviderFactory) {
                extras$iv = current.getDefaultViewModelCreationExtras();
            } else {
                extras$iv = CreationExtras.Empty.INSTANCE;
            }
            ViewModel viewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(ScheduledTasksViewModel.class), current, (String) null, factory$iv, extras$iv, $composer3, ((0 << 3) & 896) | ((0 << 3) & 112) | ((0 << 3) & 7168) | ((0 << 3) & 57344), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ScheduledTasksViewModel vm = (ScheduledTasksViewModel) viewModel;
            State tasks$delegate = SnapshotStateKt.collectAsState(vm.getTasks(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-1766738525);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            Object value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
            }
            final MutableState pendingDelete$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            final State showHomeBadge$delegate = SnapshotStateKt.collectAsState(vm.getShowHomeBadge(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-1766734412);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                z = false;
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            } else {
                z = false;
            }
            final MutableState showMenu$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(290250510, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt.ScheduledTasksScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C99@4332L293,111@4934L1222,91@4025L2146:ScheduledTasksScreen.kt#1z5piv");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(290250510, $changed2, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous> (ScheduledTasksScreen.kt:91)");
                        }
                        Function2<Composer, Integer, Unit> function2M75getLambda1$app_githubDebug = ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m75getLambda1$app_githubDebug();
                        final Function0<Unit> function4 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M75getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1724668180, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt.ScheduledTasksScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C100@4354L253:ScheduledTasksScreen.kt#1z5piv");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1724668180, $changed3, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous>.<anonymous> (ScheduledTasksScreen.kt:100)");
                                    }
                                    IconButtonKt.IconButton(function4, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m81getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(152955531, true, new AnonymousClass2(showMenu$delegate, vm, showHomeBadge$delegate), $composer4, 54), 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
                @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ State<Boolean> $showHomeBadge$delegate;
                    final /* synthetic */ MutableState<Boolean> $showMenu$delegate;
                    final /* synthetic */ ScheduledTasksViewModel $vm;

                    AnonymousClass2(MutableState<Boolean> mutableState, ScheduledTasksViewModel scheduledTasksViewModel, State<Boolean> state) {
                        this.$showMenu$delegate = mutableState;
                        this.$vm = scheduledTasksViewModel;
                        this.$showHomeBadge$delegate = state;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$OmegaAppBar, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C112@4956L1182:ScheduledTasksScreen.kt#1z5piv");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(152955531, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous>.<anonymous> (ScheduledTasksScreen.kt:112)");
                        }
                        final MutableState<Boolean> mutableState = this.$showMenu$delegate;
                        ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
                        State<Boolean> state = this.$showHomeBadge$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $i$f$Box = $changed$iv$iv << 6;
                        int $changed$iv$iv$iv = ($i$f$Box & 896) | 6;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -581396630, "C113@5007L19,113@4986L299,121@5449L20,122@5497L619,119@5342L774:ScheduledTasksScreen.kt#1z5piv");
                        $composer.startReplaceGroup(-988586494);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        Object value$iv = $composer.rememberedValue();
                        if (value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return ScheduledTasksScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$4$lambda$1$lambda$0(mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) value$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m82getLambda3$app_githubDebug(), $composer, 196614, 30);
                        boolean zScheduledTasksScreen$lambda$6 = ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$6(mutableState);
                        $composer.startReplaceGroup(-988572349);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        Object value$iv2 = $composer.rememberedValue();
                        if (value$iv2 == Composer.Companion.getEmpty()) {
                            value$iv2 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return ScheduledTasksScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$4$lambda$3$lambda$2(mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        }
                        $composer.endReplaceGroup();
                        MinisMenuKt.MinisMenu--PrWQFw(zScheduledTasksScreen$lambda$6, (Function0) value$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-852650537, true, new ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3(scheduledTasksViewModel, state), $composer, 54), $composer, 48, 3072, 8188);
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
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $showMenu$delegate) {
                        ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$7($showMenu$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $showMenu$delegate) {
                        ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$7($showMenu$delegate, false);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(869044113, true, new AnonymousClass2(function1), $composer3, 54), 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(73752665, true, new AnonymousClass3(tasks$delegate, function1, vm, function2, pendingDelete$delegate), $composer3, 54), $composer3, 805330992, 493);
            final ScheduledTask toDelete = ScheduledTasksScreen$lambda$2(pendingDelete$delegate);
            if (toDelete == null) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-1766625238);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$9$lambda$8(pendingDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(337465693, true, new AnonymousClass5(vm, toDelete, pendingDelete$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(907737499, true, new AnonymousClass6(pendingDelete$delegate), $composer2, 54), (Function2) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m87getLambda8$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1763145208, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt.ScheduledTasksScreen.7
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C172@7476L67,172@7471L73:ScheduledTasksScreen.kt#1z5piv");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1763145208, $changed2, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous> (ScheduledTasksScreen.kt:172)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_delete_body, new Object[]{toDelete.getLabel()}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$10(function0, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ScheduledTask> ScheduledTasksScreen$lambda$0(State<? extends List<ScheduledTask>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final ScheduledTask ScheduledTasksScreen$lambda$2(MutableState<ScheduledTask> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ScheduledTask) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTasksScreen$lambda$3(MutableState<ScheduledTask> mutableState, ScheduledTask scheduledTask) {
        mutableState.setValue(scheduledTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ScheduledTasksScreen$lambda$4(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ScheduledTasksScreen$lambda$6(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTasksScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onEditTask;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super String, Unit> function1) {
            this.$onEditTask = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onEditTask) {
            $onEditTask.invoke((Object) null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C139@6259L20,139@6228L194:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(869044113, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous> (ScheduledTasksScreen.kt:139)");
            }
            $composer.startReplaceGroup(140435461);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onEditTask);
            final Function1<String, Unit> function1 = this.$onEditTask;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTasksScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(function1);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) it$iv, (Modifier) null, RoundedCornerShapeKt.getCircleShape(), 0L, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m84getLambda5$app_githubDebug(), $composer, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onEditTask;
        final /* synthetic */ Function1<String, Unit> $onViewRuns;
        final /* synthetic */ MutableState<ScheduledTask> $pendingDelete$delegate;
        final /* synthetic */ State<List<ScheduledTask>> $tasks$delegate;
        final /* synthetic */ ScheduledTasksViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(State<? extends List<ScheduledTask>> state, Function1<? super String, Unit> function1, ScheduledTasksViewModel scheduledTasksViewModel, Function1<? super String, Unit> function2, MutableState<ScheduledTask> mutableState) {
            this.$tasks$delegate = state;
            this.$onEditTask = function1;
            this.$vm = scheduledTasksViewModel;
            this.$onViewRuns = function2;
            this.$pendingDelete$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C153@6743L449,148@6562L630:ScheduledTasksScreen.kt#1z5piv");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(73752665, $dirty2, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous> (ScheduledTasksScreen.kt:144)");
                }
                $composer.startReplaceGroup(140441997);
                ComposerKt.sourceInformation($composer, "145@6496L19");
                if (ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$0(this.$tasks$delegate).isEmpty()) {
                    ScheduledTasksScreenKt.EmptyState(padding, $composer, $dirty2 & 14);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer.endReplaceGroup();
                    return;
                }
                $composer.endReplaceGroup();
                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(8), 1, (Object) null);
                $composer.startReplaceGroup(140451378);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$tasks$delegate) | $composer.changed(this.$onEditTask) | $composer.changedInstance(this.$vm) | $composer.changed(this.$onViewRuns);
                final State<List<ScheduledTask>> state = this.$tasks$delegate;
                final Function1<String, Unit> function1 = this.$onEditTask;
                final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
                final Function1<String, Unit> function2 = this.$onViewRuns;
                final MutableState<ScheduledTask> mutableState = this.$pendingDelete$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ScheduledTasksScreenKt.AnonymousClass3.invoke$lambda$8$lambda$7(state, function1, scheduledTasksViewModel, function2, mutableState, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierPadding, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 384, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(State $tasks$delegate, final Function1 $onEditTask, final ScheduledTasksViewModel $vm, final Function1 $onViewRuns, final MutableState $pendingDelete$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            final List items$iv = ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$0($tasks$delegate);
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ScheduledTasksScreenKt.AnonymousClass3.invoke$lambda$8$lambda$7$lambda$0((ScheduledTask) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$invoke$lambda$8$lambda$7$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m123invoke((ScheduledTask) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m123invoke(ScheduledTask scheduledTask) {
                    return null;
                }
            };
            $this$LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$invoke$lambda$8$lambda$7$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(items$iv.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$invoke$lambda$8$lambda$7$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(items$iv.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$invoke$lambda$8$lambda$7$$inlined$items$default$4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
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
                        final ScheduledTask task = (ScheduledTask) items$iv.get(it);
                        $composer.startReplaceGroup(-25973358);
                        ComposerKt.sourceInformation($composer, "C*157@6894L23,158@6950L30,159@7011L23,160@7069L23,161@7125L24,155@6813L355:ScheduledTasksScreen.kt#1z5piv");
                        $composer.startReplaceGroup(-693572251);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed($onEditTask) | $composer.changedInstance(task);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final Function1 function1 = $onEditTask;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$1$1$2$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m119invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m119invoke() {
                                    function1.invoke(task.getId());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function0 function0 = (Function0) it$iv;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-693570452);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance($vm) | $composer.changedInstance(task);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            final ScheduledTasksViewModel scheduledTasksViewModel = $vm;
                            Object value$iv2 = (Function1) new Function1<Boolean, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$1$1$2$2$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Boolean) p1).booleanValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean it2) {
                                    scheduledTasksViewModel.setEnabled(task.getId(), it2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        Function1 function2 = (Function1) it$iv2;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-693568507);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        boolean invalid$iv3 = $composer.changed($onEditTask) | $composer.changedInstance(task);
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                            final Function1 function3 = $onEditTask;
                            Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$1$1$2$3$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m120invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m120invoke() {
                                    function3.invoke(task.getId());
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        Function0 function4 = (Function0) it$iv3;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-693566651);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        boolean invalid$iv4 = $composer.changed($onViewRuns) | $composer.changedInstance(task);
                        Object it$iv4 = $composer.rememberedValue();
                        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                            final Function1 function5 = $onViewRuns;
                            Object value$iv4 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$1$1$2$4$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m121invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m121invoke() {
                                    function5.invoke(task.getId());
                                }
                            };
                            $composer.updateRememberedValue(value$iv4);
                            it$iv4 = value$iv4;
                        }
                        Function0 function6 = (Function0) it$iv4;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-693564858);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                        boolean invalid$iv5 = $composer.changedInstance(task);
                        Object it$iv5 = $composer.rememberedValue();
                        if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                            final MutableState mutableState = $pendingDelete$delegate;
                            Object value$iv5 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$3$1$1$2$5$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m122invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m122invoke() {
                                    ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$3(mutableState, task);
                                }
                            };
                            $composer.updateRememberedValue(value$iv5);
                            it$iv5 = value$iv5;
                        }
                        $composer.endReplaceGroup();
                        ScheduledTasksScreenKt.ScheduledTaskRow(task, function0, function2, function4, function6, (Function0) it$iv5, $composer, ($changed2 >> 3) & 14);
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
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$8$lambda$7$lambda$0(ScheduledTask it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTasksScreen$lambda$9$lambda$8(MutableState $pendingDelete$delegate) {
        $pendingDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<ScheduledTask> $pendingDelete$delegate;
        final /* synthetic */ ScheduledTask $toDelete;
        final /* synthetic */ ScheduledTasksViewModel $vm;

        AnonymousClass5(ScheduledTasksViewModel scheduledTasksViewModel, ScheduledTask scheduledTask, MutableState<ScheduledTask> mutableState) {
            this.$vm = scheduledTasksViewModel;
            this.$toDelete = scheduledTask;
            this.$pendingDelete$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C174@7642L103,174@7621L226:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(337465693, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous> (ScheduledTasksScreen.kt:174)");
            }
            $composer.startReplaceGroup(140479800);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$toDelete);
            final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
            final ScheduledTask scheduledTask = this.$toDelete;
            final MutableState<ScheduledTask> mutableState = this.$pendingDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTasksScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(scheduledTasksViewModel, scheduledTask, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m85getLambda6$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm, ScheduledTask $toDelete, MutableState $pendingDelete$delegate) {
            $vm.delete($toDelete.getId());
            ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$3($pendingDelete$delegate, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<ScheduledTask> $pendingDelete$delegate;

        AnonymousClass6(MutableState<ScheduledTask> mutableState) {
            this.$pendingDelete$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $pendingDelete$delegate) {
            ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$3($pendingDelete$delegate, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C182@7957L24,182@7936L124:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(907737499, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous> (ScheduledTasksScreen.kt:182)");
            }
            $composer.startReplaceGroup(140489801);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            final MutableState<ScheduledTask> mutableState = this.$pendingDelete$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$6$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTasksScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m86getLambda7$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyState(final PaddingValues padding, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(608433471);
        ComposerKt.sourceInformation($composer2, "C(EmptyState)192@8160L772:ScheduledTasksScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(padding) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(608433471, $dirty, -1, "com.openminis.app.ui.scheduled.EmptyState (ScheduledTasksScreen.kt:191)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(32));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1686210897, "C199@8340L586:ScheduledTasksScreen.kt#1z5piv");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            int $changed$iv$iv2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, $changed$iv$iv2);
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 434705413, "C204@8589L11,200@8413L219,206@8645L30,208@8710L46,209@8796L11,207@8688L228:ScheduledTasksScreen.kt#1z5piv");
            IconKt.Icon-ww6aTOc(ScheduleKt.getSchedule(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_tasks_empty, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 130554);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTasksScreenKt.EmptyState$lambda$13(padding, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:104:0x040f  */
    /* JADX WARN: Code duplicated, block: B:107:0x049a  */
    /* JADX WARN: Code duplicated, block: B:110:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:114:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:118:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0551  */
    /* JADX WARN: Code duplicated, block: B:123:0x056e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0656  */
    /* JADX WARN: Code duplicated, block: B:129:0x0662  */
    /* JADX WARN: Code duplicated, block: B:130:0x0668  */
    /* JADX WARN: Code duplicated, block: B:133:0x0699  */
    /* JADX WARN: Code duplicated, block: B:137:0x06af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x070d  */
    /* JADX WARN: Code duplicated, block: B:144:0x081a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0824  */
    /* JADX WARN: Code duplicated, block: B:151:0x0890  */
    /* JADX WARN: Code duplicated, block: B:88:0x0317  */
    /* JADX WARN: Code duplicated, block: B:91:0x0323  */
    /* JADX WARN: Code duplicated, block: B:92:0x0329  */
    /* JADX WARN: Code duplicated, block: B:95:0x035c  */
    /* JADX WARN: Code duplicated, block: B:98:0x036f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0372  */
    public static final void ScheduledTaskRow(final ScheduledTask task, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        boolean invalid$iv;
        Object value$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Composer $composer2;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        long j;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        long j2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String label;
        boolean invalid$iv2;
        Object it$iv;
        Composer $composer3 = $composer.startRestartGroup(-1486831329);
        ComposerKt.sourceInformation($composer3, "C(ScheduledTaskRow)P(5!1,3,2,4)226@9208L43,227@9256L3600:ScheduledTasksScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(task) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1486831329, $dirty2, -1, "com.openminis.app.ui.scheduled.ScheduledTaskRow (ScheduledTasksScreen.kt:225)");
            }
            String id = task.getId();
            $composer3.startReplaceGroup(895172472);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(id);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState menuExpanded$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1159980411, "C232@9484L23,228@9270L2111,284@11655L24,285@11691L1159,282@11576L1274:ScheduledTasksScreen.kt#1z5piv");
                Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                $composer3.startReplaceGroup(1284348003);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                invalid$iv = $composer3.changed(menuExpanded$delegate);
                value$iv = $composer3.rememberedValue();
                if (!invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$18$lambda$17(menuExpanded$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(modifierClip, false, (String) null, (Role) null, (String) null, (Function0) value$iv, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                $composer2 = $composer3;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2422 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -993693946, "C236@9657L855,258@10525L29,259@10567L684,276@11264L28,277@11305L66:ScheduledTasksScreen.kt#1z5piv");
                    Modifier modifierClip2 = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.getCircleShape());
                    if (task.getEnabled()) {
                        $composer3.startReplaceGroup(522140990);
                        ComposerKt.sourceInformation($composer3, "242@9887L11");
                        long j3 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        $composer3.endReplaceGroup();
                        j = j3;
                    } else {
                        $composer3.startReplaceGroup(522144281);
                        ComposerKt.sourceInformation($composer3, "244@9998L11");
                        long j4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
                        $composer3.endReplaceGroup();
                        j = j4;
                    }
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(modifierClip2, j, (Shape) null, 2, (Object) null);
                    Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i6 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1942828467, "C248@10134L364:ScheduledTasksScreen.kt#1z5piv");
                    ImageVector schedule = ScheduleKt.getSchedule(Icons.Outlined.INSTANCE);
                    if (task.getEnabled()) {
                        $composer3.startReplaceGroup(75881265);
                        ComposerKt.sourceInformation($composer3, "252@10315L11");
                        long j5 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
                        $composer3.endReplaceGroup();
                        j2 = j5;
                    } else {
                        $composer3.startReplaceGroup(75883930);
                        ComposerKt.sourceInformation($composer3, "254@10398L11");
                        long j6 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                        $composer3.endReplaceGroup();
                        j2 = j6;
                    }
                    IconKt.Icon-ww6aTOc(schedule, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j2, $composer3, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                    Modifier modifier$iv4 = RowScope.weight$default($this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2422, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i8 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1942334668, "C260@10624L273,267@10914L29,270@11064L11,268@10960L277:ScheduledTasksScreen.kt#1z5piv");
                    label = task.getLabel();
                    if (StringsKt.isBlank(label)) {
                        label = StringsKt.take(task.getPrompt(), 40);
                    }
                    TextKt.Text--4IGK_g(label, (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3120, 120790);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                    TextKt.Text--4IGK_g(formatScheduleSummary(task), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    SettingsComponentsKt.SettingsSwitch(task.getEnabled(), function1, (Modifier) null, false, (SwitchColors) null, $composer3, ($dirty2 >> 3) & 112, 28);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean zScheduledTaskRow$lambda$15 = ScheduledTaskRow$lambda$15(menuExpanded$delegate);
                    $composer3.startReplaceGroup(1284417476);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                    invalid$iv2 = $composer3.changed(menuExpanded$delegate);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                        it$iv = value$iv3;
                    }
                    $composer3.endReplaceGroup();
                    MinisMenuKt.MinisMenu--PrWQFw(zScheduledTaskRow$lambda$15, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(235822699, true, new ScheduledTasksScreenKt$ScheduledTaskRow$1$4(menuExpanded$delegate, function2, function3, function4), $composer3, 54), $composer3, 0, 3072, 8188);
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
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((384 >> 6) & 112) | 6;
                RowScope $this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2423 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -993693946, "C236@9657L855,258@10525L29,259@10567L684,276@11264L28,277@11305L66:ScheduledTasksScreen.kt#1z5piv");
                Modifier modifierClip3 = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.getCircleShape());
                if (task.getEnabled()) {
                    $composer3.startReplaceGroup(522140990);
                    ComposerKt.sourceInformation($composer3, "242@9887L11");
                    long j7 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    $composer3.endReplaceGroup();
                    j = j7;
                } else {
                    $composer3.startReplaceGroup(522144281);
                    ComposerKt.sourceInformation($composer3, "244@9998L11");
                    long j8 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j = j8;
                }
                Modifier modifier$iv5 = BackgroundKt.background-bw27NRU$default(modifierClip3, j, (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i12 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1942828467, "C248@10134L364:ScheduledTasksScreen.kt#1z5piv");
                ImageVector schedule2 = ScheduleKt.getSchedule(Icons.Outlined.INSTANCE);
                if (task.getEnabled()) {
                    $composer3.startReplaceGroup(75881265);
                    ComposerKt.sourceInformation($composer3, "252@10315L11");
                    long j9 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j2 = j9;
                } else {
                    $composer3.startReplaceGroup(75883930);
                    ComposerKt.sourceInformation($composer3, "254@10398L11");
                    long j10 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j2 = j10;
                }
                IconKt.Icon-ww6aTOc(schedule2, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j2, $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv6 = RowScope.weight$default($this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2423, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i14 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1942334668, "C260@10624L273,267@10914L29,270@11064L11,268@10960L277:ScheduledTasksScreen.kt#1z5piv");
                label = task.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = StringsKt.take(task.getPrompt(), 40);
                }
                TextKt.Text--4IGK_g(label, (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3120, 120790);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                TextKt.Text--4IGK_g(formatScheduleSummary(task), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                SettingsComponentsKt.SettingsSwitch(task.getEnabled(), function1, (Modifier) null, false, (SwitchColors) null, $composer3, ($dirty2 >> 3) & 112, 28);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zScheduledTaskRow$lambda$16 = ScheduledTaskRow$lambda$15(menuExpanded$delegate);
                $composer3.startReplaceGroup(1284417476);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changed(menuExpanded$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                } else {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                $composer3.endReplaceGroup();
                MinisMenuKt.MinisMenu--PrWQFw(zScheduledTaskRow$lambda$16, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(235822699, true, new ScheduledTasksScreenKt$ScheduledTaskRow$1$4(menuExpanded$delegate, function2, function3, function4), $composer3, 54), $composer3, 0, 3072, 8188);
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
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i15 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i16 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1159980411, "C232@9484L23,228@9270L2111,284@11655L24,285@11691L1159,282@11576L1274:ScheduledTasksScreen.kt#1z5piv");
            Modifier modifierClip4 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
            $composer3.startReplaceGroup(1284348003);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            invalid$iv = $composer3.changed(menuExpanded$delegate);
            value$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$18$lambda$17(menuExpanded$delegate);
                }
            };
            $composer3.updateRememberedValue(value$iv);
            $composer3.endReplaceGroup();
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(ClickableKt.combinedClickable-hoGz1lA$default(modifierClip4, false, (String) null, (Role) null, (String) null, (Function0) value$iv, (Function0) null, false, (MutableInteractionSource) null, function0, 239, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i18 = ((384 >> 6) & 112) | 6;
                RowScope $this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2424 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -993693946, "C236@9657L855,258@10525L29,259@10567L684,276@11264L28,277@11305L66:ScheduledTasksScreen.kt#1z5piv");
                Modifier modifierClip5 = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.getCircleShape());
                if (task.getEnabled()) {
                    $composer3.startReplaceGroup(522140990);
                    ComposerKt.sourceInformation($composer3, "242@9887L11");
                    long j11 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    $composer3.endReplaceGroup();
                    j = j11;
                } else {
                    $composer3.startReplaceGroup(522144281);
                    ComposerKt.sourceInformation($composer3, "244@9998L11");
                    long j12 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j = j12;
                }
                Modifier modifier$iv8 = BackgroundKt.background-bw27NRU$default(modifierClip5, j, (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                int i110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1942828467, "C248@10134L364:ScheduledTasksScreen.kt#1z5piv");
                ImageVector schedule3 = ScheduleKt.getSchedule(Icons.Outlined.INSTANCE);
                if (task.getEnabled()) {
                    $composer3.startReplaceGroup(75881265);
                    ComposerKt.sourceInformation($composer3, "252@10315L11");
                    long j13 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j2 = j13;
                } else {
                    $composer3.startReplaceGroup(75883930);
                    ComposerKt.sourceInformation($composer3, "254@10398L11");
                    long j14 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    $composer3.endReplaceGroup();
                    j2 = j14;
                }
                IconKt.Icon-ww6aTOc(schedule3, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j2, $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv9 = RowScope.weight$default($this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2424, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv9 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1942334668, "C260@10624L273,267@10914L29,270@11064L11,268@10960L277:ScheduledTasksScreen.kt#1z5piv");
                label = task.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = StringsKt.take(task.getPrompt(), 40);
                }
                TextKt.Text--4IGK_g(label, (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3120, 120790);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                TextKt.Text--4IGK_g(formatScheduleSummary(task), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                SettingsComponentsKt.SettingsSwitch(task.getEnabled(), function1, (Modifier) null, false, (SwitchColors) null, $composer3, ($dirty2 >> 3) & 112, 28);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zScheduledTaskRow$lambda$17 = ScheduledTaskRow$lambda$15(menuExpanded$delegate);
                $composer3.startReplaceGroup(1284417476);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changed(menuExpanded$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv = value$iv6;
                } else {
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    it$iv = value$iv7;
                }
                $composer3.endReplaceGroup();
                MinisMenuKt.MinisMenu--PrWQFw(zScheduledTaskRow$lambda$17, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(235822699, true, new ScheduledTasksScreenKt$ScheduledTaskRow$1$4(menuExpanded$delegate, function2, function3, function4), $composer3, 54), $composer3, 0, 3072, 8188);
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
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i113 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i114 = ((384 >> 6) & 112) | 6;
            RowScope $this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2425 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -993693946, "C236@9657L855,258@10525L29,259@10567L684,276@11264L28,277@11305L66:ScheduledTasksScreen.kt#1z5piv");
            Modifier modifierClip6 = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.getCircleShape());
            if (task.getEnabled()) {
                $composer3.startReplaceGroup(522140990);
                ComposerKt.sourceInformation($composer3, "242@9887L11");
                long j15 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer3.endReplaceGroup();
                j = j15;
            } else {
                $composer3.startReplaceGroup(522144281);
                ComposerKt.sourceInformation($composer3, "244@9998L11");
                long j16 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
                $composer3.endReplaceGroup();
                j = j16;
            }
            Modifier modifier$iv10 = BackgroundKt.background-bw27NRU$default(modifierClip6, j, (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
            int $changed$iv$iv10 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
            int i116 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1942828467, "C248@10134L364:ScheduledTasksScreen.kt#1z5piv");
            ImageVector schedule4 = ScheduleKt.getSchedule(Icons.Outlined.INSTANCE);
            if (task.getEnabled()) {
                $composer3.startReplaceGroup(75881265);
                ComposerKt.sourceInformation($composer3, "252@10315L11");
                long j17 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer3.endReplaceGroup();
                j2 = j17;
            } else {
                $composer3.startReplaceGroup(75883930);
                ComposerKt.sourceInformation($composer3, "254@10398L11");
                long j18 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                $composer3.endReplaceGroup();
                j2 = j18;
            }
            IconKt.Icon-ww6aTOc(schedule4, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j2, $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv11 = RowScope.weight$default($this$ScheduledTaskRow_u24lambda_u2425_u24lambda_u2425, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv11 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i118 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1942334668, "C260@10624L273,267@10914L29,270@11064L11,268@10960L277:ScheduledTasksScreen.kt#1z5piv");
            label = task.getLabel();
            if (StringsKt.isBlank(label)) {
                label = StringsKt.take(task.getPrompt(), 40);
            }
            TextKt.Text--4IGK_g(label, (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3120, 120790);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
            TextKt.Text--4IGK_g(formatScheduleSummary(task), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            SettingsComponentsKt.SettingsSwitch(task.getEnabled(), function1, (Modifier) null, false, (SwitchColors) null, $composer3, ($dirty2 >> 3) & 112, 28);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean zScheduledTaskRow$lambda$18 = ScheduledTaskRow$lambda$15(menuExpanded$delegate);
            $composer3.startReplaceGroup(1284417476);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            invalid$iv2 = $composer3.changed(menuExpanded$delegate);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv = value$iv8;
            } else {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$25$lambda$24$lambda$23(menuExpanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv = value$iv9;
            }
            $composer3.endReplaceGroup();
            MinisMenuKt.MinisMenu--PrWQFw(zScheduledTaskRow$lambda$18, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(235822699, true, new ScheduledTasksScreenKt$ScheduledTaskRow$1$4(menuExpanded$delegate, function2, function3, function4), $composer3, 54), $composer3, 0, 3072, 8188);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTasksScreenKt.ScheduledTaskRow$lambda$26(task, function0, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ScheduledTaskRow$lambda$15(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskRow$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskRow$lambda$25$lambda$18$lambda$17(MutableState $menuExpanded$delegate) {
        ScheduledTaskRow$lambda$16($menuExpanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskRow$lambda$25$lambda$24$lambda$23(MutableState $menuExpanded$delegate) {
        ScheduledTaskRow$lambda$16($menuExpanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:6:0x0043  */
    public static final String formatScheduleSummary(ScheduledTask task) throws NoWhenBranchMatchedException {
        String nextSuffix;
        String days;
        Intrinsics.checkNotNullParameter(task, "task");
        Long lNextTriggerMs$default = ScheduledTask.nextTriggerMs$default(task, 0L, 1, (Object) null);
        String next = UsageReportBuilder.UNKNOWN_MODEL;
        if (lNextTriggerMs$default != null) {
            long it = lNextTriggerMs$default.longValue();
            nextSuffix = " · next " + new SimpleDateFormat("MMM d HH:mm", Locale.getDefault()).format(new Date(it));
            if (nextSuffix == null) {
                nextSuffix = UsageReportBuilder.UNKNOWN_MODEL;
            }
        } else {
            nextSuffix = UsageReportBuilder.UNKNOWN_MODEL;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[task.getTriggerKind().ordinal()]) {
            case TextAttributes.BOLD /* 1 */:
                ScheduledTaskDetailModel scheduledTaskDetailModel = ScheduledTaskDetailModel.INSTANCE;
                Long delaySec = task.getDelaySec();
                return "Once after " + scheduledTaskDetailModel.formatDuration(delaySec != null ? delaySec.longValue() : 0L) + nextSuffix;
            case 2:
                ScheduledTaskDetailModel scheduledTaskDetailModel2 = ScheduledTaskDetailModel.INSTANCE;
                Long intervalSec = task.getIntervalSec();
                String every = scheduledTaskDetailModel2.formatDuration(intervalSec != null ? intervalSec.longValue() : 0L);
                Integer maxFires = task.getMaxFires();
                if (maxFires != null) {
                    int it2 = maxFires.intValue();
                    String str = " ×" + it2 + " (" + task.getRemainingFires() + " left)";
                    if (str != null) {
                        next = str;
                    }
                }
                String count = next;
                return "Every " + every + count + nextSuffix;
            case 3:
                String next2 = task.getOnCompletionOf();
                if (next2 != null) {
                    next = next2;
                }
                return "After " + StringsKt.take(next, 8) + " finishes";
            case TextAttributes.ITALIC /* 4 */:
                String time = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(task.getTimeOfDayHour()), Integer.valueOf(task.getTimeOfDayMinute())}, 2));
                Intrinsics.checkNotNullExpressionValue(time, "format(...)");
                switch (WhenMappings.$EnumSwitchMapping$1[task.getRepeatMode().ordinal()]) {
                    case TextAttributes.BOLD /* 1 */:
                        days = "Once";
                        break;
                    case 2:
                        days = "Daily";
                        break;
                    case 3:
                        days = "Weekdays";
                        break;
                    case TextAttributes.ITALIC /* 4 */:
                        days = CollectionsKt.joinToString$default(CollectionsKt.sorted(task.getCustomDays()), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return ScheduledTasksScreenKt.formatScheduleSummary$lambda$29(((Integer) obj).intValue());
                            }
                        }, 30, (Object) null);
                        if (StringsKt.isBlank(days)) {
                            days = "Custom";
                        }
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                Long lNextTriggerMs$default2 = ScheduledTask.nextTriggerMs$default(task, 0L, 1, (Object) null);
                if (lNextTriggerMs$default2 != null) {
                    long it3 = lNextTriggerMs$default2.longValue();
                    SimpleDateFormat sdf = new SimpleDateFormat("MMM d HH:mm", Locale.getDefault());
                    String str2 = " · next " + sdf.format(new Date(it3));
                    if (str2 != null) {
                        next = str2;
                    }
                }
                return days + " " + time + next;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence formatScheduleSummary$lambda$29(int it) {
        return dowShort(it);
    }

    private static final String dowShort(int dow) {
        switch (dow) {
            case TextAttributes.BOLD /* 1 */:
                return "Sun";
            case 2:
                return "Mon";
            case 3:
                return "Tue";
            case TextAttributes.ITALIC /* 4 */:
                return "Wed";
            case 5:
                return "Thu";
            case 6:
                return "Fri";
            case 7:
                return "Sat";
            default:
                return UsageReportBuilder.UNKNOWN_MODEL;
        }
    }
}
