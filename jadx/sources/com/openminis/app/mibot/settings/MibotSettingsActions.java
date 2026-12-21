package com.openminis.app.mibot.settings;

import com.google.common.primitives.Ints;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotSettingsScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001BË\u0003\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040#¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010(R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010(R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010(R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010(R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010(R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010(R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010(R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010(R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010(R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010(R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010(R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010(R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010(R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040#¢\u0006\b\n\u0000\u001a\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/openminis/app/mibot/settings/MibotSettingsActions;", "", "vault", "Lkotlin/Function0;", "", Routes.PROVIDER_LIST, ModuleCapability.GATEWAY, "modelGroups", "backdrop", Routes.APPEARANCE, "bots", Routes.SOUL, Routes.SKILLS, Routes.MEMORY, Routes.MCP, "tools", "scheduled", "sandbox", "terminal", "files", Routes.NETWORK, "tailscale", "proxies", Routes.PERMISSIONS, Routes.BACKGROUND, "backup", "diagnostics", "reportBug", Routes.ABOUT, "virtualDisplay", "plugins", ModuleCapability.MAIL, "aiMail", "capabilities", "module", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getVault", "()Lkotlin/jvm/functions/Function0;", "getProviders", "getGateway", "getModelGroups", "getBackdrop", "getAppearance", "getBots", "getSoul", "getSkills", "getMemory", "getMcp", "getTools", "getScheduled", "getSandbox", "getTerminal", "getFiles", "getNetwork", "getTailscale", "getProxies", "getPermissions", "getBackground", "getBackup", "getDiagnostics", "getReportBug", "getAbout", "getVirtualDisplay", "getPlugins", "getMail", "getAiMail", "getCapabilities", "getModule", "()Lkotlin/jvm/functions/Function1;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MibotSettingsActions {
    public static final int $stable = 0;
    private final Function0<Unit> about;
    private final Function0<Unit> aiMail;
    private final Function0<Unit> appearance;
    private final Function0<Unit> backdrop;
    private final Function0<Unit> background;
    private final Function0<Unit> backup;
    private final Function0<Unit> bots;
    private final Function0<Unit> capabilities;
    private final Function0<Unit> diagnostics;
    private final Function0<Unit> files;
    private final Function0<Unit> gateway;
    private final Function0<Unit> mail;
    private final Function0<Unit> mcp;
    private final Function0<Unit> memory;
    private final Function0<Unit> modelGroups;
    private final Function1<String, Unit> module;
    private final Function0<Unit> network;
    private final Function0<Unit> permissions;
    private final Function0<Unit> plugins;
    private final Function0<Unit> providers;
    private final Function0<Unit> proxies;
    private final Function0<Unit> reportBug;
    private final Function0<Unit> sandbox;
    private final Function0<Unit> scheduled;
    private final Function0<Unit> skills;
    private final Function0<Unit> soul;
    private final Function0<Unit> tailscale;
    private final Function0<Unit> terminal;
    private final Function0<Unit> tools;
    private final Function0<Unit> vault;
    private final Function0<Unit> virtualDisplay;

    /* JADX WARN: Multi-variable type inference failed */
    public MibotSettingsActions(Function0<Unit> vault, Function0<Unit> providers, Function0<Unit> gateway, Function0<Unit> modelGroups, Function0<Unit> backdrop, Function0<Unit> appearance, Function0<Unit> bots, Function0<Unit> soul, Function0<Unit> skills, Function0<Unit> memory, Function0<Unit> mcp, Function0<Unit> tools, Function0<Unit> scheduled, Function0<Unit> sandbox, Function0<Unit> terminal, Function0<Unit> files, Function0<Unit> network, Function0<Unit> tailscale, Function0<Unit> proxies, Function0<Unit> permissions, Function0<Unit> background, Function0<Unit> backup, Function0<Unit> diagnostics, Function0<Unit> reportBug, Function0<Unit> about, Function0<Unit> virtualDisplay, Function0<Unit> plugins, Function0<Unit> mail, Function0<Unit> aiMail, Function0<Unit> capabilities, Function1<? super String, Unit> module) {
        Intrinsics.checkNotNullParameter(vault, "vault");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(gateway, "gateway");
        Intrinsics.checkNotNullParameter(modelGroups, "modelGroups");
        Intrinsics.checkNotNullParameter(backdrop, "backdrop");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Intrinsics.checkNotNullParameter(bots, "bots");
        Intrinsics.checkNotNullParameter(soul, "soul");
        Intrinsics.checkNotNullParameter(skills, "skills");
        Intrinsics.checkNotNullParameter(memory, "memory");
        Intrinsics.checkNotNullParameter(mcp, "mcp");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(scheduled, "scheduled");
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(terminal, "terminal");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(tailscale, "tailscale");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(backup, "backup");
        Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
        Intrinsics.checkNotNullParameter(reportBug, "reportBug");
        Intrinsics.checkNotNullParameter(about, "about");
        Intrinsics.checkNotNullParameter(virtualDisplay, "virtualDisplay");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        Intrinsics.checkNotNullParameter(mail, "mail");
        Intrinsics.checkNotNullParameter(aiMail, "aiMail");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(module, "module");
        this.vault = vault;
        this.providers = providers;
        this.gateway = gateway;
        this.modelGroups = modelGroups;
        this.backdrop = backdrop;
        this.appearance = appearance;
        this.bots = bots;
        this.soul = soul;
        this.skills = skills;
        this.memory = memory;
        this.mcp = mcp;
        this.tools = tools;
        this.scheduled = scheduled;
        this.sandbox = sandbox;
        this.terminal = terminal;
        this.files = files;
        this.network = network;
        this.tailscale = tailscale;
        this.proxies = proxies;
        this.permissions = permissions;
        this.background = background;
        this.backup = backup;
        this.diagnostics = diagnostics;
        this.reportBug = reportBug;
        this.about = about;
        this.virtualDisplay = virtualDisplay;
        this.plugins = plugins;
        this.mail = mail;
        this.aiMail = aiMail;
        this.capabilities = capabilities;
        this.module = module;
    }

    public /* synthetic */ MibotSettingsActions(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, Function0 function10, Function0 function11, Function0 function12, Function0 function13, Function0 function14, Function0 function15, Function0 function16, Function0 function17, Function0 function18, Function0 function19, Function0 function20, Function0 function21, Function0 function22, Function0 function23, Function0 function24, Function0 function25, Function0 function26, Function0 function27, Function0 function28, Function0 function29, Function1 function30, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, (i & 33554432) != 0 ? new Function0() { // from class: com.openminis.app.mibot.settings.MibotSettingsActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function25, (i & 67108864) != 0 ? new Function0() { // from class: com.openminis.app.mibot.settings.MibotSettingsActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function26, (i & 134217728) != 0 ? new Function0() { // from class: com.openminis.app.mibot.settings.MibotSettingsActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function27, (i & 268435456) != 0 ? new Function0() { // from class: com.openminis.app.mibot.settings.MibotSettingsActions$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function28, (i & 536870912) != 0 ? new Function0() { // from class: com.openminis.app.mibot.settings.MibotSettingsActions$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function29, (i & Ints.MAX_POWER_OF_TWO) != 0 ? new Function1() { // from class: com.openminis.app.mibot.settings.MibotSettingsActions$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MibotSettingsActions._init_$lambda$5((String) obj);
            }
        } : function30);
    }

    public final Function0<Unit> getVault() {
        return this.vault;
    }

    public final Function0<Unit> getProviders() {
        return this.providers;
    }

    public final Function0<Unit> getGateway() {
        return this.gateway;
    }

    public final Function0<Unit> getModelGroups() {
        return this.modelGroups;
    }

    public final Function0<Unit> getBackdrop() {
        return this.backdrop;
    }

    public final Function0<Unit> getAppearance() {
        return this.appearance;
    }

    public final Function0<Unit> getBots() {
        return this.bots;
    }

    public final Function0<Unit> getSoul() {
        return this.soul;
    }

    public final Function0<Unit> getSkills() {
        return this.skills;
    }

    public final Function0<Unit> getMemory() {
        return this.memory;
    }

    public final Function0<Unit> getMcp() {
        return this.mcp;
    }

    public final Function0<Unit> getTools() {
        return this.tools;
    }

    public final Function0<Unit> getScheduled() {
        return this.scheduled;
    }

    public final Function0<Unit> getSandbox() {
        return this.sandbox;
    }

    public final Function0<Unit> getTerminal() {
        return this.terminal;
    }

    public final Function0<Unit> getFiles() {
        return this.files;
    }

    public final Function0<Unit> getNetwork() {
        return this.network;
    }

    public final Function0<Unit> getTailscale() {
        return this.tailscale;
    }

    public final Function0<Unit> getProxies() {
        return this.proxies;
    }

    public final Function0<Unit> getPermissions() {
        return this.permissions;
    }

    public final Function0<Unit> getBackground() {
        return this.background;
    }

    public final Function0<Unit> getBackup() {
        return this.backup;
    }

    public final Function0<Unit> getDiagnostics() {
        return this.diagnostics;
    }

    public final Function0<Unit> getReportBug() {
        return this.reportBug;
    }

    public final Function0<Unit> getAbout() {
        return this.about;
    }

    public final Function0<Unit> getVirtualDisplay() {
        return this.virtualDisplay;
    }

    public final Function0<Unit> getPlugins() {
        return this.plugins;
    }

    public final Function0<Unit> getMail() {
        return this.mail;
    }

    public final Function0<Unit> getAiMail() {
        return this.aiMail;
    }

    public final Function0<Unit> getCapabilities() {
        return this.capabilities;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getModule() {
        return this.module;
    }
}
