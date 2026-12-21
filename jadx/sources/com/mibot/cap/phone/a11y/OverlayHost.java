package com.mibot.cap.phone.a11y;

import android.graphics.Insets;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityWindowInfo;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.mibot.i18n.AppLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\b\u0014¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010\u001cJ2\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0!\u0012\u0006\u0012\u0004\u0018\u00010\u00010 H\u0086@¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0010J\r\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\bH\u0000¢\u0006\u0002\b)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayHost;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "<init>", "(Lcom/mibot/cap/phone/a11y/ScreenAccessibility;)V", "windows", "", "Lcom/mibot/cap/phone/a11y/OverlayWindow;", "injectedGestures", "Lcom/mibot/cap/phone/a11y/InjectedGestures;", AbstractCircuitBreaker.PROPERTY_NAME, "placement", "Lcom/mibot/cap/phone/a11y/OverlayPlacement;", "onOutside", "Lkotlin/Function0;", "", "touchable", "", "content", "Landroidx/compose/runtime/Composable;", "(Lcom/mibot/cap/phone/a11y/OverlayPlacement;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;)Lcom/mibot/cap/phone/a11y/OverlayWindow;", "area", "Lcom/mibot/cap/phone/a11y/OverlayArea;", "imeTop", "Lkotlinx/coroutines/flow/Flow;", "", "readImeTop", "()Ljava/lang/Integer;", "passInjectedGesturesThrough", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeAll", "wm", "Landroid/view/WindowManager;", "wm$app_githubDebug", "forget", "window", "forget$app_githubDebug", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayHost {

    @Deprecated
    public static final int FALLBACK_INSET_DP = 24;

    @Deprecated
    public static final String TAG = "MikaOverlay";
    private final InjectedGestures injectedGestures;
    private final ScreenAccessibility service;
    private final List<OverlayWindow> windows;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public OverlayHost(ScreenAccessibility service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.windows = new ArrayList();
        this.injectedGestures = new InjectedGestures(new Function1() { // from class: com.mibot.cap.phone.a11y.OverlayHost$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OverlayHost.injectedGestures$lambda$1(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit injectedGestures$lambda$1(OverlayHost this$0, final boolean isolate) throws Throwable {
        InjectedGesturesKt.forEachGestureWindow(CollectionsKt.toList(this$0.windows), new Function1() { // from class: com.mibot.cap.phone.a11y.OverlayHost$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OverlayHost.injectedGestures$lambda$1$lambda$0(isolate, (OverlayWindow) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit injectedGestures$lambda$1$lambda$0(boolean $isolate, OverlayWindow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.isolateInjectedGestures$app_githubDebug($isolate);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OverlayWindow open$default(OverlayHost overlayHost, OverlayPlacement overlayPlacement, Function0 function0, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return overlayHost.open(overlayPlacement, function0, z, function2);
    }

    public final OverlayWindow open(OverlayPlacement placement, Function0<Unit> onOutside, boolean touchable, Function2<? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(content, "content");
        OverlayOwners owners = new OverlayOwners();
        OverlayFrame $this$open_u24lambda_u243 = new OverlayFrame(this.service);
        ViewTreeLifecycleOwner.set($this$open_u24lambda_u243, owners);
        ViewTreeSavedStateRegistryOwner.set($this$open_u24lambda_u243, owners);
        ViewTreeViewModelStoreOwner.set($this$open_u24lambda_u243, owners);
        ComposeView $this$open_u24lambda_u243_u24lambda_u242 = new ComposeView(AppLanguage.INSTANCE.wrap(this.service), null, 0, 6, null);
        $this$open_u24lambda_u243_u24lambda_u242.setContent(content);
        $this$open_u24lambda_u243.addView($this$open_u24lambda_u243_u24lambda_u242, new FrameLayout.LayoutParams(-2, -2));
        $this$open_u24lambda_u243.setOnOutside(onOutside);
        WindowManager.LayoutParams $this$open_u24lambda_u244 = new WindowManager.LayoutParams(-2, -2, 2032, 262440 | ((!touchable || this.injectedGestures.getIsolated()) ? 16 : 0), -3);
        $this$open_u24lambda_u244.setFitInsetsTypes(0);
        $this$open_u24lambda_u244.layoutInDisplayCutoutMode = 3;
        OverlayHostKt.place($this$open_u24lambda_u244, placement);
        OverlayWindow window = new OverlayWindow(this, $this$open_u24lambda_u243, $this$open_u24lambda_u244, owners, touchable);
        owners.start();
        try {
            wm$app_githubDebug().addView($this$open_u24lambda_u243, $this$open_u24lambda_u244);
            this.windows.add(window);
            return window;
        } catch (RuntimeException e) {
            Log.w(TAG, "overlay unavailable", e);
            owners.destroy();
            return null;
        }
    }

    public final OverlayArea area() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OverlayHost $this$area_u24lambda_u245 = this;
            WindowMetrics m = $this$area_u24lambda_u245.wm$app_githubDebug().getCurrentWindowMetrics();
            Intrinsics.checkNotNullExpressionValue(m, "getCurrentWindowMetrics(...)");
            Insets i = m.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(i, "getInsetsIgnoringVisibility(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(new OverlayArea(m.getBounds().width(), m.getBounds().height(), i.left, i.top, i.right, i.bottom));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            DisplayMetrics d = this.service.getResources().getDisplayMetrics();
            int bar = (int) (24 * d.density);
            objM13175constructorimpl = new OverlayArea(d.widthPixels, d.heightPixels, 0, bar, 0, bar, 20, null);
        }
        return (OverlayArea) objM13175constructorimpl;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.OverlayHost$imeTop$1, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.OverlayHost$imeTop$1", f = "OverlayHost.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    FlowCollector $this$onStart = (FlowCollector) this.L$0;
                    this.label = 1;
                    if ($this$onStart.emit(Unit.INSTANCE, this) == coroutine_suspended) {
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

    public final Flow<Integer> imeTop() {
        final Flow $this$map$iv = FlowKt.onStart(this.service.windowChanges(), new AnonymousClass1(null));
        return FlowKt.distinctUntilChanged(new Flow<Integer>() { // from class: com.mibot.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ OverlayHost this$0;

                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mibot.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1$2", f = "OverlayHost.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, OverlayHost overlayHost) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = overlayHost;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Integer imeTop = this.this$0.readImeTop();
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(imeTop, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv.collect(new AnonymousClass2(flowCollector, this), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    public final Integer readImeTop() {
        Object objM13175constructorimpl;
        Object element$iv;
        Integer numValueOf;
        AccessibilityWindowInfo it;
        try {
            Result.Companion companion = Result.INSTANCE;
            OverlayHost $this$readImeTop_u24lambda_u2411 = this;
            Iterable windows = $this$readImeTop_u24lambda_u2411.service.getWindows();
            Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
            Iterable $this$firstOrNull$iv = windows;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (AccessibilityWindowInfo) element$iv;
            } while (!(it.getType() == 2));
            AccessibilityWindowInfo w = (AccessibilityWindowInfo) element$iv;
            if (w != null) {
                Rect p0 = new Rect();
                w.getBoundsInScreen(p0);
                if (p0.isEmpty()) {
                    p0 = null;
                }
                if (p0 != null) {
                    numValueOf = Integer.valueOf(p0.top);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(numValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final <T> Object passInjectedGesturesThrough(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return this.injectedGestures.passThrough(function1, continuation);
    }

    public final void closeAll() {
        Iterable $this$forEach$iv = CollectionsKt.toList(this.windows);
        for (Object element$iv : $this$forEach$iv) {
            OverlayWindow p0 = (OverlayWindow) element$iv;
            p0.close();
        }
    }

    public final WindowManager wm$app_githubDebug() {
        Object systemService = this.service.getSystemService(WindowManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        return (WindowManager) systemService;
    }

    public final void forget$app_githubDebug(OverlayWindow window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.windows.remove(window);
    }

    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayHost$Companion;", "", "<init>", "()V", "TAG", "", "FALLBACK_INSET_DP", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
