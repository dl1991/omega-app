package com.openminis.app.sandbox;

import kotlin.Metadata;

/* JADX INFO: compiled from: NativeOffload.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/sandbox/PeerCheck;", "", "<init>", "()V", "allowed", "", "peerUid", "", "myUid", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PeerCheck {
    public static final int $stable = 0;
    public static final PeerCheck INSTANCE = new PeerCheck();

    private PeerCheck() {
    }

    public final boolean allowed(int peerUid, int myUid) {
        return peerUid >= 0 && peerUid == myUid;
    }
}
