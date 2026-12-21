package com.openminis.app.sandbox;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandlerStub.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/HandlerStub;", "", "<init>", "()V", "LEGACY_CONTENT", "", "EXIT_UNAVAILABLE", "", "content", HintConstants.AUTOFILL_HINT_NAME, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandlerStub {
    public static final int $stable = 0;
    public static final int EXIT_UNAVAILABLE = 69;
    public static final HandlerStub INSTANCE = new HandlerStub();
    public static final String LEGACY_CONTENT = "#!/bin/sh\nexit 0\n";

    private HandlerStub() {
    }

    public final String content(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "#!/bin/sh\necho \"" + name + ": unavailable - Omega could not start its native offload service. Restart the Omega app and try again.\" >&2\nexit 69\n";
    }
}
