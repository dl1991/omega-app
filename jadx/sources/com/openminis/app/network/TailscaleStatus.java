package com.openminis.app.network;

import androidx.browser.customtabs.CustomTabsCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkHub.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 32\u00020\u0001:\u00013Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003Jy\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0001J\u0013\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0013\u0010 \u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0014R\u0011\u0010\"\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b#\u0010\u0012¨\u00064"}, d2 = {"Lcom/openminis/app/network/TailscaleStatus;", "", "running", "", "backendState", "", "authURL", "ips", "", "dnsName", "tailnet", "peers", "Lcom/openminis/app/network/TailscalePeer;", "error", "health", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getRunning", "()Z", "getBackendState", "()Ljava/lang/String;", "getAuthURL", "getIps", "()Ljava/util/List;", "getDnsName", "getTailnet", "getPeers", "getError", "getHealth", "isLoggedIn", "needsLogin", "getNeedsLogin", "loginError", "getLoginError", "tailnetUsable", "getTailnetUsable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TailscaleStatus {
    private final String authURL;
    private final String backendState;
    private final String dnsName;
    private final String error;
    private final List<String> health;
    private final List<String> ips;
    private final List<TailscalePeer> peers;
    private final boolean running;
    private final String tailnet;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public TailscaleStatus() {
        this(false, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackendState() {
        return this.backendState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthURL() {
        return this.authURL;
    }

    public final List<String> component4() {
        return this.ips;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDnsName() {
        return this.dnsName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTailnet() {
        return this.tailnet;
    }

    public final List<TailscalePeer> component7() {
        return this.peers;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final List<String> component9() {
        return this.health;
    }

    public final TailscaleStatus copy(boolean running, String backendState, String authURL, List<String> ips, String dnsName, String tailnet, List<TailscalePeer> peers, String error, List<String> health) {
        Intrinsics.checkNotNullParameter(backendState, "backendState");
        Intrinsics.checkNotNullParameter(ips, "ips");
        Intrinsics.checkNotNullParameter(dnsName, "dnsName");
        Intrinsics.checkNotNullParameter(tailnet, "tailnet");
        Intrinsics.checkNotNullParameter(peers, "peers");
        Intrinsics.checkNotNullParameter(health, "health");
        return new TailscaleStatus(running, backendState, authURL, ips, dnsName, tailnet, peers, error, health);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TailscaleStatus)) {
            return false;
        }
        TailscaleStatus tailscaleStatus = (TailscaleStatus) other;
        return this.running == tailscaleStatus.running && Intrinsics.areEqual(this.backendState, tailscaleStatus.backendState) && Intrinsics.areEqual(this.authURL, tailscaleStatus.authURL) && Intrinsics.areEqual(this.ips, tailscaleStatus.ips) && Intrinsics.areEqual(this.dnsName, tailscaleStatus.dnsName) && Intrinsics.areEqual(this.tailnet, tailscaleStatus.tailnet) && Intrinsics.areEqual(this.peers, tailscaleStatus.peers) && Intrinsics.areEqual(this.error, tailscaleStatus.error) && Intrinsics.areEqual(this.health, tailscaleStatus.health);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.running) * 31) + this.backendState.hashCode()) * 31) + (this.authURL == null ? 0 : this.authURL.hashCode())) * 31) + this.ips.hashCode()) * 31) + this.dnsName.hashCode()) * 31) + this.tailnet.hashCode()) * 31) + this.peers.hashCode()) * 31) + (this.error != null ? this.error.hashCode() : 0)) * 31) + this.health.hashCode();
    }

    public String toString() {
        return "TailscaleStatus(running=" + this.running + ", backendState=" + this.backendState + ", authURL=" + this.authURL + ", ips=" + this.ips + ", dnsName=" + this.dnsName + ", tailnet=" + this.tailnet + ", peers=" + this.peers + ", error=" + this.error + ", health=" + this.health + ")";
    }

    public TailscaleStatus(boolean running, String backendState, String authURL, List<String> ips, String dnsName, String tailnet, List<TailscalePeer> peers, String error, List<String> health) {
        Intrinsics.checkNotNullParameter(backendState, "backendState");
        Intrinsics.checkNotNullParameter(ips, "ips");
        Intrinsics.checkNotNullParameter(dnsName, "dnsName");
        Intrinsics.checkNotNullParameter(tailnet, "tailnet");
        Intrinsics.checkNotNullParameter(peers, "peers");
        Intrinsics.checkNotNullParameter(health, "health");
        this.running = running;
        this.backendState = backendState;
        this.authURL = authURL;
        this.ips = ips;
        this.dnsName = dnsName;
        this.tailnet = tailnet;
        this.peers = peers;
        this.error = error;
        this.health = health;
    }

    public /* synthetic */ TailscaleStatus(boolean z, String str, String str2, List list, String str3, String str4, List list2, String str5, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? "" : str3, (i & 32) == 0 ? str4 : "", (i & 64) != 0 ? CollectionsKt.emptyList() : list2, (i & 128) == 0 ? str5 : null, (i & 256) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final String getBackendState() {
        return this.backendState;
    }

    public final String getAuthURL() {
        return this.authURL;
    }

    public final List<String> getIps() {
        return this.ips;
    }

    public final String getDnsName() {
        return this.dnsName;
    }

    public final String getTailnet() {
        return this.tailnet;
    }

    public final List<TailscalePeer> getPeers() {
        return this.peers;
    }

    public final String getError() {
        return this.error;
    }

    public final List<String> getHealth() {
        return this.health;
    }

    public final boolean isLoggedIn() {
        return Intrinsics.areEqual(this.backendState, "Running");
    }

    public final boolean getNeedsLogin() {
        return Intrinsics.areEqual(this.backendState, "NeedsLogin");
    }

    public final String getLoginError() {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this.health;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String it2 = (String) element$iv;
            if (StringsKt.contains((CharSequence) it2, (CharSequence) "last login error", true)) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    public final boolean getTailnetUsable() {
        return this.running && !SetsKt.setOf((Object[]) new String[]{"NeedsLogin", "NeedsMachineAuth", "Stopped"}).contains(this.backendState);
    }

    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/network/TailscaleStatus$Companion;", "", "<init>", "()V", "strings", "", "", "Lorg/json/JSONArray;", "parse", "Lcom/openminis/app/network/TailscaleStatus;", "j", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final List<String> strings(JSONArray $this$strings) {
            if ($this$strings == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$map$iv = RangesKt.until(0, $this$strings.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add($this$strings.optString(item$iv$iv));
            }
            return (List) destination$iv$iv;
        }

        public final TailscaleStatus parse(JSONObject j) {
            List listSortedWith;
            Collection destination$iv$iv;
            Intrinsics.checkNotNullParameter(j, "j");
            boolean zOptBoolean = j.optBoolean("running");
            String strOptString = j.optString("backendState");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = j.optString("authURL");
            if (strOptString2.length() == 0) {
                strOptString2 = null;
            }
            String str = strOptString2;
            List<String> listStrings = strings(j.optJSONArray("tailscaleIPs"));
            String str2 = "dnsName";
            String strOptString3 = j.optString("dnsName");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strTrim = StringsKt.trim(strOptString3, '.');
            String strOptString4 = j.optString("tailnet");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = j.optString("error");
            if (strOptString5.length() == 0) {
                strOptString5 = null;
            }
            String str3 = strOptString5;
            List<String> listStrings2 = strings(j.optJSONArray("health"));
            JSONArray arr = j.optJSONArray("peers");
            if (arr != null) {
                Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
                Collection destination$iv$iv2 = new ArrayList();
                Collection destination$iv$iv3 = destination$iv$iv2;
                Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                while (it.hasNext()) {
                    int element$iv$iv$iv = ((IntIterator) it).nextInt();
                    JSONObject jSONObjectOptJSONObject = arr.optJSONObject(element$iv$iv$iv);
                    if (jSONObjectOptJSONObject != null) {
                        destination$iv$iv = destination$iv$iv3;
                        destination$iv$iv.add(jSONObjectOptJSONObject);
                    } else {
                        destination$iv$iv = destination$iv$iv3;
                    }
                    destination$iv$iv3 = destination$iv$iv;
                }
                Iterable $this$map$iv = (List) destination$iv$iv3;
                int $i$f$map = 0;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    JSONObject p = (JSONObject) item$iv$iv;
                    int $i$f$map2 = $i$f$map;
                    String strOptString6 = p.optString("hostName");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    JSONArray arr2 = arr;
                    String strOptString7 = p.optString(str2);
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                    String strTrim2 = StringsKt.trim(strOptString7, '.');
                    String strOptString8 = p.optString("os");
                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                    destination$iv$iv4.add(new TailscalePeer(strOptString6, strTrim2, strOptString8, TailscaleStatus.INSTANCE.strings(p.optJSONArray("tailscaleIPs")), p.optBoolean(CustomTabsCallback.ONLINE_EXTRAS_KEY), p.optBoolean("exitNodeOption"), p.optBoolean("exitNode")));
                    $this$map$iv = $this$map$iv;
                    $i$f$map = $i$f$map2;
                    arr = arr2;
                    str2 = str2;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                }
                listSortedWith = CollectionsKt.sortedWith((List) destination$iv$iv4, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.network.TailscaleStatus$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TailscaleStatus.Companion.parse$lambda$7$lambda$5((TailscalePeer) obj);
                    }
                }, new Function1() { // from class: com.openminis.app.network.TailscaleStatus$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TailscaleStatus.Companion.parse$lambda$7$lambda$6((TailscalePeer) obj);
                    }
                }));
            } else {
                listSortedWith = null;
            }
            return new TailscaleStatus(zOptBoolean, strOptString, str, listStrings, strTrim, strOptString4, listSortedWith == null ? CollectionsKt.emptyList() : listSortedWith, str3, listStrings2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable parse$lambda$7$lambda$5(TailscalePeer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(!it.getOnline());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Comparable parse$lambda$7$lambda$6(TailscalePeer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String lowerCase = it.getDisplayName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }
}
