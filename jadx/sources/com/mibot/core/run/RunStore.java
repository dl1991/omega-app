package com.mibot.core.run;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/run/RunStore;", "", "save", "", "record", "Lcom/mibot/core/run/StoredRun;", "get", "id", "Lcom/mibot/core/run/RunId;", "get-LN6NqYw", "(Ljava/lang/String;)Lcom/mibot/core/run/StoredRun;", "all", "", "interruptUnfinished", "live", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunStore {
    List<StoredRun> all();

    /* JADX INFO: renamed from: get-LN6NqYw */
    StoredRun mo8822getLN6NqYw(String id);

    List<StoredRun> interruptUnfinished(Set<RunId> live);

    void save(StoredRun record);

    /* JADX INFO: compiled from: RunStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List interruptUnfinished$default(RunStore runStore, Set set, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: interruptUnfinished");
            }
            if ((i & 1) != 0) {
                set = SetsKt.emptySet();
            }
            return runStore.interruptUnfinished(set);
        }

        public static List<StoredRun> interruptUnfinished(RunStore $this, Set<RunId> live) {
            Intrinsics.checkNotNullParameter(live, "live");
            Iterable $this$filter$iv = $this.all();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                StoredRun it = (StoredRun) element$iv$iv;
                if ((Intrinsics.areEqual(it.getPhase(), RunPhase.Ended.INSTANCE) || Intrinsics.areEqual(it.getPhase(), RunPhase.Interrupted.INSTANCE) || live.contains(RunId.m8824boximpl(it.m8840getIdEeC5jE()))) ? false : true) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List interrupted = (List) destination$iv$iv;
            List $this$forEach$iv = interrupted;
            for (Object element$iv : $this$forEach$iv) {
                StoredRun it2 = (StoredRun) element$iv;
                $this.save(it2.m8839copygVqJj3Q((16375 & 1) != 0 ? it2.id : null, (16375 & 2) != 0 ? it2.threadId : null, (16375 & 4) != 0 ? it2.goal : null, (16375 & 8) != 0 ? it2.phase : RunPhase.Interrupted.INSTANCE, (16375 & 16) != 0 ? it2.reply : null, (16375 & 32) != 0 ? it2.deliveryId : null, (16375 & 64) != 0 ? it2.roundInProgress : false, (16375 & 128) != 0 ? it2.triggerWindowKey : null, (16375 & 256) != 0 ? it2.runSucceeded : null, (16375 & 512) != 0 ? it2.channelPeer : null, (16375 & 1024) != 0 ? it2.channelMessageId : null, (16375 & 2048) != 0 ? it2.userText : null, (16375 & 4096) != 0 ? it2.followUpId : null, (16375 & 8192) != 0 ? it2.recordId : null));
            }
            return interrupted;
        }
    }
}
