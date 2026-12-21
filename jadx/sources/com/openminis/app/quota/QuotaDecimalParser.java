package com.openminis.app.quota;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/quota/QuotaDecimalParser;", "", "<init>", "()V", "allowed", "Lkotlin/text/Regex;", "parse", "Ljava/math/BigDecimal;", "value", "Lkotlinx/serialization/json/JsonElement;", "parseString", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaDecimalParser {
    public static final QuotaDecimalParser INSTANCE = new QuotaDecimalParser();
    private static final Regex allowed = new Regex("^[0-9.+\\-eE]+$");
    public static final int $stable = 8;

    private QuotaDecimalParser() {
    }

    public final BigDecimal parse(JsonElement value) {
        if (value == null || (value instanceof JsonNull) || !(value instanceof JsonPrimitive)) {
            return null;
        }
        if (!((JsonPrimitive) value).getIsString() && JsonElementKt.getBooleanOrNull((JsonPrimitive) value) != null) {
            return null;
        }
        return parseString(((JsonPrimitive) value).getContent());
    }

    public final BigDecimal parseString(String raw) {
        String s = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
        if (s == null) {
            s = "";
        }
        boolean z = true;
        if (!(s.length() == 0) && allowed.matches(s)) {
            CharSequence $this$none$iv = s;
            for (int i = 0; i < $this$none$iv.length(); i++) {
                char element$iv = $this$none$iv.charAt(i);
                if (Character.isDigit(element$iv)) {
                    z = false;
                    break;
                }
            }
            if (!z) {
                try {
                    return QuotaModelsKt.canonical(new BigDecimal(s));
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        }
        return null;
    }
}
