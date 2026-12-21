package com.mibot.core.observation;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Observation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\tHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/mibot/core/observation/Place;", "", "kind", "Lcom/mibot/core/observation/PlaceKind;", HintConstants.AUTOFILL_HINT_NAME, "", "<init>", "(Lcom/mibot/core/observation/PlaceKind;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/mibot/core/observation/PlaceKind;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKind", "()Lcom/mibot/core/observation/PlaceKind;", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Place {
    private final PlaceKind kind;
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {PlaceKind.INSTANCE.serializer(), null};

    public static /* synthetic */ Place copy$default(Place place, PlaceKind placeKind, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            placeKind = place.kind;
        }
        if ((i & 2) != 0) {
            str = place.name;
        }
        return place.copy(placeKind, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlaceKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Place copy(PlaceKind kind, String name) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(name, "name");
        return new Place(kind, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Place)) {
            return false;
        }
        Place place = (Place) other;
        return this.kind == place.kind && Intrinsics.areEqual(this.name, place.name);
    }

    public int hashCode() {
        return (this.kind.hashCode() * 31) + this.name.hashCode();
    }

    public String toString() {
        return "Place(kind=" + this.kind + ", name=" + this.name + ")";
    }

    public /* synthetic */ Place(int seen0, PlaceKind kind, String name, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, Place$$serializer.INSTANCE.getDescriptor());
        }
        this.kind = kind;
        this.name = name;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Place self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0], self.kind);
        output.encodeStringElement(serialDesc, 1, self.name);
    }

    /* JADX INFO: compiled from: Observation.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/observation/Place$Companion;", "", "<init>", "()V", KnowledgeIndex.APP, "Lcom/mibot/core/observation/Place;", "pkg", "", KnowledgeIndex.SITE, "host", "page", ImagesContract.URL, DshToolRegistry.COMMAND_TOOL, "label", "file", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Place> serializer() {
            return Place$$serializer.INSTANCE;
        }

        public final Place app(String pkg) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            return new Place(PlaceKind.App, pkg);
        }

        public final Place site(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            return new Place(PlaceKind.Site, host);
        }

        public final Place page(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Place(PlaceKind.Page, url);
        }

        public final Place command(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Place(PlaceKind.Command, label);
        }

        public final Place file(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Place(PlaceKind.File, label);
        }
    }

    public Place(PlaceKind kind, String name) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(name, "name");
        this.kind = kind;
        this.name = name;
    }

    public final PlaceKind getKind() {
        return this.kind;
    }

    public final String getName() {
        return this.name;
    }
}
