package com.openminis.app.data.model;

import com.openminis.app.usage.UsageChunk;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: LLMUsage.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eB[\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003Jh\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001b\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006<"}, d2 = {"Lcom/openminis/app/data/model/LLMUsage;", "", "inputTokens", "", "outputTokens", "cacheCreationInputTokens", "cacheReadInputTokens", "latestContextTokens", "reasoningTokens", "cacheReported", "", "chunk", "Lcom/openminis/app/usage/UsageChunk;", "<init>", "(IILjava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Boolean;Lcom/openminis/app/usage/UsageChunk;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInputTokens", "()I", "getOutputTokens", "getCacheCreationInputTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCacheReadInputTokens", "getLatestContextTokens", "getReasoningTokens", "getCacheReported", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getChunk$annotations", "()V", "getChunk", "()Lcom/openminis/app/usage/UsageChunk;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(IILjava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Boolean;Lcom/openminis/app/usage/UsageChunk;)Lcom/openminis/app/data/model/LLMUsage;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class LLMUsage {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer cacheCreationInputTokens;
    private final Integer cacheReadInputTokens;
    private final Boolean cacheReported;
    private final UsageChunk chunk;
    private final int inputTokens;
    private final int latestContextTokens;
    private final int outputTokens;
    private final Integer reasoningTokens;

    @Transient
    public static /* synthetic */ void getChunk$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCacheCreationInputTokens() {
        return this.cacheCreationInputTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getCacheReadInputTokens() {
        return this.cacheReadInputTokens;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLatestContextTokens() {
        return this.latestContextTokens;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getReasoningTokens() {
        return this.reasoningTokens;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getCacheReported() {
        return this.cacheReported;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final UsageChunk getChunk() {
        return this.chunk;
    }

    public final LLMUsage copy(int inputTokens, int outputTokens, Integer cacheCreationInputTokens, Integer cacheReadInputTokens, int latestContextTokens, Integer reasoningTokens, Boolean cacheReported, UsageChunk chunk) {
        return new LLMUsage(inputTokens, outputTokens, cacheCreationInputTokens, cacheReadInputTokens, latestContextTokens, reasoningTokens, cacheReported, chunk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LLMUsage)) {
            return false;
        }
        LLMUsage lLMUsage = (LLMUsage) other;
        return this.inputTokens == lLMUsage.inputTokens && this.outputTokens == lLMUsage.outputTokens && Intrinsics.areEqual(this.cacheCreationInputTokens, lLMUsage.cacheCreationInputTokens) && Intrinsics.areEqual(this.cacheReadInputTokens, lLMUsage.cacheReadInputTokens) && this.latestContextTokens == lLMUsage.latestContextTokens && Intrinsics.areEqual(this.reasoningTokens, lLMUsage.reasoningTokens) && Intrinsics.areEqual(this.cacheReported, lLMUsage.cacheReported) && Intrinsics.areEqual(this.chunk, lLMUsage.chunk);
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.inputTokens) * 31) + Integer.hashCode(this.outputTokens)) * 31) + (this.cacheCreationInputTokens == null ? 0 : this.cacheCreationInputTokens.hashCode())) * 31) + (this.cacheReadInputTokens == null ? 0 : this.cacheReadInputTokens.hashCode())) * 31) + Integer.hashCode(this.latestContextTokens)) * 31) + (this.reasoningTokens == null ? 0 : this.reasoningTokens.hashCode())) * 31) + (this.cacheReported == null ? 0 : this.cacheReported.hashCode())) * 31) + (this.chunk != null ? this.chunk.hashCode() : 0);
    }

    public String toString() {
        return "LLMUsage(inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cacheCreationInputTokens=" + this.cacheCreationInputTokens + ", cacheReadInputTokens=" + this.cacheReadInputTokens + ", latestContextTokens=" + this.latestContextTokens + ", reasoningTokens=" + this.reasoningTokens + ", cacheReported=" + this.cacheReported + ", chunk=" + this.chunk + ")";
    }

    /* JADX INFO: compiled from: LLMUsage.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/LLMUsage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/LLMUsage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<LLMUsage> serializer() {
            return LLMUsage$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LLMUsage(int seen0, int inputTokens, int outputTokens, Integer cacheCreationInputTokens, Integer cacheReadInputTokens, int latestContextTokens, Integer reasoningTokens, Boolean cacheReported, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, LLMUsage$$serializer.INSTANCE.getDescriptor());
        }
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        if ((seen0 & 4) == 0) {
            this.cacheCreationInputTokens = null;
        } else {
            this.cacheCreationInputTokens = cacheCreationInputTokens;
        }
        if ((seen0 & 8) == 0) {
            this.cacheReadInputTokens = null;
        } else {
            this.cacheReadInputTokens = cacheReadInputTokens;
        }
        if ((seen0 & 16) == 0) {
            this.latestContextTokens = 0;
        } else {
            this.latestContextTokens = latestContextTokens;
        }
        if ((seen0 & 32) == 0) {
            this.reasoningTokens = null;
        } else {
            this.reasoningTokens = reasoningTokens;
        }
        if ((seen0 & 64) == 0) {
            this.cacheReported = null;
        } else {
            this.cacheReported = cacheReported;
        }
        this.chunk = null;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(LLMUsage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.inputTokens);
        output.encodeIntElement(serialDesc, 1, self.outputTokens);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cacheCreationInputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.cacheCreationInputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.cacheReadInputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.cacheReadInputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.latestContextTokens != 0) {
            output.encodeIntElement(serialDesc, 4, self.latestContextTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.reasoningTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.reasoningTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.cacheReported != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, BooleanSerializer.INSTANCE, self.cacheReported);
        }
    }

    public LLMUsage(int inputTokens, int outputTokens, Integer cacheCreationInputTokens, Integer cacheReadInputTokens, int latestContextTokens, Integer reasoningTokens, Boolean cacheReported, UsageChunk chunk) {
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.cacheCreationInputTokens = cacheCreationInputTokens;
        this.cacheReadInputTokens = cacheReadInputTokens;
        this.latestContextTokens = latestContextTokens;
        this.reasoningTokens = reasoningTokens;
        this.cacheReported = cacheReported;
        this.chunk = chunk;
    }

    public /* synthetic */ LLMUsage(int i, int i2, Integer num, Integer num2, int i3, Integer num3, Boolean bool, UsageChunk usageChunk, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? null : num2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : num3, (i4 & 64) != 0 ? null : bool, (i4 & 128) != 0 ? null : usageChunk);
    }

    public final int getInputTokens() {
        return this.inputTokens;
    }

    public final int getOutputTokens() {
        return this.outputTokens;
    }

    public final Integer getCacheCreationInputTokens() {
        return this.cacheCreationInputTokens;
    }

    public final Integer getCacheReadInputTokens() {
        return this.cacheReadInputTokens;
    }

    public final int getLatestContextTokens() {
        return this.latestContextTokens;
    }

    public final Integer getReasoningTokens() {
        return this.reasoningTokens;
    }

    public final Boolean getCacheReported() {
        return this.cacheReported;
    }

    public final UsageChunk getChunk() {
        return this.chunk;
    }
}
