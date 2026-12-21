package com.openminis.app.network;

import androidx.autofill.HintConstants;
import com.openminis.app.ui.navigation.Routes;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkShellEnvironment.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bJ3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/network/ShellProxyVariables;", "", "<init>", "()V", "NO_PROXY", "", "make", "", "socksUrl", "httpUrl", "routeIsDirect", "", "MCP_PROXY_KEY", Routes.MCP, "port", "", "httpPort", HintConstants.AUTOFILL_HINT_PASSWORD, "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/Map;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellProxyVariables {
    public static final int $stable = 0;
    public static final ShellProxyVariables INSTANCE = new ShellProxyVariables();
    public static final String MCP_PROXY_KEY = "MINIS_MCP_PROXY";
    public static final String NO_PROXY = "localhost,127.0.0.1,::1";

    private ShellProxyVariables() {
    }

    public final Map<String, String> make(String socksUrl, String httpUrl, boolean routeIsDirect) {
        if (!routeIsDirect) {
            String str = socksUrl;
            if (!(str == null || str.length() == 0)) {
                LinkedHashMap vars = MapsKt.linkedMapOf(TuplesKt.to("ALL_PROXY", socksUrl), TuplesKt.to("all_proxy", socksUrl), TuplesKt.to("NO_PROXY", "localhost,127.0.0.1,::1"), TuplesKt.to("no_proxy", "localhost,127.0.0.1,::1"));
                String str2 = httpUrl;
                if (!(str2 == null || str2.length() == 0)) {
                    for (String k : CollectionsKt.listOf((Object[]) new String[]{"HTTP_PROXY", "http_proxy", "HTTPS_PROXY", "https_proxy"})) {
                        vars.put(k, httpUrl);
                    }
                }
                return vars;
            }
        }
        return MapsKt.emptyMap();
    }

    public final Map<String, String> mcp(Integer port, Integer httpPort, String password) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(password, "password");
        if (port != null && httpPort != null) {
            if (!(password.length() == 0)) {
                String url = new SocksEndpoint(port.intValue(), NetworkScope.MCP.getTag(), password, httpPort).getHttpUrl();
                return url == null ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to(MCP_PROXY_KEY, url));
            }
        }
        return MapsKt.emptyMap();
    }
}
