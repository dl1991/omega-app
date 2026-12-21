package com.openminis.app.ui.chat;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UserAskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskCardPhase;", "", "<init>", "(Ljava/lang/String;I)V", "PENDING", "RESOLVED_LIVE", "RESOLVED_STORED", "STOPPED_STORED", "NOT_ASKED", "WAITING", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserAskCardPhase {
    PENDING,
    RESOLVED_LIVE,
    RESOLVED_STORED,
    STOPPED_STORED,
    NOT_ASKED,
    WAITING;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: UserAskCard.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskCardPhase$Companion;", "", "<init>", "()V", "resolve", "Lcom/openminis/app/ui/chat/UserAskCardPhase;", "livePending", "", "liveTerminal", "hasResults", "requestParses", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/ui/chat/ToolBlockStatus;", "callEnded", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: UserAskCard.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ToolBlockStatus.values().length];
                try {
                    iArr[ToolBlockStatus.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ToolBlockStatus.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ToolBlockStatus.CANCELLED.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserAskCardPhase resolve(boolean livePending, boolean liveTerminal, boolean hasResults, boolean requestParses, ToolBlockStatus status) {
            if (livePending) {
                return UserAskCardPhase.PENDING;
            }
            if (liveTerminal) {
                return UserAskCardPhase.RESOLVED_LIVE;
            }
            if (hasResults && requestParses) {
                return UserAskCardPhase.RESOLVED_STORED;
            }
            if (requestParses && status == ToolBlockStatus.CANCELLED) {
                return UserAskCardPhase.STOPPED_STORED;
            }
            return callEnded(status) ? UserAskCardPhase.NOT_ASKED : UserAskCardPhase.WAITING;
        }

        public final boolean callEnded(ToolBlockStatus status) {
            switch (status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return true;
                default:
                    return false;
            }
        }
    }

    public static EnumEntries<UserAskCardPhase> getEntries() {
        return $ENTRIES;
    }
}
