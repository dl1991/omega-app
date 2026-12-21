package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/chat/ChatSearchPiece;", "", "path", "", "text", "isWholeBlock", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPath", "()Ljava/lang/String;", "getText", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatSearchPiece {
    public static final int $stable = 0;
    private final boolean isWholeBlock;
    private final String path;
    private final String text;

    public static /* synthetic */ ChatSearchPiece copy$default(ChatSearchPiece chatSearchPiece, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatSearchPiece.path;
        }
        if ((i & 2) != 0) {
            str2 = chatSearchPiece.text;
        }
        if ((i & 4) != 0) {
            z = chatSearchPiece.isWholeBlock;
        }
        return chatSearchPiece.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsWholeBlock() {
        return this.isWholeBlock;
    }

    public final ChatSearchPiece copy(String path, String text, boolean isWholeBlock) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ChatSearchPiece(path, text, isWholeBlock);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatSearchPiece)) {
            return false;
        }
        ChatSearchPiece chatSearchPiece = (ChatSearchPiece) other;
        return Intrinsics.areEqual(this.path, chatSearchPiece.path) && Intrinsics.areEqual(this.text, chatSearchPiece.text) && this.isWholeBlock == chatSearchPiece.isWholeBlock;
    }

    public int hashCode() {
        return (((this.path.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.isWholeBlock);
    }

    public String toString() {
        return "ChatSearchPiece(path=" + this.path + ", text=" + this.text + ", isWholeBlock=" + this.isWholeBlock + ")";
    }

    public ChatSearchPiece(String path, String text, boolean isWholeBlock) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(text, "text");
        this.path = path;
        this.text = text;
        this.isWholeBlock = isWholeBlock;
    }

    public /* synthetic */ ChatSearchPiece(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }

    public final String getPath() {
        return this.path;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isWholeBlock() {
        return this.isWholeBlock;
    }
}
