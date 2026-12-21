package com.openminis.app.provider;

import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: OpenCodeSessionHeader.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/provider/OpenCodeSessionHeader;", "", "<init>", "()V", "HEADER", "", "HOST", "matches", "", "baseUrl", "headersFor", "", "sessionId", "isPersistedSessionId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenCodeSessionHeader {
    public static final int $stable = 0;
    public static final String HEADER = "x-opencode-session";
    private static final String HOST = "opencode.ai";
    public static final OpenCodeSessionHeader INSTANCE = new OpenCodeSessionHeader();

    private OpenCodeSessionHeader() {
    }

    public final boolean matches(String baseUrl) {
        String raw;
        String host;
        if (baseUrl != null && (raw = StringsKt.trim((CharSequence) baseUrl).toString()) != null) {
            if (!(raw.length() > 0)) {
                raw = null;
            }
            if (raw != null) {
                String normalized = StringsKt.contains$default((CharSequence) raw, (CharSequence) "://", false, 2, (Object) null) ? raw : "https://" + raw;
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(normalized);
                if (httpUrl == null || (host = httpUrl.host()) == null) {
                    return false;
                }
                return Intrinsics.areEqual(host, HOST) || StringsKt.endsWith$default(host, ".opencode.ai", false, 2, (Object) null);
            }
        }
        return false;
    }

    public final Map<String, String> headersFor(String baseUrl, String sessionId) {
        if (!matches(baseUrl)) {
            return MapsKt.emptyMap();
        }
        String id = sessionId != null ? StringsKt.trim((CharSequence) sessionId).toString() : null;
        if (id == null) {
            id = "";
        }
        return !isPersistedSessionId(id) ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to(HEADER, id));
    }

    public final boolean isPersistedSessionId(String sessionId) {
        String id = sessionId != null ? StringsKt.trim((CharSequence) sessionId).toString() : null;
        if (id == null) {
            id = "";
        }
        return (id.length() > 0) && !StringsKt.startsWith$default(id, DshToolRegistry.SEP, false, 2, (Object) null);
    }
}
