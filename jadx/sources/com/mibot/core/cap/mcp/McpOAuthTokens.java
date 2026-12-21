package com.mibot.core.cap.mcp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: McpOAuth.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fBa\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0006J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\\\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u000eHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u00066"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuthTokens;", "", "accessToken", "", "refreshToken", "expiresAtMs", "", "clientId", "clientSecret", "tokenEndpoint", "resource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getExpiresAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getClientId", "getClientSecret", "getTokenEndpoint", "getResource", "isFresh", "", "nowMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mibot/core/cap/mcp/McpOAuthTokens;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class McpOAuthTokens {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String accessToken;
    private final String clientId;
    private final String clientSecret;
    private final Long expiresAtMs;
    private final String refreshToken;
    private final String resource;
    private final String tokenEndpoint;

    public static /* synthetic */ McpOAuthTokens copy$default(McpOAuthTokens mcpOAuthTokens, String str, String str2, Long l, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mcpOAuthTokens.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = mcpOAuthTokens.refreshToken;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            l = mcpOAuthTokens.expiresAtMs;
        }
        Long l2 = l;
        if ((i & 8) != 0) {
            str3 = mcpOAuthTokens.clientId;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = mcpOAuthTokens.clientSecret;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            str5 = mcpOAuthTokens.tokenEndpoint;
        }
        String str10 = str5;
        if ((i & 64) != 0) {
            str6 = mcpOAuthTokens.resource;
        }
        return mcpOAuthTokens.copy(str, str7, l2, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientSecret() {
        return this.clientSecret;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    public final McpOAuthTokens copy(String accessToken, String refreshToken, Long expiresAtMs, String clientId, String clientSecret, String tokenEndpoint, String resource) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        return new McpOAuthTokens(accessToken, refreshToken, expiresAtMs, clientId, clientSecret, tokenEndpoint, resource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof McpOAuthTokens)) {
            return false;
        }
        McpOAuthTokens mcpOAuthTokens = (McpOAuthTokens) other;
        return Intrinsics.areEqual(this.accessToken, mcpOAuthTokens.accessToken) && Intrinsics.areEqual(this.refreshToken, mcpOAuthTokens.refreshToken) && Intrinsics.areEqual(this.expiresAtMs, mcpOAuthTokens.expiresAtMs) && Intrinsics.areEqual(this.clientId, mcpOAuthTokens.clientId) && Intrinsics.areEqual(this.clientSecret, mcpOAuthTokens.clientSecret) && Intrinsics.areEqual(this.tokenEndpoint, mcpOAuthTokens.tokenEndpoint) && Intrinsics.areEqual(this.resource, mcpOAuthTokens.resource);
    }

    public int hashCode() {
        return (((((((((((this.accessToken.hashCode() * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.expiresAtMs == null ? 0 : this.expiresAtMs.hashCode())) * 31) + this.clientId.hashCode()) * 31) + (this.clientSecret == null ? 0 : this.clientSecret.hashCode())) * 31) + this.tokenEndpoint.hashCode()) * 31) + (this.resource != null ? this.resource.hashCode() : 0);
    }

    public String toString() {
        return "McpOAuthTokens(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresAtMs=" + this.expiresAtMs + ", clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ", tokenEndpoint=" + this.tokenEndpoint + ", resource=" + this.resource + ")";
    }

    /* JADX INFO: compiled from: McpOAuth.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/cap/mcp/McpOAuthTokens$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/cap/mcp/McpOAuthTokens;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<McpOAuthTokens> serializer() {
            return McpOAuthTokens$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ McpOAuthTokens(int seen0, String accessToken, String refreshToken, Long expiresAtMs, String clientId, String clientSecret, String tokenEndpoint, String resource, SerializationConstructorMarker serializationConstructorMarker) {
        if (41 != (seen0 & 41)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 41, McpOAuthTokens$$serializer.INSTANCE.getDescriptor());
        }
        this.accessToken = accessToken;
        if ((seen0 & 2) == 0) {
            this.refreshToken = null;
        } else {
            this.refreshToken = refreshToken;
        }
        if ((seen0 & 4) == 0) {
            this.expiresAtMs = null;
        } else {
            this.expiresAtMs = expiresAtMs;
        }
        this.clientId = clientId;
        if ((seen0 & 16) == 0) {
            this.clientSecret = null;
        } else {
            this.clientSecret = clientSecret;
        }
        this.tokenEndpoint = tokenEndpoint;
        if ((seen0 & 64) == 0) {
            this.resource = null;
        } else {
            this.resource = resource;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(McpOAuthTokens self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.accessToken);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.refreshToken != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.refreshToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.expiresAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.expiresAtMs);
        }
        output.encodeStringElement(serialDesc, 3, self.clientId);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.clientSecret != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.clientSecret);
        }
        output.encodeStringElement(serialDesc, 5, self.tokenEndpoint);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.resource != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.resource);
        }
    }

    public McpOAuthTokens(String accessToken, String refreshToken, Long expiresAtMs, String clientId, String clientSecret, String tokenEndpoint, String resource) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresAtMs = expiresAtMs;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenEndpoint = tokenEndpoint;
        this.resource = resource;
    }

    public /* synthetic */ McpOAuthTokens(String str, String str2, Long l, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l, str3, (i & 16) != 0 ? null : str4, str5, (i & 64) != 0 ? null : str6);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    public final String getResource() {
        return this.resource;
    }

    public static /* synthetic */ boolean isFresh$default(McpOAuthTokens mcpOAuthTokens, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return mcpOAuthTokens.isFresh(j);
    }

    public final boolean isFresh(long nowMs) {
        return this.expiresAtMs == null || nowMs < this.expiresAtMs.longValue() - ((long) 60000);
    }
}
