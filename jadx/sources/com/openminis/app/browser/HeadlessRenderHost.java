package com.openminis.app.browser;

import android.app.Presentation;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.verify.Verifier;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: HeadlessRenderHost.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010/J(\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010/J\u0016\u00101\u001a\u0002022\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u00103J\"\u00104\u001a\u0004\u0018\u00010\u001a2\u0006\u00105\u001a\u0002062\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002J\u0012\u00107\u001a\u0004\u0018\u00010\u001a2\u0006\u00108\u001a\u00020\u0005H\u0002J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0005H\u0002J \u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/openminis/app/browser/HeadlessRenderHost;", "", "<init>", "()V", "TAG", "", "IDLE_RELEASE_MS", "", "MAX_EDGE_PX", "", "VISUAL_STATE_TIMEOUT_MS", "SETTLE_TIMEOUT_MS", "QUIET_MS", "MIN_FRAMES", "MAX_HOST_FAILURES", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "main", "Landroid/os/Handler;", "reader", "Landroid/media/ImageReader;", "display", "Landroid/hardware/display/VirtualDisplay;", "presentation", "Landroid/app/Presentation;", "container", "Landroid/widget/FrameLayout;", "hostW", "hostH", Pack200.Packer.LATEST, "Landroid/media/Image;", "frameCount", "lastFrameAt", "hostFailures", "visualStateRequest", "value", UiStates.DISABLED, "getDisabled", "()Ljava/lang/String;", "releaseTask", "Ljava/lang/Runnable;", "capture", "Landroid/graphics/Bitmap;", "webView", "Landroid/webkit/WebView;", "w", "h", "(Landroid/webkit/WebView;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureOnMain", "awaitVisualState", "", "(Landroid/webkit/WebView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureHost", "context", "Landroid/content/Context;", "fail", HelperHandoff.KEY_REASON, "release", "", "why", "toBitmap", Verifier.IMAGE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeadlessRenderHost {
    public static final long IDLE_RELEASE_MS = 15000;
    public static final int MAX_EDGE_PX = 4096;
    private static final int MAX_HOST_FAILURES = 3;
    private static final int MIN_FRAMES = 2;
    private static final long QUIET_MS = 150;
    private static final long SETTLE_TIMEOUT_MS = 700;
    private static final String TAG = "HeadlessRenderHost";
    private static final long VISUAL_STATE_TIMEOUT_MS = 1500;
    private static FrameLayout container;
    private static volatile String disabled;
    private static VirtualDisplay display;
    private static long frameCount;
    private static int hostFailures;
    private static int hostH;
    private static int hostW;
    private static long lastFrameAt;
    private static Image latest;
    private static Presentation presentation;
    private static ImageReader reader;
    private static long visualStateRequest;
    public static final HeadlessRenderHost INSTANCE = new HeadlessRenderHost();
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final Runnable releaseTask = new Runnable() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            HeadlessRenderHost.releaseTask$lambda$0();
        }
    };
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.browser.HeadlessRenderHost$awaitVisualState$1, reason: invalid class name */
    /* JADX INFO: compiled from: HeadlessRenderHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.HeadlessRenderHost", f = "HeadlessRenderHost.kt", i = {}, l = {231}, m = "awaitVisualState", n = {}, s = {})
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
            return HeadlessRenderHost.this.awaitVisualState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.HeadlessRenderHost$capture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessRenderHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.HeadlessRenderHost", f = "HeadlessRenderHost.kt", i = {0, 0, 0, 0, 1}, l = {346, 127}, m = "capture", n = {"webView", "$this$withLock_u24default$iv", "w", "h", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0"})
    static final class C14751 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14751(Continuation<? super C14751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeadlessRenderHost.this.capture(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.HeadlessRenderHost$captureOnMain$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeadlessRenderHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.HeadlessRenderHost", f = "HeadlessRenderHost.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {158, 162, 190}, m = "captureOnMain", n = {"this", "webView", "mainBlockMs", "scrollbars", "host", "w", "h", "t0", "tHost", "this", "webView", "mainBlockMs", "scrollbars", "host", "w", "h", "t0", "tHost", "ready", "tReady", RootControl.KEY_START, "webView", "mainBlockMs", Verifier.IMAGE, "scrollbars", "w", "h", "t0", "tHost", "ready", "tReady", RootControl.KEY_START, "settled", "tFrame"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "J$1", "Z$0", "J$2", "J$3", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "J$1", "Z$0", "J$2", "J$3", "Z$1", "J$4"})
    static final class C14761 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        long J$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C14761(Continuation<? super C14761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeadlessRenderHost.this.captureOnMain(null, 0, 0, this);
        }
    }

    private HeadlessRenderHost() {
    }

    public final String getDisabled() {
        return disabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseTask$lambda$0() {
        INSTANCE.release("idle");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object capture(WebView webView, int w, int h, Continuation<? super Bitmap> continuation) throws Throwable {
        C14751 c14751;
        WebView webView2;
        Object owner$iv;
        int w2;
        Mutex $this$withLock_u24default$iv;
        int w3;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv2;
        Object objWithContext;
        if (continuation instanceof C14751) {
            c14751 = (C14751) continuation;
            if ((c14751.label & Integer.MIN_VALUE) != 0) {
                c14751.label -= Integer.MIN_VALUE;
            } else {
                c14751 = new C14751(continuation);
            }
        } else {
            c14751 = new C14751(continuation);
        }
        Object $result = c14751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14751.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                webView2 = webView;
                if (disabled != null) {
                    return null;
                }
                Mutex $this$withLock_u24default$iv3 = mutex;
                owner$iv = null;
                c14751.L$0 = webView2;
                c14751.L$1 = $this$withLock_u24default$iv3;
                c14751.I$0 = w;
                c14751.I$1 = h;
                c14751.label = 1;
                if ($this$withLock_u24default$iv3.lock(null, c14751) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                w2 = h;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                w3 = w;
                try {
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    HeadlessRenderHost$capture$2$1 headlessRenderHost$capture$2$1 = new HeadlessRenderHost$capture$2$1(webView2, w3, w2, null);
                    c14751.L$0 = $this$withLock_u24default$iv;
                    c14751.L$1 = null;
                    c14751.label = 2;
                    objWithContext = BuildersKt.withContext(main2, headlessRenderHost$capture$2$1, c14751);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    try {
                        Bitmap bitmap = (Bitmap) objWithContext;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        return bitmap;
                    } catch (Throwable th) {
                        th = th;
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                w2 = c14751.I$1;
                w3 = c14751.I$0;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c14751.L$1;
                webView2 = (WebView) c14751.L$0;
                ResultKt.throwOnFailure($result);
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                HeadlessRenderHost$capture$2$1 headlessRenderHost$capture$2$2 = new HeadlessRenderHost$capture$2$1(webView2, w3, w2, null);
                c14751.L$0 = $this$withLock_u24default$iv;
                c14751.L$1 = null;
                c14751.label = 2;
                objWithContext = BuildersKt.withContext(main3, headlessRenderHost$capture$2$2, c14751);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                Bitmap bitmap2 = (Bitmap) objWithContext;
                $this$withLock_u24default$iv2.unlock(owner$iv);
                return bitmap2;
            case 2:
                $this$withLock_u24default$iv2 = (Mutex) c14751.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    objWithContext = $result;
                    Bitmap bitmap3 = (Bitmap) objWithContext;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    return bitmap3;
                } catch (Throwable th3) {
                    th = th3;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:115:0x030c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0313 A[Catch: all -> 0x04e2, Exception -> 0x04e9, TRY_LEAVE, TryCatch #33 {Exception -> 0x04e9, all -> 0x04e2, blocks: (B:113:0x0308, B:116:0x0313), top: B:298:0x0308 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0376  */
    /* JADX WARN: Code duplicated, block: B:128:0x039a  */
    /* JADX WARN: Code duplicated, block: B:129:0x039d  */
    /* JADX WARN: Code duplicated, block: B:134:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x0438  */
    /* JADX WARN: Code duplicated, block: B:144:0x0443  */
    /* JADX WARN: Code duplicated, block: B:146:0x045a  */
    /* JADX WARN: Code duplicated, block: B:147:0x045d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0463  */
    /* JADX WARN: Code duplicated, block: B:151:0x0466  */
    /* JADX WARN: Code duplicated, block: B:155:0x0470  */
    /* JADX WARN: Code duplicated, block: B:187:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:189:0x0500  */
    /* JADX WARN: Code duplicated, block: B:190:0x0503  */
    /* JADX WARN: Code duplicated, block: B:194:0x0535  */
    /* JADX WARN: Code duplicated, block: B:196:0x054c  */
    /* JADX WARN: Code duplicated, block: B:197:0x054f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0555  */
    /* JADX WARN: Code duplicated, block: B:201:0x0558  */
    /* JADX WARN: Code duplicated, block: B:205:0x0562  */
    /* JADX WARN: Code duplicated, block: B:243:0x0634  */
    /* JADX WARN: Code duplicated, block: B:246:0x063d  */
    /* JADX WARN: Code duplicated, block: B:248:0x0654  */
    /* JADX WARN: Code duplicated, block: B:249:0x0657  */
    /* JADX WARN: Code duplicated, block: B:252:0x065d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0660  */
    /* JADX WARN: Code duplicated, block: B:257:0x066a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0684  */
    /* JADX WARN: Code duplicated, block: B:267:0x068d  */
    /* JADX WARN: Code duplicated, block: B:269:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:270:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:273:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:274:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:278:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:298:0x0308 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0256 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0257  */
    /* JADX WARN: Code duplicated, block: B:78:0x0279  */
    /* JADX WARN: Code duplicated, block: B:79:0x027c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x028b  */
    /* JADX WARN: Code duplicated, block: B:87:0x029a  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:94:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:99:0x02cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0103: MOVE (r2 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('scrollbars' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:22:0x00ff */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0111: MOVE (r2 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('scrollbars' kotlin.jvm.internal.Ref$ObjectRef)]), block:B:24:0x010c */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0105: MOVE (r1 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY] A[D('webView' android.webkit.WebView)]), block:B:22:0x00ff */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0113: MOVE (r1 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY] A[D('webView' android.webkit.WebView)]), block:B:24:0x010c */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final Object captureOnMain(WebView webView, int i, int i2, Continuation<? super Bitmap> continuation) throws Throwable {
        C14761 c14761;
        Ref.ObjectRef scrollbars;
        Ref.ObjectRef scrollbars2;
        WebView webView2;
        final WebView webView3;
        boolean z;
        String str;
        Ref.ObjectRef scrollbars3;
        WebView webView4;
        Image image;
        Pair pair;
        FrameLayout host;
        boolean v;
        boolean hz;
        boolean z2;
        boolean z3;
        Pair pair2;
        FrameLayout host2;
        boolean v2;
        boolean hz2;
        boolean z4;
        boolean z5;
        HeadlessRenderHost headlessRenderHost;
        final int w;
        final WebView webView5;
        final int h;
        Ref.LongRef mainBlockMs;
        final FrameLayout host3;
        long start;
        long tHost;
        boolean ready;
        long tReady;
        String str2;
        long tHost2;
        long start2;
        HeadlessRenderHost headlessRenderHost2;
        Ref.ObjectRef scrollbars4;
        Object objWithTimeoutOrNull;
        WebView webView6;
        int h2;
        long t0;
        long tHost3;
        Image image2;
        long tReady2;
        boolean settled;
        boolean gotFrames;
        long tFrame;
        Image image3;
        long start3;
        int w2;
        long tReady3;
        boolean settled2;
        Object objWithContext;
        long start4;
        int h3;
        WebView webView7;
        boolean ready2;
        int i3;
        Image image4;
        long tFrame2;
        long t1;
        boolean z6;
        Pair pair3;
        FrameLayout host4;
        boolean v3;
        boolean hz3;
        boolean z7;
        boolean z8;
        String str3;
        Pair pair4;
        WebView webView8;
        FrameLayout host5;
        boolean v4;
        boolean hz4;
        boolean z9;
        boolean z10;
        boolean ready3;
        boolean z11;
        Pair pair5;
        FrameLayout host6;
        boolean v5;
        boolean hz5;
        boolean z12;
        boolean z13;
        if (continuation instanceof C14761) {
            c14761 = (C14761) continuation;
            if ((c14761.label & Integer.MIN_VALUE) != 0) {
                c14761.label -= Integer.MIN_VALUE;
            } else {
                c14761 = new C14761(continuation);
            }
        } else {
            c14761 = new C14761(continuation);
        }
        C14761 c14762 = c14761;
        Object $result = c14762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c14762.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    headlessRenderHost = this;
                    w = i;
                    webView5 = webView;
                    h = i2;
                    if (webView5.getParent() == null && !webView5.isAttachedToWindow()) {
                        if (w <= 0 || h <= 0 || w > 4096) {
                            return null;
                        }
                        if (h > 4096) {
                            return null;
                        }
                        main.removeCallbacks(releaseTask);
                        long t2 = SystemClock.elapsedRealtime();
                        Ref.LongRef mainBlockMs2 = new Ref.LongRef();
                        image = null;
                        final Ref.ObjectRef scrollbars5 = new Ref.ObjectRef();
                        try {
                            final FrameLayout host7 = (FrameLayout) captureOnMain$onMain(mainBlockMs2, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HeadlessRenderHost.captureOnMain$lambda$2(webView5, w, h);
                                }
                            });
                            if (host7 == null) {
                                Pair pair6 = (Pair) scrollbars5.element;
                                if (pair6 != null) {
                                    boolean v6 = ((Boolean) pair6.component1()).booleanValue();
                                    boolean hz6 = ((Boolean) pair6.component2()).booleanValue();
                                    boolean v7 = v6;
                                    webView5.setVerticalScrollBarEnabled(v7);
                                    webView5.setHorizontalScrollBarEnabled(hz6);
                                }
                                FrameLayout host8 = container;
                                if (host8 != null && webView5.getParent() == host8) {
                                    host8.removeView(webView5);
                                }
                                main.postDelayed(releaseTask, 15000L);
                                return null;
                            }
                            long tHost4 = SystemClock.elapsedRealtime();
                            try {
                                captureOnMain$onMain(mainBlockMs2, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HeadlessRenderHost.captureOnMain$lambda$3(scrollbars5, webView5, host7, w, h);
                                    }
                                });
                                c14762.L$0 = headlessRenderHost;
                                c14762.L$1 = webView5;
                                c14762.L$2 = mainBlockMs2;
                                c14762.L$3 = scrollbars5;
                                c14762.L$4 = host7;
                                c14762.I$0 = w;
                                c14762.I$1 = h;
                                c14762.J$0 = t2;
                                c14762.J$1 = tHost4;
                                try {
                                    c14762.label = 1;
                                    Object objAwaitVisualState = headlessRenderHost.awaitVisualState(webView5, c14762);
                                    if (objAwaitVisualState == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mainBlockMs = mainBlockMs2;
                                    host3 = host7;
                                    scrollbars2 = scrollbars5;
                                    $result = objAwaitVisualState;
                                    start = tHost4;
                                    tHost = t2;
                                    try {
                                        try {
                                            ready = ((Boolean) $result).booleanValue();
                                            tReady = SystemClock.elapsedRealtime();
                                            long start5 = frameCount;
                                            captureOnMain$onMain(mainBlockMs, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda4
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return HeadlessRenderHost.captureOnMain$lambda$4(webView5);
                                                }
                                            });
                                            str2 = TAG;
                                            tHost2 = start;
                                            start2 = start5;
                                            try {
                                                HeadlessRenderHost$captureOnMain$settled$1 headlessRenderHost$captureOnMain$settled$1 = new HeadlessRenderHost$captureOnMain$settled$1(start2, null);
                                                c14762.L$0 = headlessRenderHost;
                                                c14762.L$1 = webView5;
                                                c14762.L$2 = mainBlockMs;
                                                c14762.L$3 = scrollbars2;
                                                c14762.L$4 = host3;
                                                c14762.I$0 = w;
                                                c14762.I$1 = h;
                                                c14762.J$0 = tHost;
                                                headlessRenderHost2 = headlessRenderHost;
                                                scrollbars4 = scrollbars2;
                                                try {
                                                    c14762.J$1 = tHost2;
                                                    c14762.Z$0 = ready;
                                                    c14762.J$2 = tReady;
                                                    c14762.J$3 = start2;
                                                    c14762.label = 2;
                                                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(700L, headlessRenderHost$captureOnMain$settled$1, c14762);
                                                    if (objWithTimeoutOrNull == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    webView6 = webView5;
                                                    h2 = h;
                                                    scrollbars2 = scrollbars4;
                                                    t0 = tHost;
                                                    tHost3 = tHost2;
                                                    image2 = image;
                                                    tReady2 = tReady;
                                                    z = true;
                                                    try {
                                                        settled = Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true));
                                                        if (frameCount >= start2 + 1) {
                                                            gotFrames = true;
                                                        } else {
                                                            gotFrames = false;
                                                        }
                                                        tFrame = SystemClock.elapsedRealtime();
                                                        if (webView6.getParent() != host3) {
                                                            str3 = str2;
                                                            try {
                                                                Log.w(str3, "WebView left the host during capture; falling back");
                                                                pair4 = (Pair) scrollbars2.element;
                                                                if (pair4 != null) {
                                                                    v4 = ((Boolean) pair4.component1()).booleanValue();
                                                                    hz4 = ((Boolean) pair4.component2()).booleanValue();
                                                                    if (v4) {
                                                                        z9 = true;
                                                                    } else {
                                                                        z9 = false;
                                                                    }
                                                                    webView8 = webView6;
                                                                    webView8.setVerticalScrollBarEnabled(z9);
                                                                    if (hz4) {
                                                                        z10 = true;
                                                                    } else {
                                                                        z10 = false;
                                                                    }
                                                                    webView8.setHorizontalScrollBarEnabled(z10);
                                                                } else {
                                                                    webView8 = webView6;
                                                                }
                                                                host5 = container;
                                                                if (host5 != null && webView8.getParent() == host5) {
                                                                    host5.removeView(webView8);
                                                                }
                                                                main.postDelayed(releaseTask, 15000L);
                                                                return null;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                webView3 = webView6;
                                                                str = str3;
                                                                image = image2;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                webView3 = webView6;
                                                                image = image2;
                                                            }
                                                        } else {
                                                            str = str2;
                                                            webView3 = webView6;
                                                            if (gotFrames) {
                                                                try {
                                                                    if (latest != null) {
                                                                        image3 = latest;
                                                                        try {
                                                                            latest = null;
                                                                            captureOnMain$onMain(mainBlockMs, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda5
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public final Object invoke() {
                                                                                    return HeadlessRenderHost.captureOnMain$lambda$5(host3, webView3);
                                                                                }
                                                                            });
                                                                            Intrinsics.checkNotNull(image3);
                                                                            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                                                                            start3 = start2;
                                                                            HeadlessRenderHost$captureOnMain$bitmap$1 headlessRenderHost$captureOnMain$bitmap$1 = new HeadlessRenderHost$captureOnMain$bitmap$1(image3, w, h2, null);
                                                                            c14762.L$0 = webView3;
                                                                            c14762.L$1 = mainBlockMs;
                                                                            c14762.L$2 = image3;
                                                                            c14762.L$3 = scrollbars2;
                                                                            c14762.L$4 = null;
                                                                            c14762.I$0 = w;
                                                                            c14762.I$1 = h2;
                                                                            c14762.J$0 = t0;
                                                                            c14762.J$1 = tHost3;
                                                                            c14762.Z$0 = ready;
                                                                            long tReady4 = tReady2;
                                                                            c14762.J$2 = tReady4;
                                                                            w2 = w;
                                                                            tReady3 = tReady4;
                                                                            c14762.J$3 = start3;
                                                                            c14762.Z$1 = settled;
                                                                            settled2 = settled;
                                                                            try {
                                                                                c14762.J$4 = tFrame;
                                                                                c14762.label = 3;
                                                                                objWithContext = BuildersKt.withContext(coroutineDispatcher, headlessRenderHost$captureOnMain$bitmap$1, c14762);
                                                                                if (objWithContext == coroutine_suspended) {
                                                                                    return coroutine_suspended;
                                                                                }
                                                                                start4 = start3;
                                                                                h3 = h2;
                                                                                webView7 = webView3;
                                                                                ready2 = ready;
                                                                                i3 = w2;
                                                                                image4 = image3;
                                                                                tFrame2 = t0;
                                                                                t1 = tFrame;
                                                                                try {
                                                                                    Bitmap bitmap = (Bitmap) objWithContext;
                                                                                    scrollbars2 = scrollbars2;
                                                                                    long jElapsedRealtime = SystemClock.elapsedRealtime() - tFrame2;
                                                                                    long j = tHost3 - tFrame2;
                                                                                    long t3 = tReady3 - tHost3;
                                                                                    if (ready2) {
                                                                                        ready3 = z;
                                                                                    } else {
                                                                                        ready3 = false;
                                                                                    }
                                                                                    long j2 = t1 - tReady3;
                                                                                    try {
                                                                                        long tFrame3 = frameCount - start4;
                                                                                        if (settled2) {
                                                                                            z11 = z;
                                                                                        } else {
                                                                                            z11 = false;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                str = str;
                                                                                                try {
                                                                                                    Log.i(str, "gpu capture " + i3 + "x" + h3 + " total=" + jElapsedRealtime + "ms host=" + j + "ms ready=" + t3 + "ms(" + ready3 + ") frame=" + j2 + "ms(frames=" + tFrame3 + " settled=" + z11 + ") mainBlock=" + mainBlockMs.element + "ms");
                                                                                                    if (image4 != null) {
                                                                                                        image4.close();
                                                                                                    }
                                                                                                    pair5 = (Pair) scrollbars2.element;
                                                                                                    if (pair5 != null) {
                                                                                                        v5 = ((Boolean) pair5.component1()).booleanValue();
                                                                                                        hz5 = ((Boolean) pair5.component2()).booleanValue();
                                                                                                        if (v5) {
                                                                                                            z12 = z;
                                                                                                        } else {
                                                                                                            z12 = false;
                                                                                                        }
                                                                                                        webView7.setVerticalScrollBarEnabled(z12);
                                                                                                        if (hz5) {
                                                                                                            z13 = z;
                                                                                                        } else {
                                                                                                            z13 = false;
                                                                                                        }
                                                                                                        webView7.setHorizontalScrollBarEnabled(z13);
                                                                                                    }
                                                                                                    host6 = container;
                                                                                                    if (host6 != null && webView7.getParent() == host6) {
                                                                                                        host6.removeView(webView7);
                                                                                                    }
                                                                                                    main.postDelayed(releaseTask, 15000L);
                                                                                                    return bitmap;
                                                                                                } catch (Exception e2) {
                                                                                                    e = e2;
                                                                                                    image = image4;
                                                                                                    webView3 = webView7;
                                                                                                    Log.w(str, "gpu capture failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                                                                                    if (image != null) {
                                                                                                        image.close();
                                                                                                    }
                                                                                                    pair2 = (Pair) scrollbars2.element;
                                                                                                    if (pair2 != null) {
                                                                                                        v2 = ((Boolean) pair2.component1()).booleanValue();
                                                                                                        hz2 = ((Boolean) pair2.component2()).booleanValue();
                                                                                                        if (v2) {
                                                                                                            z4 = z;
                                                                                                        } else {
                                                                                                            z4 = false;
                                                                                                        }
                                                                                                        webView3.setVerticalScrollBarEnabled(z4);
                                                                                                        if (hz2) {
                                                                                                            z5 = z;
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                        }
                                                                                                        webView3.setHorizontalScrollBarEnabled(z5);
                                                                                                    }
                                                                                                    host2 = container;
                                                                                                    if (host2 != null) {
                                                                                                        host2.removeView(webView3);
                                                                                                    }
                                                                                                    main.postDelayed(releaseTask, 15000L);
                                                                                                    return null;
                                                                                                }
                                                                                            } catch (Throwable th2) {
                                                                                                th = th2;
                                                                                                scrollbars2 = scrollbars2;
                                                                                                image = image4;
                                                                                                webView3 = webView7;
                                                                                            }
                                                                                        } catch (Exception e3) {
                                                                                            e = e3;
                                                                                            str = str;
                                                                                        }
                                                                                    } catch (Exception e4) {
                                                                                        e = e4;
                                                                                        scrollbars2 = scrollbars2;
                                                                                        str = str;
                                                                                        image = image4;
                                                                                        webView3 = webView7;
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        scrollbars2 = scrollbars2;
                                                                                        image = image4;
                                                                                        webView3 = webView7;
                                                                                    }
                                                                                } catch (Exception e5) {
                                                                                    e = e5;
                                                                                    str = str;
                                                                                    image = image4;
                                                                                    webView3 = webView7;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    image = image4;
                                                                                    webView3 = webView7;
                                                                                }
                                                                            } catch (Exception e6) {
                                                                                e = e6;
                                                                                str = str;
                                                                                image = image3;
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                image = image3;
                                                                            }
                                                                        } catch (Exception e7) {
                                                                            e = e7;
                                                                            str = str;
                                                                            image = image3;
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            image = image3;
                                                                        }
                                                                    }
                                                                } catch (Exception e8) {
                                                                    e = e8;
                                                                    str = str;
                                                                    image = image2;
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    image = image2;
                                                                }
                                                            }
                                                            if (ready) {
                                                                z6 = true;
                                                            } else {
                                                                z6 = false;
                                                            }
                                                            try {
                                                                Log.w(str, "No composited frame (ready=" + z6 + " frames=" + (frameCount - start2) + "); falling back");
                                                                pair3 = (Pair) scrollbars2.element;
                                                                if (pair3 != null) {
                                                                    v3 = ((Boolean) pair3.component1()).booleanValue();
                                                                    hz3 = ((Boolean) pair3.component2()).booleanValue();
                                                                    if (v3) {
                                                                        z7 = true;
                                                                    } else {
                                                                        z7 = false;
                                                                    }
                                                                    webView3.setVerticalScrollBarEnabled(z7);
                                                                    if (hz3) {
                                                                        z8 = true;
                                                                    } else {
                                                                        z8 = false;
                                                                    }
                                                                    webView3.setHorizontalScrollBarEnabled(z8);
                                                                }
                                                                host4 = container;
                                                                if (host4 != null && webView3.getParent() == host4) {
                                                                    host4.removeView(webView3);
                                                                }
                                                                main.postDelayed(releaseTask, 15000L);
                                                                return null;
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                image = image2;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                image = image2;
                                                            }
                                                        }
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        webView3 = webView6;
                                                        str = str2;
                                                        image = image2;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        webView3 = webView6;
                                                        image = image2;
                                                    }
                                                    if (image != null) {
                                                        image.close();
                                                    }
                                                    pair = (Pair) scrollbars2.element;
                                                    if (pair != null) {
                                                        v = ((Boolean) pair.component1()).booleanValue();
                                                        hz = ((Boolean) pair.component2()).booleanValue();
                                                        if (v) {
                                                            z2 = z;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        webView3.setVerticalScrollBarEnabled(z2);
                                                        if (hz) {
                                                            z3 = z;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        webView3.setHorizontalScrollBarEnabled(z3);
                                                    }
                                                    host = container;
                                                    if (host != null && webView3.getParent() == host) {
                                                        host.removeView(webView3);
                                                    }
                                                    main.postDelayed(releaseTask, 15000L);
                                                    throw th;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    str = str2;
                                                    z = true;
                                                    webView3 = webView5;
                                                    scrollbars2 = scrollbars4;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    z = true;
                                                    webView3 = webView5;
                                                    scrollbars2 = scrollbars4;
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                str = str2;
                                                z = true;
                                                webView3 = webView5;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            z = true;
                                            webView3 = webView5;
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        str = TAG;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    str = TAG;
                                    z = true;
                                    scrollbars2 = scrollbars5;
                                    webView3 = webView5;
                                } catch (Throwable th12) {
                                    th = th12;
                                    z = true;
                                    scrollbars2 = scrollbars5;
                                    webView3 = webView5;
                                }
                            } catch (Exception e15) {
                                e = e15;
                                str = TAG;
                                z = true;
                                scrollbars2 = scrollbars5;
                                webView3 = webView5;
                            } catch (Throwable th13) {
                                th = th13;
                                z = true;
                                scrollbars2 = scrollbars5;
                                webView3 = webView5;
                            }
                        } catch (Exception e16) {
                            e = e16;
                            str = TAG;
                            z = true;
                            scrollbars2 = scrollbars5;
                            webView3 = webView5;
                        } catch (Throwable th14) {
                            th = th14;
                            z = true;
                            scrollbars2 = scrollbars5;
                            webView3 = webView5;
                        }
                        try {
                            Log.w(str, "gpu capture failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                            if (image != null) {
                                image.close();
                            }
                            pair2 = (Pair) scrollbars2.element;
                            if (pair2 != null) {
                                v2 = ((Boolean) pair2.component1()).booleanValue();
                                hz2 = ((Boolean) pair2.component2()).booleanValue();
                                if (v2) {
                                    z4 = z;
                                } else {
                                    z4 = false;
                                }
                                webView3.setVerticalScrollBarEnabled(z4);
                                if (hz2) {
                                    z5 = z;
                                } else {
                                    z5 = false;
                                }
                                webView3.setHorizontalScrollBarEnabled(z5);
                            }
                            host2 = container;
                            if (host2 != null && webView3.getParent() == host2) {
                                host2.removeView(webView3);
                            }
                            main.postDelayed(releaseTask, 15000L);
                            return null;
                        } catch (Throwable th15) {
                            th = th15;
                        }
                    }
                    return null;
                case 1:
                    start = c14762.J$1;
                    tHost = c14762.J$0;
                    int h4 = c14762.I$1;
                    w = c14762.I$0;
                    host3 = (FrameLayout) c14762.L$4;
                    Ref.ObjectRef scrollbars6 = (Ref.ObjectRef) c14762.L$3;
                    image = null;
                    mainBlockMs = (Ref.LongRef) c14762.L$2;
                    WebView webView9 = (WebView) c14762.L$1;
                    HeadlessRenderHost headlessRenderHost3 = (HeadlessRenderHost) c14762.L$0;
                    ResultKt.throwOnFailure($result);
                    h = h4;
                    headlessRenderHost = headlessRenderHost3;
                    scrollbars2 = scrollbars6;
                    webView5 = webView9;
                    ready = ((Boolean) $result).booleanValue();
                    tReady = SystemClock.elapsedRealtime();
                    long start6 = frameCount;
                    captureOnMain$onMain(mainBlockMs, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HeadlessRenderHost.captureOnMain$lambda$4(webView5);
                        }
                    });
                    str2 = TAG;
                    tHost2 = start;
                    start2 = start6;
                    HeadlessRenderHost$captureOnMain$settled$1 headlessRenderHost$captureOnMain$settled$2 = new HeadlessRenderHost$captureOnMain$settled$1(start2, null);
                    c14762.L$0 = headlessRenderHost;
                    c14762.L$1 = webView5;
                    c14762.L$2 = mainBlockMs;
                    c14762.L$3 = scrollbars2;
                    c14762.L$4 = host3;
                    c14762.I$0 = w;
                    c14762.I$1 = h;
                    c14762.J$0 = tHost;
                    headlessRenderHost2 = headlessRenderHost;
                    scrollbars4 = scrollbars2;
                    c14762.J$1 = tHost2;
                    c14762.Z$0 = ready;
                    c14762.J$2 = tReady;
                    c14762.J$3 = start2;
                    c14762.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(700L, headlessRenderHost$captureOnMain$settled$2, c14762);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    webView6 = webView5;
                    h2 = h;
                    scrollbars2 = scrollbars4;
                    t0 = tHost;
                    tHost3 = tHost2;
                    image2 = image;
                    tReady2 = tReady;
                    z = true;
                    settled = Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true));
                    if (frameCount >= start2 + 1) {
                        gotFrames = true;
                    } else {
                        gotFrames = false;
                    }
                    tFrame = SystemClock.elapsedRealtime();
                    if (webView6.getParent() != host3) {
                        str3 = str2;
                        Log.w(str3, "WebView left the host during capture; falling back");
                        pair4 = (Pair) scrollbars2.element;
                        if (pair4 != null) {
                            v4 = ((Boolean) pair4.component1()).booleanValue();
                            hz4 = ((Boolean) pair4.component2()).booleanValue();
                            if (v4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            webView8 = webView6;
                            webView8.setVerticalScrollBarEnabled(z9);
                            if (hz4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            webView8.setHorizontalScrollBarEnabled(z10);
                        } else {
                            webView8 = webView6;
                        }
                        host5 = container;
                        if (host5 != null) {
                            host5.removeView(webView8);
                        }
                        main.postDelayed(releaseTask, 15000L);
                        return null;
                    }
                    str = str2;
                    webView3 = webView6;
                    if (gotFrames) {
                        if (latest != null) {
                            image3 = latest;
                            latest = null;
                            captureOnMain$onMain(mainBlockMs, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HeadlessRenderHost.captureOnMain$lambda$5(host3, webView3);
                                }
                            });
                            Intrinsics.checkNotNull(image3);
                            CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
                            start3 = start2;
                            HeadlessRenderHost$captureOnMain$bitmap$1 headlessRenderHost$captureOnMain$bitmap$2 = new HeadlessRenderHost$captureOnMain$bitmap$1(image3, w, h2, null);
                            c14762.L$0 = webView3;
                            c14762.L$1 = mainBlockMs;
                            c14762.L$2 = image3;
                            c14762.L$3 = scrollbars2;
                            c14762.L$4 = null;
                            c14762.I$0 = w;
                            c14762.I$1 = h2;
                            c14762.J$0 = t0;
                            c14762.J$1 = tHost3;
                            c14762.Z$0 = ready;
                            long tReady5 = tReady2;
                            c14762.J$2 = tReady5;
                            w2 = w;
                            tReady3 = tReady5;
                            c14762.J$3 = start3;
                            c14762.Z$1 = settled;
                            settled2 = settled;
                            c14762.J$4 = tFrame;
                            c14762.label = 3;
                            objWithContext = BuildersKt.withContext(coroutineDispatcher2, headlessRenderHost$captureOnMain$bitmap$2, c14762);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            start4 = start3;
                            h3 = h2;
                            webView7 = webView3;
                            ready2 = ready;
                            i3 = w2;
                            image4 = image3;
                            tFrame2 = t0;
                            t1 = tFrame;
                            Bitmap bitmap2 = (Bitmap) objWithContext;
                            scrollbars2 = scrollbars2;
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - tFrame2;
                            long j3 = tHost3 - tFrame2;
                            long t4 = tReady3 - tHost3;
                            if (ready2) {
                                ready3 = z;
                            } else {
                                ready3 = false;
                            }
                            long j4 = t1 - tReady3;
                            long tFrame4 = frameCount - start4;
                            if (settled2) {
                                z11 = z;
                            } else {
                                z11 = false;
                            }
                            str = str;
                            Log.i(str, "gpu capture " + i3 + "x" + h3 + " total=" + jElapsedRealtime2 + "ms host=" + j3 + "ms ready=" + t4 + "ms(" + ready3 + ") frame=" + j4 + "ms(frames=" + tFrame4 + " settled=" + z11 + ") mainBlock=" + mainBlockMs.element + "ms");
                            if (image4 != null) {
                                image4.close();
                            }
                            pair5 = (Pair) scrollbars2.element;
                            if (pair5 != null) {
                                v5 = ((Boolean) pair5.component1()).booleanValue();
                                hz5 = ((Boolean) pair5.component2()).booleanValue();
                                if (v5) {
                                    z12 = z;
                                } else {
                                    z12 = false;
                                }
                                webView7.setVerticalScrollBarEnabled(z12);
                                if (hz5) {
                                    z13 = z;
                                } else {
                                    z13 = false;
                                }
                                webView7.setHorizontalScrollBarEnabled(z13);
                            }
                            host6 = container;
                            if (host6 != null) {
                                host6.removeView(webView7);
                            }
                            main.postDelayed(releaseTask, 15000L);
                            return bitmap2;
                        }
                        Log.w(str, "gpu capture failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        if (image != null) {
                            image.close();
                        }
                        pair2 = (Pair) scrollbars2.element;
                        if (pair2 != null) {
                            v2 = ((Boolean) pair2.component1()).booleanValue();
                            hz2 = ((Boolean) pair2.component2()).booleanValue();
                            if (v2) {
                                z4 = z;
                            } else {
                                z4 = false;
                            }
                            webView3.setVerticalScrollBarEnabled(z4);
                            if (hz2) {
                                z5 = z;
                            } else {
                                z5 = false;
                            }
                            webView3.setHorizontalScrollBarEnabled(z5);
                        }
                        host2 = container;
                        if (host2 != null) {
                            host2.removeView(webView3);
                        }
                        main.postDelayed(releaseTask, 15000L);
                        return null;
                    }
                    if (ready) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Log.w(str, "No composited frame (ready=" + z6 + " frames=" + (frameCount - start2) + "); falling back");
                    pair3 = (Pair) scrollbars2.element;
                    if (pair3 != null) {
                        v3 = ((Boolean) pair3.component1()).booleanValue();
                        hz3 = ((Boolean) pair3.component2()).booleanValue();
                        if (v3) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        webView3.setVerticalScrollBarEnabled(z7);
                        if (hz3) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        webView3.setHorizontalScrollBarEnabled(z8);
                    }
                    host4 = container;
                    if (host4 != null) {
                        host4.removeView(webView3);
                    }
                    main.postDelayed(releaseTask, 15000L);
                    return null;
                    if (image != null) {
                        image.close();
                    }
                    pair = (Pair) scrollbars2.element;
                    if (pair != null) {
                        v = ((Boolean) pair.component1()).booleanValue();
                        hz = ((Boolean) pair.component2()).booleanValue();
                        if (v) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        webView3.setVerticalScrollBarEnabled(z2);
                        if (hz) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        webView3.setHorizontalScrollBarEnabled(z3);
                    }
                    host = container;
                    if (host != null) {
                        host.removeView(webView3);
                    }
                    main.postDelayed(releaseTask, 15000L);
                    throw th;
                case 2:
                    long t5 = c14762.J$3;
                    long tReady6 = c14762.J$2;
                    boolean ready4 = c14762.Z$0;
                    long tHost5 = c14762.J$1;
                    t0 = c14762.J$0;
                    h2 = c14762.I$1;
                    int w3 = c14762.I$0;
                    FrameLayout host9 = (FrameLayout) c14762.L$4;
                    Ref.ObjectRef scrollbars7 = (Ref.ObjectRef) c14762.L$3;
                    Ref.LongRef mainBlockMs3 = (Ref.LongRef) c14762.L$2;
                    WebView webView10 = (WebView) c14762.L$1;
                    HeadlessRenderHost headlessRenderHost4 = (HeadlessRenderHost) c14762.L$0;
                    ResultKt.throwOnFailure($result);
                    scrollbars2 = scrollbars7;
                    str2 = TAG;
                    start2 = t5;
                    headlessRenderHost2 = headlessRenderHost4;
                    objWithTimeoutOrNull = $result;
                    ready = ready4;
                    w = w3;
                    host3 = host9;
                    mainBlockMs = mainBlockMs3;
                    webView6 = webView10;
                    image2 = null;
                    tReady2 = tReady6;
                    tHost3 = tHost5;
                    z = true;
                    settled = Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true));
                    if (frameCount >= start2 + 1) {
                        gotFrames = true;
                    } else {
                        gotFrames = false;
                    }
                    tFrame = SystemClock.elapsedRealtime();
                    if (webView6.getParent() != host3) {
                        str3 = str2;
                        Log.w(str3, "WebView left the host during capture; falling back");
                        pair4 = (Pair) scrollbars2.element;
                        if (pair4 != null) {
                            v4 = ((Boolean) pair4.component1()).booleanValue();
                            hz4 = ((Boolean) pair4.component2()).booleanValue();
                            if (v4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            webView8 = webView6;
                            webView8.setVerticalScrollBarEnabled(z9);
                            if (hz4) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            webView8.setHorizontalScrollBarEnabled(z10);
                        } else {
                            webView8 = webView6;
                        }
                        host5 = container;
                        if (host5 != null) {
                            host5.removeView(webView8);
                        }
                        main.postDelayed(releaseTask, 15000L);
                        return null;
                    }
                    str = str2;
                    webView3 = webView6;
                    if (gotFrames) {
                        if (latest != null) {
                            image3 = latest;
                            latest = null;
                            captureOnMain$onMain(mainBlockMs, new Function0() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HeadlessRenderHost.captureOnMain$lambda$5(host3, webView3);
                                }
                            });
                            Intrinsics.checkNotNull(image3);
                            CoroutineDispatcher coroutineDispatcher3 = Dispatchers.getDefault();
                            start3 = start2;
                            HeadlessRenderHost$captureOnMain$bitmap$1 headlessRenderHost$captureOnMain$bitmap$3 = new HeadlessRenderHost$captureOnMain$bitmap$1(image3, w, h2, null);
                            c14762.L$0 = webView3;
                            c14762.L$1 = mainBlockMs;
                            c14762.L$2 = image3;
                            c14762.L$3 = scrollbars2;
                            c14762.L$4 = null;
                            c14762.I$0 = w;
                            c14762.I$1 = h2;
                            c14762.J$0 = t0;
                            c14762.J$1 = tHost3;
                            c14762.Z$0 = ready;
                            long tReady7 = tReady2;
                            c14762.J$2 = tReady7;
                            w2 = w;
                            tReady3 = tReady7;
                            c14762.J$3 = start3;
                            c14762.Z$1 = settled;
                            settled2 = settled;
                            c14762.J$4 = tFrame;
                            c14762.label = 3;
                            objWithContext = BuildersKt.withContext(coroutineDispatcher3, headlessRenderHost$captureOnMain$bitmap$3, c14762);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            start4 = start3;
                            h3 = h2;
                            webView7 = webView3;
                            ready2 = ready;
                            i3 = w2;
                            image4 = image3;
                            tFrame2 = t0;
                            t1 = tFrame;
                            Bitmap bitmap3 = (Bitmap) objWithContext;
                            scrollbars2 = scrollbars2;
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - tFrame2;
                            long j5 = tHost3 - tFrame2;
                            long t6 = tReady3 - tHost3;
                            if (ready2) {
                                ready3 = z;
                            } else {
                                ready3 = false;
                            }
                            long j6 = t1 - tReady3;
                            long tFrame5 = frameCount - start4;
                            if (settled2) {
                                z11 = z;
                            } else {
                                z11 = false;
                            }
                            str = str;
                            Log.i(str, "gpu capture " + i3 + "x" + h3 + " total=" + jElapsedRealtime3 + "ms host=" + j5 + "ms ready=" + t6 + "ms(" + ready3 + ") frame=" + j6 + "ms(frames=" + tFrame5 + " settled=" + z11 + ") mainBlock=" + mainBlockMs.element + "ms");
                            if (image4 != null) {
                                image4.close();
                            }
                            pair5 = (Pair) scrollbars2.element;
                            if (pair5 != null) {
                                v5 = ((Boolean) pair5.component1()).booleanValue();
                                hz5 = ((Boolean) pair5.component2()).booleanValue();
                                if (v5) {
                                    z12 = z;
                                } else {
                                    z12 = false;
                                }
                                webView7.setVerticalScrollBarEnabled(z12);
                                if (hz5) {
                                    z13 = z;
                                } else {
                                    z13 = false;
                                }
                                webView7.setHorizontalScrollBarEnabled(z13);
                            }
                            host6 = container;
                            if (host6 != null) {
                                host6.removeView(webView7);
                            }
                            main.postDelayed(releaseTask, 15000L);
                            return bitmap3;
                        }
                        Log.w(str, "gpu capture failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                        if (image != null) {
                            image.close();
                        }
                        pair2 = (Pair) scrollbars2.element;
                        if (pair2 != null) {
                            v2 = ((Boolean) pair2.component1()).booleanValue();
                            hz2 = ((Boolean) pair2.component2()).booleanValue();
                            if (v2) {
                                z4 = z;
                            } else {
                                z4 = false;
                            }
                            webView3.setVerticalScrollBarEnabled(z4);
                            if (hz2) {
                                z5 = z;
                            } else {
                                z5 = false;
                            }
                            webView3.setHorizontalScrollBarEnabled(z5);
                        }
                        host2 = container;
                        if (host2 != null) {
                            host2.removeView(webView3);
                        }
                        main.postDelayed(releaseTask, 15000L);
                        return null;
                    }
                    if (ready) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Log.w(str, "No composited frame (ready=" + z6 + " frames=" + (frameCount - start2) + "); falling back");
                    pair3 = (Pair) scrollbars2.element;
                    if (pair3 != null) {
                        v3 = ((Boolean) pair3.component1()).booleanValue();
                        hz3 = ((Boolean) pair3.component2()).booleanValue();
                        if (v3) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        webView3.setVerticalScrollBarEnabled(z7);
                        if (hz3) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        webView3.setHorizontalScrollBarEnabled(z8);
                    }
                    host4 = container;
                    if (host4 != null) {
                        host4.removeView(webView3);
                    }
                    main.postDelayed(releaseTask, 15000L);
                    return null;
                    if (image != null) {
                        image.close();
                    }
                    pair = (Pair) scrollbars2.element;
                    if (pair != null) {
                        v = ((Boolean) pair.component1()).booleanValue();
                        hz = ((Boolean) pair.component2()).booleanValue();
                        if (v) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        webView3.setVerticalScrollBarEnabled(z2);
                        if (hz) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        webView3.setHorizontalScrollBarEnabled(z3);
                    }
                    host = container;
                    if (host != null) {
                        host.removeView(webView3);
                    }
                    main.postDelayed(releaseTask, 15000L);
                    throw th;
                case 3:
                    long tFrame6 = c14762.J$4;
                    boolean settled3 = c14762.Z$1;
                    long start7 = c14762.J$3;
                    long tReady8 = c14762.J$2;
                    ready2 = c14762.Z$0;
                    tHost3 = c14762.J$1;
                    tFrame2 = c14762.J$0;
                    h3 = c14762.I$1;
                    int w4 = c14762.I$0;
                    Ref.ObjectRef scrollbars8 = (Ref.ObjectRef) c14762.L$3;
                    Image image5 = (Image) c14762.L$2;
                    Ref.LongRef mainBlockMs4 = (Ref.LongRef) c14762.L$1;
                    WebView webView11 = (WebView) c14762.L$0;
                    ResultKt.throwOnFailure($result);
                    settled2 = settled3;
                    objWithContext = $result;
                    str = TAG;
                    start4 = start7;
                    i3 = w4;
                    scrollbars2 = scrollbars8;
                    webView7 = webView11;
                    z = true;
                    t1 = tFrame6;
                    image4 = image5;
                    mainBlockMs = mainBlockMs4;
                    tReady3 = tReady8;
                    Bitmap bitmap4 = (Bitmap) objWithContext;
                    scrollbars2 = scrollbars2;
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime() - tFrame2;
                    long j7 = tHost3 - tFrame2;
                    long t7 = tReady3 - tHost3;
                    if (ready2) {
                        ready3 = z;
                    } else {
                        ready3 = false;
                    }
                    long j8 = t1 - tReady3;
                    long tFrame7 = frameCount - start4;
                    if (settled2) {
                        z11 = z;
                    } else {
                        z11 = false;
                    }
                    str = str;
                    Log.i(str, "gpu capture " + i3 + "x" + h3 + " total=" + jElapsedRealtime4 + "ms host=" + j7 + "ms ready=" + t7 + "ms(" + ready3 + ") frame=" + j8 + "ms(frames=" + tFrame7 + " settled=" + z11 + ") mainBlock=" + mainBlockMs.element + "ms");
                    if (image4 != null) {
                        image4.close();
                    }
                    pair5 = (Pair) scrollbars2.element;
                    if (pair5 != null) {
                        v5 = ((Boolean) pair5.component1()).booleanValue();
                        hz5 = ((Boolean) pair5.component2()).booleanValue();
                        if (v5) {
                            z12 = z;
                        } else {
                            z12 = false;
                        }
                        webView7.setVerticalScrollBarEnabled(z12);
                        if (hz5) {
                            z13 = z;
                        } else {
                            z13 = false;
                        }
                        webView7.setHorizontalScrollBarEnabled(z13);
                    }
                    host6 = container;
                    if (host6 != null) {
                        host6.removeView(webView7);
                    }
                    main.postDelayed(releaseTask, 15000L);
                    return bitmap4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e17) {
            e = e17;
            str = TAG;
            scrollbars2 = scrollbars3;
            webView3 = webView4;
            z = true;
        } catch (Throwable th16) {
            th = th16;
            scrollbars2 = scrollbars;
            webView3 = webView2;
            z = true;
        }
    }

    private static final <T> T captureOnMain$onMain(Ref.LongRef mainBlockMs, Function0<? extends T> function0) {
        long s = SystemClock.elapsedRealtime();
        try {
            return function0.invoke();
        } finally {
            mainBlockMs.element += SystemClock.elapsedRealtime() - s;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout captureOnMain$lambda$2(WebView $webView, int $w, int $h) {
        HeadlessRenderHost headlessRenderHost = INSTANCE;
        Context context = $webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return headlessRenderHost.ensureHost(context, $w, $h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Pair] */
    public static final Unit captureOnMain$lambda$3(Ref.ObjectRef $scrollbars, WebView $webView, FrameLayout $host, int $w, int $h) {
        $scrollbars.element = TuplesKt.to(Boolean.valueOf($webView.isVerticalScrollBarEnabled()), Boolean.valueOf($webView.isHorizontalScrollBarEnabled()));
        $webView.setVerticalScrollBarEnabled(false);
        $webView.setHorizontalScrollBarEnabled(false);
        $host.addView($webView, new FrameLayout.LayoutParams($w, $h));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit captureOnMain$lambda$4(WebView $webView) {
        $webView.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit captureOnMain$lambda$5(FrameLayout $host, WebView $webView) {
        $host.removeView($webView);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitVisualState(WebView webView, Continuation<? super Boolean> continuation) {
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
                final CompletableDeferred done = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                visualStateRequest++;
                final long id = visualStateRequest;
                webView.postVisualStateCallback(id, new WebView.VisualStateCallback() { // from class: com.openminis.app.browser.HeadlessRenderHost.awaitVisualState.2
                    @Override // android.webkit.WebView.VisualStateCallback
                    public void onComplete(long requestId) {
                        if (requestId == id) {
                            done.complete(Unit.INSTANCE);
                        }
                    }
                });
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(done, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1500L, anonymousClass3, anonymousClass1);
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
        return Boxing.boxBoolean(objWithTimeoutOrNull != null);
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.HeadlessRenderHost$awaitVisualState$3, reason: invalid class name */
    /* JADX INFO: compiled from: HeadlessRenderHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.HeadlessRenderHost$awaitVisualState$3", f = "HeadlessRenderHost.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<Unit> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(CompletableDeferred<Unit> completableDeferred, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$done = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$done, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (this.$done.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final FrameLayout ensureHost(Context context, int w, int h) {
        Unit unit;
        FrameLayout existing = container;
        if (existing != null && presentation != null && hostW == w && hostH == h) {
            return existing;
        }
        release(existing == null ? "create" : "resize");
        Context app = context.getApplicationContext();
        try {
            DisplayManager dm = (DisplayManager) app.getSystemService(DisplayManager.class);
            if (dm == null) {
                return fail("no DisplayManager");
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance(w, h, 1, 3);
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.openminis.app.browser.HeadlessRenderHost$$ExternalSyntheticLambda0
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    HeadlessRenderHost.ensureHost$lambda$8(imageReader);
                }
            }, main);
            VirtualDisplay virtualDisplayCreateVirtualDisplay = dm.createVirtualDisplay("minis-headless-browser", w, h, app.getResources().getDisplayMetrics().densityDpi, imageReaderNewInstance.getSurface(), 8);
            if (virtualDisplayCreateVirtualDisplay == null) {
                FrameLayout frameLayoutFail = fail("createVirtualDisplay returned null");
                imageReaderNewInstance.close();
                return frameLayoutFail;
            }
            Presentation p = new Presentation(app, virtualDisplayCreateVirtualDisplay.getDisplay());
            Window $this$ensureHost_u24lambda_u2410 = p.getWindow();
            if ($this$ensureHost_u24lambda_u2410 != null) {
                $this$ensureHost_u24lambda_u2410.addFlags(24);
                $this$ensureHost_u24lambda_u2410.setBackgroundDrawable(new ColorDrawable(-1));
            }
            FrameLayout c = new FrameLayout(p.getContext());
            p.setContentView(c);
            p.show();
            reader = imageReaderNewInstance;
            display = virtualDisplayCreateVirtualDisplay;
            presentation = p;
            container = c;
            hostW = w;
            hostH = h;
            hostFailures = 0;
            Log.i(TAG, "host created " + w + "x" + h + " dpi=" + app.getResources().getDisplayMetrics().densityDpi);
            return c;
        } catch (Exception e) {
            Unit unit2 = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                VirtualDisplay virtualDisplay = (VirtualDisplay) null;
                if (virtualDisplay != null) {
                    virtualDisplay.release();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ImageReader imageReader = (ImageReader) null;
                if (imageReader != null) {
                    imageReader.close();
                    unit2 = Unit.INSTANCE;
                }
                Result.m13175constructorimpl(unit2);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            return fail("host setup failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureHost$lambda$8(ImageReader rr) {
        Object objM13175constructorimpl;
        HeadlessRenderHost headlessRenderHost = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(rr.acquireLatestImage());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Image img = (Image) objM13175constructorimpl;
        if (img == null) {
            return;
        }
        Image image = latest;
        if (image != null) {
            image.close();
        }
        latest = img;
        frameCount++;
        lastFrameAt = SystemClock.elapsedRealtime();
    }

    private final FrameLayout fail(String reason) {
        hostFailures++;
        Log.w(TAG, reason + " (failure " + hostFailures + "/3)");
        if (hostFailures >= 3) {
            disabled = reason;
            Log.w(TAG, "GPU capture disabled for this process: " + reason);
            return null;
        }
        return null;
    }

    private final void release(String why) {
        Unit unit;
        Unit unit2;
        Unit unit3;
        if (presentation == null && display == null && reader == null) {
            return;
        }
        main.removeCallbacks(releaseTask);
        FrameLayout frameLayout = container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            HeadlessRenderHost headlessRenderHost = this;
            Presentation presentation2 = presentation;
            if (presentation2 != null) {
                presentation2.dismiss();
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            Result.m13175constructorimpl(unit3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            HeadlessRenderHost headlessRenderHost2 = this;
            VirtualDisplay virtualDisplay = display;
            if (virtualDisplay != null) {
                virtualDisplay.release();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m13175constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Image image = latest;
        if (image != null) {
            image.close();
        }
        latest = null;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            HeadlessRenderHost headlessRenderHost3 = this;
            ImageReader imageReader = reader;
            if (imageReader != null) {
                imageReader.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        presentation = null;
        display = null;
        reader = null;
        container = null;
        Log.i(TAG, "host released (" + why + ") " + hostW + "x" + hostH);
        hostW = 0;
        hostH = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap toBitmap(Image image, int w, int h) {
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer src = plane.getBuffer().duplicate();
        src.rewind();
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        int rowBytes = w * pixelStride;
        ByteBuffer packed = ByteBuffer.allocateDirect(rowBytes * h);
        byte[] row = new byte[rowBytes];
        for (int y = 0; y < h; y++) {
            src.position(y * rowStride);
            src.get(row, 0, rowBytes);
            packed.put(row);
        }
        packed.rewind();
        Bitmap $this$toBitmap_u24lambda_u2417 = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue($this$toBitmap_u24lambda_u2417, "createBitmap(...)");
        $this$toBitmap_u24lambda_u2417.copyPixelsFromBuffer(packed);
        return $this$toBitmap_u24lambda_u2417;
    }
}
