package com.openminis.app.provider;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Request;

/* JADX INFO: compiled from: UserAgentOverride.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¨\u0006\u0005"}, d2 = {"applyUserAgentOverride", "Lokhttp3/Request$Builder;", "customUserAgent", "", "defaultUserAgent", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UserAgentOverrideKt {
    public static /* synthetic */ Request.Builder applyUserAgentOverride$default(Request.Builder builder, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = MinisUserAgent.INSTANCE.getDEFAULT();
        }
        return applyUserAgentOverride(builder, str, str2);
    }

    public static final Request.Builder applyUserAgentOverride(Request.Builder $this$applyUserAgentOverride, String customUserAgent, String defaultUserAgent) {
        Intrinsics.checkNotNullParameter($this$applyUserAgentOverride, "<this>");
        String ua = customUserAgent != null ? StringsKt.trim((CharSequence) customUserAgent).toString() : null;
        String str = ua;
        if (!(str == null || str.length() == 0)) {
            $this$applyUserAgentOverride.header(HttpHeaders.USER_AGENT, ua);
        } else if (defaultUserAgent != null) {
            $this$applyUserAgentOverride.header(HttpHeaders.USER_AGENT, defaultUserAgent);
        }
        return $this$applyUserAgentOverride;
    }
}
