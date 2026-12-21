package com.mibot.cap.web;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewAssetLoader;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.primitives.Ints;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.web.cdp.WebDevtools;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.web.ExternalLink;
import com.mibot.core.cap.web.TabInfo;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: WebTabPool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000Õ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011*\u0001.\b\u0007\u0018\u0000 {2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002z{BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00172\b\u00103\u001a\u0004\u0018\u00010\u0017J\u001e\u00104\u001a\u0002012\u0006\u00102\u001a\u00020\u00172\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\tJ\u0010\u00107\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u0017J\u0016\u00108\u001a\u0002092\u0006\u00102\u001a\u00020\u00172\u0006\u0010:\u001a\u000201J\u000e\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020\u0017J\u001e\u0010=\u001a\u0002092\u0006\u00102\u001a\u00020\u00172\u0006\u0010:\u001a\u0002012\u0006\u00107\u001a\u000209J\u0010\u0010>\u001a\u0004\u0018\u0001012\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010?\u001a\u0002092\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010@\u001a\u0002092\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010A\u001a\u00020B2\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010C\u001a\u00020B2\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010D\u001a\u0002092\u0006\u0010<\u001a\u00020\u0017J\u0010\u0010E\u001a\u0004\u0018\u00010\u00172\u0006\u00102\u001a\u00020\u0017J\u0018\u0010F\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010G\u001a\u00020B2\u0006\u0010<\u001a\u00020\u0017J\u0016\u0010G\u001a\u0002092\u0006\u00102\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u0017J\u000e\u0010H\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0017J\u0006\u0010I\u001a\u00020BJ\u000e\u0010J\u001a\u00020B2\u0006\u00102\u001a\u00020\u0017J\u001a\u0010K\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u00172\b\u0010L\u001a\u0004\u0018\u00010\u0017J\u0014\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\r2\u0006\u00102\u001a\u00020\u0017J\u000e\u0010O\u001a\u00020B2\u0006\u0010P\u001a\u00020\tJ\b\u0010G\u001a\u00020BH\u0016J\b\u0010Q\u001a\u00020\tH\u0016J \u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020T\u0018\u00010S2\b\u0010U\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010V\u001a\u00020B2\u0006\u0010<\u001a\u00020\u0017H\u0016J\u0010\u0010W\u001a\u00020B2\u0006\u0010:\u001a\u000201H\u0016J\u0018\u0010X\u001a\u00020B2\u0006\u0010:\u001a\u0002012\u0006\u0010Y\u001a\u00020\tH\u0002J\u0010\u0010Z\u001a\u00020B2\u0006\u0010:\u001a\u000201H\u0016J4\u0010a\u001a\u00020B2\u0006\u0010:\u001a\u0002012\u0006\u00103\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u00172\b\u0010c\u001a\u0004\u0018\u00010\u00172\b\u0010d\u001a\u0004\u0018\u00010\u0017H\u0016J\u0018\u0010e\u001a\u00020B2\u0006\u0010:\u001a\u0002012\u0006\u0010f\u001a\u00020gH\u0016J \u0010h\u001a\u0002092\u0006\u0010:\u001a\u0002012\u0006\u0010i\u001a\u0002092\u0006\u0010j\u001a\u00020kH\u0016J\u0018\u0010l\u001a\u00020B2\u0006\u0010:\u001a\u0002012\u0006\u00103\u001a\u00020\u0017H\u0016J\u0010\u0010m\u001a\u0002012\u0006\u00102\u001a\u00020\u0017H\u0002J\u0018\u0010n\u001a\u0002012\u0006\u0010o\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u0010p\u001a\u00020B2\u0006\u0010q\u001a\u00020\u0018H\u0002J\u001a\u0010r\u001a\u00020B2\u0006\u00102\u001a\u00020\u00172\b\u0010L\u001a\u0004\u0018\u00010\u0017H\u0002J\"\u0010s\u001a\u00020B2\u0006\u0010<\u001a\u00020\u00172\u0006\u0010t\u001a\u00020(2\b\b\u0002\u0010u\u001a\u000209H\u0002J\b\u0010v\u001a\u00020BH\u0002J\u0010\u0010w\u001a\u00020B2\u0006\u0010x\u001a\u00020(H\u0002J\b\u0010y\u001a\u00020BH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u001bj\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u001bj\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u001fj\b\u0012\u0004\u0012\u00020\u0017` X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020%0\u001bj\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020%`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/RD\u0010[\u001a,\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020B\u0018\u00010\\X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`¨\u0006|"}, d2 = {"Lcom/mibot/cap/web/WebTabPool;", "Lcom/mibot/cap/web/WebTab$Listener;", "Ljava/io/Closeable;", "Lcom/mibot/cap/web/TabBudget$Member;", "context", "Landroid/content/Context;", "host", "Lcom/mibot/cap/web/WebHost;", "perTask", "", "budget", "Lcom/mibot/cap/web/TabBudget;", "assetLoaders", "", "Landroidx/webkit/WebViewAssetLoader;", "registry", "Lcom/mibot/cap/web/SiteRegistry;", "devtools", "Lcom/mibot/cap/web/cdp/WebDevtools;", "<init>", "(Landroid/content/Context;Lcom/mibot/cap/web/WebHost;ILcom/mibot/cap/web/TabBudget;Ljava/util/List;Lcom/mibot/cap/web/SiteRegistry;Lcom/mibot/cap/web/cdp/WebDevtools;)V", "entries", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/cap/web/WebTabPool$Entry;", "Lkotlin/collections/LinkedHashMap;", "currentByTask", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "crashedByTask", "locked", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "counter", "main", "Landroid/os/Handler;", "loginProbes", "Ljava/lang/Runnable;", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/mibot/cap/web/PoolEvent;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", Routes.MEMORY, "com/mibot/cap/web/WebTabPool$memory$1", "Lcom/mibot/cap/web/WebTabPool$memory$1;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/mibot/cap/web/WebTab;", "taskId", ImagesContract.URL, "openBackground", "width", "height", "current", "attachExternal", "", "tab", "detachExternal", "tabId", "adopt", "release", "isExternal", "isLive", "lock", "", "unlock", "isLocked", "crashedTab", "switchTo", AppAfterTask.CLOSE, "clearSiteData", "clearAll", "closeAll", "closeKeeping", "keep", "list", "Lcom/mibot/core/cap/web/TabInfo;", "onTrimMemory", "level", "tabCount", "oldestSpare", "Lkotlin/Pair;", "", "except", "evictForBudget", "onPageFinished", "scheduleLoginProbe", "attempt", "onCrashed", "downloadHandler", "Lkotlin/Function5;", "getDownloadHandler", "()Lkotlin/jvm/functions/Function5;", "setDownloadHandler", "(Lkotlin/jvm/functions/Function5;)V", "onDownload", "userAgent", "contentDisposition", "mime", "onExternalLink", "link", "Lcom/mibot/core/cap/web/ExternalLink;", "onCreateWindow", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onPopupRefused", "create", "newTab", "id", "makeCurrent", "entry", "makeRoom", "remove", NotificationCompat.CATEGORY_EVENT, "force", "flushCookies", "emit", "e", "checkMain", "Entry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebTabPool implements WebTab.Listener, Closeable, TabBudget.Member {

    @Deprecated
    public static final long LOGIN_PROBE_DELAY_MS = 1500;

    @Deprecated
    public static final int LOGIN_PROBE_RETRIES = 3;

    @Deprecated
    public static final String TAG = "MikaWebTabPool";
    private final MutableSharedFlow<PoolEvent> _events;
    private final List<WebViewAssetLoader> assetLoaders;
    private final TabBudget budget;
    private final Context context;
    private int counter;
    private final HashMap<String, String> crashedByTask;
    private final HashMap<String, String> currentByTask;
    private final WebDevtools devtools;
    private Function5<? super WebTab, ? super String, ? super String, ? super String, ? super String, Unit> downloadHandler;
    private final LinkedHashMap<String, Entry> entries;
    private final SharedFlow<PoolEvent> events;
    private final WebHost host;
    private final HashSet<String> locked;
    private final HashMap<String, Runnable> loginProbes;
    private final Handler main;
    private final WebTabPool$memory$1 memory;
    private final int perTask;
    private final SiteRegistry registry;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Type inference failed for: r0v15, types: [com.mibot.cap.web.WebTabPool$memory$1] */
    public WebTabPool(Context context, WebHost host, int perTask, TabBudget budget, List<WebViewAssetLoader> assetLoaders, SiteRegistry registry, WebDevtools devtools) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(assetLoaders, "assetLoaders");
        Intrinsics.checkNotNullParameter(devtools, "devtools");
        this.context = context;
        this.host = host;
        this.perTask = perTask;
        this.budget = budget;
        this.assetLoaders = assetLoaders;
        this.registry = registry;
        this.devtools = devtools;
        this.entries = new LinkedHashMap<>();
        this.currentByTask = new HashMap<>();
        this.crashedByTask = new HashMap<>();
        this.locked = new HashSet<>();
        this.main = new Handler(Looper.getMainLooper());
        this.loginProbes = new HashMap<>();
        this._events = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);
        this.events = FlowKt.asSharedFlow(this._events);
        this.memory = new ComponentCallbacks2() { // from class: com.mibot.cap.web.WebTabPool$memory$1
            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                this.this$0.onTrimMemory(level);
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            @Deprecated(message = "Deprecated in Java")
            public void onLowMemory() {
                this.this$0.onTrimMemory(80);
            }
        };
        this.context.getApplicationContext().registerComponentCallbacks(this.memory);
        this.budget.join(this);
    }

    public /* synthetic */ WebTabPool(Context context, WebHost webHost, int i, TabBudget tabBudget, List list, SiteRegistry siteRegistry, WebDevtools webDevtools, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, webHost, (i2 & 4) != 0 ? 4 : i, (i2 & 8) != 0 ? WebOwner.INSTANCE.of(context).getTabBudget() : tabBudget, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list, (i2 & 32) != 0 ? null : siteRegistry, (i2 & 64) != 0 ? WebDevtools.INSTANCE.of(context) : webDevtools);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onCloseWindow(WebTab tab) {
        WebTab.Listener.DefaultImpls.onCloseWindow(this, tab);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onDialog(WebTab tab) {
        WebTab.Listener.DefaultImpls.onDialog(this, tab);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onExitFullscreen(WebTab tab) {
        WebTab.Listener.DefaultImpls.onExitFullscreen(this, tab);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public boolean onFileChooser(WebTab tab, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams params) {
        return WebTab.Listener.DefaultImpls.onFileChooser(this, tab, valueCallback, params);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public boolean onFullscreen(WebTab tab, View view, WebChromeClient.CustomViewCallback callback) {
        return WebTab.Listener.DefaultImpls.onFullscreen(this, tab, view, callback);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public boolean onGeolocationRequest(WebTab tab, String origin, GeolocationPermissions.Callback callback) {
        return WebTab.Listener.DefaultImpls.onGeolocationRequest(this, tab, origin, callback);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onIcon(WebTab tab, Bitmap icon) {
        WebTab.Listener.DefaultImpls.onIcon(this, tab, icon);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onPageChanged(WebTab tab) {
        WebTab.Listener.DefaultImpls.onPageChanged(this, tab);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public boolean onPermissionRequest(WebTab tab, PermissionRequest request) {
        return WebTab.Listener.DefaultImpls.onPermissionRequest(this, tab, request);
    }

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010#\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b$\u0010!¨\u0006%"}, d2 = {"Lcom/mibot/cap/web/WebTabPool$Entry;", "", "id", "", "taskId", "tab", "Lcom/mibot/cap/web/WebTab;", ImagesContract.URL, ChatSearchUnits.TITLE, "lastUsed", "", Routes.BACKGROUND, "", "external", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/cap/web/WebTab;Ljava/lang/String;Ljava/lang/String;JZZ)V", "getId", "()Ljava/lang/String;", "getTaskId", "getTab", "()Lcom/mibot/cap/web/WebTab;", "setTab", "(Lcom/mibot/cap/web/WebTab;)V", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getLastUsed", "()J", "setLastUsed", "(J)V", "getBackground", "()Z", "getExternal", "counted", "getCounted", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final boolean background;
        private final boolean external;
        private final String id;
        private long lastUsed;
        private WebTab tab;
        private final String taskId;
        private String title;
        private String url;

        public Entry(String id, String taskId, WebTab tab, String url, String title, long lastUsed, boolean background, boolean external) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.taskId = taskId;
            this.tab = tab;
            this.url = url;
            this.title = title;
            this.lastUsed = lastUsed;
            this.background = background;
            this.external = external;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Entry(String str, String str2, WebTab webTab, String str3, String str4, long j, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z3;
            boolean z4;
            if ((i & 64) == 0) {
                z3 = z;
            } else {
                z3 = false;
            }
            if ((i & 128) == 0) {
                z4 = z2;
            } else {
                z4 = false;
            }
            this(str, str2, webTab, str3, str4, j, z3, z4);
        }

        public final String getId() {
            return this.id;
        }

        public final long getLastUsed() {
            return this.lastUsed;
        }

        public final WebTab getTab() {
            return this.tab;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setLastUsed(long j) {
            this.lastUsed = j;
        }

        public final void setTab(WebTab webTab) {
            this.tab = webTab;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public final boolean getBackground() {
            return this.background;
        }

        public final boolean getExternal() {
            return this.external;
        }

        public final boolean getCounted() {
            return (this.background || this.external) ? false : true;
        }
    }

    public final SharedFlow<PoolEvent> getEvents() {
        return this.events;
    }

    public final WebTab open(String taskId, String url) throws Throwable {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        checkMain();
        makeRoom(taskId, null);
        WebTab tab = create(taskId);
        if (url != null) {
            String refused = WebUrlPolicy.INSTANCE.checkNavigable(url);
            if (refused == null) {
                tab.getView().loadUrl(url);
            } else {
                Log.w(TAG, "refused to open a non-web address: " + refused);
            }
        }
        emit(new PoolEvent.NewTab(tab.getId(), taskId, false));
        return tab;
    }

    public final WebTab openBackground(String taskId, int width, int height) throws Throwable {
        String id;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        checkMain();
        synchronized (this) {
            this.counter++;
            id = "t" + this.counter;
        }
        WebTab tab = newTab(id, taskId);
        synchronized (this) {
            try {
                try {
                    try {
                        this.entries.put(id, new Entry(id, taskId, tab, null, "", this.budget.tick(), true, false, 128, null));
                        Unit unit = Unit.INSTANCE;
                        int w = View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast(width, 1), Ints.MAX_POWER_OF_TWO);
                        int h = View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast(height, 1), Ints.MAX_POWER_OF_TWO);
                        tab.getView().measure(w, h);
                        tab.getView().layout(0, 0, width, height);
                        return tab;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final synchronized WebTab current(String taskId) {
        WebTab tab;
        Entry entry;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        String it = this.currentByTask.get(taskId);
        tab = null;
        if (it != null && (entry = this.entries.get(it)) != null) {
            tab = entry.getTab();
        }
        return tab;
    }

    public final boolean attachExternal(String taskId, WebTab tab) {
        Entry it;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(tab, "tab");
        checkMain();
        if (!tab.getDestroyed() && !tab.getCrashed()) {
            synchronized (this) {
                Entry existing = this.entries.get(tab.getId());
                if (existing != null && (!existing.getExternal() || existing.getTab() != tab || !Intrinsics.areEqual(existing.getTaskId(), taskId))) {
                    return false;
                }
                if (existing == null) {
                    String id = tab.getId();
                    String url = tab.getView().getUrl();
                    String title = tab.getView().getTitle();
                    if (title == null) {
                        title = "";
                    }
                    it = new Entry(id, taskId, tab, url, title, 0L, false, true, 64, null);
                    this.entries.put(tab.getId(), it);
                    this.crashedByTask.remove(taskId);
                } else {
                    it = existing;
                }
                Entry entry = it;
                makeCurrent(entry);
                emit(new PoolEvent.NewTab(tab.getId(), taskId, false));
                return true;
            }
        }
        return false;
    }

    public final boolean detachExternal(String tabId) {
        boolean z;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        checkMain();
        synchronized (this) {
            Entry entry = this.entries.get(tabId);
            z = entry != null && entry.getExternal();
        }
        if (!z) {
            return false;
        }
        remove(tabId, new PoolEvent.Closed(tabId, "returned"), true);
        return true;
    }

    public final boolean adopt(String taskId, WebTab tab, boolean current) throws Throwable {
        boolean zContainsKey;
        int i;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(tab, "tab");
        checkMain();
        if (tab.getDestroyed() || tab.getCrashed()) {
            return false;
        }
        synchronized (this) {
            zContainsKey = this.entries.containsKey(tab.getId());
        }
        if (zContainsKey) {
            return false;
        }
        makeRoom(taskId, null);
        ViewParent parent = tab.getView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(tab.getView());
        }
        tab.setOwnerTaskId$app_githubDebug(taskId);
        tab.setListener(this);
        String id = tab.getId();
        String url = tab.getView().getUrl();
        String title = tab.getView().getTitle();
        if (title == null) {
            title = "";
        }
        Entry entry = new Entry(id, taskId, tab, url, title, this.budget.tick(), false, false, 192, null);
        synchronized (this) {
            this.entries.put(tab.getId(), entry);
            i = (current || this.currentByTask.get(taskId) == null) ? 1 : 0;
        }
        if (i != 0) {
            makeCurrent(entry);
        }
        emit(new PoolEvent.NewTab(tab.getId(), taskId, false));
        return true;
    }

    public final WebTab release(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        checkMain();
        synchronized (this) {
            Entry e = this.entries.get(tabId);
            if (e != null) {
                if (!e.getCounted()) {
                    e = null;
                }
                if (e != null) {
                    WebTab it = e.getTab();
                    if (it != null) {
                        if (!((it.getDestroyed() || it.getCrashed()) ? false : true)) {
                            it = null;
                        }
                        if (it != null) {
                            this.entries.remove(tabId);
                            this.locked.remove(tabId);
                            if (Intrinsics.areEqual(this.currentByTask.get(e.getTaskId()), tabId)) {
                                this.currentByTask.remove(e.getTaskId());
                            }
                            WebTab tab = it;
                            Runnable p0 = this.loginProbes.remove(tabId);
                            if (p0 != null) {
                                this.main.removeCallbacks(p0);
                            }
                            tab.setListener(null);
                            emit(new PoolEvent.Closed(tabId, AppsAfterTask.KEY_KEPT));
                            return tab;
                        }
                    }
                    return null;
                }
            }
            return null;
        }
    }

    public final synchronized boolean isExternal(String tabId) {
        boolean z;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Entry entry = this.entries.get(tabId);
        z = false;
        if (entry != null && entry.getExternal()) {
            z = true;
        }
        return z;
    }

    public final synchronized boolean isLive(String tabId) {
        Entry entry;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        entry = this.entries.get(tabId);
        return (entry != null ? entry.getTab() : null) != null;
    }

    public final synchronized void lock(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.locked.add(tabId);
    }

    public final synchronized void unlock(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.locked.remove(tabId);
    }

    public final synchronized boolean isLocked(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.locked.contains(tabId);
    }

    public final synchronized String crashedTab(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.crashedByTask.get(taskId);
    }

    public final WebTab switchTo(String taskId, String tabId) {
        Entry it;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        checkMain();
        synchronized (this) {
            it = this.entries.get(tabId);
            if (it == null || !Intrinsics.areEqual(it.getTaskId(), taskId)) {
                it = null;
            }
        }
        if (it == null) {
            return null;
        }
        Entry entry = it;
        boolean reloaded = false;
        WebTab t = entry.getTab();
        if (t == null) {
            t = newTab(entry.getId(), taskId);
            synchronized (this) {
                entry.setTab(t);
                Unit unit = Unit.INSTANCE;
            }
            String it2 = entry.getUrl();
            if (it2 != null) {
                t.getView().loadUrl(it2);
            }
            reloaded = true;
        }
        makeCurrent(entry);
        if (reloaded) {
            emit(new PoolEvent.Reloaded(tabId));
        }
        return t;
    }

    public final void close(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        remove$default(this, tabId, new PoolEvent.Closed(tabId, AppsAfterTask.KEY_CLOSED), false, 4, null);
    }

    public final boolean close(String taskId, String tabId) {
        int i;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        checkMain();
        synchronized (this) {
            Entry entry = this.entries.get(tabId);
            i = (!Intrinsics.areEqual(entry != null ? entry.getTaskId() : null, taskId) || this.locked.contains(tabId)) ? 1 : 0;
        }
        if (i != 0) {
            return false;
        }
        close(tabId);
        return true;
    }

    public final int clearSiteData(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        checkMain();
        return new WebLogin(WebTab.INSTANCE.cookieManager(), WebTab.INSTANCE.webStorage(), this.registry).logout(host);
    }

    public final void clearAll() {
        List views;
        checkMain();
        synchronized (this) {
            Iterable iterableValues = this.entries.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$mapNotNull$iv = iterableValues;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Entry it = (Entry) element$iv$iv$iv;
                WebTab tab = it.getTab();
                WebView view = tab != null ? tab.getView() : null;
                if (view != null) {
                    destination$iv$iv.add(view);
                }
            }
            views = (List) destination$iv$iv;
        }
        new WebLogin(WebTab.INSTANCE.cookieManager(), WebTab.INSTANCE.webStorage(), this.registry).logoutAll(views, WebViewDatabase.getInstance(this.context));
    }

    public final void closeAll(String taskId) {
        Iterable ids;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        checkMain();
        synchronized (this) {
            Iterable iterableValues = this.entries.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$filter$iv = iterableValues;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (Intrinsics.areEqual(((Entry) element$iv$iv).getTaskId(), taskId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(((Entry) item$iv$iv).getId());
            }
            ids = (List) destination$iv$iv2;
        }
        Iterable $this$forEach$iv = ids;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            remove(it, new PoolEvent.Closed(it, isExternal(it) ? "returned" : "task_end"), isExternal(it));
        }
        synchronized (this) {
            this.crashedByTask.remove(taskId);
        }
        flushCookies();
    }

    public final WebTab closeKeeping(String taskId, String keep) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        checkMain();
        WebTab tab = null;
        if (keep != null) {
            synchronized (this) {
                Entry entry = this.entries.get(keep);
                zAreEqual = Intrinsics.areEqual(entry != null ? entry.getTaskId() : null, taskId);
            }
            String str = zAreEqual ? keep : null;
            if (str != null) {
                String p0 = str;
                tab = release(p0);
            }
        }
        closeAll(taskId);
        return tab;
    }

    public final List<TabInfo> list(String taskId) {
        Pair pair;
        String url;
        String title;
        WebView view;
        WebView view2;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        checkMain();
        synchronized (this) {
            Iterable iterableValues = this.entries.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$filter$iv = iterableValues;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Entry it = (Entry) element$iv$iv;
                if (Intrinsics.areEqual(it.getTaskId(), taskId) && !it.getBackground()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            pair = TuplesKt.to((List) destination$iv$iv, this.currentByTask.get(taskId));
        }
        List rows = (List) pair.component1();
        String cur = (String) pair.component2();
        List $this$map$iv = rows;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Entry e = (Entry) item$iv$iv;
            WebTab live = e.getTab();
            String id = e.getId();
            if ((live == null || (view2 = live.getView()) == null || (url = view2.getUrl()) == null) && (url = e.getUrl()) == null) {
                url = "";
            }
            List rows2 = rows;
            String str = url;
            if (live == null || (view = live.getView()) == null || (title = view.getTitle()) == null) {
                title = e.getTitle();
            }
            destination$iv$iv2.add(new TabInfo(id, str, title, Intrinsics.areEqual(e.getId(), cur)));
            $this$map$iv = $this$map$iv;
            rows = rows2;
        }
        return (List) destination$iv$iv2;
    }

    public final void onTrimMemory(final int level) {
        List victims;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.main.post(new Runnable() { // from class: com.mibot.cap.web.WebTabPool$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onTrimMemory(level);
                }
            });
            return;
        }
        boolean pressure = (10 <= level && level < 20) || level >= 40;
        if (level >= 20) {
            flushCookies();
        }
        if (pressure) {
            synchronized (this) {
                Iterable iterableValues = this.entries.values();
                Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
                Iterable $this$filter$iv = iterableValues;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Entry it = (Entry) element$iv$iv;
                    if ((it.getTab() == null || !it.getCounted() || Intrinsics.areEqual(this.currentByTask.get(it.getTaskId()), it.getId()) || this.locked.contains(it.getId())) ? false : true) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                victims = (List) destination$iv$iv;
            }
            for (Object obj : victims) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Entry e = (Entry) obj;
                WebTab tab = e.getTab();
                if (tab != null) {
                    String url = tab.getView().getUrl();
                    if (url == null) {
                        url = e.getUrl();
                    }
                    e.setUrl(url);
                    String title = tab.getView().getTitle();
                    if (title == null) {
                        title = e.getTitle();
                    }
                    e.setTitle(title);
                    synchronized (this) {
                        e.setTab(null);
                        Unit unit = Unit.INSTANCE;
                    }
                    tab.destroy();
                    Log.i(TAG, "tab " + e.getId() + " released under memory pressure (level " + level + ")");
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterable tasks;
        checkMain();
        synchronized (this) {
            Iterable iterableValues = this.entries.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$map$iv = iterableValues;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Entry it = (Entry) item$iv$iv;
                destination$iv$iv.add(it.getTaskId());
            }
            tasks = CollectionsKt.toSet((List) destination$iv$iv);
        }
        Iterable $this$forEach$iv = tasks;
        for (Object element$iv : $this$forEach$iv) {
            String p0 = (String) element$iv;
            closeAll(p0);
        }
        this.budget.leave(this);
        this.context.getApplicationContext().unregisterComponentCallbacks(this.memory);
    }

    @Override // com.mibot.cap.web.TabBudget.Member
    public synchronized int tabCount() {
        int count$iv;
        Iterable iterableValues = this.entries.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$count$iv = iterableValues;
        if (((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Entry it = (Entry) element$iv;
                if (it.getCounted() && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return count$iv;
    }

    @Override // com.mibot.cap.web.TabBudget.Member
    public synchronized Pair<String, Long> oldestSpare(String except) {
        Object minElem$iv;
        Entry it;
        Iterable iterableValues = this.entries.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Entry it2 = (Entry) element$iv$iv;
            if ((Intrinsics.areEqual(it2.getId(), except) || !it2.getCounted() || this.locked.contains(it2.getId())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Entry it3 = (Entry) minElem$iv;
                long minValue$iv = it3.getLastUsed();
                do {
                    Object e$iv = iterator$iv.next();
                    Entry it4 = (Entry) e$iv;
                    long v$iv = it4.getLastUsed();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        it = (Entry) minElem$iv;
        return it != null ? TuplesKt.to(it.getId(), Long.valueOf(it.getLastUsed())) : null;
    }

    @Override // com.mibot.cap.web.TabBudget.Member
    public void evictForBudget(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        remove$default(this, tabId, new PoolEvent.Closed(tabId, "limit"), false, 4, null);
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onPageFinished(WebTab tab) {
        String it;
        SiteRegistry siteRegistry;
        Intrinsics.checkNotNullParameter(tab, "tab");
        String url = tab.getView().getUrl();
        synchronized (this) {
            Entry it2 = this.entries.get(tab.getId());
            if (it2 != null) {
                it2.setUrl(url);
                String title = tab.getView().getTitle();
                if (title == null) {
                    title = "";
                }
                it2.setTitle(title);
                Unit unit = Unit.INSTANCE;
            }
        }
        if (url != null && (it = WebUrlPolicy.INSTANCE.host(url)) != null) {
            if (!StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                it = null;
            }
            if (it != null && (siteRegistry = this.registry) != null) {
                siteRegistry.visited(it);
            }
        }
        flushCookies();
        scheduleLoginProbe(tab, 0);
    }

    private final void scheduleLoginProbe(final WebTab tab, final int attempt) {
        final SiteRegistry r = this.registry;
        if (r == null) {
            return;
        }
        Runnable p0 = this.loginProbes.remove(tab.getId());
        if (p0 != null) {
            this.main.removeCallbacks(p0);
        }
        final String urlThen = tab.getView().getUrl();
        Runnable run = new Runnable() { // from class: com.mibot.cap.web.WebTabPool$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                WebTabPool.scheduleLoginProbe$lambda$50(this.f$0, tab, urlThen, attempt, r);
            }
        };
        this.loginProbes.put(tab.getId(), run);
        this.main.postDelayed(run, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleLoginProbe$lambda$50(WebTabPool this$0, WebTab $tab, String $urlThen, int $attempt, final SiteRegistry $r) {
        boolean current;
        this$0.loginProbes.remove($tab.getId());
        if ($tab.getDestroyed()) {
            return;
        }
        synchronized (this$0) {
            current = Intrinsics.areEqual(this$0.currentByTask.get($tab.getOwnerTaskId()), $tab.getId());
        }
        if (!current || !$tab.getView().isAttachedToWindow()) {
            return;
        }
        if ($tab.getLoading() || !Intrinsics.areEqual($tab.getView().getUrl(), $urlThen)) {
            if ($attempt < 3) {
                this$0.scheduleLoginProbe($tab, $attempt + 1);
                return;
            }
            return;
        }
        LoginProbe.INSTANCE.probe($tab, new Function2() { // from class: com.mibot.cap.web.WebTabPool$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WebTabPool.scheduleLoginProbe$lambda$50$lambda$49($r, (String) obj, (LoginState) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scheduleLoginProbe$lambda$50$lambda$49(SiteRegistry $r, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        $r.loginObserved(host, state);
        return Unit.INSTANCE;
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onCrashed(final WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.main.post(new Runnable() { // from class: com.mibot.cap.web.WebTabPool$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WebTabPool.onCrashed$lambda$52(this.f$0, tab);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCrashed$lambda$52(WebTabPool this$0, WebTab $tab) {
        synchronized (this$0) {
            Entry entry = this$0.entries.get($tab.getId());
            boolean z = false;
            if (entry != null && entry.getBackground()) {
                z = true;
            }
            if (!z) {
                this$0.crashedByTask.put($tab.getOwnerTaskId(), $tab.getId());
            }
            Unit unit = Unit.INSTANCE;
        }
        this$0.remove($tab.getId(), new PoolEvent.Crashed($tab.getId()), true);
    }

    public final Function5<WebTab, String, String, String, String, Unit> getDownloadHandler() {
        return this.downloadHandler;
    }

    public final void setDownloadHandler(Function5<? super WebTab, ? super String, ? super String, ? super String, ? super String, Unit> function5) {
        this.downloadHandler = function5;
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onDownload(WebTab tab, String url, String userAgent, String contentDisposition, String mime) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Function5<? super WebTab, ? super String, ? super String, ? super String, ? super String, Unit> function5 = this.downloadHandler;
        if (function5 == null) {
            Log.i(TAG, "download ignored on tab " + tab.getId());
        } else {
            function5.invoke(tab, url, userAgent, contentDisposition, mime);
        }
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onExternalLink(WebTab tab, ExternalLink link) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(link, "link");
        emit(new PoolEvent.ExternalLink(tab.getId(), link));
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public boolean onCreateWindow(WebTab tab, boolean isUserGesture, Message resultMsg) throws Throwable {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        if (!isUserGesture) {
            return false;
        }
        Object obj = resultMsg.obj;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        WebView.WebViewTransport transport = webViewTransport;
        makeRoom(tab.getOwnerTaskId(), tab.getId());
        WebTab popup = create(tab.getOwnerTaskId());
        String url = tab.getView().getUrl();
        if (url == null) {
            url = "";
        }
        popup.setPopupOpener(url);
        transport.setWebView(popup.getView());
        resultMsg.sendToTarget();
        emit(new PoolEvent.NewTab(popup.getId(), tab.getOwnerTaskId(), true));
        return true;
    }

    @Override // com.mibot.cap.web.WebTab.Listener
    public void onPopupRefused(final WebTab tab, String url) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(url, "url");
        Log.i(TAG, "popup " + tab.getId() + " refused: other site " + StringsKt.take(url, 80));
        this.main.post(new Runnable() { // from class: com.mibot.cap.web.WebTabPool$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WebTabPool.onPopupRefused$lambda$53(this.f$0, tab);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPopupRefused$lambda$53(WebTabPool this$0, WebTab $tab) {
        remove$default(this$0, $tab.getId(), new PoolEvent.Closed($tab.getId(), "popup_other_site"), false, 4, null);
    }

    private final WebTab create(String taskId) {
        String id;
        synchronized (this) {
            this.counter++;
            id = "t" + this.counter;
        }
        WebTab tab = newTab(id, taskId);
        Entry entry = new Entry(id, taskId, tab, null, "", 0L, false, false, 192, null);
        synchronized (this) {
            this.entries.put(id, entry);
            this.crashedByTask.remove(taskId);
        }
        makeCurrent(entry);
        return tab;
    }

    private final WebTab newTab(String id, String taskId) {
        WebTab it = new WebTab(this.context, id, taskId, this.assetLoaders, this.devtools);
        it.setListener(this);
        return it;
    }

    private final void makeCurrent(Entry entry) {
        WebTab it;
        synchronized (this) {
            this.currentByTask.put(entry.getTaskId(), entry.getId());
            entry.setLastUsed(this.budget.tick());
            Unit unit = Unit.INSTANCE;
        }
        if (!entry.getExternal() && (it = entry.getTab()) != null) {
            WebHost.attach$default(this.host, it, false, 2, null);
        }
    }

    private final void makeRoom(String taskId, String keep) throws Throwable {
        Object minElem$iv;
        while (true) {
            synchronized (this) {
                try {
                    Iterable iterableValues = this.entries.values();
                    Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
                    Iterable $this$filter$iv = iterableValues;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        Entry it = (Entry) element$iv$iv;
                        try {
                            if (Intrinsics.areEqual(it.getTaskId(), taskId) && it.getCounted()) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                    List all = (List) destination$iv$iv;
                    List $this$filter$iv2 = all;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv2) {
                        Entry it2 = (Entry) element$iv$iv2;
                        if ((Intrinsics.areEqual(it2.getId(), keep) || this.locked.contains(it2.getId())) ? false : true) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Iterable $this$minByOrNull$iv = (List) destination$iv$iv2;
                    Iterator iterator$iv = $this$minByOrNull$iv.iterator();
                    if (iterator$iv.hasNext()) {
                        minElem$iv = iterator$iv.next();
                        if (iterator$iv.hasNext()) {
                            Entry it3 = (Entry) minElem$iv;
                            long minValue$iv = it3.getLastUsed();
                            do {
                                Object e$iv = iterator$iv.next();
                                Entry it4 = (Entry) e$iv;
                                long v$iv = it4.getLastUsed();
                                if (minValue$iv > v$iv) {
                                    minElem$iv = e$iv;
                                    minValue$iv = v$iv;
                                }
                            } while (iterator$iv.hasNext());
                        }
                    } else {
                        minElem$iv = null;
                    }
                    Pair pair = TuplesKt.to(minElem$iv, Boolean.valueOf(all.size() >= this.perTask));
                    Entry own = (Entry) pair.component1();
                    boolean perTaskFull = ((Boolean) pair.component2()).booleanValue();
                    if (perTaskFull && own != null) {
                        remove$default(this, own.getId(), new PoolEvent.Closed(own.getId(), "limit"), false, 4, null);
                    } else if (this.budget.full() && own != null) {
                        remove$default(this, own.getId(), new PoolEvent.Closed(own.getId(), "limit"), false, 4, null);
                    } else if (!this.budget.full() || !this.budget.evictOldest(keep)) {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    static /* synthetic */ void remove$default(WebTabPool webTabPool, String str, PoolEvent poolEvent, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        webTabPool.remove(str, poolEvent, z);
    }

    private final void remove(String tabId, PoolEvent event, boolean force) {
        WebTab it;
        WebTab it2;
        Object maxElem$iv;
        checkMain();
        synchronized (this) {
            if (this.locked.contains(tabId) && !force) {
                Log.i(TAG, "tab " + tabId + " is with the user, not closed");
                return;
            }
            this.locked.remove(tabId);
            Entry e = this.entries.remove(tabId);
            if (e == null) {
                return;
            }
            Entry nextEntry = null;
            if (Intrinsics.areEqual(this.currentByTask.get(e.getTaskId()), tabId)) {
                Iterable iterableValues = this.entries.values();
                Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
                Iterable $this$filter$iv = iterableValues;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Entry it3 = (Entry) element$iv$iv;
                    if (Intrinsics.areEqual(it3.getTaskId(), e.getTaskId()) && !it3.getBackground()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
                Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    maxElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        long maxValue$iv = ((Entry) maxElem$iv).getLastUsed();
                        do {
                            Object e$iv = iterator$iv.next();
                            long v$iv = ((Entry) e$iv).getLastUsed();
                            if (maxValue$iv < v$iv) {
                                maxElem$iv = e$iv;
                                maxValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                } else {
                    maxElem$iv = null;
                }
                nextEntry = (Entry) maxElem$iv;
                if (nextEntry == null) {
                    this.currentByTask.remove(e.getTaskId());
                } else {
                    this.currentByTask.put(e.getTaskId(), nextEntry.getId());
                }
            }
            Pair pair = TuplesKt.to(e, nextEntry);
            Entry entry = (Entry) pair.component1();
            Entry next = (Entry) pair.component2();
            if (!entry.getExternal() && (it2 = entry.getTab()) != null) {
                this.host.detach(it2.getView());
                it2.destroy();
            }
            if (next != null && !next.getExternal() && (it = next.getTab()) != null) {
                WebHost.attach$default(this.host, it, false, 2, null);
            }
            emit(event);
        }
    }

    private final void flushCookies() {
        try {
            Result.Companion companion = Result.INSTANCE;
            WebTabPool webTabPool = this;
            WebTab.INSTANCE.cookieManager().flush();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void emit(PoolEvent e) {
        this._events.tryEmit(e);
    }

    private final void checkMain() {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("WebTabPool must be used on the main thread".toString());
        }
    }

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/cap/web/WebTabPool$Companion;", "", "<init>", "()V", "TAG", "", "LOGIN_PROBE_DELAY_MS", "", "LOGIN_PROBE_RETRIES", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
