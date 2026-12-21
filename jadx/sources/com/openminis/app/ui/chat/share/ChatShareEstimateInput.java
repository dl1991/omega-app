package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareEstimateInput;", "", "kind", "Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;", "text", "", "<init>", "(Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareEstimateInput {
    public static final int $stable = 0;
    private final ChatShareCell.Kind kind;
    private final String text;

    public static /* synthetic */ ChatShareEstimateInput copy$default(ChatShareEstimateInput chatShareEstimateInput, ChatShareCell.Kind kind, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            kind = chatShareEstimateInput.kind;
        }
        if ((i & 2) != 0) {
            str = chatShareEstimateInput.text;
        }
        return chatShareEstimateInput.copy(kind, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatShareCell.Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final ChatShareEstimateInput copy(ChatShareCell.Kind kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ChatShareEstimateInput(kind, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareEstimateInput)) {
            return false;
        }
        ChatShareEstimateInput chatShareEstimateInput = (ChatShareEstimateInput) other;
        return this.kind == chatShareEstimateInput.kind && Intrinsics.areEqual(this.text, chatShareEstimateInput.text);
    }

    public int hashCode() {
        return (this.kind.hashCode() * 31) + this.text.hashCode();
    }

    public String toString() {
        return "ChatShareEstimateInput(kind=" + this.kind + ", text=" + this.text + ")";
    }

    public ChatShareEstimateInput(ChatShareCell.Kind kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        this.kind = kind;
        this.text = text;
    }

    public final ChatShareCell.Kind getKind() {
        return this.kind;
    }

    public final String getText() {
        return this.text;
    }
}
