package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.navigation.Routes;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeepOpen.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/cap/web/KeptPageClose;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "Expired", "Memory", "Crashed", "User", "Replaced", "AppExit", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum KeptPageClose {
    Expired("expired"),
    Memory(Routes.MEMORY),
    Crashed("crashed"),
    User("user"),
    Replaced("replaced"),
    AppExit("app_exit");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    KeptPageClose(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: KeepOpen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/web/KeptPageClose$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/cap/web/KeptPageClose;", "wire", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KeptPageClose of(String wire) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = KeptPageClose.getEntries();
            Iterator<KeptPageClose> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                KeptPageClose it2 = (KeptPageClose) element$iv;
                if (Intrinsics.areEqual(it2.getWire(), wire)) {
                    return (KeptPageClose) element$iv;
                }
            }
            element$iv = null;
            return (KeptPageClose) element$iv;
        }
    }

    public static EnumEntries<KeptPageClose> getEntries() {
        return $ENTRIES;
    }
}
