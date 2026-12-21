package com.openminis.app.sandbox;

import kotlin.Metadata;

/* JADX INFO: compiled from: NativeOffload.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"canSetCloseOnExec", "", "sdkInt", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NativeOffloadKt {
    public static final boolean canSetCloseOnExec(int sdkInt) {
        return sdkInt >= 30;
    }
}
