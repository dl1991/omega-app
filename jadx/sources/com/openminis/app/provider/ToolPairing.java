package com.openminis.app.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ToolPairing.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/provider/ToolPairing;", "", "<init>", "()V", "key", "", "id", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolPairing {
    public static final int $stable = 0;
    public static final ToolPairing INSTANCE = new ToolPairing();

    private ToolPairing() {
    }

    public final String key(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int sep = StringsKt.indexOf$default((CharSequence) id, '|', 0, false, 6, (Object) null);
        if (sep < 0) {
            return id;
        }
        String strSubstring = id.substring(0, sep);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
