package com.openminis.app.data.model;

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

/* JADX INFO: compiled from: ContentPart.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\fHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Lcom/openminis/app/data/model/ToolResult;", "", "toolUseId", "", "output", "success", "", "mediaRef", "Lcom/openminis/app/data/model/MediaRef;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/openminis/app/data/model/MediaRef;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLcom/openminis/app/data/model/MediaRef;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToolUseId", "()Ljava/lang/String;", "getOutput", "getSuccess", "()Z", "getMediaRef", "()Lcom/openminis/app/data/model/MediaRef;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ToolResult {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MediaRef mediaRef;
    private final String output;
    private final boolean success;
    private final String toolUseId;

    public static /* synthetic */ ToolResult copy$default(ToolResult toolResult, String str, String str2, boolean z, MediaRef mediaRef, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toolResult.toolUseId;
        }
        if ((i & 2) != 0) {
            str2 = toolResult.output;
        }
        if ((i & 4) != 0) {
            z = toolResult.success;
        }
        if ((i & 8) != 0) {
            mediaRef = toolResult.mediaRef;
        }
        return toolResult.copy(str, str2, z, mediaRef);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolUseId() {
        return this.toolUseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MediaRef getMediaRef() {
        return this.mediaRef;
    }

    public final ToolResult copy(String toolUseId, String output, boolean success, MediaRef mediaRef) {
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(output, "output");
        return new ToolResult(toolUseId, output, success, mediaRef);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolResult)) {
            return false;
        }
        ToolResult toolResult = (ToolResult) other;
        return Intrinsics.areEqual(this.toolUseId, toolResult.toolUseId) && Intrinsics.areEqual(this.output, toolResult.output) && this.success == toolResult.success && Intrinsics.areEqual(this.mediaRef, toolResult.mediaRef);
    }

    public int hashCode() {
        return (((((this.toolUseId.hashCode() * 31) + this.output.hashCode()) * 31) + Boolean.hashCode(this.success)) * 31) + (this.mediaRef == null ? 0 : this.mediaRef.hashCode());
    }

    public String toString() {
        return "ToolResult(toolUseId=" + this.toolUseId + ", output=" + this.output + ", success=" + this.success + ", mediaRef=" + this.mediaRef + ")";
    }

    /* JADX INFO: compiled from: ContentPart.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/ToolResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/ToolResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ToolResult> serializer() {
            return ToolResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ToolResult(int seen0, String toolUseId, String output, boolean success, MediaRef mediaRef, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, ToolResult$$serializer.INSTANCE.getDescriptor());
        }
        this.toolUseId = toolUseId;
        this.output = output;
        this.success = success;
        if ((seen0 & 8) == 0) {
            this.mediaRef = null;
        } else {
            this.mediaRef = mediaRef;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ToolResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.toolUseId);
        output.encodeStringElement(serialDesc, 1, self.output);
        output.encodeBooleanElement(serialDesc, 2, self.success);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.mediaRef != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, MediaRef$$serializer.INSTANCE, self.mediaRef);
        }
    }

    public ToolResult(String toolUseId, String output, boolean success, MediaRef mediaRef) {
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(output, "output");
        this.toolUseId = toolUseId;
        this.output = output;
        this.success = success;
        this.mediaRef = mediaRef;
    }

    public /* synthetic */ ToolResult(String str, String str2, boolean z, MediaRef mediaRef, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? null : mediaRef);
    }

    public final String getToolUseId() {
        return this.toolUseId;
    }

    public final String getOutput() {
        return this.output;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final MediaRef getMediaRef() {
        return this.mediaRef;
    }
}
