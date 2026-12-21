package com.mibot.cap.phone.shell;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.core.cap.phone.AppAfterTask;
import com.openminis.app.mibot.module.ModuleCapability;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MainScreenWatch.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 *2\u00020\u0001:\u0002)*B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0012H\u0002J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0002J\b\u0010&\u001a\u00020 H\u0002J\b\u0010'\u001a\u00020\u0001H\u0003J\b\u0010(\u001a\u00020\u0012H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00060\u0018R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/mibot/cap/phone/shell/MainScreenWatch;", "", "taskManager", "Lkotlin/Function0;", "tasks", "", "Lcom/mibot/cap/phone/shell/MainScreenLog$Task;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "log", "Lcom/mibot/cap/phone/shell/MainScreenLog;", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "until", "", MainScreenWatch.KEY_LISTENING, "", "Ljava/lang/Boolean;", "queued", "Ljava/util/concurrent/atomic/AtomicBoolean;", "polling", "signal", "Lcom/mibot/cap/phone/shell/MainScreenWatch$StackSignal;", "watch", "", "windowMs", "arrivals", "Landroid/os/Bundle;", "since", AppAfterTask.CLOSE, "", "scanLocked", MainScreenWatch.KEY_NOW, "record", "scan", "onSignal", "poll", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, ModuleCapability.REGISTER, "StackSignal", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainScreenWatch {
    private static final long COALESCE_MS = 30;
    private static final String DESCRIPTOR = "android.app.ITaskStackListener";
    private static final long GRACE_MS = 2000;
    public static final String KEY_ACTIVITY = "activity";
    public static final String KEY_AT = "at";
    public static final String KEY_FROM = "from";
    public static final String KEY_LISTENING = "listening";
    public static final String KEY_NOW = "now";
    public static final String KEY_PACKAGE = "package";
    public static final String KEY_SAME_TASK = "sameTask";
    public static final String KEY_STANDARD = "standard";
    public static final String KEY_TASK = "task";
    public static final String KEY_USER = "user";
    private static final int MAX_WINDOW_MS = 30000;
    public static final long POLL_MS = 100;
    private static final String TAG = "MikaShell";
    private final Handler handler;
    private volatile Boolean listening;
    private final MainScreenLog log;
    private final AtomicBoolean polling;
    private final AtomicBoolean queued;
    private final StackSignal signal;
    private final Function0<Object> taskManager;
    private final Function0<List<MainScreenLog.Task>> tasks;
    private final HandlerThread thread;
    private volatile long until;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public MainScreenWatch(Function0<? extends Object> taskManager, Function0<? extends List<MainScreenLog.Task>> tasks) {
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.taskManager = taskManager;
        this.tasks = tasks;
        this.log = new MainScreenLog(0L, 1, null);
        HandlerThread $this$thread_u24lambda_u240 = new HandlerThread("mika-main-watch");
        $this$thread_u24lambda_u240.start();
        this.thread = $this$thread_u24lambda_u240;
        this.handler = new Handler(this.thread.getLooper());
        this.queued = new AtomicBoolean(false);
        this.polling = new AtomicBoolean(false);
        this.signal = new StackSignal();
    }

    public final int watch(int windowMs) {
        int top;
        long now = SystemClock.uptimeMillis();
        synchronized (this.log) {
            scanLocked(now, now < this.until);
            this.until = Math.max(this.until, ((long) RangesKt.coerceIn(windowMs, 0, 30000)) + now);
            top = this.log.getTopTaskId();
        }
        if (this.listening == null) {
            this.listening = Boolean.valueOf(register());
        }
        if (Intrinsics.areEqual((Object) this.listening, (Object) false) && this.polling.compareAndSet(false, true)) {
            this.handler.post(new MainScreenWatch$$ExternalSyntheticLambda0(this));
        }
        return top;
    }

    public final Bundle arrivals(long since) {
        Bundle bundle;
        synchronized (this.log) {
            long now = SystemClock.uptimeMillis();
            if (now < this.until + 2000) {
                scanLocked(now, true);
            }
            bundle = INSTANCE.toBundle(this.log.since(since), new MainScreenWatch$arrivals$1$1(this.log), Intrinsics.areEqual((Object) this.listening, (Object) true));
        }
        return bundle;
    }

    public final void close() {
        if (Intrinsics.areEqual((Object) this.listening, (Object) true)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MainScreenWatch $this$close_u24lambda_u244 = this;
                Object[] methods = $this$close_u24lambda_u244.taskManager.invoke().getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Object[] $this$first$iv = methods;
                for (Object element$iv : $this$first$iv) {
                    Method it = (Method) element$iv;
                    if (Intrinsics.areEqual(it.getName(), "unregisterTaskStackListener")) {
                        Result.m13175constructorimpl(((Method) element$iv).invoke($this$close_u24lambda_u244.taskManager.invoke(), $this$close_u24lambda_u244.listener()));
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.listening = null;
        this.thread.quitSafely();
    }

    private final void scanLocked(long now, boolean record) {
        try {
            this.log.scan(this.tasks.invoke(), now, record);
        } catch (Throwable t) {
            Log.w(TAG, "cannot list tasks", t);
        }
    }

    private final void scan() {
        long now = SystemClock.uptimeMillis();
        if (now >= this.until) {
            return;
        }
        synchronized (this.log) {
            scanLocked(now, true);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSignal() {
        if (SystemClock.uptimeMillis() < this.until && this.queued.compareAndSet(false, true)) {
            this.handler.postDelayed(new Runnable() { // from class: com.mibot.cap.phone.shell.MainScreenWatch$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MainScreenWatch.onSignal$lambda$6(this.f$0);
                }
            }, COALESCE_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSignal$lambda$6(MainScreenWatch this$0) {
        this$0.queued.set(false);
        this$0.scan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void poll() {
        if (SystemClock.uptimeMillis() >= this.until) {
            this.polling.set(false);
        } else {
            scan();
            this.handler.postDelayed(new MainScreenWatch$$ExternalSyntheticLambda0(this), 100L);
        }
    }

    private final Object listener() throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Class.forName("android.app.ITaskStackListener$Stub").getMethod("asInterface", IBinder.class).invoke(null, this.signal);
        Intrinsics.checkNotNull(objInvoke);
        return objInvoke;
    }

    private final boolean register() {
        try {
            Object am = this.taskManager.invoke();
            Object[] methods = am.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            Object[] $this$first$iv = methods;
            for (Object element$iv : $this$first$iv) {
                Method it = (Method) element$iv;
                if (Intrinsics.areEqual(it.getName(), "registerTaskStackListener") && it.getParameterTypes().length == 1) {
                    ((Method) element$iv).invoke(am, listener());
                    Log.i(TAG, "task stack listener registered");
                    return true;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable t) {
            Log.w(TAG, "task stack listener unavailable, polling instead", t);
            return false;
        }
    }

    /* JADX INFO: compiled from: MainScreenWatch.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0014¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/shell/MainScreenWatch$StackSignal;", "Landroid/os/Binder;", "<init>", "(Lcom/mibot/cap/phone/shell/MainScreenWatch;)V", "onTransact", "", "code", "", "data", "Landroid/os/Parcel;", "reply", "flags", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class StackSignal extends Binder {
        public StackSignal() {
            attachInterface(null, "android.app.ITaskStackListener");
        }

        @Override // android.os.Binder
        protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
            Intrinsics.checkNotNullParameter(data, "data");
            boolean z = false;
            if (1 <= code && code < 16777216) {
                z = true;
            }
            if (z) {
                MainScreenWatch.this.onSignal();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }
    }

    /* JADX INFO: compiled from: MainScreenWatch.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/cap/phone/shell/MainScreenWatch$Companion;", "", "<init>", "()V", "TAG", "", "DESCRIPTOR", "POLL_MS", "", "COALESCE_MS", "GRACE_MS", "MAX_WINDOW_MS", "", "KEY_TASK", "KEY_PACKAGE", "KEY_USER", "KEY_AT", "KEY_FROM", "KEY_SAME_TASK", "KEY_STANDARD", "KEY_ACTIVITY", "KEY_NOW", "KEY_LISTENING", "toBundle", "Landroid/os/Bundle;", "list", "", "Lcom/mibot/cap/phone/shell/MainScreenLog$Arrival;", MainScreenWatch.KEY_NOW, "Lkotlin/Function1;", MainScreenWatch.KEY_LISTENING, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Bundle toBundle(List<MainScreenLog.Arrival> list, Function1<? super Integer, Integer> now, boolean listening) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(now, "now");
            Bundle $this$toBundle_u24lambda_u249 = new Bundle();
            List<MainScreenLog.Arrival> $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MainScreenLog.Arrival it = (MainScreenLog.Arrival) item$iv$iv;
                destination$iv$iv.add(Integer.valueOf(it.getTaskId()));
            }
            $this$toBundle_u24lambda_u249.putIntArray(MainScreenWatch.KEY_TASK, CollectionsKt.toIntArray((List) destination$iv$iv));
            List<MainScreenLog.Arrival> $this$map$iv2 = list;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                MainScreenLog.Arrival it2 = (MainScreenLog.Arrival) item$iv$iv2;
                destination$iv$iv2.add(it2.getPackageName());
            }
            Collection thisCollection$iv = (List) destination$iv$iv2;
            $this$toBundle_u24lambda_u249.putStringArray(MainScreenWatch.KEY_PACKAGE, (String[]) thisCollection$iv.toArray(new String[0]));
            List<MainScreenLog.Arrival> $this$map$iv3 = list;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv3 : $this$map$iv3) {
                MainScreenLog.Arrival it3 = (MainScreenLog.Arrival) item$iv$iv3;
                destination$iv$iv3.add(Integer.valueOf(it3.getUserId()));
            }
            $this$toBundle_u24lambda_u249.putIntArray("user", CollectionsKt.toIntArray((List) destination$iv$iv3));
            List<MainScreenLog.Arrival> $this$map$iv4 = list;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
            for (Object item$iv$iv4 : $this$map$iv4) {
                MainScreenLog.Arrival it4 = (MainScreenLog.Arrival) item$iv$iv4;
                destination$iv$iv4.add(Long.valueOf(it4.getAt()));
            }
            $this$toBundle_u24lambda_u249.putLongArray(MainScreenWatch.KEY_AT, CollectionsKt.toLongArray((List) destination$iv$iv4));
            List<MainScreenLog.Arrival> $this$map$iv5 = list;
            Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
            for (Object item$iv$iv5 : $this$map$iv5) {
                MainScreenLog.Arrival it5 = (MainScreenLog.Arrival) item$iv$iv5;
                destination$iv$iv5.add(Integer.valueOf(it5.getFrom()));
            }
            $this$toBundle_u24lambda_u249.putIntArray(MainScreenWatch.KEY_FROM, CollectionsKt.toIntArray((List) destination$iv$iv5));
            List<MainScreenLog.Arrival> $this$map$iv6 = list;
            Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
            for (Object item$iv$iv6 : $this$map$iv6) {
                MainScreenLog.Arrival it6 = (MainScreenLog.Arrival) item$iv$iv6;
                destination$iv$iv6.add(Boolean.valueOf(it6.getSameTask()));
            }
            $this$toBundle_u24lambda_u249.putBooleanArray(MainScreenWatch.KEY_SAME_TASK, CollectionsKt.toBooleanArray((List) destination$iv$iv6));
            List<MainScreenLog.Arrival> $this$map$iv7 = list;
            Collection destination$iv$iv7 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
            for (Object item$iv$iv7 : $this$map$iv7) {
                MainScreenLog.Arrival it7 = (MainScreenLog.Arrival) item$iv$iv7;
                destination$iv$iv7.add(Boolean.valueOf(it7.getStandard()));
            }
            $this$toBundle_u24lambda_u249.putBooleanArray(MainScreenWatch.KEY_STANDARD, CollectionsKt.toBooleanArray((List) destination$iv$iv7));
            List<MainScreenLog.Arrival> $this$map$iv8 = list;
            Collection destination$iv$iv8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
            for (Object item$iv$iv8 : $this$map$iv8) {
                MainScreenLog.Arrival it8 = (MainScreenLog.Arrival) item$iv$iv8;
                destination$iv$iv8.add(it8.getTopActivity());
            }
            Collection thisCollection$iv2 = (List) destination$iv$iv8;
            $this$toBundle_u24lambda_u249.putStringArray(MainScreenWatch.KEY_ACTIVITY, (String[]) thisCollection$iv2.toArray(new String[0]));
            List<MainScreenLog.Arrival> $this$map$iv9 = list;
            Collection destination$iv$iv9 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
            for (Object item$iv$iv9 : $this$map$iv9) {
                MainScreenLog.Arrival it9 = (MainScreenLog.Arrival) item$iv$iv9;
                destination$iv$iv9.add(Integer.valueOf(now.invoke(Integer.valueOf(it9.getTaskId())).intValue()));
            }
            $this$toBundle_u24lambda_u249.putIntArray(MainScreenWatch.KEY_NOW, CollectionsKt.toIntArray((List) destination$iv$iv9));
            $this$toBundle_u24lambda_u249.putBoolean(MainScreenWatch.KEY_LISTENING, listening);
            return $this$toBundle_u24lambda_u249;
        }
    }
}
