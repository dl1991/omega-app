package com.openminis.app.ui.browser;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.format.Formatter;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.ErrorOutlineKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.FileProvider;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.ui.components.MinisButtonKt;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a1\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\f\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u0010²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012X\u008a\u0084\u0002"}, d2 = {"BrowserDownloadsSheet", "", "tabPool", "Lcom/openminis/app/browser/BrowserTabPool;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/browser/BrowserTabPool;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DownloadRow", "entry", "Lcom/openminis/app/browser/BrowserTabPool$DownloadEntry;", "onCancel", "onOpen", "(Lcom/openminis/app/browser/BrowserTabPool$DownloadEntry;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "openDownloadedFile", "context", "Landroid/content/Context;", "app_githubDebug", "downloads", ""}, k = 2, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
public final class BrowserDownloadsSheetKt {

    /* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BrowserTabPool.DownloadState.values().length];
            try {
                iArr[BrowserTabPool.DownloadState.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BrowserTabPool.DownloadState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BrowserTabPool.DownloadState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserDownloadsSheet$lambda$2(BrowserTabPool browserTabPool, Function0 function0, int i, Composer composer, int i2) {
        BrowserDownloadsSheet(browserTabPool, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit DownloadRow$lambda$7(BrowserTabPool.DownloadEntry downloadEntry, Function0 function0, Function0 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        DownloadRow(downloadEntry, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BrowserDownloadsSheet(final BrowserTabPool tabPool, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(tabPool, "tabPool");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-1125714285);
        ComposerKt.sourceInformation($composer3, "C(BrowserDownloadsSheet)P(1)62@2818L7,63@2847L59,64@2946L16,68@3099L31,68@3078L52,73@3231L1766,70@3136L1861:BrowserDownloadsSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(tabPool) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1125714285, $dirty2, -1, "com.openminis.app.ui.browser.BrowserDownloadsSheet (BrowserDownloadsSheet.kt:61)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer3, 6, 2);
            State downloads$delegate = SnapshotStateKt.collectAsState(tabPool.getDownloads(), (CoroutineContext) null, $composer3, 0, 1);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-633448719);
            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(tabPool);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new BrowserDownloadsSheetKt$BrowserDownloadsSheet$1$1(tabPool, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv, $composer3, 6);
            $composer2 = $composer3;
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, sheetState, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(627066710, true, new AnonymousClass2(downloads$delegate, tabPool, context), $composer3, 54), $composer2, ($dirty2 >> 3) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserDownloadsSheetKt.BrowserDownloadsSheet$lambda$2(tabPool, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<BrowserTabPool.DownloadEntry> BrowserDownloadsSheet$lambda$0(State<? extends List<BrowserTabPool.DownloadEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ State<List<BrowserTabPool.DownloadEntry>> $downloads$delegate;
        final /* synthetic */ BrowserTabPool $tabPool;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(State<? extends List<BrowserTabPool.DownloadEntry>> state, BrowserTabPool browserTabPool, Context context) {
            this.$downloads$delegate = state;
            this.$tabPool = browserTabPool;
            this.$context = context;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            boolean z;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C74@3241L1750:BrowserDownloadsSheet.kt#3hn1to");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(627066710, $changed, -1, "com.openminis.app.ui.browser.BrowserDownloadsSheet.<anonymous> (BrowserDownloadsSheet.kt:74)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24), 7, (Object) null);
            final State<List<BrowserTabPool.DownloadEntry>> state = this.$downloads$delegate;
            final BrowserTabPool browserTabPool = this.$tabPool;
            final Context context = this.$context;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1277865058, "C80@3424L731:BrowserDownloadsSheet.kt#3hn1to");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((390 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2410_u24lambda_u243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1362760224, "C85@3603L48,86@3695L10,84@3577L265:BrowserDownloadsSheet.kt#3hn1to");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_downloads_title, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 196608, 0, 65500);
            $composer.startReplaceGroup(-94578583);
            ComposerKt.sourceInformation($composer, "91@3983L36,91@3957L166");
            Iterable $this$any$iv = BrowserDownloadsSheetKt.BrowserDownloadsSheet$lambda$0(state);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    BrowserTabPool.DownloadEntry it2 = (BrowserTabPool.DownloadEntry) element$iv;
                    Iterator it3 = it;
                    Iterable $this$any$iv2 = $this$any$iv;
                    if (it2.getState() != BrowserTabPool.DownloadState.DOWNLOADING) {
                        z = true;
                        break;
                    } else {
                        it = it3;
                        $this$any$iv = $this$any$iv2;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                $composer.startReplaceGroup(-94574861);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(browserTabPool);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$10$lambda$3$lambda$2$lambda$1(browserTabPool);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m73getLambda1$app_githubDebug(), $composer, 805306368, 510);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (BrowserDownloadsSheetKt.BrowserDownloadsSheet$lambda$0(state).isEmpty()) {
                $composer.startReplaceGroup(-1277140279);
                ComposerKt.sourceInformation($composer, "98@4237L48,99@4329L10,100@4394L11,97@4211L297");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.browser_downloads_empty, $composer, 0), PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(24), 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 48, 0, 65528);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1276804115);
                ComposerKt.sourceInformation($composer, "104@4557L410,104@4546L421");
                $composer.startReplaceGroup(-1565206998);
                ComposerKt.sourceInformation($composer, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(state) | $composer.changedInstance(browserTabPool) | $composer.changedInstance(context);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$10$lambda$9$lambda$8(state, browserTabPool, context, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn((Modifier) null, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv2, $composer, 0, 511);
                $composer.endReplaceGroup();
            }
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
        public static final Unit invoke$lambda$10$lambda$3$lambda$2$lambda$1(BrowserTabPool $tabPool) {
            $tabPool.clearFinishedDownloads();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(State $downloads$delegate, final BrowserTabPool $tabPool, final Context $context, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            final List items$iv = BrowserDownloadsSheetKt.BrowserDownloadsSheet$lambda$0($downloads$delegate);
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$10$lambda$9$lambda$8$lambda$4((BrowserTabPool.DownloadEntry) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m34invoke((BrowserTabPool.DownloadEntry) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m34invoke(BrowserTabPool.DownloadEntry downloadEntry) {
                    return null;
                }
            };
            $this$LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(items$iv.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(items$iv.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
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
                    final BrowserTabPool.DownloadEntry entry = (BrowserTabPool.DownloadEntry) items$iv.get(it);
                    $composer.startReplaceGroup(1012782335);
                    ComposerKt.sourceInformation($composer, "C*108@4743L36,109@4818L38,106@4648L235,111@4908L19:BrowserDownloadsSheet.kt#3hn1to");
                    $composer.startReplaceGroup(-1906989455);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance($tabPool) | $composer.changedInstance(entry);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        final BrowserTabPool browserTabPool = $tabPool;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$1$2$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m32invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m32invoke() {
                                browserTabPool.cancelDownload(entry.getId());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function0 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-1906987053);
                    ComposerKt.sourceInformation($composer, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance($context) | $composer.changedInstance(entry);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        final Context context = $context;
                        Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$BrowserDownloadsSheet$2$1$2$1$2$2$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m33invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m33invoke() {
                                BrowserDownloadsSheetKt.openDownloadedFile(context, entry);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BrowserDownloadsSheetKt.DownloadRow(entry, function0, (Function0) it$iv2, $composer, ($changed2 >> 3) & 14);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$10$lambda$9$lambda$8$lambda$4(BrowserTabPool.DownloadEntry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.valueOf(it.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x0706  */
    /* JADX WARN: Code duplicated, block: B:101:0x0743  */
    /* JADX WARN: Code duplicated, block: B:104:0x079e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0194  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:56:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:59:0x0302  */
    /* JADX WARN: Code duplicated, block: B:60:0x0308  */
    /* JADX WARN: Code duplicated, block: B:71:0x0418  */
    /* JADX WARN: Code duplicated, block: B:73:0x0427  */
    /* JADX WARN: Code duplicated, block: B:75:0x0443  */
    /* JADX WARN: Code duplicated, block: B:76:0x044d  */
    /* JADX WARN: Code duplicated, block: B:78:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0524  */
    /* JADX WARN: Code duplicated, block: B:81:0x0559  */
    /* JADX WARN: Code duplicated, block: B:82:0x0598  */
    /* JADX WARN: Code duplicated, block: B:85:0x0600  */
    /* JADX WARN: Code duplicated, block: B:91:0x0630  */
    /* JADX WARN: Code duplicated, block: B:93:0x0667  */
    /* JADX WARN: Code duplicated, block: B:97:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:99:0x06e9  */
    public static final void DownloadRow(final BrowserTabPool.DownloadEntry entry, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        Modifier modifier$iv$iv;
        Pair pair;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Context context;
        String doneText;
        String statusText;
        boolean invalid$iv;
        Object it$iv;
        Composer $composer2;
        String failureReason;
        String strStringResource;
        Composer $composer3 = $composer.startRestartGroup(1061584290);
        ComposerKt.sourceInformation($composer3, "C(DownloadRow)125@5137L4571:BrowserDownloadsSheet.kt#3hn1to");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1061584290, $dirty2, -1, "com.openminis.app.ui.browser.DownloadRow (BrowserDownloadsSheet.kt:124)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(10), 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                modifier$iv$iv = modifier$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((390 >> 6) & 112) | 6;
                RowScope $this$DownloadRow_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1143964204, "C139@5759L83,140@5851L29,141@5889L2885,201@8783L28:BrowserDownloadsSheet.kt#3hn1to");
                switch (WhenMappings.$EnumSwitchMapping$0[entry.getState().ordinal()]) {
                    case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                        $composer3.startReplaceGroup(-1976565470);
                        ComposerKt.sourceInformation($composer3, "133@5462L11");
                        pair = TuplesKt.to(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU()));
                        $composer3.endReplaceGroup();
                        break;
                    case 2:
                        $composer3.startReplaceGroup(-1976561310);
                        $composer3.endReplaceGroup();
                        pair = TuplesKt.to(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), Color.box-impl(OmegaTokens.INSTANCE.getOk-0d7_KjU()));
                        break;
                    case 3:
                        $composer3.startReplaceGroup(-1976557244);
                        ComposerKt.sourceInformation($composer3, "137@5723L11");
                        pair = TuplesKt.to(ErrorOutlineKt.getErrorOutline(Icons.INSTANCE.getDefault()), Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU()));
                        $composer3.endReplaceGroup();
                        break;
                    default:
                        $composer3.startReplaceGroup(-1976568084);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ImageVector icon = (ImageVector) pair.component1();
                long tint = ((Color) pair.component2()).unbox-impl();
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), tint, $composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                Modifier modifier$iv = RowScope.weight$default($this$DownloadRow_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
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
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1107132137, "C145@6147L10,142@5942L321,149@6276L29:BrowserDownloadsSheet.kt#3hn1to");
                TextKt.Text--4IGK_g(BrowserTabPool.Companion.middleTruncated(entry.getFilename(), 24, 12), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55294);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                switch (WhenMappings.$EnumSwitchMapping$0[entry.getState().ordinal()]) {
                    case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                        $composer3.startReplaceGroup(-1106722380);
                        ComposerKt.sourceInformation($composer3, "152@6448L7,165@7137L10,166@7206L11,163@7049L208,168@7278L29");
                        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer3.consume(this_$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        context = (Context) objConsume;
                        doneText = Formatter.formatShortFileSize(context, entry.getBytesDone());
                        if (entry.getTotalBytes() > 0) {
                            String totalText = Formatter.formatShortFileSize(context, entry.getTotalBytes());
                            int pct = (int) ((entry.getBytesDone() * ((long) 100)) / entry.getTotalBytes());
                            statusText = pct + "% · " + doneText + " / " + totalText;
                        } else {
                            statusText = doneText;
                        }
                        Intrinsics.checkNotNull(statusText);
                        TextKt.Text--4IGK_g(statusText, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                        if (entry.getTotalBytes() > 0) {
                            $composer3.startReplaceGroup(-1105808686);
                            ComposerKt.sourceInformation($composer3, "171@7444L127,170@7380L282");
                            $composer3.startReplaceGroup(-35668571);
                            ComposerKt.sourceInformation($composer3, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
                            invalid$iv = $composer3.changedInstance(entry);
                            it$iv = $composer3.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return Float.valueOf(BrowserDownloadsSheetKt.DownloadRow$lambda$6$lambda$5$lambda$4$lambda$3(entry));
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer3.endReplaceGroup();
                            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, (Function1) null, $composer3, 48, 124);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-1105482287);
                            ComposerKt.sourceInformation($composer3, "177@7716L59");
                            ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, $composer3, 6, 30);
                            $composer3.endReplaceGroup();
                        }
                        $composer3.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer3.startReplaceGroup(-1105290769);
                        ComposerKt.sourceInformation($composer3, "181@7923L7,185@8133L10,186@8202L11,182@7951L302");
                        CompositionLocal this_$iv2 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = $composer3.consume(this_$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        String shortFileSize = Formatter.formatShortFileSize((Context) objConsume2, entry.getBytesDone());
                        Intrinsics.checkNotNullExpressionValue(shortFileSize, "formatShortFileSize(...)");
                        TextKt.Text--4IGK_g(shortFileSize, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                        $composer3.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 3:
                        $composer3.startReplaceGroup(-1104840587);
                        ComposerKt.sourceInformation($composer3, "193@8527L10,194@8596L11,190@8349L383");
                        failureReason = entry.getFailureReason();
                        $composer3.startReplaceGroup(-35638678);
                        ComposerKt.sourceInformation($composer3, "192@8430L49");
                        if (failureReason == null) {
                            strStringResource = failureReason;
                        } else {
                            strStringResource = StringResources_androidKt.stringResource(R.string.browser_downloads_failed, $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        TextKt.Text--4IGK_g(strStringResource, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 3120, 55290);
                        $composer3.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    default:
                        $composer3.startReplaceGroup(-35702284);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                switch (WhenMappings.$EnumSwitchMapping$0[entry.getState().ordinal()]) {
                    case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                        $composer3.startReplaceGroup(-1140531296);
                        ComposerKt.sourceInformation($composer3, "204@8915L315");
                        $composer2 = $composer3;
                        IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m74getLambda2$app_githubDebug(), $composer3, (($dirty2 >> 3) & 14) | 196608, 30);
                        $composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer3.startReplaceGroup(-1140132822);
                        ComposerKt.sourceInformation($composer3, "213@9317L305");
                        IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m75getLambda3$app_githubDebug(), $composer3, (($dirty2 >> 6) & 14) | 196608, 30);
                        $composer3.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        break;
                    case 3:
                        $composer3.startReplaceGroup(-1976429013);
                        $composer3.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        break;
                    default:
                        $composer3.startReplaceGroup(-1976455911);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                modifier$iv$iv = modifier$iv$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((390 >> 6) & 112) | 6;
            RowScope $this$DownloadRow_u24lambda_u247 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1143964204, "C139@5759L83,140@5851L29,141@5889L2885,201@8783L28:BrowserDownloadsSheet.kt#3hn1to");
            switch (WhenMappings.$EnumSwitchMapping$0[entry.getState().ordinal()]) {
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    $composer3.startReplaceGroup(-1976565470);
                    ComposerKt.sourceInformation($composer3, "133@5462L11");
                    pair = TuplesKt.to(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU()));
                    $composer3.endReplaceGroup();
                    break;
                case 2:
                    $composer3.startReplaceGroup(-1976561310);
                    $composer3.endReplaceGroup();
                    pair = TuplesKt.to(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), Color.box-impl(OmegaTokens.INSTANCE.getOk-0d7_KjU()));
                    break;
                case 3:
                    $composer3.startReplaceGroup(-1976557244);
                    ComposerKt.sourceInformation($composer3, "137@5723L11");
                    pair = TuplesKt.to(ErrorOutlineKt.getErrorOutline(Icons.INSTANCE.getDefault()), Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU()));
                    $composer3.endReplaceGroup();
                    break;
                default:
                    $composer3.startReplaceGroup(-1976568084);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ImageVector icon2 = (ImageVector) pair.component1();
            long tint2 = ((Color) pair.component2()).unbox-impl();
            IconKt.Icon-ww6aTOc(icon2, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), tint2, $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$DownloadRow_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1107132137, "C145@6147L10,142@5942L321,149@6276L29:BrowserDownloadsSheet.kt#3hn1to");
            TextKt.Text--4IGK_g(BrowserTabPool.Companion.middleTruncated(entry.getFilename(), 24, 12), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55294);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
            switch (WhenMappings.$EnumSwitchMapping$0[entry.getState().ordinal()]) {
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    $composer3.startReplaceGroup(-1106722380);
                    ComposerKt.sourceInformation($composer3, "152@6448L7,165@7137L10,166@7206L11,163@7049L208,168@7278L29");
                    CompositionLocal this_$iv3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer3.consume(this_$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    context = (Context) objConsume3;
                    doneText = Formatter.formatShortFileSize(context, entry.getBytesDone());
                    if (entry.getTotalBytes() > 0) {
                        String totalText2 = Formatter.formatShortFileSize(context, entry.getTotalBytes());
                        int pct2 = (int) ((entry.getBytesDone() * ((long) 100)) / entry.getTotalBytes());
                        statusText = pct2 + "% · " + doneText + " / " + totalText2;
                    } else {
                        statusText = doneText;
                    }
                    Intrinsics.checkNotNull(statusText);
                    TextKt.Text--4IGK_g(statusText, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                    if (entry.getTotalBytes() > 0) {
                        $composer3.startReplaceGroup(-1105808686);
                        ComposerKt.sourceInformation($composer3, "171@7444L127,170@7380L282");
                        $composer3.startReplaceGroup(-35668571);
                        ComposerKt.sourceInformation($composer3, "CC(remember):BrowserDownloadsSheet.kt#9igjgp");
                        invalid$iv = $composer3.changedInstance(entry);
                        it$iv = $composer3.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Float.valueOf(BrowserDownloadsSheetKt.DownloadRow$lambda$6$lambda$5$lambda$4$lambda$3(entry));
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        } else {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Float.valueOf(BrowserDownloadsSheetKt.DownloadRow$lambda$6$lambda$5$lambda$4$lambda$3(entry));
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                            it$iv = value$iv3;
                        }
                        $composer3.endReplaceGroup();
                        ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) it$iv, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, (Function1) null, $composer3, 48, 124);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-1105482287);
                        ComposerKt.sourceInformation($composer3, "177@7716L59");
                        ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, $composer3, 6, 30);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                    break;
                case 2:
                    $composer3.startReplaceGroup(-1105290769);
                    ComposerKt.sourceInformation($composer3, "181@7923L7,185@8133L10,186@8202L11,182@7951L302");
                    CompositionLocal this_$iv4 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume4 = $composer3.consume(this_$iv4);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    String shortFileSize2 = Formatter.formatShortFileSize((Context) objConsume4, entry.getBytesDone());
                    Intrinsics.checkNotNullExpressionValue(shortFileSize2, "formatShortFileSize(...)");
                    TextKt.Text--4IGK_g(shortFileSize2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 0, 65530);
                    $composer3.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                    break;
                case 3:
                    $composer3.startReplaceGroup(-1104840587);
                    ComposerKt.sourceInformation($composer3, "193@8527L10,194@8596L11,190@8349L383");
                    failureReason = entry.getFailureReason();
                    $composer3.startReplaceGroup(-35638678);
                    ComposerKt.sourceInformation($composer3, "192@8430L49");
                    if (failureReason == null) {
                        strStringResource = failureReason;
                    } else {
                        strStringResource = StringResources_androidKt.stringResource(R.string.browser_downloads_failed, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    TextKt.Text--4IGK_g(strStringResource, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, 0, 3120, 55290);
                    $composer3.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
                    break;
                default:
                    $composer3.startReplaceGroup(-35702284);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            switch (WhenMappings.$EnumSwitchMapping$0[entry.getState().ordinal()]) {
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    $composer3.startReplaceGroup(-1140531296);
                    ComposerKt.sourceInformation($composer3, "204@8915L315");
                    $composer2 = $composer3;
                    IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m74getLambda2$app_githubDebug(), $composer3, (($dirty2 >> 3) & 14) | 196608, 30);
                    $composer2.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    break;
                case 2:
                    $composer3.startReplaceGroup(-1140132822);
                    ComposerKt.sourceInformation($composer3, "213@9317L305");
                    IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m75getLambda3$app_githubDebug(), $composer3, (($dirty2 >> 6) & 14) | 196608, 30);
                    $composer3.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                case 3:
                    $composer3.startReplaceGroup(-1976429013);
                    $composer3.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                default:
                    $composer3.startReplaceGroup(-1976455911);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserDownloadsSheetKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserDownloadsSheetKt.DownloadRow$lambda$7(entry, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float DownloadRow$lambda$6$lambda$5$lambda$4$lambda$3(BrowserTabPool.DownloadEntry $entry) {
        return RangesKt.coerceIn($entry.getBytesDone() / $entry.getTotalBytes(), 0.0f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDownloadedFile(Context context, BrowserTabPool.DownloadEntry entry) {
        File file = entry.getDestination();
        if (file != null && file.exists()) {
            try {
                Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
                String ext = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
                String mime = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
                if (mime == null) {
                    mime = "*/*";
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uri, mime);
                intent.addFlags(1);
                intent.addFlags(268435456);
                context.startActivity(Intent.createChooser(intent, null));
            } catch (Exception e) {
                Log.w("BrowserDownloads", "open failed: " + e.getMessage());
            }
        }
    }
}
