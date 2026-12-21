package com.openminis.app.ui.webview;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewRenderProcess.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"onRenderProcessGoneHandled", "", "Landroid/webkit/WebView;", "owner", "", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebViewRenderProcessKt {
    public static final boolean onRenderProcessGoneHandled(WebView $this$onRenderProcessGoneHandled, String owner, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter($this$onRenderProcessGoneHandled, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return WebViewRenderProcess.INSTANCE.handle(owner, detail);
    }
}
