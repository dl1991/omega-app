package com.openminis.app.data.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentTypes.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004J\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00120\u0011R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\fj\b\u0012\u0004\u0012\u00020\u0004`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/model/WireToolIdMap;", "", "keepAsIs", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "byRaw", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "taken", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "idFor", "raw", "changed", "", "Lkotlin/Pair;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WireToolIdMap {
    public static final int $stable = 8;
    private final HashMap<String, String> byRaw;
    private final Function1<String, Boolean> keepAsIs;
    private final HashSet<String> taken;

    /* JADX WARN: Multi-variable type inference failed */
    public WireToolIdMap() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WireToolIdMap(Function1<? super String, Boolean> keepAsIs) {
        Intrinsics.checkNotNullParameter(keepAsIs, "keepAsIs");
        this.keepAsIs = keepAsIs;
        this.byRaw = new HashMap<>();
        this.taken = new HashSet<>();
    }

    public /* synthetic */ WireToolIdMap(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.openminis.app.data.model.WireToolIdMap$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WireToolIdMap._init_$lambda$0((String) obj));
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public final String idFor(String raw) {
        String str;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Map $this$getOrPut$iv = this.byRaw;
        String str2 = $this$getOrPut$iv.get(raw);
        if (str2 == null) {
            String base = this.keepAsIs.invoke(raw).booleanValue() ? raw : AgentTypesKt.wireToolId(raw);
            String id = base;
            int n = 2;
            while (!this.taken.add(id)) {
                id = AgentTypesKt.wireToolIdWithSuffix(base, n);
                n++;
            }
            str = id;
            $this$getOrPut$iv.put(raw, str);
        } else {
            str = str2;
        }
        return str;
    }

    public final List<Pair<String, String>> changed() {
        Map $this$filter$iv = this.byRaw;
        Map destination$iv$iv = new LinkedHashMap();
        for (Map.Entry<String, String> entry : $this$filter$iv.entrySet()) {
            String raw = entry.getKey();
            String wire = entry.getValue();
            if (!Intrinsics.areEqual(raw, wire)) {
                destination$iv$iv.put(entry.getKey(), entry.getValue());
            }
        }
        return MapsKt.toList(destination$iv$iv);
    }
}
