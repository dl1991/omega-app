package com.openminis.app.ui.webview;

import android.webkit.RenderProcessGoneDetail;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewRenderProcess.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/webview/WebViewRenderProcess;", "", "<init>", "()V", "TAG", "", "handle", "", "owner", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewRenderProcess {
    public static final int $stable = 0;
    public static final WebViewRenderProcess INSTANCE = new WebViewRenderProcess();
    private static final String TAG = "WebViewRenderProcess";

    private WebViewRenderProcess() {
    }

    public final boolean handle(String owner, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Boolean didCrash = detail != null ? Boolean.valueOf(detail.didCrash()) : null;
        Integer priority = detail != null ? Integer.valueOf(detail.rendererPriorityAtExit()) : null;
        AppLogger.INSTANCE.warning(TAG, "renderer gone owner=" + owner + " didCrash=" + didCrash + " priorityAtExit=" + priority + " — handled, host process kept alive");
        return true;
    }
}
