package com.openminis.app.ui.chat.share;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001c\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareSpacing;", "", "<init>", "()V", "ROW_GAP", "", "TURN_GAP", "edge", "Lcom/openminis/app/ui/chat/share/ChatShareSpacing$Edge;", "kind", "Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;", "isScheduledCard", "", "headerAbove", "speakers", "", "Lcom/openminis/app/ui/chat/share/ChatShareSpacing$Speaker;", "index", "", "gapBetween", "usageRowAbove", "followsUserRow", "previous", "Edge", "Speaker", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareSpacing {
    public static final int $stable = 0;
    public static final ChatShareSpacing INSTANCE = new ChatShareSpacing();
    public static final float ROW_GAP = 2.0f;
    public static final float TURN_GAP = 16.0f;

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ChatShareCell.Kind.values().length];
            try {
                iArr[ChatShareCell.Kind.USER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatShareCell.Kind.CALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Speaker.values().length];
            try {
                iArr2[Speaker.ASSISTANT.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[Speaker.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[Speaker.SKIPPED.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ChatShareSpacing() {
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareSpacing$Edge;", "", "<init>", "(Ljava/lang/String;I)V", "BUBBLE", "CARD", "REPLY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Edge {
        BUBBLE,
        CARD,
        REPLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Edge> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareSpacing$Speaker;", "", "<init>", "(Ljava/lang/String;I)V", "USER", "ASSISTANT", "SKIPPED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Speaker {
        USER,
        ASSISTANT,
        SKIPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Speaker> getEntries() {
            return $ENTRIES;
        }
    }

    public final Edge edge(ChatShareCell.Kind kind, boolean isScheduledCard) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return isScheduledCard ? Edge.CARD : Edge.BUBBLE;
            case 2:
                return Edge.CARD;
            default:
                return Edge.REPLY;
        }
    }

    public final boolean headerAbove(List<? extends Speaker> speakers, int index) {
        Intrinsics.checkNotNullParameter(speakers, "speakers");
        for (int i = index - 1; -1 < i; i--) {
            switch (WhenMappings.$EnumSwitchMapping$1[speakers.get(i).ordinal()]) {
                case 1:
                    return false;
                case 2:
                    return true;
                case 3:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    public final float gapBetween(boolean usageRowAbove, boolean headerAbove) {
        return (usageRowAbove ? 2.0f : 0.0f) + 2.0f + (headerAbove ? 16.0f : 0.0f);
    }

    public final boolean followsUserRow(Edge previous) {
        return previous == Edge.BUBBLE || previous == Edge.CARD;
    }
}
