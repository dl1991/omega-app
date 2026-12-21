package com.openminis.app.mcp.oauth;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.util.EncryptedPrefsFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0019\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J \u0010\u001c\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthStore;", "", "<init>", "()V", "TAG", "", "FILE", "prefsRef", "Landroid/content/SharedPreferences;", "prefs", "context", "Landroid/content/Context;", "secretKey", "server", "tokensKey", "setClientSecret", "", "secret", "clientSecret", "setTokens", "tokens", "Lcom/openminis/app/mcp/oauth/MCPOAuthStore$StoredTokens;", "isAuthorized", "", "signOut", "purge", "registrationSecretKey", "issuer", "setRegistrationSecret", "registrationSecret", "StoredTokens", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MCPOAuthStore {
    private static final String FILE = "mcp_oauth_secrets";
    private static final String TAG = "MCPOAuthStore";
    private static volatile SharedPreferences prefsRef;
    public static final MCPOAuthStore INSTANCE = new MCPOAuthStore();
    public static final int $stable = 8;

    private MCPOAuthStore() {
    }

    /* JADX INFO: compiled from: MCPOAuthStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/mcp/oauth/MCPOAuthStore$StoredTokens;", "", "accessToken", "", "refreshToken", "expiresAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getExpiresAtMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StoredTokens {
        public static final int $stable = 0;
        private final String accessToken;
        private final long expiresAtMs;
        private final String refreshToken;

        public static /* synthetic */ StoredTokens copy$default(StoredTokens storedTokens, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = storedTokens.accessToken;
            }
            if ((i & 2) != 0) {
                str2 = storedTokens.refreshToken;
            }
            if ((i & 4) != 0) {
                j = storedTokens.expiresAtMs;
            }
            return storedTokens.copy(str, str2, j);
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
        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        public final StoredTokens copy(String accessToken, String refreshToken, long expiresAtMs) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            return new StoredTokens(accessToken, refreshToken, expiresAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoredTokens)) {
                return false;
            }
            StoredTokens storedTokens = (StoredTokens) other;
            return Intrinsics.areEqual(this.accessToken, storedTokens.accessToken) && Intrinsics.areEqual(this.refreshToken, storedTokens.refreshToken) && this.expiresAtMs == storedTokens.expiresAtMs;
        }

        public int hashCode() {
            return (((this.accessToken.hashCode() * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + Long.hashCode(this.expiresAtMs);
        }

        public String toString() {
            return "StoredTokens(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresAtMs=" + this.expiresAtMs + ")";
        }

        public StoredTokens(String accessToken, String refreshToken, long expiresAtMs) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.expiresAtMs = expiresAtMs;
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
    }

    private final SharedPreferences prefs(Context context) {
        SharedPreferences it;
        SharedPreferences sharedPreferences = prefsRef;
        if (sharedPreferences == null) {
            synchronized (this) {
                it = prefsRef;
                if (it == null) {
                    EncryptedPrefsFactory encryptedPrefsFactory = EncryptedPrefsFactory.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    it = encryptedPrefsFactory.safeCreate(applicationContext, FILE);
                    prefsRef = it;
                }
            }
            return it;
        }
        return sharedPreferences;
    }

    private final String secretKey(String server) {
        return "secret::" + server;
    }

    private final String tokensKey(String server) {
        return "tokens::" + server;
    }

    public final void setClientSecret(Context context, String server, String secret) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        SharedPreferences p = prefs(context);
        String str = secret;
        if (str == null || str.length() == 0) {
            p.edit().remove(secretKey(server)).apply();
        } else {
            p.edit().putString(secretKey(server), secret).apply();
        }
    }

    public final String clientSecret(Context context, String server) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        String it = prefs(context).getString(secretKey(server), null);
        if (it == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    public final void setTokens(Context context, String server, StoredTokens tokens) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        JSONObject json = new JSONObject();
        json.put("access_token", tokens.getAccessToken());
        String it = tokens.getRefreshToken();
        if (it != null) {
            json.put("refresh_token", it);
        }
        json.put("expires_at_ms", tokens.getExpiresAtMs());
        prefs(context).edit().putString(tokensKey(server), json.toString()).apply();
    }

    public final StoredTokens tokens(Context context, String server) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        String raw = prefs(context).getString(tokensKey(server), null);
        if (raw == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MCPOAuthStore mCPOAuthStore = this;
            JSONObject o = new JSONObject(raw);
            String string = o.getString("access_token");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = o.optString("refresh_token", "");
            if (StringsKt.isBlank(strOptString)) {
                strOptString = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(new StoredTokens(string, strOptString, o.optLong("expires_at_ms", 0L)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "corrupt tokens for " + server + ": " + it.getMessage());
        }
        return (StoredTokens) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final boolean isAuthorized(Context context, String server) {
        String accessToken;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        StoredTokens storedTokens = tokens(context, server);
        if (storedTokens == null || (accessToken = storedTokens.getAccessToken()) == null) {
            return false;
        }
        return accessToken.length() > 0;
    }

    public final void signOut(Context context, String server) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        prefs(context).edit().remove(tokensKey(server)).apply();
    }

    public final void purge(Context context, String server) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(server, "server");
        prefs(context).edit().remove(tokensKey(server)).remove(secretKey(server)).apply();
    }

    private final String registrationSecretKey(String issuer) {
        return "dcr::" + issuer + "::secret";
    }

    public final void setRegistrationSecret(Context context, String issuer, String secret) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        SharedPreferences p = prefs(context);
        String trimmed = secret != null ? StringsKt.trim((CharSequence) secret).toString() : null;
        if (trimmed == null) {
            trimmed = "";
        }
        if (trimmed.length() == 0) {
            p.edit().remove(registrationSecretKey(issuer)).apply();
        } else {
            p.edit().putString(registrationSecretKey(issuer), trimmed).apply();
        }
    }

    public final String registrationSecret(Context context, String issuer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        String it = prefs(context).getString(registrationSecretKey(issuer), null);
        if (it == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }
}
