package com.openminis.app.data.model;

import com.mibot.core.verify.Verifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModality.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a\n\u0010\u0016\u001a\u00020\u0003*\u00020\u0003\" \u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\" \u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\"\u0015\u0010\b\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u0015\u0010\u0010\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\"\u0015\u0010\u0012\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b\"\u0015\u0010\u0013\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000b\"\u0015\u0010\u0014\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000b\"\u0015\u0010\u0015\u001a\u00020\t*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0017"}, d2 = {"normalizedInputs", "", "", "Lcom/openminis/app/data/model/LLMModel;", "getNormalizedInputs", "(Lcom/openminis/app/data/model/LLMModel;)Ljava/util/List;", "normalizedOutputs", "getNormalizedOutputs", "hasAudioInput", "", "getHasAudioInput", "(Lcom/openminis/app/data/model/LLMModel;)Z", "hasAudioOutput", "getHasAudioOutput", "hasImageInput", "getHasImageInput", "hasVoiceModality", "getHasVoiceModality", "isVoiceInputCandidate", "isVoiceOutputCandidate", "isVoiceCandidate", "isVoiceTemplateSeedShape", "withInferredVoiceModality", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceModalityKt {
    private static final List<String> getNormalizedInputs(LLMModel $this$normalizedInputs) {
        return LLMModelKt.normalizeModalities($this$normalizedInputs.getInputModalities());
    }

    private static final List<String> getNormalizedOutputs(LLMModel $this$normalizedOutputs) {
        return LLMModelKt.normalizeModalities($this$normalizedOutputs.getOutputModalities());
    }

    public static final boolean getHasAudioInput(LLMModel $this$hasAudioInput) {
        Intrinsics.checkNotNullParameter($this$hasAudioInput, "<this>");
        List<String> effectiveInputModalities = LLMModelKt.getEffectiveInputModalities($this$hasAudioInput);
        return effectiveInputModalities != null && effectiveInputModalities.contains("audio");
    }

    public static final boolean getHasAudioOutput(LLMModel $this$hasAudioOutput) {
        Intrinsics.checkNotNullParameter($this$hasAudioOutput, "<this>");
        List<String> effectiveOutputModalities = LLMModelKt.getEffectiveOutputModalities($this$hasAudioOutput);
        return effectiveOutputModalities != null && effectiveOutputModalities.contains("audio");
    }

    public static final boolean getHasImageInput(LLMModel $this$hasImageInput) {
        Intrinsics.checkNotNullParameter($this$hasImageInput, "<this>");
        List<String> effectiveInputModalities = LLMModelKt.getEffectiveInputModalities($this$hasImageInput);
        return effectiveInputModalities != null && effectiveInputModalities.contains(Verifier.IMAGE);
    }

    public static final boolean getHasVoiceModality(LLMModel $this$hasVoiceModality) {
        Intrinsics.checkNotNullParameter($this$hasVoiceModality, "<this>");
        return getHasAudioInput($this$hasVoiceModality) || getHasAudioOutput($this$hasVoiceModality);
    }

    public static final boolean isVoiceInputCandidate(LLMModel $this$isVoiceInputCandidate) {
        Intrinsics.checkNotNullParameter($this$isVoiceInputCandidate, "<this>");
        String voiceRole = $this$isVoiceInputCandidate.getVoiceRole();
        if (voiceRole == null) {
            return getHasAudioInput($this$isVoiceInputCandidate);
        }
        if (Intrinsics.areEqual(voiceRole, VoiceRole.STT)) {
            return true;
        }
        return VoiceRole.INSTANCE.getOPENROUTER_CHAT_AUDIO_MODELS().contains($this$isVoiceInputCandidate.getId());
    }

    public static final boolean isVoiceOutputCandidate(LLMModel $this$isVoiceOutputCandidate) {
        Intrinsics.checkNotNullParameter($this$isVoiceOutputCandidate, "<this>");
        String voiceRole = $this$isVoiceOutputCandidate.getVoiceRole();
        if (voiceRole == null) {
            return getHasAudioOutput($this$isVoiceOutputCandidate);
        }
        if (Intrinsics.areEqual(voiceRole, VoiceRole.TTS)) {
            return true;
        }
        return VoiceRole.INSTANCE.getOPENROUTER_CHAT_AUDIO_MODELS().contains($this$isVoiceOutputCandidate.getId());
    }

    public static final boolean isVoiceCandidate(LLMModel $this$isVoiceCandidate) {
        Intrinsics.checkNotNullParameter($this$isVoiceCandidate, "<this>");
        return isVoiceInputCandidate($this$isVoiceCandidate) || isVoiceOutputCandidate($this$isVoiceCandidate);
    }

    public static final boolean isVoiceTemplateSeedShape(LLMModel $this$isVoiceTemplateSeedShape) {
        Intrinsics.checkNotNullParameter($this$isVoiceTemplateSeedShape, "<this>");
        List<String> normalizedInputs = getNormalizedInputs($this$isVoiceTemplateSeedShape);
        List<String> normalizedOutputs = getNormalizedOutputs($this$isVoiceTemplateSeedShape);
        boolean asrSeed = Intrinsics.areEqual(normalizedInputs, CollectionsKt.listOf("audio")) && normalizedOutputs == null;
        boolean ttsSeed = normalizedInputs == null && Intrinsics.areEqual(normalizedOutputs, CollectionsKt.listOf("audio"));
        return asrSeed || ttsSeed;
    }

    public static final LLMModel withInferredVoiceModality(LLMModel $this$withInferredVoiceModality) {
        Pair<List<String>, List<String>> pairInferDedicatedVoiceModality;
        Intrinsics.checkNotNullParameter($this$withInferredVoiceModality, "<this>");
        if ($this$withInferredVoiceModality.getInputModalities() == null && $this$withInferredVoiceModality.getOutputModalities() == null && (pairInferDedicatedVoiceModality = VoiceModality.INSTANCE.inferDedicatedVoiceModality($this$withInferredVoiceModality.getId(), $this$withInferredVoiceModality.getDisplayName())) != null) {
            return $this$withInferredVoiceModality.copy((13221 & 1) != 0 ? $this$withInferredVoiceModality.id : null, (13221 & 2) != 0 ? $this$withInferredVoiceModality.displayName : null, (13221 & 4) != 0 ? $this$withInferredVoiceModality.provider : null, (13221 & 8) != 0 ? $this$withInferredVoiceModality.contextWindow : null, (13221 & 16) != 0 ? $this$withInferredVoiceModality.maxOutputTokens : null, (13221 & 32) != 0 ? $this$withInferredVoiceModality.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? $this$withInferredVoiceModality.supportsReasoning : null, (13221 & 128) != 0 ? $this$withInferredVoiceModality.interleavedReasoningField : null, (13221 & 256) != 0 ? $this$withInferredVoiceModality.reasoningEffortValues : null, (13221 & 512) != 0 ? $this$withInferredVoiceModality.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? $this$withInferredVoiceModality.inputModalities : pairInferDedicatedVoiceModality.component1(), (13221 & 2048) != 0 ? $this$withInferredVoiceModality.outputModalities : pairInferDedicatedVoiceModality.component2(), (13221 & 4096) != 0 ? $this$withInferredVoiceModality.voiceRole : null, (13221 & 8192) != 0 ? $this$withInferredVoiceModality.serviceTiers : null);
        }
        return $this$withInferredVoiceModality;
    }
}
