package com.mibot.cap.web.cdp;

import com.mibot.cap.web.WebTab;
import com.mibot.core.cap.web.cdp.CdpSession;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebDevtools.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WebDevtools$provider$1 extends FunctionReferenceImpl implements Function1<WebTab, CdpSession> {
    WebDevtools$provider$1(Object obj) {
        super(1, obj, WebDevtools.class, "cached", "cached(Lcom/mibot/cap/web/WebTab;)Lcom/mibot/core/cap/web/cdp/CdpSession;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CdpSession invoke(WebTab p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((WebDevtools) this.receiver).cached(p0);
    }
}
