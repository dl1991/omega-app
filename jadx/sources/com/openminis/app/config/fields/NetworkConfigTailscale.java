package com.openminis.app.config.fields;

import com.mibot.cap.phone.a11y.WheelDriver;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadableRenderer;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.network.TailscaleNode;
import com.openminis.app.network.TailscalePeer;
import com.openminis.app.network.TailscaleStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetworkConfigFields.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0007J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/config/fields/NetworkConfigTailscale;", "", "<init>", "()V", "status", "Lcom/openminis/app/network/TailscaleStatus;", "statusValue", "Lcom/openminis/app/config/ConfigValue;", "wanted", "", "st", "normalizeExitNode", "v", "validateExitNode", "", "exitNodePhrase", "Lcom/openminis/app/config/readable/ReadableArg;", "ipv4", "", "p", "Lcom/openminis/app/network/TailscalePeer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class NetworkConfigTailscale {
    public static final int $stable = 0;
    public static final NetworkConfigTailscale INSTANCE = new NetworkConfigTailscale();

    private NetworkConfigTailscale() {
    }

    public final TailscaleStatus status() {
        Object obj;
        if (!((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getNodeWanted() || !TailscaleNode.INSTANCE.getNodeTouched()) {
            return new TailscaleStatus(false, (String) null, (String) null, (List) null, (String) null, (String) null, (List) null, (String) null, (List) null, 511, (DefaultConstructorMarker) null);
        }
        try {
            Result.Companion companion = Result.Companion;
            NetworkConfigTailscale networkConfigTailscale = this;
            obj = Result.constructor-impl(TailscaleStatus.Companion.parse(TailscaleNode.INSTANCE.status()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        TailscaleStatus tailscaleStatus = new TailscaleStatus(false, (String) null, (String) null, (List) null, (String) null, (String) null, (List) null, (String) null, (List) null, 511, (DefaultConstructorMarker) null);
        if (Result.isFailure-impl(obj)) {
            obj = tailscaleStatus;
        }
        return (TailscaleStatus) obj;
    }

    public final ConfigValue statusValue(boolean wanted, TailscaleStatus st) {
        String state;
        String it;
        Intrinsics.checkNotNullParameter(st, "st");
        if (!wanted) {
            state = "off";
        } else if (st.isLoggedIn()) {
            state = "connected";
        } else if (st.getNeedsLogin()) {
            state = "needsLogin";
        } else {
            state = st.getRunning() ? "connecting" : "starting";
        }
        Pair[] pairArr = new Pair[5];
        char c = 0;
        pairArr[0] = TuplesKt.to("state", new ConfigValue.Str(state));
        char c2 = 1;
        pairArr[1] = TuplesKt.to("tailnet", new ConfigValue.Str(st.getTailnet()));
        Iterable $this$map$iv = st.getIps();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(new ConfigValue.Str((String) item$iv$iv));
        }
        pairArr[2] = TuplesKt.to("ips", new ConfigValue.Arr((List) destination$iv$iv));
        pairArr[3] = TuplesKt.to("dnsName", new ConfigValue.Str(st.getDnsName()));
        Iterable $this$map$iv2 = st.getPeers();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            TailscalePeer p = (TailscalePeer) item$iv$iv2;
            Pair[] pairArr2 = new Pair[7];
            pairArr2[c] = TuplesKt.to("name", new ConfigValue.Str(p.getDisplayName()));
            pairArr2[c2] = TuplesKt.to("dnsName", new ConfigValue.Str(p.getDnsName()));
            Iterable $this$map$iv3 = p.getIps();
            String state2 = state;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv3 : $this$map$iv3) {
                destination$iv$iv3.add(new ConfigValue.Str((String) item$iv$iv3));
            }
            pairArr2[2] = TuplesKt.to("ips", new ConfigValue.Arr((List) destination$iv$iv3));
            pairArr2[3] = TuplesKt.to("os", new ConfigValue.Str(p.getOs()));
            pairArr2[4] = TuplesKt.to("online", new ConfigValue.Bool(p.getOnline()));
            pairArr2[5] = TuplesKt.to("exitNodeOption", new ConfigValue.Bool(p.getExitNodeOption()));
            pairArr2[6] = TuplesKt.to("exitNode", new ConfigValue.Bool(p.getExitNode()));
            destination$iv$iv2.add(new ConfigValue.Obj(MapsKt.linkedMapOf(pairArr2)));
            state = state2;
            c = 0;
            c2 = 1;
        }
        pairArr[4] = TuplesKt.to("devices", new ConfigValue.Arr((List) destination$iv$iv2));
        LinkedHashMap out = MapsKt.linkedMapOf(pairArr);
        if (st.getNeedsLogin() && (it = st.getAuthURL()) != null) {
            out.put("loginURL", new ConfigValue.Str(it));
        }
        String it2 = st.getError();
        if (it2 != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                out.put("error", new ConfigValue.Str(it2));
            }
        }
        return new ConfigValue.Obj(out);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    public final ConfigValue normalizeExitNode(ConfigValue v, TailscaleStatus st) throws ConfigError.TypeMismatch {
        String value;
        String s;
        String strIpv4;
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(st, "st");
        Object obj = null;
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (value = str.getValue()) == null || (s = StringsKt.trim(value).toString()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        if ((s.length() == 0) || StringsKt.equals(s, "none", true)) {
            return new ConfigValue.Str("");
        }
        Iterable $this$filter$iv = st.getPeers();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TailscalePeer it = (TailscalePeer) element$iv$iv;
            if (it.getExitNodeOption()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$firstOrNull$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$firstOrNull$iv) {
            TailscalePeer p = (TailscalePeer) element$iv;
            if (p.getIps().contains(s) || StringsKt.equals(p.getDisplayName(), s, true) || StringsKt.equals(p.getHostName(), s, true)) {
                z = true;
            } else if ((p.getDnsName().length() > 0) && StringsKt.equals(p.getDnsName(), s, true)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                obj = element$iv;
                break;
            }
        }
        TailscalePeer match = (TailscalePeer) obj;
        if (match == null || (strIpv4 = ipv4(match)) == null) {
            strIpv4 = s;
        }
        return new ConfigValue.Str(strIpv4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    public final void validateExitNode(ConfigValue v, TailscaleStatus st) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String ip;
        TailscalePeer it;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(st, "st");
        ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str == null || (ip = str.getValue()) == null) {
            throw new ConfigError.TypeMismatch("string");
        }
        boolean z = true;
        if (ip.length() == 0) {
            return;
        }
        if (!st.isLoggedIn()) {
            throw new ConfigError.InvalidValue("Tailscale is not connected; an exit node can be chosen once it is (see network.tailscale.status)");
        }
        Iterable $this$filter$iv = st.getPeers();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TailscalePeer it2 = (TailscalePeer) element$iv$iv;
            if (it2.getExitNodeOption()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List options = (List) destination$iv$iv;
        List $this$any$iv = options;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            z = false;
        } else {
            Iterator it3 = $this$any$iv.iterator();
            do {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                } else {
                    Object element$iv = it3.next();
                    it = (TailscalePeer) element$iv;
                }
            } while (!Intrinsics.areEqual(INSTANCE.ipv4(it), ip));
        }
        if (!z) {
            throw new ConfigError.InvalidValue(options.isEmpty() ? "no device in this tailnet offers itself as an exit node" : "'" + ip + "' is not an exit node; choose one of: " + CollectionsKt.joinToString$default(options, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigTailscale$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return NetworkConfigTailscale.validateExitNode$lambda$11((TailscalePeer) obj);
                }
            }, 30, (Object) null) + ", or none");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence validateExitNode$lambda$11(TailscalePeer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String displayName = it.getDisplayName();
        String strIpv4 = INSTANCE.ipv4(it);
        if (strIpv4 == null) {
            strIpv4 = "?";
        }
        return displayName + " (" + strIpv4 + ")";
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    public final ReadableArg exitNodePhrase(ConfigValue v) {
        String ip;
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        Object obj = null;
        ConfigValue.Str str2 = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
        if (str2 == null || (ip = str2.getValue()) == null) {
            return ConfigReadableRenderer.INSTANCE.genericPhrase(v);
        }
        if (ip.length() == 0) {
            return new ReadableArg.Key("None");
        }
        Iterable $this$firstOrNull$iv = ((TailscaleStatus) NetworkHub.INSTANCE.getTailscale().getValue()).getPeers();
        for (Object element$iv : $this$firstOrNull$iv) {
            TailscalePeer it = (TailscalePeer) element$iv;
            if (it.getIps().contains(ip)) {
                obj = element$iv;
                break;
            }
        }
        TailscalePeer peer = (TailscalePeer) obj;
        if (peer != null) {
            str = peer.getDisplayName() + " (" + ip + ")";
            if (str == null) {
                str = ip;
            }
        } else {
            str = ip;
        }
        return new ReadableArg.Text(str);
    }

    private final String ipv4(TailscalePeer p) {
        Object obj;
        Object element$iv;
        String it;
        Iterable $this$firstOrNull$iv = p.getIps();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                element$iv = it2.next();
                it = (String) element$iv;
            }
            return (String) obj;
        } while (StringsKt.contains$default(it, ':', false, 2, (Object) null));
        obj = element$iv;
        return (String) obj;
    }
}
