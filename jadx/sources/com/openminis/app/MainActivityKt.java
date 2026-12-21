package com.openminis.app;

import kotlin.Metadata;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"KEY_CURRENT_CHAT_SESSION_ID", "", "keepScreenOnNeedsChange", "", "flags", "", "want", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MainActivityKt {
    private static final String KEY_CURRENT_CHAT_SESSION_ID = "minis.current_chat_session_id";

    public static final boolean keepScreenOnNeedsChange(int flags, boolean want) {
        boolean on = (flags & 128) != 0;
        return on != want;
    }
}
