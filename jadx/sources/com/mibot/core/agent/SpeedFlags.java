package com.mibot.core.agent;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SpeedFlags.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u0017H\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006)"}, d2 = {"Lcom/mibot/core/agent/SpeedFlags;", "", "inlineScreen", "", "batchSteps", "replay", "deepLinks", "lightSteps", "parallelTasks", "structuredCompaction", "adaptiveVision", "<init>", "(ZZZZZZZZ)V", "getInlineScreen", "()Z", "getBatchSteps", "getReplay", "getDeepLinks", "getLightSteps", "getParallelTasks", "getStructuredCompaction", "getAdaptiveVision", "on", "", "", "describe", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpeedFlags {
    private static final String NONE = "none";
    private final boolean adaptiveVision;
    private final boolean batchSteps;
    private final boolean deepLinks;
    private final boolean inlineScreen;
    private final boolean lightSteps;
    private final boolean parallelTasks;
    private final boolean replay;
    private final boolean structuredCompaction;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SpeedFlags OFF = new SpeedFlags(false, false, false, false, false, false, false, false, 255, null);
    private static final Set<String> KEYS = OFF.on().keySet();
    private static final Set<String> RETIRED = SetsKt.setOf("cacheFriendlyPrune");

    public SpeedFlags() {
        this(false, false, false, false, false, false, false, false, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getInlineScreen() {
        return this.inlineScreen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getBatchSteps() {
        return this.batchSteps;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReplay() {
        return this.replay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDeepLinks() {
        return this.deepLinks;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLightSteps() {
        return this.lightSteps;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getParallelTasks() {
        return this.parallelTasks;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getStructuredCompaction() {
        return this.structuredCompaction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAdaptiveVision() {
        return this.adaptiveVision;
    }

    public final SpeedFlags copy(boolean inlineScreen, boolean batchSteps, boolean replay, boolean deepLinks, boolean lightSteps, boolean parallelTasks, boolean structuredCompaction, boolean adaptiveVision) {
        return new SpeedFlags(inlineScreen, batchSteps, replay, deepLinks, lightSteps, parallelTasks, structuredCompaction, adaptiveVision);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedFlags)) {
            return false;
        }
        SpeedFlags speedFlags = (SpeedFlags) other;
        return this.inlineScreen == speedFlags.inlineScreen && this.batchSteps == speedFlags.batchSteps && this.replay == speedFlags.replay && this.deepLinks == speedFlags.deepLinks && this.lightSteps == speedFlags.lightSteps && this.parallelTasks == speedFlags.parallelTasks && this.structuredCompaction == speedFlags.structuredCompaction && this.adaptiveVision == speedFlags.adaptiveVision;
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.inlineScreen) * 31) + Boolean.hashCode(this.batchSteps)) * 31) + Boolean.hashCode(this.replay)) * 31) + Boolean.hashCode(this.deepLinks)) * 31) + Boolean.hashCode(this.lightSteps)) * 31) + Boolean.hashCode(this.parallelTasks)) * 31) + Boolean.hashCode(this.structuredCompaction)) * 31) + Boolean.hashCode(this.adaptiveVision);
    }

    public String toString() {
        return "SpeedFlags(inlineScreen=" + this.inlineScreen + ", batchSteps=" + this.batchSteps + ", replay=" + this.replay + ", deepLinks=" + this.deepLinks + ", lightSteps=" + this.lightSteps + ", parallelTasks=" + this.parallelTasks + ", structuredCompaction=" + this.structuredCompaction + ", adaptiveVision=" + this.adaptiveVision + ")";
    }

    public SpeedFlags(boolean inlineScreen, boolean batchSteps, boolean replay, boolean deepLinks, boolean lightSteps, boolean parallelTasks, boolean structuredCompaction, boolean adaptiveVision) {
        this.inlineScreen = inlineScreen;
        this.batchSteps = batchSteps;
        this.replay = replay;
        this.deepLinks = deepLinks;
        this.lightSteps = lightSteps;
        this.parallelTasks = parallelTasks;
        this.structuredCompaction = structuredCompaction;
        this.adaptiveVision = adaptiveVision;
    }

    public /* synthetic */ SpeedFlags(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6, (i & 64) != 0 ? false : z7, (i & 128) == 0 ? z8 : false);
    }

    public final boolean getInlineScreen() {
        return this.inlineScreen;
    }

    public final boolean getBatchSteps() {
        return this.batchSteps;
    }

    public final boolean getReplay() {
        return this.replay;
    }

    public final boolean getDeepLinks() {
        return this.deepLinks;
    }

    public final boolean getLightSteps() {
        return this.lightSteps;
    }

    public final boolean getParallelTasks() {
        return this.parallelTasks;
    }

    public final boolean getStructuredCompaction() {
        return this.structuredCompaction;
    }

    public final boolean getAdaptiveVision() {
        return this.adaptiveVision;
    }

    private final Map<String, Boolean> on() {
        return MapsKt.mapOf(TuplesKt.to("inlineScreen", Boolean.valueOf(this.inlineScreen)), TuplesKt.to("batchSteps", Boolean.valueOf(this.batchSteps)), TuplesKt.to("replay", Boolean.valueOf(this.replay)), TuplesKt.to("deepLinks", Boolean.valueOf(this.deepLinks)), TuplesKt.to("lightSteps", Boolean.valueOf(this.lightSteps)), TuplesKt.to("parallelTasks", Boolean.valueOf(this.parallelTasks)), TuplesKt.to("structuredCompaction", Boolean.valueOf(this.structuredCompaction)), TuplesKt.to("adaptiveVision", Boolean.valueOf(this.adaptiveVision)));
    }

    public final String describe() {
        Map<String, Boolean> mapOn = on();
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, Boolean> entry : mapOn.entrySet()) {
            boolean it = entry.getValue().booleanValue();
            if (it) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sorted($this$filterValues$iv.keySet()), ",", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "none";
        }
        return strJoinToString$default;
    }

    /* JADX INFO: compiled from: SpeedFlags.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/agent/SpeedFlags$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "", "OFF", "Lcom/mibot/core/agent/SpeedFlags;", "getOFF", "()Lcom/mibot/core/agent/SpeedFlags;", "KEYS", "", "RETIRED", "parse", "spec", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SpeedFlags getOFF() {
            return SpeedFlags.OFF;
        }

        public final SpeedFlags parse(String spec) {
            boolean z;
            Intrinsics.checkNotNullParameter(spec, "spec");
            String s = StringsKt.trim((CharSequence) spec).toString();
            if ((s.length() == 0) || Intrinsics.areEqual(s, "none")) {
                return getOFF();
            }
            Map set = new LinkedHashMap();
            Iterable $this$map$iv = StringsKt.split$default((CharSequence) s, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it2 = (String) element$iv$iv;
                if (it2.length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            for (String item : (List) destination$iv$iv2) {
                String key = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(item, '=', (String) null, 2, (Object) null)).toString();
                String value = StringsKt.contains$default((CharSequence) item, '=', false, 2, (Object) null) ? StringsKt.trim((CharSequence) StringsKt.substringAfter$default(item, '=', (String) null, 2, (Object) null)).toString() : "on";
                if (!SpeedFlags.RETIRED.contains(key)) {
                    if (!SpeedFlags.KEYS.contains(key)) {
                        throw new IllegalArgumentException(("unknown speed flag: " + key).toString());
                    }
                    if (Intrinsics.areEqual(value, "on")) {
                        z = true;
                    } else {
                        if (!Intrinsics.areEqual(value, "off")) {
                            throw new IllegalArgumentException("speed flag " + key + " must be on or off, got " + value);
                        }
                        z = false;
                    }
                    set.put(key, Boolean.valueOf(z));
                }
            }
            return new SpeedFlags(parse$f(set, "inlineScreen"), parse$f(set, "batchSteps"), parse$f(set, "replay"), parse$f(set, "deepLinks"), parse$f(set, "lightSteps"), parse$f(set, "parallelTasks"), parse$f(set, "structuredCompaction"), parse$f(set, "adaptiveVision"));
        }

        private static final boolean parse$f(Map<String, Boolean> map, String k) {
            Boolean bool = map.get(k);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
    }
}
