package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbConnection.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\fB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/mibot/core/adb/AdbConnectionException;", "Ljava/io/IOException;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/adb/AdbConnectionException$Reason;", "message", "", "cause", "", "<init>", "(Lcom/mibot/core/adb/AdbConnectionException$Reason;Ljava/lang/String;Ljava/lang/Throwable;)V", "getReason", "()Lcom/mibot/core/adb/AdbConnectionException$Reason;", "Reason", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbConnectionException extends IOException {
    private final Reason reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdbConnectionException(Reason reason, String message, Throwable cause) {
        super(message, cause);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(message, "message");
        this.reason = reason;
    }

    public /* synthetic */ AdbConnectionException(Reason reason, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reason, str, (i & 4) != 0 ? null : th);
    }

    public final Reason getReason() {
        return this.reason;
    }

    /* JADX INFO: compiled from: AdbConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/adb/AdbConnectionException$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_LOCAL", "CONNECT_FAILED", "TLS_FAILED", "UNAUTHORIZED", "PROTOCOL", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Reason {
        NOT_LOCAL,
        CONNECT_FAILED,
        TLS_FAILED,
        UNAUTHORIZED,
        PROTOCOL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }
}
