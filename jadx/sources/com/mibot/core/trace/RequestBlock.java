package com.mibot.core.trace;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TracePayload.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/trace/RequestBlock;", "", "path", "", "digest", "text", "truncation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getDigest", "getText", "getTruncation", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RequestBlock {
    private final String digest;
    private final String path;
    private final String text;
    private final String truncation;

    public static /* synthetic */ RequestBlock copy$default(RequestBlock requestBlock, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = requestBlock.path;
        }
        if ((i & 2) != 0) {
            str2 = requestBlock.digest;
        }
        if ((i & 4) != 0) {
            str3 = requestBlock.text;
        }
        if ((i & 8) != 0) {
            str4 = requestBlock.truncation;
        }
        return requestBlock.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDigest() {
        return this.digest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTruncation() {
        return this.truncation;
    }

    public final RequestBlock copy(String path, String digest, String text, String truncation) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(digest, "digest");
        Intrinsics.checkNotNullParameter(text, "text");
        return new RequestBlock(path, digest, text, truncation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestBlock)) {
            return false;
        }
        RequestBlock requestBlock = (RequestBlock) other;
        return Intrinsics.areEqual(this.path, requestBlock.path) && Intrinsics.areEqual(this.digest, requestBlock.digest) && Intrinsics.areEqual(this.text, requestBlock.text) && Intrinsics.areEqual(this.truncation, requestBlock.truncation);
    }

    public int hashCode() {
        return (((((this.path.hashCode() * 31) + this.digest.hashCode()) * 31) + this.text.hashCode()) * 31) + (this.truncation == null ? 0 : this.truncation.hashCode());
    }

    public String toString() {
        return "RequestBlock(path=" + this.path + ", digest=" + this.digest + ", text=" + this.text + ", truncation=" + this.truncation + ")";
    }

    public RequestBlock(String path, String digest, String text, String truncation) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(digest, "digest");
        Intrinsics.checkNotNullParameter(text, "text");
        this.path = path;
        this.digest = digest;
        this.text = text;
        this.truncation = truncation;
    }

    public final String getDigest() {
        return this.digest;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTruncation() {
        return this.truncation;
    }
}
