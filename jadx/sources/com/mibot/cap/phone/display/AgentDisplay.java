package com.mibot.cap.phone.display;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.hardware.display.DisplayManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import com.mibot.shell.IMikaShell;
import com.openminis.app.network.ShellTransparentNet;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AgentDisplay.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u000203H\u0002J\b\u00105\u001a\u0004\u0018\u000106J\r\u00107\u001a\u0004\u0018\u00010*¢\u0006\u0002\u00108J\b\u00109\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010:\u001a\u000203J\b\u0010;\u001a\u000203H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/mibot/cap/phone/display/AgentDisplay;", "", ShellTransparentNet.SHELL_TAG, "Lcom/mibot/shell/IMikaShell;", "bufferWidth", "", "bufferHeight", "dpi", "displayManager", "Landroid/hardware/display/DisplayManager;", "<init>", "(Lcom/mibot/shell/IMikaShell;IIILandroid/hardware/display/DisplayManager;)V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "reader", "Landroid/media/ImageReader;", "displayId", "getDisplayId", "()I", "geometry", "Lcom/mibot/cap/phone/display/DisplayFrameGeometry;", "getGeometry", "()Lcom/mibot/cap/phone/display/DisplayFrameGeometry;", "width", "getWidth", "height", "getHeight", "_frames", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroid/graphics/Bitmap;", "frames", "Lkotlinx/coroutines/flow/StateFlow;", "getFrames", "()Lkotlinx/coroutines/flow/StateFlow;", "frameLock", "fullFrame", "hasFrame", "", "frameGeometry", "lastProcessedAt", "", "pending", "frameTimestampNanos", "released", "paint", "Landroid/graphics/Paint;", "process", "Ljava/lang/Runnable;", "schedule", "", "processLatest", "latestFramePng", "", "lastFrameAt", "()Ljava/lang/Long;", "latestFrameBitmap", "release", "closeLocal", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentDisplay {

    @Deprecated
    public static final long FRAME_INTERVAL_MS = 100;

    @Deprecated
    public static final int PREVIEW_SHORT_SIDE = 360;

    @Deprecated
    public static final String TAG = "AgentDisplay";
    private final MutableStateFlow<Bitmap> _frames;
    private final int bufferHeight;
    private final int bufferWidth;
    private final int displayId;
    private final DisplayManager displayManager;
    private DisplayFrameGeometry frameGeometry;
    private final Object frameLock;
    private long frameTimestampNanos;
    private final StateFlow<Bitmap> frames;
    private Bitmap fullFrame;
    private final Handler handler;
    private boolean hasFrame;
    private long lastProcessedAt;
    private final Paint paint;
    private boolean pending;
    private final Runnable process;
    private final ImageReader reader;
    private volatile boolean released;
    private final IMikaShell shell;
    private final HandlerThread thread;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public AgentDisplay(IMikaShell shell, int bufferWidth, int bufferHeight, int dpi, DisplayManager displayManager) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(displayManager, "displayManager");
        this.shell = shell;
        this.bufferWidth = bufferWidth;
        this.bufferHeight = bufferHeight;
        this.displayManager = displayManager;
        HandlerThread $this$thread_u24lambda_u240 = new HandlerThread("agent-display");
        $this$thread_u24lambda_u240.start();
        this.thread = $this$thread_u24lambda_u240;
        this.handler = new Handler(this.thread.getLooper());
        ImageReader imageReaderNewInstance = ImageReader.newInstance(this.bufferWidth, this.bufferHeight, 1, 2);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        this.reader = imageReaderNewInstance;
        this._frames = StateFlowKt.MutableStateFlow(null);
        this.frames = FlowKt.asStateFlow(this._frames);
        this.frameLock = new Object();
        this.frameGeometry = new DisplayFrameGeometry(this.bufferWidth, this.bufferHeight, 0);
        this.paint = new Paint(2);
        this.process = new Runnable() { // from class: com.mibot.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AgentDisplay.process$lambda$1(this.f$0);
            }
        };
        try {
            int id = this.shell.createDisplay(this.reader.getSurface(), this.bufferWidth, this.bufferHeight, dpi);
            if (id < 0) {
                closeLocal();
                throw new IllegalStateException("createDisplay failed");
            }
            this.displayId = id;
            this.reader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.mibot.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda1
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    this.f$0.schedule();
                }
            }, this.handler);
            this.handler.post(new Runnable() { // from class: com.mibot.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.schedule();
                }
            });
        } catch (Throwable t) {
            closeLocal();
            throw t;
        }
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    private final DisplayFrameGeometry getGeometry() {
        int i = this.bufferWidth;
        int i2 = this.bufferHeight;
        Display display = this.displayManager.getDisplay(this.displayId);
        return new DisplayFrameGeometry(i, i2, display != null ? display.getRotation() : 0);
    }

    public final int getWidth() {
        return getGeometry().getWidth();
    }

    public final int getHeight() {
        return getGeometry().getHeight();
    }

    public final StateFlow<Bitmap> getFrames() {
        return this.frames;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void process$lambda$1(AgentDisplay this$0) {
        this$0.pending = false;
        this$0.lastProcessedAt = SystemClock.uptimeMillis();
        this$0.processLatest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void schedule() {
        if (this.pending || this.released) {
            return;
        }
        this.pending = true;
        long wait = (this.lastProcessedAt + 100) - SystemClock.uptimeMillis();
        if (wait > 0) {
            this.handler.postDelayed(this.process, wait);
        } else {
            this.handler.post(this.process);
        }
    }

    private final void processLatest() {
        Image image;
        if (this.released) {
            return;
        }
        try {
            image = this.reader.acquireLatestImage();
        } catch (Throwable t) {
            Log.w(TAG, "acquireLatestImage failed: " + t.getClass().getSimpleName(), t);
            image = null;
        }
        if (image == null) {
            return;
        }
        try {
            Image.Plane plane = image.getPlanes()[0];
            int strideWidth = plane.getRowStride() / plane.getPixelStride();
            DisplayFrameGeometry capturedGeometry = getGeometry();
            synchronized (this.frameLock) {
                Bitmap bmp = this.fullFrame;
                if (bmp == null || bmp.getWidth() != strideWidth) {
                    if (bmp != null) {
                        bmp.recycle();
                    }
                    bmp = Bitmap.createBitmap(strideWidth, this.bufferHeight, Bitmap.Config.ARGB_8888);
                    this.fullFrame = bmp;
                }
                Intrinsics.checkNotNull(bmp);
                bmp.copyPixelsFromBuffer(plane.getBuffer().rewind());
                this.hasFrame = true;
                this.frameTimestampNanos = image.getTimestamp();
                this.frameGeometry = capturedGeometry;
                this._frames.setValue(DisplayFrameKt.uprightDisplayFrame(bmp, capturedGeometry, capturedGeometry.previewWidth(360), this.paint));
                Unit unit = Unit.INSTANCE;
            }
            image.close();
        } catch (Throwable th) {
            image.close();
            throw th;
        }
    }

    public final byte[] latestFramePng() {
        Bitmap crop = latestFrameBitmap();
        if (crop == null) {
            return null;
        }
        try {
            ByteArrayOutputStream it = new ByteArrayOutputStream();
            crop.compress(Bitmap.CompressFormat.PNG, 100, it);
            return it.toByteArray();
        } finally {
            crop.recycle();
        }
    }

    public final Long lastFrameAt() {
        Long lValueOf;
        synchronized (this.frameLock) {
            lValueOf = Long.valueOf(this.frameTimestampNanos);
            long it = lValueOf.longValue();
            if (!(!this.released && it > 0)) {
                lValueOf = null;
            }
        }
        return lValueOf;
    }

    public final Bitmap latestFrameBitmap() {
        Bitmap bitmapUprightDisplayFrame$default;
        synchronized (this.frameLock) {
            Bitmap bmp = this.fullFrame;
            bitmapUprightDisplayFrame$default = (!this.hasFrame || bmp == null) ? null : DisplayFrameKt.uprightDisplayFrame$default(bmp, this.frameGeometry, 0, this.paint, 4, null);
        }
        return bitmapUprightDisplayFrame$default;
    }

    public final void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            AgentDisplay $this$release_u24lambda_u249 = this;
            $this$release_u24lambda_u249.shell.releaseDisplay($this$release_u24lambda_u249.displayId);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        closeLocal();
        this._frames.setValue(null);
    }

    private final void closeLocal() {
        this.released = true;
        this.handler.removeCallbacksAndMessages(null);
        this.handler.post(new Runnable() { // from class: com.mibot.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AgentDisplay.closeLocal$lambda$11(this.f$0);
            }
        });
        this.thread.quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeLocal$lambda$11(AgentDisplay this$0) {
        this$0.reader.close();
        synchronized (this$0.frameLock) {
            Bitmap bitmap = this$0.fullFrame;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this$0.fullFrame = null;
            this$0.hasFrame = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AgentDisplay.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/cap/phone/display/AgentDisplay$Companion;", "", "<init>", "()V", "TAG", "", "PREVIEW_SHORT_SIDE", "", "FRAME_INTERVAL_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
