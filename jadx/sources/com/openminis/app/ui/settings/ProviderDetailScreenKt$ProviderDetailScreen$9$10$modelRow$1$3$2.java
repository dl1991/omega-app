package com.openminis.app.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.providers.ModelTester;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ ModelEntry $entry;
    final /* synthetic */ boolean $hasBadge;
    final /* synthetic */ List<String> $inputModalities;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ List<String> $outputModalities;
    final /* synthetic */ Function1<String, Unit> $testOne;
    final /* synthetic */ State<Map<String, ModelTester.Result>> $testResults$delegate;
    final /* synthetic */ MutableState<Set<String>> $testingIds$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$2(ProviderInstance providerInstance, ModelEntry modelEntry, Function1<? super String, Unit> function1, boolean z, State<? extends Map<String, ModelTester.Result>> state, MutableState<Set<String>> mutableState, List<String> list, List<String> list2) {
        this.$instance = providerInstance;
        this.$entry = modelEntry;
        this.$testOne = function1;
        this.$hasBadge = z;
        this.$testResults$delegate = state;
        this.$testingIds$delegate = mutableState;
        this.$inputModalities = list;
        this.$outputModalities = list2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        long j;
        Function0 factory$iv$iv$iv2;
        ComposerKt.sourceInformation($composer, "C835@47095L1887:ProviderDetailScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1829916502, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:835)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ProviderInstance providerInstance = this.$instance;
            final ModelEntry modelEntry = this.$entry;
            final Function1<String, Unit> function1 = this.$testOne;
            boolean z = this.$hasBadge;
            State<Map<String, ModelTester.Result>> state = this.$testResults$delegate;
            MutableState<Set<String>> mutableState = this.$testingIds$delegate;
            List<String> list = this.$inputModalities;
            List<String> list2 = this.$outputModalities;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1133123305, "C838@47388L777,851@48198L28,855@48478L27,852@48259L246:ProviderDetailScreen.kt#jsbuih");
            ModelTester.Result r = (ModelTester.Result) ProviderDetailScreenKt.ProviderDetailScreen$lambda$55(state).get(ModelTester.INSTANCE.key(providerInstance.getId(), modelEntry.getModel().getId()));
            boolean testing = ProviderDetailScreenKt.ProviderDetailScreen$lambda$57(mutableState).contains(modelEntry.getModel().getId());
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8));
            if (testing) {
                $composer.startReplaceGroup(1560587190);
                ComposerKt.sourceInformation($composer, "843@47667L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer.endReplaceGroup();
            } else if (r == null) {
                $composer.startReplaceGroup(1560590785);
                ComposerKt.sourceInformation($composer, "844@47762L11");
                j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                $composer.endReplaceGroup();
            } else if (r.getOk()) {
                $composer.startReplaceGroup(1560594065);
                $composer.endReplaceGroup();
                j = OmegaTokens.INSTANCE.getOk-0d7_KjU();
            } else {
                $composer.startReplaceGroup(1560596788);
                ComposerKt.sourceInformation($composer, "846@47967L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU();
                $composer.endReplaceGroup();
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU(modifier, j, RoundedCornerShapeKt.getCircleShape()), $composer, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            $composer.startReplaceGroup(1560607699);
            ComposerKt.sourceInformation($composer, "853@48371L15");
            String strT = testing ? "…" : LangKt.t("测试", "Test", $composer, 54);
            $composer.endReplaceGroup();
            boolean z2 = !testing;
            $composer.startReplaceGroup(1560612778);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(modelEntry);
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$2.invoke$lambda$3$lambda$1$lambda$0(function1, modelEntry);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            ProviderDetailScreenKt.ModelTestPill(strT, z2, (Function0) value$iv, $composer, 0);
            $composer.startReplaceGroup(1560615085);
            ComposerKt.sourceInformation($composer, "857@48590L328");
            if (z) {
                Modifier modifier$iv2 = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72));
                Alignment contentAlignment$iv = Alignment.Companion.getCenterEnd();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $i$f$Box = $changed$iv$iv2 << 6;
                int $changed$iv$iv$iv2 = ($i$f$Box & 896) | 6;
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
                int i4 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1918655230, "C861@48829L51:ProviderDetailScreen.kt#jsbuih");
                ProviderDetailScreenKt.ModalityIconsRow(list, list2, $composer, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$1$lambda$0(Function1 $testOne, ModelEntry $entry) {
        $testOne.invoke($entry.getModel().getId());
        return Unit.INSTANCE;
    }
}
