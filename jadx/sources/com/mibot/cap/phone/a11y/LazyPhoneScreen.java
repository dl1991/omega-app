package com.mibot.cap.phone.a11y;

import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.AfterTaskMarks;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppWait;
import com.mibot.core.uistate.OpenedElsewhere;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import com.mibot.core.uistate.SystemCommandResult;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WebInfo;
import com.mibot.core.uistate.WheelOutcome;
import com.mibot.core.visual.FrameGrid;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: LazyPhoneScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0001\u007fB\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012.\u0010\u0005\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006\u0012$\b\u0002\u0010\f\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006\u0012\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0082@¢\u0006\u0002\u0010\u001eJ\b\u0010 \u001a\u00020!H\u0002J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010&J&\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010)J(\u0010*\u001a\u00020+2\u0006\u0010$\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J,\u0010/\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u00102J\u001e\u00103\u001a\u00020#2\u0006\u0010$\u001a\u00020\n2\u0006\u00104\u001a\u00020\nH\u0096@¢\u0006\u0002\u00105J\u0016\u00106\u001a\u0002072\u0006\u00100\u001a\u000208H\u0096@¢\u0006\u0002\u00109J&\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\nH\u0096@¢\u0006\u0002\u00102J\u000e\u0010?\u001a\u00020@H\u0096@¢\u0006\u0002\u0010\u001eJ\u000e\u0010A\u001a\u00020@H\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010B\u001a\u0004\u0018\u00010CH\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010D\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010F\u001a\u00020#2\u0006\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\nH\u0096@¢\u0006\u0002\u00105J\u001e\u0010G\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020#2\u0006\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\nH\u0096@¢\u0006\u0002\u00105J\u001e\u0010L\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010JJ*\u0010M\u001a\u00020#2\b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u00104\u001a\u00020\nH\u0096@¢\u0006\u0002\u00102J\"\u0010N\u001a\u00020#2\b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010=\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u00105J&\u0010O\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u00032\u0006\u00104\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010PJ\u001e\u0010Q\u001a\u00020#2\u0006\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010JJ*\u0010R\u001a\u00020#2\b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010S\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010TJ6\u0010U\u001a\u00020#2\u0006\u0010V\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u00032\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020-H\u0096@¢\u0006\u0002\u0010[J\u0016\u0010\\\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020^H\u0096@¢\u0006\u0002\u0010_J6\u0010`\u001a\u00020#2\u001e\u0010a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t0\b0\b2\u0006\u0010Z\u001a\u00020-H\u0096@¢\u0006\u0002\u0010bJ\u000e\u0010c\u001a\u00020#H\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010d\u001a\u00020#2\u0006\u0010e\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010fJ\u0016\u0010g\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010hJ\u0016\u0010i\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010hJ(\u0010j\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010\n2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010lJ*\u0010m\u001a\u0004\u0018\u00010n2\u0006\u0010o\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010lJ6\u0010p\u001a\b\u0012\u0004\u0012\u00020n0\b2\u0006\u0010o\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010Z\u001a\u00020-2\u0006\u0010q\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010rJ\u0018\u0010s\u001a\u0004\u0018\u00010t2\u0006\u0010u\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010vJ \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\bH\u0096@¢\u0006\u0002\u0010\u001eJ \u0010w\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b0xH\u0096@¢\u0006\u0002\u0010\u001eJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010y\u001a\u0004\u0018\u00010zH\u0096@¢\u0006\u0002\u0010\u001eJ\u000e\u0010{\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010|\u001a\u0004\u0018\u00010}H\u0096@¢\u0006\u0002\u0010\u001eJ\b\u0010~\u001a\u00020@H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\u0005\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R,\u0010\f\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R&\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0080\u0001"}, d2 = {"Lcom/mibot/cap/phone/a11y/LazyPhoneScreen;", "Lcom/mibot/core/uistate/ScreenPort;", "width", "", "height", "listApps", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/Pair;", "", "", "appCopies", "Lcom/mibot/core/uistate/AppCopy;", "acquire", "<init>", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "port", "afterTask", "Lcom/mibot/core/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/mibot/core/uistate/AfterTaskMarks;", "acquired", "", "getAcquired", "()Z", "built", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastProblem", "unavailable", "Lcom/mibot/core/uistate/ActionResult$Failed;", "openApp", "Lcom/mibot/core/uistate/ActionResult;", "packageName", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "Lcom/mibot/core/uistate/AppWait;", "timeoutMs", "", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemAction", "Lcom/mibot/core/uistate/SystemActionResult;", "Lcom/mibot/core/uistate/SystemAction;", "(Lcom/mibot/core/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/mibot/core/uistate/WheelOutcome;", "ref", "snapshotId", "value", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "peek", "screenshotPng", "", "readVisibleText", "Lcom/mibot/core/uistate/VisibleTextLine;", "tapRef", "tapXY", "x", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitStable", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/mibot/core/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/mibot/core/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "otherProfiles", "", "checkScreen", "Lcom/mibot/core/uistate/ScreenCheck;", "isProtected", "frameGrid", "Lcom/mibot/core/visual/FrameGrid;", "empty", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class LazyPhoneScreen implements ScreenPort {
    public static final String PHONE_UNAVAILABLE = "phone_unavailable";
    private final Function1<Continuation<? super ScreenPort>, Object> acquire;
    private final AfterTaskMarks afterTask;
    private final Function1<Continuation<? super List<AppCopy>>, Object> appCopies;
    private final int height;
    private volatile String lastProblem;
    private final Function1<Continuation<? super List<Pair<String, String>>>, Object> listApps;
    private final Mutex lock;
    private volatile ScreenPort port;
    private final int width;
    public static final int $stable = 8;
    private static final ActionResult.Failed NO_APP_OPEN = new ActionResult.Failed("no_app_open", (String) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$appCopies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0}, l = {114, 114}, m = "appCopies", n = {"this"}, s = {"L$0"})
    static final class C00811 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00811(Continuation<? super C00811> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.appCopies((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$awaitAppFree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {65}, m = "awaitAppFree", n = {}, s = {})
    static final class C00821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00821(Continuation<? super C00821> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.awaitAppFree(null, null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$awaitChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {94, 94}, m = "awaitChange", n = {}, s = {})
    static final class C00831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00831(Continuation<? super C00831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.awaitChange(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$back$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {91}, m = "back", n = {}, s = {})
    static final class C00841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00841(Continuation<? super C00841> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.back((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$built$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 1, 1}, l = {132, 47}, m = "built", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C00851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00851(Continuation<? super C00851> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.built((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$clearAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {86}, m = "clearAt", n = {}, s = {})
    static final class C00861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00861(Continuation<? super C00861> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.clearAt(0, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$clearText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {84}, m = "clearText", n = {}, s = {})
    static final class C00871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00871(Continuation<? super C00871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.clearText(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$doubleTapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {81}, m = "doubleTapRef", n = {}, s = {})
    static final class C00881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.doubleTapRef(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$doubleTapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {82}, m = "doubleTapXY", n = {}, s = {})
    static final class C00891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00891(Continuation<? super C00891> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.doubleTapXY(0, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$gesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {AndroidScreen.SYSTEM_ACTION_REQUEST}, m = "gesture", n = {}, s = {})
    static final class C00901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00901(Continuation<? super C00901> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.gesture(null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$idleScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {89}, m = "idleScroll", n = {}, s = {})
    static final class C00911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00911(Continuation<? super C00911> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.idleScroll(0.0d, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$isProtected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {116}, m = "isProtected", n = {}, s = {})
    static final class C00921 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00921(Continuation<? super C00921> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.isProtected((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$listApps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0}, l = {111, 111}, m = "listApps", n = {"this"}, s = {"L$0"})
    static final class C00931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00931(Continuation<? super C00931> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.listApps((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$nextEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {97, 98, 99}, m = "nextEvent", n = {"kind", "packageName", "timeoutMs", "kind", "packageName", "screen", "timeoutMs"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class C00941 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.nextEvent(null, null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$openApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 1}, l = {60, 60}, m = "openApp", n = {"this", "packageName", "cold", "this"}, s = {"L$0", "L$1", "Z$0", "L$0"})
    static final class C00951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00951(Continuation<? super C00951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.openApp(null, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$openAppCopy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 0, 1}, l = {62, 62}, m = "openAppCopy", n = {"this", "packageName", "userId", "cold", "this"}, s = {"L$0", "L$1", "I$0", "Z$0", "L$0"})
    static final class C00961 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00961(Continuation<? super C00961> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.openAppCopy(null, 0, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$openLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 0, 1}, l = {67, 67}, m = "openLink", n = {"this", "action", "uri", "packageName", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C00971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00971(Continuation<? super C00971> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.openLink(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$otherProfiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {113}, m = "otherProfiles", n = {}, s = {})
    static final class C00981 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00981(Continuation<? super C00981> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.otherProfiles((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0}, l = {76}, m = "peek", n = {"this"}, s = {"L$0"})
    static final class C00991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00991(Continuation<? super C00991> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.peek((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$pressKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {92}, m = "pressKey", n = {}, s = {})
    static final class C01001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.pressKey(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {87}, m = "scroll", n = {}, s = {})
    static final class C01011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01011(Continuation<? super C01011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.scroll(null, null, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$setWheel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {71}, m = "setWheel", n = {}, s = {})
    static final class C01021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01021(Continuation<? super C01021> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.setWheel(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$shareText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 1}, l = {68, 68}, m = "shareText", n = {"this", "packageName", "text", "this"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C01031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01031(Continuation<? super C01031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.shareText(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0}, l = {75}, m = "snapshot", n = {"this"}, s = {"L$0"})
    static final class C01041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01041(Continuation<? super C01041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.snapshot((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {88}, m = "swipe", n = {}, s = {})
    static final class C01051 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01051(Continuation<? super C01051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.swipe(0, 0, 0, 0, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$systemAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 1}, l = {69, 69}, m = "systemAction", n = {"this", "action", "this"}, s = {"L$0", "L$1", "L$0"})
    static final class C01061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01061(Continuation<? super C01061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.systemAction(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$systemCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 1, 1}, l = {107, 108, 109}, m = "systemCommand", n = {"command", "command", "screen"}, s = {"L$0", "L$0", "L$1"})
    static final class C01071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01071(Continuation<? super C01071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.systemCommand(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$tapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {79}, m = "tapRef", n = {}, s = {})
    static final class C01081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01081(Continuation<? super C01081> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.tapRef(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$tapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {WheelDriver.MAX_STEPS}, m = "tapXY", n = {}, s = {})
    static final class C01091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01091(Continuation<? super C01091> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.tapXY(0, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$typeAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {85}, m = "typeAt", n = {}, s = {})
    static final class C01101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01101(Continuation<? super C01101> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.typeAt(0, 0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {83}, m = "typeText", n = {}, s = {})
    static final class C01111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01111(Continuation<? super C01111> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.typeText(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$waitFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {95}, m = "waitFor", n = {}, s = {})
    static final class C01121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01121(Continuation<? super C01121> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.waitFor(null, null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$waitStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {93}, m = "waitStable", n = {}, s = {})
    static final class C01131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01131(Continuation<? super C01131> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.waitStable(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$watchEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {102, 103, 104}, m = "watchEvents", n = {"kind", "packageName", "durationMs", "maxEvents", "kind", "packageName", "screen", "durationMs", "maxEvents"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0", "I$0"})
    static final class C01141 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01141(Continuation<? super C01141> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.watchEvents(null, null, 0L, 0, (Continuation) this);
        }
    }

    public LazyPhoneScreen(int width, int height, Function1<? super Continuation<? super List<Pair<String, String>>>, ? extends Object> function1, Function1<? super Continuation<? super List<AppCopy>>, ? extends Object> function2, Function1<? super Continuation<? super ScreenPort>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(function1, "listApps");
        Intrinsics.checkNotNullParameter(function2, "appCopies");
        Intrinsics.checkNotNullParameter(function3, "acquire");
        this.width = width;
        this.height = height;
        this.listApps = function1;
        this.appCopies = function2;
        this.acquire = function3;
        this.lock = MutexKt.Mutex$default(false, 1, (Object) null);
        this.afterTask = new AfterTaskMarks();
    }

    public /* synthetic */ LazyPhoneScreen(int i, int i2, Function1 function1, Function1 function2, Function1 function3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Function1 anonymousClass1;
        if ((i3 & 8) == 0) {
            anonymousClass1 = function2;
        } else {
            anonymousClass1 = new AnonymousClass1(null);
        }
        this(i, i2, function1, anonymousClass1, function3);
    }

    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return ScreenPort.DefaultImpls.bulkCalendarInsert(this, list, continuation);
    }

    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        return ScreenPort.DefaultImpls.checkAppAccess(this, continuation);
    }

    public AppAccessPolicy getAppAccess() {
        return ScreenPort.DefaultImpls.getAppAccess(this);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.LazyPhoneScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/AppCopy;"}, k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.LazyPhoneScreen$1", f = "LazyPhoneScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super List<? extends AppCopy>>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invoke(Continuation<? super List<AppCopy>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return CollectionsKt.emptyList();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public AfterTaskMarks getAfterTask() {
        return this.afterTask;
    }

    public final boolean getAcquired() {
        return this.port != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object built(Continuation<? super ScreenPort> continuation) throws Throwable {
        C00851 c00851;
        LazyPhoneScreen lazyPhoneScreen;
        LazyPhoneScreen lazyPhoneScreen2;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        ScreenPort screenPort;
        PhoneUnavailable e;
        LazyPhoneScreen lazyPhoneScreen3;
        int $i$f$withLock;
        Object objInvoke;
        if (continuation instanceof C00851) {
            c00851 = (C00851) continuation;
            if ((c00851.label & Integer.MIN_VALUE) != 0) {
                c00851.label -= Integer.MIN_VALUE;
            } else {
                c00851 = new C00851(continuation);
            }
        } else {
            c00851 = new C00851(continuation);
        }
        Object $result = c00851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00851.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv2 = this.lock;
                    c00851.L$0 = this;
                    c00851.L$1 = $this$withLock_u24default$iv2;
                    c00851.label = 1;
                    if ($this$withLock_u24default$iv2.lock((Object) null, c00851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyPhoneScreen = this;
                    lazyPhoneScreen2 = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    owner$iv = null;
                    try {
                        screenPort = lazyPhoneScreen.port;
                        if (screenPort == null) {
                            try {
                                Function1<Continuation<? super ScreenPort>, Object> function1 = lazyPhoneScreen.acquire;
                                c00851.L$0 = lazyPhoneScreen;
                                c00851.L$1 = $this$withLock_u24default$iv;
                                c00851.label = 2;
                                objInvoke = function1.invoke(c00851);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyPhoneScreen3 = lazyPhoneScreen2;
                                $i$f$withLock = 0;
                                ScreenPort it = (ScreenPort) objInvoke;
                                lazyPhoneScreen.port = it;
                                screenPort = (ScreenPort) objInvoke;
                            } catch (PhoneUnavailable e2) {
                                e = e2;
                                lazyPhoneScreen3 = lazyPhoneScreen2;
                                $i$f$withLock = 0;
                                lazyPhoneScreen.lastProblem = e.getHint();
                                screenPort = null;
                            } catch (CancellationException e3) {
                                throw e3;
                            }
                        }
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return screenPort;
                    } catch (Throwable th) {
                        th = th;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw th;
                    }
                case 1:
                    lazyPhoneScreen2 = null;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c00851.L$1;
                    lazyPhoneScreen = (LazyPhoneScreen) c00851.L$0;
                    ResultKt.throwOnFailure($result);
                    screenPort = lazyPhoneScreen.port;
                    if (screenPort == null) {
                        Function1<Continuation<? super ScreenPort>, Object> function2 = lazyPhoneScreen.acquire;
                        c00851.L$0 = lazyPhoneScreen;
                        c00851.L$1 = $this$withLock_u24default$iv;
                        c00851.label = 2;
                        objInvoke = function2.invoke(c00851);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lazyPhoneScreen3 = lazyPhoneScreen2;
                        $i$f$withLock = 0;
                        ScreenPort it2 = (ScreenPort) objInvoke;
                        lazyPhoneScreen.port = it2;
                        screenPort = (ScreenPort) objInvoke;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return screenPort;
                case 2:
                    lazyPhoneScreen3 = null;
                    $i$f$withLock = 0;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c00851.L$1;
                    lazyPhoneScreen = (LazyPhoneScreen) c00851.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objInvoke = $result;
                        ScreenPort it3 = (ScreenPort) objInvoke;
                        lazyPhoneScreen.port = it3;
                        screenPort = (ScreenPort) objInvoke;
                    } catch (PhoneUnavailable e4) {
                        e = e4;
                        lazyPhoneScreen.lastProblem = e.getHint();
                        screenPort = null;
                    } catch (CancellationException e5) {
                        throw e5;
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return screenPort;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final ActionResult.Failed unavailable() {
        return new ActionResult.Failed(PHONE_UNAVAILABLE, this.lastProblem);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object openApp(String packageName, boolean cold, Continuation<? super ActionResult> continuation) throws Throwable {
        C00951 c00951;
        LazyPhoneScreen lazyPhoneScreen;
        Object objBuilt;
        String str;
        boolean cold2;
        ScreenPort screenPort;
        Object objOpenApp;
        ActionResult actionResult;
        if (continuation instanceof C00951) {
            c00951 = (C00951) continuation;
            if ((c00951.label & Integer.MIN_VALUE) != 0) {
                c00951.label -= Integer.MIN_VALUE;
            } else {
                c00951 = new C00951(continuation);
            }
        } else {
            c00951 = new C00951(continuation);
        }
        Object $result = c00951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00951.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                c00951.L$0 = lazyPhoneScreen;
                c00951.L$1 = packageName;
                c00951.Z$0 = cold;
                c00951.label = 1;
                objBuilt = lazyPhoneScreen.built(c00951);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = packageName;
                cold2 = cold;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    boolean z = cold2;
                    c00951.L$0 = lazyPhoneScreen;
                    c00951.L$1 = null;
                    c00951.label = 2;
                    objOpenApp = screenPort.openApp(str, z, c00951);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenApp;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 1:
                cold2 = c00951.Z$0;
                str = (String) c00951.L$1;
                lazyPhoneScreen = (LazyPhoneScreen) c00951.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    if (cold2) {
                    }
                    c00951.L$0 = lazyPhoneScreen;
                    c00951.L$1 = null;
                    c00951.label = 2;
                    objOpenApp = screenPort.openApp(str, z, c00951);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenApp;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 2:
                LazyPhoneScreen lazyPhoneScreen2 = (LazyPhoneScreen) c00951.L$0;
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = lazyPhoneScreen2;
                objOpenApp = $result;
                actionResult = (ActionResult) objOpenApp;
                if (actionResult != null) {
                    return actionResult;
                }
                return lazyPhoneScreen.unavailable();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object openAppCopy(String packageName, int userId, boolean cold, Continuation<? super ActionResult> continuation) throws Throwable {
        C00961 c00961;
        LazyPhoneScreen lazyPhoneScreen;
        Object objBuilt;
        String str;
        boolean cold2;
        ScreenPort screenPort;
        Object objOpenAppCopy;
        ActionResult actionResult;
        if (continuation instanceof C00961) {
            c00961 = (C00961) continuation;
            if ((c00961.label & Integer.MIN_VALUE) != 0) {
                c00961.label -= Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuation);
            }
        } else {
            c00961 = new C00961(continuation);
        }
        Object $result = c00961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00961.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                c00961.L$0 = lazyPhoneScreen;
                c00961.L$1 = packageName;
                c00961.I$0 = userId;
                c00961.Z$0 = cold;
                c00961.label = 1;
                objBuilt = lazyPhoneScreen.built(c00961);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = packageName;
                cold2 = cold;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    boolean z = cold2;
                    c00961.L$0 = lazyPhoneScreen;
                    c00961.L$1 = null;
                    c00961.label = 2;
                    objOpenAppCopy = screenPort.openAppCopy(str, userId, z, c00961);
                    if (objOpenAppCopy == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenAppCopy;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 1:
                cold2 = c00961.Z$0;
                userId = c00961.I$0;
                str = (String) c00961.L$1;
                lazyPhoneScreen = (LazyPhoneScreen) c00961.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    if (cold2) {
                    }
                    c00961.L$0 = lazyPhoneScreen;
                    c00961.L$1 = null;
                    c00961.label = 2;
                    objOpenAppCopy = screenPort.openAppCopy(str, userId, z, c00961);
                    if (objOpenAppCopy == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenAppCopy;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 2:
                LazyPhoneScreen lazyPhoneScreen2 = (LazyPhoneScreen) c00961.L$0;
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = lazyPhoneScreen2;
                objOpenAppCopy = $result;
                actionResult = (ActionResult) objOpenAppCopy;
                if (actionResult != null) {
                    return actionResult;
                }
                return lazyPhoneScreen.unavailable();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object awaitAppFree(String packageName, Integer userId, long timeoutMs, Continuation<? super AppWait> continuation) {
        C00821 c00821;
        Object objAwaitAppFree;
        AppWait appWait;
        if (continuation instanceof C00821) {
            c00821 = (C00821) continuation;
            if ((c00821.label & Integer.MIN_VALUE) != 0) {
                c00821.label -= Integer.MIN_VALUE;
            } else {
                c00821 = new C00821(continuation);
            }
        } else {
            c00821 = new C00821(continuation);
        }
        Object $result = c00821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00821.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00821.label = 1;
                    objAwaitAppFree = screenPort.awaitAppFree(packageName, userId, timeoutMs, c00821);
                    if (objAwaitAppFree == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appWait = (AppWait) objAwaitAppFree;
                    if (appWait != null) {
                        return appWait;
                    }
                }
                return AppWait.Unsupported;
            case 1:
                ResultKt.throwOnFailure($result);
                objAwaitAppFree = $result;
                appWait = (AppWait) objAwaitAppFree;
                if (appWait != null) {
                    return appWait;
                }
                return AppWait.Unsupported;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object openLink(String action, String uri, String packageName, Continuation<? super ActionResult> continuation) throws Throwable {
        C00971 c00971;
        LazyPhoneScreen lazyPhoneScreen;
        Object objBuilt;
        String packageName2;
        String action2;
        ScreenPort screenPort;
        Object objOpenLink;
        ActionResult actionResult;
        if (continuation instanceof C00971) {
            c00971 = (C00971) continuation;
            if ((c00971.label & Integer.MIN_VALUE) != 0) {
                c00971.label -= Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(continuation);
            }
        } else {
            c00971 = new C00971(continuation);
        }
        Object $result = c00971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00971.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                c00971.L$0 = lazyPhoneScreen;
                c00971.L$1 = action;
                c00971.L$2 = uri;
                c00971.L$3 = packageName;
                c00971.label = 1;
                objBuilt = lazyPhoneScreen.built(c00971);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                packageName2 = action;
                action2 = packageName;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    c00971.L$0 = lazyPhoneScreen;
                    c00971.L$1 = null;
                    c00971.L$2 = null;
                    c00971.L$3 = null;
                    c00971.label = 2;
                    objOpenLink = screenPort.openLink(packageName2, uri, action2, c00971);
                    if (objOpenLink == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenLink;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 1:
                action2 = (String) c00971.L$3;
                uri = (String) c00971.L$2;
                packageName2 = (String) c00971.L$1;
                lazyPhoneScreen = (LazyPhoneScreen) c00971.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    c00971.L$0 = lazyPhoneScreen;
                    c00971.L$1 = null;
                    c00971.L$2 = null;
                    c00971.L$3 = null;
                    c00971.label = 2;
                    objOpenLink = screenPort.openLink(packageName2, uri, action2, c00971);
                    if (objOpenLink == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objOpenLink;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 2:
                LazyPhoneScreen lazyPhoneScreen2 = (LazyPhoneScreen) c00971.L$0;
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = lazyPhoneScreen2;
                objOpenLink = $result;
                actionResult = (ActionResult) objOpenLink;
                if (actionResult != null) {
                    return actionResult;
                }
                return lazyPhoneScreen.unavailable();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object shareText(String packageName, String text, Continuation<? super ActionResult> continuation) throws Throwable {
        C01031 c01031;
        LazyPhoneScreen lazyPhoneScreen;
        Object objBuilt;
        String text2;
        String packageName2;
        ScreenPort screenPort;
        Object objShareText;
        ActionResult actionResult;
        if (continuation instanceof C01031) {
            c01031 = (C01031) continuation;
            if ((c01031.label & Integer.MIN_VALUE) != 0) {
                c01031.label -= Integer.MIN_VALUE;
            } else {
                c01031 = new C01031(continuation);
            }
        } else {
            c01031 = new C01031(continuation);
        }
        Object $result = c01031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01031.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                c01031.L$0 = lazyPhoneScreen;
                c01031.L$1 = packageName;
                c01031.L$2 = text;
                c01031.label = 1;
                objBuilt = lazyPhoneScreen.built(c01031);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                text2 = packageName;
                packageName2 = text;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    c01031.L$0 = lazyPhoneScreen;
                    c01031.L$1 = null;
                    c01031.L$2 = null;
                    c01031.label = 2;
                    objShareText = screenPort.shareText(text2, packageName2, c01031);
                    if (objShareText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objShareText;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 1:
                packageName2 = (String) c01031.L$2;
                text2 = (String) c01031.L$1;
                lazyPhoneScreen = (LazyPhoneScreen) c01031.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    c01031.L$0 = lazyPhoneScreen;
                    c01031.L$1 = null;
                    c01031.L$2 = null;
                    c01031.label = 2;
                    objShareText = screenPort.shareText(text2, packageName2, c01031);
                    if (objShareText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objShareText;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return lazyPhoneScreen.unavailable();
            case 2:
                LazyPhoneScreen lazyPhoneScreen2 = (LazyPhoneScreen) c01031.L$0;
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = lazyPhoneScreen2;
                objShareText = $result;
                actionResult = (ActionResult) objShareText;
                if (actionResult != null) {
                    return actionResult;
                }
                return lazyPhoneScreen.unavailable();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) throws Throwable {
        C01061 c01061;
        LazyPhoneScreen lazyPhoneScreen;
        SystemAction action;
        Object objBuilt;
        ScreenPort screenPort;
        Object objSystemAction;
        LazyPhoneScreen lazyPhoneScreen2;
        SystemActionResult systemActionResult;
        if (continuation instanceof C01061) {
            c01061 = (C01061) continuation;
            if ((c01061.label & Integer.MIN_VALUE) != 0) {
                c01061.label -= Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(continuation);
            }
        } else {
            c01061 = new C01061(continuation);
        }
        Object $result = c01061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01061.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                action = systemAction;
                c01061.L$0 = lazyPhoneScreen;
                c01061.L$1 = action;
                c01061.label = 1;
                objBuilt = lazyPhoneScreen.built(c01061);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    c01061.L$0 = lazyPhoneScreen;
                    c01061.L$1 = null;
                    c01061.label = 2;
                    objSystemAction = screenPort.systemAction(action, c01061);
                    if (objSystemAction == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyPhoneScreen2 = lazyPhoneScreen;
                    systemActionResult = (SystemActionResult) objSystemAction;
                    if (systemActionResult != null) {
                        return systemActionResult;
                    }
                    lazyPhoneScreen = lazyPhoneScreen2;
                }
                return new SystemActionResult(lazyPhoneScreen.unavailable(), (String) null, (Long) null, (Long) null, false, false, (List) null, 126, (DefaultConstructorMarker) null);
            case 1:
                SystemAction action2 = (SystemAction) c01061.L$1;
                LazyPhoneScreen lazyPhoneScreen3 = (LazyPhoneScreen) c01061.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                action = action2;
                lazyPhoneScreen = lazyPhoneScreen3;
                screenPort = (ScreenPort) objBuilt;
                if (screenPort != null) {
                    c01061.L$0 = lazyPhoneScreen;
                    c01061.L$1 = null;
                    c01061.label = 2;
                    objSystemAction = screenPort.systemAction(action, c01061);
                    if (objSystemAction == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyPhoneScreen2 = lazyPhoneScreen;
                    systemActionResult = (SystemActionResult) objSystemAction;
                    if (systemActionResult != null) {
                        return systemActionResult;
                    }
                    lazyPhoneScreen = lazyPhoneScreen2;
                }
                return new SystemActionResult(lazyPhoneScreen.unavailable(), (String) null, (Long) null, (Long) null, false, false, (List) null, 126, (DefaultConstructorMarker) null);
            case 2:
                lazyPhoneScreen2 = (LazyPhoneScreen) c01061.L$0;
                ResultKt.throwOnFailure($result);
                objSystemAction = $result;
                systemActionResult = (SystemActionResult) objSystemAction;
                if (systemActionResult != null) {
                    return systemActionResult;
                }
                lazyPhoneScreen = lazyPhoneScreen2;
                return new SystemActionResult(lazyPhoneScreen.unavailable(), (String) null, (Long) null, (Long) null, false, false, (List) null, 126, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object setWheel(String ref, String snapshotId, String value, Continuation<? super WheelOutcome> continuation) {
        C01021 c01021;
        Object wheel;
        WheelOutcome wheelOutcome;
        if (continuation instanceof C01021) {
            c01021 = (C01021) continuation;
            if ((c01021.label & Integer.MIN_VALUE) != 0) {
                c01021.label -= Integer.MIN_VALUE;
            } else {
                c01021 = new C01021(continuation);
            }
        } else {
            c01021 = new C01021(continuation);
        }
        Object $result = c01021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01021.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01021.label = 1;
                    wheel = screenPort.setWheel(ref, snapshotId, value, c01021);
                    if (wheel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wheelOutcome = (WheelOutcome) wheel;
                    if (wheelOutcome != null) {
                        return wheelOutcome;
                    }
                }
                return new WheelOutcome(false, (String) null, (String) null, 0, "none", "no_app_open", (String) null, 64, (DefaultConstructorMarker) null);
            case 1:
                ResultKt.throwOnFailure($result);
                wheel = $result;
                wheelOutcome = (WheelOutcome) wheel;
                if (wheelOutcome != null) {
                    return wheelOutcome;
                }
                return new WheelOutcome(false, (String) null, (String) null, 0, "none", "no_app_open", (String) null, 64, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        C01041 c01041;
        LazyPhoneScreen lazyPhoneScreen;
        Object objSnapshot;
        LazyPhoneScreen lazyPhoneScreen2;
        ScreenSnapshot screenSnapshot;
        if (continuation instanceof C01041) {
            c01041 = (C01041) continuation;
            if ((c01041.label & Integer.MIN_VALUE) != 0) {
                c01041.label -= Integer.MIN_VALUE;
            } else {
                c01041 = new C01041(continuation);
            }
        } else {
            c01041 = new C01041(continuation);
        }
        Object $result = c01041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01041.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                ScreenPort screenPort = lazyPhoneScreen.port;
                if (screenPort != null) {
                    c01041.L$0 = lazyPhoneScreen;
                    c01041.label = 1;
                    objSnapshot = screenPort.snapshot(c01041);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyPhoneScreen2 = lazyPhoneScreen;
                    screenSnapshot = (ScreenSnapshot) objSnapshot;
                    if (screenSnapshot == null) {
                        return screenSnapshot;
                    }
                    lazyPhoneScreen = lazyPhoneScreen2;
                }
                return lazyPhoneScreen.empty();
            case 1:
                lazyPhoneScreen2 = (LazyPhoneScreen) c01041.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot = $result;
                screenSnapshot = (ScreenSnapshot) objSnapshot;
                if (screenSnapshot == null) {
                    return screenSnapshot;
                }
                lazyPhoneScreen = lazyPhoneScreen2;
                return lazyPhoneScreen.empty();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        C00991 c00991;
        LazyPhoneScreen lazyPhoneScreen;
        Object objPeek;
        LazyPhoneScreen lazyPhoneScreen2;
        ScreenSnapshot screenSnapshot;
        if (continuation instanceof C00991) {
            c00991 = (C00991) continuation;
            if ((c00991.label & Integer.MIN_VALUE) != 0) {
                c00991.label -= Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(continuation);
            }
        } else {
            c00991 = new C00991(continuation);
        }
        Object $result = c00991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00991.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                ScreenPort screenPort = lazyPhoneScreen.port;
                if (screenPort != null) {
                    c00991.L$0 = lazyPhoneScreen;
                    c00991.label = 1;
                    objPeek = screenPort.peek(c00991);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyPhoneScreen2 = lazyPhoneScreen;
                    screenSnapshot = (ScreenSnapshot) objPeek;
                    if (screenSnapshot == null) {
                        return screenSnapshot;
                    }
                    lazyPhoneScreen = lazyPhoneScreen2;
                }
                return lazyPhoneScreen.empty();
            case 1:
                lazyPhoneScreen2 = (LazyPhoneScreen) c00991.L$0;
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                screenSnapshot = (ScreenSnapshot) objPeek;
                if (screenSnapshot == null) {
                    return screenSnapshot;
                }
                lazyPhoneScreen = lazyPhoneScreen2;
                return lazyPhoneScreen.empty();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.screenshotPng(continuation);
        }
        return null;
    }

    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.readVisibleText(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object tapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        C01081 c01081;
        Object objTapRef;
        ActionResult actionResult;
        if (continuation instanceof C01081) {
            c01081 = (C01081) continuation;
            if ((c01081.label & Integer.MIN_VALUE) != 0) {
                c01081.label -= Integer.MIN_VALUE;
            } else {
                c01081 = new C01081(continuation);
            }
        } else {
            c01081 = new C01081(continuation);
        }
        Object $result = c01081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01081.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01081.label = 1;
                    objTapRef = screenPort.tapRef(ref, snapshotId, c01081);
                    if (objTapRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTapRef;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objTapRef = $result;
                actionResult = (ActionResult) objTapRef;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object tapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        C01091 c01091;
        Object objTapXY;
        ActionResult actionResult;
        if (continuation instanceof C01091) {
            c01091 = (C01091) continuation;
            if ((c01091.label & Integer.MIN_VALUE) != 0) {
                c01091.label -= Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(continuation);
            }
        } else {
            c01091 = new C01091(continuation);
        }
        Object $result = c01091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01091.label = 1;
                    objTapXY = screenPort.tapXY(x, y, c01091);
                    if (objTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTapXY;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objTapXY = $result;
                actionResult = (ActionResult) objTapXY;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object doubleTapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        C00881 c00881;
        Object objDoubleTapRef;
        ActionResult actionResult;
        if (continuation instanceof C00881) {
            c00881 = (C00881) continuation;
            if ((c00881.label & Integer.MIN_VALUE) != 0) {
                c00881.label -= Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(continuation);
            }
        } else {
            c00881 = new C00881(continuation);
        }
        Object $result = c00881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00881.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00881.label = 1;
                    objDoubleTapRef = screenPort.doubleTapRef(ref, snapshotId, c00881);
                    if (objDoubleTapRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objDoubleTapRef;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objDoubleTapRef = $result;
                actionResult = (ActionResult) objDoubleTapRef;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object doubleTapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        C00891 c00891;
        Object objDoubleTapXY;
        ActionResult actionResult;
        if (continuation instanceof C00891) {
            c00891 = (C00891) continuation;
            if ((c00891.label & Integer.MIN_VALUE) != 0) {
                c00891.label -= Integer.MIN_VALUE;
            } else {
                c00891 = new C00891(continuation);
            }
        } else {
            c00891 = new C00891(continuation);
        }
        Object $result = c00891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00891.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00891.label = 1;
                    objDoubleTapXY = screenPort.doubleTapXY(x, y, c00891);
                    if (objDoubleTapXY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objDoubleTapXY;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objDoubleTapXY = $result;
                actionResult = (ActionResult) objDoubleTapXY;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object typeText(String ref, String snapshotId, String text, Continuation<? super ActionResult> continuation) {
        C01111 c01111;
        Object objTypeText;
        ActionResult actionResult;
        if (continuation instanceof C01111) {
            c01111 = (C01111) continuation;
            if ((c01111.label & Integer.MIN_VALUE) != 0) {
                c01111.label -= Integer.MIN_VALUE;
            } else {
                c01111 = new C01111(continuation);
            }
        } else {
            c01111 = new C01111(continuation);
        }
        Object $result = c01111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01111.label = 1;
                    objTypeText = screenPort.typeText(ref, snapshotId, text, c01111);
                    if (objTypeText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTypeText;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objTypeText = $result;
                actionResult = (ActionResult) objTypeText;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object clearText(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        C00871 c00871;
        Object objClearText;
        ActionResult actionResult;
        if (continuation instanceof C00871) {
            c00871 = (C00871) continuation;
            if ((c00871.label & Integer.MIN_VALUE) != 0) {
                c00871.label -= Integer.MIN_VALUE;
            } else {
                c00871 = new C00871(continuation);
            }
        } else {
            c00871 = new C00871(continuation);
        }
        Object $result = c00871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00871.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00871.label = 1;
                    objClearText = screenPort.clearText(ref, snapshotId, c00871);
                    if (objClearText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objClearText;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objClearText = $result;
                actionResult = (ActionResult) objClearText;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object typeAt(int x, int y, String text, Continuation<? super ActionResult> continuation) {
        C01101 c01101;
        Object objTypeAt;
        ActionResult actionResult;
        if (continuation instanceof C01101) {
            c01101 = (C01101) continuation;
            if ((c01101.label & Integer.MIN_VALUE) != 0) {
                c01101.label -= Integer.MIN_VALUE;
            } else {
                c01101 = new C01101(continuation);
            }
        } else {
            c01101 = new C01101(continuation);
        }
        Object $result = c01101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01101.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01101.label = 1;
                    objTypeAt = screenPort.typeAt(x, y, text, c01101);
                    if (objTypeAt == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objTypeAt;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objTypeAt = $result;
                actionResult = (ActionResult) objTypeAt;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object clearAt(int x, int y, Continuation<? super ActionResult> continuation) {
        C00861 c00861;
        Object objClearAt;
        ActionResult actionResult;
        if (continuation instanceof C00861) {
            c00861 = (C00861) continuation;
            if ((c00861.label & Integer.MIN_VALUE) != 0) {
                c00861.label -= Integer.MIN_VALUE;
            } else {
                c00861 = new C00861(continuation);
            }
        } else {
            c00861 = new C00861(continuation);
        }
        Object $result = c00861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00861.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00861.label = 1;
                    objClearAt = screenPort.clearAt(x, y, c00861);
                    if (objClearAt == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objClearAt;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objClearAt = $result;
                actionResult = (ActionResult) objClearAt;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object scroll(String str, String str2, boolean down, Continuation<? super ActionResult> continuation) {
        C01011 c01011;
        Object objScroll;
        ActionResult actionResult;
        if (continuation instanceof C01011) {
            c01011 = (C01011) continuation;
            if ((c01011.label & Integer.MIN_VALUE) != 0) {
                c01011.label -= Integer.MIN_VALUE;
            } else {
                c01011 = new C01011(continuation);
            }
        } else {
            c01011 = new C01011(continuation);
        }
        Object $result = c01011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01011.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    boolean down2 = down;
                    c01011.label = 1;
                    objScroll = screenPort.scroll(str, str2, down2, c01011);
                    if (objScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objScroll;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objScroll = $result;
                actionResult = (ActionResult) objScroll;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object swipe(int x1, int y1, int x2, int y2, long durationMs, Continuation<? super ActionResult> continuation) {
        C01051 c01051;
        Object objSwipe;
        ActionResult actionResult;
        if (continuation instanceof C01051) {
            c01051 = (C01051) continuation;
            if ((c01051.label & Integer.MIN_VALUE) != 0) {
                c01051.label -= Integer.MIN_VALUE;
            } else {
                c01051 = new C01051(continuation);
            }
        } else {
            c01051 = new C01051(continuation);
        }
        Object $result = c01051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01051.label = 1;
                    objSwipe = screenPort.swipe(x1, y1, x2, y2, durationMs, c01051);
                    if (objSwipe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objSwipe;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objSwipe = $result;
                actionResult = (ActionResult) objSwipe;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object idleScroll(double fraction, Continuation<? super Boolean> continuation) {
        C00911 c00911;
        boolean zBooleanValue;
        Object objIdleScroll;
        if (continuation instanceof C00911) {
            c00911 = (C00911) continuation;
            if ((c00911.label & Integer.MIN_VALUE) != 0) {
                c00911.label -= Integer.MIN_VALUE;
            } else {
                c00911 = new C00911(continuation);
            }
        } else {
            c00911 = new C00911(continuation);
        }
        Object $result = c00911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00911.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00911.label = 1;
                    objIdleScroll = screenPort.idleScroll(fraction, c00911);
                    if (objIdleScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIdleScroll).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objIdleScroll = $result;
                zBooleanValue = ((Boolean) objIdleScroll).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long durationMs, Continuation<? super ActionResult> continuation) {
        C00901 c00901;
        Object objGesture;
        ActionResult actionResult;
        if (continuation instanceof C00901) {
            c00901 = (C00901) continuation;
            if ((c00901.label & Integer.MIN_VALUE) != 0) {
                c00901.label -= Integer.MIN_VALUE;
            } else {
                c00901 = new C00901(continuation);
            }
        } else {
            c00901 = new C00901(continuation);
        }
        Object $result = c00901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00901.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00901.label = 1;
                    objGesture = screenPort.gesture(list, durationMs, c00901);
                    if (objGesture == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objGesture;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objGesture = $result;
                actionResult = (ActionResult) objGesture;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object back(Continuation<? super ActionResult> continuation) {
        C00841 c00841;
        Object objBack;
        ActionResult actionResult;
        if (continuation instanceof C00841) {
            c00841 = (C00841) continuation;
            if ((c00841.label & Integer.MIN_VALUE) != 0) {
                c00841.label -= Integer.MIN_VALUE;
            } else {
                c00841 = new C00841(continuation);
            }
        } else {
            c00841 = new C00841(continuation);
        }
        Object $result = c00841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00841.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00841.label = 1;
                    objBack = screenPort.back(c00841);
                    if (objBack == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objBack;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objBack = $result;
                actionResult = (ActionResult) objBack;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object pressKey(int keyCode, Continuation<? super ActionResult> continuation) {
        C01001 c01001;
        Object objPressKey;
        ActionResult actionResult;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            if ((c01001.label & Integer.MIN_VALUE) != 0) {
                c01001.label -= Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        Object $result = c01001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01001.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01001.label = 1;
                    objPressKey = screenPort.pressKey(keyCode, c01001);
                    if (objPressKey == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult = (ActionResult) objPressKey;
                    if (actionResult != null) {
                        return actionResult;
                    }
                }
                return NO_APP_OPEN;
            case 1:
                ResultKt.throwOnFailure($result);
                objPressKey = $result;
                actionResult = (ActionResult) objPressKey;
                if (actionResult != null) {
                    return actionResult;
                }
                return NO_APP_OPEN;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object waitStable(long timeoutMs, Continuation<? super Boolean> continuation) {
        C01131 c01131;
        boolean zBooleanValue;
        Object objWaitStable;
        if (continuation instanceof C01131) {
            c01131 = (C01131) continuation;
            if ((c01131.label & Integer.MIN_VALUE) != 0) {
                c01131.label -= Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(continuation);
            }
        } else {
            c01131 = new C01131(continuation);
        }
        Object $result = c01131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01131.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                zBooleanValue = true;
                if (screenPort != null) {
                    c01131.label = 1;
                    objWaitStable = screenPort.waitStable(timeoutMs, c01131);
                    if (objWaitStable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objWaitStable).booleanValue();
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objWaitStable = $result;
                zBooleanValue = ((Boolean) objWaitStable).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object awaitChange(long timeoutMs, Continuation<? super Boolean> continuation) {
        C00831 c00831;
        Object objAwaitChange;
        if (continuation instanceof C00831) {
            c00831 = (C00831) continuation;
            if ((c00831.label & Integer.MIN_VALUE) != 0) {
                c00831.label -= Integer.MIN_VALUE;
            } else {
                c00831 = new C00831(continuation);
            }
        } else {
            c00831 = new C00831(continuation);
        }
        Object $result = c00831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00831.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort == null) {
                    c00831.label = 2;
                    Object objAwaitChange2 = ScreenPort.DefaultImpls.awaitChange(this, timeoutMs, c00831);
                    return objAwaitChange2 == coroutine_suspended ? coroutine_suspended : objAwaitChange2;
                }
                c00831.label = 1;
                objAwaitChange = screenPort.awaitChange(timeoutMs, c00831);
                if (objAwaitChange == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objAwaitChange = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(((Boolean) objAwaitChange).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object waitFor(String condition, String value, long timeoutMs, Continuation<? super Boolean> continuation) {
        C01121 c01121;
        boolean zBooleanValue;
        Object objWaitFor;
        if (continuation instanceof C01121) {
            c01121 = (C01121) continuation;
            if ((c01121.label & Integer.MIN_VALUE) != 0) {
                c01121.label -= Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(continuation);
            }
        } else {
            c01121 = new C01121(continuation);
        }
        Object $result = c01121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01121.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c01121.label = 1;
                    objWaitFor = screenPort.waitFor(condition, value, timeoutMs, c01121);
                    if (objWaitFor == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objWaitFor).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objWaitFor = $result;
                zBooleanValue = ((Boolean) objWaitFor).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object nextEvent(String kind, String packageName, long timeoutMs, Continuation<? super ScreenEvent> continuation) throws Throwable {
        C00941 c00941;
        Object objBuilt;
        String packageName2;
        String kind2;
        long timeoutMs2;
        ScreenPort screen;
        ScreenPort screen2;
        long timeoutMs3;
        String packageName3;
        String kind3;
        AndroidScreen androidScreen;
        Object objNextEvent;
        if (continuation instanceof C00941) {
            c00941 = (C00941) continuation;
            if ((c00941.label & Integer.MIN_VALUE) != 0) {
                c00941.label -= Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object $result = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00941.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00941.L$0 = kind;
                c00941.L$1 = packageName;
                c00941.J$0 = timeoutMs;
                c00941.label = 1;
                objBuilt = built(c00941);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                packageName2 = packageName;
                kind2 = kind;
                timeoutMs2 = timeoutMs;
                screen = (ScreenPort) objBuilt;
                if (screen == null) {
                    return null;
                }
                if (!Intrinsics.areEqual(kind2, "notification")) {
                    if (screen instanceof AndroidScreen) {
                        androidScreen = (AndroidScreen) screen;
                    } else {
                        androidScreen = null;
                    }
                    if (androidScreen != null) {
                        c00941.L$0 = kind2;
                        c00941.L$1 = packageName2;
                        c00941.L$2 = screen;
                        c00941.J$0 = timeoutMs2;
                        c00941.label = 2;
                        if (androidScreen.ensureDisplay(c00941) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screen2 = screen;
                        timeoutMs3 = timeoutMs2;
                        packageName3 = packageName2;
                        kind3 = kind2;
                    }
                    c00941.L$0 = null;
                    c00941.L$1 = null;
                    c00941.L$2 = null;
                    c00941.label = 3;
                    objNextEvent = screen2.nextEvent(kind3, packageName3, timeoutMs3, c00941);
                    if (objNextEvent == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objNextEvent;
                }
                screen2 = screen;
                timeoutMs3 = timeoutMs2;
                packageName3 = packageName2;
                kind3 = kind2;
                c00941.L$0 = null;
                c00941.L$1 = null;
                c00941.L$2 = null;
                c00941.label = 3;
                objNextEvent = screen2.nextEvent(kind3, packageName3, timeoutMs3, c00941);
                if (objNextEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objNextEvent;
            case 1:
                timeoutMs2 = c00941.J$0;
                String packageName4 = (String) c00941.L$1;
                String kind4 = (String) c00941.L$0;
                ResultKt.throwOnFailure($result);
                kind2 = kind4;
                packageName2 = packageName4;
                objBuilt = $result;
                screen = (ScreenPort) objBuilt;
                if (screen == null) {
                    return null;
                }
                if (!Intrinsics.areEqual(kind2, "notification")) {
                    if (screen instanceof AndroidScreen) {
                        androidScreen = (AndroidScreen) screen;
                    } else {
                        androidScreen = null;
                    }
                    if (androidScreen != null) {
                        c00941.L$0 = kind2;
                        c00941.L$1 = packageName2;
                        c00941.L$2 = screen;
                        c00941.J$0 = timeoutMs2;
                        c00941.label = 2;
                        if (androidScreen.ensureDisplay(c00941) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screen2 = screen;
                        timeoutMs3 = timeoutMs2;
                        packageName3 = packageName2;
                        kind3 = kind2;
                    }
                    c00941.L$0 = null;
                    c00941.L$1 = null;
                    c00941.L$2 = null;
                    c00941.label = 3;
                    objNextEvent = screen2.nextEvent(kind3, packageName3, timeoutMs3, c00941);
                    if (objNextEvent == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objNextEvent;
                }
                screen2 = screen;
                timeoutMs3 = timeoutMs2;
                packageName3 = packageName2;
                kind3 = kind2;
                c00941.L$0 = null;
                c00941.L$1 = null;
                c00941.L$2 = null;
                c00941.label = 3;
                objNextEvent = screen2.nextEvent(kind3, packageName3, timeoutMs3, c00941);
                if (objNextEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objNextEvent;
            case 2:
                timeoutMs2 = c00941.J$0;
                screen = (ScreenPort) c00941.L$2;
                packageName2 = (String) c00941.L$1;
                kind2 = (String) c00941.L$0;
                ResultKt.throwOnFailure($result);
                screen2 = screen;
                timeoutMs3 = timeoutMs2;
                packageName3 = packageName2;
                kind3 = kind2;
                c00941.L$0 = null;
                c00941.L$1 = null;
                c00941.L$2 = null;
                c00941.label = 3;
                objNextEvent = screen2.nextEvent(kind3, packageName3, timeoutMs3, c00941);
                if (objNextEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objNextEvent;
            case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object watchEvents(String kind, String packageName, long durationMs, int i, Continuation<? super List<ScreenEvent>> continuation) throws Throwable {
        C01141 c01141;
        int maxEvents;
        Object objBuilt;
        String packageName2;
        String packageName3;
        long durationMs2;
        ScreenPort screen;
        ScreenPort screen2;
        long durationMs3;
        String kind2;
        String packageName4;
        int maxEvents2;
        AndroidScreen androidScreen;
        ScreenPort screen3;
        int maxEvents3;
        String kind3;
        Object objWatchEvents;
        if (continuation instanceof C01141) {
            c01141 = (C01141) continuation;
            if ((c01141.label & Integer.MIN_VALUE) != 0) {
                c01141.label -= Integer.MIN_VALUE;
            } else {
                c01141 = new C01141(continuation);
            }
        } else {
            c01141 = new C01141(continuation);
        }
        Object $result = c01141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01141.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                maxEvents = i;
                c01141.L$0 = kind;
                c01141.L$1 = packageName;
                c01141.J$0 = durationMs;
                c01141.I$0 = maxEvents;
                c01141.label = 1;
                objBuilt = built(c01141);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                packageName2 = packageName;
                packageName3 = kind;
                durationMs2 = durationMs;
                screen = (ScreenPort) objBuilt;
                if (screen == null) {
                    return CollectionsKt.emptyList();
                }
                if (!Intrinsics.areEqual(packageName3, "notification")) {
                    if (screen instanceof AndroidScreen) {
                        androidScreen = (AndroidScreen) screen;
                    } else {
                        androidScreen = null;
                    }
                    if (androidScreen != null) {
                        c01141.L$0 = packageName3;
                        c01141.L$1 = packageName2;
                        c01141.L$2 = screen;
                        c01141.J$0 = durationMs2;
                        c01141.I$0 = maxEvents;
                        c01141.label = 2;
                        if (androidScreen.ensureDisplay(c01141) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str = packageName3;
                        screen3 = screen;
                        maxEvents3 = maxEvents;
                        kind3 = str;
                        maxEvents2 = maxEvents3;
                        durationMs3 = durationMs2;
                        screen2 = screen3;
                        packageName4 = packageName2;
                        kind2 = kind3;
                    }
                    c01141.L$0 = null;
                    c01141.L$1 = null;
                    c01141.L$2 = null;
                    c01141.label = 3;
                    objWatchEvents = screen2.watchEvents(kind2, packageName4, durationMs3, maxEvents2, c01141);
                    if (objWatchEvents == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWatchEvents;
                }
                screen2 = screen;
                durationMs3 = durationMs2;
                kind2 = packageName3;
                packageName4 = packageName2;
                maxEvents2 = maxEvents;
                c01141.L$0 = null;
                c01141.L$1 = null;
                c01141.L$2 = null;
                c01141.label = 3;
                objWatchEvents = screen2.watchEvents(kind2, packageName4, durationMs3, maxEvents2, c01141);
                if (objWatchEvents == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWatchEvents;
            case 1:
                int maxEvents4 = c01141.I$0;
                durationMs2 = c01141.J$0;
                String packageName5 = (String) c01141.L$1;
                String kind4 = (String) c01141.L$0;
                ResultKt.throwOnFailure($result);
                maxEvents = maxEvents4;
                objBuilt = $result;
                packageName2 = packageName5;
                packageName3 = kind4;
                screen = (ScreenPort) objBuilt;
                if (screen == null) {
                    return CollectionsKt.emptyList();
                }
                if (!Intrinsics.areEqual(packageName3, "notification")) {
                    if (screen instanceof AndroidScreen) {
                        androidScreen = (AndroidScreen) screen;
                    } else {
                        androidScreen = null;
                    }
                    if (androidScreen != null) {
                        c01141.L$0 = packageName3;
                        c01141.L$1 = packageName2;
                        c01141.L$2 = screen;
                        c01141.J$0 = durationMs2;
                        c01141.I$0 = maxEvents;
                        c01141.label = 2;
                        if (androidScreen.ensureDisplay(c01141) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str2 = packageName3;
                        screen3 = screen;
                        maxEvents3 = maxEvents;
                        kind3 = str2;
                        maxEvents2 = maxEvents3;
                        durationMs3 = durationMs2;
                        screen2 = screen3;
                        packageName4 = packageName2;
                        kind2 = kind3;
                    }
                    c01141.L$0 = null;
                    c01141.L$1 = null;
                    c01141.L$2 = null;
                    c01141.label = 3;
                    objWatchEvents = screen2.watchEvents(kind2, packageName4, durationMs3, maxEvents2, c01141);
                    if (objWatchEvents == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWatchEvents;
                }
                screen2 = screen;
                durationMs3 = durationMs2;
                kind2 = packageName3;
                packageName4 = packageName2;
                maxEvents2 = maxEvents;
                c01141.L$0 = null;
                c01141.L$1 = null;
                c01141.L$2 = null;
                c01141.label = 3;
                objWatchEvents = screen2.watchEvents(kind2, packageName4, durationMs3, maxEvents2, c01141);
                if (objWatchEvents == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWatchEvents;
            case 2:
                maxEvents3 = c01141.I$0;
                durationMs2 = c01141.J$0;
                screen3 = (ScreenPort) c01141.L$2;
                packageName2 = (String) c01141.L$1;
                kind3 = (String) c01141.L$0;
                ResultKt.throwOnFailure($result);
                maxEvents2 = maxEvents3;
                durationMs3 = durationMs2;
                screen2 = screen3;
                packageName4 = packageName2;
                kind2 = kind3;
                c01141.L$0 = null;
                c01141.L$1 = null;
                c01141.L$2 = null;
                c01141.label = 3;
                objWatchEvents = screen2.watchEvents(kind2, packageName4, durationMs3, maxEvents2, c01141);
                if (objWatchEvents == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWatchEvents;
            case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object systemCommand(String command, Continuation<? super SystemCommandResult> continuation) throws Throwable {
        C01071 c01071;
        Object objBuilt;
        AndroidScreen screen;
        String command2;
        AndroidScreen screen2;
        Object objSystemCommand;
        if (continuation instanceof C01071) {
            c01071 = (C01071) continuation;
            if ((c01071.label & Integer.MIN_VALUE) != 0) {
                c01071.label -= Integer.MIN_VALUE;
            } else {
                c01071 = new C01071(continuation);
            }
        } else {
            c01071 = new C01071(continuation);
        }
        Object $result = c01071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c01071.L$0 = command;
                c01071.label = 1;
                objBuilt = built(c01071);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (objBuilt instanceof AndroidScreen) {
                    screen = (AndroidScreen) objBuilt;
                } else {
                    screen = null;
                }
                if (screen == null) {
                    return null;
                }
                c01071.L$0 = command;
                c01071.L$1 = screen;
                c01071.label = 2;
                if (screen.ensureDisplay(c01071) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidScreen androidScreen = screen;
                command2 = command;
                screen2 = androidScreen;
                c01071.L$0 = null;
                c01071.L$1 = null;
                c01071.label = 3;
                objSystemCommand = screen2.systemCommand(command2, c01071);
                if (objSystemCommand == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSystemCommand;
            case 1:
                command = (String) c01071.L$0;
                ResultKt.throwOnFailure($result);
                objBuilt = $result;
                if (objBuilt instanceof AndroidScreen) {
                    screen = (AndroidScreen) objBuilt;
                } else {
                    screen = null;
                }
                if (screen == null) {
                    return null;
                }
                c01071.L$0 = command;
                c01071.L$1 = screen;
                c01071.label = 2;
                if (screen.ensureDisplay(c01071) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidScreen androidScreen2 = screen;
                command2 = command;
                screen2 = androidScreen2;
                c01071.L$0 = null;
                c01071.L$1 = null;
                c01071.label = 3;
                objSystemCommand = screen2.systemCommand(command2, c01071);
                if (objSystemCommand == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSystemCommand;
            case 2:
                screen2 = (AndroidScreen) c01071.L$1;
                command2 = (String) c01071.L$0;
                ResultKt.throwOnFailure($result);
                c01071.L$0 = null;
                c01071.L$1 = null;
                c01071.label = 3;
                objSystemCommand = screen2.systemCommand(command2, c01071);
                if (objSystemCommand == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSystemCommand;
            case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        C00931 c00931;
        LazyPhoneScreen lazyPhoneScreen;
        Object objListApps;
        Object objInvoke;
        List list;
        if (continuation instanceof C00931) {
            c00931 = (C00931) continuation;
            if ((c00931.label & Integer.MIN_VALUE) != 0) {
                c00931.label -= Integer.MIN_VALUE;
            } else {
                c00931 = new C00931(continuation);
            }
        } else {
            c00931 = new C00931(continuation);
        }
        Object $result = c00931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00931.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                ScreenPort screenPort = lazyPhoneScreen.port;
                if (screenPort != null) {
                    c00931.L$0 = lazyPhoneScreen;
                    c00931.label = 1;
                    objListApps = screenPort.listApps(c00931);
                    if (objListApps == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = (List) objListApps;
                    if (list != null) {
                        return list;
                    }
                }
                Function1<Continuation<? super List<Pair<String, String>>>, Object> function1 = lazyPhoneScreen.listApps;
                c00931.L$0 = null;
                c00931.label = 2;
                objInvoke = function1.invoke(c00931);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            case 1:
                lazyPhoneScreen = (LazyPhoneScreen) c00931.L$0;
                ResultKt.throwOnFailure($result);
                objListApps = $result;
                list = (List) objListApps;
                if (list != null) {
                    return list;
                }
                Function1<Continuation<? super List<Pair<String, String>>>, Object> function2 = lazyPhoneScreen.listApps;
                c00931.L$0 = null;
                c00931.label = 2;
                objInvoke = function2.invoke(c00931);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        C00981 c00981;
        Object objOtherProfiles;
        Map map;
        if (continuation instanceof C00981) {
            c00981 = (C00981) continuation;
            if ((c00981.label & Integer.MIN_VALUE) != 0) {
                c00981.label -= Integer.MIN_VALUE;
            } else {
                c00981 = new C00981(continuation);
            }
        } else {
            c00981 = new C00981(continuation);
        }
        Object $result = c00981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00981.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00981.label = 1;
                    objOtherProfiles = screenPort.otherProfiles(c00981);
                    if (objOtherProfiles == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map = (Map) objOtherProfiles;
                    if (map != null) {
                        return map;
                    }
                }
                return MapsKt.emptyMap();
            case 1:
                ResultKt.throwOnFailure($result);
                objOtherProfiles = $result;
                map = (Map) objOtherProfiles;
                if (map != null) {
                    return map;
                }
                return MapsKt.emptyMap();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        C00811 c00811;
        LazyPhoneScreen lazyPhoneScreen;
        Object objAppCopies;
        Object objInvoke;
        List list;
        if (continuation instanceof C00811) {
            c00811 = (C00811) continuation;
            if ((c00811.label & Integer.MIN_VALUE) != 0) {
                c00811.label -= Integer.MIN_VALUE;
            } else {
                c00811 = new C00811(continuation);
            }
        } else {
            c00811 = new C00811(continuation);
        }
        Object $result = c00811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00811.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lazyPhoneScreen = this;
                ScreenPort screenPort = lazyPhoneScreen.port;
                if (screenPort != null) {
                    c00811.L$0 = lazyPhoneScreen;
                    c00811.label = 1;
                    objAppCopies = screenPort.appCopies(c00811);
                    if (objAppCopies == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = (List) objAppCopies;
                    if (list != null) {
                        return list;
                    }
                }
                Function1<Continuation<? super List<AppCopy>>, Object> function1 = lazyPhoneScreen.appCopies;
                c00811.L$0 = null;
                c00811.label = 2;
                objInvoke = function1.invoke(c00811);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            case 1:
                lazyPhoneScreen = (LazyPhoneScreen) c00811.L$0;
                ResultKt.throwOnFailure($result);
                objAppCopies = $result;
                list = (List) objAppCopies;
                if (list != null) {
                    return list;
                }
                Function1<Continuation<? super List<AppCopy>>, Object> function2 = lazyPhoneScreen.appCopies;
                c00811.L$0 = null;
                c00811.label = 2;
                objInvoke = function2.invoke(c00811);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.checkScreen(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object isProtected(Continuation<? super Boolean> continuation) {
        C00921 c00921;
        boolean zBooleanValue;
        Object objIsProtected;
        if (continuation instanceof C00921) {
            c00921 = (C00921) continuation;
            if ((c00921.label & Integer.MIN_VALUE) != 0) {
                c00921.label -= Integer.MIN_VALUE;
            } else {
                c00921 = new C00921(continuation);
            }
        } else {
            c00921 = new C00921(continuation);
        }
        Object $result = c00921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00921.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenPort screenPort = this.port;
                if (screenPort != null) {
                    c00921.label = 1;
                    objIsProtected = screenPort.isProtected(c00921);
                    if (objIsProtected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIsProtected).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure($result);
                objIsProtected = $result;
                zBooleanValue = ((Boolean) objIsProtected).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.frameGrid(continuation);
        }
        return null;
    }

    private final ScreenSnapshot empty() {
        return new ScreenSnapshot(NodeIdsKt.snapshotId(), (String) null, CollectionsKt.emptyList(), this.width, this.height, false, false, false, (WebInfo) null, (String) null, (List) null, (OpenedElsewhere) null, (String) null, 8032, (DefaultConstructorMarker) null);
    }
}
