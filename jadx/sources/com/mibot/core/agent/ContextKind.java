package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.navigation.Routes;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ContextBuilder.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001dB)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/agent/ContextKind;", "", "wire", "", "layer", "Lcom/mibot/core/agent/ContextLayer;", "trust", "Lcom/mibot/core/agent/Trust;", "pinned", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/mibot/core/agent/ContextLayer;Lcom/mibot/core/agent/Trust;Z)V", "getWire", "()Ljava/lang/String;", "getLayer", "()Lcom/mibot/core/agent/ContextLayer;", "getTrust", "()Lcom/mibot/core/agent/Trust;", "getPinned", "()Z", "PriorTurns", "Memory", "AppKnowledge", "SiteKnowledge", "SkillsIndex", "Channel", "UserScreen", "RuntimeState", "Notice", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ContextKind {
    PriorTurns("prior_turns", ContextLayer.Task, Trust.Record, true),
    Memory(Routes.MEMORY, ContextLayer.Task, Trust.UserMemory, true),
    AppKnowledge("app_knowledge", ContextLayer.Knowledge, Trust.Reference, true),
    SiteKnowledge("site_knowledge", ContextLayer.Knowledge, Trust.Reference, true),
    SkillsIndex("skills_index", ContextLayer.Skills, Trust.Reference, true),
    Channel("channel", ContextLayer.Runtime, Trust.Runtime, true),
    UserScreen("user_screen", ContextLayer.Runtime, Trust.Screen, true),
    RuntimeState("runtime_state", ContextLayer.Runtime, Trust.Runtime, false),
    Notice("notice", ContextLayer.Runtime, Trust.Mika, false);

    private static final Map<String, ContextKind> byWire;
    private final ContextLayer layer;
    private final boolean pinned;
    private final Trust trust;
    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    ContextKind(String wire, ContextLayer layer, Trust trust, boolean pinned) {
        this.wire = wire;
        this.layer = layer;
        this.trust = trust;
        this.pinned = pinned;
    }

    public final ContextLayer getLayer() {
        return this.layer;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final Trust getTrust() {
        return this.trust;
    }

    public final String getWire() {
        return this.wire;
    }

    static {
        Iterable $this$associateBy$iv = getEntries();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (ContextKind contextKind : $this$associateBy$iv) {
            ContextKind it = contextKind;
            destination$iv$iv.put(it.wire, contextKind);
        }
        byWire = destination$iv$iv;
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/core/agent/ContextKind$Companion;", "", "<init>", "()V", "byWire", "", "", "Lcom/mibot/core/agent/ContextKind;", "ofWire", "w", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ContextKind ofWire(String w) {
            Intrinsics.checkNotNullParameter(w, "w");
            return (ContextKind) ContextKind.byWire.get(w);
        }
    }

    public static EnumEntries<ContextKind> getEntries() {
        return $ENTRIES;
    }
}
