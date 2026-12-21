package com.openminis.app.provider.openai;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import okhttp3.Connection;

/* JADX INFO: compiled from: OpenAIProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/provider/openai/CallWatchState;", "", "<init>", "()V", "uploadDoneAtNanos", "Ljava/util/concurrent/atomic/AtomicLong;", "getUploadDoneAtNanos", "()Ljava/util/concurrent/atomic/AtomicLong;", "connection", "Ljava/util/concurrent/atomic/AtomicReference;", "Lokhttp3/Connection;", "getConnection", "()Ljava/util/concurrent/atomic/AtomicReference;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CallWatchState {
    private final AtomicLong uploadDoneAtNanos = new AtomicLong(0);
    private final AtomicReference<Connection> connection = new AtomicReference<>(null);

    public final AtomicLong getUploadDoneAtNanos() {
        return this.uploadDoneAtNanos;
    }

    public final AtomicReference<Connection> getConnection() {
        return this.connection;
    }
}
