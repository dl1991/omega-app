package com.mibot.core.adb;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AdbConnection.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0002'(BA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001d\u001a\u00060\u0014R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tJ\u0012\u0010\u001f\u001a\u00060\u0014R\u00020\u00002\u0006\u0010 \u001a\u00020\tJ\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\u0012\u00060\u0014R\u00020\u00000\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/mibot/core/adb/AdbConnection;", "Ljava/io/Closeable;", "socket", "Ljava/net/Socket;", "input", "Ljava/io/DataInputStream;", "output", "Ljava/io/OutputStream;", "banner", "", "peerVersion", "", "peerMaxData", "timeoutMs", "<init>", "(Ljava/net/Socket;Ljava/io/DataInputStream;Ljava/io/OutputStream;Ljava/lang/String;III)V", "getBanner", "()Ljava/lang/String;", "streams", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mibot/core/adb/AdbConnection$AdbStream;", "nextId", "Ljava/util/concurrent/atomic/AtomicInteger;", AppsAfterTask.KEY_CLOSED, "", "reader", "Ljava/lang/Thread;", "isClosed", "()Z", "exec", DshToolRegistry.COMMAND_TOOL, AbstractCircuitBreaker.PROPERTY_NAME, "destination", AppAfterTask.CLOSE, "", "send", "m", "Lcom/mibot/core/adb/AdbMessage;", "readLoop", "AdbStream", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbConnection implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] EOF = new byte[0];
    private static final byte[] HOST_BANNER;
    private final String banner;
    private volatile boolean closed;
    private final DataInputStream input;
    private final AtomicInteger nextId;
    private final OutputStream output;
    private final int peerMaxData;
    private final int peerVersion;
    private final Thread reader;
    private final Socket socket;
    private final ConcurrentHashMap<Integer, AdbStream> streams;
    private final int timeoutMs;

    public /* synthetic */ AdbConnection(Socket socket, DataInputStream dataInputStream, OutputStream outputStream, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(socket, dataInputStream, outputStream, str, i, i2, i3);
    }

    private AdbConnection(Socket socket, DataInputStream input, OutputStream output, String banner, int peerVersion, int peerMaxData, int timeoutMs) {
        this.socket = socket;
        this.input = input;
        this.output = output;
        this.banner = banner;
        this.peerVersion = peerVersion;
        this.peerMaxData = peerMaxData;
        this.timeoutMs = timeoutMs;
        this.streams = new ConcurrentHashMap<>();
        this.nextId = new AtomicInteger(1);
        this.reader = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "adb-reader", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.core.adb.AdbConnection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbConnection.reader$lambda$0(this.f$0);
            }
        });
    }

    public final String getBanner() {
        return this.banner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reader$lambda$0(AdbConnection this$0) throws InterruptedException {
        this$0.readLoop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final AdbStream exec(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return open("exec:" + command);
    }

    public final AdbStream open(String destination) throws IOException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (this.closed) {
            throw new IOException("adb connection closed");
        }
        AdbStream s = new AdbStream(this.nextId.getAndIncrement());
        this.streams.put(Integer.valueOf(s.getLocalId()), s);
        int localId = s.getLocalId();
        byte[] bytes = (destination + "\u0000").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        send(new AdbMessage(AdbMessage.OPEN, localId, 0, bytes));
        try {
            Boolean ok = s.getOpened$core().get(this.timeoutMs, TimeUnit.MILLISECONDS);
            if (!ok.booleanValue()) {
                this.streams.remove(Integer.valueOf(s.getLocalId()));
                throw new IOException("device refused '" + destination + "'");
            }
            return s;
        } catch (Exception e) {
            this.streams.remove(Integer.valueOf(s.getLocalId()));
            throw new IOException("open '" + destination + "' timed out", e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.closed = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            AdbConnection $this$close_u24lambda_u241 = this;
            $this$close_u24lambda_u241.socket.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Iterable iterableValues = this.streams.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            AdbStream it = (AdbStream) element$iv;
            it.remoteClosed$core();
        }
        this.streams.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(AdbMessage m) {
        byte[] bytes = m.encode();
        synchronized (this.output) {
            this.output.write(bytes);
            this.output.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void readLoop() throws InterruptedException {
        while (!this.closed) {
            try {
                AdbMessage m = AdbMessage.INSTANCE.read(this.input, 1048576, this.peerVersion < 16777217);
                if (m != null) {
                    AdbStream s = this.streams.get(Integer.valueOf(m.getArg1()));
                    switch (m.getCommand()) {
                        case AdbMessage.CLSE /* 1163086915 */:
                            if (s != null) {
                                this.streams.remove(Integer.valueOf(s.getLocalId()));
                                s.getOpened$core().complete(false);
                                s.remoteClosed$core();
                            }
                            break;
                        case AdbMessage.WRTE /* 1163154007 */:
                            if (s != null) {
                                s.getIncoming$core().put(m.getData());
                                send(new AdbMessage(AdbMessage.OKAY, s.getLocalId(), s.getRemoteId(), null, 8, null));
                            }
                            break;
                        case AdbMessage.OKAY /* 1497451343 */:
                            if (s != null) {
                                if (s.getRemoteId() == 0) {
                                    s.setRemoteId$core(m.getArg0());
                                    s.getOpened$core().complete(true);
                                } else {
                                    s.getAcks().release();
                                }
                            }
                            break;
                    }
                } else {
                    close();
                }
            } catch (IOException e) {
            } catch (Throwable th) {
                close();
                throw th;
            }
        }
        close();
    }

    /* JADX INFO: compiled from: AdbConnection.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001d\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017J\r\u0010'\u001a\u00020!H\u0000¢\u0006\u0002\b(J\b\u0010)\u001a\u00020!H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/mibot/core/adb/AdbConnection$AdbStream;", "Ljava/io/Closeable;", "localId", "", "<init>", "(Lcom/mibot/core/adb/AdbConnection;I)V", "getLocalId", "()I", "remoteId", "getRemoteId$core", "setRemoteId$core", "(I)V", "opened", "Ljava/util/concurrent/CompletableFuture;", "", "getOpened$core", "()Ljava/util/concurrent/CompletableFuture;", "acks", "Ljava/util/concurrent/Semaphore;", "getAcks$core", "()Ljava/util/concurrent/Semaphore;", "incoming", "Ljava/util/concurrent/LinkedBlockingQueue;", "", "getIncoming$core", "()Ljava/util/concurrent/LinkedBlockingQueue;", "remoteGone", "localClosed", "read", "readAll", "readText", "", "write", "", "data", "inputStream", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "remoteClosed", "remoteClosed$core", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class AdbStream implements Closeable {
        private volatile boolean localClosed;
        private final int localId;
        private volatile boolean remoteGone;
        private volatile int remoteId;
        private final CompletableFuture<Boolean> opened = new CompletableFuture<>();
        private final Semaphore acks = new Semaphore(0);
        private final LinkedBlockingQueue<byte[]> incoming = new LinkedBlockingQueue<>();

        public AdbStream(int localId) {
            this.localId = localId;
        }

        public final int getLocalId() {
            return this.localId;
        }

        /* JADX INFO: renamed from: getRemoteId$core, reason: from getter */
        public final int getRemoteId() {
            return this.remoteId;
        }

        public final void setRemoteId$core(int i) {
            this.remoteId = i;
        }

        public final CompletableFuture<Boolean> getOpened$core() {
            return this.opened;
        }

        /* JADX INFO: renamed from: getAcks$core, reason: from getter */
        public final Semaphore getAcks() {
            return this.acks;
        }

        public final LinkedBlockingQueue<byte[]> getIncoming$core() {
            return this.incoming;
        }

        public final byte[] read() throws InterruptedException {
            byte[] b = this.incoming.take();
            if (b == AdbConnection.EOF) {
                this.incoming.put(AdbConnection.EOF);
                return null;
            }
            return b;
        }

        public final byte[] readAll() throws InterruptedException {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            while (true) {
                byte[] bArr = read();
                if (bArr == null) {
                    byte[] byteArray = out.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    return byteArray;
                }
                out.write(bArr);
            }
        }

        public final String readText() {
            return new String(readAll(), Charsets.UTF_8);
        }

        public final void write(byte[] data) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            int pos = 0;
            while (pos < data.length) {
                if (!this.remoteGone && !this.localClosed) {
                    int n = Math.min(AdbConnection.this.peerMaxData, data.length - pos);
                    AdbConnection.this.send(new AdbMessage(AdbMessage.WRTE, this.localId, this.remoteId, ArraysKt.copyOfRange(data, pos, pos + n)));
                    if (!this.acks.tryAcquire(AdbConnection.this.timeoutMs, TimeUnit.MILLISECONDS)) {
                        throw new IOException("write not acknowledged");
                    }
                    if (this.remoteGone) {
                        throw new IOException("stream closed");
                    }
                    pos += n;
                } else {
                    throw new IOException("stream closed");
                }
            }
        }

        public final InputStream getInputStream() {
            return new InputStream() { // from class: com.mibot.core.adb.AdbConnection$AdbStream$inputStream$1
                private byte[] buf = new byte[0];
                private int off;

                @Override // java.io.InputStream
                public int read() {
                    byte[] one = new byte[1];
                    if (read(one, 0, 1) < 0) {
                        return -1;
                    }
                    return one[0] & 255;
                }

                @Override // java.io.InputStream
                public int read(byte[] b, int o, int len) throws InterruptedException {
                    Intrinsics.checkNotNullParameter(b, "b");
                    if (len == 0) {
                        return 0;
                    }
                    while (this.off >= this.buf.length) {
                        byte[] bArr = this.this$0.read();
                        if (bArr == null) {
                            return -1;
                        }
                        this.buf = bArr;
                        this.off = 0;
                    }
                    int n = Math.min(len, this.buf.length - this.off);
                    System.arraycopy(this.buf, this.off, b, o, n);
                    this.off += n;
                    return n;
                }
            };
        }

        public final void remoteClosed$core() throws InterruptedException {
            this.remoteGone = true;
            this.opened.complete(false);
            this.acks.release();
            this.incoming.put(AdbConnection.EOF);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws InterruptedException {
            if (this.localClosed) {
                return;
            }
            this.localClosed = true;
            if (!this.remoteGone && !AdbConnection.this.closed) {
                AdbConnection adbConnection = AdbConnection.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AdbStream $this$close_u24lambda_u240 = this;
                    adbConnection.send(new AdbMessage(AdbMessage.CLSE, $this$close_u24lambda_u240.localId, $this$close_u24lambda_u240.remoteId, null, 8, null));
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            AdbConnection.this.streams.remove(Integer.valueOf(this.localId));
            remoteClosed$core();
        }
    }

    /* JADX INFO: compiled from: AdbConnection.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fJ(\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J0\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/adb/AdbConnection$Companion;", "", "<init>", "()V", "EOF", "", "HOST_BANNER", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/mibot/core/adb/AdbConnection;", "host", "", "port", "", "tls", "Lcom/mibot/core/adb/AdbTls;", "timeoutMs", "handshake", "plain", "Ljava/net/Socket;", "target", "Ljava/net/InetSocketAddress;", RunFacts.LEGACY_FINISH, "socket", "input", "Ljava/io/DataInputStream;", "out", "Ljava/io/OutputStream;", "cnxn", "Lcom/mibot/core/adb/AdbMessage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AdbConnection open$default(Companion companion, String str, int i, AdbTls adbTls, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = 10000;
            }
            return companion.open(str, i, adbTls, i2);
        }

        public final AdbConnection open(String host, int port, AdbTls tls, int timeoutMs) throws IOException {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(tls, "tls");
            InetSocketAddress target = AdbHosts.INSTANCE.ownSocketAddress(host, port);
            if (target == null) {
                throw new AdbConnectionException(AdbConnectionException.Reason.NOT_LOCAL, "refusing to connect to " + host + ": adb is only reachable on this device", null, 4, null);
            }
            Socket plain = new Socket();
            try {
                plain.setTcpNoDelay(true);
                plain.connect(target, timeoutMs);
                plain.setSoTimeout(timeoutMs);
                try {
                    return handshake(plain, target, tls, timeoutMs);
                } catch (Throwable e) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        plain.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        throw e;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                        throw e;
                    }
                }
            } catch (IOException e2) {
                plain.close();
                throw new AdbConnectionException(AdbConnectionException.Reason.CONNECT_FAILED, "cannot connect to " + host + ":" + port, e2);
            }
        }

        private final AdbConnection handshake(Socket plain, InetSocketAddress target, AdbTls tls, int timeoutMs) throws Exception {
            AdbMessage cnxn;
            OutputStream out = plain.getOutputStream();
            out.write(new AdbMessage(AdbMessage.CNXN, 16777217, 1048576, AdbConnection.HOST_BANNER).encode());
            out.flush();
            AdbMessage first = AdbMessage.Companion.read$default(AdbMessage.INSTANCE, new DataInputStream(plain.getInputStream()), 0, false, 6, null);
            if (first == null) {
                throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "device closed the connection", null, 4, null);
            }
            switch (first.getCommand()) {
                case AdbMessage.AUTH /* 1213486401 */:
                    throw new AdbConnectionException(AdbConnectionException.Reason.UNAUTHORIZED, "device asks for legacy RSA auth (not a wireless-debugging port?)", null, 4, null);
                case AdbMessage.CNXN /* 1314410051 */:
                    DataInputStream dataInputStream = new DataInputStream(plain.getInputStream());
                    Intrinsics.checkNotNull(out);
                    return finish(plain, dataInputStream, out, first, timeoutMs);
                case AdbMessage.STLS /* 1397511251 */:
                    out.write(new AdbMessage(AdbMessage.STLS, 16777216, 0, null, 8, null).encode());
                    out.flush();
                    try {
                        SSLSocket ssl = tls.wrap(plain, target, true);
                        DataInputStream input = new DataInputStream(ssl.getInputStream());
                        try {
                            cnxn = AdbMessage.Companion.read$default(AdbMessage.INSTANCE, input, 0, false, 6, null);
                            break;
                        } catch (SSLException e) {
                            throw new AdbConnectionException(AdbConnectionException.Reason.UNAUTHORIZED, "TLS rejected our certificate (key not paired, or another service took the handshake)", e);
                        } catch (IOException e2) {
                            if (e2 instanceof SocketTimeoutException) {
                                throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "no CNXN from device", e2);
                            }
                            cnxn = null;
                        }
                        if (cnxn == null) {
                            throw new AdbConnectionException(AdbConnectionException.Reason.UNAUTHORIZED, "device closed the connection after TLS (key not paired?)", null, 4, null);
                        }
                        if (cnxn.getCommand() == 1314410051) {
                            OutputStream outputStream = ssl.getOutputStream();
                            Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                            return finish(ssl, input, outputStream, cnxn, timeoutMs);
                        }
                        throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "expected CNXN, got " + cnxn, null, 4, null);
                    } catch (IOException e3) {
                        throw new AdbConnectionException(AdbConnectionException.Reason.TLS_FAILED, "TLS handshake failed", e3);
                    }
                default:
                    throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "unexpected " + first, null, 4, null);
            }
        }

        private final AdbConnection finish(Socket socket, DataInputStream input, OutputStream out, AdbMessage cnxn, int timeoutMs) throws SocketException {
            boolean z = false;
            socket.setSoTimeout(0);
            String banner = StringsKt.trimEnd(new String(cnxn.getData(), Charsets.UTF_8), 0);
            int arg1 = cnxn.getArg1();
            if (1 <= arg1 && arg1 < 1048577) {
                z = true;
            }
            int maxData = z ? cnxn.getArg1() : 4096;
            return new AdbConnection(socket, input, out, banner, cnxn.getArg0(), maxData, timeoutMs, null);
        }
    }

    static {
        byte[] bytes = "host::\u0000".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        HOST_BANNER = bytes;
    }
}
