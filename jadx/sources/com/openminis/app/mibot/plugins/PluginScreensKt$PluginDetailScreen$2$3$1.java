package com.openminis.app.mibot.plugins;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.omegabot.core.OmegaControl;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
final class PluginScreensKt$PluginDetailScreen$2$3$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Conversion $c;
    final /* synthetic */ MutableState<Boolean> $showLog$delegate;

    /* JADX INFO: compiled from: PluginScreens.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConvState.values().length];
            try {
                iArr[ConvState.OK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ConvState.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ConvState.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    PluginScreensKt$PluginDetailScreen$2$3$1(Conversion conversion, MutableState<Boolean> mutableState) {
        this.$c = conversion;
        this.$showLog$delegate = mutableState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        ChipKind chipKind;
        Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
        ComposerKt.sourceInformation($composer, "C748@40590L506,760@41870L8,761@41950L22,760@41780L193,763@42140L11,762@42003L207:PluginScreens.kt#hwx2u1");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(270699499, $changed, -1, "com.openminis.app.mibot.plugins.PluginDetailScreen.<anonymous>.<anonymous>.<anonymous> (PluginScreens.kt:748)");
        }
        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
        Conversion conversion = this.$c;
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        Modifier modifier$iv = Modifier.Companion;
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
        int $changed$iv$iv = (384 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
        int $i$f$Row = $changed$iv$iv << 6;
        int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
        int i2 = ((384 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1858463918, "C749@40664L138,750@40823L28,752@41049L11,751@40872L206:PluginScreens.kt#hwx2u1");
        String zh = conversion.getState().getZh();
        switch (WhenMappings.$EnumSwitchMapping$0[conversion.getState().ordinal()]) {
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                chipKind = ChipKind.OK;
                break;
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                chipKind = ChipKind.WARN;
                break;
            case 3:
                chipKind = ChipKind.ERR;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        MibotUiKt.StatusChip(zh, chipKind, $composer, 0);
        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
        String str = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(conversion.getAt()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        String it = this.$c.getReason();
        $composer.startReplaceGroup(-1447893216);
        ComposerKt.sourceInformation($composer, "*754@41198L11,754@41129L132");
        if (it != null) {
            TextKt.Text--4IGK_g("原因：" + it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 0, 131056);
            Unit unit = Unit.INSTANCE;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1447887849);
        ComposerKt.sourceInformation($composer, "757@41504L11,756@41330L237,*758@41714L11,758@41608L135");
        if (!this.$c.getMissing().isEmpty()) {
            TextKt.Text--4IGK_g(this.$c.getState() == ConvState.FAIL ? "同时存在的限制：" : "缺失 / 降级的功能：", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199728, 0, 131024);
            Iterable $this$forEach$iv = this.$c.getMissing();
            for (Object element$iv : $this$forEach$iv) {
                TextKt.Text--4IGK_g("· " + ((String) element$iv), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getSecondary-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 6, 130034);
            }
        }
        $composer.endReplaceGroup();
        String str2 = PluginScreensKt.PluginDetailScreen$lambda$171(this.$showLog$delegate) ? "收起日志" : "查看日志";
        long j = MibotType.INSTANCE.getSecondary-XSAIIZE();
        long j2 = MibotTokens.INSTANCE.accent-WaAFU9c($composer, 6);
        Modifier modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
        $composer.startReplaceGroup(-1447866870);
        ComposerKt.sourceInformation($composer, "CC(remember):PluginScreens.kt#9igjgp");
        final MutableState<Boolean> mutableState = this.$showLog$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.mibot.plugins.PluginScreensKt$PluginDetailScreen$2$3$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return PluginScreensKt$PluginDetailScreen$2$3$1.invoke$lambda$4$lambda$3(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        TextKt.Text--4IGK_g(str2, ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), j2, j, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131056);
        if (PluginScreensKt.PluginDetailScreen$lambda$171(this.$showLog$delegate)) {
            TextKt.Text--4IGK_g(StringsKt.takeLast(this.$c.getLog(), 4000), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(6), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MibotType.INSTANCE.getCaption-XSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.getSecondaryLine-XSAIIZE(), 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3120, 6, 130032);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(MutableState $showLog$delegate) {
        PluginScreensKt.PluginDetailScreen$lambda$172($showLog$delegate, !PluginScreensKt.PluginDetailScreen$lambda$171($showLog$delegate));
        return Unit.INSTANCE;
    }
}
