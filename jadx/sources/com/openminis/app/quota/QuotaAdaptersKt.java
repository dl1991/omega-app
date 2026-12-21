package com.openminis.app.quota;

import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\u0010\t\u001a\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\rH\u0000\u001a\u001a\u0010\u000e\u001a\u00020\u0003*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0002\u001a\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0018H\u0002¨\u0006\u0019"}, d2 = {"obj", "Lkotlinx/serialization/json/JsonObject;", "key", "", "arr", "Lkotlinx/serialization/json/JsonArray;", "str", "bool", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "dec", "Ljava/math/BigDecimal;", "asObject", "Lkotlinx/serialization/json/JsonElement;", "vendorHost", "Lcom/openminis/app/quota/QuotaInstanceDescriptor;", "hosts", "", "officialProvenance", "Lcom/openminis/app/quota/QuotaProvenance;", "adapterId", "endpoint", "accountWideBinding", "Lcom/openminis/app/quota/QuotaPoolBinding;", "Lcom/openminis/app/quota/QuotaPoolKey;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuotaAdaptersKt {
    public static final JsonObject obj(JsonObject $this$obj, String key) {
        Intrinsics.checkNotNullParameter($this$obj, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = $this$obj.get((Object) key);
        if (obj instanceof JsonObject) {
            return (JsonObject) obj;
        }
        return null;
    }

    public static final JsonArray arr(JsonObject $this$arr, String key) {
        Intrinsics.checkNotNullParameter($this$arr, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = $this$arr.get((Object) key);
        if (obj instanceof JsonArray) {
            return (JsonArray) obj;
        }
        return null;
    }

    public static final String str(JsonObject $this$str, String key) {
        Intrinsics.checkNotNullParameter($this$str, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = $this$str.get((Object) key);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public static final Boolean bool(JsonObject $this$bool, String key) {
        Intrinsics.checkNotNullParameter($this$bool, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = $this$bool.get((Object) key);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getBooleanOrNull(jsonPrimitive);
        }
        return null;
    }

    public static final BigDecimal dec(JsonObject $this$dec, String key) {
        Intrinsics.checkNotNullParameter($this$dec, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return QuotaDecimalParser.INSTANCE.parse((JsonElement) $this$dec.get((Object) key));
    }

    public static final JsonObject asObject(JsonElement $this$asObject) {
        if ($this$asObject instanceof JsonObject) {
            return (JsonObject) $this$asObject;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String vendorHost(QuotaInstanceDescriptor $this$vendorHost, List<String> list) {
        String it = $this$vendorHost.getCustomHost();
        if (it != null) {
            if (!list.contains(it)) {
                it = null;
            }
            if (it != null) {
                return it;
            }
        }
        return list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaProvenance officialProvenance(String adapterId, String endpoint) {
        return new QuotaProvenance(QuotaSource.officialQuery, QuotaConfidence.documented, adapterId, endpoint, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaPoolBinding accountWideBinding(QuotaPoolKey key) {
        return new QuotaPoolBinding(key, QuotaPoolBinding.Target.Subject.INSTANCE, QuotaPoolBinding.Evidence.vendorDocumented);
    }
}
