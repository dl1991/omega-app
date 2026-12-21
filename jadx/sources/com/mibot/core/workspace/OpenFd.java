package com.mibot.core.workspace;

import com.mibot.core.observation.ObservationKt;
import java.io.Closeable;
import java.nio.channels.FileChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: FdSys.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/mibot/core/workspace/OpenFd;", "Ljava/io/Closeable;", "realPath", "", "stat", "Lcom/mibot/core/workspace/FdStat;", "channel", "Ljava/nio/channels/FileChannel;", "truncate", "", "size", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OpenFd extends Closeable {
    FileChannel channel();

    String realPath();

    FdStat stat();

    void truncate(long size);
}
