package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RefStabilizer.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0010¨\u0006$"}, d2 = {"Lcom/mibot/core/uistate/ModelSnapshot;", "", "snapshotId", "", "port", "Lcom/mibot/core/uistate/ScreenSnapshot;", "elements", "", "Lcom/mibot/core/uistate/UiElement;", "toPort", "", "<init>", "(Ljava/lang/String;Lcom/mibot/core/uistate/ScreenSnapshot;Ljava/util/List;Ljava/util/Map;)V", "getSnapshotId", "()Ljava/lang/String;", "getPort", "()Lcom/mibot/core/uistate/ScreenSnapshot;", "getElements", "()Ljava/util/List;", "getToPort", "()Ljava/util/Map;", "screen", "getScreen", "screen$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelSnapshot {
    private final List<UiElement> elements;
    private final ScreenSnapshot port;

    /* JADX INFO: renamed from: screen$delegate, reason: from kotlin metadata */
    private final Lazy screen;
    private final String snapshotId;
    private final Map<String, String> toPort;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelSnapshot copy$default(ModelSnapshot modelSnapshot, String str, ScreenSnapshot screenSnapshot, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelSnapshot.snapshotId;
        }
        if ((i & 2) != 0) {
            screenSnapshot = modelSnapshot.port;
        }
        if ((i & 4) != 0) {
            list = modelSnapshot.elements;
        }
        if ((i & 8) != 0) {
            map = modelSnapshot.toPort;
        }
        return modelSnapshot.copy(str, screenSnapshot, list, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSnapshotId() {
        return this.snapshotId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScreenSnapshot getPort() {
        return this.port;
    }

    public final List<UiElement> component3() {
        return this.elements;
    }

    public final Map<String, String> component4() {
        return this.toPort;
    }

    public final ModelSnapshot copy(String snapshotId, ScreenSnapshot port, List<UiElement> elements, Map<String, String> toPort) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(toPort, "toPort");
        return new ModelSnapshot(snapshotId, port, elements, toPort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelSnapshot)) {
            return false;
        }
        ModelSnapshot modelSnapshot = (ModelSnapshot) other;
        return Intrinsics.areEqual(this.snapshotId, modelSnapshot.snapshotId) && Intrinsics.areEqual(this.port, modelSnapshot.port) && Intrinsics.areEqual(this.elements, modelSnapshot.elements) && Intrinsics.areEqual(this.toPort, modelSnapshot.toPort);
    }

    public int hashCode() {
        return (((((this.snapshotId.hashCode() * 31) + this.port.hashCode()) * 31) + this.elements.hashCode()) * 31) + this.toPort.hashCode();
    }

    public String toString() {
        return "ModelSnapshot(snapshotId=" + this.snapshotId + ", port=" + this.port + ", elements=" + this.elements + ", toPort=" + this.toPort + ")";
    }

    public ModelSnapshot(String snapshotId, ScreenSnapshot port, List<UiElement> elements, Map<String, String> toPort) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(toPort, "toPort");
        this.snapshotId = snapshotId;
        this.port = port;
        this.elements = elements;
        this.toPort = toPort;
        this.screen = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.ModelSnapshot$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ModelSnapshot.screen_delegate$lambda$3(this.f$0);
            }
        });
    }

    public final String getSnapshotId() {
        return this.snapshotId;
    }

    public final ScreenSnapshot getPort() {
        return this.port;
    }

    public final List<UiElement> getElements() {
        return this.elements;
    }

    public final Map<String, String> getToPort() {
        return this.toPort;
    }

    public final ScreenSnapshot getScreen() {
        return (ScreenSnapshot) this.screen.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScreenSnapshot screen_delegate$lambda$3(ModelSnapshot this$0) {
        Iterable $this$associate$iv = this$0.toPort.entrySet();
        int i = 10;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            Map.Entry entry = (Map.Entry) element$iv$iv;
            String model = (String) entry.getKey();
            String original = (String) entry.getValue();
            Pair pair = TuplesKt.to(original, model);
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        ScreenSnapshot screenSnapshot = this$0.port;
        String str = this$0.snapshotId;
        List<UiElement> list = this$0.elements;
        Iterable $this$map$iv = this$0.port.getWindows();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            UiWindowTree window = (UiWindowTree) item$iv$iv;
            Iterable $this$map$iv2 = window.getNodes();
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, i));
            for (Object item$iv$iv2 : $this$map$iv2) {
                UiTreeNode it = (UiTreeNode) item$iv$iv2;
                destination$iv$iv3.add(it.withRefs(destination$iv$iv));
            }
            destination$iv$iv2.add(window.copy((127 & 1) != 0 ? window.id : 0, (127 & 2) != 0 ? window.type : null, (127 & 4) != 0 ? window.layer : 0, (127 & 8) != 0 ? window.title : null, (127 & 16) != 0 ? window.packageName : null, (127 & 32) != 0 ? window.active : false, (127 & 64) != 0 ? window.focused : false, (127 & 128) != 0 ? window.nodes : (List) destination$iv$iv3));
            i = 10;
        }
        return screenSnapshot.copy((8189 & 1) != 0 ? screenSnapshot.snapshotId : str, (8189 & 2) != 0 ? screenSnapshot.packageName : null, (8189 & 4) != 0 ? screenSnapshot.elements : list, (8189 & 8) != 0 ? screenSnapshot.width : 0, (8189 & 16) != 0 ? screenSnapshot.height : 0, (8189 & 32) != 0 ? screenSnapshot.changedDuringRead : false, (8189 & 64) != 0 ? screenSnapshot.protected : false, (8189 & 128) != 0 ? screenSnapshot.hasWindow : false, (8189 & 256) != 0 ? screenSnapshot.web : null, (8189 & 512) != 0 ? screenSnapshot.unreadableApp : null, (8189 & 1024) != 0 ? screenSnapshot.windows : (List) destination$iv$iv2, (8189 & 2048) != 0 ? screenSnapshot.opened : null, (8189 & 4096) != 0 ? screenSnapshot.captureError : null);
    }
}
