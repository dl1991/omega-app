package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J'\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u000e\"\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/usage/ProviderUsageParser;", "", "<init>", "()V", "anthropic", "Lcom/openminis/app/usage/UsageChunk;", "u", "Lorg/json/JSONObject;", "openAIChat", "openAIResponses", "gemini", "maxPresent", "", "values", "", "([Ljava/lang/Long;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderUsageParser {
    public static final int $stable = 0;
    public static final ProviderUsageParser INSTANCE = new ProviderUsageParser();

    private ProviderUsageParser() {
    }

    public final UsageChunk anthropic(JSONObject u) {
        Intrinsics.checkNotNullParameter(u, "u");
        Long cacheWrite = UsageNumbers.INSTANCE.provider(u, "cache_creation_input_tokens");
        Long cacheRead = UsageNumbers.INSTANCE.provider(u, "cache_read_input_tokens");
        Long input = UsageNumbers.INSTANCE.provider(u, "input_tokens");
        return new UsageChunk(input, cacheRead, cacheWrite, UsageNumbers.INSTANCE.provider(u, "output_tokens"), null, (cacheRead == null && cacheWrite == null) ? false : true, input);
    }

    public final UsageChunk openAIChat(JSONObject u) {
        Long input;
        long j;
        Intrinsics.checkNotNullParameter(u, "u");
        JSONObject details = u.optJSONObject("prompt_tokens_details");
        Long[] lArr = new Long[3];
        lArr[0] = details != null ? UsageNumbers.INSTANCE.provider(details, "cached_tokens") : null;
        lArr[1] = UsageNumbers.INSTANCE.provider(u, "prompt_cache_hit_tokens");
        lArr[2] = UsageNumbers.INSTANCE.provider(u, "cached_tokens");
        Long cacheRead = maxPresent(lArr);
        Long[] lArr2 = new Long[2];
        lArr2[0] = details != null ? UsageNumbers.INSTANCE.provider(details, "cache_write_tokens") : null;
        lArr2[1] = details != null ? UsageNumbers.INSTANCE.provider(details, "cache_creation_input_tokens") : null;
        Long cacheWrite = maxPresent(lArr2);
        Long prompt = UsageNumbers.INSTANCE.provider(u, "prompt_tokens");
        long cr = cacheRead != null ? cacheRead.longValue() : 0L;
        long cw = cacheWrite != null ? cacheWrite.longValue() : 0L;
        if (prompt != null) {
            long it = prompt.longValue();
            if ((it - cr) - cw >= 0) {
                j = (it - cr) - cw;
            } else {
                j = it - cr >= 0 ? it - cr : it;
            }
            input = Long.valueOf(j);
        } else {
            input = null;
        }
        Long lProvider = UsageNumbers.INSTANCE.provider(u, "completion_tokens");
        JSONObject it2 = u.optJSONObject("completion_tokens_details");
        return new UsageChunk(input, cacheRead, cacheWrite, lProvider, it2 != null ? UsageNumbers.INSTANCE.provider(it2, "reasoning_tokens") : null, (cacheRead == null && cacheWrite == null) ? false : true, prompt);
    }

    public final UsageChunk openAIResponses(JSONObject u) {
        Long input;
        Intrinsics.checkNotNullParameter(u, "u");
        Long total = UsageNumbers.INSTANCE.provider(u, "input_tokens");
        JSONObject it = u.optJSONObject("input_tokens_details");
        Long cacheRead = it != null ? UsageNumbers.INSTANCE.provider(it, "cached_tokens") : null;
        if (total != null) {
            long t = total.longValue();
            if (cacheRead != null) {
                Long lValueOf = Long.valueOf(t - cacheRead.longValue());
                long d = lValueOf.longValue();
                if (!(d >= 0)) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    t = lValueOf.longValue();
                }
            }
            input = Long.valueOf(t);
        } else {
            input = null;
        }
        Long lProvider = UsageNumbers.INSTANCE.provider(u, "output_tokens");
        JSONObject it2 = u.optJSONObject("output_tokens_details");
        return new UsageChunk(input, cacheRead, null, lProvider, it2 != null ? UsageNumbers.INSTANCE.provider(it2, "reasoning_tokens") : null, cacheRead != null, total);
    }

    public final UsageChunk gemini(JSONObject u) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(u, "u");
        Long prompt = UsageNumbers.INSTANCE.provider(u, "promptTokenCount");
        Long cached = UsageNumbers.INSTANCE.provider(u, "cachedContentTokenCount");
        Long candidates = UsageNumbers.INSTANCE.provider(u, "candidatesTokenCount");
        Long thoughts = UsageNumbers.INSTANCE.provider(u, "thoughtsTokenCount");
        Long lValueOf2 = null;
        if (prompt != null) {
            long it = prompt.longValue();
            lValueOf = Long.valueOf(RangesKt.coerceAtLeast(it - (cached != null ? cached.longValue() : 0L), 0L));
        } else {
            lValueOf = null;
        }
        if (candidates != null || thoughts != null) {
            lValueOf2 = Long.valueOf((candidates != null ? candidates.longValue() : 0L) + (thoughts != null ? thoughts.longValue() : 0L));
        }
        return new UsageChunk(lValueOf, cached, null, lValueOf2, thoughts, cached != null, prompt);
    }

    private final Long maxPresent(Long... values) {
        return (Long) CollectionsKt.maxOrNull((Iterable) ArraysKt.filterNotNull(values));
    }
}
