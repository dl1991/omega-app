package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.GroupsKt;
import androidx.compose.material.icons.filled.PsychologyKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.SubAgentLimits;
import com.openminis.app.data.model.SubAgentRoster;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.provider.ThinkingLevelCatalogKt;
import com.openminis.app.tools.AgentToolSwitch;
import com.openminis.app.ui.chat.HelperUiKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubAgentsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0007H\u0007¢\u0006\u0002\u0010\b\u001a#\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0002\u0010\u000b\u001a\u001d\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u0010\u001a.\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002\u001aC\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010 \u001a\u00020\u001cH\u0003¢\u0006\u0002\u0010!\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\"²\u0006\n\u0010#\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010(X\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002"}, d2 = {"DRAFT_AGENT_ID", "", "SubAgentsScreen", "", "onBack", "Lkotlin/Function0;", "onOpen", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "SubAgentDetailScreen", "agentId", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FieldCounter", "count", "", "limit", "(IILandroidx/compose/runtime/Composer;I)V", "move", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "roster", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "from", "to", "SubAgentRosterRow", "name", "isBuiltIn", "", "description", "modelLabel", "onClick", "showDivider", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "generation", "agentsEnabled", "instructions", "groupId", "thinking", "Lcom/openminis/app/data/model/ThinkingLevel;", "error"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class SubAgentsScreenKt {
    public static final String DRAFT_AGENT_ID = "__new__";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FieldCounter$lambda$36(int i, int i2, int i3, Composer composer, int i4) {
        FieldCounter(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentDetailScreen$lambda$11(String str, Function0 function0, int i, Composer composer, int i2) {
        SubAgentDetailScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentDetailScreen$lambda$35(String str, Function0 function0, int i, Composer composer, int i2) {
        SubAgentDetailScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentRosterRow$lambda$40(String str, boolean z, String str2, String str3, Function0 function0, boolean z2, int i, Composer composer, int i2) {
        SubAgentRosterRow(str, z, str2, str3, function0, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentsScreen$lambda$8(Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        SubAgentsScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SubAgentsScreen(final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Composer $composer2 = $composer.startRestartGroup(1844206298);
        ComposerKt.sourceInformation($composer2, "C(SubAgentsScreen)69@3105L7,70@3128L72,74@3422L30,75@3470L39,80@3738L70,82@3839L41,82@3899L6921,82@3814L7006:SubAgentsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1844206298, $dirty2, -1, "com.openminis.app.ui.settings.SubAgentsScreen (SubAgentsScreen.kt:68)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            $composer2.startReplaceGroup(141406651);
            ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MinisApp applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                Object value$iv = applicationContext.getProviderRepository();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ProviderRepository repo = (ProviderRepository) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(141416017);
            ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            }
            final MutableState generation$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            int iSubAgentsScreen$lambda$2 = SubAgentsScreen$lambda$2(generation$delegate);
            $composer2.startReplaceGroup(141417562);
            ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(iSubAgentsScreen$lambda$2);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = repo.getSubAgents();
                $composer2.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            final List roster = (List) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(141426169);
            ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentsScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(AgentToolSwitch.AGENTS.isEnabled(context)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            final MutableState agentsEnabled$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.sub_agents_title, $composer2, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1333599556, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt.SubAgentsScreen.1

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00481 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $agentsEnabled$delegate;
                    final /* synthetic */ Context $context;

                    C00481(Context context, MutableState<Boolean> mutableState) {
                        this.$context = context;
                        this.$agentsEnabled$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Function0 factory$iv$iv$iv2;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C97@4771L160,94@4663L1846:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-68816680, $changed, -1, "com.openminis.app.ui.settings.SubAgentsScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:94)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            $composer.startReplaceGroup(-499149839);
                            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$context);
                            final Context context = this.$context;
                            final MutableState<Boolean> mutableState = this.$agentsEnabled$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$1$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return SubAgentsScreenKt.AnonymousClass1.C00481.invoke$lambda$1$lambda$0(context, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                            final Context context2 = this.$context;
                            final MutableState<Boolean> mutableState2 = this.$agentsEnabled$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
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
                            int i2 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u245 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 420420348, "C104@5096L1081,123@6194L29,126@6339L137,124@6240L255:SubAgentsScreen.kt#jsbuih");
                            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i4 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1820464163, "C110@5500L41,111@5589L10,112@5657L11,109@5470L231,118@5975L10,119@6043L11,116@5869L290:SubAgentsScreen.kt#jsbuih");
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.sub_agents_title, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65530);
                            TextKt.Text--4IGK_g(SubAgentDefinition.TOOL_NAME, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 54, 0, 65528);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                            boolean zSubAgentsScreen$lambda$6 = SubAgentsScreenKt.SubAgentsScreen$lambda$6(mutableState2);
                            $composer.startReplaceGroup(429242457);
                            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(context2);
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$1$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return SubAgentsScreenKt.AnonymousClass1.C00481.invoke$lambda$5$lambda$4$lambda$3(context2, mutableState2, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.SettingsSwitch(zSubAgentsScreen$lambda$6, (Function1) it$iv2, null, false, null, $composer, 0, 28);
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
                    public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $agentsEnabled$delegate) {
                        SubAgentsScreenKt.SubAgentsScreen$lambda$7($agentsEnabled$delegate, !SubAgentsScreenKt.SubAgentsScreen$lambda$6($agentsEnabled$delegate));
                        AgentToolSwitch.AGENTS.setEnabled($context, SubAgentsScreenKt.SubAgentsScreen$lambda$6($agentsEnabled$delegate));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3(Context $context, MutableState $agentsEnabled$delegate, boolean it) {
                        SubAgentsScreenKt.SubAgentsScreen$lambda$7($agentsEnabled$delegate, it);
                        AgentToolSwitch.AGENTS.setEnabled($context, it);
                        return Unit.INSTANCE;
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:32:0x01c6  */
                /* JADX WARN: Code duplicated, block: B:33:0x01f7  */
                /* JADX WARN: Code duplicated, block: B:36:0x0237  */
                /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    MeasurePolicy measurePolicy$iv;
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer3, "C83@3934L52,83@3988L2531,83@3909L2610,136@6767L4047:SubAgentsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1333599556, $changed2, -1, "com.openminis.app.ui.settings.SubAgentsScreen.<anonymous> (SubAgentsScreen.kt:83)");
                        }
                        SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.agent_settings_allow_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-68816680, true, new C00481(context, agentsEnabled$delegate), $composer3, 54), $composer3, 3072, 5);
                        Modifier modifier$iv = AlphaKt.alpha(Modifier.Companion, SubAgentsScreenKt.SubAgentsScreen$lambda$6(agentsEnabled$delegate) ? 1.0f : 0.5f);
                        List<SubAgentDefinition> list = roster;
                        ProviderRepository providerRepository = repo;
                        Context context2 = context;
                        Function1<String, Unit> function2 = function1;
                        MutableState<Integer> mutableState = generation$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            measurePolicy$iv = measurePolicy$iv2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i2 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1708387823, "C138@6871L47,139@6941L47,140@7000L2504,137@6833L2671:SubAgentsScreen.kt#jsbuih");
                            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.sub_agents_list_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.sub_agents_list_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1586488414, true, new SubAgentsScreenKt$SubAgentsScreen$1$2$1(list, providerRepository, context2, function2, mutableState), $composer3, 54), $composer3, 3072, 4);
                            if (list.size() < 10) {
                                $composer3.startReplaceGroup(1710993031);
                                ComposerKt.sourceInformation($composer3, "188@9587L802,188@9571L818");
                                SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(1279617639, true, new SubAgentsScreenKt$SubAgentsScreen$1$2$2(function2), $composer3, 54), $composer3, 3072, 7);
                                $composer3.endReplaceGroup();
                            } else {
                                $composer3.startReplaceGroup(1711820514);
                                ComposerKt.sourceInformation($composer3, "206@10419L375");
                                SettingsComponentsKt.SettingsSection(null, null, null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m468getLambda3$app_githubDebug(), $composer3, 3072, 7);
                                $composer3.endReplaceGroup();
                            }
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
                        measurePolicy$iv = measurePolicy$iv2;
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1708387823, "C138@6871L47,139@6941L47,140@7000L2504,137@6833L2671:SubAgentsScreen.kt#jsbuih");
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.sub_agents_list_header, $composer3, 0), StringResources_androidKt.stringResource(R.string.sub_agents_list_footer, $composer3, 0), null, ComposableLambdaKt.rememberComposableLambda(-1586488414, true, new SubAgentsScreenKt$SubAgentsScreen$1$2$1(list, providerRepository, context2, function2, mutableState), $composer3, 54), $composer3, 3072, 4);
                        if (list.size() < 10) {
                            $composer3.startReplaceGroup(1710993031);
                            ComposerKt.sourceInformation($composer3, "188@9587L802,188@9571L818");
                            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(1279617639, true, new SubAgentsScreenKt$SubAgentsScreen$1$2$2(function2), $composer3, 54), $composer3, 3072, 7);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(1711820514);
                            ComposerKt.sourceInformation($composer3, "206@10419L375");
                            SettingsComponentsKt.SettingsSection(null, null, null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m468getLambda3$app_githubDebug(), $composer3, 3072, 7);
                            $composer3.endReplaceGroup();
                        }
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
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentsScreenKt.SubAgentsScreen$lambda$8(function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SubAgentsScreen$lambda$2(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentsScreen$lambda$3(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SubAgentsScreen$lambda$6(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentsScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    public static final void SubAgentDetailScreen(final String agentId, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object objSubAgent;
        final MutableState thinking$delegate;
        final MutableState error$delegate;
        final MutableState description$delegate;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(agentId, "agentId");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(1040631150);
        ComposerKt.sourceInformation($composer3, "C(SubAgentDetailScreen)229@11255L7,230@11278L72,232@11414L203,245@11844L51,246@11919L58,247@12002L59,248@12081L59,249@12161L68,250@12247L51,252@12317L51,253@12389L45,254@12458L48,291@13868L23,292@13899L10261,289@13732L10428:SubAgentsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(agentId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040631150, $dirty2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen (SubAgentsScreen.kt:228)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-544164847);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MinisApp applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                Object value$iv = applicationContext.getProviderRepository();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ProviderRepository repo = (ProviderRepository) it$iv;
            $composer3.endReplaceGroup();
            final boolean isDraft = Intrinsics.areEqual(agentId, DRAFT_AGENT_ID);
            $composer3.startReplaceGroup(-544160364);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                if (isDraft) {
                    objSubAgent = new SubAgentDefinition((String) null, "", "", (String) null, (String) null, (ThinkingLevel) null, false, repo.getSubAgents().size(), 0L, 377, (DefaultConstructorMarker) null);
                } else {
                    objSubAgent = repo.subAgent(agentId);
                }
                Object value$iv2 = objSubAgent;
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final SubAgentDefinition original = (SubAgentDefinition) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544153707);
            ComposerKt.sourceInformation($composer3, "241@11743L41,241@11718L87");
            if (original == null) {
                SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.sub_agents_title, $composer3, 0), function0, null, null, false, null, false, null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m469getLambda4$app_githubDebug(), $composer3, ($dirty2 & 112) | 100663296, 252);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj, Object obj2) {
                            return SubAgentsScreenKt.SubAgentDetailScreen$lambda$11(agentId, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544146756);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(original.getName(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState name$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544144349);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv3 = ($dirty2 & 14) == 4;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(original.getDescription(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            MutableState description$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544141692);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 14) == 4;
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(original.getInstructions(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv5 = mutableStateMutableStateOf$default2;
            }
            final MutableState instructions$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544139164);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv5 = ($dirty2 & 14) == 4;
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(original.getModelGroupId(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv6 = mutableStateMutableStateOf$default3;
            }
            final MutableState groupId$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544136595);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv6 = ($dirty2 & 14) == 4;
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(original.getThinkingLevelOverride(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv7 = value$iv4;
            }
            MutableState thinking$delegate2 = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544133860);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv7 = ($dirty2 & 14) == 4;
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            MutableState error$delegate2 = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544131620);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv6 = CollectionsKt.toList(((ProviderConfig) repo.getConfig().getValue()).getModelGroups());
                $composer3.updateRememberedValue(value$iv6);
                it$iv9 = value$iv6;
            }
            final List groups = (List) it$iv9;
            $composer3.endReplaceGroup();
            final String nameTaken = StringResources_androidKt.stringResource(R.string.sub_agent_name_taken, $composer3, 0);
            final String nameRequired = StringResources_androidKt.stringResource(R.string.sub_agent_name_required, $composer3, 0);
            $composer3.startReplaceGroup(-544084290);
            ComposerKt.sourceInformation($composer3, "*290@13806L41");
            String strDisplayName = original.displayName(context);
            if (strDisplayName.length() == 0) {
                strDisplayName = StringResources_androidKt.stringResource(R.string.sub_agents_title, $composer3, 0);
            }
            String str = strDisplayName;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-544082016);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv8 = $composer3.changedInstance(original) | $composer3.changedInstance(repo) | $composer3.changed(instructions$delegate) | $composer3.changed(groupId$delegate) | $composer3.changed(thinking$delegate2) | $composer3.changed(error$delegate2) | $composer3.changed(name$delegate) | $composer3.changed(nameRequired) | $composer3.changed(nameTaken) | $composer3.changed(description$delegate2) | (($dirty2 & 112) == 32);
            Object value$iv7 = $composer3.rememberedValue();
            if (invalid$iv8 || value$iv7 == Composer.Companion.getEmpty()) {
                thinking$delegate = thinking$delegate2;
                error$delegate = error$delegate2;
                description$delegate = description$delegate2;
                value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return SubAgentsScreenKt.SubAgentDetailScreen$lambda$34$lambda$33(function0, original, repo, nameRequired, nameTaken, instructions$delegate, groupId$delegate, thinking$delegate, error$delegate, name$delegate, description$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
            } else {
                thinking$delegate = thinking$delegate2;
                description$delegate = description$delegate2;
                error$delegate = error$delegate2;
            }
            $composer3.endReplaceGroup();
            final MutableState mutableState = error$delegate;
            final MutableState mutableState2 = description$delegate;
            final MutableState mutableState3 = thinking$delegate;
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(str, (Function0) value$iv7, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(890952912, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt.SubAgentDetailScreen.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C335@16052L177,339@16241L567,334@16014L794,353@16856L40,354@16919L47,355@16978L542,352@16818L702,374@17726L44,375@17793L168,379@17973L5743,373@17688L6028,479@23793L351,479@23777L367:SubAgentsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(890952912, $changed2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous> (SubAgentsScreen.kt:293)");
                        }
                        if (original.isBuiltIn()) {
                            $composer4.startReplaceGroup(-1802227380);
                            ComposerKt.sourceInformation($composer4, "294@13972L47,294@14021L236,294@13947L310");
                            String strStringResource = StringResources_androidKt.stringResource(R.string.sub_agent_builtin_note, $composer4, 0);
                            final SubAgentDefinition subAgentDefinition = original;
                            final Context context2 = context;
                            SettingsComponentsKt.SettingsSection(null, strStringResource, null, ComposableLambdaKt.rememberComposableLambda(-531427855, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt.SubAgentDetailScreen.4.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer5, int $changed3) {
                                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                    ComposerKt.sourceInformation($composer5, "C296@14085L39,295@14039L204:SubAgentsScreen.kt#jsbuih");
                                    if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-531427855, $changed3, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:295)");
                                        }
                                        SettingsComponentsKt.m684SettingsValueRowbogVsAg(StringResources_androidKt.stringResource(R.string.sub_agent_name, $composer5, 0), subAgentDefinition.displayName(context2), null, null, 0L, 0L, null, false, $composer5, 12582912, 124);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 3072, 5);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(-1801857953);
                            ComposerKt.sourceInformation($composer4, "302@14319L617,302@14287L649,315@14974L53,315@15029L605,315@14949L685");
                            SettingsComponentsKt.SettingsSection(null, SubAgentsScreenKt.SubAgentDetailScreen$lambda$28(mutableState), null, ComposableLambdaKt.rememberComposableLambda(-762253368, true, new AnonymousClass2(name$delegate, mutableState), $composer4, 54), $composer4, 3072, 5);
                            SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.sub_agent_description_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-2014140303, true, new AnonymousClass3(mutableState2), $composer4, 54), $composer4, 3072, 5);
                            $composer4.endReplaceGroup();
                        }
                        SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(original.isBuiltIn() ? R.string.sub_agent_instructions_footer_builtin : R.string.sub_agent_instructions_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(871551980, true, new C00474(instructions$delegate), $composer4, 54), $composer4, 3072, 5);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.sub_agent_model, $composer4, 0), StringResources_androidKt.stringResource(R.string.sub_agent_model_footer, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-668449387, true, new AnonymousClass5(groupId$delegate, original, repo, instructions$delegate, mutableState3, mutableState, name$delegate, nameRequired, nameTaken, mutableState2, groups), $composer4, 54), $composer4, 3072, 4);
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.sub_agent_reasoning, $composer4, 0), StringResources_androidKt.stringResource(SubAgentsScreenKt.SubAgentDetailScreen$lambda$25(mutableState3) == null ? R.string.sub_agent_reasoning_footer_off : R.string.sub_agent_reasoning_footer_on, $composer4, 0), null, ComposableLambdaKt.rememberComposableLambda(-1013365132, true, new AnonymousClass6(mutableState3, original, repo, instructions$delegate, groupId$delegate, mutableState, name$delegate, nameRequired, nameTaken, mutableState2, groups), $composer4, 54), $composer4, 3072, 4);
                        if (!original.isBuiltIn() && !isDraft) {
                            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(-312339878, true, new AnonymousClass7(repo, agentId, function0), $composer4, 54), $composer4, 3072, 7);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$2, reason: invalid class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $error$delegate;
                    final /* synthetic */ MutableState<String> $name$delegate;

                    AnonymousClass2(MutableState<String> mutableState, MutableState<String> mutableState2) {
                        this.$name$delegate = mutableState;
                        this.$error$delegate = mutableState2;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C303@14337L585:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-762253368, $changed, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:303)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8));
                        final MutableState<String> mutableState = this.$name$delegate;
                        MutableState<String> mutableState2 = this.$error$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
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
                        int i2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -494079846, "C306@14518L50,304@14421L405,312@14847L57:SubAgentsScreen.kt#jsbuih");
                        String strSubAgentDetailScreen$lambda$13 = SubAgentsScreenKt.SubAgentDetailScreen$lambda$13(mutableState);
                        boolean z = SubAgentsScreenKt.SubAgentDetailScreen$lambda$28(mutableState2) != null;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(676801272);
                        ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(mutableState);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$2$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return SubAgentsScreenKt.AnonymousClass4.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        OutlinedTextFieldKt.OutlinedTextField(strSubAgentDetailScreen$lambda$13, (Function1) it$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m470getLambda5$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, z, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8249272);
                        SubAgentsScreenKt.FieldCounter(SubAgentsScreenKt.SubAgentDetailScreen$lambda$13(mutableState).length(), 40, $composer, 48);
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$14($name$delegate, StringsKt.take(it, 40));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$3, reason: invalid class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $description$delegate;

                    AnonymousClass3(MutableState<String> mutableState) {
                        this.$description$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C316@15047L573:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2014140303, $changed, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:316)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8));
                        final MutableState<String> mutableState = this.$description$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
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
                        int i2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -493375898, "C319@15235L64,317@15131L379,324@15531L71:SubAgentsScreen.kt#jsbuih");
                        String strSubAgentDetailScreen$lambda$16 = SubAgentsScreenKt.SubAgentDetailScreen$lambda$16(mutableState);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(676824230);
                        ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(mutableState);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$3$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return SubAgentsScreenKt.AnonymousClass4.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        OutlinedTextFieldKt.OutlinedTextField(strSubAgentDetailScreen$lambda$16, (Function1) it$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m471getLambda6$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 2, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 805306368, 0, 7864248);
                        SubAgentsScreenKt.FieldCounter(SubAgentsScreenKt.SubAgentDetailScreen$lambda$16(mutableState).length(), SubAgentLimits.DESCRIPTION_MAX_LENGTH, $composer, 48);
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $description$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$17($description$delegate, StringsKt.take(it, SubAgentLimits.DESCRIPTION_MAX_LENGTH));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$4, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00474 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $instructions$delegate;

                    C00474(MutableState<String> mutableState) {
                        this.$instructions$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C340@16255L543:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(871551980, $changed, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:340)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8));
                        final MutableState<String> mutableState = this.$instructions$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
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
                        int i2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -492182212, "C343@16432L66,341@16335L359,348@16711L73:SubAgentsScreen.kt#jsbuih");
                        String strSubAgentDetailScreen$lambda$19 = SubAgentsScreenKt.SubAgentDetailScreen$lambda$19(mutableState);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(676862536);
                        ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(mutableState);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$4$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return SubAgentsScreenKt.AnonymousClass4.C00474.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        OutlinedTextFieldKt.OutlinedTextField(strSubAgentDetailScreen$lambda$19, (Function1) it$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m472getLambda7$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 805306368, 0, 7864248);
                        SubAgentsScreenKt.FieldCounter(SubAgentsScreenKt.SubAgentDetailScreen$lambda$19(mutableState).length(), SubAgentLimits.INSTRUCTIONS_MAX_LENGTH, $composer, 48);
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
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $instructions$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$20($instructions$delegate, StringsKt.take(it, SubAgentLimits.INSTRUCTIONS_MAX_LENGTH));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$5, reason: invalid class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $description$delegate;
                    final /* synthetic */ MutableState<String> $error$delegate;
                    final /* synthetic */ MutableState<String> $groupId$delegate;
                    final /* synthetic */ List<ModelGroup> $groups;
                    final /* synthetic */ MutableState<String> $instructions$delegate;
                    final /* synthetic */ MutableState<String> $name$delegate;
                    final /* synthetic */ String $nameRequired;
                    final /* synthetic */ String $nameTaken;
                    final /* synthetic */ SubAgentDefinition $original;
                    final /* synthetic */ ProviderRepository $repo;
                    final /* synthetic */ MutableState<ThinkingLevel> $thinking$delegate;

                    AnonymousClass5(MutableState<String> mutableState, SubAgentDefinition subAgentDefinition, ProviderRepository providerRepository, MutableState<String> mutableState2, MutableState<ThinkingLevel> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, String str, String str2, MutableState<String> mutableState6, List<ModelGroup> list) {
                        this.$groupId$delegate = mutableState;
                        this.$original = subAgentDefinition;
                        this.$repo = providerRepository;
                        this.$instructions$delegate = mutableState2;
                        this.$thinking$delegate = mutableState3;
                        this.$error$delegate = mutableState4;
                        this.$name$delegate = mutableState5;
                        this.$nameRequired = str;
                        this.$nameTaken = str2;
                        this.$description$delegate = mutableState6;
                        this.$groups = list;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:39:0x01f2  */
                    /* JADX WARN: Code duplicated, block: B:40:0x01f4  */
                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        String str;
                        final MutableState<String> mutableState;
                        final String str2;
                        Object value$iv;
                        boolean z;
                        Composer composer = $composer;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation(composer, "C357@17035L45,359@17153L29,356@16992L205,*365@17392L29,362@17258L238:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-668449387, $changed, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:356)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.sub_agent_model_auto, composer, 0);
                            boolean z2 = SubAgentsScreenKt.SubAgentDetailScreen$lambda$22(this.$groupId$delegate) == null;
                            composer.startReplaceGroup(-758332220);
                            ComposerKt.sourceInformation(composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                            boolean invalid$iv = composer.changed(this.$groupId$delegate) | composer.changedInstance(this.$original) | composer.changedInstance(this.$repo) | composer.changed(this.$instructions$delegate) | composer.changed(this.$thinking$delegate) | composer.changed(this.$error$delegate) | composer.changed(this.$name$delegate) | composer.changed(this.$nameRequired) | composer.changed(this.$nameTaken) | composer.changed(this.$description$delegate);
                            final MutableState<String> mutableState2 = this.$groupId$delegate;
                            final SubAgentDefinition subAgentDefinition = this.$original;
                            final ProviderRepository providerRepository = this.$repo;
                            final String str3 = this.$nameRequired;
                            final String str4 = this.$nameTaken;
                            final MutableState<String> mutableState3 = this.$instructions$delegate;
                            final MutableState<ThinkingLevel> mutableState4 = this.$thinking$delegate;
                            final MutableState<String> mutableState5 = this.$error$delegate;
                            final MutableState<String> mutableState6 = this.$name$delegate;
                            final MutableState<String> mutableState7 = this.$description$delegate;
                            String str5 = "CC(remember):SubAgentsScreen.kt#9igjgp";
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$5$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return SubAgentsScreenKt.AnonymousClass4.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState2, subAgentDefinition, providerRepository, str3, str4, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.SettingsChoiceRow(strStringResource, z2, (Function0) it$iv, null, false, $composer, 0, 24);
                            Iterable $this$forEachIndexed$iv = this.$groups;
                            MutableState<String> mutableState8 = this.$groupId$delegate;
                            SubAgentDefinition subAgentDefinition2 = this.$original;
                            ProviderRepository providerRepository2 = this.$repo;
                            MutableState<String> mutableState9 = this.$instructions$delegate;
                            MutableState<ThinkingLevel> mutableState10 = this.$thinking$delegate;
                            MutableState<String> mutableState11 = this.$error$delegate;
                            MutableState<String> mutableState12 = this.$name$delegate;
                            String str6 = this.$nameRequired;
                            String str7 = this.$nameTaken;
                            MutableState<String> mutableState13 = this.$description$delegate;
                            List<ModelGroup> list = this.$groups;
                            int index$iv = 0;
                            for (Object item$iv : $this$forEachIndexed$iv) {
                                int index$iv2 = index$iv + 1;
                                if (index$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final ModelGroup g = (ModelGroup) item$iv;
                                String name = g.getName();
                                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                boolean zAreEqual = Intrinsics.areEqual(SubAgentsScreenKt.SubAgentDetailScreen$lambda$22(mutableState8), g.getId());
                                composer.startReplaceGroup(676893219);
                                String str8 = str5;
                                ComposerKt.sourceInformation(composer, str8);
                                boolean invalid$iv2 = composer.changed(mutableState8) | composer.changedInstance(g) | composer.changedInstance(subAgentDefinition2) | composer.changedInstance(providerRepository2) | composer.changed(mutableState9) | composer.changed(mutableState10) | composer.changed(mutableState11) | composer.changed(mutableState12) | composer.changed(str6) | composer.changed(str7) | composer.changed(mutableState13);
                                Object it$iv2 = $composer.rememberedValue();
                                if (!invalid$iv2) {
                                    str = str8;
                                    if (it$iv2 != Composer.Companion.getEmpty()) {
                                        value$iv = it$iv2;
                                        mutableState = mutableState13;
                                        str2 = str7;
                                    }
                                    Function0 function0 = (Function0) value$iv;
                                    $composer.endReplaceGroup();
                                    if (index$iv < CollectionsKt.getLastIndex(list)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    SettingsComponentsKt.SettingsChoiceRow(name, zAreEqual, function0, null, z, $composer, 0, 8);
                                    composer = $composer;
                                    mutableState11 = mutableState11;
                                    mutableState10 = mutableState10;
                                    mutableState9 = mutableState9;
                                    mutableState8 = mutableState8;
                                    str6 = str6;
                                    mutableState12 = mutableState12;
                                    providerRepository2 = providerRepository2;
                                    subAgentDefinition2 = subAgentDefinition2;
                                    index$iv = index$iv2;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    str5 = str;
                                    list = list;
                                    mutableState13 = mutableState;
                                    str7 = str2;
                                } else {
                                    str = str8;
                                }
                                final MutableState<String> mutableState14 = mutableState8;
                                mutableState = mutableState13;
                                final SubAgentDefinition subAgentDefinition3 = subAgentDefinition2;
                                str2 = str7;
                                final ProviderRepository providerRepository3 = providerRepository2;
                                final String str9 = str6;
                                final MutableState<String> mutableState15 = mutableState9;
                                final MutableState<ThinkingLevel> mutableState16 = mutableState10;
                                final MutableState<String> mutableState17 = mutableState11;
                                final MutableState<String> mutableState18 = mutableState12;
                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$5$$ExternalSyntheticLambda1
                                    public final Object invoke() {
                                        return SubAgentsScreenKt.AnonymousClass4.AnonymousClass5.invoke$lambda$4$lambda$3$lambda$2(g, mutableState14, subAgentDefinition3, providerRepository3, str9, str2, mutableState15, mutableState16, mutableState17, mutableState18, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                Function0 function1 = (Function0) value$iv;
                                $composer.endReplaceGroup();
                                if (index$iv < CollectionsKt.getLastIndex(list)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                SettingsComponentsKt.SettingsChoiceRow(name, zAreEqual, function1, null, z, $composer, 0, 8);
                                composer = $composer;
                                mutableState11 = mutableState11;
                                mutableState10 = mutableState10;
                                mutableState9 = mutableState9;
                                mutableState8 = mutableState8;
                                str6 = str6;
                                mutableState12 = mutableState12;
                                providerRepository2 = providerRepository2;
                                subAgentDefinition2 = subAgentDefinition2;
                                index$iv = index$iv2;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                str5 = str;
                                list = list;
                                mutableState13 = mutableState;
                                str7 = str2;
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
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $groupId$delegate, SubAgentDefinition $original, ProviderRepository $repo, String $nameRequired, String $nameTaken, MutableState $instructions$delegate, MutableState $thinking$delegate, MutableState $error$delegate, MutableState $name$delegate, MutableState $description$delegate) {
                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$23($groupId$delegate, null);
                        SubAgentsScreenKt.SubAgentDetailScreen$persist($original, $repo, $nameRequired, $nameTaken, $instructions$delegate, $groupId$delegate, $thinking$delegate, $error$delegate, $name$delegate, $description$delegate);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(ModelGroup $g, MutableState $groupId$delegate, SubAgentDefinition $original, ProviderRepository $repo, String $nameRequired, String $nameTaken, MutableState $instructions$delegate, MutableState $thinking$delegate, MutableState $error$delegate, MutableState $name$delegate, MutableState $description$delegate) {
                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$23($groupId$delegate, $g.getId());
                        SubAgentsScreenKt.SubAgentDetailScreen$persist($original, $repo, $nameRequired, $nameTaken, $instructions$delegate, $groupId$delegate, $thinking$delegate, $error$delegate, $name$delegate, $description$delegate);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6, reason: invalid class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $description$delegate;
                    final /* synthetic */ MutableState<String> $error$delegate;
                    final /* synthetic */ MutableState<String> $groupId$delegate;
                    final /* synthetic */ List<ModelGroup> $groups;
                    final /* synthetic */ MutableState<String> $instructions$delegate;
                    final /* synthetic */ MutableState<String> $name$delegate;
                    final /* synthetic */ String $nameRequired;
                    final /* synthetic */ String $nameTaken;
                    final /* synthetic */ SubAgentDefinition $original;
                    final /* synthetic */ ProviderRepository $repo;
                    final /* synthetic */ MutableState<ThinkingLevel> $thinking$delegate;

                    AnonymousClass6(MutableState<ThinkingLevel> mutableState, SubAgentDefinition subAgentDefinition, ProviderRepository providerRepository, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, String str, String str2, MutableState<String> mutableState6, List<ModelGroup> list) {
                        this.$thinking$delegate = mutableState;
                        this.$original = subAgentDefinition;
                        this.$repo = providerRepository;
                        this.$instructions$delegate = mutableState2;
                        this.$groupId$delegate = mutableState3;
                        this.$error$delegate = mutableState4;
                        this.$name$delegate = mutableState5;
                        this.$nameRequired = str;
                        this.$nameTaken = str2;
                        this.$description$delegate = mutableState6;
                        this.$groups = list;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:47:0x01c1  */
                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        List members;
                        Object maxElem$iv;
                        Object obj;
                        List entries;
                        Object next;
                        Object next2;
                        ModelGroup it;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C382@18068L53,384@18187L149,381@18025L474,398@18935L52,399@19018L568,424@20688L3004,424@20670L3022:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1013365132, $changed, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:380)");
                        }
                        boolean on = SubAgentsScreenKt.SubAgentDetailScreen$lambda$25(this.$thinking$delegate) != null;
                        String strStringResource = StringResources_androidKt.stringResource(R.string.sub_agent_reasoning_override, $composer, 0);
                        $composer.startReplaceGroup(-758299012);
                        ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(this.$thinking$delegate) | $composer.changedInstance(this.$original) | $composer.changedInstance(this.$repo) | $composer.changed(this.$instructions$delegate) | $composer.changed(this.$groupId$delegate) | $composer.changed(this.$error$delegate) | $composer.changed(this.$name$delegate) | $composer.changed(this.$nameRequired) | $composer.changed(this.$nameTaken) | $composer.changed(this.$description$delegate);
                        final MutableState<ThinkingLevel> mutableState = this.$thinking$delegate;
                        final SubAgentDefinition subAgentDefinition = this.$original;
                        final ProviderRepository providerRepository = this.$repo;
                        final String str = this.$nameRequired;
                        final String str2 = this.$nameTaken;
                        final MutableState<String> mutableState2 = this.$instructions$delegate;
                        final MutableState<String> mutableState3 = this.$groupId$delegate;
                        final MutableState<String> mutableState4 = this.$error$delegate;
                        final MutableState<String> mutableState5 = this.$name$delegate;
                        final MutableState<String> mutableState6 = this.$description$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj2) {
                                    return SubAgentsScreenKt.AnonymousClass4.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState, subAgentDefinition, providerRepository, str, str2, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.m683SettingsSwitchRow1YH7lEI(strStringResource, null, on, (Function1) it$iv, PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), OmegaTokens.INSTANCE.getAccent2-0d7_KjU(), false, on, $composer, 0, 66);
                        if (on) {
                            $composer.startReplaceGroup(-758275173);
                            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                            ProviderRepository providerRepository2 = this.$repo;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = CollectionsKt.toList(((ProviderConfig) providerRepository2.getConfig().getValue()).getModelEntries());
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            List entries2 = (List) it$iv2;
                            $composer.endReplaceGroup();
                            String strSubAgentDetailScreen$lambda$22 = SubAgentsScreenKt.SubAgentDetailScreen$lambda$22(this.$groupId$delegate);
                            $composer.startReplaceGroup(-758272001);
                            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changed(strSubAgentDetailScreen$lambda$22) | $composer.changed(entries2);
                            MutableState<String> mutableState7 = this.$groupId$delegate;
                            List<ModelGroup> list = this.$groups;
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                                String gid = SubAgentsScreenKt.SubAgentDetailScreen$lambda$22(mutableState7);
                                if (gid != null) {
                                    Iterator<T> it2 = list.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            next2 = null;
                                            break;
                                        } else {
                                            next2 = it2.next();
                                            it = (ModelGroup) next2;
                                        }
                                    } while (!Intrinsics.areEqual(it.getId(), gid));
                                    ModelGroup modelGroup = (ModelGroup) next2;
                                    if (modelGroup != null) {
                                        members = modelGroup.getMemberEntryIds();
                                    } else {
                                        members = null;
                                    }
                                } else {
                                    members = null;
                                }
                                if (members == null) {
                                    obj = ThinkingLevel.ULTRA;
                                } else {
                                    List $this$mapNotNull$iv = members;
                                    Collection destination$iv$iv = new ArrayList();
                                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                                        String entryId = (String) element$iv$iv$iv;
                                        Iterator it3 = entries2.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                entries = entries2;
                                                next = null;
                                                break;
                                            }
                                            next = it3.next();
                                            ModelEntry it4 = (ModelEntry) next;
                                            entries = entries2;
                                            if (Intrinsics.areEqual(it4.getId(), entryId)) {
                                                break;
                                            } else {
                                                entries2 = entries;
                                            }
                                        }
                                        ModelEntry modelEntry = (ModelEntry) next;
                                        ThinkingLevel effectiveMaxThinkingLevel = modelEntry != null ? ThinkingLevelCatalogKt.getEffectiveMaxThinkingLevel(modelEntry) : null;
                                        if (effectiveMaxThinkingLevel != null) {
                                            destination$iv$iv.add(effectiveMaxThinkingLevel);
                                        }
                                        entries2 = entries;
                                    }
                                    Iterable $this$filter$iv = (List) destination$iv$iv;
                                    Collection destination$iv$iv2 = new ArrayList();
                                    for (Object element$iv$iv : $this$filter$iv) {
                                        Iterable $this$filter$iv2 = $this$filter$iv;
                                        ThinkingLevel it5 = (ThinkingLevel) element$iv$iv;
                                        boolean invalid$iv3 = invalid$iv2;
                                        if (it5 != ThinkingLevel.OFF) {
                                            destination$iv$iv2.add(element$iv$iv);
                                        }
                                        $this$filter$iv = $this$filter$iv2;
                                        invalid$iv2 = invalid$iv3;
                                    }
                                    Iterable $this$maxByOrNull$iv = (List) destination$iv$iv2;
                                    Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                                    if (iterator$iv.hasNext()) {
                                        maxElem$iv = iterator$iv.next();
                                        if (iterator$iv.hasNext()) {
                                            ThinkingLevel it6 = (ThinkingLevel) maxElem$iv;
                                            int maxValue$iv = it6.getRank();
                                            do {
                                                Object e$iv = iterator$iv.next();
                                                ThinkingLevel it7 = (ThinkingLevel) e$iv;
                                                int v$iv = it7.getRank();
                                                if (maxValue$iv < v$iv) {
                                                    maxElem$iv = e$iv;
                                                    maxValue$iv = v$iv;
                                                }
                                            } while (iterator$iv.hasNext());
                                        }
                                    } else {
                                        maxElem$iv = null;
                                    }
                                    obj = (ThinkingLevel) maxElem$iv;
                                    if (obj == null) {
                                        obj = ThinkingLevel.XHIGH;
                                    }
                                }
                                Object value$iv3 = obj;
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            ThinkingLevel ceiling = (ThinkingLevel) it$iv3;
                            $composer.endReplaceGroup();
                            Function3 labelFor = new Function3<ThinkingLevel, Composer, Integer, String>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6$labelFor$1

                                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                public /* synthetic */ class WhenMappings {
                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                    static {
                                        int[] iArr = new int[ThinkingLevel.values().length];
                                        try {
                                            iArr[ThinkingLevel.LOW.ordinal()] = 1;
                                        } catch (NoSuchFieldError e) {
                                        }
                                        try {
                                            iArr[ThinkingLevel.MEDIUM.ordinal()] = 2;
                                        } catch (NoSuchFieldError e2) {
                                        }
                                        try {
                                            iArr[ThinkingLevel.HIGH.ordinal()] = 3;
                                        } catch (NoSuchFieldError e3) {
                                        }
                                        try {
                                            iArr[ThinkingLevel.XHIGH.ordinal()] = 4;
                                        } catch (NoSuchFieldError e4) {
                                        }
                                        try {
                                            iArr[ThinkingLevel.MAX.ordinal()] = 5;
                                        } catch (NoSuchFieldError e5) {
                                        }
                                        try {
                                            iArr[ThinkingLevel.ULTRA.ordinal()] = 6;
                                        } catch (NoSuchFieldError e6) {
                                        }
                                        try {
                                            iArr[ThinkingLevel.OFF.ordinal()] = 7;
                                        } catch (NoSuchFieldError e7) {
                                        }
                                        $EnumSwitchMapping$0 = iArr;
                                    }
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    return invoke((ThinkingLevel) p1, (Composer) p2, ((Number) p3).intValue());
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final String invoke(ThinkingLevel level, Composer $composer2, int $changed2) throws NoWhenBranchMatchedException {
                                    String strStringResource2;
                                    Intrinsics.checkNotNullParameter(level, "level");
                                    $composer2.startReplaceGroup(-1153450033);
                                    ComposerKt.sourceInformation($composer2, "C:SubAgentsScreen.kt#jsbuih");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1153450033, $changed2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:411)");
                                    }
                                    switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
                                        case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                                            $composer2.startReplaceGroup(676968638);
                                            ComposerKt.sourceInformation($composer2, "412@19748L56");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_low, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        case 2:
                                            $composer2.startReplaceGroup(676972001);
                                            ComposerKt.sourceInformation($composer2, "413@19853L59");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_medium, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                                            $composer2.startReplaceGroup(676975391);
                                            ComposerKt.sourceInformation($composer2, "414@19959L57");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_high, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        case 4:
                                            $composer2.startReplaceGroup(676978752);
                                            ComposerKt.sourceInformation($composer2, "415@20064L58");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_xhigh, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        case 5:
                                            $composer2.startReplaceGroup(676982078);
                                            ComposerKt.sourceInformation($composer2, "416@20168L56");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_max, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        case BrowserTabPool.MAX_TABS_WITH_AGENTS /* 6 */:
                                            $composer2.startReplaceGroup(676985408);
                                            ComposerKt.sourceInformation($composer2, "417@20272L58");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_ultra, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        case 7:
                                            $composer2.startReplaceGroup(676988734);
                                            ComposerKt.sourceInformation($composer2, "418@20376L56");
                                            strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_thinking_low, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            break;
                                        default:
                                            $composer2.startReplaceGroup(676967428);
                                            $composer2.endReplaceGroup();
                                            throw new NoWhenBranchMatchedException();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    $composer2.endReplaceGroup();
                                    return strStringResource2;
                                }
                            };
                            $composer.startReplaceGroup(-758221055);
                            ComposerKt.sourceInformation($composer, "*423@20639L12");
                            Iterable $this$filter$iv3 = ThinkingLevel.getEntries();
                            Collection destination$iv$iv3 = new ArrayList();
                            for (Object element$iv$iv2 : $this$filter$iv3) {
                                ThinkingLevel it8 = (ThinkingLevel) element$iv$iv2;
                                if (it8 != ThinkingLevel.OFF && it8.getRank() <= ceiling.getRank()) {
                                    destination$iv$iv3.add(element$iv$iv2);
                                }
                            }
                            Iterable $this$map$iv = (List) destination$iv$iv3;
                            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                ThinkingLevel it9 = (ThinkingLevel) item$iv$iv;
                                destination$iv$iv4.add(TuplesKt.to(it9, labelFor.invoke(it9, $composer, 0)));
                            }
                            final List cases = (List) destination$iv$iv4;
                            $composer.endReplaceGroup();
                            final MutableState<ThinkingLevel> mutableState8 = this.$thinking$delegate;
                            final SubAgentDefinition subAgentDefinition2 = this.$original;
                            final ProviderRepository providerRepository3 = this.$repo;
                            final MutableState<String> mutableState9 = this.$instructions$delegate;
                            final MutableState<String> mutableState10 = this.$groupId$delegate;
                            final MutableState<String> mutableState11 = this.$error$delegate;
                            final MutableState<String> mutableState12 = this.$name$delegate;
                            final String str3 = this.$nameRequired;
                            final String str4 = this.$nameTaken;
                            final MutableState<String> mutableState13 = this.$description$delegate;
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1834851219, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt.SubAgentDetailScreen.4.6.2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                    ComposerKt.sourceInformation($composer2, "C426@20747L53,427@20848L10,428@20916L11,425@20710L325,450@22467L1207,450@22400L1274:SubAgentsScreen.kt#jsbuih");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1834851219, $changed2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:425)");
                                        }
                                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.model_group_detail_intensity, $composer2, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(6), 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                                        SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(19258424, true, new AnonymousClass1(cases, mutableState8, subAgentDefinition2, providerRepository3, mutableState9, mutableState10, mutableState11, mutableState12, str3, str4, mutableState13), $composer2, 54), $composer2, 390, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
                                    final /* synthetic */ List<Pair<ThinkingLevel, String>> $cases;
                                    final /* synthetic */ MutableState<String> $description$delegate;
                                    final /* synthetic */ MutableState<String> $error$delegate;
                                    final /* synthetic */ MutableState<String> $groupId$delegate;
                                    final /* synthetic */ MutableState<String> $instructions$delegate;
                                    final /* synthetic */ MutableState<String> $name$delegate;
                                    final /* synthetic */ String $nameRequired;
                                    final /* synthetic */ String $nameTaken;
                                    final /* synthetic */ SubAgentDefinition $original;
                                    final /* synthetic */ ProviderRepository $repo;
                                    final /* synthetic */ MutableState<ThinkingLevel> $thinking$delegate;

                                    AnonymousClass1(List<? extends Pair<? extends ThinkingLevel, String>> list, MutableState<ThinkingLevel> mutableState, SubAgentDefinition subAgentDefinition, ProviderRepository providerRepository, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, String str, String str2, MutableState<String> mutableState6) {
                                        this.$cases = list;
                                        this.$thinking$delegate = mutableState;
                                        this.$original = subAgentDefinition;
                                        this.$repo = providerRepository;
                                        this.$instructions$delegate = mutableState2;
                                        this.$groupId$delegate = mutableState3;
                                        this.$error$delegate = mutableState4;
                                        this.$name$delegate = mutableState5;
                                        this.$nameRequired = str;
                                        this.$nameTaken = str2;
                                        this.$description$delegate = mutableState6;
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
                                        String label;
                                        final String label2;
                                        Object value$iv;
                                        final MutableState<String> mutableState;
                                        final String str;
                                        final String str2;
                                        final MutableState<String> mutableState2;
                                        final MutableState<String> mutableState3;
                                        final MutableState<String> mutableState4;
                                        Composer composer = $composer;
                                        Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
                                        ComposerKt.sourceInformation(composer, "C*454@22688L31,455@22785L149,460@23009L617,452@22567L1059:SubAgentsScreen.kt#jsbuih");
                                        int $dirty = $changed;
                                        if (($changed & 6) == 0) {
                                            $dirty |= composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
                                        }
                                        int $dirty2 = $dirty;
                                        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(19258424, $dirty2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:451)");
                                            }
                                            Iterable $this$forEachIndexed$iv = this.$cases;
                                            MutableState<ThinkingLevel> mutableState5 = this.$thinking$delegate;
                                            SubAgentDefinition subAgentDefinition = this.$original;
                                            ProviderRepository providerRepository = this.$repo;
                                            MutableState<String> mutableState6 = this.$instructions$delegate;
                                            MutableState<String> mutableState7 = this.$groupId$delegate;
                                            MutableState<String> mutableState8 = this.$error$delegate;
                                            MutableState<String> mutableState9 = this.$name$delegate;
                                            String str3 = this.$nameRequired;
                                            String str4 = this.$nameTaken;
                                            MutableState<String> mutableState10 = this.$description$delegate;
                                            List<Pair<ThinkingLevel, String>> list = this.$cases;
                                            int index$iv = 0;
                                            for (Object item$iv : $this$forEachIndexed$iv) {
                                                int index$iv2 = index$iv + 1;
                                                if (index$iv < 0) {
                                                    CollectionsKt.throwIndexOverflow();
                                                }
                                                Pair pair = (Pair) item$iv;
                                                final ThinkingLevel level = (ThinkingLevel) pair.component1();
                                                String label3 = (String) pair.component2();
                                                int $dirty3 = $dirty2;
                                                boolean z = SubAgentsScreenKt.SubAgentDetailScreen$lambda$25(mutableState5) == level;
                                                composer.startReplaceGroup(654144419);
                                                ComposerKt.sourceInformation(composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                                                boolean invalid$iv = composer.changed(mutableState5) | composer.changed(level) | composer.changedInstance(subAgentDefinition) | composer.changedInstance(providerRepository) | composer.changed(mutableState6) | composer.changed(mutableState7) | composer.changed(mutableState8) | composer.changed(mutableState9) | composer.changed(str3) | composer.changed(str4) | composer.changed(mutableState10);
                                                boolean z2 = z;
                                                Object it$iv = $composer.rememberedValue();
                                                if (!invalid$iv) {
                                                    label = label3;
                                                    if (it$iv != Composer.Companion.getEmpty()) {
                                                        value$iv = it$iv;
                                                        mutableState = mutableState10;
                                                        str = str4;
                                                        str2 = str3;
                                                        mutableState2 = mutableState9;
                                                        mutableState3 = mutableState8;
                                                        mutableState4 = mutableState7;
                                                        label2 = label;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z2, (Function0) value$iv, SegmentedButtonDefaults.INSTANCE.itemShape(index$iv, list.size(), (CornerBasedShape) null, $composer, 3072, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m473getLambda8$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1218138827, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6$2$1$1$2
                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer $composer2, int $changed2) {
                                                            ComposerKt.sourceInformation($composer2, "C461@23043L553:SubAgentsScreen.kt#jsbuih");
                                                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(1218138827, $changed2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:461)");
                                                                }
                                                                TextKt.Text--4IGK_g(label2, (Modifier) null, 0L, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 3462, 117750);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            $composer2.skipToGroupEnd();
                                                        }
                                                    }, composer, 54), $composer, ($dirty3 & 14) | 805306368, 6, 248);
                                                    composer = $composer;
                                                    $dirty2 = $dirty3;
                                                    index$iv = index$iv2;
                                                    list = list;
                                                    mutableState10 = mutableState;
                                                    str4 = str;
                                                    str3 = str2;
                                                    mutableState9 = mutableState2;
                                                    mutableState8 = mutableState3;
                                                    mutableState7 = mutableState4;
                                                    mutableState6 = mutableState6;
                                                    providerRepository = providerRepository;
                                                    subAgentDefinition = subAgentDefinition;
                                                    mutableState5 = mutableState5;
                                                } else {
                                                    label = label3;
                                                }
                                                label2 = label;
                                                mutableState = mutableState10;
                                                final MutableState<ThinkingLevel> mutableState11 = mutableState5;
                                                str = str4;
                                                final SubAgentDefinition subAgentDefinition2 = subAgentDefinition;
                                                str2 = str3;
                                                final ProviderRepository providerRepository2 = providerRepository;
                                                mutableState2 = mutableState9;
                                                mutableState3 = mutableState8;
                                                mutableState4 = mutableState7;
                                                final MutableState<String> mutableState12 = mutableState6;
                                                value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6$2$1$$ExternalSyntheticLambda0
                                                    public final Object invoke() {
                                                        return SubAgentsScreenKt.AnonymousClass4.AnonymousClass6.AnonymousClass2.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(level, mutableState11, subAgentDefinition2, providerRepository2, str2, str, mutableState12, mutableState4, mutableState3, mutableState2, mutableState);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                $composer.endReplaceGroup();
                                                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z2, (Function0) value$iv, SegmentedButtonDefaults.INSTANCE.itemShape(index$iv, list.size(), (CornerBasedShape) null, $composer, 3072, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$SubAgentsScreenKt.INSTANCE.m473getLambda8$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1218138827, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$6$2$1$1$2
                                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                        invoke((Composer) p1, ((Number) p2).intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer $composer2, int $changed2) {
                                                        ComposerKt.sourceInformation($composer2, "C461@23043L553:SubAgentsScreen.kt#jsbuih");
                                                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(1218138827, $changed2, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:461)");
                                                            }
                                                            TextKt.Text--4IGK_g(label2, (Modifier) null, 0L, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 3462, 117750);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        $composer2.skipToGroupEnd();
                                                    }
                                                }, composer, 54), $composer, ($dirty3 & 14) | 805306368, 6, 248);
                                                composer = $composer;
                                                $dirty2 = $dirty3;
                                                index$iv = index$iv2;
                                                list = list;
                                                mutableState10 = mutableState;
                                                str4 = str;
                                                str3 = str2;
                                                mutableState9 = mutableState2;
                                                mutableState8 = mutableState3;
                                                mutableState7 = mutableState4;
                                                mutableState6 = mutableState6;
                                                providerRepository = providerRepository;
                                                subAgentDefinition = subAgentDefinition;
                                                mutableState5 = mutableState5;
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
                                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(ThinkingLevel $level, MutableState $thinking$delegate, SubAgentDefinition $original, ProviderRepository $repo, String $nameRequired, String $nameTaken, MutableState $instructions$delegate, MutableState $groupId$delegate, MutableState $error$delegate, MutableState $name$delegate, MutableState $description$delegate) {
                                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$26($thinking$delegate, $level);
                                        SubAgentsScreenKt.SubAgentDetailScreen$persist($original, $repo, $nameRequired, $nameTaken, $instructions$delegate, $groupId$delegate, $thinking$delegate, $error$delegate, $name$delegate, $description$delegate);
                                        return Unit.INSTANCE;
                                    }
                                }
                            }, $composer, 54), $composer, 48, 1);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $thinking$delegate, SubAgentDefinition $original, ProviderRepository $repo, String $nameRequired, String $nameTaken, MutableState $instructions$delegate, MutableState $groupId$delegate, MutableState $error$delegate, MutableState $name$delegate, MutableState $description$delegate, boolean enabled) {
                        ThinkingLevel thinkingLevelSubAgentDetailScreen$lambda$25;
                        if (enabled) {
                            thinkingLevelSubAgentDetailScreen$lambda$25 = SubAgentsScreenKt.SubAgentDetailScreen$lambda$25($thinking$delegate);
                            if (thinkingLevelSubAgentDetailScreen$lambda$25 == null) {
                                thinkingLevelSubAgentDetailScreen$lambda$25 = ThinkingLevel.MEDIUM;
                            }
                        } else {
                            thinkingLevelSubAgentDetailScreen$lambda$25 = null;
                        }
                        SubAgentsScreenKt.SubAgentDetailScreen$lambda$26($thinking$delegate, thinkingLevelSubAgentDetailScreen$lambda$25);
                        SubAgentsScreenKt.SubAgentDetailScreen$persist($original, $repo, $nameRequired, $nameTaken, $instructions$delegate, $groupId$delegate, $thinking$delegate, $error$delegate, $name$delegate, $description$delegate);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$7, reason: invalid class name */
                /* JADX INFO: compiled from: SubAgentsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $agentId;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ ProviderRepository $repo;

                    AnonymousClass7(ProviderRepository providerRepository, String str, Function0<Unit> function0) {
                        this.$repo = providerRepository;
                        this.$agentId = str;
                        this.$onBack = function0;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C481@23857L41,483@23979L11,484@24028L42,480@23811L319:SubAgentsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-312339878, $changed, -1, "com.openminis.app.ui.settings.SubAgentDetailScreen.<anonymous>.<anonymous> (SubAgentsScreen.kt:480)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.sub_agent_delete, $composer, 0);
                            long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU();
                            $composer.startReplaceGroup(-758112207);
                            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$repo) | $composer.changed(this.$agentId) | $composer.changed(this.$onBack);
                            final ProviderRepository providerRepository = this.$repo;
                            final String str = this.$agentId;
                            final Function0<Unit> function0 = this.$onBack;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentDetailScreen$4$7$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return SubAgentsScreenKt.AnonymousClass4.AnonymousClass7.invoke$lambda$1$lambda$0(providerRepository, str, function0);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.m684SettingsValueRowbogVsAg(strStringResource, "", null, null, 0L, j, (Function0) it$iv, false, $composer, 12582960, 28);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $repo, String $agentId, Function0 $onBack) {
                        $repo.deleteSubAgent($agentId);
                        $onBack.invoke();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentsScreenKt.SubAgentDetailScreen$lambda$35(agentId, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SubAgentDetailScreen$lambda$13(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentDetailScreen$lambda$14(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SubAgentDetailScreen$lambda$16(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentDetailScreen$lambda$17(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SubAgentDetailScreen$lambda$19(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentDetailScreen$lambda$20(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SubAgentDetailScreen$lambda$22(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentDetailScreen$lambda$23(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThinkingLevel SubAgentDetailScreen$lambda$25(MutableState<ThinkingLevel> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ThinkingLevel) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentDetailScreen$lambda$26(MutableState<ThinkingLevel> mutableState, ThinkingLevel thinkingLevel) {
        mutableState.setValue(thinkingLevel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SubAgentDetailScreen$lambda$28(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentDetailScreen$persist(SubAgentDefinition original, ProviderRepository repo, String nameRequired, String nameTaken, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<ThinkingLevel> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) {
        SubAgentDefinition it;
        if (original.isBuiltIn()) {
            repo.upsertSubAgent(SubAgentDefinition.copy$default(original, null, null, null, SubAgentDetailScreen$lambda$19(mutableState), SubAgentDetailScreen$lambda$22(mutableState2), SubAgentDetailScreen$lambda$25(mutableState3), false, 0, 0L, 455, null));
            mutableState4.setValue(null);
            return;
        }
        String trimmed = StringsKt.trim(SubAgentDetailScreen$lambda$13(mutableState5)).toString();
        boolean z = true;
        if (trimmed.length() == 0) {
            mutableState4.setValue(nameRequired);
            return;
        }
        Iterable $this$any$iv = repo.getSubAgents();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                } else {
                    Object element$iv = it2.next();
                    it = (SubAgentDefinition) element$iv;
                }
            } while (!(!Intrinsics.areEqual(it.getId(), original.getId()) && Intrinsics.areEqual(SubAgentRoster.INSTANCE.nameKey(it.getName()), SubAgentRoster.INSTANCE.nameKey(trimmed))));
        } else {
            z = false;
        }
        boolean clash = z;
        if (clash) {
            mutableState4.setValue(nameTaken);
        } else {
            mutableState4.setValue(null);
            repo.upsertSubAgent(SubAgentDefinition.copy$default(original, null, trimmed, StringsKt.trim(SubAgentDetailScreen$lambda$16(mutableState6)).toString(), SubAgentDetailScreen$lambda$19(mutableState), SubAgentDetailScreen$lambda$22(mutableState2), SubAgentDetailScreen$lambda$25(mutableState3), false, 0, 0L, 449, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentDetailScreen$lambda$34$lambda$33(Function0 $onBack, SubAgentDefinition $original, ProviderRepository $repo, String $nameRequired, String $nameTaken, MutableState $instructions$delegate, MutableState $groupId$delegate, MutableState $thinking$delegate, MutableState $error$delegate, MutableState $name$delegate, MutableState $description$delegate) {
        SubAgentDetailScreen$persist($original, $repo, $nameRequired, $nameTaken, $instructions$delegate, $groupId$delegate, $thinking$delegate, $error$delegate, $name$delegate, $description$delegate);
        $onBack.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FieldCounter(final int count, final int limit, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(925907145);
        ComposerKt.sourceInformation($composer3, "C(FieldCounter)506@24762L10,507@24815L11,504@24701L279:SubAgentsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(count) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(limit) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(925907145, $dirty2, -1, "com.openminis.app.ui.settings.FieldCounter (SubAgentsScreen.kt:503)");
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(count + "/" + limit, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer2, 48, 0, 65016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentsScreenKt.FieldCounter$lambda$36(count, limit, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void move(ProviderRepository repo, List<SubAgentDefinition> list, int from, int to) {
        if (!(from >= 0 && from < list.size())) {
            return;
        }
        if (!(to >= 0 && to < list.size()) || from == 0 || to == 0) {
            return;
        }
        List<SubAgentDefinition> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SubAgentDefinition it = (SubAgentDefinition) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        List ids = CollectionsKt.toMutableList((List) destination$iv$iv);
        ids.add(to, ids.remove(from));
        repo.reorderSubAgents(ids);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x062a  */
    /* JADX WARN: Code duplicated, block: B:87:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:88:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:97:0x05ee  */
    public static final void SubAgentRosterRow(final String name, final boolean isBuiltIn, final String description, final String modelLabel, final Function0<Unit> function0, final boolean showDivider, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        boolean z;
        boolean z2;
        Composer $composer2 = $composer.startRestartGroup(-863926462);
        ComposerKt.sourceInformation($composer2, "C(SubAgentRosterRow)P(3,1)554@26410L2779,622@29357L11,620@29248L165:SubAgentsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isBuiltIn) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(description) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modelLabel) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 131072 : 65536;
        }
        if ((74899 & $dirty) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-863926462, $dirty, -1, "com.openminis.app.ui.settings.SubAgentRosterRow (SubAgentsScreen.kt:553)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 381837655, "C560@26581L1956,614@29031L11,611@28937L246:SubAgentsScreen.kt#jsbuih");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$SubAgentRosterRow_u24lambda_u2439_u24lambda_u2438 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1473227402, "C561@26647L218,567@26878L29,570@26986L10,571@27046L11,568@26920L304:SubAgentsScreen.kt#jsbuih");
                IconKt.Icon-ww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), HelperUiKt.getHelperAccentStatic(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
                TextKt.Text--4IGK_g(name, $this$SubAgentRosterRow_u24lambda_u2439_u24lambda_u2438.weight(Modifier.Companion, 1.0f, false), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 3120, 55288);
                $composer2.startReplaceGroup(601731083);
                ComposerKt.sourceInformation($composer2, "577@27270L28,579@27341L48,588@27983L7,591@28149L11,594@28298L11,578@27315L1198");
                if (isBuiltIn) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                    z = false;
                    String strStringResource = StringResources_androidKt.stringResource(R.string.sub_agent_builtin_badge, $composer2, 0);
                    long sp = TextUnitKt.getSp(10);
                    long sp2 = TextUnitKt.getSp(11);
                    CompositionLocal this_$iv = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(this_$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    TextKt.Text--4IGK_g(strStringResource, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(6), Dp.constructor-impl(1)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp2, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default((TextStyle) objConsume, 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, new PlatformTextStyle(false), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252927, (Object) null), $composer2, 3072, 6, 64496);
                } else {
                    z = false;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(428020000);
                ComposerKt.sourceInformation($composer2, "604@28663L10,605@28723L11,602@28590L328");
                if (description.length() > 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                    TextKt.Text--4IGK_g(description, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(2), 0.0f, 0.0f, 12, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, (($dirty >> 6) & 14) | 48, 3120, 55288);
                }
                $composer2.endReplaceGroup();
                TextKt.Text--4IGK_g(modelLabel, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(2), 0.0f, 0.0f, 12, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 9) & 14) | 3120, 3072, 122864);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (showDivider) {
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 6, 2);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$SubAgentRosterRow_u24lambda_u2439_u24lambda_u2439 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1473227402, "C561@26647L218,567@26878L29,570@26986L10,571@27046L11,568@26920L304:SubAgentsScreen.kt#jsbuih");
            IconKt.Icon-ww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), HelperUiKt.getHelperAccentStatic(), $composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
            TextKt.Text--4IGK_g(name, $this$SubAgentRosterRow_u24lambda_u2439_u24lambda_u2439.weight(Modifier.Companion, 1.0f, false), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, $dirty & 14, 3120, 55288);
            $composer2.startReplaceGroup(601731083);
            ComposerKt.sourceInformation($composer2, "577@27270L28,579@27341L48,588@27983L7,591@28149L11,594@28298L11,578@27315L1198");
            if (isBuiltIn) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
                z = false;
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.sub_agent_builtin_badge, $composer2, 0);
                long sp3 = TextUnitKt.getSp(10);
                long sp4 = TextUnitKt.getSp(11);
                CompositionLocal this_$iv2 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(this_$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.Text--4IGK_g(strStringResource2, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(6), Dp.constructor-impl(1)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp4, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default((TextStyle) objConsume2, 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, new PlatformTextStyle(false), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252927, (Object) null), $composer2, 3072, 6, 64496);
            } else {
                z = false;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(428020000);
            ComposerKt.sourceInformation($composer2, "604@28663L10,605@28723L11,602@28590L328");
            if (description.length() > 0) {
                z2 = true;
            } else {
                z2 = z;
            }
            if (z2) {
                TextKt.Text--4IGK_g(description, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(2), 0.0f, 0.0f, 12, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, (($dirty >> 6) & 14) | 48, 3120, 55288);
            }
            $composer2.endReplaceGroup();
            TextKt.Text--4IGK_g(modelLabel, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(2), 0.0f, 0.0f, 12, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, (($dirty >> 9) & 14) | 3120, 3072, 122864);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (showDivider) {
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 6, 2);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentsScreenKt.SubAgentRosterRow$lambda$40(name, isBuiltIn, description, modelLabel, function0, showDivider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
