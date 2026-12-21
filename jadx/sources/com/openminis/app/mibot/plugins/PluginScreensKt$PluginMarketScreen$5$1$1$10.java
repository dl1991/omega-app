package com.openminis.app.mibot.plugins;

import android.content.Context;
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
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.omegabot.core.OmegaControl;
import com.openminis.app.mibot.design.MibotUiKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
final class PluginScreensKt$PluginMarketScreen$5$1$1$10 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ SnapshotStateList<MarketPlugin> $items;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<MarketSort> $sort$delegate;
    final /* synthetic */ MutableState<String> $submitted$delegate;
    final /* synthetic */ MutableIntState $total$delegate;

    PluginScreensKt$PluginMarketScreen$5$1$1$10(SnapshotStateList<MarketPlugin> snapshotStateList, MutableIntState mutableIntState, CoroutineScope coroutineScope, MutableState<MarketSort> mutableState, MutableState<String> mutableState2, Context context, MutableState<Boolean> mutableState3, MutableIntState mutableIntState2, MutableState<String> mutableState4) {
        this.$items = snapshotStateList;
        this.$total$delegate = mutableIntState;
        this.$scope = coroutineScope;
        this.$sort$delegate = mutableState;
        this.$submitted$delegate = mutableState2;
        this.$ctx = context;
        this.$loading$delegate = mutableState3;
        this.$page$delegate = mutableIntState2;
        this.$error$delegate = mutableState4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        String str;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C300@15876L212:PluginScreens.kt#hwx2u1");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-311570490, $changed, -1, "com.openminis.app.mibot.plugins.PluginMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:294)");
            }
            $composer.startReplaceGroup(1625010493);
            ComposerKt.sourceInformation($composer, "295@15512L329");
            if (!this.$items.isEmpty() && this.$items.size() < PluginScreensKt.PluginMarketScreen$lambda$31(this.$total$delegate)) {
                Modifier modifier$iv$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
                final SnapshotStateList<MarketPlugin> snapshotStateList = this.$items;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<MarketSort> mutableState = this.$sort$delegate;
                final MutableState<String> mutableState2 = this.$submitted$delegate;
                final Context context = this.$ctx;
                final MutableState<Boolean> mutableState3 = this.$loading$delegate;
                final MutableIntState mutableIntState = this.$total$delegate;
                final MutableIntState mutableIntState2 = this.$page$delegate;
                final MutableState<String> mutableState4 = this.$error$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1979266981, "C297@15783L35,296@15626L193:PluginScreens.kt#hwx2u1");
                if (PluginScreensKt.PluginMarketScreen$lambda$34(mutableState3)) {
                    str = "加载中…";
                } else {
                    int size = snapshotStateList.size();
                    String str2 = String.format("%,d", Arrays.copyOf(new Object[]{Integer.valueOf(PluginScreensKt.PluginMarketScreen$lambda$31(mutableIntState))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    str = "加载更多（" + size + " / " + str2 + "）";
                }
                boolean z = !PluginScreensKt.PluginMarketScreen$lambda$34(mutableState3);
                $composer.startReplaceGroup(202399520);
                ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changed(mutableState) | $composer.changed(mutableState2) | $composer.changedInstance(context);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginMarketScreen$5$1$1$10$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return PluginScreensKt$PluginMarketScreen$5$1$1$10.invoke$lambda$2$lambda$1$lambda$0(coroutineScope, mutableIntState2, mutableState3, mutableState4, mutableState, mutableState2, snapshotStateList, context, mutableIntState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                r9.endReplaceGroup();
                MibotUiKt.MibotButton(str, (Function0) it$iv, (Modifier) null, z, true, false, (Composer) r9, 24576, 36);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
            $composer.endReplaceGroup();
            MibotUiKt.MibotFootnote("数据来自 SkillHub DSH Plugin 广场，插件为 GitHub 开源项目（许可证见详情）。「手机能用」依据插件的 package.json / requirements.txt / cordis.patch.yml 与 Omega DSH 宿主的实际加载结果；「移动目录」= 收录于 dsh-mobile-plugin-catalog（CC0）。安装只下载代码到本机插件目录。", $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, MutableIntState $page$delegate, MutableState $loading$delegate, MutableState $error$delegate, MutableState $sort$delegate, MutableState $submitted$delegate, SnapshotStateList $items, Context $ctx, MutableIntState $total$delegate) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new PluginScreensKt$PluginMarketScreen$5$1$1$10$1$1$1$1($page$delegate, $loading$delegate, $error$delegate, $sort$delegate, $submitted$delegate, $items, $ctx, $total$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
