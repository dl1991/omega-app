package com.openminis.app.network;

import androidx.browser.customtabs.CustomTabsCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: NetworkHub.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003JU\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/openminis/app/network/TailscalePeer;", "", "hostName", "", "dnsName", "os", "ips", "", CustomTabsCallback.ONLINE_EXTRAS_KEY, "", "exitNodeOption", "exitNode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZ)V", "getHostName", "()Ljava/lang/String;", "getDnsName", "getOs", "getIps", "()Ljava/util/List;", "getOnline", "()Z", "getExitNodeOption", "getExitNode", "displayName", "getDisplayName", "ipv4", "getIpv4", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TailscalePeer {
    public static final int $stable = 8;
    private final String dnsName;
    private final boolean exitNode;
    private final boolean exitNodeOption;
    private final String hostName;
    private final List<String> ips;
    private final boolean online;
    private final String os;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TailscalePeer copy$default(TailscalePeer tailscalePeer, String str, String str2, String str3, List list, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tailscalePeer.hostName;
        }
        if ((i & 2) != 0) {
            str2 = tailscalePeer.dnsName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = tailscalePeer.os;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            list = tailscalePeer.ips;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z = tailscalePeer.online;
        }
        boolean z4 = z;
        if ((i & 32) != 0) {
            z2 = tailscalePeer.exitNodeOption;
        }
        boolean z5 = z2;
        if ((i & 64) != 0) {
            z3 = tailscalePeer.exitNode;
        }
        return tailscalePeer.copy(str, str4, str5, list2, z4, z5, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHostName() {
        return this.hostName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDnsName() {
        return this.dnsName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    public final List<String> component4() {
        return this.ips;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOnline() {
        return this.online;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getExitNodeOption() {
        return this.exitNodeOption;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getExitNode() {
        return this.exitNode;
    }

    public final TailscalePeer copy(String hostName, String dnsName, String os, List<String> ips, boolean online, boolean exitNodeOption, boolean exitNode) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(dnsName, "dnsName");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(ips, "ips");
        return new TailscalePeer(hostName, dnsName, os, ips, online, exitNodeOption, exitNode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TailscalePeer)) {
            return false;
        }
        TailscalePeer tailscalePeer = (TailscalePeer) other;
        return Intrinsics.areEqual(this.hostName, tailscalePeer.hostName) && Intrinsics.areEqual(this.dnsName, tailscalePeer.dnsName) && Intrinsics.areEqual(this.os, tailscalePeer.os) && Intrinsics.areEqual(this.ips, tailscalePeer.ips) && this.online == tailscalePeer.online && this.exitNodeOption == tailscalePeer.exitNodeOption && this.exitNode == tailscalePeer.exitNode;
    }

    public int hashCode() {
        return (((((((((((this.hostName.hashCode() * 31) + this.dnsName.hashCode()) * 31) + this.os.hashCode()) * 31) + this.ips.hashCode()) * 31) + Boolean.hashCode(this.online)) * 31) + Boolean.hashCode(this.exitNodeOption)) * 31) + Boolean.hashCode(this.exitNode);
    }

    public String toString() {
        return "TailscalePeer(hostName=" + this.hostName + ", dnsName=" + this.dnsName + ", os=" + this.os + ", ips=" + this.ips + ", online=" + this.online + ", exitNodeOption=" + this.exitNodeOption + ", exitNode=" + this.exitNode + ")";
    }

    public TailscalePeer(String hostName, String dnsName, String os, List<String> ips, boolean online, boolean exitNodeOption, boolean exitNode) {
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        Intrinsics.checkNotNullParameter(dnsName, "dnsName");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(ips, "ips");
        this.hostName = hostName;
        this.dnsName = dnsName;
        this.os = os;
        this.ips = ips;
        this.online = online;
        this.exitNodeOption = exitNodeOption;
        this.exitNode = exitNode;
    }

    public final String getHostName() {
        return this.hostName;
    }

    public final String getDnsName() {
        return this.dnsName;
    }

    public final String getOs() {
        return this.os;
    }

    public final List<String> getIps() {
        return this.ips;
    }

    public final boolean getOnline() {
        return this.online;
    }

    public final boolean getExitNodeOption() {
        return this.exitNodeOption;
    }

    public final boolean getExitNode() {
        return this.exitNode;
    }

    public final String getDisplayName() {
        String strSubstringBefore$default = StringsKt.substringBefore$default(this.dnsName, '.', (String) null, 2, (Object) null);
        if (strSubstringBefore$default.length() == 0) {
            strSubstringBefore$default = this.hostName;
        }
        return strSubstringBefore$default;
    }

    public final String getIpv4() {
        Object obj;
        Iterable $this$firstOrNull$iv = this.ips;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv = it.next();
            String it2 = (String) element$iv;
            if (!StringsKt.contains$default((CharSequence) it2, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                obj = element$iv;
                break;
            }
        }
        String str = (String) obj;
        return str == null ? (String) CollectionsKt.firstOrNull((List) this.ips) : str;
    }
}
