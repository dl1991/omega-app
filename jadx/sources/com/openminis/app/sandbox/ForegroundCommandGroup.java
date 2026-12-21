package com.openminis.app.sandbox;

import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ForegroundCommandGroup.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/sandbox/ForegroundCommandGroup;", "", "<init>", "()V", "SETSID", "", "wrap", DshToolRegistry.COMMAND_TOOL, "marker", "setsidAvailable", "", "wrapForFreshProcess", "", "statusPath", "FRESH_RUNNER", "pgidMarkerPrefix", "parsePgid", "", "text", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "killGroupCommand", "pgid", "shellIsReusableAfterTimeout", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForegroundCommandGroup {
    public static final int $stable = 0;
    public static final String FRESH_RUNNER = "printf '%s' \"$$\" > \"$2.pid\"; /bin/sh -c \"$1\"; rc=$?; printf '%s' \"$rc\" > \"$2\"; exit $rc";
    public static final ForegroundCommandGroup INSTANCE = new ForegroundCommandGroup();
    public static final String SETSID = "/usr/bin/setsid";

    private ForegroundCommandGroup() {
    }

    public static /* synthetic */ String wrap$default(ForegroundCommandGroup foregroundCommandGroup, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return foregroundCommandGroup.wrap(str, str2, z);
    }

    public final String wrap(String command, String marker, boolean setsidAvailable) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (!setsidAvailable) {
            return command + "\necho \"__MINIS_DONE_" + marker + "_EXIT_$?__\"\n";
        }
        String quoted = StringsKt.replace$default(command, "'", "'\\''", false, 4, (Object) null);
        StringBuilder $this$wrap_u24lambda_u240 = new StringBuilder();
        $this$wrap_u24lambda_u240.append(SETSID);
        $this$wrap_u24lambda_u240.append(" sh -c 'echo \"__MINIS_PGID_");
        $this$wrap_u24lambda_u240.append(marker);
        $this$wrap_u24lambda_u240.append("_$(awk \"{print \\$5}\" /proc/self/stat)__\"; ");
        $this$wrap_u24lambda_u240.append(quoted);
        $this$wrap_u24lambda_u240.append("'\n");
        $this$wrap_u24lambda_u240.append("echo \"__MINIS_DONE_" + marker + "_EXIT_$?__\"\n");
        return $this$wrap_u24lambda_u240.toString();
    }

    public final List<String> wrapForFreshProcess(String command, String statusPath) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(statusPath, "statusPath");
        return CollectionsKt.listOf((Object[]) new String[]{SETSID, "/bin/sh", "-c", FRESH_RUNNER, "sh", command, statusPath});
    }

    public final String pgidMarkerPrefix(String marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        return "__MINIS_PGID_" + marker + "_";
    }

    public final Integer parsePgid(String text, String marker) {
        int pgid;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(marker, "marker");
        String prefix = pgidMarkerPrefix(marker);
        int start = StringsKt.indexOf$default((CharSequence) text, prefix, 0, false, 6, (Object) null);
        if (start < 0) {
            return null;
        }
        int from = prefix.length() + start;
        int end = StringsKt.indexOf$default((CharSequence) text, DshToolRegistry.SEP, from, false, 4, (Object) null);
        if (end < 0) {
            return null;
        }
        String strSubstring = text.substring(from, end);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) strSubstring).toString());
        if (intOrNull == null || (pgid = intOrNull.intValue()) <= 1) {
            return null;
        }
        return Integer.valueOf(pgid);
    }

    public final String killGroupCommand(int pgid) {
        return "/usr/bin/setsid sh -c 'kill -TERM -" + pgid + " 2>/dev/null; sleep 1; kill -KILL -" + pgid + " 2>/dev/null' >/dev/null 2>&1 &\n";
    }

    public final boolean shellIsReusableAfterTimeout() {
        return false;
    }
}
