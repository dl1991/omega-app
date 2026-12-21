package com.mibot.core.trace;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TracePayload.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/trace/CapturedReply;", "", "text", "", "truncation", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTruncation", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapturedReply {
    private final String text;
    private final String truncation;

    public static /* synthetic */ CapturedReply copy$default(CapturedReply capturedReply, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = capturedReply.text;
        }
        if ((i & 2) != 0) {
            str2 = capturedReply.truncation;
        }
        return capturedReply.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTruncation() {
        return this.truncation;
    }

    public final CapturedReply copy(String text, String truncation) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new CapturedReply(text, truncation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapturedReply)) {
            return false;
        }
        CapturedReply capturedReply = (CapturedReply) other;
        return Intrinsics.areEqual(this.text, capturedReply.text) && Intrinsics.areEqual(this.truncation, capturedReply.truncation);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + (this.truncation == null ? 0 : this.truncation.hashCode());
    }

    public String toString() {
        return "CapturedReply(text=" + this.text + ", truncation=" + this.truncation + ")";
    }

    public CapturedReply(String text, String truncation) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.truncation = truncation;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTruncation() {
        return this.truncation;
    }
}
