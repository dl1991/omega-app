package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.network.ShellTransparentNet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J,\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100,2\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010-J,\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0,2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u00100J$\u00101\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0,H\u0082@¢\u0006\u0002\u00102R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00063"}, d2 = {"Lcom/mibot/core/shell/RecoveryPermissions;", "", "runner", "Lkotlin/Function0;", "Lcom/mibot/core/shell/ShellCommandRunner;", "store", "Lcom/mibot/core/shell/RecoveryConsentStore;", "packageName", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/mibot/core/shell/RecoveryConsentStore;Ljava/lang/String;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "_autoFailed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/mibot/core/shell/RecoveryCapability;", "autoFailed", "Lkotlinx/coroutines/flow/StateFlow;", "getAutoFailed", "()Lkotlinx/coroutines/flow/StateFlow;", "set", "Lcom/mibot/core/shell/PermissionResult;", "capability", "on", "", "(Lcom/mibot/core/shell/RecoveryCapability;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyPending", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyWhenRunning", "", NotificationCompat.CATEGORY_STATUS, "Lkotlinx/coroutines/flow/Flow;", "Lcom/mibot/core/shell/BuiltinShellStatus;", "active", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeAll", "restartAccessibility", "gapMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", ShellTransparentNet.SHELL_TAG, "capabilities", "", "(Lcom/mibot/core/shell/ShellCommandRunner;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_COMMANDS, "c", "(Lcom/mibot/core/shell/ShellCommandRunner;Lcom/mibot/core/shell/RecoveryCapability;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAll", "(Lcom/mibot/core/shell/ShellCommandRunner;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoveryPermissions {
    private final MutableStateFlow<Set<RecoveryCapability>> _autoFailed;
    private final StateFlow<Set<RecoveryCapability>> autoFailed;
    private final Mutex lock;
    private final String packageName;
    private final Function0<ShellCommandRunner> runner;
    private final RecoveryConsentStore store;

    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecoveryCapability.values().length];
            try {
                iArr[RecoveryCapability.RestoreAfterReboot.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RecoveryCapability.AutoWirelessDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RecoveryCapability.BatteryWhitelist.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[RecoveryCapability.Accessibility.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$applyPending$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {279, 172}, m = "applyPending", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "failure", ShellTransparentNet.SHELL_TAG, "c"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.applyPending(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$commands$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0}, l = {259}, m = RootControl.KEY_COMMANDS, n = {"this", "on"}, s = {"L$0", "Z$0"})
    static final class C12651 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12651(Continuation<? super C12651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.commands(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$restartAccessibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 3, 3, 3, 3, 3, 3, 4}, l = {279, 211, 213, 214, 216}, m = "restartAccessibility", n = {"this", "$this$withLock_u24default$iv", "gapMs", "this", "$this$withLock_u24default$iv", "me", ShellTransparentNet.SHELL_TAG, "gapMs", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "me", ShellTransparentNet.SHELL_TAG, "current", "gapMs", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0"})
    static final class C12661 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C12661(Continuation<? super C12661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.restartAccessibility(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$revokeAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 1}, l = {279, 199}, m = "revokeAll", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C12671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12671(Continuation<? super C12671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.revokeAll(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {238, 238}, m = "run", n = {"this", ShellTransparentNet.SHELL_TAG, "failure", "on", "this", ShellTransparentNet.SHELL_TAG, "failure", "on"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C12681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12681(Continuation<? super C12681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.run(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$runAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0}, l = {267}, m = "runAll", n = {ShellTransparentNet.SHELL_TAG, "cmd"}, s = {"L$0", "L$2"})
    static final class C12691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12691(Continuation<? super C12691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.runAll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$set$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.RecoveryPermissions", f = "RecoveryPermissions.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {279, TarConstants.LF_OFFSET}, m = "set", n = {"this", "capability", "$this$withLock_u24default$iv", "on", "this", "capability", "$this$withLock_u24default$iv", "on"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C12701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12701(Continuation<? super C12701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPermissions.this.set(null, false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecoveryPermissions(Function0<? extends ShellCommandRunner> runner, RecoveryConsentStore store, String packageName) {
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.runner = runner;
        this.store = store;
        this.packageName = packageName;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        this._autoFailed = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.autoFailed = FlowKt.asStateFlow(this._autoFailed);
    }

    public final StateFlow<Set<RecoveryCapability>> getAutoFailed() {
        return this.autoFailed;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0046, B:39:0x00eb, B:41:0x00f5, B:45:0x0108, B:49:0x0111, B:50:0x011b, B:23:0x008e, B:26:0x00a7, B:27:0x00b6, B:29:0x00bc, B:30:0x00cb, B:32:0x00d0, B:35:0x00d8), top: B:57:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0046, B:39:0x00eb, B:41:0x00f5, B:45:0x0108, B:49:0x0111, B:50:0x011b, B:23:0x008e, B:26:0x00a7, B:27:0x00b6, B:29:0x00bc, B:30:0x00cb, B:32:0x00d0, B:35:0x00d8), top: B:57:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0046, B:39:0x00eb, B:41:0x00f5, B:45:0x0108, B:49:0x0111, B:50:0x011b, B:23:0x008e, B:26:0x00a7, B:27:0x00b6, B:29:0x00bc, B:30:0x00cb, B:32:0x00d0, B:35:0x00d8), top: B:57:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0046, B:39:0x00eb, B:41:0x00f5, B:45:0x0108, B:49:0x0111, B:50:0x011b, B:23:0x008e, B:26:0x00a7, B:27:0x00b6, B:29:0x00bc, B:30:0x00cb, B:32:0x00d0, B:35:0x00d8), top: B:57:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0046, B:39:0x00eb, B:41:0x00f5, B:45:0x0108, B:49:0x0111, B:50:0x011b, B:23:0x008e, B:26:0x00a7, B:27:0x00b6, B:29:0x00bc, B:30:0x00cb, B:32:0x00d0, B:35:0x00d8), top: B:57:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5 A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0046, B:39:0x00eb, B:41:0x00f5, B:45:0x0108, B:49:0x0111, B:50:0x011b, B:23:0x008e, B:26:0x00a7, B:27:0x00b6, B:29:0x00bc, B:30:0x00cb, B:32:0x00d0, B:35:0x00d8), top: B:57:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x0107  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0139: INVOKE 
      (r10 I:kotlinx.coroutines.sync.Mutex A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
      (r9 I:java.lang.Object A[D('owner$iv' java.lang.Object)])
     INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:288), block:B:55:0x0139 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0139: INVOKE 
      (r10v0 ?? I:kotlinx.coroutines.sync.Mutex A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
      (r9 I:java.lang.Object A[D('owner$iv' java.lang.Object)])
     INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:288), block:B:55:0x0139 */
    public final Object set(RecoveryCapability capability, boolean z, Continuation<? super PermissionResult> continuation) {
        C12701 c12701;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        boolean on;
        Mutex $this$withLock_u24default$iv2;
        RecoveryPermissions recoveryPermissions;
        RecoveryCapability capability2;
        Object owner$iv2;
        RecoveryConsent now;
        ShellCommandRunner shell;
        Object objRun;
        PermissionResult.NoRunner noRunner;
        PermissionResult result;
        boolean z2;
        boolean on2;
        MutableStateFlow<Set<RecoveryCapability>> mutableStateFlow;
        Set<RecoveryCapability> value;
        if (continuation instanceof C12701) {
            c12701 = (C12701) continuation;
            if ((c12701.label & Integer.MIN_VALUE) != 0) {
                c12701.label -= Integer.MIN_VALUE;
            } else {
                c12701 = new C12701(continuation);
            }
        } else {
            c12701 = new C12701(continuation);
        }
        C12701 c12702 = c12701;
        Object $result = c12702.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12702.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    on = z;
                    $this$withLock_u24default$iv2 = this.lock;
                    c12702.L$0 = this;
                    c12702.L$1 = capability;
                    c12702.L$2 = $this$withLock_u24default$iv2;
                    c12702.Z$0 = on;
                    c12702.label = 1;
                    if ($this$withLock_u24default$iv2.lock(null, c12702) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    recoveryPermissions = this;
                    capability2 = capability;
                    owner$iv2 = null;
                    now = recoveryPermissions.store.getConsent().getValue();
                    shell = recoveryPermissions.runner.invoke();
                    if (shell == null) {
                        List<? extends RecoveryCapability> listListOf = CollectionsKt.listOf(capability2);
                        boolean z3 = on;
                        c12702.L$0 = recoveryPermissions;
                        c12702.L$1 = capability2;
                        c12702.L$2 = $this$withLock_u24default$iv2;
                        c12702.Z$0 = on;
                        c12702.label = 2;
                        objRun = recoveryPermissions.run(shell, listListOf, z3, c12702);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result = (PermissionResult) objRun;
                        if (Intrinsics.areEqual(result, PermissionResult.Done.INSTANCE)) {
                            RecoveryConsentStore recoveryConsentStore = recoveryPermissions.store;
                            RecoveryConsent value2 = recoveryPermissions.store.getConsent().getValue();
                            if (on) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            RecoveryConsent recoveryConsentChose = value2.chose(capability2, z2);
                            if (on) {
                                on2 = true;
                            } else {
                                on2 = false;
                            }
                            recoveryConsentStore.save(recoveryConsentChose.withApplied(capability2, on2));
                            mutableStateFlow = recoveryPermissions._autoFailed;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, capability2)));
                        }
                        noRunner = result;
                    } else if (on) {
                        PermissionResult.NoRunner noRunner2 = PermissionResult.NoRunner.INSTANCE;
                        recoveryPermissions.store.save(now.chose(capability2, true));
                        noRunner = noRunner2;
                    } else if (now.isApplied(capability2)) {
                        noRunner = PermissionResult.NoRunner.INSTANCE;
                    } else {
                        PermissionResult.Done done = PermissionResult.Done.INSTANCE;
                        recoveryPermissions.store.save(now.chose(capability2, false));
                        noRunner = done;
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return noRunner;
                case 1:
                    on = c12702.Z$0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) c12702.L$2;
                    capability2 = (RecoveryCapability) c12702.L$1;
                    recoveryPermissions = (RecoveryPermissions) c12702.L$0;
                    ResultKt.throwOnFailure($result);
                    now = recoveryPermissions.store.getConsent().getValue();
                    shell = recoveryPermissions.runner.invoke();
                    if (shell == null) {
                        List<? extends RecoveryCapability> listListOf2 = CollectionsKt.listOf(capability2);
                        if (on) {
                        }
                        c12702.L$0 = recoveryPermissions;
                        c12702.L$1 = capability2;
                        c12702.L$2 = $this$withLock_u24default$iv2;
                        c12702.Z$0 = on;
                        c12702.label = 2;
                        objRun = recoveryPermissions.run(shell, listListOf2, z3, c12702);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result = (PermissionResult) objRun;
                        if (Intrinsics.areEqual(result, PermissionResult.Done.INSTANCE)) {
                            RecoveryConsentStore recoveryConsentStore2 = recoveryPermissions.store;
                            RecoveryConsent value3 = recoveryPermissions.store.getConsent().getValue();
                            if (on) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            RecoveryConsent recoveryConsentChose2 = value3.chose(capability2, z2);
                            if (on) {
                                on2 = true;
                            } else {
                                on2 = false;
                            }
                            recoveryConsentStore2.save(recoveryConsentChose2.withApplied(capability2, on2));
                            mutableStateFlow = recoveryPermissions._autoFailed;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, capability2)));
                        }
                        noRunner = result;
                    } else if (on) {
                        PermissionResult.NoRunner noRunner3 = PermissionResult.NoRunner.INSTANCE;
                        recoveryPermissions.store.save(now.chose(capability2, true));
                        noRunner = noRunner3;
                    } else if (now.isApplied(capability2)) {
                        PermissionResult.Done done2 = PermissionResult.Done.INSTANCE;
                        recoveryPermissions.store.save(now.chose(capability2, false));
                        noRunner = done2;
                    } else {
                        noRunner = PermissionResult.NoRunner.INSTANCE;
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return noRunner;
                case 2:
                    on = c12702.Z$0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) c12702.L$2;
                    capability2 = (RecoveryCapability) c12702.L$1;
                    recoveryPermissions = (RecoveryPermissions) c12702.L$0;
                    ResultKt.throwOnFailure($result);
                    objRun = $result;
                    result = (PermissionResult) objRun;
                    if (Intrinsics.areEqual(result, PermissionResult.Done.INSTANCE)) {
                        RecoveryConsentStore recoveryConsentStore3 = recoveryPermissions.store;
                        RecoveryConsent value4 = recoveryPermissions.store.getConsent().getValue();
                        if (on) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        RecoveryConsent recoveryConsentChose3 = value4.chose(capability2, z2);
                        if (on) {
                            on2 = true;
                        } else {
                            on2 = false;
                        }
                        recoveryConsentStore3.save(recoveryConsentChose3.withApplied(capability2, on2));
                        mutableStateFlow = recoveryPermissions._autoFailed;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus(value, capability2)));
                    }
                    noRunner = result;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return noRunner;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b4 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #0 {all -> 0x0163, blocks: (B:28:0x00ae, B:30:0x00b4, B:57:0x0155), top: B:65:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #3 {all -> 0x014c, blocks: (B:34:0x00d8, B:36:0x00e2), top: B:70:0x00d8 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:0x0122 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:38:0x00f5, B:42:0x0106, B:43:0x0109, B:45:0x0122, B:47:0x012f, B:46:0x0129), top: B:67:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0129 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:38:0x00f5, B:42:0x0106, B:43:0x0109, B:45:0x0122, B:47:0x012f, B:46:0x0129), top: B:67:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00d5 -> B:70:0x00d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object applyPending(kotlin.coroutines.Continuation<? super com.mibot.core.shell.PermissionResult> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.shell.RecoveryPermissions.applyPending(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.RecoveryPermissions$applyWhenRunning$4, reason: invalid class name */
    /* JADX INFO: compiled from: RecoveryPermissions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3<BuiltinShellStatus, Boolean, Continuation<? super Pair<? extends BuiltinShellStatus, ? extends Boolean>>, Object>, SuspendFunction {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        public final Object invoke(BuiltinShellStatus p0, boolean p1, Continuation<? super Pair<? extends BuiltinShellStatus, Boolean>> continuation) {
            return RecoveryPermissions.applyWhenRunning$lambda$6(p0, p1, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(BuiltinShellStatus builtinShellStatus, Boolean bool, Continuation<? super Pair<? extends BuiltinShellStatus, ? extends Boolean>> continuation) {
            return invoke(builtinShellStatus, bool.booleanValue(), (Continuation<? super Pair<? extends BuiltinShellStatus, Boolean>>) continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object applyWhenRunning$default(RecoveryPermissions recoveryPermissions, Flow flow, Flow flow2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            flow2 = FlowKt.flowOf(true);
        }
        return recoveryPermissions.applyWhenRunning(flow, flow2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object applyWhenRunning$lambda$6(BuiltinShellStatus p0, boolean p1, Continuation $completion) {
        return new Pair(p0, Boxing.boxBoolean(p1));
    }

    public final Object applyWhenRunning(Flow<? extends BuiltinShellStatus> flow, Flow<Boolean> flow2, Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.combine(flow, flow2, AnonymousClass4.INSTANCE).collect(new FlowCollector() { // from class: com.mibot.core.shell.RecoveryPermissions.applyWhenRunning.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((Pair<? extends BuiltinShellStatus, Boolean>) value, (Continuation<? super Unit>) $completion);
            }

            public final Object emit(Pair<? extends BuiltinShellStatus, Boolean> pair, Continuation<? super Unit> continuation2) throws Throwable {
                BuiltinShellStatus state = pair.component1();
                boolean allowed = pair.component2().booleanValue();
                if (!allowed || !Intrinsics.areEqual(state, BuiltinShellStatus.Running.INSTANCE)) {
                    return Unit.INSTANCE;
                }
                Object objApplyPending = RecoveryPermissions.this.applyPending(continuation2);
                return objApplyPending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objApplyPending : Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0097 A[Catch: all -> 0x0106, TryCatch #2 {all -> 0x0106, blocks: (B:23:0x0072, B:24:0x0091, B:26:0x0097, B:28:0x00a7, B:29:0x00ab, B:31:0x00dd, B:32:0x00e2), top: B:50:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00dd A[Catch: all -> 0x0106, TryCatch #2 {all -> 0x0106, blocks: (B:23:0x0072, B:24:0x0091, B:26:0x0097, B:28:0x00a7, B:29:0x00ab, B:31:0x00dd, B:32:0x00e2), top: B:50:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2 A[Catch: all -> 0x0106, TRY_LEAVE, TryCatch #2 {all -> 0x0106, blocks: (B:23:0x0072, B:24:0x0091, B:26:0x0097, B:28:0x00a7, B:29:0x00ab, B:31:0x00dd, B:32:0x00e2), top: B:50:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object revokeAll(Continuation<? super PermissionResult> continuation) {
        C12671 c12671;
        RecoveryPermissions recoveryPermissions;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Mutex $this$withLock_u24default$iv3;
        Collection destination$iv$iv;
        Set granted;
        ShellCommandRunner shell;
        Object objRun;
        PermissionResult.NoRunner noRunner;
        RecoveryCapability it;
        if (continuation instanceof C12671) {
            c12671 = (C12671) continuation;
            if ((c12671.label & Integer.MIN_VALUE) != 0) {
                c12671.label -= Integer.MIN_VALUE;
            } else {
                c12671 = new C12671(continuation);
            }
        } else {
            c12671 = new C12671(continuation);
        }
        C12671 c12672 = c12671;
        Object $result = c12672.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Mutex owner$iv = null;
        switch (c12672.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                recoveryPermissions = this;
                Mutex $this$withLock_u24default$iv4 = recoveryPermissions.lock;
                $this$withLock_u24default$iv = null;
                c12672.L$0 = recoveryPermissions;
                c12672.L$1 = $this$withLock_u24default$iv4;
                c12672.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c12672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                try {
                    RecoveryConsent now = recoveryPermissions.store.getConsent().getValue();
                    Iterable $this$filterNotTo$iv$iv = now.getApplied();
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                        it = (RecoveryCapability) element$iv$iv;
                        if (!it.getWritesSecureSettings()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    granted = SetsKt.plus((Set<? extends RecoveryCapability>) CollectionsKt.toSet((List) destination$iv$iv), RecoveryCapability.RestoreAfterReboot);
                    recoveryPermissions.store.save(RecoveryConsent.copy$default(now, SetsKt.emptySet(), null, 2, null));
                    recoveryPermissions._autoFailed.setValue(SetsKt.emptySet());
                    shell = recoveryPermissions.runner.invoke();
                    if (shell == null) {
                        noRunner = PermissionResult.NoRunner.INSTANCE;
                    } else {
                        List<? extends RecoveryCapability> list = CollectionsKt.toList(granted);
                        c12672.L$0 = $this$withLock_u24default$iv2;
                        c12672.L$1 = null;
                        c12672.label = 2;
                        objRun = recoveryPermissions.run(shell, list, false, c12672);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            noRunner = (PermissionResult) objRun;
                        } catch (Throwable th) {
                            th = th;
                            owner$iv = $this$withLock_u24default$iv;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv3.unlock(owner$iv);
                            throw th;
                        }
                    }
                    $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                    return noRunner;
                } catch (Throwable th2) {
                    th = th2;
                    owner$iv = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            case 1:
                $this$withLock_u24default$iv = null;
                $this$withLock_u24default$iv2 = (Mutex) c12672.L$1;
                recoveryPermissions = (RecoveryPermissions) c12672.L$0;
                ResultKt.throwOnFailure($result);
                RecoveryConsent now2 = recoveryPermissions.store.getConsent().getValue();
                Iterable $this$filterNotTo$iv$iv2 = now2.getApplied();
                destination$iv$iv = new ArrayList();
                while (r16.hasNext()) {
                    it = (RecoveryCapability) element$iv$iv;
                    if (!it.getWritesSecureSettings()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                granted = SetsKt.plus((Set<? extends RecoveryCapability>) CollectionsKt.toSet((List) destination$iv$iv), RecoveryCapability.RestoreAfterReboot);
                recoveryPermissions.store.save(RecoveryConsent.copy$default(now2, SetsKt.emptySet(), null, 2, null));
                recoveryPermissions._autoFailed.setValue(SetsKt.emptySet());
                shell = recoveryPermissions.runner.invoke();
                if (shell == null) {
                    noRunner = PermissionResult.NoRunner.INSTANCE;
                } else {
                    List<? extends RecoveryCapability> list2 = CollectionsKt.toList(granted);
                    c12672.L$0 = $this$withLock_u24default$iv2;
                    c12672.L$1 = null;
                    c12672.label = 2;
                    objRun = recoveryPermissions.run(shell, list2, false, c12672);
                    if (objRun == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    noRunner = (PermissionResult) objRun;
                }
                $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                return noRunner;
            case 2:
                $this$withLock_u24default$iv3 = (Mutex) c12672.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                    $this$withLock_u24default$iv = null;
                    objRun = $result;
                    noRunner = (PermissionResult) objRun;
                    $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                    return noRunner;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0224 A[Catch: all -> 0x0042, TryCatch #8 {all -> 0x0042, blocks: (B:13:0x003c, B:87:0x01f6, B:107:0x021c, B:109:0x0224, B:110:0x022c, B:118:0x0245, B:62:0x014a, B:64:0x0154, B:74:0x0185), top: B:123:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x011d A[Catch: all -> 0x0246, TryCatch #10 {all -> 0x0246, blocks: (B:54:0x0113, B:56:0x011d, B:57:0x0123, B:58:0x012c), top: B:124:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0123 A[Catch: all -> 0x0246, TRY_LEAVE, TryCatch #10 {all -> 0x0246, blocks: (B:54:0x0113, B:56:0x011d, B:57:0x0123, B:58:0x012c), top: B:124:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154 A[Catch: all -> 0x0042, Exception -> 0x0212, CancellationException -> 0x0215, TRY_LEAVE, TryCatch #8 {all -> 0x0042, blocks: (B:13:0x003c, B:87:0x01f6, B:107:0x021c, B:109:0x0224, B:110:0x022c, B:118:0x0245, B:62:0x014a, B:64:0x0154, B:74:0x0185), top: B:123:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0172 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[Catch: all -> 0x0042, Exception -> 0x0212, CancellationException -> 0x0215, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0042, blocks: (B:13:0x003c, B:87:0x01f6, B:107:0x021c, B:109:0x0224, B:110:0x022c, B:118:0x0245, B:62:0x014a, B:64:0x0154, B:74:0x0185), top: B:123:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2 A[Catch: all -> 0x0206, Exception -> 0x020a, CancellationException -> 0x020e, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x020e, Exception -> 0x020a, all -> 0x0206, blocks: (B:78:0x01b3, B:81:0x01c2), top: B:136:0x01b3 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f5  */
    public final Object restartAccessibility(long j, Continuation<? super PermissionResult> continuation) {
        C12661 c12661;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        RecoveryPermissions recoveryPermissions;
        long gapMs;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv2;
        int i;
        ShellCommandRunner shell;
        String me;
        Object objExec;
        RecoveryPermissions recoveryPermissions2;
        ShellCommandRunner shell2;
        long gapMs2;
        PermissionResult.NoRunner failed;
        String current;
        Object objRunAll;
        String current2;
        long gapMs3;
        ShellCommandRunner shell3;
        String me2;
        RecoveryPermissions recoveryPermissions3;
        Mutex $this$withLock_u24default$iv3;
        Object objRunAll2;
        PermissionResult removed;
        Mutex $this$withLock_u24default$iv4;
        Object objWithContext;
        String message;
        if (continuation instanceof C12661) {
            c12661 = (C12661) continuation;
            if ((c12661.label & Integer.MIN_VALUE) != 0) {
                c12661.label -= Integer.MIN_VALUE;
            } else {
                c12661 = new C12661(continuation);
            }
        } else {
            c12661 = new C12661(continuation);
        }
        C12661 c12662 = c12661;
        Object $result = c12662.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj = null;
        try {
            switch (c12662.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    recoveryPermissions = this;
                    gapMs = j;
                    Mutex $this$withLock_u24default$iv5 = recoveryPermissions.lock;
                    owner$iv2 = null;
                    c12662.L$0 = recoveryPermissions;
                    c12662.L$1 = $this$withLock_u24default$iv5;
                    c12662.J$0 = gapMs;
                    c12662.label = 1;
                    if ($this$withLock_u24default$iv5.lock(null, c12662) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                    i = 0;
                    try {
                        shell = recoveryPermissions.runner.invoke();
                        if (shell == null) {
                            failed = PermissionResult.NoRunner.INSTANCE;
                        } else {
                            me = PermissionCommands.INSTANCE.accessibilityService(recoveryPermissions.packageName);
                            try {
                                c12662.L$0 = recoveryPermissions;
                                c12662.L$1 = $this$withLock_u24default$iv2;
                                c12662.L$2 = me;
                                c12662.L$3 = shell;
                                c12662.J$0 = gapMs;
                                c12662.label = 2;
                                objExec = shell.exec(PermissionCommands.READ_ACCESSIBILITY, c12662);
                                if (objExec == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                recoveryPermissions2 = recoveryPermissions;
                                shell2 = shell;
                                long j2 = gapMs;
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                gapMs2 = j2;
                                try {
                                    current = (String) objExec;
                                    if (AccessibilityList.INSTANCE.contains(current, me)) {
                                        List<String> listWriteAccessibility = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.without(current, me));
                                        c12662.L$0 = recoveryPermissions2;
                                        c12662.L$1 = $this$withLock_u24default$iv;
                                        c12662.L$2 = me;
                                        c12662.L$3 = shell2;
                                        c12662.L$4 = current;
                                        c12662.J$0 = gapMs2;
                                        c12662.label = 4;
                                        objRunAll = recoveryPermissions2.runAll(shell2, listWriteAccessibility, c12662);
                                        if (objRunAll == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        current2 = current;
                                        gapMs3 = gapMs2;
                                        shell3 = shell2;
                                        me2 = me;
                                        recoveryPermissions3 = recoveryPermissions2;
                                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                                        try {
                                            removed = (PermissionResult) objRunAll;
                                            if (Intrinsics.areEqual(removed, PermissionResult.Done.INSTANCE)) {
                                                NonCancellable nonCancellable = NonCancellable.INSTANCE;
                                                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                                                try {
                                                    RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$1 = new RecoveryPermissions$restartAccessibility$2$1(gapMs3, shell3, recoveryPermissions3, me2, current2, null);
                                                    c12662.L$0 = $this$withLock_u24default$iv4;
                                                    c12662.L$1 = null;
                                                    c12662.L$2 = null;
                                                    c12662.L$3 = null;
                                                    c12662.L$4 = null;
                                                    c12662.label = 5;
                                                    objWithContext = BuildersKt.withContext(nonCancellable, recoveryPermissions$restartAccessibility$2$1, c12662);
                                                    if (objWithContext == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                                    failed = (PermissionResult) objWithContext;
                                                    owner$iv2 = owner$iv;
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                                } catch (CancellationException e) {
                                                    throw e;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        message = e.getClass().getSimpleName();
                                                    }
                                                    Intrinsics.checkNotNull(message);
                                                    failed = new PermissionResult.Failed(message);
                                                    owner$iv2 = owner$iv;
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                                } catch (Throwable th) {
                                                    e = th;
                                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                                    $this$withLock_u24default$iv.unlock(owner$iv);
                                                    throw e;
                                                }
                                            } else {
                                                failed = removed;
                                                owner$iv2 = owner$iv;
                                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                                            }
                                        } catch (CancellationException e3) {
                                            throw e3;
                                        } catch (Exception e4) {
                                            e = e4;
                                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                        } catch (Throwable th2) {
                                            e = th2;
                                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                        }
                                    } else {
                                        List<String> listWriteAccessibility2 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(current, me));
                                        c12662.L$0 = $this$withLock_u24default$iv;
                                        c12662.L$1 = null;
                                        c12662.L$2 = null;
                                        c12662.L$3 = null;
                                        c12662.label = 3;
                                        objRunAll2 = recoveryPermissions2.runAll(shell2, listWriteAccessibility2, c12662);
                                        if (objRunAll2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        obj = owner$iv;
                                        try {
                                            failed = (PermissionResult) objRunAll2;
                                            owner$iv2 = obj;
                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                        } catch (CancellationException e5) {
                                            throw e5;
                                        } catch (Exception e6) {
                                            e = e6;
                                            owner$iv = obj;
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = e.getClass().getSimpleName();
                                            }
                                            Intrinsics.checkNotNull(message);
                                            failed = new PermissionResult.Failed(message);
                                            owner$iv2 = owner$iv;
                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                        }
                                    }
                                } catch (CancellationException e7) {
                                    throw e7;
                                } catch (Exception e8) {
                                    e = e8;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = e.getClass().getSimpleName();
                                    }
                                    Intrinsics.checkNotNull(message);
                                    failed = new PermissionResult.Failed(message);
                                    owner$iv2 = owner$iv;
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                                    return failed;
                                }
                            } catch (CancellationException e9) {
                                throw e9;
                            } catch (Exception e10) {
                                e = e10;
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                failed = new PermissionResult.Failed(message);
                                owner$iv2 = owner$iv;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                $this$withLock_u24default$iv2.unlock(owner$iv2);
                                return failed;
                            }
                        }
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return failed;
                    } catch (Throwable th3) {
                        e = th3;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw e;
                    }
                case 1:
                    gapMs = c12662.J$0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) c12662.L$1;
                    recoveryPermissions = (RecoveryPermissions) c12662.L$0;
                    ResultKt.throwOnFailure($result);
                    i = 0;
                    shell = recoveryPermissions.runner.invoke();
                    if (shell == null) {
                        failed = PermissionResult.NoRunner.INSTANCE;
                    } else {
                        me = PermissionCommands.INSTANCE.accessibilityService(recoveryPermissions.packageName);
                        c12662.L$0 = recoveryPermissions;
                        c12662.L$1 = $this$withLock_u24default$iv2;
                        c12662.L$2 = me;
                        c12662.L$3 = shell;
                        c12662.J$0 = gapMs;
                        c12662.label = 2;
                        objExec = shell.exec(PermissionCommands.READ_ACCESSIBILITY, c12662);
                        if (objExec == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        recoveryPermissions2 = recoveryPermissions;
                        shell2 = shell;
                        long j3 = gapMs;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        gapMs2 = j3;
                        current = (String) objExec;
                        if (AccessibilityList.INSTANCE.contains(current, me)) {
                            List<String> listWriteAccessibility3 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(current, me));
                            c12662.L$0 = $this$withLock_u24default$iv;
                            c12662.L$1 = null;
                            c12662.L$2 = null;
                            c12662.L$3 = null;
                            c12662.label = 3;
                            objRunAll2 = recoveryPermissions2.runAll(shell2, listWriteAccessibility3, c12662);
                            if (objRunAll2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = owner$iv;
                            failed = (PermissionResult) objRunAll2;
                            owner$iv2 = obj;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        } else {
                            List<String> listWriteAccessibility4 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.without(current, me));
                            c12662.L$0 = recoveryPermissions2;
                            c12662.L$1 = $this$withLock_u24default$iv;
                            c12662.L$2 = me;
                            c12662.L$3 = shell2;
                            c12662.L$4 = current;
                            c12662.J$0 = gapMs2;
                            c12662.label = 4;
                            objRunAll = recoveryPermissions2.runAll(shell2, listWriteAccessibility4, c12662);
                            if (objRunAll == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            current2 = current;
                            gapMs3 = gapMs2;
                            shell3 = shell2;
                            me2 = me;
                            recoveryPermissions3 = recoveryPermissions2;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                            removed = (PermissionResult) objRunAll;
                            if (Intrinsics.areEqual(removed, PermissionResult.Done.INSTANCE)) {
                                failed = removed;
                                owner$iv2 = owner$iv;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                            } else {
                                NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                                RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$2 = new RecoveryPermissions$restartAccessibility$2$1(gapMs3, shell3, recoveryPermissions3, me2, current2, null);
                                c12662.L$0 = $this$withLock_u24default$iv4;
                                c12662.L$1 = null;
                                c12662.L$2 = null;
                                c12662.L$3 = null;
                                c12662.L$4 = null;
                                c12662.label = 5;
                                objWithContext = BuildersKt.withContext(nonCancellable2, recoveryPermissions$restartAccessibility$2$2, c12662);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                                failed = (PermissionResult) objWithContext;
                                owner$iv2 = owner$iv;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            }
                        }
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return failed;
                case 2:
                    long gapMs4 = c12662.J$0;
                    ShellCommandRunner shell4 = (ShellCommandRunner) c12662.L$3;
                    String me3 = (String) c12662.L$2;
                    Mutex $this$withLock_u24default$iv6 = (Mutex) c12662.L$1;
                    RecoveryPermissions recoveryPermissions4 = (RecoveryPermissions) c12662.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objExec = $result;
                        recoveryPermissions2 = recoveryPermissions4;
                        me = me3;
                        shell2 = shell4;
                        gapMs2 = gapMs4;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv6;
                        i = 0;
                        owner$iv = null;
                        current = (String) objExec;
                        if (AccessibilityList.INSTANCE.contains(current, me)) {
                            List<String> listWriteAccessibility5 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(current, me));
                            c12662.L$0 = $this$withLock_u24default$iv;
                            c12662.L$1 = null;
                            c12662.L$2 = null;
                            c12662.L$3 = null;
                            c12662.label = 3;
                            objRunAll2 = recoveryPermissions2.runAll(shell2, listWriteAccessibility5, c12662);
                            if (objRunAll2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = owner$iv;
                            failed = (PermissionResult) objRunAll2;
                            owner$iv2 = obj;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            return failed;
                        }
                        List<String> listWriteAccessibility6 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.without(current, me));
                        c12662.L$0 = recoveryPermissions2;
                        c12662.L$1 = $this$withLock_u24default$iv;
                        c12662.L$2 = me;
                        c12662.L$3 = shell2;
                        c12662.L$4 = current;
                        c12662.J$0 = gapMs2;
                        c12662.label = 4;
                        objRunAll = recoveryPermissions2.runAll(shell2, listWriteAccessibility6, c12662);
                        if (objRunAll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        current2 = current;
                        gapMs3 = gapMs2;
                        shell3 = shell2;
                        me2 = me;
                        recoveryPermissions3 = recoveryPermissions2;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        removed = (PermissionResult) objRunAll;
                        if (Intrinsics.areEqual(removed, PermissionResult.Done.INSTANCE)) {
                            failed = removed;
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        } else {
                            NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                            $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                            RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$3 = new RecoveryPermissions$restartAccessibility$2$1(gapMs3, shell3, recoveryPermissions3, me2, current2, null);
                            c12662.L$0 = $this$withLock_u24default$iv4;
                            c12662.L$1 = null;
                            c12662.L$2 = null;
                            c12662.L$3 = null;
                            c12662.L$4 = null;
                            c12662.label = 5;
                            objWithContext = BuildersKt.withContext(nonCancellable3, recoveryPermissions$restartAccessibility$2$3, c12662);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                            failed = (PermissionResult) objWithContext;
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        }
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return failed;
                    } catch (CancellationException e11) {
                        throw e11;
                    } catch (Exception e12) {
                        e = e12;
                        owner$iv = null;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv6;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        failed = new PermissionResult.Failed(message);
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return failed;
                    } catch (Throwable th4) {
                        e = th4;
                        owner$iv = null;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv6;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw e;
                    }
                case 3:
                    $this$withLock_u24default$iv = (Mutex) c12662.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure($result);
                            objRunAll2 = $result;
                            i = 0;
                            failed = (PermissionResult) objRunAll2;
                            owner$iv2 = obj;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        } catch (Throwable th5) {
                            e = th5;
                            owner$iv = obj;
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            throw e;
                        }
                    } catch (CancellationException e13) {
                        throw e13;
                    } catch (Exception e14) {
                        e = e14;
                        owner$iv = null;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        failed = new PermissionResult.Failed(message);
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return failed;
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return failed;
                case 4:
                    long gapMs5 = c12662.J$0;
                    String current3 = (String) c12662.L$4;
                    ShellCommandRunner shell5 = (ShellCommandRunner) c12662.L$3;
                    String me4 = (String) c12662.L$2;
                    Mutex $this$withLock_u24default$iv7 = (Mutex) c12662.L$1;
                    RecoveryPermissions recoveryPermissions5 = (RecoveryPermissions) c12662.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objRunAll = $result;
                        gapMs3 = gapMs5;
                        current2 = current3;
                        shell3 = shell5;
                        me2 = me4;
                        owner$iv = null;
                        recoveryPermissions3 = recoveryPermissions5;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv7;
                        removed = (PermissionResult) objRunAll;
                        if (Intrinsics.areEqual(removed, PermissionResult.Done.INSTANCE)) {
                            failed = removed;
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        } else {
                            NonCancellable nonCancellable4 = NonCancellable.INSTANCE;
                            $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                            RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$4 = new RecoveryPermissions$restartAccessibility$2$1(gapMs3, shell3, recoveryPermissions3, me2, current2, null);
                            c12662.L$0 = $this$withLock_u24default$iv4;
                            c12662.L$1 = null;
                            c12662.L$2 = null;
                            c12662.L$3 = null;
                            c12662.L$4 = null;
                            c12662.label = 5;
                            objWithContext = BuildersKt.withContext(nonCancellable4, recoveryPermissions$restartAccessibility$2$4, c12662);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                            failed = (PermissionResult) objWithContext;
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        }
                    } catch (CancellationException e15) {
                        throw e15;
                    } catch (Exception e16) {
                        e = e16;
                        owner$iv = null;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv7;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        failed = new PermissionResult.Failed(message);
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return failed;
                    } catch (Throwable th6) {
                        e = th6;
                        owner$iv = null;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv7;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw e;
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return failed;
                case 5:
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c12662.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objWithContext = $result;
                        failed = (PermissionResult) objWithContext;
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    } catch (CancellationException e17) {
                        throw e17;
                    } catch (Exception e18) {
                        e = e18;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        failed = new PermissionResult.Failed(message);
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return failed;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th7) {
            e = th7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00d5 -> B:61:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(com.mibot.core.shell.ShellCommandRunner r11, java.util.List<? extends com.mibot.core.shell.RecoveryCapability> r12, boolean r13, kotlin.coroutines.Continuation<? super com.mibot.core.shell.PermissionResult> r14) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.shell.RecoveryPermissions.run(com.mibot.core.shell.ShellCommandRunner, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object commands(ShellCommandRunner shell, RecoveryCapability c, boolean on, Continuation<? super List<String>> continuation) {
        C12651 c12651;
        Object objExec;
        RecoveryPermissions recoveryPermissions;
        if (continuation instanceof C12651) {
            c12651 = (C12651) continuation;
            if ((c12651.label & Integer.MIN_VALUE) != 0) {
                c12651.label -= Integer.MIN_VALUE;
            } else {
                c12651 = new C12651(continuation);
            }
        } else {
            c12651 = new C12651(continuation);
        }
        Object $result = c12651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12651.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                boolean z = true;
                switch (WhenMappings.$EnumSwitchMapping$0[c.ordinal()]) {
                    case 1:
                    case 2:
                        if (on) {
                            return CollectionsKt.listOf(PermissionCommands.INSTANCE.grantWriteSecureSettings(this.packageName));
                        }
                        Iterable $this$any$iv = RecoveryCapability.getEntries();
                        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                            z = false;
                        } else {
                            for (Object element$iv : $this$any$iv) {
                                RecoveryCapability it = (RecoveryCapability) element$iv;
                                if (it != c && it.getWritesSecureSettings() && this.store.getConsent().getValue().isApplied(it)) {
                                }
                            }
                            z = false;
                        }
                        return z ? CollectionsKt.emptyList() : CollectionsKt.listOf(PermissionCommands.INSTANCE.revokeWriteSecureSettings(this.packageName));
                    case 3:
                        return CollectionsKt.listOf(on ? PermissionCommands.INSTANCE.whitelistAdd(this.packageName) : PermissionCommands.INSTANCE.whitelistRemove(this.packageName));
                    case 4:
                        c12651.L$0 = this;
                        c12651.Z$0 = on;
                        c12651.label = 1;
                        objExec = shell.exec(PermissionCommands.READ_ACCESSIBILITY, c12651);
                        if (objExec == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        recoveryPermissions = this;
                        break;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 1:
                boolean on2 = c12651.Z$0;
                recoveryPermissions = (RecoveryPermissions) c12651.L$0;
                ResultKt.throwOnFailure($result);
                on = on2;
                objExec = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String current = (String) objExec;
        String me = PermissionCommands.INSTANCE.accessibilityService(recoveryPermissions.packageName);
        return PermissionCommands.INSTANCE.writeAccessibility(on ? AccessibilityList.INSTANCE.with(current, me) : AccessibilityList.INSTANCE.without(current, me));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006a -> B:20:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runAll(com.mibot.core.shell.ShellCommandRunner r8, java.util.List<java.lang.String> r9, kotlin.coroutines.Continuation<? super com.mibot.core.shell.PermissionResult> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.mibot.core.shell.RecoveryPermissions.C12691
            if (r0 == 0) goto L14
            r0 = r10
            com.mibot.core.shell.RecoveryPermissions$runAll$1 r0 = (com.mibot.core.shell.RecoveryPermissions.C12691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.mibot.core.shell.RecoveryPermissions$runAll$1 r0 = new com.mibot.core.shell.RecoveryPermissions$runAll$1
            r0.<init>(r10)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L3f;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2c:
            java.lang.Object r8 = r0.L$2
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.L$1
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r3 = r0.L$0
            com.mibot.core.shell.ShellCommandRunner r3 = (com.mibot.core.shell.ShellCommandRunner) r3
            kotlin.ResultKt.throwOnFailure(r1)
            r4 = r3
            r3 = r2
            r2 = r1
            goto L6f
        L3f:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.Iterator r3 = r9.iterator()
            r9 = r3
            r3 = r8
        L48:
            boolean r8 = r9.hasNext()
            if (r8 == 0) goto Lac
            java.lang.Object r8 = r9.next()
            java.lang.String r8 = (java.lang.String) r8
            com.mibot.core.shell.PermissionCommands r4 = com.mibot.core.shell.PermissionCommands.INSTANCE
            java.lang.String r4 = r4.checked(r8)
            r0.L$0 = r3
            r0.L$1 = r9
            r0.L$2 = r8
            r5 = 1
            r0.label = r5
            java.lang.Object r4 = r3.exec(r4, r0)
            if (r4 != r2) goto L6a
            return r2
        L6a:
            r6 = r2
            r2 = r1
            r1 = r4
            r4 = r3
            r3 = r6
        L6f:
            java.lang.String r1 = (java.lang.String) r1
            com.mibot.core.shell.PermissionCommands r5 = com.mibot.core.shell.PermissionCommands.INSTANCE
            java.lang.Integer r5 = r5.exitCode(r1)
            if (r5 != 0) goto L7a
            goto L80
        L7a:
            int r5 = r5.intValue()
            if (r5 == 0) goto La8
        L80:
            com.mibot.core.shell.PermissionResult$Failed r9 = new com.mibot.core.shell.PermissionResult$Failed
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r5 = ": "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r9.<init>(r3)
            return r9
        La8:
            r1 = r2
            r2 = r3
            r3 = r4
            goto L48
        Lac:
            com.mibot.core.shell.PermissionResult$Done r8 = com.mibot.core.shell.PermissionResult.Done.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.shell.RecoveryPermissions.runAll(com.mibot.core.shell.ShellCommandRunner, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
