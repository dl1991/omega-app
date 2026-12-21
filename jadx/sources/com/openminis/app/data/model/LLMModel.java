package com.openminis.app.data.model;

import com.mibot.core.verify.Verifier;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.ui.chat.LargeContentGuardKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LLMModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002QRB»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015B¿\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\b\u00103\u001a\u0004\u0018\u00010\u0003J\b\u00104\u001a\u0004\u0018\u00010\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010#J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003JÈ\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\n2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0007HÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001J%\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0001¢\u0006\u0002\bPR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010$\u001a\u0004\b)\u0010#R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010.\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u0006S"}, d2 = {"Lcom/openminis/app/data/model/LLMModel;", "", "id", "", "displayName", "provider", "contextWindow", "", "maxOutputTokens", "limitsReportedByEndpoint", "", "supportsReasoning", "interleavedReasoningField", "reasoningEffortValues", "", "declaresNoEffortTiers", "inputModalities", "outputModalities", "voiceRole", "serviceTiers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getProvider", "getContextWindow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxOutputTokens", "getLimitsReportedByEndpoint", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSupportsReasoning", "getInterleavedReasoningField", "getReasoningEffortValues", "()Ljava/util/List;", "getDeclaresNoEffortTiers", "getInputModalities", "getOutputModalities", "getVoiceRole", "getServiceTiers", "isTextOutput", "()Z", "contextWindowTokens", "getContextWindowTokens", "()I", "capabilityPromptFragment", "agentBehaviorPromptFragment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/openminis/app/data/model/LLMModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class LLMModel {
    private static final List<LLMModel> allAnthropic;
    private static final List<LLMModel> allGemini;
    private static final List<LLMModel> allKimi;
    private static final List<LLMModel> allModels;
    private static final List<LLMModel> allOpenAI;
    private static final List<LLMModel> allOpenRouter;
    private static final List<LLMModel> allXAI;
    private static final LLMModel claudeFable5;
    private static final LLMModel claudeFable51;
    private static final LLMModel claudeHaiku45;
    private static final LLMModel claudeOpus46;
    private static final LLMModel claudeOpus48;
    private static final LLMModel claudeOpus55;
    private static final LLMModel claudeSonnet46;
    private static final LLMModel claudeSonnet5;
    private static final LLMModel claudeSonnet55;
    private static final LLMModel codexMini;
    private static final LLMModel gemini25Flash;
    private static final LLMModel gemini25FlashLite;
    private static final LLMModel gemini25Pro;
    private static final LLMModel gemini3Flash;
    private static final LLMModel gemini3Pro;
    private static final LLMModel gpt4o;
    private static final LLMModel gpt4oMini;
    private static final LLMModel gpt51CodexMax;
    private static final LLMModel gpt52;
    private static final LLMModel gpt52Codex;
    private static final LLMModel gpt53Codex;
    private static final LLMModel gpt55;
    private static final LLMModel grok3Mini;
    private static final LLMModel grok3MiniFast;
    private static final LLMModel grok420MultiAgent;
    private static final LLMModel grok420NonReasoning;
    private static final LLMModel grok420Reasoning;
    private static final LLMModel grok43;
    private static final LLMModel grok45;
    private static final LLMModel grok46;
    private static final LLMModel grok4Fast;
    private static final LLMModel grok4FastNonReasoning;
    private static final LLMModel grokBuild01;
    private static final LLMModel grokCodeFast1;
    private static final LLMModel grokComposer25Fast;
    private static final LLMModel kimiK2;
    private static final LLMModel kimiK3;
    private static final LLMModel o3;
    private static final LLMModel o4Mini;
    private static final LLMModel orClaudeSonnet4;
    private static final LLMModel orGemini25Flash;
    private static final LLMModel orGpt4o;
    private static final LLMModel orLlamaMaverick;
    private final Integer contextWindow;
    private final Boolean declaresNoEffortTiers;
    private final String displayName;
    private final String id;
    private final List<String> inputModalities;
    private final String interleavedReasoningField;
    private final Boolean limitsReportedByEndpoint;
    private final Integer maxOutputTokens;
    private final List<String> outputModalities;
    private final String provider;
    private final List<String> reasoningEffortValues;
    private final List<String> serviceTiers;
    private final Boolean supportsReasoning;
    private final String voiceRole;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), null, new ArrayListSerializer(StringSerializer.INSTANCE)};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getDeclaresNoEffortTiers() {
        return this.declaresNoEffortTiers;
    }

    public final List<String> component11() {
        return this.inputModalities;
    }

    public final List<String> component12() {
        return this.outputModalities;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getVoiceRole() {
        return this.voiceRole;
    }

    public final List<String> component14() {
        return this.serviceTiers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getContextWindow() {
        return this.contextWindow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getLimitsReportedByEndpoint() {
        return this.limitsReportedByEndpoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSupportsReasoning() {
        return this.supportsReasoning;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getInterleavedReasoningField() {
        return this.interleavedReasoningField;
    }

    public final List<String> component9() {
        return this.reasoningEffortValues;
    }

    public final LLMModel copy(String id, String displayName, String provider, Integer contextWindow, Integer maxOutputTokens, Boolean limitsReportedByEndpoint, Boolean supportsReasoning, String interleavedReasoningField, List<String> reasoningEffortValues, Boolean declaresNoEffortTiers, List<String> inputModalities, List<String> outputModalities, String voiceRole, List<String> serviceTiers) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new LLMModel(id, displayName, provider, contextWindow, maxOutputTokens, limitsReportedByEndpoint, supportsReasoning, interleavedReasoningField, reasoningEffortValues, declaresNoEffortTiers, inputModalities, outputModalities, voiceRole, serviceTiers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LLMModel)) {
            return false;
        }
        LLMModel lLMModel = (LLMModel) other;
        return Intrinsics.areEqual(this.id, lLMModel.id) && Intrinsics.areEqual(this.displayName, lLMModel.displayName) && Intrinsics.areEqual(this.provider, lLMModel.provider) && Intrinsics.areEqual(this.contextWindow, lLMModel.contextWindow) && Intrinsics.areEqual(this.maxOutputTokens, lLMModel.maxOutputTokens) && Intrinsics.areEqual(this.limitsReportedByEndpoint, lLMModel.limitsReportedByEndpoint) && Intrinsics.areEqual(this.supportsReasoning, lLMModel.supportsReasoning) && Intrinsics.areEqual(this.interleavedReasoningField, lLMModel.interleavedReasoningField) && Intrinsics.areEqual(this.reasoningEffortValues, lLMModel.reasoningEffortValues) && Intrinsics.areEqual(this.declaresNoEffortTiers, lLMModel.declaresNoEffortTiers) && Intrinsics.areEqual(this.inputModalities, lLMModel.inputModalities) && Intrinsics.areEqual(this.outputModalities, lLMModel.outputModalities) && Intrinsics.areEqual(this.voiceRole, lLMModel.voiceRole) && Intrinsics.areEqual(this.serviceTiers, lLMModel.serviceTiers);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.provider.hashCode()) * 31) + (this.contextWindow == null ? 0 : this.contextWindow.hashCode())) * 31) + (this.maxOutputTokens == null ? 0 : this.maxOutputTokens.hashCode())) * 31) + (this.limitsReportedByEndpoint == null ? 0 : this.limitsReportedByEndpoint.hashCode())) * 31) + (this.supportsReasoning == null ? 0 : this.supportsReasoning.hashCode())) * 31) + (this.interleavedReasoningField == null ? 0 : this.interleavedReasoningField.hashCode())) * 31) + (this.reasoningEffortValues == null ? 0 : this.reasoningEffortValues.hashCode())) * 31) + (this.declaresNoEffortTiers == null ? 0 : this.declaresNoEffortTiers.hashCode())) * 31) + (this.inputModalities == null ? 0 : this.inputModalities.hashCode())) * 31) + (this.outputModalities == null ? 0 : this.outputModalities.hashCode())) * 31) + (this.voiceRole == null ? 0 : this.voiceRole.hashCode())) * 31) + (this.serviceTiers != null ? this.serviceTiers.hashCode() : 0);
    }

    public String toString() {
        return "LLMModel(id=" + this.id + ", displayName=" + this.displayName + ", provider=" + this.provider + ", contextWindow=" + this.contextWindow + ", maxOutputTokens=" + this.maxOutputTokens + ", limitsReportedByEndpoint=" + this.limitsReportedByEndpoint + ", supportsReasoning=" + this.supportsReasoning + ", interleavedReasoningField=" + this.interleavedReasoningField + ", reasoningEffortValues=" + this.reasoningEffortValues + ", declaresNoEffortTiers=" + this.declaresNoEffortTiers + ", inputModalities=" + this.inputModalities + ", outputModalities=" + this.outputModalities + ", voiceRole=" + this.voiceRole + ", serviceTiers=" + this.serviceTiers + ")";
    }

    public /* synthetic */ LLMModel(int seen0, String id, String displayName, String provider, Integer contextWindow, Integer maxOutputTokens, Boolean limitsReportedByEndpoint, Boolean supportsReasoning, String interleavedReasoningField, List reasoningEffortValues, Boolean declaresNoEffortTiers, List inputModalities, List outputModalities, String voiceRole, List serviceTiers, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, LLMModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.displayName = displayName;
        this.provider = provider;
        if ((seen0 & 8) == 0) {
            this.contextWindow = null;
        } else {
            this.contextWindow = contextWindow;
        }
        if ((seen0 & 16) == 0) {
            this.maxOutputTokens = null;
        } else {
            this.maxOutputTokens = maxOutputTokens;
        }
        if ((seen0 & 32) == 0) {
            this.limitsReportedByEndpoint = null;
        } else {
            this.limitsReportedByEndpoint = limitsReportedByEndpoint;
        }
        if ((seen0 & 64) == 0) {
            this.supportsReasoning = null;
        } else {
            this.supportsReasoning = supportsReasoning;
        }
        if ((seen0 & 128) == 0) {
            this.interleavedReasoningField = null;
        } else {
            this.interleavedReasoningField = interleavedReasoningField;
        }
        if ((seen0 & 256) == 0) {
            this.reasoningEffortValues = null;
        } else {
            this.reasoningEffortValues = reasoningEffortValues;
        }
        if ((seen0 & 512) == 0) {
            this.declaresNoEffortTiers = null;
        } else {
            this.declaresNoEffortTiers = declaresNoEffortTiers;
        }
        if ((seen0 & 1024) == 0) {
            this.inputModalities = null;
        } else {
            this.inputModalities = inputModalities;
        }
        if ((seen0 & 2048) == 0) {
            this.outputModalities = null;
        } else {
            this.outputModalities = outputModalities;
        }
        if ((seen0 & 4096) == 0) {
            this.voiceRole = null;
        } else {
            this.voiceRole = voiceRole;
        }
        if ((seen0 & 8192) == 0) {
            this.serviceTiers = null;
        } else {
            this.serviceTiers = serviceTiers;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(LLMModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.displayName);
        output.encodeStringElement(serialDesc, 2, self.provider);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.contextWindow != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.contextWindow);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.maxOutputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.maxOutputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.limitsReportedByEndpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, BooleanSerializer.INSTANCE, self.limitsReportedByEndpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.supportsReasoning != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, BooleanSerializer.INSTANCE, self.supportsReasoning);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.interleavedReasoningField != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.interleavedReasoningField);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.reasoningEffortValues != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, kSerializerArr[8], self.reasoningEffortValues);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.declaresNoEffortTiers != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, BooleanSerializer.INSTANCE, self.declaresNoEffortTiers);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.inputModalities != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, kSerializerArr[10], self.inputModalities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.outputModalities != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, kSerializerArr[11], self.outputModalities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.voiceRole != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.voiceRole);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.serviceTiers != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, kSerializerArr[13], self.serviceTiers);
        }
    }

    public LLMModel(String id, String displayName, String provider, Integer contextWindow, Integer maxOutputTokens, Boolean limitsReportedByEndpoint, Boolean supportsReasoning, String interleavedReasoningField, List<String> list, Boolean declaresNoEffortTiers, List<String> list2, List<String> list3, String voiceRole, List<String> list4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.id = id;
        this.displayName = displayName;
        this.provider = provider;
        this.contextWindow = contextWindow;
        this.maxOutputTokens = maxOutputTokens;
        this.limitsReportedByEndpoint = limitsReportedByEndpoint;
        this.supportsReasoning = supportsReasoning;
        this.interleavedReasoningField = interleavedReasoningField;
        this.reasoningEffortValues = list;
        this.declaresNoEffortTiers = declaresNoEffortTiers;
        this.inputModalities = list2;
        this.outputModalities = list3;
        this.voiceRole = voiceRole;
        this.serviceTiers = list4;
    }

    public /* synthetic */ LLMModel(String str, String str2, String str3, Integer num, Integer num2, Boolean bool, Boolean bool2, String str4, List list, Boolean bool3, List list2, List list3, String str5, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : bool2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : list, (i & 512) != 0 ? null : bool3, (i & 1024) != 0 ? null : list2, (i & 2048) != 0 ? null : list3, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : list4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final Integer getContextWindow() {
        return this.contextWindow;
    }

    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final Boolean getLimitsReportedByEndpoint() {
        return this.limitsReportedByEndpoint;
    }

    public final Boolean getSupportsReasoning() {
        return this.supportsReasoning;
    }

    public final String getInterleavedReasoningField() {
        return this.interleavedReasoningField;
    }

    public final List<String> getReasoningEffortValues() {
        return this.reasoningEffortValues;
    }

    public final Boolean getDeclaresNoEffortTiers() {
        return this.declaresNoEffortTiers;
    }

    public final List<String> getInputModalities() {
        return this.inputModalities;
    }

    public final List<String> getOutputModalities() {
        return this.outputModalities;
    }

    public final String getVoiceRole() {
        return this.voiceRole;
    }

    public final List<String> getServiceTiers() {
        return this.serviceTiers;
    }

    /* JADX INFO: compiled from: LLMModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\bS\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020mJ\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00050pR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010(\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u001bR\u0011\u0010>\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0011\u0010B\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0011\u0010D\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u001bR\u0011\u0010H\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0011\u0010J\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0011\u0010L\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0011\u0010N\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0011\u0010P\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0011\u0010R\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0011\u0010T\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0007R\u0011\u0010V\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u0011\u0010X\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0007R\u0011\u0010Z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0007R\u0011\u0010\\\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0007R\u0011\u0010^\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u0011\u0010`\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0007R\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u001bR\u0011\u0010d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u0011\u0010f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007R\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\u001bR\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u001b¨\u0006q"}, d2 = {"Lcom/openminis/app/data/model/LLMModel$Companion;", "", "<init>", "()V", "claudeFable51", "Lcom/openminis/app/data/model/LLMModel;", "getClaudeFable51", "()Lcom/openminis/app/data/model/LLMModel;", "claudeFable5", "getClaudeFable5", "claudeOpus55", "getClaudeOpus55", "claudeOpus48", "getClaudeOpus48", "claudeOpus46", "getClaudeOpus46", "claudeSonnet55", "getClaudeSonnet55", "claudeSonnet5", "getClaudeSonnet5", "claudeSonnet46", "getClaudeSonnet46", "claudeHaiku45", "getClaudeHaiku45", "allAnthropic", "", "getAllAnthropic", "()Ljava/util/List;", "gemini3Pro", "getGemini3Pro", "gemini3Flash", "getGemini3Flash", "gemini25Pro", "getGemini25Pro", "gemini25Flash", "getGemini25Flash", "gemini25FlashLite", "getGemini25FlashLite", "allGemini", "getAllGemini", "gpt55", "getGpt55", "gpt53Codex", "getGpt53Codex", "gpt52Codex", "getGpt52Codex", "gpt51CodexMax", "getGpt51CodexMax", "gpt52", "getGpt52", "gpt4o", "getGpt4o", "gpt4oMini", "getGpt4oMini", "o3", "getO3", "o4Mini", "getO4Mini", "codexMini", "getCodexMini", "allOpenAI", "getAllOpenAI", "orClaudeSonnet4", "getOrClaudeSonnet4", "orGemini25Flash", "getOrGemini25Flash", "orGpt4o", "getOrGpt4o", "orLlamaMaverick", "getOrLlamaMaverick", "allOpenRouter", "getAllOpenRouter", "grok46", "getGrok46", "grok45", "getGrok45", "grok43", "getGrok43", "grok420Reasoning", "getGrok420Reasoning", "grok420NonReasoning", "getGrok420NonReasoning", "grok420MultiAgent", "getGrok420MultiAgent", "grokBuild01", "getGrokBuild01", "grok3Mini", "getGrok3Mini", "grok3MiniFast", "getGrok3MiniFast", "grokComposer25Fast", "getGrokComposer25Fast", "grok4Fast", "getGrok4Fast", "grok4FastNonReasoning", "getGrok4FastNonReasoning", "grokCodeFast1", "getGrokCodeFast1", "allXAI", "getAllXAI", "kimiK3", "getKimiK3", "kimiK2", "getKimiK2", "allKimi", "getAllKimi", "allModels", "getAllModels", "modelDisplayName", "", "fromId", "serializer", "Lkotlinx/serialization/KSerializer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<LLMModel> serializer() {
            return LLMModel$$serializer.INSTANCE;
        }

        public final LLMModel getClaudeFable51() {
            return LLMModel.claudeFable51;
        }

        public final LLMModel getClaudeFable5() {
            return LLMModel.claudeFable5;
        }

        public final LLMModel getClaudeOpus55() {
            return LLMModel.claudeOpus55;
        }

        public final LLMModel getClaudeOpus48() {
            return LLMModel.claudeOpus48;
        }

        public final LLMModel getClaudeOpus46() {
            return LLMModel.claudeOpus46;
        }

        public final LLMModel getClaudeSonnet55() {
            return LLMModel.claudeSonnet55;
        }

        public final LLMModel getClaudeSonnet5() {
            return LLMModel.claudeSonnet5;
        }

        public final LLMModel getClaudeSonnet46() {
            return LLMModel.claudeSonnet46;
        }

        public final LLMModel getClaudeHaiku45() {
            return LLMModel.claudeHaiku45;
        }

        public final List<LLMModel> getAllAnthropic() {
            return LLMModel.allAnthropic;
        }

        public final LLMModel getGemini3Pro() {
            return LLMModel.gemini3Pro;
        }

        public final LLMModel getGemini3Flash() {
            return LLMModel.gemini3Flash;
        }

        public final LLMModel getGemini25Pro() {
            return LLMModel.gemini25Pro;
        }

        public final LLMModel getGemini25Flash() {
            return LLMModel.gemini25Flash;
        }

        public final LLMModel getGemini25FlashLite() {
            return LLMModel.gemini25FlashLite;
        }

        public final List<LLMModel> getAllGemini() {
            return LLMModel.allGemini;
        }

        public final LLMModel getGpt55() {
            return LLMModel.gpt55;
        }

        public final LLMModel getGpt53Codex() {
            return LLMModel.gpt53Codex;
        }

        public final LLMModel getGpt52Codex() {
            return LLMModel.gpt52Codex;
        }

        public final LLMModel getGpt51CodexMax() {
            return LLMModel.gpt51CodexMax;
        }

        public final LLMModel getGpt52() {
            return LLMModel.gpt52;
        }

        public final LLMModel getGpt4o() {
            return LLMModel.gpt4o;
        }

        public final LLMModel getGpt4oMini() {
            return LLMModel.gpt4oMini;
        }

        public final LLMModel getO3() {
            return LLMModel.o3;
        }

        public final LLMModel getO4Mini() {
            return LLMModel.o4Mini;
        }

        public final LLMModel getCodexMini() {
            return LLMModel.codexMini;
        }

        public final List<LLMModel> getAllOpenAI() {
            return LLMModel.allOpenAI;
        }

        public final LLMModel getOrClaudeSonnet4() {
            return LLMModel.orClaudeSonnet4;
        }

        public final LLMModel getOrGemini25Flash() {
            return LLMModel.orGemini25Flash;
        }

        public final LLMModel getOrGpt4o() {
            return LLMModel.orGpt4o;
        }

        public final LLMModel getOrLlamaMaverick() {
            return LLMModel.orLlamaMaverick;
        }

        public final List<LLMModel> getAllOpenRouter() {
            return LLMModel.allOpenRouter;
        }

        public final LLMModel getGrok46() {
            return LLMModel.grok46;
        }

        public final LLMModel getGrok45() {
            return LLMModel.grok45;
        }

        public final LLMModel getGrok43() {
            return LLMModel.grok43;
        }

        public final LLMModel getGrok420Reasoning() {
            return LLMModel.grok420Reasoning;
        }

        public final LLMModel getGrok420NonReasoning() {
            return LLMModel.grok420NonReasoning;
        }

        public final LLMModel getGrok420MultiAgent() {
            return LLMModel.grok420MultiAgent;
        }

        public final LLMModel getGrokBuild01() {
            return LLMModel.grokBuild01;
        }

        public final LLMModel getGrok3Mini() {
            return LLMModel.grok3Mini;
        }

        public final LLMModel getGrok3MiniFast() {
            return LLMModel.grok3MiniFast;
        }

        public final LLMModel getGrokComposer25Fast() {
            return LLMModel.grokComposer25Fast;
        }

        public final LLMModel getGrok4Fast() {
            return LLMModel.grok4Fast;
        }

        public final LLMModel getGrok4FastNonReasoning() {
            return LLMModel.grok4FastNonReasoning;
        }

        public final LLMModel getGrokCodeFast1() {
            return LLMModel.grokCodeFast1;
        }

        public final List<LLMModel> getAllXAI() {
            return LLMModel.allXAI;
        }

        public final LLMModel getKimiK3() {
            return LLMModel.kimiK3;
        }

        public final LLMModel getKimiK2() {
            return LLMModel.kimiK2;
        }

        public final List<LLMModel> getAllKimi() {
            return LLMModel.allKimi;
        }

        public final List<LLMModel> getAllModels() {
            return LLMModel.allModels;
        }

        public final String modelDisplayName(String fromId) {
            Intrinsics.checkNotNullParameter(fromId, "fromId");
            if (StringsKt.isBlank(fromId)) {
                return fromId;
            }
            final Set upperTokens = SetsKt.setOf((Object[]) new String[]{"gpt", "glm", "oss", FolderEntity.ORIGIN_AI, "xl", "xxl", "vl", "llm", "moe", "api", "hd", "sd", "rp", "sft", "rl", "dpo", "gguf", "fp16", "bf16", "int4", "int8"});
            final Map brandRewrites = MapsKt.mapOf(TuplesKt.to("openai", "OpenAI"), TuplesKt.to("deepseek", "DeepSeek"), TuplesKt.to("chatgpt", "ChatGPT"), TuplesKt.to("llama", "Llama"), TuplesKt.to("gemma", "Gemma"), TuplesKt.to("phi", "Phi"), TuplesKt.to("mistral", "Mistral"), TuplesKt.to("mixtral", "Mixtral"), TuplesKt.to("qwen", "Qwen"), TuplesKt.to("yi", "Yi"));
            Iterable $this$filter$iv = StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.replace$default(fromId, IOUtils.DIR_SEPARATOR_UNIX, ' ', false, 4, (Object) null), Soundex.SILENT_MARKER, ' ', false, 4, (Object) null), new char[]{' '}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (it.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.model.LLMModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LLMModel.Companion.modelDisplayName$lambda$2(brandRewrites, upperTokens, (String) obj);
                }
            }, 30, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence modelDisplayName$lambda$2(Map $brandRewrites, Set $upperTokens, String token) {
            String string;
            Intrinsics.checkNotNullParameter(token, "token");
            String lower = token.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            if ($brandRewrites.containsKey(lower)) {
                Object obj = $brandRewrites.get(lower);
                Intrinsics.checkNotNull(obj);
                return (CharSequence) obj;
            }
            if ($upperTokens.contains(lower)) {
                String upperCase = lower.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            }
            if (token.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char it = token.charAt(0);
                StringBuilder sbAppend = sb.append((Object) CharsKt.titlecase(it));
                String strSubstring = token.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = sbAppend.append(strSubstring).toString();
            } else {
                string = token;
            }
            return string;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z = true;
        Integer numValueOf = Integer.valueOf(DurationKt.NANOS_IN_MILLIS);
        int i = 128000;
        List list = null;
        claudeFable51 = new LLMModel("claude-fable-5-1", "Claude Fable 5.1", "Anthropic", numValueOf, (Integer) i, (Boolean) null, (Boolean) z, (String) null, list, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        List list2 = null;
        List list3 = null;
        claudeFable5 = new LLMModel("claude-fable-5", "Claude Fable 5", "Anthropic", numValueOf, (Integer) i, (Boolean) null, (Boolean) z, (String) null, list2, (Boolean) null, list3, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        claudeOpus55 = new LLMModel("claude-opus-5-5", "Claude Opus 5.5", "Anthropic", numValueOf, (Integer) i, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        claudeOpus48 = new LLMModel("claude-opus-4-8", "Claude Opus 4.8", "Anthropic", numValueOf, (Integer) i, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        claudeOpus46 = new LLMModel("claude-opus-4-6", "Claude Opus 4.6", "Anthropic", numValueOf, (Integer) i, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        claudeSonnet55 = new LLMModel("claude-sonnet-5-5", "Claude Sonnet 5.5", "Anthropic", numValueOf, (Integer) i, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        int i2 = 64000;
        claudeSonnet5 = new LLMModel("claude-sonnet-5", "Claude Sonnet 5", "Anthropic", numValueOf, (Integer) i2, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        claudeSonnet46 = new LLMModel("claude-sonnet-4-6", "Claude Sonnet 4.6", "Anthropic", numValueOf, (Integer) i2, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        claudeHaiku45 = new LLMModel("claude-haiku-4-5", "Claude Haiku 4.5", "Anthropic", (Integer) 200000, (Integer) i2, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null);
        allAnthropic = CollectionsKt.listOf((Object[]) new LLMModel[]{claudeFable51, claudeFable5, claudeOpus55, claudeOpus48, claudeOpus46, claudeSonnet55, claudeSonnet5, claudeSonnet46, claudeHaiku45});
        int i3 = 16376;
        Integer num = null;
        Integer num2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        Boolean bool3 = null;
        gemini3Pro = new LLMModel("gemini-3-pro-preview", "Gemini 3 Pro (Preview)", "Google", num, num2, bool, bool2, str, (List) (null == true ? 1 : 0), bool3, (List) (null == true ? 1 : 0), list, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), i3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        int i4 = 16376;
        Integer num3 = null;
        Integer num4 = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        String str2 = null;
        Boolean bool6 = null;
        gemini3Flash = new LLMModel("gemini-3-flash-preview", "Gemini 3 Flash (Preview)", "Google", num3, num4, bool4, bool5, str2, (List) (null == true ? 1 : 0), bool6, (List) (null == true ? 1 : 0), list2, (String) (null == true ? 1 : 0), list3, i4, (DefaultConstructorMarker) (null == true ? 1 : 0));
        gemini25Pro = new LLMModel("gemini-2.5-pro", "Gemini 2.5 Pro", "Google", num, num2, bool, bool2, str, (List) (null == true ? 1 : 0), bool3, (List) (null == true ? 1 : 0), list, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), i3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        gemini25Flash = new LLMModel("gemini-2.5-flash", "Gemini 2.5 Flash", "Google", num3, num4, bool4, bool5, str2, (List) (null == true ? 1 : 0), bool6, (List) (null == true ? 1 : 0), list2, (String) (null == true ? 1 : 0), list3, i4, (DefaultConstructorMarker) (null == true ? 1 : 0));
        gemini25FlashLite = new LLMModel("gemini-2.5-flash-lite", "Gemini 2.5 Flash Lite", "Google", num, num2, bool, bool2, str, (List) (null == true ? 1 : 0), bool3, (List) (null == true ? 1 : 0), list, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), i3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        allGemini = CollectionsKt.listOf((Object[]) new LLMModel[]{gemini3Pro, gemini3Flash, gemini25Pro, gemini25Flash, gemini25FlashLite});
        gpt55 = new LLMModel("gpt-5.5", "GPT-5.5", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null);
        gpt53Codex = new LLMModel("gpt-5.3-codex", "GPT-5.3 Codex", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null);
        gpt52Codex = new LLMModel("gpt-5.2-codex", "GPT-5.2 Codex", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null);
        gpt51CodexMax = new LLMModel("gpt-5.1-codex-max", "GPT-5.1 Codex Max", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null);
        gpt52 = new LLMModel("gpt-5.2", "GPT-5.2", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null);
        gpt4o = new LLMModel("gpt-4o", "GPT-4o", "OpenAI", num, num2, bool, bool2, str, (List) (null == true ? 1 : 0), bool3, (List) (null == true ? 1 : 0), list, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), i3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        gpt4oMini = new LLMModel("gpt-4o-mini", "GPT-4o Mini", "OpenAI", num3, num4, bool4, bool5, str2, (List) (null == true ? 1 : 0), bool6, (List) (null == true ? 1 : 0), list2, (String) (null == true ? 1 : 0), list3, i4, (DefaultConstructorMarker) (null == true ? 1 : 0));
        o3 = new LLMModel("o3", "o3", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) z, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) (null == true ? 1 : 0));
        o4Mini = new LLMModel("o4-mini", "o4 Mini", "OpenAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        codexMini = new LLMModel("codex-mini-latest", "Codex Mini", "OpenAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        allOpenAI = CollectionsKt.listOf((Object[]) new LLMModel[]{gpt55, gpt53Codex, gpt52Codex, gpt51CodexMax, gpt52, gpt4o, gpt4oMini, o3, o4Mini, codexMini});
        Integer num5 = null;
        Integer num6 = null;
        Boolean bool7 = null;
        orClaudeSonnet4 = new LLMModel("anthropic/claude-sonnet-4", "Claude Sonnet 4", "OpenRouter", num5, num6, (Boolean) null, bool7, (String) null, (List) null, (Boolean) null, (List) (null == true ? 1 : 0), list, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), i3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        orGemini25Flash = new LLMModel("google/gemini-2.5-flash", "Gemini 2.5 Flash", "OpenRouter", num3, num4, bool4, bool5, str2, (List) (null == true ? 1 : 0), bool6, (List) (null == true ? 1 : 0), list2, (String) (null == true ? 1 : 0), list3, i4, (DefaultConstructorMarker) (null == true ? 1 : 0));
        orGpt4o = new LLMModel("openai/gpt-4o", "GPT-4o", "OpenRouter", num5, num6, (Boolean) (null == true ? 1 : 0), bool7, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), list, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), i3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        orLlamaMaverick = new LLMModel("meta-llama/llama-4-maverick", "Llama 4 Maverick", "OpenRouter", num3, num4, bool4, bool5, str2, (List) (null == true ? 1 : 0), bool6, (List) (null == true ? 1 : 0), list2, (String) (null == true ? 1 : 0), list3, i4, (DefaultConstructorMarker) (null == true ? 1 : 0));
        allOpenRouter = CollectionsKt.listOf((Object[]) new LLMModel[]{orClaudeSonnet4, orGemini25Flash, orGpt4o, orLlamaMaverick});
        grok46 = new LLMModel("grok-4.6", "Grok 4.6", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grok45 = new LLMModel("grok-4.5", "Grok 4.5", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grok43 = new LLMModel("grok-4.3", "Grok 4.3", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grok420Reasoning = new LLMModel("grok-4.20-0309-reasoning", "Grok 4.20 Reasoning", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        int i5 = 16376;
        DefaultConstructorMarker defaultConstructorMarker = null;
        List list4 = null;
        grok420NonReasoning = new LLMModel("grok-4.20-0309-non-reasoning", "Grok 4.20", "xAI", num6, (Integer) (null == true ? 1 : 0), bool7, (Boolean) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), list, (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), list4, i5, defaultConstructorMarker);
        grok420MultiAgent = new LLMModel("grok-4.20-multi-agent-0309", "Grok 4.20 Multi-Agent", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grokBuild01 = new LLMModel("grok-build-0.1", "Grok Build 0.1", "xAI", num6, (Integer) (null == true ? 1 : 0), bool7, (Boolean) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), list, (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), list4, i5, defaultConstructorMarker);
        grok3Mini = new LLMModel("grok-3-mini", "Grok 3 Mini", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grok3MiniFast = new LLMModel("grok-3-mini-fast", "Grok 3 Mini Fast", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grokComposer25Fast = new LLMModel("grok-composer-2.5-fast", "Grok Composer 2.5 Fast", "xAI", num6, (Integer) (null == true ? 1 : 0), bool7, (Boolean) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), list, (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), list4, i5, defaultConstructorMarker);
        grok4Fast = new LLMModel("grok-4-fast", "Grok 4 Fast", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        grok4FastNonReasoning = new LLMModel("grok-4-fast-non-reasoning", "Grok 4 Fast (Non-Reasoning)", "xAI", num6, (Integer) (null == true ? 1 : 0), bool7, (Boolean) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), list, (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), list4, i5, defaultConstructorMarker);
        grokCodeFast1 = new LLMModel("grok-code-fast-1", "Grok Code Fast 1", "xAI", (Integer) null, (Integer) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (Boolean) z, (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (Boolean) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), (List) (null == true ? 1 : 0), 16312, (DefaultConstructorMarker) null);
        allXAI = CollectionsKt.listOf((Object[]) new LLMModel[]{grok46, grok45, grok43, grok420Reasoning, grok420NonReasoning, grok420MultiAgent, grokBuild01, grok3Mini, grok3MiniFast, grokComposer25Fast, grok4Fast, grok4FastNonReasoning, grokCodeFast1});
        kimiK3 = new LLMModel("kimi-k3", "Kimi K3", "Kimi", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) (null == true ? 1 : 0), 16376, (DefaultConstructorMarker) null);
        kimiK2 = new LLMModel("kimi-k2", "Kimi K2", "Kimi", num3, num4, bool4, bool5, str2, (List) (null == true ? 1 : 0), bool6, (List) (null == true ? 1 : 0), list2, (String) (null == true ? 1 : 0), list3, i4, (DefaultConstructorMarker) (null == true ? 1 : 0));
        allKimi = CollectionsKt.listOf((Object[]) new LLMModel[]{kimiK3, kimiK2});
        allModels = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) allAnthropic, (Iterable) allGemini), (Iterable) allOpenAI), (Iterable) allOpenRouter), (Iterable) allXAI), (Iterable) allKimi);
    }

    public final boolean isTextOutput() {
        List<String> listNormalizeModalities = LLMModelKt.normalizeModalities(this.outputModalities);
        if (listNormalizeModalities == null) {
            return true;
        }
        return listNormalizeModalities.contains("text");
    }

    public final int getContextWindowTokens() {
        int it;
        Integer num = this.contextWindow;
        if (num != null && (it = num.intValue()) > 0) {
            return it;
        }
        String lid = this.id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lid, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "claude", false, 2, (Object) null)) {
            if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "haiku", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "claude-2", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "claude-3", false, 2, (Object) null)) {
                return 200000;
            }
            return DurationKt.NANOS_IN_MILLIS;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "gemini", false, 2, (Object) null)) {
            return StringsKt.contains$default((CharSequence) lid, (CharSequence) "1.0", false, 2, (Object) null) ? LargeContentGuardKt.LARGE_MESSAGE_THRESHOLD_CHARS : DurationKt.NANOS_IN_MILLIS;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "gpt-3.5", false, 2, (Object) null)) {
            return 16000;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "gpt-4o", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "gpt-4-turbo", false, 2, (Object) null)) {
            return 128000;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "gpt-5", false, 2, (Object) null)) {
            return 400000;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "gpt-4", false, 2, (Object) null)) {
            return 8000;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "o3", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "o4", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "codex", false, 2, (Object) null)) {
            return 200000;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "deepseek", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) lid, (CharSequence) "grok", false, 2, (Object) null)) {
            return 128000;
        }
        if (StringsKt.contains$default((CharSequence) lid, (CharSequence) "grok-2", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lid, (CharSequence) "grok-3", false, 2, (Object) null)) {
            return 131072;
        }
        return 256000;
    }

    public final String capabilityPromptFragment() {
        List<String> listNormalizeModalities = LLMModelKt.normalizeModalities(this.inputModalities);
        if (listNormalizeModalities == null) {
            listNormalizeModalities = CollectionsKt.emptyList();
        }
        boolean hasImage = listNormalizeModalities.contains(Verifier.IMAGE);
        boolean hasPdf = listNormalizeModalities.contains("pdf");
        boolean hasAudio = listNormalizeModalities.contains("audio");
        boolean hasVideo = listNormalizeModalities.contains("video");
        String str = null;
        if (hasImage && hasPdf && hasAudio && hasVideo) {
            return null;
        }
        List $this$capabilityPromptFragment_u24lambda_u241 = CollectionsKt.createListBuilder();
        if (hasImage) {
            $this$capabilityPromptFragment_u24lambda_u241.add("images");
        }
        if (hasPdf) {
            $this$capabilityPromptFragment_u24lambda_u241.add("PDFs");
        }
        if (hasAudio) {
            $this$capabilityPromptFragment_u24lambda_u241.add("audio");
        }
        if (hasVideo) {
            $this$capabilityPromptFragment_u24lambda_u241.add("video");
        }
        List natives = CollectionsKt.build($this$capabilityPromptFragment_u24lambda_u241);
        List $this$capabilityPromptFragment_u24lambda_u242 = CollectionsKt.createListBuilder();
        if (!hasImage) {
            $this$capabilityPromptFragment_u24lambda_u242.add("images");
        }
        if (!hasPdf) {
            $this$capabilityPromptFragment_u24lambda_u242.add("PDFs");
        }
        if (!hasAudio) {
            $this$capabilityPromptFragment_u24lambda_u242.add("audio");
        }
        if (!hasVideo) {
            $this$capabilityPromptFragment_u24lambda_u242.add("video");
        }
        List missing = CollectionsKt.build($this$capabilityPromptFragment_u24lambda_u242);
        StringBuilder sb = new StringBuilder();
        if (!natives.isEmpty()) {
            sb.append("You can natively process ").append(CollectionsKt.joinToString$default(natives, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)).append(". ");
        }
        if (!missing.isEmpty()) {
            sb.append("You cannot natively process ").append(CollectionsKt.joinToString$default(missing, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
            sb.append(" — for those formats, call shell_execute with ffmpeg or similar tools to extract text/metadata first.");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.trim((CharSequence) string).toString();
        if (!(string2.length() == 0)) {
            str = string2;
        }
        return str;
    }

    public final String agentBehaviorPromptFragment() {
        String idLower = this.id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(idLower, "toLowerCase(...)");
        String providerLower = this.provider.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(providerLower, "toLowerCase(...)");
        if (Intrinsics.areEqual(providerLower, "google")) {
            return "When you need to use a tool, invoke it via the function-calling mechanism directly. Do not emit tool invocations as plain text — they will not be executed.";
        }
        if (StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini", false, 2, (Object) null)) {
            return "When you need to use a tool, invoke it via the function-calling mechanism directly. Do not emit tool invocations as plain text — they will not be executed.";
        }
        boolean isCodex = StringsKt.contains$default((CharSequence) idLower, (CharSequence) "codex", false, 2, (Object) null) || new Regex("gpt-5(?:\\.\\d+)?-codex").containsMatchIn(idLower);
        if (isCodex) {
            return "Act autonomously: don't stop at analysis, don't ask for permission on reversible local actions, and never announce \"I will use tool X\" without actually calling X. Keep iterating until the task is fully complete.";
        }
        return null;
    }
}
