package com.openminis.app.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.logging.AppLogger;
import com.openminis.rclone.gomobile.Gomobile;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TailscalePathMonitor.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/network/TailscalePathMonitor;", "", "<init>", "()V", "TAG", "", "started", "", "lastInterface", RootControl.KEY_START, "", "context", "Landroid/content/Context;", "update", "ifName", HelperHandoff.KEY_REASON, "interfacesJson", "Lorg/json/JSONArray;", "interfacesJson$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TailscalePathMonitor {
    private static final String TAG = "Network";
    private static volatile String lastInterface;
    private static volatile boolean started;
    public static final TailscalePathMonitor INSTANCE = new TailscalePathMonitor();
    public static final int $stable = 8;

    private TailscalePathMonitor() {
    }

    public final synchronized void start(Context context) {
        LinkProperties linkProperties;
        Intrinsics.checkNotNullParameter(context, "context");
        if (started) {
            return;
        }
        ConnectivityManager cm = (ConnectivityManager) context.getApplicationContext().getSystemService(ConnectivityManager.class);
        if (cm == null) {
            TailscalePathMonitor tailscalePathMonitor = this;
            AppLogger.INSTANCE.warning("Network", "[Net][TS] ConnectivityManager unavailable; netmon keeps its own view");
            return;
        }
        Network active = cm.getActiveNetwork();
        String interfaceName = (active == null || (linkProperties = cm.getLinkProperties(active)) == null) ? null : linkProperties.getInterfaceName();
        if (interfaceName == null) {
            interfaceName = "";
        }
        update(interfaceName, "initial");
        cm.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: com.openminis.app.network.TailscalePathMonitor.start.2
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties2) {
                Intrinsics.checkNotNullParameter(network, "network");
                Intrinsics.checkNotNullParameter(linkProperties2, "linkProperties");
                TailscalePathMonitor tailscalePathMonitor2 = TailscalePathMonitor.INSTANCE;
                String interfaceName2 = linkProperties2.getInterfaceName();
                if (interfaceName2 == null) {
                    interfaceName2 = "";
                }
                tailscalePathMonitor2.update(interfaceName2, "linkProperties");
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                TailscalePathMonitor.INSTANCE.update("", "lost");
            }
        });
        started = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void update(String ifName, String reason) {
        Object objM13175constructorimpl;
        String it;
        try {
            Result.Companion companion = Result.INSTANCE;
            TailscalePathMonitor $this$update_u24lambda_u242 = this;
            JSONObject r = new JSONObject(Gomobile.tsSetInterfaces($this$update_u24lambda_u242.interfacesJson$app_githubDebug().toString()));
            objM13175constructorimpl = Result.m13175constructorimpl(!r.optBoolean("ok") ? r.optString("error") : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it2 != null) {
            objM13175constructorimpl = it2.getMessage();
        }
        String pushed = (String) objM13175constructorimpl;
        Gomobile.tsSetDefaultRouteInterface(ifName);
        Gomobile.tsNetworkChanged(new Object[0]);
        boolean changed = !Intrinsics.areEqual(ifName, lastInterface);
        lastInterface = ifName;
        if (changed || pushed != null) {
            AppLogger appLogger = AppLogger.INSTANCE;
            String str = ifName;
            if (str.length() == 0) {
                str = VoiceRole.NONE;
            }
            if (pushed == null || (it = "; interface list not updated: " + pushed) == null) {
                it = "";
            }
            appLogger.info("Network", "[Net][TS] default interface → " + ((Object) str) + " (" + reason + ")" + it);
        }
    }

    public final JSONArray interfacesJson$app_githubDebug() throws JSONException {
        Object objM13175constructorimpl;
        boolean z;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Object objM13175constructorimpl4;
        Object objM13175constructorimpl5;
        Object objM13175constructorimpl6;
        InterfaceAddress it;
        String hostAddress;
        ArrayList arrayList;
        JSONArray out = new JSONArray();
        try {
            Result.Companion companion = Result.INSTANCE;
            TailscalePathMonitor tailscalePathMonitor = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                arrayList = list;
            } else {
                arrayList = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        List listEmptyList = (List) objM13175constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<NetworkInterface> all = listEmptyList;
        for (NetworkInterface ni : all) {
            JSONArray addrs = new JSONArray();
            Iterator<InterfaceAddress> it2 = ni.getInterfaceAddresses().iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                InterfaceAddress ia = it2.next();
                InetAddress a = ia.getAddress();
                if (a != null && (hostAddress = a.getHostAddress()) != null) {
                    String host = StringsKt.substringBefore$default(hostAddress, '%', (String) null, 2, (Object) null);
                    Integer numValueOf = Integer.valueOf(ia.getNetworkPrefixLength());
                    int it3 = numValueOf.intValue();
                    if (!(it3 >= 0)) {
                        numValueOf = null;
                    }
                    int len = numValueOf != null ? numValueOf.intValue() : a instanceof Inet6Address ? 128 : 32;
                    addrs.put(host + "/" + len);
                }
            }
            JSONObject $this$interfacesJson_u24lambda_u2414 = new JSONObject();
            $this$interfacesJson_u24lambda_u2414.put(HintConstants.AUTOFILL_HINT_NAME, ni.getName());
            $this$interfacesJson_u24lambda_u2414.put("index", ni.getIndex());
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf(ni.getMTU()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = 0;
            }
            $this$interfacesJson_u24lambda_u2414.put("mtu", ((Number) objM13175constructorimpl2).intValue());
            try {
                Result.Companion companion5 = Result.INSTANCE;
                objM13175constructorimpl3 = Result.m13175constructorimpl(Boolean.valueOf(ni.isUp()));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                objM13175constructorimpl3 = false;
            }
            $this$interfacesJson_u24lambda_u2414.put("up", ((Boolean) objM13175constructorimpl3).booleanValue());
            try {
                Result.Companion companion7 = Result.INSTANCE;
                objM13175constructorimpl4 = Result.m13175constructorimpl(Boolean.valueOf(ni.isLoopback()));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
                objM13175constructorimpl4 = false;
            }
            $this$interfacesJson_u24lambda_u2414.put("loopback", ((Boolean) objM13175constructorimpl4).booleanValue());
            try {
                Result.Companion companion9 = Result.INSTANCE;
                objM13175constructorimpl5 = Result.m13175constructorimpl(Boolean.valueOf(ni.isPointToPoint()));
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl5)) {
                objM13175constructorimpl5 = false;
            }
            $this$interfacesJson_u24lambda_u2414.put("p2p", ((Boolean) objM13175constructorimpl5).booleanValue());
            try {
                Result.Companion companion11 = Result.INSTANCE;
                objM13175constructorimpl6 = Result.m13175constructorimpl(Boolean.valueOf(ni.supportsMulticast()));
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.INSTANCE;
                objM13175constructorimpl6 = Result.m13175constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl6)) {
                objM13175constructorimpl6 = false;
            }
            $this$interfacesJson_u24lambda_u2414.put("multicast", ((Boolean) objM13175constructorimpl6).booleanValue());
            Iterable interfaceAddresses = ni.getInterfaceAddresses();
            Intrinsics.checkNotNullExpressionValue(interfaceAddresses, "getInterfaceAddresses(...)");
            Iterable $this$any$iv = interfaceAddresses;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it4 = $this$any$iv.iterator();
                do {
                    if (!it4.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it4.next();
                    it = (InterfaceAddress) element$iv;
                } while (!(it.getBroadcast() != null));
            }
            $this$interfacesJson_u24lambda_u2414.put("broadcast", z);
            $this$interfacesJson_u24lambda_u2414.put("addrs", addrs);
            out.put($this$interfacesJson_u24lambda_u2414);
        }
        return out;
    }
}
