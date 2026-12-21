package com.mibot.core.adb;

import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.PastedTextBufferKt;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import javax.crypto.AEADBadTagException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: AdbPairing.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/adb/AdbPairing;", "", "tls", "Lcom/mibot/core/adb/AdbTls;", "<init>", "(Lcom/mibot/core/adb/AdbTls;)V", "pair", "Lcom/mibot/core/adb/AdbPeerInfo;", "host", "", "port", "", "code", "timeoutMs", "exchange", "socket", "Ljavax/net/ssl/SSLSocket;", "protocol", "Lcom/mibot/core/adb/AdbPairingException;", NotificationCompat.CATEGORY_MESSAGE, "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbPairing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXPORT_LABEL = "adb-label\u0000";
    public static final int EXPORT_LENGTH = 64;
    public static final int MAX_PAYLOAD = 16384;
    public static final byte PEER_DEVICE_GUID = 1;
    public static final int PEER_INFO_SIZE = 8192;
    public static final byte PEER_RSA_PUB_KEY = 0;
    public static final byte TYPE_PEER_INFO = 1;
    public static final byte TYPE_SPAKE2 = 0;
    public static final byte VERSION = 1;
    private final AdbTls tls;

    public AdbPairing(AdbTls tls) {
        Intrinsics.checkNotNullParameter(tls, "tls");
        this.tls = tls;
    }

    public static /* synthetic */ AdbPeerInfo pair$default(AdbPairing adbPairing, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = PastedTextBufferKt.PASTE_AS_FILE_THRESHOLD;
        }
        return adbPairing.pair(str, i, str2, i2);
    }

    public final AdbPeerInfo pair(String host, int port, String code, int timeoutMs) throws Exception {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(code, "code");
        InetSocketAddress target = AdbHosts.INSTANCE.ownSocketAddress(host, port);
        if (target == null) {
            throw new AdbPairingException(AdbPairingException.Reason.NOT_LOCAL, "refusing to pair with " + host + ": adb is only reachable on this device", null, 4, null);
        }
        try {
            try {
                SSLSocket socket = this.tls.connect(target, timeoutMs);
                SSLSocket sSLSocket = socket;
                try {
                    SSLSocket it = sSLSocket;
                    AdbPeerInfo adbPeerInfoExchange = exchange(it, code);
                    CloseableKt.closeFinally(sSLSocket, null);
                    return adbPeerInfoExchange;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(sSLSocket, th);
                        throw th2;
                    }
                }
            } catch (SSLException e) {
                e = e;
                throw new AdbPairingException(AdbPairingException.Reason.TLS_FAILED, "TLS handshake failed", e);
            } catch (IOException e2) {
                e = e2;
                throw new AdbPairingException(AdbPairingException.Reason.CONNECT_FAILED, "cannot connect to " + host + ":" + port, e);
            }
        } catch (SSLException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
    }

    private final AdbPeerInfo exchange(SSLSocket socket, String code) throws IOException {
        byte[] packet;
        byte[] exported = this.tls.exportKeyingMaterial(socket, EXPORT_LABEL, 64);
        PairingAuth.Companion companion = PairingAuth.INSTANCE;
        byte[] bytes = code.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        PairingAuth auth = companion.client(ArraysKt.plus(bytes, exported));
        DataInputStream input = new DataInputStream(socket.getInputStream());
        OutputStream output = socket.getOutputStream();
        Companion companion2 = INSTANCE;
        Intrinsics.checkNotNull(output);
        companion2.writePacket(output, (byte) 0, auth.getMessage());
        byte[] theirMsg = INSTANCE.readPacket(input, (byte) 0);
        if (theirMsg == null) {
            throw protocol("connection closed before key exchange");
        }
        try {
            auth.initCipher(theirMsg);
            byte[] info = new byte[8192];
            info[0] = 0;
            byte[] key = this.tls.getIdentity().getAdbPublicKey().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(key, "getBytes(...)");
            if (!(key.length < 8191)) {
                throw new IllegalStateException("Check failed.");
            }
            System.arraycopy(key, 0, info, 1, key.length);
            INSTANCE.writePacket(output, (byte) 1, auth.encrypt(info));
            try {
                packet = INSTANCE.readPacket(input, (byte) 1);
            } catch (IOException e) {
                if (e instanceof AdbPairingException) {
                    throw e;
                }
                packet = null;
            }
            if (packet == null) {
                throw new AdbPairingException(AdbPairingException.Reason.WRONG_CODE, "device closed the connection (wrong pairing code?)", null, 4, null);
            }
            byte[] sealed = packet;
            try {
                byte[] plain = auth.decrypt(sealed);
                if (plain.length != 8192) {
                    throw protocol("peer info has " + plain.length + " bytes");
                }
                int end = 1;
                while (end < plain.length && plain[end] != 0) {
                    end++;
                }
                return new AdbPeerInfo(plain[0] & 255, new String(plain, 1, end - 1, Charsets.UTF_8));
            } catch (AEADBadTagException e2) {
                throw new AdbPairingException(AdbPairingException.Reason.WRONG_CODE, "cannot decrypt device info (wrong pairing code?)", e2);
            }
        } catch (IllegalArgumentException e3) {
            throw protocol("bad key exchange message: " + e3.getMessage());
        }
    }

    private final AdbPairingException protocol(String msg) {
        return new AdbPairingException(AdbPairingException.Reason.PROTOCOL, msg, null, 4, null);
    }

    /* JADX INFO: compiled from: AdbPairing.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/adb/AdbPairing$Companion;", "", "<init>", "()V", "EXPORT_LABEL", "", "EXPORT_LENGTH", "", "PEER_INFO_SIZE", "MAX_PAYLOAD", "VERSION", "", "TYPE_SPAKE2", "TYPE_PEER_INFO", "PEER_RSA_PUB_KEY", "PEER_DEVICE_GUID", "writePacket", "", "out", "Ljava/io/OutputStream;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "payload", "", "readPacket", "input", "Ljava/io/DataInputStream;", "expectedType", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void writePacket(OutputStream out, byte type, byte[] payload) throws IOException {
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(payload, "payload");
            byte[] header = ByteBuffer.allocate(6).put((byte) 1).put(type).putInt(payload.length).array();
            Intrinsics.checkNotNull(header);
            out.write(ArraysKt.plus(header, payload));
            out.flush();
        }

        public final byte[] readPacket(DataInputStream input, byte expectedType) throws IOException {
            Intrinsics.checkNotNullParameter(input, "input");
            byte[] header = new byte[6];
            try {
                input.readFully(header);
                ByteBuffer bb = ByteBuffer.wrap(header);
                byte version = bb.get();
                byte type = bb.get();
                int len = bb.getInt();
                if (version != 1) {
                    throw new AdbPairingException(AdbPairingException.Reason.PROTOCOL, "unsupported pairing version " + ((int) version), null, 4, null);
                }
                if (type != expectedType) {
                    throw new AdbPairingException(AdbPairingException.Reason.PROTOCOL, "unexpected packet type " + ((int) type), null, 4, null);
                }
                if (len <= 0 || len > 16384) {
                    throw new AdbPairingException(AdbPairingException.Reason.PROTOCOL, "bad payload size " + len, null, 4, null);
                }
                byte[] it = new byte[len];
                input.readFully(it);
                return it;
            } catch (EOFException e) {
                return null;
            }
        }
    }
}
