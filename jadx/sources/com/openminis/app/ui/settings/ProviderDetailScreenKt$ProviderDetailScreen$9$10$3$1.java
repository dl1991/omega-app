package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ ChipKind $connKind;
    final /* synthetic */ String $connLabel;
    final /* synthetic */ MutableState<Boolean> $connTesting$delegate;
    final /* synthetic */ Context $detailContext;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ CoroutineScope $scope;

    ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$1(String str, ChipKind chipKind, MutableState<Boolean> mutableState, CoroutineScope coroutineScope, Context context, ProviderRepository providerRepository, ProviderInstance providerInstance) {
        this.$connLabel = str;
        this.$connKind = chipKind;
        this.$connTesting$delegate = mutableState;
        this.$scope = coroutineScope;
        this.$detailContext = context;
        this.$providerRepository = providerRepository;
        this.$instance = providerInstance;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C696@38069L837:ProviderDetailScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1591016272, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:696)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            String str = this.$connLabel;
            ChipKind chipKind = this.$connKind;
            final MutableState<Boolean> mutableState = this.$connTesting$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            final Context context = this.$detailContext;
            final ProviderRepository providerRepository = this.$providerRepository;
            final ProviderInstance providerInstance = this.$instance;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -92178738, "C697@38234L31,701@38509L371,698@38294L586:ProviderDetailScreen.kt#jsbuih");
            MibotUiKt.StatusChip(str, chipKind, $composer, 0);
            $composer.startReplaceGroup(828314552);
            ComposerKt.sourceInformation($composer, "699@38406L15");
            String strT = ProviderDetailScreenKt.ProviderDetailScreen$lambda$63(mutableState) ? "…" : LangKt.t("测试", "Test", $composer, 54);
            $composer.endReplaceGroup();
            boolean z = !ProviderDetailScreenKt.ProviderDetailScreen$lambda$63(mutableState);
            $composer.startReplaceGroup(828319971);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(mutableState) | $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(providerRepository) | $composer.changedInstance(providerInstance);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$1.invoke$lambda$2$lambda$1$lambda$0(coroutineScope, mutableState, context, providerRepository, providerInstance);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ProviderDetailScreenKt.ModelTestPill(strT, z, (Function0) it$iv, $composer, 0);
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, MutableState $connTesting$delegate, Context $detailContext, ProviderRepository $providerRepository, ProviderInstance $instance) {
        ProviderDetailScreenKt.ProviderDetailScreen$lambda$64($connTesting$delegate, true);
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$3$1$1$1$1$1($detailContext, $providerRepository, $instance, $connTesting$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
