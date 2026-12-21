package com.openminis.app.mibot.settings;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.FaceKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.HubKt;
import androidx.compose.material.icons.outlined.KeyKt;
import androidx.compose.material.icons.outlined.MonitorHeartKt;
import androidx.compose.material.icons.outlined.PhonelinkSetupKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.ScheduleKt;
import androidx.compose.material.icons.outlined.SmartToyKt;
import androidx.compose.material.icons.outlined.StorefrontKt;
import androidx.compose.material.icons.outlined.TerminalKt;
import androidx.compose.material.icons.outlined.ViewInArKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotGridItem;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.mibot.module.ModuleManifest;
import com.openminis.app.mibot.module.ModuleRegistry;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotSettingsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
final class MibotSettingsScreenKt$MibotSettingsScreen$1$1$2 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ MibotSettingsActions $a;

    MibotSettingsScreenKt$MibotSettingsScreen$1$1$2(MibotSettingsActions mibotSettingsActions) {
        this.$a = mibotSettingsActions;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C139@6491L15,139@6472L35,142@6589L18,143@6692L21,144@6800L18,145@6909L19,146@7020L16,147@7124L17,148@7236L17,150@7439L22,152@7648L15,153@7746L23,154@7874L20,155@7988L19,140@6520L1891:MibotSettingsScreen.kt#3ndvb8");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1706328516, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:139)");
        }
        MibotUiKt.MibotSectionHeader(LangKt.t("应用", "Apps", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
        List listListOf = CollectionsKt.listOf(new MibotGridItem[]{new MibotGridItem(LangKt.t("账号台账", "Vault", $composer, 54), KeyKt.getKey(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getBrick-0d7_KjU(), this.$a.getVault(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("AI 网关", "Gateway", $composer, 54), HubKt.getHub(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSlate-0d7_KjU(), this.$a.getGateway(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("沙箱", "Sandbox", $composer, 54), ViewInArKt.getViewInAr(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getTeal-0d7_KjU(), this.$a.getSandbox(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("终端", "Terminal", $composer, 54), TerminalKt.getTerminal(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getNavy-0d7_KjU(), this.$a.getTerminal(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("文件", "Files", $composer, 54), FolderKt.getFolder(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getAmber-0d7_KjU(), this.$a.getFiles(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("技能", "Skills", $composer, 54), AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getPurple-0d7_KjU(), this.$a.getSkills(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("记忆", "Memory", $composer, 54), PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRose-0d7_KjU(), this.$a.getMemory(), (DefaultConstructorMarker) null), new MibotGridItem("MCP", ExtensionKt.getExtension(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getGreen-0d7_KjU(), this.$a.getMcp(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("定时任务", "Scheduled", $composer, 54), ScheduleKt.getSchedule(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSky-0d7_KjU(), this.$a.getScheduled(), (DefaultConstructorMarker) null), new MibotGridItem("Bots", SmartToyKt.getSmartToy(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getTaupe-0d7_KjU(), this.$a.getBots(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("人格", "Soul", $composer, 54), FaceKt.getFace(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRed-0d7_KjU(), this.$a.getSoul(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("后台操控", "BG control", $composer, 54), PhonelinkSetupKt.getPhonelinkSetup(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getBrick-0d7_KjU(), this.$a.getVirtualDisplay(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("插件市场", "Plugins", $composer, 54), StorefrontKt.getStorefront(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getAmber-0d7_KjU(), this.$a.getPlugins(), (DefaultConstructorMarker) null), new MibotGridItem(LangKt.t("诊断", "Diagnose", $composer, 54), MonitorHeartKt.getMonitorHeart(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSteel-0d7_KjU(), this.$a.getDiagnostics(), (DefaultConstructorMarker) null)});
        $composer.startReplaceGroup(-2070371066);
        ComposerKt.sourceInformation($composer, "*159@8360L18");
        Iterable $this$filter$iv = ModuleRegistry.INSTANCE.all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModuleManifest it = (ModuleManifest) element$iv$iv;
            if (it.getShowInGrid()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        final MibotSettingsActions mibotSettingsActions = this.$a;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            final ModuleManifest m = (ModuleManifest) item$iv$iv;
            String name = m.getName();
            ImageVector icon = m.getIcon();
            long j = m.getColor-0d7_KjU();
            $composer.startReplaceGroup(1766208054);
            ComposerKt.sourceInformation($composer, "CC(remember):MibotSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(mibotSettingsActions) | $composer.changedInstance(m);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$2$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MibotSettingsScreenKt$MibotSettingsScreen$1$1$2.invoke$lambda$3$lambda$2$lambda$1(mibotSettingsActions, m);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            destination$iv$iv2.add(new MibotGridItem(name, icon, j, (Function0) it$iv, (DefaultConstructorMarker) null));
            mibotSettingsActions = mibotSettingsActions;
        }
        $composer.endReplaceGroup();
        MibotUiKt.MibotGrid(CollectionsKt.plus(listListOf, (List) destination$iv$iv2), 0, $composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1(MibotSettingsActions $a, ModuleManifest $m) {
        $a.getModule().invoke($m.getId());
        return Unit.INSTANCE;
    }
}
