package com.openminis.app.ui.chat;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskTile.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/chat/UserAskTileContent;", "", ChatSearchUnits.TITLE, "Lcom/openminis/app/ui/chat/UserAskTileTitle;", "header", "", "trailing", "lines", "", "Lcom/openminis/app/ui/chat/UserAskTileLine;", "<init>", "(Lcom/openminis/app/ui/chat/UserAskTileTitle;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Lcom/openminis/app/ui/chat/UserAskTileTitle;", "getHeader", "()Ljava/lang/String;", "getTrailing", "getLines", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskTileContent {
    public static final int $stable = 8;
    private final String header;
    private final List<UserAskTileLine> lines;
    private final UserAskTileTitle title;
    private final String trailing;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserAskTileContent copy$default(UserAskTileContent userAskTileContent, UserAskTileTitle userAskTileTitle, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            userAskTileTitle = userAskTileContent.title;
        }
        if ((i & 2) != 0) {
            str = userAskTileContent.header;
        }
        if ((i & 4) != 0) {
            str2 = userAskTileContent.trailing;
        }
        if ((i & 8) != 0) {
            list = userAskTileContent.lines;
        }
        return userAskTileContent.copy(userAskTileTitle, str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserAskTileTitle getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTrailing() {
        return this.trailing;
    }

    public final List<UserAskTileLine> component4() {
        return this.lines;
    }

    public final UserAskTileContent copy(UserAskTileTitle title, String header, String trailing, List<UserAskTileLine> lines) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(trailing, "trailing");
        Intrinsics.checkNotNullParameter(lines, "lines");
        return new UserAskTileContent(title, header, trailing, lines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskTileContent)) {
            return false;
        }
        UserAskTileContent userAskTileContent = (UserAskTileContent) other;
        return this.title == userAskTileContent.title && Intrinsics.areEqual(this.header, userAskTileContent.header) && Intrinsics.areEqual(this.trailing, userAskTileContent.trailing) && Intrinsics.areEqual(this.lines, userAskTileContent.lines);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + (this.header == null ? 0 : this.header.hashCode())) * 31) + this.trailing.hashCode()) * 31) + this.lines.hashCode();
    }

    public String toString() {
        return "UserAskTileContent(title=" + this.title + ", header=" + this.header + ", trailing=" + this.trailing + ", lines=" + this.lines + ")";
    }

    public UserAskTileContent(UserAskTileTitle title, String header, String trailing, List<UserAskTileLine> lines) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(trailing, "trailing");
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.title = title;
        this.header = header;
        this.trailing = trailing;
        this.lines = lines;
    }

    public final UserAskTileTitle getTitle() {
        return this.title;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getTrailing() {
        return this.trailing;
    }

    public final List<UserAskTileLine> getLines() {
        return this.lines;
    }
}
