package com.openminis.app.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material.icons.outlined.ChatBubbleOutlineKt;
import androidx.compose.material.icons.outlined.ErrorOutlineKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.confirm.ConfigConfirmationGate;
import com.openminis.app.config.confirm.PendingConfigChange;
import com.openminis.app.config.confirm.PendingConfigChangeItem;
import com.openminis.app.config.readable.ReadableSummary;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigConfirmDialog.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a?\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u0005X\u008a\u0084\u0002"}, d2 = {"ConfigConfirmDialogHost", "", "(Landroidx/compose/runtime/Composer;I)V", "ConfigConfirmDialog", "change", "Lcom/openminis/app/config/confirm/PendingConfigChange;", "(Lcom/openminis/app/config/confirm/PendingConfigChange;Landroidx/compose/runtime/Composer;I)V", "ConfirmRow", "item", "Lcom/openminis/app/config/confirm/PendingConfigChangeItem;", "localize", "Lkotlin/Function1;", "", "onToggle", "", "(Lcom/openminis/app/config/confirm/PendingConfigChangeItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "VerbBadge", "verb", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "RiskHint", "text", "color", "Landroidx/compose/ui/graphics/Color;", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RiskHint-iJQMabo", "(Ljava/lang/String;JLandroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)V", "riskColor", "risk", "Lcom/openminis/app/config/ConfigRisk;", "(Lcom/openminis/app/config/ConfigRisk;Landroidx/compose/runtime/Composer;I)J", "app_githubDebug", "pending"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ConfigConfirmDialogKt {

    /* JADX INFO: compiled from: ConfigConfirmDialog.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConfigRisk.values().length];
            try {
                iArr[ConfigRisk.DESTRUCTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ConfigRisk.SENSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ConfigRisk.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigConfirmDialog$lambda$9(PendingConfigChange pendingConfigChange, int i, Composer composer, int i2) {
        ConfigConfirmDialog(pendingConfigChange, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigConfirmDialogHost$lambda$1(int i, Composer composer, int i2) {
        ConfigConfirmDialogHost(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigConfirmDialogHost$lambda$2(int i, Composer composer, int i2) {
        ConfigConfirmDialogHost(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmRow$lambda$14(PendingConfigChangeItem pendingConfigChangeItem, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        ConfirmRow(pendingConfigChangeItem, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskHint_iJQMabo$lambda$18(String str, long j, ImageVector imageVector, int i, Composer composer, int i2) {
        m506RiskHintiJQMabo(str, j, imageVector, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerbBadge$lambda$16(String str, int i, Composer composer, int i2) {
        VerbBadge(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ConfigConfirmDialogHost(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-178282545);
        ComposerKt.sourceInformation($composer2, "C(ConfigConfirmDialogHost)62@2839L16,64@2895L27:ConfigConfirmDialog.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-178282545, $changed, -1, "com.openminis.app.ui.settings.ConfigConfirmDialogHost (ConfigConfirmDialog.kt:61)");
            }
            State pending$delegate = SnapshotStateKt.collectAsState(ConfigConfirmationGate.INSTANCE.getPending(), (CoroutineContext) null, $composer2, 0, 1);
            PendingConfigChange change = ConfigConfirmDialogHost$lambda$0(pending$delegate);
            if (change == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return ConfigConfirmDialogKt.ConfigConfirmDialogHost$lambda$1($changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ConfigConfirmDialog(change, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigConfirmDialogKt.ConfigConfirmDialogHost$lambda$2($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PendingConfigChange ConfigConfirmDialogHost$lambda$0(State<PendingConfigChange> state) {
        Object thisObj$iv = state.getValue();
        return (PendingConfigChange) thisObj$iv;
    }

    private static final void ConfigConfirmDialog(final PendingConfigChange change, Composer $composer, final int $changed) {
        int count$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1640035294);
        ComposerKt.sourceInformation($composer3, "C(ConfigConfirmDialog)71@3150L114,74@3295L78,74@3269L104,80@3455L27,87@3816L39,153@7014L413,92@4006L450,103@4473L2515,86@3776L3859:ConfigConfirmDialog.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(change) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1640035294, $dirty2, -1, "com.openminis.app.ui.settings.ConfigConfirmDialog (ConfigConfirmDialog.kt:68)");
            }
            String id = change.getId();
            $composer3.startReplaceGroup(1239591601);
            ComposerKt.sourceInformation($composer3, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(id);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                SnapshotStateList it = SnapshotStateKt.mutableStateListOf();
                it.addAll(change.getItems());
                $composer3.updateRememberedValue(it);
                it$iv = it;
            }
            final Iterable iterable = (SnapshotStateList) it$iv;
            $composer3.endReplaceGroup();
            String id2 = change.getId();
            $composer3.startReplaceGroup(1239596205);
            ComposerKt.sourceInformation($composer3, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(iterable) | $composer3.changedInstance(change);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new ConfigConfirmDialogKt$ConfigConfirmDialog$1$1(iterable, change, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(id2, (Function2) it$iv2, $composer3, 0);
            Iterable $this$count$iv = iterable;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    if (((PendingConfigChangeItem) element$iv).isApproved() && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int approvedCount = count$iv;
            Function1<String, String> function1RememberReadableLocalizer = ConfigReadableUiKt.rememberReadableLocalizer($composer3, 0);
            List<String> listConfigSummaryLines = iterable.size() > 1 ? ConfigReadableUiKt.configSummaryLines((List) iterable, function1RememberReadableLocalizer) : CollectionsKt.emptyList();
            DialogProperties dialogProperties = new DialogProperties(false, false, false, 4, (DefaultConstructorMarker) null);
            $composer3.startReplaceGroup(1239612838);
            ComposerKt.sourceInformation($composer3, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv3, ComposableLambdaKt.rememberComposableLambda(2023858726, true, new AnonymousClass3(approvedCount, iterable), $composer3, 54), (Modifier) null, ComposableSingletons$ConfigConfirmDialogKt.INSTANCE.m201getLambda2$app_githubDebug(), (Function2) null, ComposableLambdaKt.rememberComposableLambda(127754794, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt.ConfigConfirmDialog.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    String str;
                    ComposerKt.sourceInformation($composer4, "C95@4178L268:ConfigConfirmDialog.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(127754794, $changed2, -1, "com.openminis.app.ui.settings.ConfigConfirmDialog.<anonymous> (ConfigConfirmDialog.kt:95)");
                        }
                        if (iterable.size() > 1) {
                            $composer4.startReplaceGroup(-1451692905);
                            ComposerKt.sourceInformation($composer4, "97@4249L69");
                            String strStringResource = StringResources_androidKt.stringResource(R.string.config_confirm_title_many, new Object[]{Integer.valueOf(iterable.size())}, $composer4, 0);
                            $composer4.endReplaceGroup();
                            str = strStringResource;
                        } else {
                            $composer4.startReplaceGroup(-1451579445);
                            ComposerKt.sourceInformation($composer4, "99@4364L49");
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.config_confirm_title_one, $composer4, 0);
                            $composer4.endReplaceGroup();
                            str = strStringResource2;
                        }
                        TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-346271189, true, new AnonymousClass5(change, iterable, function1RememberReadableLocalizer, listConfigSummaryLines), $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, dialogProperties, $composer2, 1772598, 3072, 8084);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigConfirmDialogKt.ConfigConfirmDialog$lambda$9(change, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigConfirmDialog.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ PendingConfigChange $change;
        final /* synthetic */ Function1<String, String> $localize;
        final /* synthetic */ List<String> $summaryLines;
        final /* synthetic */ SnapshotStateList<PendingConfigChangeItem> $workingItems;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(PendingConfigChange pendingConfigChange, SnapshotStateList<PendingConfigChangeItem> snapshotStateList, Function1<? super String, String> function1, List<String> list) {
            this.$change = pendingConfigChange;
            this.$workingItems = snapshotStateList;
            this.$localize = function1;
            this.$summaryLines = list;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C104@4487L2491:ConfigConfirmDialog.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-346271189, $changed, -1, "com.openminis.app.ui.settings.ConfigConfirmDialog.<anonymous> (ConfigConfirmDialog.kt:104)");
                }
                PendingConfigChange pendingConfigChange = this.$change;
                final SnapshotStateList<PendingConfigChangeItem> snapshotStateList = this.$workingItems;
                final Function1<String, String> function1 = this.$localize;
                final List<String> list = this.$summaryLines;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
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
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -624180334, "C116@5096L1868,113@4932L2032:ConfigConfirmDialog.kt#jsbuih");
                $composer.startReplaceGroup(-1544157552);
                ComposerKt.sourceInformation($composer, "108@4670L10,109@4778L11,106@4571L326");
                String caption = pendingConfigChange.getCaption();
                if (!(caption == null || caption.length() == 0)) {
                    TextKt.Text--4IGK_g(pendingConfigChange.getCaption(), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer, 48, 0, 65528);
                }
                $composer.endReplaceGroup();
                Modifier modifier = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(320), 1, (Object) null);
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                $composer.startReplaceGroup(-1544137399);
                ComposerKt.sourceInformation($composer, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
                boolean invalid$iv = $composer.changed(snapshotStateList) | $composer.changed(function1) | $composer.changedInstance(list);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ConfigConfirmDialogKt.AnonymousClass5.invoke$lambda$5$lambda$4$lambda$3(snapshotStateList, list, function1, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifier, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 24582, 494);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(final SnapshotStateList $workingItems, final List $summaryLines, final Function1 $localize, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ConfigConfirmDialogKt.AnonymousClass5.invoke$lambda$5$lambda$4$lambda$3$lambda$0((PendingConfigChangeItem) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m508invoke((PendingConfigChangeItem) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m508invoke(PendingConfigChangeItem pendingConfigChangeItem) {
                    return null;
                }
            };
            final List list = (List) $workingItems;
            final List list2 = (List) $workingItems;
            final List list3 = (List) $workingItems;
            $this$LazyColumn.items(((List) $workingItems).size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(list.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(list2.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$4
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
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int $changed2 = $dirty & 14;
                    final PendingConfigChangeItem item = (PendingConfigChangeItem) list3.get(it);
                    $composer.startReplaceGroup(-33514427);
                    ComposerKt.sourceInformation($composer, "C*121@5330L316,118@5189L484:ConfigConfirmDialog.kt#jsbuih");
                    Function1 function1 = $localize;
                    $composer.startReplaceGroup(691659894);
                    ComposerKt.sourceInformation($composer, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
                    boolean invalid$iv = $composer.changed($workingItems) | $composer.changedInstance(item);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        final SnapshotStateList snapshotStateList = $workingItems;
                        Object value$iv = (Function1) new Function1<Boolean, Unit>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$1$1$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke(((Boolean) p1).booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean newValue) {
                                List $this$indexOfFirst$iv = snapshotStateList;
                                PendingConfigChangeItem pendingConfigChangeItem = item;
                                int index$iv = 0;
                                Iterator it2 = $this$indexOfFirst$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object item$iv = it2.next();
                                        PendingConfigChangeItem it3 = (PendingConfigChangeItem) item$iv;
                                        if (Intrinsics.areEqual(it3.getId(), pendingConfigChangeItem.getId())) {
                                            break;
                                        } else {
                                            index$iv++;
                                        }
                                    } else {
                                        index$iv = -1;
                                        break;
                                    }
                                }
                                int idx = index$iv;
                                if (idx >= 0) {
                                    snapshotStateList.set(idx, PendingConfigChangeItem.copy$default((PendingConfigChangeItem) snapshotStateList.get(idx), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ConfigRisk) null, (ReadableSummary) null, newValue, 255, (Object) null));
                                }
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    ConfigConfirmDialogKt.ConfirmRow(item, function1, (Function1) it$iv, $composer, ($changed2 >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            if (!$summaryLines.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "readable-summary", (Object) null, ComposableLambdaKt.composableLambdaInstance(-297227439, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$5$1$1$1$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Function0 factory$iv$iv$iv2;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C131@5834L1064:ConfigConfirmDialog.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-297227439, $changed, -1, "com.openminis.app.ui.settings.ConfigConfirmDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ConfigConfirmDialog.kt:131)");
                            }
                            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null);
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
                            Iterable iterable = $summaryLines;
                            int $changed$iv = 54;
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            String str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                            int i2 = 0;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i3 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 319812498, "C136@6125L52,137@6237L10,138@6319L11,135@6076L306:ConfigConfirmDialog.kt#jsbuih");
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.config_audit_summary_header, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
                            $composer.startReplaceGroup(980158769);
                            ComposerKt.sourceInformation($composer, "*141@6482L352");
                            Iterable $this$forEach$iv = iterable;
                            int $i$f$forEach = 0;
                            Iterator it = $this$forEach$iv.iterator();
                            while (it.hasNext()) {
                                Object element$iv = it.next();
                                String line = (String) element$iv;
                                Iterable $this$forEach$iv2 = $this$forEach$iv;
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                                int $i$f$forEach2 = $i$f$forEach;
                                int i4 = i2;
                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                Modifier modifier$iv$iv = Modifier.Companion;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                Iterator it2 = it;
                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                int $changed$iv$iv2 = (384 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                int $changed$iv2 = $changed$iv;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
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
                                String str2 = str;
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                                }
                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope = RowScopeInstance.INSTANCE;
                                int i6 = ((384 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 740621379, "C142@6595L11,142@6563L61,143@6665L28,144@6774L10,144@6734L62:ConfigConfirmDialog.kt#jsbuih");
                                TextKt.Text--4IGK_g("•", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 131066);
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                                TextKt.Text--4IGK_g(line, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $this$forEach$iv = $this$forEach$iv2;
                                $i$f$forEach = $i$f$forEach2;
                                i2 = i4;
                                it = it2;
                                str = str2;
                                $changed$iv = $changed$iv2;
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
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }), 2, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$5$lambda$4$lambda$3$lambda$0(PendingConfigChangeItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigConfirmDialog.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int $approvedCount;
        final /* synthetic */ SnapshotStateList<PendingConfigChangeItem> $workingItems;

        AnonymousClass3(int i, SnapshotStateList<PendingConfigChangeItem> snapshotStateList) {
            this.$approvedCount = i;
            this.$workingItems = snapshotStateList;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C154@7044L140,158@7240L61,160@7370L47,157@7197L220:ConfigConfirmDialog.kt#jsbuih");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2023858726, $changed, -1, "com.openminis.app.ui.settings.ConfigConfirmDialog.<anonymous> (ConfigConfirmDialog.kt:154)");
                }
                final String applyText = StringResources_androidKt.stringResource(this.$approvedCount == 0 ? R.string.config_confirm_reject_all : R.string.config_confirm_apply, $composer, 0);
                $composer.startReplaceGroup(-1709300421);
                ComposerKt.sourceInformation($composer, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$workingItems);
                final SnapshotStateList<PendingConfigChangeItem> snapshotStateList = this.$workingItems;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$ConfigConfirmDialog$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ConfigConfirmDialogKt.AnonymousClass3.invoke$lambda$1$lambda$0(snapshotStateList);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, !this.$workingItems.isEmpty(), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1520975429, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt.ConfigConfirmDialog.3.2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$MinisTextButton, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$MinisTextButton, "$this$MinisTextButton");
                        ComposerKt.sourceInformation($composer2, "C161@7388L15:ConfigConfirmDialog.kt#jsbuih");
                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1520975429, $changed2, -1, "com.openminis.app.ui.settings.ConfigConfirmDialog.<anonymous>.<anonymous> (ConfigConfirmDialog.kt:161)");
                        }
                        TextKt.Text--4IGK_g(applyText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SnapshotStateList $workingItems) {
            ConfigConfirmationGate.INSTANCE.userApprove($workingItems.toList());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x073f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0741  */
    /* JADX WARN: Code duplicated, block: B:105:0x0744  */
    /* JADX WARN: Code duplicated, block: B:107:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:110:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:111:0x07df  */
    /* JADX WARN: Code duplicated, block: B:114:0x0810  */
    /* JADX WARN: Code duplicated, block: B:118:0x0826 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0952  */
    /* JADX WARN: Code duplicated, block: B:124:0x095e  */
    /* JADX WARN: Code duplicated, block: B:125:0x098c  */
    /* JADX WARN: Code duplicated, block: B:128:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0243  */
    /* JADX WARN: Code duplicated, block: B:56:0x024f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0253  */
    /* JADX WARN: Code duplicated, block: B:60:0x0282  */
    /* JADX WARN: Code duplicated, block: B:63:0x0295  */
    /* JADX WARN: Code duplicated, block: B:64:0x0298  */
    /* JADX WARN: Code duplicated, block: B:68:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0512 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x057b  */
    /* JADX WARN: Code duplicated, block: B:84:0x057d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0580  */
    /* JADX WARN: Code duplicated, block: B:87:0x0665  */
    /* JADX WARN: Code duplicated, block: B:90:0x0681  */
    /* JADX WARN: Code duplicated, block: B:91:0x0683  */
    /* JADX WARN: Code duplicated, block: B:93:0x0686  */
    /* JADX WARN: Code duplicated, block: B:96:0x0720  */
    /* JADX WARN: Code duplicated, block: B:97:0x0725  */
    /* JADX WARN: Code duplicated, block: B:99:0x0728  */
    public static final void ConfirmRow(final PendingConfigChangeItem item, final Function1<? super String, String> function1, final Function1<? super Boolean, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        CompositionLocalMap localMap$iv$iv2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean z;
        boolean z2;
        ReadableSummary readable;
        String strDisplayText;
        String readable2;
        boolean z3;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Composer $composer2 = $composer.startRestartGroup(75648929);
        ComposerKt.sourceInformation($composer2, "C(ConfirmRow)182@7905L11,178@7786L3859:ConfigConfirmDialog.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(75648929, $dirty2, -1, "com.openminis.app.ui.settings.ConfirmRow (ConfigConfirmDialog.kt:177)");
            }
            Modifier modifier$iv = AlphaKt.alpha(PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Dp.constructor-impl(8)), item.isApproved() ? 1.0f : 0.45f);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1052338847, "C190@8213L440,205@8732L10,206@8828L11,203@8662L205,208@8876L1114:ConfigConfirmDialog.kt#jsbuih");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    localMap$iv$iv2 = localMap$iv$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$ConfirmRow_u24lambda_u2413_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1880518712, "C191@8279L20,192@8312L28,195@8438L10,193@8353L121,197@8487L27,198@8527L116:ConfigConfirmDialog.kt#jsbuih");
                    VerbBadge(item.getVerb(), $composer2, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    TextKt.Text--4IGK_g(item.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
                    SpacerKt.Spacer(RowScope.weight$default($this$ConfirmRow_u24lambda_u2413_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                    SettingsComponentsKt.SettingsSwitch(item.isApproved(), function2, null, false, null, $composer2, ($dirty2 >> 3) & 112, 28);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(item.getPath(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 0, 65530);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv3 = Modifier.Companion;
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer2.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i6 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1881184809, "C:ConfigConfirmDialog.kt#jsbuih");
                    $composer2.startReplaceGroup(1307609036);
                    ComposerKt.sourceInformation($composer2, "212@9073L10,213@9177L11,210@8981L277,216@9275L28,220@9488L11,217@9320L267,223@9604L28");
                    if (item.getOldDisplay().length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        TextKt.Text--4IGK_g(item.getOldDisplay(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                        IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), $composer2, 432, 0);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1307632000);
                    ComposerKt.sourceInformation($composer2, "228@9803L10,229@9893L20,226@9711L255");
                    if (item.getNewDisplay().length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        TextKt.Text--4IGK_g(item.getNewDisplay(), (Modifier) null, riskColor(item.getRisk(), $composer2, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    readable = item.getReadable();
                    if (readable != null) {
                        strDisplayText = readable.displayText(function1);
                    } else {
                        strDisplayText = null;
                    }
                    if (strDisplayText == null) {
                        strDisplayText = "";
                    }
                    readable2 = strDisplayText;
                    $composer2.startReplaceGroup(520306476);
                    ComposerKt.sourceInformation($composer2, "239@10324L23,240@10360L661");
                    if (readable2.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        ConfigReadableUiKt.ConfigReadableDivider($composer2, 0);
                        Alignment.Vertical top = Alignment.Companion.getTop();
                        Modifier modifier$iv$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, top, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv4 = (390 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer2.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        int i8 = ((390 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1882686015, "C244@10620L11,241@10458L297,247@10772L28,250@10902L10,251@10967L11,248@10817L190:ConfigConfirmDialog.kt#jsbuih");
                        IconKt.Icon-ww6aTOc(ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), (String) null, SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(14)), Dp.constructor-impl(14)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                        TextKt.Text--4IGK_g(readable2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    }
                    $composer2.endReplaceGroup();
                    switch (WhenMappings.$EnumSwitchMapping$0[item.getRisk().ordinal()]) {
                        case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                            $composer2.startReplaceGroup(520331982);
                            ComposerKt.sourceInformation($composer2, "257@11130L56,258@11226L11,256@11097L206");
                            m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_destructive, $composer2, 0), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), WarningKt.getWarning(Icons.Filled.INSTANCE), $composer2, 0);
                            $composer2.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                            break;
                        case 2:
                            $composer2.startReplaceGroup(520341893);
                            ComposerKt.sourceInformation($composer2, "263@11440L54,262@11407L197");
                            m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_sensitive, $composer2, 0), ColorKt.Color(4293284096L), ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), $composer2, 48);
                            $composer2.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                            break;
                        default:
                            $composer2.startReplaceGroup(520348676);
                            $composer2.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                            break;
                    }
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
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((384 >> 6) & 112) | 6;
                RowScope $this$ConfirmRow_u24lambda_u2413_u24lambda_u2411 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1880518712, "C191@8279L20,192@8312L28,195@8438L10,193@8353L121,197@8487L27,198@8527L116:ConfigConfirmDialog.kt#jsbuih");
                VerbBadge(item.getVerb(), $composer2, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                TextKt.Text--4IGK_g(item.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
                SpacerKt.Spacer(RowScope.weight$default($this$ConfirmRow_u24lambda_u2413_u24lambda_u2411, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                SettingsComponentsKt.SettingsSwitch(item.isApproved(), function2, null, false, null, $composer2, ($dirty2 >> 3) & 112, 28);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(item.getPath(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 0, 65530);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv4 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv5 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i12 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1881184809, "C:ConfigConfirmDialog.kt#jsbuih");
                $composer2.startReplaceGroup(1307609036);
                ComposerKt.sourceInformation($composer2, "212@9073L10,213@9177L11,210@8981L277,216@9275L28,220@9488L11,217@9320L267,223@9604L28");
                if (item.getOldDisplay().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextKt.Text--4IGK_g(item.getOldDisplay(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1307632000);
                ComposerKt.sourceInformation($composer2, "228@9803L10,229@9893L20,226@9711L255");
                if (item.getNewDisplay().length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    TextKt.Text--4IGK_g(item.getNewDisplay(), (Modifier) null, riskColor(item.getRisk(), $composer2, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                readable = item.getReadable();
                if (readable != null) {
                    strDisplayText = readable.displayText(function1);
                } else {
                    strDisplayText = null;
                }
                if (strDisplayText == null) {
                    strDisplayText = "";
                }
                readable2 = strDisplayText;
                $composer2.startReplaceGroup(520306476);
                ComposerKt.sourceInformation($composer2, "239@10324L23,240@10360L661");
                if (readable2.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    ConfigReadableUiKt.ConfigReadableDivider($composer2, 0);
                    Alignment.Vertical top2 = Alignment.Companion.getTop();
                    Modifier modifier$iv$iv2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, top2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv6 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    int i14 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1882686015, "C244@10620L11,241@10458L297,247@10772L28,250@10902L10,251@10967L11,248@10817L190:ConfigConfirmDialog.kt#jsbuih");
                    IconKt.Icon-ww6aTOc(ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), (String) null, SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(14)), Dp.constructor-impl(14)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    TextKt.Text--4IGK_g(readable2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                switch (WhenMappings.$EnumSwitchMapping$0[item.getRisk().ordinal()]) {
                    case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                        $composer2.startReplaceGroup(520331982);
                        ComposerKt.sourceInformation($composer2, "257@11130L56,258@11226L11,256@11097L206");
                        m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_destructive, $composer2, 0), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), WarningKt.getWarning(Icons.Filled.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer2.startReplaceGroup(520341893);
                        ComposerKt.sourceInformation($composer2, "263@11440L54,262@11407L197");
                        m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_sensitive, $composer2, 0), ColorKt.Color(4293284096L), ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), $composer2, 48);
                        $composer2.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        break;
                    default:
                        $composer2.startReplaceGroup(520348676);
                        $composer2.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                        break;
                }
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
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i15 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i16 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1052338847, "C190@8213L440,205@8732L10,206@8828L11,203@8662L205,208@8876L1114:ConfigConfirmDialog.kt#jsbuih");
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv5 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv4, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i18 = ((384 >> 6) & 112) | 6;
                RowScope $this$ConfirmRow_u24lambda_u2413_u24lambda_u2412 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1880518712, "C191@8279L20,192@8312L28,195@8438L10,193@8353L121,197@8487L27,198@8527L116:ConfigConfirmDialog.kt#jsbuih");
                VerbBadge(item.getVerb(), $composer2, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                TextKt.Text--4IGK_g(item.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
                SpacerKt.Spacer(RowScope.weight$default($this$ConfirmRow_u24lambda_u2413_u24lambda_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                SettingsComponentsKt.SettingsSwitch(item.isApproved(), function2, null, false, null, $composer2, ($dirty2 >> 3) & 112, 28);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(item.getPath(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 0, 65530);
                Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getTop();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv6 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv5, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv8 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i19 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope5 = RowScopeInstance.INSTANCE;
                int i110 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1881184809, "C:ConfigConfirmDialog.kt#jsbuih");
                $composer2.startReplaceGroup(1307609036);
                ComposerKt.sourceInformation($composer2, "212@9073L10,213@9177L11,210@8981L277,216@9275L28,220@9488L11,217@9320L267,223@9604L28");
                if (item.getOldDisplay().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextKt.Text--4IGK_g(item.getOldDisplay(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1307632000);
                ComposerKt.sourceInformation($composer2, "228@9803L10,229@9893L20,226@9711L255");
                if (item.getNewDisplay().length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    TextKt.Text--4IGK_g(item.getNewDisplay(), (Modifier) null, riskColor(item.getRisk(), $composer2, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                readable = item.getReadable();
                if (readable != null) {
                    strDisplayText = readable.displayText(function1);
                } else {
                    strDisplayText = null;
                }
                if (strDisplayText == null) {
                    strDisplayText = "";
                }
                readable2 = strDisplayText;
                $composer2.startReplaceGroup(520306476);
                ComposerKt.sourceInformation($composer2, "239@10324L23,240@10360L661");
                if (readable2.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    ConfigReadableUiKt.ConfigReadableDivider($composer2, 0);
                    Alignment.Vertical top3 = Alignment.Companion.getTop();
                    Modifier modifier$iv$iv3 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, top3, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv9 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    int i112 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1882686015, "C244@10620L11,241@10458L297,247@10772L28,250@10902L10,251@10967L11,248@10817L190:ConfigConfirmDialog.kt#jsbuih");
                    IconKt.Icon-ww6aTOc(ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), (String) null, SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(14)), Dp.constructor-impl(14)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    TextKt.Text--4IGK_g(readable2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                switch (WhenMappings.$EnumSwitchMapping$0[item.getRisk().ordinal()]) {
                    case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                        $composer2.startReplaceGroup(520331982);
                        ComposerKt.sourceInformation($composer2, "257@11130L56,258@11226L11,256@11097L206");
                        m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_destructive, $composer2, 0), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), WarningKt.getWarning(Icons.Filled.INSTANCE), $composer2, 0);
                        $composer2.endReplaceGroup();
                        Unit unit7 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer2.startReplaceGroup(520341893);
                        ComposerKt.sourceInformation($composer2, "263@11440L54,262@11407L197");
                        m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_sensitive, $composer2, 0), ColorKt.Color(4293284096L), ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), $composer2, 48);
                        $composer2.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                        break;
                    default:
                        $composer2.startReplaceGroup(520348676);
                        $composer2.endReplaceGroup();
                        Unit unit9 = Unit.INSTANCE;
                        break;
                }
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
                measurePolicy$iv2 = measurePolicy$iv;
                localMap$iv$iv2 = localMap$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i113 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i114 = ((384 >> 6) & 112) | 6;
            RowScope $this$ConfirmRow_u24lambda_u2413_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1880518712, "C191@8279L20,192@8312L28,195@8438L10,193@8353L121,197@8487L27,198@8527L116:ConfigConfirmDialog.kt#jsbuih");
            VerbBadge(item.getVerb(), $composer2, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
            TextKt.Text--4IGK_g(item.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
            SpacerKt.Spacer(RowScope.weight$default($this$ConfirmRow_u24lambda_u2413_u24lambda_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            SettingsComponentsKt.SettingsSwitch(item.isApproved(), function2, null, false, null, $composer2, ($dirty2 >> 3) & 112, 28);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            TextKt.Text--4IGK_g(item.getPath(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 0, 65530);
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv7 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv6, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv10 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope7 = RowScopeInstance.INSTANCE;
            int i116 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1881184809, "C:ConfigConfirmDialog.kt#jsbuih");
            $composer2.startReplaceGroup(1307609036);
            ComposerKt.sourceInformation($composer2, "212@9073L10,213@9177L11,210@8981L277,216@9275L28,220@9488L11,217@9320L267,223@9604L28");
            if (item.getOldDisplay().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextKt.Text--4IGK_g(item.getOldDisplay(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1307632000);
            ComposerKt.sourceInformation($composer2, "228@9803L10,229@9893L20,226@9711L255");
            if (item.getNewDisplay().length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                TextKt.Text--4IGK_g(item.getNewDisplay(), (Modifier) null, riskColor(item.getRisk(), $composer2, 0), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), $composer2, 0, 3072, 57338);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            readable = item.getReadable();
            if (readable != null) {
                strDisplayText = readable.displayText(function1);
            } else {
                strDisplayText = null;
            }
            if (strDisplayText == null) {
                strDisplayText = "";
            }
            readable2 = strDisplayText;
            $composer2.startReplaceGroup(520306476);
            ComposerKt.sourceInformation($composer2, "239@10324L23,240@10360L661");
            if (readable2.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                ConfigReadableUiKt.ConfigReadableDivider($composer2, 0);
                Alignment.Vertical top4 = Alignment.Companion.getTop();
                Modifier modifier$iv$iv4 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, top4, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv11 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv4);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer2.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                int i118 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1882686015, "C244@10620L11,241@10458L297,247@10772L28,250@10902L10,251@10967L11,248@10817L190:ConfigConfirmDialog.kt#jsbuih");
                IconKt.Icon-ww6aTOc(ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), (String) null, SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(3), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(14)), Dp.constructor-impl(14)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                TextKt.Text--4IGK_g(readable2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
            switch (WhenMappings.$EnumSwitchMapping$0[item.getRisk().ordinal()]) {
                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                    $composer2.startReplaceGroup(520331982);
                    ComposerKt.sourceInformation($composer2, "257@11130L56,258@11226L11,256@11097L206");
                    m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_destructive, $composer2, 0), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU(), WarningKt.getWarning(Icons.Filled.INSTANCE), $composer2, 0);
                    $composer2.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    break;
                case 2:
                    $composer2.startReplaceGroup(520341893);
                    ComposerKt.sourceInformation($composer2, "263@11440L54,262@11407L197");
                    m506RiskHintiJQMabo(StringResources_androidKt.stringResource(R.string.config_confirm_risk_sensitive, $composer2, 0), ColorKt.Color(4293284096L), ErrorOutlineKt.getErrorOutline(Icons.Outlined.INSTANCE), $composer2, 48);
                    $composer2.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    break;
                default:
                    $composer2.startReplaceGroup(520348676);
                    $composer2.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                    break;
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigConfirmDialogKt.ConfirmRow$lambda$14(item, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    private static final void VerbBadge(final String verb, Composer $composer, final int $changed) {
        long color;
        Composer $composer2 = $composer.startRestartGroup(-2108821772);
        ComposerKt.sourceInformation($composer2, "C(VerbBadge)282@12034L416:ConfigConfirmDialog.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(verb) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2108821772, $dirty, -1, "com.openminis.app.ui.settings.VerbBadge (ConfigConfirmDialog.kt:273)");
            }
            String lowerCase = verb.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase) {
                case "create":
                    $composer2.startReplaceGroup(-803441458);
                    $composer2.endReplaceGroup();
                    color = ColorKt.Color(4281896508L);
                    break;
                case "delete":
                case "remove":
                    $composer2.startReplaceGroup(-803442526);
                    ComposerKt.sourceInformation($composer2, "275@11785L11");
                    color = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError-0d7_KjU();
                    $composer2.endReplaceGroup();
                    break;
                case "revert":
                    $composer2.startReplaceGroup(-803437426);
                    $composer2.endReplaceGroup();
                    color = ColorKt.Color(4287519961L);
                    break;
                case "add":
                    $composer2.startReplaceGroup(-803441458);
                    $composer2.endReplaceGroup();
                    color = ColorKt.Color(4281896508L);
                    break;
                case "hide":
                    $composer2.startReplaceGroup(-803439484);
                    ComposerKt.sourceInformation($composer2, "277@11880L11");
                    color = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU();
                    $composer2.endReplaceGroup();
                    break;
                case "show":
                    $composer2.startReplaceGroup(-803438642);
                    $composer2.endReplaceGroup();
                    color = ColorKt.Color(4279858898L);
                    break;
                default:
                    $composer2.startReplaceGroup(-803435516);
                    ComposerKt.sourceInformation($composer2, "280@12004L11");
                    color = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    $composer2.endReplaceGroup();
                    break;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, color, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Dp.constructor-impl(5), Dp.constructor-impl(1));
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -183340015, "C289@12275L10,287@12198L246:ConfigConfirmDialog.kt#jsbuih");
            String upperCase = verb.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.Text--4IGK_g(upperCase, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(10), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777181, (Object) null), $composer2, 384, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigConfirmDialogKt.VerbBadge$lambda$16(verb, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: RiskHint-iJQMabo, reason: not valid java name */
    private static final void m506RiskHintiJQMabo(final String text, final long color, final ImageVector icon, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1204067609);
        ComposerKt.sourceInformation($composer2, "C(RiskHint)P(2,0:c#ui.graphics.Color)300@12540L349:ConfigConfirmDialog.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(icon) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1204067609, $dirty, -1, "com.openminis.app.ui.settings.RiskHint (ConfigConfirmDialog.kt:299)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 983031726, "C301@12602L159,307@12770L28,308@12847L10,308@12807L76:ConfigConfirmDialog.kt#jsbuih");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), color, $composer2, (($dirty >> 6) & 14) | 432 | (($dirty << 6) & 7168), 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer2, 6);
            TextKt.Text--4IGK_g(text, (Modifier) null, color, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty & 14) | (($dirty << 3) & 896), 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ConfigConfirmDialogKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return ConfigConfirmDialogKt.RiskHint_iJQMabo$lambda$18(text, color, icon, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final long riskColor(ConfigRisk risk, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long jColor;
        $composer.startReplaceGroup(-1642376585);
        ComposerKt.sourceInformation($composer, "C(riskColor):ConfigConfirmDialog.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1642376585, $changed, -1, "com.openminis.app.ui.settings.riskColor (ConfigConfirmDialog.kt:313)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[risk.ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                $composer.startReplaceGroup(1924399666);
                ComposerKt.sourceInformation($composer, "314@13012L11");
                jColor = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU();
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(1924400766);
                $composer.endReplaceGroup();
                jColor = ColorKt.Color(4293284096L);
                break;
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                $composer.startReplaceGroup(1924402966);
                ComposerKt.sourceInformation($composer, "316@13115L11");
                jColor = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(1924397605);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jColor;
    }
}
