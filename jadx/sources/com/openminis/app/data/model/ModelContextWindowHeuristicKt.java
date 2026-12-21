package com.openminis.app.data.model;

import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: ModelContextWindowHeuristic.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"inferContextWindowTokens", "", "model", "Lcom/openminis/app/data/model/LLMModel;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelContextWindowHeuristicKt {
    public static final int inferContextWindowTokens(LLMModel model) {
        Regex it;
        Intrinsics.checkNotNullParameter(model, "model");
        Integer contextWindow = model.getContextWindow();
        boolean z = true;
        if (contextWindow != null) {
            int it2 = contextWindow.intValue();
            int it3 = it2 > 0 ? 1 : 0;
            if (it3 == 0) {
                contextWindow = null;
            }
            if (contextWindow != null) {
                int it4 = contextWindow.intValue();
                return it4;
            }
        }
        String idLower = model.getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(idLower, "toLowerCase(...)");
        Iterable millionClassPatterns = CollectionsKt.listOf((Object[]) new Regex[]{new Regex("claude-.*-1m"), new Regex("claude-opus-4-[5678]"), new Regex("claude-sonnet-4-[567]")});
        Iterable $this$any$iv = millionClassPatterns;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it5 = $this$any$iv.iterator();
            do {
                if (!it5.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it5.next();
                it = (Regex) element$iv;
            } while (!it.containsMatchIn(idLower));
        } else {
            z = false;
        }
        if (z || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini-2.5-pro", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini-2.0-pro", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini-1.5-pro", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini-2.5-flash", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini-3-pro", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "gemini-3-flash", false, 2, (Object) null)) {
            return DurationKt.NANOS_IN_MILLIS;
        }
        if (StringsKt.startsWith$default(idLower, "claude-", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/claude-", false, 2, (Object) null)) {
            return 200000;
        }
        if (StringsKt.startsWith$default(idLower, "gpt-4o", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/gpt-4o", false, 2, (Object) null) || StringsKt.startsWith$default(idLower, "gpt-4-turbo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/gpt-4-turbo", false, 2, (Object) null)) {
            return 128000;
        }
        if (StringsKt.startsWith$default(idLower, "gpt-5", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/gpt-5", false, 2, (Object) null)) {
            return 400000;
        }
        if (StringsKt.startsWith$default(idLower, "gpt-4", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/gpt-4", false, 2, (Object) null)) {
            return 8000;
        }
        if (StringsKt.startsWith$default(idLower, "gpt-3.5", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/gpt-3.5", false, 2, (Object) null)) {
            return 16000;
        }
        if (StringsKt.startsWith$default(idLower, "o3", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/o3", false, 2, (Object) null) || StringsKt.startsWith$default(idLower, "o4", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/o4", false, 2, (Object) null) || StringsKt.startsWith$default(idLower, "codex", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/codex", false, 2, (Object) null)) {
            return 200000;
        }
        if (StringsKt.startsWith$default(idLower, "deepseek-", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/deepseek-", false, 2, (Object) null)) {
            return 128000;
        }
        if (!StringsKt.startsWith$default(idLower, "grok", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) idLower, (CharSequence) "/grok", false, 2, (Object) null)) {
            return 128000;
        }
        if (StringsKt.contains$default((CharSequence) idLower, (CharSequence) "grok-2", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) idLower, (CharSequence) "grok-3", false, 2, (Object) null)) {
            return 131072;
        }
        return 256000;
    }
}
