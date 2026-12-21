package com.openminis.app.mikova.oauth;

import com.openminis.app.BuildConfig;
import com.openminis.app.auth.CopilotDeviceFlow;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OAuthBroker.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/openminis/app/mikova/oauth/OAuthProviders;", "", "<init>", "()V", "all", "", "", "Lcom/openminis/app/mikova/oauth/OAuthProvider;", "getAll", "()Ljava/util/Map;", "get", "serviceId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthProviders {
    public static final int $stable;
    public static final OAuthProviders INSTANCE = new OAuthProviders();
    private static final Map<String, OAuthProvider> all;

    private OAuthProviders() {
    }

    public final Map<String, OAuthProvider> getAll() {
        return all;
    }

    static {
        Iterable $this$associateBy$iv = CollectionsKt.listOf((Object[]) new OAuthProvider[]{new OAuthProvider("gemini", "Gemini", "https://accounts.google.com/o/oauth2/v2/auth", "https://oauth2.googleapis.com/token", "<PH:GOOGLE_CLIENT_ID>", "https://www.googleapis.com/auth/cloud-platform openid email profile", null, false, null, 448, null), new OAuthProvider("gmail", "Gmail", "https://accounts.google.com/o/oauth2/v2/auth", "https://oauth2.googleapis.com/token", "<PH:GOOGLE_CLIENT_ID>", "https://mail.google.com/ openid email profile", null, false, null, 448, null), new OAuthProvider("openai", "OpenAI", "https://auth.openai.com/oauth/authorize", "https://auth.openai.com/oauth/token", "<PH:OPENAI_CLIENT_ID>", "openid profile email", null, false, "<PH:OPENAI_CLIENT_SECRET>", 192, null), new OAuthProvider("claude", "Claude", "https://claude.ai/oauth/authorize", "https://claude.ai/v1/oauth/token", "<PH:CLAUDE_CLIENT_ID>", "user:profile", null, false, null, 448, null), new OAuthProvider("outlook", "Outlook", "https://login.microsoftonline.com/common/oauth2/v2.0/authorize", "https://login.microsoftonline.com/common/oauth2/v2.0/token", "<PH:MS_CLIENT_ID>", "openid email profile Mail.Read Mail.Send offline_access", null, false, null, 448, null), new OAuthProvider("notion", "Notion", "https://api.notion.com/v1/oauth/authorize", "https://api.notion.com/v1/oauth/token", "<PH:NOTION_CLIENT_ID>", "", null, false, "<PH:NOTION_CLIENT_SECRET>", 64, null), new OAuthProvider(BuildConfig.FLAVOR, "GitHub", "https://github.com/login/oauth/authorize", CopilotDeviceFlow.ACCESS_TOKEN_URL, "<PH:GITHUB_CLIENT_ID>", "repo user:email", null, false, "<PH:GITHUB_CLIENT_SECRET>", 64, null)});
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            OAuthProvider it = (OAuthProvider) element$iv$iv;
            destination$iv$iv.put(it.getId(), element$iv$iv);
        }
        all = destination$iv$iv;
        $stable = 8;
    }

    public final OAuthProvider get(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        return all.get(serviceId);
    }
}
