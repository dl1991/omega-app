package com.mibot.core.memory;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: MemoryItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\fHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006,"}, d2 = {"Lcom/mibot/core/memory/MemorySource;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "quote", "conversationId", "atMs", "", "channel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getQuote", "getConversationId", "getAtMs", "()J", "getChannel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class MemorySource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long atMs;
    private final String channel;
    private final String conversationId;
    private final String quote;
    private final String type;

    public static /* synthetic */ MemorySource copy$default(MemorySource memorySource, String str, String str2, String str3, long j, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memorySource.type;
        }
        if ((i & 2) != 0) {
            str2 = memorySource.quote;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = memorySource.conversationId;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            j = memorySource.atMs;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            str4 = memorySource.channel;
        }
        return memorySource.copy(str, str5, str6, j2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuote() {
        return this.quote;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    public final MemorySource copy(String type, String quote, String conversationId, long atMs, String channel) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MemorySource(type, quote, conversationId, atMs, channel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemorySource)) {
            return false;
        }
        MemorySource memorySource = (MemorySource) other;
        return Intrinsics.areEqual(this.type, memorySource.type) && Intrinsics.areEqual(this.quote, memorySource.quote) && Intrinsics.areEqual(this.conversationId, memorySource.conversationId) && this.atMs == memorySource.atMs && Intrinsics.areEqual(this.channel, memorySource.channel);
    }

    public int hashCode() {
        return (((((((this.type.hashCode() * 31) + (this.quote == null ? 0 : this.quote.hashCode())) * 31) + (this.conversationId == null ? 0 : this.conversationId.hashCode())) * 31) + Long.hashCode(this.atMs)) * 31) + (this.channel != null ? this.channel.hashCode() : 0);
    }

    public String toString() {
        return "MemorySource(type=" + this.type + ", quote=" + this.quote + ", conversationId=" + this.conversationId + ", atMs=" + this.atMs + ", channel=" + this.channel + ")";
    }

    /* JADX INFO: compiled from: MemoryItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/memory/MemorySource$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/memory/MemorySource;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<MemorySource> serializer() {
            return MemorySource$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ MemorySource(int seen0, String type, String quote, String conversationId, long atMs, String channel, SerializationConstructorMarker serializationConstructorMarker) {
        if (9 != (seen0 & 9)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 9, MemorySource$$serializer.INSTANCE.getDescriptor());
        }
        this.type = type;
        if ((seen0 & 2) == 0) {
            this.quote = null;
        } else {
            this.quote = quote;
        }
        if ((seen0 & 4) == 0) {
            this.conversationId = null;
        } else {
            this.conversationId = conversationId;
        }
        this.atMs = atMs;
        if ((seen0 & 16) == 0) {
            this.channel = null;
        } else {
            this.channel = channel;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(MemorySource self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.type);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.quote != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.quote);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.conversationId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.conversationId);
        }
        output.encodeLongElement(serialDesc, 3, self.atMs);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.channel != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.channel);
        }
    }

    public MemorySource(String type, String quote, String conversationId, long atMs, String channel) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.quote = quote;
        this.conversationId = conversationId;
        this.atMs = atMs;
        this.channel = channel;
    }

    public /* synthetic */ MemorySource(String str, String str2, String str3, long j, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, j, (i & 16) != 0 ? null : str4);
    }

    public final String getType() {
        return this.type;
    }

    public final String getQuote() {
        return this.quote;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getChannel() {
        return this.channel;
    }
}
