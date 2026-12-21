package com.mibot.core.tool;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.verify.Verifier;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Tools.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u008b\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u00100J#\u00101\u001a\u00020\u00002\u0016\u00102\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001303\"\u0004\u0018\u00010\u0013¢\u0006\u0002\u00104R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\"¨\u00065"}, d2 = {"Lcom/mibot/core/tool/ToolExecution;", "", "content", "Lkotlinx/serialization/json/JsonObject;", Verifier.IMAGE, "", "changed", "", "outcome", "Lcom/mibot/core/tool/Outcome;", "frame", "images", "", "record", "screenElements", "Lkotlinx/serialization/json/JsonArray;", "imageIds", "", "observations", "Lcom/mibot/core/observation/Observation;", "place", "Lcom/mibot/core/observation/Place;", "waitMs", "", "<init>", "(Lkotlinx/serialization/json/JsonObject;[BLjava/lang/Boolean;Lcom/mibot/core/tool/Outcome;[BLjava/util/List;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonArray;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/observation/Place;J)V", "getContent", "()Lkotlinx/serialization/json/JsonObject;", "getChanged", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOutcome", "()Lcom/mibot/core/tool/Outcome;", "getFrame", "()[B", "getImages", "()Ljava/util/List;", "getRecord", "getScreenElements", "()Lkotlinx/serialization/json/JsonArray;", "getImageIds", "getObservations", "getPlace", "()Lcom/mibot/core/observation/Place;", "getWaitMs", "()J", "getImage", "with", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/Boolean;[BLjava/util/List;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonArray;Ljava/util/List;Ljava/util/List;Lcom/mibot/core/observation/Place;J)Lcom/mibot/core/tool/ToolExecution;", "observing", "more", "", "([Lcom/mibot/core/observation/Observation;)Lcom/mibot/core/tool/ToolExecution;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolExecution {
    private final Boolean changed;
    private final JsonObject content;
    private final byte[] frame;
    private final List<Integer> imageIds;
    private final List<byte[]> images;
    private final List<Observation> observations;
    private final Outcome outcome;
    private final Place place;
    private final JsonObject record;
    private final JsonArray screenElements;
    private final long waitMs;

    public ToolExecution(JsonObject content, byte[] image, Boolean changed, Outcome outcome, byte[] frame, List<byte[]> images, JsonObject record, JsonArray screenElements, List<Integer> imageIds, List<Observation> observations, Place place, long waitMs) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(imageIds, "imageIds");
        Intrinsics.checkNotNullParameter(observations, "observations");
        this.content = content;
        this.changed = changed;
        this.outcome = outcome;
        this.frame = frame;
        this.images = images;
        this.record = record;
        this.screenElements = screenElements;
        this.imageIds = imageIds;
        this.observations = observations;
        this.place = place;
        this.waitMs = waitMs;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ToolExecution(JsonObject jsonObject, byte[] bArr, Boolean bool, Outcome outcome, byte[] bArr2, List list, JsonObject jsonObject2, JsonArray jsonArray, List list2, List list3, Place place, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        byte[] bArr3 = (i & 2) != 0 ? null : bArr;
        this(jsonObject, bArr3, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : outcome, (i & 16) != 0 ? null : bArr2, (i & 32) != 0 ? CollectionsKt.listOfNotNull(bArr3) : list, (i & 64) != 0 ? new JsonObject(MapsKt.emptyMap()) : jsonObject2, (i & 128) != 0 ? null : jsonArray, (i & 256) != 0 ? CollectionsKt.emptyList() : list2, (i & 512) != 0 ? CollectionsKt.emptyList() : list3, (i & 1024) == 0 ? place : null, (i & 2048) != 0 ? 0L : j);
    }

    public final JsonObject getContent() {
        return this.content;
    }

    public final Boolean getChanged() {
        return this.changed;
    }

    public final Outcome getOutcome() {
        return this.outcome;
    }

    public final byte[] getFrame() {
        return this.frame;
    }

    public final List<byte[]> getImages() {
        return this.images;
    }

    public final JsonObject getRecord() {
        return this.record;
    }

    public final JsonArray getScreenElements() {
        return this.screenElements;
    }

    public final List<Integer> getImageIds() {
        return this.imageIds;
    }

    public final List<Observation> getObservations() {
        return this.observations;
    }

    public final Place getPlace() {
        return this.place;
    }

    public final long getWaitMs() {
        return this.waitMs;
    }

    public final byte[] getImage() {
        return (byte[]) CollectionsKt.firstOrNull((List) this.images);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ToolExecution with$default(ToolExecution toolExecution, JsonObject jsonObject, Boolean bool, byte[] bArr, List list, JsonObject jsonObject2, JsonArray jsonArray, List list2, List list3, Place place, long j, int i, Object obj) {
        return toolExecution.with((i & 1) != 0 ? toolExecution.content : jsonObject, (i & 2) != 0 ? toolExecution.changed : bool, (i & 4) != 0 ? toolExecution.frame : bArr, (i & 8) != 0 ? toolExecution.images : list, (i & 16) != 0 ? toolExecution.record : jsonObject2, (i & 32) != 0 ? toolExecution.screenElements : jsonArray, (i & 64) != 0 ? toolExecution.imageIds : list2, (i & 128) != 0 ? toolExecution.observations : list3, (i & 256) != 0 ? toolExecution.place : place, (i & 512) != 0 ? toolExecution.waitMs : j);
    }

    public final ToolExecution with(JsonObject content, Boolean changed, byte[] frame, List<byte[]> images, JsonObject record, JsonArray screenElements, List<Integer> imageIds, List<Observation> observations, Place place, long waitMs) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(imageIds, "imageIds");
        Intrinsics.checkNotNullParameter(observations, "observations");
        return new ToolExecution(content, null, changed, this.outcome, frame, images, record, screenElements, imageIds, observations, place, waitMs, 2, null);
    }

    public final ToolExecution observing(Observation... more) {
        Intrinsics.checkNotNullParameter(more, "more");
        List it = ArraysKt.filterNotNull(more);
        return it.isEmpty() ? this : with$default(this, null, null, null, null, null, null, null, CollectionsKt.plus((Collection) this.observations, (Iterable) it), null, 0L, 895, null);
    }
}
