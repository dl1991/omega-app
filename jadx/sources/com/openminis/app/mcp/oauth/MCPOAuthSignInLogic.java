package com.openminis.app.mcp.oauth;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004*+,-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0007J \u0010\f\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001aJ\u001a\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007J\u0010\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#J\u0010\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010#J\u001e\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u001a¨\u0006."}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic;", "", "<init>", "()V", "record", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$ClientRecord;", "issuer", "", "v2", "Lorg/json/JSONObject;", "v1", "defaultRedirectUri", "reuse", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse;", "redirectUri", MainScreenWatch.KEY_NOW, "", "issuers", "", "withClientId", "tokenFailure", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure;", ChatSearchUnits.BODY, NotificationCompat.CATEGORY_STATUS, "", "registersAgain", "", "afterClientRejectedOnAttempt", MCPOAuthConfig.MODE_DYNAMIC, "issuerMatches", "expected", "received", "authKind", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$AuthKind;", "oauth", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "browserBlock", "discovered", "canSignIn", HintConstants.AUTOFILL_HINT_NAME, ImagesContract.URL, "busy", "ClientRecord", "Reuse", "TokenFailure", "AuthKind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MCPOAuthSignInLogic {
    public static final int $stable = 0;
    public static final MCPOAuthSignInLogic INSTANCE = new MCPOAuthSignInLogic();

    private MCPOAuthSignInLogic() {
    }

    /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$ClientRecord;", "", "clientId", "", "redirectUri", "registeredAt", "", "secretExpiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;)V", "getClientId", "()Ljava/lang/String;", "getRedirectUri", "getRegisteredAt", "()D", "getSecretExpiresAt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/Double;)Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$ClientRecord;", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ClientRecord {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String clientId;
        private final String redirectUri;
        private final double registeredAt;
        private final Double secretExpiresAt;

        public static /* synthetic */ ClientRecord copy$default(ClientRecord clientRecord, String str, String str2, double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = clientRecord.clientId;
            }
            if ((i & 2) != 0) {
                str2 = clientRecord.redirectUri;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                d = clientRecord.registeredAt;
            }
            double d3 = d;
            if ((i & 8) != 0) {
                d2 = clientRecord.secretExpiresAt;
            }
            return clientRecord.copy(str, str3, d3, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getClientId() {
            return this.clientId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRedirectUri() {
            return this.redirectUri;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getRegisteredAt() {
            return this.registeredAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Double getSecretExpiresAt() {
            return this.secretExpiresAt;
        }

        public final ClientRecord copy(String clientId, String redirectUri, double registeredAt, Double secretExpiresAt) {
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
            return new ClientRecord(clientId, redirectUri, registeredAt, secretExpiresAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientRecord)) {
                return false;
            }
            ClientRecord clientRecord = (ClientRecord) other;
            return Intrinsics.areEqual(this.clientId, clientRecord.clientId) && Intrinsics.areEqual(this.redirectUri, clientRecord.redirectUri) && Double.compare(this.registeredAt, clientRecord.registeredAt) == 0 && Intrinsics.areEqual((Object) this.secretExpiresAt, (Object) clientRecord.secretExpiresAt);
        }

        public int hashCode() {
            return (((((this.clientId.hashCode() * 31) + this.redirectUri.hashCode()) * 31) + Double.hashCode(this.registeredAt)) * 31) + (this.secretExpiresAt == null ? 0 : this.secretExpiresAt.hashCode());
        }

        public String toString() {
            return "ClientRecord(clientId=" + this.clientId + ", redirectUri=" + this.redirectUri + ", registeredAt=" + this.registeredAt + ", secretExpiresAt=" + this.secretExpiresAt + ")";
        }

        public ClientRecord(String clientId, String redirectUri, double registeredAt, Double secretExpiresAt) {
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
            this.clientId = clientId;
            this.redirectUri = redirectUri;
            this.registeredAt = registeredAt;
            this.secretExpiresAt = secretExpiresAt;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ClientRecord(String str, String str2, double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Double d3;
            if ((i & 8) == 0) {
                d3 = d2;
            } else {
                d3 = null;
            }
            this(str, str2, d, d3);
        }

        public final String getClientId() {
            return this.clientId;
        }

        public final String getRedirectUri() {
            return this.redirectUri;
        }

        public final double getRegisteredAt() {
            return this.registeredAt;
        }

        public final Double getSecretExpiresAt() {
            return this.secretExpiresAt;
        }

        public final JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u241 = new JSONObject();
            $this$toJson_u24lambda_u241.put("clientId", this.clientId);
            $this$toJson_u24lambda_u241.put("redirectURI", this.redirectUri);
            $this$toJson_u24lambda_u241.put("registeredAt", this.registeredAt);
            Double d = this.secretExpiresAt;
            if (d != null) {
                double it = d.doubleValue();
                $this$toJson_u24lambda_u241.put("secretExpiresAt", it);
            }
            return $this$toJson_u24lambda_u241;
        }

        /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$ClientRecord$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$ClientRecord;", "obj", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Code duplicated, block: B:28:0x0081  */
            public final ClientRecord fromJson(Object obj) {
                Double d;
                JSONObject o = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (o == null) {
                    return null;
                }
                String id = o.optString("clientId", "");
                Intrinsics.checkNotNull(id);
                if ((id.length() == 0) || !o.has("redirectURI")) {
                    return null;
                }
                String strOptString = o.optString("redirectURI", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                Double dValueOf = Double.valueOf(o.optDouble("registeredAt", 0.0d));
                double it = dValueOf.doubleValue();
                if (Double.isNaN(it)) {
                    dValueOf = null;
                }
                double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
                if (o.has("secretExpiresAt")) {
                    Double dValueOf2 = Double.valueOf(o.optDouble("secretExpiresAt"));
                    double it2 = dValueOf2.doubleValue();
                    if (Double.isNaN(it2)) {
                        d = null;
                    } else {
                        d = dValueOf2;
                    }
                } else {
                    d = null;
                }
                return new ClientRecord(id, strOptString, dDoubleValue, d);
            }
        }
    }

    public final ClientRecord record(String issuer, JSONObject v2, JSONObject v1, String defaultRedirectUri) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(defaultRedirectUri, "defaultRedirectUri");
        ClientRecord it = ClientRecord.INSTANCE.fromJson(v2 != null ? v2.opt(issuer) : null);
        if (it != null) {
            return it;
        }
        String strOptString = v1 != null ? v1.optString(issuer, "") : null;
        String id = strOptString != null ? strOptString : "";
        if (id.length() > 0) {
            return new ClientRecord(id, defaultRedirectUri, 0.0d, null, 8, null);
        }
        return null;
    }

    /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse;", "", "<init>", "()V", "Cached", "RegisterAgain", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse$Cached;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse$RegisterAgain;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Reuse {
        public static final int $stable = 0;

        public /* synthetic */ Reuse(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Reuse() {
        }

        /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse$Cached;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Cached extends Reuse {
            public static final int $stable = 0;
            public static final Cached INSTANCE = new Cached();

            private Cached() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse$RegisterAgain;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$Reuse;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class RegisterAgain extends Reuse {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ RegisterAgain copy$default(RegisterAgain registerAgain, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = registerAgain.reason;
                }
                return registerAgain.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final RegisterAgain copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new RegisterAgain(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RegisterAgain) && Intrinsics.areEqual(this.reason, ((RegisterAgain) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "RegisterAgain(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RegisterAgain(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public final Reuse reuse(ClientRecord record, String redirectUri, double now) {
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        if (record == null) {
            return new Reuse.RegisterAgain("no registration");
        }
        if (!Intrinsics.areEqual(record.getRedirectUri(), redirectUri)) {
            return new Reuse.RegisterAgain("registered for another redirect URI");
        }
        Double expires = record.getSecretExpiresAt();
        return (expires == null || expires.doubleValue() <= 0.0d || expires.doubleValue() > now) ? Reuse.Cached.INSTANCE : new Reuse.RegisterAgain("client secret expired");
    }

    public final List<String> issuers(String withClientId, JSONObject v2, JSONObject v1) {
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        Intrinsics.checkNotNullParameter(withClientId, "withClientId");
        if (withClientId.length() == 0) {
            return CollectionsKt.emptyList();
        }
        TreeSet out = SetsKt.sortedSetOf(new String[0]);
        if (v2 != null && (itKeys2 = v2.keys()) != null) {
            while (itKeys2.hasNext()) {
                Object element$iv = itKeys2.next();
                String k = (String) element$iv;
                ClientRecord clientRecordFromJson = ClientRecord.INSTANCE.fromJson(v2.opt(k));
                if (Intrinsics.areEqual(clientRecordFromJson != null ? clientRecordFromJson.getClientId() : null, withClientId)) {
                    out.add(k);
                }
            }
        }
        if (v1 != null && (itKeys = v1.keys()) != null) {
            while (itKeys.hasNext()) {
                Object element$iv2 = itKeys.next();
                String k2 = (String) element$iv2;
                if (Intrinsics.areEqual(v1.optString(k2, ""), withClientId)) {
                    out.add(k2);
                }
            }
        }
        return CollectionsKt.toList(out);
    }

    /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure;", "", "<init>", "()V", "ClientRejected", "GrantRejected", "Other", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure$ClientRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure$GrantRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure$Other;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class TokenFailure {
        public static final int $stable = 0;

        public /* synthetic */ TokenFailure(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TokenFailure() {
        }

        /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure$ClientRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ClientRejected extends TokenFailure {
            public static final int $stable = 0;
            public static final ClientRejected INSTANCE = new ClientRejected();

            private ClientRejected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure$GrantRejected;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GrantRejected extends TokenFailure {
            public static final int $stable = 0;
            public static final GrantRejected INSTANCE = new GrantRejected();

            private GrantRejected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure$Other;", "Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$TokenFailure;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Other extends TokenFailure {
            public static final int $stable = 0;
            private final String detail;

            public static /* synthetic */ Other copy$default(Other other, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = other.detail;
                }
                return other.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDetail() {
                return this.detail;
            }

            public final Other copy(String detail) {
                Intrinsics.checkNotNullParameter(detail, "detail");
                return new Other(detail);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Other) && Intrinsics.areEqual(this.detail, ((Other) other).detail);
            }

            public int hashCode() {
                return this.detail.hashCode();
            }

            public String toString() {
                return "Other(detail=" + this.detail + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Other(String detail) {
                super(null);
                Intrinsics.checkNotNullParameter(detail, "detail");
                this.detail = detail;
            }

            public final String getDetail() {
                return this.detail;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        if (r3.equals("unauthorized_client") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (r3.equals("invalid_client") == false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TokenFailure tokenFailure(String body, int status) {
        Object objM13175constructorimpl;
        boolean z;
        boolean z2;
        String str;
        TokenFailure.Other other;
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.INSTANCE;
            MCPOAuthSignInLogic mCPOAuthSignInLogic = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(body));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject obj = (JSONObject) objM13175constructorimpl;
        String code = obj != null ? obj.optString("error", "") : null;
        if (code == null) {
            code = "";
        }
        String strOptString = obj != null ? obj.optString("error_description", "") : null;
        String detail = strOptString != null ? strOptString : "";
        switch (code.hashCode()) {
            case -847806252:
                if (code.equals("invalid_grant")) {
                    return TokenFailure.GrantRejected.INSTANCE;
                }
                if (detail.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    other = new TokenFailure.Other(detail);
                } else {
                    if (code.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        other = new TokenFailure.Other(code);
                    } else {
                        String text = StringsKt.take(body, 200);
                        str = text;
                        if (str.length() == 0) {
                            str = "HTTP " + status;
                        }
                        other = new TokenFailure.Other(str);
                    }
                }
                return other;
            case -632018157:
                break;
            case 1330404726:
                break;
            default:
                if (detail.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    other = new TokenFailure.Other(detail);
                } else {
                    if (code.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        other = new TokenFailure.Other(code);
                    } else {
                        String text2 = StringsKt.take(body, 200);
                        str = text2;
                        if (str.length() == 0) {
                            str = "HTTP " + status;
                        }
                        other = new TokenFailure.Other(str);
                    }
                }
                return other;
        }
        return TokenFailure.ClientRejected.INSTANCE;
    }

    public final boolean registersAgain(int afterClientRejectedOnAttempt, boolean dynamic) {
        return dynamic && afterClientRejectedOnAttempt == 0;
    }

    public final boolean issuerMatches(String expected, String received) {
        String str = received;
        if (!(str == null || str.length() == 0)) {
            String str2 = expected;
            if (!(str2 == null || str2.length() == 0)) {
                return Intrinsics.areEqual(StringsKt.trimEnd(expected, IOUtils.DIR_SEPARATOR_UNIX), StringsKt.trimEnd(received, IOUtils.DIR_SEPARATOR_UNIX));
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: MCPOAuthSignInLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthSignInLogic$AuthKind;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, "BROWSER", "MANUAL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum AuthKind {
        NONE,
        BROWSER,
        MANUAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<AuthKind> getEntries() {
            return $ENTRIES;
        }
    }

    public final AuthKind authKind(MCPOAuthConfig oauth) {
        if (oauth == null) {
            return AuthKind.NONE;
        }
        return oauth.isDynamic() ? AuthKind.BROWSER : AuthKind.MANUAL;
    }

    public final MCPOAuthConfig browserBlock(MCPOAuthConfig discovered) {
        MCPOAuthConfig mCPOAuthConfigCopy$default;
        return (discovered == null || (mCPOAuthConfigCopy$default = MCPOAuthConfig.copy$default(discovered, MCPOAuthConfig.MODE_DYNAMIC, null, null, null, null, null, 62, null)) == null) ? new MCPOAuthConfig(MCPOAuthConfig.MODE_DYNAMIC, null, null, null, null, null, 62, null) : mCPOAuthConfigCopy$default;
    }

    public final boolean canSignIn(String name, String url, boolean busy) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        return (busy || StringsKt.isBlank(name) || StringsKt.isBlank(url)) ? false : true;
    }
}
