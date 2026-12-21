package com.openminis.app.mcp.oauth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthConfig.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014¨\u0006%"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "", "mode", "", "clientId", "authorizationEndpoint", "tokenEndpoint", "scopes", "redirectUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMode", "()Ljava/lang/String;", "getClientId", "getAuthorizationEndpoint", "getTokenEndpoint", "getScopes", "getRedirectUri", "isConfigured", "", "()Z", "isDynamic", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MCPOAuthConfig {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String MODE_DYNAMIC = "dynamic";
    public static final String MODE_STATIC = "static";
    private final String authorizationEndpoint;
    private final String clientId;
    private final String mode;
    private final String redirectUri;
    private final String scopes;
    private final String tokenEndpoint;

    public MCPOAuthConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ MCPOAuthConfig copy$default(MCPOAuthConfig mCPOAuthConfig, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mCPOAuthConfig.mode;
        }
        if ((i & 2) != 0) {
            str2 = mCPOAuthConfig.clientId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = mCPOAuthConfig.authorizationEndpoint;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = mCPOAuthConfig.tokenEndpoint;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = mCPOAuthConfig.scopes;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = mCPOAuthConfig.redirectUri;
        }
        return mCPOAuthConfig.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthorizationEndpoint() {
        return this.authorizationEndpoint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScopes() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final MCPOAuthConfig copy(String mode, String clientId, String authorizationEndpoint, String tokenEndpoint, String scopes, String redirectUri) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(authorizationEndpoint, "authorizationEndpoint");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        return new MCPOAuthConfig(mode, clientId, authorizationEndpoint, tokenEndpoint, scopes, redirectUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MCPOAuthConfig)) {
            return false;
        }
        MCPOAuthConfig mCPOAuthConfig = (MCPOAuthConfig) other;
        return Intrinsics.areEqual(this.mode, mCPOAuthConfig.mode) && Intrinsics.areEqual(this.clientId, mCPOAuthConfig.clientId) && Intrinsics.areEqual(this.authorizationEndpoint, mCPOAuthConfig.authorizationEndpoint) && Intrinsics.areEqual(this.tokenEndpoint, mCPOAuthConfig.tokenEndpoint) && Intrinsics.areEqual(this.scopes, mCPOAuthConfig.scopes) && Intrinsics.areEqual(this.redirectUri, mCPOAuthConfig.redirectUri);
    }

    public int hashCode() {
        return (((((((((this.mode.hashCode() * 31) + this.clientId.hashCode()) * 31) + this.authorizationEndpoint.hashCode()) * 31) + this.tokenEndpoint.hashCode()) * 31) + (this.scopes == null ? 0 : this.scopes.hashCode())) * 31) + (this.redirectUri != null ? this.redirectUri.hashCode() : 0);
    }

    public String toString() {
        return "MCPOAuthConfig(mode=" + this.mode + ", clientId=" + this.clientId + ", authorizationEndpoint=" + this.authorizationEndpoint + ", tokenEndpoint=" + this.tokenEndpoint + ", scopes=" + this.scopes + ", redirectUri=" + this.redirectUri + ")";
    }

    public MCPOAuthConfig(String mode, String clientId, String authorizationEndpoint, String tokenEndpoint, String scopes, String redirectUri) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(authorizationEndpoint, "authorizationEndpoint");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        this.mode = mode;
        this.clientId = clientId;
        this.authorizationEndpoint = authorizationEndpoint;
        this.tokenEndpoint = tokenEndpoint;
        this.scopes = scopes;
        this.redirectUri = redirectUri;
    }

    public /* synthetic */ MCPOAuthConfig(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MODE_STATIC : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) == 0 ? str4 : "", (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getAuthorizationEndpoint() {
        return this.authorizationEndpoint;
    }

    public final String getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    public final String getScopes() {
        return this.scopes;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final boolean isConfigured() {
        return (StringsKt.isBlank(this.clientId) || StringsKt.isBlank(this.authorizationEndpoint) || StringsKt.isBlank(this.tokenEndpoint)) ? false : true;
    }

    public final boolean isDynamic() {
        return Intrinsics.areEqual(this.mode, MODE_DYNAMIC);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u246 = new JSONObject();
        $this$toJson_u24lambda_u246.put("mode", this.mode);
        $this$toJson_u24lambda_u246.put("clientId", this.clientId);
        $this$toJson_u24lambda_u246.put("authorizationEndpoint", this.authorizationEndpoint);
        $this$toJson_u24lambda_u246.put("tokenEndpoint", this.tokenEndpoint);
        String it = this.scopes;
        if (it != null) {
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            if (it != null) {
                $this$toJson_u24lambda_u246.put("scopes", it);
            }
        }
        String it2 = this.redirectUri;
        if (it2 != null) {
            if (StringsKt.isBlank(it2)) {
                it2 = null;
            }
            if (it2 != null) {
                $this$toJson_u24lambda_u246.put("redirectURI", it2);
            }
        }
        $this$toJson_u24lambda_u246.put("client_id", this.clientId);
        $this$toJson_u24lambda_u246.put("authorization_endpoint", this.authorizationEndpoint);
        $this$toJson_u24lambda_u246.put("token_endpoint", this.tokenEndpoint);
        String it3 = this.redirectUri;
        if (it3 != null) {
            String it4 = StringsKt.isBlank(it3) ? null : it3;
            if (it4 != null) {
                $this$toJson_u24lambda_u246.put("redirect_uri", it4);
            }
        }
        return $this$toJson_u24lambda_u246;
    }

    /* JADX INFO: compiled from: MCPOAuthConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthConfig$Companion;", "", "<init>", "()V", "MODE_STATIC", "", "MODE_DYNAMIC", "fromJson", "Lcom/openminis/app/mcp/oauth/MCPOAuthConfig;", "obj", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MCPOAuthConfig fromJson(JSONObject obj) {
            if (obj == null) {
                return null;
            }
            String str = MCPOAuthConfig.MODE_STATIC;
            String strOptString = obj.optString("mode", MCPOAuthConfig.MODE_STATIC);
            if (!StringsKt.isBlank(strOptString)) {
                str = strOptString;
            }
            Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
            String str2 = str;
            String strFromJson$str = fromJson$str(obj, "clientId", "client_id");
            String strFromJson$str2 = fromJson$str(obj, "authorizationEndpoint", "authorization_endpoint");
            String strFromJson$str3 = fromJson$str(obj, "tokenEndpoint", "token_endpoint");
            String strOptString2 = obj.optString("scopes", "");
            if (StringsKt.isBlank(strOptString2)) {
                strOptString2 = null;
            }
            String str3 = strOptString2;
            String strFromJson$str4 = fromJson$str(obj, "redirectURI", "redirect_uri");
            if (StringsKt.isBlank(strFromJson$str4)) {
                strFromJson$str4 = null;
            }
            MCPOAuthConfig config = new MCPOAuthConfig(str2, strFromJson$str, strFromJson$str2, strFromJson$str3, str3, strFromJson$str4);
            if (config.isDynamic()) {
                return config;
            }
            if (StringsKt.isBlank(config.getClientId()) && StringsKt.isBlank(config.getAuthorizationEndpoint()) && StringsKt.isBlank(config.getTokenEndpoint())) {
                return null;
            }
            return config;
        }

        private static final String fromJson$str(JSONObject $obj, String camel, String snake) {
            String strOptString = $obj.optString(camel, "");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = $obj.optString(snake, "");
            }
            Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
            return strOptString;
        }
    }
}
