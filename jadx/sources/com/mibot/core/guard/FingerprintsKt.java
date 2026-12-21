package com.mibot.core.guard;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Fingerprints.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\u0010\u000e\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u000f"}, d2 = {"DIAGNOSTIC_VERBS", "", "Lcom/mibot/core/tool/Verb;", "getDIAGNOSTIC_VERBS", "()Ljava/util/Set;", "PAGE_READ_VERBS", "getPAGE_READ_VERBS", "resultFingerprint", "", "content", "Lkotlinx/serialization/json/JsonObject;", "elementsHash", "elements", "Lkotlinx/serialization/json/JsonArray;", "(Lkotlinx/serialization/json/JsonArray;)Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FingerprintsKt {
    private static final Set<Verb> DIAGNOSTIC_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Screenshot, Verb.Describe, Verb.Diagnose, Verb.ViewPastScreens});
    private static final Set<Verb> PAGE_READ_VERBS = SetsKt.plus((Set) DIAGNOSTIC_VERBS, (Iterable) SetsKt.setOf((Object[]) new Verb[]{Verb.ReadPage, Verb.EvaluateJs, Verb.SiteCommand}));

    public static final Set<Verb> getDIAGNOSTIC_VERBS() {
        return DIAGNOSTIC_VERBS;
    }

    public static final Set<Verb> getPAGE_READ_VERBS() {
        return PAGE_READ_VERBS;
    }

    public static final long resultFingerprint(JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String text = new JsonObject(MapsKt.minus((Map<? extends String, ? extends V>) MapsKt.minus((Map<? extends String, ? extends V>) MapsKt.minus(content, "snapshotId"), "guard"), "advice")).toString();
        long h = -3750763034362895579L;
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            h = ((((long) b) & 255) ^ h) * 1099511628211L;
        }
        return h;
    }

    public static final Long elementsHash(JsonArray elements) {
        if (elements == null) {
            return null;
        }
        JsonArray $this$map$iv = elements;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement e = (JsonElement) item$iv$iv;
            JsonObject it = e instanceof JsonObject ? (JsonObject) e : null;
            if (it != null) {
                e = new JsonObject(MapsKt.minus(it, "ref"));
            }
            destination$iv$iv.add(e);
        }
        String text = new JsonArray((List) destination$iv$iv).toString();
        long h = -3750763034362895579L;
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            h = ((((long) b) & 255) ^ h) * 1099511628211L;
        }
        return Long.valueOf(h);
    }
}
