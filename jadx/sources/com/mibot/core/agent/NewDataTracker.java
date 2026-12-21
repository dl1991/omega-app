package com.mibot.core.agent;

import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.PlaceKind;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/agent/NewDataTracker;", "", "<init>", "()V", "seen", "", "", "value", "", "stale", "getStale", "()I", "after", "", "verb", "Lcom/mibot/core/tool/Verb;", "exec", "Lcom/mibot/core/tool/ToolExecution;", "fingerprint", "o", "Lcom/mibot/core/observation/Observation;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewDataTracker {
    public static final int LIMIT = 3;
    private final Set<Long> seen = new LinkedHashSet();
    private int stale;
    private static final Set<Verb> COLLECTION_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Query, Verb.Collect, Verb.PhoneExtract, Verb.ReadPage, Verb.EvaluateJs, Verb.SiteCommand, Verb.Scroll, Verb.Swipe});

    public final int getStale() {
        return this.stale;
    }

    public final boolean after(Verb verb, ToolExecution exec) {
        boolean fresh;
        Intrinsics.checkNotNullParameter(exec, "exec");
        if (!CollectionsKt.contains(COLLECTION_VERBS, verb) || !Intrinsics.areEqual(exec.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return false;
        }
        Iterable $this$filter$iv = exec.getObservations();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Observation it = (Observation) element$iv$iv;
            if ((it.getKind() == ObsKind.Fact || StringsKt.isBlank(it.getText())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List reads = (List) destination$iv$iv;
        if (reads.isEmpty()) {
            return false;
        }
        List $this$map$iv = reads;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Observation it2 = (Observation) item$iv$iv;
            destination$iv$iv2.add(Boolean.valueOf(this.seen.add(Long.valueOf(fingerprint(it2)))));
        }
        Iterable $this$any$iv = (List) destination$iv$iv2;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it3 = $this$any$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    fresh = false;
                    break;
                }
                Object element$iv = it3.next();
                boolean it4 = ((Boolean) element$iv).booleanValue();
                if (it4) {
                    fresh = true;
                    break;
                }
            }
        } else {
            fresh = false;
        }
        if (fresh) {
            this.stale = 0;
            return false;
        }
        this.stale++;
        return this.stale >= 3;
    }

    private final long fingerprint(Observation o) {
        PlaceKind kind;
        long h = -3750763034362895579L;
        String[] strArr = new String[4];
        strArr[0] = o.getKind().getWire();
        Place place = o.getPlace();
        String wire = (place == null || (kind = place.getKind()) == null) ? null : kind.getWire();
        if (wire == null) {
            wire = "";
        }
        strArr[1] = wire;
        Place place2 = o.getPlace();
        String name = place2 != null ? place2.getName() : null;
        strArr[2] = name != null ? name : "";
        strArr[3] = o.getText();
        String value = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) strArr), "\u0000", null, null, 0, null, null, 62, null);
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            h = ((((long) b) & 255) ^ h) * 1099511628211L;
        }
        return h;
    }
}
