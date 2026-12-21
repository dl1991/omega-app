package com.openminis.app.agent.userask;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskDismissReason;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "SUPERSEDED_BY_USER_MESSAGE", "USER_CLOSED_CARD", "STOPPED", "REPLACED_BY_NEW_ASK", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserAskDismissReason {
    SUPERSEDED_BY_USER_MESSAGE("superseded_by_user_message"),
    USER_CLOSED_CARD("user_closed_card"),
    STOPPED("stopped"),
    REPLACED_BY_NEW_ASK("replaced_by_new_ask");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    UserAskDismissReason(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskDismissReason$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/agent/userask/UserAskDismissReason;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserAskDismissReason parse(String raw) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = UserAskDismissReason.getEntries();
            Iterator<UserAskDismissReason> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                UserAskDismissReason it2 = (UserAskDismissReason) element$iv;
                if (Intrinsics.areEqual(it2.getWire(), raw)) {
                    return (UserAskDismissReason) element$iv;
                }
            }
            element$iv = null;
            return (UserAskDismissReason) element$iv;
        }
    }

    public static EnumEntries<UserAskDismissReason> getEntries() {
        return $ENTRIES;
    }
}
