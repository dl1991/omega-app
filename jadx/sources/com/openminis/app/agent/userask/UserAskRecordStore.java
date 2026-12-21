package com.openminis.app.agent.userask;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\r\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0017J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001c\u0010\u001e\u001a\u00020\u000f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u0019j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0015`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecordStore;", "Lcom/openminis/app/agent/userask/UserAskRecords;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "all", "", "", "Lcom/openminis/app/agent/userask/UserAskRecord;", "save", "", "r", "remove", "requestId", "onAskChanged", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "flushPending", "flushPending$app_githubDebug", "pendingChanges", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "purge", "nowMs", "", "write", "map", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskRecordStore implements UserAskRecords {
    public static final String KEY = "userAsk.records.v1";
    public static final String PREFS = "user_ask_records";
    private final LinkedHashMap<String, PendingAsk> pendingChanges;
    private final SharedPreferences prefs;
    public static final int $stable = 8;
    private static final ExecutorService writer = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.openminis.app.agent.userask.UserAskRecordStore$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return UserAskRecordStore.writer$lambda$7(runnable);
        }
    });

    public UserAskRecordStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        this.pendingChanges = new LinkedHashMap<>();
    }

    @Override // com.openminis.app.agent.userask.UserAskRecords
    public UserAskRecord record(String requestId) {
        return UserAskRecords.DefaultImpls.record(this, requestId);
    }

    @Override // com.openminis.app.agent.userask.UserAskRecords
    public synchronized Map<String, UserAskRecord> all() {
        Object objM13175constructorimpl;
        Object obj = null;
        String raw = this.prefs.getString(KEY, null);
        if (raw == null) {
            return MapsKt.emptyMap();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            UserAskRecordStore userAskRecordStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(raw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
            obj = objM13175constructorimpl;
        }
        final JSONObject obj2 = (JSONObject) obj;
        if (obj2 == null) {
            return MapsKt.emptyMap();
        }
        Iterator<String> itKeys = obj2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        return MapsKt.toMap(SequencesKt.mapNotNull(SequencesKt.asSequence(itKeys), new Function1() { // from class: com.openminis.app.agent.userask.UserAskRecordStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return UserAskRecordStore.all$lambda$2(obj2, (String) obj3);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair all$lambda$2(JSONObject $obj, String k) {
        UserAskRecord it;
        JSONObject p0 = $obj.optJSONObject(k);
        if (p0 == null || (it = UserAskRecord.INSTANCE.fromJson(p0)) == null) {
            return null;
        }
        return TuplesKt.to(k, it);
    }

    @Override // com.openminis.app.agent.userask.UserAskRecords
    public synchronized void save(UserAskRecord r) {
        Intrinsics.checkNotNullParameter(r, "r");
        this.pendingChanges.remove(r.getAsk().getRequestId());
        write(MapsKt.plus(all(), TuplesKt.to(r.getAsk().getRequestId(), r)));
    }

    @Override // com.openminis.app.agent.userask.UserAskRecords
    public synchronized void remove(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.pendingChanges.remove(requestId);
        Map<String, UserAskRecord> mapAll = all();
        if (mapAll.containsKey(requestId)) {
            write(MapsKt.minus(mapAll, requestId));
        }
    }

    @Override // com.openminis.app.agent.userask.UserAskRecords
    public void onAskChanged(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        boolean sync = ask.getConsumed() || ask.getState().isTerminal();
        synchronized (this) {
            this.pendingChanges.put(ask.getRequestId(), ask);
            Unit unit = Unit.INSTANCE;
        }
        if (sync) {
            flushPending$app_githubDebug();
        } else {
            writer.execute(new Runnable() { // from class: com.openminis.app.agent.userask.UserAskRecordStore$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    UserAskRecordStore.onAskChanged$lambda$5(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAskChanged$lambda$5(UserAskRecordStore this$0) {
        try {
            Result.Companion companion = Result.INSTANCE;
            this$0.flushPending$app_githubDebug();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void flushPending$app_githubDebug() {
        if (this.pendingChanges.isEmpty()) {
            return;
        }
        Collection<PendingAsk> collectionValues = this.pendingChanges.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List<PendingAsk> batch = CollectionsKt.toList(collectionValues);
        this.pendingChanges.clear();
        Map<String, UserAskRecord> mutableMap = MapsKt.toMutableMap(all());
        boolean changed = false;
        for (PendingAsk ask : batch) {
            UserAskRecord cur = mutableMap.get(ask.getRequestId());
            if (cur != null) {
                if (ask.getConsumed()) {
                    mutableMap.remove(ask.getRequestId());
                } else {
                    mutableMap.put(ask.getRequestId(), UserAskRecord.copy$default(cur, ask, null, null, false, 14, null));
                }
                changed = true;
            }
        }
        if (changed) {
            write(mutableMap);
        }
    }

    @Override // com.openminis.app.agent.userask.UserAskRecords
    public synchronized void purge(long nowMs) {
        write(UserAskRecovery.INSTANCE.purge(all(), nowMs));
    }

    private final void write(Map<String, UserAskRecord> map) throws JSONException {
        if (map.isEmpty()) {
            this.prefs.edit().remove(KEY).commit();
            return;
        }
        JSONObject obj = new JSONObject();
        for (Map.Entry<String, UserAskRecord> entry : map.entrySet()) {
            String k = entry.getKey();
            UserAskRecord v = entry.getValue();
            obj.put(k, v.toJson());
        }
        this.prefs.edit().putString(KEY, obj.toString()).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread writer$lambda$7(Runnable r) {
        Thread $this$writer_u24lambda_u247_u24lambda_u246 = new Thread(r, "UserAskRecordWriter");
        $this$writer_u24lambda_u247_u24lambda_u246.setDaemon(true);
        return $this$writer_u24lambda_u247_u24lambda_u246;
    }
}
