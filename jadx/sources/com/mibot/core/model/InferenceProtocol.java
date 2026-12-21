package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: InferenceRequest.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/model/InferenceProtocol;", "", "provider", "", "instruction", "messages", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProvider", "()Ljava/lang/String;", "getInstruction", "getMessages", "Chat", "Responses", "Anthropic", "Gemini", "usageIn", "Lcom/mibot/core/model/ReportedTokens;", "packet", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum InferenceProtocol {
    Chat("openai_compatible", null, "messages"),
    Responses("openai_compatible", "instructions", "input"),
    Anthropic("anthropic", "system", "messages"),
    Gemini("gcp.gemini", "systemInstruction", "contents");

    private final String instruction;
    private final String messages;
    private final String provider;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: compiled from: InferenceRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InferenceProtocol.values().length];
            try {
                iArr[InferenceProtocol.Responses.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[InferenceProtocol.Anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[InferenceProtocol.Gemini.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[InferenceProtocol.Chat.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    InferenceProtocol(String provider, String instruction, String messages) {
        this.provider = provider;
        this.instruction = instruction;
        this.messages = messages;
    }

    public final String getInstruction() {
        return this.instruction;
    }

    public final String getMessages() {
        return this.messages;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final ReportedTokens usageIn(JsonObject packet) {
        JsonElement envelope;
        Intrinsics.checkNotNullParameter(packet, "packet");
        Integer input = null;
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                Object obj = packet.get("response");
                JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
                if (jsonObject == null || (envelope = (JsonElement) jsonObject.get((Object) "usage")) == null) {
                    envelope = (JsonElement) packet.get("usage");
                }
                break;
            case 2:
                Object obj2 = packet.get("message");
                JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                if (jsonObject2 == null || (envelope = (JsonElement) jsonObject2.get((Object) "usage")) == null) {
                    envelope = (JsonElement) packet.get("usage");
                }
                break;
            case 3:
                envelope = (JsonElement) packet.get("usageMetadata");
                break;
            case 4:
                envelope = (JsonElement) packet.get("usage");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        JsonObject u = envelope instanceof JsonObject ? (JsonObject) envelope : null;
        if (u == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return new ReportedTokens(usageIn$n(u, "input_tokens"), usageIn$n(u, "output_tokens"), usageIn$detail(u, "input_tokens_details", "cached_tokens"));
            case 2:
                Integer cache = usageIn$n(u, "cache_read_input_tokens");
                Integer numUsageIn$n = usageIn$n(u, "input_tokens");
                if (numUsageIn$n != null) {
                    int iIntValue = numUsageIn$n.intValue();
                    int iIntValue2 = cache != null ? cache.intValue() : 0;
                    Integer numUsageIn$n2 = usageIn$n(u, "cache_creation_input_tokens");
                    input = Integer.valueOf(iIntValue + iIntValue2 + (numUsageIn$n2 != null ? numUsageIn$n2.intValue() : 0));
                }
                return new ReportedTokens(input, usageIn$n(u, "output_tokens"), cache);
            case 3:
                Integer text = usageIn$n(u, "candidatesTokenCount");
                Integer thoughts = usageIn$n(u, "thoughtsTokenCount");
                Integer numUsageIn$n3 = usageIn$n(u, "promptTokenCount");
                input = (text == null && thoughts == null) ? null : Integer.valueOf((text != null ? text.intValue() : 0) + (thoughts != null ? thoughts.intValue() : 0));
                return new ReportedTokens(numUsageIn$n3, input, usageIn$n(u, "cachedContentTokenCount"));
            case 4:
                Integer hit = usageIn$n(u, "prompt_cache_hit_tokens");
                Integer miss = usageIn$n(u, "prompt_cache_miss_tokens");
                Integer numUsageIn$n4 = usageIn$n(u, "prompt_tokens");
                if (numUsageIn$n4 != null) {
                    input = numUsageIn$n4;
                } else if (hit != null && miss != null) {
                    input = Integer.valueOf(hit.intValue() + miss.intValue());
                }
                return new ReportedTokens(input, usageIn$n(u, "completion_tokens"), (Integer) CollectionsKt.maxOrNull((Iterable) CollectionsKt.listOfNotNull((Object[]) new Integer[]{hit, usageIn$detail(u, "prompt_tokens_details", "cached_tokens")})));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final Integer usageIn$n(JsonObject u, String k) {
        Object obj = u.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    private static final Integer usageIn$detail(JsonObject u, String key, String field) {
        Object obj = u.get((Object) key);
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) field) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    public static EnumEntries<InferenceProtocol> getEntries() {
        return $ENTRIES;
    }
}
