package com.mibot.cap.sandbox;

import com.mibot.core.cap.web.WebLimitsKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.workspace.SandboxPaths;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.time.TimeZones;

/* JADX INFO: compiled from: ProcRunner.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000bJ@\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\bJ\u001d\u0010\u001d\u001a\u00020\b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0000¢\u0006\u0002\b!J+\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u0005H\u0000¢\u0006\u0002\b)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mibot/cap/sandbox/ProcRunner;", "", "<init>", "()V", "OUTPUT_LIMIT", "", "READ_CHUNK", "PATH", "", "NO_PROXY", "argv", "", "dirs", "Lcom/mibot/cap/sandbox/SandboxDirs;", "workspace", "Ljava/io/File;", "cwd", "timeoutSec", Routes.NETWORK, "", "standIns", DshToolRegistry.COMMAND_TOOL, "devices", "env", "", "bridgeName", HelperHandoff.KEY_TOKEN, "conversationId", "proxy", "timezone", "zone", "Lkotlin/Function0;", "Ljava/time/ZoneId;", "timezone$app_githubDebug", "collect", "Lkotlin/Pair;", "", "", "input", "Ljava/io/InputStream;", "limit", "collect$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcRunner {
    public static final int $stable = 0;
    public static final ProcRunner INSTANCE = new ProcRunner();
    public static final String NO_PROXY = "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal";
    public static final int OUTPUT_LIMIT = 1048576;
    public static final String PATH = "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin";
    public static final int READ_CHUNK = 65536;

    private ProcRunner() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List argv$default(ProcRunner procRunner, SandboxDirs sandboxDirs, File file, String str, int i, boolean z, List list, List list2, List list3, int i2, Object obj) {
        List listBindArgs$default;
        if ((i2 & 128) == 0) {
            listBindArgs$default = list3;
        } else {
            listBindArgs$default = ProotDevices.bindArgs$default(ProotDevices.INSTANCE, null, 1, null);
        }
        return procRunner.argv(sandboxDirs, file, str, i, z, list, list2, listBindArgs$default);
    }

    public final List<String> argv(SandboxDirs dirs, File workspace, String cwd, int timeoutSec, boolean network, List<String> standIns, List<String> command, List<String> devices) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        Intrinsics.checkNotNullParameter(standIns, "standIns");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(devices, "devices");
        String[] strArr = new String[12];
        char c = 0;
        strArr[0] = dirs.lib("libmikarun.so").getPath();
        strArr[1] = "--timeout";
        int i = 2;
        strArr[2] = String.valueOf(timeoutSec);
        strArr[3] = "--net";
        strArr[4] = network ? "on" : "off";
        strArr[5] = "--";
        strArr[6] = dirs.lib("libproot.so").getPath();
        strArr[7] = "--kill-on-exit";
        strArr[8] = "--link2symlink";
        strArr[9] = "-0";
        strArr[10] = "-r";
        strArr[11] = dirs.getRootfs().getPath();
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) strArr), (Iterable) devices), (Iterable) CollectionsKt.listOf((Object[]) new String[]{"-b", "/proc", "-b", "/sys"}));
        List<String> $this$flatMap$iv = standIns;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            String it = (String) element$iv$iv;
            String[] strArr2 = new String[i];
            strArr2[c] = "-b";
            strArr2[1] = new File(dirs.getProcStandIns(), it).getPath() + ":/proc/" + it;
            Iterable list$iv$iv = CollectionsKt.listOf((Object[]) strArr2);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            c = 0;
            i = 2;
        }
        List listPlus2 = CollectionsKt.plus((Collection) listPlus, destination$iv$iv);
        String[] strArr3 = new String[6];
        strArr3[0] = "-b";
        strArr3[1] = workspace.getPath() + ":/workspace";
        strArr3[2] = "-b";
        strArr3[3] = dirs.getSkills().getPath() + ":/opt/mika/skills";
        strArr3[4] = "-w";
        strArr3[5] = cwd.length() == 0 ? SandboxPaths.WORKSPACE : WebLimitsKt.WORKSPACE_PREFIX + cwd;
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listPlus2, (Iterable) CollectionsKt.listOf((Object[]) strArr3)), (Iterable) command);
    }

    public static /* synthetic */ Map env$default(ProcRunner procRunner, SandboxDirs sandboxDirs, String str, String str2, String str3, String str4, int i, Object obj) {
        String str5;
        if ((i & 16) == 0) {
            str5 = str4;
        } else {
            str5 = "";
        }
        return procRunner.env(sandboxDirs, str, str2, str3, str5);
    }

    public final Map<String, String> env(SandboxDirs dirs, String bridgeName, String token, String conversationId, String proxy) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Map $this$env_u24lambda_u243 = MapsKt.createMapBuilder();
        String path = dirs.lib("libproot_loader.so").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        $this$env_u24lambda_u243.put("PROOT_LOADER", path);
        String path2 = dirs.getTmp().getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        $this$env_u24lambda_u243.put("PROOT_TMP_DIR", path2);
        $this$env_u24lambda_u243.put("HOME", "/root");
        $this$env_u24lambda_u243.put("PATH", PATH);
        $this$env_u24lambda_u243.put("LANG", "C.UTF-8");
        $this$env_u24lambda_u243.put("TMPDIR", "/tmp");
        $this$env_u24lambda_u243.put("TZ", timezone$app_githubDebug$default(INSTANCE, null, 1, null));
        if (bridgeName != null) {
        }
        if (token != null) {
        }
        $this$env_u24lambda_u243.put("MIKA_CONVERSATION", conversationId);
        if (!StringsKt.isBlank(proxy)) {
            for (String name : CollectionsKt.listOf((Object[]) new String[]{"http_proxy", "https_proxy", "all_proxy"})) {
                $this$env_u24lambda_u243.put(name, proxy);
                String upperCase = name.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                $this$env_u24lambda_u243.put(upperCase, proxy);
            }
            $this$env_u24lambda_u243.put("no_proxy", "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal");
            $this$env_u24lambda_u243.put("NO_PROXY", "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal");
        }
        return MapsKt.build($this$env_u24lambda_u243);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String timezone$app_githubDebug$default(ProcRunner procRunner, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = ProcRunner$timezone$1.INSTANCE;
        }
        return procRunner.timezone$app_githubDebug(function0);
    }

    public final String timezone$app_githubDebug(Function0<? extends ZoneId> zone) {
        Object objM13175constructorimpl;
        String str;
        StringBuilder sb;
        StringBuilder sbAppend;
        String str2;
        Intrinsics.checkNotNullParameter(zone, "zone");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(zone.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        ZoneOffset fixed = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        ZoneId z = (ZoneId) objM13175constructorimpl;
        if (z == null) {
            return "UTC";
        }
        ZoneOffset zoneOffset = z instanceof ZoneOffset ? (ZoneOffset) z : null;
        boolean z2 = false;
        if (zoneOffset == null) {
            String it = z.getId();
            Intrinsics.checkNotNull(it);
            if (!(StringsKt.startsWith$default(it, TimeZones.GMT_ID, false, 2, (Object) null) || StringsKt.startsWith$default(it, "UT", false, 2, (Object) null))) {
                it = null;
            }
            if (it != null) {
                ZoneId zoneIdNormalized = z.normalized();
                if (zoneIdNormalized instanceof ZoneOffset) {
                    fixed = (ZoneOffset) zoneIdNormalized;
                }
            }
        } else {
            fixed = zoneOffset;
        }
        if (fixed == null) {
            String id = z.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            return id;
        }
        int s = fixed.getTotalSeconds();
        if (s == 0) {
            return "UTC";
        }
        if (s % 3600 == 0) {
            int i = s / 3600;
            if (-12 <= i && i < 15) {
                z2 = true;
            }
            if (z2) {
                return "Etc/GMT" + (s > 0 ? "-" : "+") + Math.abs(s / 3600);
            }
        }
        int a = Math.abs(s);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String hm = String.format(Locale.ROOT, "%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(a / 3600), Integer.valueOf((a / 60) % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(hm, "format(...)");
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(a / 3600), Integer.valueOf((a / 60) % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        if (a % 60 != 0) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            str = String.format(Locale.ROOT, ":%02d", Arrays.copyOf(new Object[]{Integer.valueOf(a % 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "";
        }
        String posix = str3 + str;
        if (s > 0) {
            sb = new StringBuilder();
            sbAppend = sb.append("<+").append(hm);
            str2 = ">-";
        } else {
            sb = new StringBuilder();
            sbAppend = sb.append("<-").append(hm);
            str2 = ">";
        }
        return sbAppend.append(str2).append(posix).toString();
    }

    public static /* synthetic */ Pair collect$app_githubDebug$default(ProcRunner procRunner, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1048576;
        }
        return procRunner.collect$app_githubDebug(inputStream, i);
    }

    public final Pair<byte[], Long> collect$app_githubDebug(InputStream input, int limit) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        OutputCollector $this$collect_u24lambda_u246 = new OutputCollector(limit);
        $this$collect_u24lambda_u246.drain(input);
        return $this$collect_u24lambda_u246.snapshot();
    }
}
