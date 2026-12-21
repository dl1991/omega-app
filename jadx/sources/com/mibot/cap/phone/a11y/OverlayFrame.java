package com.mibot.cap.phone.a11y;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010<\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)J\u0006\u0010=\u001a\u00020\bJ\u0010\u0010>\u001a\u0002042\u0006\u0010?\u001a\u00020\u0015H\u0016J\u0010\u0010@\u001a\u0002042\u0006\u0010?\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u0002042\u0006\u0010?\u001a\u00020\u0015H\u0016J\u0010\u0010C\u001a\u0002042\u0006\u0010?\u001a\u00020\u0015H\u0017J\u0010\u0010D\u001a\u0002042\u0006\u0010?\u001a\u00020\u0015H\u0002J\b\u0010E\u001a\u00020\bH\u0002R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR(\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayFrame;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onOutside", "Lkotlin/Function0;", "", "getOnOutside", "()Lkotlin/jvm/functions/Function0;", "setOnOutside", "(Lkotlin/jvm/functions/Function0;)V", "onResize", "getOnResize", "setOnResize", "onBack", "getOnBack", "setOnBack", "onTouch", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "getOnTouch", "()Lkotlin/jvm/functions/Function1;", "setOnTouch", "(Lkotlin/jvm/functions/Function1;)V", "drag", "Lcom/mibot/cap/phone/a11y/OverlayDrag;", "getDrag", "()Lcom/mibot/cap/phone/a11y/OverlayDrag;", "setDrag", "(Lcom/mibot/cap/phone/a11y/OverlayDrag;)V", "handle", "Landroid/graphics/Rect;", "getHandle", "()Landroid/graphics/Rect;", "setHandle", "(Landroid/graphics/Rect;)V", "hold", "Lcom/mibot/cap/phone/a11y/OverlayHold;", "holdMs", "", "slop", "", "gesture", "Lcom/mibot/cap/phone/a11y/HoldGesture;", "downX", "", "downY", "lastX", "lastY", "tracking", "", "dragging", "holding", "ownCancel", "holdTimer", "Ljava/lang/Runnable;", "timer", "Landroid/os/Handler;", "setHold", "release", "dispatchTouchEvent", "e", "dispatchKeyEvent", "Landroid/view/KeyEvent;", "onInterceptTouchEvent", "onTouchEvent", "track", "holdReached", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayFrame extends FrameLayout {
    public static final int $stable = 8;
    private float downX;
    private float downY;
    private OverlayDrag drag;
    private boolean dragging;
    private final HoldGesture gesture;
    private Rect handle;
    private OverlayHold hold;
    private long holdMs;
    private final Runnable holdTimer;
    private boolean holding;
    private float lastX;
    private float lastY;
    private Function0<Unit> onBack;
    private Function0<Unit> onOutside;
    private Function0<Unit> onResize;
    private Function1<? super MotionEvent, Unit> onTouch;
    private boolean ownCancel;
    private final int slop;
    private final Handler timer;
    private boolean tracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayFrame(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.holdMs = 400L;
        this.slop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.gesture = new HoldGesture(this.slop);
        this.holdTimer = new Runnable() { // from class: com.mibot.cap.phone.a11y.OverlayFrame$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.holdReached();
            }
        };
        this.timer = new Handler(Looper.getMainLooper());
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mibot.cap.phone.a11y.OverlayFrame$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                OverlayFrame._init_$lambda$0(this.f$0, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    public final Function0<Unit> getOnOutside() {
        return this.onOutside;
    }

    public final void setOnOutside(Function0<Unit> function0) {
        this.onOutside = function0;
    }

    public final Function0<Unit> getOnResize() {
        return this.onResize;
    }

    public final void setOnResize(Function0<Unit> function0) {
        this.onResize = function0;
    }

    public final Function0<Unit> getOnBack() {
        return this.onBack;
    }

    public final void setOnBack(Function0<Unit> function0) {
        this.onBack = function0;
    }

    public final Function1<MotionEvent, Unit> getOnTouch() {
        return this.onTouch;
    }

    public final void setOnTouch(Function1<? super MotionEvent, Unit> function1) {
        this.onTouch = function1;
    }

    public final OverlayDrag getDrag() {
        return this.drag;
    }

    public final void setDrag(OverlayDrag overlayDrag) {
        this.drag = overlayDrag;
    }

    public final Rect getHandle() {
        return this.handle;
    }

    public final void setHandle(Rect rect) {
        this.handle = rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(OverlayFrame this$0, View view, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
        Function0<Unit> function0;
        if ((r - l != or - ol || b - t != ob - ot) && (function0 = this$0.onResize) != null) {
            function0.invoke();
        }
    }

    public final void setHold(OverlayHold hold, long holdMs) {
        this.holdMs = holdMs;
        if (hold == this.hold) {
            return;
        }
        OverlayHold old = this.hold;
        this.hold = hold;
        this.timer.removeCallbacks(this.holdTimer);
        if (this.holding) {
            this.holding = false;
            this.tracking = false;
            if (old != null) {
                old.cancel();
            }
        }
    }

    public final void release() {
        this.timer.removeCallbacks(this.holdTimer);
        this.hold = null;
        this.holding = false;
        this.drag = null;
        this.handle = null;
        this.onResize = null;
        this.onOutside = null;
        this.onBack = null;
        this.onTouch = null;
        this.tracking = false;
        this.dragging = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent e) {
        Function1<? super MotionEvent, Unit> function1;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getActionMasked() == 4) {
            Function0<Unit> function0 = this.onOutside;
            if (function0 == null) {
                return false;
            }
            function0.invoke();
            return true;
        }
        if (e.getActionMasked() == 0 && (function1 = this.onTouch) != null) {
            function1.invoke(e);
        }
        return super.dispatchTouchEvent(e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Function0<Unit> function0 = this.onBack;
        if (function0 != null && e.getKeyCode() == 4) {
            if (e.getAction() == 1 && !e.isCanceled()) {
                function0.invoke();
            }
            return true;
        }
        return super.dispatchKeyEvent(e);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return track(e) && (this.dragging || this.holding);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return track(e);
    }

    private final boolean track(MotionEvent e) {
        boolean up;
        if (this.ownCancel) {
            return true;
        }
        OverlayDrag d = this.drag;
        OverlayHold h = this.hold;
        if (d == null && h == null) {
            this.timer.removeCallbacks(this.holdTimer);
            this.tracking = false;
            this.dragging = false;
            this.holding = false;
            return false;
        }
        switch (e.getActionMasked()) {
            case 0:
                this.downX = e.getRawX();
                this.downY = e.getRawY();
                this.lastX = e.getRawX();
                this.lastY = e.getRawY();
                Rect rect = this.handle;
                up = rect != null ? rect.contains((int) e.getX(), (int) e.getY()) : true;
                this.tracking = up;
                this.dragging = false;
                this.holding = false;
                this.gesture.down();
                this.timer.removeCallbacks(this.holdTimer);
                if (this.tracking && h != null) {
                    this.timer.postDelayed(this.holdTimer, this.holdMs);
                }
                break;
            case 1:
            case 3:
                this.timer.removeCallbacks(this.holdTimer);
                up = e.getActionMasked() == 1;
                if (this.holding) {
                    OverlayHold overlayHold = this.hold;
                    if (up) {
                        if (overlayHold != null) {
                            overlayHold.end(e.getRawX(), e.getRawY());
                        }
                    } else if (overlayHold != null) {
                        overlayHold.cancel();
                    }
                } else if (this.dragging && d != null) {
                    d.end(e.getRawX() - this.downX, e.getRawY() - this.downY);
                }
                this.tracking = false;
                this.dragging = false;
                this.holding = false;
                break;
            case 2:
                if (this.tracking) {
                    this.lastX = e.getRawX();
                    this.lastY = e.getRawY();
                    float dx = e.getRawX() - this.downX;
                    float dy = e.getRawY() - this.downY;
                    if (this.holding) {
                        OverlayHold overlayHold2 = this.hold;
                        if (overlayHold2 != null) {
                            overlayHold2.move(e.getRawX(), e.getRawY());
                        }
                    } else if (this.gesture.move((float) Math.hypot(dx, dy)) == HoldGesture.Kind.Drag) {
                        this.timer.removeCallbacks(this.holdTimer);
                        if (d != null) {
                            if (!this.dragging) {
                                this.dragging = true;
                                d.start();
                            }
                            d.move(dx, dy);
                        }
                    }
                }
                break;
        }
        return this.tracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void holdReached() {
        OverlayHold h = this.hold;
        if (h == null || !this.tracking || this.dragging || this.gesture.timeout() != HoldGesture.Kind.Hold) {
            return;
        }
        this.holding = true;
        performHapticFeedback(0);
        long now = SystemClock.uptimeMillis();
        MotionEvent cancel = MotionEvent.obtain(now, now, 3, 0.0f, 0.0f, 0);
        this.ownCancel = true;
        try {
            super.dispatchTouchEvent(cancel);
            this.ownCancel = false;
            cancel.recycle();
            h.start(this.lastX, this.lastY);
        } catch (Throwable th) {
            this.ownCancel = false;
            cancel.recycle();
            throw th;
        }
    }
}
