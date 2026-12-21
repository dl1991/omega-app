package com.mibot.core.workspace;

import com.mibot.core.observation.ObservationKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FdSys.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\nB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/workspace/FdSysException;", "Ljava/io/IOException;", "kind", "Lcom/mibot/core/workspace/FdSysException$Kind;", "cause", "", "<init>", "(Lcom/mibot/core/workspace/FdSysException$Kind;Ljava/lang/Throwable;)V", "getKind", "()Lcom/mibot/core/workspace/FdSysException$Kind;", "Kind", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FdSysException extends IOException {
    private final Kind kind;

    /* JADX INFO: compiled from: FdSys.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/workspace/FdSysException$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_FOUND", "EXISTS", "LINK", "NOT_DIR", "NOT_FILE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        NOT_FOUND,
        EXISTS,
        LINK,
        NOT_DIR,
        NOT_FILE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FdSysException(Kind kind, Throwable cause) {
        super(kind.name(), cause);
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
    }

    public /* synthetic */ FdSysException(Kind kind, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(kind, (i & 2) != 0 ? null : th);
    }

    public final Kind getKind() {
        return this.kind;
    }
}
