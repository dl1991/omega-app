package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenContextBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J/\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0011HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/speech/correction/ScreenContext;", "", "viewportLines", "", "", "latestReply", "latestReplyOnScreen", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getViewportLines", "()Ljava/util/List;", "getLatestReply", "()Ljava/lang/String;", "getLatestReplyOnScreen", "()Z", "viewportChars", "", "getViewportChars", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenContext {
    public static final int $stable = 8;
    private final String latestReply;
    private final boolean latestReplyOnScreen;
    private final List<String> viewportLines;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScreenContext copy$default(ScreenContext screenContext, List list, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = screenContext.viewportLines;
        }
        if ((i & 2) != 0) {
            str = screenContext.latestReply;
        }
        if ((i & 4) != 0) {
            z = screenContext.latestReplyOnScreen;
        }
        return screenContext.copy(list, str, z);
    }

    public final List<String> component1() {
        return this.viewportLines;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLatestReply() {
        return this.latestReply;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLatestReplyOnScreen() {
        return this.latestReplyOnScreen;
    }

    public final ScreenContext copy(List<String> viewportLines, String latestReply, boolean latestReplyOnScreen) {
        Intrinsics.checkNotNullParameter(viewportLines, "viewportLines");
        return new ScreenContext(viewportLines, latestReply, latestReplyOnScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenContext)) {
            return false;
        }
        ScreenContext screenContext = (ScreenContext) other;
        return Intrinsics.areEqual(this.viewportLines, screenContext.viewportLines) && Intrinsics.areEqual(this.latestReply, screenContext.latestReply) && this.latestReplyOnScreen == screenContext.latestReplyOnScreen;
    }

    public int hashCode() {
        return (((this.viewportLines.hashCode() * 31) + (this.latestReply == null ? 0 : this.latestReply.hashCode())) * 31) + Boolean.hashCode(this.latestReplyOnScreen);
    }

    public String toString() {
        return "ScreenContext(viewportLines=" + this.viewportLines + ", latestReply=" + this.latestReply + ", latestReplyOnScreen=" + this.latestReplyOnScreen + ")";
    }

    public ScreenContext(List<String> viewportLines, String latestReply, boolean latestReplyOnScreen) {
        Intrinsics.checkNotNullParameter(viewportLines, "viewportLines");
        this.viewportLines = viewportLines;
        this.latestReply = latestReply;
        this.latestReplyOnScreen = latestReplyOnScreen;
    }

    public final List<String> getViewportLines() {
        return this.viewportLines;
    }

    public final String getLatestReply() {
        return this.latestReply;
    }

    public final boolean getLatestReplyOnScreen() {
        return this.latestReplyOnScreen;
    }

    public final int getViewportChars() {
        int length = 0;
        for (String it : this.viewportLines) {
            length += it.length();
        }
        return length;
    }
}
