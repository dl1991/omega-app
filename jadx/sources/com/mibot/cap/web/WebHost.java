package com.mibot.cap.web;

import android.app.Presentation;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.autofill.HintConstants;
import com.google.common.primitives.Ints;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.shell.HelperHandoff;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: WebHost.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u0001:\u00029:B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0013\u001a\u00020\u0015J\u000e\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\b\u0018\u00010\u0012R\u00020\u0000H\u0002J\u000e\u0010/\u001a\b\u0018\u00010\u0012R\u00020\u0000H\u0002J\b\u00100\u001a\u0004\u0018\u000101J\b\u00102\u001a\u0004\u0018\u000103J\b\u00104\u001a\u00020(H\u0016J\u001c\u00105\u001a\u00020(2\n\u00106\u001a\u00060\u0012R\u00020\u00002\u0006\u0010,\u001a\u000207H\u0002J\b\u00108\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0018\u00010\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0018\u00010\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00060\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001e\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006;"}, d2 = {"Lcom/mibot/cap/web/WebHost;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "widthPx", "", "heightPx", "densityDpi", "<init>", "(Landroid/content/Context;III)V", "phoneWidth", "phoneHeight", "phoneDpi", "frameThread", "Landroid/os/HandlerThread;", "frameHandler", "Landroid/os/Handler;", "phone", "Lcom/mibot/cap/web/WebHost$Layer;", "desktop", "phoneFailed", "", "desktopFailed", "active", "width", "getWidth", "()I", "height", "getHeight", "displayId", "getDisplayId", "mode", "Lcom/mibot/cap/web/HostMode;", "getMode", "()Lcom/mibot/cap/web/HostMode;", "value", AppsAfterTask.KEY_CLOSED, "getClosed", "()Z", HelperHandoff.METHOD_ATTACH, "", "tab", "Lcom/mibot/cap/web/WebTab;", "detach", "view", "Landroid/webkit/WebView;", "phoneLayer", "desktopLayer", "latestFrame", "Landroid/graphics/Bitmap;", "latestFramePng", "", AppAfterTask.CLOSE, "layoutDetached", "l", "Landroid/view/View;", "checkMain", "Layer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebHost implements Closeable {
    private static final long FRAME_INTERVAL_MS = 100;
    private static final String PHONE_NAME = "mika-web";
    private static final String TAG = "MikaWebHost";
    private volatile Layer active;
    private volatile boolean closed;
    private final Context context;
    private Layer desktop;
    private boolean desktopFailed;
    private final Handler frameHandler;
    private final HandlerThread frameThread;
    private Layer phone;
    private final int phoneDpi;
    private boolean phoneFailed;
    private final int phoneHeight;
    private final int phoneWidth;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WebHost(Context context, int widthPx, int heightPx, int densityDpi) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.phoneWidth = widthPx;
        this.phoneHeight = heightPx;
        this.phoneDpi = densityDpi;
        checkMain();
        HandlerThread $this$_init__u24lambda_u240 = new HandlerThread("mika-web-frames");
        $this$_init__u24lambda_u240.start();
        this.frameThread = $this$_init__u24lambda_u240;
        this.frameHandler = new Handler(this.frameThread.getLooper());
        try {
            Layer it = desktopLayer();
            if (it == null) {
                it = new Layer(this, widthPx, heightPx, densityDpi, PHONE_NAME);
                this.phone = it;
            }
            this.active = it;
        } catch (Throwable e) {
            this.frameThread.quitSafely();
            this.frameThread.join();
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebHost.kt */
    @Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010L\u001a\u0004\u0018\u00010\u00162\u0006\u0010M\u001a\u00020NH\u0002J\u0012\u0010O\u001a\u0004\u0018\u00010\u00162\u0006\u0010M\u001a\u00020NH\u0002J\b\u0010P\u001a\u0004\u0018\u00010-J\u0006\u0010Q\u001a\u00020RJ\u0010\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\u000eH\u0002J\b\u0010U\u001a\u00020RH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0011\u0010J\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bK\u0010\u000b¨\u0006V"}, d2 = {"Lcom/mibot/cap/web/WebHost$Layer;", "", "width", "", "height", "dpi", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(Lcom/mibot/cap/web/WebHost;IIILjava/lang/String;)V", "getWidth", "()I", "getHeight", "reader", "Landroid/media/ImageReader;", "getReader", "()Landroid/media/ImageReader;", "virtualDisplay", "Landroid/hardware/display/VirtualDisplay;", "getVirtualDisplay", "()Landroid/hardware/display/VirtualDisplay;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "mode", "Lcom/mibot/cap/web/HostMode;", "getMode", "()Lcom/mibot/cap/web/HostMode;", "presentation", "Landroid/app/Presentation;", "getPresentation", "()Landroid/app/Presentation;", "setPresentation", "(Landroid/app/Presentation;)V", "windowManager", "Landroid/view/WindowManager;", "getWindowManager", "()Landroid/view/WindowManager;", "setWindowManager", "(Landroid/view/WindowManager;)V", "frameLock", "getFrameLock", "()Ljava/lang/Object;", "frame", "Landroid/graphics/Bitmap;", "getFrame", "()Landroid/graphics/Bitmap;", "setFrame", "(Landroid/graphics/Bitmap;)V", "pendingImage", "Landroid/media/Image;", "getPendingImage", "()Landroid/media/Image;", "setPendingImage", "(Landroid/media/Image;)V", "copyScheduled", "", "getCopyScheduled", "()Z", "setCopyScheduled", "(Z)V", "lastCopyAt", "", "getLastCopyAt", "()J", "setLastCopyAt", "(J)V", "scratch", "Ljava/nio/ByteBuffer;", "getScratch", "()Ljava/nio/ByteBuffer;", "setScratch", "(Ljava/nio/ByteBuffer;)V", "displayId", "getDisplayId", "showPresentation", "display", "Landroid/view/Display;", "addWindow", "copy", "release", "", "onFrame", "r", "copyPending", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Layer {
        private final FrameLayout container;
        private boolean copyScheduled;
        private Bitmap frame;
        private final Object frameLock;
        private final int height;
        private long lastCopyAt;
        private final HostMode mode;
        private Image pendingImage;
        private Presentation presentation;
        private final ImageReader reader;
        private ByteBuffer scratch;
        final /* synthetic */ WebHost this$0;
        private final VirtualDisplay virtualDisplay;
        private final int width;
        private WindowManager windowManager;

        public Layer(WebHost this$0, int width, int height, int dpi, String name) throws Throwable {
            Object objM13175constructorimpl;
            Unit unit;
            Object objM13175constructorimpl2;
            Intrinsics.checkNotNullParameter(name, "name");
            this.this$0 = this$0;
            this.width = width;
            this.height = height;
            ImageReader imageReaderNewInstance = ImageReader.newInstance(this.width, this.height, 1, 3);
            Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
            this.reader = imageReaderNewInstance;
            this.frameLock = new Object();
            VirtualDisplay vd = null;
            Object addedWindow = null;
            try {
                this.reader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.mibot.cap.web.WebHost$Layer$$ExternalSyntheticLambda0
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        WebHost.Layer._init_$lambda$0(this.f$0, imageReader);
                    }
                }, this.this$0.frameHandler);
                DisplayManager dm = (DisplayManager) this.this$0.context.getSystemService(DisplayManager.class);
                VirtualDisplay virtualDisplayCreateVirtualDisplay = dm.createVirtualDisplay(name, this.width, this.height, dpi, this.reader.getSurface(), 0);
                if (virtualDisplayCreateVirtualDisplay != null) {
                    vd = virtualDisplayCreateVirtualDisplay;
                    Display display = vd.getDisplay();
                    HostMode hostMode = HostMode.Detached;
                    Intrinsics.checkNotNull(display);
                    FrameLayout box = showPresentation(display);
                    if (box != null) {
                        hostMode = HostMode.Presentation;
                    } else {
                        box = null;
                    }
                    if (box == null) {
                        FrameLayout it = addWindow(display);
                        if (it != null) {
                            hostMode = HostMode.WindowManager;
                            addedWindow = it;
                        } else {
                            it = null;
                        }
                        box = it;
                    }
                    if (box == null) {
                        Log.w(WebHost.TAG, "web tabs run detached: pages may not fully render");
                        FrameLayout $this$_init__u24lambda_u243 = new FrameLayout(this.this$0.context);
                        $this$_init__u24lambda_u243.setLayoutParams(new ViewGroup.LayoutParams($this$_init__u24lambda_u243.getWidth(), $this$_init__u24lambda_u243.getHeight()));
                        box = $this$_init__u24lambda_u243;
                    }
                    this.virtualDisplay = vd;
                    this.container = box;
                    this.mode = hostMode;
                    box.setTag(this.this$0);
                    Log.i(WebHost.TAG, "web host " + name + " on display " + this.virtualDisplay.getDisplay().getDisplayId() + " mode=" + this.mode + StringUtils.SPACE + this.width + "x" + this.height + "@" + dpi);
                    return;
                }
                try {
                    throw new IllegalStateException("createVirtualDisplay returned null".toString());
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            Throwable e = th;
            this.reader.setOnImageAvailableListener(null, null);
            Presentation p = this.presentation;
            if (p != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    p.dismiss();
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                Result.m13174boximpl(objM13175constructorimpl2);
            }
            View w = (View) addedWindow;
            if (w != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    WindowManager windowManager = this.windowManager;
                    if (windowManager != null) {
                        windowManager.removeViewImmediate(w);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(unit);
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                }
                Result.m13174boximpl(objM13175constructorimpl);
            }
            if (vd != null) {
                vd.release();
            }
            this.reader.close();
            throw e;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public final ImageReader getReader() {
            return this.reader;
        }

        public final VirtualDisplay getVirtualDisplay() {
            return this.virtualDisplay;
        }

        public final FrameLayout getContainer() {
            return this.container;
        }

        public final HostMode getMode() {
            return this.mode;
        }

        public final Presentation getPresentation() {
            return this.presentation;
        }

        public final void setPresentation(Presentation presentation) {
            this.presentation = presentation;
        }

        public final WindowManager getWindowManager() {
            return this.windowManager;
        }

        public final void setWindowManager(WindowManager windowManager) {
            this.windowManager = windowManager;
        }

        public final Object getFrameLock() {
            return this.frameLock;
        }

        public final Bitmap getFrame() {
            return this.frame;
        }

        public final void setFrame(Bitmap bitmap) {
            this.frame = bitmap;
        }

        public final Image getPendingImage() {
            return this.pendingImage;
        }

        public final void setPendingImage(Image image) {
            this.pendingImage = image;
        }

        public final boolean getCopyScheduled() {
            return this.copyScheduled;
        }

        public final void setCopyScheduled(boolean z) {
            this.copyScheduled = z;
        }

        public final long getLastCopyAt() {
            return this.lastCopyAt;
        }

        public final void setLastCopyAt(long j) {
            this.lastCopyAt = j;
        }

        public final ByteBuffer getScratch() {
            return this.scratch;
        }

        public final void setScratch(ByteBuffer byteBuffer) {
            this.scratch = byteBuffer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Layer this$0, ImageReader r) {
            Intrinsics.checkNotNull(r);
            this$0.onFrame(r);
        }

        public final int getDisplayId() {
            return this.virtualDisplay.getDisplay().getDisplayId();
        }

        private final FrameLayout showPresentation(Display display) {
            Unit unit;
            Presentation presentation = null;
            try {
                presentation = new Presentation(this.this$0.context, display);
                FrameLayout c = new FrameLayout(presentation.getContext());
                presentation.setContentView(c);
                presentation.show();
                this.presentation = presentation;
                return c;
            } catch (Exception e) {
                Log.w(WebHost.TAG, "Presentation on private display failed, trying WindowManager", e);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Presentation presentation2 = presentation;
                    if (presentation2 != null) {
                        presentation2.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m13175constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return null;
            }
        }

        private final FrameLayout addWindow(Display display) {
            try {
                Context wctx = this.this$0.context.createDisplayContext(display).createWindowContext(2030, null);
                Intrinsics.checkNotNullExpressionValue(wctx, "createWindowContext(...)");
                WindowManager wm = (WindowManager) wctx.getSystemService(WindowManager.class);
                FrameLayout c = new FrameLayout(wctx);
                WindowManager.LayoutParams lp = new WindowManager.LayoutParams(-1, -1, 2030, 0, -1);
                wm.addView(c, lp);
                this.windowManager = wm;
                return c;
            } catch (Exception e) {
                Log.w(WebHost.TAG, "WindowManager on private display failed, falling back to detached WebView", e);
                return null;
            }
        }

        public final Bitmap copy() {
            Bitmap bitmapCreateBitmap;
            synchronized (this.frameLock) {
                Bitmap it = this.frame;
                bitmapCreateBitmap = it != null ? Bitmap.createBitmap(it, 0, 0, this.width, this.height) : null;
            }
            return bitmapCreateBitmap;
        }

        public final void release() {
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            this.reader.setOnImageAvailableListener(null, null);
            Image image = this.pendingImage;
            if (image != null) {
                image.close();
            }
            this.pendingImage = null;
            Presentation p = this.presentation;
            if (p != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Layer layer = this;
                    p.dismiss();
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Result.m13174boximpl(objM13175constructorimpl2);
            }
            this.container.removeAllViews();
            WindowManager wm = this.windowManager;
            if (wm != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Layer $this$release_u24lambda_u2414_u24lambda_u2413 = this;
                    wm.removeViewImmediate($this$release_u24lambda_u2414_u24lambda_u2413.container);
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m13174boximpl(objM13175constructorimpl);
            }
            this.virtualDisplay.release();
            this.reader.close();
            synchronized (this.frameLock) {
                Bitmap bitmap = this.frame;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.frame = null;
                Unit unit = Unit.INSTANCE;
            }
        }

        private final void onFrame(ImageReader r) {
            try {
                Image image = r.acquireLatestImage();
                if (image == null) {
                    return;
                }
                Image image2 = this.pendingImage;
                if (image2 != null) {
                    image2.close();
                }
                this.pendingImage = image;
                if (!this.copyScheduled) {
                    this.copyScheduled = true;
                    long wait = RangesKt.coerceAtLeast(100 - (SystemClock.uptimeMillis() - this.lastCopyAt), 0L);
                    this.this$0.frameHandler.postDelayed(new Runnable() { // from class: com.mibot.cap.web.WebHost$Layer$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.copyPending();
                        }
                    }, wait);
                }
            } catch (Throwable e) {
                Log.w(WebHost.TAG, "frame acquire failed", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: all -> 0x009d, TryCatch #1 {, blocks: (B:9:0x001f, B:11:0x0023, B:13:0x0029, B:20:0x004b, B:22:0x005f, B:33:0x0090, B:23:0x0066, B:25:0x006a, B:32:0x0080, B:31:0x0078, B:16:0x0035, B:18:0x0043, B:19:0x0046), top: B:47:0x001f, outer: #0 }] */
        public final void copyPending() {
            Bitmap target;
            ByteBuffer it;
            this.copyScheduled = false;
            Image image = this.pendingImage;
            if (image == null) {
                return;
            }
            this.pendingImage = null;
            try {
                Image.Plane plane = image.getPlanes()[0];
                int stridePx = plane.getRowStride() / plane.getPixelStride();
                synchronized (this.frameLock) {
                    Bitmap cur = this.frame;
                    if (cur != null && cur.getWidth() == stridePx && cur.getHeight() == image.getHeight()) {
                        target = cur;
                    } else {
                        target = Bitmap.createBitmap(stridePx, image.getHeight(), Bitmap.Config.ARGB_8888);
                        if (cur != null) {
                            cur.recycle();
                        }
                        Intrinsics.checkNotNullExpressionValue(target, "also(...)");
                    }
                    ByteBuffer src = plane.getBuffer();
                    src.rewind();
                    int needed = target.getByteCount();
                    if (src.remaining() >= needed) {
                        target.copyPixelsFromBuffer(src);
                    } else {
                        ByteBuffer it2 = this.scratch;
                        if (it2 == null) {
                            it = ByteBuffer.allocateDirect(needed);
                            this.scratch = it;
                        } else {
                            it = it2.capacity() == needed ? it2 : null;
                            if (it == null) {
                                it = ByteBuffer.allocateDirect(needed);
                                this.scratch = it;
                            }
                        }
                        ByteBuffer it3 = it;
                        it3.clear();
                        it3.put(src);
                        it3.rewind();
                        target.copyPixelsFromBuffer(it3);
                    }
                    this.frame = target;
                    Unit unit = Unit.INSTANCE;
                }
                this.lastCopyAt = SystemClock.uptimeMillis();
            } catch (Throwable e) {
                try {
                    Log.w(WebHost.TAG, "frame copy failed", e);
                } finally {
                    image.close();
                }
            }
        }
    }

    public final int getWidth() {
        return this.active.getWidth();
    }

    public final int getHeight() {
        return this.active.getHeight();
    }

    public final int getDisplayId() {
        return this.active.getDisplayId();
    }

    public final HostMode getMode() {
        return this.active.getMode();
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public static /* synthetic */ void attach$default(WebHost webHost, WebTab webTab, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = webTab.getDevtools().wantsDesktopHost(webTab.getView());
        }
        webHost.attach(webTab, z);
    }

    public final void attach(WebTab tab, boolean desktop) {
        Layer target;
        Intrinsics.checkNotNullParameter(tab, "tab");
        WebView view = tab.getView();
        checkMain();
        if (this.closed) {
            return;
        }
        if (desktop) {
            target = desktopLayer();
            if (target == null) {
                target = phoneLayer();
            }
        } else {
            target = phoneLayer();
            if (target == null) {
                target = desktopLayer();
            }
        }
        if (target == null) {
            target = this.active;
        }
        if (view.getParent() == target.getContainer()) {
            this.active = target;
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        for (Layer l : CollectionsKt.listOfNotNull((Object[]) new Layer[]{this.phone, this.desktop})) {
            if (l != target) {
                l.getContainer().removeAllViews();
            }
        }
        target.getContainer().removeAllViews();
        target.getContainer().addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.active = target;
        if (target.getMode() == HostMode.Detached) {
            layoutDetached(target, view);
        }
    }

    public final void detach(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        checkMain();
        for (Layer l : CollectionsKt.listOfNotNull((Object[]) new Layer[]{this.phone, this.desktop})) {
            if (view.getParent() == l.getContainer()) {
                l.getContainer().removeView(view);
            }
        }
    }

    private final Layer phoneLayer() {
        Layer it = this.phone;
        if (it != null) {
            return it;
        }
        if (this.phoneFailed) {
            return null;
        }
        try {
            Layer it2 = new Layer(this, this.phoneWidth, this.phoneHeight, this.phoneDpi, PHONE_NAME);
            this.phone = it2;
            return it2;
        } catch (Throwable e) {
            Log.w(TAG, "phone-size web display failed; mobile pages use the desktop-size display", e);
            this.phoneFailed = true;
            return null;
        }
    }

    private final Layer desktopLayer() {
        Layer it = this.desktop;
        if (it != null) {
            return it;
        }
        if (this.desktopFailed) {
            return null;
        }
        try {
            Layer it2 = new Layer(this, 1280, 800, 160, "mika-web-desktop");
            this.desktop = it2;
            return it2;
        } catch (Throwable e) {
            Log.w(TAG, "desktop-size web display failed; desktop pages use the phone-size display", e);
            this.desktopFailed = true;
            return null;
        }
    }

    public final Bitmap latestFrame() {
        return this.active.copy();
    }

    public final byte[] latestFramePng() {
        Bitmap bmp = this.active.copy();
        if (bmp == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ByteArrayOutputStream out = byteArrayOutputStream;
            bmp.compress(Bitmap.CompressFormat.PNG, 100, out);
            bmp.recycle();
            byte[] byteArray = out.toByteArray();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ImageReader reader;
        ImageReader reader2;
        checkMain();
        if (this.closed) {
            return;
        }
        this.closed = true;
        Layer layer = this.phone;
        if (layer != null && (reader2 = layer.getReader()) != null) {
            reader2.setOnImageAvailableListener(null, null);
        }
        Layer layer2 = this.desktop;
        if (layer2 != null && (reader = layer2.getReader()) != null) {
            reader.setOnImageAvailableListener(null, null);
        }
        this.frameThread.quitSafely();
        this.frameThread.join();
        Layer layer3 = this.phone;
        if (layer3 != null) {
            layer3.release();
        }
        Layer layer4 = this.desktop;
        if (layer4 != null) {
            layer4.release();
        }
    }

    private final void layoutDetached(Layer l, View view) {
        int w = View.MeasureSpec.makeMeasureSpec(l.getWidth(), Ints.MAX_POWER_OF_TWO);
        int h = View.MeasureSpec.makeMeasureSpec(l.getHeight(), Ints.MAX_POWER_OF_TWO);
        l.getContainer().measure(w, h);
        l.getContainer().layout(0, 0, l.getWidth(), l.getHeight());
        view.requestLayout();
    }

    private final void checkMain() {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("WebHost must be used on the main thread".toString());
        }
    }

    /* JADX INFO: compiled from: WebHost.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/cap/web/WebHost$Companion;", "", "<init>", "()V", "TAG", "", "FRAME_INTERVAL_MS", "", "PHONE_NAME", "followMode", "", "tab", "Lcom/mibot/cap/web/WebTab;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void followMode(WebTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Object parent = tab.getView().getParent();
            View view = parent instanceof View ? (View) parent : null;
            Object tag = view != null ? view.getTag() : null;
            WebHost host = tag instanceof WebHost ? (WebHost) tag : null;
            if (host == null) {
                return;
            }
            WebHost.attach$default(host, tab, false, 2, null);
        }
    }
}
