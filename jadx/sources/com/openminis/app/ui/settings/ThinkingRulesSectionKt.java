package com.openminis.app.ui.settings;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LargeAllocProbe;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.provider.thinking.ReasoningEchoPolicy;
import com.openminis.app.provider.thinking.ThinkingRule;
import com.openminis.app.provider.thinking.ThinkingWireFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingRulesSection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001as\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002"}, d2 = {"ThinkingRulesSection", "", "instance", "Lcom/openminis/app/data/model/ProviderInstance;", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "(Lcom/openminis/app/data/model/ProviderInstance;Lcom/openminis/app/data/repository/ProviderRepository;Landroidx/compose/runtime/Composer;I)V", "ThinkingRuleRow", "title", "", "subtitle", "locked", "", "onClick", "Lkotlin/Function0;", "onMoveUp", "onMoveDown", "onDelete", "showDivider", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "SettingsRowInsetDivider", "(Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "reloadKey", "", "defaultsExpanded", "editorRequest", "Lcom/openminis/app/ui/settings/ThinkingRuleEditorRequest;"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ThinkingRulesSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsRowInsetDivider$lambda$25(int i, Composer composer, int i2) {
        SettingsRowInsetDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingRuleRow$lambda$24(String str, String str2, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, boolean z2, int i, int i2, Composer composer, int i3) {
        ThinkingRuleRow(str, str2, z, function0, function1, function2, function3, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingRulesSection$lambda$0(ProviderInstance providerInstance, ProviderRepository providerRepository, int i, Composer composer, int i2) {
        ThinkingRulesSection(providerInstance, providerRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingRulesSection$lambda$19(ProviderInstance providerInstance, ProviderRepository providerRepository, int i, Composer composer, int i2) {
        ThinkingRulesSection(providerInstance, providerRepository, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ThinkingRulesSection(final ProviderInstance instance, final ProviderRepository providerRepository, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState editorRequest$delegate;
        String hit;
        final ProviderInstance providerInstance = instance;
        Intrinsics.checkNotNullParameter(providerInstance, "instance");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Composer $composer3 = $composer.startRestartGroup(-1587378760);
        ComposerKt.sourceInformation($composer3, "C(ThinkingRulesSection)88@4118L30,89@4177L34,90@4237L61,92@4322L82,94@4519L96,97@4635L111,100@4771L93,105@4904L47,106@4970L46,107@5024L4101,104@4870L4255,*221@9818L24,222@9865L180,219@9741L315:ThinkingRulesSection.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerInstance) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1587378760, $dirty2, -1, "com.openminis.app.ui.settings.ThinkingRulesSection (ThinkingRulesSection.kt:62)");
            }
            $composer3.startReplaceGroup(-1116009697);
            ComposerKt.sourceInformation($composer3, "65@3200L47,65@3175L816");
            if (!instance.getSupportsCustomThinkingRules()) {
                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.thinking_rules_section, $composer3, 0), null, null, ComposableSingletons$ThinkingRulesSectionKt.INSTANCE.m488getLambda1$app_githubDebug(), $composer3, 3072, 6);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return ThinkingRulesSectionKt.ThinkingRulesSection$lambda$0(providerInstance, providerRepository, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1115978685);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState reloadKey$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1115976793);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState defaultsExpanded$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1115974846);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState editorRequest$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            String id = instance.getId();
            int iThinkingRulesSection$lambda$2 = ThinkingRulesSection$lambda$2(reloadKey$delegate);
            $composer3.startReplaceGroup(-1115972105);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(id) | $composer3.changed(iThinkingRulesSection$lambda$2);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = providerRepository.thinkingRules(instance.getId());
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            List customRules = (List) it$iv4;
            $composer3.endReplaceGroup();
            String id2 = instance.getId();
            int iThinkingRulesSection$lambda$3 = ThinkingRulesSection$lambda$2(reloadKey$delegate);
            $composer3.startReplaceGroup(-1115965787);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(id2) | $composer3.changed(iThinkingRulesSection$lambda$3);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = providerRepository.thinkingRuleIds(instance.getId());
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            List customIds = (List) it$iv5;
            $composer3.endReplaceGroup();
            String id3 = instance.getId();
            int iThinkingRulesSection$lambda$4 = ThinkingRulesSection$lambda$2(reloadKey$delegate);
            $composer3.startReplaceGroup(-1115962060);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(id3) | $composer3.changed(iThinkingRulesSection$lambda$4);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = providerRepository.builtInThinkingRulesForDisplay(instance.getId());
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            List builtIns = (List) it$iv6;
            $composer3.endReplaceGroup();
            String id4 = instance.getId();
            int iThinkingRulesSection$lambda$5 = ThinkingRulesSection$lambda$2(reloadKey$delegate);
            $composer3.startReplaceGroup(-1115957726);
            ComposerKt.sourceInformation($composer3, "CC(remember):ThinkingRulesSection.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(id4) | $composer3.changed(iThinkingRulesSection$lambda$5);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = providerRepository.firstModelId(instance.getId());
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            String sampleModelId = (String) it$iv7;
            $composer3.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.thinking_rules_section, $composer3, 0), StringResources_androidKt.stringResource(R.string.thinking_rules_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1846513196, true, new AnonymousClass2(customRules, builtIns, customIds, providerRepository, instance, editorRequest$delegate2, reloadKey$delegate, defaultsExpanded$delegate), $composer3, 54), $composer3, 3072, 4);
            $composer3.startReplaceGroup(-1115815806);
            ComposerKt.sourceInformation($composer3, "210@9414L10,211@9474L11,208@9342L251");
            if (sampleModelId == null || (hit = ThinkingRuleEditorKt.resolveHitDescription(customRules, builtIns, sampleModelId)) == null) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                TextKt.Text--4IGK_g(hit, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(4), Dp.constructor-impl(32), 0.0f, 8, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65528);
            }
            $composer2.endReplaceGroup();
            final ThinkingRuleEditorRequest req = ThinkingRulesSection$lambda$8(editorRequest$delegate2);
            if (req == null) {
                providerInstance = instance;
            } else {
                $composer2.startReplaceGroup(-706764996);
                ComposerKt.sourceInformation($composer2, (String) r15);
                Composer $this$cache$iv = $composer2;
                Object it$iv8 = $this$cache$iv.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    editorRequest$delegate = editorRequest$delegate2;
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ThinkingRulesSectionKt.ThinkingRulesSection$lambda$18$lambda$15$lambda$14(editorRequest$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                } else {
                    editorRequest$delegate = editorRequest$delegate2;
                }
                Function0 function0 = (Function0) it$iv8;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-706763336);
                ComposerKt.sourceInformation($composer2, "CC(remember):ThinkingRulesSection.kt#9igjgp");
                providerInstance = instance;
                boolean invalid$iv5 = $composer2.changedInstance(providerRepository) | $composer2.changedInstance(providerInstance) | $composer2.changedInstance(req);
                Composer $this$cache$iv2 = $composer2;
                Object value$iv9 = $this$cache$iv2.rememberedValue();
                if (invalid$iv5 || value$iv9 == Composer.Companion.getEmpty()) {
                    final MutableState mutableState = editorRequest$delegate;
                    value$iv9 = new Function1() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return ThinkingRulesSectionKt.ThinkingRulesSection$lambda$18$lambda$17$lambda$16(providerRepository, instance, req, mutableState, reloadKey$delegate, (ThinkingRule) obj);
                        }
                    };
                    $this$cache$iv2.updateRememberedValue(value$iv9);
                }
                $composer2.endReplaceGroup();
                ThinkingRuleEditorKt.ThinkingRuleEditorDialog(req, function0, (Function1) value$iv9, $composer2, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return ThinkingRulesSectionKt.ThinkingRulesSection$lambda$19(providerInstance, providerRepository, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ThinkingRulesSection$lambda$2(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRulesSection$lambda$3(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ThinkingRulesSection$lambda$5(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRulesSection$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final ThinkingRuleEditorRequest ThinkingRulesSection$lambda$8(MutableState<ThinkingRuleEditorRequest> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ThinkingRuleEditorRequest) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingRulesSection$lambda$9(MutableState<ThinkingRuleEditorRequest> mutableState, ThinkingRuleEditorRequest thinkingRuleEditorRequest) {
        mutableState.setValue(thinkingRuleEditorRequest);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2, reason: invalid class name */
    /* JADX INFO: compiled from: ThinkingRulesSection.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<ThinkingRule> $builtIns;
        final /* synthetic */ List<String> $customIds;
        final /* synthetic */ List<ThinkingRule> $customRules;
        final /* synthetic */ MutableState<Boolean> $defaultsExpanded$delegate;
        final /* synthetic */ MutableState<ThinkingRuleEditorRequest> $editorRequest$delegate;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ MutableState<Integer> $reloadKey$delegate;

        AnonymousClass2(List<ThinkingRule> list, List<ThinkingRule> list2, List<String> list3, ProviderRepository providerRepository, ProviderInstance providerInstance, MutableState<ThinkingRuleEditorRequest> mutableState, MutableState<Integer> mutableState2, MutableState<Boolean> mutableState3) {
            this.$customRules = list;
            this.$builtIns = list2;
            this.$customIds = list3;
            this.$providerRepository = providerRepository;
            this.$instance = providerInstance;
            this.$editorRequest$delegate = mutableState;
            this.$reloadKey$delegate = mutableState2;
            this.$defaultsExpanded$delegate = mutableState3;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            String str;
            final String ruleId;
            final int idx;
            final MutableState<Integer> mutableState;
            Function0 function0;
            Function0 function1;
            final MutableState<Integer> mutableState2;
            Function0 function2;
            String ruleId2;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C147@6743L74,149@6896L11,150@6948L40,152@7046L279,146@6710L698,185@8407L48,187@8533L11,188@8576L499,184@8374L745:ThinkingRulesSection.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1846513196, $changed, -1, "com.openminis.app.ui.settings.ThinkingRulesSection.<anonymous> (ThinkingRulesSection.kt:109)");
                }
                $composer.startReplaceGroup(-706914389);
                ComposerKt.sourceInformation($composer, "*115@5401L198,111@5194L1441");
                Iterable $this$forEachIndexed$iv = this.$customRules;
                List<String> list = this.$customIds;
                final ProviderRepository providerRepository = this.$providerRepository;
                final ProviderInstance providerInstance = this.$instance;
                List<ThinkingRule> list2 = this.$customRules;
                final MutableState<ThinkingRuleEditorRequest> mutableState3 = this.$editorRequest$delegate;
                MutableState<Integer> mutableState4 = this.$reloadKey$delegate;
                int index$iv = 0;
                Iterator it = $this$forEachIndexed$iv.iterator();
                while (true) {
                    String str2 = "CC(remember):ThinkingRulesSection.kt#9igjgp";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object item$iv = it.next();
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ThinkingRule rule = (ThinkingRule) item$iv;
                    int idx2 = index$iv;
                    final String ruleId3 = (String) CollectionsKt.getOrNull(list, idx2);
                    String label = rule.getLabel();
                    MutableState<Integer> mutableState5 = mutableState4;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    String str3 = ThinkingRuleEditorKt.ruleScopeSummary(rule) + " · " + ThinkingRuleEditorKt.wireFormatSummary(rule.getWireFormat());
                    $composer.startReplaceGroup(-1345059895);
                    ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRulesSection.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(ruleId3) | $composer.changedInstance(rule);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$8$lambda$1$lambda$0(ruleId3, rule, mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function0 function3 = (Function0) it$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-706898750);
                    ComposerKt.sourceInformation($composer, "121@5681L269");
                    if (idx2 <= 0 || ruleId3 == null) {
                        ruleId = ruleId3;
                        idx = idx2;
                        mutableState3 = mutableState3;
                        mutableState = mutableState5;
                        str2 = "CC(remember):ThinkingRulesSection.kt#9igjgp";
                        function0 = null;
                    } else {
                        $composer.startReplaceGroup(-1345050864);
                        ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRulesSection.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(list) | $composer.changed(idx2) | $composer.changedInstance(providerRepository) | $composer.changedInstance(providerInstance);
                        Object value$iv2 = $composer.rememberedValue();
                        if (!invalid$iv2) {
                            ruleId2 = ruleId3;
                            if (value$iv2 != Composer.Companion.getEmpty()) {
                                mutableState = mutableState5;
                                ruleId = ruleId2;
                                idx = idx2;
                            }
                            $composer.endReplaceGroup();
                            function0 = (Function0) value$iv2;
                        } else {
                            ruleId2 = ruleId3;
                        }
                        ruleId = ruleId2;
                        idx = idx2;
                        final List<String> list3 = list;
                        final ProviderRepository providerRepository2 = providerRepository;
                        final ProviderInstance providerInstance2 = providerInstance;
                        mutableState = mutableState5;
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$8$lambda$3$lambda$2(list3, idx, providerRepository2, providerInstance2, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        $composer.endReplaceGroup();
                        function0 = (Function0) value$iv2;
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-706886538);
                    ComposerKt.sourceInformation($composer, "129@6082L269");
                    final int idx3 = idx;
                    if (idx3 >= CollectionsKt.getLastIndex(list2) || ruleId == null) {
                        list2 = list2;
                        function1 = null;
                    } else {
                        $composer.startReplaceGroup(-1345038032);
                        ComposerKt.sourceInformation($composer, str2);
                        boolean invalid$iv3 = $composer.changedInstance(list) | $composer.changed(idx3) | $composer.changedInstance(providerRepository) | $composer.changedInstance(providerInstance);
                        Object value$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || value$iv3 == Composer.Companion.getEmpty()) {
                            final List<String> list4 = list;
                            final ProviderRepository providerRepository3 = providerRepository;
                            final ProviderInstance providerInstance3 = providerInstance;
                            final MutableState<Integer> mutableState6 = mutableState;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda2
                                public final Object invoke() {
                                    return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$8$lambda$5$lambda$4(list4, idx3, providerRepository3, providerInstance3, mutableState6);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                        }
                        $composer.endReplaceGroup();
                        function1 = (Function0) value$iv3;
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-706873928);
                    ComposerKt.sourceInformation($composer, "137@6450L142");
                    if (ruleId == null) {
                        list = list;
                        mutableState2 = mutableState;
                        function2 = null;
                    } else {
                        $composer.startReplaceGroup(-1345026383);
                        ComposerKt.sourceInformation($composer, str2);
                        boolean invalid$iv4 = $composer.changedInstance(providerRepository) | $composer.changedInstance(providerInstance) | $composer.changed(ruleId);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv4 || it$iv2 == Composer.Companion.getEmpty()) {
                            mutableState2 = mutableState;
                            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda3
                                public final Object invoke() {
                                    return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$8$lambda$7$lambda$6(providerRepository, providerInstance, ruleId, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv4);
                            it$iv2 = value$iv4;
                        } else {
                            mutableState2 = mutableState;
                        }
                        $composer.endReplaceGroup();
                        function2 = (Function0) it$iv2;
                    }
                    $composer.endReplaceGroup();
                    MutableState<Integer> mutableState7 = mutableState2;
                    ThinkingRulesSectionKt.ThinkingRuleRow(label, str3, false, function3, function0, function1, function2, false, $composer, 384, 128);
                    mutableState3 = mutableState3;
                    list2 = list2;
                    providerInstance = providerInstance;
                    index$iv = index$iv2;
                    providerRepository = providerRepository;
                    list = list;
                    mutableState4 = mutableState7;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                }
                $composer.endReplaceGroup();
                String strStringResource = StringResources_androidKt.stringResource(R.string.thinking_rules_default_rules_count, new Object[]{Integer.valueOf(this.$builtIns.size())}, $composer, 0);
                ImageVector lock = LockKt.getLock(Icons.INSTANCE.getDefault());
                long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                boolean z = ThinkingRulesSectionKt.ThinkingRulesSection$lambda$5(this.$defaultsExpanded$delegate) || !this.$customRules.isEmpty();
                $composer.startReplaceGroup(-706856820);
                ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRulesSection.kt#9igjgp");
                final MutableState<Boolean> mutableState8 = this.$defaultsExpanded$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$10$lambda$9(mutableState8);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv3 = value$iv5;
                }
                $composer.endReplaceGroup();
                final MutableState<Boolean> mutableState9 = this.$defaultsExpanded$delegate;
                String str4 = "CC(remember):ThinkingRulesSection.kt#9igjgp";
                String str5 = " · ";
                SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource, null, lock, j, (Function0) it$iv3, false, z, 0L, ComposableLambdaKt.rememberComposableLambda(-1854788264, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt.ThinkingRulesSection.2.3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C156@7264L11,153@7064L247:ThinkingRulesSection.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1854788264, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRulesSection.<anonymous>.<anonymous> (ThinkingRulesSection.kt:153)");
                            }
                            IconKt.Icon-ww6aTOc(ThinkingRulesSectionKt.ThinkingRulesSection$lambda$5(mutableState9) ? KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault()) : ArrowDropDownKt.getArrowDropDown(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 48, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), 0.0f, null, $composer, 100884480, 0, 1666);
                $composer.startReplaceGroup(-706840933);
                ComposerKt.sourceInformation($composer, "*168@7821L412,163@7508L804");
                if (!ThinkingRulesSectionKt.ThinkingRulesSection$lambda$5(this.$defaultsExpanded$delegate)) {
                    str = str4;
                } else {
                    Iterable $this$forEachIndexed$iv3 = this.$builtIns;
                    List<ThinkingRule> list5 = this.$builtIns;
                    final MutableState<ThinkingRuleEditorRequest> mutableState10 = this.$editorRequest$delegate;
                    int index$iv3 = 0;
                    for (Object item$iv2 : $this$forEachIndexed$iv3) {
                        int index$iv4 = index$iv3 + 1;
                        if (index$iv3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final ThinkingRule rule2 = (ThinkingRule) item$iv2;
                        int idx4 = index$iv3;
                        String label2 = rule2.getLabel();
                        String str6 = str5;
                        String str7 = ThinkingRuleEditorKt.ruleScopeSummary(rule2) + str6 + ThinkingRuleEditorKt.wireFormatSummary(rule2.getWireFormat());
                        $composer.startReplaceGroup(-1344982241);
                        String str8 = str4;
                        ComposerKt.sourceInformation($composer, str8);
                        boolean invalid$iv5 = $composer.changedInstance(rule2);
                        Object it$iv4 = $composer.rememberedValue();
                        if (invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11(rule2, mutableState10);
                                }
                            };
                            $composer.updateRememberedValue(value$iv6);
                            it$iv4 = value$iv6;
                        }
                        Function0 function4 = (Function0) it$iv4;
                        $composer.endReplaceGroup();
                        ThinkingRulesSectionKt.ThinkingRuleRow(label2, str7, true, function4, null, null, null, idx4 < CollectionsKt.getLastIndex(list5), $composer, 384, 112);
                        index$iv3 = index$iv4;
                        str5 = str6;
                        str4 = str8;
                    }
                    str = str4;
                }
                $composer.endReplaceGroup();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.thinking_rules_add_rule, $composer, 0);
                ImageVector add = AddKt.getAdd(Icons.INSTANCE.getDefault());
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer.startReplaceGroup(-706804265);
                ComposerKt.sourceInformation($composer, str);
                final MutableState<ThinkingRuleEditorRequest> mutableState11 = this.$editorRequest$delegate;
                Object it$iv5 = $composer.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$ThinkingRulesSection$2$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ThinkingRulesSectionKt.AnonymousClass2.invoke$lambda$15$lambda$14(mutableState11);
                        }
                    };
                    $composer.updateRememberedValue(value$iv7);
                    it$iv5 = value$iv7;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.m682SettingsRowGQfvpZY(strStringResource2, null, add, j2, (Function0) it$iv5, false, false, 0L, null, 0.0f, null, $composer, 1597440, 0, 1954);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$1$lambda$0(String $ruleId, ThinkingRule $rule, MutableState $editorRequest$delegate) {
            if ($ruleId != null) {
                ThinkingRulesSectionKt.ThinkingRulesSection$lambda$9($editorRequest$delegate, new ThinkingRuleEditorRequest($ruleId, $rule, false));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$3$lambda$2(List $customIds, int $idx, ProviderRepository $providerRepository, ProviderInstance $instance, MutableState $reloadKey$delegate) {
            List order = CollectionsKt.toMutableList($customIds);
            order.add($idx - 1, order.remove($idx));
            $providerRepository.reorderThinkingRules($instance.getId(), order);
            ThinkingRulesSectionKt.ThinkingRulesSection$lambda$3($reloadKey$delegate, ThinkingRulesSectionKt.ThinkingRulesSection$lambda$2($reloadKey$delegate) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$5$lambda$4(List $customIds, int $idx, ProviderRepository $providerRepository, ProviderInstance $instance, MutableState $reloadKey$delegate) {
            List order = CollectionsKt.toMutableList($customIds);
            order.add($idx + 1, order.remove($idx));
            $providerRepository.reorderThinkingRules($instance.getId(), order);
            ThinkingRulesSectionKt.ThinkingRulesSection$lambda$3($reloadKey$delegate, ThinkingRulesSectionKt.ThinkingRulesSection$lambda$2($reloadKey$delegate) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(ProviderRepository $providerRepository, ProviderInstance $instance, String $ruleId, MutableState $reloadKey$delegate) {
            $providerRepository.deleteThinkingRule($instance.getId(), $ruleId);
            ThinkingRulesSectionKt.ThinkingRulesSection$lambda$3($reloadKey$delegate, ThinkingRulesSectionKt.ThinkingRulesSection$lambda$2($reloadKey$delegate) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(MutableState $defaultsExpanded$delegate) {
            ThinkingRulesSectionKt.ThinkingRulesSection$lambda$6($defaultsExpanded$delegate, !ThinkingRulesSectionKt.ThinkingRulesSection$lambda$5($defaultsExpanded$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11(ThinkingRule $rule, MutableState $editorRequest$delegate) {
            ThinkingRulesSectionKt.ThinkingRulesSection$lambda$9($editorRequest$delegate, new ThinkingRuleEditorRequest(null, ThinkingRule.copy$default($rule, ThinkingRule.Kind.CUSTOM, (ThinkingRule.Scope) null, (ThinkingWireFormat) null, (ReasoningEchoPolicy) null, "Copy of " + $rule.getLabel(), (String) null, 46, (Object) null), true));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$14(MutableState $editorRequest$delegate) {
            ThinkingRulesSectionKt.ThinkingRulesSection$lambda$9($editorRequest$delegate, new ThinkingRuleEditorRequest(null, new ThinkingRule(ThinkingRule.Kind.CUSTOM, ThinkingRule.Scope.AllModels.INSTANCE, new ThinkingWireFormat.ReasoningEffort((String) null), (ReasoningEchoPolicy) null, "", (String) null, 40, (DefaultConstructorMarker) null), true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingRulesSection$lambda$18$lambda$15$lambda$14(MutableState $editorRequest$delegate) {
        $editorRequest$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingRulesSection$lambda$18$lambda$17$lambda$16(ProviderRepository $providerRepository, ProviderInstance $instance, ThinkingRuleEditorRequest $req, MutableState $editorRequest$delegate, MutableState $reloadKey$delegate, ThinkingRule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        $providerRepository.saveThinkingRule($instance.getId(), rule, $req.getExistingId());
        $editorRequest$delegate.setValue(null);
        ThinkingRulesSection$lambda$3($reloadKey$delegate, ThinkingRulesSection$lambda$2($reloadKey$delegate) + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:140:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x0419  */
    /* JADX WARN: Code duplicated, block: B:144:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:147:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:159:0x0559  */
    /* JADX WARN: Code duplicated, block: B:160:0x055c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0560  */
    /* JADX WARN: Code duplicated, block: B:165:0x0624  */
    /* JADX WARN: Code duplicated, block: B:168:0x0695  */
    /* JADX WARN: Code duplicated, block: B:171:0x0706  */
    /* JADX WARN: Code duplicated, block: B:174:0x079c  */
    /* JADX WARN: Code duplicated, block: B:177:0x07c0  */
    public static final void ThinkingRuleRow(final String title, final String subtitle, final boolean locked, final Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, boolean showDivider, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function4;
        Function0<Unit> function5;
        boolean showDivider2;
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        Function0 factory$iv$iv$iv2;
        MeasurePolicy measurePolicy$iv;
        Composer $composer3;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String str;
        boolean z;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Composer $composer4 = $composer.startRestartGroup(969149663);
        ComposerKt.sourceInformation($composer4, "C(ThinkingRuleRow)P(7,6!2,4,3)243@10444L2591:ThinkingRulesSection.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(subtitle) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changed(locked) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        int i3 = i & 32;
        if (i3 != 0) {
            $dirty |= 196608;
            function4 = function2;
        } else if ((196608 & $changed) == 0) {
            function4 = function2;
            $dirty |= $composer4.changedInstance(function4) ? 131072 : 65536;
        } else {
            function4 = function2;
        }
        int i4 = i & 64;
        if (i4 != 0) {
            $dirty |= 1572864;
            function5 = function3;
        } else if ((1572864 & $changed) == 0) {
            function5 = function3;
            $dirty |= $composer4.changedInstance(function5) ? 1048576 : LargeAllocProbe.NOTABLE_BYTES;
        } else {
            function5 = function3;
        }
        int i5 = i & 128;
        if (i5 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer4.changed(showDivider) ? 8388608 : 4194304;
        }
        if (($dirty & 4793491) == 4793490 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            function6 = function1;
            showDivider2 = showDivider;
            function7 = function4;
            $composer2 = $composer4;
        } else {
            Function0<Unit> function8 = i2 != 0 ? null : function1;
            if (i3 != 0) {
                function4 = null;
            }
            Function0<Unit> function9 = i4 != 0 ? null : function5;
            boolean showDivider3 = i5 != 0 ? true : showDivider;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(969149663, $dirty, -1, "com.openminis.app.ui.settings.ThinkingRuleRow (ThinkingRulesSection.kt:242)");
            }
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            showDivider2 = showDivider3;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Function0<Unit> function10 = function9;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer4.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i7 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -1561594827, "C244@10461L2517:ThinkingRulesSection.kt#jsbuih");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            $composer2 = $composer4;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer4.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv6;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i9 = ((384 >> 6) & 112) | 6;
                RowScope $this$ThinkingRuleRow_u24lambda_u2423_u24lambda_u2422 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 843861754, "C260@11060L676:ThinkingRulesSection.kt#jsbuih");
                $composer4.startReplaceGroup(-1912443224);
                ComposerKt.sourceInformation($composer4, "255@10888L11,252@10754L234,258@11005L28");
                if (locked) {
                    ImageVector lock = LockKt.getLock(Icons.INSTANCE.getDefault());
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    int $changed$iv$iv$iv3 = MaterialTheme.$stable;
                    long j = materialTheme.getColorScheme($composer4, $changed$iv$iv$iv3).getOnSurfaceVariant-0d7_KjU();
                    $composer3 = $composer4;
                    IconKt.Icon-ww6aTOc(lock, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), j, $composer3, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                } else {
                    $composer3 = $composer4;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv = RowScope.weight$default($this$ThinkingRuleRow_u24lambda_u2423_u24lambda_u2422, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, $i$f$Column);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                Composer $composer$iv = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i11 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -834815806, "C263@11228L10,264@11293L11,261@11117L304,270@11523L10,271@11587L11,268@11438L284:ThinkingRulesSection.kt#jsbuih");
                str = title;
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = "(unnamed rule)";
                }
                TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyMedium(), $composer$iv, 0, 3120, 55290);
                TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, ($dirty >> 3) & 14, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1912410339);
                ComposerKt.sourceInformation($composer3, "279@11887L47,280@11977L11,277@11789L309,283@12115L28");
                if (function8 != null) {
                    IconKt.Icon-ww6aTOc(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.thinking_rules_move_up, $composer3, 0), ClickableKt.clickable-oSLSa3U$default(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), false, (String) null, (Role) null, (MutableInteractionSource) null, function8, 15, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, 0, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1912396859);
                ComposerKt.sourceInformation($composer3, "288@12312L49,289@12404L11,286@12212L315,292@12544L28");
                if (function4 != null) {
                    IconKt.Icon-ww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.thinking_rules_move_down, $composer3, 0), ClickableKt.clickable-oSLSa3U$default(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), false, (String) null, (Role) null, (MutableInteractionSource) null, function4, 15, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, 0, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1912383178);
                ComposerKt.sourceInformation($composer3, "296@12672L38,297@12754L10,298@12820L11,295@12639L315");
                if (function10 != null) {
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.common_delete, $composer3, 0), PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function10, 15, (Object) null), Dp.constructor-impl(4), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium(), $composer3, 0, 0, 65528);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.startReplaceGroup(780988272);
                ComposerKt.sourceInformation($composer4, "303@13004L25");
                if (showDivider2) {
                    SettingsRowInsetDivider($composer4, 0);
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function8;
                function7 = function4;
                function5 = function10;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i12 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i13 = ((384 >> 6) & 112) | 6;
            RowScope $this$ThinkingRuleRow_u24lambda_u2423_u24lambda_u2423 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 843861754, "C260@11060L676:ThinkingRulesSection.kt#jsbuih");
            $composer4.startReplaceGroup(-1912443224);
            ComposerKt.sourceInformation($composer4, "255@10888L11,252@10754L234,258@11005L28");
            if (locked) {
                ImageVector lock2 = LockKt.getLock(Icons.INSTANCE.getDefault());
                MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                int $changed$iv$iv$iv5 = MaterialTheme.$stable;
                long j2 = materialTheme2.getColorScheme($composer4, $changed$iv$iv$iv5).getOnSurfaceVariant-0d7_KjU();
                $composer3 = $composer4;
                IconKt.Icon-ww6aTOc(lock2, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), j2, $composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            } else {
                $composer3 = $composer4;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv2 = RowScope.weight$default($this$ThinkingRuleRow_u24lambda_u2423_u24lambda_u2423, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            int $i$f$Column2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, $i$f$Column2);
            int $changed$iv$iv4 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
            Composer $composer$iv2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, -834815806, "C263@11228L10,264@11293L11,261@11117L304,270@11523L10,271@11587L11,268@11438L284:ThinkingRulesSection.kt#jsbuih");
            str = title;
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = "(unnamed rule)";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 55290);
            TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodySmall(), $composer$iv2, ($dirty >> 3) & 14, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1912410339);
            ComposerKt.sourceInformation($composer3, "279@11887L47,280@11977L11,277@11789L309,283@12115L28");
            if (function8 != null) {
                IconKt.Icon-ww6aTOc(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.thinking_rules_move_up, $composer3, 0), ClickableKt.clickable-oSLSa3U$default(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), false, (String) null, (Role) null, (MutableInteractionSource) null, function8, 15, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, 0, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1912396859);
            ComposerKt.sourceInformation($composer3, "288@12312L49,289@12404L11,286@12212L315,292@12544L28");
            if (function4 != null) {
                IconKt.Icon-ww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.thinking_rules_move_down, $composer3, 0), ClickableKt.clickable-oSLSa3U$default(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), false, (String) null, (Role) null, (MutableInteractionSource) null, function4, 15, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, 0, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1912383178);
            ComposerKt.sourceInformation($composer3, "296@12672L38,297@12754L10,298@12820L11,295@12639L315");
            if (function10 != null) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.common_delete, $composer3, 0), PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function10, 15, (Object) null), Dp.constructor-impl(4), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium(), $composer3, 0, 0, 65528);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.startReplaceGroup(780988272);
            ComposerKt.sourceInformation($composer4, "303@13004L25");
            if (showDivider2) {
                SettingsRowInsetDivider($composer4, 0);
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function8;
            function7 = function4;
            function5 = function10;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function11 = function6;
            final Function0<Unit> function12 = function7;
            final Function0<Unit> function13 = function5;
            final boolean z2 = showDivider2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ThinkingRulesSectionKt.ThinkingRuleRow$lambda$24(title, subtitle, locked, function0, function11, function12, function13, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SettingsRowInsetDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-259412938);
        ComposerKt.sourceInformation($composer2, "C(SettingsRowInsetDivider)312@13251L11,309@13122L162:ThinkingRulesSection.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-259412938, $changed, -1, "com.openminis.app.ui.settings.SettingsRowInsetDivider (ThinkingRulesSection.kt:308)");
            }
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), $composer2, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ThinkingRulesSectionKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ThinkingRulesSectionKt.SettingsRowInsetDivider$lambda$25($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
