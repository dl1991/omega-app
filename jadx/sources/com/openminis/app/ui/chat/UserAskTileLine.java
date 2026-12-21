package com.openminis.app.ui.chat;

import androidx.core.app.NotificationCompat;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.agent.userask.UserAskResultStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskTile.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine;", "", "kind", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "text", "", "maxLines", "", "<init>", "(Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;Ljava/lang/String;I)V", "getKind", "()Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "getText", "()Ljava/lang/String;", "getMaxLines", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskTileLine {
    public static final int $stable = 0;
    private final Kind kind;
    private final int maxLines;
    private final String text;

    public static /* synthetic */ UserAskTileLine copy$default(UserAskTileLine userAskTileLine, Kind kind, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            kind = userAskTileLine.kind;
        }
        if ((i2 & 2) != 0) {
            str = userAskTileLine.text;
        }
        if ((i2 & 4) != 0) {
            i = userAskTileLine.maxLines;
        }
        return userAskTileLine.copy(kind, str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    public final UserAskTileLine copy(Kind kind, String text, int maxLines) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        return new UserAskTileLine(kind, text, maxLines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskTileLine)) {
            return false;
        }
        UserAskTileLine userAskTileLine = (UserAskTileLine) other;
        return Intrinsics.areEqual(this.kind, userAskTileLine.kind) && Intrinsics.areEqual(this.text, userAskTileLine.text) && this.maxLines == userAskTileLine.maxLines;
    }

    public int hashCode() {
        return (((this.kind.hashCode() * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.maxLines);
    }

    public String toString() {
        return "UserAskTileLine(kind=" + this.kind + ", text=" + this.text + ", maxLines=" + this.maxLines + ")";
    }

    /* JADX INFO: compiled from: UserAskTile.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "", "<init>", "()V", "Question", "Command", "Impact", "Topic", "Option", "Answer", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Answer;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Command;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Impact;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Option;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Question;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Topic;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Kind {
        public static final int $stable = 0;

        public /* synthetic */ Kind(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: UserAskTile.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Question;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Question extends Kind {
            public static final int $stable = 0;
            public static final Question INSTANCE = new Question();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Question)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1874114672;
            }

            public String toString() {
                return "Question";
            }

            private Question() {
                super(null);
            }
        }

        private Kind() {
        }

        /* JADX INFO: compiled from: UserAskTile.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Command;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Command extends Kind {
            public static final int $stable = 0;
            public static final Command INSTANCE = new Command();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Command)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1897379425;
            }

            public String toString() {
                return "Command";
            }

            private Command() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: UserAskTile.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Impact;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Impact extends Kind {
            public static final int $stable = 0;
            public static final Impact INSTANCE = new Impact();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Impact)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1569903760;
            }

            public String toString() {
                return "Impact";
            }

            private Impact() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: UserAskTile.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Topic;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Topic extends Kind {
            public static final int $stable = 0;
            public static final Topic INSTANCE = new Topic();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Topic)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 513765829;
            }

            public String toString() {
                return "Topic";
            }

            private Topic() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: UserAskTile.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Option;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", "marker", "", UiStates.SELECTED, "", "<init>", "(Ljava/lang/String;Z)V", "getMarker", "()Ljava/lang/String;", "getSelected", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Option extends Kind {
            public static final int $stable = 0;
            private final String marker;
            private final boolean selected;

            public static /* synthetic */ Option copy$default(Option option, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = option.marker;
                }
                if ((i & 2) != 0) {
                    z = option.selected;
                }
                return option.copy(str, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMarker() {
                return this.marker;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getSelected() {
                return this.selected;
            }

            public final Option copy(String marker, boolean selected) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                return new Option(marker, selected);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Option)) {
                    return false;
                }
                Option option = (Option) other;
                return Intrinsics.areEqual(this.marker, option.marker) && this.selected == option.selected;
            }

            public int hashCode() {
                return (this.marker.hashCode() * 31) + Boolean.hashCode(this.selected);
            }

            public String toString() {
                return "Option(marker=" + this.marker + ", selected=" + this.selected + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Option(String marker, boolean selected) {
                super(null);
                Intrinsics.checkNotNullParameter(marker, "marker");
                this.marker = marker;
                this.selected = selected;
            }

            public final String getMarker() {
                return this.marker;
            }

            public final boolean getSelected() {
                return this.selected;
            }
        }

        /* JADX INFO: compiled from: UserAskTile.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileLine$Kind$Answer;", "Lcom/openminis/app/ui/chat/UserAskTileLine$Kind;", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "muted", "", "<init>", "(Lcom/openminis/app/agent/userask/UserAskResultStatus;Z)V", "getStatus", "()Lcom/openminis/app/agent/userask/UserAskResultStatus;", "getMuted", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Answer extends Kind {
            public static final int $stable = 0;
            private final boolean muted;
            private final UserAskResultStatus status;

            public static /* synthetic */ Answer copy$default(Answer answer, UserAskResultStatus userAskResultStatus, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    userAskResultStatus = answer.status;
                }
                if ((i & 2) != 0) {
                    z = answer.muted;
                }
                return answer.copy(userAskResultStatus, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAskResultStatus getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getMuted() {
                return this.muted;
            }

            public final Answer copy(UserAskResultStatus status, boolean muted) {
                Intrinsics.checkNotNullParameter(status, "status");
                return new Answer(status, muted);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Answer)) {
                    return false;
                }
                Answer answer = (Answer) other;
                return this.status == answer.status && this.muted == answer.muted;
            }

            public int hashCode() {
                return (this.status.hashCode() * 31) + Boolean.hashCode(this.muted);
            }

            public String toString() {
                return "Answer(status=" + this.status + ", muted=" + this.muted + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Answer(UserAskResultStatus status, boolean muted) {
                super(null);
                Intrinsics.checkNotNullParameter(status, "status");
                this.status = status;
                this.muted = muted;
            }

            public final boolean getMuted() {
                return this.muted;
            }

            public final UserAskResultStatus getStatus() {
                return this.status;
            }
        }
    }

    public UserAskTileLine(Kind kind, String text, int maxLines) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        this.kind = kind;
        this.text = text;
        this.maxLines = maxLines;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    public final String getText() {
        return this.text;
    }
}
