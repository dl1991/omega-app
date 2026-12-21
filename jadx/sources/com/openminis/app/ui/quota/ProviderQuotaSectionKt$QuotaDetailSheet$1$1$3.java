package com.openminis.app.ui.quota;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.quota.QuotaConsoleLink;
import com.openminis.app.quota.QuotaInstanceDescriptor;
import com.openminis.app.quota.QuotaInstanceDisplay;
import com.openminis.app.quota.QuotaState;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderQuotaSection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3 implements Function3<BoxScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $blockedMessage$delegate;
    final /* synthetic */ MutableState<String> $consoleUrl$delegate;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ State<QuotaState> $st$delegate;

    ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3(ProviderInstance providerInstance, State<QuotaState> state, MutableState<String> mutableState, MutableState<String> mutableState2) {
        this.$instance = providerInstance;
        this.$st$delegate = state;
        this.$consoleUrl$delegate = mutableState;
        this.$blockedMessage$delegate = mutableState2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
        invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(BoxScope $this$PullToRefreshBox, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter($this$PullToRefreshBox, "$this$PullToRefreshBox");
        ComposerKt.sourceInformation($composer, "C388@17049L21,388@17003L716:ProviderQuotaSection.kt#flmudw");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(328359798, $changed, -1, "com.openminis.app.ui.quota.QuotaDetailSheet.<anonymous>.<anonymous>.<anonymous> (ProviderQuotaSection.kt:388)");
        }
        Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24), 7, (Object) null);
        ProviderInstance providerInstance = this.$instance;
        State<QuotaState> state = this.$st$delegate;
        final MutableState<String> mutableState = this.$consoleUrl$delegate;
        MutableState<String> mutableState2 = this.$blockedMessage$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv = (0 << 3) & 112;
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
        int i2 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 1430051505, "C:ProviderQuotaSection.kt#flmudw");
        $composer.startReplaceGroup(461772690);
        ComposerKt.sourceInformation($composer, "396@17660L19,396@17602L77");
        if (providerInstance != null) {
            QuotaInstanceDescriptor descriptor = QuotaStore.INSTANCE.descriptor(providerInstance);
            QuotaInstanceDisplay display = ProviderQuotaSectionKt.QuotaDetailSheet$lambda$36(state).display(descriptor);
            String linkUrl = QuotaConsoleLink.INSTANCE.url(descriptor);
            $composer.startReplaceGroup(461780409);
            ComposerKt.sourceInformation($composer, "394@17484L67,394@17465L86");
            if (!(display instanceof QuotaInstanceDisplay.Pools) && linkUrl != null) {
                ProviderQuotaSectionKt.SheetSection(null, ComposableLambdaKt.rememberComposableLambda(36972710, true, new ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3$1$1(linkUrl, mutableState), $composer, 54), $composer, 54);
            }
            $composer.endReplaceGroup();
            QuotaState quotaStateQuotaDetailSheet$lambda$36 = ProviderQuotaSectionKt.QuotaDetailSheet$lambda$36(state);
            String strQuotaDetailSheet$lambda$39 = ProviderQuotaSectionKt.QuotaDetailSheet$lambda$39(mutableState2);
            $composer.startReplaceGroup(461789439);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ProviderQuotaSectionKt.SheetBody(quotaStateQuotaDetailSheet$lambda$36, display, providerInstance, strQuotaDetailSheet$lambda$39, linkUrl, (Function1) it$iv, $composer, 196608);
        }
        r15.endReplaceGroup();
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $consoleUrl$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $consoleUrl$delegate.setValue(it);
        return Unit.INSTANCE;
    }
}
