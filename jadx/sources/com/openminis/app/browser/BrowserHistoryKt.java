package com.openminis.app.browser;

import com.google.android.gms.common.internal.ImagesContract;
import java.net.URI;
import kotlin.Metadata;

/* JADX INFO: compiled from: BrowserHistory.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¨\u0006\u0003"}, d2 = {"extractDomain", "", ImagesContract.URL, "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserHistoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractDomain(String url) {
        try {
            String host = new URI(url).getHost();
            return host == null ? "" : host;
        } catch (Exception e) {
            return "";
        }
    }
}
