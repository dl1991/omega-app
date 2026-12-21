package com.openminis.app.mibot.groups;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupOrchestrator.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mibot/groups/BotReply;", "", "text", "", "tokensUsed", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getTokensUsed", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BotReply {
    public static final int $stable = 0;
    private final String text;
    private final int tokensUsed;

    public static /* synthetic */ BotReply copy$default(BotReply botReply, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = botReply.text;
        }
        if ((i2 & 2) != 0) {
            i = botReply.tokensUsed;
        }
        return botReply.copy(str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTokensUsed() {
        return this.tokensUsed;
    }

    public final BotReply copy(String text, int tokensUsed) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new BotReply(text, tokensUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BotReply)) {
            return false;
        }
        BotReply botReply = (BotReply) other;
        return Intrinsics.areEqual(this.text, botReply.text) && this.tokensUsed == botReply.tokensUsed;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Integer.hashCode(this.tokensUsed);
    }

    public String toString() {
        return "BotReply(text=" + this.text + ", tokensUsed=" + this.tokensUsed + ")";
    }

    public BotReply(String text, int tokensUsed) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.tokensUsed = tokensUsed;
    }

    public final String getText() {
        return this.text;
    }

    public final int getTokensUsed() {
        return this.tokensUsed;
    }
}
