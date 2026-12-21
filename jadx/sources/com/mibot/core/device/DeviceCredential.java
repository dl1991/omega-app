package com.mibot.core.device;

import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00060\u0001j\u0002`\u0002:\u0001\u0014B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/device/DeviceCredential;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "kind", "Lcom/mibot/core/device/CredentialKind;", "value", "", "revision", "", "<init>", "(Lcom/mibot/core/device/CredentialKind;[CLjava/lang/String;)V", "getKind", "()Lcom/mibot/core/device/CredentialKind;", "getValue", "()[C", "getRevision", "()Ljava/lang/String;", AppAfterTask.CLOSE, "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceCredential implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CredentialKind kind;
    private final String revision;
    private final char[] value;

    public DeviceCredential(CredentialKind kind, char[] value, String revision) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(revision, "revision");
        this.kind = kind;
        this.value = value;
        this.revision = revision;
    }

    public /* synthetic */ DeviceCredential(CredentialKind credentialKind, char[] cArr, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(credentialKind, cArr, (i & 4) != 0 ? "" : str);
    }

    public final CredentialKind getKind() {
        return this.kind;
    }

    public final String getRevision() {
        return this.revision;
    }

    public final char[] getValue() {
        return this.value;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ArraysKt.fill$default(this.value, (char) 0, 0, 0, 6, (Object) null);
    }

    public String toString() {
        return "DeviceCredential(" + this.kind + ", redacted)";
    }

    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/device/DeviceCredential$Companion;", "", "<init>", "()V", "valid", "", "kind", "Lcom/mibot/core/device/CredentialKind;", "value", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: DeviceAccess.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CredentialKind.values().length];
                try {
                    iArr[CredentialKind.Pin.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[CredentialKind.Password.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean valid(CredentialKind kind, char[] value) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(value, "value");
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                    int length = value.length;
                    if (4 <= length && length < 17) {
                        int length2 = value.length;
                        int i = 0;
                        while (true) {
                            if (i < length2) {
                                char element$iv = value[i];
                                char it = ('0' > element$iv || element$iv >= ':') ? (char) 0 : (char) 1;
                                if (it == 0) {
                                    z = false;
                                } else {
                                    i++;
                                }
                            } else {
                                z = true;
                            }
                        }
                        if (z) {
                            return true;
                        }
                    }
                    return false;
                case 2:
                    int length3 = value.length;
                    if (4 <= length3 && length3 < 65) {
                        int length4 = value.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length4) {
                                char element$iv2 = value[i2];
                                char it2 = (' ' > element$iv2 || element$iv2 >= 127) ? (char) 0 : (char) 1;
                                if (it2 == 0) {
                                    z2 = false;
                                } else {
                                    i2++;
                                }
                            } else {
                                z2 = true;
                            }
                        }
                        if (z2) {
                            return true;
                        }
                    }
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
