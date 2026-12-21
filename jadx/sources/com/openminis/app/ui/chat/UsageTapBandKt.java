package com.openminis.app.ui.chat;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UsageTapBand.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0002\u0010\u0012\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004¨\u0006\u0013"}, d2 = {"LocalUsageTapBandRow", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/ui/chat/UsageTapBandRow;", "getLocalUsageTapBandRow", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalUsageTapBandRegistry", "Lcom/openminis/app/ui/chat/UsageTapBandRegistry;", "getLocalUsageTapBandRegistry", "UsageTapBandRowScope", "", "messageId", "", "inFinalTextBlock", "", "isLastRow", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class UsageTapBandKt {
    private static final ProvidableCompositionLocal<UsageTapBandRow> LocalUsageTapBandRow = CompositionLocalKt.compositionLocalOf$default((SnapshotMutationPolicy) null, new Function0() { // from class: com.openminis.app.ui.chat.UsageTapBandKt$$ExternalSyntheticLambda2
        public final Object invoke() {
            return UsageTapBandKt.LocalUsageTapBandRow$lambda$0();
        }
    }, 1, (Object) null);
    private static final ProvidableCompositionLocal<UsageTapBandRegistry> LocalUsageTapBandRegistry = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.openminis.app.ui.chat.UsageTapBandKt$$ExternalSyntheticLambda3
        public final Object invoke() {
            return UsageTapBandKt.LocalUsageTapBandRegistry$lambda$1();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageTapBandRowScope$lambda$7(String str, boolean z, boolean z2, Function2 function2, int i, Composer composer, int i2) {
        UsageTapBandRowScope(str, z, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageTapBandRow LocalUsageTapBandRow$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<UsageTapBandRow> getLocalUsageTapBandRow() {
        return LocalUsageTapBandRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageTapBandRegistry LocalUsageTapBandRegistry$lambda$1() {
        return null;
    }

    public static final ProvidableCompositionLocal<UsageTapBandRegistry> getLocalUsageTapBandRegistry() {
        return LocalUsageTapBandRegistry;
    }

    public static final void UsageTapBandRowScope(final String messageId, final boolean inFinalTextBlock, final boolean isLastRow, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer3 = $composer.startRestartGroup(-1510928586);
        ComposerKt.sourceInformation($composer3, "C(UsageTapBandRowScope)P(3,1,2)179@9268L7,183@9479L88,185@9631L47,186@9743L320,186@9683L380,200@10258L88,200@10210L136:UsageTapBand.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(messageId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(inFinalTextBlock) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(isLastRow) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1510928586, $dirty2, -1, "com.openminis.app.ui.chat.UsageTapBandRowScope (UsageTapBand.kt:178)");
            }
            CompositionLocal this_$iv = LocalUsageTapBandRegistry;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final UsageTapBandRegistry registry = (UsageTapBandRegistry) objConsume;
            boolean inBand = inFinalTextBlock && registry != null;
            final String id = StringsKt.substringBefore$default(messageId, '#', (String) null, 2, (Object) null);
            $composer3.startReplaceGroup(1271768731);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageTapBand.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(inBand) | $composer3.changed(id) | (($dirty2 & 896) == 256);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = inBand ? new UsageTapBandRow(id, isLastRow) : null;
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            UsageTapBandRow row = (UsageTapBandRow) it$iv;
            $composer3.endReplaceGroup();
            final boolean reportsPosition = inBand && isLastRow;
            $composer3.startReplaceGroup(1271773554);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageTapBand.kt#9igjgp");
            Object value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = new LayoutCoordinates[1];
                $composer3.updateRememberedValue(value$iv2);
            }
            final LayoutCoordinates[] holder = (LayoutCoordinates[]) value$iv2;
            $composer3.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(LocalUsageTapBandRow.provides(row), ComposableLambdaKt.rememberComposableLambda(985125878, true, new AnonymousClass1(reportsPosition, registry, holder, id, function2), $composer3, 54), $composer3, ProvidedValue.$stable | 48);
            Boolean boolValueOf = Boolean.valueOf(reportsPosition);
            $composer3.startReplaceGroup(1271793659);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageTapBand.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(reportsPosition) | $composer3.changedInstance(registry) | $composer3.changed(id) | $composer3.changedInstance(holder);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.UsageTapBandKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return UsageTapBandKt.UsageTapBandRowScope$lambda$6$lambda$5(reportsPosition, registry, id, holder, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            EffectsKt.DisposableEffect(registry, id, boolValueOf, (Function1) it$iv2, $composer3, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UsageTapBandKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return UsageTapBandKt.UsageTapBandRowScope$lambda$7(messageId, inFinalTextBlock, isLastRow, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.UsageTapBandKt$UsageTapBandRowScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageTapBand.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $content;
        final /* synthetic */ LayoutCoordinates[] $holder;
        final /* synthetic */ String $id;
        final /* synthetic */ UsageTapBandRegistry $registry;
        final /* synthetic */ boolean $reportsPosition;

        AnonymousClass1(boolean z, UsageTapBandRegistry usageTapBandRegistry, LayoutCoordinates[] layoutCoordinatesArr, String str, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.$reportsPosition = z;
            this.$registry = usageTapBandRegistry;
            this.$holder = layoutCoordinatesArr;
            this.$id = str;
            this.$content = function2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Modifier modifier$iv;
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C187@9753L304:UsageTapBand.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(985125878, $changed, -1, "com.openminis.app.ui.chat.UsageTapBandRowScope.<anonymous> (UsageTapBand.kt:187)");
                }
                $composer.startReplaceGroup(402854525);
                ComposerKt.sourceInformation($composer, "189@9870L102");
                if (this.$reportsPosition && this.$registry != null) {
                    Modifier modifier = Modifier.Companion;
                    $composer.startReplaceGroup(402857224);
                    ComposerKt.sourceInformation($composer, "CC(remember):UsageTapBand.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$holder) | $composer.changedInstance(this.$registry) | $composer.changed(this.$id);
                    final LayoutCoordinates[] layoutCoordinatesArr = this.$holder;
                    final UsageTapBandRegistry usageTapBandRegistry = this.$registry;
                    final String str = this.$id;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UsageTapBandKt$UsageTapBandRowScope$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return UsageTapBandKt.AnonymousClass1.invoke$lambda$1$lambda$0(layoutCoordinatesArr, usageTapBandRegistry, str, (LayoutCoordinates) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    modifier$iv = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) it$iv);
                } else {
                    modifier$iv = Modifier.Companion;
                }
                $composer.endReplaceGroup();
                Function2<Composer, Integer, Unit> function2 = this.$content;
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                Modifier modifier$iv$iv = modifier$iv;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 783090585, "C196@10046L9:UsageTapBand.kt#6dln9g");
                function2.invoke($composer, 0);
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
        public static final Unit invoke$lambda$1$lambda$0(LayoutCoordinates[] $holder, UsageTapBandRegistry $registry, String $id, LayoutCoordinates it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $holder[0] = it;
            $registry.setLastRow($id, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult UsageTapBandRowScope$lambda$6$lambda$5(final boolean $reportsPosition, final UsageTapBandRegistry $registry, final String $id, final LayoutCoordinates[] $holder, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.UsageTapBandKt$UsageTapBandRowScope$lambda$6$lambda$5$$inlined$onDispose$1
            public void dispose() {
                if (!$reportsPosition || $registry == null) {
                    return;
                }
                $registry.clearLastRow($id, $holder[0]);
            }
        };
    }
}
