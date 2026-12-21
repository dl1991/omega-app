package com.mibot.core.run;

import androidx.core.view.MotionEventCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: Outbox.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0012J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/run/Outbox;", "", "store", "Lcom/mibot/core/run/OutboxStore;", "<init>", "(Lcom/mibot/core/run/OutboxStore;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "deliver", "Lcom/mibot/core/run/DeliveryRecord;", "channel", "Lcom/mibot/core/run/Channel;", "peer", "Lcom/mibot/core/run/ChannelPeer;", "delivery", "Lcom/mibot/core/run/Delivery;", "(Lcom/mibot/core/run/Channel;Lcom/mibot/core/run/ChannelPeer;Lcom/mibot/core/run/Delivery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pendingRecovery", "", "uncertain", "get", "id", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Outbox {
    private final Mutex lock;
    private final OutboxStore store;

    /* JADX INFO: compiled from: Outbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SendOutcome.values().length];
            try {
                iArr[SendOutcome.Delivered.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SendOutcome.Failed.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SendOutcome.Uncertain.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.run.Outbox$deliver$1, reason: invalid class name */
    /* JADX INFO: compiled from: Outbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.run.Outbox", f = "Outbox.kt", i = {0, 0, 0, 0, 0, 1, 1, 1}, l = {62, MotionEventCompat.AXIS_GENERIC_11}, m = "deliver", n = {"this", "channel", "peer", "delivery", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "pending"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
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
            return Outbox.this.deliver(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Outbox() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Outbox(OutboxStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ Outbox(MemoryOutboxStore memoryOutboxStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new MemoryOutboxStore() : memoryOutboxStore);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a9 A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5 A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cd A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d5 A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8 A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0107 A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x011d A[Catch: all -> 0x01b8, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0135 A[Catch: all -> 0x01b8, TRY_LEAVE, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x015e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x015f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0170 A[Catch: all -> 0x004c, CancellationException -> 0x004f, TryCatch #6 {CancellationException -> 0x004f, all -> 0x004c, blocks: (B:13:0x0046, B:54:0x0163, B:55:0x016d, B:56:0x0170, B:61:0x017d, B:62:0x0180, B:57:0x0173, B:58:0x0176, B:59:0x0179), top: B:82:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0173 A[Catch: all -> 0x004c, CancellationException -> 0x004f, TryCatch #6 {CancellationException -> 0x004f, all -> 0x004c, blocks: (B:13:0x0046, B:54:0x0163, B:55:0x016d, B:56:0x0170, B:61:0x017d, B:62:0x0180, B:57:0x0173, B:58:0x0176, B:59:0x0179), top: B:82:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0176 A[Catch: all -> 0x004c, CancellationException -> 0x004f, TryCatch #6 {CancellationException -> 0x004f, all -> 0x004c, blocks: (B:13:0x0046, B:54:0x0163, B:55:0x016d, B:56:0x0170, B:61:0x017d, B:62:0x0180, B:57:0x0173, B:58:0x0176, B:59:0x0179), top: B:82:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0179 A[Catch: all -> 0x004c, CancellationException -> 0x004f, TryCatch #6 {CancellationException -> 0x004f, all -> 0x004c, blocks: (B:13:0x0046, B:54:0x0163, B:55:0x016d, B:56:0x0170, B:61:0x017d, B:62:0x0180, B:57:0x0173, B:58:0x0176, B:59:0x0179), top: B:82:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac A[Catch: all -> 0x01b8, TRY_ENTER, TryCatch #2 {all -> 0x01b8, blocks: (B:25:0x009b, B:27:0x00a9, B:29:0x00b5, B:31:0x00bf, B:36:0x00cd, B:38:0x00d5, B:39:0x00ee, B:42:0x00f8, B:43:0x0104, B:45:0x0107, B:46:0x0116, B:48:0x011d, B:49:0x0135, B:75:0x01ac, B:76:0x01b7), top: B:80:0x009b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01aa: MOVE (r7 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:74:0x01aa */
    public final Object deliver(Channel channel, ChannelPeer channelPeer, Delivery delivery, Continuation<? super DeliveryRecord> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        ChannelPeer peer;
        Channel channel2;
        Delivery delivery2;
        Object owner$iv;
        Outbox outbox;
        DeliveryRecord p0;
        DeliveryRecord pending;
        Mutex $this$withLock_u24default$iv3;
        Outbox outbox2;
        DeliveryRecord pending2;
        Object objSend;
        DeliveryState state;
        DeliveryState deliveryState;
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
        boolean z = true;
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    peer = channelPeer;
                    channel2 = channel;
                    delivery2 = delivery;
                    $this$withLock_u24default$iv2 = this.lock;
                    owner$iv = null;
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = channel2;
                    anonymousClass2.L$2 = peer;
                    anonymousClass2.L$3 = delivery2;
                    anonymousClass2.L$4 = $this$withLock_u24default$iv2;
                    anonymousClass2.label = 1;
                    if ($this$withLock_u24default$iv2.lock(null, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    outbox = this;
                    try {
                        if (Intrinsics.areEqual(peer.getChannelId(), channel2.getId())) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        p0 = outbox.store.get(delivery2.getId());
                        if (p0 == null) {
                            if (p0 == null) {
                                p0 = new DeliveryRecord(peer, delivery2, DeliveryState.Pending);
                                outbox.store.save(p0);
                            }
                            pending = p0;
                            if (channel2.isAlive(peer)) {
                                outbox.store.save(DeliveryRecord.copy$default(pending, null, null, DeliveryState.Attempting, 3, null));
                                try {
                                    anonymousClass2.L$0 = outbox;
                                    anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                                    anonymousClass2.L$2 = pending;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 2;
                                    objSend = channel2.send(peer, delivery2, anonymousClass2);
                                    if (objSend == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                                    outbox2 = outbox;
                                    pending2 = pending;
                                    switch (WhenMappings.$EnumSwitchMapping$0[((SendOutcome) objSend).ordinal()]) {
                                        case 1:
                                            deliveryState = DeliveryState.Delivered;
                                            break;
                                        case 2:
                                            deliveryState = DeliveryState.Failed;
                                            break;
                                        case 3:
                                            deliveryState = DeliveryState.Uncertain;
                                            break;
                                        default:
                                            throw new NoWhenBranchMatchedException();
                                    }
                                    state = deliveryState;
                                    DeliveryRecord p1 = DeliveryRecord.copy$default(pending2, null, null, state, 3, null);
                                    outbox2.store.save(p1);
                                    p0 = p1;
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Throwable th) {
                                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                                    outbox2 = outbox;
                                    pending2 = pending;
                                    state = DeliveryState.Uncertain;
                                }
                            } else {
                                p0 = DeliveryRecord.copy$default(pending, null, null, DeliveryState.Failed, 3, null);
                                outbox.store.save(p0);
                            }
                        } else {
                            if (Intrinsics.areEqual(p0.getPeer(), peer) || !Intrinsics.areEqual(p0.getDelivery(), delivery2)) {
                                z = false;
                            }
                            if (z) {
                                throw new IllegalArgumentException("delivery id used for different content".toString());
                            }
                            if (p0.getState() == DeliveryState.Attempting) {
                                DeliveryRecord p2 = DeliveryRecord.copy$default(p0, null, null, DeliveryState.Uncertain, 3, null);
                                outbox.store.save(p2);
                                p0 = p2;
                            } else if (p0.getState() != DeliveryState.Pending) {
                                if (p0 == null) {
                                    p0 = new DeliveryRecord(peer, delivery2, DeliveryState.Pending);
                                    outbox.store.save(p0);
                                }
                                pending = p0;
                                if (channel2.isAlive(peer)) {
                                    p0 = DeliveryRecord.copy$default(pending, null, null, DeliveryState.Failed, 3, null);
                                    outbox.store.save(p0);
                                } else {
                                    outbox.store.save(DeliveryRecord.copy$default(pending, null, null, DeliveryState.Attempting, 3, null));
                                    anonymousClass2.L$0 = outbox;
                                    anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                                    anonymousClass2.L$2 = pending;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 2;
                                    objSend = channel2.send(peer, delivery2, anonymousClass2);
                                    if (objSend == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                                    outbox2 = outbox;
                                    pending2 = pending;
                                    switch (WhenMappings.$EnumSwitchMapping$0[((SendOutcome) objSend).ordinal()]) {
                                        case 1:
                                            deliveryState = DeliveryState.Delivered;
                                            break;
                                        case 2:
                                            deliveryState = DeliveryState.Failed;
                                            break;
                                        case 3:
                                            deliveryState = DeliveryState.Uncertain;
                                            break;
                                        default:
                                            throw new NoWhenBranchMatchedException();
                                    }
                                    state = deliveryState;
                                    DeliveryRecord p3 = DeliveryRecord.copy$default(pending2, null, null, state, 3, null);
                                    outbox2.store.save(p3);
                                    p0 = p3;
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                                }
                            }
                        }
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        return p0;
                    } catch (Throwable th2) {
                        e = th2;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        throw e;
                    }
                case 1:
                    Mutex $this$withLock_u24default$iv4 = (Mutex) anonymousClass2.L$4;
                    delivery2 = (Delivery) anonymousClass2.L$3;
                    peer = (ChannelPeer) anonymousClass2.L$2;
                    channel2 = (Channel) anonymousClass2.L$1;
                    outbox = (Outbox) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                    if (Intrinsics.areEqual(peer.getChannelId(), channel2.getId())) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    p0 = outbox.store.get(delivery2.getId());
                    if (p0 == null) {
                        if (p0 == null) {
                            p0 = new DeliveryRecord(peer, delivery2, DeliveryState.Pending);
                            outbox.store.save(p0);
                        }
                        pending = p0;
                        if (channel2.isAlive(peer)) {
                            p0 = DeliveryRecord.copy$default(pending, null, null, DeliveryState.Failed, 3, null);
                            outbox.store.save(p0);
                        } else {
                            outbox.store.save(DeliveryRecord.copy$default(pending, null, null, DeliveryState.Attempting, 3, null));
                            anonymousClass2.L$0 = outbox;
                            anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                            anonymousClass2.L$2 = pending;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.label = 2;
                            objSend = channel2.send(peer, delivery2, anonymousClass2);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                            outbox2 = outbox;
                            pending2 = pending;
                            switch (WhenMappings.$EnumSwitchMapping$0[((SendOutcome) objSend).ordinal()]) {
                                case 1:
                                    deliveryState = DeliveryState.Delivered;
                                    break;
                                case 2:
                                    deliveryState = DeliveryState.Failed;
                                    break;
                                case 3:
                                    deliveryState = DeliveryState.Uncertain;
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            state = deliveryState;
                            DeliveryRecord p4 = DeliveryRecord.copy$default(pending2, null, null, state, 3, null);
                            outbox2.store.save(p4);
                            p0 = p4;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        }
                    } else {
                        if (Intrinsics.areEqual(p0.getPeer(), peer)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            throw new IllegalArgumentException("delivery id used for different content".toString());
                        }
                        if (p0.getState() == DeliveryState.Attempting) {
                            DeliveryRecord p5 = DeliveryRecord.copy$default(p0, null, null, DeliveryState.Uncertain, 3, null);
                            outbox.store.save(p5);
                            p0 = p5;
                        } else if (p0.getState() != DeliveryState.Pending) {
                            if (p0 == null) {
                                p0 = new DeliveryRecord(peer, delivery2, DeliveryState.Pending);
                                outbox.store.save(p0);
                            }
                            pending = p0;
                            if (channel2.isAlive(peer)) {
                                p0 = DeliveryRecord.copy$default(pending, null, null, DeliveryState.Failed, 3, null);
                                outbox.store.save(p0);
                            } else {
                                outbox.store.save(DeliveryRecord.copy$default(pending, null, null, DeliveryState.Attempting, 3, null));
                                anonymousClass2.L$0 = outbox;
                                anonymousClass2.L$1 = $this$withLock_u24default$iv2;
                                anonymousClass2.L$2 = pending;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 2;
                                objSend = channel2.send(peer, delivery2, anonymousClass2);
                                if (objSend == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                                outbox2 = outbox;
                                pending2 = pending;
                                switch (WhenMappings.$EnumSwitchMapping$0[((SendOutcome) objSend).ordinal()]) {
                                    case 1:
                                        deliveryState = DeliveryState.Delivered;
                                        break;
                                    case 2:
                                        deliveryState = DeliveryState.Failed;
                                        break;
                                    case 3:
                                        deliveryState = DeliveryState.Uncertain;
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                state = deliveryState;
                                DeliveryRecord p6 = DeliveryRecord.copy$default(pending2, null, null, state, 3, null);
                                outbox2.store.save(p6);
                                p0 = p6;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                            }
                        }
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    return p0;
                case 2:
                    pending2 = (DeliveryRecord) anonymousClass2.L$2;
                    owner$iv = null;
                    Mutex $this$withLock_u24default$iv5 = (Mutex) anonymousClass2.L$1;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv5;
                    outbox2 = (Outbox) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objSend = $result;
                        switch (WhenMappings.$EnumSwitchMapping$0[((SendOutcome) objSend).ordinal()]) {
                            case 1:
                                deliveryState = DeliveryState.Delivered;
                                break;
                            case 2:
                                deliveryState = DeliveryState.Failed;
                                break;
                            case 3:
                                deliveryState = DeliveryState.Uncertain;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        state = deliveryState;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Throwable th3) {
                        state = DeliveryState.Uncertain;
                    }
                    DeliveryRecord p7 = DeliveryRecord.copy$default(pending2, null, null, state, 3, null);
                    outbox2.store.save(p7);
                    p0 = p7;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    return p0;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            e = th4;
            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
        }
    }

    public final List<DeliveryRecord> pendingRecovery() {
        Iterable $this$filter$iv = this.store.all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            DeliveryRecord it = (DeliveryRecord) element$iv$iv;
            if (it.getState() == DeliveryState.Pending) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<DeliveryRecord> uncertain() {
        Iterable $this$filter$iv = this.store.all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            DeliveryRecord it = (DeliveryRecord) element$iv$iv;
            if (it.getState() == DeliveryState.Attempting || it.getState() == DeliveryState.Uncertain) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final DeliveryRecord get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.store.get(id);
    }
}
