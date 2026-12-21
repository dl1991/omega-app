package com.mibot.core.remote;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpServer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/remote/HttpProtocolException;", "Ljava/io/IOException;", NotificationCompat.CATEGORY_STATUS, "", "message", "", "<init>", "(ILjava/lang/String;)V", "getStatus", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpProtocolException extends IOException {
    private final int status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpProtocolException(int status, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = status;
    }

    public final int getStatus() {
        return this.status;
    }
}
