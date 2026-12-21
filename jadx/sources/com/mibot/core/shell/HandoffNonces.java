package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HelperHandoff.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u001a\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/shell/HandoffNonces;", "", "store", "Lcom/mibot/core/shell/NonceStore;", "clock", "Lkotlin/Function0;", "", "wallClock", "random", "", "<init>", "(Lcom/mibot/core/shell/NonceStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "issueLaunch", "usbNonce", "matches", "", HelperHandoff.KEY_NONCE, "accept", "_resets", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "resets", "Lkotlinx/coroutines/flow/StateFlow;", "getResets", "()Lkotlinx/coroutines/flow/StateFlow;", "clear", "", "same", "a", "b", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandoffNonces {
    public static final long LAUNCH_TTL_MS = 30000;
    public static final long USB_TTL_MS = 86400000;
    private final MutableStateFlow<Integer> _resets;
    private final Function0<Long> clock;
    private final Function0<String> random;
    private final StateFlow<Integer> resets;
    private final NonceStore store;
    private final Function0<Long> wallClock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SecureRandom rng = new SecureRandom();

    public HandoffNonces(NonceStore store, Function0<Long> clock, Function0<Long> wallClock, Function0<String> random) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(wallClock, "wallClock");
        Intrinsics.checkNotNullParameter(random, "random");
        this.store = store;
        this.clock = clock;
        this.wallClock = wallClock;
        this.random = random;
        this._resets = StateFlowKt.MutableStateFlow(0);
        this.resets = FlowKt.asStateFlow(this._resets);
    }

    public /* synthetic */ HandoffNonces(NonceStore nonceStore, Function0 function0, Function0 function1, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nonceStore, function0, (i & 4) != 0 ? function0 : function1, (i & 8) != 0 ? new AnonymousClass1(INSTANCE) : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.mibot.core.shell.HandoffNonces$1, reason: invalid class name */
    /* JADX INFO: compiled from: HelperHandoff.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<String> {
        AnonymousClass1(Object obj) {
            super(0, obj, Companion.class, "randomNonce", "randomNonce()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((Companion) this.receiver).randomNonce();
        }
    }

    public final synchronized String issueLaunch() {
        String strInvoke;
        strInvoke = this.random.invoke();
        String it = strInvoke;
        this.store.save(NonceSlots.copy$default(this.store.load(), null, it, this.clock.invoke().longValue(), null, 0L, 25, null));
        return strInvoke;
    }

    public final synchronized String usbNonce() {
        NonceSlots s = this.store.load();
        long age = this.wallClock.invoke().longValue() - s.getUsbAt();
        if (s.getUsb() != null) {
            boolean z = false;
            if (0 <= age && age < 43200001) {
                z = true;
            }
            if (z) {
                return s.getUsb();
            }
        }
        String strInvoke = this.random.invoke();
        String it = strInvoke;
        this.store.save(NonceSlots.copy$default(s, null, null, 0L, it, this.wallClock.invoke().longValue(), 7, null));
        return strInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    public final synchronized boolean matches(String nonce) {
        boolean z = false;
        if (nonce == null) {
            return false;
        }
        NonceSlots s = this.store.load();
        long age = this.clock.invoke().longValue() - s.getLaunchAt();
        String launch = s.getLaunch();
        String str = null;
        if (launch == null) {
            launch = null;
        } else {
            if (!(0 <= age && age < 30001)) {
                launch = null;
            }
        }
        String usb = s.getUsb();
        if (usb != null) {
            long jLongValue = this.wallClock.invoke().longValue() - s.getUsbAt();
            if (0 <= jLongValue && jLongValue < 86400001) {
                z = true;
            }
            if (z) {
                str = usb;
            }
        }
        String usb2 = str;
        return same(nonce, s.getResume()) | same(nonce, launch) | same(nonce, usb2);
    }

    public final synchronized String accept(String nonce) {
        if (!matches(nonce)) {
            return null;
        }
        String strInvoke = this.random.invoke();
        String it = strInvoke;
        this.store.save(new NonceSlots(it, null, 0L, null, 0L, 30, null));
        return strInvoke;
    }

    public final StateFlow<Integer> getResets() {
        return this.resets;
    }

    public final synchronized void clear() {
        this.store.save(new NonceSlots(null, null, 0L, null, 0L, 31, null));
        MutableStateFlow<Integer> mutableStateFlow = this._resets;
        mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
    }

    private final boolean same(String a, String b) {
        if (b != null) {
            byte[] bytes = a.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bytes2 = b.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            if (MessageDigest.isEqual(bytes, bytes2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: HelperHandoff.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/shell/HandoffNonces$Companion;", "", "<init>", "()V", "LAUNCH_TTL_MS", "", "USB_TTL_MS", "rng", "Ljava/security/SecureRandom;", "randomNonce", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence randomNonce$lambda$0(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String randomNonce() {
            byte[] p0 = new byte[32];
            HandoffNonces.rng.nextBytes(p0);
            return ArraysKt.joinToString$default(p0, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.shell.HandoffNonces$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HandoffNonces.Companion.randomNonce$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }
    }
}
