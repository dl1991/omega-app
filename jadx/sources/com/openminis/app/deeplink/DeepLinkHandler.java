package com.openminis.app.deeplink;

import android.net.Uri;
import androidx.autofill.HintConstants;
import com.omegabot.ui.OmegaRoutes;
import com.openminis.app.mibot.gateway.GatewayRoutes;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.mibot.plugins.PluginRoutes;
import com.openminis.app.mibot.sandbox.SandboxRoutes;
import com.openminis.app.mibot.settings.DiagnosticsRoutes;
import com.openminis.app.mibot.vault.VaultConnect;
import com.openminis.app.mibot.vault.VaultRoutes;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DeepLinkHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\t"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkHandler;", "", "<init>", "()V", "parse", "Lcom/openminis/app/deeplink/DeepLinkAction;", "uri", "Landroid/net/Uri;", "parseSettingsPath", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepLinkHandler {
    public static final int $stable = 0;
    public static final DeepLinkHandler INSTANCE = new DeepLinkHandler();

    private DeepLinkHandler() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final DeepLinkAction parse(Uri uri) {
        if (uri == null || !Intrinsics.areEqual(uri.getScheme(), "minis")) {
            return DeepLinkAction.Unknown.INSTANCE;
        }
        String host = uri.getHost();
        if (host == null) {
            return DeepLinkAction.Unknown.INSTANCE;
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        switch (host.hashCode()) {
            case -1422950858:
                if (host.equals("action")) {
                    String strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) "/");
                    switch (strRemovePrefix.hashCode()) {
                        case -1515365819:
                            if (strRemovePrefix.equals("voice_chat")) {
                                return DeepLinkAction.NewVoiceChat.INSTANCE;
                            }
                            break;
                        case 1376822935:
                            if (strRemovePrefix.equals("new_chat")) {
                                return DeepLinkAction.NewChat.INSTANCE;
                            }
                            break;
                        case 2058663986:
                            if (strRemovePrefix.equals("camera_chat")) {
                                return DeepLinkAction.NewCameraChat.INSTANCE;
                            }
                            break;
                    }
                    return DeepLinkAction.Unknown.INSTANCE;
                }
                break;
            case 109400031:
                if (host.equals("share")) {
                    return DeepLinkAction.OpenShare.INSTANCE;
                }
                break;
            case 112204398:
                if (host.equals("views")) {
                    return Intrinsics.areEqual(path, "/alarm") ? DeepLinkAction.OpenAlarmList.INSTANCE : DeepLinkAction.Unknown.INSTANCE;
                }
                break;
            case 1028526289:
                if (host.equals("open_terminal")) {
                    return new DeepLinkAction.OpenTerminal(uri.getQueryParameter("init_command"));
                }
                break;
            case 1434631203:
                if (host.equals(Routes.SETTINGS)) {
                    return parseSettingsPath(uri);
                }
                break;
            case 1984987798:
                if (host.equals("session")) {
                    Iterable $this$filter$iv = StringsKt.split$default((CharSequence) StringsKt.removePrefix(path, (CharSequence) "/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it = (String) element$iv$iv;
                        if (it.length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    List segments = (List) destination$iv$iv;
                    String sid = (String) CollectionsKt.firstOrNull(segments);
                    String str = sid;
                    if (str == null || StringsKt.isBlank(str)) {
                        return DeepLinkAction.Unknown.INSTANCE;
                    }
                    if (segments.size() == 1) {
                        return new DeepLinkAction.OpenSession(sid);
                    }
                    String resourcePath = "/" + CollectionsKt.joinToString$default(CollectionsKt.drop(segments, 1), "/", null, null, 0, null, null, 62, null);
                    String queryParameter = uri.getQueryParameter(ChatSearchUnits.TITLE);
                    String title = queryParameter != null ? queryParameter : "";
                    return new DeepLinkAction.OpenHtmlPreview(sid, resourcePath, title);
                }
                break;
        }
        return DeepLinkAction.Unknown.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:284:0x04d7  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a3, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.ROOTFS_MANAGEMENT) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ad, code lost:
    
        if (r9.equals("add-provider") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b7, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.SCHEDULED_TASKS) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bf, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.ADD_PROVIDER) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01d0, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.USAGE_STATS) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01da, code lost:
    
        if (r9.equals("rootfs-management") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01f2, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.SHARED_FOLDERS) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01fc, code lost:
    
        if (r9.equals("mirrors") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x020f, code lost:
    
        if (r9.equals("mailbox") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0219, code lost:
    
        if (r9.equals("a11y-guide") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0223, code lost:
    
        if (r9.equals("automation") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x024f, code lost:
    
        if (r9.equals("vault") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0259, code lost:
    
        if (r9.equals("usage") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0263, code lost:
    
        if (r9.equals("skins") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x026d, code lost:
    
        if (r9.equals("proxy") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0277, code lost:
    
        if (r9.equals("all_screens") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0281, code lost:
    
        if (r9.equals("glass") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02aa, code lost:
    
        if (r9.equals("spec") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02b4, code lost:
    
        if (r9.equals(com.openminis.app.mibot.module.ModuleCapability.MAIL) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02f0, code lost:
    
        if (r9.equals("dns") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0305, code lost:
    
        if (r9.equals("pc") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0324, code lost:
    
        if (r9.equals("shared-folders") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0337, code lost:
    
        if (r9.equals("scheduled-tasks") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0341, code lost:
    
        if (r9.equals("scheduled") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0356, code lost:
    
        if (r9.equals("usage-stats") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x037e, code lost:
    
        if (r9.equals("accessibility") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0393, code lost:
    
        if (r9.equals("mailboxes") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0397, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x03a0, code lost:
    
        if (r9.equals("proxies") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03a4, code lost:
    
        r2 = r19.getQueryParameter("id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03ac, code lost:
    
        if (r2 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03b7, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r2) != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03b9, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x03bb, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x03bc, code lost:
    
        if (r5 == null) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x03bf, code lost:
    
        com.openminis.app.network.NetworkHub.INSTANCE.getPendingProxyEditor().setValue(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x03db, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.MODEL_GROUPS) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x03e5, code lost:
    
        if (r9.equals("plugins") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x03e9, code lost:
    
        com.openminis.app.mibot.plugins.PluginMarketNav.INSTANCE.setPendingTab(com.openminis.app.mibot.plugins.PluginMarketNav.INSTANCE.tabFor(r19.getQueryParameter("tab")));
        com.openminis.app.mibot.plugins.PluginMarketNav.INSTANCE.setPendingSection(r19.getQueryParameter("section"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x044b, code lost:
    
        if (r9.equals("connect-pc") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0460, code lost:
    
        if (r9.equals(com.omegabot.core.OmegaSelfCheck.TOOL) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x047e, code lost:
    
        if (r9.equals("screen") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x049b, code lost:
    
        if (r9.equals("nav-style") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x04e8, code lost:
    
        if (r9.equals("ai-mail") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x04ec, code lost:
    
        r2 = com.openminis.app.mibot.mail.MailRoutes.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x04f2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9, "ai-mail") == false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x04f4, code lost:
    
        r3 = com.openminis.app.data.db.FolderEntity.ORIGIN_AI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x04f7, code lost:
    
        r3 = r19.getQueryParameter("tab");
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0501, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, com.openminis.app.data.db.FolderEntity.ORIGIN_AI) == false) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0503, code lost:
    
        r3 = "AI 邮箱";
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x050c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, "temp") == false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x050e, code lost:
    
        r3 = "临时邮箱";
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0511, code lost:
    
        r3 = com.openminis.app.mibot.plugins.PluginCategories.ALL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0513, code lost:
    
        r2.setPendingTab(r3);
        r2 = com.openminis.app.mibot.mail.MailRoutes.INSTANCE;
        r3 = r19.getQueryParameter("cli");
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x051e, code lost:
    
        if (r3 == null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0529, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r3) != false) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x052b, code lost:
    
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x052d, code lost:
    
        r5 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x052e, code lost:
    
        r2.setPendingCli(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0542, code lost:
    
        if (r9.equals("mounts") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0560, code lost:
    
        if (r9.equals("v7-screen") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0564, code lost:
    
        if (r10 == null) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0566, code lost:
    
        r2 = new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen("destiny_v7_screen/" + r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x057f, code lost:
    
        r2 = new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.omegabot.ui.OmegaRoutes.HOME);
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0590, code lost:
    
        if (r9.equals("add-account") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x059a, code lost:
    
        if (r9.equals("all-screens") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x05d5, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.MOUNTED_FOLDERS) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x05e9, code lost:
    
        if (r9.equals("capabilities") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x05fe, code lost:
    
        if (r9.equals("omega-appearance") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0614, code lost:
    
        if (r9.equals("vault-discover") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0648, code lost:
    
        if (r9.equals("vault-add") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0663, code lost:
    
        if (r9.equals("selfcheck") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0678, code lost:
    
        if (r9.equals("model-groups") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x067c, code lost:
    
        if (r10 == null) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x067e, code lost:
    
        r2 = new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.INSTANCE.modelGroupDetail(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x068a, code lost:
    
        r2 = new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.MODEL_GROUPS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x06da, code lost:
    
        if (r9.equals("accounts") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.ADD_PROVIDER);
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.ROOTFS_MANAGEMENT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.glass.GlassRoutes.BACKDROP);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r9.equals("backdrop") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.CONTAINER_DNS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.SHARED_FOLDERS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.SCHEDULED_TASKS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.USAGE_STATS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.omegabot.ui.OmegaRoutes.A11Y_GUIDE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.NETWORK_PROXIES);
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.mibot.plugins.PluginRoutes.MARKET);
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.omegabot.ui.OmegaRoutes.PC_LINK);
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.mibot.mail.MailRoutes.LEDGER);
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen("destiny_spec");
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.ui.navigation.Routes.MOUNTED_FOLDERS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.mibot.settings.CapRoutes.PAGE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.omegabot.ui.OmegaRoutes.APPEARANCE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.mibot.vault.VaultRoutes.INSTANCE.edit("new"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.omegabot.ui.OmegaRoutes.SELF_CHECK);
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:?, code lost:
    
        return new com.openminis.app.deeplink.DeepLinkAction.OpenSettingsScreen(com.openminis.app.mibot.vault.VaultRoutes.LIST);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        if (r9.equals(com.openminis.app.ui.navigation.Routes.CONTAINER_DNS) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e5, code lost:
    
        if (r9.equals("container-dns") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ee, code lost:
    
        if (r9.equals("self-check") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
    
        if (r9.equals("plugin-market") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x013c, code lost:
    
        if (r9.equals("mount-external") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0191, code lost:
    
        if (r9.equals("mounted-folders") == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x019b, code lost:
    
        if (r9.equals("mount_external") == false) goto L390;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final DeepLinkAction parseSettingsPath(Uri uri) {
        String str;
        DeepLinkAction.OpenSettingsScreen openSettingsScreen;
        String path = uri.getPath();
        String path2 = path != null ? StringsKt.trimStart(path, IOUtils.DIR_SEPARATOR_UNIX) : null;
        if (path2 == null) {
            path2 = "";
        }
        if (path2.length() == 0) {
            return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) path2, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List segments = (List) destination$iv$iv;
        String head = (String) CollectionsKt.firstOrNull(segments);
        if (head == null) {
            return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
        }
        String arg = (String) CollectionsKt.getOrNull(segments, 1);
        if (arg == null || StringsKt.isBlank(arg)) {
            arg = null;
        }
        switch (head.hashCode()) {
            case -2137146394:
                break;
            case -2075125058:
                if (head.equals("spec-screen")) {
                    return arg != null ? new DeepLinkAction.OpenSettingsScreen("destiny_spec/" + arg) : new DeepLinkAction.OpenSettingsScreen("destiny_spec");
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -1884274053:
                if (head.equals(Routes.STORAGE)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.STORAGE);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -1758324488:
                break;
            case -1687698116:
                break;
            case -1613089146:
                break;
            case -1574723292:
                str = null;
                break;
            case -1518441392:
                break;
            case -1487597642:
                break;
            case -1460025602:
                break;
            case -1419698674:
                if (head.equals(Routes.AGENTS)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.AGENTS);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -1332194002:
                if (head.equals(Routes.BACKGROUND)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.BACKGROUND);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -1142326949:
                break;
            case -1099188991:
                break;
            case -1085671112:
                break;
            case -1077756671:
                if (head.equals(Routes.MEMORY)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.MEMORY);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -1068284038:
                break;
            case -1055493060:
                String str2 = null;
                break;
            case -985174221:
                if (head.equals("plugin")) {
                    String it = uri.getQueryParameter(HintConstants.AUTOFILL_HINT_NAME);
                    if (it == null) {
                        openSettingsScreen = new DeepLinkAction.OpenSettingsScreen(PluginRoutes.MARKET);
                    } else {
                        String it2 = StringsKt.contains$default((CharSequence) it, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) ? it : null;
                        if (it2 != null) {
                            openSettingsScreen = new DeepLinkAction.OpenSettingsScreen(PluginRoutes.INSTANCE.detail(it2));
                        } else {
                            openSettingsScreen = new DeepLinkAction.OpenSettingsScreen(PluginRoutes.MARKET);
                        }
                    }
                    return openSettingsScreen;
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -953273209:
                break;
            case -925311697:
                if (head.equals("rootfs")) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.ROOTFS_MANAGEMENT);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -907689876:
                break;
            case -900562878:
                if (head.equals(Routes.SKILLS)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.SKILLS);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -898077099:
                break;
            case -775709258:
                break;
            case -740386388:
                if (head.equals("diagnostics")) {
                    return new DeepLinkAction.OpenSettingsScreen(DiagnosticsRoutes.DIAGNOSTICS);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -547571550:
                if (head.equals(Routes.PROVIDER_LIST)) {
                    return arg != null ? new DeepLinkAction.OpenSettingsScreen(Routes.INSTANCE.providerDetail(arg)) : new DeepLinkAction.OpenSettingsScreen(Routes.PROVIDER_LIST);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -475629664:
                break;
            case -332813398:
                break;
            case -308889716:
                break;
            case -305645470:
                break;
            case -213139122:
                break;
            case -189118908:
                if (head.equals(ModuleCapability.GATEWAY)) {
                    return new DeepLinkAction.OpenSettingsScreen(GatewayRoutes.GATEWAY);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case -181085837:
                break;
            case -160710483:
                break;
            case -108242322:
                break;
            case -107754403:
                break;
            case -57604358:
                if (head.equals("tailscale")) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.NETWORK_TAILSCALE);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 3571:
                break;
            case 99625:
                break;
            case 3208415:
                if (head.equals("home")) {
                    return new DeepLinkAction.OpenSettingsScreen(OmegaRoutes.HOME);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 3327407:
                if (head.equals(Routes.LOGS)) {
                    DeepLinkCoordinator.INSTANCE.setPendingLogsTab(uri.getQueryParameter("tab"));
                    return new DeepLinkAction.OpenSettingsScreen(Routes.LOGS);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 3343799:
                break;
            case 3536827:
                break;
            case 92611469:
                if (head.equals(Routes.ABOUT)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.ABOUT);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 98436988:
                break;
            case 98843881:
                break;
            case 106941038:
                break;
            case 109496982:
                break;
            case 111574433:
                break;
            case 111981106:
                break;
            case 112386354:
                if (head.equals(VoiceCorrectionDb.SOURCE_VOICE)) {
                    return new DeepLinkAction.OpenSettingsScreen("destiny_voice");
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 273184745:
                if (head.equals("discover")) {
                    str = null;
                    String it3 = uri.getQueryParameter("connect");
                    if (it3 != null) {
                        String it4 = !StringsKt.isBlank(it3) ? it3 : str;
                        if (it4 != null) {
                            VaultConnect.INSTANCE.requestSheet(it4);
                        }
                    }
                    return new DeepLinkAction.OpenSettingsScreen(VaultRoutes.DISCOVER);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 344200471:
                break;
            case 646251335:
                break;
            case 830965940:
                break;
            case 1068502164:
                break;
            case 1133416427:
                break;
            case 1133704324:
                if (head.equals(Routes.PERMISSIONS)) {
                    return DeepLinkAction.OpenPermissionSettings.INSTANCE;
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 1181893537:
                break;
            case 1250371713:
                break;
            case 1256121295:
                break;
            case 1323215228:
                break;
            case 1434531229:
                break;
            case 1528638803:
                break;
            case 1591338289:
                break;
            case 1593770864:
                break;
            case 1631916224:
                if (head.equals("environments")) {
                    String key = uri.getQueryParameter("create_key");
                    String str3 = key;
                    if (str3 == null || str3.length() == 0) {
                        return new DeepLinkAction.OpenSettingsScreen(Routes.ENV_VARS);
                    }
                    String queryParameter = uri.getQueryParameter("create_value");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    String queryParameter2 = uri.getQueryParameter("create_note");
                    return new DeepLinkAction.CreateEnvironmentVariable(key, queryParameter, queryParameter2 != null ? queryParameter2 : "");
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 1769748223:
                break;
            case 1796717668:
                if (head.equals(Routes.APPEARANCE)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.APPEARANCE);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 1831772182:
                break;
            case 1843485230:
                if (head.equals(Routes.NETWORK)) {
                    return new DeepLinkAction.OpenSettingsScreen(Routes.NETWORK);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 1865400007:
                if (head.equals("sandbox")) {
                    return new DeepLinkAction.OpenSettingsScreen(SandboxRoutes.SANDBOX);
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 1965432647:
                break;
            case 1965759965:
                break;
            case 1967249515:
                break;
            case 1984149904:
                if (head.equals("servers")) {
                    return new DeepLinkAction.OpenSettingsScreen("destiny_servers");
                }
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
            case 2121427030:
                break;
            default:
                return new DeepLinkAction.OpenSettingsScreen(Routes.SETTINGS);
        }
    }
}
