package com.openminis.app.quota;

import java.util.Set;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/openminis/app/quota/QuotaSubject.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/openminis/app/quota/QuotaSubject;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class QuotaSubject$$serializer implements GeneratedSerializer<QuotaSubject> {
    private static final SerialDescriptor descriptor;
    public static final QuotaSubject$$serializer INSTANCE = new QuotaSubject$$serializer();
    public static final int $stable = 8;

    private QuotaSubject$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.quota.QuotaSubject", INSTANCE, 8);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("kind", true);
        pluginGeneratedSerialDescriptor.addElement("parent", true);
        pluginGeneratedSerialDescriptor.addElement("instanceIds", true);
        pluginGeneratedSerialDescriptor.addElement("accountLabel", true);
        pluginGeneratedSerialDescriptor.addElement("plan", true);
        pluginGeneratedSerialDescriptor.addElement("state", true);
        pluginGeneratedSerialDescriptor.addElement("lastRefresh", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = QuotaSubject.$childSerializers;
        return new KSerializer[]{QuotaSubjectID$$serializer.INSTANCE, kSerializerArr[1], BuiltinSerializersKt.getNullable(QuotaSubjectID$$serializer.INSTANCE), kSerializerArr[3], BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(QuotaPlan$$serializer.INSTANCE), kSerializerArr[6], BuiltinSerializersKt.getNullable(QuotaRefreshRecord$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final QuotaSubject deserialize(Decoder decoder) {
        Set set;
        QuotaRefreshRecord quotaRefreshRecord;
        QuotaSubjectID quotaSubjectID;
        String str;
        QuotaSubjectID quotaSubjectID2;
        QuotaSubject.State state;
        QuotaSubject.Kind kind;
        QuotaPlan quotaPlan;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = QuotaSubject.$childSerializers;
        int i2 = 7;
        int i3 = 6;
        QuotaSubjectID quotaSubjectID3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            QuotaSubjectID quotaSubjectID4 = (QuotaSubjectID) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, QuotaSubjectID$$serializer.INSTANCE, null);
            QuotaSubject.Kind kind2 = (QuotaSubject.Kind) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], null);
            QuotaSubjectID quotaSubjectID5 = (QuotaSubjectID) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, QuotaSubjectID$$serializer.INSTANCE, null);
            Set set2 = (Set) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], null);
            String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            QuotaPlan quotaPlan2 = (QuotaPlan) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, QuotaPlan$$serializer.INSTANCE, null);
            state = (QuotaSubject.State) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, kSerializerArr[6], null);
            quotaRefreshRecord = (QuotaRefreshRecord) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, QuotaRefreshRecord$$serializer.INSTANCE, null);
            quotaPlan = quotaPlan2;
            str = str2;
            set = set2;
            kind = kind2;
            quotaSubjectID2 = quotaSubjectID5;
            i = 255;
            quotaSubjectID = quotaSubjectID4;
        } else {
            boolean z = true;
            int i4 = 0;
            QuotaRefreshRecord quotaRefreshRecord2 = null;
            QuotaPlan quotaPlan3 = null;
            QuotaSubject.State state2 = null;
            String str3 = null;
            set = null;
            QuotaSubject.Kind kind3 = null;
            QuotaSubjectID quotaSubjectID6 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 0:
                        quotaSubjectID3 = (QuotaSubjectID) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, QuotaSubjectID$$serializer.INSTANCE, quotaSubjectID3);
                        i4 |= 1;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 1:
                        kind3 = (QuotaSubject.Kind) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], kind3);
                        i4 |= 2;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 2:
                        quotaSubjectID6 = (QuotaSubjectID) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, QuotaSubjectID$$serializer.INSTANCE, quotaSubjectID6);
                        i4 |= 4;
                        i2 = 7;
                        i3 = 6;
                        break;
                    case 3:
                        set = (Set) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], set);
                        i4 |= 8;
                        i2 = 7;
                        break;
                    case 4:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str3);
                        i4 |= 16;
                        i2 = 7;
                        break;
                    case 5:
                        quotaPlan3 = (QuotaPlan) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, QuotaPlan$$serializer.INSTANCE, quotaPlan3);
                        i4 |= 32;
                        i2 = 7;
                        break;
                    case 6:
                        state2 = (QuotaSubject.State) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, kSerializerArr[i3], state2);
                        i4 |= 64;
                        break;
                    case 7:
                        quotaRefreshRecord2 = (QuotaRefreshRecord) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, QuotaRefreshRecord$$serializer.INSTANCE, quotaRefreshRecord2);
                        i4 |= 128;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            quotaRefreshRecord = quotaRefreshRecord2;
            quotaSubjectID = quotaSubjectID3;
            str = str3;
            quotaSubjectID2 = quotaSubjectID6;
            state = state2;
            kind = kind3;
            quotaPlan = quotaPlan3;
            i = i4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new QuotaSubject(i, quotaSubjectID, kind, quotaSubjectID2, set, str, quotaPlan, state, quotaRefreshRecord, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, QuotaSubject value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        QuotaSubject.write$Self$app_githubDebug(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
