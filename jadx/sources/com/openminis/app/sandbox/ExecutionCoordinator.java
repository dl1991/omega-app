package com.openminis.app.sandbox;

import android.content.Context;
import android.util.Log;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.NetworkShellEnvironment;
import com.openminis.app.network.ShellTransparentNet;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: ExecutionCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003[\\]B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u0019J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J\u000e\u0010,\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u001bJX\u00102\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u00103J\u0015\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\rH\u0000¢\u0006\u0002\b7J\u001d\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020;H\u0000¢\u0006\u0002\b<JF\u0010=\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010>J\u001e\u0010@\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010BJ*\u0010C\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010D\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010EJ\u001c\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050G2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0012\u0010H\u001a\u0004\u0018\u00010$2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u000e\u0010I\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0005J\u0012\u0010J\u001a\u00020\u00142\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u000e\u0010K\u001a\u00020;2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010N\u001a\u0002052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0011J\u0010\u0010P\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0018\u0010Q\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0005H\u0002J\u0010\u0010U\u001a\u00020;2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0006\u0010J\u001a\u00020\u0014J\u000e\u0010V\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010WJ\u001e\u0010X\u001a\u00020\u00142\u000e\b\u0002\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00050.H\u0086@¢\u0006\u0002\u0010ZR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0#X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020*0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050.0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020;X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020M0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/openminis/app/sandbox/ExecutionCoordinator;", "", "<init>", "()V", "TAG", "", "executionStrategy", "Lcom/openminis/app/sandbox/ShellExecutionStrategy;", "getExecutionStrategy$app_githubDebug", "()Lcom/openminis/app/sandbox/ShellExecutionStrategy;", "setExecutionStrategy$app_githubDebug", "(Lcom/openminis/app/sandbox/ShellExecutionStrategy;)V", "executeFresh", "Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;", "sessionId", DshToolRegistry.COMMAND_TOOL, "timeout", "", "lineCallback", "Lkotlin/Function1;", "", "fsSessionId", "stopEpoch", "spawned", "Ljava/util/concurrent/atomic/AtomicBoolean;", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Ljava/lang/String;JLjava/util/concurrent/atomic/AtomicBoolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appContext", "Landroid/content/Context;", "envVarRepository", "Lcom/openminis/app/data/repository/EnvVarRepository;", "getEnvVarRepository", "()Lcom/openminis/app/data/repository/EnvVarRepository;", "setEnvVarRepository", "(Lcom/openminis/app/data/repository/EnvVarRepository;)V", "shells", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/openminis/app/sandbox/PersistentShell;", "freshShells", "", "Lcom/openminis/app/sandbox/FreshProcessShell;", "newFreshShellSet", "mutexes", "Lkotlinx/coroutines/sync/Mutex;", "mountedSessionIds", "mountedSessionIdFor", "lastInjectedKeys", "", "globalLock", "init", "context", "execute", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStartFailure", "", "result", "isStartFailure$app_githubDebug", "queueNote", "queuedMs", "startRetries", "", "queueNote$app_githubDebug", "executeWarm", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_SHELLS_PER_SESSION", "acquireShellLease", "Lcom/openminis/app/sandbox/ExecutionCoordinator$ShellLease;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrCreateShell", "chatSessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildSessionBindMounts", "", "removeSessionShells", "sessionDidTerminate", "stopCurrentCommand", "interruptForegroundCommands", "stopEpochs", "Ljava/util/concurrent/atomic/AtomicLong;", "stoppedSince", "epoch", "bumpStopEpoch", "notStarted", "phase", "NOT_STARTED_OUTPUT", "STOP_WATCH_MS", "stopFreshShells", "broadcastTimezoneChange", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "broadcastProxyChange", "cleared", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CommandResult", "ShellLease", "StoppedBeforeStart", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExecutionCoordinator {
    private static final int MAX_SHELLS_PER_SESSION = 4;
    public static final String NOT_STARTED_OUTPUT = "[Cancelled] Stopped by the user before the command started; nothing was run.";
    private static final long STOP_WATCH_MS = 200;
    private static final String TAG = "ExecutionCoordinator";
    private static Context appContext;
    private static EnvVarRepository envVarRepository;
    public static final ExecutionCoordinator INSTANCE = new ExecutionCoordinator();
    private static volatile ShellExecutionStrategy executionStrategy = ShellExecutionStrategy.INSTANCE.getDEFAULT();
    private static final ConcurrentHashMap<String, PersistentShell> shells = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Set<FreshProcessShell>> freshShells = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Mutex> mutexes = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> mountedSessionIds = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Set<String>> lastInjectedKeys = new ConcurrentHashMap<>();
    private static final Mutex globalLock = MutexKt.Mutex$default(false, 1, null);
    private static final ConcurrentHashMap<String, AtomicLong> stopEpochs = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$acquireShellLease$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2}, l = {545, 552, 555}, m = "acquireShellLease", n = {"key", "mutex", "this", "sessionId", "fsSessionId", "key", "mutex", "key", "mutex"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.acquireShellLease(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$broadcastProxyChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0}, l = {848}, m = "broadcastProxyChange", n = {"env"}, s = {"L$0"})
    static final class C16851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16851(Continuation<? super C16851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.broadcastProxyChange(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$broadcastTimezoneChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0}, l = {821}, m = "broadcastTimezoneChange", n = {"tz", "tzMap"}, s = {"L$0", "L$1"})
    static final class C16861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16861(Continuation<? super C16861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.broadcastTimezoneChange(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {StatusLine.HTTP_TEMP_REDIRECT, 339}, m = "execute", n = {"this", "sessionId", DshToolRegistry.COMMAND_TOOL, "lineCallback", "fsSessionId", "timeout", "epoch", "this", "sessionId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1"})
    static final class C16871 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16871(Continuation<? super C16871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.execute(null, null, 0L, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$executeFresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {128, 151}, m = "executeFresh", n = {"sessionId", DshToolRegistry.COMMAND_TOOL, "lineCallback", "spawned", "bindMounts", "envVars", "timeout", "stopEpoch", "startTime", "startTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "J$2", "J$0"})
    static final class C16881 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16881(Continuation<? super C16881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.executeFresh(null, null, 0L, null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$executeWarm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2}, l = {427, 457, 461}, m = "executeWarm", n = {"sessionId", DshToolRegistry.COMMAND_TOOL, "lineCallback", "timeout", DshToolRegistry.COMMAND_TOOL, "lineCallback", "lease", ShellTransparentNet.SHELL_TAG, "envVars", "timeout", "startTime", "lease", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "J$0"})
    static final class C16891 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C16891(Continuation<? super C16891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.executeWarm(null, null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$getOrCreateShell$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator", f = "ExecutionCoordinator.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {859, 600}, m = "getOrCreateShell", n = {"sessionId", "fsSessionId", "chatSessionId", "$this$withLock_u24default$iv", "sessionId", "$this$withLock_u24default$iv", "bindMounts", ShellTransparentNet.SHELL_TAG}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C16901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C16901(Continuation<? super C16901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExecutionCoordinator.this.getOrCreateShell(null, null, null, this);
        }
    }

    private ExecutionCoordinator() {
    }

    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;", "", "output", "", "exitCode", "", "durationMs", "", "queueNote", "<init>", "(Ljava/lang/String;IJLjava/lang/String;)V", "getOutput", "()Ljava/lang/String;", "getExitCode", "()I", "getDurationMs", "()J", "getQueueNote", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CommandResult {
        public static final int $stable = 0;
        private final long durationMs;
        private final int exitCode;
        private final String output;
        private final String queueNote;

        public static /* synthetic */ CommandResult copy$default(CommandResult commandResult, String str, int i, long j, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = commandResult.output;
            }
            if ((i2 & 2) != 0) {
                i = commandResult.exitCode;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                j = commandResult.durationMs;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                str2 = commandResult.queueNote;
            }
            return commandResult.copy(str, i3, j2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOutput() {
            return this.output;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getExitCode() {
            return this.exitCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getQueueNote() {
            return this.queueNote;
        }

        public final CommandResult copy(String output, int exitCode, long durationMs, String queueNote) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new CommandResult(output, exitCode, durationMs, queueNote);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommandResult)) {
                return false;
            }
            CommandResult commandResult = (CommandResult) other;
            return Intrinsics.areEqual(this.output, commandResult.output) && this.exitCode == commandResult.exitCode && this.durationMs == commandResult.durationMs && Intrinsics.areEqual(this.queueNote, commandResult.queueNote);
        }

        public int hashCode() {
            return (((((this.output.hashCode() * 31) + Integer.hashCode(this.exitCode)) * 31) + Long.hashCode(this.durationMs)) * 31) + (this.queueNote == null ? 0 : this.queueNote.hashCode());
        }

        public String toString() {
            return "CommandResult(output=" + this.output + ", exitCode=" + this.exitCode + ", durationMs=" + this.durationMs + ", queueNote=" + this.queueNote + ")";
        }

        public CommandResult(String output, int exitCode, long durationMs, String queueNote) {
            Intrinsics.checkNotNullParameter(output, "output");
            this.output = output;
            this.exitCode = exitCode;
            this.durationMs = durationMs;
            this.queueNote = queueNote;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ CommandResult(String str, int i, long j, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            if ((i2 & 8) == 0) {
                str3 = str2;
            } else {
                str3 = null;
            }
            this(str, i, j, str3);
        }

        public final String getOutput() {
            return this.output;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final String getQueueNote() {
            return this.queueNote;
        }
    }

    public final ShellExecutionStrategy getExecutionStrategy$app_githubDebug() {
        return executionStrategy;
    }

    public final void setExecutionStrategy$app_githubDebug(ShellExecutionStrategy shellExecutionStrategy) {
        Intrinsics.checkNotNullParameter(shellExecutionStrategy, "<set-?>");
        executionStrategy = shellExecutionStrategy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x011e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0132  */
    /* JADX WARN: Code duplicated, block: B:34:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x018c  */
    /* JADX WARN: Code duplicated, block: B:39:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object executeFresh(String sessionId, String command, long timeout, Function1<? super String, Unit> function1, String str, long stopEpoch, AtomicBoolean spawned, Continuation<? super CommandResult> continuation) throws Throwable {
        C16881 c16881;
        Map<String, String> mapEmptyMap;
        Function1<? super String, Unit> function2;
        Map<String, String> map;
        long stopEpoch2;
        long timeout2;
        String sessionId2;
        boolean z;
        AtomicBoolean spawned2;
        int i;
        Object $result;
        Object objExecuteFresh$attempt;
        String command2;
        long startTime;
        Map<String, String> map2;
        String rawOutput;
        int exitCode;
        long firstDurationMs;
        SeccompFallbackPolicy seccompFallbackPolicy;
        Integer numBoxInt;
        Object obj;
        long startTime2;
        Object objExecuteFresh$attempt2;
        String truncated;
        if (continuation instanceof C16881) {
            c16881 = (C16881) continuation;
            if ((c16881.label & Integer.MIN_VALUE) != 0) {
                c16881.label -= Integer.MIN_VALUE;
            } else {
                c16881 = new C16881(continuation);
            }
        } else {
            c16881 = new C16881(continuation);
        }
        Object $result2 = c16881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16881.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                String fsSessionId = str;
                long startTime3 = System.currentTimeMillis();
                if (fsSessionId == null) {
                    fsSessionId = sessionId;
                }
                Map<String, String> mapBuildSessionBindMounts = buildSessionBindMounts(fsSessionId);
                EnvVarRepository envVarRepository2 = envVarRepository;
                if (envVarRepository2 == null || (mapEmptyMap = envVarRepository2.allAsDict()) == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map<String, String> map3 = mapEmptyMap;
                c16881.L$0 = sessionId;
                c16881.L$1 = command;
                c16881.L$2 = function1;
                c16881.L$3 = spawned;
                c16881.L$4 = mapBuildSessionBindMounts;
                c16881.L$5 = map3;
                c16881.J$0 = timeout;
                c16881.J$1 = stopEpoch;
                c16881.J$2 = startTime3;
                c16881.label = 1;
                function2 = function1;
                map = map3;
                stopEpoch2 = stopEpoch;
                timeout2 = timeout;
                sessionId2 = sessionId;
                z = true;
                spawned2 = spawned;
                i = 2;
                $result = coroutine_suspended;
                objExecuteFresh$attempt = executeFresh$attempt(sessionId, mapBuildSessionBindMounts, stopEpoch, spawned, command, timeout, map, function2, false, c16881);
                if (objExecuteFresh$attempt == $result) {
                    return $result;
                }
                command2 = command;
                startTime = startTime3;
                map2 = mapBuildSessionBindMounts;
                Pair pair = (Pair) objExecuteFresh$attempt;
                rawOutput = (String) pair.component1();
                exitCode = ((Number) pair.component2()).intValue();
                firstDurationMs = System.currentTimeMillis() - startTime;
                seccompFallbackPolicy = SeccompFallbackPolicy.INSTANCE;
                numBoxInt = Boxing.boxInt(exitCode);
                if (rawOutput.length() <= 0) {
                    z = false;
                }
                if (seccompFallbackPolicy.shouldRetryWithoutSeccomp(numBoxInt, firstDurationMs, z, false)) {
                    AppLogger.INSTANCE.warning(TAG, SeccompFallbackPolicy.INSTANCE.retryLogLine(Boxing.boxInt(exitCode), firstDurationMs, "fresh shell command"));
                    c16881.L$0 = null;
                    c16881.L$1 = null;
                    c16881.L$2 = null;
                    c16881.L$3 = null;
                    c16881.L$4 = null;
                    c16881.L$5 = null;
                    c16881.J$0 = startTime;
                    c16881.label = i;
                    obj = null;
                    startTime2 = startTime;
                    objExecuteFresh$attempt2 = executeFresh$attempt(sessionId2, map2, stopEpoch2, spawned2, command2, timeout2, map, function2, true, c16881);
                    if (objExecuteFresh$attempt2 == $result) {
                        return $result;
                    }
                    Pair retried = (Pair) objExecuteFresh$attempt2;
                    rawOutput = (String) retried.getFirst();
                    exitCode = ((Number) retried.getSecond()).intValue();
                    startTime = startTime2;
                } else {
                    obj = null;
                }
                long durationMs = System.currentTimeMillis() - startTime;
                truncated = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(rawOutput), 0, i, obj);
                if (exitCode != 0 && exitCode != 124) {
                    truncated = ShellExitCode.INSTANCE.ensureSuffix(truncated, exitCode);
                }
                String output = truncated;
                return new CommandResult(output, exitCode, durationMs, null, 8, null);
            case 1:
                long startTime4 = c16881.J$2;
                long stopEpoch3 = c16881.J$1;
                long timeout3 = c16881.J$0;
                Map<String, String> map4 = (Map) c16881.L$5;
                Map<String, String> map5 = (Map) c16881.L$4;
                AtomicBoolean spawned3 = (AtomicBoolean) c16881.L$3;
                Function1<? super String, Unit> function3 = (Function1) c16881.L$2;
                String command3 = (String) c16881.L$1;
                String sessionId3 = (String) c16881.L$0;
                ResultKt.throwOnFailure($result2);
                sessionId2 = sessionId3;
                stopEpoch2 = stopEpoch3;
                timeout2 = timeout3;
                map2 = map5;
                map = map4;
                spawned2 = spawned3;
                command2 = command3;
                function2 = function3;
                i = 2;
                z = true;
                $result = coroutine_suspended;
                startTime = startTime4;
                objExecuteFresh$attempt = $result2;
                Pair pair2 = (Pair) objExecuteFresh$attempt;
                rawOutput = (String) pair2.component1();
                exitCode = ((Number) pair2.component2()).intValue();
                firstDurationMs = System.currentTimeMillis() - startTime;
                seccompFallbackPolicy = SeccompFallbackPolicy.INSTANCE;
                numBoxInt = Boxing.boxInt(exitCode);
                if (rawOutput.length() <= 0) {
                    z = false;
                }
                if (seccompFallbackPolicy.shouldRetryWithoutSeccomp(numBoxInt, firstDurationMs, z, false)) {
                    AppLogger.INSTANCE.warning(TAG, SeccompFallbackPolicy.INSTANCE.retryLogLine(Boxing.boxInt(exitCode), firstDurationMs, "fresh shell command"));
                    c16881.L$0 = null;
                    c16881.L$1 = null;
                    c16881.L$2 = null;
                    c16881.L$3 = null;
                    c16881.L$4 = null;
                    c16881.L$5 = null;
                    c16881.J$0 = startTime;
                    c16881.label = i;
                    obj = null;
                    startTime2 = startTime;
                    objExecuteFresh$attempt2 = executeFresh$attempt(sessionId2, map2, stopEpoch2, spawned2, command2, timeout2, map, function2, true, c16881);
                    if (objExecuteFresh$attempt2 == $result) {
                        return $result;
                    }
                    Pair retried2 = (Pair) objExecuteFresh$attempt2;
                    rawOutput = (String) retried2.getFirst();
                    exitCode = ((Number) retried2.getSecond()).intValue();
                    startTime = startTime2;
                } else {
                    obj = null;
                }
                long durationMs2 = System.currentTimeMillis() - startTime;
                truncated = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(rawOutput), 0, i, obj);
                if (exitCode != 0) {
                    truncated = ShellExitCode.INSTANCE.ensureSuffix(truncated, exitCode);
                }
                String output2 = truncated;
                return new CommandResult(output2, exitCode, durationMs2, null, 8, null);
            case 2:
                long startTime5 = c16881.J$0;
                ResultKt.throwOnFailure($result2);
                startTime2 = startTime5;
                objExecuteFresh$attempt2 = $result2;
                i = 2;
                obj = null;
                Pair retried3 = (Pair) objExecuteFresh$attempt2;
                rawOutput = (String) retried3.getFirst();
                exitCode = ((Number) retried3.getSecond()).intValue();
                startTime = startTime2;
                long durationMs3 = System.currentTimeMillis() - startTime;
                truncated = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(rawOutput), 0, i, obj);
                if (exitCode != 0) {
                    truncated = ShellExitCode.INSTANCE.ensureSuffix(truncated, exitCode);
                }
                String output3 = truncated;
                return new CommandResult(output3, exitCode, durationMs3, null, 8, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object executeFresh$attempt(String $sessionId, Map<String, String> map, long $stopEpoch, AtomicBoolean $spawned, String str, long j, Map<String, String> map2, Function1<? super String, Unit> function1, boolean noSeccomp, Continuation<? super Pair<String, Integer>> continuation) throws Throwable {
        ExecutionCoordinator$executeFresh$attempt$1 executionCoordinator$executeFresh$attempt$1;
        final FreshProcessShell shell;
        final FreshProcessShell shell2;
        String $sessionId2;
        Object objExecute;
        if (continuation instanceof ExecutionCoordinator$executeFresh$attempt$1) {
            executionCoordinator$executeFresh$attempt$1 = (ExecutionCoordinator$executeFresh$attempt$1) continuation;
            if ((executionCoordinator$executeFresh$attempt$1.label & Integer.MIN_VALUE) != 0) {
                executionCoordinator$executeFresh$attempt$1.label -= Integer.MIN_VALUE;
            } else {
                executionCoordinator$executeFresh$attempt$1 = new ExecutionCoordinator$executeFresh$attempt$1(continuation);
            }
        } else {
            executionCoordinator$executeFresh$attempt$1 = new ExecutionCoordinator$executeFresh$attempt$1(continuation);
        }
        ExecutionCoordinator$executeFresh$attempt$1 executionCoordinator$executeFresh$attempt$2 = executionCoordinator$executeFresh$attempt$1;
        Object $result = executionCoordinator$executeFresh$attempt$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (executionCoordinator$executeFresh$attempt$2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Context context = appContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    context = null;
                }
                Context context2 = context;
                boolean noSeccomp2 = noSeccomp;
                shell = new FreshProcessShell(context2, $sessionId, map, noSeccomp2);
                ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap = freshShells;
                final Function2 function2 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ExecutionCoordinator.executeFresh$attempt$lambda$1(shell, (String) obj, (Set) obj2);
                    }
                };
                concurrentHashMap.compute($sessionId, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda3
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return ExecutionCoordinator.executeFresh$attempt$lambda$2(function2, obj, obj2);
                    }
                });
                if (INSTANCE.stoppedSince($sessionId, $stopEpoch)) {
                    ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap2 = freshShells;
                    final Function2 function3 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$3(shell, (String) obj, (Set) obj2);
                        }
                    };
                    concurrentHashMap2.computeIfPresent($sessionId, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda5
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$4(function3, obj, obj2);
                        }
                    });
                    return new Pair(NOT_STARTED_OUTPUT, Boxing.boxInt(130));
                }
                $spawned.set(true);
                try {
                    executionCoordinator$executeFresh$attempt$2.L$0 = $sessionId;
                    executionCoordinator$executeFresh$attempt$2.L$1 = shell;
                    executionCoordinator$executeFresh$attempt$2.label = 1;
                    objExecute = shell.execute(str, j, map2, function1, executionCoordinator$executeFresh$attempt$2);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $sessionId2 = $sessionId;
                    try {
                        Pair pair = (Pair) objExecute;
                        ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap3 = freshShells;
                        final Function2 function4 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ExecutionCoordinator.executeFresh$attempt$lambda$5(shell, (String) obj, (Set) obj2);
                            }
                        };
                        concurrentHashMap3.computeIfPresent($sessionId2, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda7
                            @Override // java.util.function.BiFunction
                            public final Object apply(Object obj, Object obj2) {
                                return ExecutionCoordinator.executeFresh$attempt$lambda$6(function4, obj, obj2);
                            }
                        });
                        return pair;
                    } catch (Throwable th) {
                        th = th;
                        shell2 = shell;
                        ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap4 = freshShells;
                        final Function2 function5 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ExecutionCoordinator.executeFresh$attempt$lambda$5(shell2, (String) obj, (Set) obj2);
                            }
                        };
                        concurrentHashMap4.computeIfPresent($sessionId2, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda7
                            @Override // java.util.function.BiFunction
                            public final Object apply(Object obj, Object obj2) {
                                return ExecutionCoordinator.executeFresh$attempt$lambda$6(function5, obj, obj2);
                            }
                        });
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    shell2 = shell;
                    $sessionId2 = $sessionId;
                    ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap5 = freshShells;
                    final Function2 function6 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$5(shell2, (String) obj, (Set) obj2);
                        }
                    };
                    concurrentHashMap5.computeIfPresent($sessionId2, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda7
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$6(function6, obj, obj2);
                        }
                    });
                    throw th;
                }
            case 1:
                shell2 = (FreshProcessShell) executionCoordinator$executeFresh$attempt$2.L$1;
                $sessionId2 = (String) executionCoordinator$executeFresh$attempt$2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    shell = shell2;
                    objExecute = $result;
                    Pair pair2 = (Pair) objExecute;
                    ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap6 = freshShells;
                    final Function2 function7 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$5(shell, (String) obj, (Set) obj2);
                        }
                    };
                    concurrentHashMap6.computeIfPresent($sessionId2, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda7
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$6(function7, obj, obj2);
                        }
                    });
                    return pair2;
                } catch (Throwable th3) {
                    th = th3;
                    ConcurrentHashMap<String, Set<FreshProcessShell>> concurrentHashMap7 = freshShells;
                    final Function2 function8 = new Function2() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$5(shell2, (String) obj, (Set) obj2);
                        }
                    };
                    concurrentHashMap7.computeIfPresent($sessionId2, new BiFunction() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda7
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            return ExecutionCoordinator.executeFresh$attempt$lambda$6(function8, obj, obj2);
                        }
                    });
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set executeFresh$attempt$lambda$2(Function2 $tmp0, Object p0, Object p1) {
        return (Set) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set executeFresh$attempt$lambda$1(FreshProcessShell $shell, String str, Set existing) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Set setNewFreshShellSet = existing == null ? INSTANCE.newFreshShellSet() : existing;
        Set it = setNewFreshShellSet;
        it.add($shell);
        return setNewFreshShellSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set executeFresh$attempt$lambda$4(Function2 $tmp0, Object p0, Object p1) {
        return (Set) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set executeFresh$attempt$lambda$3(FreshProcessShell $shell, String str, Set set) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(set, "set");
        set.remove($shell);
        if (set.isEmpty()) {
            return null;
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set executeFresh$attempt$lambda$6(Function2 $tmp0, Object p0, Object p1) {
        return (Set) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set executeFresh$attempt$lambda$5(FreshProcessShell $shell, String str, Set set) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(set, "set");
        set.remove($shell);
        if (set.isEmpty()) {
            return null;
        }
        return set;
    }

    public final EnvVarRepository getEnvVarRepository() {
        return envVarRepository;
    }

    public final void setEnvVarRepository(EnvVarRepository envVarRepository2) {
        envVarRepository = envVarRepository2;
    }

    private final Set<FreshProcessShell> newFreshShellSet() {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        return keySetViewNewKeySet;
    }

    public final String mountedSessionIdFor(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        String str = mountedSessionIds.get(sessionId);
        return str == null ? sessionId : str;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x014e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:60:0x0188  */
    /* JADX WARN: Code duplicated, block: B:62:0x018c  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(String str, String str2, long j, Function1<? super String, Unit> function1, String str3, Long stopEpoch, Continuation<? super CommandResult> continuation) {
        C16871 c16871;
        ExecutionCoordinator executionCoordinator;
        String command;
        String fsSessionId;
        String sessionId;
        long timeout;
        Function1<? super String, Unit> function2;
        long epoch;
        ExecutionCoordinator executionCoordinator2;
        String sessionId2;
        Object objCoroutineScope;
        GlobalShellThrottle.Outcome outcome;
        if (continuation instanceof C16871) {
            c16871 = (C16871) continuation;
            if ((c16871.label & Integer.MIN_VALUE) != 0) {
                c16871.label -= Integer.MIN_VALUE;
            } else {
                c16871 = new C16871(continuation);
            }
        } else {
            c16871 = new C16871(continuation);
        }
        C16871 c16872 = c16871;
        Object $result = c16872.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16872.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                executionCoordinator = this;
                command = str2;
                fsSessionId = str3;
                sessionId = str;
                timeout = j;
                function2 = function1;
                epoch = stopEpoch != null ? stopEpoch.longValue() : executionCoordinator.stopEpoch(sessionId);
                if (executionCoordinator.stoppedSince(sessionId, epoch)) {
                    return executionCoordinator.notStarted(sessionId, "before it was queued");
                }
                if (PRootKernel.INSTANCE.isBooted()) {
                    executionCoordinator2 = executionCoordinator;
                } else {
                    Log.i(TAG, "[" + sessionId + "] Auto-booting PRootKernel");
                    PRootKernel pRootKernel = PRootKernel.INSTANCE;
                    Context context = appContext;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        context = null;
                    }
                    c16872.L$0 = executionCoordinator;
                    c16872.L$1 = sessionId;
                    c16872.L$2 = command;
                    c16872.L$3 = function2;
                    c16872.L$4 = fsSessionId;
                    c16872.J$0 = timeout;
                    c16872.J$1 = epoch;
                    c16872.label = 1;
                    if (pRootKernel.boot(context, c16872) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    executionCoordinator2 = executionCoordinator;
                }
                if (fsSessionId != null && !Intrinsics.areEqual(fsSessionId, sessionId)) {
                    mountedSessionIds.put(sessionId, fsSessionId);
                }
                AtomicBoolean spawned = new AtomicBoolean(false);
                try {
                    ExecutionCoordinator$execute$outcome$1 executionCoordinator$execute$outcome$1 = new ExecutionCoordinator$execute$outcome$1(sessionId, epoch, command, timeout, function2, fsSessionId, spawned, null);
                    c16872.L$0 = executionCoordinator2;
                    c16872.L$1 = sessionId;
                    c16872.L$2 = null;
                    c16872.L$3 = null;
                    c16872.L$4 = null;
                    c16872.label = 2;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(executionCoordinator$execute$outcome$1, c16872);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sessionId2 = sessionId;
                    outcome = (GlobalShellThrottle.Outcome) objCoroutineScope;
                    if (!(outcome instanceof GlobalShellThrottle.Outcome.Ran) && Intrinsics.areEqual(((CommandResult) ((GlobalShellThrottle.Outcome.Ran) outcome).getValue()).getOutput(), NOT_STARTED_OUTPUT)) {
                        return executionCoordinator2.notStarted(sessionId2, "when it was admitted");
                    }
                    if (outcome instanceof GlobalShellThrottle.Outcome.Ran) {
                        return !((GlobalShellThrottle.Outcome.Ran) outcome).getQueued() ? (CommandResult) ((GlobalShellThrottle.Outcome.Ran) outcome).getValue() : CommandResult.copy$default((CommandResult) ((GlobalShellThrottle.Outcome.Ran) outcome).getValue(), null, 0, 0L, executionCoordinator2.queueNote$app_githubDebug(((GlobalShellThrottle.Outcome.Ran) outcome).getQueuedMs(), ((GlobalShellThrottle.Outcome.Ran) outcome).getStartRetries()), 7, null);
                    }
                    if (!(outcome instanceof GlobalShellThrottle.Outcome.QueueTimedOut)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new CommandResult("Not run: waited " + (((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getWaitedMs() / ((long) 1000)) + "s for Android's per-app process limit to free up (" + ((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getLastLiveCount() + " Omega processes running, budget 16), or for the shell to start. Nothing was executed; retry once other commands or background processes have finished.", ConfigOffloadHandler.EXIT_TIMEOUT, ((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getWaitedMs(), null, 8, null);
                } catch (StoppedBeforeStart e) {
                    sessionId2 = sessionId;
                    return executionCoordinator2.notStarted(sessionId2, "while waiting to start");
                } catch (CancellationException e2) {
                    e = e2;
                    sessionId2 = sessionId;
                    if ((e.getCause() instanceof StoppedBeforeStart) || !JobKt.isActive(c16872.getContext())) {
                        throw e;
                    }
                    return executionCoordinator2.notStarted(sessionId2, "while waiting to start");
                }
            case 1:
                epoch = c16872.J$1;
                timeout = c16872.J$0;
                fsSessionId = (String) c16872.L$4;
                function2 = (Function1) c16872.L$3;
                command = (String) c16872.L$2;
                sessionId = (String) c16872.L$1;
                executionCoordinator = (ExecutionCoordinator) c16872.L$0;
                ResultKt.throwOnFailure($result);
                executionCoordinator2 = executionCoordinator;
                if (fsSessionId != null) {
                    mountedSessionIds.put(sessionId, fsSessionId);
                }
                AtomicBoolean spawned2 = new AtomicBoolean(false);
                ExecutionCoordinator$execute$outcome$1 executionCoordinator$execute$outcome$2 = new ExecutionCoordinator$execute$outcome$1(sessionId, epoch, command, timeout, function2, fsSessionId, spawned2, null);
                c16872.L$0 = executionCoordinator2;
                c16872.L$1 = sessionId;
                c16872.L$2 = null;
                c16872.L$3 = null;
                c16872.L$4 = null;
                c16872.label = 2;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(executionCoordinator$execute$outcome$2, c16872);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId2 = sessionId;
                outcome = (GlobalShellThrottle.Outcome) objCoroutineScope;
                if (!(outcome instanceof GlobalShellThrottle.Outcome.Ran)) {
                    break;
                }
                if (outcome instanceof GlobalShellThrottle.Outcome.Ran) {
                    if (!((GlobalShellThrottle.Outcome.Ran) outcome).getQueued()) {
                    }
                }
                if (!(outcome instanceof GlobalShellThrottle.Outcome.QueueTimedOut)) {
                    throw new NoWhenBranchMatchedException();
                }
                return new CommandResult("Not run: waited " + (((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getWaitedMs() / ((long) 1000)) + "s for Android's per-app process limit to free up (" + ((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getLastLiveCount() + " Omega processes running, budget 16), or for the shell to start. Nothing was executed; retry once other commands or background processes have finished.", ConfigOffloadHandler.EXIT_TIMEOUT, ((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getWaitedMs(), null, 8, null);
            case 2:
                sessionId2 = (String) c16872.L$1;
                executionCoordinator2 = (ExecutionCoordinator) c16872.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objCoroutineScope = $result;
                    outcome = (GlobalShellThrottle.Outcome) objCoroutineScope;
                    if (!(outcome instanceof GlobalShellThrottle.Outcome.Ran)) {
                        break;
                    }
                    if (outcome instanceof GlobalShellThrottle.Outcome.Ran) {
                        if (!((GlobalShellThrottle.Outcome.Ran) outcome).getQueued()) {
                        }
                    }
                    if (!(outcome instanceof GlobalShellThrottle.Outcome.QueueTimedOut)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new CommandResult("Not run: waited " + (((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getWaitedMs() / ((long) 1000)) + "s for Android's per-app process limit to free up (" + ((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getLastLiveCount() + " Omega processes running, budget 16), or for the shell to start. Nothing was executed; retry once other commands or background processes have finished.", ConfigOffloadHandler.EXIT_TIMEOUT, ((GlobalShellThrottle.Outcome.QueueTimedOut) outcome).getWaitedMs(), null, 8, null);
                } catch (StoppedBeforeStart e3) {
                    return executionCoordinator2.notStarted(sessionId2, "while waiting to start");
                } catch (CancellationException e4) {
                    e = e4;
                    if (e.getCause() instanceof StoppedBeforeStart) {
                        break;
                    }
                    throw e;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean isStartFailure$app_githubDebug(CommandResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result.getExitCode() == -1 && StringsKt.startsWith$default(result.getOutput(), FreshProcessShell.SPAWN_FAILED_PREFIX, false, 2, (Object) null);
    }

    public final String queueNote$app_githubDebug(long queuedMs, int startRetries) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String secs = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(queuedMs / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(secs, "format(...)");
        String retried = startRetries > 0 ? " Its process failed to start " + startRetries + " time(s) and was retried." : "";
        return "<system-reminder>This command was queued for " + secs + "s before it started, because Android limits how many processes an app may run at once." + retried + " It then ran to completion and its output is complete, but its measured duration may be inaccurate.</system-reminder>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00f9 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003b, B:53:0x0176, B:57:0x01a4, B:59:0x01af, B:49:0x013c, B:50:0x0151, B:31:0x00a4, B:33:0x00f3, B:36:0x00fd, B:38:0x010b, B:39:0x010f, B:41:0x0115, B:45:0x0122, B:35:0x00f9), top: B:64:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x010b A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x003b, B:53:0x0176, B:57:0x01a4, B:59:0x01af, B:49:0x013c, B:50:0x0151, B:31:0x00a4, B:33:0x00f3, B:36:0x00fd, B:38:0x010b, B:39:0x010f, B:41:0x0115, B:45:0x0122, B:35:0x00f9), top: B:64:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.openminis.app.sandbox.ExecutionCoordinator] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.openminis.app.sandbox.ExecutionCoordinator$ShellLease] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.openminis.app.sandbox.ExecutionCoordinator$ShellLease] */
    /* JADX WARN: Type inference failed for: r5v20 */
    public final Object executeWarm(String str, String str2, long j, Function1<? super String, Unit> function1, String str3, Continuation<? super CommandResult> continuation) throws Throwable {
        C16891 c16891;
        String str4;
        String str5;
        long j2;
        Object objAcquireShellLease;
        Function1<? super String, Unit> function2;
        ShellLease shellLease;
        long jCurrentTimeMillis;
        PersistentShell shell;
        EnvVarRepository envVarRepository2;
        Map<String, String> mapEmptyMap;
        Set<String> setEmptySet;
        long j3;
        PersistentShell persistentShell;
        ShellLease shellLease2;
        Object objExecuteCommand;
        ShellLease shellLease3;
        int iIntValue;
        String strTruncateIfNeeded$default;
        String strEnsureSuffix;
        if (continuation instanceof C16891) {
            c16891 = (C16891) continuation;
            if ((c16891.label & Integer.MIN_VALUE) != 0) {
                c16891.label -= Integer.MIN_VALUE;
            } else {
                c16891 = new C16891(continuation);
            }
        } else {
            c16891 = new C16891(continuation);
        }
        C16891 c16892 = c16891;
        Object obj = c16892.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = c16892.label;
        try {
            switch (r5) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    str4 = str2;
                    String str6 = str3;
                    str5 = str;
                    j2 = j;
                    if (str6 == null) {
                        str6 = str5;
                    }
                    c16892.L$0 = str5;
                    c16892.L$1 = str4;
                    c16892.L$2 = function1;
                    c16892.J$0 = j2;
                    c16892.label = 1;
                    objAcquireShellLease = acquireShellLease(str5, str6, c16892);
                    if (objAcquireShellLease == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = function1;
                    shellLease = (ShellLease) objAcquireShellLease;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    Log.w(TAG, "[diag] execute sessionId=" + str5 + " cmd=" + StringsKt.replace$default(StringsKt.take(str4, 120), '\n', ' ', false, 4, (Object) null));
                    shell = shellLease.getShell();
                    envVarRepository2 = envVarRepository;
                    if (envVarRepository2 != null || (mapEmptyMap = envVarRepository2.allAsDict()) == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    setEmptySet = lastInjectedKeys.get(shellLease.getKey());
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    if (mapEmptyMap.isEmpty() || !setEmptySet.isEmpty()) {
                        c16892.L$0 = str4;
                        c16892.L$1 = function2;
                        c16892.L$2 = shellLease;
                        c16892.L$3 = shell;
                        c16892.L$4 = mapEmptyMap;
                        c16892.J$0 = j2;
                        c16892.J$1 = jCurrentTimeMillis;
                        c16892.label = 2;
                        if (shell.applyEnvironment(mapEmptyMap, setEmptySet, c16892) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = j2;
                        persistentShell = shell;
                        shellLease3 = shellLease;
                        lastInjectedKeys.put(shellLease3.getKey(), CollectionsKt.toSet(mapEmptyMap.keySet()));
                        shellLease2 = shellLease3;
                    } else {
                        j3 = j2;
                        persistentShell = shell;
                        shellLease2 = shellLease;
                    }
                    c16892.L$0 = shellLease2;
                    c16892.L$1 = null;
                    c16892.L$2 = null;
                    c16892.L$3 = null;
                    c16892.L$4 = null;
                    c16892.J$0 = jCurrentTimeMillis;
                    c16892.label = 3;
                    objExecuteCommand = persistentShell.executeCommand(str4, j3, function2, c16892);
                    r5 = shellLease2;
                    if (objExecuteCommand == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Pair pair = (Pair) objExecuteCommand;
                    String str7 = (String) pair.component1();
                    iIntValue = ((Number) pair.component2()).intValue();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    strTruncateIfNeeded$default = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(str7), 0, 2, null);
                    if (iIntValue != 0 || iIntValue == 124) {
                        strEnsureSuffix = strTruncateIfNeeded$default;
                    } else {
                        strEnsureSuffix = ShellExitCode.INSTANCE.ensureSuffix(strTruncateIfNeeded$default, iIntValue);
                    }
                    CommandResult commandResult = new CommandResult(strEnsureSuffix, iIntValue, jCurrentTimeMillis2, null, 8, null);
                    Mutex.DefaultImpls.unlock$default(r5.getMutex(), null, 1, null);
                    return commandResult;
                case 1:
                    long j4 = c16892.J$0;
                    Function1<? super String, Unit> function3 = (Function1) c16892.L$2;
                    String str8 = (String) c16892.L$1;
                    str5 = (String) c16892.L$0;
                    ResultKt.throwOnFailure(obj);
                    function2 = function3;
                    j2 = j4;
                    str4 = str8;
                    objAcquireShellLease = obj;
                    shellLease = (ShellLease) objAcquireShellLease;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    Log.w(TAG, "[diag] execute sessionId=" + str5 + " cmd=" + StringsKt.replace$default(StringsKt.take(str4, 120), '\n', ' ', false, 4, (Object) null));
                    shell = shellLease.getShell();
                    envVarRepository2 = envVarRepository;
                    if (envVarRepository2 != null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    setEmptySet = lastInjectedKeys.get(shellLease.getKey());
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    if (mapEmptyMap.isEmpty()) {
                    }
                    c16892.L$0 = str4;
                    c16892.L$1 = function2;
                    c16892.L$2 = shellLease;
                    c16892.L$3 = shell;
                    c16892.L$4 = mapEmptyMap;
                    c16892.J$0 = j2;
                    c16892.J$1 = jCurrentTimeMillis;
                    c16892.label = 2;
                    if (shell.applyEnvironment(mapEmptyMap, setEmptySet, c16892) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j3 = j2;
                    persistentShell = shell;
                    shellLease3 = shellLease;
                    lastInjectedKeys.put(shellLease3.getKey(), CollectionsKt.toSet(mapEmptyMap.keySet()));
                    shellLease2 = shellLease3;
                    c16892.L$0 = shellLease2;
                    c16892.L$1 = null;
                    c16892.L$2 = null;
                    c16892.L$3 = null;
                    c16892.L$4 = null;
                    c16892.J$0 = jCurrentTimeMillis;
                    c16892.label = 3;
                    objExecuteCommand = persistentShell.executeCommand(str4, j3, function2, c16892);
                    r5 = shellLease2;
                    if (objExecuteCommand == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Pair pair2 = (Pair) objExecuteCommand;
                    String str9 = (String) pair2.component1();
                    iIntValue = ((Number) pair2.component2()).intValue();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    strTruncateIfNeeded$default = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(str9), 0, 2, null);
                    if (iIntValue != 0) {
                        strEnsureSuffix = strTruncateIfNeeded$default;
                    } else {
                        strEnsureSuffix = strTruncateIfNeeded$default;
                    }
                    CommandResult commandResult2 = new CommandResult(strEnsureSuffix, iIntValue, jCurrentTimeMillis3, null, 8, null);
                    Mutex.DefaultImpls.unlock$default(r5.getMutex(), null, 1, null);
                    return commandResult2;
                case 2:
                    jCurrentTimeMillis = c16892.J$1;
                    j3 = c16892.J$0;
                    Map<String, String> map = (Map) c16892.L$4;
                    persistentShell = (PersistentShell) c16892.L$3;
                    ShellLease shellLease4 = (ShellLease) c16892.L$2;
                    function2 = (Function1) c16892.L$1;
                    str4 = (String) c16892.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mapEmptyMap = map;
                        shellLease3 = shellLease4;
                        lastInjectedKeys.put(shellLease3.getKey(), CollectionsKt.toSet(mapEmptyMap.keySet()));
                        shellLease2 = shellLease3;
                        c16892.L$0 = shellLease2;
                        c16892.L$1 = null;
                        c16892.L$2 = null;
                        c16892.L$3 = null;
                        c16892.L$4 = null;
                        c16892.J$0 = jCurrentTimeMillis;
                        c16892.label = 3;
                        objExecuteCommand = persistentShell.executeCommand(str4, j3, function2, c16892);
                        r5 = shellLease2;
                        if (objExecuteCommand == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Pair pair3 = (Pair) objExecuteCommand;
                        String str10 = (String) pair3.component1();
                        iIntValue = ((Number) pair3.component2()).intValue();
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                        strTruncateIfNeeded$default = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(str10), 0, 2, null);
                        if (iIntValue != 0) {
                            strEnsureSuffix = strTruncateIfNeeded$default;
                        } else {
                            strEnsureSuffix = strTruncateIfNeeded$default;
                        }
                        CommandResult commandResult3 = new CommandResult(strEnsureSuffix, iIntValue, jCurrentTimeMillis4, null, 8, null);
                        Mutex.DefaultImpls.unlock$default(r5.getMutex(), null, 1, null);
                        return commandResult3;
                    } catch (Throwable th) {
                        th = th;
                        r5 = shellLease4;
                        Mutex.DefaultImpls.unlock$default(r5.getMutex(), null, 1, null);
                        throw th;
                    }
                case 3:
                    jCurrentTimeMillis = c16892.J$0;
                    ShellLease shellLease5 = (ShellLease) c16892.L$0;
                    ResultKt.throwOnFailure(obj);
                    objExecuteCommand = obj;
                    r5 = shellLease5;
                    Pair pair4 = (Pair) objExecuteCommand;
                    String str11 = (String) pair4.component1();
                    iIntValue = ((Number) pair4.component2()).intValue();
                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                    strTruncateIfNeeded$default = TerminalSanitizer.truncateIfNeeded$default(TerminalSanitizer.INSTANCE, TerminalSanitizer.INSTANCE.sanitize(str11), 0, 2, null);
                    if (iIntValue != 0) {
                        strEnsureSuffix = strTruncateIfNeeded$default;
                    } else {
                        strEnsureSuffix = strTruncateIfNeeded$default;
                    }
                    CommandResult commandResult4 = new CommandResult(strEnsureSuffix, iIntValue, jCurrentTimeMillis5, null, 8, null);
                    Mutex.DefaultImpls.unlock$default(r5.getMutex(), null, 1, null);
                    return commandResult4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/sandbox/ExecutionCoordinator$ShellLease;", "", "key", "", ShellTransparentNet.SHELL_TAG, "Lcom/openminis/app/sandbox/PersistentShell;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "<init>", "(Ljava/lang/String;Lcom/openminis/app/sandbox/PersistentShell;Lkotlinx/coroutines/sync/Mutex;)V", "getKey", "()Ljava/lang/String;", "getShell", "()Lcom/openminis/app/sandbox/PersistentShell;", "getMutex", "()Lkotlinx/coroutines/sync/Mutex;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ShellLease {
        private final String key;
        private final Mutex mutex;
        private final PersistentShell shell;

        public static /* synthetic */ ShellLease copy$default(ShellLease shellLease, String str, PersistentShell persistentShell, Mutex mutex, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shellLease.key;
            }
            if ((i & 2) != 0) {
                persistentShell = shellLease.shell;
            }
            if ((i & 4) != 0) {
                mutex = shellLease.mutex;
            }
            return shellLease.copy(str, persistentShell, mutex);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PersistentShell getShell() {
            return this.shell;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Mutex getMutex() {
            return this.mutex;
        }

        public final ShellLease copy(String key, PersistentShell shell, Mutex mutex) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(shell, "shell");
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            return new ShellLease(key, shell, mutex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShellLease)) {
                return false;
            }
            ShellLease shellLease = (ShellLease) other;
            return Intrinsics.areEqual(this.key, shellLease.key) && Intrinsics.areEqual(this.shell, shellLease.shell) && Intrinsics.areEqual(this.mutex, shellLease.mutex);
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.shell.hashCode()) * 31) + this.mutex.hashCode();
        }

        public String toString() {
            return "ShellLease(key=" + this.key + ", shell=" + this.shell + ", mutex=" + this.mutex + ")";
        }

        public ShellLease(String key, PersistentShell shell, Mutex mutex) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(shell, "shell");
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.key = key;
            this.shell = shell;
            this.mutex = mutex;
        }

        public final String getKey() {
            return this.key;
        }

        public final PersistentShell getShell() {
            return this.shell;
        }

        public final Mutex getMutex() {
            return this.mutex;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x0153 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object acquireShellLease(String str, String str2, Continuation<? super ShellLease> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ExecutionCoordinator executionCoordinator;
        String fsSessionId;
        String sessionId;
        String key;
        Mutex mutex;
        String key2;
        Mutex mutex2;
        PersistentShell existing;
        Object orCreateShell;
        Mutex mutex3;
        PersistentShell existing2;
        Object orCreateShell2;
        Mutex mutex4;
        String key3;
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
                executionCoordinator = this;
                fsSessionId = str2;
                sessionId = str;
                int slot = 0;
                while (true) {
                    if (slot >= 4) {
                        String key4 = sessionId + "#0";
                        ConcurrentMap $this$getOrPut$iv = mutexes;
                        Mutex mutex5 = $this$getOrPut$iv.get(key4);
                        if (mutex5 == null) {
                            Mutex mutexMutex$default = MutexKt.Mutex$default(false, 1, null);
                            Mutex mutexPutIfAbsent = $this$getOrPut$iv.putIfAbsent(key4, mutexMutex$default);
                            mutex5 = mutexPutIfAbsent == null ? mutexMutex$default : mutexPutIfAbsent;
                        }
                        Mutex mutex6 = mutex5;
                        anonymousClass1.L$0 = executionCoordinator;
                        anonymousClass1.L$1 = sessionId;
                        anonymousClass1.L$2 = fsSessionId;
                        anonymousClass1.L$3 = key4;
                        anonymousClass1.L$4 = mutex6;
                        anonymousClass1.label = 2;
                        if (Mutex.DefaultImpls.lock$default(mutex6, null, anonymousClass1, 1, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        key = key4;
                        mutex = mutex6;
                        existing2 = shells.get(key);
                        if (existing2 != null || !existing2.isAlive()) {
                            anonymousClass1.L$0 = key;
                            anonymousClass1.L$1 = mutex;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 3;
                            orCreateShell2 = executionCoordinator.getOrCreateShell(key, fsSessionId, sessionId, anonymousClass1);
                            if (orCreateShell2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex4 = mutex;
                            key3 = key;
                            existing2 = (PersistentShell) orCreateShell2;
                            key = key3;
                            mutex = mutex4;
                        }
                        PersistentShell shell = existing2;
                        Intrinsics.checkNotNull(mutex);
                        return new ShellLease(key, shell, mutex);
                    }
                    key2 = sessionId + "#" + slot;
                    ConcurrentMap $this$getOrPut$iv2 = mutexes;
                    Mutex mutex7 = $this$getOrPut$iv2.get(key2);
                    if (mutex7 == null) {
                        Mutex mutexMutex$default2 = MutexKt.Mutex$default(false, 1, null);
                        Mutex mutexPutIfAbsent2 = $this$getOrPut$iv2.putIfAbsent(key2, mutexMutex$default2);
                        mutex7 = mutexPutIfAbsent2 == null ? mutexMutex$default2 : mutexPutIfAbsent2;
                    }
                    mutex2 = mutex7;
                    if (Mutex.DefaultImpls.tryLock$default(mutex2, null, 1, null)) {
                        existing = shells.get(key2);
                        if (existing == null || !existing.isAlive()) {
                            anonymousClass1.L$0 = key2;
                            anonymousClass1.L$1 = mutex2;
                            anonymousClass1.label = 1;
                            orCreateShell = executionCoordinator.getOrCreateShell(key2, fsSessionId, sessionId, anonymousClass1);
                            if (orCreateShell == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex3 = mutex2;
                            existing = (PersistentShell) orCreateShell;
                            mutex2 = mutex3;
                        }
                        PersistentShell shell2 = existing;
                        Intrinsics.checkNotNull(mutex2);
                        return new ShellLease(key2, shell2, mutex2);
                    }
                    slot++;
                }
                break;
            case 1:
                mutex3 = (Mutex) anonymousClass1.L$1;
                String key5 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                key2 = key5;
                orCreateShell = $result;
                existing = (PersistentShell) orCreateShell;
                mutex2 = mutex3;
                PersistentShell shell3 = existing;
                Intrinsics.checkNotNull(mutex2);
                return new ShellLease(key2, shell3, mutex2);
            case 2:
                mutex = (Mutex) anonymousClass1.L$4;
                key = (String) anonymousClass1.L$3;
                fsSessionId = (String) anonymousClass1.L$2;
                sessionId = (String) anonymousClass1.L$1;
                executionCoordinator = (ExecutionCoordinator) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                existing2 = shells.get(key);
                if (existing2 != null) {
                    break;
                }
                anonymousClass1.L$0 = key;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 3;
                orCreateShell2 = executionCoordinator.getOrCreateShell(key, fsSessionId, sessionId, anonymousClass1);
                if (orCreateShell2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex4 = mutex;
                key3 = key;
                existing2 = (PersistentShell) orCreateShell2;
                key = key3;
                mutex = mutex4;
                PersistentShell shell4 = existing2;
                Intrinsics.checkNotNull(mutex);
                return new ShellLease(key, shell4, mutex);
            case 3:
                mutex4 = (Mutex) anonymousClass1.L$1;
                key3 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                orCreateShell2 = $result;
                existing2 = (PersistentShell) orCreateShell2;
                key = key3;
                mutex = mutex4;
                PersistentShell shell5 = existing2;
                Intrinsics.checkNotNull(mutex);
                return new ShellLease(key, shell5, mutex);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00df A[Catch: all -> 0x0105, TRY_LEAVE, TryCatch #0 {all -> 0x0105, blocks: (B:31:0x00d9, B:33:0x00df), top: B:61:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x010e A[Catch: all -> 0x01be, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x01be, blocks: (B:29:0x00cf, B:38:0x010e), top: B:69:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012e  */
    /* JADX WARN: Code duplicated, block: B:44:0x013c A[Catch: all -> 0x01ba, TryCatch #3 {all -> 0x01ba, blocks: (B:40:0x011d, B:42:0x0130, B:44:0x013c, B:45:0x0142), top: B:67:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x015d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x015e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getOrCreateShell(String sessionId, String str, String str2, Continuation<? super PersistentShell> continuation) throws Throwable {
        C16901 c16901;
        String fsSessionId;
        String chatSessionId;
        Mutex $this$withLock_u24default$iv;
        Object bindMounts;
        String sessionId2;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv;
        PersistentShell recheck;
        Map<String, String> mapBuildSessionBindMounts;
        PersistentShell shell;
        Context context;
        Map<String, String> map;
        PersistentShell shell2;
        if (continuation instanceof C16901) {
            c16901 = (C16901) continuation;
            if ((c16901.label & Integer.MIN_VALUE) != 0) {
                c16901.label -= Integer.MIN_VALUE;
            } else {
                c16901 = new C16901(continuation);
            }
        } else {
            c16901 = new C16901(continuation);
        }
        C16901 c16902 = c16901;
        Object $result = c16902.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16902.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                fsSessionId = str;
                chatSessionId = str2;
                PersistentShell existing = shells.get(sessionId);
                if (existing != null && existing.isAlive()) {
                    Log.w(TAG, "[diag] reuse existing shell for sessionId=" + sessionId + " attachmentsMount=" + existing.debugBindMount("/var/minis/attachments"));
                    return existing;
                }
                $this$withLock_u24default$iv = globalLock;
                bindMounts = null;
                c16902.L$0 = sessionId;
                c16902.L$1 = fsSessionId;
                c16902.L$2 = chatSessionId;
                c16902.L$3 = $this$withLock_u24default$iv;
                c16902.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c16902) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId2 = sessionId;
                try {
                    recheck = shells.get(sessionId2);
                    if (recheck != null) {
                        try {
                            if (recheck.isAlive()) {
                                Log.w(TAG, "[diag] reuse existing shell (post-lock) for sessionId=" + sessionId2 + " attachmentsMount=" + recheck.debugBindMount("/var/minis/attachments"));
                            }
                            $this$withLock_u24default$iv.unlock(bindMounts);
                            return recheck;
                        } catch (Throwable th) {
                            th = th;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            owner$iv = bindMounts;
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            throw th;
                        }
                    }
                    if (recheck != null) {
                        try {
                            Log.w(TAG, "[" + sessionId2 + "] Shell died unexpectedly, recreating");
                            recheck.stop();
                        } catch (Throwable th2) {
                            th = th2;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            owner$iv = bindMounts;
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            throw th;
                        }
                    }
                    mapBuildSessionBindMounts = INSTANCE.buildSessionBindMounts(fsSessionId);
                    context = appContext;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        context = null;
                    }
                    shell = new PersistentShell(context, chatSessionId, mapBuildSessionBindMounts);
                    shells.put(sessionId2, shell);
                    c16902.L$0 = sessionId2;
                    c16902.L$1 = $this$withLock_u24default$iv;
                    c16902.L$2 = mapBuildSessionBindMounts;
                    c16902.L$3 = shell;
                    c16902.label = 2;
                    if (shell.ensureStarted(c16902) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv = bindMounts;
                    map = mapBuildSessionBindMounts;
                    shell2 = shell;
                    try {
                        Log.i(TAG, "[" + sessionId2 + "] Shell created with " + map.size() + " bind mounts");
                        Log.w(TAG, "[diag] new shell created sessionId=" + sessionId2 + " attachmentsMount=" + ((Object) map.get("/var/minis/attachments")));
                        recheck = shell2;
                        bindMounts = owner$iv;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv.unlock(bindMounts);
                        return recheck;
                    } catch (Throwable th3) {
                        th = th3;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv = bindMounts;
                }
                break;
            case 1:
                Mutex $this$withLock_u24default$iv3 = (Mutex) c16902.L$3;
                chatSessionId = (String) c16902.L$2;
                fsSessionId = (String) c16902.L$1;
                sessionId2 = (String) c16902.L$0;
                ResultKt.throwOnFailure($result);
                bindMounts = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                recheck = shells.get(sessionId2);
                if (recheck != null) {
                    if (recheck.isAlive()) {
                        Log.w(TAG, "[diag] reuse existing shell (post-lock) for sessionId=" + sessionId2 + " attachmentsMount=" + recheck.debugBindMount("/var/minis/attachments"));
                    }
                    $this$withLock_u24default$iv.unlock(bindMounts);
                    return recheck;
                }
                if (recheck != null) {
                    Log.w(TAG, "[" + sessionId2 + "] Shell died unexpectedly, recreating");
                    recheck.stop();
                }
                mapBuildSessionBindMounts = INSTANCE.buildSessionBindMounts(fsSessionId);
                context = appContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    context = null;
                }
                shell = new PersistentShell(context, chatSessionId, mapBuildSessionBindMounts);
                shells.put(sessionId2, shell);
                c16902.L$0 = sessionId2;
                c16902.L$1 = $this$withLock_u24default$iv;
                c16902.L$2 = mapBuildSessionBindMounts;
                c16902.L$3 = shell;
                c16902.label = 2;
                if (shell.ensureStarted(c16902) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                owner$iv = bindMounts;
                map = mapBuildSessionBindMounts;
                shell2 = shell;
                Log.i(TAG, "[" + sessionId2 + "] Shell created with " + map.size() + " bind mounts");
                Log.w(TAG, "[diag] new shell created sessionId=" + sessionId2 + " attachmentsMount=" + ((Object) map.get("/var/minis/attachments")));
                recheck = shell2;
                bindMounts = owner$iv;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                $this$withLock_u24default$iv.unlock(bindMounts);
                return recheck;
            case 2:
                shell2 = (PersistentShell) c16902.L$3;
                map = (Map) c16902.L$2;
                owner$iv = null;
                $this$withLock_u24default$iv2 = (Mutex) c16902.L$1;
                sessionId2 = (String) c16902.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    Log.i(TAG, "[" + sessionId2 + "] Shell created with " + map.size() + " bind mounts");
                    Log.w(TAG, "[diag] new shell created sessionId=" + sessionId2 + " attachmentsMount=" + ((Object) map.get("/var/minis/attachments")));
                    recheck = shell2;
                    bindMounts = owner$iv;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv.unlock(bindMounts);
                    return recheck;
                } catch (Throwable th5) {
                    th = th5;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object getOrCreateShell$default(ExecutionCoordinator executionCoordinator, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        if ((i & 4) != 0) {
            str3 = str;
        }
        return executionCoordinator.getOrCreateShell(str, str2, str3, continuation);
    }

    private final Map<String, String> buildSessionBindMounts(String sessionId) {
        SessionMounts sessionMounts = SessionMounts.INSTANCE;
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        SessionMounts.Built built = sessionMounts.forContext(context, sessionId);
        PRootKernel pRootKernel = PRootKernel.INSTANCE;
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
        } else {
            context2 = context3;
        }
        pRootKernel.noteLegacySession(context2, sessionId);
        Log.i(TAG, "[" + sessionId + "] private bind mounts=" + built.getMounts().size() + " skipped=" + built.getSkipped());
        return built.getMounts();
    }

    private final PersistentShell removeSessionShells(String sessionId) {
        String prefix = sessionId + "#";
        PersistentShell first = null;
        Set<String> setKeySet = shells.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String key : CollectionsKt.toList(setKeySet)) {
            if (Intrinsics.areEqual(key, sessionId) || StringsKt.startsWith$default(key, prefix, false, 2, (Object) null)) {
                PersistentShell shell = shells.remove(key);
                if (shell != null) {
                    lastInjectedKeys.remove(key);
                    if (first == null) {
                        first = shell;
                    } else {
                        shell.stop();
                    }
                }
            }
        }
        lastInjectedKeys.remove(sessionId);
        return first;
    }

    public final void sessionDidTerminate(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        bumpStopEpoch(sessionId);
        PersistentShell shell = removeSessionShells(sessionId);
        mutexes.remove(sessionId);
        lastInjectedKeys.remove(sessionId);
        mountedSessionIds.remove(sessionId);
        if (shell != null) {
            shell.stop();
        }
        if (shell != null) {
            Log.i(TAG, "[" + sessionId + "] Shell terminated");
        }
        int stoppedFresh = stopFreshShells(sessionId);
        if (stoppedFresh > 0) {
            Log.i(TAG, "[" + sessionId + "] " + stoppedFresh + " fresh-process command(s) killed on terminate");
        }
    }

    public static /* synthetic */ void stopCurrentCommand$default(ExecutionCoordinator executionCoordinator, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        executionCoordinator.stopCurrentCommand(str);
    }

    public final void stopCurrentCommand(String sessionId) {
        if (sessionId != null) {
            bumpStopEpoch(sessionId);
        }
        if (sessionId != null) {
            PersistentShell shell = removeSessionShells(sessionId);
            if (shell != null) {
                shell.stop();
            }
            int fresh = stopFreshShells(sessionId);
            AppLogger.INSTANCE.info(TAG, "[StopLate] [" + sessionId + "] stopped by user, command killed: persistentShell=" + (shell != null) + " freshCommands=" + fresh);
            return;
        }
        Iterable iterableValues = shells.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            ((PersistentShell) element$iv).stop();
        }
        shells.clear();
        Iterable $this$forEach$iv2 = new ArrayList(freshShells.keySet());
        for (Object element$iv2 : $this$forEach$iv2) {
            String it = (String) element$iv2;
            ExecutionCoordinator executionCoordinator = INSTANCE;
            Intrinsics.checkNotNull(it);
            executionCoordinator.stopFreshShells(it);
        }
        lastInjectedKeys.clear();
        ShellExecutor.INSTANCE.destroyCurrent();
    }

    public final int interruptForegroundCommands(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        bumpStopEpoch(sessionId);
        String prefix = sessionId + "#";
        int pooled = 0;
        Set<Map.Entry<String, PersistentShell>> setEntrySet = shells.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Object obj : CollectionsKt.toList(setEntrySet)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String key2 = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            PersistentShell shell = (PersistentShell) value;
            if (Intrinsics.areEqual(key2, sessionId) || StringsKt.startsWith$default(key2, prefix, false, 2, (Object) null)) {
                if (shell.interruptForeground()) {
                    pooled++;
                }
            }
        }
        int fresh = stopFreshShells(sessionId);
        AppLogger.INSTANCE.info(TAG, "[stop-tool] [" + sessionId + "] foreground commands interrupted, pool kept: pooled=" + pooled + " freshCommands=" + fresh);
        return pooled + fresh;
    }

    public final long stopEpoch(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AtomicLong atomicLong = stopEpochs.get(sessionId);
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public final boolean stoppedSince(String sessionId, long epoch) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return stopEpoch(sessionId) != epoch;
    }

    private final void bumpStopEpoch(String sessionId) {
        ConcurrentHashMap<String, AtomicLong> concurrentHashMap = stopEpochs;
        final Function1 function1 = new Function1() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExecutionCoordinator.bumpStopEpoch$lambda$12((String) obj);
            }
        };
        concurrentHashMap.computeIfAbsent(sessionId, new Function() { // from class: com.openminis.app.sandbox.ExecutionCoordinator$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ExecutionCoordinator.bumpStopEpoch$lambda$13(function1, obj);
            }
        }).incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicLong bumpStopEpoch$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new AtomicLong();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicLong bumpStopEpoch$lambda$13(Function1 $tmp0, Object p0) {
        return (AtomicLong) $tmp0.invoke(p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/sandbox/ExecutionCoordinator$StoppedBeforeStart;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class StoppedBeforeStart extends CancellationException {
        public StoppedBeforeStart() {
            super("stopped by the user before the command started");
        }
    }

    private final CommandResult notStarted(String sessionId, String phase) {
        AppLogger.INSTANCE.info(TAG, "[stop-tool] [" + sessionId + "] command stopped " + phase + " - not run");
        return new CommandResult(NOT_STARTED_OUTPUT, 130, 0L, null, 8, null);
    }

    private final int stopFreshShells(String sessionId) {
        Set<FreshProcessShell> set = freshShells.get(sessionId);
        if (set != null) {
            ArrayList snapshot = new ArrayList(set);
            ArrayList $this$forEach$iv = snapshot;
            for (Object element$iv : $this$forEach$iv) {
                FreshProcessShell it = (FreshProcessShell) element$iv;
                ExecutionCoordinator executionCoordinator = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    it.stop();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return snapshot.size();
        }
        return 0;
    }

    public final void stopCurrentCommand() {
        stopCurrentCommand(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object broadcastTimezoneChange(Continuation<? super Unit> continuation) {
        C16861 c16861;
        String tz;
        Map tzMap;
        Iterator<Map.Entry<String, PersistentShell>> it;
        if (continuation instanceof C16861) {
            c16861 = (C16861) continuation;
            if ((c16861.label & Integer.MIN_VALUE) != 0) {
                c16861.label -= Integer.MIN_VALUE;
            } else {
                c16861 = new C16861(continuation);
            }
        } else {
            c16861 = new C16861(continuation);
        }
        Object $result = c16861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16861.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!PRootKernel.INSTANCE.isBooted()) {
                    return Unit.INSTANCE;
                }
                String tz2 = PRootKernel.INSTANCE.updateTimezone();
                Map tzMap2 = MapsKt.mapOf(TuplesKt.to("TZ", tz2));
                tz = tz2;
                tzMap = tzMap2;
                it = shells.entrySet().iterator();
                break;
                break;
            case 1:
                Iterator<Map.Entry<String, PersistentShell>> it2 = (Iterator) c16861.L$2;
                Map tzMap3 = (Map) c16861.L$1;
                String tz3 = (String) c16861.L$0;
                ResultKt.throwOnFailure($result);
                it = it2;
                tzMap = tzMap3;
                tz = tz3;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            PersistentShell shell = it.next().getValue();
            if (shell.isAlive()) {
                c16861.L$0 = tz;
                c16861.L$1 = tzMap;
                c16861.L$2 = it;
                c16861.label = 1;
                if (PersistentShell.applyEnvironment$default(shell, tzMap, null, c16861, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        TerminalSession.INSTANCE.broadcastTimezone(tz);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object broadcastProxyChange$default(ExecutionCoordinator executionCoordinator, Set set, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            set = SetsKt.emptySet();
        }
        return executionCoordinator.broadcastProxyChange(set, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object broadcastProxyChange(Set<String> set, Continuation<? super Unit> continuation) {
        C16851 c16851;
        Map<String, String> mapPlus;
        Iterator<Map.Entry<String, PersistentShell>> it;
        if (continuation instanceof C16851) {
            c16851 = (C16851) continuation;
            if ((c16851.label & Integer.MIN_VALUE) != 0) {
                c16851.label -= Integer.MIN_VALUE;
            } else {
                c16851 = new C16851(continuation);
            }
        } else {
            c16851 = new C16851(continuation);
        }
        Object $result = c16851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16851.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!PRootKernel.INSTANCE.isBooted()) {
                    return Unit.INSTANCE;
                }
                Set<String> $this$associateWith$iv = set;
                LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
                for (Object element$iv$iv : $this$associateWith$iv) {
                    result$iv.put(element$iv$iv, "");
                }
                LinkedHashMap linkedHashMap = result$iv;
                PRootKernel pRootKernel = PRootKernel.INSTANCE;
                Context context = appContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appContext");
                    context = null;
                }
                mapPlus = MapsKt.plus(MapsKt.plus(linkedHashMap, pRootKernel.updateProxy(context)), NetworkShellEnvironment.INSTANCE.proxyVariables());
                it = shells.entrySet().iterator();
                break;
                break;
            case 1:
                it = (Iterator) c16851.L$1;
                Map<String, String> map = (Map) c16851.L$0;
                ResultKt.throwOnFailure($result);
                mapPlus = map;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            PersistentShell shell = it.next().getValue();
            if (shell.isAlive()) {
                c16851.L$0 = mapPlus;
                c16851.L$1 = it;
                c16851.label = 1;
                if (PersistentShell.applyEnvironment$default(shell, mapPlus, null, c16851, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        TerminalSession.INSTANCE.broadcastProxy(mapPlus);
        return Unit.INSTANCE;
    }
}
