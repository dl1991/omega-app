package com.openminis.app.notification;

import com.openminis.app.ui.chat.ChatMessage;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackgroundTurnOutcome.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/openminis/app/notification/BackgroundTurnOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "FAILED", "INTERRUPTED", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BackgroundTurnOutcome {
    COMPLETED,
    FAILED,
    INTERRUPTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: BackgroundTurnOutcome.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/notification/BackgroundTurnOutcome$Companion;", "", "<init>", "()V", "decide", "Lcom/openminis/app/notification/BackgroundTurnOutcome;", "streamError", "", "turnError", "canResume", "userStopped", "currentTurnError", "", "messages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BackgroundTurnOutcome decide(boolean streamError, boolean turnError, boolean canResume, boolean userStopped) {
            if (streamError || turnError) {
                return BackgroundTurnOutcome.FAILED;
            }
            if (canResume || userStopped) {
                return BackgroundTurnOutcome.INTERRUPTED;
            }
            return BackgroundTurnOutcome.COMPLETED;
        }

        public final String currentTurnError(List<ChatMessage> messages) {
            int iNextIndex;
            Intrinsics.checkNotNullParameter(messages, "messages");
            ListIterator<ChatMessage> listIterator = messages.listIterator(messages.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    ChatMessage it = listIterator.previous();
                    if (Intrinsics.areEqual(it.getRole(), "user") && !it.isQueued()) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            int lastSent = iNextIndex;
            int size = messages.size() - 1;
            if (size >= 0) {
                do {
                    int i = size;
                    size--;
                    if (i <= lastSent) {
                        break;
                    }
                    ChatMessage m = messages.get(i);
                    if (Intrinsics.areEqual(m.getRole(), "assistant")) {
                        String it2 = m.getError();
                        if (it2 == null || StringsKt.isBlank(it2)) {
                            return null;
                        }
                        return it2;
                    }
                } while (size >= 0);
            }
            return null;
        }
    }

    public static EnumEntries<BackgroundTurnOutcome> getEntries() {
        return $ENTRIES;
    }
}
