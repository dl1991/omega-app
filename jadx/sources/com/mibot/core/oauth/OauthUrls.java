package com.mibot.core.oauth;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¨\u0006\f"}, d2 = {"Lcom/mibot/core/oauth/OauthUrls;", "", "<init>", "()V", "check", "Lokhttp3/HttpUrl;", ImagesContract.URL, "", "allowedHosts", "", "allowed", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OauthUrls {
    public static final OauthUrls INSTANCE = new OauthUrls();

    private OauthUrls() {
    }

    public final HttpUrl check(String url, Set<String> allowedHosts) throws AccountSignInException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        if (!allowed(url, allowedHosts)) {
            throw new AccountSignInException(AccountSignInFailure.BadIssuer, "host", null, 4, null);
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        Intrinsics.checkNotNull(httpUrl);
        return httpUrl;
    }

    public final boolean allowed(String url, Set<String> allowedHosts) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        HttpUrl u = HttpUrl.INSTANCE.parse(url);
        if (u == null) {
            return false;
        }
        boolean z = true;
        if (u.username().length() > 0) {
            return false;
        }
        if (!Intrinsics.areEqual(u.host(), "127.0.0.1") && !Intrinsics.areEqual(u.host(), "localhost")) {
            z = false;
        }
        boolean local = z;
        if (local || Intrinsics.areEqual(u.scheme(), ProxyConfig.MATCH_HTTPS)) {
            return allowedHosts.contains(u.host());
        }
        return false;
    }
}
