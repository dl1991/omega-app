package com.openminis.app.ui.settings;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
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
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoopAddSheets.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2$2$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ List<ModelGroup> $available;
    final /* synthetic */ State<ProviderConfig> $config$delegate;
    final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

    AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2$2$1$1(List<ModelGroup> list, MutableState<Set<String>> mutableState, State<ProviderConfig> state) {
        this.$available = list;
        this.$selectedIds$delegate = mutableState;
        this.$config$delegate = state;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        int index;
        Alignment.Horizontal horizontalAlignment$iv;
        RoundedCornerShape rowShape;
        int $changed$iv$iv;
        String preview;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        State<ProviderConfig> state;
        Object next;
        LLMModel model;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C252@11029L11,248@10815L4352:AgentLoopAddSheets.kt#jsbuih");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1679149900, $changed, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:248)");
        }
        Modifier modifier$iv = BackgroundKt.background-bw27NRU(PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
        List<ModelGroup> list = this.$available;
        final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
        State<ProviderConfig> state2 = this.$config$delegate;
        int $changed$iv = 0;
        String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv2 = (0 << 3) & 112;
        String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv2 << 6) & 896) | 6;
        String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            factory$iv$iv$iv = factory$iv$iv$iv4;
            $composer.createNode(factory$iv$iv$iv);
        } else {
            factory$iv$iv$iv = factory$iv$iv$iv4;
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
        Composer $composer$iv = $composer;
        int i2 = 0;
        String str4 = "C89@4557L9:Column.kt#2w3rfo";
        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
        int i3 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer$iv, 1270990217, "C:AgentLoopAddSheets.kt#jsbuih");
        $composer$iv.startReplaceGroup(1842115312);
        ComposerKt.sourceInformation($composer$iv, "*283@13054L160,279@12846L1898");
        List<ModelGroup> $this$forEachIndexed$iv = list;
        int $i$f$forEachIndexed = 0;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            final ModelGroup group = (ModelGroup) item$iv;
            int $changed$iv2 = $changed$iv;
            int i4 = i2;
            final boolean isSelected = AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$16(mutableState).contains(group.getId());
            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
            if (list.size() == 1) {
                rowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM());
                horizontalAlignment$iv = horizontalAlignment$iv2;
                index = index$iv;
            } else {
                index = index$iv;
                if (index == 0) {
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                    rowShape = RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null);
                } else {
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                    rowShape = index == list.size() - 1 ? RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0.0f, 0.0f, Dp.constructor-impl(12), Dp.constructor-impl(12), 3, (Object) null) : RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(0));
                }
            }
            Iterable $this$mapNotNull$iv = group.getMemberEntryIds();
            MeasurePolicy measurePolicy$iv2 = measurePolicy$iv;
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$mapNotNull$iv.iterator();
            while (true) {
                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv$iv = it.next();
                String mid = (String) element$iv$iv$iv;
                Iterator<T> it2 = AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$12(state2).getModelEntries().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        state = state2;
                        next = null;
                        break;
                    }
                    next = it2.next();
                    ModelEntry it3 = (ModelEntry) next;
                    state = state2;
                    if (Intrinsics.areEqual(it3.getId(), mid)) {
                        break;
                    } else {
                        state2 = state;
                    }
                }
                ModelEntry modelEntry = (ModelEntry) next;
                String mid2 = (modelEntry == null || (model = modelEntry.getModel()) == null) ? null : model.getDisplayName();
                if (mid2 != null) {
                    destination$iv$iv.add(mid2);
                }
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                state2 = state;
            }
            State<ProviderConfig> state3 = state2;
            List memberNames = (List) destination$iv$iv;
            $composer$iv.startReplaceGroup(1842148789);
            ComposerKt.sourceInformation($composer$iv, "274@12490L64");
            if (memberNames.isEmpty()) {
                preview = StringResources_androidKt.stringResource(R.string.agent_loop_section_empty_group_subtitle, $composer$iv, 0);
                $changed$iv$iv = $changed$iv$iv2;
            } else {
                $changed$iv$iv = $changed$iv$iv2;
                preview = memberNames.size() <= 3 ? CollectionsKt.joinToString$default(memberNames, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : CollectionsKt.joinToString$default(CollectionsKt.take(memberNames, 3), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " +" + (memberNames.size() - 3);
            }
            $composer$iv.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) rowShape);
            $composer$iv.startReplaceGroup(-2022446423);
            ComposerKt.sourceInformation($composer$iv, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
            boolean invalid$iv = $composer$iv.changed(isSelected) | $composer$iv.changedInstance(group);
            Object it$iv = $composer$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2$2$1$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2$2$1$1.invoke$lambda$7$lambda$6$lambda$3$lambda$2(isSelected, group, mutableState);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer$iv.endReplaceGroup();
            MutableState<Set<String>> mutableState2 = mutableState;
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierClip, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(13));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = ((((384 << 3) & 112) << 6) & 896) | 6;
            Composer $composer$iv2 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
            if (!($composer$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv.startReusableNode();
            if ($composer$iv.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer$iv.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
            int index2 = index;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 11290564, "C289@13443L488,296@13964L29,297@14026L688:AgentLoopAddSheets.kt#jsbuih");
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            ImageVector checkCircle = isSelected ? CheckCircleKt.getCheckCircle(filled) : RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
            $composer$iv.startReplaceGroup(-692366175);
            ComposerKt.sourceInformation($composer$iv, "293@13780L11");
            long j = isSelected ? OmegaTokens.INSTANCE.getAccent-0d7_KjU() : Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            $composer$iv.endReplaceGroup();
            IconKt.Icon-ww6aTOc(checkCircle, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j, $composer$iv, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, str);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            String str5 = str;
            int $changed$iv$iv$iv3 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, Alignment.Companion.getStart(), $composer$iv, $changed$iv$iv$iv3);
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, str2);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
            String str6 = str2;
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv4 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str3);
            if (!($composer$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv.startReusableNode();
            if ($composer$iv.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer$iv.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer$iv.useNode();
            }
            String str7 = str3;
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, str4);
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            String str8 = str4;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1273191195, "C300@14223L10,298@14103L252,305@14509L10,306@14594L11,303@14392L288:AgentLoopAddSheets.kt#jsbuih");
            TextKt.Text--4IGK_g(group.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyMedium(), $composer$iv, 196608, 0, 65502);
            TextKt.Text--4IGK_g(preview, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getLabelSmall(), $composer$iv, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.startReplaceGroup(1842224964);
            ComposerKt.sourceInformation($composer$iv, "313@15009L11,311@14839L250");
            if (index2 < list.size() - 1) {
                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(46), 0.0f, Dp.constructor-impl(16), 0.0f, 10, (Object) null), 0.0f, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer$iv, 6, 2);
            }
            $composer$iv.endReplaceGroup();
            index$iv = index$iv2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            $changed$iv = $changed$iv2;
            i2 = i4;
            $i$f$forEachIndexed = $i$f$forEachIndexed2;
            horizontalAlignment$iv2 = horizontalAlignment$iv;
            measurePolicy$iv = measurePolicy$iv2;
            $changed$iv$iv2 = $changed$iv$iv;
            mutableState = mutableState2;
            $composer$iv = $composer$iv2;
            state2 = state3;
            str = str5;
            str2 = str6;
            str3 = str7;
            str4 = str8;
        }
        $composer$iv.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd($composer$iv);
        ComposerKt.sourceInformationMarkerEnd($composer$iv);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$3$lambda$2(boolean $isSelected, ModelGroup $group, MutableState $selectedIds$delegate) {
        Set setAddAgentLoopGroupsScreen$lambda$16 = AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$16($selectedIds$delegate);
        String id = $group.getId();
        $selectedIds$delegate.setValue($isSelected ? SetsKt.minus(setAddAgentLoopGroupsScreen$lambda$16, id) : SetsKt.plus(setAddAgentLoopGroupsScreen$lambda$16, id));
        return Unit.INSTANCE;
    }
}
