package com.openminis.app.network;

import androidx.autofill.HintConstants;
import com.google.common.net.HttpHeaders;
import com.openminis.app.logging.AppLogger;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Authenticator;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: NetworkHttp.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\tJ\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\tJ\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/network/NetworkHttp;", "", "<init>", "()V", "TAG", "", "DEFAULT_TAG", "cache", "Ljava/util/WeakHashMap;", "Lokhttp3/OkHttpClient;", "", "Lcom/openminis/app/network/NetworkHttp$Derived;", "client", "tag", "base", "entryAuthenticator", "Lokhttp3/Authenticator;", HintConstants.AUTOFILL_HINT_PASSWORD, "entryAuthenticator$app_githubDebug", "following", "clearCacheForTest", "", "clearCacheForTest$app_githubDebug", "Derived", "EntrySelector", "FollowingSelector", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkHttp {
    public static final String DEFAULT_TAG = "default";
    private static final String TAG = "Network";
    public static final NetworkHttp INSTANCE = new NetworkHttp();
    private static final WeakHashMap<OkHttpClient, Map<String, Derived>> cache = new WeakHashMap<>();
    public static final int $stable = 8;

    private NetworkHttp() {
    }

    /* JADX INFO: compiled from: NetworkHttp.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/network/NetworkHttp$Derived;", "", "generation", "", "client", "Lokhttp3/OkHttpClient;", "<init>", "(ILokhttp3/OkHttpClient;)V", "getGeneration", "()I", "getClient", "()Lokhttp3/OkHttpClient;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Derived {
        private final OkHttpClient client;
        private final int generation;

        public static /* synthetic */ Derived copy$default(Derived derived, int i, OkHttpClient okHttpClient, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = derived.generation;
            }
            if ((i2 & 2) != 0) {
                okHttpClient = derived.client;
            }
            return derived.copy(i, okHttpClient);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OkHttpClient getClient() {
            return this.client;
        }

        public final Derived copy(int generation, OkHttpClient client) {
            Intrinsics.checkNotNullParameter(client, "client");
            return new Derived(generation, client);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Derived)) {
                return false;
            }
            Derived derived = (Derived) other;
            return this.generation == derived.generation && Intrinsics.areEqual(this.client, derived.client);
        }

        public int hashCode() {
            return (Integer.hashCode(this.generation) * 31) + this.client.hashCode();
        }

        public String toString() {
            return "Derived(generation=" + this.generation + ", client=" + this.client + ")";
        }

        public Derived(int generation, OkHttpClient client) {
            Intrinsics.checkNotNullParameter(client, "client");
            this.generation = generation;
            this.client = client;
        }

        public final OkHttpClient getClient() {
            return this.client;
        }

        public final int getGeneration() {
            return this.generation;
        }
    }

    public final OkHttpClient client(String tag, OkHttpClient base) {
        Integer httpPort;
        Map<String, Derived> map;
        Intrinsics.checkNotNullParameter(base, "base");
        String t = tag == null ? "default" : tag;
        NetworkRuntime.Snapshot snap = NetworkRuntime.INSTANCE.getSnapshot();
        SocksEndpoint ep = snap.endpoint(t);
        if (ep == null || (httpPort = ep.getHttpPort()) == null) {
            return base;
        }
        int httpPort2 = httpPort.intValue();
        synchronized (cache) {
            Map $this$getOrPut$iv = cache;
            Map<String, Derived> map2 = $this$getOrPut$iv.get(base);
            if (map2 == null) {
                map = new HashMap();
                $this$getOrPut$iv.put(base, map);
            } else {
                map = map2;
            }
            Map<String, Derived> map3 = map;
            Derived it = map3.get(t);
            if (it != null && it.getGeneration() == snap.getGeneration()) {
                return it.getClient();
            }
            OkHttpClient derived = base.newBuilder().proxySelector(new EntrySelector(httpPort2, Intrinsics.areEqual(snap.route(t), NetworkRoute.Direct.INSTANCE))).proxyAuthenticator(INSTANCE.entryAuthenticator$app_githubDebug(t, ep.getPassword())).build();
            map3.put(t, new Derived(snap.getGeneration(), derived));
            AppLogger.INSTANCE.info("Network", "[Net][Session] okhttp tag=" + t + " -> local entry (gen " + snap.getGeneration() + ")");
            return derived;
        }
    }

    public final Authenticator entryAuthenticator$app_githubDebug(final String tag, final String password) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(password, "password");
        return new Authenticator() { // from class: com.openminis.app.network.NetworkHttp$$ExternalSyntheticLambda0
            @Override // okhttp3.Authenticator
            public final Request authenticate(Route route, Response response) {
                return NetworkHttp.entryAuthenticator$lambda$3(tag, password, route, response);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request entryAuthenticator$lambda$3(String $tag, String $password, Route route, Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.request().header(HttpHeaders.PROXY_AUTHORIZATION) != null) {
            AppLogger.INSTANCE.warning("Network", "[Net][Session] local entry rejected tag=" + $tag + " (stale password?)");
            return null;
        }
        return response.request().newBuilder().header(HttpHeaders.PROXY_AUTHORIZATION, Credentials.basic$default($tag, $password, null, 4, null)).build();
    }

    /* JADX INFO: compiled from: NetworkHttp.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u0005H\u0002J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/network/NetworkHttp$EntrySelector;", "Ljava/net/ProxySelector;", "httpPort", "", "fallbackDirect", "", "<init>", "(IZ)V", "entry", "Ljava/net/Proxy;", "checkedAt", "", "alive", "entryAlive", "select", "", "uri", "Ljava/net/URI;", "connectFailed", "", "sa", "Ljava/net/SocketAddress;", "ioe", "Ljava/io/IOException;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EntrySelector extends ProxySelector {
        public static final int $stable = 8;
        private volatile boolean alive = true;
        private volatile long checkedAt;
        private final Proxy entry;
        private final boolean fallbackDirect;
        private final int httpPort;

        public EntrySelector(int httpPort, boolean fallbackDirect) {
            this.httpPort = httpPort;
            this.fallbackDirect = fallbackDirect;
            this.entry = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", this.httpPort));
        }

        private final boolean entryAlive() {
            Object objM13175constructorimpl;
            long now = System.nanoTime();
            if (now - this.checkedAt < 2000000000) {
                return this.alive;
            }
            this.checkedAt = now;
            try {
                Result.Companion companion = Result.INSTANCE;
                EntrySelector $this$entryAlive_u24lambda_u241 = this;
                Socket socket = new Socket();
                try {
                    Socket it = socket;
                    it.connect(new InetSocketAddress("127.0.0.1", $this$entryAlive_u24lambda_u241.httpPort), 300);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(socket, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(socket, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            this.alive = Result.m13182isSuccessimpl(objM13175constructorimpl);
            if (!this.alive) {
                AppLogger.INSTANCE.warning("Network", "[Net][Session] local entry 127.0.0.1:" + this.httpPort + " is gone -> " + (this.fallbackDirect ? "direct route goes direct" : "proxy/tailscale route fails until it is back") + "; restarting it");
                NetworkHub.INSTANCE.verifyEntry();
            }
            return this.alive;
        }

        @Override // java.net.ProxySelector
        public List<Proxy> select(URI uri) {
            if (entryAlive()) {
                return this.fallbackDirect ? CollectionsKt.listOf((Object[]) new Proxy[]{this.entry, Proxy.NO_PROXY}) : CollectionsKt.listOf(this.entry);
            }
            return this.fallbackDirect ? CollectionsKt.listOf(Proxy.NO_PROXY) : CollectionsKt.listOf(this.entry);
        }

        @Override // java.net.ProxySelector
        public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
            InetSocketAddress inetSocketAddress = sa instanceof InetSocketAddress ? (InetSocketAddress) sa : null;
            boolean z = false;
            if (inetSocketAddress != null && inetSocketAddress.getPort() == this.httpPort) {
                z = true;
            }
            if (z && (ioe instanceof ConnectException)) {
                this.checkedAt = 0L;
                NetworkHub.INSTANCE.verifyEntry();
            }
        }
    }

    public final OkHttpClient following(final String tag, OkHttpClient base) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(base, "base");
        ProxySelector baseSelector = base.proxySelector();
        final Authenticator baseAuth = base.proxyAuthenticator();
        return base.newBuilder().proxySelector(new FollowingSelector(tag, baseSelector)).proxyAuthenticator(new Authenticator() { // from class: com.openminis.app.network.NetworkHttp$$ExternalSyntheticLambda1
            @Override // okhttp3.Authenticator
            public final Request authenticate(Route route, Response response) {
                return NetworkHttp.following$lambda$4(tag, baseAuth, route, response);
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request following$lambda$4(String $tag, Authenticator $baseAuth, Route route, Response response) {
        Proxy proxy;
        Intrinsics.checkNotNullParameter(response, "response");
        SocksEndpoint ep = NetworkRuntime.INSTANCE.getSnapshot().endpoint($tag);
        if ((ep != null ? ep.getHttpPort() : null) != null) {
            if (((route == null || (proxy = route.proxy()) == null) ? null : proxy.type()) == Proxy.Type.HTTP) {
                SocketAddress socketAddressAddress = route.proxy().address();
                InetSocketAddress inetSocketAddress = socketAddressAddress instanceof InetSocketAddress ? (InetSocketAddress) socketAddressAddress : null;
                if (Intrinsics.areEqual(inetSocketAddress != null ? Integer.valueOf(inetSocketAddress.getPort()) : null, ep.getHttpPort())) {
                    return INSTANCE.entryAuthenticator$app_githubDebug($tag, ep.getPassword()).authenticate(route, response);
                }
            }
        }
        return $baseAuth.authenticate(route, response);
    }

    /* JADX INFO: compiled from: NetworkHttp.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/network/NetworkHttp$FollowingSelector;", "Ljava/net/ProxySelector;", "tag", "", "base", "<init>", "(Ljava/lang/String;Ljava/net/ProxySelector;)V", "current", "Lkotlin/Pair;", "", "Lcom/openminis/app/network/NetworkHttp$EntrySelector;", "entry", "select", "", "Ljava/net/Proxy;", "uri", "Ljava/net/URI;", "connectFailed", "", "sa", "Ljava/net/SocketAddress;", "ioe", "Ljava/io/IOException;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FollowingSelector extends ProxySelector {
        public static final int $stable = 8;
        private final ProxySelector base;
        private volatile Pair<Integer, EntrySelector> current;
        private final String tag;

        public FollowingSelector(String tag, ProxySelector base) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(base, "base");
            this.tag = tag;
            this.base = base;
        }

        private final EntrySelector entry() {
            Integer httpPort;
            NetworkRuntime.Snapshot snap = NetworkRuntime.INSTANCE.getSnapshot();
            SocksEndpoint ep = snap.endpoint(this.tag);
            if (ep == null || (httpPort = ep.getHttpPort()) == null) {
                return null;
            }
            int httpPort2 = httpPort.intValue();
            Pair<Integer, EntrySelector> pair = this.current;
            if (pair != null) {
                int gen = pair.component1().intValue();
                EntrySelector sel = pair.component2();
                if (gen == snap.getGeneration()) {
                    return sel;
                }
            }
            EntrySelector it = new EntrySelector(httpPort2, Intrinsics.areEqual(snap.route(this.tag), NetworkRoute.Direct.INSTANCE));
            this.current = TuplesKt.to(Integer.valueOf(snap.getGeneration()), it);
            return it;
        }

        @Override // java.net.ProxySelector
        public List<Proxy> select(URI uri) {
            List<Proxy> listSelect;
            EntrySelector entrySelectorEntry = entry();
            if (entrySelectorEntry != null && (listSelect = entrySelectorEntry.select(uri)) != null) {
                return listSelect;
            }
            List<Proxy> listSelect2 = this.base.select(uri);
            Intrinsics.checkNotNullExpressionValue(listSelect2, "select(...)");
            return listSelect2;
        }

        @Override // java.net.ProxySelector
        public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
            EntrySelector entrySelectorEntry = entry();
            if (entrySelectorEntry != null) {
                entrySelectorEntry.connectFailed(uri, sa, ioe);
            } else {
                this.base.connectFailed(uri, sa, ioe);
            }
        }
    }

    public final void clearCacheForTest$app_githubDebug() {
        synchronized (cache) {
            cache.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
