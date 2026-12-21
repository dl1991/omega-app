package com.mibot.cap.sandbox;

import kotlin.Metadata;

/* JADX INFO: compiled from: SandboxBridge.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"NAME_CHARS", "", "MAX_CONNECTIONS", "", "CLIENT_TIMEOUT_MS", "WAKE_DEADLINE_MS", "", "WAKE_RETRY_MS", "TAG", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxBridgeKt {
    private static final int CLIENT_TIMEOUT_MS = 30000;
    private static final int MAX_CONNECTIONS = 4;
    private static final String NAME_CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String TAG = "SandboxBridge";
    private static final long WAKE_DEADLINE_MS = 1000;
    private static final long WAKE_RETRY_MS = 50;
}
