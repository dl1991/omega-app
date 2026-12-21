package com.openminis.app.ui.chat.share;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatShareZoomViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareViewerPage;", "", "widthDp", "", "heightDp", "<init>", "(FF)V", "getWidthDp", "()F", "getHeightDp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareViewerPage {
    public static final int $stable = 0;
    private final float heightDp;
    private final float widthDp;

    public static /* synthetic */ ChatShareViewerPage copy$default(ChatShareViewerPage chatShareViewerPage, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = chatShareViewerPage.widthDp;
        }
        if ((i & 2) != 0) {
            f2 = chatShareViewerPage.heightDp;
        }
        return chatShareViewerPage.copy(f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getWidthDp() {
        return this.widthDp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getHeightDp() {
        return this.heightDp;
    }

    public final ChatShareViewerPage copy(float widthDp, float heightDp) {
        return new ChatShareViewerPage(widthDp, heightDp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareViewerPage)) {
            return false;
        }
        ChatShareViewerPage chatShareViewerPage = (ChatShareViewerPage) other;
        return Float.compare(this.widthDp, chatShareViewerPage.widthDp) == 0 && Float.compare(this.heightDp, chatShareViewerPage.heightDp) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.widthDp) * 31) + Float.hashCode(this.heightDp);
    }

    public String toString() {
        return "ChatShareViewerPage(widthDp=" + this.widthDp + ", heightDp=" + this.heightDp + ")";
    }

    public ChatShareViewerPage(float widthDp, float heightDp) {
        this.widthDp = widthDp;
        this.heightDp = heightDp;
    }

    public final float getHeightDp() {
        return this.heightDp;
    }

    public final float getWidthDp() {
        return this.widthDp;
    }
}
