package com.mibot.core.record;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.replay.Anchors;
import com.mibot.core.replay.Anchors$$serializer;
import com.mibot.core.replay.Selector;
import com.mibot.core.replay.Selector$$serializer;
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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RunEvent.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/mibot/core/record/RunEvent.ActionTarget.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/mibot/core/record/RunEvent$ActionTarget;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class RunEvent$ActionTarget$$serializer implements GeneratedSerializer<RunEvent.ActionTarget> {
    public static final RunEvent$ActionTarget$$serializer INSTANCE = new RunEvent$ActionTarget$$serializer();
    private static final SerialDescriptor descriptor;

    private RunEvent$ActionTarget$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("action_target", INSTANCE, 12);
        pluginGeneratedSerialDescriptor.addElement("atMs", false);
        pluginGeneratedSerialDescriptor.addElement("step", false);
        pluginGeneratedSerialDescriptor.addElement("tool", false);
        pluginGeneratedSerialDescriptor.addElement("argsJson", false);
        pluginGeneratedSerialDescriptor.addElement("target", false);
        pluginGeneratedSerialDescriptor.addElement("before", false);
        pluginGeneratedSerialDescriptor.addElement("after", false);
        pluginGeneratedSerialDescriptor.addElement("effective", false);
        pluginGeneratedSerialDescriptor.addElement("callId", true);
        pluginGeneratedSerialDescriptor.addElement("protected", true);
        pluginGeneratedSerialDescriptor.addElement("source", true);
        pluginGeneratedSerialDescriptor.addElement("incomplete", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(Selector$$serializer.INSTANCE), Anchors$$serializer.INSTANCE, Anchors$$serializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final RunEvent.ActionTarget deserialize(Decoder decoder) {
        String str;
        int i;
        Anchors anchors;
        Anchors anchors2;
        String str2;
        boolean z;
        boolean zDecodeBooleanElement;
        long j;
        int i2;
        Selector selector;
        String str3;
        String strDecodeStringElement;
        boolean z2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i3 = 10;
        int i4 = 9;
        String strDecodeStringElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            Selector selector2 = (Selector) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, Selector$$serializer.INSTANCE, null);
            Anchors anchors3 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Anchors$$serializer.INSTANCE, null);
            Anchors anchors4 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, Anchors$$serializer.INSTANCE, null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            str = str4;
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 10);
            z2 = zDecodeBooleanElement3;
            z = zDecodeBooleanElement2;
            anchors = anchors4;
            str2 = strDecodeStringElement4;
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            str3 = strDecodeStringElement3;
            i = 4095;
            i2 = iDecodeIntElement;
            anchors2 = anchors3;
            selector = selector2;
            j = jDecodeLongElement;
        } else {
            String str5 = null;
            Anchors anchors5 = null;
            String strDecodeStringElement5 = null;
            boolean z3 = true;
            int iDecodeIntElement2 = 0;
            int i5 = 0;
            boolean zDecodeBooleanElement4 = false;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            long jDecodeLongElement2 = 0;
            Anchors anchors6 = null;
            Selector selector3 = null;
            String strDecodeStringElement6 = null;
            while (z3) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i5 |= 1;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 1:
                        i5 |= 2;
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 2:
                        i5 |= 4;
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 3:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i5 |= 8;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 4:
                        selector3 = (Selector) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, Selector$$serializer.INSTANCE, selector3);
                        i5 |= 16;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 5:
                        anchors6 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Anchors$$serializer.INSTANCE, anchors6);
                        i5 |= 32;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 6:
                        anchors5 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, Anchors$$serializer.INSTANCE, anchors5);
                        i5 |= 64;
                        i3 = 10;
                        break;
                    case 7:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i5 |= 128;
                        i3 = 10;
                        break;
                    case 8:
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str5);
                        i5 |= 256;
                        i3 = 10;
                        break;
                    case 9:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i5 |= 512;
                        break;
                    case 10:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, i3);
                        i5 |= 1024;
                        break;
                    case 11:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i5 |= 2048;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str5;
            i = i5;
            anchors = anchors5;
            anchors2 = anchors6;
            str2 = strDecodeStringElement6;
            z = zDecodeBooleanElement5;
            zDecodeBooleanElement = zDecodeBooleanElement6;
            j = jDecodeLongElement2;
            i2 = iDecodeIntElement2;
            selector = selector3;
            str3 = strDecodeStringElement2;
            boolean z4 = zDecodeBooleanElement4;
            strDecodeStringElement = strDecodeStringElement5;
            z2 = z4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new RunEvent.ActionTarget(i, j, i2, str3, str2, selector, anchors2, anchors, z, str, z2, strDecodeStringElement, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, RunEvent.ActionTarget value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        RunEvent.ActionTarget.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
