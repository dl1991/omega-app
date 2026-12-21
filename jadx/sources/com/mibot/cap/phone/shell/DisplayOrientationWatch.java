package com.mibot.cap.phone.shell;

import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.core.cap.phone.AppAfterTask;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayOrientationWatch.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\b\u0005*\u0002\u001f$\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u008a\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00128\b\u0002\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007\u0012#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\r0\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010&\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%¨\u0006("}, d2 = {"Lcom/mibot/cap/phone/shell/DisplayOrientationWatch;", "", "taskManager", "active", "Lkotlin/Function0;", "", "onRequestedOrientation", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "taskId", "orientation", "", "onTaskRemoved", "Lkotlin/Function1;", "sync", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", AppsAfterTask.KEY_CLOSED, "scan", "Lcom/mibot/cap/phone/shell/CoalescedScan;", "requestedOrientationTransactions", "", "taskRemovedTransaction", "Ljava/lang/Integer;", "signal", "com/mibot/cap/phone/shell/DisplayOrientationWatch$signal$1", "Lcom/mibot/cap/phone/shell/DisplayOrientationWatch$signal$1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, MainScreenWatch.KEY_LISTENING, "poll", "com/mibot/cap/phone/shell/DisplayOrientationWatch$poll$1", "Lcom/mibot/cap/phone/shell/DisplayOrientationWatch$poll$1;", AppAfterTask.CLOSE, "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisplayOrientationWatch {

    @Deprecated
    public static final long POLL_MS = 500;

    @Deprecated
    public static final String TASK_LISTENER = "android.app.ITaskStackListener";
    private final Function0<Boolean> active;
    private volatile boolean closed;
    private final Handler handler;
    private final Object listener;
    private final boolean listening;
    private final Function2<Integer, Integer, Unit> onRequestedOrientation;
    private final Function1<Integer, Unit> onTaskRemoved;
    private final DisplayOrientationWatch$poll$1 poll;
    private final Set<Integer> requestedOrientationTransactions;
    private final CoalescedScan scan;
    private final DisplayOrientationWatch$signal$1 signal;
    private final Function0<Unit> sync;
    private final Object taskManager;
    private final Integer taskRemovedTransaction;
    private final HandlerThread thread;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:26:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.mibot.cap.phone.shell.DisplayOrientationWatch$poll$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.mibot.cap.phone.shell.DisplayOrientationWatch$signal$1] */
    public DisplayOrientationWatch(Object taskManager, Function0<Boolean> active, Function2<? super Integer, ? super Integer, Unit> onRequestedOrientation, Function1<? super Integer, Unit> onTaskRemoved, Function0<Unit> sync) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        boolean z;
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(onRequestedOrientation, "onRequestedOrientation");
        Intrinsics.checkNotNullParameter(onTaskRemoved, "onTaskRemoved");
        Intrinsics.checkNotNullParameter(sync, "sync");
        this.taskManager = taskManager;
        this.active = active;
        this.onRequestedOrientation = onRequestedOrientation;
        this.onTaskRemoved = onTaskRemoved;
        this.sync = sync;
        HandlerThread $this$thread_u24lambda_u242 = new HandlerThread("mika-display-orientation");
        $this$thread_u24lambda_u242.start();
        this.thread = $this$thread_u24lambda_u242;
        this.handler = new Handler(this.thread.getLooper());
        this.scan = new CoalescedScan(new Function1() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplayOrientationWatch.scan$lambda$3(this.f$0, (Runnable) obj);
            }
        }, new Function1() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplayOrientationWatch.scan$lambda$4(this.f$0, (Runnable) obj);
            }
        }, new Function0() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DisplayOrientationWatch.scan$lambda$6(this.f$0);
            }
        });
        this.requestedOrientationTransactions = SetsKt.setOfNotNull((Object[]) new Integer[]{Companion.transactionCode("onActivityRequestedOrientationChanged"), Companion.transactionCode("onTaskRequestedOrientationChanged")});
        this.taskRemovedTransaction = Companion.transactionCode("onTaskRemoved");
        this.signal = new Binder() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$signal$1
            {
                attachInterface(null, DisplayOrientationWatch.TASK_LISTENER);
            }

            @Override // android.os.Binder
            protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
                Object objM13175constructorimpl3;
                Object objM13175constructorimpl4;
                Intrinsics.checkNotNullParameter(data, "data");
                if (!this.this$0.requestedOrientationTransactions.contains(Integer.valueOf(code))) {
                    Integer num = this.this$0.taskRemovedTransaction;
                    if (num != null && code == num.intValue()) {
                        DisplayOrientationWatch displayOrientationWatch = this.this$0;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            DisplayOrientationWatch$signal$1 displayOrientationWatch$signal$1 = this;
                            data.enforceInterface(DisplayOrientationWatch.TASK_LISTENER);
                            displayOrientationWatch.onTaskRemoved.invoke(Integer.valueOf(data.readInt()));
                            objM13175constructorimpl3 = Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl3);
                        if (it != null) {
                            Log.w("MikaShell", "task removal callback rejected", it);
                        }
                        this.this$0.scan.request();
                        return true;
                    }
                    boolean z2 = false;
                    if (1 <= code && code < 16777216) {
                        z2 = true;
                    }
                    if (z2) {
                        this.this$0.scan.request();
                        return true;
                    }
                    return super.onTransact(code, data, reply, flags);
                }
                DisplayOrientationWatch displayOrientationWatch2 = this.this$0;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    DisplayOrientationWatch$signal$1 displayOrientationWatch$signal$2 = this;
                    data.enforceInterface(DisplayOrientationWatch.TASK_LISTENER);
                    displayOrientationWatch2.onRequestedOrientation.invoke(Integer.valueOf(data.readInt()), Integer.valueOf(data.readInt()));
                    objM13175constructorimpl4 = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl4);
                if (it2 != null) {
                    Log.w("MikaShell", "display orientation callback rejected", it2);
                }
                this.this$0.scan.request();
                return true;
            }
        };
        try {
            Result.Companion companion = Result.INSTANCE;
            DisplayOrientationWatch $this$listener_u24lambda_u247 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Class.forName("android.app.ITaskStackListener$Stub").getMethod("asInterface", IBinder.class).invoke(null, $this$listener_u24lambda_u247.signal));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.listener = Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl;
        if (this.listener != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                DisplayOrientationWatch $this$listening_u24lambda_u249 = this;
                Object[] methods = $this$listening_u24lambda_u249.taskManager.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Object[] $this$first$iv = methods;
                int length = $this$first$iv.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    Object element$iv = $this$first$iv[i];
                    Method it = (Method) element$iv;
                    if (Intrinsics.areEqual(it.getName(), "registerTaskStackListener")) {
                        objM13175constructorimpl2 = Result.m13175constructorimpl(((Method) element$iv).invoke($this$listening_u24lambda_u249.taskManager, $this$listening_u24lambda_u249.listener));
                        break;
                    }
                    i++;
                }
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13182isSuccessimpl(objM13175constructorimpl2)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.listening = z;
        this.poll = new Runnable() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$poll$1
            @Override // java.lang.Runnable
            public void run() {
                if (!this.this$0.closed && ((Boolean) this.this$0.active.invoke()).booleanValue()) {
                    this.this$0.scan.request();
                    this.this$0.handler.postDelayed(this, 500L);
                }
            }
        };
        if (this.listening) {
            this.scan.request();
        } else {
            this.handler.post(this.poll);
        }
    }

    public /* synthetic */ DisplayOrientationWatch(Object obj, Function0 function0, Function2 function2, Function1 function1, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function2 function4;
        Function1 function5;
        if ((i & 4) == 0) {
            function4 = function2;
        } else {
            function4 = new Function2() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DisplayOrientationWatch._init_$lambda$0(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
        }
        if ((i & 8) == 0) {
            function5 = function1;
        } else {
            function5 = new Function1() { // from class: com.mibot.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DisplayOrientationWatch._init_$lambda$1(((Integer) obj2).intValue());
                }
            };
        }
        this(obj, function0, function4, function5, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(int it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scan$lambda$3(DisplayOrientationWatch this$0, Runnable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.handler.postDelayed(it, 50L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scan$lambda$4(DisplayOrientationWatch this$0, Runnable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.handler.removeCallbacks(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scan$lambda$6(DisplayOrientationWatch this$0) {
        Object objM13175constructorimpl;
        Function0<Unit> function0 = this$0.sync;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w("MikaShell", "display orientation scan failed", it);
        }
        return Unit.INSTANCE;
    }

    public final void close() {
        this.closed = true;
        this.scan.close();
        if (this.listening) {
            try {
                Result.Companion companion = Result.INSTANCE;
                DisplayOrientationWatch $this$close_u24lambda_u2411 = this;
                Object[] methods = $this$close_u24lambda_u2411.taskManager.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Object[] $this$first$iv = methods;
                for (Object element$iv : $this$first$iv) {
                    Method it = (Method) element$iv;
                    if (Intrinsics.areEqual(it.getName(), "unregisterTaskStackListener")) {
                        Result.m13175constructorimpl(((Method) element$iv).invoke($this$close_u24lambda_u2411.taskManager, $this$close_u24lambda_u2411.listener));
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.handler.removeCallbacksAndMessages(null);
        this.thread.quitSafely();
    }

    /* JADX INFO: compiled from: DisplayOrientationWatch.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/shell/DisplayOrientationWatch$Companion;", "", "<init>", "()V", "POLL_MS", "", "TASK_LISTENER", "", "transactionCode", "", "callback", "(Ljava/lang/String;)Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Integer transactionCode(String callback) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(callback, "callback");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Field $this$transactionCode_u24lambda_u241_u24lambda_u240 = Class.forName("android.app.ITaskStackListener$Stub").getDeclaredField("TRANSACTION_" + callback);
                $this$transactionCode_u24lambda_u241_u24lambda_u240.setAccessible(true);
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$transactionCode_u24lambda_u241_u24lambda_u240.getInt(null)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (Integer) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
    }
}
