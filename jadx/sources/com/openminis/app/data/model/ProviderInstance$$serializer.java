package com.openminis.app.data.model;

import com.openminis.app.backup.Iso8601MillisSerializer;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/openminis/app/data/model/ProviderInstance.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/openminis/app/data/model/ProviderInstance;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class ProviderInstance$$serializer implements GeneratedSerializer<ProviderInstance> {
    private static final SerialDescriptor descriptor;
    public static final ProviderInstance$$serializer INSTANCE = new ProviderInstance$$serializer();
    public static final int $stable = 8;

    private ProviderInstance$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.data.model.ProviderInstance", INSTANCE, 13);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("label", false);
        pluginGeneratedSerialDescriptor.addElement("providerType", false);
        pluginGeneratedSerialDescriptor.addElement("credentialType", false);
        pluginGeneratedSerialDescriptor.addElement("isEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("createdAt", true);
        pluginGeneratedSerialDescriptor.addElement("customBaseURL", true);
        pluginGeneratedSerialDescriptor.addElement("appendV1Suffix", true);
        pluginGeneratedSerialDescriptor.addElement("customUserAgent", true);
        pluginGeneratedSerialDescriptor.addElement("useResponsesAPI", true);
        pluginGeneratedSerialDescriptor.addElement("imageEndpointMode", true);
        pluginGeneratedSerialDescriptor.addElement("imageEndpointResolved", true);
        pluginGeneratedSerialDescriptor.addElement("azureMode", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = ProviderInstance.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, kSerializerArr[2], kSerializerArr[3], BooleanSerializer.INSTANCE, Iso8601MillisSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, kSerializerArr[10], BuiltinSerializersKt.getNullable(kSerializerArr[11]), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ProviderInstance deserialize(Decoder decoder) {
        ProviderType providerType;
        boolean z;
        ImageEndpointMode imageEndpointMode;
        ImageEndpointMode imageEndpointMode2;
        String str;
        String str2;
        String str3;
        boolean zDecodeBooleanElement;
        int i;
        boolean z2;
        String str4;
        boolean z3;
        long j;
        ProviderCredential providerCredential;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = ProviderInstance.$childSerializers;
        int i2 = 8;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            providerType = (ProviderType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
            ProviderCredential providerCredential2 = (ProviderCredential) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            long jLongValue = ((Number) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Iso8601MillisSerializer.INSTANCE, 0L)).longValue();
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            ImageEndpointMode imageEndpointMode3 = (ImageEndpointMode) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, kSerializerArr[10], null);
            imageEndpointMode = (ImageEndpointMode) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, kSerializerArr[11], null);
            str = str5;
            z = zDecodeBooleanElement3;
            imageEndpointMode2 = imageEndpointMode3;
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            providerCredential = providerCredential2;
            str2 = strDecodeStringElement;
            z3 = zDecodeBooleanElement2;
            str3 = strDecodeStringElement2;
            str4 = str6;
            z2 = zDecodeBooleanElement4;
            i = 8191;
            j = jLongValue;
        } else {
            int i3 = 12;
            boolean z4 = true;
            boolean zDecodeBooleanElement5 = false;
            int i4 = 0;
            boolean zDecodeBooleanElement6 = false;
            boolean zDecodeBooleanElement7 = false;
            ProviderCredential providerCredential3 = null;
            ImageEndpointMode imageEndpointMode4 = null;
            ImageEndpointMode imageEndpointMode5 = null;
            String str7 = null;
            String str8 = null;
            long jLongValue2 = 0;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            providerType = null;
            boolean zDecodeBooleanElement8 = false;
            while (z4) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z4 = false;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 0:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 1:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i4 |= 2;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 2:
                        providerType = (ProviderType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], providerType);
                        i4 |= 4;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 3:
                        providerCredential3 = (ProviderCredential) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], providerCredential3);
                        i4 |= 8;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 4:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i4 |= 16;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 5:
                        jLongValue2 = ((Number) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Iso8601MillisSerializer.INSTANCE, Long.valueOf(jLongValue2))).longValue();
                        i4 |= 32;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 6:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str8);
                        i4 |= 64;
                        i3 = 12;
                        i2 = 8;
                        break;
                    case 7:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i4 |= 128;
                        i3 = 12;
                        break;
                    case 8:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, StringSerializer.INSTANCE, str7);
                        i4 |= 256;
                        i3 = 12;
                        break;
                    case 9:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
                        i4 |= 512;
                        i3 = 12;
                        break;
                    case 10:
                        imageEndpointMode5 = (ImageEndpointMode) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, kSerializerArr[10], imageEndpointMode5);
                        i4 |= 1024;
                        i3 = 12;
                        break;
                    case 11:
                        imageEndpointMode4 = (ImageEndpointMode) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, kSerializerArr[11], imageEndpointMode4);
                        i4 |= 2048;
                        i3 = 12;
                        break;
                    case 12:
                        zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i4 |= 4096;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            z = zDecodeBooleanElement5;
            imageEndpointMode = imageEndpointMode4;
            imageEndpointMode2 = imageEndpointMode5;
            str = str8;
            str2 = strDecodeStringElement3;
            str3 = strDecodeStringElement4;
            zDecodeBooleanElement = zDecodeBooleanElement7;
            i = i4;
            z2 = zDecodeBooleanElement8;
            str4 = str7;
            z3 = zDecodeBooleanElement6;
            j = jLongValue2;
            providerCredential = providerCredential3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new ProviderInstance(i, str2, str3, providerType, providerCredential, z3, j, str, z, str4, z2, imageEndpointMode2, imageEndpointMode, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ProviderInstance value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        ProviderInstance.write$Self$app_githubDebug(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
