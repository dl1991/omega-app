package com.openminis.app.mcp.oauth;

import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: MCPOAuthStorage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/openminis/app/mcp/oauth/McpDcrCache;", "", "v1", "Lorg/json/JSONObject;", "v2", "setV1", "", "map", "setV2", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpDcrCache {
    void setV1(JSONObject map);

    void setV2(JSONObject map);

    JSONObject v1();

    JSONObject v2();
}
