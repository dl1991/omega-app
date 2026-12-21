package com.openminis.app.mibot.groups;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotUiKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupChatsPage.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class GroupChatsPageKt$GroupChatsPage$3$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ List<SubAgentDefinition> $roster;
    final /* synthetic */ MutableIntState $rosterGen$delegate;
    final /* synthetic */ MutableState<Boolean> $showNew$delegate;

    GroupChatsPageKt$GroupChatsPage$3$1$1(List<SubAgentDefinition> list, MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
        this.$roster = list;
        this.$rosterGen$delegate = mutableIntState;
        this.$showNew$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C95@4627L348,103@5023L115,103@5009L130:GroupChatsPage.kt#2girbn");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1106555300, $changed, -1, "com.openminis.app.mibot.groups.GroupChatsPage.<anonymous>.<anonymous>.<anonymous> (GroupChatsPage.kt:95)");
        }
        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8));
        List<SubAgentDefinition> list = this.$roster;
        final MutableIntState mutableIntState = this.$rosterGen$delegate;
        final MutableState<Boolean> mutableState = this.$showNew$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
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
        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        int i2 = ((6 >> 6) & 112) | 6;
        RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, -660664855, "C97@4752L27,98@4811L31,96@4719L242:GroupChatsPage.kt#2girbn");
        String strT = LangKt.t("新建群聊", "New group chat", $composer, 54);
        boolean z = list.size() >= 2;
        Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
        $composer.startReplaceGroup(-436951033);
        ComposerKt.sourceInformation($composer, "CC(remember):GroupChatsPage.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.mibot.groups.GroupChatsPageKt$GroupChatsPage$3$1$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return GroupChatsPageKt$GroupChatsPage$3$1$1.invoke$lambda$2$lambda$1$lambda$0(mutableIntState, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MibotUiKt.MibotButton(strT, (Function0) it$iv, modifierWeight$default, z, false, false, $composer, 48, 48);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (this.$roster.size() < 2) {
            MibotUiKt.MibotFootnote(LangKt.t("至少需要 2 个 Bot 才能建群，可以在 设置 › Bots 里新建。", "You need at least 2 bots for a group — create them in Settings › Bots.", $composer, 54), $composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableIntState $rosterGen$delegate, MutableState $showNew$delegate) {
        $rosterGen$delegate.setIntValue(GroupChatsPageKt.GroupChatsPage$lambda$11($rosterGen$delegate) + 1);
        GroupChatsPageKt.GroupChatsPage$lambda$9($showNew$delegate, true);
        return Unit.INSTANCE;
    }
}
