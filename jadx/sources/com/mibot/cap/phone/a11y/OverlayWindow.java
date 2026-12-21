package com.mibot.cap.phone.a11y;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u001a\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000bJ\u0016\u0010'\u001a\u00020\u00182\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010(J\u001c\u0010)\u001a\u00020\u00182\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0018\u0018\u00010*J\u0015\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u000bH\u0000¢\u0006\u0002\b.J\u0016\u0010/\u001a\u00020\u00182\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010(J\u000e\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u000bJ\u000e\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u000bJ2\u00104\u001a\u0002H5\"\u0004\b\u0000\u001052\u001c\u00106\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H507\u0012\u0006\u0012\u0004\u0018\u00010\u00010*H\u0086@¢\u0006\u0002\u00108J\u0006\u00109\u001a\u00020\u0018J\b\u0010:\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006<"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayWindow;", "", "host", "Lcom/mibot/cap/phone/a11y/OverlayHost;", "frame", "Lcom/mibot/cap/phone/a11y/OverlayFrame;", "params", "Landroid/view/WindowManager$LayoutParams;", "owners", "Lcom/mibot/cap/phone/a11y/OverlayOwners;", "touchable", "", "<init>", "(Lcom/mibot/cap/phone/a11y/OverlayHost;Lcom/mibot/cap/phone/a11y/OverlayFrame;Landroid/view/WindowManager$LayoutParams;Lcom/mibot/cap/phone/a11y/OverlayOwners;Z)V", "value", "isOpen", "()Z", "width", "", "getWidth", "()I", "height", "getHeight", "place", "", "placement", "Lcom/mibot/cap/phone/a11y/OverlayPlacement;", "draggable", "drag", "Lcom/mibot/cap/phone/a11y/OverlayDrag;", "handle", "Landroid/graphics/Rect;", "holdable", "hold", "Lcom/mibot/cap/phone/a11y/OverlayHold;", "holdMs", "", "setFullScreen", "full", "onBack", "Lkotlin/Function0;", "onTouch", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "isolateInjectedGestures", "isolate", "isolateInjectedGestures$app_githubDebug", "onResize", "setVisible", "visible", "setFocusable", "focusable", "hiddenWhile", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "update", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayWindow {

    @Deprecated
    public static final int GONE_FRAMES = 2;

    @Deprecated
    public static final long GONE_WAIT_MS = 300;
    private final OverlayFrame frame;
    private final OverlayHost host;
    private boolean isOpen;
    private final OverlayOwners owners;
    private final WindowManager.LayoutParams params;
    private final boolean touchable;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.OverlayWindow$hiddenWhile$1, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.OverlayWindow", f = "OverlayHost.kt", i = {1, 1, 1, 2, 2, 2, 2, 3, 3}, l = {326, 329, 559, 338}, m = "hiddenWhile", n = {"this", "block", "content", "this", "block", "content", "$completion$iv", "this", "content"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OverlayWindow.this.hiddenWhile(null, this);
        }
    }

    public OverlayWindow(OverlayHost host, OverlayFrame frame, WindowManager.LayoutParams params, OverlayOwners owners, boolean touchable) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(owners, "owners");
        this.host = host;
        this.frame = frame;
        this.params = params;
        this.owners = owners;
        this.touchable = touchable;
        this.isOpen = true;
    }

    /* JADX INFO: renamed from: isOpen, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    public final int getWidth() {
        return this.frame.getWidth();
    }

    public final int getHeight() {
        return this.frame.getHeight();
    }

    public final void place(OverlayPlacement placement) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        if (this.isOpen) {
            if (this.params.gravity != placement.getGravity() || this.params.x != placement.getX() || this.params.y != placement.getY()) {
                OverlayHostKt.place(this.params, placement);
                update();
            }
        }
    }

    public static /* synthetic */ void draggable$default(OverlayWindow overlayWindow, OverlayDrag overlayDrag, Rect rect, int i, Object obj) {
        if ((i & 2) != 0) {
            rect = null;
        }
        overlayWindow.draggable(overlayDrag, rect);
    }

    public final void draggable(OverlayDrag drag, Rect handle) {
        if (this.isOpen) {
            this.frame.setDrag(drag);
            this.frame.setHandle(handle != null ? new Rect(handle) : null);
        }
    }

    public static /* synthetic */ void holdable$default(OverlayWindow overlayWindow, OverlayHold overlayHold, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 400;
        }
        overlayWindow.holdable(overlayHold, j);
    }

    public final void holdable(OverlayHold hold, long holdMs) {
        if (this.isOpen) {
            this.frame.setHold(hold, holdMs);
        }
    }

    public final void setFullScreen(boolean full) {
        if (this.isOpen) {
            int size = full ? -1 : -2;
            if (this.params.width == size && this.params.height == size) {
                return;
            }
            this.params.width = size;
            this.params.height = size;
            update();
        }
    }

    public final void onBack(Function0<Unit> onBack) {
        if (this.isOpen) {
            this.frame.setOnBack(onBack);
        }
    }

    public final void onTouch(Function1<? super MotionEvent, Unit> onTouch) {
        if (this.isOpen) {
            this.frame.setOnTouch(onTouch);
        }
    }

    public final void isolateInjectedGestures$app_githubDebug(boolean isolate) {
        if (this.isOpen) {
            int flags = (!this.touchable || isolate) ? this.params.flags | 16 : this.params.flags & (-17);
            if (flags == this.params.flags) {
                return;
            }
            this.params.flags = flags;
            update();
        }
    }

    public final void onResize(Function0<Unit> onResize) {
        if (this.isOpen) {
            this.frame.setOnResize(onResize);
        }
    }

    public final void setVisible(boolean visible) {
        if (this.isOpen) {
            this.frame.setVisibility(visible ? 0 : 4);
        }
    }

    public final void setFocusable(boolean focusable) {
        int i;
        if (this.isOpen) {
            int flags = focusable ? this.params.flags & (-9) : this.params.flags | 8;
            if (flags == this.params.flags) {
                return;
            }
            this.params.flags = flags;
            WindowManager.LayoutParams layoutParams = this.params;
            if (focusable) {
                i = 52;
            } else {
                i = 0;
            }
            layoutParams.softInputMode = i;
            update();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x0103 A[Catch: all -> 0x014b, TryCatch #5 {all -> 0x014b, blocks: (B:48:0x0117, B:42:0x00ee, B:44:0x0103, B:51:0x0128), top: B:81:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.mibot.cap.phone.a11y.OverlayWindow] */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.mibot.cap.phone.a11y.OverlayWindow] */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.mibot.cap.phone.a11y.OverlayWindow] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x010c -> B:81:0x0117). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <T> java.lang.Object hiddenWhile(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r21, kotlin.coroutines.Continuation<? super T> r22) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.OverlayWindow.hiddenWhile(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.OverlayWindow$hiddenWhile$2, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.OverlayWindow$hiddenWhile$2", f = "OverlayHost.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OverlayWindow.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    OverlayWindow overlayWindow = OverlayWindow.this;
                    this.L$0 = overlayWindow;
                    this.label = 1;
                    AnonymousClass2 uCont$iv = this;
                    CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                    cancellable$iv.initCancellability();
                    final CancellableContinuationImpl cont = cancellable$iv;
                    overlayWindow.frame.getViewTreeObserver().registerFrameCommitCallback(new Runnable() { // from class: com.mibot.cap.phone.a11y.OverlayWindow$hiddenWhile$2$1$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (cont.isActive()) {
                                CancellableContinuation<Unit> cancellableContinuation = cont;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
                            }
                        }
                    });
                    overlayWindow.frame.invalidate();
                    Object result = cancellable$iv.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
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

    public final void close() {
        if (this.isOpen) {
            this.isOpen = false;
            this.frame.release();
            this.host.forget$app_githubDebug(this);
            try {
                Result.Companion companion = Result.INSTANCE;
                OverlayWindow $this$close_u24lambda_u242 = this;
                $this$close_u24lambda_u242.host.wm$app_githubDebug().removeViewImmediate($this$close_u24lambda_u242.frame);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            this.owners.destroy();
        }
    }

    private final void update() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OverlayWindow $this$update_u24lambda_u243 = this;
            $this$update_u24lambda_u243.host.wm$app_githubDebug().updateViewLayout($this$update_u24lambda_u243.frame, $this$update_u24lambda_u243.params);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            close();
        }
    }

    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayWindow$Companion;", "", "<init>", "()V", "GONE_FRAMES", "", "GONE_WAIT_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
