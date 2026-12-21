package com.openminis.app.quota;

import java.math.BigDecimal;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/openminis/app/quota/QuotaAmounts.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/openminis/app/quota/QuotaAmounts;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class QuotaAmounts$$serializer implements GeneratedSerializer<QuotaAmounts> {
    private static final SerialDescriptor descriptor;
    public static final QuotaAmounts$$serializer INSTANCE = new QuotaAmounts$$serializer();
    public static final int $stable = 8;

    private QuotaAmounts$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.quota.QuotaAmounts", INSTANCE, 4);
        pluginGeneratedSerialDescriptor.addElement("total", true);
        pluginGeneratedSerialDescriptor.addElement("used", true);
        pluginGeneratedSerialDescriptor.addElement("remaining", true);
        pluginGeneratedSerialDescriptor.addElement("breakdown", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(QuotaDecimalSerializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaDecimalSerializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaDecimalSerializer.INSTANCE), QuotaAmounts.$childSerializers[3]};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final QuotaAmounts deserialize(Decoder decoder) {
        int i;
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        List list;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = QuotaAmounts.$childSerializers;
        BigDecimal bigDecimal4 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            bigDecimal = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, QuotaDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal5 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, QuotaDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal6 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, QuotaDecimalSerializer.INSTANCE, null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
            i = 15;
            bigDecimal3 = bigDecimal6;
            bigDecimal2 = bigDecimal5;
        } else {
            boolean z = true;
            int i2 = 0;
            BigDecimal bigDecimal7 = null;
            BigDecimal bigDecimal8 = null;
            List list2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        bigDecimal4 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, QuotaDecimalSerializer.INSTANCE, bigDecimal4);
                        i2 |= 1;
                        break;
                    case 1:
                        bigDecimal7 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, QuotaDecimalSerializer.INSTANCE, bigDecimal7);
                        i2 |= 2;
                        break;
                    case 2:
                        bigDecimal8 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, QuotaDecimalSerializer.INSTANCE, bigDecimal8);
                        i2 |= 4;
                        break;
                    case 3:
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], list2);
                        i2 |= 8;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i2;
            bigDecimal = bigDecimal4;
            bigDecimal2 = bigDecimal7;
            bigDecimal3 = bigDecimal8;
            list = list2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new QuotaAmounts(i, bigDecimal, bigDecimal2, bigDecimal3, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, QuotaAmounts value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        QuotaAmounts.write$Self$app_githubDebug(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
