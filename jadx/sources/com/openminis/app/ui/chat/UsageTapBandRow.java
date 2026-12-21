package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageTapBand.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/UsageTapBandRow;", "", "messageId", "", "isLastRow", "", "<init>", "(Ljava/lang/String;Z)V", "getMessageId", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageTapBandRow {
    public static final int $stable = 0;
    private final boolean isLastRow;
    private final String messageId;

    public static /* synthetic */ UsageTapBandRow copy$default(UsageTapBandRow usageTapBandRow, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usageTapBandRow.messageId;
        }
        if ((i & 2) != 0) {
            z = usageTapBandRow.isLastRow;
        }
        return usageTapBandRow.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLastRow() {
        return this.isLastRow;
    }

    public final UsageTapBandRow copy(String messageId, boolean isLastRow) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        return new UsageTapBandRow(messageId, isLastRow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageTapBandRow)) {
            return false;
        }
        UsageTapBandRow usageTapBandRow = (UsageTapBandRow) other;
        return Intrinsics.areEqual(this.messageId, usageTapBandRow.messageId) && this.isLastRow == usageTapBandRow.isLastRow;
    }

    public int hashCode() {
        return (this.messageId.hashCode() * 31) + Boolean.hashCode(this.isLastRow);
    }

    public String toString() {
        return "UsageTapBandRow(messageId=" + this.messageId + ", isLastRow=" + this.isLastRow + ")";
    }

    public UsageTapBandRow(String messageId, boolean isLastRow) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.messageId = messageId;
        this.isLastRow = isLastRow;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final boolean isLastRow() {
        return this.isLastRow;
    }
}
