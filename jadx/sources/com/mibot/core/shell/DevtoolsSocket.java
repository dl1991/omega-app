package com.mibot.core.shell;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DevtoolsSocket.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/shell/DevtoolsSocket;", "", "<init>", "()V", "PREFIX", "", "NAME", "Lkotlin/text/Regex;", HintConstants.AUTOFILL_HINT_NAME, HelperHandoff.KEY_PID, "", "pidOf", "(Ljava/lang/String;)Ljava/lang/Integer;", "procUid", NotificationCompat.CATEGORY_STATUS, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevtoolsSocket {
    public static final DevtoolsSocket INSTANCE = new DevtoolsSocket();
    private static final Regex NAME = new Regex("webview_devtools_remote_([1-9][0-9]{0,9})");
    private static final String PREFIX = "webview_devtools_remote_";

    private DevtoolsSocket() {
    }

    public final String name(int pid) {
        return PREFIX + pid;
    }

    public final Integer pidOf(String name) {
        List<String> groupValues;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(name, "name");
        MatchResult matchResultMatchEntire = NAME.matchEntire(name);
        if (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null) {
            return null;
        }
        String str = groupValues.get(1);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return null;
        }
        int it = intOrNull.intValue();
        if (it > 0) {
            return intOrNull;
        }
        return null;
    }

    public final Integer procUid(String status) {
        Object element$iv;
        String strRemovePrefix;
        String string;
        String str;
        String it;
        Intrinsics.checkNotNullParameter(status, "status");
        Iterator<String> it2 = StringsKt.lineSequence(status).iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (String) element$iv;
        } while (!StringsKt.startsWith$default(it, "Uid:", false, 2, (Object) null));
        String str2 = (String) element$iv;
        if (str2 == null || (strRemovePrefix = StringsKt.removePrefix(str2, (CharSequence) "Uid:")) == null || (string = StringsKt.trim((CharSequence) strRemovePrefix).toString()) == null) {
            return null;
        }
        List<String> listSplit = new Regex("\\s+").split(string, 0);
        if (listSplit == null || (str = (String) CollectionsKt.firstOrNull((List) listSplit)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str);
    }
}
