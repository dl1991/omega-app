package com.openminis.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModelKt;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.SystemVoiceEntries;
import com.openminis.app.data.repository.ModelEntryRanking;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelEntryPicker.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aâ\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0013\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0019\u001a\u00020\n2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b\u001a\u0015\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010\u001f\u001a\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010!\u001a\u00020\"\u001a\u0015\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\nH\u0007¢\u0006\u0002\u0010%\u001a\r\u0010&\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010'\u001a\r\u0010(\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010'\u001a\u0015\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,¢\u0006\u0002\u0010-\u001a]\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0019\u001a\u00020\nH\u0007¢\u0006\u0002\u0010/\u001aR\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u00101\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0019\u001a\u00020\nH\u0000¨\u00062"}, d2 = {"modelEntryPickerItems", "", "Landroidx/compose/foundation/lazy/LazyListScope;", "instances", "", "Lcom/openminis/app/data/model/ProviderInstance;", "availableEntries", "Lcom/openminis/app/data/model/ModelEntry;", "selectedIds", "", "", "onToggleSelection", "Lkotlin/Function1;", "searchQuery", "Landroidx/compose/runtime/MutableState;", "collapsedInstanceIds", "emptyTextRes", "", "emptySearchTextRes", "searchPlaceholderRes", "clearContentDescriptionRes", "onQuickTest", "modalityFilter", "Lcom/openminis/app/ui/components/PickerModalityFilter;", "excludeIds", "systemProviderLabel", "sections", "Lcom/openminis/app/ui/components/ModelSearch$Result;", "SelectionDot", "isSelected", "", "(ZLandroidx/compose/runtime/Composer;I)V", "modalityBadges", "model", "Lcom/openminis/app/data/model/LLMModel;", "ModalityBadge", "badge", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ModelRowSeparatorDot", "(Landroidx/compose/runtime/Composer;I)V", "ModelActiveBadge", "providerDotColor", "Landroidx/compose/ui/graphics/Color;", "providerType", "Lcom/openminis/app/data/model/ProviderType;", "(Lcom/openminis/app/data/model/ProviderType;)J", "rememberModelEntryPickerSections", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/openminis/app/ui/components/PickerModalityFilter;Ljava/util/Set;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lcom/openminis/app/ui/components/ModelSearch$Result;", "modelEntryPickerSearch", "query", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ModelEntryPickerKt {

    /* JADX INFO: compiled from: ModelEntryPicker.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.anthropic.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openAI.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ProviderType.githubCopilot.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[ProviderType.antigravity.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[ProviderType.unsupported.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModalityBadge$lambda$10(String str, int i, Composer composer, int i2) {
        ModalityBadge(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelActiveBadge$lambda$12(int i, Composer composer, int i2) {
        ModelActiveBadge(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelRowSeparatorDot$lambda$11(int i, Composer composer, int i2) {
        ModelRowSeparatorDot(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectionDot$lambda$9(boolean z, int i, Composer composer, int i2) {
        SelectionDot(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void modelEntryPickerItems(LazyListScope $this$modelEntryPickerItems, List<ProviderInstance> list, List<ModelEntry> list2, final Set<String> set, final Function1<? super String, Unit> function1, MutableState<String> mutableState, MutableState<Set<String>> mutableState2, final int emptyTextRes, final int emptySearchTextRes, int searchPlaceholderRes, int clearContentDescriptionRes, final Function1<? super ModelEntry, Unit> function2, PickerModalityFilter modalityFilter, Set<String> set2, String systemProviderLabel, ModelSearch.Result<ProviderInstance> result) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$modelEntryPickerItems, "<this>");
        Intrinsics.checkNotNullParameter(list, "instances");
        Intrinsics.checkNotNullParameter(list2, "availableEntries");
        Intrinsics.checkNotNullParameter(set, "selectedIds");
        Intrinsics.checkNotNullParameter(function1, "onToggleSelection");
        Intrinsics.checkNotNullParameter(mutableState, "searchQuery");
        Intrinsics.checkNotNullParameter(mutableState2, "collapsedInstanceIds");
        Intrinsics.checkNotNullParameter(set2, "excludeIds");
        Intrinsics.checkNotNullParameter(systemProviderLabel, "systemProviderLabel");
        final ModelSearch.Result<ProviderInstance> resultModelEntryPickerSearch = result == null ? modelEntryPickerSearch(list, list2, ModelSearch.INSTANCE.normalize((String) mutableState.getValue()), modalityFilter, set2, systemProviderLabel) : result;
        final boolean isSearching = !StringsKt.isBlank((CharSequence) mutableState.getValue());
        Iterable $this$map$iv = resultModelEntryPickerSearch.getSections();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelSearch.Section it = (ModelSearch.Section) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it.getKey(), it.getEntries()));
            $this$map$iv = $this$map$iv;
        }
        List instanceWithEntries = (List) destination$iv$iv;
        Set effectiveCollapsed = isSearching ? SetsKt.emptySet() : (Set) mutableState2.getValue();
        Set effectiveCollapsed2 = effectiveCollapsed;
        boolean z = true;
        LazyListScope.item$default($this$modelEntryPickerItems, "__search__", (Object) null, ComposableLambdaKt.composableLambdaInstance(-2036931412, true, new AnonymousClass1(mutableState, searchPlaceholderRes, clearContentDescriptionRes)), 2, (Object) null);
        List $this$forEach$iv = instanceWithEntries;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair) element$iv;
            final ProviderInstance instance = (ProviderInstance) pair.component1();
            final List entries = (List) pair.component2();
            boolean isCollapsed = effectiveCollapsed2.contains(instance.getId());
            final long dotColor = providerDotColor(instance.getProviderType());
            LazyListScope.item$default($this$modelEntryPickerItems, "header_" + instance.getId(), (Object) null, ComposableLambdaKt.composableLambdaInstance(971614421, z, new ModelEntryPickerKt$modelEntryPickerItems$2$1(instance, mutableState2, isCollapsed)), 2, (Object) null);
            if (isCollapsed) {
                LazyListScope.item$default($this$modelEntryPickerItems, "collapsed_" + instance.getId(), (Object) null, ComposableLambdaKt.composableLambdaInstance(-910993296, z, new ModelEntryPickerKt$modelEntryPickerItems$2$2(entries, set, function1, dotColor)), 2, (Object) null);
            } else {
                final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelEntryPickerKt.modelEntryPickerItems$lambda$8$lambda$1(instance, ((Integer) obj).intValue(), (ModelEntry) obj2);
                    }
                };
                $this$modelEntryPickerItems.items(entries.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$lambda$8$$inlined$itemsIndexed$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(Integer.valueOf(index), entries.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$lambda$8$$inlined$itemsIndexed$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        entries.get(index);
                        return null;
                    }
                }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$lambda$8$$inlined$itemsIndexed$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, int it2, Composer $composer, int $changed) {
                        RoundedCornerShape roundedCornerShape;
                        Function0 factory$iv$iv$iv;
                        RoundedCornerShape rowShape;
                        Function0 factory$iv$iv$iv2;
                        Function0 factory$iv$iv$iv3;
                        ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed($this$items) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer.changed(it2) ? 32 : 16;
                        }
                        if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                            }
                            int i = ($dirty & 14) | ($dirty & 112);
                            final ModelEntry entry = (ModelEntry) entries.get(it2);
                            $composer.startReplaceGroup(-1504863571);
                            ComposerKt.sourceInformation($composer, "CP(1)*311@15306L11,308@15155L5075:ModelEntryPicker.kt#dpus3e");
                            if (entries.size() == 1) {
                                roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM());
                            } else if (it2 == 0) {
                                roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null);
                            } else if (it2 == entries.size() - 1) {
                                roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0.0f, 0.0f, Dp.constructor-impl(12), Dp.constructor-impl(12), 3, (Object) null);
                            } else {
                                roundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(0));
                            }
                            RoundedCornerShape cardShape = roundedCornerShape;
                            Modifier modifier$iv = BackgroundKt.background-bw27NRU(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) cardShape);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Column);
                            int $changed$iv$iv = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                            int i2 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i3 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1511735837, "C324@16096L31,320@15904L3959:ModelEntryPicker.kt#dpus3e");
                            boolean isSelected = set.contains(entry.getId());
                            if (entries.size() == 1) {
                                rowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM());
                            } else if (it2 == 0) {
                                rowShape = RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null);
                            } else if (it2 == entries.size() - 1) {
                                rowShape = RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0.0f, 0.0f, Dp.constructor-impl(12), Dp.constructor-impl(12), 3, (Object) null);
                            } else {
                                rowShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(0));
                            }
                            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) rowShape);
                            $composer.startReplaceGroup(2126993393);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryPicker.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(entry);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                final Function1 function3 = function1;
                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$2$4$1$1$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m175invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m175invoke() {
                                        function3.invoke(entry.getId());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierClip, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(13));
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv2 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                                $composer.createNode(factory$iv$iv$iv2);
                            } else {
                                factory$iv$iv$iv2 = factory$iv$iv$iv5;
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
                            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i5 = ((384 >> 6) & 112) | 6;
                            RowScope $this$modelEntryPickerItems_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -542653367, "C328@16340L24,329@16393L29,330@16451L69,331@16549L29,332@16607L2296:ModelEntryPicker.kt#dpus3e");
                            ModelEntryPickerKt.SelectionDot(isSelected, $composer, 0);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), dotColor, RoundedCornerShapeKt.getCircleShape()), $composer, 0);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                            Modifier modifier$iv3 = RowScope.weight$default($this$modelEntryPickerItems_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                            int $i$f$Column2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $i$f$Column2);
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                                $composer.createNode(factory$iv$iv$iv3);
                            } else {
                                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                            int i7 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 375900994, "C335@16805L10,333@16680L181,357@18350L391,364@18786L52,351@18021L852:ModelEntryPicker.kt#dpus3e");
                            TextKt.Text--4IGK_g(entry.getModel().getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                            final List<String> listModalityBadges = ModelEntryPickerKt.modalityBadges(entry.getModel());
                            FitOrWrapLineKt.m142FitOrWrapLineZUYZQmM(null, 0.0f, 0.0f, !listModalityBadges.isEmpty() ? ComposableSingletons$ModelEntryPickerKt.INSTANCE.m120getLambda2$app_githubDebug() : null, ComposableLambdaKt.rememberComposableLambda(-1689995811, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$2$4$1$2$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope $this$FitOrWrapLine, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter($this$FitOrWrapLine, "$this$FitOrWrapLine");
                                    ComposerKt.sourceInformation($composer2, "C360@18524L10,361@18613L11,358@18392L311:ModelEntryPicker.kt#dpus3e");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1689995811, $changed2, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelEntryPicker.kt:358)");
                                        }
                                        TextKt.Text--4IGK_g(entry.getModel().getId(), (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }
                            }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(-1416560348, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$2$4$1$2$1$2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed2) {
                                    ComposerKt.sourceInformation($composer2, "C*364@18814L20:ModelEntryPicker.kt#dpus3e");
                                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1416560348, $changed2, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelEntryPicker.kt:364)");
                                    }
                                    Iterable $this$forEach$iv2 = listModalityBadges;
                                    for (Object element$iv2 : $this$forEach$iv2) {
                                        String badge = (String) element$iv2;
                                        ModelEntryPickerKt.ModalityBadge(badge, $composer2, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54), $composer, 221184, 7);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(1506600615);
                            ComposerKt.sourceInformation($composer, "371@19245L22,370@19187L620");
                            if (function2 != null && !SystemVoiceEntries.INSTANCE.isSystemEntryId(entry.getId())) {
                                $composer.startReplaceGroup(1506605191);
                                ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryPicker.kt#9igjgp");
                                boolean invalid$iv2 = $composer.changed(function2) | $composer.changedInstance(entry);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                    final Function1 function4 = function2;
                                    Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$2$4$1$2$2$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m176invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m176invoke() {
                                            function4.invoke(entry);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                IconButtonKt.IconButton((Function0) it$iv2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelEntryPickerKt.INSTANCE.m121getLambda3$app_githubDebug(), $composer, 196656, 28);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(2127115030);
                            ComposerKt.sourceInformation($composer, "386@20110L11,384@19948L238");
                            if (it2 < entries.size() - 1) {
                                DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(52), 0.0f, Dp.constructor-impl(16), 0.0f, 10, (Object) null), 0.0f, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 6, 2);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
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
            }
            effectiveCollapsed2 = effectiveCollapsed2;
            z = true;
        }
        if (isSearching && resultModelEntryPickerSearch.getTruncated()) {
            LazyListScope.item$default($this$modelEntryPickerItems, "__search_cap_footer__", (Object) null, ComposableLambdaKt.composableLambdaInstance(1096567089, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt.modelEntryPickerItems.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C398@20441L86,399@20567L10,400@20628L11,397@20419L469:ModelEntryPicker.kt#dpus3e");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1096567089, $changed, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous> (ModelEntryPicker.kt:397)");
                    }
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.model_picker_search_capped, new Object[]{Integer.valueOf(resultModelEntryPickerSearch.getShown()), Integer.valueOf(resultModelEntryPickerSearch.getTotalMatches())}, $composer, 0), PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24), Dp.constructor-impl(12)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 65016);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, (Object) null);
        }
        if (instanceWithEntries.isEmpty()) {
            LazyListScope.item$default($this$modelEntryPickerItems, "__empty__", (Object) null, ComposableLambdaKt.composableLambdaInstance(-2041182182, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt.modelEntryPickerItems.4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C412@21009L69,413@21118L10,414@21179L11,411@20987L287:ModelEntryPicker.kt#dpus3e");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2041182182, $changed, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous> (ModelEntryPicker.kt:411)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(isSearching ? emptySearchTextRes : emptyTextRes, $composer, 0), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 48, 0, 65528);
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
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelEntryPicker.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
        final /* synthetic */ int $clearContentDescriptionRes;
        final /* synthetic */ int $searchPlaceholderRes;
        final /* synthetic */ MutableState<String> $searchQuery;

        AnonymousClass1(MutableState<String> mutableState, int i, int i2) {
            this.$searchQuery = mutableState;
            this.$searchPlaceholderRes = i;
            this.$clearContentDescriptionRes = i2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$item, "$this$item");
            ComposerKt.sourceInformation($composer, "C164@8032L26,165@8086L46,179@8659L439,162@7946L1163:ModelEntryPicker.kt#dpus3e");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2036931412, $changed, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous> (ModelEntryPicker.kt:162)");
            }
            String str = (String) this.$searchQuery.getValue();
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8));
            $composer.startReplaceGroup(746301038);
            ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryPicker.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$searchQuery);
            final MutableState<String> mutableState = this.$searchQuery;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ModelEntryPickerKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final int i = this.$searchPlaceholderRes;
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1) it$iv, modifier, false, false, (TextStyle) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(644055123, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt.modelEntryPickerItems.1.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C165@8093L36,165@8088L42:ModelEntryPicker.kt#dpus3e");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(644055123, $changed2, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous>.<anonymous> (ModelEntryPicker.kt:165)");
                    }
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), ComposableSingletons$ModelEntryPickerKt.INSTANCE.m119getLambda1$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1507825237, true, new AnonymousClass3(this.$searchQuery, this.$clearContentDescriptionRes), $composer, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shapeRoundedCornerShape, (TextFieldColors) null, $composer, 918552960, 12582912, 0, 6159480);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $searchQuery, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $searchQuery.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: ModelEntryPicker.kt */
        @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ int $clearContentDescriptionRes;
            final /* synthetic */ MutableState<String> $searchQuery;

            AnonymousClass3(MutableState<String> mutableState, int i) {
                this.$searchQuery = mutableState;
                this.$clearContentDescriptionRes = i;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((Composer) p1, ((Number) p2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C181@8756L26,181@8784L282,181@8735L331:ModelEntryPicker.kt#dpus3e");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1507825237, $changed, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous>.<anonymous> (ModelEntryPicker.kt:180)");
                    }
                    if (((CharSequence) this.$searchQuery.getValue()).length() > 0) {
                        $composer.startReplaceGroup(228353261);
                        ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryPicker.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(this.$searchQuery);
                        final MutableState<String> mutableState = this.$searchQuery;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$modelEntryPickerItems$1$3$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return ModelEntryPickerKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        final int i = this.$clearContentDescriptionRes;
                        IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1415217075, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt.modelEntryPickerItems.1.3.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C184@8914L42,182@8810L234:ModelEntryPicker.kt#dpus3e");
                                if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1415217075, $changed2, -1, "com.openminis.app.ui.components.modelEntryPickerItems.<anonymous>.<anonymous>.<anonymous> (ModelEntryPicker.kt:182)");
                                    }
                                    IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(i, $composer2, 0), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, 196608, 30);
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
            public static final Unit invoke$lambda$1$lambda$0(MutableState $searchQuery) {
                $searchQuery.setValue("");
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object modelEntryPickerItems$lambda$8$lambda$1(ProviderInstance $instance, int i, ModelEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "entry_" + $instance.getId() + "_" + e.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectionDot(final boolean isSelected, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-48719086);
        ComposerKt.sourceInformation($composer2, "C(SelectionDot)423@21358L320:ModelEntryPicker.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isSelected) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-48719086, $dirty2, -1, "com.openminis.app.ui.components.SelectionDot (ModelEntryPicker.kt:422)");
            }
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            ImageVector checkCircle = isSelected ? CheckCircleKt.getCheckCircle(filled) : RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
            $composer2.startReplaceGroup(960294734);
            ComposerKt.sourceInformation($composer2, "427@21583L11");
            long j = isSelected ? OmegaTokens.INSTANCE.getAccent-0d7_KjU() : Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            $composer2.endReplaceGroup();
            IconKt.Icon-ww6aTOc(checkCircle, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), j, $composer2, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelEntryPickerKt.SelectionDot$lambda$9(isSelected, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List<String> modalityBadges(LLMModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List ins = LLMModelKt.normalizeModalities(model.getInputModalities());
        if (ins == null) {
            ins = CollectionsKt.emptyList();
        }
        List outs = LLMModelKt.normalizeModalities(model.getOutputModalities());
        if (outs == null) {
            outs = CollectionsKt.emptyList();
        }
        List badges = new ArrayList();
        if (outs.contains("image")) {
            badges.add("生图");
        }
        if (outs.contains("video")) {
            badges.add("生视频");
        }
        if (outs.contains("audio")) {
            badges.add("语音");
        }
        if (ins.contains("image")) {
            badges.add("识图");
        }
        if (ins.contains("audio")) {
            badges.add("听音");
        }
        if (ins.contains("video")) {
            badges.add("视频");
        }
        if (ins.contains("pdf")) {
            badges.add("PDF");
        }
        return badges;
    }

    public static final void ModalityBadge(final String badge, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(badge, "badge");
        Composer $composer3 = $composer.startRestartGroup(541259116);
        ComposerKt.sourceInformation($composer3, "C(ModalityBadge)474@23553L11,477@23666L11,467@23361L467:ModelEntryPicker.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(badge) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(541259116, $dirty2, -1, "com.openminis.app.ui.components.ModalityBadge (ModelEntryPicker.kt:466)");
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(badge, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(3))), Dp.constructor-impl(4), Dp.constructor-impl(1)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 199680, 3462, 117712);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ModelEntryPickerKt.ModalityBadge$lambda$10(badge, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ModelRowSeparatorDot(Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-860725492);
        ComposerKt.sourceInformation($composer3, "C(ModelRowSeparatorDot)492@24096L10,493@24149L11,490@24047L156:ModelEntryPicker.kt#dpus3e");
        if ($changed != 0 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-860725492, $changed, -1, "com.openminis.app.ui.components.ModelRowSeparatorDot (ModelEntryPicker.kt:489)");
            }
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
            $composer2 = $composer3;
            TextKt.Text--4IGK_g("·", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, labelSmall, $composer2, 6, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ModelEntryPickerKt.ModelRowSeparatorDot$lambda$11($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ModelActiveBadge(Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1611542771);
        ComposerKt.sourceInformation($composer3, "C(ModelActiveBadge)505@24461L50,504@24447L492:ModelEntryPicker.kt#dpus3e");
        if ($changed == 0 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1611542771, $changed, -1, "com.openminis.app.ui.components.ModelActiveBadge (ModelEntryPicker.kt:503)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.model_picker_active_badge, $composer3, 0);
            long sp = TextUnitKt.getSp(9);
            long sp2 = TextUnitKt.getSp(11);
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(strStringResource, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, Color.copy-wmQWz5c$default(OmegaTokens.INSTANCE.getOk-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl(5), Dp.constructor-impl(1)), OmegaTokens.INSTANCE.getOk-0d7_KjU(), sp, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp2, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 3462, 117712);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return ModelEntryPickerKt.ModelActiveBadge$lambda$12($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final long providerDotColor(ProviderType providerType) throws NoWhenBranchMatchedException {
        switch (providerType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[providerType.ordinal()]) {
            case -1:
                return OmegaTokens.INSTANCE.getInk2-0d7_KjU();
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                return ColorKt.Color(4289415100L);
            case 2:
                return ColorKt.Color(4282557941L);
            case 3:
                return ColorKt.Color(4283215696L);
            case 4:
                return ColorKt.Color(4278238420L);
            case 5:
                return ColorKt.Color(4294930499L);
            case 6:
                return ColorKt.Color(4284246976L);
            case 7:
                return ColorKt.Color(4285420692L);
            case 8:
                return ColorKt.Color(4283215696L);
            case 9:
            case 10:
                return OmegaTokens.INSTANCE.getInk2-0d7_KjU();
        }
    }

    public static final ModelSearch.Result<ProviderInstance> rememberModelEntryPickerSections(List<ProviderInstance> list, List<ModelEntry> list2, String searchQuery, PickerModalityFilter modalityFilter, Set<String> set, String systemProviderLabel, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter(list, "instances");
        Intrinsics.checkNotNullParameter(list2, "availableEntries");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        $composer.startReplaceGroup(1458062011);
        ComposerKt.sourceInformation($composer, "C(rememberModelEntryPickerSections)P(2!1,4,3)554@26542L35,555@26614L217:ModelEntryPicker.kt#dpus3e");
        PickerModalityFilter modalityFilter2 = (i & 8) != 0 ? null : modalityFilter;
        Set<String> setEmptySet = (i & 16) != 0 ? SetsKt.emptySet() : set;
        String systemProviderLabel2 = (i & 32) != 0 ? "System" : systemProviderLabel;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1458062011, $changed, -1, "com.openminis.app.ui.components.rememberModelEntryPickerSections (ModelEntryPicker.kt:553)");
        }
        String query = ModelSearchKt.rememberDebouncedQuery(searchQuery, 0L, $composer, ($changed >> 6) & 14, 2);
        $composer.startReplaceGroup(-1378302337);
        ComposerKt.sourceInformation($composer, "CC(remember):ModelEntryPicker.kt#9igjgp");
        boolean invalid$iv = $composer.changed(list) | $composer.changed(list2) | $composer.changed(query) | (((($changed & 7168) ^ 3072) > 2048 && $composer.changed(modalityFilter2)) || ($changed & 3072) == 2048) | $composer.changed(setEmptySet) | ((((458752 & $changed) ^ 196608) > 131072 && $composer.changed(systemProviderLabel2)) || ($changed & 196608) == 131072);
        Object value$iv = $composer.rememberedValue();
        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
            value$iv = modelEntryPickerSearch(list, list2, query, modalityFilter2, setEmptySet, systemProviderLabel2);
            $composer.updateRememberedValue(value$iv);
        }
        ModelSearch.Result<ProviderInstance> result = (ModelSearch.Result) value$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    public static final ModelSearch.Result<ProviderInstance> modelEntryPickerSearch(List<ProviderInstance> list, List<ModelEntry> list2, String query, PickerModalityFilter modalityFilter, Set<String> set, String systemProviderLabel) {
        Pair systemPair;
        Object answer$iv$iv$iv;
        Iterable iterableSystemEntries;
        Intrinsics.checkNotNullParameter(list, "instances");
        Intrinsics.checkNotNullParameter(list2, "availableEntries");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(set, "excludeIds");
        Intrinsics.checkNotNullParameter(systemProviderLabel, "systemProviderLabel");
        if (modalityFilter == null || (iterableSystemEntries = modalityFilter.systemEntries()) == null) {
            systemPair = null;
        } else {
            Iterable $this$filter$iv = iterableSystemEntries;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (!set.contains(((ModelEntry) element$iv$iv).getId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List it = (List) destination$iv$iv;
            if (it.isEmpty()) {
                it = null;
            }
            if (it != null) {
                systemPair = TuplesKt.to(SystemVoiceEntries.INSTANCE.syntheticInstance(systemProviderLabel), it);
            } else {
                systemPair = null;
            }
        }
        List<ModelEntry> $this$filter$iv2 = list2;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (modalityFilter == null || modalityFilter.matches(((ModelEntry) element$iv$iv2).getModel())) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$groupBy$iv = (List) destination$iv$iv2;
        Map destination$iv$iv3 = new LinkedHashMap();
        for (Object element$iv$iv3 : $this$groupBy$iv) {
            String providerInstanceId = ((ModelEntry) element$iv$iv3).getProviderInstanceId();
            Object value$iv$iv$iv = destination$iv$iv3.get(providerInstanceId);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv3.put(providerInstanceId, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv3);
        }
        Map byInstance = destination$iv$iv3;
        List listListOfNotNull = CollectionsKt.listOfNotNull(systemPair);
        List<ProviderInstance> $this$filter$iv3 = list;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv4 : $this$filter$iv3) {
            ProviderInstance it2 = (ProviderInstance) element$iv$iv4;
            if (it2.isEnabled() && !SystemVoiceEntries.INSTANCE.isSystemEntryId(it2.getId())) {
                destination$iv$iv4.add(element$iv$iv4);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv4;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            ProviderInstance instance = (ProviderInstance) element$iv$iv$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            List entries = (List) byInstance.get(instance.getId());
            Pair pair = entries == null ? null : TuplesKt.to(instance, ModelEntryRanking.INSTANCE.sortedByReleaseRank(entries));
            if (pair != null) {
                destination$iv$iv5.add(pair);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            byInstance = byInstance;
        }
        List base = CollectionsKt.plus(listListOfNotNull, (List) destination$iv$iv5);
        return ModelSearch.search$default(ModelSearch.INSTANCE, base, new Function1() { // from class: com.openminis.app.ui.components.ModelEntryPickerKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ModelEntryPickerKt.modelEntryPickerSearch$lambda$22((ProviderInstance) obj);
            }
        }, query, 0, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String modelEntryPickerSearch$lambda$22(ProviderInstance it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String label = it.getLabel();
        if (label.length() == 0) {
            label = it.getProviderType().getDisplayName();
        }
        return label;
    }
}
