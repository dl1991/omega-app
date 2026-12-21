package com.openminis.app.provider;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonExt.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"safeOptString", "", "Lorg/json/JSONObject;", "key", "fallback", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JsonExtKt {
    public static /* synthetic */ String safeOptString$default(JSONObject jSONObject, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return safeOptString(jSONObject, str, str2);
    }

    public static final String safeOptString(JSONObject $this$safeOptString, String key, String fallback) {
        Intrinsics.checkNotNullParameter($this$safeOptString, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (!$this$safeOptString.has(key) || $this$safeOptString.isNull(key)) {
            return fallback;
        }
        String strOptString = $this$safeOptString.optString(key, fallback);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }
}
