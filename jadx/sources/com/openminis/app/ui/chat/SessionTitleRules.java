package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionTitleRules.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0018\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/SessionTitleRules;", "", "<init>", "()V", "display", "", "stored", "untitled", "autoTitleMayReplace", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionTitleRules {
    public static final int $stable = 0;
    public static final SessionTitleRules INSTANCE = new SessionTitleRules();

    private SessionTitleRules() {
    }

    public final String display(String stored, String untitled) {
        Intrinsics.checkNotNullParameter(untitled, "untitled");
        if (stored != null) {
            String str = !StringsKt.isBlank(stored) ? stored : null;
            if (str != null) {
                return str;
            }
        }
        return untitled;
    }

    public final boolean autoTitleMayReplace(String stored, String untitled) {
        Intrinsics.checkNotNullParameter(untitled, "untitled");
        String str = stored;
        return (str == null || StringsKt.isBlank(str)) || Intrinsics.areEqual(stored, untitled);
    }
}
