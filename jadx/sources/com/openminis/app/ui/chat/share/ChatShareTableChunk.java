package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareContent.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareTableChunk;", "", "text", "", "widthDp", "", "isTable", "", "<init>", "(Ljava/lang/String;FZ)V", "getText", "()Ljava/lang/String;", "getWidthDp", "()F", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareTableChunk {
    public static final int $stable = 0;
    private final boolean isTable;
    private final String text;
    private final float widthDp;

    public static /* synthetic */ ChatShareTableChunk copy$default(ChatShareTableChunk chatShareTableChunk, String str, float f, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatShareTableChunk.text;
        }
        if ((i & 2) != 0) {
            f = chatShareTableChunk.widthDp;
        }
        if ((i & 4) != 0) {
            z = chatShareTableChunk.isTable;
        }
        return chatShareTableChunk.copy(str, f, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getWidthDp() {
        return this.widthDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsTable() {
        return this.isTable;
    }

    public final ChatShareTableChunk copy(String text, float widthDp, boolean isTable) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ChatShareTableChunk(text, widthDp, isTable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareTableChunk)) {
            return false;
        }
        ChatShareTableChunk chatShareTableChunk = (ChatShareTableChunk) other;
        return Intrinsics.areEqual(this.text, chatShareTableChunk.text) && Float.compare(this.widthDp, chatShareTableChunk.widthDp) == 0 && this.isTable == chatShareTableChunk.isTable;
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + Float.hashCode(this.widthDp)) * 31) + Boolean.hashCode(this.isTable);
    }

    public String toString() {
        return "ChatShareTableChunk(text=" + this.text + ", widthDp=" + this.widthDp + ", isTable=" + this.isTable + ")";
    }

    public ChatShareTableChunk(String text, float widthDp, boolean isTable) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.widthDp = widthDp;
        this.isTable = isTable;
    }

    public /* synthetic */ ChatShareTableChunk(String str, float f, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, (i & 4) != 0 ? false : z);
    }

    public final String getText() {
        return this.text;
    }

    public final float getWidthDp() {
        return this.widthDp;
    }

    public final boolean isTable() {
        return this.isTable;
    }
}
