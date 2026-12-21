package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/mibot/core/trigger/TriggerDefinition.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/mibot/core/trigger/TriggerDefinition;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class TriggerDefinition$$serializer implements GeneratedSerializer<TriggerDefinition> {
    public static final TriggerDefinition$$serializer INSTANCE = new TriggerDefinition$$serializer();
    private static final SerialDescriptor descriptor;

    private TriggerDefinition$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.mibot.core.trigger.TriggerDefinition", INSTANCE, 19);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("threadId", false);
        pluginGeneratedSerialDescriptor.addElement("goal", false);
        pluginGeneratedSerialDescriptor.addElement("nextAtMs", false);
        pluginGeneratedSerialDescriptor.addElement("intervalMs", true);
        pluginGeneratedSerialDescriptor.addElement("conditionGoal", true);
        pluginGeneratedSerialDescriptor.addElement("enabled", true);
        pluginGeneratedSerialDescriptor.addElement("idleOnly", true);
        pluginGeneratedSerialDescriptor.addElement("lastConditionMet", true);
        pluginGeneratedSerialDescriptor.addElement("reminderText", true);
        pluginGeneratedSerialDescriptor.addElement("calendarTime", true);
        pluginGeneratedSerialDescriptor.addElement("calendarZone", true);
        pluginGeneratedSerialDescriptor.addElement("calendarDays", true);
        pluginGeneratedSerialDescriptor.addElement("notifyWhen", true);
        pluginGeneratedSerialDescriptor.addElement("cooldownMs", true);
        pluginGeneratedSerialDescriptor.addElement("lastValue", true);
        pluginGeneratedSerialDescriptor.addElement("baselineValue", true);
        pluginGeneratedSerialDescriptor.addElement("baselineAtMs", true);
        pluginGeneratedSerialDescriptor.addElement("lastFiredAtMs", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = TriggerDefinition.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), kSerializerArr[12], kSerializerArr[13], BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TriggerDefinition deserialize(Decoder decoder) {
        int i;
        Long l;
        String str;
        Long l2;
        Boolean bool;
        String str2;
        String str3;
        List list;
        String str4;
        String str5;
        String str6;
        Long l3;
        String str7;
        String str8;
        boolean z;
        boolean z2;
        long j;
        Long l4;
        ConditionNotify conditionNotify;
        String str9;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = TriggerDefinition.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            List list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, kSerializerArr[12], null);
            ConditionNotify conditionNotify2 = (ConditionNotify) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, kSerializerArr[13], null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LongSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LongSerializer.INSTANCE, null);
            i = 524287;
            l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, LongSerializer.INSTANCE, null);
            l = l5;
            str = str12;
            l3 = l7;
            str7 = str14;
            str3 = str13;
            list = list2;
            j = jDecodeLongElement;
            conditionNotify = conditionNotify2;
            str2 = str10;
            str5 = str11;
            z = zDecodeBooleanElement2;
            z2 = zDecodeBooleanElement;
            l2 = l6;
            str8 = strDecodeStringElement;
            bool = bool2;
            str6 = strDecodeStringElement3;
            str9 = strDecodeStringElement2;
        } else {
            boolean z3 = true;
            boolean zDecodeBooleanElement3 = false;
            boolean zDecodeBooleanElement4 = false;
            String str15 = null;
            Long l8 = null;
            String str16 = null;
            Long l9 = null;
            Boolean bool3 = null;
            String str17 = null;
            String str18 = null;
            ConditionNotify conditionNotify3 = null;
            List list3 = null;
            String str19 = null;
            String str20 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            Long l10 = null;
            long jDecodeLongElement2 = 0;
            String strDecodeStringElement6 = null;
            Long l11 = null;
            i = 0;
            while (z3) {
                str17 = str17;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        l8 = l8;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 0:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        l8 = l8;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 1:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i |= 2;
                        l8 = l8;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 2:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i |= 4;
                        l8 = l8;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 3:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
                        i |= 8;
                        l8 = l8;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 4:
                        l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l10);
                        i |= 16;
                        l8 = l8;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 5:
                        str15 = str15;
                        kSerializerArr = kSerializerArr;
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str17);
                        i |= 32;
                        kSerializerArr = kSerializerArr;
                        str15 = str15;
                        break;
                    case 6:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                        i |= 64;
                        str15 = str15;
                        str17 = str17;
                        break;
                    case 7:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i |= 128;
                        str15 = str15;
                        str17 = str17;
                        break;
                    case 8:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, bool3);
                        i |= 256;
                        str15 = str15;
                        str17 = str17;
                        break;
                    case 9:
                        bool3 = bool3;
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str20);
                        i |= 512;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 10:
                        bool3 = bool3;
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str16);
                        i |= 1024;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 11:
                        bool3 = bool3;
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str19);
                        i |= 2048;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 12:
                        bool3 = bool3;
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, kSerializerArr[12], list3);
                        i |= 4096;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 13:
                        bool3 = bool3;
                        conditionNotify3 = (ConditionNotify) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, kSerializerArr[13], conditionNotify3);
                        i |= 8192;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 14:
                        bool3 = bool3;
                        l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LongSerializer.INSTANCE, l9);
                        i |= 16384;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 15:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str18);
                        i2 = 32768;
                        i |= i2;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 16:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str15);
                        i2 = 65536;
                        i |= i2;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 17:
                        l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LongSerializer.INSTANCE, l8);
                        i2 = 131072;
                        i |= i2;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    case 18:
                        l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, LongSerializer.INSTANCE, l11);
                        i2 = 262144;
                        i |= i2;
                        str17 = str17;
                        bool3 = bool3;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            l = l10;
            str = str16;
            l2 = l9;
            bool = bool3;
            str2 = str17;
            str3 = str18;
            list = list3;
            str4 = str19;
            str5 = str20;
            str6 = strDecodeStringElement6;
            l3 = l8;
            str7 = str15;
            str8 = strDecodeStringElement4;
            z = zDecodeBooleanElement3;
            z2 = zDecodeBooleanElement4;
            j = jDecodeLongElement2;
            l4 = l11;
            conditionNotify = conditionNotify3;
            str9 = strDecodeStringElement5;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TriggerDefinition(i, str8, str9, str6, j, l, str2, z2, z, bool, str5, str, str4, list, conditionNotify, l2, str3, str7, l3, l4, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TriggerDefinition value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TriggerDefinition.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
