package com.openminis.app.mcp.oauth;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthStorage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mcp/oauth/PrefsMcpDcrCache;", "Lcom/openminis/app/mcp/oauth/McpDcrCache;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "read", "Lorg/json/JSONObject;", "key", "", "v1", "v2", "setV1", "", "map", "setV2", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrefsMcpDcrCache implements McpDcrCache {
    private static final String FILE = "mcp_oauth_dcr";
    public static final String KEY_V1 = "mcp.oauth.dcr.clients.v1";
    public static final String KEY_V2 = "mcp.oauth.dcr.clients.v2";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public PrefsMcpDcrCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getApplicationContext().getSharedPreferences(FILE, 0);
    }

    private final JSONObject read(String key) {
        Object objM13175constructorimpl;
        String it = this.prefs.getString(key, null);
        if (it == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PrefsMcpDcrCache prefsMcpDcrCache = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(it));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JSONObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    @Override // com.openminis.app.mcp.oauth.McpDcrCache
    public JSONObject v1() {
        return read(KEY_V1);
    }

    @Override // com.openminis.app.mcp.oauth.McpDcrCache
    public JSONObject v2() {
        return read(KEY_V2);
    }

    @Override // com.openminis.app.mcp.oauth.McpDcrCache
    public void setV1(JSONObject map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.prefs.edit().putString(KEY_V1, map.toString()).apply();
    }

    @Override // com.openminis.app.mcp.oauth.McpDcrCache
    public void setV2(JSONObject map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.prefs.edit().putString(KEY_V2, map.toString()).apply();
    }
}
