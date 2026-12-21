package com.openminis.app.sandbox;

import android.os.Process;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.shell.HelperHandoff;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: GlobalShellThrottle.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002LMB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ`\u0010*\u001a\b\u0012\u0004\u0012\u0002H,0+\"\u0004\b\u0000\u0010,2\u0006\u0010-\u001a\u00020\u00052\b\b\u0002\u0010.\u001a\u00020\u00112\u0014\b\u0002\u0010/\u001a\u000e\u0012\u0004\u0012\u0002H,\u0012\u0004\u0012\u000201002\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H,03\u0012\u0006\u0012\u0004\u0018\u00010\u000100H\u0086@¢\u0006\u0002\u00104J9\u00105\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00052!\u00106\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020:00H\u0082@¢\u0006\u0002\u0010;JF\u0010<\u001a\u00020\u000726\u0010=\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(9\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020:0>H\u0082@¢\u0006\u0002\u0010@J\u0010\u0010A\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\u0007H\u0002J\u001d\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0007H\u0000¢\u0006\u0002\bGJ\u0019\u0010H\u001a\u0004\u0018\u00010\u00072\u0006\u0010I\u001a\u00020\u0005H\u0000¢\u0006\u0004\bJ\u0010KR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b'\u0010\u000bR\u0011\u0010(\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\u000b¨\u0006N"}, d2 = {"Lcom/openminis/app/sandbox/GlobalShellThrottle;", "", "<init>", "()V", "TAG", "", "PROCESS_BUDGET", "", "value", "processBudget", "getProcessBudget", "()I", "debugSetProcessBudget", "n", "(Ljava/lang/Integer;)I", "PROCESSES_PER_COMMAND", "MAX_QUEUE_WAIT_MS", "", "RESERVATION_MS", "POLL_MS", "MAX_RETRY_BACKOFF_MS", "processCounter", "Lkotlin/Function0;", "getProcessCounter$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setProcessCounter$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "clock", "getClock$app_githubDebug", "setClock$app_githubDebug", "admission", "Lkotlinx/coroutines/sync/Mutex;", "running", "Ljava/util/concurrent/atomic/AtomicInteger;", "waiting", "reservations", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Reservation;", "runningCount", "getRunningCount", "waitingCount", "getWaitingCount", "run", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "tag", "maxQueueWaitMs", "isStartFailure", "Lkotlin/Function1;", "", "block", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "admit", "onQueued", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "live", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitRoom", "announce", "Lkotlin/Function2;", "why", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reservedProcesses", "safeCount", "countDescendants", "procRoot", "Ljava/io/File;", "rootPid", "countDescendants$app_githubDebug", "parseParentPid", "stat", "parseParentPid$app_githubDebug", "(Ljava/lang/String;)Ljava/lang/Integer;", "Reservation", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlobalShellThrottle {
    public static final long MAX_QUEUE_WAIT_MS = 600000;
    private static final long MAX_RETRY_BACKOFF_MS = 5000;
    private static final long POLL_MS = 250;
    public static final int PROCESSES_PER_COMMAND = 4;
    public static final int PROCESS_BUDGET = 16;
    private static final long RESERVATION_MS = 2000;
    private static final String TAG = "GlobalShellThrottle";
    public static final GlobalShellThrottle INSTANCE = new GlobalShellThrottle();
    private static volatile int processBudget = 16;
    private static volatile Function0<Integer> processCounter = new Function0() { // from class: com.openminis.app.sandbox.GlobalShellThrottle$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(GlobalShellThrottle.processCounter$lambda$0());
        }
    };
    private static volatile Function0<Long> clock = new Function0() { // from class: com.openminis.app.sandbox.GlobalShellThrottle$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(GlobalShellThrottle.clock$lambda$1());
        }
    };
    private static final Mutex admission = MutexKt.Mutex$default(false, 1, null);
    private static final AtomicInteger running = new AtomicInteger(0);
    private static final AtomicInteger waiting = new AtomicInteger(0);
    private static final ConcurrentHashMap<Object, Reservation> reservations = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.sandbox.GlobalShellThrottle$admit$1, reason: invalid class name */
    /* JADX INFO: compiled from: GlobalShellThrottle.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.GlobalShellThrottle", f = "GlobalShellThrottle.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {290, 211}, m = "admit", n = {"tag", "onQueued", "announced", "$this$withLock_u24default$iv", "lockStart", "tag", "announced", "$this$withLock_u24default$iv", "lockStart"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return GlobalShellThrottle.this.admit(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.GlobalShellThrottle$awaitRoom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GlobalShellThrottle.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.GlobalShellThrottle", f = "GlobalShellThrottle.kt", i = {0, 0}, l = {228}, m = "awaitRoom", n = {"this", "announce"}, s = {"L$0", "L$1"})
    static final class C16911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16911(Continuation<? super C16911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GlobalShellThrottle.this.awaitRoom(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.GlobalShellThrottle$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GlobalShellThrottle.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.GlobalShellThrottle", f = "GlobalShellThrottle.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {153, 165, 185}, m = "run", n = {"this", "tag", "isStartFailure", "block", "queued", "lastLive", "maxQueueWaitMs", "retries", "queuedMs", "admitStart", "this", "tag", "isStartFailure", "block", "queued", "lastLive", HelperHandoff.KEY_TOKEN, "maxQueueWaitMs", "retries", "queuedMs", "this", "tag", "isStartFailure", "block", "queued", "lastLive", "maxQueueWaitMs", "retries", "queuedMs", "backoffStart"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "J$1", "J$2"})
    static final class C16921<T> extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C16921(Continuation<? super C16921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GlobalShellThrottle.this.run(null, 0L, null, null, this);
        }
    }

    private GlobalShellThrottle() {
    }

    public final int getProcessBudget() {
        return processBudget;
    }

    public final int debugSetProcessBudget(Integer n) {
        processBudget = RangesKt.coerceIn(n != null ? n.intValue() : 16, 4, 64);
        Log.i(TAG, "[T-loadtest-limits] processBudget=" + processBudget);
        return processBudget;
    }

    public final Function0<Integer> getProcessCounter$app_githubDebug() {
        return processCounter;
    }

    public final void setProcessCounter$app_githubDebug(Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        processCounter = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int processCounter$lambda$0() {
        return INSTANCE.countDescendants$app_githubDebug(new File("/proc"), Process.myPid());
    }

    public final Function0<Long> getClock$app_githubDebug() {
        return clock;
    }

    public final void setClock$app_githubDebug(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        clock = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long clock$lambda$1() {
        return System.nanoTime() / ((long) DurationKt.NANOS_IN_MILLIS);
    }

    /* JADX INFO: compiled from: GlobalShellThrottle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/GlobalShellThrottle$Reservation;", "", "atMs", "", "liveAtAdmission", "", "<init>", "(JI)V", "getAtMs", "()J", "getLiveAtAdmission", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Reservation {
        private final long atMs;
        private final int liveAtAdmission;

        public Reservation(long atMs, int liveAtAdmission) {
            this.atMs = atMs;
            this.liveAtAdmission = liveAtAdmission;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final int getLiveAtAdmission() {
            return this.liveAtAdmission;
        }
    }

    public final int getRunningCount() {
        return running.get();
    }

    public final int getWaitingCount() {
        return waiting.get();
    }

    /* JADX INFO: compiled from: GlobalShellThrottle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Ran", "QueueTimedOut", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome$QueueTimedOut;", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome$Ran;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Outcome<T> {
        public static final int $stable = 0;

        public /* synthetic */ Outcome(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Outcome() {
        }

        /* JADX INFO: compiled from: GlobalShellThrottle.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0015\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J<\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome$Ran;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome;", "value", "queuedMs", "", "queued", "", "startRetries", "", "<init>", "(Ljava/lang/Object;JZI)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getQueuedMs", "()J", "getQueued", "()Z", "getStartRetries", "()I", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Object;JZI)Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome$Ran;", "equals", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ran<T> extends Outcome<T> {
            public static final int $stable = 0;
            private final boolean queued;
            private final long queuedMs;
            private final int startRetries;
            private final T value;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ran copy$default(Ran ran, Object obj, long j, boolean z, int i, int i2, Object obj2) {
                if ((i2 & 1) != 0) {
                    obj = ran.value;
                }
                if ((i2 & 2) != 0) {
                    j = ran.queuedMs;
                }
                long j2 = j;
                if ((i2 & 4) != 0) {
                    z = ran.queued;
                }
                boolean z2 = z;
                if ((i2 & 8) != 0) {
                    i = ran.startRetries;
                }
                return ran.copy(obj, j2, z2, i);
            }

            public final T component1() {
                return this.value;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getQueuedMs() {
                return this.queuedMs;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getQueued() {
                return this.queued;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getStartRetries() {
                return this.startRetries;
            }

            public final Ran<T> copy(T value, long queuedMs, boolean queued, int startRetries) {
                return new Ran<>(value, queuedMs, queued, startRetries);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ran)) {
                    return false;
                }
                Ran ran = (Ran) other;
                return Intrinsics.areEqual(this.value, ran.value) && this.queuedMs == ran.queuedMs && this.queued == ran.queued && this.startRetries == ran.startRetries;
            }

            public int hashCode() {
                return ((((((this.value == null ? 0 : this.value.hashCode()) * 31) + Long.hashCode(this.queuedMs)) * 31) + Boolean.hashCode(this.queued)) * 31) + Integer.hashCode(this.startRetries);
            }

            public String toString() {
                return "Ran(value=" + this.value + ", queuedMs=" + this.queuedMs + ", queued=" + this.queued + ", startRetries=" + this.startRetries + ")";
            }

            public final T getValue() {
                return this.value;
            }

            public final long getQueuedMs() {
                return this.queuedMs;
            }

            public final boolean getQueued() {
                return this.queued;
            }

            public final int getStartRetries() {
                return this.startRetries;
            }

            public Ran(T t, long queuedMs, boolean queued, int startRetries) {
                super(null);
                this.value = t;
                this.queuedMs = queuedMs;
                this.queued = queued;
                this.startRetries = startRetries;
            }
        }

        /* JADX INFO: compiled from: GlobalShellThrottle.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome$QueueTimedOut;", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome;", "", "waitedMs", "", "lastLiveCount", "", "<init>", "(JI)V", "getWaitedMs", "()J", "getLastLiveCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class QueueTimedOut extends Outcome {
            public static final int $stable = 0;
            private final int lastLiveCount;
            private final long waitedMs;

            public static /* synthetic */ QueueTimedOut copy$default(QueueTimedOut queueTimedOut, long j, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    j = queueTimedOut.waitedMs;
                }
                if ((i2 & 2) != 0) {
                    i = queueTimedOut.lastLiveCount;
                }
                return queueTimedOut.copy(j, i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getWaitedMs() {
                return this.waitedMs;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getLastLiveCount() {
                return this.lastLiveCount;
            }

            public final QueueTimedOut copy(long waitedMs, int lastLiveCount) {
                return new QueueTimedOut(waitedMs, lastLiveCount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof QueueTimedOut)) {
                    return false;
                }
                QueueTimedOut queueTimedOut = (QueueTimedOut) other;
                return this.waitedMs == queueTimedOut.waitedMs && this.lastLiveCount == queueTimedOut.lastLiveCount;
            }

            public int hashCode() {
                return (Long.hashCode(this.waitedMs) * 31) + Integer.hashCode(this.lastLiveCount);
            }

            public String toString() {
                return "QueueTimedOut(waitedMs=" + this.waitedMs + ", lastLiveCount=" + this.lastLiveCount + ")";
            }

            public QueueTimedOut(long waitedMs, int lastLiveCount) {
                super(null);
                this.waitedMs = waitedMs;
                this.lastLiveCount = lastLiveCount;
            }

            public final int getLastLiveCount() {
                return this.lastLiveCount;
            }

            public final long getWaitedMs() {
                return this.waitedMs;
            }
        }
    }

    public static /* synthetic */ Object run$default(GlobalShellThrottle globalShellThrottle, String str, long j, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        long j2;
        Function1 function3;
        if ((i & 2) == 0) {
            j2 = j;
        } else {
            j2 = 600000;
        }
        if ((i & 4) == 0) {
            function3 = function1;
        } else {
            function3 = new Function1() { // from class: com.openminis.app.sandbox.GlobalShellThrottle$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(GlobalShellThrottle.run$lambda$2(obj2));
                }
            };
        }
        return globalShellThrottle.run(str, j2, function3, function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x016b  */
    /* JADX WARN: Code duplicated, block: B:23:0x017a  */
    /* JADX WARN: Code duplicated, block: B:25:0x01ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:30:0x01da  */
    /* JADX WARN: Code duplicated, block: B:32:0x0222  */
    /* JADX WARN: Code duplicated, block: B:35:0x0284 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0285  */
    /* JADX WARN: Code duplicated, block: B:39:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:44:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x0304  */
    /* JADX WARN: Code duplicated, block: B:49:0x032a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0362  */
    /* JADX WARN: Code duplicated, block: B:53:0x03d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x03d7 -> B:55:0x03e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <T> java.lang.Object run(java.lang.String r33, long r34, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r36, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r37, kotlin.coroutines.Continuation<? super com.openminis.app.sandbox.GlobalShellThrottle.Outcome<? extends T>> r38) {
        /*
            Method dump skipped, instruction units count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.sandbox.GlobalShellThrottle.run(java.lang.String, long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$2(Object it) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x0044, B:33:0x00e7, B:35:0x00f1, B:37:0x0135, B:26:0x00a9, B:28:0x00bc, B:29:0x00c7), top: B:46:0x0028, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:13:0x0044, B:33:0x00e7, B:35:0x00f1, B:37:0x0135, B:26:0x00a9, B:28:0x00bc, B:29:0x00c7), top: B:46:0x0028, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object admit(String tag, Function1<? super Integer, Unit> function1, Continuation<? super Integer> continuation) {
        AnonymousClass1 anonymousClass1;
        Function1<? super Integer, Unit> function2;
        Mutex $this$withLock_u24default$iv;
        String tag2;
        Ref.BooleanRef announced;
        long lockStart;
        Object owner$iv;
        Object objAwaitRoom;
        String tag3;
        int i;
        int live;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (anonymousClass2.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        function2 = function1;
                        Ref.BooleanRef announced2 = new Ref.BooleanRef();
                        waiting.incrementAndGet();
                        long lockStart2 = clock.invoke().longValue();
                        $this$withLock_u24default$iv = admission;
                        anonymousClass2.L$0 = tag;
                        anonymousClass2.L$1 = function2;
                        anonymousClass2.L$2 = announced2;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv;
                        anonymousClass2.J$0 = lockStart2;
                        anonymousClass2.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tag2 = tag;
                        announced = announced2;
                        lockStart = lockStart2;
                        owner$iv = null;
                        if (clock.invoke().longValue() - lockStart >= 250) {
                            admit$announce(announced, function2, tag2, INSTANCE.safeCount(), "behind earlier queued commands");
                        }
                        GlobalShellThrottle globalShellThrottle = INSTANCE;
                        GlobalShellThrottle$admit$2$live$1 globalShellThrottle$admit$2$live$1 = new GlobalShellThrottle$admit$2$live$1(announced, function2, tag2);
                        anonymousClass2.L$0 = tag2;
                        anonymousClass2.L$1 = announced;
                        anonymousClass2.L$2 = $this$withLock_u24default$iv;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.J$0 = lockStart;
                        anonymousClass2.label = 2;
                        objAwaitRoom = globalShellThrottle.awaitRoom(globalShellThrottle$admit$2$live$1, anonymousClass2);
                        if (objAwaitRoom == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tag3 = tag2;
                        i = 0;
                        live = ((Number) objAwaitRoom).intValue();
                        if (announced.element) {
                            Log.i(TAG, "[" + tag3 + "] dequeued after " + (clock.invoke().longValue() - lockStart) + "ms (live=" + live + ")");
                        }
                        Integer numBoxInt = Boxing.boxInt(live);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        waiting.decrementAndGet();
                        return numBoxInt;
                    case 1:
                        lockStart = anonymousClass2.J$0;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) anonymousClass2.L$3;
                        announced = (Ref.BooleanRef) anonymousClass2.L$2;
                        function2 = (Function1) anonymousClass2.L$1;
                        tag2 = (String) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        if (clock.invoke().longValue() - lockStart >= 250) {
                            admit$announce(announced, function2, tag2, INSTANCE.safeCount(), "behind earlier queued commands");
                        }
                        GlobalShellThrottle globalShellThrottle2 = INSTANCE;
                        GlobalShellThrottle$admit$2$live$1 globalShellThrottle$admit$2$live$2 = new GlobalShellThrottle$admit$2$live$1(announced, function2, tag2);
                        anonymousClass2.L$0 = tag2;
                        anonymousClass2.L$1 = announced;
                        anonymousClass2.L$2 = $this$withLock_u24default$iv;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.J$0 = lockStart;
                        anonymousClass2.label = 2;
                        objAwaitRoom = globalShellThrottle2.awaitRoom(globalShellThrottle$admit$2$live$2, anonymousClass2);
                        if (objAwaitRoom == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tag3 = tag2;
                        i = 0;
                        live = ((Number) objAwaitRoom).intValue();
                        if (announced.element) {
                            Log.i(TAG, "[" + tag3 + "] dequeued after " + (clock.invoke().longValue() - lockStart) + "ms (live=" + live + ")");
                        }
                        Integer numBoxInt2 = Boxing.boxInt(live);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        waiting.decrementAndGet();
                        return numBoxInt2;
                    case 2:
                        i = 0;
                        lockStart = anonymousClass2.J$0;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) anonymousClass2.L$2;
                        announced = (Ref.BooleanRef) anonymousClass2.L$1;
                        tag3 = (String) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        objAwaitRoom = $result;
                        live = ((Number) objAwaitRoom).intValue();
                        if (announced.element) {
                            Log.i(TAG, "[" + tag3 + "] dequeued after " + (clock.invoke().longValue() - lockStart) + "ms (live=" + live + ")");
                        }
                        Integer numBoxInt3 = Boxing.boxInt(live);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        waiting.decrementAndGet();
                        return numBoxInt3;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        } catch (Throwable th2) {
            waiting.decrementAndGet();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void admit$announce(Ref.BooleanRef announced, Function1<? super Integer, Unit> function1, String $tag, int live, String why) {
        if (announced.element) {
            return;
        }
        announced.element = true;
        function1.invoke(Integer.valueOf(live));
        Log.i(TAG, "[" + $tag + "] queued: " + why + " (live=" + live + " running=" + running.get() + " waiting=" + waiting.get() + " budget=" + processBudget + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitRoom(Function2<? super Integer, ? super String, Unit> function2, Continuation<? super Integer> continuation) {
        C16911 c16911;
        GlobalShellThrottle globalShellThrottle;
        if (continuation instanceof C16911) {
            c16911 = (C16911) continuation;
            if ((c16911.label & Integer.MIN_VALUE) != 0) {
                c16911.label -= Integer.MIN_VALUE;
            } else {
                c16911 = new C16911(continuation);
            }
        } else {
            c16911 = new C16911(continuation);
        }
        Object $result = c16911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16911.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                globalShellThrottle = this;
                break;
            case 1:
                function2 = (Function2) c16911.L$1;
                globalShellThrottle = (GlobalShellThrottle) c16911.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            int live = globalShellThrottle.safeCount();
            int reserved = globalShellThrottle.reservedProcesses(live);
            if (running.get() == 0 || live + reserved + 4 <= processBudget) {
                return Boxing.boxInt(live);
            }
            function2.invoke(Boxing.boxInt(live), "process budget full");
            c16911.L$0 = globalShellThrottle;
            c16911.L$1 = function2;
            c16911.label = 1;
        } while (DelayKt.delay(250L, c16911) != coroutine_suspended);
        return coroutine_suspended;
    }

    private final int reservedProcesses(int live) {
        long now = clock.invoke().longValue();
        Iterable iterableValues = reservations.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            Reservation it2 = (Reservation) element$iv$iv;
            if (now - it2.getAtMs() < 2000) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List young = (List) destination$iv$iv;
        if (young.isEmpty()) {
            return 0;
        }
        Iterator it3 = young.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        Reservation it4 = (Reservation) it3.next();
        int liveAtAdmission = it4.getLiveAtAdmission();
        while (it3.hasNext()) {
            Reservation it5 = (Reservation) it3.next();
            int liveAtAdmission2 = it5.getLiveAtAdmission();
            if (liveAtAdmission > liveAtAdmission2) {
                liveAtAdmission = liveAtAdmission2;
            }
        }
        int grown = RangesKt.coerceAtLeast(live - liveAtAdmission, 0);
        return RangesKt.coerceAtLeast((young.size() * 4) - grown, 0);
    }

    private final int safeCount() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            GlobalShellThrottle globalShellThrottle = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(processCounter.invoke().intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "process count failed: " + it.getMessage());
            objM13175constructorimpl = 0;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    public final int countDescendants$app_githubDebug(File procRoot, int rootPid) {
        Object answer$iv;
        Object objM13175constructorimpl;
        Integer parentPid$app_githubDebug;
        Intrinsics.checkNotNullParameter(procRoot, "procRoot");
        HashMap parentOf = new HashMap();
        File[] fileArrListFiles = procRoot.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Integer intOrNull = StringsKt.toIntOrNull(name);
                if (intOrNull != null) {
                    int pid = intOrNull.intValue();
                    GlobalShellThrottle globalShellThrottle = INSTANCE;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readText$default(new File(file, "stat"), null, 1, null));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    String stat = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                    if (stat != null && (parentPid$app_githubDebug = INSTANCE.parseParentPid$app_githubDebug(stat)) != null) {
                        parentOf.put(Integer.valueOf(pid), Integer.valueOf(parentPid$app_githubDebug.intValue()));
                    }
                }
            }
        }
        HashMap children = new HashMap();
        for (Map.Entry entry : parentOf.entrySet()) {
            int pid2 = ((Number) entry.getKey()).intValue();
            int ppid = ((Number) entry.getValue()).intValue();
            HashMap $this$getOrPut$iv = children;
            Integer numValueOf = Integer.valueOf(ppid);
            Object value$iv = $this$getOrPut$iv.get(numValueOf);
            if (value$iv == null) {
                answer$iv = new ArrayList();
                $this$getOrPut$iv.put(numValueOf, answer$iv);
            } else {
                answer$iv = value$iv;
            }
            ((List) answer$iv).add(Integer.valueOf(pid2));
        }
        int count = 0;
        List listEmptyList = (List) children.get(Integer.valueOf(rootPid));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayDeque stack = new ArrayDeque(listEmptyList);
        HashSet seen = new HashSet();
        while (!stack.isEmpty()) {
            int pid3 = ((Number) stack.removeLast()).intValue();
            if (seen.add(Integer.valueOf(pid3))) {
                count++;
                List it = (List) children.get(Integer.valueOf(pid3));
                if (it != null) {
                    stack.addAll(it);
                }
            }
        }
        return count;
    }

    public final Integer parseParentPid$app_githubDebug(String stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        int close = StringsKt.lastIndexOf$default((CharSequence) stat, ')', 0, false, 6, (Object) null);
        if (close < 0) {
            return null;
        }
        String strSubstring = stat.substring(close + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        List fields = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) strSubstring).toString(), new char[]{' '}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt.getOrNull(fields, 1);
        if (str != null) {
            return StringsKt.toIntOrNull(str);
        }
        return null;
    }
}
