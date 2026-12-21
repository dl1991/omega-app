package com.openminis.app.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SessionBadgeStore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u0005J \u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020#J\u0016\u0010$\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0005J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050'2\u0006\u0010(\u001a\u00020\nJ\u0014\u0010)\u001a\u00020\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050'J \u0010+\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\nH\u0002J\u0018\u0010-\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0011H\u0002J@\u0010.\u001a\u00020\u001b26\u0010/\u001a2\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f00H\u0002J*\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\f2\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0002JF\u00104\u001a8\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u000f0\u000f052\u0006\u00102\u001a\u00020\fH\u0002JF\u00106\u001a8\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u000f0\u000f052\u0006\u00107\u001a\u00020\u0005H\u0002J\"\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u00107\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u000f0\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u0006:"}, d2 = {"Lcom/openminis/app/service/SessionBadgeStore;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY", "KEY_V2", "NO_STAMP", "", "prefs", "Landroid/content/SharedPreferences;", "_byId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "Lcom/openminis/app/service/SessionBadgeStore$SessionBadgeState;", "byId", "Lkotlinx/coroutines/flow/StateFlow;", "getById", "()Lkotlinx/coroutines/flow/StateFlow;", "stamps", "_revision", "revision", "getRevision", "init", "", "context", "Landroid/content/Context;", "headFor", "sessionId", "push", "state", "restamp", "", "remove", "clear", "freshCornerBadgeSessionIds", "", "windowMillis", "reconcileInterruptedSessions", "interruptedIds", "putStamp", MainScreenWatch.KEY_AT, "dropStamp", "mutate", "block", "Lkotlin/Function1;", "persistToDisk", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "map", "loadFromDisk", "Lkotlin/Pair;", "decodeV2", "raw", "decodeV1", "SessionBadgeState", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionBadgeStore {
    private static final String KEY = "badge_state_by_session";
    private static final String KEY_V2 = "badge_state_by_session_v2";
    private static final long NO_STAMP = 0;
    private static final String PREFS = "session_badge_store";
    private static final String TAG = "SessionBadgeStore";
    private static volatile SharedPreferences prefs;
    public static final SessionBadgeStore INSTANCE = new SessionBadgeStore();
    private static final MutableStateFlow<Map<String, List<SessionBadgeState>>> _byId = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, List<SessionBadgeState>>> byId = FlowKt.asStateFlow(_byId);
    private static volatile Map<String, ? extends Map<SessionBadgeState, Long>> stamps = MapsKt.emptyMap();
    private static final MutableStateFlow<Long> _revision = StateFlowKt.MutableStateFlow(0L);
    private static final StateFlow<Long> revision = FlowKt.asStateFlow(_revision);
    public static final int $stable = 8;

    private SessionBadgeStore() {
    }

    /* JADX INFO: compiled from: SessionBadgeStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/service/SessionBadgeStore$SessionBadgeState;", "", "<init>", "(Ljava/lang/String;I)V", "PAUSED", "ICLOUD_SYNCING", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum SessionBadgeState {
        PAUSED,
        ICLOUD_SYNCING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<SessionBadgeState> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<Map<String, List<SessionBadgeState>>> getById() {
        return byId;
    }

    public final StateFlow<Long> getRevision() {
        return revision;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefs != null) {
            return;
        }
        SharedPreferences p = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        prefs = p;
        Intrinsics.checkNotNull(p);
        Pair<Map<String, List<SessionBadgeState>>, Map<String, Map<SessionBadgeState, Long>>> pairLoadFromDisk = loadFromDisk(p);
        Map<String, List<SessionBadgeState>> mapComponent1 = pairLoadFromDisk.component1();
        Map<String, Map<SessionBadgeState, Long>> mapComponent2 = pairLoadFromDisk.component2();
        synchronized (this) {
            _byId.setValue(mapComponent1);
            stamps = mapComponent2;
            Unit unit = Unit.INSTANCE;
        }
        Log.d(TAG, "init: restored " + mapComponent1.size() + " sessions with badges, " + mapComponent2.size() + " stamped");
    }

    public final SessionBadgeState headFor(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        List<SessionBadgeState> list = _byId.getValue().get(sessionId);
        if (list != null) {
            return (SessionBadgeState) CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public static /* synthetic */ void push$default(SessionBadgeStore sessionBadgeStore, String str, SessionBadgeState sessionBadgeState, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        sessionBadgeStore.push(str, sessionBadgeState, z);
    }

    public final void push(final String sessionId, final SessionBadgeState state, final boolean restamp) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(state, "state");
        mutate(new Function1() { // from class: com.openminis.app.service.SessionBadgeStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionBadgeStore.push$lambda$2(sessionId, state, restamp, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map push$lambda$2(String $sessionId, SessionBadgeState $state, boolean $restamp, Map current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List q = (List) current.get($sessionId);
        if (q == null) {
            q = CollectionsKt.emptyList();
        }
        Map<SessionBadgeState, Long> map = stamps.get($sessionId);
        Long existing = map != null ? map.get($state) : null;
        if ($restamp || existing == null) {
            INSTANCE.putStamp($sessionId, $state, System.currentTimeMillis());
        }
        if (CollectionsKt.firstOrNull(q) == $state) {
            return ($restamp || existing == null) ? new HashMap(current) : current;
        }
        Iterable $this$filter$iv = q;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SessionBadgeState it = (SessionBadgeState) element$iv$iv;
            if (it != $state) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List deduped = (List) destination$iv$iv;
        return MapsKt.plus(current, TuplesKt.to($sessionId, CollectionsKt.plus((Collection) CollectionsKt.listOf($state), (Iterable) deduped)));
    }

    public final void remove(final String sessionId, final SessionBadgeState state) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(state, "state");
        mutate(new Function1() { // from class: com.openminis.app.service.SessionBadgeStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionBadgeStore.remove$lambda$4(sessionId, state, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map remove$lambda$4(String $sessionId, SessionBadgeState $state, Map current) {
        Intrinsics.checkNotNullParameter(current, "current");
        Iterable q = (List) current.get($sessionId);
        if (q == null) {
            return current;
        }
        Iterable $this$filter$iv = q;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SessionBadgeState it = (SessionBadgeState) element$iv$iv;
            if (it != $state) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List updated = (List) destination$iv$iv;
        INSTANCE.dropStamp($sessionId, $state);
        return updated.isEmpty() ? MapsKt.minus((Map<? extends String, ? extends V>) current, $sessionId) : MapsKt.plus(current, TuplesKt.to($sessionId, updated));
    }

    public final void clear(final String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        mutate(new Function1() { // from class: com.openminis.app.service.SessionBadgeStore$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionBadgeStore.clear$lambda$5(sessionId, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map clear$lambda$5(String $sessionId, Map current) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (!current.containsKey($sessionId)) {
            return current;
        }
        if (stamps.containsKey($sessionId)) {
            stamps = MapsKt.minus(stamps, $sessionId);
            MutableStateFlow<Long> mutableStateFlow = _revision;
            mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        }
        return MapsKt.minus((Map<? extends String, ? extends V>) current, $sessionId);
    }

    public final Set<String> freshCornerBadgeSessionIds(long windowMillis) {
        long cutoff = System.currentTimeMillis() - windowMillis;
        Map<String, List<SessionBadgeState>> value = _byId.getValue();
        Map<String, ? extends Map<SessionBadgeState, Long>> map = stamps;
        if (value.isEmpty()) {
            return SetsKt.emptySet();
        }
        HashSet out = new HashSet();
        for (Map.Entry<String, List<SessionBadgeState>> entry : value.entrySet()) {
            String sid = entry.getKey();
            Iterable iterable = (List) entry.getValue();
            Map<SessionBadgeState, Long> map2 = map.get(sid);
            if (map2 != null) {
                Iterable $this$any$iv = iterable;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        SessionBadgeState st = (SessionBadgeState) element$iv;
                        Long l = map2.get(st);
                        if ((l != null ? l.longValue() : Long.MIN_VALUE) >= cutoff) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    out.add(sid);
                }
            }
        }
        return out;
    }

    public final void reconcileInterruptedSessions(final Set<String> interruptedIds) {
        Intrinsics.checkNotNullParameter(interruptedIds, "interruptedIds");
        mutate(new Function1() { // from class: com.openminis.app.service.SessionBadgeStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionBadgeStore.reconcileInterruptedSessions$lambda$8(interruptedIds, (Map) obj);
            }
        });
        Log.d(TAG, "reconcileInterruptedSessions: " + interruptedIds.size() + " interrupted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map reconcileInterruptedSessions$lambda$8(Set $interruptedIds, Map current) {
        Intrinsics.checkNotNullParameter(current, "current");
        Map next = MapsKt.toMutableMap(current);
        Iterator it = $interruptedIds.iterator();
        while (it.hasNext()) {
            String sid = (String) it.next();
            List q = (List) next.get(sid);
            if (q == null) {
                q = CollectionsKt.emptyList();
            }
            if (CollectionsKt.firstOrNull(q) != SessionBadgeState.PAUSED && !q.contains(SessionBadgeState.PAUSED)) {
                next.put(sid, CollectionsKt.plus((Collection) CollectionsKt.listOf(SessionBadgeState.PAUSED), (Iterable) q));
                Map<SessionBadgeState, Long> map = stamps.get(sid);
                if ((map != null ? map.get(SessionBadgeState.PAUSED) : null) == null) {
                    INSTANCE.putStamp(sid, SessionBadgeState.PAUSED, System.currentTimeMillis());
                }
            }
        }
        List<String> iterIds = CollectionsKt.toList(next.keySet());
        for (String sid2 : iterIds) {
            List q2 = (List) next.get(sid2);
            if (q2 != null) {
                if (q2.contains(SessionBadgeState.PAUSED) && !$interruptedIds.contains(sid2)) {
                    List $this$filter$iv = q2;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        SessionBadgeState it2 = (SessionBadgeState) element$iv$iv;
                        if (it2 != SessionBadgeState.PAUSED) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    ArrayList arrayList = (List) destination$iv$iv;
                    INSTANCE.dropStamp(sid2, SessionBadgeState.PAUSED);
                    if (arrayList.isEmpty()) {
                        next.remove(sid2);
                    } else {
                        next.put(sid2, arrayList);
                    }
                }
            }
        }
        return next;
    }

    private final void putStamp(String sessionId, SessionBadgeState state, long at) {
        Map<SessionBadgeState, Long> mapEmptyMap = stamps.get(sessionId);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map perState = MapsKt.plus(mapEmptyMap, TuplesKt.to(state, Long.valueOf(at)));
        stamps = MapsKt.plus(stamps, TuplesKt.to(sessionId, perState));
        MutableStateFlow<Long> mutableStateFlow = _revision;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
    }

    private final void dropStamp(String sessionId, SessionBadgeState state) {
        Map<SessionBadgeState, Long> map = stamps.get(sessionId);
        if (map != null && map.containsKey(state)) {
            Map updated = MapsKt.minus(map, state);
            stamps = updated.isEmpty() ? MapsKt.minus(stamps, sessionId) : MapsKt.plus(stamps, TuplesKt.to(sessionId, updated));
            MutableStateFlow<Long> mutableStateFlow = _revision;
            mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        }
    }

    private final void mutate(Function1<? super Map<String, ? extends List<? extends SessionBadgeState>>, ? extends Map<String, ? extends List<? extends SessionBadgeState>>> block) {
        synchronized (this) {
            Map<String, List<SessionBadgeState>> value = _byId.getValue();
            Map<String, List<SessionBadgeState>> map = (Map) block.invoke(value);
            if (map == value) {
                return;
            }
            _byId.setValue(map);
            SharedPreferences it = prefs;
            if (it != null) {
                INSTANCE.persistToDisk(it, map);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void persistToDisk(SharedPreferences p, Map<String, ? extends List<? extends SessionBadgeState>> map) {
        Object objM13175constructorimpl;
        final Map<String, ? extends Map<SessionBadgeState, Long>> map2 = stamps;
        String encoded = CollectionsKt.joinToString$default(map.entrySet(), ";", null, null, 0, null, new Function1() { // from class: com.openminis.app.service.SessionBadgeStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionBadgeStore.persistToDisk$lambda$12(map2, (Map.Entry) obj);
            }
        }, 30, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            SessionBadgeStore sessionBadgeStore = this;
            p.edit().putString(KEY_V2, encoded).apply();
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "persist failed: " + it.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence persistToDisk$lambda$12(Map $ts, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String id = (String) entry.getKey();
        List q = (List) entry.getValue();
        final Map perState = (Map) $ts.get(id);
        return id + "=" + CollectionsKt.joinToString$default(q, ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.service.SessionBadgeStore$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionBadgeStore.persistToDisk$lambda$12$lambda$11(perState, (SessionBadgeStore.SessionBadgeState) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence persistToDisk$lambda$12$lambda$11(Map $perState, SessionBadgeState it) {
        Long l;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.name() + ":" + (($perState == null || (l = (Long) $perState.get(it)) == null) ? 0L : l.longValue());
    }

    private final Pair<Map<String, List<SessionBadgeState>>, Map<String, Map<SessionBadgeState, Long>>> loadFromDisk(SharedPreferences p) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            SessionBadgeStore sessionBadgeStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl(p.getString(KEY_V2, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String rawV2 = (String) objM13175constructorimpl;
        String str = rawV2;
        if (!(str == null || StringsKt.isBlank(str))) {
            return decodeV2(rawV2);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SessionBadgeStore sessionBadgeStore2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(p.getString(KEY, null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        String rawV1 = (String) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
        String str2 = rawV1;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return TuplesKt.to(MapsKt.emptyMap(), MapsKt.emptyMap());
        }
        Map<String, List<SessionBadgeState>> mapDecodeV1 = decodeV1(rawV1);
        Log.d(TAG, "loadFromDisk: migrated " + mapDecodeV1.size() + " sessions from v1 (unstamped → stale)");
        return TuplesKt.to(mapDecodeV1, MapsKt.emptyMap());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f0  */
    private final Pair<Map<String, List<SessionBadgeState>>, Map<String, Map<SessionBadgeState, Long>>> decodeV2(String raw) {
        String strSubstring;
        Object objM13175constructorimpl;
        long at;
        LinkedHashMap queues = new LinkedHashMap();
        LinkedHashMap ts = new LinkedHashMap();
        int i = 1;
        int i2 = 0;
        for (String entry : StringsKt.split$default((CharSequence) raw, new char[]{';'}, false, 0, 6, (Object) null)) {
            int eq = StringsKt.indexOf$default((CharSequence) entry, '=', 0, false, 6, (Object) null);
            if (eq <= 0) {
                i = 1;
                i2 = 0;
            } else if (eq != StringsKt.getLastIndex(entry)) {
                String id = entry.substring(i2, eq);
                Intrinsics.checkNotNullExpressionValue(id, "substring(...)");
                ArrayList arrayList = new ArrayList();
                LinkedHashMap perState = new LinkedHashMap();
                String strSubstring2 = entry.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                char[] cArr = new char[i];
                cArr[i2] = AbstractJsonLexerKt.COMMA;
                for (String token : StringsKt.split$default((CharSequence) strSubstring2, cArr, false, 0, 6, (Object) null)) {
                    int colon = StringsKt.lastIndexOf$default((CharSequence) token, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                    if (colon > 0) {
                        strSubstring = token.substring(i2, colon);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        strSubstring = token;
                    }
                    String name = strSubstring;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SessionBadgeStore sessionBadgeStore = this;
                        objM13175constructorimpl = Result.m13175constructorimpl(SessionBadgeState.valueOf(name));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    SessionBadgeState state = (SessionBadgeState) objM13175constructorimpl;
                    if (state != null) {
                        arrayList.add(state);
                        if (colon > 0) {
                            String strSubstring3 = token.substring(colon + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            Long longOrNull = StringsKt.toLongOrNull(strSubstring3);
                            if (longOrNull != null) {
                                at = longOrNull.longValue();
                            } else {
                                at = 0;
                            }
                        } else {
                            at = 0;
                        }
                        if (at != 0) {
                            perState.put(state, Long.valueOf(at));
                        }
                        i2 = 0;
                    }
                }
                if (arrayList.isEmpty()) {
                    i = 1;
                    i2 = 0;
                } else {
                    queues.put(id, arrayList);
                    if (!perState.isEmpty()) {
                        ts.put(id, perState);
                    }
                    i = 1;
                    i2 = 0;
                }
            }
        }
        return TuplesKt.to(queues, ts);
    }

    private final Map<String, List<SessionBadgeState>> decodeV1(String raw) {
        int i;
        Object objM13175constructorimpl;
        Collection destination$iv$iv;
        int i2 = 0;
        Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) raw, new char[]{';'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String entry = (String) element$iv$iv$iv;
            int eq = StringsKt.indexOf$default((CharSequence) entry, '=', 0, false, 6, (Object) null);
            Pair pair = null;
            if (eq <= 0 || eq == StringsKt.getLastIndex(entry)) {
                i = i2;
            } else {
                String id = entry.substring(i2, eq);
                Intrinsics.checkNotNullExpressionValue(id, "substring(...)");
                String strSubstring = entry.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                i = 0;
                Iterable $this$mapNotNull$iv2 = StringsKt.split$default((CharSequence) strSubstring, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                    String name = (String) element$iv$iv$iv2;
                    SessionBadgeStore sessionBadgeStore = INSTANCE;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(SessionBadgeState.valueOf(name));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    SessionBadgeState sessionBadgeState = (SessionBadgeState) objM13175constructorimpl;
                    if (sessionBadgeState != null) {
                        destination$iv$iv = destination$iv$iv3;
                        destination$iv$iv.add(sessionBadgeState);
                    } else {
                        destination$iv$iv = destination$iv$iv3;
                    }
                    destination$iv$iv3 = destination$iv$iv;
                }
                List q = (List) destination$iv$iv3;
                if (!q.isEmpty()) {
                    pair = TuplesKt.to(id, q);
                }
            }
            if (pair != null) {
                destination$iv$iv2.add(pair);
            }
            i2 = i;
        }
        return MapsKt.toMap((List) destination$iv$iv2);
    }
}
