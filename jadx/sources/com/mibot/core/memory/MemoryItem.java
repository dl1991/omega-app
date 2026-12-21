package com.mibot.core.memory;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: MemoryItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002LMBy\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017B\u0091\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001bJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\t\u00109\u001a\u00020\u0010HÆ\u0003J\t\u0010:\u001a\u00020\u0010HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010-J\t\u0010<\u001a\u00020\u0014HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0090\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0014HÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001d¨\u0006N"}, d2 = {"Lcom/mibot/core/memory/MemoryItem;", "", "id", "", "kind", "Lcom/mibot/core/memory/MemoryKind;", "content", "keywords", "", "source", "Lcom/mibot/core/memory/MemorySource;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/memory/MemoryStatus;", "pinned", "", "createdAt", "", "updatedAt", "lastUsedAt", "useCount", "", "replaces", "<init>", "(Ljava/lang/String;Lcom/mibot/core/memory/MemoryKind;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/memory/MemorySource;Lcom/mibot/core/memory/MemoryStatus;ZJJLjava/lang/Long;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/mibot/core/memory/MemoryKind;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/memory/MemorySource;Lcom/mibot/core/memory/MemoryStatus;ZJJLjava/lang/Long;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getKind", "()Lcom/mibot/core/memory/MemoryKind;", "getContent", "getKeywords", "()Ljava/util/List;", "getSource", "()Lcom/mibot/core/memory/MemorySource;", "getStatus", "()Lcom/mibot/core/memory/MemoryStatus;", "getPinned", "()Z", "getCreatedAt", "()J", "getUpdatedAt", "getLastUsedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUseCount", "()I", "getReplaces", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lcom/mibot/core/memory/MemoryKind;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/memory/MemorySource;Lcom/mibot/core/memory/MemoryStatus;ZJJLjava/lang/Long;ILjava/lang/String;)Lcom/mibot/core/memory/MemoryItem;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class MemoryItem {
    private final String content;
    private final long createdAt;
    private final String id;
    private final List<String> keywords;
    private final MemoryKind kind;
    private final Long lastUsedAt;
    private final boolean pinned;
    private final String replaces;
    private final MemorySource source;
    private final MemoryStatus status;
    private final long updatedAt;
    private final int useCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, EnumsKt.createSimpleEnumSerializer("com.mibot.core.memory.MemoryKind", MemoryKind.values()), null, new ArrayListSerializer(StringSerializer.INSTANCE), null, EnumsKt.createSimpleEnumSerializer("com.mibot.core.memory.MemoryStatus", MemoryStatus.values()), null, null, null, null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getUseCount() {
        return this.useCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getReplaces() {
        return this.replaces;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MemoryKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<String> component4() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MemorySource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MemoryStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPinned() {
        return this.pinned;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final MemoryItem copy(String id, MemoryKind kind, String content, List<String> keywords, MemorySource source, MemoryStatus status, boolean pinned, long createdAt, long updatedAt, Long lastUsedAt, int useCount, String replaces) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        return new MemoryItem(id, kind, content, keywords, source, status, pinned, createdAt, updatedAt, lastUsedAt, useCount, replaces);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryItem)) {
            return false;
        }
        MemoryItem memoryItem = (MemoryItem) other;
        return Intrinsics.areEqual(this.id, memoryItem.id) && this.kind == memoryItem.kind && Intrinsics.areEqual(this.content, memoryItem.content) && Intrinsics.areEqual(this.keywords, memoryItem.keywords) && Intrinsics.areEqual(this.source, memoryItem.source) && this.status == memoryItem.status && this.pinned == memoryItem.pinned && this.createdAt == memoryItem.createdAt && this.updatedAt == memoryItem.updatedAt && Intrinsics.areEqual(this.lastUsedAt, memoryItem.lastUsedAt) && this.useCount == memoryItem.useCount && Intrinsics.areEqual(this.replaces, memoryItem.replaces);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + this.content.hashCode()) * 31) + this.keywords.hashCode()) * 31) + this.source.hashCode()) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.pinned)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31) + (this.lastUsedAt == null ? 0 : this.lastUsedAt.hashCode())) * 31) + Integer.hashCode(this.useCount)) * 31) + (this.replaces != null ? this.replaces.hashCode() : 0);
    }

    public String toString() {
        return "MemoryItem(id=" + this.id + ", kind=" + this.kind + ", content=" + this.content + ", keywords=" + this.keywords + ", source=" + this.source + ", status=" + this.status + ", pinned=" + this.pinned + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", lastUsedAt=" + this.lastUsedAt + ", useCount=" + this.useCount + ", replaces=" + this.replaces + ")";
    }

    /* JADX INFO: compiled from: MemoryItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/memory/MemoryItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/memory/MemoryItem;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<MemoryItem> serializer() {
            return MemoryItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ MemoryItem(int seen0, String id, MemoryKind kind, String content, List keywords, MemorySource source, MemoryStatus status, boolean pinned, long createdAt, long updatedAt, Long lastUsedAt, int useCount, String replaces, SerializationConstructorMarker serializationConstructorMarker) {
        if (447 != (seen0 & 447)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 447, MemoryItem$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.kind = kind;
        this.content = content;
        this.keywords = keywords;
        this.source = source;
        this.status = status;
        if ((seen0 & 64) == 0) {
            this.pinned = false;
        } else {
            this.pinned = pinned;
        }
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        if ((seen0 & 512) == 0) {
            this.lastUsedAt = null;
        } else {
            this.lastUsedAt = lastUsedAt;
        }
        if ((seen0 & 1024) == 0) {
            this.useCount = 0;
        } else {
            this.useCount = useCount;
        }
        if ((seen0 & 2048) == 0) {
            this.replaces = null;
        } else {
            this.replaces = replaces;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(MemoryItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.kind);
        output.encodeStringElement(serialDesc, 2, self.content);
        output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.keywords);
        output.encodeSerializableElement(serialDesc, 4, MemorySource$$serializer.INSTANCE, self.source);
        output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.status);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.pinned) {
            output.encodeBooleanElement(serialDesc, 6, self.pinned);
        }
        output.encodeLongElement(serialDesc, 7, self.createdAt);
        output.encodeLongElement(serialDesc, 8, self.updatedAt);
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.lastUsedAt != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, LongSerializer.INSTANCE, self.lastUsedAt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.useCount != 0) {
            output.encodeIntElement(serialDesc, 10, self.useCount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.replaces != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.replaces);
        }
    }

    public MemoryItem(String id, MemoryKind kind, String content, List<String> keywords, MemorySource source, MemoryStatus status, boolean pinned, long createdAt, long updatedAt, Long lastUsedAt, int useCount, String replaces) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.kind = kind;
        this.content = content;
        this.keywords = keywords;
        this.source = source;
        this.status = status;
        this.pinned = pinned;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.lastUsedAt = lastUsedAt;
        this.useCount = useCount;
        this.replaces = replaces;
    }

    public /* synthetic */ MemoryItem(String str, MemoryKind memoryKind, String str2, List list, MemorySource memorySource, MemoryStatus memoryStatus, boolean z, long j, long j2, Long l, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memoryKind, str2, list, memorySource, memoryStatus, (i2 & 64) != 0 ? false : z, j, j2, (i2 & 512) != 0 ? null : l, (i2 & 1024) != 0 ? 0 : i, (i2 & 2048) != 0 ? null : str3);
    }

    public final String getId() {
        return this.id;
    }

    public final MemoryKind getKind() {
        return this.kind;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final MemorySource getSource() {
        return this.source;
    }

    public final MemoryStatus getStatus() {
        return this.status;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final Long getLastUsedAt() {
        return this.lastUsedAt;
    }

    public final int getUseCount() {
        return this.useCount;
    }

    public final String getReplaces() {
        return this.replaces;
    }
}
