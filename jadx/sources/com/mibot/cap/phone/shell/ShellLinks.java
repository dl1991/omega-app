package com.mibot.cap.phone.shell;

import com.mibot.core.tool.LinkPolicy;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellLinks.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellLinks;", "", "<init>", "()V", "refuse", "", "action", "", "uri", "pkg", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "inUse", "", "candidates", "", "onMainScreen", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellLinks {
    public static final int $stable = 0;
    public static final ShellLinks INSTANCE = new ShellLinks();

    private ShellLinks() {
    }

    public final Integer refuse(String action, String uri, String pkg) {
        return LinkPolicy.INSTANCE.check(action, uri, pkg) != null ? 6 : null;
    }

    public final boolean inUse(List<String> candidates, Set<String> onMainScreen) {
        boolean z;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(onMainScreen, "onMainScreen");
        if (candidates.isEmpty()) {
            return true;
        }
        List<String> $this$any$iv = candidates;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (onMainScreen.contains(it)) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }
}
