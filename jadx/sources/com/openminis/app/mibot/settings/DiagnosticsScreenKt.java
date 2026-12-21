package com.openminis.app.mibot.settings;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BarChartKt;
import androidx.compose.material.icons.outlined.BugReportKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.HubKt;
import androidx.compose.material.icons.outlined.StorageKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aa\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"DiagnosticsScreen", UsageReportBuilder.UNKNOWN_MODEL, "onBack", "Lkotlin/Function0;", "onLogs", "onUsage", "onStorage", "onGateway", "onReportBug", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
public final class DiagnosticsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DiagnosticsScreen$lambda$0(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i, Composer composer, int i2) {
        DiagnosticsScreen(function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DiagnosticsScreen(final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function0<Unit> function5, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onLogs");
        Intrinsics.checkNotNullParameter(function2, "onUsage");
        Intrinsics.checkNotNullParameter(function3, "onStorage");
        Intrinsics.checkNotNullParameter(function4, "onGateway");
        Intrinsics.checkNotNullParameter(function5, "onReportBug");
        Composer $composer3 = $composer.startRestartGroup(1221320534);
        ComposerKt.sourceInformation($composer3, "C(DiagnosticsScreen)P(!1,2,5,4)35@1357L22,35@1398L1488,35@1335L1551:DiagnosticsScreen.kt#3ndvb8");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer3.changedInstance(function5) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1221320534, $dirty2, -1, "com.openminis.app.mibot.settings.DiagnosticsScreen (DiagnosticsScreen.kt:34)");
            }
            $composer2 = $composer3;
            MibotUiKt.MibotScaffold-WH-ejsw(LangKt.t("诊断", "Diagnostics", $composer3, 54), function0, (Function3) null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(1714961527, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.DiagnosticsScreenKt.DiagnosticsScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$MibotScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer4, "C36@1427L17,36@1408L37,37@1454L478,41@1960L29,41@1941L49,42@2009L615,42@1999L625,48@2652L17,48@2633L37,49@2689L191,49@2679L201:DiagnosticsScreen.kt#3ndvb8");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1714961527, $changed2, -1, "com.openminis.app.mibot.settings.DiagnosticsScreen.<anonymous> (DiagnosticsScreen.kt:36)");
                        }
                        MibotUiKt.MibotSectionHeader(LangKt.t("设备", "Device", $composer4, 54), (String) null, (Function0) null, $composer4, 0, 6);
                        MibotUiKt.MibotCard((Modifier) null, (Function0) null, PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(16)), ComposableSingletons$DiagnosticsScreenKt.INSTANCE.m25getLambda1$app_githubDebug(), $composer4, 3456, 3);
                        MibotUiKt.MibotSectionHeader(LangKt.t("测试与记录", "Tests & records", $composer4, 54), (String) null, (Function0) null, $composer4, 0, 6);
                        final Function0<Unit> function6 = function4;
                        final Function0<Unit> function7 = function1;
                        final Function0<Unit> function8 = function2;
                        final Function0<Unit> function9 = function3;
                        MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(-1895745917, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.DiagnosticsScreenKt.DiagnosticsScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$MibotCard, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                                ComposerKt.sourceInformation($composer5, "C43@2032L36,43@2070L45,43@2023L173,44@2218L15,44@2235L34,44@2209L146,45@2377L28,45@2368L127,46@2517L26,46@2508L106:DiagnosticsScreen.kt#3ndvb8");
                                if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1895745917, $changed3, -1, "com.openminis.app.mibot.settings.DiagnosticsScreen.<anonymous>.<anonymous> (DiagnosticsScreen.kt:43)");
                                    }
                                    MibotUiKt.MibotRow-8r3B23s(LangKt.t("AI 网关体检", "Gateway health check", $composer5, 54), LangKt.t("逐个测试服务商账号", "Test every provider account", $composer5, 54), HubKt.getHub(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSlate-0d7_KjU(), function6, true, (Function2) null, false, $composer5, 199680, 192);
                                    MibotUiKt.MibotRow-8r3B23s(LangKt.t("日志", "Logs", $composer5, 54), LangKt.t("应用与代理日志", "App and agent logs", $composer5, 54), DescriptionKt.getDescription(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSteel-0d7_KjU(), function7, true, (Function2) null, false, $composer5, 199680, 192);
                                    MibotUiKt.MibotRow-8r3B23s(LangKt.t("Token 用量", "Token usage", $composer5, 54), (String) null, BarChartKt.getBarChart(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getGreen-0d7_KjU(), function8, true, (Function2) null, false, $composer5, 199728, 192);
                                    MibotUiKt.MibotRow-8r3B23s(LangKt.t("存储占用", "Storage usage", $composer5, 54), (String) null, StorageKt.getStorage(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getAmber-0d7_KjU(), function9, false, (Function2) null, false, $composer5, 3120, 224);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), $composer4, 3072, 7);
                        MibotUiKt.MibotSectionHeader(LangKt.t("上报", "Report", $composer4, 54), (String) null, (Function0) null, $composer4, 0, 6);
                        final Function0<Unit> function10 = function5;
                        MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(1362210978, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.DiagnosticsScreenKt.DiagnosticsScreen.1.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$MibotCard, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                                ComposerKt.sourceInformation($composer5, "C50@2712L29,50@2743L60,50@2703L167:DiagnosticsScreen.kt#3ndvb8");
                                if (($changed3 & 17) == 16 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1362210978, $changed3, -1, "com.openminis.app.mibot.settings.DiagnosticsScreen.<anonymous>.<anonymous> (DiagnosticsScreen.kt:50)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("反馈问题", "Report a problem", $composer5, 54), LangKt.t("在 GitHub 打开已填好信息的问题单", "Opens a pre-filled GitHub issue", $composer5, 54), BugReportKt.getBugReport(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRed-0d7_KjU(), function10, false, (Function2) null, false, $composer5, 3072, 224);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), $composer4, 3072, 7);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, (($dirty2 << 3) & 112) | 196608, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.settings.DiagnosticsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return DiagnosticsScreenKt.DiagnosticsScreen$lambda$0(function0, function1, function2, function3, function4, function5, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
