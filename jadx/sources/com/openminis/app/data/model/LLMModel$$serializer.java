package com.openminis.app.data.model;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: LLMModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/openminis/app/data/model/LLMModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/openminis/app/data/model/LLMModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class LLMModel$$serializer implements GeneratedSerializer<LLMModel> {
    private static final SerialDescriptor descriptor;
    public static final LLMModel$$serializer INSTANCE = new LLMModel$$serializer();
    public static final int $stable = 8;

    private LLMModel$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.data.model.LLMModel", INSTANCE, 14);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("displayName", false);
        pluginGeneratedSerialDescriptor.addElement("provider", false);
        pluginGeneratedSerialDescriptor.addElement("contextWindow", true);
        pluginGeneratedSerialDescriptor.addElement("maxOutputTokens", true);
        pluginGeneratedSerialDescriptor.addElement("limitsReportedByEndpoint", true);
        pluginGeneratedSerialDescriptor.addElement("supportsReasoning", true);
        pluginGeneratedSerialDescriptor.addElement("interleavedReasoningField", true);
        pluginGeneratedSerialDescriptor.addElement("reasoningEffortValues", true);
        pluginGeneratedSerialDescriptor.addElement("declaresNoEffortTiers", true);
        pluginGeneratedSerialDescriptor.addElement("inputModalities", true);
        pluginGeneratedSerialDescriptor.addElement("outputModalities", true);
        pluginGeneratedSerialDescriptor.addElement("voiceRole", true);
        pluginGeneratedSerialDescriptor.addElement("serviceTiers", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer[] kSerializerArr = LLMModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(kSerializerArr[8]), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(kSerializerArr[10]), BuiltinSerializersKt.getNullable(kSerializerArr[11]), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(kSerializerArr[13])};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final LLMModel deserialize(Decoder decoder) {
        String strDecodeStringElement;
        int i;
        Integer num;
        String str;
        List list;
        Boolean bool;
        List list2;
        Boolean bool2;
        String str2;
        Boolean bool3;
        List list3;
        Integer num2;
        String str3;
        String str4;
        List list4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = LLMModel.$childSerializers;
        String strDecodeStringElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, IntSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, null);
            Boolean bool4 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, BooleanSerializer.INSTANCE, null);
            Boolean bool5 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, BooleanSerializer.INSTANCE, null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            List list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, kSerializerArr[8], null);
            Boolean bool6 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, BooleanSerializer.INSTANCE, null);
            List list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, kSerializerArr[10], null);
            List list7 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, kSerializerArr[11], null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, kSerializerArr[13], null);
            bool = bool6;
            str2 = str5;
            bool2 = bool5;
            bool3 = bool4;
            num2 = num3;
            num = num4;
            strDecodeStringElement = strDecodeStringElement5;
            list2 = list5;
            i = 16383;
            list3 = list7;
            list = list6;
            str4 = strDecodeStringElement3;
            str3 = strDecodeStringElement4;
        } else {
            boolean z = true;
            int i2 = 0;
            List list8 = null;
            Integer num5 = null;
            String str6 = null;
            List list9 = null;
            Boolean bool7 = null;
            List list10 = null;
            Boolean bool8 = null;
            String str7 = null;
            Boolean bool9 = null;
            List list11 = null;
            Integer num6 = null;
            strDecodeStringElement = null;
            String strDecodeStringElement6 = null;
            while (z) {
                String str8 = strDecodeStringElement2;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        list8 = list8;
                        kSerializerArr = kSerializerArr;
                        strDecodeStringElement2 = str8;
                        break;
                    case 0:
                        i2 |= 1;
                        list8 = list8;
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        kSerializerArr = kSerializerArr;
                        break;
                    case 1:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 |= 2;
                        list8 = list8;
                        kSerializerArr = kSerializerArr;
                        strDecodeStringElement2 = str8;
                        break;
                    case 2:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i2 |= 4;
                        list8 = list8;
                        kSerializerArr = kSerializerArr;
                        strDecodeStringElement2 = str8;
                        break;
                    case 3:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, IntSerializer.INSTANCE, num6);
                        i2 |= 8;
                        list8 = list8;
                        kSerializerArr = kSerializerArr;
                        strDecodeStringElement2 = str8;
                        break;
                    case 4:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, num5);
                        i2 |= 16;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 5:
                        bool9 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, BooleanSerializer.INSTANCE, bool9);
                        i2 |= 32;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 6:
                        bool8 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, BooleanSerializer.INSTANCE, bool8);
                        i2 |= 64;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 7:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str7);
                        i2 |= 128;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 8:
                        list10 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, kSerializerArr[8], list10);
                        i2 |= 256;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 9:
                        bool7 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, BooleanSerializer.INSTANCE, bool7);
                        i2 |= 512;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 10:
                        list9 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, kSerializerArr[10], list9);
                        i2 |= 1024;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 11:
                        list11 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, kSerializerArr[11], list11);
                        i2 |= 2048;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 12:
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str6);
                        i2 |= 4096;
                        list8 = list8;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    case 13:
                        num6 = num6;
                        list8 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, kSerializerArr[13], list8);
                        i2 |= 8192;
                        strDecodeStringElement2 = str8;
                        num6 = num6;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i2;
            num = num5;
            str = str6;
            list = list9;
            bool = bool7;
            list2 = list10;
            bool2 = bool8;
            str2 = str7;
            bool3 = bool9;
            list3 = list11;
            num2 = num6;
            str3 = strDecodeStringElement6;
            str4 = strDecodeStringElement2;
            list4 = list8;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new LLMModel(i, str4, str3, strDecodeStringElement, num2, num, bool3, bool2, str2, list2, bool, list, list3, str, list4, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, LLMModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        LLMModel.write$Self$app_githubDebug(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
