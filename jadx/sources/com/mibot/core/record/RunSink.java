package com.mibot.core.record;

import androidx.core.app.NotificationCompat;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.session.SessionStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunSink.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/mibot/core/record/RunSink;", "", NotificationCompat.CATEGORY_EVENT, "", "e", "Lcom/mibot/core/record/RunEvent;", SessionStorage.MEDIA_DIR, "mediaId", "", "png", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunSink {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    void event(RunEvent e);

    void media(int mediaId, byte[] png);

    /* JADX INFO: compiled from: RunSink.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void media(RunSink $this, int mediaId, byte[] png) {
            Intrinsics.checkNotNullParameter(png, "png");
        }
    }

    /* JADX INFO: compiled from: RunSink.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/record/RunSink$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/mibot/core/record/RunSink;", "getNONE", "()Lcom/mibot/core/record/RunSink;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final RunSink NONE = new RunSink() { // from class: com.mibot.core.record.RunSink$Companion$NONE$1
            @Override // com.mibot.core.record.RunSink
            public void media(int mediaId, byte[] png) {
                RunSink.DefaultImpls.media(this, mediaId, png);
            }

            @Override // com.mibot.core.record.RunSink
            public void event(RunEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }
        };

        private Companion() {
        }

        public final RunSink getNONE() {
            return NONE;
        }
    }
}
