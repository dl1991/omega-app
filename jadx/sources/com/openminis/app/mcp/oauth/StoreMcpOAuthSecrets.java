package com.openminis.app.mcp.oauth;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: MCPOAuthStorage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u001a\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mcp/oauth/StoreMcpOAuthSecrets;", "Lcom/openminis/app/mcp/oauth/McpOAuthSecrets;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "clientSecret", "", "server", "setClientSecret", "", "secret", "tokens", "Lcom/openminis/app/mcp/oauth/MCPOAuthStore$StoredTokens;", "setTokens", "signOut", "purge", "registrationSecret", "issuer", "setRegistrationSecret", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StoreMcpOAuthSecrets implements McpOAuthSecrets {
    public static final int $stable = 8;
    private final Context context;

    public StoreMcpOAuthSecrets(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public String clientSecret(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        return MCPOAuthStore.INSTANCE.clientSecret(this.context, server);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public void setClientSecret(String server, String secret) {
        String string;
        Intrinsics.checkNotNullParameter(server, "server");
        MCPOAuthStore mCPOAuthStore = MCPOAuthStore.INSTANCE;
        Context context = this.context;
        String str = null;
        if (secret != null && (string = StringsKt.trim((CharSequence) secret).toString()) != null) {
            String str2 = string;
            if (!(str2.length() == 0)) {
                str = str2;
            }
            str = str;
        }
        mCPOAuthStore.setClientSecret(context, server, str);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public MCPOAuthStore.StoredTokens tokens(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        return MCPOAuthStore.INSTANCE.tokens(this.context, server);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public void setTokens(String server, MCPOAuthStore.StoredTokens tokens) throws JSONException {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        MCPOAuthStore.INSTANCE.setTokens(this.context, server, tokens);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public void signOut(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        MCPOAuthStore.INSTANCE.signOut(this.context, server);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public void purge(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        MCPOAuthStore.INSTANCE.purge(this.context, server);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public String registrationSecret(String issuer) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        return MCPOAuthStore.INSTANCE.registrationSecret(this.context, issuer);
    }

    @Override // com.openminis.app.mcp.oauth.McpOAuthSecrets
    public void setRegistrationSecret(String issuer, String secret) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        MCPOAuthStore.INSTANCE.setRegistrationSecret(this.context, issuer, secret);
    }
}
