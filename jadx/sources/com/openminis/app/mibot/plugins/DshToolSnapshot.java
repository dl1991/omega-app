package com.openminis.app.mibot.plugins;

import com.openminis.app.data.model.AgentToolDefinition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u000fH\u0086\u0002J\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolSnapshot;", "", "version", "", "tools", "", "Lcom/openminis/app/mibot/plugins/DshAgentTool;", "<init>", "(JLjava/util/List;)V", "getVersion", "()J", "getTools", "()Ljava/util/List;", "byName", "", "", "getByName", "()Ljava/util/Map;", "definitions", "Lcom/openminis/app/data/model/AgentToolDefinition;", "getDefinitions", "names", "", "getNames", "()Ljava/util/Set;", "get", "agentName", "isEmpty", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshToolSnapshot {
    private final Map<String, DshAgentTool> byName;
    private final List<DshAgentTool> tools;
    private final long version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final DshToolSnapshot EMPTY = new DshToolSnapshot(0, CollectionsKt.emptyList());

    public DshToolSnapshot(long version, List<DshAgentTool> tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.version = version;
        this.tools = tools;
        Iterable $this$associateBy$iv = this.tools;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            DshAgentTool it = (DshAgentTool) element$iv$iv;
            destination$iv$iv.put(it.getAgentName(), element$iv$iv);
        }
        this.byName = destination$iv$iv;
    }

    public final List<DshAgentTool> getTools() {
        return this.tools;
    }

    public final long getVersion() {
        return this.version;
    }

    public final Map<String, DshAgentTool> getByName() {
        return this.byName;
    }

    public final List<AgentToolDefinition> getDefinitions() {
        Iterable $this$map$iv = this.tools;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            DshAgentTool it = (DshAgentTool) item$iv$iv;
            destination$iv$iv.add(it.getDefinition());
        }
        return (List) destination$iv$iv;
    }

    public final Set<String> getNames() {
        return this.byName.keySet();
    }

    public final DshAgentTool get(String agentName) {
        Intrinsics.checkNotNullParameter(agentName, "agentName");
        return this.byName.get(agentName);
    }

    public final boolean isEmpty() {
        return this.tools.isEmpty();
    }

    /* JADX INFO: compiled from: DshToolRegistry.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolSnapshot$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/openminis/app/mibot/plugins/DshToolSnapshot;", "getEMPTY", "()Lcom/openminis/app/mibot/plugins/DshToolSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DshToolSnapshot getEMPTY() {
            return DshToolSnapshot.EMPTY;
        }
    }
}
