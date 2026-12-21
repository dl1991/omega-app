package com.mibot.core.remote;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteTasks.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\bH&J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u001c\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH&J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH&J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\bH&R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/remote/RemoteTasks;", "", "fileAccess", "Lcom/mibot/core/remote/RemoteTaskFiles;", "getFileAccess", "()Lcom/mibot/core/remote/RemoteTaskFiles;", "scope", "owner", "", RootControl.KEY_START, "Lcom/mibot/core/remote/StartOutcome;", "goal", "conversation", "requestId", "attachments", "", "get", "Lcom/mibot/core/remote/RemoteTask;", "id", "list", "limit", "", "page", "Lcom/mibot/core/remote/RemoteTaskPage;", "before", "answer", "", "text", "steer", "cancel", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RemoteTasks {
    boolean answer(String id, String text);

    boolean cancel(String id);

    RemoteTask get(String id);

    RemoteTaskFiles getFileAccess();

    List<RemoteTask> list(int limit);

    RemoteTaskPage page(int limit, String before);

    RemoteTasks scope(String owner);

    StartOutcome start(String goal, String conversation, String requestId, List<String> attachments);

    String steer(String id, String text);

    /* JADX INFO: compiled from: RemoteTasks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static RemoteTaskFiles getFileAccess(RemoteTasks $this) {
            return null;
        }

        public static RemoteTasks scope(RemoteTasks $this, String owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return $this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StartOutcome start$default(RemoteTasks remoteTasks, String str, String str2, String str3, List list, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                list = CollectionsKt.emptyList();
            }
            return remoteTasks.start(str, str2, str3, list);
        }

        public static RemoteTaskPage page(RemoteTasks $this, int limit, String before) {
            return new RemoteTaskPage($this.list(limit), null, 2, null);
        }

        public static /* synthetic */ RemoteTaskPage page$default(RemoteTasks remoteTasks, int i, String str, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: page");
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            return remoteTasks.page(i, str);
        }
    }
}
