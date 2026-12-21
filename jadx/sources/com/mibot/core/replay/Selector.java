package com.mibot.core.replay;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.InterfacesKt;
import java.util.List;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rBY\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003JM\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00061"}, d2 = {"Lcom/mibot/core/replay/Selector;", "", InterfacesKt.DESCRIBED_ROLE, "", HintConstants.AUTOFILL_HINT_NAME, "resourceId", "bounds", "", "", "ordinal", "uniqueAtRecord", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRole", "()Ljava/lang/String;", "getName", "getResourceId", "getBounds", "()Ljava/util/List;", "getOrdinal", "()I", "getUniqueAtRecord", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Selector {
    private final List<Integer> bounds;
    private final String name;
    private final int ordinal;
    private final String resourceId;
    private final String role;
    private final boolean uniqueAtRecord;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, new ArrayListSerializer(IntSerializer.INSTANCE), null, null};

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Selector copy$default(Selector selector, String str, String str2, String str3, List list, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selector.role;
        }
        if ((i2 & 2) != 0) {
            str2 = selector.name;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = selector.resourceId;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            list = selector.bounds;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            i = selector.ordinal;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            z = selector.uniqueAtRecord;
        }
        return selector.copy(str, str4, str5, list2, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    public final List<Integer> component4() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOrdinal() {
        return this.ordinal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getUniqueAtRecord() {
        return this.uniqueAtRecord;
    }

    public final Selector copy(String role, String name, String resourceId, List<Integer> bounds, int ordinal, boolean uniqueAtRecord) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return new Selector(role, name, resourceId, bounds, ordinal, uniqueAtRecord);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Selector)) {
            return false;
        }
        Selector selector = (Selector) other;
        return Intrinsics.areEqual(this.role, selector.role) && Intrinsics.areEqual(this.name, selector.name) && Intrinsics.areEqual(this.resourceId, selector.resourceId) && Intrinsics.areEqual(this.bounds, selector.bounds) && this.ordinal == selector.ordinal && this.uniqueAtRecord == selector.uniqueAtRecord;
    }

    public int hashCode() {
        return (((((((((this.role.hashCode() * 31) + this.name.hashCode()) * 31) + (this.resourceId == null ? 0 : this.resourceId.hashCode())) * 31) + this.bounds.hashCode()) * 31) + Integer.hashCode(this.ordinal)) * 31) + Boolean.hashCode(this.uniqueAtRecord);
    }

    public String toString() {
        return "Selector(role=" + this.role + ", name=" + this.name + ", resourceId=" + this.resourceId + ", bounds=" + this.bounds + ", ordinal=" + this.ordinal + ", uniqueAtRecord=" + this.uniqueAtRecord + ")";
    }

    /* JADX INFO: compiled from: Route.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/replay/Selector$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/replay/Selector;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Selector> serializer() {
            return Selector$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Selector(int seen0, String role, String name, String resourceId, List bounds, int ordinal, boolean uniqueAtRecord, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (seen0 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 31, Selector$$serializer.INSTANCE.getDescriptor());
        }
        this.role = role;
        this.name = name;
        this.resourceId = resourceId;
        this.bounds = bounds;
        this.ordinal = ordinal;
        if ((seen0 & 32) == 0) {
            this.uniqueAtRecord = false;
        } else {
            this.uniqueAtRecord = uniqueAtRecord;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Selector self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.role);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.resourceId);
        output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.bounds);
        output.encodeIntElement(serialDesc, 4, self.ordinal);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.uniqueAtRecord) {
            output.encodeBooleanElement(serialDesc, 5, self.uniqueAtRecord);
        }
    }

    public Selector(String role, String name, String resourceId, List<Integer> bounds, int ordinal, boolean uniqueAtRecord) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.role = role;
        this.name = name;
        this.resourceId = resourceId;
        this.bounds = bounds;
        this.ordinal = ordinal;
        this.uniqueAtRecord = uniqueAtRecord;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Selector(String str, String str2, String str3, List list, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i2 & 32) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        this(str, str2, str3, list, i, z2);
    }

    public final String getRole() {
        return this.role;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final List<Integer> getBounds() {
        return this.bounds;
    }

    public final int getOrdinal() {
        return this.ordinal;
    }

    public final boolean getUniqueAtRecord() {
        return this.uniqueAtRecord;
    }
}
