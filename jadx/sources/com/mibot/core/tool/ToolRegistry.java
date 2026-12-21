package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.uistate.UiStates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ToolRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\tH\u0086\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\tJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005J4\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00050\rJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\u001f\u001a\u00020\tJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/mibot/core/tool/ToolRegistry;", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "all", "", "Lcom/mibot/core/tool/AgentTool;", "groupOf", "Lkotlin/Function1;", "", "<init>", "(Lcom/mibot/core/tool/ToolContext;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "declared", "", "tools", "get", HintConstants.AUTOFILL_HINT_NAME, "frozen", "Lcom/mibot/core/tool/ToolGroups$Slot;", "getFrozen", "()Ljava/util/List;", "frozen$delegate", "Lkotlin/Lazy;", "definitions", "Lcom/mibot/core/model/ToolSpec;", "layered", UiStates.EXPANDED, "", "extra", "hasEntry", "", "group", "members", "batchable", "listedNames", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolRegistry {
    private final ToolContext ctx;
    private final Map<String, AgentTool> declared;

    /* JADX INFO: renamed from: frozen$delegate, reason: from kotlin metadata */
    private final Lazy frozen;
    private final Function1<AgentTool, String> groupOf;
    private final Map<String, AgentTool> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolRegistry(ToolContext ctx, List<? extends AgentTool> all, Function1<? super AgentTool, String> groupOf) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(groupOf, "groupOf");
        this.ctx = ctx;
        this.groupOf = groupOf;
        List<? extends AgentTool> $this$associateBy$iv = all;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            AgentTool it = (AgentTool) element$iv$iv;
            destination$iv$iv.put(it.getName(), element$iv$iv);
        }
        this.declared = destination$iv$iv;
        List<? extends AgentTool> $this$filter$iv = all;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            AgentTool it2 = (AgentTool) element$iv$iv2;
            if (it2.available(this.ctx)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$associateBy$iv2 = (List) destination$iv$iv2;
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv2);
        for (Object element$iv$iv3 : $this$associateBy$iv2) {
            AgentTool it3 = (AgentTool) element$iv$iv3;
            destination$iv$iv3.put(it3.getName(), element$iv$iv3);
        }
        this.tools = destination$iv$iv3;
        if (!(this.declared.size() == all.size())) {
            throw new IllegalStateException("duplicate tool names".toString());
        }
        this.frozen = LazyKt.lazy(new Function0() { // from class: com.mibot.core.tool.ToolRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ToolRegistry.frozen_delegate$lambda$7(this.f$0);
            }
        });
    }

    public /* synthetic */ ToolRegistry(ToolContext toolContext, List list, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolContext, list, (i & 4) != 0 ? new Function1() { // from class: com.mibot.core.tool.ToolRegistry.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(AgentTool it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : anonymousClass1);
    }

    public final AgentTool get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.tools.get(name);
    }

    public final AgentTool declared(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.declared.get(name);
    }

    private final List<ToolGroups.Slot> getFrozen() {
        return (List) this.frozen.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List frozen_delegate$lambda$7(ToolRegistry this$0) {
        Iterable $this$filter$iv = this$0.tools.values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentTool it = (AgentTool) element$iv$iv;
            if (it.offered(this$0.ctx)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            AgentTool t = (AgentTool) item$iv$iv;
            ToolDef d = t.def(this$0.ctx);
            destination$iv$iv2.add(new ToolGroups.Slot(d.spec(), t.getEntry() != null ? new ToolDef(d.getName(), Prompts.INSTANCE.entry(d.getName()), d.getProps(), d.getRequired()).spec() : null, this$0.groupOf.invoke(t)));
            $this$map$iv = $this$map$iv;
            $i$f$map = $i$f$map;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
        }
        return (List) destination$iv$iv2;
    }

    public final List<ToolSpec> definitions() {
        Iterable $this$map$iv = getFrozen();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ToolGroups.Slot it = (ToolGroups.Slot) item$iv$iv;
            destination$iv$iv.add(it.getFull());
        }
        return (List) destination$iv$iv;
    }

    public final List<ToolSpec> layered(Set<String> expanded, Map<String, ? extends List<ToolSpec>> extra) {
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return ToolGroups.INSTANCE.layout(getFrozen(), expanded, extra);
    }

    public final boolean hasEntry(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        Iterable $this$any$iv = getFrozen();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            ToolGroups.Slot it = (ToolGroups.Slot) element$iv;
            if (Intrinsics.areEqual(it.getGroup(), group) && it.getEntry() != null) {
                return true;
            }
        }
        return false;
    }

    public final List<String> members(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        Iterable $this$filter$iv = getFrozen();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ToolGroups.Slot it = (ToolGroups.Slot) element$iv$iv;
            if (Intrinsics.areEqual(it.getGroup(), group)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ToolGroups.Slot it2 = (ToolGroups.Slot) item$iv$iv;
            destination$iv$iv2.add(it2.getFull().getName());
        }
        return (List) destination$iv$iv2;
    }

    public final List<String> batchable() {
        Iterable $this$filter$iv = this.declared.values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentTool it = (AgentTool) element$iv$iv;
            if (it.getBatchable()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AgentTool it2 = (AgentTool) item$iv$iv;
            destination$iv$iv2.add(it2.getName());
        }
        return (List) destination$iv$iv2;
    }

    public final List<String> listedNames() {
        Iterable $this$filter$iv = this.tools.values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentTool it = (AgentTool) element$iv$iv;
            if (!it.getOffScreen()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AgentTool it2 = (AgentTool) item$iv$iv;
            destination$iv$iv2.add(it2.getName());
        }
        return (List) destination$iv$iv2;
    }
}
