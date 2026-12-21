package com.mibot.cap.sandbox;

import com.mibot.cap.phone.shell.AppsAfterTask;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcRunner.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/sandbox/OutputCollector;", "", "limit", "", "<init>", "(I)V", AppsAfterTask.KEY_KEPT, "Ljava/io/ByteArrayOutputStream;", "dropped", "", "drain", "", "input", "Ljava/io/InputStream;", "snapshot", "Lkotlin/Pair;", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OutputCollector {
    public static final int $stable = 8;
    private long dropped;
    private final ByteArrayOutputStream kept;
    private final int limit;

    public OutputCollector() {
        this(0, 1, null);
    }

    public OutputCollector(int limit) {
        this.limit = limit;
        this.kept = new ByteArrayOutputStream(Math.min(this.limit, 65536));
    }

    public /* synthetic */ OutputCollector(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1048576 : i);
    }

    public final void drain(InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        byte[] buf = new byte[65536];
        while (true) {
            int n = input.read(buf);
            if (n >= 0) {
                synchronized (this) {
                    int room = this.limit - this.kept.size();
                    if (room > 0) {
                        this.kept.write(buf, 0, Math.min(n, room));
                    }
                    if (n > room) {
                        this.dropped += (long) (n - Math.max(room, 0));
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                return;
            }
        }
    }

    public final synchronized Pair<byte[], Long> snapshot() {
        return TuplesKt.to(this.kept.toByteArray(), Long.valueOf(this.dropped));
    }
}
