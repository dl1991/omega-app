package com.mibot.cap.phone.shell.adb;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.core.adb.AdbServiceFinder;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/mibot/cap/phone/shell/adb/NsdAdbServiceFinder;", "Lcom/mibot/core/adb/AdbServiceFinder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "nsd", "Landroid/net/nsd/NsdManager;", "kotlin.jvm.PlatformType", "Landroid/net/nsd/NsdManager;", "findPorts", "", "", "serviceType", "", "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "info", "Landroid/net/nsd/NsdServiceInfo;", "(Landroid/net/nsd/NsdServiceInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocal", "", "host", "Ljava/net/InetAddress;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NsdAdbServiceFinder implements AdbServiceFinder {

    @Deprecated
    public static final long RESOLVE_MS = 1500;

    @Deprecated
    public static final long SETTLE_MS = 400;
    private final NsdManager nsd;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$1, reason: invalid class name */
    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder", f = "NsdAdbServiceFinder.kt", i = {0, 0, 0}, l = {33}, m = "findPorts", n = {"this", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ports"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NsdAdbServiceFinder.this.findPorts(null, 0L, this);
        }
    }

    public NsdAdbServiceFinder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.nsd = (NsdManager) context.getApplicationContext().getSystemService(NsdManager.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.adb.AdbServiceFinder
    public Object findPorts(String serviceType, long timeoutMs, Continuation<? super List<Integer>> continuation) {
        AnonymousClass1 anonymousClass1;
        NsdAdbServiceFinder nsdAdbServiceFinder;
        LinkedHashSet ports;
        NsdManager.DiscoveryListener discoveryListener;
        Throwable th;
        NsdManager.DiscoveryListener discoveryListener2;
        Object objWithTimeoutOrNull;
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
                nsdAdbServiceFinder = this;
                final Channel services = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                NsdManager.DiscoveryListener discoveryListener3 = new NsdManager.DiscoveryListener() { // from class: com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$listener$1
                    @Override // android.net.nsd.NsdManager.DiscoveryListener
                    public void onServiceFound(NsdServiceInfo info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        services.mo14678trySendJP2dKIU(info);
                    }

                    @Override // android.net.nsd.NsdManager.DiscoveryListener
                    public void onServiceLost(NsdServiceInfo info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                    }

                    @Override // android.net.nsd.NsdManager.DiscoveryListener
                    public void onDiscoveryStarted(String serviceType2) {
                        Intrinsics.checkNotNullParameter(serviceType2, "serviceType");
                    }

                    @Override // android.net.nsd.NsdManager.DiscoveryListener
                    public void onDiscoveryStopped(String serviceType2) {
                        Intrinsics.checkNotNullParameter(serviceType2, "serviceType");
                    }

                    @Override // android.net.nsd.NsdManager.DiscoveryListener
                    public void onStartDiscoveryFailed(String serviceType2, int errorCode) {
                        Intrinsics.checkNotNullParameter(serviceType2, "serviceType");
                        SendChannel.DefaultImpls.close$default(services, null, 1, null);
                    }

                    @Override // android.net.nsd.NsdManager.DiscoveryListener
                    public void onStopDiscoveryFailed(String serviceType2, int errorCode) {
                        Intrinsics.checkNotNullParameter(serviceType2, "serviceType");
                    }
                };
                nsdAdbServiceFinder.nsd.discoverServices(serviceType, 1, discoveryListener3);
                ports = new LinkedHashSet();
                try {
                    discoveryListener2 = discoveryListener3;
                    try {
                        AnonymousClass2 anonymousClass3 = new AnonymousClass2(timeoutMs, nsdAdbServiceFinder, services, ports, null);
                        anonymousClass2.L$0 = nsdAdbServiceFinder;
                        anonymousClass2.L$1 = discoveryListener2;
                        anonymousClass2.L$2 = ports;
                        anonymousClass2.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs, anonymousClass3, anonymousClass2);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            NsdAdbServiceFinder $this$findPorts_u24lambda_u240 = nsdAdbServiceFinder;
                            $this$findPorts_u24lambda_u240.nsd.stopServiceDiscovery(discoveryListener2);
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        }
                        return CollectionsKt.toList(ports);
                    } catch (Throwable th3) {
                        discoveryListener = discoveryListener2;
                        th = th3;
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            NsdAdbServiceFinder $this$findPorts_u24lambda_u241 = nsdAdbServiceFinder;
                            $this$findPorts_u24lambda_u241.nsd.stopServiceDiscovery(discoveryListener);
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            throw th;
                        } catch (Throwable th4) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th4));
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    discoveryListener = discoveryListener3;
                    th = th5;
                    Result.Companion companion5 = Result.INSTANCE;
                    NsdAdbServiceFinder $this$findPorts_u24lambda_u242 = nsdAdbServiceFinder;
                    $this$findPorts_u24lambda_u242.nsd.stopServiceDiscovery(discoveryListener);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    throw th;
                }
            case 1:
                LinkedHashSet ports2 = (LinkedHashSet) anonymousClass2.L$2;
                discoveryListener = (NsdAdbServiceFinder$findPorts$listener$1) anonymousClass2.L$1;
                nsdAdbServiceFinder = (NsdAdbServiceFinder) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    discoveryListener2 = discoveryListener;
                    ports = ports2;
                    Result.Companion companion6 = Result.INSTANCE;
                    NsdAdbServiceFinder $this$findPorts_u24lambda_u243 = nsdAdbServiceFinder;
                    $this$findPorts_u24lambda_u243.nsd.stopServiceDiscovery(discoveryListener2);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    return CollectionsKt.toList(ports);
                } catch (Throwable th6) {
                    th = th6;
                    Result.Companion companion7 = Result.INSTANCE;
                    NsdAdbServiceFinder $this$findPorts_u24lambda_u244 = nsdAdbServiceFinder;
                    $this$findPorts_u24lambda_u244.nsd.stopServiceDiscovery(discoveryListener);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2, reason: invalid class name */
    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2", f = "NsdAdbServiceFinder.kt", i = {0, 1}, l = {36, 39}, m = "invokeSuspend", n = {"settleUntil", "settleUntil"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LinkedHashSet<Integer> $ports;
        final /* synthetic */ Channel<NsdServiceInfo> $services;
        final /* synthetic */ long $timeoutMs;
        Object L$0;
        int label;
        final /* synthetic */ NsdAdbServiceFinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, NsdAdbServiceFinder nsdAdbServiceFinder, Channel<NsdServiceInfo> channel, LinkedHashSet<Integer> linkedHashSet, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.this$0 = nsdAdbServiceFinder;
            this.$services = channel;
            this.$ports = linkedHashSet;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$timeoutMs, this.this$0, this.$services, this.$ports, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0044  */
        /* JADX WARN: Code duplicated, block: B:13:0x0069 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x006a  */
        /* JADX WARN: Code duplicated, block: B:17:0x0074  */
        /* JADX WARN: Code duplicated, block: B:18:0x0077  */
        /* JADX WARN: Code duplicated, block: B:20:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:21:0x0088). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                switch(r1) {
                    case 0: goto L2f;
                    case 1: goto L23;
                    case 2: goto L16;
                    default: goto Le;
                }
            Le:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L16:
                java.lang.Object r1 = r13.L$0
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
                kotlin.ResultKt.throwOnFailure(r14)
                r5 = r13
                r4 = r1
                r1 = r0
                r0 = r14
                goto L88
            L23:
                java.lang.Object r1 = r13.L$0
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
                kotlin.ResultKt.throwOnFailure(r14)
                r5 = r13
                r4 = r1
                r1 = r0
                r0 = r14
                goto L70
            L2f:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlin.jvm.internal.Ref$LongRef r1 = new kotlin.jvm.internal.Ref$LongRef
                r1.<init>()
                r1.element = r2
                r4 = r13
            L3a:
                long r5 = java.lang.System.currentTimeMillis()
                long r7 = r1.element
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto Lb4
                long r5 = r1.element
                long r7 = java.lang.System.currentTimeMillis()
                long r5 = r5 - r7
                long r7 = r4.$timeoutMs
                long r5 = kotlin.ranges.RangesKt.coerceAtMost(r5, r7)
                com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2$info$1 r7 = new com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2$info$1
                kotlinx.coroutines.channels.Channel<android.net.nsd.NsdServiceInfo> r8 = r4.$services
                r9 = 0
                r7.<init>(r8, r9)
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = r4
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r4.L$0 = r1
                r9 = 1
                r4.label = r9
                java.lang.Object r5 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r5, r7, r8)
                if (r5 != r0) goto L6a
                return r0
            L6a:
                r12 = r0
                r0 = r14
                r14 = r5
                r5 = r4
                r4 = r1
                r1 = r12
            L70:
                android.net.nsd.NsdServiceInfo r14 = (android.net.nsd.NsdServiceInfo) r14
                if (r14 != 0) goto L77
                r14 = r0
                r4 = r5
                goto Lb4
            L77:
                com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder r6 = r5.this$0
                r7 = r5
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r5.L$0 = r4
                r8 = 2
                r5.label = r8
                java.lang.Object r14 = com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder.access$resolve(r6, r14, r7)
                if (r14 != r1) goto L88
                return r1
            L88:
                java.lang.Integer r14 = (java.lang.Integer) r14
                if (r14 == 0) goto Laf
                java.util.LinkedHashSet<java.lang.Integer> r6 = r5.$ports
                java.lang.Number r14 = (java.lang.Number) r14
                int r14 = r14.intValue()
                r7 = 0
                java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
                java.util.Collection r6 = (java.util.Collection) r6
                r6.add(r8)
                long r8 = r4.element
                int r14 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r14 != 0) goto Lad
                long r8 = java.lang.System.currentTimeMillis()
                r10 = 400(0x190, double:1.976E-321)
                long r8 = r8 + r10
                r4.element = r8
            Lad:
            Laf:
                r14 = r0
                r0 = r1
                r1 = r4
                r4 = r5
                goto L3a
            Lb4:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolve(NsdServiceInfo info, Continuation<? super Integer> continuation) {
        final Channel done = ChannelKt.Channel$default(1, null, null, 6, null);
        this.nsd.resolveService(info, new NsdManager.ResolveListener() { // from class: com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder.resolve.2
            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onResolveFailed(NsdServiceInfo info2, int errorCode) {
                Intrinsics.checkNotNullParameter(info2, "info");
                done.mo14678trySendJP2dKIU(null);
            }

            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onServiceResolved(NsdServiceInfo info2) {
                Intrinsics.checkNotNullParameter(info2, "info");
                Channel<Integer> channel = done;
                Integer numValueOf = Integer.valueOf(info2.getPort());
                NsdAdbServiceFinder nsdAdbServiceFinder = this;
                numValueOf.intValue();
                if (!nsdAdbServiceFinder.isLocal(info2.getHost())) {
                    numValueOf = null;
                }
                channel.mo14678trySendJP2dKIU(numValueOf);
            }
        });
        return TimeoutKt.withTimeoutOrNull(1500L, new AnonymousClass3(done, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$resolve$3, reason: invalid class name */
    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder$resolve$3", f = "NsdAdbServiceFinder.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ Channel<Integer> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Channel<Integer> channel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$done = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$done, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objReceive = this.$done.receive(this);
                    return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLocal(InetAddress host) {
        Object objM13175constructorimpl;
        boolean z;
        if (host == null) {
            return false;
        }
        boolean z2 = true;
        if (host.isLoopbackAddress()) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            NsdAdbServiceFinder nsdAdbServiceFinder = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            Sequence $this$any$iv = SequencesKt.asSequence(CollectionsKt.iterator(networkInterfaces));
            Iterator it = $this$any$iv.iterator();
            do {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv = it.next();
                NetworkInterface nic = (NetworkInterface) element$iv;
                Enumeration<InetAddress> inetAddresses = nic.getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                Sequence $this$any$iv2 = SequencesKt.asSequence(CollectionsKt.iterator(inetAddresses));
                Iterator it2 = $this$any$iv2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    InetAddress it3 = (InetAddress) element$iv2;
                    if (Intrinsics.areEqual(it3, host)) {
                        z = true;
                        break;
                    }
                }
            } while (!z);
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/shell/adb/NsdAdbServiceFinder$Companion;", "", "<init>", "()V", "SETTLE_MS", "", "RESOLVE_MS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
