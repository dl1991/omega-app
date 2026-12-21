package com.openminis.app.quota;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/openminis/app/quota/UpstreamQuotaSnapshot.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/openminis/app/quota/UpstreamQuotaSnapshot;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class UpstreamQuotaSnapshot$$serializer implements GeneratedSerializer<UpstreamQuotaSnapshot> {
    private static final SerialDescriptor descriptor;
    public static final UpstreamQuotaSnapshot$$serializer INSTANCE = new UpstreamQuotaSnapshot$$serializer();
    public static final int $stable = 8;

    private UpstreamQuotaSnapshot$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.quota.UpstreamQuotaSnapshot", INSTANCE, 8);
        pluginGeneratedSerialDescriptor.addElement("subjectId", false);
        pluginGeneratedSerialDescriptor.addElement("provenance", false);
        pluginGeneratedSerialDescriptor.addElement("capturedAt", false);
        pluginGeneratedSerialDescriptor.addElement("serverClockOffset", true);
        pluginGeneratedSerialDescriptor.addElement("plan", true);
        pluginGeneratedSerialDescriptor.addElement("pools", false);
        pluginGeneratedSerialDescriptor.addElement("bindings", false);
        pluginGeneratedSerialDescriptor.addElement("accountAvailable", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = UpstreamQuotaSnapshot.$childSerializers;
        return new KSerializer[]{QuotaSubjectID$$serializer.INSTANCE, QuotaProvenance$$serializer.INSTANCE, LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaPlan$$serializer.INSTANCE), kSerializerArr[5], kSerializerArr[6], BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final UpstreamQuotaSnapshot deserialize(Decoder decoder) {
        int i;
        Boolean bool;
        List list;
        List list2;
        QuotaSubjectID quotaSubjectID;
        QuotaProvenance quotaProvenance;
        Long l;
        QuotaPlan quotaPlan;
        long j;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = UpstreamQuotaSnapshot.$childSerializers;
        int i2 = 7;
        int i3 = 6;
        QuotaSubjectID quotaSubjectID2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            QuotaSubjectID quotaSubjectID3 = (QuotaSubjectID) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, QuotaSubjectID$$serializer.INSTANCE, null);
            quotaProvenance = (QuotaProvenance) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, QuotaProvenance$$serializer.INSTANCE, null);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 2);
            Long l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, null);
            QuotaPlan quotaPlan2 = (QuotaPlan) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, QuotaPlan$$serializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], null);
            i = 255;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, kSerializerArr[6], null);
            quotaSubjectID = quotaSubjectID3;
            bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, BooleanSerializer.INSTANCE, null);
            list2 = list3;
            j = jDecodeLongElement;
            l = l2;
            quotaPlan = quotaPlan2;
        } else {
            boolean z = true;
            int i4 = 0;
            Boolean bool2 = null;
            List list4 = null;
            List list5 = null;
            QuotaPlan quotaPlan3 = null;
            long jDecodeLongElement2 = 0;
            QuotaProvenance quotaProvenance2 = null;
            Long l3 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 0:
                        quotaSubjectID2 = (QuotaSubjectID) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, QuotaSubjectID$$serializer.INSTANCE, quotaSubjectID2);
                        i4 |= 1;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 1:
                        quotaProvenance2 = (QuotaProvenance) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, QuotaProvenance$$serializer.INSTANCE, quotaProvenance2);
                        i4 |= 2;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 2:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 2);
                        i4 |= 4;
                        i2 = 7;
                        break;
                    case 3:
                        l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, l3);
                        i4 |= 8;
                        i2 = 7;
                        break;
                    case 4:
                        quotaPlan3 = (QuotaPlan) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, QuotaPlan$$serializer.INSTANCE, quotaPlan3);
                        i4 |= 16;
                        i2 = 7;
                        break;
                    case 5:
                        list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], list5);
                        i4 |= 32;
                        break;
                    case 6:
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, kSerializerArr[i3], list4);
                        i4 |= 64;
                        break;
                    case 7:
                        bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, BooleanSerializer.INSTANCE, bool2);
                        i4 |= 128;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i4;
            bool = bool2;
            list = list4;
            list2 = list5;
            quotaSubjectID = quotaSubjectID2;
            quotaProvenance = quotaProvenance2;
            l = l3;
            quotaPlan = quotaPlan3;
            j = jDecodeLongElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new UpstreamQuotaSnapshot(i, quotaSubjectID, quotaProvenance, j, l, quotaPlan, list2, list, bool, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, UpstreamQuotaSnapshot value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        UpstreamQuotaSnapshot.write$Self$app_githubDebug(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
