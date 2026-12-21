package com.openminis.app.mcp.oauth;

import kotlin.Metadata;

/* JADX INFO: compiled from: MCPOAuthStorage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0003H&J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mcp/oauth/McpOAuthSecrets;", "", "clientSecret", "", "server", "setClientSecret", "", "secret", "tokens", "Lcom/openminis/app/mcp/oauth/MCPOAuthStore$StoredTokens;", "setTokens", "signOut", "purge", "registrationSecret", "issuer", "setRegistrationSecret", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpOAuthSecrets {
    String clientSecret(String server);

    void purge(String server);

    String registrationSecret(String issuer);

    void setClientSecret(String server, String secret);

    void setRegistrationSecret(String issuer, String secret);

    void setTokens(String server, MCPOAuthStore.StoredTokens tokens);

    void signOut(String server);

    MCPOAuthStore.StoredTokens tokens(String server);
}
