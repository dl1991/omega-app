package com.openminis.app.network;

import androidx.autofill.HintConstants;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkRuntime.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nJ\u001a\u0010\u0019\u001a\u00020\u00112\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0010J\r\u0010\u001b\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR \u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/network/NetworkRuntime;", "", "<init>", "()V", "TAG", "", "BLOCKED_PORT", "", "BLOCKED_PASSWORD", "value", "Lcom/openminis/app/network/NetworkRuntime$Snapshot;", "snapshot", "getSnapshot", "()Lcom/openminis/app/network/NetworkRuntime$Snapshot;", "listeners", "", "Lkotlin/Function1;", "", "providerTag", "instanceId", "endpoint", "Lcom/openminis/app/network/SocksEndpoint;", "tag", "publish", HelperHandoff.KEY_NEXT, "addListener", "l", "resetForTest", "resetForTest$app_githubDebug", "Snapshot", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkRuntime {
    public static final String BLOCKED_PASSWORD = "entry-down";
    public static final int BLOCKED_PORT = 1;
    private static final String TAG = "Network";
    public static final NetworkRuntime INSTANCE = new NetworkRuntime();
    private static volatile Snapshot snapshot = new Snapshot(null, null, null, false, null, null, 0, false, 255, null);
    private static final List<Function1<Snapshot, Unit>> listeners = new ArrayList();
    public static final int $stable = 8;

    private NetworkRuntime() {
    }

    /* JADX INFO: compiled from: NetworkRuntime.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006J\u0010\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010 \u001a\u00020\u0006J\b\u0010#\u001a\u00020\u0006H\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003Jn\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017¨\u00061"}, d2 = {"Lcom/openminis/app/network/NetworkRuntime$Snapshot;", "", "port", "", "httpPort", HintConstants.AUTOFILL_HINT_PASSWORD, "", "tailscaleEnabled", "", "defaultRoute", "tagRoutes", "", "generation", "entryDown", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;IZ)V", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHttpPort", "getPassword", "()Ljava/lang/String;", "getTailscaleEnabled", "()Z", "getDefaultRoute", "getTagRoutes", "()Ljava/util/Map;", "getGeneration", "()I", "getEntryDown", "route", "Lcom/openminis/app/network/NetworkRoute;", "tag", "endpoint", "Lcom/openminis/app/network/SocksEndpoint;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;IZ)Lcom/openminis/app/network/NetworkRuntime$Snapshot;", "equals", "other", "hashCode", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        public static final int $stable = 8;
        private final String defaultRoute;
        private final boolean entryDown;
        private final int generation;
        private final Integer httpPort;
        private final String password;
        private final Integer port;
        private final Map<String, String> tagRoutes;
        private final boolean tailscaleEnabled;

        public Snapshot() {
            this(null, null, null, false, null, null, 0, false, 255, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, Integer num, Integer num2, String str, boolean z, String str2, Map map, int i, boolean z2, int i2, Object obj) {
            return snapshot.copy((i2 & 1) != 0 ? snapshot.port : num, (i2 & 2) != 0 ? snapshot.httpPort : num2, (i2 & 4) != 0 ? snapshot.password : str, (i2 & 8) != 0 ? snapshot.tailscaleEnabled : z, (i2 & 16) != 0 ? snapshot.defaultRoute : str2, (i2 & 32) != 0 ? snapshot.tagRoutes : map, (i2 & 64) != 0 ? snapshot.generation : i, (i2 & 128) != 0 ? snapshot.entryDown : z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getHttpPort() {
            return this.httpPort;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getTailscaleEnabled() {
            return this.tailscaleEnabled;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDefaultRoute() {
            return this.defaultRoute;
        }

        public final Map<String, String> component6() {
            return this.tagRoutes;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getGeneration() {
            return this.generation;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getEntryDown() {
            return this.entryDown;
        }

        public final Snapshot copy(Integer port, Integer httpPort, String password, boolean tailscaleEnabled, String defaultRoute, Map<String, String> tagRoutes, int generation, boolean entryDown) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(defaultRoute, "defaultRoute");
            Intrinsics.checkNotNullParameter(tagRoutes, "tagRoutes");
            return new Snapshot(port, httpPort, password, tailscaleEnabled, defaultRoute, tagRoutes, generation, entryDown);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.port, snapshot.port) && Intrinsics.areEqual(this.httpPort, snapshot.httpPort) && Intrinsics.areEqual(this.password, snapshot.password) && this.tailscaleEnabled == snapshot.tailscaleEnabled && Intrinsics.areEqual(this.defaultRoute, snapshot.defaultRoute) && Intrinsics.areEqual(this.tagRoutes, snapshot.tagRoutes) && this.generation == snapshot.generation && this.entryDown == snapshot.entryDown;
        }

        public int hashCode() {
            return ((((((((((((((this.port == null ? 0 : this.port.hashCode()) * 31) + (this.httpPort != null ? this.httpPort.hashCode() : 0)) * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.tailscaleEnabled)) * 31) + this.defaultRoute.hashCode()) * 31) + this.tagRoutes.hashCode()) * 31) + Integer.hashCode(this.generation)) * 31) + Boolean.hashCode(this.entryDown);
        }

        public Snapshot(Integer port, Integer httpPort, String password, boolean tailscaleEnabled, String defaultRoute, Map<String, String> tagRoutes, int generation, boolean entryDown) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(defaultRoute, "defaultRoute");
            Intrinsics.checkNotNullParameter(tagRoutes, "tagRoutes");
            this.port = port;
            this.httpPort = httpPort;
            this.password = password;
            this.tailscaleEnabled = tailscaleEnabled;
            this.defaultRoute = defaultRoute;
            this.tagRoutes = tagRoutes;
            this.generation = generation;
            this.entryDown = entryDown;
        }

        public /* synthetic */ Snapshot(Integer num, Integer num2, String str, boolean z, String str2, Map map, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) == 0 ? num2 : null, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "direct" : str2, (i2 & 32) != 0 ? MapsKt.emptyMap() : map, (i2 & 64) != 0 ? 0 : i, (i2 & 128) == 0 ? z2 : false);
        }

        public final Integer getPort() {
            return this.port;
        }

        public final Integer getHttpPort() {
            return this.httpPort;
        }

        public final String getPassword() {
            return this.password;
        }

        public final boolean getTailscaleEnabled() {
            return this.tailscaleEnabled;
        }

        public final String getDefaultRoute() {
            return this.defaultRoute;
        }

        public final Map<String, String> getTagRoutes() {
            return this.tagRoutes;
        }

        public final int getGeneration() {
            return this.generation;
        }

        public final boolean getEntryDown() {
            return this.entryDown;
        }

        public final NetworkRoute route(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            NetworkRoute.Companion companion = NetworkRoute.INSTANCE;
            String str = this.tagRoutes.get(tag);
            if (str == null) {
                str = "default";
            }
            NetworkRoute r = companion.parse(str);
            if (!Intrinsics.areEqual(r, NetworkRoute.FollowDefault.INSTANCE)) {
                return r;
            }
            NetworkRoute it = NetworkRoute.INSTANCE.parse(this.defaultRoute);
            return Intrinsics.areEqual(it, NetworkRoute.FollowDefault.INSTANCE) ? NetworkRoute.Direct.INSTANCE : it;
        }

        public final SocksEndpoint endpoint(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (this.entryDown) {
                if (Intrinsics.areEqual(route(tag), NetworkRoute.Direct.INSTANCE)) {
                    return null;
                }
                return new SocksEndpoint(1, tag, NetworkRuntime.BLOCKED_PASSWORD, 1);
            }
            Integer num = this.port;
            if (num == null) {
                return null;
            }
            int p = num.intValue();
            if (this.password.length() == 0) {
                return null;
            }
            if (!Intrinsics.areEqual(route(tag), NetworkRoute.Direct.INSTANCE) || this.tailscaleEnabled) {
                return new SocksEndpoint(p, tag, this.password, this.httpPort);
            }
            return null;
        }

        public String toString() {
            Object obj;
            int i = this.generation;
            if (this.entryDown) {
                obj = "DOWN";
            } else {
                obj = this.port;
                if (obj == null) {
                    obj = "off";
                }
            }
            Integer num = this.httpPort;
            return "Snapshot(gen=" + i + ", entry=" + obj + ", http=" + (num != null ? num : "off") + ", tailscale=" + this.tailscaleEnabled + ", default=" + this.defaultRoute + ", tags=" + this.tagRoutes.size() + ")";
        }
    }

    public final Snapshot getSnapshot() {
        return snapshot;
    }

    public final String providerTag(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return "prov:" + instanceId;
    }

    public final SocksEndpoint endpoint(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return snapshot.endpoint(tag);
    }

    public final synchronized void publish(Snapshot next) {
        Object port;
        Intrinsics.checkNotNullParameter(next, "next");
        Snapshot cur = snapshot;
        boolean same = Intrinsics.areEqual(Snapshot.copy$default(next, null, null, null, false, null, null, cur.getGeneration(), false, 191, null), cur);
        if (same) {
            return;
        }
        Snapshot n = Snapshot.copy$default(next, null, null, null, false, null, null, cur.getGeneration() + 1, false, 191, null);
        snapshot = n;
        AppLogger appLogger = AppLogger.INSTANCE;
        int generation = n.getGeneration();
        if (n.getEntryDown()) {
            port = "DOWN";
        } else {
            port = n.getPort();
            if (port == null) {
                port = "off";
            }
        }
        Object httpPort = n.getHttpPort();
        if (httpPort == null) {
            httpPort = "off";
        }
        appLogger.info("Network", "[Net][Session] runtime gen=" + generation + " entry=" + port + " http=" + httpPort + " tailscale=" + n.getTailscaleEnabled() + " default=" + n.getDefaultRoute() + " tags=" + n.getTagRoutes().size());
        Iterable $this$forEach$iv = CollectionsKt.toList(listeners);
        for (Object element$iv : $this$forEach$iv) {
            Function1 it = (Function1) element$iv;
            NetworkRuntime networkRuntime = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                it.invoke(n);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final synchronized void addListener(Function1<? super Snapshot, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        listeners.add(l);
    }

    public final synchronized void resetForTest$app_githubDebug() {
        snapshot = new Snapshot(null, null, null, false, null, null, 0, false, 255, null);
        listeners.clear();
    }
}
