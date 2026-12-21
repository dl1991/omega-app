package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubAgentsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class SubAgentsScreenKt$SubAgentsScreen$1$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Integer> $generation$delegate;
    final /* synthetic */ Function1<String, Unit> $onOpen;
    final /* synthetic */ ProviderRepository $repo;
    final /* synthetic */ List<SubAgentDefinition> $roster;

    /* JADX WARN: Multi-variable type inference failed */
    SubAgentsScreenKt$SubAgentsScreen$1$2$1(List<SubAgentDefinition> list, ProviderRepository providerRepository, Context context, Function1<? super String, Unit> function1, MutableState<Integer> mutableState) {
        this.$roster = list;
        this.$repo = providerRepository;
        this.$context = context;
        this.$onOpen = function1;
        this.$generation$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0331  */
    /* JADX WARN: Code duplicated, block: B:67:0x0334  */
    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Context context;
        boolean z;
        ModelGroup modelGroupGroup;
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation(composer, "C*142@7064L2416:SubAgentsScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1586488414, $changed, -1, "com.openminis.app.ui.settings.SubAgentsScreen.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:141)");
            }
            Iterable $this$forEachIndexed$iv = this.$roster;
            final List<SubAgentDefinition> list = this.$roster;
            final ProviderRepository providerRepository = this.$repo;
            Context context2 = this.$context;
            final Function1<String, Unit> function1 = this.$onOpen;
            final MutableState<Integer> mutableState = this.$generation$delegate;
            int $i$f$forEachIndexed = 0;
            final int index$iv = 0;
            Iterator it = $this$forEachIndexed$iv.iterator();
            while (it.hasNext()) {
                Object item$iv = it.next();
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final SubAgentDefinition def = (SubAgentDefinition) item$iv;
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier(composer, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                Iterator it2 = it;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    composer.createNode(factory$iv$iv$iv);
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
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u249_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 417527297, "C143@7138L600:SubAgentsScreen.kt#jsbuih");
                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
                ComposerKt.sourceInformationMarkerStart($composer, -2056964889, "C150@7607L18,144@7189L527:SubAgentsScreen.kt#jsbuih");
                String strDisplayName = def.displayName(context2);
                boolean zIsBuiltIn = def.isBuiltIn();
                String strDisplayDescription = def.displayDescription(context2);
                String it3 = def.getModelGroupId();
                String name = null;
                if (it3 != null && (modelGroupGroup = providerRepository.group(it3)) != null) {
                    name = modelGroupGroup.getName();
                }
                $composer.startReplaceGroup(-2006008724);
                ComposerKt.sourceInformation($composer, "149@7522L45");
                String strStringResource = name == null ? StringResources_androidKt.stringResource(R.string.sub_agent_model_auto, $composer, 0) : name;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-2006003489);
                ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(def);
                Object value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                    context = context2;
                    if (value$iv == Composer.Companion.getEmpty()) {
                    }
                    Function0 function0 = (Function0) value$iv;
                    $composer.endReplaceGroup();
                    if (index$iv < CollectionsKt.getLastIndex(list)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    SubAgentsScreenKt.SubAgentRosterRow(strDisplayName, zIsBuiltIn, strDisplayDescription, strStringResource, function0, z, $composer, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.startReplaceGroup(-402131493);
                    ComposerKt.sourceInformation($composer, "166@8604L46,165@8554L421,175@9050L46,174@9000L440");
                    if (list.size() <= 1 && !def.isBuiltIn()) {
                        $composer.startReplaceGroup(-402128740);
                        ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(providerRepository) | $composer.changedInstance(list) | $composer.changed(index$iv);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$2$1$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return SubAgentsScreenKt$SubAgentsScreen$1$2$1.invoke$lambda$9$lambda$8$lambda$5$lambda$4(providerRepository, list, index$iv, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        }
                        Function0 function2 = (Function0) it$iv;
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton(function2, (Modifier) null, index$iv > 1, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m466getLambda1$app_githubDebug(), $composer, 196608, 26);
                        $composer.startReplaceGroup(-402114468);
                        ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                        boolean invalid$iv3 = $composer.changedInstance(providerRepository) | $composer.changedInstance(list) | $composer.changed(index$iv);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$2$1$$ExternalSyntheticLambda2
                                public final Object invoke() {
                                    return SubAgentsScreenKt$SubAgentsScreen$1$2$1.invoke$lambda$9$lambda$8$lambda$7$lambda$6(providerRepository, list, index$iv, mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv2 = value$iv3;
                        }
                        Function0 function3 = (Function0) it$iv2;
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton(function3, (Modifier) null, index$iv < CollectionsKt.getLastIndex(list), (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m467getLambda2$app_githubDebug(), $composer, 196608, 26);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    composer = $composer;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    it = it2;
                    index$iv = index$iv2;
                    context2 = context;
                } else {
                    context = context2;
                }
                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$2$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SubAgentsScreenKt$SubAgentsScreen$1$2$1.invoke$lambda$9$lambda$8$lambda$3$lambda$2$lambda$1(function1, def);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                Function0 function4 = (Function0) value$iv;
                $composer.endReplaceGroup();
                if (index$iv < CollectionsKt.getLastIndex(list)) {
                    z = true;
                } else {
                    z = false;
                }
                SubAgentsScreenKt.SubAgentRosterRow(strDisplayName, zIsBuiltIn, strDisplayDescription, strStringResource, function4, z, $composer, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(-402131493);
                ComposerKt.sourceInformation($composer, "166@8604L46,165@8554L421,175@9050L46,174@9000L440");
                if (list.size() <= 1) {
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                composer = $composer;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                it = it2;
                index$iv = index$iv2;
                context2 = context;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$3$lambda$2$lambda$1(Function1 $onOpen, SubAgentDefinition $def) {
        $onOpen.invoke($def.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4(ProviderRepository $repo, List $roster, int $i, MutableState $generation$delegate) {
        SubAgentsScreenKt.move($repo, $roster, $i, $i - 1);
        SubAgentsScreenKt.SubAgentsScreen$lambda$3($generation$delegate, SubAgentsScreenKt.SubAgentsScreen$lambda$2($generation$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(ProviderRepository $repo, List $roster, int $i, MutableState $generation$delegate) {
        SubAgentsScreenKt.move($repo, $roster, $i, $i + 1);
        SubAgentsScreenKt.SubAgentsScreen$lambda$3($generation$delegate, SubAgentsScreenKt.SubAgentsScreen$lambda$2($generation$delegate) + 1);
        return Unit.INSTANCE;
    }
}
