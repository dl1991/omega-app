package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.PopupProperties;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.mibot.providers.ModelTester;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1 implements Function4<ModelEntry, Boolean, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<ModelEntry> $entryToDelete$delegate;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ MutableState<String> $menuEntryId$delegate;
    final /* synthetic */ Function1<String, Unit> $onModelEntryClick;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ Function1<String, Unit> $testOne;
    final /* synthetic */ State<Map<String, ModelTester.Result>> $testResults$delegate;
    final /* synthetic */ MutableState<Set<String>> $testingIds$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1(Function1<? super String, Unit> function1, MutableState<String> mutableState, ProviderInstance providerInstance, State<? extends Map<String, ModelTester.Result>> state, Function1<? super String, Unit> function2, MutableState<Set<String>> mutableState2, ProviderRepository providerRepository, MutableState<ModelEntry> mutableState3) {
        this.$onModelEntryClick = function1;
        this.$menuEntryId$delegate = mutableState;
        this.$instance = providerInstance;
        this.$testResults$delegate = state;
        this.$testOne = function2;
        this.$testingIds$delegate = mutableState2;
        this.$providerRepository = providerRepository;
        this.$entryToDelete$delegate = mutableState3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((ModelEntry) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:43:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x0219  */
    /* JADX WARN: Code duplicated, block: B:52:0x0223  */
    /* JADX WARN: Code duplicated, block: B:55:0x023d A[LOOP:1: B:50:0x021d->B:55:0x023d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0247  */
    /* JADX WARN: Code duplicated, block: B:63:0x025b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0265  */
    /* JADX WARN: Code duplicated, block: B:69:0x027f A[LOOP:0: B:64:0x025f->B:69:0x027f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x028c  */
    /* JADX WARN: Code duplicated, block: B:74:0x028e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:78:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x0300  */
    /* JADX WARN: Code duplicated, block: B:84:0x031e  */
    /* JADX WARN: Code duplicated, block: B:86:0x033e  */
    /* JADX WARN: Code duplicated, block: B:89:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x042f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final void invoke(final ModelEntry entry, boolean showRowDivider, Composer $composer, int $changed) {
        MeasurePolicy measurePolicy$iv;
        List<String> inputModalities;
        List<String> outputModalities;
        List<String> list;
        List<String> $this$any$iv;
        Iterator it;
        boolean z;
        Object element$iv;
        Iterator it2;
        Iterable $this$any$iv2;
        boolean hasBadge;
        StringBuilder $this$invoke_u24lambda_u2411_u24lambda_u248;
        String it3;
        ModelTester.Result r;
        Object it$iv;
        StringBuilder sbAppend;
        List<String> $this$any$iv3;
        int $i$f$any;
        Iterator it4;
        boolean z2;
        Object element$iv2;
        Iterable $this$any$iv4;
        int $i$f$any2;
        Intrinsics.checkNotNullParameter(entry, "entry");
        ComposerKt.sourceInformation($composer, "C794@44384L26,775@43031L31,764@42322L9800:ProviderDetailScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2025375884, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:764)");
        }
        Modifier modifierThen = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(entry.isHidden() ? AlphaKt.alpha(Modifier.Companion, 0.45f) : Modifier.Companion);
        $composer.startReplaceGroup(845340268);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(entry);
        final MutableState<String> mutableState = this.$menuEntryId$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1.invoke$lambda$1$lambda$0(entry, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv2 = value$iv;
        }
        Function0 function0 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(845296977);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$onModelEntryClick) | $composer.changedInstance(entry);
        final Function1<String, Unit> function1 = this.$onModelEntryClick;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1.invoke$lambda$3$lambda$2(function1, entry);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv3 = value$iv2;
        }
        $composer.endReplaceGroup();
        Modifier modifier$iv = ClickableKt.combinedClickable-hoGz1lA$default(modifierThen, false, (String) null, (Role) null, (String) null, function0, (Function0) null, false, (MutableInteractionSource) null, (Function0) it$iv3, 239, (Object) null);
        ProviderInstance providerInstance = this.$instance;
        State<Map<String, ModelTester.Result>> state = this.$testResults$delegate;
        Function1<String, Unit> function2 = this.$testOne;
        MutableState<Set<String>> mutableState2 = this.$testingIds$delegate;
        final MutableState<String> mutableState3 = this.$menuEntryId$delegate;
        ProviderRepository providerRepository = this.$providerRepository;
        MutableState<ModelEntry> mutableState4 = this.$entryToDelete$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
        int $changed$iv$iv = (0 << 3) & 112;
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
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            measurePolicy$iv = measurePolicy$iv2;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1221995203, "C834@47065L1943,808@45304L3727,874@49489L22,875@49535L2569,872@49372L2732:ProviderDetailScreen.kt#jsbuih");
            inputModalities = entry.getModel().getInputModalities();
            if (inputModalities == null) {
                inputModalities = CollectionsKt.emptyList();
            }
            List<String> list2 = inputModalities;
            outputModalities = entry.getModel().getOutputModalities();
            if (outputModalities == null) {
                outputModalities = CollectionsKt.emptyList();
            }
            list = outputModalities;
            $this$any$iv = list2;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    element$iv = it.next();
                    it2 = it;
                    $this$any$iv2 = $this$any$iv;
                    if (ProviderDetailScreenKt.modalityIconKeys.contains((String) element$iv)) {
                        z = true;
                        break;
                    } else {
                        it = it2;
                        $this$any$iv = $this$any$iv2;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                hasBadge = true;
            } else {
                $this$any$iv3 = list;
                $i$f$any = 0;
                if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                    it4 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z2 = false;
                            break;
                        }
                        element$iv2 = it4.next();
                        $this$any$iv4 = $this$any$iv3;
                        $i$f$any2 = $i$f$any;
                        if (ProviderDetailScreenKt.modalityOutputIconKeys.contains((String) element$iv2)) {
                            z2 = true;
                            break;
                        } else {
                            $this$any$iv3 = $this$any$iv4;
                            $i$f$any = $i$f$any2;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    hasBadge = true;
                } else {
                    hasBadge = false;
                }
            }
            String displayName = entry.getModel().getDisplayName();
            $this$invoke_u24lambda_u2411_u24lambda_u248 = new StringBuilder();
            $this$invoke_u24lambda_u2411_u24lambda_u248.append(entry.getModel().getId());
            it3 = ProviderDetailScreenKt.compactTokens(entry.getModel().getContextWindow());
            if (it3 != null) {
                $this$invoke_u24lambda_u2411_u24lambda_u248.append(" · ").append(it3);
            }
            r = (ModelTester.Result) ProviderDetailScreenKt.ProviderDetailScreen$lambda$55(state).get(ModelTester.INSTANCE.key(providerInstance.getId(), entry.getModel().getId()));
            if (r != null) {
                StringBuilder sbAppend2 = $this$invoke_u24lambda_u2411_u24lambda_u248.append("\n");
                if (r.getOk()) {
                    sbAppend = new StringBuilder().append("✓ ").append(r.getLatencyMs()).append(" ms");
                } else {
                    sbAppend = new StringBuilder().append("✗ ").append(r.getReason());
                }
                sbAppend2.append(sbAppend.toString());
            }
            SettingsComponentsKt.m682SettingsRowGQfvpZY(displayName, $this$invoke_u24lambda_u2411_u24lambda_u248.toString(), null, 0L, null, true, showRowDivider, 0L, ComposableLambdaKt.rememberComposableLambda(-1829916502, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$2(providerInstance, entry, function2, hasBadge, state, mutableState2, list2, list), $composer, 54), Dp.constructor-impl(72), null, $composer, (($changed << 15) & 3670016) | 906190848, 0, 1164);
            boolean zAreEqual = Intrinsics.areEqual(ProviderDetailScreenKt.ProviderDetailScreen$lambda$15(mutableState3), entry.getId());
            $composer.startReplaceGroup(-1978944633);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1.invoke$lambda$11$lambda$10$lambda$9(mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(zAreEqual, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-165253207, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4(providerRepository, entry, mutableState3, mutableState4), $composer, 54), $composer, 48, 48, 2044);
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
        measurePolicy$iv = measurePolicy$iv2;
        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
        int i3 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
        int i4 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1221995203, "C834@47065L1943,808@45304L3727,874@49489L22,875@49535L2569,872@49372L2732:ProviderDetailScreen.kt#jsbuih");
        inputModalities = entry.getModel().getInputModalities();
        if (inputModalities == null) {
            inputModalities = CollectionsKt.emptyList();
        }
        List<String> list3 = inputModalities;
        outputModalities = entry.getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        list = outputModalities;
        $this$any$iv = list3;
        if (!($this$any$iv instanceof Collection)) {
            it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                element$iv = it.next();
                it2 = it;
                $this$any$iv2 = $this$any$iv;
                if (ProviderDetailScreenKt.modalityIconKeys.contains((String) element$iv)) {
                    z = true;
                    break;
                } else {
                    it = it2;
                    $this$any$iv = $this$any$iv2;
                }
            }
        } else {
            it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                element$iv = it.next();
                it2 = it;
                $this$any$iv2 = $this$any$iv;
                if (ProviderDetailScreenKt.modalityIconKeys.contains((String) element$iv)) {
                    z = true;
                    break;
                } else {
                    it = it2;
                    $this$any$iv = $this$any$iv2;
                }
            }
        }
        if (z) {
            $this$any$iv3 = list;
            $i$f$any = 0;
            if (!($this$any$iv3 instanceof Collection)) {
                it4 = $this$any$iv3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z2 = false;
                        break;
                    }
                    element$iv2 = it4.next();
                    $this$any$iv4 = $this$any$iv3;
                    $i$f$any2 = $i$f$any;
                    if (ProviderDetailScreenKt.modalityOutputIconKeys.contains((String) element$iv2)) {
                        z2 = true;
                        break;
                    } else {
                        $this$any$iv3 = $this$any$iv4;
                        $i$f$any = $i$f$any2;
                    }
                }
            } else {
                it4 = $this$any$iv3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z2 = false;
                        break;
                    }
                    element$iv2 = it4.next();
                    $this$any$iv4 = $this$any$iv3;
                    $i$f$any2 = $i$f$any;
                    if (ProviderDetailScreenKt.modalityOutputIconKeys.contains((String) element$iv2)) {
                        z2 = true;
                        break;
                    } else {
                        $this$any$iv3 = $this$any$iv4;
                        $i$f$any = $i$f$any2;
                    }
                }
            }
            if (z2) {
                hasBadge = true;
            } else {
                hasBadge = false;
            }
        } else {
            hasBadge = true;
        }
        String displayName2 = entry.getModel().getDisplayName();
        $this$invoke_u24lambda_u2411_u24lambda_u248 = new StringBuilder();
        $this$invoke_u24lambda_u2411_u24lambda_u248.append(entry.getModel().getId());
        it3 = ProviderDetailScreenKt.compactTokens(entry.getModel().getContextWindow());
        if (it3 != null) {
            $this$invoke_u24lambda_u2411_u24lambda_u248.append(" · ").append(it3);
        }
        r = (ModelTester.Result) ProviderDetailScreenKt.ProviderDetailScreen$lambda$55(state).get(ModelTester.INSTANCE.key(providerInstance.getId(), entry.getModel().getId()));
        if (r != null) {
            StringBuilder sbAppend3 = $this$invoke_u24lambda_u2411_u24lambda_u248.append("\n");
            if (r.getOk()) {
                sbAppend = new StringBuilder().append("✓ ").append(r.getLatencyMs()).append(" ms");
            } else {
                sbAppend = new StringBuilder().append("✗ ").append(r.getReason());
            }
            sbAppend3.append(sbAppend.toString());
        }
        SettingsComponentsKt.m682SettingsRowGQfvpZY(displayName2, $this$invoke_u24lambda_u2411_u24lambda_u248.toString(), null, 0L, null, true, showRowDivider, 0L, ComposableLambdaKt.rememberComposableLambda(-1829916502, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$2(providerInstance, entry, function2, hasBadge, state, mutableState2, list3, list), $composer, 54), Dp.constructor-impl(72), null, $composer, (($changed << 15) & 3670016) | 906190848, 0, 1164);
        boolean zAreEqual2 = Intrinsics.areEqual(ProviderDetailScreenKt.ProviderDetailScreen$lambda$15(mutableState3), entry.getId());
        $composer.startReplaceGroup(-1978944633);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
        it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1.invoke$lambda$11$lambda$10$lambda$9(mutableState3);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv = value$iv4;
        }
        $composer.endReplaceGroup();
        AndroidMenu_androidKt.DropdownMenu-IlH_yew(zAreEqual2, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-165253207, true, new ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4(providerRepository, entry, mutableState3, mutableState4), $composer, 54), $composer, 48, 48, 2044);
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
    public static final Unit invoke$lambda$3$lambda$2(Function1 $onModelEntryClick, ModelEntry $entry) {
        $onModelEntryClick.invoke($entry.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ModelEntry $entry, MutableState $menuEntryId$delegate) {
        $menuEntryId$delegate.setValue($entry.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9(MutableState $menuEntryId$delegate) {
        $menuEntryId$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
