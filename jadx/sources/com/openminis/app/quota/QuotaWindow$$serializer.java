package com.openminis.app.quota;

import java.math.BigDecimal;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/openminis/app/quota/QuotaWindow.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/openminis/app/quota/QuotaWindow;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class QuotaWindow$$serializer implements GeneratedSerializer<QuotaWindow> {
    private static final SerialDescriptor descriptor;
    public static final QuotaWindow$$serializer INSTANCE = new QuotaWindow$$serializer();
    public static final int $stable = 8;

    private QuotaWindow$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.quota.QuotaWindow", INSTANCE, 10);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("durationSeconds", true);
        pluginGeneratedSerialDescriptor.addElement("calendarPeriod", true);
        pluginGeneratedSerialDescriptor.addElement("isRolling", false);
        pluginGeneratedSerialDescriptor.addElement("amounts", true);
        pluginGeneratedSerialDescriptor.addElement("reportedUsedFraction", true);
        pluginGeneratedSerialDescriptor.addElement("reportedRemainingFraction", true);
        pluginGeneratedSerialDescriptor.addElement("resetsAt", true);
        pluginGeneratedSerialDescriptor.addElement("observedAt", false);
        pluginGeneratedSerialDescriptor.addElement("provenance", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaWindow.$childSerializers[2]), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(QuotaAmounts$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaDecimalSerializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaDecimalSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), LongSerializer.INSTANCE, QuotaProvenance$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final QuotaWindow deserialize(Decoder decoder) {
        QuotaProvenance quotaProvenance;
        Long l;
        long j;
        BigDecimal bigDecimal;
        String str;
        Long l2;
        int i;
        BigDecimal bigDecimal2;
        QuotaWindow.CalendarPeriod calendarPeriod;
        QuotaAmounts quotaAmounts;
        boolean z;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = QuotaWindow.$childSerializers;
        int i2 = 9;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            Long l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            QuotaWindow.CalendarPeriod calendarPeriod2 = (QuotaWindow.CalendarPeriod) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            QuotaAmounts quotaAmounts2 = (QuotaAmounts) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, QuotaAmounts$$serializer.INSTANCE, null);
            BigDecimal bigDecimal3 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, QuotaDecimalSerializer.INSTANCE, null);
            BigDecimal bigDecimal4 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, QuotaDecimalSerializer.INSTANCE, null);
            Long l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, LongSerializer.INSTANCE, null);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 8);
            quotaProvenance = (QuotaProvenance) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, QuotaProvenance$$serializer.INSTANCE, null);
            bigDecimal2 = bigDecimal4;
            bigDecimal = bigDecimal3;
            z = zDecodeBooleanElement;
            i = 1023;
            l = l3;
            j = jDecodeLongElement;
            str = strDecodeStringElement;
            l2 = l4;
            quotaAmounts = quotaAmounts2;
            calendarPeriod = calendarPeriod2;
        } else {
            boolean z2 = true;
            boolean zDecodeBooleanElement2 = false;
            QuotaProvenance quotaProvenance2 = null;
            Long l5 = null;
            BigDecimal bigDecimal5 = null;
            BigDecimal bigDecimal6 = null;
            QuotaAmounts quotaAmounts3 = null;
            QuotaWindow.CalendarPeriod calendarPeriod3 = null;
            long jDecodeLongElement2 = 0;
            String strDecodeStringElement2 = null;
            Long l6 = null;
            int i3 = 0;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i2 = 9;
                        break;
                    case 0:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 |= 1;
                        i2 = 9;
                        break;
                    case 1:
                        l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l6);
                        i3 |= 2;
                        i2 = 9;
                        break;
                    case 2:
                        calendarPeriod3 = (QuotaWindow.CalendarPeriod) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, kSerializerArr[2], calendarPeriod3);
                        i3 |= 4;
                        i2 = 9;
                        break;
                    case 3:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i3 |= 8;
                        i2 = 9;
                        break;
                    case 4:
                        quotaAmounts3 = (QuotaAmounts) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, QuotaAmounts$$serializer.INSTANCE, quotaAmounts3);
                        i3 |= 16;
                        i2 = 9;
                        break;
                    case 5:
                        bigDecimal5 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, QuotaDecimalSerializer.INSTANCE, bigDecimal5);
                        i3 |= 32;
                        i2 = 9;
                        break;
                    case 6:
                        bigDecimal6 = (BigDecimal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, QuotaDecimalSerializer.INSTANCE, bigDecimal6);
                        i3 |= 64;
                        i2 = 9;
                        break;
                    case 7:
                        l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, LongSerializer.INSTANCE, l5);
                        i3 |= 128;
                        i2 = 9;
                        break;
                    case 8:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 8);
                        i3 |= 256;
                        break;
                    case 9:
                        quotaProvenance2 = (QuotaProvenance) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, QuotaProvenance$$serializer.INSTANCE, quotaProvenance2);
                        i3 |= 512;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            quotaProvenance = quotaProvenance2;
            l = l6;
            j = jDecodeLongElement2;
            bigDecimal = bigDecimal5;
            str = strDecodeStringElement2;
            l2 = l5;
            i = i3;
            bigDecimal2 = bigDecimal6;
            calendarPeriod = calendarPeriod3;
            quotaAmounts = quotaAmounts3;
            z = zDecodeBooleanElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new QuotaWindow(i, str, l, calendarPeriod, z, quotaAmounts, bigDecimal, bigDecimal2, l2, j, quotaProvenance, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, QuotaWindow value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        QuotaWindow.write$Self$app_githubDebug(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
