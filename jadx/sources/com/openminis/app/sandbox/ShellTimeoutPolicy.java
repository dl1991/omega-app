package com.openminis.app.sandbox;

import androidx.webkit.ProxyConfig;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShellTimeoutPolicy.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\rJ\f\u0010\u0014\u001a\u00020\u0015*\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/ShellTimeoutPolicy;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "QUICK_TIMEOUT_MS", "NETWORK_TIMEOUT_MS", "INSTALL_TIMEOUT_MS", "BUILD_TIMEOUT_MS", "LONG_RUNNING_TIMEOUT_MS", "quickPrefixes", "", "", "networkPrefixes", "installTokens", "buildPrefixes", "longRunningPrefixes", "forCommand", DshToolRegistry.COMMAND_TOOL, "containsInstallSubcommand", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellTimeoutPolicy {
    public static final long BUILD_TIMEOUT_MS = 1200000;
    public static final long DEFAULT_TIMEOUT_MS = 600000;
    public static final long INSTALL_TIMEOUT_MS = 600000;
    public static final long LONG_RUNNING_TIMEOUT_MS = 1800000;
    public static final long NETWORK_TIMEOUT_MS = 180000;
    public static final long QUICK_TIMEOUT_MS = 60000;
    public static final ShellTimeoutPolicy INSTANCE = new ShellTimeoutPolicy();
    private static final Set<String> quickPrefixes = SetsKt.setOf((Object[]) new String[]{"ls", "cat", "head", "tail", "wc", "grep", "rg", "egrep", "fgrep", "sed", "awk", "tr", "cut", "sort", "uniq", "find", "echo", "printf", "pwd", "which", "whoami", "id", "env", "date", "basename", "dirname", "file", "stat", "du", "df", "mkdir", "rmdir", "touch", "chmod", "chown", "cp", "mv", "rm", "ln"});
    private static final Set<String> networkPrefixes = SetsKt.setOf((Object[]) new String[]{"ping", "dig", "nslookup", "host", "traceroute", "curl", "wget", ProxyConfig.MATCH_HTTP, "ssh", "scp", "rsync"});
    private static final Set<String> installTokens = SetsKt.setOf((Object[]) new String[]{"apk", "apt", "apt-get", "yum", "dnf", "pacman", "brew", "pip", "pip3", "pipx", "npm", "pnpm", "yarn", "bun", "gem", "bundle", "go get", "go install"});
    private static final Set<String> buildPrefixes = SetsKt.setOf((Object[]) new String[]{"make", "gmake", "ninja", "cmake", "cargo", "rustc", "go build", "go test", "gradle", "gradlew", "mvn", "webpack", "vite", "rollup", "esbuild", "tsc", "swc", "babel"});
    private static final Set<String> longRunningPrefixes = SetsKt.setOf((Object[]) new String[]{"watch", "node --watch", "npm run dev", "npm run start", "npm start", "python -m http.server", "serve", "http-server"});
    public static final int $stable = 8;

    private ShellTimeoutPolicy() {
    }

    public final long forCommand(String command) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(command, "command");
        String trimmed = StringsKt.trim((CharSequence) command).toString();
        if (trimmed.length() == 0) {
            return 600000L;
        }
        String lower = trimmed.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        String firstSegment = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(lower, "&&", (String) null, 2, (Object) null), "||", (String) null, 2, (Object) null), ";", (String) null, 2, (Object) null)).toString();
        String firstToken = StringsKt.substringBefore$default(firstSegment, ' ', (String) null, 2, (Object) null);
        Iterable $this$any$iv = longRunningPrefixes;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.startsWith$default(firstSegment, it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return 1800000L;
        }
        Iterable $this$any$iv2 = buildPrefixes;
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it3 = $this$any$iv2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    Object element$iv2 = it3.next();
                    String it4 = (String) element$iv2;
                    if (StringsKt.startsWith$default(firstSegment, it4, false, 2, (Object) null)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return BUILD_TIMEOUT_MS;
        }
        Iterable $this$any$iv3 = installTokens;
        if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
            Iterator it5 = $this$any$iv3.iterator();
            while (true) {
                if (it5.hasNext()) {
                    Object element$iv3 = it5.next();
                    String it6 = (String) element$iv3;
                    if (StringsKt.startsWith$default(firstSegment, it6, false, 2, (Object) null) && INSTANCE.containsInstallSubcommand(firstSegment)) {
                        z3 = true;
                        break;
                    }
                } else {
                    z3 = false;
                    break;
                }
            }
        } else {
            z3 = false;
        }
        if (z3) {
            return 600000L;
        }
        if (networkPrefixes.contains(firstToken)) {
            return 180000L;
        }
        return quickPrefixes.contains(firstToken) ? 60000L : 600000L;
    }

    private final boolean containsInstallSubcommand(String $this$containsInstallSubcommand) {
        boolean z;
        Iterable installVerbs = CollectionsKt.listOf((Object[]) new String[]{"install", "add", "get", "update", "upgrade"});
        Iterable $this$any$iv = installVerbs;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) $this$containsInstallSubcommand, (CharSequence) (StringUtils.SPACE + it2), false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z || StringsKt.startsWith$default($this$containsInstallSubcommand, "apk ", false, 2, (Object) null) || StringsKt.startsWith$default($this$containsInstallSubcommand, "pip install", false, 2, (Object) null);
    }
}
