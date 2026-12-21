package com.mibot.core.model;

import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ClientHeaders.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/model/ClientHeaders;", "", "<init>", "()V", "of", "", "", "userAgent", "sessionHeader", "session", "Lcom/mibot/core/model/ModelSession;", "of-7ilxESg", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientHeaders {
    public static final ClientHeaders INSTANCE = new ClientHeaders();

    private ClientHeaders() {
    }

    /* JADX INFO: renamed from: of-7ilxESg, reason: not valid java name */
    public final Map<String, String> m8773of7ilxESg(String userAgent, String sessionHeader, String session) {
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(session, "session");
        Map $this$of_7ilxESg_u24lambda_u240 = MapsKt.createMapBuilder();
        $this$of_7ilxESg_u24lambda_u240.put(HttpHeaders.USER_AGENT, userAgent);
        String str = sessionHeader;
        if (!(str == null || StringsKt.isBlank(str))) {
            $this$of_7ilxESg_u24lambda_u240.put(StringsKt.trim((CharSequence) sessionHeader).toString(), session);
        }
        return MapsKt.build($this$of_7ilxESg_u24lambda_u240);
    }
}
