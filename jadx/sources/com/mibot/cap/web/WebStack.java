package com.mibot.cap.web;

import android.content.Context;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewAssetLoader;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.mibot.core.net.NetProxy;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.mibot.takeover.HandoverActivity;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: WebStack.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 V2\u00020\u0001:\u0002UVB=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010/\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010<\u001a\u0002012\u0006\u0010*\u001a\u00020+J\u000e\u0010=\u001a\u00020(2\u0006\u0010*\u001a\u00020+J\u0016\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020+2\u0006\u0010@\u001a\u00020+J\u000e\u0010A\u001a\u0002012\u0006\u0010*\u001a\u00020+JD\u0010B\u001a\u0002012\u0006\u0010C\u001a\u00020\u00052\b\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020F2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020(0H2\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0!J\u0010\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u000201J\u0006\u0010S\u001a\u00020(J\u0010\u0010T\u001a\u0002012\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u00104\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00105\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u00108\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b9\u00107R\u0011\u0010:\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b;\u00107R(\u0010N\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020F\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006W"}, d2 = {"Lcom/mibot/cap/web/WebStack;", "", "context", "Landroid/content/Context;", "taskId", "", "host", "Lcom/mibot/cap/web/WebHost;", "pool", "Lcom/mibot/cap/web/WebTabPool;", "workspace", "Lcom/mibot/cap/web/WebStack$Workspace;", "keeper", "Lcom/mibot/cap/web/PageKeeper;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mibot/cap/web/WebHost;Lcom/mibot/cap/web/WebTabPool;Lcom/mibot/cap/web/WebStack$Workspace;Lcom/mibot/cap/web/PageKeeper;)V", "getTaskId", "()Ljava/lang/String;", "getHost", "()Lcom/mibot/cap/web/WebHost;", "getPool", "()Lcom/mibot/cap/web/WebTabPool;", "transfers", "Lkotlinx/coroutines/CoroutineScope;", "files", "Lcom/mibot/cap/web/WebFiles;", "getFiles", "()Lcom/mibot/cap/web/WebFiles;", "screen", "Lcom/mibot/cap/web/WebScreen;", "getScreen", "()Lcom/mibot/cap/web/WebScreen;", "keepOrigin", "Lkotlin/Function0;", "Lcom/mibot/cap/web/KeptOrigin;", "getKeepOrigin", "()Lkotlin/jvm/functions/Function0;", "setKeepOrigin", "(Lkotlin/jvm/functions/Function0;)V", "onDownload", "", "f", "tab", "Lcom/mibot/cap/web/WebTab;", ImagesContract.URL, "ua", "cd", "mime", "sameOrigin", "", "a", "b", "handedTab", "handedOver", "getHandedOver", "()Z", "hasVisibleTab", "getHasVisibleTab", "onBorrowedTab", "getOnBorrowedTab", "borrow", "giveBack", "swapBorrowed", "prev", HelperHandoff.KEY_NEXT, "adopt", "showForTakeover", HelperHandoff.KEY_REASON, "message", "waitKey", "", "actions", "Lkotlin/Function1;", "Lcom/mibot/cap/web/WebHandover$Action;", "currentKey", "returnFromTakeover", "Lcom/mibot/takeover/HandoverActivity;", "loggedIn", "borrowedTouches", "getBorrowedTouches", "()Lkotlin/jvm/functions/Function1;", "setBorrowedTouches", "(Lkotlin/jvm/functions/Function1;)V", AppAfterTask.CLOSE, "handOff", "Workspace", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebStack {
    private static final String TAG = "MikaWebStack";
    private volatile Function1<? super WebTab, Integer> borrowedTouches;
    private final Context context;
    private final WebFiles files;
    private volatile WebTab handedTab;
    private final WebHost host;
    private volatile Function0<KeptOrigin> keepOrigin;
    private final PageKeeper keeper;
    private final WebTabPool pool;
    private final WebScreen screen;
    private final String taskId;
    private final CoroutineScope transfers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ WebStack(Context context, String str, WebHost webHost, WebTabPool webTabPool, Workspace workspace, PageKeeper pageKeeper, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, webHost, webTabPool, workspace, pageKeeper);
    }

    private WebStack(Context context, String taskId, WebHost host, WebTabPool pool, Workspace workspace, PageKeeper keeper) {
        WebFiles webFiles;
        Function0 function0;
        this.context = context;
        this.taskId = taskId;
        this.host = host;
        this.pool = pool;
        this.keeper = keeper;
        this.transfers = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        if (workspace == null) {
            webFiles = null;
        } else {
            WebDownloads downloads = new WebDownloads(workspace.getDir(), workspace.getGate(), workspace.getTree(), NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null), new Function1() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebStack.files$lambda$1$lambda$0((String) obj);
                }
            }, this.transfers, 0L, 0L, 0, 0L, 0L, null, null, 8128, null);
            webFiles = new WebFiles(this.context, workspace.getDir(), downloads, workspace.getGate(), this.transfers, 0L, 32, null);
        }
        this.files = webFiles;
        WebTabPool webTabPool = this.pool;
        String str = this.taskId;
        WebHost webHost = this.host;
        WebStack$screen$1 webStack$screen$1 = WebStack$screen$1.INSTANCE;
        WebFiles webFiles2 = this.files;
        final PageKeeper k = this.keeper;
        if (k == null) {
            function0 = null;
        } else {
            function0 = new Function0() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebStack.screen$lambda$3$lambda$2(k);
                }
            };
        }
        this.screen = new WebScreen(webTabPool, str, webHost, webStack$screen$1, webFiles2, function0);
        final WebFiles f = this.files;
        if (f != null) {
            this.pool.setDownloadHandler(new Function5() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return WebStack.lambda$5$lambda$4(this.f$0, f, (WebTab) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
                }
            });
        }
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final WebHost getHost() {
        return this.host;
    }

    public final WebTabPool getPool() {
        return this.pool;
    }

    /* JADX INFO: compiled from: WebStack.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/web/WebStack$Workspace;", "", "dir", "Ljava/io/File;", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "tree", "Lcom/mibot/core/workspace/SandboxTree;", "<init>", "(Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;Lcom/mibot/core/workspace/SandboxTree;)V", "getDir", "()Ljava/io/File;", "getGate", "()Lcom/mibot/core/workspace/WorkspaceFileGate;", "getTree", "()Lcom/mibot/core/workspace/SandboxTree;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Workspace {
        public static final int $stable = 8;
        private final File dir;
        private final WorkspaceFileGate gate;
        private final SandboxTree tree;

        public Workspace(File dir, WorkspaceFileGate gate, SandboxTree tree) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(gate, "gate");
            Intrinsics.checkNotNullParameter(tree, "tree");
            this.dir = dir;
            this.gate = gate;
            this.tree = tree;
        }

        public final File getDir() {
            return this.dir;
        }

        public final WorkspaceFileGate getGate() {
            return this.gate;
        }

        public final SandboxTree getTree() {
            return this.tree;
        }
    }

    public final WebFiles getFiles() {
        return this.files;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String files$lambda$1$lambda$0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return WebTab.INSTANCE.cookieManager().getCookie(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeptPage screen$lambda$3$lambda$2(PageKeeper $k) {
        return $k.getPage().getValue();
    }

    public final WebScreen getScreen() {
        return this.screen;
    }

    public final Function0<KeptOrigin> getKeepOrigin() {
        return this.keepOrigin;
    }

    public final void setKeepOrigin(Function0<KeptOrigin> function0) {
        this.keepOrigin = function0;
    }

    static final Unit lambda$5$lambda$4(WebStack this$0, WebFiles $f, WebTab tab, String url, String ua, String cd, String mime) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ua, "ua");
        this$0.onDownload($f, tab, url, ua, cd, mime);
        return Unit.INSTANCE;
    }

    private final void onDownload(WebFiles f, final WebTab tab, final String url, final String ua, final String cd, final String mime) {
        final WebDownloads d = f.getDownloads();
        Function1 pageName = new WebStack$onDownload$pageName$1(this, tab, url, null);
        if (StringsKt.startsWith(url, "http://", true) || StringsKt.startsWith(url, "https://", true)) {
            final String referer = tab.getView().getUrl();
            final Function2 viaPage = !sameOrigin(url, referer) ? null : new WebStack$onDownload$viaPage$1(this, tab, url, null);
            d.withPageName(pageName, new Function1() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebStack.onDownload$lambda$6(d, url, ua, cd, mime, referer, viaPage, (String) obj);
                }
            });
        } else {
            if (!StringsKt.startsWith(url, "blob:", true)) {
                if (StringsKt.startsWith(url, "data:", true)) {
                    d.withPageName(pageName, new Function1() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WebStack.onDownload$lambda$8(d, url, cd, (String) obj);
                        }
                    });
                    return;
                } else {
                    Log.i(TAG, "download with an unsupported address ignored");
                    return;
                }
            }
            d.withPageName(pageName, new Function1() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebStack.onDownload$lambda$7(d, url, cd, mime, this, tab, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDownload$lambda$6(WebDownloads $d, String $url, String $ua, String $cd, String $mime, String $referer, Function2 $viaPage, String name) {
        $d.start($url, $ua, $cd, $mime, $referer, name, $viaPage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDownload$lambda$7(WebDownloads $d, String $url, String $cd, String $mime, WebStack this$0, WebTab $tab, String name) {
        $d.startFrom($url, $cd, $mime, name, new WebStack$onDownload$2$1(this$0, $tab, $url, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDownload$lambda$8(WebDownloads $d, String $url, String $cd, String name) {
        $d.dataUrl($url, $cd, name);
        return Unit.INSTANCE;
    }

    private static final String sameOrigin$origin(String u) {
        HttpUrl it;
        if (u == null || (it = HttpUrl.INSTANCE.parse(u)) == null) {
            return null;
        }
        return it.scheme() + "://" + it.host() + ":" + it.port();
    }

    private final boolean sameOrigin(String a, String b) {
        String x = sameOrigin$origin(a);
        if (x == null) {
            return false;
        }
        return Intrinsics.areEqual(x, sameOrigin$origin(b));
    }

    public final boolean getHandedOver() {
        return this.handedTab != null;
    }

    public final boolean getHasVisibleTab() {
        return this.pool.current(this.taskId) != null;
    }

    public final boolean getOnBorrowedTab() {
        WebTab it = this.pool.current(this.taskId);
        return it != null && this.pool.isExternal(it.getId());
    }

    public final boolean borrow(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        boolean it = this.pool.attachExternal(this.taskId, tab);
        if (it) {
            Log.i(TAG, "task " + this.taskId + " borrowed tab " + tab.getId());
        }
        return it;
    }

    public final void giveBack(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (this.pool.detachExternal(tab.getId())) {
            Log.i(TAG, "task " + this.taskId + " returned tab " + tab.getId());
        }
    }

    public final void swapBorrowed(WebTab prev, WebTab next) {
        Intrinsics.checkNotNullParameter(prev, "prev");
        Intrinsics.checkNotNullParameter(next, "next");
        boolean wasCurrent = this.pool.current(this.taskId) == prev;
        giveBack(prev);
        if (wasCurrent || this.pool.current(this.taskId) == null) {
            borrow(next);
        }
    }

    public final boolean adopt(WebTab tab) throws Throwable {
        Intrinsics.checkNotNullParameter(tab, "tab");
        boolean wasCurrent = this.pool.current(this.taskId) == tab;
        giveBack(tab);
        boolean it = this.pool.adopt(this.taskId, tab, wasCurrent);
        if (it) {
            Log.i(TAG, "task " + this.taskId + " adopted tab " + tab.getId());
        }
        return it;
    }

    public final boolean showForTakeover(String reason, String message, int waitKey, Function1<? super WebHandover.Action, Unit> actions, Function0<Integer> currentKey) {
        boolean shown;
        String p0;
        String p1;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        WebTab tab = this.pool.current(this.taskId);
        if (tab == null) {
            return false;
        }
        this.pool.lock(tab.getId());
        if (this.pool.isExternal(tab.getId())) {
            shown = !tab.getDestroyed();
        } else {
            shown = WebHandover.INSTANCE.show(this.context, tab, this.host, reason, message, waitKey, this.taskId, actions, currentKey);
        }
        if (shown) {
            this.handedTab = tab;
        } else {
            this.pool.unlock(tab.getId());
        }
        if (shown && SiteRegistry.INSTANCE.getCHALLENGE_KINDS().contains(reason) && (p0 = tab.getView().getUrl()) != null) {
            if (!StringsKt.startsWith$default(p0, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                p0 = null;
            }
            if (p0 != null && (p1 = WebUrlPolicy.INSTANCE.host(p0)) != null) {
                WebSites.INSTANCE.registry(this.context).challenged(p1, reason);
            }
        }
        return shown;
    }

    public final HandoverActivity returnFromTakeover(boolean loggedIn) {
        WebTab tab = this.handedTab;
        String str = null;
        if (tab == null) {
            return null;
        }
        this.handedTab = null;
        if (this.pool.isExternal(tab.getId())) {
            this.pool.unlock(tab.getId());
            if (loggedIn && !tab.getDestroyed()) {
                LoginProbe.INSTANCE.probe(tab, new Function2() { // from class: com.mibot.cap.web.WebStack$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WebStack.returnFromTakeover$lambda$15(this.f$0, (String) obj, (LoginState) obj2);
                    }
                });
            }
            Function1<? super WebTab, Integer> function1 = this.borrowedTouches;
            int iIntValue = function1 != null ? function1.invoke(tab).intValue() : 0;
            String it = tab.getView().getTitle();
            if (it != null && !StringsKt.isBlank(it)) {
                str = it;
            }
            return new HandoverActivity(iIntValue, str);
        }
        HandoverActivity r = WebHandover.INSTANCE.end(loggedIn, WebSites.INSTANCE.registry(this.context), tab);
        this.pool.unlock(tab.getId());
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit returnFromTakeover$lambda$15(WebStack this$0, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoginState.SignedIn) {
            WebSites.INSTANCE.registry(this$0.context).markLoggedIn(host);
        }
        return Unit.INSTANCE;
    }

    public final Function1<WebTab, Integer> getBorrowedTouches() {
        return this.borrowedTouches;
    }

    public final void setBorrowedTouches(Function1<? super WebTab, Integer> function1) {
        this.borrowedTouches = function1;
    }

    public final void close() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Unit unit;
        boolean handed = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebStack $this$close_u24lambda_u2417 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$close_u24lambda_u2417.returnFromTakeover(false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "takeover not returned cleanly", it);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            WebStack $this$close_u24lambda_u2419 = this;
            WebTabPool webTabPool = $this$close_u24lambda_u2419.pool;
            String str = $this$close_u24lambda_u2419.taskId;
            WebScreen.KeepMark keepMark = $this$close_u24lambda_u2419.screen.getKeepMark();
            objM13175constructorimpl2 = Result.m13175constructorimpl(webTabPool.closeKeeping(str, keepMark != null ? keepMark.getTabId() : null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
        if (it2 != null) {
            Log.w(TAG, "kept page not released", it2);
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        WebTab kept = (WebTab) objM13175constructorimpl2;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            WebStack $this$close_u24lambda_u2421 = this;
            $this$close_u24lambda_u2421.pool.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (kept != null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                WebStack $this$close_u24lambda_u2422 = this;
                objM13175constructorimpl3 = Result.m13175constructorimpl(Boolean.valueOf($this$close_u24lambda_u2422.handOff(kept)));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
            Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl3);
            if (it3 != null) {
                Log.w(TAG, "kept page not handed off", it3);
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                objM13175constructorimpl3 = false;
            }
            if (((Boolean) objM13175constructorimpl3).booleanValue()) {
                handed = true;
            }
        }
        if (kept != null && !handed) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                WebStack webStack = this;
                kept.destroy();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th5));
            }
        }
        if (!handed) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                WebStack $this$close_u24lambda_u2425 = this;
                $this$close_u24lambda_u2425.host.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th6));
            }
        }
        try {
            Result.Companion companion13 = Result.INSTANCE;
            WebStack $this$close_u24lambda_u2426 = this;
            WebFiles webFiles = $this$close_u24lambda_u2426.files;
            if (webFiles != null) {
                webFiles.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th7));
        }
        CoroutineScopeKt.cancel$default(this.transfers, null, 1, null);
    }

    private final boolean handOff(WebTab tab) {
        Function0<KeptOrigin> function0;
        KeptOrigin origin;
        PageKeeper k = this.keeper;
        return (k == null || (function0 = this.keepOrigin) == null || (origin = function0.invoke()) == null || k.keep(tab, this.host, origin) == null) ? false : true;
    }

    /* JADX INFO: compiled from: WebStack.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/web/WebStack$Companion;", "", "<init>", "()V", "TAG", "", "create", "Lcom/mibot/cap/web/WebStack;", "context", "Landroid/content/Context;", "taskId", "widthPx", "", "heightPx", "densityDpi", "assetLoaders", "", "Landroidx/webkit/WebViewAssetLoader;", "workspace", "Lcom/mibot/cap/web/WebStack$Workspace;", "keeper", "Lcom/mibot/cap/web/PageKeeper;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebStack create(Context context, String taskId, int widthPx, int heightPx, int densityDpi, List<WebViewAssetLoader> assetLoaders, Workspace workspace, PageKeeper keeper) throws Exception {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(assetLoaders, "assetLoaders");
            WebHost host = new WebHost(context, widthPx, heightPx, densityDpi);
            try {
                WebTabPool pool = new WebTabPool(context, host, 0, null, assetLoaders, WebSites.INSTANCE.registry(context), null, 76, null);
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new WebStack(applicationContext, taskId, host, pool, workspace, keeper, null);
            } catch (Exception e) {
                host.close();
                throw e;
            }
        }
    }
}
