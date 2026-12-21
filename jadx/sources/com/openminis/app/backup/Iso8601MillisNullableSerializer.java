package com.openminis.app.backup;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/backup/Iso8601MillisNullableSerializer;", "Lkotlinx/serialization/KSerializer;", "", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Long;)V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Iso8601MillisNullableSerializer implements KSerializer<Long> {
    public static final Iso8601MillisNullableSerializer INSTANCE = new Iso8601MillisNullableSerializer();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("Iso8601MillisNullable", PrimitiveKind.STRING.INSTANCE);
    public static final int $stable = 8;

    private Iso8601MillisNullableSerializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Long value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (value != null) {
            Iso8601MillisSerializer.INSTANCE.serialize(encoder, value.longValue());
        } else {
            encoder.encodeNull();
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Long deserialize(Decoder decoder) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jd = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
        if (jd == null) {
            return Iso8601MillisSerializer.INSTANCE.deserialize(decoder);
        }
        JsonElement el = jd.decodeJsonElement();
        if (el instanceof JsonNull) {
            return null;
        }
        JsonPrimitive prim = el instanceof JsonPrimitive ? (JsonPrimitive) el : null;
        if (prim == null) {
            return null;
        }
        Long longOrNull = JsonElementKt.getLongOrNull(prim);
        if (longOrNull != null) {
            long it = longOrNull.longValue();
            return Long.valueOf(it);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Iso8601MillisNullableSerializer iso8601MillisNullableSerializer = this;
            SimpleDateFormat $this$deserialize_u24lambda_u242_u24lambda_u241 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            $this$deserialize_u24lambda_u242_u24lambda_u241.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = $this$deserialize_u24lambda_u242_u24lambda_u241.parse(prim.getContent());
            objM13175constructorimpl = Result.m13175constructorimpl(date != null ? Long.valueOf(date.getTime()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Long) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }
}
