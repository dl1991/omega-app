package com.mibot.core.chatgpt;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptAuth.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/chatgpt/SignInException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/chatgpt/SignInFailure;", "detail", "", "cause", "", "code", "<init>", "(Lcom/mibot/core/chatgpt/SignInFailure;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "getReason", "()Lcom/mibot/core/chatgpt/SignInFailure;", "getCode", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignInException extends Exception {
    private final String code;
    private final SignInFailure reason;

    public /* synthetic */ SignInException(SignInFailure signInFailure, String str, Throwable th, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(signInFailure, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : th, (i & 8) != 0 ? null : str2);
    }

    public final String getCode() {
        return this.code;
    }

    public final SignInFailure getReason() {
        return this.reason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignInException(SignInFailure reason, String detail, Throwable cause, String code) {
        super(detail.length() == 0 ? reason.name() : reason.name() + ": " + detail, cause);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.reason = reason;
        this.code = code;
    }
}
