package com.mibot.core.adb;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PairingAuth.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/adb/PairingAuth;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/mibot/core/adb/Spake2$Role;", HintConstants.AUTOFILL_HINT_PASSWORD, "", "seed", "<init>", "(Lcom/mibot/core/adb/Spake2$Role;[B[B)V", "spake", "Lcom/mibot/core/adb/Spake2;", "message", "getMessage", "()[B", "cipher", "Lcom/mibot/core/adb/PairingCipher;", "initCipher", "", "theirMessage", "encrypt", "data", "decrypt", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingAuth {
    private static final byte[] CLIENT_NAME;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] SERVER_NAME;
    private PairingCipher cipher;
    private final byte[] message;
    private final Spake2 spake;

    public /* synthetic */ PairingAuth(Spake2.Role role, byte[] bArr, byte[] bArr2, DefaultConstructorMarker defaultConstructorMarker) {
        this(role, bArr, bArr2);
    }

    private PairingAuth(Spake2.Role role, byte[] password, byte[] seed) {
        this.spake = role == Spake2.Role.ALICE ? new Spake2(role, CLIENT_NAME, SERVER_NAME) : new Spake2(role, SERVER_NAME, CLIENT_NAME);
        Spake2 spake2 = this.spake;
        this.message = seed == null ? spake2.generateMessage(password, new SecureRandom()) : spake2.generateMessage$core(password, seed);
    }

    public final byte[] getMessage() {
        return this.message;
    }

    public final void initCipher(byte[] theirMessage) {
        Intrinsics.checkNotNullParameter(theirMessage, "theirMessage");
        if (!(this.cipher == null)) {
            throw new IllegalStateException("Check failed.");
        }
        this.cipher = new PairingCipher(this.spake.processMessage(theirMessage));
    }

    public final byte[] encrypt(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        PairingCipher pairingCipher = this.cipher;
        if (pairingCipher != null) {
            return pairingCipher.encrypt(data);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final byte[] decrypt(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        PairingCipher pairingCipher = this.cipher;
        if (pairingCipher != null) {
            return pairingCipher.decrypt(data);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: compiled from: PairingAuth.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000fJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/adb/PairingAuth$Companion;", "", "<init>", "()V", "CLIENT_NAME", "", "getCLIENT_NAME", "()[B", "SERVER_NAME", "getSERVER_NAME", "client", "Lcom/mibot/core/adb/PairingAuth;", HintConstants.AUTOFILL_HINT_PASSWORD, "server", "seed", "client$core", "server$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] getCLIENT_NAME() {
            return PairingAuth.CLIENT_NAME;
        }

        public final byte[] getSERVER_NAME() {
            return PairingAuth.SERVER_NAME;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final PairingAuth client(byte[] password) {
            Intrinsics.checkNotNullParameter(password, "password");
            return new PairingAuth(Spake2.Role.ALICE, password, null, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final PairingAuth server(byte[] password) {
            Intrinsics.checkNotNullParameter(password, "password");
            return new PairingAuth(Spake2.Role.BOB, password, null, 0 == true ? 1 : 0);
        }

        public final PairingAuth client$core(byte[] password, byte[] seed) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(seed, "seed");
            return new PairingAuth(Spake2.Role.ALICE, password, seed, null);
        }

        public final PairingAuth server$core(byte[] password, byte[] seed) {
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(seed, "seed");
            return new PairingAuth(Spake2.Role.BOB, password, seed, null);
        }
    }

    static {
        byte[] bytes = "adb pair client\u0000".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        CLIENT_NAME = bytes;
        byte[] bytes2 = "adb pair server\u0000".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        SERVER_NAME = bytes2;
    }
}
