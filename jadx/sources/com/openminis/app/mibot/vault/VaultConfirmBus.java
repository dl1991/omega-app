package com.openminis.app.mibot.vault;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: VaultBroker.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0011J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConfirmBus;", "", "<init>", "()V", "pending", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/mibot/vault/VaultConfirmBus$Request;", "getPending", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "ask", "", ChatSearchUnits.TITLE, "", "message", "danger", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askChoice", "Lcom/openminis/app/mibot/vault/VaultConfirmBus$Choice;", "Request", "Choice", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultConfirmBus {
    public static final VaultConfirmBus INSTANCE = new VaultConfirmBus();
    private static final MutableStateFlow<Request> pending = StateFlowKt.MutableStateFlow(null);
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConfirmBus$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConfirmBus", f = "VaultBroker.kt", i = {0, 0, 0, 0, 1}, l = {199, 44}, m = "ask", n = {ChatSearchUnits.TITLE, "message", "$this$withLock_u24default$iv", "danger", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultConfirmBus.this.ask(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultConfirmBus$askChoice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultConfirmBus", f = "VaultBroker.kt", i = {0, 0, 0, 0, 1, 1}, l = {199, 55}, m = "askChoice", n = {ChatSearchUnits.TITLE, "message", "$this$withLock_u24default$iv", "danger", "$this$withLock_u24default$iv", "req"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1"})
    static final class C16411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C16411(Continuation<? super C16411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultConfirmBus.this.askChoice(null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConfirmBus$Request;", "", ChatSearchUnits.TITLE, "", "message", "danger", "", "answer", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLkotlinx/coroutines/CompletableDeferred;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getDanger", "()Z", "getAnswer", "()Lkotlinx/coroutines/CompletableDeferred;", "offerAlways", "getOfferAlways", "setOfferAlways", "(Z)V", "alwaysPicked", "getAlwaysPicked", "setAlwaysPicked", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Request {
        public static final int $stable = 8;
        private volatile boolean alwaysPicked;
        private final CompletableDeferred<Boolean> answer;
        private final boolean danger;
        private final String message;
        private boolean offerAlways;
        private final String title;

        public Request(String title, String message, boolean danger, CompletableDeferred<Boolean> answer) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(answer, "answer");
            this.title = title;
            this.message = message;
            this.danger = danger;
            this.answer = answer;
        }

        public final CompletableDeferred<Boolean> getAnswer() {
            return this.answer;
        }

        public final boolean getDanger() {
            return this.danger;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getOfferAlways() {
            return this.offerAlways;
        }

        public final void setOfferAlways(boolean z) {
            this.offerAlways = z;
        }

        public final boolean getAlwaysPicked() {
            return this.alwaysPicked;
        }

        public final void setAlwaysPicked(boolean z) {
            this.alwaysPicked = z;
        }
    }

    private VaultConfirmBus() {
    }

    /* JADX INFO: compiled from: VaultBroker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultConfirmBus$Choice;", "", "<init>", "(Ljava/lang/String;I)V", "DENY", "ONCE", "ALWAYS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Choice {
        DENY,
        ONCE,
        ALWAYS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Choice> getEntries() {
            return $ENTRIES;
        }
    }

    public final MutableStateFlow<Request> getPending() {
        return pending;
    }

    public static /* synthetic */ Object ask$default(VaultConfirmBus vaultConfirmBus, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return vaultConfirmBus.ask(str, str2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:31:0x00b0, B:33:0x00b4, B:28:0x0096), top: B:50:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ask(String str, String str2, boolean z, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        String message;
        String title;
        boolean danger;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv;
        int i;
        boolean danger2;
        Object objWithTimeoutOrNull;
        Throwable th;
        Boolean bool;
        boolean zBooleanValue;
        boolean z2;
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
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                message = str2;
                title = str;
                danger = z;
                Mutex $this$withLock_u24default$iv2 = mutex;
                owner$iv = null;
                anonymousClass2.L$0 = title;
                anonymousClass2.L$1 = message;
                anonymousClass2.L$2 = $this$withLock_u24default$iv2;
                anonymousClass2.Z$0 = danger;
                anonymousClass2.label = 1;
                if ($this$withLock_u24default$iv2.lock(null, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                i = 0;
                try {
                    if (danger) {
                        danger2 = true;
                    } else {
                        danger2 = false;
                    }
                    Request req = new Request(title, message, danger2, CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                    pending.setValue(req);
                    try {
                        VaultConfirmBus$ask$2$1 vaultConfirmBus$ask$2$1 = new VaultConfirmBus$ask$2$1(req, null);
                        anonymousClass2.L$0 = $this$withLock_u24default$iv;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(120000L, vaultConfirmBus$ask$2$1, anonymousClass2);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                            break;
                        } else {
                            zBooleanValue = false;
                        }
                        pending.setValue(null);
                        if (zBooleanValue) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Boolean boolBoxBoolean = Boxing.boxBoolean(z2);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return boolBoxBoolean;
                    } catch (Throwable th2) {
                        th = th2;
                        pending.setValue(null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th3;
                }
            case 1:
                danger = anonymousClass2.Z$0;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass2.L$2;
                message = (String) anonymousClass2.L$1;
                title = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                i = 0;
                if (danger) {
                    danger2 = true;
                } else {
                    danger2 = false;
                }
                Request req2 = new Request(title, message, danger2, CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                pending.setValue(req2);
                VaultConfirmBus$ask$2$1 vaultConfirmBus$ask$2$2 = new VaultConfirmBus$ask$2$1(req2, null);
                anonymousClass2.L$0 = $this$withLock_u24default$iv;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(120000L, vaultConfirmBus$ask$2$2, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bool = (Boolean) objWithTimeoutOrNull;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                    break;
                } else {
                    zBooleanValue = false;
                }
                pending.setValue(null);
                if (zBooleanValue) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(z2);
                $this$withLock_u24default$iv.unlock(owner$iv);
                return boolBoxBoolean2;
            case 2:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    i = 0;
                    objWithTimeoutOrNull = $result;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                        break;
                    } else {
                        zBooleanValue = false;
                    }
                    pending.setValue(null);
                    if (zBooleanValue) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(z2);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return boolBoxBoolean3;
                } catch (Throwable th4) {
                    th = th4;
                    pending.setValue(null);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object askChoice$default(VaultConfirmBus vaultConfirmBus, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return vaultConfirmBus.askChoice(str, str2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[Catch: all -> 0x00e3, TryCatch #1 {all -> 0x00e3, blocks: (B:32:0x00bb, B:34:0x00bf, B:37:0x00c7, B:38:0x00ca, B:40:0x00d0, B:41:0x00d3), top: B:57:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7 A[Catch: all -> 0x00e3, TryCatch #1 {all -> 0x00e3, blocks: (B:32:0x00bb, B:34:0x00bf, B:37:0x00c7, B:38:0x00ca, B:40:0x00d0, B:41:0x00d3), top: B:57:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[Catch: all -> 0x00e3, TryCatch #1 {all -> 0x00e3, blocks: (B:32:0x00bb, B:34:0x00bf, B:37:0x00c7, B:38:0x00ca, B:40:0x00d0, B:41:0x00d3), top: B:57:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0 A[Catch: all -> 0x00e3, TryCatch #1 {all -> 0x00e3, blocks: (B:32:0x00bb, B:34:0x00bf, B:37:0x00c7, B:38:0x00ca, B:40:0x00d0, B:41:0x00d3), top: B:57:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3 A[Catch: all -> 0x00e3, TRY_LEAVE, TryCatch #1 {all -> 0x00e3, blocks: (B:32:0x00bb, B:34:0x00bf, B:37:0x00c7, B:38:0x00ca, B:40:0x00d0, B:41:0x00d3), top: B:57:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00f1: MOVE (r11 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:52:0x00f1 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f2: MOVE (r10 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]) = (r9 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:52:0x00f1 */
    public final Object askChoice(String str, String str2, boolean z, Continuation<? super Choice> continuation) throws Throwable {
        C16411 c16411;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv;
        Object owner$iv2;
        String message;
        String title;
        boolean danger;
        int i;
        Request $this$askChoice_u24lambda_u242_u24lambda_u241;
        boolean danger2;
        Object objWithTimeoutOrNull;
        Request req;
        Object owner$iv3;
        Mutex $this$withLock_u24default$iv3;
        Boolean bool;
        boolean ok;
        Choice choice;
        if (continuation instanceof C16411) {
            c16411 = (C16411) continuation;
            if ((c16411.label & Integer.MIN_VALUE) != 0) {
                c16411.label -= Integer.MIN_VALUE;
            } else {
                c16411 = new C16411(continuation);
            }
        } else {
            c16411 = new C16411(continuation);
        }
        C16411 c16412 = c16411;
        Object $result = c16412.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16412.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    message = str2;
                    title = str;
                    danger = z;
                    Mutex $this$withLock_u24default$iv4 = mutex;
                    owner$iv2 = null;
                    c16412.L$0 = title;
                    c16412.L$1 = message;
                    c16412.L$2 = $this$withLock_u24default$iv4;
                    c16412.Z$0 = danger;
                    c16412.label = 1;
                    if ($this$withLock_u24default$iv4.lock(null, c16412) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                    i = 0;
                    try {
                        if (danger) {
                            danger2 = true;
                        } else {
                            danger2 = false;
                        }
                        $this$askChoice_u24lambda_u242_u24lambda_u241 = new Request(title, message, danger2, CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                        $this$askChoice_u24lambda_u242_u24lambda_u241.setOfferAlways(true);
                        pending.setValue($this$askChoice_u24lambda_u242_u24lambda_u241);
                        try {
                            VaultConfirmBus$askChoice$2$ok$1 vaultConfirmBus$askChoice$2$ok$1 = new VaultConfirmBus$askChoice$2$ok$1($this$askChoice_u24lambda_u242_u24lambda_u241, null);
                            c16412.L$0 = $this$withLock_u24default$iv2;
                            c16412.L$1 = $this$askChoice_u24lambda_u242_u24lambda_u241;
                            c16412.L$2 = null;
                            c16412.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(120000L, vaultConfirmBus$askChoice$2$ok$1, c16412);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            req = $this$askChoice_u24lambda_u242_u24lambda_u241;
                            owner$iv3 = owner$iv2;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                            try {
                                bool = (Boolean) objWithTimeoutOrNull;
                                if (bool != null) {
                                    ok = bool.booleanValue();
                                } else {
                                    ok = false;
                                }
                                if (!ok) {
                                    choice = Choice.DENY;
                                } else if (req.getAlwaysPicked()) {
                                    choice = Choice.ALWAYS;
                                } else {
                                    choice = Choice.ONCE;
                                }
                                pending.setValue(null);
                                $this$withLock_u24default$iv3.unlock(owner$iv3);
                                return choice;
                            } catch (Throwable th) {
                                th = th;
                                pending.setValue(null);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            pending.setValue(null);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                case 1:
                    danger = c16412.Z$0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) c16412.L$2;
                    message = (String) c16412.L$1;
                    title = (String) c16412.L$0;
                    ResultKt.throwOnFailure($result);
                    i = 0;
                    if (danger) {
                        danger2 = true;
                    } else {
                        danger2 = false;
                    }
                    $this$askChoice_u24lambda_u242_u24lambda_u241 = new Request(title, message, danger2, CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                    $this$askChoice_u24lambda_u242_u24lambda_u241.setOfferAlways(true);
                    pending.setValue($this$askChoice_u24lambda_u242_u24lambda_u241);
                    VaultConfirmBus$askChoice$2$ok$1 vaultConfirmBus$askChoice$2$ok$2 = new VaultConfirmBus$askChoice$2$ok$1($this$askChoice_u24lambda_u242_u24lambda_u241, null);
                    c16412.L$0 = $this$withLock_u24default$iv2;
                    c16412.L$1 = $this$askChoice_u24lambda_u242_u24lambda_u241;
                    c16412.L$2 = null;
                    c16412.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(120000L, vaultConfirmBus$askChoice$2$ok$2, c16412);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    req = $this$askChoice_u24lambda_u242_u24lambda_u241;
                    owner$iv3 = owner$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        ok = bool.booleanValue();
                    } else {
                        ok = false;
                    }
                    if (!ok) {
                        choice = Choice.DENY;
                    } else if (req.getAlwaysPicked()) {
                        choice = Choice.ALWAYS;
                    } else {
                        choice = Choice.ONCE;
                    }
                    pending.setValue(null);
                    $this$withLock_u24default$iv3.unlock(owner$iv3);
                    return choice;
                case 2:
                    req = (Request) c16412.L$1;
                    owner$iv3 = null;
                    $this$withLock_u24default$iv3 = (Mutex) c16412.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        i = 0;
                        objWithTimeoutOrNull = $result;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            ok = bool.booleanValue();
                        } else {
                            ok = false;
                        }
                        if (!ok) {
                            choice = Choice.DENY;
                        } else if (req.getAlwaysPicked()) {
                            choice = Choice.ALWAYS;
                        } else {
                            choice = Choice.ONCE;
                        }
                        pending.setValue(null);
                        $this$withLock_u24default$iv3.unlock(owner$iv3);
                        return choice;
                    } catch (Throwable th4) {
                        th = th4;
                        pending.setValue(null);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th5) {
            th = th5;
            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
            owner$iv2 = owner$iv;
        }
    }
}
