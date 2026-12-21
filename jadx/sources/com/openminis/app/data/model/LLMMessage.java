package com.openminis.app.data.model;

import com.mibot.core.uistate.InterfacesKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LLMMessage.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003)*+B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003Je\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006,"}, d2 = {"Lcom/openminis/app/data/model/LLMMessage;", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/data/model/LLMMessage$Role;", "content", "", "imageParts", "", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "audioParts", "Lcom/openminis/app/data/model/LLMMessage$AudioPart;", "contentParts", "Lcom/openminis/app/data/model/AgentContentPart;", "dbMessageId", "reasoningContent", "<init>", "(Lcom/openminis/app/data/model/LLMMessage$Role;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getRole", "()Lcom/openminis/app/data/model/LLMMessage$Role;", "getContent", "()Ljava/lang/String;", "getImageParts", "()Ljava/util/List;", "getAudioParts", "getContentParts", "getDbMessageId", "getReasoningContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Role", "ImagePart", "AudioPart", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LLMMessage {
    public static final int $stable = 8;
    private final List<AudioPart> audioParts;
    private final String content;
    private final List<AgentContentPart> contentParts;
    private final String dbMessageId;
    private final List<ImagePart> imageParts;
    private final String reasoningContent;
    private final Role role;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LLMMessage copy$default(LLMMessage lLMMessage, Role role, String str, List list, List list2, List list3, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            role = lLMMessage.role;
        }
        if ((i & 2) != 0) {
            str = lLMMessage.content;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            list = lLMMessage.imageParts;
        }
        List list4 = list;
        if ((i & 8) != 0) {
            list2 = lLMMessage.audioParts;
        }
        List list5 = list2;
        if ((i & 16) != 0) {
            list3 = lLMMessage.contentParts;
        }
        List list6 = list3;
        if ((i & 32) != 0) {
            str2 = lLMMessage.dbMessageId;
        }
        String str5 = str2;
        if ((i & 64) != 0) {
            str3 = lLMMessage.reasoningContent;
        }
        return lLMMessage.copy(role, str4, list4, list5, list6, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<ImagePart> component3() {
        return this.imageParts;
    }

    public final List<AudioPart> component4() {
        return this.audioParts;
    }

    public final List<AgentContentPart> component5() {
        return this.contentParts;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDbMessageId() {
        return this.dbMessageId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReasoningContent() {
        return this.reasoningContent;
    }

    public final LLMMessage copy(Role role, String content, List<ImagePart> imageParts, List<AudioPart> audioParts, List<? extends AgentContentPart> contentParts, String dbMessageId, String reasoningContent) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(audioParts, "audioParts");
        Intrinsics.checkNotNullParameter(contentParts, "contentParts");
        return new LLMMessage(role, content, imageParts, audioParts, contentParts, dbMessageId, reasoningContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LLMMessage)) {
            return false;
        }
        LLMMessage lLMMessage = (LLMMessage) other;
        return this.role == lLMMessage.role && Intrinsics.areEqual(this.content, lLMMessage.content) && Intrinsics.areEqual(this.imageParts, lLMMessage.imageParts) && Intrinsics.areEqual(this.audioParts, lLMMessage.audioParts) && Intrinsics.areEqual(this.contentParts, lLMMessage.contentParts) && Intrinsics.areEqual(this.dbMessageId, lLMMessage.dbMessageId) && Intrinsics.areEqual(this.reasoningContent, lLMMessage.reasoningContent);
    }

    public int hashCode() {
        return (((((((((((this.role.hashCode() * 31) + this.content.hashCode()) * 31) + this.imageParts.hashCode()) * 31) + this.audioParts.hashCode()) * 31) + this.contentParts.hashCode()) * 31) + (this.dbMessageId == null ? 0 : this.dbMessageId.hashCode())) * 31) + (this.reasoningContent != null ? this.reasoningContent.hashCode() : 0);
    }

    public String toString() {
        return "LLMMessage(role=" + this.role + ", content=" + this.content + ", imageParts=" + this.imageParts + ", audioParts=" + this.audioParts + ", contentParts=" + this.contentParts + ", dbMessageId=" + this.dbMessageId + ", reasoningContent=" + this.reasoningContent + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LLMMessage(Role role, String content, List<ImagePart> imageParts, List<AudioPart> audioParts, List<? extends AgentContentPart> contentParts, String dbMessageId, String reasoningContent) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(audioParts, "audioParts");
        Intrinsics.checkNotNullParameter(contentParts, "contentParts");
        this.role = role;
        this.content = content;
        this.imageParts = imageParts;
        this.audioParts = audioParts;
        this.contentParts = contentParts;
        this.dbMessageId = dbMessageId;
        this.reasoningContent = reasoningContent;
    }

    public /* synthetic */ LLMMessage(Role role, String str, List list, List list2, List list3, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(role, str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? CollectionsKt.emptyList() : list3, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3);
    }

    public final Role getRole() {
        return this.role;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<ImagePart> getImageParts() {
        return this.imageParts;
    }

    public final List<AudioPart> getAudioParts() {
        return this.audioParts;
    }

    public final List<AgentContentPart> getContentParts() {
        return this.contentParts;
    }

    public final String getDbMessageId() {
        return this.dbMessageId;
    }

    public final String getReasoningContent() {
        return this.reasoningContent;
    }

    /* JADX INFO: compiled from: LLMMessage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/data/model/LLMMessage$Role;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "USER", "ASSISTANT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Role {
        USER("user"),
        ASSISTANT("assistant");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Role(String value) {
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: LLMMessage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "", "data", "", "mimeType", "", "linuxPath", "noVisionPlaceholder", "<init>", "([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()[B", "getMimeType", "()Ljava/lang/String;", "getLinuxPath", "getNoVisionPlaceholder", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ImagePart {
        public static final int $stable = 8;
        private final byte[] data;
        private final String linuxPath;
        private final String mimeType;
        private final String noVisionPlaceholder;

        public static /* synthetic */ ImagePart copy$default(ImagePart imagePart, byte[] bArr, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = imagePart.data;
            }
            if ((i & 2) != 0) {
                str = imagePart.mimeType;
            }
            if ((i & 4) != 0) {
                str2 = imagePart.linuxPath;
            }
            if ((i & 8) != 0) {
                str3 = imagePart.noVisionPlaceholder;
            }
            return imagePart.copy(bArr, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNoVisionPlaceholder() {
            return this.noVisionPlaceholder;
        }

        public final ImagePart copy(byte[] data, String mimeType, String linuxPath, String noVisionPlaceholder) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new ImagePart(data, mimeType, linuxPath, noVisionPlaceholder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImagePart)) {
                return false;
            }
            ImagePart imagePart = (ImagePart) other;
            return Intrinsics.areEqual(this.data, imagePart.data) && Intrinsics.areEqual(this.mimeType, imagePart.mimeType) && Intrinsics.areEqual(this.linuxPath, imagePart.linuxPath) && Intrinsics.areEqual(this.noVisionPlaceholder, imagePart.noVisionPlaceholder);
        }

        public int hashCode() {
            return (((((Arrays.hashCode(this.data) * 31) + this.mimeType.hashCode()) * 31) + (this.linuxPath == null ? 0 : this.linuxPath.hashCode())) * 31) + (this.noVisionPlaceholder != null ? this.noVisionPlaceholder.hashCode() : 0);
        }

        public String toString() {
            return "ImagePart(data=" + Arrays.toString(this.data) + ", mimeType=" + this.mimeType + ", linuxPath=" + this.linuxPath + ", noVisionPlaceholder=" + this.noVisionPlaceholder + ")";
        }

        public ImagePart(byte[] data, String mimeType, String linuxPath, String noVisionPlaceholder) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.data = data;
            this.mimeType = mimeType;
            this.linuxPath = linuxPath;
            this.noVisionPlaceholder = noVisionPlaceholder;
        }

        public /* synthetic */ ImagePart(byte[] bArr, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final String getNoVisionPlaceholder() {
            return this.noVisionPlaceholder;
        }
    }

    /* JADX INFO: compiled from: LLMMessage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/model/LLMMessage$AudioPart;", "", "format", "", "base64Data", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFormat", "()Ljava/lang/String;", "getBase64Data", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AudioPart {
        public static final int $stable = 0;
        private final String base64Data;
        private final String format;

        public static /* synthetic */ AudioPart copy$default(AudioPart audioPart, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = audioPart.format;
            }
            if ((i & 2) != 0) {
                str2 = audioPart.base64Data;
            }
            return audioPart.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBase64Data() {
            return this.base64Data;
        }

        public final AudioPart copy(String format, String base64Data) {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(base64Data, "base64Data");
            return new AudioPart(format, base64Data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioPart)) {
                return false;
            }
            AudioPart audioPart = (AudioPart) other;
            return Intrinsics.areEqual(this.format, audioPart.format) && Intrinsics.areEqual(this.base64Data, audioPart.base64Data);
        }

        public int hashCode() {
            return (this.format.hashCode() * 31) + this.base64Data.hashCode();
        }

        public String toString() {
            return "AudioPart(format=" + this.format + ", base64Data=" + this.base64Data + ")";
        }

        public AudioPart(String format, String base64Data) {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(base64Data, "base64Data");
            this.format = format;
            this.base64Data = base64Data;
        }

        public final String getFormat() {
            return this.format;
        }

        public final String getBase64Data() {
            return this.base64Data;
        }
    }
}
