package com.openminis.app.agent.userask;

import com.mibot.cap.web.WebDownloads;
import com.mibot.core.remote.RemoteStatus;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fj\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskState;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "PENDING", "ANSWERED", "TIMED_OUT", "DISMISSED", "CANCELLED", "isTerminal", "", "()Z", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserAskState {
    PENDING("pending"),
    ANSWERED("answered"),
    TIMED_OUT(WebDownloads.TIMED_OUT),
    DISMISSED("dismissed"),
    CANCELLED(RemoteStatus.CANCELLED);

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    UserAskState(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    public final boolean isTerminal() {
        return this != PENDING;
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskState$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/agent/userask/UserAskState;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserAskState parse(String raw) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = UserAskState.getEntries();
            Iterator<UserAskState> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                UserAskState it2 = (UserAskState) element$iv;
                if (Intrinsics.areEqual(it2.getWire(), raw)) {
                    return (UserAskState) element$iv;
                }
            }
            element$iv = null;
            return (UserAskState) element$iv;
        }
    }

    public static EnumEntries<UserAskState> getEntries() {
        return $ENTRIES;
    }
}
