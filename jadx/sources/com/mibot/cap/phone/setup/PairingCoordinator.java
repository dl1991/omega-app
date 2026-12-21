package com.mibot.cap.phone.setup;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.BuiltinShellControl;
import com.mibot.core.shell.BuiltinShellStatus;
import com.mibot.core.shell.PairingCode;
import com.mibot.ui.PhoneSetupCopy;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PairingCoordinator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ \u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u001eJ\u0016\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0014H\u0002J\b\u0010+\u001a\u00020\u001eH\u0002J\u0006\u0010,\u001a\u00020\u001eJ\u001f\u0010-\u001a\u0004\u0018\u00010\u00102\u0006\u0010.\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingCoordinator;", "", "context", "Landroid/content/Context;", "control", "Lcom/mibot/core/shell/BuiltinShellControl;", "<init>", "(Landroid/content/Context;Lcom/mibot/core/shell/BuiltinShellControl;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "watch", "Lkotlinx/coroutines/Job;", "deadline", "Lcom/mibot/cap/phone/setup/SlidingDeadline;", "shown", "Lcom/mibot/cap/phone/setup/PairingNotice;", "_repairing", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "repairing", "Lkotlinx/coroutines/flow/StateFlow;", "getRepairing", "()Lkotlinx/coroutines/flow/StateFlow;", "submitted", "startRepair", "", "cancelRepair", "pair", "code", "", "port", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", "post", "notice", "(Lcom/mibot/cap/phone/setup/PairingNotice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "cancelNotice", "end", "submit", "raw", "(Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/Job;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCoordinator {

    @Deprecated
    public static final String TAG = "MikaPairing";

    @Deprecated
    public static final long WINDOW_MS = 600000;
    private final MutableStateFlow<Boolean> _repairing;
    private final Context app;
    private final BuiltinShellControl control;
    private final SlidingDeadline deadline;
    private final StateFlow<Boolean> repairing;
    private final CoroutineScope scope;
    private volatile PairingNotice shown;
    private volatile boolean submitted;
    private Job watch;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCoordinator$post$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCoordinator", f = "PairingCoordinator.kt", i = {0, 0, 1, 1, 1}, l = {107, 111}, m = "post", n = {"this", "notice", "this", "notice", "sent"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0"})
    static final class C09381 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09381(Continuation<? super C09381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PairingCoordinator.this.post(null, this);
        }
    }

    public PairingCoordinator(Context context, BuiltinShellControl control) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(control, "control");
        this.control = control;
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.deadline = new SlidingDeadline(600000L, new Function0() { // from class: com.mibot.cap.phone.setup.PairingCoordinator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(SystemClock.elapsedRealtime());
            }
        });
        this._repairing = StateFlowKt.MutableStateFlow(false);
        this.repairing = this._repairing;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final StateFlow<Boolean> getRepairing() {
        return this.repairing;
    }

    public final void startRepair() {
        this._repairing.setValue(true);
    }

    public final void cancelRepair() {
        this._repairing.setValue(false);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCoordinator$pair$2, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCoordinator$pair$2", f = "PairingCoordinator.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ Integer $port;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PairingCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Integer num, PairingCoordinator pairingCoordinator, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$port = num;
            this.this$0 = pairingCoordinator;
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$port, this.this$0, this.$code, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    if (this.$port != null) {
                        str = "port " + this.$port;
                    } else {
                        str = "the found port";
                    }
                    Log.i(PairingCoordinator.TAG, "pairing with " + str);
                    Job job = BuildersKt__Builders_commonKt.launch$default($this$coroutineScope, null, CoroutineStart.UNDISPATCHED, new PairingCoordinator$pair$2$job$1(this.this$0, this.$code, this.$port, null), 1, null);
                    this.this$0._repairing.setValue(Boxing.boxBoolean(false));
                    this.this$0.submitted = false;
                    this.label = 1;
                    if (job.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final Object pair(String code, Integer port, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(port, this, code, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final synchronized void begin() {
        this.deadline.extend();
        this.control.startDiscovery();
        Job job = this.watch;
        boolean z = true;
        boolean z2 = job != null && job.isActive();
        if (z2) {
            Log.i(TAG, "already watching; deadline extended");
            return;
        }
        BuiltinShellStatus value = this.control.getStatus().getValue();
        if (ScreenAccessibility.INSTANCE.getInstance().getValue() == null) {
            z = false;
        }
        Log.i(TAG, "watching for pairing (status " + value + ", accessibility " + z + ")");
        this.watch = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCoordinator$begin$1, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCoordinator$begin$1", f = "PairingCoordinator.kt", i = {0, 0}, l = {95}, m = "invokeSuspend", n = {"reader", "notices"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PairingCoordinator.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Job reader;
            Job reader2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    reader = BuildersKt__Builders_commonKt.launch$default($this$launch, null, null, new PairingCoordinator$begin$1$reader$1(PairingCoordinator.this, null), 3, null);
                    reader2 = BuildersKt__Builders_commonKt.launch$default($this$launch, null, null, new PairingCoordinator$begin$1$notices$1(PairingCoordinator.this, null), 3, null);
                    this.L$0 = reader;
                    this.L$1 = reader2;
                    this.label = 1;
                    Object objAwait = PairingCoordinator.this.deadline.await(reader2, this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAwait;
                    break;
                case 1:
                    Job notices = (Job) this.L$1;
                    Job reader3 = (Job) this.L$0;
                    ResultKt.throwOnFailure($result);
                    reader = reader3;
                    reader2 = notices;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (!((Boolean) $result).booleanValue()) {
                Log.i(PairingCoordinator.TAG, "stopped watching: no pairing within 10 min");
                Job.DefaultImpls.cancel$default(reader2, (CancellationException) null, 1, (Object) null);
                PairingCoordinator.this.cancelNotice();
            }
            Job.DefaultImpls.cancel$default(reader, (CancellationException) null, 1, (Object) null);
            PairingCoordinator.this.control.stopDiscovery();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008f -> B:27:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object post(com.mibot.cap.phone.setup.PairingNotice r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.mibot.cap.phone.setup.PairingCoordinator.C09381
            if (r0 == 0) goto L14
            r0 = r11
            com.mibot.cap.phone.setup.PairingCoordinator$post$1 r0 = (com.mibot.cap.phone.setup.PairingCoordinator.C09381) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.mibot.cap.phone.setup.PairingCoordinator$post$1 r0 = new com.mibot.cap.phone.setup.PairingCoordinator$post$1
            r0.<init>(r11)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L46;
                case 1: goto L3a;
                case 2: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L2c:
            int r10 = r0.I$0
            java.lang.Object r3 = r0.L$1
            com.mibot.cap.phone.setup.PairingNotice r3 = (com.mibot.cap.phone.setup.PairingNotice) r3
            java.lang.Object r4 = r0.L$0
            com.mibot.cap.phone.setup.PairingCoordinator r4 = (com.mibot.cap.phone.setup.PairingCoordinator) r4
            kotlin.ResultKt.throwOnFailure(r1)
            goto L92
        L3a:
            java.lang.Object r10 = r0.L$1
            com.mibot.cap.phone.setup.PairingNotice r10 = (com.mibot.cap.phone.setup.PairingNotice) r10
            java.lang.Object r3 = r0.L$0
            com.mibot.cap.phone.setup.PairingCoordinator r3 = (com.mibot.cap.phone.setup.PairingCoordinator) r3
            kotlin.ResultKt.throwOnFailure(r1)
            goto L6d
        L46:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r9
            com.mibot.cap.phone.setup.PairingNotice$Companion r4 = com.mibot.cap.phone.setup.PairingNotice.INSTANCE
            com.mibot.cap.phone.a11y.ScreenAccessibility$Companion r5 = com.mibot.cap.phone.a11y.ScreenAccessibility.INSTANCE
            kotlinx.coroutines.flow.StateFlow r5 = r5.getInstance()
            java.lang.Object r5 = r5.getValue()
            r6 = 1
            if (r5 == 0) goto L5b
            r5 = r6
            goto L5c
        L5b:
            r5 = 0
        L5c:
            long r4 = r4.delayBefore(r10, r5)
            r0.L$0 = r3
            r0.L$1 = r10
            r0.label = r6
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r4 != r2) goto L6d
            return r2
        L6d:
            r3.show(r10)
            r4 = 0
            r8 = r3
            r3 = r10
            r10 = r4
            r4 = r8
        L75:
            com.mibot.cap.phone.setup.PairingNotice$Companion r5 = com.mibot.cap.phone.setup.PairingNotice.INSTANCE
            java.lang.Long r5 = r5.realertAfter(r3, r10)
            if (r5 == 0) goto La3
            long r5 = r5.longValue()
            r0.L$0 = r4
            r0.L$1 = r3
            r0.I$0 = r10
            r7 = 2
            r0.label = r7
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r5, r0)
            if (r5 != r2) goto L92
            return r2
        L92:
            com.mibot.cap.phone.setup.PairingNotice r5 = r4.shown
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r5 != 0) goto L9d
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L9d:
            r4.show(r3)
            int r10 = r10 + 1
            goto L75
        La3:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.setup.PairingCoordinator.post(com.mibot.cap.phone.setup.PairingNotice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void show(PairingNotice notice) {
        Log.i(TAG, "show notification " + Reflection.getOrCreateKotlinClass(notice.getClass()).getSimpleName());
        this.shown = notice;
        PairingNotifier pairingNotifier = PairingNotifier.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        pairingNotifier.show(app, notice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelNotice() {
        this.shown = null;
        PairingNotifier pairingNotifier = PairingNotifier.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        pairingNotifier.cancel(app);
    }

    public final synchronized void end() {
        Job job = this.watch;
        boolean z = job != null && job.isActive();
        if (z) {
            Log.i(TAG, "stopped watching");
        }
        Job job2 = this.watch;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.watch = null;
        this._repairing.setValue(false);
        this.control.stopDiscovery();
        cancelNotice();
    }

    public final Job submit(String raw, Integer port) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String code = PairingCode.INSTANCE.normalize(raw);
        if (code == null) {
            Log.i(TAG, "entered code is not 6 digits");
            show(new PairingNotice.EnterCode(port, PhoneSetupCopy.INSTANCE.getNOTIFY_CODE_INVALID(), false, 4, null));
            return null;
        }
        this.submitted = true;
        begin();
        show(PairingNotice.Working.INSTANCE);
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09391(code, port, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.PairingCoordinator$submit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.PairingCoordinator$submit$1", f = "PairingCoordinator.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    static final class C09391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ Integer $port;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09391(String str, Integer num, Continuation<? super C09391> continuation) {
            super(2, continuation);
            this.$code = str;
            this.$port = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PairingCoordinator.this.new C09391(this.$code, this.$port, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (PairingCoordinator.this.pair(this.$code, this.$port, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingCoordinator$Companion;", "", "<init>", "()V", "TAG", "", "WINDOW_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
