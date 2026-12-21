package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSink;
import com.openminis.app.data.session.SessionStorage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordOrder.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/RecordOrder;", "Lcom/mibot/core/record/RunSink;", "sink", "<init>", "(Lcom/mibot/core/record/RunSink;)V", "pending", "", "Lcom/mibot/core/record/RunEvent$Observed;", "observed", "", "e", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/record/RunEvent;", SessionStorage.MEDIA_DIR, "mediaId", "", "png", "", "flush", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordOrder implements RunSink {
    private final List<RunEvent.Observed> pending;
    private final RunSink sink;

    public RecordOrder(RunSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        this.pending = new ArrayList();
    }

    public final void observed(RunEvent.Observed e) {
        Intrinsics.checkNotNullParameter(e, "e");
        synchronized (this.pending) {
            this.pending.add(e);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.mibot.core.record.RunSink
    public void event(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!(e instanceof RunEvent.ModelReply) && !(e instanceof RunEvent.ToolResult)) {
            flush();
        }
        this.sink.event(e);
        if (e instanceof RunEvent.ToolResult) {
            flush();
        }
    }

    @Override // com.mibot.core.record.RunSink
    public void media(int mediaId, byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        this.sink.media(mediaId, png);
    }

    private final void flush() {
        Iterable out;
        synchronized (this.pending) {
            out = CollectionsKt.toList(this.pending);
            this.pending.clear();
        }
        Iterable $this$forEach$iv = out;
        RunSink runSink = this.sink;
        for (Object element$iv : $this$forEach$iv) {
            RunEvent p0 = (RunEvent) element$iv;
            runSink.event(p0);
        }
    }
}
