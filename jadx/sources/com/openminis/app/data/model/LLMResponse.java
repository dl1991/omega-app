package com.openminis.app.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LLMMessage.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/data/model/LLMResponse;", "", "text", "", "stopReason", "usage", "Lcom/openminis/app/data/model/LLMUsage;", "mediaAttachments", "", "Lcom/openminis/app/data/model/LLMMediaAttachment;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/LLMUsage;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getStopReason", "getUsage", "()Lcom/openminis/app/data/model/LLMUsage;", "getMediaAttachments", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LLMResponse {
    public static final int $stable = 8;
    private final List<LLMMediaAttachment> mediaAttachments;
    private final String stopReason;
    private final String text;
    private final LLMUsage usage;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LLMResponse copy$default(LLMResponse lLMResponse, String str, String str2, LLMUsage lLMUsage, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lLMResponse.text;
        }
        if ((i & 2) != 0) {
            str2 = lLMResponse.stopReason;
        }
        if ((i & 4) != 0) {
            lLMUsage = lLMResponse.usage;
        }
        if ((i & 8) != 0) {
            list = lLMResponse.mediaAttachments;
        }
        return lLMResponse.copy(str, str2, lLMUsage, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopReason() {
        return this.stopReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LLMUsage getUsage() {
        return this.usage;
    }

    public final List<LLMMediaAttachment> component4() {
        return this.mediaAttachments;
    }

    public final LLMResponse copy(String text, String stopReason, LLMUsage usage, List<LLMMediaAttachment> mediaAttachments) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mediaAttachments, "mediaAttachments");
        return new LLMResponse(text, stopReason, usage, mediaAttachments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LLMResponse)) {
            return false;
        }
        LLMResponse lLMResponse = (LLMResponse) other;
        return Intrinsics.areEqual(this.text, lLMResponse.text) && Intrinsics.areEqual(this.stopReason, lLMResponse.stopReason) && Intrinsics.areEqual(this.usage, lLMResponse.usage) && Intrinsics.areEqual(this.mediaAttachments, lLMResponse.mediaAttachments);
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + (this.stopReason == null ? 0 : this.stopReason.hashCode())) * 31) + (this.usage != null ? this.usage.hashCode() : 0)) * 31) + this.mediaAttachments.hashCode();
    }

    public String toString() {
        return "LLMResponse(text=" + this.text + ", stopReason=" + this.stopReason + ", usage=" + this.usage + ", mediaAttachments=" + this.mediaAttachments + ")";
    }

    public LLMResponse(String text, String stopReason, LLMUsage usage, List<LLMMediaAttachment> mediaAttachments) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mediaAttachments, "mediaAttachments");
        this.text = text;
        this.stopReason = stopReason;
        this.usage = usage;
        this.mediaAttachments = mediaAttachments;
    }

    public /* synthetic */ LLMResponse(String str, String str2, LLMUsage lLMUsage, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, lLMUsage, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getText() {
        return this.text;
    }

    public final String getStopReason() {
        return this.stopReason;
    }

    public final LLMUsage getUsage() {
        return this.usage;
    }

    public final List<LLMMediaAttachment> getMediaAttachments() {
        return this.mediaAttachments;
    }
}
