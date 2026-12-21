package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.base.Ascii;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.config.readable.ReadableCore;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: HttpServer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 -2\u00020\u0001:\u0001-B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00128\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010'\u001a\u00020\u0015J\u0006\u0010(\u001a\u00020\u0015J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020#H\u0002J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u001c\u001a&\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e \u001f*\u0012\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e\u0018\u00010 0\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006."}, d2 = {"Lcom/mibot/core/remote/MiniHttpServer;", "", "bind", "Ljava/net/InetSocketAddress;", "handler", "Lkotlin/Function1;", "Lcom/mibot/core/remote/HttpRequest;", "Lcom/mibot/core/remote/HttpResponse;", "accept", "Lkotlin/Function2;", "Ljava/net/InetAddress;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, ImagesContract.LOCAL, "remote", "", "maxConnections", "", "readTimeoutMs", "onError", "", "", "<init>", "(Ljava/net/InetSocketAddress;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;IILkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "slots", "Ljava/util/concurrent/Semaphore;", AbstractCircuitBreaker.PROPERTY_NAME, "", "Ljava/net/Socket;", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "server", "Ljava/net/ServerSocket;", "port", "getPort", "()I", RootControl.KEY_START, "stop", "acceptLoop", "s", "serve", "socket", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniHttpServer {
    public static final int MAX_BODY = 262144;
    public static final int MAX_HEAD = 16384;
    private final Function2<InetAddress, InetAddress, Boolean> accept;
    private final InetSocketAddress bind;
    private final Function1<HttpRequest, HttpResponse> handler;
    private final int maxConnections;
    private final Function1<Throwable, Unit> onError;
    private final Set<Socket> open;
    private final int readTimeoutMs;
    private final AtomicBoolean running;
    private volatile ServerSocket server;
    private final Semaphore slots;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, String> REASONS = MapsKt.mapOf(TuplesKt.to(200, "OK"), TuplesKt.to(201, "Created"), TuplesKt.to(202, "Accepted"), TuplesKt.to(400, "Bad Request"), TuplesKt.to(401, "Unauthorized"), TuplesKt.to(403, "Forbidden"), TuplesKt.to(404, "Not Found"), TuplesKt.to(405, "Method Not Allowed"), TuplesKt.to(406, "Not Acceptable"), TuplesKt.to(409, "Conflict"), TuplesKt.to(413, "Payload Too Large"), TuplesKt.to(415, "Unsupported Media Type"), TuplesKt.to(429, "Too Many Requests"), TuplesKt.to(431, "Request Header Fields Too Large"), TuplesKt.to(500, "Internal Server Error"), TuplesKt.to(503, "Service Unavailable"));

    /* JADX WARN: Multi-variable type inference failed */
    public MiniHttpServer(InetSocketAddress bind, Function1<? super HttpRequest, HttpResponse> handler, Function2<? super InetAddress, ? super InetAddress, Boolean> accept, int maxConnections, int readTimeoutMs, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(bind, "bind");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.bind = bind;
        this.handler = handler;
        this.accept = accept;
        this.maxConnections = maxConnections;
        this.readTimeoutMs = readTimeoutMs;
        this.onError = onError;
        this.running = new AtomicBoolean(false);
        this.slots = new Semaphore(this.maxConnections);
        this.open = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public /* synthetic */ MiniHttpServer(InetSocketAddress inetSocketAddress, Function1 function1, Function2 function2, int i, int i2, Function1 function3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(inetSocketAddress, function1, (i3 & 4) != 0 ? new Function2() { // from class: com.mibot.core.remote.MiniHttpServer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(MiniHttpServer._init_$lambda$0((InetAddress) obj, (InetAddress) obj2));
            }
        } : function2, (i3 & 8) != 0 ? 16 : i, (i3 & 16) != 0 ? 30000 : i2, (i3 & 32) != 0 ? new Function1() { // from class: com.mibot.core.remote.MiniHttpServer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MiniHttpServer._init_$lambda$1((Throwable) obj);
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(InetAddress inetAddress, InetAddress inetAddress2) {
        Intrinsics.checkNotNullParameter(inetAddress, "<unused var>");
        Intrinsics.checkNotNullParameter(inetAddress2, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final int getPort() {
        ServerSocket serverSocket = this.server;
        if (serverSocket != null) {
            return serverSocket.getLocalPort();
        }
        return -1;
    }

    public final synchronized void start() {
        if (this.running.get()) {
            throw new IllegalStateException("already running".toString());
        }
        final ServerSocket s = new ServerSocket();
        s.setReuseAddress(true);
        try {
            s.bind(this.bind, 32);
            this.server = s;
            this.running.set(true);
            Thread $this$start_u24lambda_u244 = new Thread(new Runnable() { // from class: com.mibot.core.remote.MiniHttpServer$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.acceptLoop(s);
                }
            }, "remote-accept");
            $this$start_u24lambda_u244.setDaemon(true);
            $this$start_u24lambda_u244.start();
        } catch (IOException e) {
            s.close();
            throw e;
        }
    }

    public final synchronized void stop() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.INSTANCE;
            MiniHttpServer $this$stop_u24lambda_u245 = this;
            ServerSocket serverSocket = $this$stop_u24lambda_u245.server;
            if (serverSocket != null) {
                serverSocket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.server = null;
        Iterable open = this.open;
        Intrinsics.checkNotNullExpressionValue(open, "open");
        Iterable $this$forEach$iv = open;
        for (Object element$iv : $this$forEach$iv) {
            Socket it = (Socket) element$iv;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                MiniHttpServer miniHttpServer = this;
                it.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
        this.open.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop(ServerSocket s) {
        while (this.running.get()) {
            try {
                final Socket socket = s.accept();
                Function2<InetAddress, InetAddress, Boolean> function2 = this.accept;
                InetAddress localAddress = socket.getLocalAddress();
                Intrinsics.checkNotNullExpressionValue(localAddress, "getLocalAddress(...)");
                InetAddress inetAddress = socket.getInetAddress();
                Intrinsics.checkNotNullExpressionValue(inetAddress, "getInetAddress(...)");
                if (!function2.invoke(localAddress, inetAddress).booleanValue()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        MiniHttpServer miniHttpServer = this;
                        socket.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } else if (!this.slots.tryAcquire()) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        MiniHttpServer miniHttpServer2 = this;
                        socket.setSoTimeout(2000);
                        Companion companion4 = INSTANCE;
                        OutputStream outputStream = socket.getOutputStream();
                        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                        companion4.write(outputStream, HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 503, null, 2, null), true);
                        socket.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                } else {
                    Set<Socket> open = this.open;
                    Intrinsics.checkNotNullExpressionValue(open, "open");
                    open.add(socket);
                    Thread $this$acceptLoop_u24lambda_u2412 = new Thread(new Runnable() { // from class: com.mibot.core.remote.MiniHttpServer$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            MiniHttpServer.acceptLoop$lambda$11(this.f$0, socket);
                        }
                    }, "remote-conn");
                    $this$acceptLoop_u24lambda_u2412.setDaemon(true);
                    $this$acceptLoop_u24lambda_u2412.start();
                }
            } catch (IOException e) {
                if (this.running.get()) {
                    this.onError.invoke(e);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acceptLoop$lambda$11(MiniHttpServer this$0, Socket $socket) {
        try {
            Intrinsics.checkNotNull($socket);
            this$0.serve($socket);
        } finally {
            Set<Socket> open = this$0.open;
            Intrinsics.checkNotNullExpressionValue(open, "open");
            open.remove($socket);
            try {
                Result.Companion companion = Result.INSTANCE;
                $socket.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            this$0.slots.release();
        }
    }

    private final void serve(Socket socket) {
        HttpResponse httpResponseEmpty$default;
        Iterable iterableSplit$default;
        boolean z;
        try {
            socket.setSoTimeout(this.readTimeoutMs);
            socket.setTcpNoDelay(true);
            BufferedInputStream input = new BufferedInputStream(socket.getInputStream());
            OutputStream output = socket.getOutputStream();
            while (this.running.get()) {
                try {
                    InetAddress inetAddress = socket.getInetAddress();
                    Intrinsics.checkNotNullExpressionValue(inetAddress, "getInetAddress(...)");
                    HttpRequest request = INSTANCE.readRequest(input, inetAddress, output);
                    if (request == null) {
                        return;
                    }
                    try {
                        httpResponseEmpty$default = this.handler.invoke(request);
                    } catch (Exception e) {
                        this.onError.invoke(e);
                        httpResponseEmpty$default = HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 500, null, 2, null);
                    }
                    HttpResponse response = httpResponseEmpty$default;
                    String strHeader = request.header("connection");
                    boolean z2 = false;
                    if (strHeader != null && (iterableSplit$default = StringsKt.split$default((CharSequence) strHeader, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null)) != null) {
                        Iterable $this$any$iv = iterableSplit$default;
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            Iterator it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                Object element$iv = it.next();
                                String it2 = (String) element$iv;
                                if (StringsKt.equals(StringsKt.trim((CharSequence) it2).toString(), AppAfterTask.CLOSE, true)) {
                                    z = true;
                                    break;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            z2 = true;
                        }
                    }
                    boolean close = z2;
                    Companion companion = INSTANCE;
                    Intrinsics.checkNotNull(output);
                    companion.write(output, response, close);
                    if (close) {
                        return;
                    }
                } catch (HttpProtocolException e2) {
                    Companion companion2 = INSTANCE;
                    Intrinsics.checkNotNull(output);
                    companion2.write(output, HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, e2.getStatus(), null, 2, null), true);
                    return;
                }
            }
        } catch (SocketException e3) {
        } catch (SocketTimeoutException e4) {
        } catch (IOException e5) {
            this.onError.invoke(e5);
        }
    }

    /* JADX INFO: compiled from: HttpServer.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/remote/MiniHttpServer$Companion;", "", "<init>", "()V", "MAX_HEAD", "", "MAX_BODY", "readRequest", "Lcom/mibot/core/remote/HttpRequest;", "input", "Ljava/io/InputStream;", "remote", "Ljava/net/InetAddress;", "output", "Ljava/io/OutputStream;", "readHead", "", "readExactly", "", "n", "readLine", "readChunked", "REASONS", "", "write", "", "r", "Lcom/mibot/core/remote/HttpResponse;", AppAfterTask.CLOSE, "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ HttpRequest readRequest$default(Companion companion, InputStream inputStream, InetAddress inetAddress, OutputStream outputStream, int i, Object obj) {
            if ((i & 4) != 0) {
                outputStream = null;
            }
            return companion.readRequest(inputStream, inetAddress, outputStream);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0117  */
        /* JADX WARN: Code duplicated, block: B:49:0x0183  */
        public final HttpRequest readRequest(InputStream input, InetAddress remote, OutputStream output) throws IOException {
            boolean z;
            int i;
            byte[] body;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(remote, "remote");
            String head = readHead(input);
            if (head == null) {
                return null;
            }
            int i2 = 1;
            int i3 = 0;
            List lines = StringsKt.split$default((CharSequence) head, new String[]{"\r\n"}, false, 0, 6, (Object) null);
            List parts = StringsKt.split$default((CharSequence) CollectionsKt.first(lines), new char[]{' '}, false, 0, 6, (Object) null);
            int i4 = 400;
            if (parts.size() != 3 || !StringsKt.startsWith$default((String) parts.get(2), "HTTP/1.", false, 2, (Object) null)) {
                throw new HttpProtocolException(400, "bad request line");
            }
            HashMap headers = new HashMap();
            for (String line : CollectionsKt.drop(lines, 1)) {
                if ((line.length() == 0 ? i2 : i3) == 0) {
                    int colon = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                    if (colon <= 0) {
                        throw new HttpProtocolException(400, "bad header");
                    }
                    String strSubstring = line.substring(i3, colon);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String name = StringsKt.trim((CharSequence) strSubstring).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
                    String strSubstring2 = line.substring(colon + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String value = StringsKt.trim((CharSequence) strSubstring2).toString();
                    HashMap map = headers;
                    String old = (String) headers.get(name);
                    if (old != null) {
                        if (Intrinsics.areEqual(name, "content-length") && !Intrinsics.areEqual(old, value)) {
                            throw new HttpProtocolException(i4, "conflicting length");
                        }
                        if (!Intrinsics.areEqual(name, "content-length")) {
                            old = old + ReadableCore.listSeparatorKey + value;
                        }
                        if (old == null) {
                            old = value;
                        }
                    } else {
                        old = value;
                    }
                    map.put(name, old);
                    i4 = 400;
                    i2 = 1;
                    i3 = 0;
                } else {
                    i4 = 400;
                    i2 = 1;
                    i3 = 0;
                }
            }
            if (output != null && StringsKt.equals((String) headers.get("expect"), "100-continue", true)) {
                byte[] bytes = "HTTP/1.1 100 Continue\r\n\r\n".getBytes(Charsets.ISO_8859_1);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                output.write(bytes);
                output.flush();
            }
            String str = (String) headers.get("transfer-encoding");
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null || !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "chunked", false, 2, (Object) null)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                body = readChunked(input);
                i = 0;
            } else if (headers.get("content-length") != null) {
                Object obj = headers.get("content-length");
                Intrinsics.checkNotNull(obj);
                Long longOrNull = StringsKt.toLongOrNull((String) obj);
                if (longOrNull == null) {
                    throw new HttpProtocolException(400, "bad length");
                }
                long n = longOrNull.longValue();
                if (n < 0) {
                    throw new HttpProtocolException(400, "bad length");
                }
                if (n > 262144) {
                    throw new HttpProtocolException(413, "body too large");
                }
                body = readExactly(input, (int) n);
                i = 0;
            } else {
                i = 0;
                body = new byte[0];
            }
            String target = (String) parts.get(1);
            return new HttpRequest((String) parts.get(i), StringsKt.substringBefore$default(target, '?', (String) null, 2, (Object) null), headers, body, remote, StringsKt.substringAfter(target, '?', ""), null, null, 192, null);
        }

        private final String readHead(InputStream input) throws IOException {
            ByteArrayOutputStream buf = new ByteArrayOutputStream();
            int matched = 0;
            byte[] end = {Ascii.CR, 10, Ascii.CR, 10};
            while (true) {
                int i = 0;
                if (matched < 4) {
                    int b = input.read();
                    if (b < 0) {
                        if (buf.size() == 0) {
                            return null;
                        }
                        throw new HttpProtocolException(400, "truncated head");
                    }
                    if (buf.size() != 0 || (b != 13 && b != 10)) {
                        buf.write(b);
                        if (buf.size() > 16384) {
                            throw new HttpProtocolException(431, "head too large");
                        }
                        if (((byte) b) == end[matched]) {
                            i = matched + 1;
                        } else if (((byte) b) == end[0]) {
                            i = 1;
                        }
                        matched = i;
                    }
                } else {
                    byte[] byteArray = buf.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    return new String(byteArray, 0, buf.size() - 4, Charsets.ISO_8859_1);
                }
            }
        }

        private final byte[] readExactly(InputStream input, int n) throws IOException {
            byte[] out = new byte[n];
            int off = 0;
            while (off < n) {
                int r = input.read(out, off, n - off);
                if (r < 0) {
                    throw new HttpProtocolException(400, "truncated body");
                }
                off += r;
            }
            return out;
        }

        private final String readLine(InputStream input) throws IOException {
            StringBuilder sb = new StringBuilder();
            do {
                int b = input.read();
                if (b < 0) {
                    throw new HttpProtocolException(400, "truncated chunk");
                }
                if (b == 10) {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return StringsKt.trimEnd(string, CharUtils.CR);
                }
                sb.append((char) b);
            } while (sb.length() <= 1024);
            throw new HttpProtocolException(400, "chunk line too long");
        }

        private final byte[] readChunked(InputStream input) throws IOException {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            while (true) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(readLine(input), ';', (String) null, 2, (Object) null)).toString(), 16);
                if (intOrNull == null) {
                    throw new HttpProtocolException(400, "bad chunk");
                }
                int size = intOrNull.intValue();
                if (size < 0 || size > 262144 - out.size()) {
                    throw new HttpProtocolException(413, "body too large");
                }
                if (size == 0) {
                    do {
                    } while (readLine(input).length() > 0);
                    byte[] byteArray = out.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    return byteArray;
                }
                out.write(readExactly(input, size));
                readLine(input);
            }
        }

        public final void write(OutputStream output, HttpResponse r, boolean close) throws IOException {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(r, "r");
            int status = r.getStatus();
            String str = (String) MiniHttpServer.REASONS.get(Integer.valueOf(r.getStatus()));
            if (str == null) {
                str = "Status";
            }
            StringBuilder head = new StringBuilder("HTTP/1.1 " + status + StringUtils.SPACE + str + "\r\n");
            for (Map.Entry<String, String> entry : r.getHeaders().entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                head.append(k).append(": ").append(v).append("\r\n");
            }
            head.append("Content-Length: ").append(r.getBody().length).append("\r\n");
            head.append("Cache-Control: no-store\r\n");
            if (close) {
                head.append("Connection: close\r\n");
            }
            head.append("\r\n");
            String string = head.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            output.write(bytes);
            output.write(r.getBody());
            output.flush();
        }
    }
}
