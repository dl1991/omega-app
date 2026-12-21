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
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.web.ExternalLink;
import com.mibot.core.cap.web.KeptPageClose;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PageKeeper.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n*\u0001 \b\u0007\u0018\u0000 @2\u00020\u0001:\u0003>?@B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0010J\r\u0010,\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010-J\b\u0010.\u001a\u0004\u0018\u00010$J \u0010/\u001a\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u0001002\b\u00102\u001a\u0004\u0018\u000101J\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010504J\b\u00106\u001a\u000207H\u0016J \u00108\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\b\u0018\u0001002\b\u00109\u001a\u0004\u0018\u000101H\u0016J\u0010\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u000201H\u0016J\u0010\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u0006A"}, d2 = {"Lcom/mibot/cap/web/PageKeeper;", "Lcom/mibot/cap/web/TabBudget$Member;", "context", "Landroid/content/Context;", "budget", "Lcom/mibot/cap/web/TabBudget;", "clock", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lcom/mibot/cap/web/TabBudget;Lkotlin/jvm/functions/Function0;)V", "main", "Landroid/os/Handler;", "onClosed", "Lkotlin/Function2;", "Lcom/mibot/cap/web/KeptPage;", "Lcom/mibot/core/cap/web/KeptPageClose;", "", "getOnClosed", "()Lkotlin/jvm/functions/Function2;", "setOnClosed", "(Lkotlin/jvm/functions/Function2;)V", "slot", "Lcom/mibot/cap/web/KeptPageSlot;", "Lcom/mibot/cap/web/PageKeeper$Held;", "page", "Lkotlinx/coroutines/flow/StateFlow;", "getPage", "()Lkotlinx/coroutines/flow/StateFlow;", "expiry", "Ljava/lang/Runnable;", Routes.MEMORY, "com/mibot/cap/web/PageKeeper$memory$1", "Lcom/mibot/cap/web/PageKeeper$memory$1;", "keep", "tab", "Lcom/mibot/cap/web/WebTab;", "host", "Lcom/mibot/cap/web/WebHost;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/mibot/cap/web/KeptOrigin;", AppAfterTask.CLOSE, "", HelperHandoff.KEY_REASON, "remainingMs", "()Ljava/lang/Long;", "keptTab", "recordFor", "Lkotlin/Pair;", "", "runId", "frames", "Lkotlinx/coroutines/flow/Flow;", "Landroid/graphics/Bitmap;", "tabCount", "", "oldestSpare", "except", "evictForBudget", "tabId", "release", "h", "Held", "Listener", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageKeeper implements TabBudget.Member {

    @Deprecated
    public static final long CHECK_MS = 60000;

    @Deprecated
    public static final long FRAME_MS = 500;

    @Deprecated
    public static final String TAG = "MikaPageKeeper";
    private final TabBudget budget;
    private final Context context;
    private final Runnable expiry;
    private final Handler main;
    private final PageKeeper$memory$1 memory;
    private volatile Function2<? super KeptPage, ? super KeptPageClose, Unit> onClosed;
    private final KeptPageSlot<Held> slot;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Type inference failed for: r0v8, types: [com.mibot.cap.web.PageKeeper$memory$1] */
    public PageKeeper(Context context, TabBudget budget, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.context = context;
        this.budget = budget;
        this.main = new Handler(Looper.getMainLooper());
        this.onClosed = new Function2() { // from class: com.mibot.cap.web.PageKeeper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PageKeeper.onClosed$lambda$0((KeptPage) obj, (KeptPageClose) obj2);
            }
        };
        this.slot = new KeptPageSlot<>(clock, new PageKeeper$slot$1(this), new Function2() { // from class: com.mibot.cap.web.PageKeeper$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PageKeeper.slot$lambda$1(this.f$0, (KeptPage) obj, (KeptPageClose) obj2);
            }
        }, 0L, 8, null);
        this.expiry = new Runnable() { // from class: com.mibot.cap.web.PageKeeper$expiry$1
            @Override // java.lang.Runnable
            public void run() {
                Long lRemainingMs;
                if (!this.this$0.slot.expireIfDue() && (lRemainingMs = this.this$0.slot.remainingMs()) != null) {
                    PageKeeper pageKeeper = this.this$0;
                    long it = lRemainingMs.longValue();
                    pageKeeper.main.postDelayed(this, RangesKt.coerceIn(it, 1000L, 60000L));
                }
            }
        };
        this.memory = new ComponentCallbacks2() { // from class: com.mibot.cap.web.PageKeeper$memory$1
            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                if (level == 15 || level >= 80) {
                    this.this$0.close(KeptPageClose.Memory);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            @Deprecated(message = "Deprecated in Java")
            public void onLowMemory() {
            }
        };
        this.context.getApplicationContext().registerComponentCallbacks(this.memory);
        this.budget.join(this);
    }

    public /* synthetic */ PageKeeper(Context context, TabBudget tabBudget, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, tabBudget, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mibot.cap.web.PageKeeper$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/PageKeeper$Held;", "", "tab", "Lcom/mibot/cap/web/WebTab;", "host", "Lcom/mibot/cap/web/WebHost;", "<init>", "(Lcom/mibot/cap/web/WebTab;Lcom/mibot/cap/web/WebHost;)V", "getTab", "()Lcom/mibot/cap/web/WebTab;", "getHost", "()Lcom/mibot/cap/web/WebHost;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Held {
        public static final int $stable = 8;
        private final WebHost host;
        private final WebTab tab;

        public Held(WebTab tab, WebHost host) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(host, "host");
            this.tab = tab;
            this.host = host;
        }

        public final WebHost getHost() {
            return this.host;
        }

        public final WebTab getTab() {
            return this.tab;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClosed$lambda$0(KeptPage keptPage, KeptPageClose keptPageClose) {
        Intrinsics.checkNotNullParameter(keptPage, "<unused var>");
        Intrinsics.checkNotNullParameter(keptPageClose, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<KeptPage, KeptPageClose, Unit> getOnClosed() {
        return this.onClosed;
    }

    public final void setOnClosed(Function2<? super KeptPage, ? super KeptPageClose, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onClosed = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit slot$lambda$1(PageKeeper this$0, KeptPage p, KeptPageClose r) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(r, "r");
        Log.i(TAG, "kept page " + p.getId() + " closed: " + r.getWire());
        this$0.main.removeCallbacks(this$0.expiry);
        this$0.onClosed.invoke(p, r);
        return Unit.INSTANCE;
    }

    public final StateFlow<KeptPage> getPage() {
        return this.slot.getPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/PageKeeper$Listener;", "Lcom/mibot/cap/web/WebTab$Listener;", "id", "", "<init>", "(Lcom/mibot/cap/web/PageKeeper;J)V", "getId", "()J", "onCrashed", "", "tab", "Lcom/mibot/cap/web/WebTab;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Listener implements WebTab.Listener {
        private final long id;

        public Listener(long id) {
            this.id = id;
        }

        public final long getId() {
            return this.id;
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onCloseWindow(WebTab tab) {
            WebTab.Listener.DefaultImpls.onCloseWindow(this, tab);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public boolean onCreateWindow(WebTab tab, boolean isUserGesture, Message resultMsg) {
            return WebTab.Listener.DefaultImpls.onCreateWindow(this, tab, isUserGesture, resultMsg);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onDialog(WebTab tab) {
            WebTab.Listener.DefaultImpls.onDialog(this, tab);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onDownload(WebTab tab, String url, String userAgent, String contentDisposition, String mime) {
            WebTab.Listener.DefaultImpls.onDownload(this, tab, url, userAgent, contentDisposition, mime);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onExitFullscreen(WebTab tab) {
            WebTab.Listener.DefaultImpls.onExitFullscreen(this, tab);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onExternalLink(WebTab tab, ExternalLink link) {
            WebTab.Listener.DefaultImpls.onExternalLink(this, tab, link);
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
        public void onPageFinished(WebTab tab) {
            WebTab.Listener.DefaultImpls.onPageFinished(this, tab);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public boolean onPermissionRequest(WebTab tab, PermissionRequest request) {
            return WebTab.Listener.DefaultImpls.onPermissionRequest(this, tab, request);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onPopupRefused(WebTab tab, String url) {
            WebTab.Listener.DefaultImpls.onPopupRefused(this, tab, url);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCrashed$lambda$0(PageKeeper this$0, Listener this$1, WebTab $tab) {
            this$0.slot.closeIf(this$1.id, $tab.getReclaimed() ? KeptPageClose.Memory : KeptPageClose.Crashed);
        }

        @Override // com.mibot.cap.web.WebTab.Listener
        public void onCrashed(final WebTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Handler handler = PageKeeper.this.main;
            final PageKeeper pageKeeper = PageKeeper.this;
            handler.post(new Runnable() { // from class: com.mibot.cap.web.PageKeeper$Listener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PageKeeper.Listener.onCrashed$lambda$0(pageKeeper, this, tab);
                }
            });
        }
    }

    public final KeptPage keep(WebTab tab, WebHost host, KeptOrigin origin) {
        String strHost;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("PageKeeper.keep must run on the main thread".toString());
        }
        if (tab.getDestroyed() || tab.getCrashed() || host.getClosed()) {
            return null;
        }
        String url = tab.getView().getUrl();
        if (url == null || (strHost = WebUrlPolicy.INSTANCE.host(url)) == null) {
            strHost = url == null ? "" : url;
        }
        String site = strHost;
        WebHost.attach$default(host, tab, false, 2, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            PageKeeper pageKeeper = this;
            WebTab.INSTANCE.cookieManager().flush();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        KeptPage p = this.slot.keep(new Held(tab, host), origin, site, url, tab.getView().getTitle());
        tab.setListener(new Listener(p.getId()));
        this.main.removeCallbacks(this.expiry);
        this.main.postDelayed(this.expiry, RangesKt.coerceIn(p.getClosesAt() - p.getKeptAt(), 1000L, 60000L));
        Log.i(TAG, "kept page " + p.getId() + " on " + site + " from conversation " + p.getConversationId());
        return p;
    }

    public final boolean close(final KeptPageClose reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            if (this.slot.getPage().getValue() == null) {
                return false;
            }
            this.main.post(new Runnable() { // from class: com.mibot.cap.web.PageKeeper$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    PageKeeper.close$lambda$4(this.f$0, reason);
                }
            });
            return true;
        }
        return this.slot.close(reason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$4(PageKeeper this$0, KeptPageClose $reason) {
        this$0.slot.close($reason);
    }

    public final Long remainingMs() {
        return this.slot.remainingMs();
    }

    public final WebTab keptTab() {
        Held heldHandle = this.slot.handle();
        if (heldHandle != null) {
            return heldHandle.getTab();
        }
        return null;
    }

    public final Pair<String, String> recordFor(String runId) {
        return this.slot.recordFor(runId);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageKeeper$frames$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageKeeper$frames$1", f = "PageKeeper.kt", i = {0, 1}, l = {123, ConfigOffloadHandler.EXIT_TIMEOUT}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class C09911 extends SuspendLambda implements Function2<FlowCollector<? super Bitmap>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C09911(Continuation<? super C09911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09911 c09911 = PageKeeper.this.new C09911(continuation);
            c09911.L$0 = obj;
            return c09911;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Bitmap> flowCollector, Continuation<? super Unit> continuation) {
            return ((C09911) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003c  */
        /* JADX WARN: Code duplicated, block: B:15:0x004a  */
        /* JADX WARN: Code duplicated, block: B:16:0x004c  */
        /* JADX WARN: Code duplicated, block: B:19:0x0050  */
        /* JADX WARN: Code duplicated, block: B:21:0x0053  */
        /* JADX WARN: Code duplicated, block: B:24:0x0064 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0075 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0073 -> B:9:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:8:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                switch(r1) {
                    case 0: goto L23;
                    case 1: goto L1a;
                    case 2: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L11:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)
                r2 = r9
                goto L76
            L1a:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r10)
                r2 = r9
                goto L65
            L23:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                r2 = r9
            L2b:
                com.mibot.cap.web.PageKeeper r3 = com.mibot.cap.web.PageKeeper.this
                com.mibot.cap.web.KeptPageSlot r3 = com.mibot.cap.web.PageKeeper.access$getSlot$p(r3)
                java.lang.Object r3 = r3.handle()
                com.mibot.cap.web.PageKeeper$Held r3 = (com.mibot.cap.web.PageKeeper.Held) r3
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L57
                com.mibot.cap.web.WebHost r3 = r3.getHost()
                if (r3 == 0) goto L57
                r6 = r3
                r7 = 0
                boolean r8 = r6.getClosed()
                if (r8 != 0) goto L4c
                r6 = r4
                goto L4d
            L4c:
                r6 = 0
            L4d:
                if (r6 == 0) goto L50
                goto L51
            L50:
                r3 = r5
            L51:
                if (r3 == 0) goto L57
                android.graphics.Bitmap r5 = r3.latestFrame()
            L57:
                r3 = r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r2.L$0 = r1
                r2.label = r4
                java.lang.Object r3 = r1.emit(r5, r3)
                if (r3 != r0) goto L65
                return r0
            L65:
                r3 = r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r2.L$0 = r1
                r4 = 2
                r2.label = r4
                r4 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
                if (r3 != r0) goto L76
                return r0
            L76:
                goto L2b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.PageKeeper.C09911.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Flow<Bitmap> frames() {
        return FlowKt.flowOn(FlowKt.flow(new C09911(null)), Dispatchers.getIO());
    }

    @Override // com.mibot.cap.web.TabBudget.Member
    public int tabCount() {
        return this.slot.getPage().getValue() != null ? 1 : 0;
    }

    @Override // com.mibot.cap.web.TabBudget.Member
    public Pair<String, Long> oldestSpare(String except) {
        return null;
    }

    @Override // com.mibot.cap.web.TabBudget.Member
    public void evictForBudget(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release(final Held h) {
        Runnable run = new Runnable() { // from class: com.mibot.cap.web.PageKeeper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PageKeeper.release$lambda$8(this.f$0, h);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            run.run();
        } else {
            this.main.post(run);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void release$lambda$8(PageKeeper this$0, Held $h) {
        try {
            Result.Companion companion = Result.INSTANCE;
            WebTab.INSTANCE.cookieManager().flush();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            $h.getTab().destroy();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            $h.getHost().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mibot/cap/web/PageKeeper$Companion;", "", "<init>", "()V", "TAG", "", "CHECK_MS", "", "FRAME_MS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
