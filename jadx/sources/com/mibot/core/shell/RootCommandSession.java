package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.ShellTransparentNet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootCommandSession.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\fH\u0000¢\u0006\u0002\b\u000eJ\u0016\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/shell/RootCommandSession;", "", "<init>", "()V", "SYSTEM_SHELL", "", "androidScript", "getAndroidScript", "()Ljava/lang/String;", "script", ShellTransparentNet.SHELL_TAG, "setsid", "", "kill", "script$core", "available", DshToolRegistry.COMMAND_TOOL, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCommandSession {
    public static final RootCommandSession INSTANCE = new RootCommandSession();
    private static final String SYSTEM_SHELL = "/system/bin/sh";
    private static final String androidScript = INSTANCE.script$core(SYSTEM_SHELL, CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf("/system/bin/setsid"), CollectionsKt.listOf((Object[]) new String[]{"/system/bin/toybox", "setsid"})}), CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf("/system/bin/kill"), CollectionsKt.listOf("kill"), CollectionsKt.listOf((Object[]) new String[]{"/system/bin/toybox", "kill"})}));

    private RootCommandSession() {
    }

    public final String getAndroidScript() {
        return androidScript;
    }

    public final String script$core(String shell, List<? extends List<String>> setsid, List<? extends List<String>> kill) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(setsid, "setsid");
        Intrinsics.checkNotNullParameter(kill, "kill");
        List<? extends List<String>> $this$all$iv = setsid;
        boolean z3 = false;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it.next();
                List it2 = (List) element$iv;
                if (it2.isEmpty()) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            List<? extends List<String>> $this$all$iv2 = kill;
            if (!($this$all$iv2 instanceof Collection) || !$this$all$iv2.isEmpty()) {
                Iterator it3 = $this$all$iv2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    List it4 = (List) element$iv2;
                    if (it4.isEmpty()) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
            }
            if (z2) {
                z3 = true;
            }
        }
        if (!z3) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String supervisor = "set +m\ngroup=$$\nexec 3<&0\n\"$3\" -c \"$1\" </dev/null 3<&- &\nchild=$!\n(\n    IFS= read -r stop <&3\n    $2 -s KILL -- \"-$group\" 2>/dev/null\n) &\nwatcher=$!\nexec 3<&-\nwait \"$child\"\nstatus=$?\n$2 -s KILL -- \"$watcher\" 2>/dev/null\nwait \"$watcher\" 2>/dev/null\nexit \"$status\"";
        StringBuilder b = new StringBuilder();
        b.append("mika_supervise='").append("set +m\ngroup=$$\nexec 3<&0\n\"$3\" -c \"$1\" </dev/null 3<&- &\nchild=$!\n(\n    IFS= read -r stop <&3\n    $2 -s KILL -- \"-$group\" 2>/dev/null\n) &\nwatcher=$!\nexec 3<&-\nwait \"$child\"\nstatus=$?\n$2 -s KILL -- \"$watcher\" 2>/dev/null\nwait \"$watcher\" 2>/dev/null\nexit \"$status\"").append("'; mika_kill=; ");
        int index = 0;
        Iterator it5 = kill.iterator();
        while (true) {
            String str = "if ";
            if (!it5.hasNext()) {
                break;
            }
            Object item$iv = it5.next();
            int index$iv = index + 1;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String supervisor2 = supervisor;
            List<String> list = (List) item$iv;
            String invocation = CollectionsKt.joinToString$default(list, StringUtils.SPACE, null, null, 0, null, null, 62, null);
            if (index != 0) {
                str = "elif ";
            }
            b.append(str).append(INSTANCE.available(list)).append(" && ").append(invocation).append(" -s 0 -- \"$$\" >/dev/null 2>&1; then ").append("mika_kill=\"").append(invocation).append("\"; ");
            index = index$iv;
            supervisor = supervisor2;
        }
        if (!kill.isEmpty()) {
            b.append("fi; ");
        }
        if (!setsid.isEmpty()) {
            b.append("if [ -n \"$mika_kill\" ]; then ");
            List<? extends List<String>> $this$forEachIndexed$iv = setsid;
            int $i$f$forEachIndexed = 0;
            int index$iv2 = 0;
            for (Object item$iv2 : $this$forEachIndexed$iv) {
                int index$iv3 = index$iv2 + 1;
                if (index$iv2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<String> list2 = (List) item$iv2;
                String invocation2 = CollectionsKt.joinToString$default(list2, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                b.append(index$iv2 == 0 ? "if " : "elif ").append(INSTANCE.available(list2)).append(" && ").append(invocation2).append(" -w \"").append(shell).append("\" -c 'exit 0' </dev/null >/dev/null 2>&1; then ").append("exec ").append(invocation2).append(" -w \"").append(shell).append("\" -c \"$mika_supervise\" mika-root \"$c\" \"$mika_kill\" \"").append(shell).append("\"; ");
                index$iv2 = index$iv3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                $i$f$forEachIndexed = $i$f$forEachIndexed;
            }
            b.append("fi; fi; ");
        }
        b.append("exec \"").append(shell).append("\" -c \"$c\" </dev/null");
        String string = b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String available(List<String> command) {
        if (StringsKt.startsWith$default((CharSequence) command.get(0), IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return "[ -x " + ((Object) command.get(0)) + " ]";
        }
        return "command -v " + ((Object) command.get(0)) + " >/dev/null 2>&1";
    }
}
