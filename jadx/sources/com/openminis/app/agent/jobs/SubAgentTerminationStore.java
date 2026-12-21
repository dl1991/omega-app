package com.openminis.app.agent.jobs;

import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubAgentTermination.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\bJ*\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\tJ\"\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\bJ\"\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\bJ\"\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u000eH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTerminationStore;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "records", "Ljava/util/LinkedHashMap;", "", "Lcom/openminis/app/agent/jobs/SubAgentTermination;", "Lkotlin/collections/LinkedHashMap;", "record", "sessionId", "begin", "", "jobId", "parentSessionId", "nowMs", "", "end", "t", "setDelivery", "delivery", "Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;", "detail", "setDeliveryForJob", "terminalForJob", "resolved", "isLive", "", "count", "", "save", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubAgentTerminationStore {
    public static final int CAPACITY = 500;
    public static final String FILE_NAME = "subagent_terminations.json";
    private static final String TAG = "SubAgentTermination";
    private final File file;
    private final LinkedHashMap<String, SubAgentTermination> records = new LinkedHashMap<>();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static volatile SubAgentTerminationStore shared = new SubAgentTerminationStore(null);

    public SubAgentTerminationStore(File file) {
        Object objM13175constructorimpl;
        this.file = file;
        File f = this.file;
        if (f == null || !f.exists()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SubAgentTerminationStore $this$_init__u24lambda_u241 = this;
            JSONObject o = new JSONObject(FilesKt.readText$default(f, null, 1, null));
            Iterator<String> itKeys = o.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                SubAgentTermination.Companion companion2 = SubAgentTermination.INSTANCE;
                JSONObject jSONObject = o.getJSONObject(k);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                SubAgentTermination it = companion2.fromJson(jSONObject);
                if (it != null) {
                    $this$_init__u24lambda_u241.records.put(k, it);
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it2 == null) {
            return;
        }
        AppLogger.INSTANCE.warning(TAG, "could not read " + f.getName() + ": " + it2.getMessage());
    }

    public final synchronized SubAgentTermination record(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this.records.get(sessionId);
    }

    public static /* synthetic */ void begin$default(SubAgentTerminationStore subAgentTerminationStore, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 8) != 0) {
            j = System.currentTimeMillis();
        }
        subAgentTerminationStore.begin(str, str2, str3, j);
    }

    public final synchronized void begin(String sessionId, String jobId, String parentSessionId, long nowMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        SubAgentTermination old = this.records.get(sessionId);
        if (old != null && Intrinsics.areEqual(old.getJobId(), jobId) && old.getReason() == SubAgentTermination.Reason.RUNNING) {
            return;
        }
        this.records.put(sessionId, new SubAgentTermination(sessionId, jobId, parentSessionId, SubAgentTermination.Reason.RUNNING, null, null, null, null, false, false, null, null, nowMs, null, 12272, null));
        save();
    }

    public final synchronized void end(SubAgentTermination t) {
        Intrinsics.checkNotNullParameter(t, "t");
        SubAgentTermination out = t;
        SubAgentTermination old = this.records.get(t.getSessionId());
        if (old != null && Intrinsics.areEqual(old.getJobId(), t.getJobId())) {
            SubAgentTermination out2 = out.copy((12287 & 1) != 0 ? out.sessionId : null, (12287 & 2) != 0 ? out.jobId : null, (12287 & 4) != 0 ? out.parentSessionId : null, (12287 & 8) != 0 ? out.reason : null, (12287 & 16) != 0 ? out.detail : null, (12287 & 32) != 0 ? out.lastTool : null, (12287 & 64) != 0 ? out.lastToolStatus : null, (12287 & 128) != 0 ? out.lastToolSummary : null, (12287 & 256) != 0 ? out.partialOutputAvailable : false, (12287 & 512) != 0 ? out.closingAttempted : false, (12287 & 1024) != 0 ? out.delivery : null, (12287 & 2048) != 0 ? out.deliveryDetail : null, (12287 & 4096) != 0 ? out.startedAtMs : old.getStartedAtMs(), (12287 & 8192) != 0 ? out.endedAtMs : null);
            out = out2.getDelivery() == null ? out2.copy((12287 & 1) != 0 ? out2.sessionId : null, (12287 & 2) != 0 ? out2.jobId : null, (12287 & 4) != 0 ? out2.parentSessionId : null, (12287 & 8) != 0 ? out2.reason : null, (12287 & 16) != 0 ? out2.detail : null, (12287 & 32) != 0 ? out2.lastTool : null, (12287 & 64) != 0 ? out2.lastToolStatus : null, (12287 & 128) != 0 ? out2.lastToolSummary : null, (12287 & 256) != 0 ? out2.partialOutputAvailable : false, (12287 & 512) != 0 ? out2.closingAttempted : false, (12287 & 1024) != 0 ? out2.delivery : old.getDelivery(), (12287 & 2048) != 0 ? out2.deliveryDetail : old.getDeliveryDetail(), (12287 & 4096) != 0 ? out2.startedAtMs : 0L, (12287 & 8192) != 0 ? out2.endedAtMs : null) : out2;
        }
        this.records.put(t.getSessionId(), out);
        save();
    }

    public static /* synthetic */ void setDelivery$default(SubAgentTerminationStore subAgentTerminationStore, String str, SubAgentTermination.Delivery delivery, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        subAgentTerminationStore.setDelivery(str, delivery, str2);
    }

    public final synchronized void setDelivery(String sessionId, SubAgentTermination.Delivery delivery, String detail) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        SubAgentTermination t = this.records.get(sessionId);
        if (t == null) {
            return;
        }
        this.records.put(sessionId, t.copy((12287 & 1) != 0 ? t.sessionId : null, (12287 & 2) != 0 ? t.jobId : null, (12287 & 4) != 0 ? t.parentSessionId : null, (12287 & 8) != 0 ? t.reason : null, (12287 & 16) != 0 ? t.detail : null, (12287 & 32) != 0 ? t.lastTool : null, (12287 & 64) != 0 ? t.lastToolStatus : null, (12287 & 128) != 0 ? t.lastToolSummary : null, (12287 & 256) != 0 ? t.partialOutputAvailable : false, (12287 & 512) != 0 ? t.closingAttempted : false, (12287 & 1024) != 0 ? t.delivery : delivery, (12287 & 2048) != 0 ? t.deliveryDetail : detail, (12287 & 4096) != 0 ? t.startedAtMs : 0L, (12287 & 8192) != 0 ? t.endedAtMs : null));
        save();
    }

    public static /* synthetic */ void setDeliveryForJob$default(SubAgentTerminationStore subAgentTerminationStore, String str, SubAgentTermination.Delivery delivery, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        subAgentTerminationStore.setDeliveryForJob(str, delivery, str2);
    }

    public final synchronized void setDeliveryForJob(String jobId, SubAgentTermination.Delivery delivery, String detail) {
        Object element$iv;
        SubAgentTermination it;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Iterable iterableValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$firstOrNull$iv = iterableValues;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (SubAgentTermination) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getJobId(), jobId));
        SubAgentTermination t = (SubAgentTermination) element$iv;
        if (t == null) {
            return;
        }
        this.records.put(t.getSessionId(), t.copy((12287 & 1) != 0 ? t.sessionId : null, (12287 & 2) != 0 ? t.jobId : null, (12287 & 4) != 0 ? t.parentSessionId : null, (12287 & 8) != 0 ? t.reason : null, (12287 & 16) != 0 ? t.detail : null, (12287 & 32) != 0 ? t.lastTool : null, (12287 & 64) != 0 ? t.lastToolStatus : null, (12287 & 128) != 0 ? t.lastToolSummary : null, (12287 & 256) != 0 ? t.partialOutputAvailable : false, (12287 & 512) != 0 ? t.closingAttempted : false, (12287 & 1024) != 0 ? t.delivery : delivery, (12287 & 2048) != 0 ? t.deliveryDetail : detail, (12287 & 4096) != 0 ? t.startedAtMs : 0L, (12287 & 8192) != 0 ? t.endedAtMs : null));
        save();
    }

    public final synchronized SubAgentTermination terminalForJob(String jobId) {
        Object element$iv;
        SubAgentTermination it;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Iterable iterableValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$firstOrNull$iv = iterableValues;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (SubAgentTermination) element$iv;
        } while (!(Intrinsics.areEqual(it.getJobId(), jobId) && it.isTerminal()));
        return (SubAgentTermination) element$iv;
    }

    public static /* synthetic */ SubAgentTermination resolved$default(SubAgentTerminationStore subAgentTerminationStore, String str, boolean z, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return subAgentTerminationStore.resolved(str, z, j);
    }

    public final synchronized SubAgentTermination resolved(String sessionId, boolean isLive, long nowMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        SubAgentTermination t = this.records.get(sessionId);
        if (t == null) {
            return null;
        }
        if (t.getReason() != SubAgentTermination.Reason.RUNNING || isLive) {
            return t;
        }
        SubAgentTermination out = t.copy((12287 & 1) != 0 ? t.sessionId : null, (12287 & 2) != 0 ? t.jobId : null, (12287 & 4) != 0 ? t.parentSessionId : null, (12287 & 8) != 0 ? t.reason : SubAgentTermination.Reason.INTERRUPTED, (12287 & 16) != 0 ? t.detail : "the run stopped without reaching an ending (app killed or suspended)", (12287 & 32) != 0 ? t.lastTool : null, (12287 & 64) != 0 ? t.lastToolStatus : null, (12287 & 128) != 0 ? t.lastToolSummary : null, (12287 & 256) != 0 ? t.partialOutputAvailable : false, (12287 & 512) != 0 ? t.closingAttempted : false, (12287 & 1024) != 0 ? t.delivery : null, (12287 & 2048) != 0 ? t.deliveryDetail : null, (12287 & 4096) != 0 ? t.startedAtMs : 0L, (12287 & 8192) != 0 ? t.endedAtMs : Long.valueOf(nowMs));
        this.records.put(sessionId, out);
        save();
        return out;
    }

    public final synchronized int count() {
        return this.records.size();
    }

    private final void save() {
        Object objM13175constructorimpl;
        if (this.records.size() > 500) {
            Iterable iterableValues = this.records.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$sortedBy$iv = iterableValues;
            Iterable $this$forEach$iv = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.agent.jobs.SubAgentTerminationStore$save$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SubAgentTermination it = (SubAgentTermination) t;
                    SubAgentTermination it2 = (SubAgentTermination) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getStartedAtMs()), Long.valueOf(it2.getStartedAtMs()));
                }
            }), this.records.size() - 500);
            for (Object element$iv : $this$forEach$iv) {
                this.records.remove(((SubAgentTermination) element$iv).getSessionId());
            }
        }
        File f = this.file;
        if (f == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SubAgentTerminationStore $this$save_u24lambda_u247 = this;
            JSONObject o = new JSONObject();
            for (Map.Entry<String, SubAgentTermination> entry : $this$save_u24lambda_u247.records.entrySet()) {
                String k = entry.getKey();
                SubAgentTermination v = entry.getValue();
                o.put(k, v.toJson());
            }
            File tmp = new File(f.getParentFile(), f.getName() + ".tmp");
            String string = o.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.writeText$default(tmp, string, null, 2, null);
            if (!tmp.renameTo(f)) {
                String string2 = o.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                FilesKt.writeText$default(f, string2, null, 2, null);
                tmp.delete();
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "could not write " + f.getName() + ": " + it.getMessage());
        }
    }

    /* JADX INFO: compiled from: SubAgentTermination.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTerminationStore$Companion;", "", "<init>", "()V", "TAG", "", "CAPACITY", "", "FILE_NAME", "value", "Lcom/openminis/app/agent/jobs/SubAgentTerminationStore;", WebAppShortcutRepository.SCOPE_SHARED, "getShared", "()Lcom/openminis/app/agent/jobs/SubAgentTerminationStore;", "install", "", "filesDir", "Ljava/io/File;", "installForTest", "store", "installForTest$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubAgentTerminationStore getShared() {
            return SubAgentTerminationStore.shared;
        }

        public final void install(File filesDir) {
            Intrinsics.checkNotNullParameter(filesDir, "filesDir");
            SubAgentTerminationStore.shared = new SubAgentTerminationStore(new File(filesDir, SubAgentTerminationStore.FILE_NAME));
        }

        public final void installForTest$app_githubDebug(SubAgentTerminationStore store) {
            Intrinsics.checkNotNullParameter(store, "store");
            SubAgentTerminationStore.shared = store;
        }
    }
}
