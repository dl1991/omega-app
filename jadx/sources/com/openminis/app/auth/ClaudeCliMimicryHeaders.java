package com.openminis.app.auth;

import com.google.common.net.HttpHeaders;
import com.mibot.cap.web.cdp.DesktopProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: ClaudeCliMimicryHeaders.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/auth/ClaudeCliMimicryHeaders;", "", "<init>", "()V", Rule.ALL, "", "Lkotlin/Pair;", "", "getALL", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClaudeCliMimicryHeaders {
    public static final ClaudeCliMimicryHeaders INSTANCE = new ClaudeCliMimicryHeaders();
    private static final List<Pair<String, String>> ALL = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(HttpHeaders.USER_AGENT, "claude-cli/2.1.280 (external, cli)"), TuplesKt.to("X-Stainless-Lang", "js"), TuplesKt.to("X-Stainless-Package-Version", "0.106.0"), TuplesKt.to("X-Stainless-OS", DesktopProfile.PLATFORM), TuplesKt.to("X-Stainless-Arch", "arm64"), TuplesKt.to("X-Stainless-Runtime", "node"), TuplesKt.to("X-Stainless-Runtime-Version", "v24.18.0"), TuplesKt.to("X-Stainless-Retry-Count", "0"), TuplesKt.to("X-Stainless-Timeout", "600"), TuplesKt.to("X-App", "cli"), TuplesKt.to("Anthropic-Dangerous-Direct-Browser-Access", "true")});
    public static final int $stable = 8;

    private ClaudeCliMimicryHeaders() {
    }

    public final List<Pair<String, String>> getALL() {
        return ALL;
    }
}
