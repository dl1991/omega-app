package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.auth.OAuthManager;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sh.calvin.reorderable.ReorderableListKt;
import sh.calvin.reorderable.ReorderableScope;

/* JADX INFO: compiled from: ProviderListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderListScreenKt$ProviderListScreen$3$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<ProviderInstance> $instanceToDelete$delegate;
    final /* synthetic */ Function1<String, Unit> $onProviderClick;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ List<ProviderInstance> $typeInstances;

    /* JADX WARN: Multi-variable type inference failed */
    ProviderListScreenKt$ProviderListScreen$3$2$1(List<ProviderInstance> list, ProviderRepository providerRepository, Context context, Function1<? super String, Unit> function1, MutableState<ProviderInstance> mutableState) {
        this.$typeInstances = list;
        this.$providerRepository = providerRepository;
        this.$context = context;
        this.$onProviderClick = function1;
        this.$instanceToDelete$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    private static final List<ProviderInstance> invoke$lambda$2(MutableState<List<ProviderInstance>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation($composer, "C181@8935L115,186@9168L794,198@9986L6828,184@9071L7743:ProviderListScreen.kt#jsbuih");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1175549123, $changed, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous>.<anonymous>.<anonymous> (ProviderListScreen.kt:181)");
        }
        Iterable $this$map$iv = this.$typeInstances;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it = (ProviderInstance) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        $composer.startReplaceGroup(-1251957134);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed((List) destination$iv$iv);
        List<ProviderInstance> list = this.$typeInstances;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = SnapshotStateKt.mutableStateOf$default(list, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final MutableState localOrder$delegate = (MutableState) it$iv;
        $composer.endReplaceGroup();
        List<ProviderInstance> listInvoke$lambda$2 = invoke$lambda$2(localOrder$delegate);
        $composer.startReplaceGroup(-1251948999);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderListScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(localOrder$delegate) | $composer.changedInstance(this.$providerRepository);
        final ProviderRepository providerRepository = this.$providerRepository;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function2() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$2$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ProviderListScreenKt$ProviderListScreen$3$2$1.invoke$lambda$7$lambda$6(providerRepository, localOrder$delegate, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function2 function2 = (Function2) it$iv2;
        $composer.endReplaceGroup();
        final ProviderRepository providerRepository2 = this.$providerRepository;
        final Context context = this.$context;
        final Function1<String, Unit> function1 = this.$onProviderClick;
        final MutableState<ProviderInstance> mutableState = this.$instanceToDelete$delegate;
        ReorderableListKt.ReorderableColumn(listInvoke$lambda$2, function2, (Modifier) null, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (Function0) null, ComposableLambdaKt.rememberComposableLambda(504783159, true, new Function6<ReorderableScope, Integer, ProviderInstance, Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderListScreenKt$ProviderListScreen$3$2$1.2
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
                invoke((ReorderableScope) p1, ((Number) p2).intValue(), (ProviderInstance) p3, ((Boolean) p4).booleanValue(), (Composer) p5, ((Number) p6).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:55:0x01f4  */
            /* JADX WARN: Code duplicated, block: B:56:0x0257  */
            /* JADX WARN: Code duplicated, block: B:59:0x02e7  */
            /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
            public final void invoke(ReorderableScope $this$ReorderableColumn, int index, ProviderInstance instance, boolean isDragging, Composer $composer2, int $changed2) {
                boolean isConfigured;
                Function0 factory$iv$iv$iv;
                Function1<String, Unit> function3;
                Intrinsics.checkNotNullParameter($this$ReorderableColumn, "$this$ReorderableColumn");
                Intrinsics.checkNotNullParameter(instance, "instance");
                ComposerKt.sourceInformation($composer2, "C:ProviderListScreen.kt#jsbuih");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(504783159, $changed2, -1, "com.openminis.app.ui.settings.ProviderListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderListScreen.kt:199)");
                }
                $composer2.startMovableGroup(805492315, instance.getId());
                ComposerKt.sourceInformation($composer2, "225@12070L192,237@12980L3786");
                int modelCount = providerRepository2.visibleEntries(instance.getId()).size();
                String apiKey = providerRepository2.loadApiKey(instance.getId());
                if (instance.getCredentialType() == ProviderCredential.oauth) {
                    OAuthManager mgr = OAuthManager.Companion.forInstance(context, instance);
                    isConfigured = mgr != null && mgr.isAuthenticated();
                } else {
                    String str = apiKey;
                    isConfigured = !(str == null || StringsKt.isBlank(str)) || instance.getAllowsEmptyAPIKey();
                }
                boolean needsReauth = instance.getCredentialType() == ProviderCredential.oauth && OAuthManager.Companion.needsReauth(context, instance.getId());
                State elevation$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(isDragging ? Dp.constructor-impl(4) : Dp.constructor-impl(0), (AnimationSpec) null, "provider_drag_elevation", (Function1) null, $composer2, 384, 10);
                Function1<String, Unit> function4 = function1;
                MutableState<ProviderInstance> mutableState2 = mutableState;
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    function3 = function4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -730593884, "C252@13899L2837,248@13644L3092:ProviderListScreen.kt#jsbuih");
                    $composer2.startReplaceGroup(-300665334);
                    ComposerKt.sourceInformation($composer2, "239@13126L11,240@13208L369");
                    if (ProviderListScreenKt.providerRowHasDividerAbove(index)) {
                        long divider = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(38), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), divider, (Shape) null, 2, (Object) null), $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    SurfaceKt.Surface-T9BRK9s(ReorderableScope.DefaultImpls.longPressDraggableHandle$default($this$ReorderableColumn, Modifier.Companion, false, (Function1) null, (Function1) null, (MutableInteractionSource) null, 15, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, invoke$lambda$0(elevation$delegate), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1580250037, true, new ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1(function3, instance, mutableState2, modelCount, apiKey, isConfigured, needsReauth), $composer2, 54), $composer2, 12583296, 90);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endMovableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                function3 = function4;
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -730593884, "C252@13899L2837,248@13644L3092:ProviderListScreen.kt#jsbuih");
                $composer2.startReplaceGroup(-300665334);
                ComposerKt.sourceInformation($composer2, "239@13126L11,240@13208L369");
                if (ProviderListScreenKt.providerRowHasDividerAbove(index)) {
                    long divider2 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(38), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), divider2, (Shape) null, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                SurfaceKt.Surface-T9BRK9s(ReorderableScope.DefaultImpls.longPressDraggableHandle$default($this$ReorderableColumn, Modifier.Companion, false, (Function1) null, (Function1) null, (MutableInteractionSource) null, 15, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, invoke$lambda$0(elevation$delegate), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1580250037, true, new ProviderListScreenKt$ProviderListScreen$3$2$1$2$1$1(function3, instance, mutableState2, modelCount, apiKey, isConfigured, needsReauth), $composer2, 54), $composer2, 12583296, 90);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endMovableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            private static final float invoke$lambda$0(State<Dp> state) {
                Object thisObj$iv = state.getValue();
                return ((Dp) thisObj$iv).unbox-impl();
            }
        }, $composer, 54), $composer, 1572864, 60);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(ProviderRepository $providerRepository, MutableState $localOrder$delegate, int fromIndex, int toIndex) {
        List $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u244 = CollectionsKt.toMutableList(invoke$lambda$2($localOrder$delegate));
        $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u244.add(toIndex, $this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u244.remove(fromIndex));
        $localOrder$delegate.setValue($this$invoke_u24lambda_u247_u24lambda_u246_u24lambda_u244);
        Iterable $this$map$iv = invoke$lambda$2($localOrder$delegate);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it = (ProviderInstance) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        $providerRepository.reorderInstances((List) destination$iv$iv);
        return Unit.INSTANCE;
    }
}
