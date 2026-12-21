package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.openminis.app.MinisApp;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.MikaBrowserAdapter;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.sandbox.ExecutionCoordinator;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.ChatViewModelStore;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: BrowserCliPools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008f\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\u000b0\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\u000b0\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u000b0\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0015H\u0000¢\u0006\u0002\b\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/sandbox/offload/BrowserCliPools;", "", "<init>", "()V", "TAG", "", "fallbackPools", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/openminis/app/browser/BrowserTabPool;", "choose", "Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution;", "P", "callerSid", "mountedSid", "liveVm", "Lkotlin/Function1;", "fallback", "sessionExists", "", "create", "shared", "Lkotlin/Function0;", "choose$app_githubDebug", "resolve", "app", "Lcom/openminis/app/MinisApp;", "release", "", "sessionId", "Resolution", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserCliPools {
    private static final String TAG = "BrowserCliPools";
    public static final BrowserCliPools INSTANCE = new BrowserCliPools();
    private static final ConcurrentHashMap<String, BrowserTabPool> fallbackPools = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private BrowserCliPools() {
    }

    /* JADX INFO: compiled from: BrowserCliPools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution;", "P", "", "Found", "SessionGone", "Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution$Found;", "Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution$SessionGone;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Resolution<P> {

        /* JADX INFO: compiled from: BrowserCliPools.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution$Found;", "P", "Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution;", "pool", "via", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getPool", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getVia", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution$Found;", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Found<P> implements Resolution<P> {
            public static final int $stable = 0;
            private final P pool;
            private final String via;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Found copy$default(Found found, Object obj, String str, int i, Object obj2) {
                if ((i & 1) != 0) {
                    obj = found.pool;
                }
                if ((i & 2) != 0) {
                    str = found.via;
                }
                return found.copy(obj, str);
            }

            public final P component1() {
                return this.pool;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getVia() {
                return this.via;
            }

            public final Found<P> copy(P pool, String via) {
                Intrinsics.checkNotNullParameter(via, "via");
                return new Found<>(pool, via);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Found)) {
                    return false;
                }
                Found found = (Found) other;
                return Intrinsics.areEqual(this.pool, found.pool) && Intrinsics.areEqual(this.via, found.via);
            }

            public int hashCode() {
                return ((this.pool == null ? 0 : this.pool.hashCode()) * 31) + this.via.hashCode();
            }

            public String toString() {
                return "Found(pool=" + this.pool + ", via=" + this.via + ")";
            }

            public Found(P p, String via) {
                Intrinsics.checkNotNullParameter(via, "via");
                this.pool = p;
                this.via = via;
            }

            public final P getPool() {
                return this.pool;
            }

            public final String getVia() {
                return this.via;
            }
        }

        /* JADX INFO: compiled from: BrowserCliPools.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution$SessionGone;", "Lcom/openminis/app/sandbox/offload/BrowserCliPools$Resolution;", "", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SessionGone implements Resolution {
            public static final int $stable = 0;
            private final String sessionId;

            public static /* synthetic */ SessionGone copy$default(SessionGone sessionGone, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sessionGone.sessionId;
                }
                return sessionGone.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            public final SessionGone copy(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return new SessionGone(sessionId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SessionGone) && Intrinsics.areEqual(this.sessionId, ((SessionGone) other).sessionId);
            }

            public int hashCode() {
                return this.sessionId.hashCode();
            }

            public String toString() {
                return "SessionGone(sessionId=" + this.sessionId + ")";
            }

            public SessionGone(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                this.sessionId = sessionId;
            }

            public final String getSessionId() {
                return this.sessionId;
            }
        }
    }

    public final <P> Resolution<P> choose$app_githubDebug(String callerSid, String mountedSid, Function1<? super String, ? extends P> liveVm, Function1<? super String, ? extends P> fallback, Function1<? super String, Boolean> sessionExists, Function1<? super String, ? extends P> create, Function0<? extends P> shared) {
        Object it;
        Intrinsics.checkNotNullParameter(liveVm, "liveVm");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Intrinsics.checkNotNullParameter(sessionExists, "sessionExists");
        Intrinsics.checkNotNullParameter(create, "create");
        Intrinsics.checkNotNullParameter(shared, "shared");
        if (callerSid == null) {
            return new Resolution.Found(shared.invoke(), "shared(no-session)");
        }
        Object it2 = liveVm.invoke(callerSid);
        if (it2 != null) {
            return new Resolution.Found(it2, "vm");
        }
        String owner = mountedSid == null ? callerSid : mountedSid;
        if (!Intrinsics.areEqual(owner, callerSid) && (it = liveVm.invoke(owner)) != null) {
            return new Resolution.Found(it, "vm(mounted)");
        }
        Object it3 = fallback.invoke(owner);
        if (it3 != null) {
            return new Resolution.Found(it3, "fallback");
        }
        return !((Boolean) sessionExists.invoke(owner)).booleanValue() ? new Resolution.SessionGone(owner) : new Resolution.Found(create.invoke(owner), "fallback(new)");
    }

    public final Resolution<BrowserTabPool> resolve(final MinisApp app, String callerSid) {
        String mounted;
        Intrinsics.checkNotNullParameter(app, "app");
        if (callerSid != null) {
            String it = ExecutionCoordinator.INSTANCE.mountedSessionIdFor(callerSid);
            mounted = it;
        } else {
            mounted = null;
        }
        return choose$app_githubDebug(callerSid, mounted, new Function1() { // from class: com.openminis.app.sandbox.offload.BrowserCliPools$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return BrowserCliPools.resolve$lambda$4((String) obj);
            }
        }, new Function1() { // from class: com.openminis.app.sandbox.offload.BrowserCliPools$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return BrowserCliPools.resolve$lambda$5((String) obj);
            }
        }, new Function1() { // from class: com.openminis.app.sandbox.offload.BrowserCliPools$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrowserCliPools.resolve$lambda$7(app, (String) obj));
            }
        }, new Function1() { // from class: com.openminis.app.sandbox.offload.BrowserCliPools$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return BrowserCliPools.resolve$lambda$10(app, (String) obj);
            }
        }, new Function0() { // from class: com.openminis.app.sandbox.offload.BrowserCliPools$$ExternalSyntheticLambda5
            public final Object invoke() {
                return app.getSharedBrowserTabPool();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserTabPool resolve$lambda$4(String sid) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        ChatViewModel chatViewModelExisting = ChatViewModelStore.INSTANCE.existing(sid);
        if (chatViewModelExisting != null) {
            return chatViewModelExisting.getBrowserTabPool();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserTabPool resolve$lambda$5(String sid) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        return fallbackPools.get(sid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolve$lambda$7(MinisApp $app, String sid) {
        Object obj;
        Intrinsics.checkNotNullParameter(sid, "sid");
        ChatRepository chatRepositoryOrNull = $app.getChatRepositoryOrNull();
        ChatDao dao = chatRepositoryOrNull != null ? chatRepositoryOrNull.getDao$app_githubDebug() : null;
        if (dao == null) {
            return false;
        }
        BrowserCliPools browserCliPools = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Boolean.valueOf(BuildersKt.runBlocking$default((CoroutineContext) null, new BrowserCliPools$resolve$3$1$1(dao, sid, null), 1, (Object) null) != null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserTabPool resolve$lambda$10(MinisApp $app, String sid) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        ConcurrentMap $this$getOrPut$iv = fallbackPools;
        BrowserTabPool browserTabPool = $this$getOrPut$iv.get(sid);
        if (browserTabPool == null) {
            Log.i(TAG, "fallback browser pool for session " + StringsKt.take(sid, 8) + " (no live chat view model)");
            BrowserTabPool it = new BrowserTabPool((Context) $app, (MikaBrowserAdapter) null, 2, (DefaultConstructorMarker) null);
            it.setSession(sid);
            browserTabPool = it;
            BrowserTabPool browserTabPoolPutIfAbsent = $this$getOrPut$iv.putIfAbsent(sid, browserTabPool);
            if (browserTabPoolPutIfAbsent != null) {
                browserTabPool = browserTabPoolPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(browserTabPool, "getOrPut(...)");
        return browserTabPool;
    }

    public final void release(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        final BrowserTabPool pool = fallbackPools.remove(sessionId);
        if (pool == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.openminis.app.sandbox.offload.BrowserCliPools$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                pool.destroyAllTabs();
            }
        });
        Log.i(TAG, "released fallback browser pool for session " + StringsKt.take(sessionId, 8));
    }
}
