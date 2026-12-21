package com.openminis.app.provider.thinking;

import com.openminis.app.data.model.ThinkingLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingRuleResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b.\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¨\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\rHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010 R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010 R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010 R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018¨\u0006;"}, d2 = {"Lcom/openminis/app/provider/thinking/ThinkingResolveContext;", "", "modelId", "", "instanceId", "supportsReasoning", "", "declaredEffortValues", "", "declaresNoEffortTiers", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "maxTokens", "", "isOpenRouter", "usesUnifiedReasoningEffort", "isMistral", "isDashScope", "isCerebras", "isXAI", "offEffort", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;ZLcom/openminis/app/data/model/ThinkingLevel;IZZZZZZLjava/lang/String;)V", "getModelId", "()Ljava/lang/String;", "getInstanceId", "getSupportsReasoning", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeclaredEffortValues", "()Ljava/util/List;", "getDeclaresNoEffortTiers", "()Z", "getLevel", "()Lcom/openminis/app/data/model/ThinkingLevel;", "getMaxTokens", "()I", "getUsesUnifiedReasoningEffort", "getOffEffort", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;ZLcom/openminis/app/data/model/ThinkingLevel;IZZZZZZLjava/lang/String;)Lcom/openminis/app/provider/thinking/ThinkingResolveContext;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ThinkingResolveContext {
    public static final int $stable = 8;
    private final List<String> declaredEffortValues;
    private final boolean declaresNoEffortTiers;
    private final String instanceId;
    private final boolean isCerebras;
    private final boolean isDashScope;
    private final boolean isMistral;
    private final boolean isOpenRouter;
    private final boolean isXAI;
    private final ThinkingLevel level;
    private final int maxTokens;
    private final String modelId;
    private final String offEffort;
    private final Boolean supportsReasoning;
    private final boolean usesUnifiedReasoningEffort;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsMistral() {
        return this.isMistral;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsDashScope() {
        return this.isDashScope;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsCerebras() {
        return this.isCerebras;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsXAI() {
        return this.isXAI;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOffEffort() {
        return this.offEffort;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getSupportsReasoning() {
        return this.supportsReasoning;
    }

    public final List<String> component4() {
        return this.declaredEffortValues;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDeclaresNoEffortTiers() {
        return this.declaresNoEffortTiers;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ThinkingLevel getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaxTokens() {
        return this.maxTokens;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsOpenRouter() {
        return this.isOpenRouter;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getUsesUnifiedReasoningEffort() {
        return this.usesUnifiedReasoningEffort;
    }

    public final ThinkingResolveContext copy(String modelId, String instanceId, Boolean supportsReasoning, List<String> declaredEffortValues, boolean declaresNoEffortTiers, ThinkingLevel level, int maxTokens, boolean isOpenRouter, boolean usesUnifiedReasoningEffort, boolean isMistral, boolean isDashScope, boolean isCerebras, boolean isXAI, String offEffort) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(level, "level");
        return new ThinkingResolveContext(modelId, instanceId, supportsReasoning, declaredEffortValues, declaresNoEffortTiers, level, maxTokens, isOpenRouter, usesUnifiedReasoningEffort, isMistral, isDashScope, isCerebras, isXAI, offEffort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThinkingResolveContext)) {
            return false;
        }
        ThinkingResolveContext thinkingResolveContext = (ThinkingResolveContext) other;
        return Intrinsics.areEqual(this.modelId, thinkingResolveContext.modelId) && Intrinsics.areEqual(this.instanceId, thinkingResolveContext.instanceId) && Intrinsics.areEqual(this.supportsReasoning, thinkingResolveContext.supportsReasoning) && Intrinsics.areEqual(this.declaredEffortValues, thinkingResolveContext.declaredEffortValues) && this.declaresNoEffortTiers == thinkingResolveContext.declaresNoEffortTiers && this.level == thinkingResolveContext.level && this.maxTokens == thinkingResolveContext.maxTokens && this.isOpenRouter == thinkingResolveContext.isOpenRouter && this.usesUnifiedReasoningEffort == thinkingResolveContext.usesUnifiedReasoningEffort && this.isMistral == thinkingResolveContext.isMistral && this.isDashScope == thinkingResolveContext.isDashScope && this.isCerebras == thinkingResolveContext.isCerebras && this.isXAI == thinkingResolveContext.isXAI && Intrinsics.areEqual(this.offEffort, thinkingResolveContext.offEffort);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.modelId.hashCode() * 31) + (this.instanceId == null ? 0 : this.instanceId.hashCode())) * 31) + (this.supportsReasoning == null ? 0 : this.supportsReasoning.hashCode())) * 31) + (this.declaredEffortValues == null ? 0 : this.declaredEffortValues.hashCode())) * 31) + Boolean.hashCode(this.declaresNoEffortTiers)) * 31) + this.level.hashCode()) * 31) + Integer.hashCode(this.maxTokens)) * 31) + Boolean.hashCode(this.isOpenRouter)) * 31) + Boolean.hashCode(this.usesUnifiedReasoningEffort)) * 31) + Boolean.hashCode(this.isMistral)) * 31) + Boolean.hashCode(this.isDashScope)) * 31) + Boolean.hashCode(this.isCerebras)) * 31) + Boolean.hashCode(this.isXAI)) * 31) + (this.offEffort != null ? this.offEffort.hashCode() : 0);
    }

    public String toString() {
        return "ThinkingResolveContext(modelId=" + this.modelId + ", instanceId=" + this.instanceId + ", supportsReasoning=" + this.supportsReasoning + ", declaredEffortValues=" + this.declaredEffortValues + ", declaresNoEffortTiers=" + this.declaresNoEffortTiers + ", level=" + this.level + ", maxTokens=" + this.maxTokens + ", isOpenRouter=" + this.isOpenRouter + ", usesUnifiedReasoningEffort=" + this.usesUnifiedReasoningEffort + ", isMistral=" + this.isMistral + ", isDashScope=" + this.isDashScope + ", isCerebras=" + this.isCerebras + ", isXAI=" + this.isXAI + ", offEffort=" + this.offEffort + ")";
    }

    public ThinkingResolveContext(String modelId, String instanceId, Boolean supportsReasoning, List<String> list, boolean declaresNoEffortTiers, ThinkingLevel level, int maxTokens, boolean isOpenRouter, boolean usesUnifiedReasoningEffort, boolean isMistral, boolean isDashScope, boolean isCerebras, boolean isXAI, String offEffort) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(level, "level");
        this.modelId = modelId;
        this.instanceId = instanceId;
        this.supportsReasoning = supportsReasoning;
        this.declaredEffortValues = list;
        this.declaresNoEffortTiers = declaresNoEffortTiers;
        this.level = level;
        this.maxTokens = maxTokens;
        this.isOpenRouter = isOpenRouter;
        this.usesUnifiedReasoningEffort = usesUnifiedReasoningEffort;
        this.isMistral = isMistral;
        this.isDashScope = isDashScope;
        this.isCerebras = isCerebras;
        this.isXAI = isXAI;
        this.offEffort = offEffort;
    }

    public /* synthetic */ ThinkingResolveContext(String str, String str2, Boolean bool, List list, boolean z, ThinkingLevel thinkingLevel, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, bool, list, (i2 & 16) != 0 ? false : z, thinkingLevel, i, z2, z3, z4, z5, (i2 & 2048) != 0 ? false : z6, (i2 & 4096) != 0 ? false : z7, str3);
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final Boolean getSupportsReasoning() {
        return this.supportsReasoning;
    }

    public final List<String> getDeclaredEffortValues() {
        return this.declaredEffortValues;
    }

    public final boolean getDeclaresNoEffortTiers() {
        return this.declaresNoEffortTiers;
    }

    public final ThinkingLevel getLevel() {
        return this.level;
    }

    public final int getMaxTokens() {
        return this.maxTokens;
    }

    public final boolean isOpenRouter() {
        return this.isOpenRouter;
    }

    public final boolean getUsesUnifiedReasoningEffort() {
        return this.usesUnifiedReasoningEffort;
    }

    public final boolean isMistral() {
        return this.isMistral;
    }

    public final boolean isDashScope() {
        return this.isDashScope;
    }

    public final boolean isCerebras() {
        return this.isCerebras;
    }

    public final boolean isXAI() {
        return this.isXAI;
    }

    public final String getOffEffort() {
        return this.offEffort;
    }
}
