package com.mibot.core.tool;

import androidx.window.reflection.WindowExtensionsConstants;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolGroups.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000eJ\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/tool/ToolGroups;", "", "<init>", "()V", "SCREENS", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "", "Lcom/mibot/core/model/ToolSpec;", "slots", "Lcom/mibot/core/tool/ToolGroups$Slot;", UiStates.EXPANDED, "", "extra", "", "order", "Slot", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolGroups {
    public static final ToolGroups INSTANCE = new ToolGroups();
    public static final String SCREENS = "screens";

    private ToolGroups() {
    }

    /* JADX INFO: compiled from: ToolGroups.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/tool/ToolGroups$Slot;", "", "full", "Lcom/mibot/core/model/ToolSpec;", "entry", "group", "", "<init>", "(Lcom/mibot/core/model/ToolSpec;Lcom/mibot/core/model/ToolSpec;Ljava/lang/String;)V", "getFull", "()Lcom/mibot/core/model/ToolSpec;", "getEntry", "getGroup", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Slot {
        private final ToolSpec entry;
        private final ToolSpec full;
        private final String group;

        public Slot(ToolSpec full, ToolSpec entry, String group) {
            Intrinsics.checkNotNullParameter(full, "full");
            this.full = full;
            this.entry = entry;
            this.group = group;
        }

        public final ToolSpec getEntry() {
            return this.entry;
        }

        public final ToolSpec getFull() {
            return this.full;
        }

        public final String getGroup() {
            return this.group;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List layout$default(ToolGroups toolGroups, List list, Set set, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return toolGroups.layout(list, set, map);
    }

    public final List<ToolSpec> layout(List<Slot> slots, Set<String> expanded, Map<String, ? extends List<ToolSpec>> extra) {
        Iterable iterablePlus;
        Iterable slots2 = slots;
        Set<String> expanded2 = expanded;
        Intrinsics.checkNotNullParameter(slots2, "slots");
        Intrinsics.checkNotNullParameter(expanded2, "expanded");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Iterable<String> $this$flatMap$iv = order(slots);
        Collection destination$iv$iv = new ArrayList();
        for (String g : $this$flatMap$iv) {
            Iterable $this$filter$iv = slots2;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Slot it = (Slot) element$iv$iv;
                Iterable $this$flatMap$iv2 = $this$flatMap$iv;
                if (Intrinsics.areEqual(it.getGroup(), g)) {
                    destination$iv$iv2.add(element$iv$iv);
                }
                $this$flatMap$iv = $this$flatMap$iv2;
            }
            Iterable $this$flatMap$iv3 = $this$flatMap$iv;
            Iterable members = (List) destination$iv$iv2;
            if (g == null || expanded2.contains(g)) {
                Iterable $this$map$iv = members;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Slot it2 = (Slot) item$iv$iv;
                    destination$iv$iv3.add(it2.getFull());
                    members = members;
                }
                ArrayList arrayList = (List) destination$iv$iv3;
                List<ToolSpec> listEmptyList = extra.get(g);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                iterablePlus = CollectionsKt.plus((Collection) arrayList, (Iterable) listEmptyList);
            } else {
                Iterable $this$mapNotNull$iv = members;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    Slot it3 = (Slot) element$iv$iv$iv;
                    ToolSpec entry = it3.getEntry();
                    if (entry != null) {
                        destination$iv$iv4.add(entry);
                    }
                }
                iterablePlus = (List) destination$iv$iv4;
            }
            Iterable list$iv$iv = iterablePlus;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            slots2 = slots;
            expanded2 = expanded;
            $this$flatMap$iv = $this$flatMap$iv3;
        }
        return (List) destination$iv$iv;
    }

    public final List<String> order(List<Slot> slots) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{null, SCREENS});
        List<Slot> $this$mapNotNull$iv = slots;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Slot it = (Slot) element$iv$iv$iv;
            String group = it.getGroup();
            if (group != null) {
                destination$iv$iv.add(group);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!Intrinsics.areEqual(it2, SCREENS)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.distinct((List) destination$iv$iv2));
    }
}
