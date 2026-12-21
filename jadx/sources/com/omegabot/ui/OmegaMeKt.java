package com.omegabot.ui;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.omegabot.core.OmegaEngine;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OmegaMe.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"OmegaMeTab", "", "nav", "Landroidx/navigation/NavController;", "navBarHeight", "Landroidx/compose/ui/unit/Dp;", "OmegaMeTab-ziNgDLE", "(Landroidx/navigation/NavController;FLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "engine", "Lcom/omegabot/core/OmegaEngine$Snapshot;", "soul", "Lcom/openminis/app/agent/SoulMetadata;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaMeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMeTab_ziNgDLE$lambda$10(NavController navController, float f, int i, Composer composer, int i2) {
        m206OmegaMeTabziNgDLE(navController, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: OmegaMeTab-ziNgDLE, reason: not valid java name */
    public static final void m206OmegaMeTabziNgDLE(final NavController nav, final float navBarHeight, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Composer $composer3 = $composer.startRestartGroup(163387093);
        ComposerKt.sourceInformation($composer3, "C(OmegaMeTab)P(!,1:c#ui.unit.Dp)53@2535L7,54@2579L16,55@2661L16,57@2792L40,58@2866L14,58@2881L17,62@3143L46,108@7054L4439,104@6739L4754:OmegaMe.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(navBarHeight) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(163387093, $dirty2, -1, "com.omegabot.ui.OmegaMeTab (OmegaMe.kt:52)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume;
            final State engine$delegate = SnapshotStateKt.collectAsState(OmegaEngine.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            final State soul$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), (CoroutineContext) null, $composer3, 0, 1);
            String autonomyLabel = (String) CollectionsKt.listOf(new String[]{"手动", "半自动", "全自动"}).get(RangesKt.coerceIn(OmegaMeTab_ziNgDLE$lambda$0(engine$delegate).getAutonomy(), 0, 2));
            $composer3.startReplaceGroup(-1434526717);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaMe.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(nav);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaMeKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OmegaMeKt.OmegaMeTab_ziNgDLE$lambda$4$lambda$3(nav, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final Function1 go = (Function1) it$iv;
            $composer3.endReplaceGroup();
            float sysBottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, $composer3, 6), $composer3, 0).calculateBottomPadding-D9Ej5fM();
            $composer3.startReplaceGroup(-1434515479);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaMe.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaMeKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return OmegaMeKt.OmegaMeTab_ziNgDLE$lambda$6$lambda$5();
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function0 devicesTab = (Function0) it$iv2;
            $composer3.endReplaceGroup();
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("Omega", CollectionsKt.listOf(new MeRow[]{new MeRow("审美与表达", OmegaIcons.INSTANCE.getWand(), ColorKt.Color(4289170426L), null, null, null, OmegaRoutes.TASTE, null, 184, null), new MeRow("主动引擎", OmegaIcons.INSTANCE.getBell(), ColorKt.Color(4294210230L), "信号、免打扰、最近主动行为", null, null, OmegaRoutes.PROACTIVE, null, 176, null), new MeRow("语音", OmegaIcons.INSTANCE.getMic(), ColorKt.Color(4294210230L), "按住说话，转成文字发给 Omega", null, null, "mibot_voice", null, 176, null), new MeRow("动态 · 点子 · 群聊", OmegaIcons.INSTANCE.getHistory(), ColorKt.Color(4287532696L), null, null, null, "glass_feed", null, 184, null)}));
            MeRow[] meRowArr = new MeRow[4];
            meRowArr[0] = new MeRow("模型与服务商", OmegaIcons.INSTANCE.getCpu(), ColorKt.Color(4287331583L), null, OmegaMeTab_ziNgDLE$lambda$0(engine$delegate).getModelOk() ? null : "去配置", OmegaMeTab_ziNgDLE$lambda$0(engine$delegate).getModelOk() ? null : Color.box-impl(s.m396getWarn0d7_KjU()), "providers", null, 136, null);
            meRowArr[1] = new MeRow("模型组", OmegaIcons.INSTANCE.getLayers(), ColorKt.Color(4287331583L), "别名、回退、子模型", null, null, "model_groups", null, 176, null);
            meRowArr[2] = new MeRow("AI 网关 / API Key", OmegaIcons.INSTANCE.getKey(), ColorKt.Color(4280472558L), null, null, null, "mibot_gateway", null, 184, null);
            meRowArr[3] = new MeRow("magpie 网关", OmegaIcons.INSTANCE.getServer(), ColorKt.Color(4284524026L), "本机或 VPS 模型网关", null, null, OmegaRoutes.MAGPIE, null, 176, null);
            pairArr[1] = TuplesKt.to("模型", CollectionsKt.listOf(meRowArr));
            pairArr[2] = TuplesKt.to("账号", CollectionsKt.listOf(new MeRow[]{new MeRow("账号台账", OmegaIcons.INSTANCE.getKey(), ColorKt.Color(4294946848L), "网站与应用账号、密钥（加密）", null, null, "mibot_vault", null, 176, null), new MeRow("邮箱", OmegaIcons.INSTANCE.getMail(), ColorKt.Color(4284524026L), "临时邮箱、验证码、AI 邮箱", null, null, "mibot_mail", null, 176, null)}));
            pairArr[3] = TuplesKt.to("能力", CollectionsKt.listOf(new MeRow[]{new MeRow("插件市场", OmegaIcons.INSTANCE.getPuzzle(), ColorKt.Color(4281652121L), "DSH 插件：安装、部分可用、已装", null, null, "mibot_plugins", null, 176, null), new MeRow("工具开关", OmegaIcons.INSTANCE.getBox(), ColorKt.Color(4287532696L), "浏览器、提问卡片、委派", null, null, "agent_tools", null, 176, null), new MeRow("伙伴（子智能体）", OmegaIcons.INSTANCE.getSparkles(), ColorKt.Color(4281652121L), "可被主 AI 调用", null, null, "sub_agents", null, 176, null), new MeRow("定时任务", OmegaIcons.INSTANCE.getClock(), ColorKt.Color(4284524026L), null, null, null, "scheduled_tasks", null, 184, null)}));
            pairArr[4] = TuplesKt.to("手机与电脑", CollectionsKt.listOf(new MeRow[]{new MeRow("操控手机 · 虚拟屏", OmegaIcons.INSTANCE.getDevices(), ColorKt.Color(4281316988L), "Agent 用 phone_app 工具打开应用、读屏、点按", null, null, null, devicesTab, 112, null), new MeRow("权限与自动化", OmegaIcons.INSTANCE.getShield(), ColorKt.Color(4281652121L), "自治等级 · 系统授权 · 工具权限 · 应用接入", autonomyLabel, null, OmegaRoutes.PERMS_HUB, null, MikovaDisplayManager.SCREEN_DPI, null), new MeRow("连接电脑", OmegaIcons.INSTANCE.getServer(), ColorKt.Color(4280472558L), "Tailscale、MCP、SSH（电脑连接服务待启用）", null, null, OmegaRoutes.PC_LINK, null, 176, null), new MeRow("网络与远程", OmegaIcons.INSTANCE.getGlobe(), ColorKt.Color(4280472558L), null, null, null, "network_tailscale", null, 184, null)}));
            pairArr[5] = TuplesKt.to("系统", CollectionsKt.listOf(new MeRow[]{new MeRow("功能自检", OmegaIcons.INSTANCE.getPulse(), ColorKt.Color(4281389400L), "每项能力 通过 / 失败 / 未配置，一键修复", null, null, OmegaRoutes.SELF_CHECK, null, 176, null), new MeRow("沙箱 · 终端 · 文件", OmegaIcons.INSTANCE.getTerminal(), ColorKt.Color(4281652121L), null, null, null, "mibot_sandbox", null, 184, null), new MeRow("外观", OmegaIcons.INSTANCE.getPalette(), ColorKt.Color(4294937179L), null, "皮肤 · 字体 · 导航栏", null, OmegaRoutes.APPEARANCE, null, 168, null), new MeRow("诊断与日志", OmegaIcons.INSTANCE.getFile(), ColorKt.Color(4294929242L), "健康检查、语音自检、导出诊断包", null, null, "mibot_diagnostics", null, 176, null), new MeRow("语音自检", OmegaIcons.INSTANCE.getMic(), ColorKt.Color(4294210230L), "麦克风、识别引擎、录音电平", null, null, OmegaRoutes.VOICE_TEST, null, 176, null), new MeRow("全部设置", OmegaIcons.INSTANCE.getSettings(), ColorKt.Color(4287532696L), null, null, null, "settings", null, 184, null), new MeRow("新手引导", OmegaIcons.INSTANCE.getInfo(), ColorKt.Color(4284524026L), "模型、Shizuku、权限一步步配好", null, null, OmegaRoutes.ONBOARDING, null, 176, null), new MeRow("关于", OmegaIcons.INSTANCE.getInfo(), ColorKt.Color(4287532696L), null, null, null, "about", null, 184, null)}));
            final List groups = CollectionsKt.listOf(pairArr);
            Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), "omega_me");
            float arg0$iv = Dp.constructor-impl(navBarHeight + sysBottom);
            float other$iv = Dp.constructor-impl(28);
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(arg0$iv + other$iv), 7, (Object) null);
            $composer3.startReplaceGroup(-1434385934);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaMe.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(s) | $composer3.changed(go) | $composer3.changed(soul$delegate) | $composer3.changed(engine$delegate) | $composer3.changedInstance(groups);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.omegabot.ui.OmegaMeKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return OmegaMeKt.OmegaMeTab_ziNgDLE$lambda$9$lambda$8(groups, s, go, soul$delegate, engine$delegate, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            LazyDslKt.LazyColumn(modifierTestTag, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv3, $composer3, 0, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaMeKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaMeKt.OmegaMeTab_ziNgDLE$lambda$10(nav, navBarHeight, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaEngine.Snapshot OmegaMeTab_ziNgDLE$lambda$0(State<OmegaEngine.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaEngine.Snapshot) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SoulMetadata OmegaMeTab_ziNgDLE$lambda$1(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMeTab_ziNgDLE$lambda$4$lambda$3(NavController $nav, String r) {
        Intrinsics.checkNotNullParameter(r, "r");
        try {
            Result.Companion companion = Result.Companion;
            NavController.navigate$default($nav, r, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMeTab_ziNgDLE$lambda$6$lambda$5() {
        OmegaShellState.INSTANCE.request(2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaMeTab_ziNgDLE$lambda$9$lambda$8(List $groups, final OmegaSkin $s, final Function1 $go, final State $soul$delegate, final State $engine$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        boolean z = true;
        LazyListScope.item$default($this$LazyColumn, "hdr", (Object) null, ComposableLambdaKt.composableLambdaInstance(1840144096, true, new OmegaMeKt$OmegaMeTab$1$1$1($s, $go)), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "profile", (Object) null, ComposableLambdaKt.composableLambdaInstance(1872581705, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$2

            /* JADX INFO: renamed from: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: OmegaMe.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                final /* synthetic */ State<OmegaEngine.Snapshot> $engine$delegate;
                final /* synthetic */ Function1<String, Unit> $go;
                final /* synthetic */ OmegaSkin $s;
                final /* synthetic */ State<SoulMetadata> $soul$delegate;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass1(Function1<? super String, Unit> function1, OmegaSkin omegaSkin, State<SoulMetadata> state, State<OmegaEngine.Snapshot> state2) {
                    this.$go = function1;
                    this.$s = omegaSkin;
                    this.$soul$delegate = state;
                    this.$engine$delegate = state2;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 $go) {
                    $go.invoke("soul");
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$OmegaCard, Composer $composer, int $changed) {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    String str;
                    Intrinsics.checkNotNullParameter($this$OmegaCard, "$this$OmegaCard");
                    ComposerKt.sourceInformation($composer, "C121@7990L19,121@7967L1150:OmegaMe.kt#ekthvz");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(85701044, $changed, -1, "com.omegabot.ui.OmegaMeTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaMe.kt:121)");
                    }
                    Modifier modifier = Modifier.Companion;
                    $composer.startReplaceGroup(1096549546);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaMe.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$go);
                    final Function1<String, Unit> function1 = this.$go;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0062: CONSTRUCTOR (r12v0 'value$iv' java.lang.Object) = (r6v0 'function1' kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> A[DONT_INLINE]) A[DECLARE_VAR, MD:(kotlin.jvm.functions.Function1):void (m)] (LINE:122) call: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$2$1$$ExternalSyntheticLambda0.<init>(kotlin.jvm.functions.Function1):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes30.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            Method dump skipped, instruction units count: 1310
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C120@7949L1182,120@7869L1262:OmegaMe.kt#ekthvz");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1872581705, $changed, -1, "com.omegabot.ui.OmegaMeTab.<anonymous>.<anonymous>.<anonymous> (OmegaMe.kt:120)");
                    }
                    OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(6)), 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(85701044, true, new AnonymousClass1($go, $s, $soul$delegate, $engine$delegate), $composer, 54), $composer, 54, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 2, (Object) null);
            LazyListScope.item$default($this$LazyColumn, "quick", (Object) null, ComposableLambdaKt.composableLambdaInstance(2016991400, true, new OmegaMeKt$OmegaMeTab$1$1$3($s, $go)), 2, (Object) null);
            List $this$forEach$iv = $groups;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                final String title = (String) pair.component1();
                final List rows = (List) pair.component2();
                LazyListScope.item$default($this$LazyColumn, "h-" + title, (Object) null, ComposableLambdaKt.composableLambdaInstance(880102473, z, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C160@10507L24:OmegaMe.kt#ekthvz");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(880102473, $changed, -1, "com.omegabot.ui.OmegaMeTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaMe.kt:160)");
                        }
                        OmegaFormKt.OmegaSectionTitle(title, null, null, null, $composer, 0, 14);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, (Object) null);
                LazyListScope.item$default($this$LazyColumn, "g-" + title, (Object) null, ComposableLambdaKt.composableLambdaInstance(-103182976, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$2

                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: OmegaMe.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function1<String, Unit> $go;
                        final /* synthetic */ List<MeRow> $rows;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(List<MeRow> list, Function1<? super String, Unit> function1) {
                            this.$rows = list;
                            this.$go = function1;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$OmegaCard, Composer $composer, int $changed) {
                            Composer composer = $composer;
                            Intrinsics.checkNotNullParameter($this$OmegaCard, "$this$OmegaCard");
                            ComposerKt.sourceInformation(composer, "C*167@10984L42,165@10789L264:OmegaMe.kt#ekthvz");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(747012597, $changed, -1, "com.omegabot.ui.OmegaMeTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaMe.kt:163)");
                                }
                                Iterable $this$forEachIndexed$iv = this.$rows;
                                final Function1<String, Unit> function1 = this.$go;
                                int index$iv = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final MeRow r = (MeRow) item$iv;
                                    int i = index$iv;
                                    composer.startReplaceGroup(-1962044868);
                                    ComposerKt.sourceInformation(composer, "164@10737L27");
                                    if (i > 0) {
                                        OmegaFormKt.m160OmegaDividerkHDZbjc(Dp.constructor-impl(74), composer, 6, 0);
                                    }
                                    $composer.endReplaceGroup();
                                    String title = r.getTitle();
                                    String sub = r.getSub();
                                    OmegaGlyphDef glyph = r.getGlyph();
                                    Color color = Color.box-impl(r.m52getTint0d7_KjU());
                                    String trailing = r.getTrailing();
                                    Color colorM53getTrailingColorQN2ZGVo = r.m53getTrailingColorQN2ZGVo();
                                    composer.startReplaceGroup(1176740735);
                                    ComposerKt.sourceInformation(composer, "CC(remember):OmegaMe.kt#9igjgp");
                                    boolean invalid$iv = composer.changed(r) | composer.changed(function1);
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00c2: CONSTRUCTOR (r0v3 'value$iv' java.lang.Object) = 
                                              (r11v1 'r' com.omegabot.ui.MeRow A[D('r' com.omegabot.ui.MeRow), DONT_INLINE])
                                              (r12v1 'function1' kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> A[DONT_INLINE])
                                             A[DECLARE_VAR, MD:(com.omegabot.ui.MeRow, kotlin.jvm.functions.Function1):void (m)] call: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$2$1$$ExternalSyntheticLambda0.<init>(com.omegabot.ui.MeRow, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR in method: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes30.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 35 more
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 259
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$4$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(MeRow $r, Function1 $go) {
                                        Function0<Unit> action = $r.getAction();
                                        if (action != null) {
                                            action.invoke();
                                        } else {
                                            String route = $r.getRoute();
                                            if (route != null) {
                                                $go.invoke(route);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                    ComposerKt.sourceInformation($composer, "C162@10650L443,162@10587L506:OmegaMe.kt#ekthvz");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-103182976, $changed, -1, "com.omegabot.ui.OmegaMeTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaMe.kt:162)");
                                        }
                                        OmegaFormKt.OmegaCard(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(747012597, true, new AnonymousClass1(rows, $go), $composer, 54), $composer, 54, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer.skipToGroupEnd();
                                }
                            }), 2, (Object) null);
                            $this$forEach$iv = $this$forEach$iv;
                            z = true;
                        }
                        LazyListScope.item$default($this$LazyColumn, "ver", (Object) null, ComposableLambdaKt.composableLambdaInstance(-2133566201, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaMeKt$OmegaMeTab$1$1$5
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                                Object obj;
                                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                ComposerKt.sourceInformation($composer, "C174@11158L319:OmegaMe.kt#ekthvz");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed($this$item) ? 4 : 2;
                                }
                                int $dirty2 = $dirty;
                                if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2133566201, $dirty2, -1, "com.omegabot.ui.OmegaMeTab.<anonymous>.<anonymous>.<anonymous> (OmegaMe.kt:174)");
                                }
                                try {
                                    Result.Companion companion = Result.Companion;
                                    obj = Result.constructor-impl("1.0.8");
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                if (Result.isFailure-impl(obj)) {
                                    obj = "";
                                }
                                TextKt.Text--4IGK_g("OmegaBot " + obj, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(20), 0.0f, 0.0f, 13, (Object) null), $s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getCaption(), $composer, 48, 0, 65016);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), 2, (Object) null);
                        return Unit.INSTANCE;
                    }
                }
