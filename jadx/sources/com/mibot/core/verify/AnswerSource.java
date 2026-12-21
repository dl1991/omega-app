package com.mibot.core.verify;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonNames;

/* JADX INFO: compiled from: AnswerSources.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rBc\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017¨\u00065"}, d2 = {"Lcom/mibot/core/verify/AnswerSource;", "", "obsId", "", "kind", "", "place", ChatSearchUnits.TITLE, "step", "mediaIds", "", "source", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getObsId$annotations", "()V", "getObsId", "()I", "getKind", "()Ljava/lang/String;", "getPlace", "getTitle", "getStep", "getMediaIds", "()Ljava/util/List;", "getSource", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class AnswerSource {
    private final String kind;
    private final List<Integer> mediaIds;
    private final int obsId;
    private final String place;
    private final String source;
    private final int step;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, new ArrayListSerializer(IntSerializer.INSTANCE), null};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnswerSource copy$default(AnswerSource answerSource, int i, String str, String str2, String str3, int i2, List list, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = answerSource.obsId;
        }
        if ((i3 & 2) != 0) {
            str = answerSource.kind;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            str2 = answerSource.place;
        }
        String str6 = str2;
        if ((i3 & 8) != 0) {
            str3 = answerSource.title;
        }
        String str7 = str3;
        if ((i3 & 16) != 0) {
            i2 = answerSource.step;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            list = answerSource.mediaIds;
        }
        List list2 = list;
        if ((i3 & 64) != 0) {
            str4 = answerSource.source;
        }
        return answerSource.copy(i, str5, str6, str7, i4, list2, str4);
    }

    @JsonNames(names = {"entryId"})
    public static /* synthetic */ void getObsId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getObsId() {
        return this.obsId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    public final List<Integer> component6() {
        return this.mediaIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final AnswerSource copy(int obsId, String kind, String place, String title, int step, List<Integer> mediaIds, String source) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(mediaIds, "mediaIds");
        return new AnswerSource(obsId, kind, place, title, step, mediaIds, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnswerSource)) {
            return false;
        }
        AnswerSource answerSource = (AnswerSource) other;
        return this.obsId == answerSource.obsId && Intrinsics.areEqual(this.kind, answerSource.kind) && Intrinsics.areEqual(this.place, answerSource.place) && Intrinsics.areEqual(this.title, answerSource.title) && this.step == answerSource.step && Intrinsics.areEqual(this.mediaIds, answerSource.mediaIds) && Intrinsics.areEqual(this.source, answerSource.source);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.obsId) * 31) + this.kind.hashCode()) * 31) + (this.place == null ? 0 : this.place.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + Integer.hashCode(this.step)) * 31) + this.mediaIds.hashCode()) * 31) + (this.source != null ? this.source.hashCode() : 0);
    }

    public String toString() {
        return "AnswerSource(obsId=" + this.obsId + ", kind=" + this.kind + ", place=" + this.place + ", title=" + this.title + ", step=" + this.step + ", mediaIds=" + this.mediaIds + ", source=" + this.source + ")";
    }

    /* JADX INFO: compiled from: AnswerSources.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/verify/AnswerSource$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/verify/AnswerSource;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<AnswerSource> serializer() {
            return AnswerSource$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AnswerSource(int seen0, int obsId, String kind, String place, String title, int step, List mediaIds, String source, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (seen0 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, AnswerSource$$serializer.INSTANCE.getDescriptor());
        }
        this.obsId = obsId;
        this.kind = kind;
        this.place = place;
        this.title = title;
        this.step = step;
        if ((seen0 & 32) == 0) {
            this.mediaIds = CollectionsKt.emptyList();
        } else {
            this.mediaIds = mediaIds;
        }
        if ((seen0 & 64) == 0) {
            this.source = null;
        } else {
            this.source = source;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(AnswerSource self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeIntElement(serialDesc, 0, self.obsId);
        output.encodeStringElement(serialDesc, 1, self.kind);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.place);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.title);
        output.encodeIntElement(serialDesc, 4, self.step);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.mediaIds, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.mediaIds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.source != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.source);
        }
    }

    public AnswerSource(int obsId, String kind, String place, String title, int step, List<Integer> mediaIds, String source) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(mediaIds, "mediaIds");
        this.obsId = obsId;
        this.kind = kind;
        this.place = place;
        this.title = title;
        this.step = step;
        this.mediaIds = mediaIds;
        this.source = source;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnswerSource(int i, String str, String str2, String str3, int i2, List list, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        String str5;
        if ((i3 & 32) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i3 & 64) == 0) {
            str5 = str4;
        } else {
            str5 = null;
        }
        this(i, str, str2, str3, i2, listEmptyList, str5);
    }

    public final String getKind() {
        return this.kind;
    }

    public final int getObsId() {
        return this.obsId;
    }

    public final String getPlace() {
        return this.place;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<Integer> getMediaIds() {
        return this.mediaIds;
    }

    public final String getSource() {
        return this.source;
    }
}
