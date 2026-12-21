package com.mibot.core.assembly;

import com.mibot.core.agent.CoreSections;
import com.mibot.core.capability.Capability;
import com.mibot.core.general.GeneralGroup;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.run.Attendance;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunSpec;
import com.mibot.core.shell.RestoreWish;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.SurfaceLayer;
import com.mibot.core.tool.ToolConfig;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.Interfaces;
import com.mibot.core.uistate.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembler.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006Jt\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/assembly/RunAssembler;", "", "providers", "", "Lcom/mibot/core/assembly/CapabilityProvider;", "<init>", "(Ljava/util/List;)V", "assemble", "Lcom/mibot/core/tool/ToolDispatcher;", "spec", "Lcom/mibot/core/run/RunSpec;", "config", "Lcom/mibot/core/tool/ToolConfig;", "stableRefs", "", "formerPrefix", "", "", "renamed", "retired", "moved", ObservationKt.CORE_SOURCE}, k = RestoreWish.REVIVE, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
public final class RunAssembler {
    private final List<CapabilityProvider> providers;

    /* JADX WARN: Multi-variable type inference failed */
    public RunAssembler(List<? extends CapabilityProvider> list) {
        Intrinsics.checkNotNullParameter(list, "providers");
        this.providers = list;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0366  */
    /* JADX WARN: Code duplicated, block: B:129:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x028e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb A[PHI: r22
      0x00eb: PHI (r22v12 '$this$filter$iv' java.lang.Iterable) = (r22v10 '$this$filter$iv' java.lang.Iterable), (r22v13 '$this$filter$iv' java.lang.Iterable) binds: [B:32:0x00e8, B:27:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x017f  */
    /* JADX WARN: Code duplicated, block: B:84:0x028b  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d8  */
    public final ToolDispatcher assemble(RunSpec spec, ToolConfig config, final boolean stableRefs, Map<String, String> formerPrefix, Map<String, String> renamed, Map<String, String> retired, Map<String, ? extends List<String>> moved) {
        Iterable $this$filter$iv;
        int $i$f$filter;
        int $i$f$filter2;
        Iterable $this$filter$iv2;
        int $i$f$filter3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean child;
        boolean z4;
        Iterable $this$filter$iv3;
        boolean z5;
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(formerPrefix, "formerPrefix");
        Intrinsics.checkNotNullParameter(renamed, "renamed");
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(moved, "moved");
        Iterable $this$map$iv = this.providers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((CapabilityProvider) item$iv$iv).getId());
        }
        if (!(CollectionsKt.distinct((List) destination$iv$iv).size() == this.providers.size())) {
            throw new IllegalStateException("duplicate capability provider ids".toString());
        }
        boolean child2 = spec.getProvenance().getOrigin() == RunOrigin.Child;
        boolean readOnly = spec.getReadOnly() || child2;
        Iterable $this$filter$iv4 = this.providers;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv4) {
            CapabilityProvider it = (CapabilityProvider) element$iv$iv;
            if (spec.getCapabilities() != null) {
                $this$filter$iv3 = $this$filter$iv4;
                if (!spec.getCapabilities().contains(it.getId())) {
                    z5 = false;
                }
                if (z5) {
                    destination$iv$iv2.add(element$iv$iv);
                }
                $this$filter$iv4 = $this$filter$iv3;
            } else {
                $this$filter$iv3 = $this$filter$iv4;
            }
            if (!child2 || SetsKt.setOf(new String[]{"web", "sandbox"}).contains(it.getId())) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv4 = $this$filter$iv3;
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            Capability capabilityMo7open = ((CapabilityProvider) element$iv$iv$iv).mo7open(spec);
            if (capabilityMo7open != null) {
                destination$iv$iv3.add(capabilityMo7open);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        final List capabilities = (List) destination$iv$iv3;
        Iterable $this$filterNot$iv = GeneralGroup.INSTANCE.getTools();
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterNot$iv) {
            AgentTool it2 = (AgentTool) element$iv$iv2;
            if (spec.getReadOnly() || child2) {
                child = child2;
                z4 = it2.getVerb() == Verb.MemoryEdit;
                if (!z4) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
                child2 = child;
            } else {
                child = child2;
            }
            if (!z4) {
                destination$iv$iv4.add(element$iv$iv2);
            }
            child2 = child;
        }
        Iterable $this$filterNot$iv2 = (List) destination$iv$iv4;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : $this$filterNot$iv2) {
            if (!(spec.getProvenance().getAttendance() == Attendance.Unattended && SetsKt.setOf(new Verb[]{Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser, Verb.ScheduleTask, Verb.ProfileEdit, Verb.SkillSave, Verb.MemoryEdit}).contains(((AgentTool) element$iv$iv3).getVerb()))) {
                destination$iv$iv5.add(element$iv$iv3);
            }
        }
        Iterable $this$filterNot$iv3 = (List) destination$iv$iv5;
        int $i$f$filterNot = 0;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv4 : $this$filterNot$iv3) {
            AgentTool it3 = (AgentTool) element$iv$iv4;
            Iterable $this$filterNot$iv4 = $this$filterNot$iv3;
            int $i$f$filterNot2 = $i$f$filterNot;
            if (spec.getProvenance().getOrigin() == RunOrigin.Child) {
                z2 = false;
                if (SetsKt.setOf(new Verb[]{Verb.SpawnAgent, Verb.MemorySave, Verb.MemoryEdit, Verb.ProfileEdit, Verb.ScheduleTask, Verb.SkillSave, Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser}).contains(it3.getVerb())) {
                    z3 = true;
                }
                if (!z3) {
                    destination$iv$iv6.add(element$iv$iv4);
                }
                $i$f$filterNot = $i$f$filterNot2;
                $this$filterNot$iv3 = $this$filterNot$iv4;
            } else {
                z2 = false;
            }
            z3 = z2;
            if (!z3) {
                destination$iv$iv6.add(element$iv$iv4);
            }
            $i$f$filterNot = $i$f$filterNot2;
            $this$filterNot$iv3 = $this$filterNot$iv4;
        }
        Iterable $this$filter$iv5 = (List) destination$iv$iv6;
        int $i$f$filter4 = 0;
        Collection destination$iv$iv7 = new ArrayList();
        for (Object element$iv$iv5 : $this$filter$iv5) {
            AgentTool it4 = (AgentTool) element$iv$iv5;
            if (readOnly) {
                $this$filter$iv2 = $this$filter$iv5;
                $i$f$filter3 = $i$f$filter4;
                if (it4.getRisk() != Risk.Read) {
                    z = false;
                }
                if (z) {
                    destination$iv$iv7.add(element$iv$iv5);
                }
                $this$filter$iv5 = $this$filter$iv2;
                $i$f$filter4 = $i$f$filter3;
            } else {
                $this$filter$iv2 = $this$filter$iv5;
                $i$f$filter3 = $i$f$filter4;
            }
            z = true;
            if (z) {
                destination$iv$iv7.add(element$iv$iv5);
            }
            $this$filter$iv5 = $this$filter$iv2;
            $i$f$filter4 = $i$f$filter3;
        }
        List general = (List) destination$iv$iv7;
        List $this$flatMap$iv = capabilities;
        Collection destination$iv$iv8 = new ArrayList();
        Iterator it5 = $this$flatMap$iv.iterator();
        while (it5.hasNext()) {
            Iterable list$iv$iv = ((Capability) it5.next()).tools();
            CollectionsKt.addAll(destination$iv$iv8, list$iv$iv);
        }
        Iterable $this$filter$iv6 = (List) destination$iv$iv8;
        int $i$f$filter5 = 0;
        Collection destination$iv$iv9 = new ArrayList();
        for (Object element$iv$iv6 : $this$filter$iv6) {
            AgentTool it6 = (AgentTool) element$iv$iv6;
            if (readOnly) {
                $this$filter$iv = $this$filter$iv6;
                $i$f$filter = $i$f$filter5;
                if (it6.getRisk() != Risk.Read && (!Intrinsics.areEqual(it6.getCapability(), "web") || it6.getVerb() != Verb.Navigate)) {
                    $i$f$filter2 = 0;
                }
                if ($i$f$filter2 != 0) {
                    destination$iv$iv9.add(element$iv$iv6);
                }
                $this$filter$iv6 = $this$filter$iv;
                $i$f$filter5 = $i$f$filter;
            } else {
                $this$filter$iv = $this$filter$iv6;
                $i$f$filter = $i$f$filter5;
            }
            $i$f$filter2 = 1;
            if ($i$f$filter2 != 0) {
                destination$iv$iv9.add(element$iv$iv6);
            }
            $this$filter$iv6 = $this$filter$iv;
            $i$f$filter5 = $i$f$filter;
        }
        List capabilityTools = (List) destination$iv$iv9;
        return new ToolDispatcher(capabilities, CollectionsKt.plus(general, capabilityTools), CollectionsKt.plus(CollectionsKt.listOf(CoreSections.INSTANCE), capabilities), config, new Function1() { // from class: com.mibot.core.assembly.RunAssembler$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RunAssembler.assemble$lambda$11(capabilities, stableRefs, (ToolContext) obj);
            }
        }, formerPrefix, renamed, retired, moved);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceLayer assemble$lambda$11(List $capabilities, boolean $stableRefs, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Interfaces.Companion companion = Interfaces.Companion;
        List $this$mapNotNull$iv = $capabilities;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Capability it = (Capability) element$iv$iv$iv;
            Surface surface = it.getSurface();
            if (surface != null) {
                destination$iv$iv.add(surface);
            }
        }
        return companion.attach(ctx, (List) destination$iv$iv, $stableRefs);
    }
}
