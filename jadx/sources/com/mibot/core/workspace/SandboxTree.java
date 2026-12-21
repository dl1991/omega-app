package com.mibot.core.workspace;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.io.Closeable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: SandboxTree.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0082@¢\u0006\u0002\u0010\fJ2\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0017\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\fJ2\u0010\u001d\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/workspace/SandboxTree;", "", "<init>", "()V", "entry", "Lkotlinx/coroutines/sync/Mutex;", "noShared", "count", "holders", "", "heldTrees", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exclusive", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "leases", "Ljava/util/LinkedHashSet;", "Lcom/mibot/core/workspace/SandboxTree$Lease;", "Lkotlin/collections/LinkedHashSet;", "lease", "onRevoke", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeLeases", WebAppShortcutRepository.SCOPE_SHARED, "Held", "Lease", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxTree {
    private int holders;
    private final Mutex entry = MutexKt.Mutex$default(false, 1, null);
    private final Mutex noShared = MutexKt.Mutex$default(false, 1, null);
    private final Mutex count = MutexKt.Mutex$default(false, 1, null);
    private final LinkedHashSet<Lease> leases = new LinkedHashSet<>();

    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$exclusive$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree", f = "SandboxTree.kt", i = {0, 0, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5}, l = {MotionEventCompat.AXIS_GENERIC_15, MotionEventCompat.AXIS_GENERIC_16, 140, 49, TarConstants.CHKSUM_OFFSET, 50}, m = "exclusive", n = {"this", "block", "this", "block", "held", "$this$withLock_u24default$iv", "this", "block", "held", "$this$withLock_u24default$iv", "this", "block", "held", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return SandboxTree.this.exclusive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$lease$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree", f = "SandboxTree.kt", i = {0, 0, 1, 1, 1, 1}, l = {63, 81}, m = "lease", n = {"this", "onRevoke", "this", "onRevoke", "lease", "holder"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    static final class C13461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13461(Continuation<? super C13461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTree.this.lease(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$shared$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree", f = "SandboxTree.kt", i = {0, 0, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5}, l = {ConfigOffloadHandler.EXIT_TIMEOUT, ConfigOffloadHandler.EXIT_USER_REJECTED, 140, 140, 126, 128, 130, 130}, m = WebAppShortcutRepository.SCOPE_SHARED, n = {"this", "block", "this", "block", "held", "$this$withLock_u24default$iv", "this", "block", "held", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "this", "block", "held", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "this"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
    static final class C13471<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13471(Continuation<? super C13471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTree.this.shared(null, this);
        }
    }

    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/workspace/SandboxTree$Held;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "trees", "", "Lcom/mibot/core/workspace/SandboxTree;", "<init>", "(Ljava/util/Set;)V", "getTrees", "()Ljava/util/Set;", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Held extends AbstractCoroutineContextElement {

        /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Set<SandboxTree> trees;

        /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$Held$Key, reason: from kotlin metadata */
        /* JADX INFO: compiled from: SandboxTree.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/workspace/SandboxTree$Held$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/mibot/core/workspace/SandboxTree$Held;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion implements CoroutineContext.Key<Held> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Held(Set<SandboxTree> trees) {
            super(INSTANCE);
            Intrinsics.checkNotNullParameter(trees, "trees");
            this.trees = trees;
        }

        public final Set<SandboxTree> getTrees() {
            return this.trees;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object heldTrees(Continuation<? super Set<SandboxTree>> continuation) {
        Held held = (Held) continuation.getContext().get(Held.INSTANCE);
        Set<SandboxTree> trees = held != null ? held.getTrees() : null;
        return trees == null ? SetsKt.emptySet() : trees;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00df  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x011b  */
    /* JADX WARN: Code duplicated, block: B:49:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x018b: MOVE (r11 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]) = (r10 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:69:0x018a */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x018a: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:69:0x018a */
    public final <T> Object exclusive(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv;
        Object owner$iv2;
        Object objHeldTrees;
        SandboxTree sandboxTree;
        Function1<? super Continuation<? super T>, ? extends Object> function2;
        Set held;
        Mutex $this$withLock_u24default$iv3;
        Object owner$iv3;
        Object objInvoke;
        Set held2;
        Function1<? super Continuation<? super T>, ? extends Object> function3;
        SandboxTree sandboxTree2;
        Object owner$iv4;
        Mutex $this$withLock_u24default$iv4;
        Mutex $this$withLock_u24default$iv5;
        Object owner$iv5;
        Object owner$iv6;
        Mutex $this$withLock_u24default$iv6;
        Object objWithContext;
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
                        anonymousClass2.L$0 = this;
                        anonymousClass2.L$1 = function1;
                        anonymousClass2.label = 1;
                        objHeldTrees = heldTrees(anonymousClass2);
                        if (objHeldTrees == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sandboxTree = this;
                        function2 = function1;
                        held = (Set) objHeldTrees;
                        if (held.contains(sandboxTree)) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.label = 2;
                            objInvoke = function2.invoke(anonymousClass2);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInvoke;
                        }
                        $this$withLock_u24default$iv3 = sandboxTree.entry;
                        owner$iv3 = null;
                        anonymousClass2.L$0 = sandboxTree;
                        anonymousClass2.L$1 = function2;
                        anonymousClass2.L$2 = held;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv3;
                        anonymousClass2.label = 3;
                        if ($this$withLock_u24default$iv3.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        try {
                            anonymousClass2.L$0 = sandboxTree;
                            anonymousClass2.L$1 = function2;
                            anonymousClass2.L$2 = held;
                            anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                            anonymousClass2.label = 4;
                            if (sandboxTree.revokeLeases(anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            held2 = held;
                            function3 = function2;
                            sandboxTree2 = sandboxTree;
                            owner$iv2 = owner$iv3;
                            owner$iv4 = null;
                            try {
                                $this$withLock_u24default$iv4 = sandboxTree2.noShared;
                                anonymousClass2.L$0 = sandboxTree2;
                                anonymousClass2.L$1 = function3;
                                anonymousClass2.L$2 = held2;
                                anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                                anonymousClass2.L$4 = $this$withLock_u24default$iv4;
                                anonymousClass2.label = 5;
                                if ($this$withLock_u24default$iv4.lock(null, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                                owner$iv5 = null;
                                owner$iv6 = owner$iv2;
                                $this$withLock_u24default$iv6 = $this$withLock_u24default$iv2;
                                try {
                                    Held held3 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                                    try {
                                        SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$1 = new SandboxTree$exclusive$2$1$1(function3, null);
                                        anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                                        anonymousClass2.L$1 = $this$withLock_u24default$iv5;
                                        anonymousClass2.L$2 = null;
                                        anonymousClass2.L$3 = null;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 6;
                                        objWithContext = BuildersKt.withContext(held3, sandboxTree$exclusive$2$1$1, anonymousClass2);
                                        if (objWithContext == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $this$withLock_u24default$iv5.unlock(owner$iv5);
                                        $this$withLock_u24default$iv6.unlock(owner$iv6);
                                        return objWithContext;
                                    } catch (Throwable th) {
                                        th = th;
                                        $this$withLock_u24default$iv5.unlock(owner$iv5);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                $this$withLock_u24default$iv2.unlock(owner$iv2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            owner$iv2 = owner$iv3;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                        break;
                    case 1:
                        Function1<? super Continuation<? super T>, ? extends Object> function4 = (Function1) anonymousClass2.L$1;
                        SandboxTree sandboxTree3 = (SandboxTree) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        objHeldTrees = $result;
                        function2 = function4;
                        sandboxTree = sandboxTree3;
                        held = (Set) objHeldTrees;
                        if (held.contains(sandboxTree)) {
                            anonymousClass2.L$0 = null;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.label = 2;
                            objInvoke = function2.invoke(anonymousClass2);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInvoke;
                        }
                        $this$withLock_u24default$iv3 = sandboxTree.entry;
                        owner$iv3 = null;
                        anonymousClass2.L$0 = sandboxTree;
                        anonymousClass2.L$1 = function2;
                        anonymousClass2.L$2 = held;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv3;
                        anonymousClass2.label = 3;
                        if ($this$withLock_u24default$iv3.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        anonymousClass2.L$0 = sandboxTree;
                        anonymousClass2.L$1 = function2;
                        anonymousClass2.L$2 = held;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                        anonymousClass2.label = 4;
                        if (sandboxTree.revokeLeases(anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        held2 = held;
                        function3 = function2;
                        sandboxTree2 = sandboxTree;
                        owner$iv2 = owner$iv3;
                        owner$iv4 = null;
                        $this$withLock_u24default$iv4 = sandboxTree2.noShared;
                        anonymousClass2.L$0 = sandboxTree2;
                        anonymousClass2.L$1 = function3;
                        anonymousClass2.L$2 = held2;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                        anonymousClass2.L$4 = $this$withLock_u24default$iv4;
                        anonymousClass2.label = 5;
                        if ($this$withLock_u24default$iv4.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                        owner$iv5 = null;
                        owner$iv6 = owner$iv2;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv2;
                        Held held4 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$2 = new SandboxTree$exclusive$2$1$1(function3, null);
                        anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                        anonymousClass2.L$1 = $this$withLock_u24default$iv5;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.label = 6;
                        objWithContext = BuildersKt.withContext(held4, sandboxTree$exclusive$2$1$2, anonymousClass2);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5.unlock(owner$iv5);
                        $this$withLock_u24default$iv6.unlock(owner$iv6);
                        return objWithContext;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    case 3:
                        owner$iv3 = null;
                        Mutex $this$withLock_u24default$iv7 = (Mutex) anonymousClass2.L$3;
                        held = (Set) anonymousClass2.L$2;
                        function2 = (Function1) anonymousClass2.L$1;
                        sandboxTree = (SandboxTree) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                        anonymousClass2.L$0 = sandboxTree;
                        anonymousClass2.L$1 = function2;
                        anonymousClass2.L$2 = held;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                        anonymousClass2.label = 4;
                        if (sandboxTree.revokeLeases(anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        held2 = held;
                        function3 = function2;
                        sandboxTree2 = sandboxTree;
                        owner$iv2 = owner$iv3;
                        owner$iv4 = null;
                        $this$withLock_u24default$iv4 = sandboxTree2.noShared;
                        anonymousClass2.L$0 = sandboxTree2;
                        anonymousClass2.L$1 = function3;
                        anonymousClass2.L$2 = held2;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                        anonymousClass2.L$4 = $this$withLock_u24default$iv4;
                        anonymousClass2.label = 5;
                        if ($this$withLock_u24default$iv4.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                        owner$iv5 = null;
                        owner$iv6 = owner$iv2;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv2;
                        Held held5 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$3 = new SandboxTree$exclusive$2$1$1(function3, null);
                        anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                        anonymousClass2.L$1 = $this$withLock_u24default$iv5;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.label = 6;
                        objWithContext = BuildersKt.withContext(held5, sandboxTree$exclusive$2$1$3, anonymousClass2);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5.unlock(owner$iv5);
                        $this$withLock_u24default$iv6.unlock(owner$iv6);
                        return objWithContext;
                    case 4:
                        owner$iv4 = null;
                        owner$iv2 = null;
                        $this$withLock_u24default$iv2 = (Mutex) anonymousClass2.L$3;
                        Set held6 = (Set) anonymousClass2.L$2;
                        Function1<? super Continuation<? super T>, ? extends Object> function5 = (Function1) anonymousClass2.L$1;
                        SandboxTree sandboxTree4 = (SandboxTree) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        held2 = held6;
                        function3 = function5;
                        sandboxTree2 = sandboxTree4;
                        $this$withLock_u24default$iv4 = sandboxTree2.noShared;
                        anonymousClass2.L$0 = sandboxTree2;
                        anonymousClass2.L$1 = function3;
                        anonymousClass2.L$2 = held2;
                        anonymousClass2.L$3 = $this$withLock_u24default$iv2;
                        anonymousClass2.L$4 = $this$withLock_u24default$iv4;
                        anonymousClass2.label = 5;
                        if ($this$withLock_u24default$iv4.lock(null, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                        owner$iv5 = null;
                        owner$iv6 = owner$iv2;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv2;
                        Held held7 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$4 = new SandboxTree$exclusive$2$1$1(function3, null);
                        anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                        anonymousClass2.L$1 = $this$withLock_u24default$iv5;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.label = 6;
                        objWithContext = BuildersKt.withContext(held7, sandboxTree$exclusive$2$1$4, anonymousClass2);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5.unlock(owner$iv5);
                        $this$withLock_u24default$iv6.unlock(owner$iv6);
                        return objWithContext;
                    case 5:
                        Mutex $this$withLock_u24default$iv8 = (Mutex) anonymousClass2.L$4;
                        Mutex $this$withLock_u24default$iv9 = (Mutex) anonymousClass2.L$3;
                        held2 = (Set) anonymousClass2.L$2;
                        function3 = (Function1) anonymousClass2.L$1;
                        sandboxTree2 = (SandboxTree) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        owner$iv5 = null;
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv8;
                        owner$iv6 = null;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv9;
                        Held held8 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        SandboxTree$exclusive$2$1$1 sandboxTree$exclusive$2$1$5 = new SandboxTree$exclusive$2$1$1(function3, null);
                        anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                        anonymousClass2.L$1 = $this$withLock_u24default$iv5;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.L$4 = null;
                        anonymousClass2.label = 6;
                        objWithContext = BuildersKt.withContext(held8, sandboxTree$exclusive$2$1$5, anonymousClass2);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv5.unlock(owner$iv5);
                        $this$withLock_u24default$iv6.unlock(owner$iv6);
                        return objWithContext;
                    case 6:
                        owner$iv5 = null;
                        $this$withLock_u24default$iv5 = (Mutex) anonymousClass2.L$1;
                        owner$iv6 = null;
                        $this$withLock_u24default$iv6 = (Mutex) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objWithContext = $result;
                            $this$withLock_u24default$iv5.unlock(owner$iv5);
                            $this$withLock_u24default$iv6.unlock(owner$iv6);
                            return objWithContext;
                        } catch (Throwable th5) {
                            th = th5;
                            $this$withLock_u24default$iv5.unlock(owner$iv5);
                            throw th;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th6) {
                th = th6;
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                owner$iv2 = owner$iv;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ca -> B:51:0x00cc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object lease(kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.coroutines.Continuation<? super com.mibot.core.workspace.SandboxTree.Lease> r20) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.workspace.SandboxTree.lease(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object revokeLeases(Continuation<? super Unit> continuation) {
        List all;
        Object objWithContext;
        synchronized (this.leases) {
            all = CollectionsKt.toList(this.leases);
        }
        return (!all.isEmpty() && (objWithContext = BuildersKt.withContext(Dispatchers.getIO().plus(NonCancellable.INSTANCE), new AnonymousClass2(all, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$revokeLeases$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree$revokeLeases$2", f = "SandboxTree.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Lease> $all;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<Lease> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$all = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$all, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    for (Lease l : this.$all) {
                        l.revoke$core();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0012J\r\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/workspace/SandboxTree$Lease;", "Ljava/io/Closeable;", "onRevoke", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "released", "Lkotlinx/coroutines/CompletableDeferred;", "getReleased$core", "()Lkotlinx/coroutines/CompletableDeferred;", "held", "", "value", "revoked", "getRevoked", "()Z", "markHeld", "markHeld$core", "revoke", "revoke$core", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Lease implements Closeable {
        private boolean held;
        private final Function0<Unit> onRevoke;
        private final CompletableDeferred<Unit> released;
        private volatile boolean revoked;

        public Lease(Function0<Unit> onRevoke) {
            Intrinsics.checkNotNullParameter(onRevoke, "onRevoke");
            this.onRevoke = onRevoke;
            this.released = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        }

        public final CompletableDeferred<Unit> getReleased$core() {
            return this.released;
        }

        public final boolean getRevoked() {
            return this.revoked;
        }

        public final boolean markHeld$core() {
            boolean z;
            synchronized (this) {
                if (this.revoked) {
                    this.released.complete(Unit.INSTANCE);
                    z = false;
                } else {
                    z = true;
                    this.held = true;
                }
            }
            return z;
        }

        public final void revoke$core() {
            synchronized (this) {
                if (!this.revoked && !this.released.isCompleted()) {
                    this.revoked = true;
                    boolean wasHeld = this.held;
                    if (wasHeld) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Lease $this$revoke_u24lambda_u242 = this;
                            $this$revoke_u24lambda_u242.onRevoke.invoke();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    this.released.complete(Unit.INSTANCE);
                }
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.released.complete(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:20:0x006c, B:59:0x016a, B:52:0x0147, B:54:0x014f), top: B:84:0x0029, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final <T> Object shared(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C13471 c13471;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv;
        Object objHeldTrees;
        SandboxTree sandboxTree;
        Function1<? super Continuation<? super T>, ? extends Object> function2;
        Set held;
        Mutex $this$withLock_u24default$iv2;
        Object $this$withLock_u24default$iv3;
        int $i$f$withLock;
        Object objInvoke;
        Mutex $this$withLock_u24default$iv4;
        Set held2;
        SandboxTree sandboxTree2;
        Mutex $this$withLock_u24default$iv5;
        Mutex $this$withLock_u24default$iv6;
        Object owner$iv2;
        Function1<? super Continuation<? super T>, ? extends Object> function3;
        Object owner$iv3;
        int i;
        Mutex mutex;
        SandboxTree sandboxTree3;
        Object objWithContext;
        NonCancellable nonCancellable;
        AnonymousClass4 anonymousClass4;
        NonCancellable nonCancellable2;
        AnonymousClass4 anonymousClass5;
        if (continuation instanceof C13471) {
            c13471 = (C13471) continuation;
            if ((c13471.label & Integer.MIN_VALUE) != 0) {
                c13471.label -= Integer.MIN_VALUE;
            } else {
                c13471 = new C13471(continuation);
            }
        } else {
            c13471 = new C13471(continuation);
        }
        C13471 c13472 = c13471;
        Object $result = c13472.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int $i$f$withLock2 = 1;
        try {
            try {
                switch (c13472.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        c13472.L$0 = this;
                        c13472.L$1 = function1;
                        c13472.label = 1;
                        objHeldTrees = heldTrees(c13472);
                        if (objHeldTrees == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sandboxTree = this;
                        function2 = function1;
                        held = (Set) objHeldTrees;
                        if (held.contains(sandboxTree)) {
                            c13472.L$0 = null;
                            c13472.L$1 = null;
                            c13472.label = 2;
                            objInvoke = function2.invoke(c13472);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInvoke;
                        }
                        $this$withLock_u24default$iv2 = sandboxTree.entry;
                        c13472.L$0 = sandboxTree;
                        c13472.L$1 = function2;
                        c13472.L$2 = held;
                        c13472.L$3 = $this$withLock_u24default$iv2;
                        c13472.label = 3;
                        if ($this$withLock_u24default$iv2.lock(null, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = null;
                        $i$f$withLock = 0;
                        try {
                            $this$withLock_u24default$iv4 = sandboxTree.count;
                            c13472.L$0 = sandboxTree;
                            c13472.L$1 = function2;
                            c13472.L$2 = held;
                            c13472.L$3 = $this$withLock_u24default$iv;
                            c13472.L$4 = $this$withLock_u24default$iv4;
                            c13472.label = 4;
                            if ($this$withLock_u24default$iv4.lock(null, c13472) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $i$f$withLock2 = $i$f$withLock;
                            held2 = held;
                            sandboxTree2 = sandboxTree;
                            $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                            $this$withLock_u24default$iv6 = $this$withLock_u24default$iv;
                            owner$iv2 = $this$withLock_u24default$iv3;
                            function3 = function2;
                            owner$iv3 = null;
                            i = sandboxTree2.holders;
                            sandboxTree2.holders = i + 1;
                            if (i == 0) {
                                mutex = sandboxTree2.noShared;
                                c13472.L$0 = sandboxTree2;
                                c13472.L$1 = function3;
                                c13472.L$2 = held2;
                                c13472.L$3 = $this$withLock_u24default$iv6;
                                c13472.L$4 = $this$withLock_u24default$iv5;
                                c13472.label = 5;
                                if (Mutex.DefaultImpls.lock$default(mutex, null, c13472, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            $this$withLock_u24default$iv5.unlock(owner$iv3);
                            Unit unit2 = Unit.INSTANCE;
                            $this$withLock_u24default$iv6.unlock(owner$iv2);
                            try {
                                Held held3 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                                AnonymousClass3 anonymousClass3 = new AnonymousClass3(function3, null);
                                c13472.L$0 = sandboxTree2;
                                c13472.L$1 = null;
                                c13472.L$2 = null;
                                c13472.L$3 = null;
                                c13472.L$4 = null;
                                c13472.label = 6;
                                objWithContext = BuildersKt.withContext(held3, anonymousClass3, c13472);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                sandboxTree3 = sandboxTree2;
                                nonCancellable2 = NonCancellable.INSTANCE;
                                anonymousClass5 = sandboxTree3.new AnonymousClass4(null);
                                c13472.L$0 = objWithContext;
                                c13472.label = 7;
                                if (BuildersKt.withContext(nonCancellable2, anonymousClass5, c13472) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objWithContext;
                            } catch (Throwable th) {
                                th = th;
                                sandboxTree3 = sandboxTree2;
                                nonCancellable = NonCancellable.INSTANCE;
                                anonymousClass4 = sandboxTree3.new AnonymousClass4(null);
                                c13472.L$0 = th;
                                c13472.L$1 = null;
                                c13472.L$2 = null;
                                c13472.L$3 = null;
                                c13472.L$4 = null;
                                c13472.label = 8;
                                if (BuildersKt.withContext(nonCancellable, anonymousClass4, c13472) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            owner$iv = $this$withLock_u24default$iv3;
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            throw th;
                        }
                    case 1:
                        Function1<? super Continuation<? super T>, ? extends Object> function4 = (Function1) c13472.L$1;
                        SandboxTree sandboxTree4 = (SandboxTree) c13472.L$0;
                        ResultKt.throwOnFailure($result);
                        function2 = function4;
                        objHeldTrees = $result;
                        sandboxTree = sandboxTree4;
                        held = (Set) objHeldTrees;
                        if (held.contains(sandboxTree)) {
                            c13472.L$0 = null;
                            c13472.L$1 = null;
                            c13472.label = 2;
                            objInvoke = function2.invoke(c13472);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objInvoke;
                        }
                        $this$withLock_u24default$iv2 = sandboxTree.entry;
                        c13472.L$0 = sandboxTree;
                        c13472.L$1 = function2;
                        c13472.L$2 = held;
                        c13472.L$3 = $this$withLock_u24default$iv2;
                        c13472.label = 3;
                        if ($this$withLock_u24default$iv2.lock(null, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = null;
                        $i$f$withLock = 0;
                        $this$withLock_u24default$iv4 = sandboxTree.count;
                        c13472.L$0 = sandboxTree;
                        c13472.L$1 = function2;
                        c13472.L$2 = held;
                        c13472.L$3 = $this$withLock_u24default$iv;
                        c13472.L$4 = $this$withLock_u24default$iv4;
                        c13472.label = 4;
                        if ($this$withLock_u24default$iv4.lock(null, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $i$f$withLock2 = $i$f$withLock;
                        held2 = held;
                        sandboxTree2 = sandboxTree;
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv;
                        owner$iv2 = $this$withLock_u24default$iv3;
                        function3 = function2;
                        owner$iv3 = null;
                        i = sandboxTree2.holders;
                        sandboxTree2.holders = i + 1;
                        if (i == 0) {
                            mutex = sandboxTree2.noShared;
                            c13472.L$0 = sandboxTree2;
                            c13472.L$1 = function3;
                            c13472.L$2 = held2;
                            c13472.L$3 = $this$withLock_u24default$iv6;
                            c13472.L$4 = $this$withLock_u24default$iv5;
                            c13472.label = 5;
                            if (Mutex.DefaultImpls.lock$default(mutex, null, c13472, 1, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv5.unlock(owner$iv3);
                        Unit unit4 = Unit.INSTANCE;
                        $this$withLock_u24default$iv6.unlock(owner$iv2);
                        Held held4 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        AnonymousClass3 anonymousClass6 = new AnonymousClass3(function3, null);
                        c13472.L$0 = sandboxTree2;
                        c13472.L$1 = null;
                        c13472.L$2 = null;
                        c13472.L$3 = null;
                        c13472.L$4 = null;
                        c13472.label = 6;
                        objWithContext = BuildersKt.withContext(held4, anonymousClass6, c13472);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sandboxTree3 = sandboxTree2;
                        nonCancellable2 = NonCancellable.INSTANCE;
                        anonymousClass5 = sandboxTree3.new AnonymousClass4(null);
                        c13472.L$0 = objWithContext;
                        c13472.label = 7;
                        if (BuildersKt.withContext(nonCancellable2, anonymousClass5, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWithContext;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    case 3:
                        Mutex $this$withLock_u24default$iv7 = (Mutex) c13472.L$3;
                        held = (Set) c13472.L$2;
                        function2 = (Function1) c13472.L$1;
                        sandboxTree = (SandboxTree) c13472.L$0;
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv7;
                        $this$withLock_u24default$iv3 = null;
                        $i$f$withLock = 0;
                        $this$withLock_u24default$iv4 = sandboxTree.count;
                        c13472.L$0 = sandboxTree;
                        c13472.L$1 = function2;
                        c13472.L$2 = held;
                        c13472.L$3 = $this$withLock_u24default$iv;
                        c13472.L$4 = $this$withLock_u24default$iv4;
                        c13472.label = 4;
                        if ($this$withLock_u24default$iv4.lock(null, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $i$f$withLock2 = $i$f$withLock;
                        held2 = held;
                        sandboxTree2 = sandboxTree;
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv;
                        owner$iv2 = $this$withLock_u24default$iv3;
                        function3 = function2;
                        owner$iv3 = null;
                        i = sandboxTree2.holders;
                        sandboxTree2.holders = i + 1;
                        if (i == 0) {
                            mutex = sandboxTree2.noShared;
                            c13472.L$0 = sandboxTree2;
                            c13472.L$1 = function3;
                            c13472.L$2 = held2;
                            c13472.L$3 = $this$withLock_u24default$iv6;
                            c13472.L$4 = $this$withLock_u24default$iv5;
                            c13472.label = 5;
                            if (Mutex.DefaultImpls.lock$default(mutex, null, c13472, 1, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        Unit unit5 = Unit.INSTANCE;
                        $this$withLock_u24default$iv5.unlock(owner$iv3);
                        Unit unit6 = Unit.INSTANCE;
                        $this$withLock_u24default$iv6.unlock(owner$iv2);
                        Held held5 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        AnonymousClass3 anonymousClass7 = new AnonymousClass3(function3, null);
                        c13472.L$0 = sandboxTree2;
                        c13472.L$1 = null;
                        c13472.L$2 = null;
                        c13472.L$3 = null;
                        c13472.L$4 = null;
                        c13472.label = 6;
                        objWithContext = BuildersKt.withContext(held5, anonymousClass7, c13472);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sandboxTree3 = sandboxTree2;
                        nonCancellable2 = NonCancellable.INSTANCE;
                        anonymousClass5 = sandboxTree3.new AnonymousClass4(null);
                        c13472.L$0 = objWithContext;
                        c13472.label = 7;
                        if (BuildersKt.withContext(nonCancellable2, anonymousClass5, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWithContext;
                    case 4:
                        Mutex $this$withLock_u24default$iv8 = (Mutex) c13472.L$4;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) c13472.L$3;
                        Set held6 = (Set) c13472.L$2;
                        Function1<? super Continuation<? super T>, ? extends Object> function5 = (Function1) c13472.L$1;
                        SandboxTree sandboxTree5 = (SandboxTree) c13472.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            $i$f$withLock2 = 0;
                            sandboxTree2 = sandboxTree5;
                            function3 = function5;
                            held2 = held6;
                            $this$withLock_u24default$iv6 = $this$withLock_u24default$iv;
                            owner$iv2 = null;
                            $this$withLock_u24default$iv5 = $this$withLock_u24default$iv8;
                            owner$iv3 = null;
                            i = sandboxTree2.holders;
                            sandboxTree2.holders = i + 1;
                            if (i == 0) {
                                mutex = sandboxTree2.noShared;
                                c13472.L$0 = sandboxTree2;
                                c13472.L$1 = function3;
                                c13472.L$2 = held2;
                                c13472.L$3 = $this$withLock_u24default$iv6;
                                c13472.L$4 = $this$withLock_u24default$iv5;
                                c13472.label = 5;
                                if (Mutex.DefaultImpls.lock$default(mutex, null, c13472, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            Unit unit7 = Unit.INSTANCE;
                            $this$withLock_u24default$iv5.unlock(owner$iv3);
                            Unit unit8 = Unit.INSTANCE;
                            $this$withLock_u24default$iv6.unlock(owner$iv2);
                            Held held7 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                            AnonymousClass3 anonymousClass8 = new AnonymousClass3(function3, null);
                            c13472.L$0 = sandboxTree2;
                            c13472.L$1 = null;
                            c13472.L$2 = null;
                            c13472.L$3 = null;
                            c13472.L$4 = null;
                            c13472.label = 6;
                            objWithContext = BuildersKt.withContext(held7, anonymousClass8, c13472);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            sandboxTree3 = sandboxTree2;
                            nonCancellable2 = NonCancellable.INSTANCE;
                            anonymousClass5 = sandboxTree3.new AnonymousClass4(null);
                            c13472.L$0 = objWithContext;
                            c13472.label = 7;
                            if (BuildersKt.withContext(nonCancellable2, anonymousClass5, c13472) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objWithContext;
                        } catch (Throwable th3) {
                            th = th3;
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            throw th;
                        }
                    case 5:
                        $i$f$withLock2 = 0;
                        owner$iv3 = null;
                        $this$withLock_u24default$iv5 = (Mutex) c13472.L$4;
                        owner$iv2 = null;
                        $this$withLock_u24default$iv6 = (Mutex) c13472.L$3;
                        held2 = (Set) c13472.L$2;
                        function3 = (Function1) c13472.L$1;
                        sandboxTree2 = (SandboxTree) c13472.L$0;
                        ResultKt.throwOnFailure($result);
                        Unit unit9 = Unit.INSTANCE;
                        $this$withLock_u24default$iv5.unlock(owner$iv3);
                        Unit unit10 = Unit.INSTANCE;
                        $this$withLock_u24default$iv6.unlock(owner$iv2);
                        Held held8 = new Held(SetsKt.plus((Set<? extends SandboxTree>) held2, sandboxTree2));
                        AnonymousClass3 anonymousClass9 = new AnonymousClass3(function3, null);
                        c13472.L$0 = sandboxTree2;
                        c13472.L$1 = null;
                        c13472.L$2 = null;
                        c13472.L$3 = null;
                        c13472.L$4 = null;
                        c13472.label = 6;
                        objWithContext = BuildersKt.withContext(held8, anonymousClass9, c13472);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sandboxTree3 = sandboxTree2;
                        nonCancellable2 = NonCancellable.INSTANCE;
                        anonymousClass5 = sandboxTree3.new AnonymousClass4(null);
                        c13472.L$0 = objWithContext;
                        c13472.label = 7;
                        if (BuildersKt.withContext(nonCancellable2, anonymousClass5, c13472) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWithContext;
                    case 6:
                        sandboxTree3 = (SandboxTree) c13472.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objWithContext = $result;
                            nonCancellable2 = NonCancellable.INSTANCE;
                            anonymousClass5 = sandboxTree3.new AnonymousClass4(null);
                            c13472.L$0 = objWithContext;
                            c13472.label = 7;
                            if (BuildersKt.withContext(nonCancellable2, anonymousClass5, c13472) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objWithContext;
                        } catch (Throwable th4) {
                            th = th4;
                            nonCancellable = NonCancellable.INSTANCE;
                            anonymousClass4 = sandboxTree3.new AnonymousClass4(null);
                            c13472.L$0 = th;
                            c13472.L$1 = null;
                            c13472.L$2 = null;
                            c13472.L$3 = null;
                            c13472.L$4 = null;
                            c13472.label = 8;
                            if (BuildersKt.withContext(nonCancellable, anonymousClass4, c13472) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    case 7:
                        Object obj = c13472.L$0;
                        ResultKt.throwOnFailure($result);
                        return obj;
                    case 8:
                        Throwable th5 = (Throwable) c13472.L$0;
                        ResultKt.throwOnFailure($result);
                        throw th5;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th6) {
                $this$withLock_u24default$iv5.unlock(owner$iv3);
                throw th6;
            }
        } catch (Throwable th7) {
            th = th7;
            owner$iv = owner$iv2;
            $this$withLock_u24default$iv = $this$withLock_u24default$iv6;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$shared$3, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree$shared$3", f = "SandboxTree.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super T>, Object> function1 = this.$block;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.workspace.SandboxTree$shared$4, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTree.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.workspace.SandboxTree$shared$4", f = "SandboxTree.kt", i = {0}, l = {140}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SandboxTree.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            SandboxTree sandboxTree;
            Object owner$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = SandboxTree.this.count;
                    sandboxTree = SandboxTree.this;
                    owner$iv = null;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = sandboxTree;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    sandboxTree = (SandboxTree) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                sandboxTree.holders--;
                if (sandboxTree.holders == 0) {
                    Mutex.DefaultImpls.unlock$default(sandboxTree.noShared, null, 1, null);
                }
                Unit unit = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(owner$iv);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        }
    }
}
