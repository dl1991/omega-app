package com.mibot.core.observation;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/mibot/core/observation/ReadTag;", "", "obsId", "", "form", "Lcom/mibot/core/observation/ObsForm;", "<init>", "(ILcom/mibot/core/observation/ObsForm;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/mibot/core/observation/ObsForm;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getObsId", "()I", "getForm", "()Lcom/mibot/core/observation/ObsForm;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ReadTag {
    private final ObsForm form;
    private final int obsId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, ObsForm.INSTANCE.serializer()};

    public static /* synthetic */ ReadTag copy$default(ReadTag readTag, int i, ObsForm obsForm, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = readTag.obsId;
        }
        if ((i2 & 2) != 0) {
            obsForm = readTag.form;
        }
        return readTag.copy(i, obsForm);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getObsId() {
        return this.obsId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ObsForm getForm() {
        return this.form;
    }

    public final ReadTag copy(int obsId, ObsForm form) {
        Intrinsics.checkNotNullParameter(form, "form");
        return new ReadTag(obsId, form);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadTag)) {
            return false;
        }
        ReadTag readTag = (ReadTag) other;
        return this.obsId == readTag.obsId && this.form == readTag.form;
    }

    public int hashCode() {
        return (Integer.hashCode(this.obsId) * 31) + this.form.hashCode();
    }

    public String toString() {
        return "ReadTag(obsId=" + this.obsId + ", form=" + this.form + ")";
    }

    /* JADX INFO: compiled from: Observation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/observation/ReadTag$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/observation/ReadTag;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ReadTag> serializer() {
            return ReadTag$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ReadTag(int seen0, int obsId, ObsForm form, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, ReadTag$$serializer.INSTANCE.getDescriptor());
        }
        this.obsId = obsId;
        this.form = form;
    }

    public ReadTag(int obsId, ObsForm form) {
        Intrinsics.checkNotNullParameter(form, "form");
        this.obsId = obsId;
        this.form = form;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ReadTag self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeIntElement(serialDesc, 0, self.obsId);
        output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.form);
    }

    public final ObsForm getForm() {
        return this.form;
    }

    public final int getObsId() {
        return this.obsId;
    }
}
