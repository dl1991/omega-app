package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: AccountSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002CDBy\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u008d\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u0006\u0010)\u001a\u00020\u0000J\u0006\u0010*\u001a\u00020\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J}\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u00107\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0013HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006E"}, d2 = {"Lcom/mibot/core/oauth/AccountSession;", "", "provider", "", "accountId", "label", "accessToken", "refreshToken", "expiresAtMs", "", "scopes", "", "apiBase", "clientId", "issuer", "tokenUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProvider", "()Ljava/lang/String;", "getAccountId", "getLabel", "getAccessToken", "getRefreshToken", "getExpiresAtMs", "()J", "getScopes", "()Ljava/util/List;", "getApiBase", "getClientId", "getIssuer", "getTokenUrl", "signedIn", "", "getSignedIn", "()Z", "signedOut", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class AccountSession {
    private final String accessToken;
    private final String accountId;
    private final String apiBase;
    private final String clientId;
    private final long expiresAtMs;
    private final String issuer;
    private final String label;
    private final String provider;
    private final String refreshToken;
    private final List<String> scopes;
    private final String tokenUrl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null};
    private static final Json JSON = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.oauth.AccountSession$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AccountSession.JSON$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountSession copy$default(AccountSession accountSession, String str, String str2, String str3, String str4, String str5, long j, List list, String str6, String str7, String str8, String str9, int i, Object obj) {
        return accountSession.copy((i & 1) != 0 ? accountSession.provider : str, (i & 2) != 0 ? accountSession.accountId : str2, (i & 4) != 0 ? accountSession.label : str3, (i & 8) != 0 ? accountSession.accessToken : str4, (i & 16) != 0 ? accountSession.refreshToken : str5, (i & 32) != 0 ? accountSession.expiresAtMs : j, (i & 64) != 0 ? accountSession.scopes : list, (i & 128) != 0 ? accountSession.apiBase : str6, (i & 256) != 0 ? accountSession.clientId : str7, (i & 512) != 0 ? accountSession.issuer : str8, (i & 1024) != 0 ? accountSession.tokenUrl : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final List<String> component7() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getApiBase() {
        return this.apiBase;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    public final AccountSession copy(String provider, String accountId, String label, String accessToken, String refreshToken, long expiresAtMs, List<String> scopes, String apiBase, String clientId, String issuer, String tokenUrl) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(apiBase, "apiBase");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        return new AccountSession(provider, accountId, label, accessToken, refreshToken, expiresAtMs, scopes, apiBase, clientId, issuer, tokenUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountSession)) {
            return false;
        }
        AccountSession accountSession = (AccountSession) other;
        return Intrinsics.areEqual(this.provider, accountSession.provider) && Intrinsics.areEqual(this.accountId, accountSession.accountId) && Intrinsics.areEqual(this.label, accountSession.label) && Intrinsics.areEqual(this.accessToken, accountSession.accessToken) && Intrinsics.areEqual(this.refreshToken, accountSession.refreshToken) && this.expiresAtMs == accountSession.expiresAtMs && Intrinsics.areEqual(this.scopes, accountSession.scopes) && Intrinsics.areEqual(this.apiBase, accountSession.apiBase) && Intrinsics.areEqual(this.clientId, accountSession.clientId) && Intrinsics.areEqual(this.issuer, accountSession.issuer) && Intrinsics.areEqual(this.tokenUrl, accountSession.tokenUrl);
    }

    public int hashCode() {
        return (((((((((((((((((((this.provider.hashCode() * 31) + this.accountId.hashCode()) * 31) + this.label.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + this.refreshToken.hashCode()) * 31) + Long.hashCode(this.expiresAtMs)) * 31) + this.scopes.hashCode()) * 31) + this.apiBase.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.issuer.hashCode()) * 31) + this.tokenUrl.hashCode();
    }

    public String toString() {
        return "AccountSession(provider=" + this.provider + ", accountId=" + this.accountId + ", label=" + this.label + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresAtMs=" + this.expiresAtMs + ", scopes=" + this.scopes + ", apiBase=" + this.apiBase + ", clientId=" + this.clientId + ", issuer=" + this.issuer + ", tokenUrl=" + this.tokenUrl + ")";
    }

    public /* synthetic */ AccountSession(int seen0, String provider, String accountId, String label, String accessToken, String refreshToken, long expiresAtMs, List scopes, String apiBase, String clientId, String issuer, String tokenUrl, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (seen0 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, AccountSession$$serializer.INSTANCE.getDescriptor());
        }
        this.provider = provider;
        if ((seen0 & 2) == 0) {
            this.accountId = "";
        } else {
            this.accountId = accountId;
        }
        if ((seen0 & 4) == 0) {
            this.label = "";
        } else {
            this.label = label;
        }
        if ((seen0 & 8) == 0) {
            this.accessToken = "";
        } else {
            this.accessToken = accessToken;
        }
        if ((seen0 & 16) == 0) {
            this.refreshToken = "";
        } else {
            this.refreshToken = refreshToken;
        }
        if ((seen0 & 32) == 0) {
            this.expiresAtMs = 0L;
        } else {
            this.expiresAtMs = expiresAtMs;
        }
        if ((seen0 & 64) == 0) {
            this.scopes = CollectionsKt.emptyList();
        } else {
            this.scopes = scopes;
        }
        if ((seen0 & 128) == 0) {
            this.apiBase = "";
        } else {
            this.apiBase = apiBase;
        }
        if ((seen0 & 256) == 0) {
            this.clientId = "";
        } else {
            this.clientId = clientId;
        }
        if ((seen0 & 512) == 0) {
            this.issuer = "";
        } else {
            this.issuer = issuer;
        }
        if ((seen0 & 1024) == 0) {
            this.tokenUrl = "";
        } else {
            this.tokenUrl = tokenUrl;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(AccountSession self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.provider);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.accountId, "")) {
            output.encodeStringElement(serialDesc, 1, self.accountId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.label, "")) {
            output.encodeStringElement(serialDesc, 2, self.label);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.accessToken, "")) {
            output.encodeStringElement(serialDesc, 3, self.accessToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.refreshToken, "")) {
            output.encodeStringElement(serialDesc, 4, self.refreshToken);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.expiresAtMs != 0) {
            output.encodeLongElement(serialDesc, 5, self.expiresAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.scopes, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.scopes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.apiBase, "")) {
            output.encodeStringElement(serialDesc, 7, self.apiBase);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.clientId, "")) {
            output.encodeStringElement(serialDesc, 8, self.clientId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.issuer, "")) {
            output.encodeStringElement(serialDesc, 9, self.issuer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.tokenUrl, "")) {
            output.encodeStringElement(serialDesc, 10, self.tokenUrl);
        }
    }

    public AccountSession(String provider, String accountId, String label, String accessToken, String refreshToken, long expiresAtMs, List<String> scopes, String apiBase, String clientId, String issuer, String tokenUrl) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(apiBase, "apiBase");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        this.provider = provider;
        this.accountId = accountId;
        this.label = label;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresAtMs = expiresAtMs;
        this.scopes = scopes;
        this.apiBase = apiBase;
        this.clientId = clientId;
        this.issuer = issuer;
        this.tokenUrl = tokenUrl;
    }

    public /* synthetic */ AccountSession(String str, String str2, String str3, String str4, String str5, long j, List list, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7, (i & 512) != 0 ? "" : str8, (i & 1024) == 0 ? str9 : "");
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }

    public final String getApiBase() {
        return this.apiBase;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    public final boolean getSignedIn() {
        if (this.accessToken.length() > 0) {
            return true;
        }
        return this.refreshToken.length() > 0;
    }

    public final AccountSession signedOut() {
        return copy$default(this, null, null, null, "", "", 0L, null, null, null, null, null, 1991, null);
    }

    public final String toJson() {
        return JSON.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: AccountSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/oauth/AccountSession$Companion;", "", "<init>", "()V", "JSON", "Lkotlinx/serialization/json/Json;", "fromJson", "Lcom/mibot/core/oauth/AccountSession;", "text", "", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AccountSession> serializer() {
            return AccountSession$$serializer.INSTANCE;
        }

        public final AccountSession fromJson(String text) {
            Object objM13175constructorimpl;
            if (text == null) {
                return null;
            }
            String it = !StringsKt.isBlank(text) ? text : null;
            if (it == null) {
                return null;
            }
            Companion $this$fromJson_u24lambda_u242_u24lambda_u241 = AccountSession.INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl((AccountSession) AccountSession.JSON.decodeFromString($this$fromJson_u24lambda_u242_u24lambda_u241.serializer(), it));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (AccountSession) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
