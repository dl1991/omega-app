package com.mibot.core.device;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.sandbox.HandlerStub;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0011\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0082@¢\u0006\u0002\u0010\u000fJ$\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u0017H\u0082@¢\u0006\u0002\u0010\u0019JD\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mibot/core/device/DeviceAccess;", "", "port", "Lcom/mibot/core/device/DeviceAccessPort;", "store", "Lcom/mibot/core/device/DeviceAccessStore;", "pollMs", "", "waitMs", "<init>", "(Lcom/mibot/core/device/DeviceAccessPort;Lcom/mibot/core/device/DeviceAccessStore;JJ)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "state", "Lcom/mibot/core/device/DeviceAccessResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wake", "unlock", "prepare", "read", "Lcom/mibot/core/device/DeviceState;", "await", "done", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", NotificationCompat.CATEGORY_STATUS, "", "s", "storedKind", "Lcom/mibot/core/device/CredentialKind;", "detectedKind", "keyguardDiagnostics", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceAccess {
    private final Mutex mutex;
    private final long pollMs;
    private final DeviceAccessPort port;
    private final DeviceAccessStore store;
    private final long waitMs;

    /* JADX INFO: renamed from: com.mibot.core.device.DeviceAccess$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {149, 150, 150}, m = "await", n = {"this", "done", "waited", "this", "done", "waited", "this", "done", "waited"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return DeviceAccess.this.await(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.device.DeviceAccess$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {1}, l = {139, 140}, m = "prepare", n = {"this"}, s = {"L$0"})
    static final class C12191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12191(Continuation<? super C12191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.device.DeviceAccess$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {}, l = {146}, m = "read", n = {}, s = {})
    static final class C12201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12201(Continuation<? super C12201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.read(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.device.DeviceAccess$state$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0}, l = {64}, m = "state", n = {"this"}, s = {"L$0"})
    static final class C12211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12211(Continuation<? super C12211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.state(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.device.DeviceAccess$unlock$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 5, 5, 5, 6, 6, 6, 7, 8, 8, 8, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 15, 16, 17, 18, 19, 19, 19, 19, 20, 20, 20, 21, 21, 21, 21}, l = {164, 78, 79, 82, 82, 83, 87, 87, 88, 99, 103, 107, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 112, 116, 117, 123, ConfigOffloadHandler.EXIT_TIMEOUT, 126, 127, 128, 132}, m = "unlock", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "revealed", "waited", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "revealed", "waited", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "targetReady", "revealed", "waited", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "targetReady", "revealed", "waited", "this", "$this$withLock_u24default$iv", "it", "this", "$this$withLock_u24default$iv", "it", "current", "this", "$this$withLock_u24default$iv", "it", "detected", "current", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it", "this", "$this$withLock_u24default$iv", "it", "this", "$this$withLock_u24default$iv", MainScreenWatch.KEY_NOW, "it"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$4", "Z$0", "I$0", "J$0", "L$0", "L$1", "L$2", "L$4", "Z$0", "I$0", "J$0", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$4", "L$0", "L$1", "L$3", "L$4", "L$5", "L$0", "L$0", "L$0", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$3", "L$0", "L$1", "L$2", "L$4"})
    static final class C12221 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12221(Continuation<? super C12221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.unlock(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.device.DeviceAccess$wake$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.device.DeviceAccess", f = "DeviceAccess.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 5, 5}, l = {164, HandlerStub.EXIT_UNAVAILABLE, 70, 72, 72, 73}, m = "wake", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1"})
    static final class C12231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12231(Continuation<? super C12231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceAccess.this.wake(this);
        }
    }

    public DeviceAccess(DeviceAccessPort port, DeviceAccessStore store, long pollMs, long waitMs) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(store, "store");
        this.port = port;
        this.store = store;
        this.pollMs = pollMs;
        this.waitMs = waitMs;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DeviceAccess(DeviceAccessPort deviceAccessPort, DeviceAccessStore deviceAccessStore, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j3;
        long j4;
        if ((i & 4) == 0) {
            j3 = j;
        } else {
            j3 = 150;
        }
        if ((i & 8) == 0) {
            j4 = j2;
        } else {
            j4 = 5000;
        }
        this(deviceAccessPort, deviceAccessStore, j3, j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object state(Continuation<? super DeviceAccessResult> continuation) {
        C12211 c12211;
        Object obj;
        DeviceAccess deviceAccess;
        if (continuation instanceof C12211) {
            c12211 = (C12211) continuation;
            if ((c12211.label & Integer.MIN_VALUE) != 0) {
                c12211.label -= Integer.MIN_VALUE;
            } else {
                c12211 = new C12211(continuation);
            }
        } else {
            c12211 = new C12211(continuation);
        }
        Object $result = c12211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c12211.L$0 = this;
                c12211.label = 1;
                obj = read(c12211);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deviceAccess = this;
                break;
                break;
            case 1:
                DeviceAccess deviceAccess2 = (DeviceAccess) c12211.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                deviceAccess = deviceAccess2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DeviceState s = (DeviceState) obj;
        return result$default(deviceAccess, s == null ? "device_unavailable" : "state", s, null, null, null, 28, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x010b A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0111 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x013d A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x014d  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e A[Catch: all -> 0x0095, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0095, blocks: (B:21:0x006d, B:57:0x0135, B:59:0x013d, B:67:0x016e, B:24:0x007e, B:48:0x00f2, B:50:0x00f7, B:51:0x010b, B:53:0x0111, B:54:0x0124, B:27:0x0090, B:41:0x00db, B:44:0x00e3), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0181  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c A[Catch: all -> 0x005f, TryCatch #2 {all -> 0x005f, blocks: (B:13:0x0041, B:71:0x0185, B:73:0x018c, B:79:0x0198, B:16:0x0056, B:37:0x00c6), top: B:85:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0097: MOVE (r9 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]) = (r10 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:30:0x0096 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0096: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:30:0x0096 */
    public final Object wake(Continuation<? super DeviceAccessResult> continuation) throws Throwable {
        C12231 c12231;
        Mutex owner$iv;
        Mutex owner$iv2;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        DeviceAccess deviceAccess;
        Mutex owner$iv3;
        Mutex $this$withLock_u24default$iv3;
        Object objPrepare;
        Mutex $this$withLock_u24default$iv4;
        Object owner$iv4;
        DeviceAccess deviceAccess2;
        Mutex $this$withLock_u24default$iv5;
        DeviceAccessResult deviceAccessResult;
        Object obj;
        DeviceAccess deviceAccess3;
        DeviceAccessResult deviceAccessResultResult$default;
        DeviceState before;
        DeviceAccess deviceAccess4;
        Object objWake;
        Object objAwait;
        Mutex owner$iv5;
        Mutex $this$withLock_u24default$iv6;
        DeviceAccess deviceAccess5;
        Object obj2;
        Mutex owner$iv6;
        Mutex $this$withLock_u24default$iv7;
        String str;
        DeviceAccess deviceAccess6;
        DeviceState after;
        if (continuation instanceof C12231) {
            c12231 = (C12231) continuation;
            if ((c12231.label & Integer.MIN_VALUE) != 0) {
                c12231.label -= Integer.MIN_VALUE;
            } else {
                c12231 = new C12231(continuation);
            }
        } else {
            c12231 = new C12231(continuation);
        }
        C12231 c12232 = c12231;
        Object $result = c12232.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        try {
            try {
                switch (c12232.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        deviceAccess = this;
                        Mutex $this$withLock_u24default$iv8 = deviceAccess.mutex;
                        owner$iv3 = null;
                        c12232.L$0 = deviceAccess;
                        c12232.L$1 = $this$withLock_u24default$iv8;
                        c12232.label = 1;
                        if ($this$withLock_u24default$iv8.lock(null, c12232) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv8;
                        c12232.L$0 = deviceAccess;
                        c12232.L$1 = $this$withLock_u24default$iv3;
                        c12232.label = 2;
                        objPrepare = deviceAccess.prepare(c12232);
                        if (objPrepare == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Mutex mutex = $this$withLock_u24default$iv3;
                        $this$withLock_u24default$iv4 = owner$iv3;
                        owner$iv4 = null;
                        deviceAccess2 = deviceAccess;
                        $this$withLock_u24default$iv5 = mutex;
                        deviceAccessResult = (DeviceAccessResult) objPrepare;
                        if (deviceAccessResult != null) {
                            deviceAccessResultResult$default = deviceAccessResult;
                        } else {
                            c12232.L$0 = deviceAccess2;
                            c12232.L$1 = $this$withLock_u24default$iv5;
                            c12232.label = 3;
                            obj = deviceAccess2.read(c12232);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            deviceAccess3 = deviceAccess2;
                            before = (DeviceState) obj;
                            if (before == null) {
                                deviceAccessResultResult$default = result$default(deviceAccess3, "device_unavailable", null, null, null, null, 30, null);
                            } else if (before.getInteractive()) {
                                deviceAccessResultResult$default = result$default(deviceAccess3, "awake", before, null, null, null, 28, null);
                            } else {
                                deviceAccess4 = deviceAccess3;
                                DeviceAccessPort deviceAccessPort = deviceAccess4.port;
                                c12232.L$0 = deviceAccess4;
                                c12232.L$1 = $this$withLock_u24default$iv5;
                                c12232.label = 4;
                                objWake = deviceAccessPort.wake(c12232);
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (((Boolean) objWake).booleanValue()) {
                                    Function1<? super DeviceState, Boolean> function1 = new Function1() { // from class: com.mibot.core.device.DeviceAccess$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            return Boolean.valueOf(DeviceAccess.wake$lambda$2$lambda$1((DeviceState) obj3));
                                        }
                                    };
                                    c12232.L$0 = deviceAccess4;
                                    c12232.L$1 = $this$withLock_u24default$iv5;
                                    c12232.label = 6;
                                    objAwait = deviceAccess4.await(function1, c12232);
                                    if (objAwait == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    owner$iv5 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                    deviceAccess5 = deviceAccess4;
                                    after = (DeviceState) objAwait;
                                    if (after != null || !after.getInteractive()) {
                                        z = false;
                                    }
                                    deviceAccessResultResult$default = result$default(deviceAccess5, z ? "awake" : "wake_failed", after, null, null, null, 28, null);
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv6;
                                    $this$withLock_u24default$iv4 = owner$iv5;
                                } else {
                                    c12232.L$0 = $this$withLock_u24default$iv5;
                                    c12232.L$1 = "wake_failed";
                                    c12232.L$2 = deviceAccess4;
                                    c12232.label = 5;
                                    obj2 = deviceAccess4.read(c12232);
                                    if (obj2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    owner$iv6 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv5;
                                    str = "wake_failed";
                                    deviceAccess6 = deviceAccess4;
                                    try {
                                        Object owner$iv7 = obj2;
                                        deviceAccessResultResult$default = result$default(deviceAccess6, str, (DeviceState) owner$iv7, null, null, null, 28, null);
                                        $this$withLock_u24default$iv4 = owner$iv6;
                                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                                    } catch (Throwable th) {
                                        th = th;
                                        owner$iv2 = owner$iv6;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                                        throw th;
                                    }
                                }
                            }
                        }
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    case 1:
                        owner$iv3 = null;
                        $this$withLock_u24default$iv3 = (Mutex) c12232.L$1;
                        deviceAccess = (DeviceAccess) c12232.L$0;
                        ResultKt.throwOnFailure($result);
                        c12232.L$0 = deviceAccess;
                        c12232.L$1 = $this$withLock_u24default$iv3;
                        c12232.label = 2;
                        objPrepare = deviceAccess.prepare(c12232);
                        if (objPrepare == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Mutex mutex2 = $this$withLock_u24default$iv3;
                        $this$withLock_u24default$iv4 = owner$iv3;
                        owner$iv4 = null;
                        deviceAccess2 = deviceAccess;
                        $this$withLock_u24default$iv5 = mutex2;
                        deviceAccessResult = (DeviceAccessResult) objPrepare;
                        if (deviceAccessResult != null) {
                            deviceAccessResultResult$default = deviceAccessResult;
                        } else {
                            c12232.L$0 = deviceAccess2;
                            c12232.L$1 = $this$withLock_u24default$iv5;
                            c12232.label = 3;
                            obj = deviceAccess2.read(c12232);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            deviceAccess3 = deviceAccess2;
                            before = (DeviceState) obj;
                            if (before == null) {
                                deviceAccessResultResult$default = result$default(deviceAccess3, "device_unavailable", null, null, null, null, 30, null);
                            } else if (before.getInteractive()) {
                                deviceAccessResultResult$default = result$default(deviceAccess3, "awake", before, null, null, null, 28, null);
                            } else {
                                deviceAccess4 = deviceAccess3;
                                DeviceAccessPort deviceAccessPort2 = deviceAccess4.port;
                                c12232.L$0 = deviceAccess4;
                                c12232.L$1 = $this$withLock_u24default$iv5;
                                c12232.label = 4;
                                objWake = deviceAccessPort2.wake(c12232);
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (((Boolean) objWake).booleanValue()) {
                                    c12232.L$0 = $this$withLock_u24default$iv5;
                                    c12232.L$1 = "wake_failed";
                                    c12232.L$2 = deviceAccess4;
                                    c12232.label = 5;
                                    obj2 = deviceAccess4.read(c12232);
                                    if (obj2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    owner$iv6 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv5;
                                    str = "wake_failed";
                                    deviceAccess6 = deviceAccess4;
                                    Object owner$iv8 = obj2;
                                    deviceAccessResultResult$default = result$default(deviceAccess6, str, (DeviceState) owner$iv8, null, null, null, 28, null);
                                    $this$withLock_u24default$iv4 = owner$iv6;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                                } else {
                                    Function1<? super DeviceState, Boolean> function2 = new Function1() { // from class: com.mibot.core.device.DeviceAccess$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            return Boolean.valueOf(DeviceAccess.wake$lambda$2$lambda$1((DeviceState) obj3));
                                        }
                                    };
                                    c12232.L$0 = deviceAccess4;
                                    c12232.L$1 = $this$withLock_u24default$iv5;
                                    c12232.label = 6;
                                    objAwait = deviceAccess4.await(function2, c12232);
                                    if (objAwait == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    owner$iv5 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                    deviceAccess5 = deviceAccess4;
                                    after = (DeviceState) objAwait;
                                    if (after != null) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    deviceAccessResultResult$default = result$default(deviceAccess5, z ? "awake" : "wake_failed", after, null, null, null, 28, null);
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv6;
                                    $this$withLock_u24default$iv4 = owner$iv5;
                                }
                            }
                        }
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    case 2:
                        owner$iv4 = null;
                        $this$withLock_u24default$iv4 = null;
                        $this$withLock_u24default$iv5 = (Mutex) c12232.L$1;
                        deviceAccess2 = (DeviceAccess) c12232.L$0;
                        ResultKt.throwOnFailure($result);
                        objPrepare = $result;
                        deviceAccessResult = (DeviceAccessResult) objPrepare;
                        if (deviceAccessResult != null) {
                            deviceAccessResultResult$default = deviceAccessResult;
                        } else {
                            c12232.L$0 = deviceAccess2;
                            c12232.L$1 = $this$withLock_u24default$iv5;
                            c12232.label = 3;
                            obj = deviceAccess2.read(c12232);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            deviceAccess3 = deviceAccess2;
                            before = (DeviceState) obj;
                            if (before == null) {
                                deviceAccessResultResult$default = result$default(deviceAccess3, "device_unavailable", null, null, null, null, 30, null);
                            } else if (before.getInteractive()) {
                                deviceAccessResultResult$default = result$default(deviceAccess3, "awake", before, null, null, null, 28, null);
                            } else {
                                deviceAccess4 = deviceAccess3;
                                DeviceAccessPort deviceAccessPort3 = deviceAccess4.port;
                                c12232.L$0 = deviceAccess4;
                                c12232.L$1 = $this$withLock_u24default$iv5;
                                c12232.label = 4;
                                objWake = deviceAccessPort3.wake(c12232);
                                if (objWake == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (((Boolean) objWake).booleanValue()) {
                                    c12232.L$0 = $this$withLock_u24default$iv5;
                                    c12232.L$1 = "wake_failed";
                                    c12232.L$2 = deviceAccess4;
                                    c12232.label = 5;
                                    obj2 = deviceAccess4.read(c12232);
                                    if (obj2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    owner$iv6 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv5;
                                    str = "wake_failed";
                                    deviceAccess6 = deviceAccess4;
                                    Object owner$iv9 = obj2;
                                    deviceAccessResultResult$default = result$default(deviceAccess6, str, (DeviceState) owner$iv9, null, null, null, 28, null);
                                    $this$withLock_u24default$iv4 = owner$iv6;
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                                } else {
                                    Function1<? super DeviceState, Boolean> function3 = new Function1() { // from class: com.mibot.core.device.DeviceAccess$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            return Boolean.valueOf(DeviceAccess.wake$lambda$2$lambda$1((DeviceState) obj3));
                                        }
                                    };
                                    c12232.L$0 = deviceAccess4;
                                    c12232.L$1 = $this$withLock_u24default$iv5;
                                    c12232.label = 6;
                                    objAwait = deviceAccess4.await(function3, c12232);
                                    if (objAwait == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    owner$iv5 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                    deviceAccess5 = deviceAccess4;
                                    after = (DeviceState) objAwait;
                                    if (after != null) {
                                        z = false;
                                    } else {
                                        z = false;
                                    }
                                    deviceAccessResultResult$default = result$default(deviceAccess5, z ? "awake" : "wake_failed", after, null, null, null, 28, null);
                                    $this$withLock_u24default$iv5 = $this$withLock_u24default$iv6;
                                    $this$withLock_u24default$iv4 = owner$iv5;
                                }
                            }
                        }
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    case 3:
                        owner$iv4 = null;
                        $this$withLock_u24default$iv4 = null;
                        $this$withLock_u24default$iv5 = (Mutex) c12232.L$1;
                        DeviceAccess deviceAccess7 = (DeviceAccess) c12232.L$0;
                        ResultKt.throwOnFailure($result);
                        obj = $result;
                        deviceAccess3 = deviceAccess7;
                        before = (DeviceState) obj;
                        if (before == null) {
                            deviceAccessResultResult$default = result$default(deviceAccess3, "device_unavailable", null, null, null, null, 30, null);
                        } else if (before.getInteractive()) {
                            deviceAccessResultResult$default = result$default(deviceAccess3, "awake", before, null, null, null, 28, null);
                        } else {
                            deviceAccess4 = deviceAccess3;
                            DeviceAccessPort deviceAccessPort4 = deviceAccess4.port;
                            c12232.L$0 = deviceAccess4;
                            c12232.L$1 = $this$withLock_u24default$iv5;
                            c12232.label = 4;
                            objWake = deviceAccessPort4.wake(c12232);
                            if (objWake == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Boolean) objWake).booleanValue()) {
                                c12232.L$0 = $this$withLock_u24default$iv5;
                                c12232.L$1 = "wake_failed";
                                c12232.L$2 = deviceAccess4;
                                c12232.label = 5;
                                obj2 = deviceAccess4.read(c12232);
                                if (obj2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                owner$iv6 = $this$withLock_u24default$iv4;
                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv5;
                                str = "wake_failed";
                                deviceAccess6 = deviceAccess4;
                                Object owner$iv10 = obj2;
                                deviceAccessResultResult$default = result$default(deviceAccess6, str, (DeviceState) owner$iv10, null, null, null, 28, null);
                                $this$withLock_u24default$iv4 = owner$iv6;
                                $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                            } else {
                                Function1<? super DeviceState, Boolean> function4 = new Function1() { // from class: com.mibot.core.device.DeviceAccess$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return Boolean.valueOf(DeviceAccess.wake$lambda$2$lambda$1((DeviceState) obj3));
                                    }
                                };
                                c12232.L$0 = deviceAccess4;
                                c12232.L$1 = $this$withLock_u24default$iv5;
                                c12232.label = 6;
                                objAwait = deviceAccess4.await(function4, c12232);
                                if (objAwait == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                owner$iv5 = $this$withLock_u24default$iv4;
                                $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                deviceAccess5 = deviceAccess4;
                                after = (DeviceState) objAwait;
                                if (after != null) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                deviceAccessResultResult$default = result$default(deviceAccess5, z ? "awake" : "wake_failed", after, null, null, null, 28, null);
                                $this$withLock_u24default$iv5 = $this$withLock_u24default$iv6;
                                $this$withLock_u24default$iv4 = owner$iv5;
                            }
                        }
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    case 4:
                        owner$iv4 = null;
                        $this$withLock_u24default$iv4 = null;
                        $this$withLock_u24default$iv5 = (Mutex) c12232.L$1;
                        deviceAccess4 = (DeviceAccess) c12232.L$0;
                        ResultKt.throwOnFailure($result);
                        objWake = $result;
                        if (((Boolean) objWake).booleanValue()) {
                            c12232.L$0 = $this$withLock_u24default$iv5;
                            c12232.L$1 = "wake_failed";
                            c12232.L$2 = deviceAccess4;
                            c12232.label = 5;
                            obj2 = deviceAccess4.read(c12232);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv6 = $this$withLock_u24default$iv4;
                            $this$withLock_u24default$iv7 = $this$withLock_u24default$iv5;
                            str = "wake_failed";
                            deviceAccess6 = deviceAccess4;
                            Object owner$iv11 = obj2;
                            deviceAccessResultResult$default = result$default(deviceAccess6, str, (DeviceState) owner$iv11, null, null, null, 28, null);
                            $this$withLock_u24default$iv4 = owner$iv6;
                            $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                            $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                            return deviceAccessResultResult$default;
                        }
                        Function1<? super DeviceState, Boolean> function5 = new Function1() { // from class: com.mibot.core.device.DeviceAccess$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return Boolean.valueOf(DeviceAccess.wake$lambda$2$lambda$1((DeviceState) obj3));
                            }
                        };
                        c12232.L$0 = deviceAccess4;
                        c12232.L$1 = $this$withLock_u24default$iv5;
                        c12232.label = 6;
                        objAwait = deviceAccess4.await(function5, c12232);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv5 = $this$withLock_u24default$iv4;
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                        deviceAccess5 = deviceAccess4;
                        after = (DeviceState) objAwait;
                        if (after != null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        deviceAccessResultResult$default = result$default(deviceAccess5, z ? "awake" : "wake_failed", after, null, null, null, 28, null);
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv6;
                        $this$withLock_u24default$iv4 = owner$iv5;
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    case 5:
                        deviceAccess6 = (DeviceAccess) c12232.L$2;
                        String str2 = (String) c12232.L$1;
                        Mutex $this$withLock_u24default$iv9 = (Mutex) c12232.L$0;
                        ResultKt.throwOnFailure($result);
                        owner$iv6 = null;
                        $this$withLock_u24default$iv7 = $this$withLock_u24default$iv9;
                        str = str2;
                        obj2 = $result;
                        Object owner$iv12 = obj2;
                        deviceAccessResultResult$default = result$default(deviceAccess6, str, (DeviceState) owner$iv12, null, null, null, 28, null);
                        $this$withLock_u24default$iv4 = owner$iv6;
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv7;
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    case 6:
                        owner$iv5 = null;
                        $this$withLock_u24default$iv6 = (Mutex) c12232.L$1;
                        deviceAccess5 = (DeviceAccess) c12232.L$0;
                        ResultKt.throwOnFailure($result);
                        objAwait = $result;
                        after = (DeviceState) objAwait;
                        if (after != null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        deviceAccessResultResult$default = result$default(deviceAccess5, z ? "awake" : "wake_failed", after, null, null, null, 28, null);
                        $this$withLock_u24default$iv5 = $this$withLock_u24default$iv6;
                        $this$withLock_u24default$iv4 = owner$iv5;
                        $this$withLock_u24default$iv5.unlock($this$withLock_u24default$iv4);
                        return deviceAccessResultResult$default;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
                owner$iv2 = owner$iv;
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wake$lambda$2$lambda$1(DeviceState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInteractive();
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x015f: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:41:0x015e */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0255: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:64:0x0252 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0256: MOVE (r12 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:64:0x0252 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0257: MOVE (r13 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]) = (r14 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:64:0x0252 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0a06: MOVE (r4 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:340:0x0a05 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:248:0x07e8 -> B:249:0x07f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:258:0x0831 -> B:183:0x063d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 32161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object unlock(kotlin.coroutines.Continuation<? super com.mibot.core.device.DeviceAccessResult> r35) {
        /*
            Method dump skipped, instruction units count: 3216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.device.DeviceAccess.unlock(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlock$lambda$8$lambda$4(DeviceState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInteractive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlock$lambda$8$lambda$5(DeviceState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReady() || (it.getSecure() && it.getKeyguardShowing());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unlock$lambda$8$lambda$7$lambda$6(DeviceState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return s.getReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object prepare(Continuation<? super DeviceAccessResult> continuation) {
        C12191 c12191;
        Object obj;
        DeviceAccess deviceAccess;
        Object obj2;
        DeviceAccess deviceAccess2;
        String str;
        DeviceState s;
        if (continuation instanceof C12191) {
            c12191 = (C12191) continuation;
            if ((c12191.label & Integer.MIN_VALUE) != 0) {
                c12191.label -= Integer.MIN_VALUE;
            } else {
                c12191 = new C12191(continuation);
            }
        } else {
            c12191 = new C12191(continuation);
        }
        Object $result = c12191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.store.getEnabled()) {
                    c12191.L$0 = this;
                    c12191.L$1 = UiStates.DISABLED;
                    c12191.label = 1;
                    obj2 = read(c12191);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deviceAccess2 = this;
                    str = UiStates.DISABLED;
                    return result$default(deviceAccess2, str, (DeviceState) obj2, null, null, null, 28, null);
                }
                c12191.L$0 = this;
                c12191.label = 2;
                obj = read(c12191);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deviceAccess = this;
                s = (DeviceState) obj;
                if (s == null) {
                    return result$default(deviceAccess, "device_unavailable", null, null, null, null, 30, null);
                }
                if (!s.getUserUnlocked()) {
                    return result$default(deviceAccess, "first_unlock_required", s, null, null, null, 28, null);
                }
                if (s.getHelperAvailable()) {
                    return null;
                }
                return result$default(deviceAccess, "helper_unavailable", s, null, null, null, 28, null);
            case 1:
                String str2 = (String) c12191.L$1;
                DeviceAccess deviceAccess3 = (DeviceAccess) c12191.L$0;
                ResultKt.throwOnFailure($result);
                obj2 = $result;
                str = str2;
                deviceAccess2 = deviceAccess3;
                return result$default(deviceAccess2, str, (DeviceState) obj2, null, null, null, 28, null);
            case 2:
                deviceAccess = (DeviceAccess) c12191.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                s = (DeviceState) obj;
                if (s == null) {
                    return result$default(deviceAccess, "device_unavailable", null, null, null, null, 30, null);
                }
                if (!s.getUserUnlocked()) {
                    return result$default(deviceAccess, "first_unlock_required", s, null, null, null, 28, null);
                }
                if (s.getHelperAvailable()) {
                    return result$default(deviceAccess, "helper_unavailable", s, null, null, null, 28, null);
                }
                return null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object read(Continuation<? super DeviceState> continuation) {
        C12201 c12201;
        Object objState;
        if (continuation instanceof C12201) {
            c12201 = (C12201) continuation;
            if ((c12201.label & Integer.MIN_VALUE) != 0) {
                c12201.label -= Integer.MIN_VALUE;
            } else {
                c12201 = new C12201(continuation);
            }
        } else {
            c12201 = new C12201(continuation);
        }
        Object $result = c12201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12201.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    DeviceAccessPort deviceAccessPort = this.port;
                    c12201.label = 1;
                    objState = deviceAccessPort.state(c12201);
                    if (objState == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objState = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (DeviceState) objState;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ad -> B:31:0x00b3). Please report as a decompilation issue!!! */
    public final Object await(Function1<? super DeviceState, Boolean> function1, Continuation<? super DeviceState> continuation) {
        AnonymousClass1 anonymousClass1;
        DeviceAccess deviceAccess;
        long waited;
        Object obj;
        DeviceState s;
        long waited2;
        Object obj2;
        Object $result;
        DeviceAccess deviceAccess2;
        long waited3;
        Object obj3;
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
        Object $result2 = anonymousClass1.result;
        Object $result3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                deviceAccess = this;
                waited = 0;
                anonymousClass1.L$0 = deviceAccess;
                anonymousClass1.L$1 = function1;
                anonymousClass1.J$0 = 0L;
                anonymousClass1.label = 1;
                obj = deviceAccess.read(anonymousClass1);
                if (obj == $result3) {
                    return $result3;
                }
                s = (DeviceState) obj;
                if (s != null || function1.invoke(s).booleanValue() || waited >= deviceAccess.waitMs) {
                    return s;
                }
                long j = deviceAccess.pollMs;
                anonymousClass1.L$0 = deviceAccess;
                anonymousClass1.L$1 = function1;
                anonymousClass1.J$0 = waited;
                anonymousClass1.label = 2;
                if (DelayKt.delay(j, anonymousClass1) == $result3) {
                    return $result3;
                }
                waited2 = waited + deviceAccess.pollMs;
                anonymousClass1.L$0 = deviceAccess;
                anonymousClass1.L$1 = function1;
                anonymousClass1.J$0 = waited2;
                anonymousClass1.label = 3;
                obj2 = deviceAccess.read(anonymousClass1);
                if (obj2 == $result3) {
                    return $result3;
                }
                Object obj4 = $result3;
                $result = $result2;
                $result2 = obj2;
                deviceAccess2 = deviceAccess;
                waited3 = waited2;
                obj3 = obj4;
                DeviceAccess deviceAccess3 = deviceAccess2;
                s = (DeviceState) $result2;
                $result2 = $result;
                $result3 = obj3;
                waited = waited3;
                deviceAccess = deviceAccess3;
                if (s != null) {
                }
                return s;
            case 1:
                waited = anonymousClass1.J$0;
                function1 = (Function1) anonymousClass1.L$1;
                deviceAccess = (DeviceAccess) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                obj = $result2;
                s = (DeviceState) obj;
                if (s != null) {
                    break;
                }
                return s;
            case 2:
                waited = anonymousClass1.J$0;
                function1 = (Function1) anonymousClass1.L$1;
                deviceAccess = (DeviceAccess) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                waited2 = waited + deviceAccess.pollMs;
                anonymousClass1.L$0 = deviceAccess;
                anonymousClass1.L$1 = function1;
                anonymousClass1.J$0 = waited2;
                anonymousClass1.label = 3;
                obj2 = deviceAccess.read(anonymousClass1);
                if (obj2 == $result3) {
                    return $result3;
                }
                Object obj5 = $result3;
                $result = $result2;
                $result2 = obj2;
                deviceAccess2 = deviceAccess;
                waited3 = waited2;
                obj3 = obj5;
                DeviceAccess deviceAccess4 = deviceAccess2;
                s = (DeviceState) $result2;
                $result2 = $result;
                $result3 = obj3;
                waited = waited3;
                deviceAccess = deviceAccess4;
                if (s != null) {
                    break;
                }
                return s;
            case 3:
                long waited4 = anonymousClass1.J$0;
                function1 = (Function1) anonymousClass1.L$1;
                DeviceAccess deviceAccess5 = (DeviceAccess) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result2);
                deviceAccess2 = deviceAccess5;
                waited3 = waited4;
                obj3 = $result3;
                $result = $result2;
                DeviceAccess deviceAccess6 = deviceAccess2;
                s = (DeviceState) $result2;
                $result2 = $result;
                $result3 = obj3;
                waited = waited3;
                deviceAccess = deviceAccess6;
                if (s != null) {
                    break;
                }
                return s;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ DeviceAccessResult result$default(DeviceAccess deviceAccess, String str, DeviceState deviceState, CredentialKind credentialKind, CredentialKind credentialKind2, List list, int i, Object obj) {
        List listEmptyList;
        DeviceState deviceState2 = (i & 2) != 0 ? null : deviceState;
        CredentialKind credentialKind3 = (i & 4) != 0 ? null : credentialKind;
        CredentialKind credentialKind4 = (i & 8) != 0 ? null : credentialKind2;
        if ((i & 16) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return deviceAccess.result(str, deviceState2, credentialKind3, credentialKind4, listEmptyList);
    }

    private final DeviceAccessResult result(String status, DeviceState s, CredentialKind storedKind, CredentialKind detectedKind, List<String> keyguardDiagnostics) {
        return new DeviceAccessResult(status, s, this.store.getEnabled(), this.store.getCredentialConfigured(), this.store.getAttemptBlocked(), storedKind, detectedKind, keyguardDiagnostics);
    }
}
