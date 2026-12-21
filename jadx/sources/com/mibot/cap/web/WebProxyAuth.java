package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: WebProxy.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/WebProxyAuth;", "", "<init>", "()V", "answers", "", "onPageStarted", "", "credentialsFor", "Lkotlin/Pair;", "", "host", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebProxyAuth {
    public static final int $stable = 8;
    private int answers;

    public final void onPageStarted() {
        this.answers = 0;
    }

    public final Pair<String, String> credentialsFor(String host) {
        Pair<String, String> pairCredentialsFor = WebProxy.INSTANCE.credentialsFor(host);
        if (pairCredentialsFor == null || this.answers >= 3) {
            return null;
        }
        this.answers++;
        return pairCredentialsFor;
    }
}
