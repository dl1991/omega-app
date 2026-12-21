package com.openminis.app.data.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.verify.Verifier;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LLMMessage.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/data/model/LLMMediaAttachment;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lcom/openminis/app/data/model/LLMMediaAttachment$MediaType;", "mimeType", "", "data", "", "<init>", "(Lcom/openminis/app/data/model/LLMMediaAttachment$MediaType;Ljava/lang/String;[B)V", "getType", "()Lcom/openminis/app/data/model/LLMMediaAttachment$MediaType;", "getMimeType", "()Ljava/lang/String;", "getData", "()[B", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "MediaType", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LLMMediaAttachment {
    public static final int $stable = 8;
    private final byte[] data;
    private final String mimeType;
    private final MediaType type;

    public static /* synthetic */ LLMMediaAttachment copy$default(LLMMediaAttachment lLMMediaAttachment, MediaType mediaType, String str, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaType = lLMMediaAttachment.type;
        }
        if ((i & 2) != 0) {
            str = lLMMediaAttachment.mimeType;
        }
        if ((i & 4) != 0) {
            bArr = lLMMediaAttachment.data;
        }
        return lLMMediaAttachment.copy(mediaType, str, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    public final LLMMediaAttachment copy(MediaType type, String mimeType, byte[] data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(data, "data");
        return new LLMMediaAttachment(type, mimeType, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LLMMediaAttachment)) {
            return false;
        }
        LLMMediaAttachment lLMMediaAttachment = (LLMMediaAttachment) other;
        return this.type == lLMMediaAttachment.type && Intrinsics.areEqual(this.mimeType, lLMMediaAttachment.mimeType) && Intrinsics.areEqual(this.data, lLMMediaAttachment.data);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.mimeType.hashCode()) * 31) + Arrays.hashCode(this.data);
    }

    public String toString() {
        return "LLMMediaAttachment(type=" + this.type + ", mimeType=" + this.mimeType + ", data=" + Arrays.toString(this.data) + ")";
    }

    public LLMMediaAttachment(MediaType type, String mimeType, byte[] data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.type = type;
        this.mimeType = mimeType;
        this.data = data;
    }

    public final MediaType getType() {
        return this.type;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: compiled from: LLMMessage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/data/model/LLMMediaAttachment$MediaType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "IMAGE", "AUDIO", "VIDEO", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum MediaType {
        IMAGE(Verifier.IMAGE),
        AUDIO("audio"),
        VIDEO("video");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        MediaType(String value) {
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }

        public static EnumEntries<MediaType> getEntries() {
            return $ENTRIES;
        }
    }
}
