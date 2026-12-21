package com.mibot.core.cap.web.cdp;

import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: WebSocket.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001,B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0017J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017J\u001a\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u001cJ\b\u0010#\u001a\u00020\u001cH\u0016J\u0018\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010(\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006-"}, d2 = {"Lcom/mibot/core/cap/web/cdp/WebSocketConnection;", "Ljava/io/Closeable;", "stream", "Lcom/mibot/core/cap/web/cdp/CdpStream;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "maxMessageBytes", "", "<init>", "(Lcom/mibot/core/cap/web/cdp/CdpStream;Ljava/io/InputStream;Ljava/io/OutputStream;I)V", "Ljava/io/DataInputStream;", "writeLock", "", "closeSent", "", "aborted", "value", "closeCode", "getCloseCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "", "closeReason", "getCloseReason", "()Ljava/lang/String;", "sendText", "", "text", "receive", "sendClose", "code", HelperHandoff.KEY_REASON, "abort", AppAfterTask.CLOSE, "writeFrame", "opcode", "payload", "", "writeFrameLocked", "protocolError", "", "what", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSocketConnection implements Closeable {
    public static final int CLOSE_NORMAL = 1000;
    public static final int CLOSE_NO_STATUS = 1005;
    public static final int CLOSE_PROTOCOL_ERROR = 1002;
    public static final int CLOSE_TOO_BIG = 1009;
    public static final int DEFAULT_MAX_MESSAGE_BYTES = 67108864;
    private static final String GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private static final int OP_BINARY = 2;
    private static final int OP_CLOSE = 8;
    private static final int OP_CONTINUATION = 0;
    private static final int OP_PING = 9;
    private static final int OP_PONG = 10;
    private static final int OP_TEXT = 1;
    private volatile boolean aborted;
    private volatile Integer closeCode;
    private volatile String closeReason;
    private volatile boolean closeSent;
    private final DataInputStream input;
    private final int maxMessageBytes;
    private final OutputStream output;
    private final CdpStream stream;
    private final Object writeLock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SecureRandom random = new SecureRandom();

    public /* synthetic */ WebSocketConnection(CdpStream cdpStream, InputStream inputStream, OutputStream outputStream, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpStream, inputStream, outputStream, i);
    }

    private WebSocketConnection(CdpStream stream, InputStream input, OutputStream output, int maxMessageBytes) {
        this.stream = stream;
        this.output = output;
        this.maxMessageBytes = maxMessageBytes;
        this.input = new DataInputStream(input);
        this.writeLock = new Object();
        this.closeReason = "";
    }

    public final Integer getCloseCode() {
        return this.closeCode;
    }

    public final String getCloseReason() {
        return this.closeReason;
    }

    public final void sendText(String text) throws WebSocketException {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.closeSent) {
            throw new WebSocketException("websocket closing", null, 2, null);
        }
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeFrame(1, bytes);
    }

    public final String receive() throws IOException {
        long len;
        int iIntValue;
        Object objM13175constructorimpl;
        ByteArrayOutputStream assembling = null;
        while (true) {
            int b0 = this.input.read();
            if (b0 < 0) {
                throw new WebSocketException("connection dropped", null, 2, null);
            }
            int b1 = this.input.readUnsignedByte();
            boolean fin = (b0 & 128) != 0;
            int opcode = b0 & 15;
            if ((b0 & 112) != 0) {
                protocolError("reserved bits set");
                throw new KotlinNothingValueException();
            }
            if ((b1 & 128) != 0) {
                protocolError("server frame is masked");
                throw new KotlinNothingValueException();
            }
            int l = b1 & 127;
            switch (l) {
                case 126:
                    len = this.input.readUnsignedShort();
                    break;
                case 127:
                    len = this.input.readLong();
                    if (len < 0) {
                        protocolError("bad frame length");
                        throw new KotlinNothingValueException();
                    }
                    break;
                default:
                    len = l;
                    break;
            }
            if (opcode < 8) {
                switch (opcode) {
                    case 0:
                        if (assembling == null) {
                            protocolError("unexpected continuation");
                            throw new KotlinNothingValueException();
                        }
                        break;
                    case 1:
                    case 2:
                        if (assembling != null) {
                            protocolError("new message inside fragmented message");
                            throw new KotlinNothingValueException();
                        }
                        break;
                    default:
                        protocolError("unknown opcode " + opcode);
                        throw new KotlinNothingValueException();
                }
                long total = (assembling != null ? assembling.size() : 0L) + len;
                if (total > this.maxMessageBytes) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        WebSocketConnection $this$receive_u24lambda_u244 = this;
                        sendClose$default($this$receive_u24lambda_u244, 1009, null, 2, null);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    abort();
                    throw new WebSocketException("message larger than " + this.maxMessageBytes + " bytes", null, 2, null);
                }
                byte[] payload = new byte[(int) len];
                this.input.readFully(payload);
                if (fin && assembling == null) {
                    return new String(payload, Charsets.UTF_8);
                }
                if (assembling == null) {
                    assembling = new ByteArrayOutputStream(Math.max(payload.length * 2, 1024));
                }
                assembling.write(payload);
                if (fin) {
                    byte[] byteArray = assembling.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    return new String(byteArray, Charsets.UTF_8);
                }
            } else {
                if (!fin || len > 125) {
                    protocolError("bad control frame");
                    throw new KotlinNothingValueException();
                }
                byte[] it = new byte[(int) len];
                this.input.readFully(it);
                switch (opcode) {
                    case 8:
                        if (it.length >= 2) {
                            this.closeCode = Integer.valueOf(((it[0] & 255) << 8) | (it[1] & 255));
                            this.closeReason = new String(ArraysKt.copyOfRange(it, 2, it.length), Charsets.UTF_8);
                        } else {
                            this.closeCode = 1005;
                        }
                        if (!this.closeSent) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                WebSocketConnection $this$receive_u24lambda_u243 = this;
                                if (it.length >= 2) {
                                    Integer num = $this$receive_u24lambda_u243.closeCode;
                                    Intrinsics.checkNotNull(num);
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 1000;
                                }
                                sendClose$default($this$receive_u24lambda_u243, iIntValue, null, 2, null);
                                Result.m13175constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            break;
                        }
                        abort();
                        return null;
                    case 9:
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            WebSocketConnection $this$receive_u24lambda_u242 = this;
                            $this$receive_u24lambda_u242.writeFrame(10, it);
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                        }
                        Result.m13174boximpl(objM13175constructorimpl);
                        break;
                    case 10:
                        break;
                    default:
                        protocolError("unknown opcode " + opcode);
                        throw new KotlinNothingValueException();
                }
            }
        }
    }

    public static /* synthetic */ void sendClose$default(WebSocketConnection webSocketConnection, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1000;
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        webSocketConnection.sendClose(i, str);
    }

    public final void sendClose(int code, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        byte[] it = reason.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(it, "getBytes(...)");
        if (it.length > 123) {
            byte[] bArrCopyOf = Arrays.copyOf(it, 123);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            it = bArrCopyOf;
        }
        synchronized (this.writeLock) {
            if (this.closeSent) {
                return;
            }
            this.closeSent = true;
            writeFrameLocked(8, ArraysKt.plus(new byte[]{(byte) (code >> 8), (byte) code}, it));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void abort() {
        this.aborted = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebSocketConnection $this$abort_u24lambda_u248 = this;
            $this$abort_u24lambda_u248.stream.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.aborted) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebSocketConnection $this$close_u24lambda_u249 = this;
                sendClose$default($this$close_u24lambda_u249, 0, null, 3, null);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        abort();
    }

    private final void writeFrame(int opcode, byte[] payload) {
        synchronized (this.writeLock) {
            writeFrameLocked(opcode, payload);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void writeFrameLocked(int opcode, byte[] payload) throws IOException {
        int h;
        int h2;
        int n = payload.length;
        byte[] header = new byte[14];
        int h3 = 0 + 1;
        header[0] = (byte) (opcode | 128);
        if (n <= 125) {
            header[h3] = (byte) (n | 128);
            h = h3 + 1;
        } else if (n <= 65535) {
            int h4 = h3 + 1;
            header[h3] = -2;
            int h5 = h4 + 1;
            header[h4] = (byte) (n >> 8);
            header[h5] = (byte) n;
            h = h5 + 1;
        } else {
            int h6 = h3 + 1;
            header[h3] = -1;
            int shift = 56;
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(56, 0, -8);
            if (progressionLastElement <= 56) {
                while (true) {
                    h2 = h6 + 1;
                    header[h6] = (byte) (((long) n) >> shift);
                    if (shift == progressionLastElement) {
                        break;
                    }
                    shift -= 8;
                    h6 = h2;
                }
                h = h2;
            } else {
                h = h6;
            }
        }
        byte[] it = new byte[4];
        random.nextBytes(it);
        ArraysKt.copyInto$default(it, header, h, 0, 0, 12, (Object) null);
        int h7 = h + 4;
        byte[] masked = new byte[n];
        for (int i = 0; i < n; i++) {
            masked[i] = (byte) (payload[i] ^ it[i & 3]);
        }
        this.output.write(header, 0, h7);
        this.output.write(masked);
        this.output.flush();
    }

    private final Void protocolError(String what) throws WebSocketException {
        try {
            Result.Companion companion = Result.INSTANCE;
            WebSocketConnection $this$protocolError_u24lambda_u2412 = this;
            sendClose$default($this$protocolError_u24lambda_u2412, 1002, null, 2, null);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        abort();
        throw new WebSocketException("websocket protocol error: " + what, null, 2, null);
    }

    /* JADX INFO: compiled from: WebSocket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011J*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/cap/web/cdp/WebSocketConnection$Companion;", "", "<init>", "()V", "DEFAULT_MAX_MESSAGE_BYTES", "", "CLOSE_NORMAL", "CLOSE_PROTOCOL_ERROR", "CLOSE_NO_STATUS", "CLOSE_TOO_BIG", "OP_CONTINUATION", "OP_TEXT", "OP_BINARY", "OP_CLOSE", "OP_PING", "OP_PONG", "GUID", "", "random", "Ljava/security/SecureRandom;", "acceptFor", "key", "connect", "Lcom/mibot/core/cap/web/cdp/WebSocketConnection;", "stream", "Lcom/mibot/core/cap/web/cdp/CdpStream;", "path", "host", "maxMessageBytes", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String acceptFor(String key) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(key, "key");
            Base64.Encoder encoder = Base64.getEncoder();
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
            byte[] bytes = (key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = encoder.encodeToString(messageDigest.digest(bytes));
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public static /* synthetic */ WebSocketConnection connect$default(Companion companion, CdpStream cdpStream, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str2 = "localhost";
            }
            if ((i2 & 8) != 0) {
                i = 67108864;
            }
            return companion.connect(cdpStream, str, str2, i);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0139  */
        public final WebSocketConnection connect(CdpStream stream, String path, String host, int maxMessageBytes) throws WebSocketException {
            Iterable iterableSplit$default;
            boolean z;
            Intrinsics.checkNotNullParameter(stream, "stream");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(host, "host");
            try {
                Base64.Encoder encoder = Base64.getEncoder();
                byte[] it = new byte[16];
                WebSocketConnection.random.nextBytes(it);
                String key = encoder.encodeToString(it);
                String req = "GET " + path + " HTTP/1.1\r\nHost: " + host + "\r\nUpgrade: websocket\r\nConnection: Upgrade\r\nSec-WebSocket-Key: " + key + "\r\nSec-WebSocket-Version: 13\r\n\r\n";
                OutputStream output = stream.getOutput();
                byte[] bytes = req.getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                output.write(bytes);
                stream.getOutput().flush();
                InputStream input = stream.getInput();
                BufferedInputStream input2 = input instanceof BufferedInputStream ? (BufferedInputStream) input : new BufferedInputStream(input, 65536);
                String status = Http.INSTANCE.readLine(input2);
                if (status == null) {
                    throw new WebSocketException("no handshake response", null, 2, null);
                }
                String str = status;
                boolean z2 = true;
                if (!Intrinsics.areEqual(CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) str, new char[]{' '}, false, 0, 6, (Object) null), 1), "101")) {
                    throw new WebSocketException("handshake rejected: " + status, null, 2, null);
                }
                Map<String, String> headers = Http.INSTANCE.readHeaders(input2);
                if (StringsKt.equals(headers.get("upgrade"), "websocket", true)) {
                    String str2 = headers.get("connection");
                    if (str2 == null || (iterableSplit$default = StringsKt.split$default((CharSequence) str2, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null)) == null) {
                        z2 = false;
                    } else {
                        Iterable $this$none$iv = iterableSplit$default;
                        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                            Iterator it2 = $this$none$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Object element$iv = it2.next();
                                    if (StringsKt.equals(StringsKt.trim((CharSequence) element$iv).toString(), "upgrade", true)) {
                                        z = false;
                                        break;
                                    }
                                } else {
                                    z = true;
                                    break;
                                }
                            }
                        } else {
                            z = true;
                        }
                        if (z) {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        String str3 = headers.get("sec-websocket-accept");
                        Intrinsics.checkNotNull(key);
                        if (!Intrinsics.areEqual(str3, acceptFor(key))) {
                            throw new WebSocketException("bad Sec-WebSocket-Accept", null, 2, null);
                        }
                        if (headers.get("sec-websocket-extensions") != null) {
                            throw new WebSocketException("unexpected websocket extension", null, 2, null);
                        }
                        return new WebSocketConnection(stream, input2, stream.getOutput(), maxMessageBytes, null);
                    }
                }
                throw new WebSocketException("handshake missing upgrade headers", null, 2, null);
            } catch (IOException e) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    stream.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                WebSocketException webSocketException = e instanceof WebSocketException ? (WebSocketException) e : null;
                if (webSocketException != null) {
                    throw webSocketException;
                }
                throw new WebSocketException("handshake failed: " + e.getMessage(), e);
            }
        }
    }
}
