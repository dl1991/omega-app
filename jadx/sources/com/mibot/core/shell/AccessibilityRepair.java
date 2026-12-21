package com.mibot.core.shell;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AccessibilityRepair.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 52\u00020\u0001:\u0003345Bx\u00121\u0010\u0002\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u0011\u0010\u0012JJ\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00182\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0'H\u0086@¢\u0006\u0002\u0010(J \u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000eH\u0002J8\u0010,\u001a\u00020-2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0082@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u000202H\u0002R;\u0010\u0002\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001a¨\u00066"}, d2 = {"Lcom/mibot/core/shell/AccessibilityRepair;", "", "restart", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "gapMs", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/core/shell/PermissionResult;", "consent", "Lkotlin/Function0;", "Lcom/mibot/core/shell/RecoveryConsent;", "direct", "", MainScreenWatch.KEY_NOW, "allowed", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function2;", "_last", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/shell/RepairOutcome;", "last", "Lkotlinx/coroutines/flow/StateFlow;", "getLast", "()Lkotlinx/coroutines/flow/StateFlow;", "_phase", "Lcom/mibot/core/shell/RepairPhase;", "phase", "getPhase", "watch", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/core/shell/A11yObservation;", "helper", "Lcom/mibot/core/shell/BuiltinShellStatus;", "unlocked", "active", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eligible", "s", "h", "repair", "Lcom/mibot/core/shell/AccessibilityRepair$Result;", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "record", "restarted", "attempts", "", "Result", "WatchInputs", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccessibilityRepair {
    public static final long BACKOFF_MS = 5000;
    public static final long CONNECT_TIMEOUT_MS = 8000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long GAP_MS = 1000;
    public static final long GRACE_MS = 3000;
    public static final int MAX_ATTEMPTS = 2;
    public static final long WORST_CASE_MS = 29000;
    private final MutableStateFlow<RepairOutcome> _last;
    private final MutableStateFlow<RepairPhase> _phase;
    private final Function0<Boolean> allowed;
    private final Function0<RecoveryConsent> consent;
    private final Function0<Boolean> direct;
    private final StateFlow<RepairOutcome> last;
    private final Function0<Long> now;
    private final StateFlow<RepairPhase> phase;
    private final Function2<Long, Continuation<? super PermissionResult>, Object> restart;

    /* JADX INFO: renamed from: com.mibot.core.shell.AccessibilityRepair$repair$1, reason: invalid class name */
    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.AccessibilityRepair", f = "AccessibilityRepair.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {115, 120, 121}, m = "repair", n = {"this", NotificationCompat.CATEGORY_SERVICE, "helper", "unlocked", "attempt", "this", NotificationCompat.CATEGORY_SERVICE, "helper", "unlocked", "attempt", "this", NotificationCompat.CATEGORY_SERVICE, "helper", "unlocked", "attempt"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return AccessibilityRepair.this.repair(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccessibilityRepair(Function2<? super Long, ? super Continuation<? super PermissionResult>, ? extends Object> restart, Function0<RecoveryConsent> consent, Function0<Boolean> direct, Function0<Long> now, Function0<Boolean> allowed) {
        Intrinsics.checkNotNullParameter(restart, "restart");
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(direct, "direct");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        this.restart = restart;
        this.consent = consent;
        this.direct = direct;
        this.now = now;
        this.allowed = allowed;
        this._last = StateFlowKt.MutableStateFlow(null);
        this.last = FlowKt.asStateFlow(this._last);
        this._phase = StateFlowKt.MutableStateFlow(RepairPhase.Idle);
        this.phase = FlowKt.asStateFlow(this._phase);
    }

    public /* synthetic */ AccessibilityRepair(Function2 function2, Function0 function0, Function0 function1, Function0 function3, Function0 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function0, (i & 4) != 0 ? new Function0() { // from class: com.mibot.core.shell.AccessibilityRepair$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AccessibilityRepair._init_$lambda$0());
            }
        } : function1, (i & 8) != 0 ? AnonymousClass2.INSTANCE : function3, (i & 16) != 0 ? new Function0() { // from class: com.mibot.core.shell.AccessibilityRepair$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AccessibilityRepair._init_$lambda$1());
            }
        } : function4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mibot.core.shell.AccessibilityRepair$2, reason: invalid class name */
    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return true;
    }

    public final StateFlow<RepairOutcome> getLast() {
        return this.last;
    }

    public final StateFlow<RepairPhase> getPhase() {
        return this.phase;
    }

    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/shell/AccessibilityRepair$Result;", "", "<init>", "(Ljava/lang/String;I)V", "Restored", "GaveUp", "Interrupted", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Result {
        Restored,
        GaveUp,
        Interrupted;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/shell/AccessibilityRepair$WatchInputs;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/core/shell/A11yObservation;", "helper", "Lcom/mibot/core/shell/BuiltinShellStatus;", "unlocked", "", "active", "<init>", "(Lcom/mibot/core/shell/A11yObservation;Lcom/mibot/core/shell/BuiltinShellStatus;ZZ)V", "getService", "()Lcom/mibot/core/shell/A11yObservation;", "getHelper", "()Lcom/mibot/core/shell/BuiltinShellStatus;", "getUnlocked", "()Z", "getActive", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class WatchInputs {
        private final boolean active;
        private final BuiltinShellStatus helper;
        private final A11yObservation service;
        private final boolean unlocked;

        public static /* synthetic */ WatchInputs copy$default(WatchInputs watchInputs, A11yObservation a11yObservation, BuiltinShellStatus builtinShellStatus, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                a11yObservation = watchInputs.service;
            }
            if ((i & 2) != 0) {
                builtinShellStatus = watchInputs.helper;
            }
            if ((i & 4) != 0) {
                z = watchInputs.unlocked;
            }
            if ((i & 8) != 0) {
                z2 = watchInputs.active;
            }
            return watchInputs.copy(a11yObservation, builtinShellStatus, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final A11yObservation getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BuiltinShellStatus getHelper() {
            return this.helper;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getUnlocked() {
            return this.unlocked;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        public final WatchInputs copy(A11yObservation service, BuiltinShellStatus helper, boolean unlocked, boolean active) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(helper, "helper");
            return new WatchInputs(service, helper, unlocked, active);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WatchInputs)) {
                return false;
            }
            WatchInputs watchInputs = (WatchInputs) other;
            return Intrinsics.areEqual(this.service, watchInputs.service) && Intrinsics.areEqual(this.helper, watchInputs.helper) && this.unlocked == watchInputs.unlocked && this.active == watchInputs.active;
        }

        public int hashCode() {
            return (((((this.service.hashCode() * 31) + this.helper.hashCode()) * 31) + Boolean.hashCode(this.unlocked)) * 31) + Boolean.hashCode(this.active);
        }

        public String toString() {
            return "WatchInputs(service=" + this.service + ", helper=" + this.helper + ", unlocked=" + this.unlocked + ", active=" + this.active + ")";
        }

        public WatchInputs(A11yObservation service, BuiltinShellStatus helper, boolean unlocked, boolean active) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(helper, "helper");
            this.service = service;
            this.helper = helper;
            this.unlocked = unlocked;
            this.active = active;
        }

        public final A11yObservation getService() {
            return this.service;
        }

        public final BuiltinShellStatus getHelper() {
            return this.helper;
        }

        public final boolean getUnlocked() {
            return this.unlocked;
        }

        public final boolean getActive() {
            return this.active;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.AccessibilityRepair$watch$4, reason: invalid class name */
    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function5<A11yObservation, BuiltinShellStatus, Boolean, Boolean, Continuation<? super WatchInputs>, Object>, SuspendFunction {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(5, WatchInputs.class, "<init>", "<init>(Lcom/mibot/core/shell/A11yObservation;Lcom/mibot/core/shell/BuiltinShellStatus;ZZ)V", 4);
        }

        public final Object invoke(A11yObservation p0, BuiltinShellStatus p1, boolean p2, boolean p3, Continuation<? super WatchInputs> continuation) {
            return AccessibilityRepair.watch$lambda$2(p0, p1, p2, p3, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(A11yObservation a11yObservation, BuiltinShellStatus builtinShellStatus, Boolean bool, Boolean bool2, Continuation<? super WatchInputs> continuation) {
            return invoke(a11yObservation, builtinShellStatus, bool.booleanValue(), bool2.booleanValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.AccessibilityRepair$watch$5, reason: invalid class name */
    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5<T> implements FlowCollector {
        final /* synthetic */ Ref.BooleanRef $exhausted;
        final /* synthetic */ StateFlow<BuiltinShellStatus> $helper;
        final /* synthetic */ StateFlow<A11yObservation> $service;
        final /* synthetic */ StateFlow<Boolean> $unlocked;
        final /* synthetic */ AccessibilityRepair this$0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(Ref.BooleanRef booleanRef, AccessibilityRepair accessibilityRepair, StateFlow<A11yObservation> stateFlow, StateFlow<? extends BuiltinShellStatus> stateFlow2, StateFlow<Boolean> stateFlow3) {
            this.$exhausted = booleanRef;
            this.this$0 = accessibilityRepair;
            this.$service = stateFlow;
            this.$helper = stateFlow2;
            this.$unlocked = stateFlow3;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00c6 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:18:0x0043, B:44:0x00a2, B:46:0x00c6, B:49:0x00d4), top: B:68:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:18:0x0043, B:44:0x00a2, B:46:0x00c6, B:49:0x00d4), top: B:68:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00f6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object emit(WatchInputs watchInputs, Continuation<? super Unit> continuation) throws Throwable {
            AccessibilityRepair$watch$5$emit$1 accessibilityRepair$watch$5$emit$1;
            AnonymousClass5<T> anonymousClass5;
            AnonymousClass5<T> anonymousClass6;
            Ref.BooleanRef booleanRef;
            Object objRepair;
            Ref.BooleanRef booleanRef2;
            if (continuation instanceof AccessibilityRepair$watch$5$emit$1) {
                accessibilityRepair$watch$5$emit$1 = (AccessibilityRepair$watch$5$emit$1) continuation;
                if ((accessibilityRepair$watch$5$emit$1.label & Integer.MIN_VALUE) != 0) {
                    accessibilityRepair$watch$5$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    accessibilityRepair$watch$5$emit$1 = new AccessibilityRepair$watch$5$emit$1(this, continuation);
                }
            } else {
                accessibilityRepair$watch$5$emit$1 = new AccessibilityRepair$watch$5$emit$1(this, continuation);
            }
            Object $result = accessibilityRepair$watch$5$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z = true;
            switch (accessibilityRepair$watch$5$emit$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    A11yObservation s = watchInputs.getService();
                    BuiltinShellStatus h = watchInputs.getHelper();
                    boolean u = watchInputs.getUnlocked();
                    boolean activeNow = watchInputs.getActive();
                    if (!activeNow) {
                        return Unit.INSTANCE;
                    }
                    boolean activeNow2 = s.getConnected();
                    if (activeNow2) {
                        this.$exhausted.element = false;
                        return Unit.INSTANCE;
                    }
                    if (!this.$exhausted.element) {
                        AccessibilityRepair accessibilityRepair = this.this$0;
                        boolean u2 = u;
                        if (accessibilityRepair.eligible(s, h, u2)) {
                            try {
                                this.this$0._phase.setValue(RepairPhase.Pending);
                                accessibilityRepair$watch$5$emit$1.L$0 = this;
                                accessibilityRepair$watch$5$emit$1.label = 1;
                                if (DelayKt.delay(3000L, accessibilityRepair$watch$5$emit$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                anonymousClass6 = this;
                                if (!anonymousClass6.this$0.eligible(anonymousClass6.$service.getValue(), anonymousClass6.$helper.getValue(), anonymousClass6.$unlocked.getValue().booleanValue())) {
                                    Unit unit = Unit.INSTANCE;
                                    anonymousClass6.this$0._phase.setValue(RepairPhase.Idle);
                                    return unit;
                                }
                                anonymousClass6.this$0._phase.setValue(RepairPhase.Repairing);
                                booleanRef = anonymousClass6.$exhausted;
                                AccessibilityRepair accessibilityRepair2 = anonymousClass6.this$0;
                                StateFlow<A11yObservation> stateFlow = anonymousClass6.$service;
                                StateFlow<BuiltinShellStatus> stateFlow2 = anonymousClass6.$helper;
                                StateFlow<Boolean> stateFlow3 = anonymousClass6.$unlocked;
                                accessibilityRepair$watch$5$emit$1.L$0 = anonymousClass6;
                                accessibilityRepair$watch$5$emit$1.L$1 = booleanRef;
                                accessibilityRepair$watch$5$emit$1.label = 2;
                                objRepair = accessibilityRepair2.repair(stateFlow, stateFlow2, stateFlow3, accessibilityRepair$watch$5$emit$1);
                                if (objRepair == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                anonymousClass5 = anonymousClass6;
                                booleanRef2 = booleanRef;
                                if (objRepair != Result.GaveUp) {
                                    z = false;
                                }
                                booleanRef2.element = z;
                                anonymousClass5.this$0._phase.setValue(RepairPhase.Idle);
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                th = th;
                                anonymousClass5 = this;
                                anonymousClass5.this$0._phase.setValue(RepairPhase.Idle);
                                throw th;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    anonymousClass6 = (AnonymousClass5) accessibilityRepair$watch$5$emit$1.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        if (!anonymousClass6.this$0.eligible(anonymousClass6.$service.getValue(), anonymousClass6.$helper.getValue(), anonymousClass6.$unlocked.getValue().booleanValue())) {
                            Unit unit2 = Unit.INSTANCE;
                            anonymousClass6.this$0._phase.setValue(RepairPhase.Idle);
                            return unit2;
                        }
                        anonymousClass6.this$0._phase.setValue(RepairPhase.Repairing);
                        booleanRef = anonymousClass6.$exhausted;
                        AccessibilityRepair accessibilityRepair3 = anonymousClass6.this$0;
                        StateFlow<A11yObservation> stateFlow4 = anonymousClass6.$service;
                        StateFlow<BuiltinShellStatus> stateFlow5 = anonymousClass6.$helper;
                        StateFlow<Boolean> stateFlow6 = anonymousClass6.$unlocked;
                        accessibilityRepair$watch$5$emit$1.L$0 = anonymousClass6;
                        accessibilityRepair$watch$5$emit$1.L$1 = booleanRef;
                        accessibilityRepair$watch$5$emit$1.label = 2;
                        objRepair = accessibilityRepair3.repair(stateFlow4, stateFlow5, stateFlow6, accessibilityRepair$watch$5$emit$1);
                        if (objRepair == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        anonymousClass5 = anonymousClass6;
                        booleanRef2 = booleanRef;
                        if (objRepair != Result.GaveUp) {
                            z = false;
                        }
                        booleanRef2.element = z;
                        anonymousClass5.this$0._phase.setValue(RepairPhase.Idle);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        anonymousClass5 = anonymousClass6;
                        th = th2;
                        anonymousClass5.this$0._phase.setValue(RepairPhase.Idle);
                        throw th;
                    }
                case 2:
                    booleanRef2 = (Ref.BooleanRef) accessibilityRepair$watch$5$emit$1.L$1;
                    anonymousClass5 = (AnonymousClass5) accessibilityRepair$watch$5$emit$1.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objRepair = $result;
                        if (objRepair != Result.GaveUp) {
                            z = false;
                        }
                        booleanRef2.element = z;
                        anonymousClass5.this$0._phase.setValue(RepairPhase.Idle);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        anonymousClass5.this$0._phase.setValue(RepairPhase.Idle);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit((WatchInputs) value, (Continuation<? super Unit>) $completion);
        }
    }

    public final Object watch(StateFlow<A11yObservation> stateFlow, StateFlow<? extends BuiltinShellStatus> stateFlow2, StateFlow<Boolean> stateFlow3, Flow<Boolean> flow, Continuation<? super Unit> continuation) {
        Ref.BooleanRef exhausted = new Ref.BooleanRef();
        Object objCollect = FlowKt.conflate(FlowKt.combine(stateFlow, stateFlow2, stateFlow3, flow, AnonymousClass4.INSTANCE)).collect(new AnonymousClass5(exhausted, this, stateFlow, stateFlow2, stateFlow3), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object watch$lambda$2(A11yObservation p0, BuiltinShellStatus p1, boolean p2, boolean p3, Continuation $completion) {
        return new WatchInputs(p0, p1, p2, p3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean eligible(A11yObservation s, BuiltinShellStatus h, boolean unlocked) {
        return this.allowed.invoke().booleanValue() && s.getStuck() && unlocked && (this.direct.invoke().booleanValue() || Intrinsics.areEqual(h, BuiltinShellStatus.Running.INSTANCE)) && this.consent.invoke().wants(RecoveryCapability.Accessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x009b  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00df  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:35:0x010e  */
    /* JADX WARN: Code duplicated, block: B:37:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x012e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    /* JADX WARN: Code duplicated, block: B:42:0x013a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.mibot.core.shell.AccessibilityRepair] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.mibot.core.shell.AccessibilityRepair, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [com.mibot.core.shell.AccessibilityRepair] */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.mibot.core.shell.AccessibilityRepair, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0129 -> B:38:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x013a -> B:43:0x013e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object repair(kotlinx.coroutines.flow.StateFlow<com.mibot.core.shell.A11yObservation> r20, kotlinx.coroutines.flow.StateFlow<? extends com.mibot.core.shell.BuiltinShellStatus> r21, kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> r22, kotlin.coroutines.Continuation<? super com.mibot.core.shell.AccessibilityRepair.Result> r23) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.shell.AccessibilityRepair.repair(kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.AccessibilityRepair$repair$3, reason: invalid class name */
    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/shell/A11yObservation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.AccessibilityRepair$repair$3", f = "AccessibilityRepair.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super A11yObservation>, Object> {
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(StateFlow<A11yObservation> stateFlow, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$service = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$service, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super A11yObservation> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.shell.AccessibilityRepair$repair$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: AccessibilityRepair.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mibot/core/shell/A11yObservation;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.shell.AccessibilityRepair$repair$3$1", f = "AccessibilityRepair.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<A11yObservation, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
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
            public final Object invoke(A11yObservation a11yObservation, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(a11yObservation, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        A11yObservation it = (A11yObservation) this.L$0;
                        return Boxing.boxBoolean(it.getConnected());
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objFirst = FlowKt.first(this.$service, new AnonymousClass1(null), this);
                    return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void record(boolean restarted, int attempts) {
        this._last.setValue(new RepairOutcome(restarted, this.now.invoke().longValue(), attempts));
    }

    /* JADX INFO: compiled from: AccessibilityRepair.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\f\u001a\u0004\u0018\u0001H\r\"\b\b\u0000\u0010\r*\u00020\u00012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/shell/AccessibilityRepair$Companion;", "", "<init>", "()V", "GRACE_MS", "", "MAX_ATTEMPTS", "", "GAP_MS", "BACKOFF_MS", "CONNECT_TIMEOUT_MS", "WORST_CASE_MS", "awaitService", ExifInterface.GPS_DIRECTION_TRUE, NotificationCompat.CATEGORY_SERVICE, "Lkotlinx/coroutines/flow/StateFlow;", "phase", "Lcom/mibot/core/shell/RepairPhase;", "baseMs", "capMs", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Object awaitService$default(Companion companion, StateFlow stateFlow, StateFlow stateFlow2, long j, long j2, Continuation continuation, int i, Object obj) {
            long j3;
            if ((i & 8) == 0) {
                j3 = j2;
            } else {
                j3 = 29000;
            }
            return companion.awaitService(stateFlow, stateFlow2, j, j3, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final <T> Object awaitService(StateFlow<? extends T> stateFlow, StateFlow<? extends RepairPhase> stateFlow2, long j, long j2, Continuation<? super T> continuation) {
            AccessibilityRepair$Companion$awaitService$1 accessibilityRepair$Companion$awaitService$1;
            StateFlow<? extends RepairPhase> stateFlow3;
            StateFlow<? extends T> stateFlow4;
            long baseMs;
            long capMs;
            Object objWithTimeoutOrNull;
            if (continuation instanceof AccessibilityRepair$Companion$awaitService$1) {
                accessibilityRepair$Companion$awaitService$1 = (AccessibilityRepair$Companion$awaitService$1) continuation;
                if ((accessibilityRepair$Companion$awaitService$1.label & Integer.MIN_VALUE) != 0) {
                    accessibilityRepair$Companion$awaitService$1.label -= Integer.MIN_VALUE;
                } else {
                    accessibilityRepair$Companion$awaitService$1 = new AccessibilityRepair$Companion$awaitService$1(this, continuation);
                }
            } else {
                accessibilityRepair$Companion$awaitService$1 = new AccessibilityRepair$Companion$awaitService$1(this, continuation);
            }
            Object $result = accessibilityRepair$Companion$awaitService$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (accessibilityRepair$Companion$awaitService$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    stateFlow3 = stateFlow2;
                    stateFlow4 = stateFlow;
                    baseMs = j;
                    capMs = j2;
                    AccessibilityRepair$Companion$awaitService$2 accessibilityRepair$Companion$awaitService$2 = new AccessibilityRepair$Companion$awaitService$2(stateFlow4, null);
                    accessibilityRepair$Companion$awaitService$1.L$0 = stateFlow4;
                    accessibilityRepair$Companion$awaitService$1.L$1 = stateFlow3;
                    accessibilityRepair$Companion$awaitService$1.J$0 = baseMs;
                    accessibilityRepair$Companion$awaitService$1.J$1 = capMs;
                    accessibilityRepair$Companion$awaitService$1.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(baseMs, accessibilityRepair$Companion$awaitService$2, accessibilityRepair$Companion$awaitService$1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    capMs = accessibilityRepair$Companion$awaitService$1.J$1;
                    baseMs = accessibilityRepair$Companion$awaitService$1.J$0;
                    stateFlow3 = (StateFlow) accessibilityRepair$Companion$awaitService$1.L$1;
                    stateFlow4 = (StateFlow) accessibilityRepair$Companion$awaitService$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (objWithTimeoutOrNull != null) {
                Object it = objWithTimeoutOrNull;
                return it;
            }
            if (stateFlow3.getValue() == RepairPhase.Idle) {
                return stateFlow4.getValue();
            }
            long jCoerceAtLeast = RangesKt.coerceAtLeast(capMs - baseMs, 0L);
            AccessibilityRepair$Companion$awaitService$4 accessibilityRepair$Companion$awaitService$4 = new AccessibilityRepair$Companion$awaitService$4(stateFlow4, stateFlow3, null);
            accessibilityRepair$Companion$awaitService$1.L$0 = null;
            accessibilityRepair$Companion$awaitService$1.L$1 = null;
            accessibilityRepair$Companion$awaitService$1.label = 2;
            Object objWithTimeoutOrNull2 = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, accessibilityRepair$Companion$awaitService$4, accessibilityRepair$Companion$awaitService$1);
            if (objWithTimeoutOrNull2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objWithTimeoutOrNull2;
        }
    }
}
