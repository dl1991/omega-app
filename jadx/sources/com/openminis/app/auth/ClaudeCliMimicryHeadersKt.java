package com.openminis.app.auth;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* JADX INFO: compiled from: ClaudeCliMimicryHeaders.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"applyClaudeCliMimicryHeaders", "Lokhttp3/Request$Builder;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ClaudeCliMimicryHeadersKt {
    public static final Request.Builder applyClaudeCliMimicryHeaders(Request.Builder $this$applyClaudeCliMimicryHeaders) {
        Intrinsics.checkNotNullParameter($this$applyClaudeCliMimicryHeaders, "<this>");
        for (Pair<String, String> pair : ClaudeCliMimicryHeaders.INSTANCE.getALL()) {
            String name = pair.component1();
            String value = pair.component2();
            $this$applyClaudeCliMimicryHeaders.header(name, value);
        }
        return $this$applyClaudeCliMimicryHeaders;
    }
}
