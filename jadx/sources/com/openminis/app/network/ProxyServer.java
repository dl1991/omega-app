package com.openminis.app.network;

import androidx.autofill.HintConstants;
import androidx.webkit.ProxyConfig;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: NetworkSettings.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000234BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rBe\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013¨\u00065"}, d2 = {"Lcom/openminis/app/network/ProxyServer;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "kind", "host", "port", "", HintConstants.AUTOFILL_HINT_USERNAME, "bypass", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getKind", "getHost", "getPort", "()I", "getUsername", "getBypass", "()Ljava/util/List;", "displayName", "getDisplayName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ProxyServer {
    private final List<String> bypass;
    private final String host;
    private final String id;
    private final String kind;
    private final String name;
    private final int port;
    private final String username;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    private static final List<String> KINDS = CollectionsKt.listOf((Object[]) new String[]{"socks5", ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS});

    public ProxyServer() {
        this((String) null, (String) null, (String) null, (String) null, 0, (String) null, (List) null, 127, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProxyServer copy$default(ProxyServer proxyServer, String str, String str2, String str3, String str4, int i, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = proxyServer.id;
        }
        if ((i2 & 2) != 0) {
            str2 = proxyServer.name;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = proxyServer.kind;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = proxyServer.host;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            i = proxyServer.port;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str5 = proxyServer.username;
        }
        String str9 = str5;
        if ((i2 & 64) != 0) {
            list = proxyServer.bypass;
        }
        return proxyServer.copy(str, str6, str7, str8, i3, str9, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final List<String> component7() {
        return this.bypass;
    }

    public final ProxyServer copy(String id, String name, String kind, String host, int port, String username, List<String> bypass) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(bypass, "bypass");
        return new ProxyServer(id, name, kind, host, port, username, bypass);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProxyServer)) {
            return false;
        }
        ProxyServer proxyServer = (ProxyServer) other;
        return Intrinsics.areEqual(this.id, proxyServer.id) && Intrinsics.areEqual(this.name, proxyServer.name) && Intrinsics.areEqual(this.kind, proxyServer.kind) && Intrinsics.areEqual(this.host, proxyServer.host) && this.port == proxyServer.port && Intrinsics.areEqual(this.username, proxyServer.username) && Intrinsics.areEqual(this.bypass, proxyServer.bypass);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.host.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.username.hashCode()) * 31) + this.bypass.hashCode();
    }

    public String toString() {
        return "ProxyServer(id=" + this.id + ", name=" + this.name + ", kind=" + this.kind + ", host=" + this.host + ", port=" + this.port + ", username=" + this.username + ", bypass=" + this.bypass + ")";
    }

    public /* synthetic */ ProxyServer(int seen0, String id, String name, String kind, String host, int port, String username, List bypass, SerializationConstructorMarker serializationConstructorMarker) {
        if ((seen0 & 1) == 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            this.id = upperCase;
        } else {
            this.id = id;
        }
        if ((seen0 & 2) == 0) {
            this.name = "";
        } else {
            this.name = name;
        }
        if ((seen0 & 4) == 0) {
            this.kind = "socks5";
        } else {
            this.kind = kind;
        }
        if ((seen0 & 8) == 0) {
            this.host = "";
        } else {
            this.host = host;
        }
        if ((seen0 & 16) == 0) {
            this.port = 1080;
        } else {
            this.port = port;
        }
        if ((seen0 & 32) == 0) {
            this.username = "";
        } else {
            this.username = username;
        }
        if ((seen0 & 64) == 0) {
            this.bypass = CollectionsKt.emptyList();
        } else {
            this.bypass = bypass;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ProxyServer self, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean z;
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0)) {
            z = true;
        } else {
            String str = self.id;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(str, upperCase)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (z) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.name, "")) {
            output.encodeStringElement(serialDesc, 1, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.kind, "socks5")) {
            output.encodeStringElement(serialDesc, 2, self.kind);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.host, "")) {
            output.encodeStringElement(serialDesc, 3, self.host);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.port != 1080) {
            output.encodeIntElement(serialDesc, 4, self.port);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.username, "")) {
            output.encodeStringElement(serialDesc, 5, self.username);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.bypass, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.bypass);
        }
    }

    public ProxyServer(String id, String name, String kind, String host, int port, String username, List<String> bypass) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(bypass, "bypass");
        this.id = id;
        this.name = name;
        this.kind = kind;
        this.host = host;
        this.port = port;
        this.username = username;
        this.bypass = bypass;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProxyServer(String str, String str2, String str3, String str4, int i, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String upperCase;
        if ((i2 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = str;
        }
        this(upperCase, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "socks5" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? 1080 : i, (i2 & 32) == 0 ? str5 : "", (i2 & 64) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getUsername() {
        return this.username;
    }

    public final List<String> getBypass() {
        return this.bypass;
    }

    public final String getDisplayName() {
        String str = this.name;
        if (str.length() == 0) {
            str = this.host + ":" + this.port;
        }
        return str;
    }

    /* JADX INFO: compiled from: NetworkSettings.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0006J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/network/ProxyServer$Companion;", "", "<init>", "()V", "KINDS", "", "", "getKINDS", "()Ljava/util/List;", "kindLabel", "kind", "defaultPort", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/network/ProxyServer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ProxyServer> serializer() {
            return ProxyServer$$serializer.INSTANCE;
        }

        public final List<String> getKINDS() {
            return ProxyServer.KINDS;
        }

        public final String kindLabel(String kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            if (Intrinsics.areEqual(kind, ProxyConfig.MATCH_HTTP)) {
                return "HTTP";
            }
            return Intrinsics.areEqual(kind, ProxyConfig.MATCH_HTTPS) ? "HTTPS" : "SOCKS5";
        }

        public final int defaultPort(String kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            if (Intrinsics.areEqual(kind, ProxyConfig.MATCH_HTTP)) {
                return 8080;
            }
            return Intrinsics.areEqual(kind, ProxyConfig.MATCH_HTTPS) ? 443 : 1080;
        }
    }
}
