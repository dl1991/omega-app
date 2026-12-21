package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinisTextKitSelection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/TextPosition;", "", "shard", "Lcom/openminis/app/ui/chat/TextShardId;", "charOffset", "", "<init>", "(Lcom/openminis/app/ui/chat/TextShardId;I)V", "getShard", "()Lcom/openminis/app/ui/chat/TextShardId;", "getCharOffset", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextPosition {
    public static final int $stable = 0;
    private final int charOffset;
    private final TextShardId shard;

    public static /* synthetic */ TextPosition copy$default(TextPosition textPosition, TextShardId textShardId, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textShardId = textPosition.shard;
        }
        if ((i2 & 2) != 0) {
            i = textPosition.charOffset;
        }
        return textPosition.copy(textShardId, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextShardId getShard() {
        return this.shard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCharOffset() {
        return this.charOffset;
    }

    public final TextPosition copy(TextShardId shard, int charOffset) {
        Intrinsics.checkNotNullParameter(shard, "shard");
        return new TextPosition(shard, charOffset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextPosition)) {
            return false;
        }
        TextPosition textPosition = (TextPosition) other;
        return Intrinsics.areEqual(this.shard, textPosition.shard) && this.charOffset == textPosition.charOffset;
    }

    public int hashCode() {
        return (this.shard.hashCode() * 31) + Integer.hashCode(this.charOffset);
    }

    public String toString() {
        return "TextPosition(shard=" + this.shard + ", charOffset=" + this.charOffset + ")";
    }

    public TextPosition(TextShardId shard, int charOffset) {
        Intrinsics.checkNotNullParameter(shard, "shard");
        this.shard = shard;
        this.charOffset = charOffset;
    }

    public final TextShardId getShard() {
        return this.shard;
    }

    public final int getCharOffset() {
        return this.charOffset;
    }
}
