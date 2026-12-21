package com.openminis.app.mibot.vault;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultModel.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"optStringOrNull", "", "Lorg/json/JSONObject;", "key", "objects", "", "Lorg/json/JSONArray;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VaultModelKt {
    public static final String optStringOrNull(JSONObject $this$optStringOrNull, String key) {
        Intrinsics.checkNotNullParameter($this$optStringOrNull, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!$this$optStringOrNull.has(key) || $this$optStringOrNull.isNull(key)) {
            return null;
        }
        String it = $this$optStringOrNull.optString(key);
        Intrinsics.checkNotNull(it);
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    public static final List<JSONObject> objects(JSONArray $this$objects) {
        Intrinsics.checkNotNullParameter($this$objects, "<this>");
        Iterable $this$mapNotNull$iv = RangesKt.until(0, $this$objects.length());
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject jSONObjectOptJSONObject = $this$objects.optJSONObject(element$iv$iv$iv);
            if (jSONObjectOptJSONObject != null) {
                destination$iv$iv.add(jSONObjectOptJSONObject);
            }
        }
        return (List) destination$iv$iv;
    }
}
