package com.openminis.app.network;

import androidx.autofill.HintConstants;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkShellEnvironment.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u00020\n2'\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\n0\fJ)\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0000¢\u0006\u0002\b\u0013J\r\u0010\u0014\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0015J\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/network/NetworkShellEnvironment;", "", "<init>", "()V", "TAG", "", "NO_PROXY", "lastBroadcast", "", "watchRuntime", "", "onChange", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "cleared", "changedSinceLastBroadcast", "vars", "changedSinceLastBroadcast$app_githubDebug", "resetForTest", "resetForTest$app_githubDebug", "lastLogged", "proxyVariables", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkShellEnvironment {
    public static final String NO_PROXY = "localhost,127.0.0.1,::1";
    private static final String TAG = "Network";
    private static volatile Map<String, String> lastBroadcast;
    private static volatile String lastLogged;
    public static final NetworkShellEnvironment INSTANCE = new NetworkShellEnvironment();
    public static final int $stable = 8;

    private NetworkShellEnvironment() {
    }

    public final void watchRuntime(final Function1<? super Set<String>, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        NetworkRuntime.INSTANCE.addListener(new Function1() { // from class: com.openminis.app.network.NetworkShellEnvironment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkShellEnvironment.watchRuntime$lambda$0(onChange, (NetworkRuntime.Snapshot) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit watchRuntime$lambda$0(Function1 $onChange, NetworkRuntime.Snapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> setChangedSinceLastBroadcast$app_githubDebug = INSTANCE.changedSinceLastBroadcast$app_githubDebug(INSTANCE.proxyVariables());
        if (setChangedSinceLastBroadcast$app_githubDebug != null) {
            $onChange.invoke(setChangedSinceLastBroadcast$app_githubDebug);
        }
        return Unit.INSTANCE;
    }

    public final synchronized Set<String> changedSinceLastBroadcast$app_githubDebug(Map<String, String> vars) {
        Intrinsics.checkNotNullParameter(vars, "vars");
        Map<String, String> map = lastBroadcast;
        lastBroadcast = vars;
        if (map != null && !Intrinsics.areEqual(map, vars)) {
            return SetsKt.minus((Set) map.keySet(), (Iterable) vars.keySet());
        }
        return null;
    }

    public final synchronized void resetForTest$app_githubDebug() {
        lastBroadcast = null;
        lastLogged = null;
    }

    public final Map<String, String> proxyVariables() throws UnsupportedEncodingException {
        Map<String, String> mapMcp;
        String state;
        String mcpState;
        NetworkRuntime.Snapshot snap = NetworkRuntime.INSTANCE.getSnapshot();
        String tag = NetworkScope.SHELL.getTag();
        SocksEndpoint ep = snap.endpoint(tag);
        NetworkRoute route = snap.route(tag);
        Map<String, String> mapMake = ShellProxyVariables.INSTANCE.make(ep != null ? ep.getUrl() : null, ep != null ? ep.getHttpUrl() : null, Intrinsics.areEqual(route, NetworkRoute.Direct.INSTANCE));
        SocksEndpoint mcpBlocked = snap.getEntryDown() ? snap.endpoint(NetworkScope.MCP.getTag()) : null;
        if (mcpBlocked != null) {
            mapMcp = ShellProxyVariables.INSTANCE.mcp(Integer.valueOf(mcpBlocked.getPort()), mcpBlocked.getHttpPort(), mcpBlocked.getPassword());
        } else {
            mapMcp = ShellProxyVariables.INSTANCE.mcp(snap.getPort(), snap.getHttpPort(), snap.getPassword());
        }
        Map<String, String> mapPlus = MapsKt.plus(mapMake, mapMcp);
        if (mapMake.isEmpty()) {
            state = "none (route=" + route.getRaw() + "; shells connect directly)";
        } else if (snap.getEntryDown()) {
            state = "BLOCKED (entry down; proxy variables point at a closed port) route=" + route.getRaw();
        } else {
            if ((ep != null ? ep.getHttpPort() : null) != null) {
                state = "ALL_PROXY -> socks5h://shell:<password>@127.0.0.1:" + ep.getPort() + ", HTTP(S)_PROXY -> http://shell:<password>@127.0.0.1:" + ep.getHttpPort() + ", NO_PROXY=localhost,127.0.0.1,::1 route=" + route.getRaw();
            } else {
                state = "ALL_PROXY -> socks5h://shell:<password>@127.0.0.1:" + (ep != null ? Integer.valueOf(ep.getPort()) : null) + ", NO_PROXY=localhost,127.0.0.1,::1; HTTP(S)_PROXY NOT set (the http front is not listening, so wget / apk / pip connect directly) route=" + route.getRaw();
            }
        }
        if (!mapPlus.containsKey(ShellProxyVariables.MCP_PROXY_KEY)) {
            mcpState = "MINIS_MCP_PROXY none (entry off: minis-mcp-cli as before)";
        } else if (mcpBlocked != null) {
            mcpState = "MINIS_MCP_PROXY -> BLOCKED (entry down) route=" + snap.route(NetworkScope.MCP.getTag()).getRaw();
        } else {
            mcpState = "MINIS_MCP_PROXY -> http://mcp:<password>@127.0.0.1:" + snap.getHttpPort() + " route=" + snap.route(NetworkScope.MCP.getTag()).getRaw();
        }
        if (!Intrinsics.areEqual(state + ReadableCore.clauseSeparatorKey + mcpState, lastLogged)) {
            lastLogged = state + ReadableCore.clauseSeparatorKey + mcpState;
            AppLogger.INSTANCE.info("Network", "[Net][Shell] new shells: " + state + ReadableCore.clauseSeparatorKey + mcpState + " gen=" + snap.getGeneration());
        }
        return mapPlus;
    }
}
