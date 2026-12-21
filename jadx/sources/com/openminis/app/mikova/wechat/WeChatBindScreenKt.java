package com.openminis.app.mikova.wechat;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineGlyph;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: WeChatBindScreen.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a%\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\f\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"WeChatBindScreen", "", "onBack", "Lkotlin/Function0;", "onOpenPermissions", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PermLine", "glyph", "Lcom/openminis/app/mibot/design/LineGlyph;", ChatSearchUnits.TITLE, "", "subtitle", "(Lcom/openminis/app/mibot/design/LineGlyph;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "isA11yEnabled", "", "ctx", "Landroid/content/Context;", "app_githubDebug", "enabled", "newContact"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WeChatBindScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PermLine$lambda$19(LineGlyph lineGlyph, String str, String str2, int i, Composer composer, int i2) {
        PermLine(lineGlyph, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeChatBindScreen$lambda$16(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        WeChatBindScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WeChatBindScreen(final Function0<Unit> onBack, final Function0<Unit> onOpenPermissions, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenPermissions, "onOpenPermissions");
        Composer $composer2 = $composer.startRestartGroup(-1883592849);
        ComposerKt.sourceInformation($composer2, "C(WeChatBindScreen)59@2375L7,60@2399L29,61@2448L42,62@2511L75,63@2609L31,64@2656L36,66@2744L92,68@2865L193,68@2842L216,76@3086L26,76@3131L6981,76@3064L7048:WeChatBindScreen.kt#iz6lzn");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onOpenPermissions) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1883592849, $dirty2, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen (WeChatBindScreen.kt:58)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(818246983);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new WeChatPrefs(ctx);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final WeChatPrefs prefs = (WeChatPrefs) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(818248564);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs.getEnabled()), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState enabled$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(818250613);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                SnapshotStateList $this$WeChatBindScreen_u24lambda_u245_u24lambda_u244 = SnapshotStateKt.mutableStateListOf();
                $this$WeChatBindScreen_u24lambda_u245_u24lambda_u244.addAll(prefs.getWhitelist());
                $composer2.updateRememberedValue($this$WeChatBindScreen_u24lambda_u245_u24lambda_u244);
                it$iv3 = $this$WeChatBindScreen_u24lambda_u245_u24lambda_u244;
            }
            final SnapshotStateList whitelist = (SnapshotStateList) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(818253705);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            final MutableState newContact$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(818255214);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(ctx);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = Boolean.valueOf(isA11yEnabled(ctx));
                $composer2.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            final boolean a11y = ((Boolean) it$iv5).booleanValue();
            $composer2.endReplaceGroup();
            final WeChatBridgeService bridge = WeChatBridgeService.INSTANCE;
            $composer2.startReplaceGroup(818258086);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                SnapshotStateList $this$WeChatBindScreen_u24lambda_u2411_u24lambda_u2410 = SnapshotStateKt.mutableStateListOf();
                $this$WeChatBindScreen_u24lambda_u2411_u24lambda_u2410.addAll(CollectionsKt.takeLast(bridge.activityLog(), 6));
                $composer2.updateRememberedValue($this$WeChatBindScreen_u24lambda_u2411_u24lambda_u2410);
                it$iv6 = $this$WeChatBindScreen_u24lambda_u2411_u24lambda_u2410;
            }
            final SnapshotStateList log = (SnapshotStateList) it$iv6;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(818262059);
            ComposerKt.sourceInformation($composer2, "CC(remember):WeChatBindScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(bridge);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WeChatBindScreenKt.WeChatBindScreen$lambda$15$lambda$14(bridge, log, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv7, $composer2, 6);
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("微信接入", "WeChat bridge", $composer2, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1319301358, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt.WeChatBindScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope MibotScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer3, "C79@3229L24,79@3210L44,80@3273L1617,80@3263L1627,113@4985L36,113@4966L56,114@5041L2772,114@5031L2782,174@7908L29,174@7889L49,175@7947L810,187@8854L19,187@8835L39,188@8883L417,198@9397L28,198@9378L48,199@9519L587,199@9435L671:WeChatBindScreen.kt#iz6lzn");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1319301358, $changed2, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen.<anonymous> (WeChatBindScreen.kt:79)");
                        }
                        MibotUiKt.MibotSectionHeader(LangKt.t("绑定状态", "Bind status", $composer3, 54), null, null, $composer3, 0, 6);
                        final boolean z = a11y;
                        final Function0<Unit> function0 = onOpenPermissions;
                        final MutableState<Boolean> mutableState = enabled$delegate;
                        final WeChatPrefs weChatPrefs = prefs;
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(1795572587, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt.WeChatBindScreen.2.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope MibotCard, Composer $composer4, int $changed3) {
                                String strT;
                                String strT2;
                                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                                ComposerKt.sourceInformation($composer4, "C82@3321L27,87@3722L148,81@3287L634,93@3968L27,92@3934L518,102@4499L32,103@4560L88,106@4767L98,101@4465L415:WeChatBindScreen.kt#iz6lzn");
                                if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1795572587, $changed3, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen.<anonymous>.<anonymous> (WeChatBindScreen.kt:81)");
                                    }
                                    String strT3 = LangKt.t("微信通道", "WeChat channel", $composer4, 54);
                                    if (WeChatBindScreenKt.WeChatBindScreen$lambda$2(mutableState)) {
                                        $composer4.startReplaceGroup(808300767);
                                        ComposerKt.sourceInformation($composer4, "83@3390L87");
                                        strT = LangKt.t("已开启 · 接收 com.tencent.mm 通知里的私聊消息", "On · listening to com.tencent.mm notifications", $composer4, 54);
                                        $composer4.endReplaceGroup();
                                    } else {
                                        $composer4.startReplaceGroup(808304227);
                                        ComposerKt.sourceInformation($composer4, "84@3499L59");
                                        strT = LangKt.t("未开启 · 只显示说明，不接收消息", "Off · shows only, does not listen", $composer4, 54);
                                        $composer4.endReplaceGroup();
                                    }
                                    ImageVector outline = LineIcons.INSTANCE.getMessageCircle().getOutline();
                                    long jM9803getGreen0d7_KjU = WeChatBindScreenKt.WeChatBindScreen$lambda$2(mutableState) ? MibotTokens.INSTANCE.m9803getGreen0d7_KjU() : MibotTokens.INSTANCE.m9812getSlate0d7_KjU();
                                    final MutableState<Boolean> mutableState2 = mutableState;
                                    MibotUiKt.m9841MibotRow8r3B23s(strT3, strT, outline, jM9803getGreen0d7_KjU, null, true, ComposableLambdaKt.rememberComposableLambda(219493993, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt.WeChatBindScreen.2.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer5, int $changed4) {
                                            String str;
                                            String str2;
                                            ComposerKt.sourceInformation($composer5, "C88@3744L108:WeChatBindScreen.kt#iz6lzn");
                                            if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(219493993, $changed4, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen.<anonymous>.<anonymous>.<anonymous> (WeChatBindScreen.kt:88)");
                                                }
                                                if (WeChatBindScreenKt.WeChatBindScreen$lambda$2(mutableState2)) {
                                                    $composer5.startReplaceGroup(581449173);
                                                    ComposerKt.sourceInformation($composer5, "88@3768L14");
                                                    str = "已开启";
                                                    str2 = "On";
                                                } else {
                                                    $composer5.startReplaceGroup(581449814);
                                                    ComposerKt.sourceInformation($composer5, "88@3788L15");
                                                    str = "已关闭";
                                                    str2 = "Off";
                                                }
                                                String strT4 = LangKt.t(str, str2, $composer5, 54);
                                                $composer5.endReplaceGroup();
                                                MibotUiKt.StatusChip(strT4, WeChatBindScreenKt.WeChatBindScreen$lambda$2(mutableState2) ? ChipKind.OK : ChipKind.NEUTRAL, $composer5, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer5.skipToGroupEnd();
                                        }
                                    }, $composer4, 54), false, $composer4, 1769472, 144);
                                    String strT4 = LangKt.t("无障碍管道", "a11y pipeline", $composer4, 54);
                                    if (z) {
                                        $composer4.startReplaceGroup(808321388);
                                        ComposerKt.sourceInformation($composer4, "94@4034L100");
                                        strT2 = LangKt.t("ScreenAccessibility 已连接 · 通知事件可订阅", "ScreenAccessibility connected · notifications subscribable", $composer4, 54);
                                        $composer4.endReplaceGroup();
                                    } else {
                                        $composer4.startReplaceGroup(808325261);
                                        ComposerKt.sourceInformation($composer4, "95@4156L69");
                                        strT2 = LangKt.t("未连接 · 收不到微信消息（去开启）", "Not connected · cannot see WeChat messages", $composer4, 54);
                                        $composer4.endReplaceGroup();
                                    }
                                    MibotUiKt.m9841MibotRow8r3B23s(strT4, strT2, LineIcons.INSTANCE.getAccessibility().getOutline(), z ? MibotTokens.INSTANCE.m9803getGreen0d7_KjU() : MibotTokens.INSTANCE.m9816getWarn0d7_KjU(), function0, true, null, false, $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 192);
                                    MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("接收并派单", "Receive & dispatch", $composer4, 54), LangKt.t("总开关：新消息 → 任务解析 → TaskRunQueue", "Master switch: message → task parse → TaskRunQueue", $composer4, 54), LineIcons.INSTANCE.getBell().getOutline(), MibotTokens.INSTANCE.m9800getBrick0d7_KjU(), null, false, ComposableLambdaKt.rememberComposableLambda(1533592177, true, new C02092(weChatPrefs, mutableState), $composer4, 54), false, $composer4, 1575936, 176);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }

                            /* JADX INFO: renamed from: com.openminis.app.mikova.wechat.WeChatBindScreenKt$WeChatBindScreen$2$1$2, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: WeChatBindScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class C02092 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Boolean> $enabled$delegate;
                                final /* synthetic */ WeChatPrefs $prefs;

                                C02092(WeChatPrefs weChatPrefs, MutableState<Boolean> mutableState) {
                                    this.$prefs = weChatPrefs;
                                    this.$enabled$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(WeChatPrefs $prefs, MutableState $enabled$delegate, boolean it) {
                                    WeChatBindScreenKt.WeChatBindScreen$lambda$3($enabled$delegate, it);
                                    $prefs.setEnabled(it);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer, int $changed) {
                                    ComposerKt.sourceInformation($composer, "C107@4810L36,107@4789L58:WeChatBindScreen.kt#iz6lzn");
                                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1533592177, $changed, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen.<anonymous>.<anonymous>.<anonymous> (WeChatBindScreen.kt:107)");
                                        }
                                        boolean zWeChatBindScreen$lambda$2 = WeChatBindScreenKt.WeChatBindScreen$lambda$2(this.$enabled$delegate);
                                        $composer.startReplaceGroup(581482539);
                                        ComposerKt.sourceInformation($composer, "CC(remember):WeChatBindScreen.kt#9igjgp");
                                        boolean invalid$iv = $composer.changedInstance(this.$prefs);
                                        final WeChatPrefs weChatPrefs = this.$prefs;
                                        final MutableState<Boolean> mutableState = this.$enabled$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                            Object value$iv = new Function1() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$WeChatBindScreen$2$1$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return WeChatBindScreenKt.AnonymousClass2.AnonymousClass1.C02092.invoke$lambda$1$lambda$0(weChatPrefs, mutableState, ((Boolean) obj).booleanValue());
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        $composer.endReplaceGroup();
                                        MibotControlsKt.MibotSwitch(zWeChatBindScreen$lambda$2, (Function1) it$iv, false, $composer, 0, 4);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer.skipToGroupEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 3072, 7);
                        MibotUiKt.MibotSectionHeader(LangKt.t("白名单联系人", "Allow-listed contacts", $composer3, 54), null, null, $composer3, 0, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1102801310, true, new C02102(whitelist, prefs, newContact$delegate), $composer3, 54), $composer3, 3072, 7);
                        MibotUiKt.MibotSectionHeader(LangKt.t("任务权限", "Task permissions", $composer3, 54), null, null, $composer3, 0, 6);
                        MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(MibotSpace.INSTANCE.m9788getMD9Ej5fM()), ComposableSingletons$WeChatBindScreenKt.INSTANCE.m10104getLambda1$app_githubDebug(), $composer3, 3456, 3);
                        MibotUiKt.MibotSectionHeader(LangKt.t("付款", "Payments", $composer3, 54), null, null, $composer3, 0, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableSingletons$WeChatBindScreenKt.INSTANCE.m10105getLambda2$app_githubDebug(), $composer3, 3072, 7);
                        MibotUiKt.MibotSectionHeader(LangKt.t("最近活动", "Recent activity", $composer3, 54), null, null, $composer3, 0, 6);
                        PaddingValues paddingValuesM828PaddingValues0680j_4 = PaddingKt.m828PaddingValues0680j_4(MibotSpace.INSTANCE.m9788getMD9Ej5fM());
                        final SnapshotStateList<String> snapshotStateList = log;
                        MibotUiKt.MibotCard(null, null, paddingValuesM828PaddingValues0680j_4, ComposableLambdaKt.rememberComposableLambda(1080577061, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt.WeChatBindScreen.2.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope MibotCard, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                                ComposerKt.sourceInformation($composer4, "C:WeChatBindScreen.kt#iz6lzn");
                                if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1080577061, $changed3, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen.<anonymous>.<anonymous> (WeChatBindScreen.kt:200)");
                                    }
                                    if (snapshotStateList.isEmpty()) {
                                        $composer4.startReplaceGroup(-706362364);
                                        ComposerKt.sourceInformation($composer4, "201@9575L106,202@9755L11,201@9570L214");
                                        TextKt.m3225Text4IGK_g(LangKt.t("暂无活动 · 开启开关后，微信新消息会出现在这里", "No activity yet · turn the switch on and WeChat messages will appear here", $composer4, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 0, 131058);
                                        $composer4.endReplaceGroup();
                                    } else {
                                        Composer composer = $composer4;
                                        composer.startReplaceGroup(-706110954);
                                        ComposerKt.sourceInformation(composer, "*206@9989L11,205@9864L200");
                                        Iterable $this$forEach$iv = snapshotStateList;
                                        for (Object element$iv : $this$forEach$iv) {
                                            String line = (String) element$iv;
                                            TextKt.m3225Text4IGK_g(line, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(1), 1, null), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3120, 6, 130032);
                                            composer = $composer4;
                                        }
                                        $composer4.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 3456, 3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.mikova.wechat.WeChatBindScreenKt$WeChatBindScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: WeChatBindScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02102 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $newContact$delegate;
                    final /* synthetic */ WeChatPrefs $prefs;
                    final /* synthetic */ SnapshotStateList<String> $whitelist;

                    C02102(SnapshotStateList<String> snapshotStateList, WeChatPrefs weChatPrefs, MutableState<String> mutableState) {
                        this.$whitelist = snapshotStateList;
                        this.$prefs = weChatPrefs;
                        this.$newContact$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        int i;
                        boolean z;
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C149@6917L37,152@7047L19,153@7092L25,154@7149L51,150@6967L248,156@7228L37,158@7314L32,159@7374L301,157@7278L525:WeChatBindScreen.kt#iz6lzn");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1102801310, $changed, -1, "com.openminis.app.mikova.wechat.WeChatBindScreen.<anonymous>.<anonymous> (WeChatBindScreen.kt:115)");
                        }
                        if (this.$whitelist.isEmpty()) {
                            $composer.startReplaceGroup(-710781631);
                            ComposerKt.sourceInformation($composer, "116@5098L761");
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM(), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i3 = ((390 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 846535525, "C117@5310L11,117@5242L97,118@5360L36,119@5417L424:WeChatBindScreen.kt#iz6lzn");
                            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getUsers(), null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer, 384, 50);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer, 6);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier$iv2 = Modifier.INSTANCE;
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function1 = constructor2;
                                $composer.createNode(function1);
                            } else {
                                function1 = constructor2;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i5 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 907789804, "C120@5455L32,121@5566L11,120@5450L138,122@5618L90,123@5790L11,122@5613L206:WeChatBindScreen.kt#iz6lzn");
                            TextKt.m3225Text4IGK_g(LangKt.t("未设置白名单", "No allow-list yet", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            TextKt.m3225Text4IGK_g(LangKt.t("空 = 接收所有联系人的消息（仍受总开关控制）", "Empty = accept everyone (still gated by the master switch)", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endReplaceGroup();
                            i = 6;
                            z = false;
                        } else {
                            int i6 = 6;
                            $composer.startReplaceGroup(-709981831);
                            ComposerKt.sourceInformation($composer, "*130@6034L74,134@6294L555,128@5948L924");
                            Iterable $this$forEach$iv = this.$whitelist;
                            WeChatPrefs weChatPrefs = this.$prefs;
                            SnapshotStateList<String> snapshotStateList = this.$whitelist;
                            for (Object element$iv : $this$forEach$iv) {
                                String contact = (String) element$iv;
                                MibotUiKt.m9841MibotRow8r3B23s(contact, LangKt.t("白名单 · 该联系人消息会被解析派单", "Allow-listed · messages are parsed & dispatched", $composer, 54), LineIcons.INSTANCE.getUser().getOutline(), MibotTokens.INSTANCE.m9815getTeal0d7_KjU(), null, true, ComposableLambdaKt.rememberComposableLambda(-1949070672, true, new WeChatBindScreenKt$WeChatBindScreen$2$2$2$1(contact, weChatPrefs, snapshotStateList), $composer, 54), false, $composer, 1772544, 144);
                                i6 = i6;
                                weChatPrefs = weChatPrefs;
                                snapshotStateList = snapshotStateList;
                            }
                            i = i6;
                            z = false;
                            $composer.endReplaceGroup();
                        }
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer, i);
                        String strWeChatBindScreen$lambda$7 = WeChatBindScreenKt.WeChatBindScreen$lambda$7(this.$newContact$delegate);
                        $composer.startReplaceGroup(808417723);
                        ComposerKt.sourceInformation($composer, "CC(remember):WeChatBindScreen.kt#9igjgp");
                        final MutableState<String> mutableState = this.$newContact$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$WeChatBindScreen$2$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WeChatBindScreenKt.AnonymousClass2.C02102.invoke$lambda$4$lambda$3(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MibotControlsKt.m9766GlassFieldllUQ5bY(strWeChatBindScreen$lambda$7, (Function1) it$iv, LangKt.t("添加联系人", "Add contact", $composer, 54), null, LangKt.t("输入联系人备注名，如「张三」", "Contact name, e.g. Zhang San", $composer, 54), false, false, 0, 0, null, $composer, 48, 1000);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer, i);
                        String strT = LangKt.t("添加到白名单", "Add to allow-list", $composer, 54);
                        $composer.startReplaceGroup(808428469);
                        ComposerKt.sourceInformation($composer, "CC(remember):WeChatBindScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$prefs);
                        final SnapshotStateList<String> snapshotStateList2 = this.$whitelist;
                        final WeChatPrefs weChatPrefs2 = this.$prefs;
                        final MutableState<String> mutableState2 = this.$newContact$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$WeChatBindScreen$2$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WeChatBindScreenKt.AnonymousClass2.C02102.invoke$lambda$6$lambda$5(snapshotStateList2, weChatPrefs2, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        MibotUiKt.MibotButton(strT, (Function0) it$iv2, null, !StringsKt.isBlank(WeChatBindScreenKt.WeChatBindScreen$lambda$7(this.$newContact$delegate)), true, true, $composer, 221184, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(MutableState $newContact$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        WeChatBindScreenKt.WeChatBindScreen$lambda$8($newContact$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5(SnapshotStateList $whitelist, WeChatPrefs $prefs, MutableState $newContact$delegate) {
                        String name = StringsKt.trim((CharSequence) WeChatBindScreenKt.WeChatBindScreen$lambda$7($newContact$delegate)).toString();
                        if ((name.length() > 0) && !$whitelist.contains(name)) {
                            $whitelist.add(name);
                            $prefs.setWhitelist(CollectionsKt.toSet($whitelist));
                            WeChatBindScreenKt.WeChatBindScreen$lambda$8($newContact$delegate, "");
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WeChatBindScreenKt.WeChatBindScreen$lambda$16(onBack, onOpenPermissions, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WeChatBindScreen$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WeChatBindScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WeChatBindScreen$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WeChatBindScreen$lambda$8(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult WeChatBindScreen$lambda$15$lambda$14(final WeChatBridgeService $bridge, final SnapshotStateList $log, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        $bridge.setLogListener(new Function1() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WeChatBindScreenKt.WeChatBindScreen$lambda$15$lambda$14$lambda$12($log, (String) obj);
            }
        });
        return new DisposableEffectResult() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$WeChatBindScreen$lambda$15$lambda$14$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $bridge.setLogListener(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeChatBindScreen$lambda$15$lambda$14$lambda$12(SnapshotStateList $log, String line) throws Throwable {
        Intrinsics.checkNotNullParameter(line, "line");
        $log.add(0, line);
        if ($log.size() > 6) {
            $log.remove($log.size() - 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x025d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0269  */
    /* JADX WARN: Code duplicated, block: B:53:0x026f  */
    /* JADX WARN: Code duplicated, block: B:64:0x03d8  */
    public static final void PermLine(final LineGlyph glyph, String title, String subtitle, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer2;
        final String str;
        final String str2;
        Composer $composer3 = $composer.startRestartGroup(82035928);
        ComposerKt.sourceInformation($composer3, "C(PermLine)P(!1,2)215@10237L521:WeChatBindScreen.kt#iz6lzn");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(glyph) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(subtitle) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82035928, $dirty2, -1, "com.openminis.app.mikova.wechat.PermLine (WeChatBindScreen.kt:214)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, MibotSpace.INSTANCE.m9790getSD9Ej5fM(), 1, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i2 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -259512742, "C216@10415L11,216@10357L87,217@10453L36,218@10498L254:WeChatBindScreen.kt#iz6lzn");
                MibotIconsKt.m9782Glyph1WOgKVk(glyph, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, ($dirty2 & 14) | 384, 50);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -2131828697, "C219@10611L11,219@10519L114,220@10713L11,220@10646L96:WeChatBindScreen.kt#iz6lzn");
                long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                FontWeight medium = MibotType.INSTANCE.getMedium();
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int $changed$iv$iv$iv3 = MaterialTheme.$stable;
                $composer2 = $composer3;
                str = subtitle;
                str2 = title;
                TextKt.m3225Text4IGK_g(title, (Modifier) null, materialTheme.getColorScheme($composer3, $changed$iv$iv$iv3).getOnSurface(), jM9824getBodyXSAIIZE, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 199680, 0, 131026);
                TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i6 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -259512742, "C216@10415L11,216@10357L87,217@10453L36,218@10498L254:WeChatBindScreen.kt#iz6lzn");
            MibotIconsKt.m9782Glyph1WOgKVk(glyph, null, MibotIcon.INSTANCE.m9774getDenseD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer3, ($dirty2 & 14) | 384, 50);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer3, 6);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2131828697, "C219@10611L11,219@10519L114,220@10713L11,220@10646L96:WeChatBindScreen.kt#iz6lzn");
            long jM9824getBodyXSAIIZE2 = MibotType.INSTANCE.m9824getBodyXSAIIZE();
            FontWeight medium2 = MibotType.INSTANCE.getMedium();
            MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
            int $changed$iv$iv$iv5 = MaterialTheme.$stable;
            $composer2 = $composer3;
            str = subtitle;
            str2 = title;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, materialTheme2.getColorScheme($composer3, $changed$iv$iv$iv5).getOnSurface(), jM9824getBodyXSAIIZE2, (FontStyle) null, medium2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 199680, 0, 131026);
            TextKt.m3225Text4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 6) & 14) | 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            str2 = title;
            str = subtitle;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.wechat.WeChatBindScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WeChatBindScreenKt.PermLine$lambda$19(glyph, str2, str, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean isA11yEnabled(Context ctx) {
        Object objM13175constructorimpl;
        String it;
        try {
            Result.Companion companion = Result.INSTANCE;
            String flat = Settings.Secure.getString(ctx.getContentResolver(), "enabled_accessibility_services");
            if (flat == null) {
                flat = "";
            }
            boolean z = true;
            Iterable $this$any$iv = StringsKt.split$default((CharSequence) flat, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it2 = $this$any$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    it = (String) element$iv;
                } while (!StringsKt.equals(it, MinisAccessibilityService.INSTANCE.getSERVICE_ID(), true));
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }
}
