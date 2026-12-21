package com.omegabot.core;

import android.content.Context;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.omegabot.diag.OmegaDiagLog;
import com.openminis.app.sandbox.ExecutionCoordinator;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsInstallState;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: SandboxDoctor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002-.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ,\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\"0'J\u0018\u0010(\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010)\u001a\u00020\nJ\u001c\u0010*\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020%0,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/omegabot/core/SandboxDoctor;", "", "<init>", "()V", "PROBE_SESSION", "", "MARK", "MAX_AUTO_RESTARTS", "", "INTERVAL_MS", "", "_report", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/core/SandboxDoctor$Report;", "report", "Lkotlinx/coroutines/flow/StateFlow;", "getReport", "()Lkotlinx/coroutines/flow/StateFlow;", "_busy", "busy", "getBusy", "lock", "Lkotlinx/coroutines/sync/Mutex;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "watchdog", "Lkotlinx/coroutines/Job;", "autoRestarts", "check", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkLocked", "restartLocked", "", "repair", "reinstall", "", "done", "Lkotlin/Function1;", "prewarm", "delayMs", "startWatchdog", "shouldRun", "Lkotlin/Function0;", "Step", "Report", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxDoctor {
    private static final long INTERVAL_MS = 240000;
    private static final String MARK = "__omega_sandbox_ok__";
    private static final int MAX_AUTO_RESTARTS = 3;
    private static final String PROBE_SESSION = "__omega_sandbox_doctor__";
    private static volatile int autoRestarts;
    private static Job watchdog;
    public static final SandboxDoctor INSTANCE = new SandboxDoctor();
    private static final MutableStateFlow<Report> _report = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<Report> report = FlowKt.asStateFlow(_report);
    private static final MutableStateFlow<String> _busy = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> busy = FlowKt.asStateFlow(_busy);
    private static final Mutex lock = MutexKt.Mutex$default(false, 1, null);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.SandboxDoctor", f = "SandboxDoctor.kt", i = {0, 0, 1}, l = {178, 58}, m = "check", n = {"ctx", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxDoctor.this.check(null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$checkLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.SandboxDoctor", f = "SandboxDoctor.kt", i = {0, 0, 1, 1}, l = {72, 75}, m = "checkLocked", n = {"ctx", "steps", "ctx", "steps"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C13681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13681(Continuation<? super C13681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxDoctor.this.checkLocked(null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$restartLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.SandboxDoctor", f = "SandboxDoctor.kt", i = {}, l = {98}, m = "restartLocked", n = {}, s = {})
    static final class C13701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13701(Continuation<? super C13701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxDoctor.this.restartLocked(null, this);
        }
    }

    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/omegabot/core/SandboxDoctor$Step;", "", "label", "", "ok", "", "detail", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getOk", "()Z", "getDetail", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Step {
        public static final int $stable = 0;
        private final String detail;
        private final String label;
        private final boolean ok;

        public static /* synthetic */ Step copy$default(Step step, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = step.label;
            }
            if ((i & 2) != 0) {
                z = step.ok;
            }
            if ((i & 4) != 0) {
                str2 = step.detail;
            }
            return step.copy(str, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Step copy(String label, boolean ok, String detail) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Step(label, ok, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return Intrinsics.areEqual(this.label, step.label) && this.ok == step.ok && Intrinsics.areEqual(this.detail, step.detail);
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + Boolean.hashCode(this.ok)) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Step(label=" + this.label + ", ok=" + this.ok + ", detail=" + this.detail + ")";
        }

        public Step(String label, boolean ok, String detail) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.label = label;
            this.ok = ok;
            this.detail = detail;
        }

        public /* synthetic */ Step(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    private SandboxDoctor() {
    }

    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/omegabot/core/SandboxDoctor$Report;", "", "healthy", "", "steps", "", "Lcom/omegabot/core/SandboxDoctor$Step;", MainScreenWatch.KEY_AT, "", "<init>", "(ZLjava/util/List;J)V", "getHealthy", "()Z", "getSteps", "()Ljava/util/List;", "getAt", "()J", ShellService.KEY_COPY_SUMMARY, "", "getSummary", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final long at;
        private final boolean healthy;
        private final List<Step> steps;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Report copy$default(Report report, boolean z, List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                z = report.healthy;
            }
            if ((i & 2) != 0) {
                list = report.steps;
            }
            if ((i & 4) != 0) {
                j = report.at;
            }
            return report.copy(z, list, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHealthy() {
            return this.healthy;
        }

        public final List<Step> component2() {
            return this.steps;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final Report copy(boolean healthy, List<Step> steps, long at) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            return new Report(healthy, steps, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return this.healthy == report.healthy && Intrinsics.areEqual(this.steps, report.steps) && this.at == report.at;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.healthy) * 31) + this.steps.hashCode()) * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "Report(healthy=" + this.healthy + ", steps=" + this.steps + ", at=" + this.at + ")";
        }

        public Report(boolean healthy, List<Step> steps, long at) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            this.healthy = healthy;
            this.steps = steps;
            this.at = at;
        }

        public /* synthetic */ Report(boolean z, List list, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, list, (i & 4) != 0 ? System.currentTimeMillis() : j);
        }

        public final long getAt() {
            return this.at;
        }

        public final boolean getHealthy() {
            return this.healthy;
        }

        public final List<Step> getSteps() {
            return this.steps;
        }

        public final String getSummary() {
            Object element$iv;
            if (this.healthy) {
                return "沙箱正常";
            }
            Iterable $this$firstOrNull$iv = this.steps;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (((Step) element$iv).getOk());
            Step it2 = (Step) element$iv;
            if (it2 != null) {
                String str = it2.getLabel() + "：" + it2.getDetail();
                if (str != null) {
                    return str;
                }
            }
            return "沙箱异常";
        }
    }

    public final StateFlow<Report> getReport() {
        return report;
    }

    public final StateFlow<String> getBusy() {
        return busy;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object check(Context context, Continuation<? super Report> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Context ctx;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        Object objCheckLocked;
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
        Object owner$iv2 = null;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ctx = context;
                Mutex $this$withLock_u24default$iv2 = lock;
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = $this$withLock_u24default$iv2;
                anonymousClass1.label = 1;
                if ($this$withLock_u24default$iv2.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                owner$iv = null;
                try {
                    SandboxDoctor sandboxDoctor = INSTANCE;
                    Context applicationContext = ctx.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    anonymousClass1.L$0 = $this$withLock_u24default$iv;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    objCheckLocked = sandboxDoctor.checkLocked(applicationContext, anonymousClass1);
                    if (objCheckLocked == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    try {
                        Report report2 = (Report) objCheckLocked;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return report2;
                    } catch (Throwable th) {
                        th = th;
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv.unlock(owner$iv2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                Mutex $this$withLock_u24default$iv3 = (Mutex) anonymousClass1.L$1;
                ctx = (Context) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                owner$iv = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                SandboxDoctor sandboxDoctor2 = INSTANCE;
                Context applicationContext2 = ctx.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                anonymousClass1.L$0 = $this$withLock_u24default$iv;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                objCheckLocked = sandboxDoctor2.checkLocked(applicationContext2, anonymousClass1);
                if (objCheckLocked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Report report3 = (Report) objCheckLocked;
                $this$withLock_u24default$iv.unlock(owner$iv);
                return report3;
            case 2:
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    objCheckLocked = $result;
                    Report report4 = (Report) objCheckLocked;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return report4;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:107:0x0208 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0213 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:113:0x021d A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0232  */
    /* JADX WARN: Code duplicated, block: B:120:0x0235  */
    /* JADX WARN: Code duplicated, block: B:137:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[LOOP:0: B:111:0x0217->B:139:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0168 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x016d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0170  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x019b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x019c  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c6 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e3 A[Catch: all -> 0x028f, TryCatch #4 {all -> 0x028f, blocks: (B:13:0x003d, B:83:0x019d, B:85:0x01a1, B:90:0x01b8, B:95:0x01c6, B:102:0x01f3, B:105:0x0200, B:107:0x0208, B:117:0x022e, B:121:0x0237, B:110:0x0213, B:111:0x0217, B:113:0x021d, B:97:0x01e3, B:99:0x01e9, B:70:0x0157, B:72:0x0168, B:77:0x0172, B:79:0x0184, B:69:0x014d, B:21:0x0066, B:23:0x0093, B:27:0x009c, B:31:0x00a6, B:35:0x00c8, B:39:0x00e3, B:41:0x00f1, B:44:0x00fc, B:45:0x0100, B:47:0x0106), top: B:135:0x002a }] */
    public final Object checkLocked(Context context, Continuation<? super Report> continuation) {
        C13681 c13681;
        Context ctx;
        ArrayList steps;
        boolean z;
        boolean z2;
        List steps2;
        boolean z3;
        Object booted;
        Throwable thM13178exceptionOrNullimpl;
        String message;
        Object objWithTimeoutOrNull;
        Context ctx2;
        Iterable $this$all$iv;
        Iterator it;
        boolean z4;
        Step it2;
        boolean z5;
        ExecutionCoordinator.CommandResult r;
        boolean ok;
        boolean z6;
        String strTake;
        String output;
        if (continuation instanceof C13681) {
            c13681 = (C13681) continuation;
            if ((c13681.label & Integer.MIN_VALUE) != 0) {
                c13681.label -= Integer.MIN_VALUE;
            } else {
                c13681 = new C13681(continuation);
            }
        } else {
            c13681 = new C13681(continuation);
        }
        C13681 c13682 = c13681;
        Object $result = c13682.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str = "";
        try {
            switch (c13682.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ctx = context;
                    _busy.setValue("检查中…");
                    RootfsManager mgr = RootfsManager.INSTANCE.getInstance(ctx);
                    File lib = new File(ctx.getApplicationInfo().nativeLibraryDir);
                    steps = new ArrayList();
                    File proot = new File(lib, "libproot.so");
                    steps.add(new Step("PRoot 核心", proot.exists() && proot.canExecute(), proot.exists() ? "" : "安装包缺少 libproot.so，请安装 1.0.3+ 的 APK"));
                    File loader = new File(lib, "libproot-loader.so");
                    steps.add(new Step("PRoot 加载器", loader.exists(), loader.exists() ? "" : "安装包缺少 libproot-loader.so"));
                    steps.add(new Step("系统镜像", mgr.isInstalled(), mgr.isInstalled() ? "" : "未安装，点“修复沙箱”会自动下载安装"));
                    ArrayList $this$all$iv2 = steps;
                    if (($this$all$iv2 instanceof Collection) && $this$all$iv2.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it3 = $this$all$iv2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object element$iv = it3.next();
                                Step it4 = (Step) element$iv;
                                if (!it4.getOk()) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            SandboxDoctor sandboxDoctor = this;
                            if (PRootKernel.INSTANCE.isBooted()) {
                                steps2 = steps;
                            } else {
                                try {
                                    PRootKernel pRootKernel = PRootKernel.INSTANCE;
                                    c13682.L$0 = ctx;
                                    c13682.L$1 = steps;
                                    c13682.label = 1;
                                    if (pRootKernel.boot(ctx, c13682) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    steps2 = steps;
                                } catch (Throwable th) {
                                    th = th;
                                    steps2 = steps;
                                    z2 = true;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    booted = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    List list = steps2;
                                    boolean zM13182isSuccessimpl = Result.m13182isSuccessimpl(booted);
                                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(booted);
                                    if (thM13178exceptionOrNullimpl != null) {
                                        message = thM13178exceptionOrNullimpl.getMessage();
                                    } else {
                                        message = null;
                                    }
                                    if (message == null) {
                                        str = message;
                                    }
                                    list.add(new Step("启动内核", zM13182isSuccessimpl, StringsKt.take(str, 200)));
                                    if (Result.m13182isSuccessimpl(booted)) {
                                        SandboxDoctor$checkLocked$r$1 sandboxDoctor$checkLocked$r$1 = new SandboxDoctor$checkLocked$r$1(null);
                                        c13682.L$0 = ctx;
                                        c13682.L$1 = steps2;
                                        c13682.label = 2;
                                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(25000L, sandboxDoctor$checkLocked$r$1, c13682);
                                        if (objWithTimeoutOrNull == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        ctx2 = ctx;
                                        r = (ExecutionCoordinator.CommandResult) objWithTimeoutOrNull;
                                        if (r != null) {
                                            z3 = false;
                                            if (StringsKt.contains$default((CharSequence) r.getOutput(), (CharSequence) MARK, false, 2, (Object) null)) {
                                                ok = z2;
                                            }
                                            List list2 = steps2;
                                            if (ok) {
                                                z6 = z2;
                                            } else {
                                                z6 = z3;
                                            }
                                            if (ok) {
                                                Intrinsics.checkNotNull(r);
                                                strTake = r.getDurationMs() + " ms";
                                            } else if (r != null) {
                                                strTake = "20 秒无响应";
                                            } else {
                                                strTake = "20 秒无响应";
                                            }
                                            list2.add(new Step("命令往返", z6, strTake));
                                            ctx = ctx2;
                                            steps = steps2;
                                        } else {
                                            z3 = false;
                                        }
                                        ok = z3;
                                        List list3 = steps2;
                                        if (ok) {
                                            z6 = z2;
                                        } else {
                                            z6 = z3;
                                        }
                                        if (ok) {
                                            Intrinsics.checkNotNull(r);
                                            strTake = r.getDurationMs() + " ms";
                                        } else if (r != null) {
                                            strTake = "20 秒无响应";
                                        } else {
                                            strTake = "20 秒无响应";
                                        }
                                        list3.add(new Step("命令往返", z6, strTake));
                                        ctx = ctx2;
                                        steps = steps2;
                                    } else {
                                        z3 = false;
                                        steps = steps2;
                                    }
                                    $this$all$iv = steps;
                                    if ($this$all$iv instanceof Collection) {
                                        it = $this$all$iv.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                Object element$iv2 = it.next();
                                                it2 = (Step) element$iv2;
                                                if (!it2.getOk()) {
                                                    z4 = z3;
                                                }
                                            } else {
                                                z4 = true;
                                            }
                                        }
                                    } else {
                                        it = $this$all$iv.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                Object element$iv3 = it.next();
                                                it2 = (Step) element$iv3;
                                                if (!it2.getOk()) {
                                                    z4 = z3;
                                                }
                                            } else {
                                                z4 = true;
                                            }
                                        }
                                    }
                                    if (z4) {
                                        z5 = true;
                                    } else {
                                        z5 = z3;
                                    }
                                    Report rep = new Report(z5, steps, 0L, 4, null);
                                    _report.setValue(rep);
                                    OmegaDiagLog.INSTANCE.init(ctx);
                                    OmegaDiagLog.INSTANCE.log("sandbox", "check: " + CollectionsKt.joinToString$default(steps, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SandboxDoctor.checkLocked$lambda$4((SandboxDoctor.Step) obj);
                                        }
                                    }, 30, null));
                                    _busy.setValue(null);
                                    return rep;
                                }
                            }
                            z2 = true;
                            try {
                                booted = Result.m13175constructorimpl(Boxing.boxBoolean(true));
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion3 = Result.INSTANCE;
                                booted = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = true;
                            steps2 = steps;
                        }
                        List list4 = steps2;
                        boolean zM13182isSuccessimpl2 = Result.m13182isSuccessimpl(booted);
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(booted);
                        if (thM13178exceptionOrNullimpl != null) {
                            message = thM13178exceptionOrNullimpl.getMessage();
                        } else {
                            message = null;
                        }
                        if (message == null) {
                            str = message;
                        }
                        list4.add(new Step("启动内核", zM13182isSuccessimpl2, StringsKt.take(str, 200)));
                        if (Result.m13182isSuccessimpl(booted)) {
                            SandboxDoctor$checkLocked$r$1 sandboxDoctor$checkLocked$r$2 = new SandboxDoctor$checkLocked$r$1(null);
                            c13682.L$0 = ctx;
                            c13682.L$1 = steps2;
                            c13682.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(25000L, sandboxDoctor$checkLocked$r$2, c13682);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ctx2 = ctx;
                            r = (ExecutionCoordinator.CommandResult) objWithTimeoutOrNull;
                            if (r != null) {
                                z3 = false;
                                if (StringsKt.contains$default((CharSequence) r.getOutput(), (CharSequence) MARK, false, 2, (Object) null)) {
                                    ok = z2;
                                }
                                List list5 = steps2;
                                if (ok) {
                                    z6 = z2;
                                } else {
                                    z6 = z3;
                                }
                                if (ok) {
                                    Intrinsics.checkNotNull(r);
                                    strTake = r.getDurationMs() + " ms";
                                } else if (r != null || (output = r.getOutput()) == null || (strTake = StringsKt.take(output, 200)) == null) {
                                    strTake = "20 秒无响应";
                                }
                                list5.add(new Step("命令往返", z6, strTake));
                                ctx = ctx2;
                                steps = steps2;
                            } else {
                                z3 = false;
                            }
                            ok = z3;
                            List list6 = steps2;
                            if (ok) {
                                z6 = z2;
                            } else {
                                z6 = z3;
                            }
                            if (ok) {
                                Intrinsics.checkNotNull(r);
                                strTake = r.getDurationMs() + " ms";
                            } else if (r != null) {
                                strTake = "20 秒无响应";
                            } else {
                                strTake = "20 秒无响应";
                            }
                            list6.add(new Step("命令往返", z6, strTake));
                            ctx = ctx2;
                            steps = steps2;
                        } else {
                            z3 = false;
                            steps = steps2;
                        }
                        break;
                    } else {
                        z3 = false;
                    }
                    $this$all$iv = steps;
                    if (($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv4 = it.next();
                                it2 = (Step) element$iv4;
                                if (!it2.getOk()) {
                                    z4 = z3;
                                }
                            } else {
                                z4 = true;
                            }
                        }
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    Report rep2 = new Report(z5, steps, 0L, 4, null);
                    _report.setValue(rep2);
                    OmegaDiagLog.INSTANCE.init(ctx);
                    OmegaDiagLog.INSTANCE.log("sandbox", "check: " + CollectionsKt.joinToString$default(steps, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SandboxDoctor.checkLocked$lambda$4((SandboxDoctor.Step) obj);
                        }
                    }, 30, null));
                    _busy.setValue(null);
                    return rep2;
                case 1:
                    steps2 = (List) c13682.L$1;
                    ctx = (Context) c13682.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        z2 = true;
                        booted = Result.m13175constructorimpl(Boxing.boxBoolean(true));
                        break;
                    } catch (Throwable th4) {
                        th = th4;
                        z2 = true;
                        Result.Companion companion4 = Result.INSTANCE;
                        booted = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        List list7 = steps2;
                        boolean zM13182isSuccessimpl3 = Result.m13182isSuccessimpl(booted);
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(booted);
                        if (thM13178exceptionOrNullimpl != null) {
                            message = thM13178exceptionOrNullimpl.getMessage();
                        } else {
                            message = null;
                        }
                        if (message == null) {
                            str = message;
                        }
                        list7.add(new Step("启动内核", zM13182isSuccessimpl3, StringsKt.take(str, 200)));
                        if (Result.m13182isSuccessimpl(booted)) {
                            SandboxDoctor$checkLocked$r$1 sandboxDoctor$checkLocked$r$3 = new SandboxDoctor$checkLocked$r$1(null);
                            c13682.L$0 = ctx;
                            c13682.L$1 = steps2;
                            c13682.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(25000L, sandboxDoctor$checkLocked$r$3, c13682);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ctx2 = ctx;
                            r = (ExecutionCoordinator.CommandResult) objWithTimeoutOrNull;
                            if (r != null) {
                                z3 = false;
                                if (StringsKt.contains$default((CharSequence) r.getOutput(), (CharSequence) MARK, false, 2, (Object) null)) {
                                    ok = z2;
                                }
                                List list8 = steps2;
                                if (ok) {
                                    z6 = z2;
                                } else {
                                    z6 = z3;
                                }
                                if (ok) {
                                    Intrinsics.checkNotNull(r);
                                    strTake = r.getDurationMs() + " ms";
                                } else if (r != null) {
                                    strTake = "20 秒无响应";
                                } else {
                                    strTake = "20 秒无响应";
                                }
                                list8.add(new Step("命令往返", z6, strTake));
                                ctx = ctx2;
                                steps = steps2;
                            } else {
                                z3 = false;
                            }
                            ok = z3;
                            List list9 = steps2;
                            if (ok) {
                                z6 = z2;
                            } else {
                                z6 = z3;
                            }
                            if (ok) {
                                Intrinsics.checkNotNull(r);
                                strTake = r.getDurationMs() + " ms";
                            } else if (r != null) {
                                strTake = "20 秒无响应";
                            } else {
                                strTake = "20 秒无响应";
                            }
                            list9.add(new Step("命令往返", z6, strTake));
                            ctx = ctx2;
                            steps = steps2;
                        } else {
                            z3 = false;
                            steps = steps2;
                        }
                        $this$all$iv = steps;
                        if ($this$all$iv instanceof Collection) {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv5 = it.next();
                                    it2 = (Step) element$iv5;
                                    if (!it2.getOk()) {
                                        z4 = z3;
                                    }
                                } else {
                                    z4 = true;
                                }
                            }
                        } else {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv6 = it.next();
                                    it2 = (Step) element$iv6;
                                    if (!it2.getOk()) {
                                        z4 = z3;
                                    }
                                } else {
                                    z4 = true;
                                }
                            }
                        }
                        if (z4) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        Report rep3 = new Report(z5, steps, 0L, 4, null);
                        _report.setValue(rep3);
                        OmegaDiagLog.INSTANCE.init(ctx);
                        OmegaDiagLog.INSTANCE.log("sandbox", "check: " + CollectionsKt.joinToString$default(steps, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxDoctor.checkLocked$lambda$4((SandboxDoctor.Step) obj);
                            }
                        }, 30, null));
                        _busy.setValue(null);
                        return rep3;
                    }
                    List list10 = steps2;
                    boolean zM13182isSuccessimpl4 = Result.m13182isSuccessimpl(booted);
                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(booted);
                    if (thM13178exceptionOrNullimpl != null) {
                        message = thM13178exceptionOrNullimpl.getMessage();
                    } else {
                        message = null;
                    }
                    if (message == null) {
                        str = message;
                    }
                    list10.add(new Step("启动内核", zM13182isSuccessimpl4, StringsKt.take(str, 200)));
                    if (Result.m13182isSuccessimpl(booted)) {
                        SandboxDoctor$checkLocked$r$1 sandboxDoctor$checkLocked$r$4 = new SandboxDoctor$checkLocked$r$1(null);
                        c13682.L$0 = ctx;
                        c13682.L$1 = steps2;
                        c13682.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(25000L, sandboxDoctor$checkLocked$r$4, c13682);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ctx2 = ctx;
                        r = (ExecutionCoordinator.CommandResult) objWithTimeoutOrNull;
                        if (r != null) {
                            z3 = false;
                            if (StringsKt.contains$default((CharSequence) r.getOutput(), (CharSequence) MARK, false, 2, (Object) null)) {
                                ok = z2;
                            }
                            List list11 = steps2;
                            if (ok) {
                                z6 = z2;
                            } else {
                                z6 = z3;
                            }
                            if (ok) {
                                Intrinsics.checkNotNull(r);
                                strTake = r.getDurationMs() + " ms";
                            } else if (r != null) {
                                strTake = "20 秒无响应";
                            } else {
                                strTake = "20 秒无响应";
                            }
                            list11.add(new Step("命令往返", z6, strTake));
                            ctx = ctx2;
                            steps = steps2;
                        } else {
                            z3 = false;
                        }
                        ok = z3;
                        List list12 = steps2;
                        if (ok) {
                            z6 = z2;
                        } else {
                            z6 = z3;
                        }
                        if (ok) {
                            Intrinsics.checkNotNull(r);
                            strTake = r.getDurationMs() + " ms";
                        } else if (r != null) {
                            strTake = "20 秒无响应";
                        } else {
                            strTake = "20 秒无响应";
                        }
                        list12.add(new Step("命令往返", z6, strTake));
                        ctx = ctx2;
                        steps = steps2;
                    } else {
                        z3 = false;
                        steps = steps2;
                    }
                    $this$all$iv = steps;
                    if ($this$all$iv instanceof Collection) {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv7 = it.next();
                                it2 = (Step) element$iv7;
                                if (!it2.getOk()) {
                                    z4 = z3;
                                }
                            } else {
                                z4 = true;
                            }
                        }
                    } else {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv8 = it.next();
                                it2 = (Step) element$iv8;
                                if (!it2.getOk()) {
                                    z4 = z3;
                                }
                            } else {
                                z4 = true;
                            }
                        }
                    }
                    if (z4) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    Report rep4 = new Report(z5, steps, 0L, 4, null);
                    _report.setValue(rep4);
                    OmegaDiagLog.INSTANCE.init(ctx);
                    OmegaDiagLog.INSTANCE.log("sandbox", "check: " + CollectionsKt.joinToString$default(steps, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SandboxDoctor.checkLocked$lambda$4((SandboxDoctor.Step) obj);
                        }
                    }, 30, null));
                    _busy.setValue(null);
                    return rep4;
                case 2:
                    List steps3 = (List) c13682.L$1;
                    ctx2 = (Context) c13682.L$0;
                    ResultKt.throwOnFailure($result);
                    steps2 = steps3;
                    objWithTimeoutOrNull = $result;
                    z2 = true;
                    r = (ExecutionCoordinator.CommandResult) objWithTimeoutOrNull;
                    if (r != null) {
                        z3 = false;
                        if (StringsKt.contains$default((CharSequence) r.getOutput(), (CharSequence) MARK, false, 2, (Object) null)) {
                            ok = z2;
                        }
                        List list13 = steps2;
                        if (ok) {
                            z6 = z2;
                        } else {
                            z6 = z3;
                        }
                        if (ok) {
                            Intrinsics.checkNotNull(r);
                            strTake = r.getDurationMs() + " ms";
                        } else if (r != null) {
                            strTake = "20 秒无响应";
                        } else {
                            strTake = "20 秒无响应";
                        }
                        list13.add(new Step("命令往返", z6, strTake));
                        ctx = ctx2;
                        steps = steps2;
                        $this$all$iv = steps;
                        if ($this$all$iv instanceof Collection) {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv9 = it.next();
                                    it2 = (Step) element$iv9;
                                    if (!it2.getOk()) {
                                        z4 = z3;
                                    }
                                } else {
                                    z4 = true;
                                }
                            }
                        } else {
                            it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object element$iv10 = it.next();
                                    it2 = (Step) element$iv10;
                                    if (!it2.getOk()) {
                                        z4 = z3;
                                    }
                                } else {
                                    z4 = true;
                                }
                            }
                        }
                        if (z4) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        Report rep5 = new Report(z5, steps, 0L, 4, null);
                        _report.setValue(rep5);
                        OmegaDiagLog.INSTANCE.init(ctx);
                        OmegaDiagLog.INSTANCE.log("sandbox", "check: " + CollectionsKt.joinToString$default(steps, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxDoctor.checkLocked$lambda$4((SandboxDoctor.Step) obj);
                            }
                        }, 30, null));
                        _busy.setValue(null);
                        return rep5;
                    }
                    z3 = false;
                    ok = z3;
                    List list14 = steps2;
                    if (ok) {
                        z6 = z2;
                    } else {
                        z6 = z3;
                    }
                    if (ok) {
                        Intrinsics.checkNotNull(r);
                        strTake = r.getDurationMs() + " ms";
                    } else if (r != null) {
                        strTake = "20 秒无响应";
                    } else {
                        strTake = "20 秒无响应";
                    }
                    list14.add(new Step("命令往返", z6, strTake));
                    ctx = ctx2;
                    steps = steps2;
                    $this$all$iv = steps;
                    if ($this$all$iv instanceof Collection) {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv11 = it.next();
                                it2 = (Step) element$iv11;
                                if (!it2.getOk()) {
                                    z4 = z3;
                                }
                            } else {
                                z4 = true;
                            }
                        }
                    } else {
                        it = $this$all$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv12 = it.next();
                                it2 = (Step) element$iv12;
                                if (!it2.getOk()) {
                                    z4 = z3;
                                }
                            } else {
                                z4 = true;
                            }
                        }
                    }
                    if (z4) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    Report rep6 = new Report(z5, steps, 0L, 4, null);
                    _report.setValue(rep6);
                    OmegaDiagLog.INSTANCE.init(ctx);
                    OmegaDiagLog.INSTANCE.log("sandbox", "check: " + CollectionsKt.joinToString$default(steps, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SandboxDoctor.checkLocked$lambda$4((SandboxDoctor.Step) obj);
                        }
                    }, 30, null));
                    _busy.setValue(null);
                    return rep6;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th5) {
            _busy.setValue(null);
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence checkLocked$lambda$4(Step it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        String label = it.getLabel();
        if (it.getOk()) {
            str = "ok";
        } else {
            str = "FAIL(" + it.getDetail() + ")";
        }
        return label + "=" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object restartLocked(Context ctx, Continuation<? super Unit> continuation) {
        C13701 c13701;
        if (continuation instanceof C13701) {
            c13701 = (C13701) continuation;
            if ((c13701.label & Integer.MIN_VALUE) != 0) {
                c13701.label -= Integer.MIN_VALUE;
            } else {
                c13701 = new C13701(continuation);
            }
        } else {
            c13701 = new C13701(continuation);
        }
        Object $result = c13701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c13701.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    _busy.setValue("重新连接沙箱…");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SandboxDoctor sandboxDoctor = this;
                        ExecutionCoordinator.INSTANCE.sessionDidTerminate(PROBE_SESSION);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        SandboxDoctor sandboxDoctor2 = this;
                        ExecutionCoordinator.INSTANCE.stopCurrentCommand(null);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    PRootKernel.INSTANCE.markNeedsReboot();
                    Result.Companion companion5 = Result.INSTANCE;
                    SandboxDoctor sandboxDoctor3 = this;
                    PRootKernel pRootKernel = PRootKernel.INSTANCE;
                    c13701.label = 1;
                    if (pRootKernel.boot(ctx, c13701) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void repair$default(SandboxDoctor sandboxDoctor, Context context, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.omegabot.core.SandboxDoctor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SandboxDoctor.repair$lambda$8((SandboxDoctor.Report) obj2);
                }
            };
        }
        sandboxDoctor.repair(context, z, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit repair$lambda$8(Report it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$repair$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.SandboxDoctor$repair$2", f = "SandboxDoctor.kt", i = {0, 0, 1, 1, 2, 3, 4}, l = {178, 110, 113, 118, 121, 126}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$this$launch", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ Function1<Report, Unit> $done;
        final /* synthetic */ boolean $reinstall;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Context context, boolean z, Function1<? super Report, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$reinstall = z;
            this.$done = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$app, this.$reinstall, this.$done, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00ec A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fa A[Catch: all -> 0x0084, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0084, blocks: (B:23:0x007f, B:38:0x00fa, B:55:0x0173, B:57:0x0182), top: B:96:0x007f }] */
        /* JADX WARN: Code duplicated, block: B:41:0x011f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:50:0x0144 A[Catch: all -> 0x002c, TryCatch #8 {all -> 0x002c, blocks: (B:8:0x0026, B:75:0x01f1, B:48:0x013e, B:50:0x0144, B:51:0x0163), top: B:99:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0173 A[Catch: all -> 0x0084, TRY_ENTER, TryCatch #2 {all -> 0x0084, blocks: (B:23:0x007f, B:38:0x00fa, B:55:0x0173, B:57:0x0182), top: B:96:0x007f }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0182 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #2 {all -> 0x0084, blocks: (B:23:0x007f, B:38:0x00fa, B:55:0x0173, B:57:0x0182), top: B:96:0x007f }] */
        /* JADX WARN: Code duplicated, block: B:60:0x01a4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:61:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:73:0x01ef A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:74:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:79:0x021f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:80:0x0220  */
        /* JADX WARN: Not initialized variable reg: 7, insn: 0x0236: INVOKE 
          (r8v0 ?? I:kotlinx.coroutines.sync.Mutex A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
          (r7 I:java.lang.Object A[D('owner$iv' java.lang.Object)])
         INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:90:0x0236 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x0236: INVOKE 
          (r8 I:kotlinx.coroutines.sync.Mutex A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
          (r7 I:java.lang.Object A[D('owner$iv' java.lang.Object)])
         INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:90:0x0236 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv2;
            Context context;
            int $i$f$withLock;
            CoroutineScope $this$launch;
            Object $result2;
            boolean z;
            Object owner$iv2;
            SandboxDoctor sandboxDoctor;
            Mutex $this$withLock_u24default$iv3;
            int $i$f$withLock2;
            Context context2;
            int i;
            Object $this$withLock_u24default$iv4;
            RootfsManager.Companion companion;
            Object $result3;
            Object owner$iv3;
            Mutex $this$withLock_u24default$iv5;
            Context context3;
            Mutex $this$withLock_u24default$iv6;
            RootfsManager companion2;
            Object owner$iv4;
            Throwable th;
            Object objM13175constructorimpl;
            Context context4;
            Mutex $this$withLock_u24default$iv7;
            Throwable it;
            Object objCheckLocked;
            Mutex $this$withLock_u24default$iv8;
            Report rep;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            CoroutineScope $this$launch2 = (CoroutineScope) this.L$0;
                            $this$withLock_u24default$iv2 = SandboxDoctor.lock;
                            context = this.$app;
                            boolean z2 = this.$reinstall;
                            $i$f$withLock = 0;
                            this.L$0 = $this$launch2;
                            this.L$1 = $this$withLock_u24default$iv2;
                            this.L$2 = context;
                            this.Z$0 = z2;
                            this.label = 1;
                            if ($this$withLock_u24default$iv2.lock(null, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$launch = $this$launch2;
                            $result2 = $result;
                            z = z2;
                            owner$iv2 = null;
                            try {
                                sandboxDoctor = SandboxDoctor.INSTANCE;
                                Intrinsics.checkNotNull(context);
                                this.L$0 = $this$launch;
                                this.L$1 = $this$withLock_u24default$iv2;
                                this.L$2 = context;
                                this.Z$0 = z;
                                this.label = 2;
                                if (sandboxDoctor.restartLocked(context, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                int i2 = $i$f$withLock;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                                $i$f$withLock2 = i2;
                                Object obj = owner$iv2;
                                context2 = context;
                                i = 0;
                                $this$withLock_u24default$iv4 = obj;
                                if (z) {
                                    SandboxDoctor._busy.setValue("重新安装系统镜像…");
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        RootfsManager.Companion companion4 = RootfsManager.INSTANCE;
                                        Intrinsics.checkNotNull(context2);
                                        RootfsManager companion5 = companion4.getInstance(context2);
                                        this.L$0 = $this$withLock_u24default$iv3;
                                        this.L$1 = context2;
                                        this.L$2 = null;
                                        this.label = 3;
                                        $result3 = companion5.reset(true, this);
                                        if ($result3 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        objM13175constructorimpl = Result.m13175constructorimpl((File) $result3);
                                        $result3 = $result2;
                                        owner$iv3 = $this$withLock_u24default$iv4;
                                        context4 = context2;
                                        $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        $result3 = $result2;
                                        owner$iv3 = $this$withLock_u24default$iv4;
                                        try {
                                            Object owner$iv5 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            context4 = context2;
                                            $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            SandboxDoctor._busy.setValue(null);
                                            throw th;
                                        }
                                    }
                                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (it != null) {
                                        OmegaDiagLog.INSTANCE.log("sandbox", "reinstall failed: " + it.getMessage());
                                    }
                                    PRootKernel.INSTANCE.markNeedsReboot();
                                    Context context5 = context4;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                                    context2 = context5;
                                } else {
                                    companion = RootfsManager.INSTANCE;
                                    Intrinsics.checkNotNull(context2);
                                    if (companion.getInstance(context2).isInstalled()) {
                                        $result3 = $result2;
                                        owner$iv3 = $this$withLock_u24default$iv4;
                                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv3;
                                    } else {
                                        SandboxDoctor._busy.setValue("安装系统镜像…");
                                        try {
                                            Result.Companion companion6 = Result.INSTANCE;
                                            companion2 = RootfsManager.INSTANCE.getInstance(context2);
                                            this.L$0 = $this$withLock_u24default$iv3;
                                            this.L$1 = context2;
                                            this.L$2 = null;
                                            this.label = 4;
                                            if (companion2.installIfNeeded(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $result3 = $result2;
                                            context3 = context2;
                                            owner$iv4 = $this$withLock_u24default$iv4;
                                            $this$withLock_u24default$iv5 = $this$withLock_u24default$iv3;
                                            Result.m13175constructorimpl(Unit.INSTANCE);
                                            Object obj2 = owner$iv4;
                                            context2 = context3;
                                            owner$iv3 = obj2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            $result3 = $result2;
                                            context3 = context2;
                                            $this$withLock_u24default$iv6 = $this$withLock_u24default$iv3;
                                            try {
                                                Result.Companion companion7 = Result.INSTANCE;
                                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                Mutex mutex = $this$withLock_u24default$iv6;
                                                context2 = context3;
                                                owner$iv3 = $this$withLock_u24default$iv4;
                                                $this$withLock_u24default$iv5 = mutex;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                SandboxDoctor._busy.setValue(null);
                                                throw th;
                                            }
                                        }
                                    }
                                }
                                try {
                                    SandboxDoctor sandboxDoctor2 = SandboxDoctor.INSTANCE;
                                    SandboxDoctor.autoRestarts = 0;
                                    SandboxDoctor sandboxDoctor3 = SandboxDoctor.INSTANCE;
                                    Intrinsics.checkNotNull(context2);
                                    this.L$0 = $this$withLock_u24default$iv5;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    objCheckLocked = sandboxDoctor3.checkLocked(context2, this);
                                    if (objCheckLocked == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $this$withLock_u24default$iv8 = $this$withLock_u24default$iv5;
                                    rep = (Report) objCheckLocked;
                                    SandboxDoctor._busy.setValue(null);
                                    $this$withLock_u24default$iv8.unlock(owner$iv3);
                                    this.L$0 = null;
                                    this.label = 6;
                                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$done, rep, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                } catch (Throwable th6) {
                                    th = th6;
                                    SandboxDoctor._busy.setValue(null);
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                SandboxDoctor._busy.setValue(null);
                                throw th;
                            }
                        case 1:
                            boolean z3 = this.Z$0;
                            context = (Context) this.L$2;
                            owner$iv2 = null;
                            Mutex $this$withLock_u24default$iv9 = (Mutex) this.L$1;
                            CoroutineScope $this$launch3 = (CoroutineScope) this.L$0;
                            ResultKt.throwOnFailure($result);
                            $this$launch = $this$launch3;
                            $i$f$withLock = 0;
                            $result2 = $result;
                            z = z3;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv9;
                            sandboxDoctor = SandboxDoctor.INSTANCE;
                            Intrinsics.checkNotNull(context);
                            this.L$0 = $this$launch;
                            this.L$1 = $this$withLock_u24default$iv2;
                            this.L$2 = context;
                            this.Z$0 = z;
                            this.label = 2;
                            if (sandboxDoctor.restartLocked(context, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            int i3 = $i$f$withLock;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                            $i$f$withLock2 = i3;
                            Object obj3 = owner$iv2;
                            context2 = context;
                            i = 0;
                            $this$withLock_u24default$iv4 = obj3;
                            if (z) {
                                SandboxDoctor._busy.setValue("重新安装系统镜像…");
                                Result.Companion companion8 = Result.INSTANCE;
                                RootfsManager.Companion companion9 = RootfsManager.INSTANCE;
                                Intrinsics.checkNotNull(context2);
                                RootfsManager companion10 = companion9.getInstance(context2);
                                this.L$0 = $this$withLock_u24default$iv3;
                                this.L$1 = context2;
                                this.L$2 = null;
                                this.label = 3;
                                $result3 = companion10.reset(true, this);
                                if ($result3 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl((File) $result3);
                                $result3 = $result2;
                                owner$iv3 = $this$withLock_u24default$iv4;
                                context4 = context2;
                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    OmegaDiagLog.INSTANCE.log("sandbox", "reinstall failed: " + it.getMessage());
                                }
                                PRootKernel.INSTANCE.markNeedsReboot();
                                Context context6 = context4;
                                $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                                context2 = context6;
                            } else {
                                companion = RootfsManager.INSTANCE;
                                Intrinsics.checkNotNull(context2);
                                if (companion.getInstance(context2).isInstalled()) {
                                    SandboxDoctor._busy.setValue("安装系统镜像…");
                                    Result.Companion companion11 = Result.INSTANCE;
                                    companion2 = RootfsManager.INSTANCE.getInstance(context2);
                                    this.L$0 = $this$withLock_u24default$iv3;
                                    this.L$1 = context2;
                                    this.L$2 = null;
                                    this.label = 4;
                                    if (companion2.installIfNeeded(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result3 = $result2;
                                    context3 = context2;
                                    owner$iv4 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv3;
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    Object obj4 = owner$iv4;
                                    context2 = context3;
                                    owner$iv3 = obj4;
                                } else {
                                    $result3 = $result2;
                                    owner$iv3 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv3;
                                }
                            }
                            SandboxDoctor sandboxDoctor4 = SandboxDoctor.INSTANCE;
                            SandboxDoctor.autoRestarts = 0;
                            SandboxDoctor sandboxDoctor5 = SandboxDoctor.INSTANCE;
                            Intrinsics.checkNotNull(context2);
                            this.L$0 = $this$withLock_u24default$iv5;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            objCheckLocked = sandboxDoctor5.checkLocked(context2, this);
                            if (objCheckLocked == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv8 = $this$withLock_u24default$iv5;
                            rep = (Report) objCheckLocked;
                            SandboxDoctor._busy.setValue(null);
                            $this$withLock_u24default$iv8.unlock(owner$iv3);
                            this.L$0 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$done, rep, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 2:
                            $result2 = $result;
                            $i$f$withLock2 = 0;
                            i = 0;
                            z = this.Z$0;
                            context2 = (Context) this.L$2;
                            $this$withLock_u24default$iv4 = null;
                            $this$withLock_u24default$iv3 = (Mutex) this.L$1;
                            try {
                                ResultKt.throwOnFailure($result2);
                                if (z) {
                                    SandboxDoctor._busy.setValue("重新安装系统镜像…");
                                    Result.Companion companion12 = Result.INSTANCE;
                                    RootfsManager.Companion companion13 = RootfsManager.INSTANCE;
                                    Intrinsics.checkNotNull(context2);
                                    RootfsManager companion14 = companion13.getInstance(context2);
                                    this.L$0 = $this$withLock_u24default$iv3;
                                    this.L$1 = context2;
                                    this.L$2 = null;
                                    this.label = 3;
                                    $result3 = companion14.reset(true, this);
                                    if ($result3 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objM13175constructorimpl = Result.m13175constructorimpl((File) $result3);
                                    $result3 = $result2;
                                    owner$iv3 = $this$withLock_u24default$iv4;
                                    context4 = context2;
                                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (it != null) {
                                        OmegaDiagLog.INSTANCE.log("sandbox", "reinstall failed: " + it.getMessage());
                                    }
                                    PRootKernel.INSTANCE.markNeedsReboot();
                                    Context context7 = context4;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                                    context2 = context7;
                                } else {
                                    companion = RootfsManager.INSTANCE;
                                    Intrinsics.checkNotNull(context2);
                                    if (companion.getInstance(context2).isInstalled()) {
                                        SandboxDoctor._busy.setValue("安装系统镜像…");
                                        Result.Companion companion15 = Result.INSTANCE;
                                        companion2 = RootfsManager.INSTANCE.getInstance(context2);
                                        this.L$0 = $this$withLock_u24default$iv3;
                                        this.L$1 = context2;
                                        this.L$2 = null;
                                        this.label = 4;
                                        if (companion2.installIfNeeded(this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result3 = $result2;
                                        context3 = context2;
                                        owner$iv4 = $this$withLock_u24default$iv4;
                                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv3;
                                        Result.m13175constructorimpl(Unit.INSTANCE);
                                        Object obj5 = owner$iv4;
                                        context2 = context3;
                                        owner$iv3 = obj5;
                                    } else {
                                        $result3 = $result2;
                                        owner$iv3 = $this$withLock_u24default$iv4;
                                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv3;
                                    }
                                }
                                SandboxDoctor sandboxDoctor6 = SandboxDoctor.INSTANCE;
                                SandboxDoctor.autoRestarts = 0;
                                SandboxDoctor sandboxDoctor7 = SandboxDoctor.INSTANCE;
                                Intrinsics.checkNotNull(context2);
                                this.L$0 = $this$withLock_u24default$iv5;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                objCheckLocked = sandboxDoctor7.checkLocked(context2, this);
                                if (objCheckLocked == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$withLock_u24default$iv8 = $this$withLock_u24default$iv5;
                                rep = (Report) objCheckLocked;
                                SandboxDoctor._busy.setValue(null);
                                $this$withLock_u24default$iv8.unlock(owner$iv3);
                                this.L$0 = null;
                                this.label = 6;
                                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$done, rep, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th8) {
                                th = th8;
                                SandboxDoctor._busy.setValue(null);
                                throw th;
                            }
                        case 3:
                            $result3 = $result;
                            Context context8 = (Context) this.L$1;
                            Mutex $this$withLock_u24default$iv10 = (Mutex) this.L$0;
                            try {
                                ResultKt.throwOnFailure($result3);
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv10;
                                $this$withLock_u24default$iv4 = null;
                                context2 = context8;
                                i = 0;
                                $i$f$withLock2 = 0;
                                $result2 = $result3;
                                objM13175constructorimpl = Result.m13175constructorimpl((File) $result3);
                                $result3 = $result2;
                                owner$iv3 = $this$withLock_u24default$iv4;
                                context4 = context2;
                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                            } catch (Throwable th9) {
                                th = th9;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv10;
                                context2 = context8;
                                owner$iv3 = null;
                                Object owner$iv6 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                context4 = context2;
                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv3;
                            }
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it != null) {
                                OmegaDiagLog.INSTANCE.log("sandbox", "reinstall failed: " + it.getMessage());
                            }
                            PRootKernel.INSTANCE.markNeedsReboot();
                            Context context9 = context4;
                            $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                            context2 = context9;
                            SandboxDoctor sandboxDoctor8 = SandboxDoctor.INSTANCE;
                            SandboxDoctor.autoRestarts = 0;
                            SandboxDoctor sandboxDoctor9 = SandboxDoctor.INSTANCE;
                            Intrinsics.checkNotNull(context2);
                            this.L$0 = $this$withLock_u24default$iv5;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            objCheckLocked = sandboxDoctor9.checkLocked(context2, this);
                            if (objCheckLocked == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv8 = $this$withLock_u24default$iv5;
                            rep = (Report) objCheckLocked;
                            SandboxDoctor._busy.setValue(null);
                            $this$withLock_u24default$iv8.unlock(owner$iv3);
                            this.L$0 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$done, rep, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 4:
                            $result3 = $result;
                            context3 = (Context) this.L$1;
                            owner$iv4 = null;
                            $this$withLock_u24default$iv5 = (Mutex) this.L$0;
                            try {
                                ResultKt.throwOnFailure($result3);
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                Object obj6 = owner$iv4;
                                context2 = context3;
                                owner$iv3 = obj6;
                            } catch (Throwable th10) {
                                th = th10;
                                Mutex mutex2 = $this$withLock_u24default$iv5;
                                $this$withLock_u24default$iv4 = owner$iv4;
                                $this$withLock_u24default$iv6 = mutex2;
                                Result.Companion companion16 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                                Mutex mutex3 = $this$withLock_u24default$iv6;
                                context2 = context3;
                                owner$iv3 = $this$withLock_u24default$iv4;
                                $this$withLock_u24default$iv5 = mutex3;
                            }
                            SandboxDoctor sandboxDoctor10 = SandboxDoctor.INSTANCE;
                            SandboxDoctor.autoRestarts = 0;
                            SandboxDoctor sandboxDoctor11 = SandboxDoctor.INSTANCE;
                            Intrinsics.checkNotNull(context2);
                            this.L$0 = $this$withLock_u24default$iv5;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            objCheckLocked = sandboxDoctor11.checkLocked(context2, this);
                            if (objCheckLocked == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv8 = $this$withLock_u24default$iv5;
                            rep = (Report) objCheckLocked;
                            SandboxDoctor._busy.setValue(null);
                            $this$withLock_u24default$iv8.unlock(owner$iv3);
                            this.L$0 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$done, rep, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 5:
                            $result3 = $result;
                            owner$iv3 = null;
                            $this$withLock_u24default$iv8 = (Mutex) this.L$0;
                            ResultKt.throwOnFailure($result3);
                            objCheckLocked = $result3;
                            rep = (Report) objCheckLocked;
                            SandboxDoctor._busy.setValue(null);
                            $this$withLock_u24default$iv8.unlock(owner$iv3);
                            this.L$0 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$done, rep, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        case 6:
                            ResultKt.throwOnFailure($result);
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th11) {
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th11;
                }
            } catch (Throwable th12) {
                th = th12;
            }
        }

        /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$repair$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: SandboxDoctor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.omegabot.core.SandboxDoctor$repair$2$1", f = "SandboxDoctor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Report, Unit> $done;
            final /* synthetic */ Report $rep;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Report, Unit> function1, Report report, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$done = function1;
                this.$rep = report;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$done, this.$rep, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$done.invoke(this.$rep);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void repair(Context ctx, boolean reinstall, Function1<? super Report, Unit> done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(done, "done");
        Context app = ctx.getApplicationContext();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(app, reinstall, done, null), 3, null);
    }

    public static /* synthetic */ void prewarm$default(SandboxDoctor sandboxDoctor, Context context, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = AndroidScreen.SPILL_WINDOW_MS;
        }
        sandboxDoctor.prewarm(context, j);
    }

    /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$prewarm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.SandboxDoctor$prewarm$1", f = "SandboxDoctor.kt", i = {0, 1, 1, 1, 2}, l = {138, 178, 144}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "mgr", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0"})
    static final class C13691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ long $delayMs;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13691(long j, Context context, Continuation<? super C13691> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13691 c13691 = new C13691(this.$delayMs, this.$app, continuation);
            c13691.L$0 = obj;
            return c13691;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0069  */
        /* JADX WARN: Code duplicated, block: B:21:0x006c  */
        /* JADX WARN: Code duplicated, block: B:23:0x007a  */
        /* JADX WARN: Code duplicated, block: B:25:0x007d  */
        /* JADX WARN: Code duplicated, block: B:27:0x0096 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x0097  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:41:0x00d2 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:39:0x00cc, B:41:0x00d2, B:42:0x00f1, B:38:0x00c2), top: B:50:0x00c2 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch;
            RootfsManager mgr;
            RootfsInstallState st;
            Mutex $this$withLock_u24default$iv;
            Mutex $this$withLock_u24default$iv2;
            Mutex $this$withLock_u24default$iv3;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv4;
            Throwable th;
            Object objM13175constructorimpl;
            Throwable it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch2 = (CoroutineScope) this.L$0;
                    this.L$0 = $this$launch2;
                    this.label = 1;
                    if (DelayKt.delay(this.$delayMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$launch = $this$launch2;
                    RootfsManager.Companion companion = RootfsManager.INSTANCE;
                    Context context = this.$app;
                    Intrinsics.checkNotNull(context);
                    mgr = companion.getInstance(context);
                    if (mgr.isInstalled()) {
                        return Unit.INSTANCE;
                    }
                    st = mgr.getInstallState().getValue();
                    if (!(st instanceof RootfsInstallState.Idle)) {
                        return Unit.INSTANCE;
                    }
                    $this$withLock_u24default$iv = SandboxDoctor.lock;
                    this.L$0 = $this$launch;
                    this.L$1 = mgr;
                    this.L$2 = $this$withLock_u24default$iv;
                    this.label = 2;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv3 = null;
                    owner$iv = null;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        this.L$0 = $this$withLock_u24default$iv2;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (mgr.installIfNeeded(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            OmegaDiagLog.INSTANCE.log("sandbox", "first-run install failed: " + it.getMessage());
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv4.unlock(owner$iv);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                        th = th2;
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        } catch (Throwable th3) {
                            $this$withLock_u24default$iv4.unlock(owner$iv);
                            throw th3;
                        }
                    }
                    break;
                case 1:
                    CoroutineScope $this$launch3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    $this$launch = $this$launch3;
                    RootfsManager.Companion companion4 = RootfsManager.INSTANCE;
                    Context context2 = this.$app;
                    Intrinsics.checkNotNull(context2);
                    mgr = companion4.getInstance(context2);
                    if (mgr.isInstalled()) {
                        return Unit.INSTANCE;
                    }
                    st = mgr.getInstallState().getValue();
                    if (!(st instanceof RootfsInstallState.Idle)) {
                        return Unit.INSTANCE;
                    }
                    $this$withLock_u24default$iv = SandboxDoctor.lock;
                    this.L$0 = $this$launch;
                    this.L$1 = mgr;
                    this.L$2 = $this$withLock_u24default$iv;
                    this.label = 2;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv3 = null;
                    owner$iv = null;
                    Result.Companion companion5 = Result.INSTANCE;
                    this.L$0 = $this$withLock_u24default$iv2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (mgr.installIfNeeded(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        OmegaDiagLog.INSTANCE.log("sandbox", "first-run install failed: " + it.getMessage());
                    }
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv4.unlock(owner$iv);
                    return Unit.INSTANCE;
                case 2:
                    $this$withLock_u24default$iv3 = null;
                    Mutex $this$withLock_u24default$iv5 = (Mutex) this.L$2;
                    mgr = (RootfsManager) this.L$1;
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                    Result.Companion companion6 = Result.INSTANCE;
                    this.L$0 = $this$withLock_u24default$iv2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (mgr.installIfNeeded(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        OmegaDiagLog.INSTANCE.log("sandbox", "first-run install failed: " + it.getMessage());
                    }
                    Unit unit3 = Unit.INSTANCE;
                    $this$withLock_u24default$iv4.unlock(owner$iv);
                    return Unit.INSTANCE;
                case 3:
                    owner$iv = null;
                    $this$withLock_u24default$iv4 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th4) {
                        th = th4;
                        Result.Companion companion7 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        OmegaDiagLog.INSTANCE.log("sandbox", "first-run install failed: " + it.getMessage());
                    }
                    Unit unit4 = Unit.INSTANCE;
                    $this$withLock_u24default$iv4.unlock(owner$iv);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void prewarm(Context ctx, long delayMs) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context app = ctx.getApplicationContext();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C13691(delayMs, app, null), 3, null);
    }

    public final void startWatchdog(Context ctx, Function0<Boolean> shouldRun) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(shouldRun, "shouldRun");
        Job job = watchdog;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        Context app = ctx.getApplicationContext();
        watchdog = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C13711(shouldRun, app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.omegabot.core.SandboxDoctor$startWatchdog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxDoctor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.SandboxDoctor$startWatchdog$1", f = "SandboxDoctor.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 5}, l = {TarConstants.PREFIXLEN, 158, 179, 162, 162, 167}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$withLock_u24default$iv", "$this$launch", "$this$withLock_u24default$iv", "$this$launch", "$this$withLock_u24default$iv", "$this$launch"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C13711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ Function0<Boolean> $shouldRun;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13711(Function0<Boolean> function0, Context context, Continuation<? super C13711> continuation) {
            super(2, continuation);
            this.$shouldRun = function0;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13711 c13711 = new C13711(this.$shouldRun, this.$app, continuation);
            c13711.L$0 = obj;
            return c13711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:50:0x0116  */
        /* JADX WARN: Code duplicated, block: B:87:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:89:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:93:0x0207 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:95:0x020a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0205 -> B:28:0x00a3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 544
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.SandboxDoctor.C13711.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
