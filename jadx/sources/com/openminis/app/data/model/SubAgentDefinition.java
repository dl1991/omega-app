package com.openminis.app.data.model;

import android.content.Context;
import androidx.autofill.HintConstants;
import com.openminis.app.R;
import com.openminis.app.backup.Iso8601MillisSerializer;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SubAgentDefinition.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002MNBa\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011Bo\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\u000e\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020\u00032\u0006\u00101\u001a\u000202J\u0006\u00104\u001a\u00020\u0000J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\t\u0010?\u001a\u00020\u000fHÆ\u0003Jg\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010A\u001a\u00020\u000b2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\rHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001J%\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0001¢\u0006\u0002\bLR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0017\"\u0004\b \u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010%R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u00105\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b6\u0010%¨\u0006O"}, d2 = {"Lcom/openminis/app/data/model/SubAgentDefinition;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "description", "instructions", "modelGroupId", "thinkingLevelOverride", "Lcom/openminis/app/data/model/ThinkingLevel;", "isBuiltIn", "", "sortOrder", "", "updatedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ThinkingLevel;ZIJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ThinkingLevel;ZIJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getInstructions", "setInstructions", "getModelGroupId", "setModelGroupId", "getThinkingLevelOverride", "()Lcom/openminis/app/data/model/ThinkingLevel;", "setThinkingLevelOverride", "(Lcom/openminis/app/data/model/ThinkingLevel;)V", "()Z", "getSortOrder", "()I", "setSortOrder", "(I)V", "getUpdatedAt$annotations", "()V", "getUpdatedAt", "()J", "setUpdatedAt", "(J)V", "displayName", "context", "Landroid/content/Context;", "displayDescription", "clamped", "exceedsLimits", "getExceedsLimits", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class SubAgentDefinition {
    public static final String BUILT_IN_DESCRIPTION = "Open-ended work that needs its own tool loop: exploring a codebase or the web over many rounds, digesting bulk output into a conclusion, or running independent branches in parallel.";
    public static final String BUILT_IN_ID = "builtin.general";
    public static final String BUILT_IN_NAME = "General Sub Agent";
    public static final String TOOL_NAME = "subagent_task";
    private String description;
    private final String id;
    private String instructions;
    private final boolean isBuiltIn;
    private String modelGroupId;
    private String name;
    private int sortOrder;
    private ThinkingLevel thinkingLevelOverride;
    private long updatedAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ SubAgentDefinition copy$default(SubAgentDefinition subAgentDefinition, String str, String str2, String str3, String str4, String str5, ThinkingLevel thinkingLevel, boolean z, int i, long j, int i2, Object obj) {
        return subAgentDefinition.copy((i2 & 1) != 0 ? subAgentDefinition.id : str, (i2 & 2) != 0 ? subAgentDefinition.name : str2, (i2 & 4) != 0 ? subAgentDefinition.description : str3, (i2 & 8) != 0 ? subAgentDefinition.instructions : str4, (i2 & 16) != 0 ? subAgentDefinition.modelGroupId : str5, (i2 & 32) != 0 ? subAgentDefinition.thinkingLevelOverride : thinkingLevel, (i2 & 64) != 0 ? subAgentDefinition.isBuiltIn : z, (i2 & 128) != 0 ? subAgentDefinition.sortOrder : i, (i2 & 256) != 0 ? subAgentDefinition.updatedAt : j);
    }

    @Serializable(with = Iso8601MillisSerializer.class)
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModelGroupId() {
        return this.modelGroupId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ThinkingLevel getThinkingLevelOverride() {
        return this.thinkingLevelOverride;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsBuiltIn() {
        return this.isBuiltIn;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final SubAgentDefinition copy(String id, String name, String description, String instructions, String modelGroupId, ThinkingLevel thinkingLevelOverride, boolean isBuiltIn, int sortOrder, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        return new SubAgentDefinition(id, name, description, instructions, modelGroupId, thinkingLevelOverride, isBuiltIn, sortOrder, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentDefinition)) {
            return false;
        }
        SubAgentDefinition subAgentDefinition = (SubAgentDefinition) other;
        return Intrinsics.areEqual(this.id, subAgentDefinition.id) && Intrinsics.areEqual(this.name, subAgentDefinition.name) && Intrinsics.areEqual(this.description, subAgentDefinition.description) && Intrinsics.areEqual(this.instructions, subAgentDefinition.instructions) && Intrinsics.areEqual(this.modelGroupId, subAgentDefinition.modelGroupId) && this.thinkingLevelOverride == subAgentDefinition.thinkingLevelOverride && this.isBuiltIn == subAgentDefinition.isBuiltIn && this.sortOrder == subAgentDefinition.sortOrder && this.updatedAt == subAgentDefinition.updatedAt;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.instructions.hashCode()) * 31) + (this.modelGroupId == null ? 0 : this.modelGroupId.hashCode())) * 31) + (this.thinkingLevelOverride != null ? this.thinkingLevelOverride.hashCode() : 0)) * 31) + Boolean.hashCode(this.isBuiltIn)) * 31) + Integer.hashCode(this.sortOrder)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "SubAgentDefinition(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", instructions=" + this.instructions + ", modelGroupId=" + this.modelGroupId + ", thinkingLevelOverride=" + this.thinkingLevelOverride + ", isBuiltIn=" + this.isBuiltIn + ", sortOrder=" + this.sortOrder + ", updatedAt=" + this.updatedAt + ")";
    }

    public /* synthetic */ SubAgentDefinition(int seen0, String id, String name, String description, String instructions, String modelGroupId, ThinkingLevel thinkingLevelOverride, boolean isBuiltIn, int sortOrder, long updatedAt, SerializationConstructorMarker serializationConstructorMarker) {
        if (6 != (seen0 & 6)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 6, SubAgentDefinition$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.id = UUID.randomUUID().toString();
        } else {
            this.id = id;
        }
        this.name = name;
        this.description = description;
        if ((seen0 & 8) == 0) {
            this.instructions = "";
        } else {
            this.instructions = instructions;
        }
        if ((seen0 & 16) == 0) {
            this.modelGroupId = null;
        } else {
            this.modelGroupId = modelGroupId;
        }
        if ((seen0 & 32) == 0) {
            this.thinkingLevelOverride = null;
        } else {
            this.thinkingLevelOverride = thinkingLevelOverride;
        }
        if ((seen0 & 64) == 0) {
            this.isBuiltIn = false;
        } else {
            this.isBuiltIn = isBuiltIn;
        }
        if ((seen0 & 128) == 0) {
            this.sortOrder = 0;
        } else {
            this.sortOrder = sortOrder;
        }
        if ((seen0 & 256) == 0) {
            this.updatedAt = System.currentTimeMillis();
        } else {
            this.updatedAt = updatedAt;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(SubAgentDefinition self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.description);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.instructions, "")) {
            output.encodeStringElement(serialDesc, 3, self.instructions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.modelGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.modelGroupId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.thinkingLevelOverride != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, ThinkingLevelSerializer.INSTANCE, self.thinkingLevelOverride);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isBuiltIn) {
            output.encodeBooleanElement(serialDesc, 6, self.isBuiltIn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.sortOrder != 0) {
            output.encodeIntElement(serialDesc, 7, self.sortOrder);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.updatedAt != System.currentTimeMillis()) {
            output.encodeSerializableElement(serialDesc, 8, Iso8601MillisSerializer.INSTANCE, Long.valueOf(self.updatedAt));
        }
    }

    public SubAgentDefinition(String id, String name, String description, String instructions, String modelGroupId, ThinkingLevel thinkingLevelOverride, boolean isBuiltIn, int sortOrder, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        this.id = id;
        this.name = name;
        this.description = description;
        this.instructions = instructions;
        this.modelGroupId = modelGroupId;
        this.thinkingLevelOverride = thinkingLevelOverride;
        this.isBuiltIn = isBuiltIn;
        this.sortOrder = sortOrder;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ SubAgentDefinition(String str, String str2, String str3, String str4, String str5, ThinkingLevel thinkingLevel, boolean z, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : thinkingLevel, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final void setInstructions(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instructions = str;
    }

    public final String getModelGroupId() {
        return this.modelGroupId;
    }

    public final void setModelGroupId(String str) {
        this.modelGroupId = str;
    }

    public final ThinkingLevel getThinkingLevelOverride() {
        return this.thinkingLevelOverride;
    }

    public final void setThinkingLevelOverride(ThinkingLevel thinkingLevel) {
        this.thinkingLevelOverride = thinkingLevel;
    }

    public final boolean isBuiltIn() {
        return this.isBuiltIn;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final void setSortOrder(int i) {
        this.sortOrder = i;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public final String displayName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.isBuiltIn) {
            return this.name;
        }
        String string = context.getString(R.string.sub_agent_builtin_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String displayDescription(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.isBuiltIn) {
            return this.description;
        }
        String string = context.getString(R.string.sub_agent_builtin_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final SubAgentDefinition clamped() {
        return copy$default(this, null, StringsKt.take(this.name, 40), StringsKt.take(this.description, 200), StringsKt.take(this.instructions, 4000), null, null, false, 0, 0L, 497, null);
    }

    public final boolean getExceedsLimits() {
        return this.name.length() > 40 || this.description.length() > 200 || this.instructions.length() > 4000;
    }

    /* JADX INFO: compiled from: SubAgentDefinition.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/data/model/SubAgentDefinition$Companion;", "", "<init>", "()V", "BUILT_IN_ID", "", "TOOL_NAME", "BUILT_IN_NAME", "BUILT_IN_DESCRIPTION", "makeBuiltIn", "Lcom/openminis/app/data/model/SubAgentDefinition;", "sortOrder", "", "serializer", "Lkotlinx/serialization/KSerializer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SubAgentDefinition> serializer() {
            return SubAgentDefinition$$serializer.INSTANCE;
        }

        public static /* synthetic */ SubAgentDefinition makeBuiltIn$default(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            return companion.makeBuiltIn(i);
        }

        public final SubAgentDefinition makeBuiltIn(int sortOrder) {
            return new SubAgentDefinition(SubAgentDefinition.BUILT_IN_ID, SubAgentDefinition.BUILT_IN_NAME, SubAgentDefinition.BUILT_IN_DESCRIPTION, "", (String) null, (ThinkingLevel) null, true, sortOrder, 0L, 288, (DefaultConstructorMarker) null);
        }
    }
}
