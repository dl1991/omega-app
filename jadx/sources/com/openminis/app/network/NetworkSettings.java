package com.openminis.app.network;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: NetworkSettings.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002PQB\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0005J\u000e\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0005J\u000e\u00106\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0005J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\u0015\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u0015\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u0097\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010D\u001a\u00020\u00032\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0015HÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001J%\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u00002\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0001¢\u0006\u0002\bOR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n8F¢\u0006\u0006\u001a\u0004\b/\u0010!R\u0011\u00100\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b1\u0010\u001aR\u0011\u00102\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b3\u0010\u001aR\u0011\u00107\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b7\u0010\u001a¨\u0006R"}, d2 = {"Lcom/openminis/app/network/NetworkSettings;", "", "tailscaleEnabled", "", "hostname", "", "acceptRoutes", "exitNodeIP", "defaultRoute", "scopes", "", "proxies", "", "Lcom/openminis/app/network/ProxyServer;", "providerRoutes", "forceDirect", "exitNodeFailClosed", "exitNodeDNS", "<init>", "(ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTailscaleEnabled", "()Z", "getHostname", "()Ljava/lang/String;", "getAcceptRoutes", "getExitNodeIP", "getDefaultRoute", "getScopes", "()Ljava/util/Map;", "getProxies", "()Ljava/util/List;", "getProviderRoutes", "getForceDirect", "getExitNodeFailClosed", "getExitNodeDNS", "route", "Lcom/openminis/app/network/NetworkRoute;", "scope", "Lcom/openminis/app/network/NetworkScope;", "providerRoute", "instanceId", "tagRoutes", "getTagRoutes", "needsEntry", "getNeedsEntry", "nodeWanted", "getNodeWanted", "withoutProxy", "id", "stopUsing", "isUnconfigured", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class NetworkSettings {
    private final boolean acceptRoutes;
    private final String defaultRoute;
    private final boolean exitNodeDNS;
    private final boolean exitNodeFailClosed;
    private final String exitNodeIP;
    private final boolean forceDirect;
    private final String hostname;
    private final Map<String, String> providerRoutes;
    private final List<ProxyServer> proxies;
    private final Map<String, String> scopes;
    private final boolean tailscaleEnabled;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), new ArrayListSerializer(ProxyServer$$serializer.INSTANCE), new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), null, null, null};

    public NetworkSettings() {
        this(false, (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2047, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkSettings copy$default(NetworkSettings networkSettings, boolean z, String str, boolean z2, String str2, String str3, Map map, List list, Map map2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        return networkSettings.copy((i & 1) != 0 ? networkSettings.tailscaleEnabled : z, (i & 2) != 0 ? networkSettings.hostname : str, (i & 4) != 0 ? networkSettings.acceptRoutes : z2, (i & 8) != 0 ? networkSettings.exitNodeIP : str2, (i & 16) != 0 ? networkSettings.defaultRoute : str3, (i & 32) != 0 ? networkSettings.scopes : map, (i & 64) != 0 ? networkSettings.proxies : list, (i & 128) != 0 ? networkSettings.providerRoutes : map2, (i & 256) != 0 ? networkSettings.forceDirect : z3, (i & 512) != 0 ? networkSettings.exitNodeFailClosed : z4, (i & 1024) != 0 ? networkSettings.exitNodeDNS : z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getTailscaleEnabled() {
        return this.tailscaleEnabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getExitNodeFailClosed() {
        return this.exitNodeFailClosed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getExitNodeDNS() {
        return this.exitNodeDNS;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHostname() {
        return this.hostname;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAcceptRoutes() {
        return this.acceptRoutes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExitNodeIP() {
        return this.exitNodeIP;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultRoute() {
        return this.defaultRoute;
    }

    public final Map<String, String> component6() {
        return this.scopes;
    }

    public final List<ProxyServer> component7() {
        return this.proxies;
    }

    public final Map<String, String> component8() {
        return this.providerRoutes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getForceDirect() {
        return this.forceDirect;
    }

    public final NetworkSettings copy(boolean tailscaleEnabled, String hostname, boolean acceptRoutes, String exitNodeIP, String defaultRoute, Map<String, String> scopes, List<ProxyServer> proxies, Map<String, String> providerRoutes, boolean forceDirect, boolean exitNodeFailClosed, boolean exitNodeDNS) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(defaultRoute, "defaultRoute");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
        Intrinsics.checkNotNullParameter(providerRoutes, "providerRoutes");
        return new NetworkSettings(tailscaleEnabled, hostname, acceptRoutes, exitNodeIP, defaultRoute, scopes, proxies, providerRoutes, forceDirect, exitNodeFailClosed, exitNodeDNS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkSettings)) {
            return false;
        }
        NetworkSettings networkSettings = (NetworkSettings) other;
        return this.tailscaleEnabled == networkSettings.tailscaleEnabled && Intrinsics.areEqual(this.hostname, networkSettings.hostname) && this.acceptRoutes == networkSettings.acceptRoutes && Intrinsics.areEqual(this.exitNodeIP, networkSettings.exitNodeIP) && Intrinsics.areEqual(this.defaultRoute, networkSettings.defaultRoute) && Intrinsics.areEqual(this.scopes, networkSettings.scopes) && Intrinsics.areEqual(this.proxies, networkSettings.proxies) && Intrinsics.areEqual(this.providerRoutes, networkSettings.providerRoutes) && this.forceDirect == networkSettings.forceDirect && this.exitNodeFailClosed == networkSettings.exitNodeFailClosed && this.exitNodeDNS == networkSettings.exitNodeDNS;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.tailscaleEnabled) * 31) + this.hostname.hashCode()) * 31) + Boolean.hashCode(this.acceptRoutes)) * 31) + (this.exitNodeIP == null ? 0 : this.exitNodeIP.hashCode())) * 31) + this.defaultRoute.hashCode()) * 31) + this.scopes.hashCode()) * 31) + this.proxies.hashCode()) * 31) + this.providerRoutes.hashCode()) * 31) + Boolean.hashCode(this.forceDirect)) * 31) + Boolean.hashCode(this.exitNodeFailClosed)) * 31) + Boolean.hashCode(this.exitNodeDNS);
    }

    public String toString() {
        return "NetworkSettings(tailscaleEnabled=" + this.tailscaleEnabled + ", hostname=" + this.hostname + ", acceptRoutes=" + this.acceptRoutes + ", exitNodeIP=" + this.exitNodeIP + ", defaultRoute=" + this.defaultRoute + ", scopes=" + this.scopes + ", proxies=" + this.proxies + ", providerRoutes=" + this.providerRoutes + ", forceDirect=" + this.forceDirect + ", exitNodeFailClosed=" + this.exitNodeFailClosed + ", exitNodeDNS=" + this.exitNodeDNS + ")";
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/network/NetworkSettings$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/network/NetworkSettings;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<NetworkSettings> serializer() {
            return new GeneratedSerializer<NetworkSettings>() { // from class: com.openminis.app.network.NetworkSettings$$serializer
                private static final SerialDescriptor descriptor;
                public static final int $stable = 8;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.network.NetworkSettings", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap com.openminis.app.network.NetworkSettings$$serializer:0x0002: SGET  A[WRAPPED] (LINE:92) com.openminis.app.network.NetworkSettings$$serializer.INSTANCE com.openminis.app.network.NetworkSettings$$serializer)
                         (LINE:92) in method: com.openminis.app.network.NetworkSettings.Companion.serializer():kotlinx.serialization.KSerializer<com.openminis.app.network.NetworkSettings>, file: classes32.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:348)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0015: CONSTRUCTOR (r0v2 'pluginGeneratedSerialDescriptor' kotlinx.serialization.internal.PluginGeneratedSerialDescriptor) = 
                          ("com.openminis.app.network.NetworkSettings")
                          (wrap com.openminis.app.network.NetworkSettings$$serializer:0x000d: SGET  A[WRAPPED] com.openminis.app.network.NetworkSettings$$serializer.INSTANCE com.openminis.app.network.NetworkSettings$$serializer)
                          (11 int)
                         A[DECLARE_VAR, MD:(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer<?>, int):void (m)] (LINE:92) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.openminis.app.network.NetworkSettings$$serializer.<clinit>():void, file: classes32.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.openminis.app.network.NetworkSettings$$serializer
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                        	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:782)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        this = this;
                        com.openminis.app.network.NetworkSettings$$serializer r0 = com.openminis.app.network.NetworkSettings$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.network.NetworkSettings.Companion.serializer():kotlinx.serialization.KSerializer");
                }
            }

            public /* synthetic */ NetworkSettings(int seen0, boolean tailscaleEnabled, String hostname, boolean acceptRoutes, String exitNodeIP, String defaultRoute, Map scopes, List proxies, Map providerRoutes, boolean forceDirect, boolean exitNodeFailClosed, boolean exitNodeDNS, SerializationConstructorMarker serializationConstructorMarker) {
                if ((seen0 & 1) == 0) {
                    this.tailscaleEnabled = false;
                } else {
                    this.tailscaleEnabled = tailscaleEnabled;
                }
                if ((seen0 & 2) == 0) {
                    this.hostname = "";
                } else {
                    this.hostname = hostname;
                }
                if ((seen0 & 4) == 0) {
                    this.acceptRoutes = false;
                } else {
                    this.acceptRoutes = acceptRoutes;
                }
                if ((seen0 & 8) == 0) {
                    this.exitNodeIP = null;
                } else {
                    this.exitNodeIP = exitNodeIP;
                }
                if ((seen0 & 16) == 0) {
                    this.defaultRoute = "direct";
                } else {
                    this.defaultRoute = defaultRoute;
                }
                if ((seen0 & 32) == 0) {
                    this.scopes = MapsKt.emptyMap();
                } else {
                    this.scopes = scopes;
                }
                if ((seen0 & 64) == 0) {
                    this.proxies = CollectionsKt.emptyList();
                } else {
                    this.proxies = proxies;
                }
                if ((seen0 & 128) == 0) {
                    this.providerRoutes = MapsKt.emptyMap();
                } else {
                    this.providerRoutes = providerRoutes;
                }
                if ((seen0 & 256) == 0) {
                    this.forceDirect = false;
                } else {
                    this.forceDirect = forceDirect;
                }
                if ((seen0 & 512) == 0) {
                    this.exitNodeFailClosed = false;
                } else {
                    this.exitNodeFailClosed = exitNodeFailClosed;
                }
                if ((seen0 & 1024) == 0) {
                    this.exitNodeDNS = false;
                } else {
                    this.exitNodeDNS = exitNodeDNS;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(NetworkSettings self, CompositeEncoder output, SerialDescriptor serialDesc) {
                KSerializer<Object>[] kSerializerArr = $childSerializers;
                if (output.shouldEncodeElementDefault(serialDesc, 0) || self.tailscaleEnabled) {
                    output.encodeBooleanElement(serialDesc, 0, self.tailscaleEnabled);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.hostname, "")) {
                    output.encodeStringElement(serialDesc, 1, self.hostname);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 2) || self.acceptRoutes) {
                    output.encodeBooleanElement(serialDesc, 2, self.acceptRoutes);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 3) || self.exitNodeIP != null) {
                    output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.exitNodeIP);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.defaultRoute, "direct")) {
                    output.encodeStringElement(serialDesc, 4, self.defaultRoute);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.scopes, MapsKt.emptyMap())) {
                    output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.scopes);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.proxies, CollectionsKt.emptyList())) {
                    output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.proxies);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.providerRoutes, MapsKt.emptyMap())) {
                    output.encodeSerializableElement(serialDesc, 7, kSerializerArr[7], self.providerRoutes);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 8) || self.forceDirect) {
                    output.encodeBooleanElement(serialDesc, 8, self.forceDirect);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 9) || self.exitNodeFailClosed) {
                    output.encodeBooleanElement(serialDesc, 9, self.exitNodeFailClosed);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 10) || self.exitNodeDNS) {
                    output.encodeBooleanElement(serialDesc, 10, self.exitNodeDNS);
                }
            }

            public NetworkSettings(boolean tailscaleEnabled, String hostname, boolean acceptRoutes, String exitNodeIP, String defaultRoute, Map<String, String> scopes, List<ProxyServer> proxies, Map<String, String> providerRoutes, boolean forceDirect, boolean exitNodeFailClosed, boolean exitNodeDNS) {
                Intrinsics.checkNotNullParameter(hostname, "hostname");
                Intrinsics.checkNotNullParameter(defaultRoute, "defaultRoute");
                Intrinsics.checkNotNullParameter(scopes, "scopes");
                Intrinsics.checkNotNullParameter(proxies, "proxies");
                Intrinsics.checkNotNullParameter(providerRoutes, "providerRoutes");
                this.tailscaleEnabled = tailscaleEnabled;
                this.hostname = hostname;
                this.acceptRoutes = acceptRoutes;
                this.exitNodeIP = exitNodeIP;
                this.defaultRoute = defaultRoute;
                this.scopes = scopes;
                this.proxies = proxies;
                this.providerRoutes = providerRoutes;
                this.forceDirect = forceDirect;
                this.exitNodeFailClosed = exitNodeFailClosed;
                this.exitNodeDNS = exitNodeDNS;
            }

            public /* synthetic */ NetworkSettings(boolean z, String str, boolean z2, String str2, String str3, Map map, List list, Map map2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? "direct" : str3, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? MapsKt.emptyMap() : map2, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? false : z4, (i & 1024) == 0 ? z5 : false);
            }

            public final boolean getTailscaleEnabled() {
                return this.tailscaleEnabled;
            }

            public final String getHostname() {
                return this.hostname;
            }

            public final boolean getAcceptRoutes() {
                return this.acceptRoutes;
            }

            public final String getExitNodeIP() {
                return this.exitNodeIP;
            }

            public final String getDefaultRoute() {
                return this.defaultRoute;
            }

            public final Map<String, String> getScopes() {
                return this.scopes;
            }

            public final List<ProxyServer> getProxies() {
                return this.proxies;
            }

            public final Map<String, String> getProviderRoutes() {
                return this.providerRoutes;
            }

            public final boolean getForceDirect() {
                return this.forceDirect;
            }

            public final boolean getExitNodeFailClosed() {
                return this.exitNodeFailClosed;
            }

            public final boolean getExitNodeDNS() {
                return this.exitNodeDNS;
            }

            public final NetworkRoute route(NetworkScope scope) {
                Intrinsics.checkNotNullParameter(scope, "scope");
                NetworkRoute.Companion companion = NetworkRoute.INSTANCE;
                String str = this.scopes.get(scope.getTag());
                if (str == null) {
                    str = "default";
                }
                return companion.parse(str);
            }

            public final NetworkRoute providerRoute(String instanceId) {
                Intrinsics.checkNotNullParameter(instanceId, "instanceId");
                NetworkRoute.Companion companion = NetworkRoute.INSTANCE;
                String str = this.providerRoutes.get(instanceId);
                if (str == null) {
                    str = "default";
                }
                return companion.parse(str);
            }

            public final Map<String, String> getTagRoutes() {
                Map $this$_get_tagRoutes__u24lambda_u240 = MapsKt.createMapBuilder();
                for (NetworkScope s : NetworkScope.getEntries()) {
                    $this$_get_tagRoutes__u24lambda_u240.put(s.getTag(), route(s).getRaw());
                }
                for (Map.Entry<String, String> entry : this.providerRoutes.entrySet()) {
                    String id = entry.getKey();
                    String r = entry.getValue();
                    $this$_get_tagRoutes__u24lambda_u240.put(NetworkRuntime.INSTANCE.providerTag(id), r);
                }
                return MapsKt.build($this$_get_tagRoutes__u24lambda_u240);
            }

            public final boolean getNeedsEntry() {
                if (this.forceDirect) {
                    return false;
                }
                if (this.tailscaleEnabled || !Intrinsics.areEqual(NetworkRoute.INSTANCE.parse(this.defaultRoute), NetworkRoute.Direct.INSTANCE)) {
                    return true;
                }
                Iterable $this$any$iv = CollectionsKt.plus((Collection) this.scopes.values(), (Iterable) this.providerRoutes.values());
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    return false;
                }
                for (Object element$iv : $this$any$iv) {
                    String it = (String) element$iv;
                    NetworkRoute r = NetworkRoute.INSTANCE.parse(it);
                    if ((Intrinsics.areEqual(r, NetworkRoute.Direct.INSTANCE) || Intrinsics.areEqual(r, NetworkRoute.FollowDefault.INSTANCE)) ? false : true) {
                        return true;
                    }
                }
                return false;
            }

            public final boolean getNodeWanted() {
                return this.tailscaleEnabled && !this.forceDirect;
            }

            public final NetworkSettings withoutProxy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                String r = "proxy:" + id;
                Iterable $this$filterNot$iv = this.proxies;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterNot$iv) {
                    ProxyServer it = (ProxyServer) element$iv$iv;
                    if (!Intrinsics.areEqual(it.getId(), id)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                ArrayList arrayList = (List) destination$iv$iv;
                String str = Intrinsics.areEqual(this.defaultRoute, r) ? "direct" : this.defaultRoute;
                Map<String, String> map = this.scopes;
                Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                Iterable $this$associateByTo$iv$iv$iv = map.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    Object key = it$iv$iv.getKey();
                    String v = (String) ((Map.Entry) element$iv$iv$iv).getValue();
                    if (Intrinsics.areEqual(v, r)) {
                        v = "default";
                    }
                    destination$iv$iv2.put(key, v);
                }
                Map<String, String> map2 = this.providerRoutes;
                LinkedHashMap result$iv = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String it2 = entry.getValue();
                    if (!Intrinsics.areEqual(it2, r)) {
                        result$iv.put(entry.getKey(), entry.getValue());
                    }
                }
                return copy$default(this, false, null, false, null, str, destination$iv$iv2, arrayList, result$iv, false, false, false, 1807, null);
            }

            public final NetworkSettings stopUsing(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                String r = "proxy:" + id;
                String str = Intrinsics.areEqual(this.defaultRoute, r) ? "direct" : this.defaultRoute;
                Map<String, String> map = this.scopes;
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                Iterable $this$associateByTo$iv$iv$iv = map.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    Object key = it$iv$iv.getKey();
                    String v = (String) ((Map.Entry) element$iv$iv$iv).getValue();
                    if (Intrinsics.areEqual(v, r)) {
                        v = "default";
                    }
                    destination$iv$iv.put(key, v);
                }
                Map<String, String> map2 = this.providerRoutes;
                LinkedHashMap result$iv = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String it = entry.getValue();
                    if (!Intrinsics.areEqual(it, r)) {
                        result$iv.put(entry.getKey(), entry.getValue());
                    }
                }
                return copy$default(this, false, null, false, null, str, destination$iv$iv, null, result$iv, false, false, false, 1871, null);
            }

            public final boolean isUnconfigured() {
                return Intrinsics.areEqual(this, new NetworkSettings(false, (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2047, (DefaultConstructorMarker) null));
            }
        }
