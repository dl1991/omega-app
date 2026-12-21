package com.mibot.cap.phone.a11y;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.app.Notification;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.mibot.MikaHost;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.teach.TeachObservation;
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.settings.AppAccessStore;
import com.mibot.teach.TeachEvents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenAccessibility.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 82\u00020\u0001:\u0003678B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J&\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ,\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010'J$\u0010(\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0014H\u0082@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-H\u0086@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020-H\u0082@¢\u0006\u0002\u0010.J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u0011012\u0006\u0010\u0016\u001a\u00020\u0017J\f\u00102\u001a\b\u0012\u0004\u0012\u00020301J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000501J\u0010\u00105\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "onServiceConnected", "", "onUnbind", "", "intent", "Landroid/content/Intent;", "onDestroy", "clearInstance", "overlayHost", "Lcom/mibot/cap/phone/a11y/OverlayHost;", "overlays", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "windowsOn", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "displayId", "", "gesture", "path", "Landroid/graphics/Path;", "durationMs", "", "(ILandroid/graphics/Path;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paths", "(ILjava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taps", "x", "", "y", "count", "holdMs", "gapMs", "(IFFIJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "strokes", "Landroid/accessibilityservice/GestureDescription$StrokeDescription;", "(ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "takeMainScreenshot", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenshotOnce", "eventsFor", "Lkotlinx/coroutines/flow/Flow;", "notificationEvents", "Lcom/mibot/core/uistate/ScreenEvent;", "windowChanges", "displayOf", "DisplayEvent", "MainShot", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ScreenAccessibility extends AccessibilityService {
    private static final int EVENT_BUFFER = 64;
    private static final long SCREENSHOT_INTERVAL_MS = 1000;
    private static final String TAG = "MikaA11y";
    private OverlayHost overlayHost;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MutableSharedFlow<DisplayEvent> events = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);
    private static final MutableSharedFlow<Unit> windowChanges = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
    private static final AtomicLong windowGeneration = new AtomicLong();
    private static final MutableSharedFlow<ScreenEvent> notifications = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);
    private static final MutableStateFlow<ScreenAccessibility> _instance = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<ScreenAccessibility> instance = FlowKt.asStateFlow(_instance);

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.ScreenAccessibility", f = "ScreenAccessibility.kt", i = {}, l = {139, 139}, m = "dispatch", n = {}, s = {})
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
            return ScreenAccessibility.this.dispatch(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$takeMainScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.ScreenAccessibility", f = "ScreenAccessibility.kt", i = {0, 1}, l = {154, TarConstants.LF_OFFSET, 157}, m = "takeMainScreenshot", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C09261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09261(Continuation<? super C09261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenAccessibility.this.takeMainScreenshot(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility$DisplayEvent;", "", "displayId", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "<init>", "(ILandroid/view/accessibility/AccessibilityEvent;)V", "getDisplayId", "()I", "getEvent", "()Landroid/view/accessibility/AccessibilityEvent;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class DisplayEvent {
        private final int displayId;
        private final AccessibilityEvent event;

        public DisplayEvent(int displayId, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.displayId = displayId;
            this.event = event;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final AccessibilityEvent getEvent() {
            return this.event;
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        AccessibilityServiceInfo info = getServiceInfo();
        if (info != null && (info.flags & 2) == 0) {
            info.flags |= 2;
            setServiceInfo(info);
        }
        _instance.setValue(this);
        Log.i(TAG, "accessibility service connected");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Log.i(TAG, "accessibility service unbound");
        clearInstance();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        clearInstance();
        super.onDestroy();
    }

    private final void clearInstance() {
        _instance.compareAndSet(this, null);
        OverlayHost overlayHost = this.overlayHost;
        if (overlayHost != null) {
            overlayHost.closeAll();
        }
        this.overlayHost = null;
    }

    public final OverlayHost overlays() {
        OverlayHost overlayHost = this.overlayHost;
        if (overlayHost != null) {
            return overlayHost;
        }
        OverlayHost it = new OverlayHost(this);
        this.overlayHost = it;
        return it;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        int displayId;
        Bundle bundle;
        CharSequence charSequence;
        Bundle bundle2;
        CharSequence charSequence2;
        int displayId2;
        TeachObservation p0;
        AppAccessStore appAccess;
        Intrinsics.checkNotNullParameter(event, "event");
        if (instance.getValue() != this) {
            return;
        }
        if (event.getEventType() == 4194304) {
            windowChanges.tryEmit(Unit.INSTANCE);
        }
        if (event.getEventType() == 4194304 || event.getEventType() == 32) {
            windowGeneration.incrementAndGet();
        }
        ComponentCallbacks2 application = getApplication();
        MikaHost app = application instanceof MikaHost ? (MikaHost) application : null;
        AppAccessState access = (app == null || (appAccess = app.getAppAccess()) == null) ? null : appAccess.current();
        if (access != null) {
            CharSequence packageName = event.getPackageName();
            if (access.denial(packageName != null ? packageName.toString() : null) != null) {
                return;
            }
        }
        if (app != null && app.getTeachReady() && app.getTeach().wantsEvents() && (displayId2 = displayOf(event)) != -1 && (p0 = TeachEvents.INSTANCE.capture(event, displayId2)) != null) {
            app.getTeach().offer(p0);
        }
        if (event.getEventType() == 64 && notifications.getSubscriptionCount().getValue().intValue() > 0) {
            Parcelable parcelableData = event.getParcelableData();
            Notification notification = parcelableData instanceof Notification ? (Notification) parcelableData : null;
            String title = (notification == null || (bundle2 = notification.extras) == null || (charSequence2 = bundle2.getCharSequence(NotificationCompat.EXTRA_TITLE)) == null) ? null : charSequence2.toString();
            String body = (notification == null || (bundle = notification.extras) == null || (charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT)) == null) ? null : charSequence.toString();
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{title, body}), StringUtils.SPACE, null, null, 0, null, null, 62, null);
            if (StringsKt.isBlank(strJoinToString$default)) {
                List<CharSequence> text = event.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                strJoinToString$default = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null);
            }
            String text2 = strJoinToString$default;
            MutableSharedFlow<ScreenEvent> mutableSharedFlow = notifications;
            CharSequence packageName2 = event.getPackageName();
            mutableSharedFlow.tryEmit(new ScreenEvent("notification", packageName2 != null ? packageName2.toString() : null, StringsKt.take(text2, 2000)));
        }
        if (events.getSubscriptionCount().getValue().intValue() == 0 || (displayId = displayOf(event)) == -1) {
            return;
        }
        events.tryEmit(new DisplayEvent(displayId, new AccessibilityEvent(event)));
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    public final List<AccessibilityWindowInfo> windowsOn(int displayId) {
        SparseArray<List<AccessibilityWindowInfo>> windowsOnAllDisplays;
        ScreenAccessibility value = instance.getValue();
        List<AccessibilityWindowInfo> list = (value == null || (windowsOnAllDisplays = value.getWindowsOnAllDisplays()) == null) ? null : windowsOnAllDisplays.get(displayId);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final Object gesture(int displayId, Path path, long durationMs, Continuation<? super Boolean> continuation) {
        return gesture(displayId, CollectionsKt.listOf(path), durationMs, continuation);
    }

    public final Object gesture(int displayId, List<? extends Path> list, long durationMs, Continuation<? super Boolean> continuation) {
        List<? extends Path> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Path it = (Path) item$iv$iv;
            destination$iv$iv.add(new GestureDescription.StrokeDescription(it, 0L, RangesKt.coerceAtLeast(durationMs, 1L)));
        }
        return dispatch(displayId, (List) destination$iv$iv, continuation);
    }

    public final Object taps(int displayId, float x, float y, int count, long holdMs, long gapMs, Continuation<? super Boolean> continuation) {
        Path $this$taps_u24lambda_u244 = new Path();
        $this$taps_u24lambda_u244.moveTo(x, y);
        Iterable $this$map$iv = RangesKt.until(0, count);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(new GestureDescription.StrokeDescription($this$taps_u24lambda_u244, ((long) item$iv$iv) * (holdMs + gapMs), RangesKt.coerceAtLeast(holdMs, 1L)));
        }
        return dispatch(displayId, (List) destination$iv$iv, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dispatch(int displayId, List<? extends GestureDescription.StrokeDescription> list, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objPassInjectedGesturesThrough;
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
                ScreenAccessibility service = instance.getValue();
                if (service == null) {
                    return Boxing.boxBoolean(false);
                }
                GestureDescription.Builder $this$dispatch_u24lambda_u246 = new GestureDescription.Builder().setDisplayId(displayId);
                List<? extends GestureDescription.StrokeDescription> $this$forEach$iv = list;
                for (Object element$iv : $this$forEach$iv) {
                    GestureDescription.StrokeDescription p0 = (GestureDescription.StrokeDescription) element$iv;
                    $this$dispatch_u24lambda_u246.addStroke(p0);
                }
                GestureDescription gesture = $this$dispatch_u24lambda_u246.build();
                OverlayHost overlayHost = service.overlayHost;
                if (overlayHost == null) {
                    anonymousClass1.label = 2;
                    Object objDispatch$send = dispatch$send(service, gesture, anonymousClass1);
                    return objDispatch$send == coroutine_suspended ? coroutine_suspended : objDispatch$send;
                }
                AnonymousClass2 anonymousClass2 = service.new AnonymousClass2(gesture, null);
                anonymousClass1.label = 1;
                objPassInjectedGesturesThrough = overlayHost.passInjectedGesturesThrough(anonymousClass2, anonymousClass1);
                if (objPassInjectedGesturesThrough == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objPassInjectedGesturesThrough = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(((Boolean) objPassInjectedGesturesThrough).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object dispatch$send(ScreenAccessibility service, GestureDescription gesture, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        if (!service.dispatchGesture(gesture, new AccessibilityService.GestureResultCallback() { // from class: com.mibot.cap.phone.a11y.ScreenAccessibility$dispatch$send$2$callback$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                Intrinsics.checkNotNullParameter(gestureDescription, "gestureDescription");
                if (cont.isActive()) {
                    CancellableContinuation<Boolean> cancellableContinuation = cont;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(true));
                }
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                Intrinsics.checkNotNullParameter(gestureDescription, "gestureDescription");
                if (cont.isActive()) {
                    CancellableContinuation<Boolean> cancellableContinuation = cont;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(false));
                }
            }
        }, null) && cont.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cont.resumeWith(Result.m13175constructorimpl(Boxing.boxBoolean(false)));
        }
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$dispatch$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.ScreenAccessibility$dispatch$2", f = "ScreenAccessibility.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ GestureDescription $gesture;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GestureDescription gestureDescription, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$gesture = gestureDescription;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ScreenAccessibility.this.new AnonymousClass2(this.$gesture, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objDispatch$send = ScreenAccessibility.dispatch$send(ScreenAccessibility.this, this.$gesture, this);
                    return objDispatch$send == coroutine_suspended ? coroutine_suspended : objDispatch$send;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;", "", "Ok", "Secure", "Failed", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot$Failed;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot$Ok;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot$Secure;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface MainShot {

        /* JADX INFO: compiled from: ScreenAccessibility.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot$Ok;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements MainShot {
            public static final int $stable = 8;
            private final Bitmap bitmap;

            public Ok(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                this.bitmap = bitmap;
            }

            public final Bitmap getBitmap() {
                return this.bitmap;
            }
        }

        /* JADX INFO: compiled from: ScreenAccessibility.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot$Secure;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Secure implements MainShot {
            public static final int $stable = 0;
            public static final Secure INSTANCE = new Secure();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Secure)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 249661724;
            }

            public String toString() {
                return "Secure";
            }

            private Secure() {
            }
        }

        /* JADX INFO: compiled from: ScreenAccessibility.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot$Failed;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$MainShot;", "code", "", "<init>", "(I)V", "getCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements MainShot {
            public static final int $stable = 0;
            private final int code;

            public static /* synthetic */ Failed copy$default(Failed failed, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = failed.code;
                }
                return failed.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCode() {
                return this.code;
            }

            public final Failed copy(int code) {
                return new Failed(code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.code == ((Failed) other).code;
            }

            public int hashCode() {
                return Integer.hashCode(this.code);
            }

            public String toString() {
                return "Failed(code=" + this.code + ")";
            }

            public Failed(int code) {
                this.code = code;
            }

            public final int getCode() {
                return this.code;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object takeMainScreenshot(Continuation<? super MainShot> continuation) {
        C09261 c09261;
        ScreenAccessibility screenAccessibility;
        Object objScreenshotOnce;
        MainShot first;
        Object objScreenshotOnce2;
        if (continuation instanceof C09261) {
            c09261 = (C09261) continuation;
            if ((c09261.label & Integer.MIN_VALUE) != 0) {
                c09261.label -= Integer.MIN_VALUE;
            } else {
                c09261 = new C09261(continuation);
            }
        } else {
            c09261 = new C09261(continuation);
        }
        Object $result = c09261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09261.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                screenAccessibility = this;
                c09261.L$0 = screenAccessibility;
                c09261.label = 1;
                objScreenshotOnce = screenAccessibility.screenshotOnce(c09261);
                if (objScreenshotOnce == coroutine_suspended) {
                    return coroutine_suspended;
                }
                first = (MainShot) objScreenshotOnce;
                if ((first instanceof MainShot.Failed) || ((MainShot.Failed) first).getCode() != 3) {
                    return first;
                }
                c09261.L$0 = screenAccessibility;
                c09261.label = 2;
                if (DelayKt.delay(1000L, c09261) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c09261.L$0 = null;
                c09261.label = 3;
                objScreenshotOnce2 = screenAccessibility.screenshotOnce(c09261);
                if (objScreenshotOnce2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objScreenshotOnce2;
            case 1:
                screenAccessibility = (ScreenAccessibility) c09261.L$0;
                ResultKt.throwOnFailure($result);
                objScreenshotOnce = $result;
                first = (MainShot) objScreenshotOnce;
                if (first instanceof MainShot.Failed) {
                    break;
                }
                return first;
            case 2:
                screenAccessibility = (ScreenAccessibility) c09261.L$0;
                ResultKt.throwOnFailure($result);
                c09261.L$0 = null;
                c09261.label = 3;
                objScreenshotOnce2 = screenAccessibility.screenshotOnce(c09261);
                if (objScreenshotOnce2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objScreenshotOnce2;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object screenshotOnce(Continuation<? super MainShot> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        ScreenAccessibility service = (ScreenAccessibility) instance.getValue();
        if (service == null) {
            Result.Companion companion = Result.INSTANCE;
            cont.resumeWith(Result.m13175constructorimpl(new MainShot.Failed(2)));
        } else {
            service.takeScreenshot(0, service.getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.mibot.cap.phone.a11y.ScreenAccessibility$screenshotOnce$2$1
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult result) {
                    Object objM13175constructorimpl;
                    Bitmap bitmapCopy;
                    Intrinsics.checkNotNullParameter(result, "result");
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        ScreenAccessibility$screenshotOnce$2$1 screenAccessibility$screenshotOnce$2$1 = this;
                        HardwareBuffer hardwareBuffer = result.getHardwareBuffer();
                        try {
                            HardwareBuffer buffer = hardwareBuffer;
                            Bitmap hw = Bitmap.wrapHardwareBuffer(buffer, result.getColorSpace());
                            if (hw == null) {
                                AutoCloseableKt.closeFinally(hardwareBuffer, null);
                                bitmapCopy = null;
                            } else {
                                bitmapCopy = hw.copy(Bitmap.Config.ARGB_8888, false);
                                hw.recycle();
                                AutoCloseableKt.closeFinally(hardwareBuffer, null);
                            }
                            objM13175constructorimpl = Result.m13175constructorimpl(bitmapCopy);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AutoCloseableKt.closeFinally(hardwareBuffer, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                    Bitmap shot = (Bitmap) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                    if (cont.isActive()) {
                        CancellableContinuation<ScreenAccessibility.MainShot> cancellableContinuation = cont;
                        ScreenAccessibility.MainShot.Failed ok = shot != null ? new ScreenAccessibility.MainShot.Ok(shot) : new ScreenAccessibility.MainShot.Failed(1);
                        Result.Companion companion4 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m13175constructorimpl(ok));
                    }
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    boolean secure = Build.VERSION.SDK_INT >= 34 && errorCode == 6;
                    if (cont.isActive()) {
                        CancellableContinuation<ScreenAccessibility.MainShot> cancellableContinuation = cont;
                        Result.Companion companion2 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m13175constructorimpl(secure ? ScreenAccessibility.MainShot.Secure.INSTANCE : new ScreenAccessibility.MainShot.Failed(errorCode)));
                    }
                }
            });
        }
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Flow<AccessibilityEvent> eventsFor(final int displayId) {
        final Flow $this$filter$iv = events;
        final Flow<DisplayEvent> flow = new Flow<DisplayEvent>() { // from class: com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ int $displayId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1$2", f = "ScreenAccessibility.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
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

                public AnonymousClass2(FlowCollector flowCollector, int i) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$displayId$inlined = i;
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
                            FlowCollector $this$filter_u24lambda_u240 = this.$this_unsafeFlow;
                            ScreenAccessibility.DisplayEvent it = (ScreenAccessibility.DisplayEvent) value;
                            if (it.getDisplayId() == this.$displayId$inlined) {
                                anonymousClass1.label = 1;
                                if ($this$filter_u24lambda_u240.emit(value, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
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
            public Object collect(FlowCollector<? super ScreenAccessibility.DisplayEvent> flowCollector, Continuation $completion) {
                Object objCollect = $this$filter$iv.collect(new AnonymousClass2(flowCollector, displayId), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        return new Flow<AccessibilityEvent>() { // from class: com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mibot.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1$2", f = "ScreenAccessibility.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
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
                            ScreenAccessibility.DisplayEvent it = (ScreenAccessibility.DisplayEvent) value;
                            AccessibilityEvent event = it.getEvent();
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(event, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super AccessibilityEvent> flowCollector, Continuation $completion) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow<ScreenEvent> notificationEvents() {
        return notifications;
    }

    public final Flow<Unit> windowChanges() {
        return windowChanges;
    }

    private final int displayOf(AccessibilityEvent event) {
        if (Build.VERSION.SDK_INT >= 33) {
            return event.getDisplayId();
        }
        int windowId = event.getWindowId();
        if (windowId == -1) {
            return -1;
        }
        SparseArray<List<AccessibilityWindowInfo>> windowsOnAllDisplays = getWindowsOnAllDisplays();
        Intrinsics.checkNotNullExpressionValue(windowsOnAllDisplays, "getWindowsOnAllDisplays(...)");
        int size = windowsOnAllDisplays.size();
        for (int i = 0; i < size; i++) {
            Iterable iterableValueAt = windowsOnAllDisplays.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(iterableValueAt, "valueAt(...)");
            Iterable $this$any$iv = iterableValueAt;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    AccessibilityWindowInfo it = (AccessibilityWindowInfo) element$iv;
                    if (it.getId() == windowId) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return windowsOnAllDisplays.keyAt(i);
            }
        }
        return -1;
    }

    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/mibot/cap/phone/a11y/ScreenAccessibility$Companion;", "", "<init>", "()V", "EVENT_BUFFER", "", "SCREENSHOT_INTERVAL_MS", "", "events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility$DisplayEvent;", "windowChanges", "", "windowGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "notifications", "Lcom/mibot/core/uistate/ScreenEvent;", "TAG", "", "_instance", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", "instance", "Lkotlinx/coroutines/flow/StateFlow;", "getInstance", "()Lkotlinx/coroutines/flow/StateFlow;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long windowGeneration() {
            return ScreenAccessibility.windowGeneration.get();
        }

        public final StateFlow<ScreenAccessibility> getInstance() {
            return ScreenAccessibility.instance;
        }
    }
}
