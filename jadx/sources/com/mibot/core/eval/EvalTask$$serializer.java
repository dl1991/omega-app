package com.mibot.core.eval;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Map;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/mibot/core/eval/EvalTask.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/mibot/core/eval/EvalTask;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class EvalTask$$serializer implements GeneratedSerializer<EvalTask> {
    public static final EvalTask$$serializer INSTANCE = new EvalTask$$serializer();
    private static final SerialDescriptor descriptor;

    private EvalTask$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.mibot.core.eval.EvalTask", INSTANCE, 19);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("goal", false);
        pluginGeneratedSerialDescriptor.addElement("apps", false);
        pluginGeneratedSerialDescriptor.addElement("category", false);
        pluginGeneratedSerialDescriptor.addElement("requires", true);
        pluginGeneratedSerialDescriptor.addElement("expect", false);
        pluginGeneratedSerialDescriptor.addElement("checks", false);
        pluginGeneratedSerialDescriptor.addElement("maxSteps", true);
        pluginGeneratedSerialDescriptor.addElement("timeoutSec", true);
        pluginGeneratedSerialDescriptor.addElement("marker", true);
        pluginGeneratedSerialDescriptor.addElement("answers", true);
        pluginGeneratedSerialDescriptor.addElement("probesBefore", true);
        pluginGeneratedSerialDescriptor.addElement(AppsAfterTask.KEY_NOTE, true);
        pluginGeneratedSerialDescriptor.addElement("split", true);
        pluginGeneratedSerialDescriptor.addElement("session", true);
        pluginGeneratedSerialDescriptor.addElement("variants", true);
        pluginGeneratedSerialDescriptor.addElement("channel", true);
        pluginGeneratedSerialDescriptor.addElement("partition", true);
        pluginGeneratedSerialDescriptor.addElement("acceptTakeoverOn", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = EvalTask.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, kSerializerArr[2], kSerializerArr[3], kSerializerArr[4], kSerializerArr[5], kSerializerArr[6], BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), kSerializerArr[10], kSerializerArr[11], BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), kSerializerArr[15], BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(kSerializerArr[18])};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final EvalTask deserialize(Decoder decoder) {
        int i;
        Integer num;
        Map map;
        String str;
        List list;
        Map map2;
        String str2;
        EvalCategory evalCategory;
        List list2;
        Expect expect;
        Integer num2;
        String str3;
        String str4;
        String str5;
        String str6;
        List list3;
        String str7;
        List list4;
        String str8;
        List list5;
        int i2;
        Integer num3;
        Integer num4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = EvalTask.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            List list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
            EvalCategory evalCategory2 = (EvalCategory) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
            List list7 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], null);
            Expect expect2 = (Expect) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], null);
            List list8 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, kSerializerArr[6], null);
            Integer num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, null);
            Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            map2 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, kSerializerArr[10], null);
            Map map3 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, kSerializerArr[11], null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            List list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, kSerializerArr[15], null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            i = 524287;
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, null);
            list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, kSerializerArr[18], null);
            list5 = list6;
            str8 = strDecodeStringElement2;
            evalCategory = evalCategory2;
            str6 = str13;
            list3 = list9;
            str7 = str12;
            str3 = str11;
            str4 = str10;
            map = map3;
            str5 = strDecodeStringElement;
            list = list8;
            list2 = list7;
            str = str9;
            num2 = num5;
            expect = expect2;
            num = num6;
        } else {
            boolean z = true;
            String str14 = null;
            String str15 = null;
            Integer num7 = null;
            List list10 = null;
            String str16 = null;
            List list11 = null;
            Map map4 = null;
            String str17 = null;
            Integer num8 = null;
            Map map5 = null;
            String str18 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            List list12 = null;
            EvalCategory evalCategory3 = null;
            List list13 = null;
            Expect expect3 = null;
            List list14 = null;
            i = 0;
            String str19 = null;
            while (z) {
                Integer num9 = num8;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        num3 = num9;
                        z = false;
                        list10 = list10;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 0:
                        num3 = num9;
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i |= 1;
                        list10 = list10;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 1:
                        num3 = num9;
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i |= 2;
                        list10 = list10;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 2:
                        str14 = str14;
                        str15 = str15;
                        num3 = num9;
                        list12 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], list12);
                        i |= 4;
                        list10 = list10;
                        evalCategory3 = evalCategory3;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 3:
                        str14 = str14;
                        str15 = str15;
                        num3 = num9;
                        evalCategory3 = (EvalCategory) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], evalCategory3);
                        i |= 8;
                        list10 = list10;
                        list13 = list13;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 4:
                        str14 = str14;
                        str15 = str15;
                        num3 = num9;
                        list13 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], list13);
                        i |= 16;
                        list10 = list10;
                        expect3 = expect3;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 5:
                        num3 = num9;
                        expect3 = (Expect) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], expect3);
                        i |= 32;
                        list10 = list10;
                        num8 = num3;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 6:
                        num4 = num9;
                        list14 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, kSerializerArr[6], list14);
                        i |= 64;
                        num8 = num4;
                        list10 = list10;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 7:
                        num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, num9);
                        i |= 128;
                        num8 = num4;
                        list10 = list10;
                        str15 = str15;
                        str14 = str14;
                        break;
                    case 8:
                        num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, num7);
                        i |= 256;
                        list10 = list10;
                        str14 = str14;
                        num8 = num9;
                        break;
                    case 9:
                        num7 = num7;
                        list10 = list10;
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str17);
                        i |= 512;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 10:
                        num7 = num7;
                        list10 = list10;
                        map5 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, kSerializerArr[10], map5);
                        i |= 1024;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 11:
                        num7 = num7;
                        list10 = list10;
                        map4 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, kSerializerArr[11], map4);
                        i |= 2048;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 12:
                        num7 = num7;
                        list10 = list10;
                        str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str14);
                        i |= 4096;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 13:
                        num7 = num7;
                        list10 = list10;
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str15);
                        i |= 8192;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 14:
                        num7 = num7;
                        list10 = list10;
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str19);
                        i |= 16384;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 15:
                        num7 = num7;
                        list10 = list10;
                        list11 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, kSerializerArr[15], list11);
                        i |= 32768;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 16:
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str16);
                        i2 = 65536;
                        i |= i2;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 17:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, str18);
                        i2 = 131072;
                        i |= i2;
                        list10 = list10;
                        num8 = num9;
                        num7 = num7;
                        break;
                    case 18:
                        num7 = num7;
                        list10 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, kSerializerArr[18], list10);
                        i |= 262144;
                        num8 = num9;
                        num7 = num7;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            num = num7;
            map = map4;
            str = str17;
            list = list14;
            map2 = map5;
            str2 = str18;
            evalCategory = evalCategory3;
            list2 = list13;
            expect = expect3;
            num2 = num8;
            str3 = str15;
            str4 = str14;
            str5 = strDecodeStringElement3;
            str6 = str16;
            list3 = list11;
            str7 = str19;
            list4 = list10;
            str8 = strDecodeStringElement4;
            list5 = list12;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new EvalTask(i, str5, str8, list5, evalCategory, list2, expect, list, num2, num, str, map2, map, str4, str3, str7, list3, str6, str2, list4, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, EvalTask value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        EvalTask.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
