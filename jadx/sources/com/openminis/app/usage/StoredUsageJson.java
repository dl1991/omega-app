package com.openminis.app.usage;

import com.openminis.app.data.model.LLMUsage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: StoredUsage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/usage/StoredUsageJson;", "", "<init>", "()V", "parse", "Lcom/openminis/app/usage/StoredUsageParse;", "text", "", "fromObject", "Lcom/openminis/app/usage/StoredUsage;", "o", "Lorg/json/JSONObject;", "extraFields", "usage", "Lcom/openminis/app/data/model/LLMUsage;", "markCopied", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StoredUsageJson {
    public static final int $stable = 0;
    public static final StoredUsageJson INSTANCE = new StoredUsageJson();

    private StoredUsageJson() {
    }

    public final StoredUsageParse parse(String text) {
        String str = text;
        if (str == null || StringsKt.isBlank(str)) {
            return StoredUsageParse.NoUsage.INSTANCE;
        }
        try {
            JSONObject o = new JSONObject(text);
            return new StoredUsageParse.Valid(fromObject(o));
        } catch (JSONException e) {
            return StoredUsageParse.Invalid.INSTANCE;
        }
    }

    public final StoredUsage fromObject(JSONObject o) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(o, "o");
        long output = UsageNumbers.INSTANCE.stored(o, "outputTokens");
        long jStored = UsageNumbers.INSTANCE.stored(o, "inputTokens");
        long jStored2 = UsageNumbers.INSTANCE.stored(o, "cacheReadTokens", "cacheReadInputTokens");
        long jStored3 = UsageNumbers.INSTANCE.stored(o, "cacheCreationTokens", "cacheCreationInputTokens");
        if (o.has("reasoningTokens")) {
            Long lCount = UsageNumbers.INSTANCE.count(o.opt("reasoningTokens"));
            lValueOf = Long.valueOf(Math.min(lCount != null ? lCount.longValue() : 0L, output));
        } else {
            lValueOf = null;
        }
        Object objOpt = o.opt("cacheReported");
        return new StoredUsage(jStored, jStored2, jStored3, output, lValueOf, objOpt instanceof Boolean ? (Boolean) objOpt : null, Intrinsics.areEqual(o.opt("copied"), (Object) true));
    }

    public final String extraFields(LLMUsage usage) {
        Intrinsics.checkNotNullParameter(usage, "usage");
        StringBuilder $this$extraFields_u24lambda_u242 = new StringBuilder();
        Integer reasoningTokens = usage.getReasoningTokens();
        if (reasoningTokens != null) {
            int it = reasoningTokens.intValue();
            $this$extraFields_u24lambda_u242.append(",\"reasoningTokens\":").append(it);
        }
        Boolean cacheReported = usage.getCacheReported();
        if (cacheReported != null) {
            boolean it2 = cacheReported.booleanValue();
            $this$extraFields_u24lambda_u242.append(",\"cacheReported\":").append(it2);
        }
        return $this$extraFields_u24lambda_u242.toString();
    }

    public final String markCopied(String usage) {
        String str = usage;
        if (str == null || StringsKt.isBlank(str)) {
            return usage;
        }
        try {
            JSONObject o = new JSONObject(usage);
            return Intrinsics.areEqual(o.opt("copied"), (Object) true) ? usage : o.put("copied", true).toString();
        } catch (JSONException e) {
            return usage;
        }
    }
}
