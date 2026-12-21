package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LocalPortScan.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0011JB\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J \u0010\u001d\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/adb/NioPortScanner;", "Lcom/mibot/core/adb/LocalPortScanner;", "concurrency", "", "connectTimeoutMs", "", "<init>", "(IJ)V", "openPorts", "", "host", "", "ports", "Lkotlin/ranges/IntRange;", "skip", "", "budgetMs", "(Ljava/lang/String;Lkotlin/ranges/IntRange;Ljava/util/Set;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sweep", "addr", "Ljava/net/InetAddress;", "deadline", "active", "Lkotlin/Function0;", "", "selfConnected", "ch", "Ljava/nio/channels/SocketChannel;", "port", "speaksAdbTls", "timeoutMs", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NioPortScanner implements LocalPortScanner {
    private static final Companion Companion = new Companion(null);
    private static final byte[] HOST_BANNER;

    @Deprecated
    public static final long SELECT_MS = 20;
    private final int concurrency;
    private final long connectTimeoutMs;

    public NioPortScanner() {
        this(0, 0L, 3, null);
    }

    public NioPortScanner(int concurrency, long connectTimeoutMs) {
        this.concurrency = concurrency;
        this.connectTimeoutMs = connectTimeoutMs;
    }

    public /* synthetic */ NioPortScanner(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 200 : i, (i2 & 2) != 0 ? 150L : j);
    }

    /* JADX INFO: renamed from: com.mibot.core.adb.NioPortScanner$openPorts$2, reason: invalid class name */
    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.adb.NioPortScanner$openPorts$2", f = "LocalPortScan.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Integer>>, Object> {
        final /* synthetic */ long $budgetMs;
        final /* synthetic */ String $host;
        final /* synthetic */ IntRange $ports;
        final /* synthetic */ Set<Integer> $skip;
        int label;
        final /* synthetic */ NioPortScanner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, NioPortScanner nioPortScanner, IntRange intRange, Set<Integer> set, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$host = str;
            this.this$0 = nioPortScanner;
            this.$ports = intRange;
            this.$skip = set;
            this.$budgetMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$host, this.this$0, this.$ports, this.$skip, this.$budgetMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Integer>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    InetAddress address = AdbHosts.INSTANCE.ownAddress(this.$host);
                    if (address == null) {
                        return CollectionsKt.emptyList();
                    }
                    final CoroutineContext ctx = get$context();
                    return this.this$0.sweep(address, this.$ports, this.$skip, System.currentTimeMillis() + this.$budgetMs, new Function0() { // from class: com.mibot.core.adb.NioPortScanner$openPorts$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(JobKt.isActive(ctx));
                        }
                    });
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.adb.LocalPortScanner
    public Object openPorts(String host, IntRange ports, Set<Integer> set, long budgetMs, Continuation<? super List<Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(host, this, ports, set, budgetMs, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x0235 A[Catch: all -> 0x025d, TRY_LEAVE, TryCatch #9 {all -> 0x025d, blocks: (B:90:0x01d7, B:91:0x01df, B:93:0x01e5, B:98:0x0203, B:99:0x020d, B:105:0x0227, B:106:0x022f, B:108:0x0235, B:113:0x0252, B:114:0x025c, B:95:0x01ef, B:110:0x023f), top: B:141:0x0023, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0049 A[Catch: all -> 0x021d, TRY_ENTER, TryCatch #11 {all -> 0x021d, blocks: (B:5:0x0023, B:14:0x0049, B:16:0x0051, B:18:0x005d), top: B:141:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.IntIterator] */
    public final List<Integer> sweep(InetAddress addr, IntRange ports, Set<Integer> skip, long deadline, Function0<Boolean> active) throws IOException {
        Throwable th;
        boolean ok;
        TreeSet open = new TreeSet();
        ?? it = ports.iterator();
        Selector selectorOpen = Selector.open();
        try {
            Selector selector = selectorOpen;
            int i = 0;
            HashMap startedAt = new HashMap();
            while (true) {
                try {
                    try {
                        if (it.hasNext()) {
                            if (System.currentTimeMillis() < deadline) {
                            }
                            break;
                            break;
                        }
                        try {
                            if (startedAt.isEmpty()) {
                                break;
                            }
                            if (System.currentTimeMillis() < deadline || !active.invoke().booleanValue()) {
                                break;
                            }
                            while (it.hasNext() && startedAt.size() < this.concurrency) {
                                int port = it.nextInt();
                                try {
                                    if (!skip.contains(Integer.valueOf(port))) {
                                        SocketChannel ch = SocketChannel.open();
                                        try {
                                            ch.configureBlocking(false);
                                            try {
                                                try {
                                                    if (ch.connect(new InetSocketAddress(addr, port))) {
                                                        Intrinsics.checkNotNull(ch);
                                                        if (!selfConnected(ch, port)) {
                                                            open.add(Integer.valueOf(port));
                                                        }
                                                        ch.close();
                                                    } else {
                                                        startedAt.put(ch.register(selector, 8, Integer.valueOf(port)), Long.valueOf(System.currentTimeMillis()));
                                                    }
                                                } catch (IOException e) {
                                                    ch.close();
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = th;
                                                for (Object obj : startedAt.keySet()) {
                                                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                                    SelectionKey key = (SelectionKey) obj;
                                                    try {
                                                        Result.Companion companion = Result.INSTANCE;
                                                        key.channel().close();
                                                        Result.m13175constructorimpl(Unit.INSTANCE);
                                                    } catch (Throwable th3) {
                                                        Result.Companion companion2 = Result.INSTANCE;
                                                        Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e2) {
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                            try {
                                selector.select(20L);
                                for (SelectionKey key2 : selector.selectedKeys()) {
                                    SelectableChannel selectableChannelChannel = key2.channel();
                                    Intrinsics.checkNotNull(selectableChannelChannel, "null cannot be cast to non-null type java.nio.channels.SocketChannel");
                                    SocketChannel ch2 = (SocketChannel) selectableChannelChannel;
                                    try {
                                        ok = ch2.finishConnect();
                                    } catch (IOException e3) {
                                        ok = false;
                                    }
                                    if (ok) {
                                        Object objAttachment = key2.attachment();
                                        Intrinsics.checkNotNull(objAttachment, "null cannot be cast to non-null type kotlin.Int");
                                        if (!selfConnected(ch2, ((Integer) objAttachment).intValue())) {
                                            TreeSet treeSet = open;
                                            Object objAttachment2 = key2.attachment();
                                            Intrinsics.checkNotNull(objAttachment2, "null cannot be cast to non-null type kotlin.Int");
                                            treeSet.add((Integer) objAttachment2);
                                        }
                                    }
                                    startedAt.remove(key2);
                                    key2.cancel();
                                    ch2.close();
                                }
                                selector.selectedKeys().clear();
                                long t = System.currentTimeMillis();
                                HashMap $this$filterValues$iv = startedAt;
                                LinkedHashMap result$iv = new LinkedHashMap();
                                for (Map.Entry entry$iv : $this$filterValues$iv.entrySet()) {
                                    long it2 = ((Number) entry$iv.getValue()).longValue();
                                    selector = selector;
                                    i = i;
                                    try {
                                        if (t - it2 > this.connectTimeoutMs) {
                                            result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                                Selector selector2 = selector;
                                int i2 = i;
                                Set<SelectionKey> late = result$iv.keySet();
                                for (SelectionKey key3 : late) {
                                    startedAt.remove(key3);
                                    key3.cancel();
                                    key3.channel().close();
                                }
                                selector = selector2;
                                i = i2;
                            } catch (Throwable th6) {
                                th = th6;
                                th = th;
                            }
                            th = th;
                        } catch (Throwable th7) {
                            th = th7;
                            th = th;
                            while (r7.hasNext()) {
                                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                SelectionKey key4 = (SelectionKey) obj;
                                Result.Companion companion3 = Result.INSTANCE;
                                key4.channel().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        Throwable th9 = th;
                        try {
                            throw th9;
                        } catch (Throwable th10) {
                            CloseableKt.closeFinally(selectorOpen, th9);
                            throw th10;
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
                while (r7.hasNext()) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    SelectionKey key5 = (SelectionKey) obj;
                    Result.Companion companion4 = Result.INSTANCE;
                    key5.channel().close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                }
                throw th;
            }
            for (Object obj2 : startedAt.keySet()) {
                Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                SelectionKey key6 = (SelectionKey) obj2;
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    NioPortScanner nioPortScanner = this;
                    key6.channel().close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th12) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th12));
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(selectorOpen, null);
            return CollectionsKt.toList(open);
        } catch (Throwable th13) {
            th = th13;
        }
    }

    private final boolean selfConnected(SocketChannel ch, int port) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            NioPortScanner nioPortScanner = this;
            Socket s = ch.socket();
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(s.getLocalPort() == port && Intrinsics.areEqual(s.getLocalAddress(), s.getInetAddress())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    @Override // com.mibot.core.adb.LocalPortScanner
    public boolean speaksAdbTls(String host, int port, int timeoutMs) {
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            InetSocketAddress target = AdbHosts.INSTANCE.ownSocketAddress(host, port);
            if (target == null) {
                return false;
            }
            Socket socket = new Socket();
            try {
                Socket s = socket;
                s.connect(target, timeoutMs);
                if (s.getLocalPort() == port && Intrinsics.areEqual(s.getLocalAddress(), s.getInetAddress())) {
                    CloseableKt.closeFinally(socket, null);
                    return false;
                }
                s.setSoTimeout(timeoutMs);
                OutputStream $this$speaksAdbTls_u24lambda_u245_u24lambda_u244 = s.getOutputStream();
                $this$speaksAdbTls_u24lambda_u245_u24lambda_u244.write(new AdbMessage(AdbMessage.CNXN, 16777217, 1048576, HOST_BANNER).encode());
                $this$speaksAdbTls_u24lambda_u245_u24lambda_u244.flush();
                AdbMessage adbMessage = AdbMessage.Companion.read$default(AdbMessage.INSTANCE, new DataInputStream(s.getInputStream()), 4096, false, 4, null);
                boolean z = adbMessage != null && adbMessage.getCommand() == 1397511251;
                CloseableKt.closeFinally(socket, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(socket, th);
                    throw th2;
                }
            }
            throw e;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return false;
        }
    }

    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/adb/NioPortScanner$Companion;", "", "<init>", "()V", "SELECT_MS", "", "HOST_BANNER", "", "getHOST_BANNER", "()[B", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] getHOST_BANNER() {
            return NioPortScanner.HOST_BANNER;
        }
    }

    static {
        byte[] bytes = "host::\u0000".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        HOST_BANNER = bytes;
    }
}
