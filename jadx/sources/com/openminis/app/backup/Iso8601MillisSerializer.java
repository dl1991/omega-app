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
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/backup/Iso8601MillisSerializer;", "Lkotlinx/serialization/KSerializer;", "", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fmt", "Ljava/text/SimpleDateFormat;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Iso8601MillisSerializer implements KSerializer<Long> {
    public static final Iso8601MillisSerializer INSTANCE = new Iso8601MillisSerializer();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("Iso8601Millis", PrimitiveKind.STRING.INSTANCE);
    public static final int $stable = 8;

    private Iso8601MillisSerializer() {
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object value) {
        serialize(encoder, ((Number) value).longValue());
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    private final SimpleDateFormat fmt() {
        SimpleDateFormat $this$fmt_u24lambda_u240 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        $this$fmt_u24lambda_u240.setTimeZone(TimeZone.getTimeZone("UTC"));
        return $this$fmt_u24lambda_u240;
    }

    public void serialize(Encoder encoder, long value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        String str = fmt().format(Long.valueOf(value));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        encoder.encodeString(str);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Long deserialize(Decoder decoder) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jd = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
        if (jd == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Iso8601MillisSerializer $this$deserialize_u24lambda_u241 = this;
                Date date = $this$deserialize_u24lambda_u241.fmt().parse(decoder.decodeString());
                objM13175constructorimpl = Result.m13175constructorimpl(date != null ? Long.valueOf(date.getTime()) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Long l = (Long) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            return Long.valueOf(l != null ? l.longValue() : 0L);
        }
        JsonElement el = jd.decodeJsonElement();
        JsonPrimitive prim = el instanceof JsonPrimitive ? (JsonPrimitive) el : null;
        if (prim == null) {
            return 0L;
        }
        Long longOrNull = JsonElementKt.getLongOrNull(prim);
        if (longOrNull != null) {
            long it = longOrNull.longValue();
            return Long.valueOf(it);
        }
        String s = prim.getContent();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Iso8601MillisSerializer $this$deserialize_u24lambda_u243 = this;
            Date date2 = $this$deserialize_u24lambda_u243.fmt().parse(s);
            objM13175constructorimpl2 = Result.m13175constructorimpl(date2 != null ? Long.valueOf(date2.getTime()) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Long l2 = (Long) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
        return Long.valueOf(l2 != null ? l2.longValue() : 0L);
    }
}
