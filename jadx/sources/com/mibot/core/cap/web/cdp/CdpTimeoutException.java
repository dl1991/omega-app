package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdpSession.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpTimeoutException;", "Ljava/io/IOException;", "method", "", "timeoutMs", "", "<init>", "(Ljava/lang/String;J)V", "getMethod", "()Ljava/lang/String;", "getTimeoutMs", "()J", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpTimeoutException extends IOException {
    private final String method;
    private final long timeoutMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CdpTimeoutException(String method, long timeoutMs) {
        super(method + " timed out after " + timeoutMs + "ms");
        Intrinsics.checkNotNullParameter(method, "method");
        this.method = method;
        this.timeoutMs = timeoutMs;
    }

    public final String getMethod() {
        return this.method;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }
}
