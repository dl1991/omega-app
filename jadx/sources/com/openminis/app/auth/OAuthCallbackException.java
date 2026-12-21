package com.openminis.app.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthCallbackServer.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/auth/OAuthCallbackException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "callbackError", "Lcom/openminis/app/auth/OAuthCallbackError;", "message", "", "<init>", "(Lcom/openminis/app/auth/OAuthCallbackError;Ljava/lang/String;)V", "getCallbackError", "()Lcom/openminis/app/auth/OAuthCallbackError;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthCallbackException extends Exception {
    public static final int $stable = 0;
    private final OAuthCallbackError callbackError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OAuthCallbackException(OAuthCallbackError callbackError, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(callbackError, "callbackError");
        Intrinsics.checkNotNullParameter(message, "message");
        this.callbackError = callbackError;
    }

    public final OAuthCallbackError getCallbackError() {
        return this.callbackError;
    }
}
