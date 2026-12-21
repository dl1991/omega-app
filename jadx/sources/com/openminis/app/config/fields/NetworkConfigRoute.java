package com.openminis.app.config.fields;

import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadableRenderer;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkRoute;
import com.openminis.app.network.ProxyServer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetworkConfigFields.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ$\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005J \u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/config/fields/NetworkConfigRoute;", "", "<init>", "()V", "normalize", "Lcom/openminis/app/config/ConfigValue;", "v", "proxies", "", "Lcom/openminis/app/network/ProxyServer;", "validate", "", "allowFollow", "", "phrase", "Lcom/openminis/app/config/readable/ReadableArg;", "proxyId", "", "ref", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkConfigRoute {
    public static final int $stable = 0;
    public static final NetworkConfigRoute INSTANCE = new NetworkConfigRoute();

    private NetworkConfigRoute() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r2.equals("default") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if (r2.equals("followdefault") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r2.equals("follow-default") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        if (r2.equals("follow") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r2.equals("follow default") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0090, code lost:
    
        return new com.openminis.app.config.ConfigValue.Str("default");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ConfigValue normalize(ConfigValue v, List<ProxyServer> proxies) throws ConfigError.TypeMismatch {
        String value;
        String s;
        String ref;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (value = str.getValue()) == null || (s = StringsKt.trim((CharSequence) value).toString()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        String lowerCase = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1468240686:
                break;
            case -1331586071:
                if (lowerCase.equals("direct")) {
                    return new ConfigValue.Str("direct");
                }
                break;
            case -1268958287:
                break;
            case -286542811:
                break;
            case -57604358:
                if (lowerCase.equals("tailscale")) {
                    return new ConfigValue.Str("tailscale");
                }
                break;
            case 756957552:
                break;
            case 1544803905:
                break;
        }
        String lowerCase2 = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase2, "proxy:", false, 2, (Object) null)) {
            ref = s.substring(6);
            Intrinsics.checkNotNullExpressionValue(ref, "substring(...)");
        } else {
            ref = s;
        }
        String it = proxyId(ref, proxies);
        return it != null ? new ConfigValue.Str("proxy:" + it) : new ConfigValue.Str(s);
    }

    public final void validate(ConfigValue v, boolean allowFollow, List<ProxyServer> proxies) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String raw;
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        if (Intrinsics.areEqual(raw, "direct") || Intrinsics.areEqual(raw, "tailscale")) {
            return;
        }
        if (Intrinsics.areEqual(raw, "default") && allowFollow) {
            return;
        }
        if (StringsKt.startsWith$default(raw, "proxy:", false, 2, (Object) null)) {
            List<ProxyServer> $this$any$iv = proxies;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (Intrinsics.areEqual("proxy:" + ((ProxyServer) element$iv).getId(), raw)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return;
            }
        }
        String[] strArr = new String[3];
        strArr[0] = allowFollow ? "default" : null;
        strArr[1] = "direct";
        strArr[2] = "tailscale";
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        List<ProxyServer> $this$map$iv = proxies;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProxyServer it2 = (ProxyServer) item$iv$iv;
            destination$iv$iv.add("proxy:" + it2.getId() + " (" + it2.getDisplayName() + ")");
        }
        List options = CollectionsKt.plus((Collection) listListOfNotNull, destination$iv$iv);
        throw new ConfigError.InvalidValue("unknown route '" + raw + "'; use one of: " + CollectionsKt.joinToString$default(options, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
    }

    public final ReadableArg phrase(ConfigValue v) {
        String raw;
        String displayName;
        Intrinsics.checkNotNullParameter(v, "v");
        Object obj = null;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (raw = str.getValue()) == null) {
            return ConfigReadableRenderer.INSTANCE.genericPhrase(v);
        }
        NetworkRoute r = NetworkRoute.INSTANCE.parse(raw);
        if (Intrinsics.areEqual(r, NetworkRoute.FollowDefault.INSTANCE)) {
            return new ReadableArg.Key("Follow Default");
        }
        if (Intrinsics.areEqual(r, NetworkRoute.Direct.INSTANCE)) {
            return new ReadableArg.Key("Direct");
        }
        if (Intrinsics.areEqual(r, NetworkRoute.Tailscale.INSTANCE)) {
            return new ReadableArg.Text("Tailscale");
        }
        if (!(r instanceof NetworkRoute.Proxy)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable $this$firstOrNull$iv = NetworkHub.INSTANCE.getSettings().getValue().getProxies();
        for (Object element$iv : $this$firstOrNull$iv) {
            ProxyServer it = (ProxyServer) element$iv;
            if (Intrinsics.areEqual(it.getId(), ((NetworkRoute.Proxy) r).getId())) {
                obj = element$iv;
                break;
            }
        }
        ProxyServer proxyServer = (ProxyServer) obj;
        if (proxyServer == null || (displayName = proxyServer.getDisplayName()) == null) {
            displayName = raw;
        }
        return new ReadableArg.Text(displayName);
    }

    private final String proxyId(String ref, List<ProxyServer> proxies) {
        Object element$iv;
        List<ProxyServer> $this$firstOrNull$iv = proxies;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!Intrinsics.areEqual(((ProxyServer) element$iv).getId(), ref));
        ProxyServer it2 = (ProxyServer) element$iv;
        if (it2 != null) {
            return it2.getId();
        }
        List<ProxyServer> $this$filter$iv = proxies;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (StringsKt.equals(((ProxyServer) element$iv$iv).getDisplayName(), ref, true)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List named = (List) destination$iv$iv;
        ProxyServer proxyServer = (ProxyServer) CollectionsKt.singleOrNull(named);
        if (proxyServer != null) {
            return proxyServer.getId();
        }
        return null;
    }
}
