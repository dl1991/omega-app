package com.openminis.app.config.audit;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigAuditEntry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditActor;", "", "raw", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "AGENT", "USER", "AGENT_REVERT", "USER_REVERT", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ConfigAuditActor {
    AGENT("agent"),
    USER("user"),
    AGENT_REVERT("agent-revert"),
    USER_REVERT("user-revert");

    private final String raw;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    ConfigAuditActor(String raw) {
        this.raw = raw;
    }

    public final String getRaw() {
        return this.raw;
    }

    /* JADX INFO: compiled from: ConfigAuditEntry.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditActor$Companion;", "", "<init>", "()V", "fromRaw", "Lcom/openminis/app/config/audit/ConfigAuditActor;", "s", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001e  */
        /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
        public final ConfigAuditActor fromRaw(String s) {
            for (ConfigAuditActor configAuditActor : ConfigAuditActor.values()) {
                if (Intrinsics.areEqual(configAuditActor.getRaw(), s)) {
                    if (configAuditActor == null) {
                        return ConfigAuditActor.AGENT;
                    }
                    return configAuditActor;
                }
            }
            configAuditActor = null;
            if (configAuditActor == null) {
                return ConfigAuditActor.AGENT;
            }
            return configAuditActor;
        }
    }

    public static EnumEntries<ConfigAuditActor> getEntries() {
        return $ENTRIES;
    }
}
