package com.openminis.app.quota;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/quota/QuotaResponseShape;", "", "<init>", "()V", "describe", "", "value", "Lkotlinx/serialization/json/JsonElement;", "shape", "depth", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaResponseShape {
    public static final int $stable = 0;
    public static final QuotaResponseShape INSTANCE = new QuotaResponseShape();

    private QuotaResponseShape() {
    }

    public final String describe(JsonElement value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String text = shape(value, 0);
        if (text.length() <= 1200) {
            return text;
        }
        return StringsKt.take(text, 1200) + "...";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String shape(JsonElement value, int depth) {
        if (depth > 5) {
            return "...";
        }
        if (value instanceof JsonObject) {
            List keys = CollectionsKt.sorted(((JsonObject) value).keySet());
            Iterable $this$map$iv = CollectionsKt.take(keys, 30);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add("\"" + it + "\":" + INSTANCE.shape((JsonElement) MapsKt.getValue((Map) value, it), depth + 1));
            }
            List parts = (List) destination$iv$iv;
            return "{" + CollectionsKt.joinToString$default(parts, ",", null, null, 0, null, null, 62, null) + (keys.size() > 30 ? ",..." : "") + "}";
        }
        boolean z = false;
        if (value instanceof JsonArray) {
            if (((JsonArray) value).isEmpty()) {
                return "[]";
            }
            return "[" + shape(((JsonArray) value).get(0), depth + 1) + "]x" + ((JsonArray) value).size();
        }
        if (!(value instanceof JsonPrimitive)) {
            throw new NoWhenBranchMatchedException();
        }
        if (value instanceof JsonNull) {
            return AbstractJsonLexerKt.NULL;
        }
        if (((JsonPrimitive) value).getIsString()) {
            String s = ((JsonPrimitive) value).getContent();
            if (ClaudeSubscriptionQuotaAdapter.INSTANCE.parseIsoDate(s) == null && KimiCodeQuotaAdapter.INSTANCE.parseISO(s) == null) {
                return StringsKt.toDoubleOrNull(s) != null ? "numeric-string" : "string";
            }
            return "iso-date";
        }
        if (JsonElementKt.getBooleanOrNull((JsonPrimitive) value) != null) {
            return "bool";
        }
        CharSequence $this$any$iv = ((JsonPrimitive) value).getContent();
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            if (((element$iv == '.' || element$iv == 'e' || element$iv == 'E') ? (char) 1 : (char) 0) != 0) {
                z = true;
                break;
            }
        }
        return z ? "num" : "int";
    }
}
