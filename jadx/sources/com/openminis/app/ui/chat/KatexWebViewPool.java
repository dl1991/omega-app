package com.openminis.app.ui.chat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.LruCache;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.ui.unit.IntSize;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.primitives.Ints;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.tools.FileToolIO;
import com.openminis.app.ui.webview.WebViewRenderProcess;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: KatexWebViewPool.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0014\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J:\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\b\b\u0002\u0010'\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010(J8\u0010)\u001a\u0004\u0018\u00010!2\u0006\u0010*\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010(J\u0018\u0010+\u001a\u0004\u0018\u00010\u001a2\u0006\u0010*\u001a\u00020#H\u0082@¢\u0006\u0002\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u001a2\u0006\u0010*\u001a\u00020#H\u0003J\"\u0010.\u001a\u0004\u0018\u00010!2\u0006\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0002J\u000e\u00103\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u00104J\u0019\u00105\u001a\u00020\u00172\u000e\b\u0004\u00106\u001a\b\u0012\u0004\u0012\u00020\u001707H\u0082\bJ\"\u00108\u001a\u0002H9\"\u0004\b\u0000\u001092\f\u00106\u001a\b\u0012\u0004\u0012\u0002H907H\u0082@¢\u0006\u0002\u0010:J(\u0010;\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\bH\u0002J\f\u0010<\u001a\u00020\u0005*\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001d\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u001f\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/openminis/app/ui/chat/KatexWebViewPool;", "", "<init>", "()V", "TAG", "", "ASSET_HTML", "DEFAULT_FONT_SIZE_PX", "", "RENDER_TIMEOUT_MS", "", "LAYOUT_PIXELS", "MAX_BITMAP_EDGE_PX", "MAX_BITMAP_PIXELS", "cacheBudgetBytes", "mainHandler", "Landroid/os/Handler;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cache", "com/openminis/app/ui/chat/KatexWebViewPool$cache$1", "Lcom/openminis/app/ui/chat/KatexWebViewPool$cache$1;", "evictAll", "", "releaseWebView", "webView", "Landroid/webkit/WebView;", "isReady", "", "pending", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlin/Triple;", "render", "Lcom/openminis/app/ui/chat/KatexRenderResult;", "context", "Landroid/content/Context;", "latex", "displayMode", "isDark", "fontSizePx", "(Landroid/content/Context;Ljava/lang/String;ZZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderInternal", "appContext", "ensureWebView", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createWebView", "snapshot", "wv", "w", "h", "readyDeferred", "awaitReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runOnMain", "block", "Lkotlin/Function0;", "runOnMainSync", ExifInterface.GPS_DIRECTION_TRUE, "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheKey", "escapeForJs", "JsBridge", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KatexWebViewPool {
    public static final int $stable;
    private static final String ASSET_HTML = "file:///android_asset/katex/katex-render.html";
    private static final int DEFAULT_FONT_SIZE_PX = 17;
    public static final KatexWebViewPool INSTANCE = new KatexWebViewPool();
    private static final int LAYOUT_PIXELS = 8192;
    private static final int MAX_BITMAP_EDGE_PX = 2048;
    private static final int MAX_BITMAP_PIXELS = 4000000;
    private static final long RENDER_TIMEOUT_MS = 4000;
    private static final String TAG = "KatexWebViewPool";
    private static final KatexWebViewPool$cache$1 cache;
    private static final int cacheBudgetBytes;
    private static volatile boolean isReady;
    private static final Handler mainHandler;
    private static final Mutex mutex;
    private static volatile CompletableDeferred<Triple<Integer, Integer, String>> pending;
    private static volatile CompletableDeferred<Unit> readyDeferred;
    private static volatile WebView webView;

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.KatexWebViewPool$awaitReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: KatexWebViewPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.KatexWebViewPool", f = "KatexWebViewPool.kt", i = {}, l = {331}, m = "awaitReady", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KatexWebViewPool.this.awaitReady(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.KatexWebViewPool$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KatexWebViewPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.KatexWebViewPool", f = "KatexWebViewPool.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {380, 154}, m = "render", n = {"context", "latex", "key", "$this$withLock_u24default$iv", "displayMode", "isDark", "fontSizePx", "key", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "I$0", "L$0", "L$1"})
    static final class C18421 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C18421(Continuation<? super C18421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KatexWebViewPool.this.render(null, null, false, false, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.KatexWebViewPool$renderInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KatexWebViewPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.KatexWebViewPool", f = "KatexWebViewPool.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2}, l = {167, 168, 181, 188}, m = "renderInternal", n = {"this", "latex", "displayMode", "isDark", "fontSizePx", "this", "latex", "wv", "displayMode", "isDark", "fontSizePx", "this", "latex", "wv"}, s = {"L$0", "L$1", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2"})
    static final class C18431 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C18431(Continuation<? super C18431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KatexWebViewPool.this.renderInternal(null, null, false, false, 0, this);
        }
    }

    private KatexWebViewPool() {
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.openminis.app.ui.chat.KatexWebViewPool$cache$1] */
    static {
        KatexWebViewPool katexWebViewPool = INSTANCE;
        long maxHeap = Runtime.getRuntime().maxMemory();
        cacheBudgetBytes = (int) RangesKt.coerceIn(maxHeap / ((long) 8), FileToolIO.MAX_EDIT_BYTES, 33554432L);
        mainHandler = new Handler(Looper.getMainLooper());
        mutex = MutexKt.Mutex$default(false, 1, null);
        final int i = cacheBudgetBytes;
        cache = new LruCache<String, KatexRenderResult>(i) { // from class: com.openminis.app.ui.chat.KatexWebViewPool$cache$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String key, KatexRenderResult value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return RangesKt.coerceAtLeast(value.getBitmap().getAllocationByteCount(), 1);
            }
        };
        $stable = 8;
    }

    public final void evictAll() {
        int before = cache.size();
        cache.evictAll();
        Log.i(TAG, "evictAll: released ~" + (before / 1024) + "KB of cached formula bitmaps");
    }

    public final void releaseWebView() {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            WebView it = webView;
            if (it != null) {
                KatexWebViewPool katexWebViewPool = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    it.destroy();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Log.i(TAG, "releaseWebView: offscreen KaTeX WebView destroyed");
            }
            webView = null;
            isReady = false;
            return;
        }
        mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$releaseWebView$$inlined$runOnMain$1
            @Override // java.lang.Runnable
            public final void run() {
                WebView it2 = KatexWebViewPool.webView;
                if (it2 != null) {
                    KatexWebViewPool katexWebViewPool2 = KatexWebViewPool.INSTANCE;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        it2.destroy();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    Log.i("KatexWebViewPool", "releaseWebView: offscreen KaTeX WebView destroyed");
                }
                KatexWebViewPool katexWebViewPool3 = KatexWebViewPool.INSTANCE;
                KatexWebViewPool.webView = null;
                KatexWebViewPool katexWebViewPool4 = KatexWebViewPool.INSTANCE;
                KatexWebViewPool.isReady = false;
            }
        });
    }

    public static /* synthetic */ Object render$default(KatexWebViewPool katexWebViewPool, Context context, String str, boolean z, boolean z2, int i, Continuation continuation, int i2, Object obj) {
        int i3;
        if ((i2 & 16) == 0) {
            i3 = i;
        } else {
            i3 = 17;
        }
        return katexWebViewPool.render(context, str, z, z2, i3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:34:0x00bc, B:37:0x00c9, B:44:0x00de), top: B:62:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0101 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #0 {all -> 0x0111, blocks: (B:48:0x00fd, B:50:0x0101), top: B:60:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object render(Context context, String str, boolean z, boolean z2, int fontSizePx, Continuation<? super KatexRenderResult> continuation) throws Throwable {
        C18421 c18421;
        String latex;
        boolean isDark;
        boolean displayMode;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        int $i$f$withLock;
        int fontSizePx2;
        String key;
        Context context2;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv2;
        KatexRenderResult katexRenderResult;
        boolean displayMode2;
        boolean isDark2;
        Object objRenderInternal;
        String key2;
        KatexRenderResult katexRenderResult2;
        KatexRenderResult result;
        if (continuation instanceof C18421) {
            c18421 = (C18421) continuation;
            if ((c18421.label & Integer.MIN_VALUE) != 0) {
                c18421.label -= Integer.MIN_VALUE;
            } else {
                c18421 = new C18421(continuation);
            }
        } else {
            c18421 = new C18421(continuation);
        }
        C18421 c18422 = c18421;
        Object $result = c18422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c18422.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                latex = str;
                isDark = z2;
                displayMode = z;
                String key3 = cacheKey(latex, displayMode, isDark, fontSizePx);
                KatexRenderResult it = cache.get(key3);
                if (it != null) {
                    return it;
                }
                $this$withLock_u24default$iv = mutex;
                owner$iv = null;
                $i$f$withLock = 0;
                c18422.L$0 = context;
                c18422.L$1 = latex;
                c18422.L$2 = key3;
                c18422.L$3 = $this$withLock_u24default$iv;
                c18422.Z$0 = displayMode;
                c18422.Z$1 = isDark;
                c18422.I$0 = fontSizePx;
                c18422.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c18422) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fontSizePx2 = fontSizePx;
                key = key3;
                context2 = context;
                try {
                    katexRenderResult = cache.get(key);
                    if (katexRenderResult != null) {
                        KatexWebViewPool katexWebViewPool = INSTANCE;
                        Context applicationContext = context2.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        if (displayMode) {
                            displayMode2 = true;
                        } else {
                            displayMode2 = false;
                        }
                        if (isDark) {
                            isDark2 = true;
                        } else {
                            isDark2 = false;
                        }
                        c18422.L$0 = key;
                        c18422.L$1 = $this$withLock_u24default$iv;
                        c18422.L$2 = null;
                        c18422.L$3 = null;
                        c18422.label = 2;
                        objRenderInternal = katexWebViewPool.renderInternal(applicationContext, latex, displayMode2, isDark2, fontSizePx2, c18422);
                        if (objRenderInternal == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        owner$iv2 = owner$iv;
                        key2 = key;
                        try {
                            result = (KatexRenderResult) objRenderInternal;
                            if (result != null) {
                                cache.put(key2, result);
                            }
                            katexRenderResult2 = result;
                            owner$iv = owner$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        } catch (Throwable th) {
                            th = th;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                        break;
                    } else {
                        katexRenderResult2 = katexRenderResult;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return katexRenderResult2;
                } catch (Throwable th2) {
                    th = th2;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                int fontSizePx3 = c18422.I$0;
                isDark = c18422.Z$1;
                displayMode = c18422.Z$0;
                $this$withLock_u24default$iv = (Mutex) c18422.L$3;
                String key4 = (String) c18422.L$2;
                String latex2 = (String) c18422.L$1;
                Context context3 = (Context) c18422.L$0;
                ResultKt.throwOnFailure($result);
                fontSizePx2 = fontSizePx3;
                latex = latex2;
                $i$f$withLock = 0;
                context2 = context3;
                key = key4;
                owner$iv = null;
                katexRenderResult = cache.get(key);
                if (katexRenderResult != null) {
                    KatexWebViewPool katexWebViewPool2 = INSTANCE;
                    Context applicationContext2 = context2.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    if (displayMode) {
                        displayMode2 = true;
                    } else {
                        displayMode2 = false;
                    }
                    if (isDark) {
                        isDark2 = true;
                    } else {
                        isDark2 = false;
                    }
                    c18422.L$0 = key;
                    c18422.L$1 = $this$withLock_u24default$iv;
                    c18422.L$2 = null;
                    c18422.L$3 = null;
                    c18422.label = 2;
                    objRenderInternal = katexWebViewPool2.renderInternal(applicationContext2, latex, displayMode2, isDark2, fontSizePx2, c18422);
                    if (objRenderInternal == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv2 = owner$iv;
                    key2 = key;
                    result = (KatexRenderResult) objRenderInternal;
                    if (result != null) {
                        cache.put(key2, result);
                    }
                    katexRenderResult2 = result;
                    owner$iv = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    break;
                } else {
                    katexRenderResult2 = katexRenderResult;
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                return katexRenderResult2;
            case 2:
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = (Mutex) c18422.L$1;
                key2 = (String) c18422.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $i$f$withLock = 0;
                    objRenderInternal = $result;
                    result = (KatexRenderResult) objRenderInternal;
                    if (result != null) {
                        cache.put(key2, result);
                        break;
                    }
                    katexRenderResult2 = result;
                    owner$iv = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return katexRenderResult2;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x015d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x015e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0164  */
    /* JADX WARN: Code duplicated, block: B:49:0x0175  */
    /* JADX WARN: Code duplicated, block: B:52:0x019b  */
    /* JADX WARN: Code duplicated, block: B:53:0x019e  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object renderInternal(Context appContext, String latex, boolean displayMode, boolean isDark, int fontSizePx, Continuation<? super KatexRenderResult> continuation) {
        C18431 c18431;
        Object objEnsureWebView;
        boolean displayMode2;
        int fontSizePx2;
        KatexWebViewPool katexWebViewPool;
        String latex2;
        boolean displayMode3;
        WebView wv;
        Object objAwaitReady;
        int i;
        final WebView wv2;
        boolean displayMode4;
        boolean isDark2;
        final String js;
        Object objWithTimeoutOrNull;
        String latex3;
        KatexWebViewPool katexWebViewPool2;
        Triple triple;
        boolean z;
        final int w;
        final int h;
        String err;
        boolean z2;
        if (continuation instanceof C18431) {
            c18431 = (C18431) continuation;
            if ((c18431.label & Integer.MIN_VALUE) != 0) {
                c18431.label -= Integer.MIN_VALUE;
            } else {
                c18431 = new C18431(continuation);
            }
        } else {
            c18431 = new C18431(continuation);
        }
        Object $result = c18431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c18431.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c18431.L$0 = this;
                c18431.L$1 = latex;
                c18431.Z$0 = displayMode;
                c18431.Z$1 = isDark;
                c18431.I$0 = fontSizePx;
                c18431.label = 1;
                objEnsureWebView = ensureWebView(appContext, c18431);
                if (objEnsureWebView == coroutine_suspended) {
                    return coroutine_suspended;
                }
                displayMode2 = isDark;
                fontSizePx2 = fontSizePx;
                katexWebViewPool = this;
                latex2 = latex;
                displayMode3 = displayMode;
                wv = (WebView) objEnsureWebView;
                if (wv == null) {
                    return null;
                }
                c18431.L$0 = katexWebViewPool;
                c18431.L$1 = latex2;
                c18431.L$2 = wv;
                c18431.Z$0 = displayMode3;
                c18431.Z$1 = displayMode2;
                c18431.I$0 = fontSizePx2;
                c18431.label = 2;
                objAwaitReady = katexWebViewPool.awaitReady(c18431);
                if (objAwaitReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = fontSizePx2;
                wv2 = wv;
                if (!((Boolean) objAwaitReady).booleanValue()) {
                    return null;
                }
                CompletableDeferred<Triple<Integer, Integer, String>> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                pending = completableDeferredCompletableDeferred$default;
                String strEscapeForJs = katexWebViewPool.escapeForJs(latex2);
                if (displayMode3) {
                    displayMode4 = true;
                } else {
                    displayMode4 = false;
                }
                if (displayMode2) {
                    isDark2 = true;
                } else {
                    isDark2 = false;
                }
                js = "renderMath('" + strEscapeForJs + "', " + displayMode4 + ReadableCore.listSeparatorKey + i + ReadableCore.listSeparatorKey + isDark2 + ")";
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    wv2.evaluateJavascript(js, null);
                } else {
                    Boxing.boxBoolean(mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$renderInternal$$inlined$runOnMain$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            wv2.evaluateJavascript(js, null);
                        }
                    }));
                }
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(completableDeferredCompletableDeferred$default, null);
                c18431.L$0 = katexWebViewPool;
                c18431.L$1 = latex2;
                c18431.L$2 = wv2;
                c18431.label = 3;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(4000L, anonymousClass3, c18431);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                latex3 = latex2;
                katexWebViewPool2 = katexWebViewPool;
                triple = (Triple) objWithTimeoutOrNull;
                if (triple == null) {
                    z = false;
                    triple = new Triple(Boxing.boxInt(0), Boxing.boxInt(0), "timeout");
                } else {
                    z = false;
                }
                w = ((Number) triple.component1()).intValue();
                h = ((Number) triple.component2()).intValue();
                err = (String) triple.component3();
                pending = null;
                if (err.length() > 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (!z2 || w <= 0 || h <= 0) {
                    Log.w(TAG, "render failed latex='" + StringsKt.take(latex3, 40) + "' err=" + err + " w=" + w + " h=" + h);
                    return null;
                }
                Function0 function0 = new Function0() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KatexWebViewPool.renderInternal$lambda$8(wv2, w, h);
                    }
                };
                c18431.L$0 = null;
                c18431.L$1 = null;
                c18431.L$2 = null;
                c18431.label = 4;
                Object objRunOnMainSync = katexWebViewPool2.runOnMainSync(function0, c18431);
                return objRunOnMainSync == coroutine_suspended ? coroutine_suspended : objRunOnMainSync;
            case 1:
                fontSizePx2 = c18431.I$0;
                boolean isDark3 = c18431.Z$1;
                boolean displayMode5 = c18431.Z$0;
                String latex4 = (String) c18431.L$1;
                KatexWebViewPool katexWebViewPool3 = (KatexWebViewPool) c18431.L$0;
                ResultKt.throwOnFailure($result);
                katexWebViewPool = katexWebViewPool3;
                latex2 = latex4;
                displayMode3 = displayMode5;
                displayMode2 = isDark3;
                objEnsureWebView = $result;
                wv = (WebView) objEnsureWebView;
                if (wv == null) {
                    return null;
                }
                c18431.L$0 = katexWebViewPool;
                c18431.L$1 = latex2;
                c18431.L$2 = wv;
                c18431.Z$0 = displayMode3;
                c18431.Z$1 = displayMode2;
                c18431.I$0 = fontSizePx2;
                c18431.label = 2;
                objAwaitReady = katexWebViewPool.awaitReady(c18431);
                if (objAwaitReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = fontSizePx2;
                wv2 = wv;
                if (!((Boolean) objAwaitReady).booleanValue()) {
                    return null;
                }
                CompletableDeferred<Triple<Integer, Integer, String>> completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                pending = completableDeferredCompletableDeferred$default2;
                String strEscapeForJs2 = katexWebViewPool.escapeForJs(latex2);
                if (displayMode3) {
                    displayMode4 = true;
                } else {
                    displayMode4 = false;
                }
                if (displayMode2) {
                    isDark2 = true;
                } else {
                    isDark2 = false;
                }
                js = "renderMath('" + strEscapeForJs2 + "', " + displayMode4 + ReadableCore.listSeparatorKey + i + ReadableCore.listSeparatorKey + isDark2 + ")";
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    wv2.evaluateJavascript(js, null);
                } else {
                    Boxing.boxBoolean(mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$renderInternal$$inlined$runOnMain$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            wv2.evaluateJavascript(js, null);
                        }
                    }));
                }
                AnonymousClass3 anonymousClass4 = new AnonymousClass3(completableDeferredCompletableDeferred$default2, null);
                c18431.L$0 = katexWebViewPool;
                c18431.L$1 = latex2;
                c18431.L$2 = wv2;
                c18431.label = 3;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(4000L, anonymousClass4, c18431);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                latex3 = latex2;
                katexWebViewPool2 = katexWebViewPool;
                triple = (Triple) objWithTimeoutOrNull;
                if (triple == null) {
                    z = false;
                    triple = new Triple(Boxing.boxInt(0), Boxing.boxInt(0), "timeout");
                } else {
                    z = false;
                }
                w = ((Number) triple.component1()).intValue();
                h = ((Number) triple.component2()).intValue();
                err = (String) triple.component3();
                pending = null;
                if (err.length() > 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                }
                Log.w(TAG, "render failed latex='" + StringsKt.take(latex3, 40) + "' err=" + err + " w=" + w + " h=" + h);
                return null;
            case 2:
                int fontSizePx3 = c18431.I$0;
                boolean isDark4 = c18431.Z$1;
                boolean displayMode6 = c18431.Z$0;
                WebView wv3 = (WebView) c18431.L$2;
                latex2 = (String) c18431.L$1;
                katexWebViewPool = (KatexWebViewPool) c18431.L$0;
                ResultKt.throwOnFailure($result);
                objAwaitReady = $result;
                i = fontSizePx3;
                wv2 = wv3;
                displayMode3 = displayMode6;
                displayMode2 = isDark4;
                if (!((Boolean) objAwaitReady).booleanValue()) {
                    return null;
                }
                CompletableDeferred<Triple<Integer, Integer, String>> completableDeferredCompletableDeferred$default3 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                pending = completableDeferredCompletableDeferred$default3;
                String strEscapeForJs3 = katexWebViewPool.escapeForJs(latex2);
                if (displayMode3) {
                    displayMode4 = true;
                } else {
                    displayMode4 = false;
                }
                if (displayMode2) {
                    isDark2 = true;
                } else {
                    isDark2 = false;
                }
                js = "renderMath('" + strEscapeForJs3 + "', " + displayMode4 + ReadableCore.listSeparatorKey + i + ReadableCore.listSeparatorKey + isDark2 + ")";
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    wv2.evaluateJavascript(js, null);
                } else {
                    Boxing.boxBoolean(mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$renderInternal$$inlined$runOnMain$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            wv2.evaluateJavascript(js, null);
                        }
                    }));
                }
                AnonymousClass3 anonymousClass5 = new AnonymousClass3(completableDeferredCompletableDeferred$default3, null);
                c18431.L$0 = katexWebViewPool;
                c18431.L$1 = latex2;
                c18431.L$2 = wv2;
                c18431.label = 3;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(4000L, anonymousClass5, c18431);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                latex3 = latex2;
                katexWebViewPool2 = katexWebViewPool;
                triple = (Triple) objWithTimeoutOrNull;
                if (triple == null) {
                    z = false;
                    triple = new Triple(Boxing.boxInt(0), Boxing.boxInt(0), "timeout");
                } else {
                    z = false;
                }
                w = ((Number) triple.component1()).intValue();
                h = ((Number) triple.component2()).intValue();
                err = (String) triple.component3();
                pending = null;
                if (err.length() > 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                }
                Log.w(TAG, "render failed latex='" + StringsKt.take(latex3, 40) + "' err=" + err + " w=" + w + " h=" + h);
                return null;
            case 3:
                wv2 = (WebView) c18431.L$2;
                latex3 = (String) c18431.L$1;
                katexWebViewPool2 = (KatexWebViewPool) c18431.L$0;
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                triple = (Triple) objWithTimeoutOrNull;
                if (triple == null) {
                    z = false;
                    triple = new Triple(Boxing.boxInt(0), Boxing.boxInt(0), "timeout");
                } else {
                    z = false;
                }
                w = ((Number) triple.component1()).intValue();
                h = ((Number) triple.component2()).intValue();
                err = (String) triple.component3();
                pending = null;
                if (err.length() > 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                }
                Log.w(TAG, "render failed latex='" + StringsKt.take(latex3, 40) + "' err=" + err + " w=" + w + " h=" + h);
                return null;
            case 4:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.KatexWebViewPool$renderInternal$3, reason: invalid class name */
    /* JADX INFO: compiled from: KatexWebViewPool.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.KatexWebViewPool$renderInternal$3", f = "KatexWebViewPool.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends Integer, ? extends Integer, ? extends String>>, Object> {
        final /* synthetic */ CompletableDeferred<Triple<Integer, Integer, String>> $deferred;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(CompletableDeferred<Triple<Integer, Integer, String>> completableDeferred, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$deferred = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$deferred, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends Integer, ? extends Integer, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Triple<Integer, Integer, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<Integer, Integer, String>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$deferred.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KatexRenderResult renderInternal$lambda$8(WebView $wv, int $w, int $h) {
        return INSTANCE.snapshot($wv, $w, $h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object ensureWebView(final Context appContext, Continuation<? super WebView> continuation) {
        WebView it = webView;
        if (it != null) {
            return it;
        }
        return runOnMainSync(new Function0() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KatexWebViewPool.ensureWebView$lambda$10(appContext);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView ensureWebView$lambda$10(Context $appContext) {
        return INSTANCE.createWebView($appContext);
    }

    private final WebView createWebView(Context appContext) {
        WebView it = webView;
        if (it != null) {
            return it;
        }
        WebView wv = new WebView(appContext);
        wv.measure(View.MeasureSpec.makeMeasureSpec(8192, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(8192, Ints.MAX_POWER_OF_TWO));
        wv.layout(0, 0, 8192, 8192);
        wv.setLayerType(1, null);
        wv.setBackgroundColor(0);
        wv.getSettings().setJavaScriptEnabled(true);
        wv.getSettings().setAllowFileAccess(true);
        wv.getSettings().setCacheMode(2);
        wv.addJavascriptInterface(new JsBridge(new Function3() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return KatexWebViewPool.createWebView$lambda$13$lambda$12(((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
            }
        }), "AndroidBridge");
        wv.setWebViewClient(new WebViewClient() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$createWebView$wv$1$2
            @Override // android.webkit.WebViewClient
            public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
                if (handler != null) {
                    if (WebViewNetworkProxy.INSTANCE.answerAuth(handler, host, realm, view != null ? view.getUrl() : null)) {
                        return;
                    }
                }
                super.onReceivedHttpAuthRequest(view, handler, host, realm);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                KatexWebViewPool katexWebViewPool = KatexWebViewPool.INSTANCE;
                KatexWebViewPool.isReady = true;
                CompletableDeferred completableDeferred = KatexWebViewPool.readyDeferred;
                if (completableDeferred != null) {
                    completableDeferred.complete(Unit.INSTANCE);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    KatexWebViewPool$createWebView$wv$1$2 katexWebViewPool$createWebView$wv$1$2 = this;
                    CompletableDeferred completableDeferred = KatexWebViewPool.pending;
                    Result.m13175constructorimpl(completableDeferred != null ? Boolean.valueOf(completableDeferred.complete(new Triple(0, 0, "render process gone"))) : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    KatexWebViewPool$createWebView$wv$1$2 katexWebViewPool$createWebView$wv$1$3 = this;
                    CompletableDeferred completableDeferred2 = KatexWebViewPool.readyDeferred;
                    Result.m13175constructorimpl(completableDeferred2 != null ? Boolean.valueOf(completableDeferred2.complete(Unit.INSTANCE)) : null);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    KatexWebViewPool$createWebView$wv$1$2 katexWebViewPool$createWebView$wv$1$4 = this;
                    KatexWebViewPool.INSTANCE.releaseWebView();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                return WebViewRenderProcess.INSTANCE.handle("KatexWebViewPool", detail);
            }
        });
        wv.loadUrl(ASSET_HTML);
        webView = wv;
        return wv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createWebView$lambda$13$lambda$12(int w, int h, String err) {
        Intrinsics.checkNotNullParameter(err, "err");
        CompletableDeferred<Triple<Integer, Integer, String>> completableDeferred = pending;
        if (completableDeferred != null) {
            completableDeferred.complete(new Triple<>(Integer.valueOf(w), Integer.valueOf(h), err));
        }
        return Unit.INSTANCE;
    }

    private final KatexRenderResult snapshot(WebView wv, int w, int h) {
        KatexRenderResult katexRenderResult;
        float pixelScale;
        try {
            float density = wv.getContext().getResources().getDisplayMetrics().density;
            int rawW = RangesKt.coerceAtLeast((int) (w * density), 1);
            int rawH = RangesKt.coerceAtLeast((int) (h * density), 1);
            float edgeScale = Math.min(1.0f, Math.min(2048.0f / rawW, 2048.0f / rawH));
            if (((long) rawW) * ((long) rawH) > 4000000) {
                pixelScale = (float) Math.sqrt(4000000.0d / (((double) rawW) * ((double) rawH)));
            } else {
                pixelScale = 1.0f;
            }
            float scale = Math.min(edgeScale, pixelScale);
            int pxW = RangesKt.coerceAtLeast((int) (rawW * scale), 1);
            int pxH = RangesKt.coerceAtLeast((int) (rawH * scale), 1);
            if (scale < 1.0f) {
                Log.i(TAG, "snapshot clamped " + rawW + "x" + rawH + " -> " + pxW + "x" + pxH + " (scale=" + scale + ") saved=" + ((((((long) rawW) * ((long) rawH)) - (((long) pxW) * ((long) pxH))) * ((long) 4)) / ((long) 1024)) + "KB");
            }
            Bitmap bitmap = Bitmap.createBitmap(pxW, pxH, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmap);
            if (scale < 1.0f) {
                canvas.scale(scale, scale);
            }
            wv.draw(canvas);
            katexRenderResult = null;
            try {
                return new KatexRenderResult(bitmap, IntSize.m8112constructorimpl((((long) w) << 32) | (((long) h) & 4294967295L)), null);
            } catch (Throwable th) {
                e = th;
                Log.w(TAG, "snapshot failed: " + e.getMessage());
                return katexRenderResult;
            }
        } catch (Throwable th2) {
            e = th2;
            katexRenderResult = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitReady(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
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
                if (isReady) {
                    return Boxing.boxBoolean(true);
                }
                CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = readyDeferred;
                if (completableDeferredCompletableDeferred$default == null) {
                    completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    readyDeferred = completableDeferredCompletableDeferred$default;
                }
                KatexWebViewPool$awaitReady$ok$1 katexWebViewPool$awaitReady$ok$1 = new KatexWebViewPool$awaitReady$ok$1(completableDeferredCompletableDeferred$default, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(4000L, katexWebViewPool$awaitReady$ok$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean ok = objWithTimeoutOrNull != null;
        if (!ok) {
            Log.w(TAG, "WebView never reached ready state");
        }
        return Boxing.boxBoolean(ok);
    }

    private final void runOnMain(final Function0<Unit> block) {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.KatexWebViewPool.runOnMain.1
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        } else {
            block.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object runOnMainSync(final Function0<? extends T> function0, Continuation<? super T> continuation) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            return function0.invoke();
        }
        final CompletableDeferred out = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        mainHandler.post(new Runnable() { // from class: com.openminis.app.ui.chat.KatexWebViewPool$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                KatexWebViewPool.runOnMainSync$lambda$15(out, function0);
            }
        });
        return out.await(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnMainSync$lambda$15(CompletableDeferred $out, Function0 $block) {
        try {
            $out.complete($block.invoke());
        } catch (Throwable t) {
            $out.completeExceptionally(t);
        }
    }

    private final String cacheKey(String latex, boolean displayMode, boolean isDark, int fontSizePx) {
        char d = displayMode ? 'D' : 'I';
        char k = isDark ? 'k' : 'l';
        return d + ":" + k + ":" + fontSizePx + ":" + latex;
    }

    private final String escapeForJs(String $this$escapeForJs) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default($this$escapeForJs, "\\", "\\\\", false, 4, (Object) null), "'", "\\'", false, 4, (Object) null), StringUtils.LF, "\\n", false, 4, (Object) null), StringUtils.CR, "", false, 4, (Object) null);
    }

    /* JADX INFO: compiled from: KatexWebViewPool.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0005H\u0007R&\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/KatexWebViewPool$JsBridge;", "", "onResult", "Lkotlin/Function3;", "", "", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "onRendered", "width", "height", "error", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class JsBridge {
        private final Function3<Integer, Integer, String, Unit> onResult;

        /* JADX WARN: Multi-variable type inference failed */
        public JsBridge(Function3<? super Integer, ? super Integer, ? super String, Unit> onResult) {
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            this.onResult = onResult;
        }

        @JavascriptInterface
        public final void onRendered(int width, int height, String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.onResult.invoke(Integer.valueOf(width), Integer.valueOf(height), error);
        }
    }
}
