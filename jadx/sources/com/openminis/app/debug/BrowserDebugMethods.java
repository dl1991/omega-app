package com.openminis.app.debug;

import android.content.Context;
import android.util.Base64;
import android.webkit.CookieManager;
import com.openminis.app.MinisApp;
import com.openminis.app.browser.BrowserAction;
import com.openminis.app.browser.BrowserActionInput;
import com.openminis.app.browser.BrowserActionResult;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserUseManager;
import com.openminis.app.browser.ScrollDirection;
import com.openminis.app.browser.SiteCookieCleaner;
import com.openminis.app.browser.UserAgentProfile;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BrowserDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/debug/BrowserDebugMethods;", "", "<init>", "()V", "pool", "Lcom/openminis/app/browser/BrowserTabPool;", "context", "Landroid/content/Context;", "resolveTab", "Lcom/openminis/app/browser/BrowserTabPool$Tab;", "params", "Lorg/json/JSONObject;", "listTabs", "pageInfo", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readViewport", "mgr", "Lcom/openminis/app/browser/BrowserUseManager;", "(Lcom/openminis/app/browser/BrowserUseManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeJS", "getReadable", "getText", "screenshot", "cookies", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserDebugMethods {
    public static final int $stable = 0;
    public static final BrowserDebugMethods INSTANCE = new BrowserDebugMethods();

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$cookies$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {}, l = {192}, m = "cookies", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.cookies(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$executeJS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {}, l = {130}, m = "executeJS", n = {}, s = {})
    static final class C00191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00191(Continuation<? super C00191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.executeJS(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$getReadable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {0}, l = {138}, m = "getReadable", n = {"tab"}, s = {"L$0"})
    static final class C00201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00201(Continuation<? super C00201> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.getReadable(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$getText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {0}, l = {153}, m = "getText", n = {"tab"}, s = {"L$0"})
    static final class C00211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00211(Continuation<? super C00211> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.getText(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$pageInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {0, 0, 0, 1, 1, 1}, l = {67, 70}, m = "pageInfo", n = {"this", "tab", "mgr", "tab", "mgr", "res"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C00221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00221(Continuation<? super C00221> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.pageInfo(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$readViewport$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {}, l = {96}, m = "readViewport", n = {}, s = {})
    static final class C00231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00231(Continuation<? super C00231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.readViewport(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$screenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods", f = "BrowserDebugMethods.kt", i = {0}, l = {165}, m = "screenshot", n = {"tab"}, s = {"L$0"})
    static final class C00241 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00241(Continuation<? super C00241> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserDebugMethods.this.screenshot(null, null, (Continuation) this);
        }
    }

    private BrowserDebugMethods() {
    }

    private final BrowserTabPool pool(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
        if (app == null) {
            throw new RPCException(-32000, "MinisApp not initialized");
        }
        return app.getSharedBrowserTabPool();
    }

    private final BrowserTabPool.Tab resolveTab(BrowserTabPool pool, JSONObject params) throws RPCException {
        List tabs = (List) pool.getTabs().getValue();
        if (tabs.isEmpty()) {
            throw new RPCException(-32000, "No tabs open");
        }
        Object obj = null;
        if (params.has("tabId") && !params.isNull("tabId")) {
            int id = params.optInt("tabId", -1);
            List $this$firstOrNull$iv = tabs;
            for (Object element$iv : $this$firstOrNull$iv) {
                BrowserTabPool.Tab it = (BrowserTabPool.Tab) element$iv;
                if (it.getId() == id) {
                    obj = element$iv;
                    break;
                }
            }
            BrowserTabPool.Tab tab = (BrowserTabPool.Tab) obj;
            if (tab != null) {
                return tab;
            }
            throw new RPCException(-32602, "Tab not found: " + id);
        }
        int sel = ((Number) pool.getSelectedTabId().getValue()).intValue();
        List $this$firstOrNull$iv2 = tabs;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            BrowserTabPool.Tab it2 = (BrowserTabPool.Tab) element$iv2;
            if (it2.getId() == sel) {
                obj = element$iv2;
                break;
            }
        }
        BrowserTabPool.Tab tab2 = (BrowserTabPool.Tab) obj;
        return tab2 == null ? (BrowserTabPool.Tab) CollectionsKt.first(tabs) : tab2;
    }

    public final JSONObject listTabs(Context context) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        BrowserTabPool pool = pool(context);
        int sel = ((Number) pool.getSelectedTabId().getValue()).intValue();
        JSONArray arr = new JSONArray();
        for (BrowserTabPool.Tab tab : (List) pool.getTabs().getValue()) {
            JSONObject $this$listTabs_u24lambda_u242 = new JSONObject();
            $this$listTabs_u24lambda_u242.put("id", tab.getId());
            $this$listTabs_u24lambda_u242.put("url", tab.getManager().getCurrentURL().getValue());
            $this$listTabs_u24lambda_u242.put("title", tab.getManager().getPageTitle().getValue());
            $this$listTabs_u24lambda_u242.put("selected", tab.getId() == sel);
            $this$listTabs_u24lambda_u242.put("inUse", tab.getInUse());
            arr.put($this$listTabs_u24lambda_u242);
        }
        JSONObject jSONObjectPut = new JSONObject().put("tabs", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object pageInfo(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00221 c00221;
        BrowserDebugMethods browserDebugMethods;
        Object objExecute;
        BrowserTabPool.Tab tab;
        BrowserUseManager mgr;
        BrowserActionResult res;
        Object viewport;
        BrowserActionResult res2;
        if (continuation instanceof C00221) {
            c00221 = (C00221) continuation;
            if ((c00221.label & Integer.MIN_VALUE) != 0) {
                c00221.label -= Integer.MIN_VALUE;
            } else {
                c00221 = new C00221(continuation);
            }
        } else {
            c00221 = new C00221(continuation);
        }
        Object $result = c00221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00221.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                browserDebugMethods = this;
                BrowserTabPool pool = browserDebugMethods.pool(context);
                BrowserTabPool.Tab tab2 = browserDebugMethods.resolveTab(pool, params);
                BrowserUseManager mgr2 = tab2.getManager();
                BrowserActionInput browserActionInput = new BrowserActionInput(BrowserAction.GET_PAGE_INFO, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (ScrollDirection) null, (Integer) null, (String) null, (UserAgentProfile) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, (List) null, false, (String) null, (Integer) null, (Integer) null, false, (List) null, 8388606, (DefaultConstructorMarker) null);
                c00221.L$0 = browserDebugMethods;
                c00221.L$1 = tab2;
                c00221.L$2 = mgr2;
                c00221.label = 1;
                objExecute = mgr2.execute(browserActionInput, c00221);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tab = tab2;
                mgr = mgr2;
                res = (BrowserActionResult) objExecute;
                c00221.L$0 = tab;
                c00221.L$1 = mgr;
                c00221.L$2 = res;
                c00221.label = 2;
                viewport = browserDebugMethods.readViewport(mgr, c00221);
                if (viewport == coroutine_suspended) {
                    return coroutine_suspended;
                }
                res2 = res;
                JSONObject viewport2 = (JSONObject) viewport;
                JSONObject $this$pageInfo_u24lambda_u243 = new JSONObject();
                $this$pageInfo_u24lambda_u243.put("tabId", tab.getId());
                $this$pageInfo_u24lambda_u243.put("url", mgr.getCurrentURL().getValue());
                $this$pageInfo_u24lambda_u243.put("title", mgr.getPageTitle().getValue());
                $this$pageInfo_u24lambda_u243.put("isLoading", ((Boolean) mgr.isLoading().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u243.put("canGoBack", ((Boolean) mgr.getCanGoBack().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u243.put("canGoForward", ((Boolean) mgr.getCanGoForward().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u243.put("viewport", viewport2);
                $this$pageInfo_u24lambda_u243.put("text", res2.getText());
                return $this$pageInfo_u24lambda_u243;
            case 1:
                mgr = (BrowserUseManager) c00221.L$2;
                tab = (BrowserTabPool.Tab) c00221.L$1;
                browserDebugMethods = (BrowserDebugMethods) c00221.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                res = (BrowserActionResult) objExecute;
                c00221.L$0 = tab;
                c00221.L$1 = mgr;
                c00221.L$2 = res;
                c00221.label = 2;
                viewport = browserDebugMethods.readViewport(mgr, c00221);
                if (viewport == coroutine_suspended) {
                    return coroutine_suspended;
                }
                res2 = res;
                JSONObject viewport3 = (JSONObject) viewport;
                JSONObject $this$pageInfo_u24lambda_u244 = new JSONObject();
                $this$pageInfo_u24lambda_u244.put("tabId", tab.getId());
                $this$pageInfo_u24lambda_u244.put("url", mgr.getCurrentURL().getValue());
                $this$pageInfo_u24lambda_u244.put("title", mgr.getPageTitle().getValue());
                $this$pageInfo_u24lambda_u244.put("isLoading", ((Boolean) mgr.isLoading().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u244.put("canGoBack", ((Boolean) mgr.getCanGoBack().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u244.put("canGoForward", ((Boolean) mgr.getCanGoForward().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u244.put("viewport", viewport3);
                $this$pageInfo_u24lambda_u244.put("text", res2.getText());
                return $this$pageInfo_u24lambda_u244;
            case 2:
                res2 = (BrowserActionResult) c00221.L$2;
                mgr = (BrowserUseManager) c00221.L$1;
                tab = (BrowserTabPool.Tab) c00221.L$0;
                ResultKt.throwOnFailure($result);
                viewport = $result;
                JSONObject viewport4 = (JSONObject) viewport;
                JSONObject $this$pageInfo_u24lambda_u245 = new JSONObject();
                $this$pageInfo_u24lambda_u245.put("tabId", tab.getId());
                $this$pageInfo_u24lambda_u245.put("url", mgr.getCurrentURL().getValue());
                $this$pageInfo_u24lambda_u245.put("title", mgr.getPageTitle().getValue());
                $this$pageInfo_u24lambda_u245.put("isLoading", ((Boolean) mgr.isLoading().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u245.put("canGoBack", ((Boolean) mgr.getCanGoBack().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u245.put("canGoForward", ((Boolean) mgr.getCanGoForward().getValue()).booleanValue());
                $this$pageInfo_u24lambda_u245.put("viewport", viewport4);
                $this$pageInfo_u24lambda_u245.put("text", res2.getText());
                return $this$pageInfo_u24lambda_u245;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object readViewport(BrowserUseManager mgr, Continuation<? super JSONObject> continuation) throws JSONException {
        C00231 c00231;
        Object objExecute;
        if (continuation instanceof C00231) {
            c00231 = (C00231) continuation;
            if ((c00231.label & Integer.MIN_VALUE) != 0) {
                c00231.label -= Integer.MIN_VALUE;
            } else {
                c00231 = new C00231(continuation);
            }
        } else {
            c00231 = new C00231(continuation);
        }
        C00231 c00232 = c00231;
        Object $result = c00232.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00232.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserActionInput browserActionInput = new BrowserActionInput(BrowserAction.EXECUTE_JS, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (ScrollDirection) null, (Integer) null, "JSON.stringify({sx:window.scrollX||0,sy:window.scrollY||0,pw:document.documentElement.scrollWidth||0,ph:document.documentElement.scrollHeight||0,vw:window.innerWidth||0,vh:window.innerHeight||0,rs:document.readyState||''})", (UserAgentProfile) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, (List) null, false, (String) null, (Integer) null, (Integer) null, false, (List) null, 8388350, (DefaultConstructorMarker) null);
                c00232.label = 1;
                objExecute = mgr.execute(browserActionInput, c00232);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BrowserActionResult res = (BrowserActionResult) objExecute;
        JSONObject out = new JSONObject();
        out.put("scrollX", 0);
        out.put("scrollY", 0);
        out.put("pageWidth", 0);
        out.put("pageHeight", 0);
        out.put("viewportWidth", 0);
        out.put("viewportHeight", 0);
        out.put("readyState", "");
        String raw = StringsKt.replace$default(StringsKt.trim(StringsKt.trim(res.getText()).toString(), new char[]{'\"'}), "\\\"", "\"", false, 4, (Object) null);
        try {
            JSONObject parsed = new JSONObject(raw);
            out.put("scrollX", parsed.optInt("sx"));
            out.put("scrollY", parsed.optInt("sy"));
            out.put("pageWidth", parsed.optInt("pw"));
            out.put("pageHeight", parsed.optInt("ph"));
            out.put("viewportWidth", parsed.optInt("vw"));
            out.put("viewportHeight", parsed.optInt("vh"));
            out.put("readyState", parsed.optString("rs"));
        } catch (Exception e) {
        }
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object executeJS(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00191 c00191;
        Object objExecute;
        if (continuation instanceof C00191) {
            c00191 = (C00191) continuation;
            if ((c00191.label & Integer.MIN_VALUE) != 0) {
                c00191.label -= Integer.MIN_VALUE;
            } else {
                c00191 = new C00191(continuation);
            }
        } else {
            c00191 = new C00191(continuation);
        }
        Object $result = c00191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("script", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'script' param");
                }
                String script = strOptString;
                BrowserTabPool pool = pool(context);
                BrowserTabPool.Tab tab = resolveTab(pool, params);
                BrowserUseManager manager = tab.getManager();
                BrowserActionInput browserActionInput = new BrowserActionInput(BrowserAction.EXECUTE_JS, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (ScrollDirection) null, (Integer) null, script, (UserAgentProfile) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, (List) null, false, (String) null, (Integer) null, (Integer) null, false, (List) null, 8388350, (DefaultConstructorMarker) null);
                c00191.label = 1;
                objExecute = manager.execute(browserActionInput, c00191);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BrowserActionResult res = (BrowserActionResult) objExecute;
        if (!res.getSuccess()) {
            throw new RPCException(-32000, res.getText());
        }
        JSONObject jSONObjectPut = new JSONObject().put("result", res.getText());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getReadable(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00201 c00201;
        Object objExecute;
        BrowserTabPool.Tab tab;
        if (continuation instanceof C00201) {
            c00201 = (C00201) continuation;
            if ((c00201.label & Integer.MIN_VALUE) != 0) {
                c00201.label -= Integer.MIN_VALUE;
            } else {
                c00201 = new C00201(continuation);
            }
        } else {
            c00201 = new C00201(continuation);
        }
        Object $result = c00201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00201.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserTabPool pool = pool(context);
                BrowserTabPool.Tab tab2 = resolveTab(pool, params);
                BrowserUseManager manager = tab2.getManager();
                BrowserActionInput browserActionInput = new BrowserActionInput(BrowserAction.GET_READABLE, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (ScrollDirection) null, (Integer) null, (String) null, (UserAgentProfile) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, (List) null, false, (String) null, (Integer) null, (Integer) null, false, (List) null, 8388606, (DefaultConstructorMarker) null);
                c00201.L$0 = tab2;
                c00201.label = 1;
                objExecute = manager.execute(browserActionInput, c00201);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tab = tab2;
                break;
                break;
            case 1:
                tab = (BrowserTabPool.Tab) c00201.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BrowserActionResult res = (BrowserActionResult) objExecute;
        if (!res.getSuccess()) {
            throw new RPCException(-32000, res.getText());
        }
        JSONObject $this$getReadable_u24lambda_u246 = new JSONObject();
        $this$getReadable_u24lambda_u246.put("tabId", tab.getId());
        $this$getReadable_u24lambda_u246.put("text", res.getText());
        $this$getReadable_u24lambda_u246.put("length", res.getText().length());
        return $this$getReadable_u24lambda_u246;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getText(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00211 c00211;
        Object objExecute;
        BrowserTabPool.Tab tab;
        if (continuation instanceof C00211) {
            c00211 = (C00211) continuation;
            if ((c00211.label & Integer.MIN_VALUE) != 0) {
                c00211.label -= Integer.MIN_VALUE;
            } else {
                c00211 = new C00211(continuation);
            }
        } else {
            c00211 = new C00211(continuation);
        }
        Object $result = c00211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserTabPool pool = pool(context);
                BrowserTabPool.Tab tab2 = resolveTab(pool, params);
                String strOptString = params.optString("selector", "");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                String selector = strOptString;
                BrowserUseManager manager = tab2.getManager();
                BrowserActionInput browserActionInput = new BrowserActionInput(BrowserAction.GET_TEXT, (String) null, selector, (String) null, (Integer) null, (Integer) null, (ScrollDirection) null, (Integer) null, (String) null, (UserAgentProfile) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, (List) null, false, (String) null, (Integer) null, (Integer) null, false, (List) null, 8388602, (DefaultConstructorMarker) null);
                c00211.L$0 = tab2;
                c00211.label = 1;
                objExecute = manager.execute(browserActionInput, c00211);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tab = tab2;
                break;
                break;
            case 1:
                tab = (BrowserTabPool.Tab) c00211.L$0;
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BrowserActionResult res = (BrowserActionResult) objExecute;
        if (!res.getSuccess()) {
            throw new RPCException(-32000, res.getText());
        }
        JSONObject $this$getText_u24lambda_u248 = new JSONObject();
        $this$getText_u24lambda_u248.put("tabId", tab.getId());
        $this$getText_u24lambda_u248.put("text", res.getText());
        $this$getText_u24lambda_u248.put("length", res.getText().length());
        return $this$getText_u24lambda_u248;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object screenshot(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00241 c00241;
        BrowserTabPool.Tab tab;
        Object objExecute;
        int size;
        if (continuation instanceof C00241) {
            c00241 = (C00241) continuation;
            if ((c00241.label & Integer.MIN_VALUE) != 0) {
                c00241.label -= Integer.MIN_VALUE;
            } else {
                c00241 = new C00241(continuation);
            }
        } else {
            c00241 = new C00241(continuation);
        }
        C00241 c00242 = c00241;
        Object $result = c00242.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00242.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserTabPool pool = pool(context);
                tab = resolveTab(pool, params);
                BrowserUseManager manager = tab.getManager();
                BrowserActionInput browserActionInput = new BrowserActionInput(BrowserAction.SCREENSHOT, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (ScrollDirection) null, (Integer) null, (String) null, (UserAgentProfile) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, (List) null, false, (String) null, (Integer) null, (Integer) null, false, (List) null, 8388606, (DefaultConstructorMarker) null);
                c00242.L$0 = tab;
                c00242.label = 1;
                objExecute = manager.execute(browserActionInput, c00242);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                BrowserTabPool.Tab tab2 = (BrowserTabPool.Tab) c00242.L$0;
                ResultKt.throwOnFailure($result);
                tab = tab2;
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BrowserActionResult res = (BrowserActionResult) objExecute;
        if (!res.getSuccess()) {
            throw new RPCException(-32000, res.getText());
        }
        String b64 = res.getBase64Image();
        if (b64 == null) {
            throw new RPCException(-32000, "Screenshot returned no image data");
        }
        try {
            size = Base64.decode(b64, 2).length;
        } catch (Exception e) {
            size = 0;
        }
        JSONObject $this$screenshot_u24lambda_u249 = new JSONObject();
        $this$screenshot_u24lambda_u249.put("base64", b64);
        $this$screenshot_u24lambda_u249.put("size", size);
        $this$screenshot_u24lambda_u249.put("encoding", "jpeg");
        $this$screenshot_u24lambda_u249.put("tabId", tab.getId());
        return $this$screenshot_u24lambda_u249;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object cookies(JSONObject params, Continuation<? super JSONObject> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CookieManager cm = CookieManager.getInstance();
                CoroutineContext io = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(params, cm, null);
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.BrowserDebugMethods$cookies$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserDebugMethods.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.BrowserDebugMethods$cookies$2", f = "BrowserDebugMethods.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ CookieManager $cm;
        final /* synthetic */ JSONObject $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JSONObject jSONObject, CookieManager cookieManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$params = jSONObject;
            this.$cm = cookieManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$params, this.$cm, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final Object invokeSuspend(Object obj) throws JSONException, RPCException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String action = this.$params.optString("action");
                    if (action != null) {
                        switch (action.hashCode()) {
                            case 102230:
                                if (action.equals("get")) {
                                    String strOptString = this.$params.optString("domain");
                                    if (StringsKt.isBlank(strOptString)) {
                                        throw new RPCException(-32602, "domain required");
                                    }
                                    String domain = strOptString;
                                    JSONObject jSONObjectPut = new JSONObject().put("domain", domain);
                                    SiteCookieCleaner siteCookieCleaner = SiteCookieCleaner.INSTANCE;
                                    Intrinsics.checkNotNull(domain);
                                    CookieManager cookieManager = this.$cm;
                                    Intrinsics.checkNotNull(cookieManager);
                                    return jSONObjectPut.put("names", new JSONArray((Collection) CollectionsKt.sorted(siteCookieCleaner.cookieNamesFor(domain, cookieManager)))).put("hasCookies", this.$cm.hasCookies());
                                }
                                break;
                            case 113762:
                                if (action.equals("set")) {
                                    if (!this.$params.has("url") || !this.$params.has("cookie")) {
                                        throw new RPCException(-32602, "url and cookie required");
                                    }
                                    String url = this.$params.optString("url");
                                    String cookie = this.$params.optString("cookie");
                                    this.$cm.setCookie(url, cookie);
                                    this.$cm.flush();
                                    return new JSONObject().put("ok", true);
                                }
                                break;
                            case 94746189:
                                if (action.equals("clear")) {
                                    String strOptString2 = this.$params.optString("domain");
                                    if (StringsKt.isBlank(strOptString2)) {
                                        throw new RPCException(-32602, "domain required");
                                    }
                                    String domain2 = strOptString2;
                                    SiteCookieCleaner siteCookieCleaner2 = SiteCookieCleaner.INSTANCE;
                                    Intrinsics.checkNotNull(domain2);
                                    CookieManager cookieManager2 = this.$cm;
                                    Intrinsics.checkNotNull(cookieManager2);
                                    SiteCookieCleaner.Result r = siteCookieCleaner2.clear(domain2, cookieManager2);
                                    return new JSONObject().put("domain", domain2).put("cleared", r.getCleared()).put("found", new JSONArray((Collection) CollectionsKt.sorted(r.getFound()))).put("remaining", new JSONArray((Collection) CollectionsKt.sorted(r.getRemaining())));
                                }
                                break;
                        }
                    }
                    throw new RPCException(-32602, "action must be get | set | clear, got '" + action + "'");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
