package com.openminis.app.agent.userask;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskResultStatus;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "ANSWERED", "OTHER", "DELEGATED", "APPROVED", "DENIED", "TIMEOUT", "DISMISSED", "UNAVAILABLE", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserAskResultStatus {
    ANSWERED("answered"),
    OTHER("other"),
    DELEGATED("delegated"),
    APPROVED("approved"),
    DENIED("denied"),
    TIMEOUT("timeout"),
    DISMISSED("dismissed"),
    UNAVAILABLE("unavailable");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    UserAskResultStatus(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskResultStatus$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserAskResultStatus parse(String raw) {
            Object obj = null;
            if (raw == null) {
                return null;
            }
            if (StringsKt.startsWith$default(raw, "timeout_", false, 2, (Object) null)) {
                return UserAskResultStatus.TIMEOUT;
            }
            if (Intrinsics.areEqual(raw, "approved_always")) {
                return UserAskResultStatus.APPROVED;
            }
            Iterable $this$firstOrNull$iv = UserAskResultStatus.getEntries();
            for (Object element$iv : $this$firstOrNull$iv) {
                UserAskResultStatus it = (UserAskResultStatus) element$iv;
                if (Intrinsics.areEqual(it.getWire(), raw)) {
                    obj = element$iv;
                    break;
                }
            }
            return (UserAskResultStatus) obj;
        }
    }

    public static EnumEntries<UserAskResultStatus> getEntries() {
        return $ENTRIES;
    }
}
