package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.TimeZones;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/quota/QuotaHttp;", "", "<init>", "()V", "error", "Lcom/openminis/app/quota/QuotaFetchError;", "r", "Lcom/openminis/app/quota/QuotaHttpResponse;", "endpoint", "", MainScreenWatch.KEY_NOW, "", "retryAfter", "raw", "(Ljava/lang/String;J)Ljava/lang/Long;", "httpDate", "(Ljava/lang/String;)Ljava/lang/Long;", "clockOffset", "(Lcom/openminis/app/quota/QuotaHttpResponse;J)Ljava/lang/Long;", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "data", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaHttp {
    public static final QuotaHttp INSTANCE = new QuotaHttp();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.quota.QuotaHttp$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return QuotaHttp.json$lambda$3((JsonBuilder) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private QuotaHttp() {
    }

    public final QuotaFetchError error(QuotaHttpResponse r, String endpoint, long now) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        int status = r.getStatus();
        if (200 <= status && status < 300) {
            return null;
        }
        if (status == 401) {
            return new QuotaFetchError(QuotaError.Kind.unauthorized, "HTTP 401 " + endpoint, 401, null, 8, null);
        }
        if (status == 403) {
            return new QuotaFetchError(QuotaError.Kind.forbidden, "HTTP 403 " + endpoint, 403, null, 8, null);
        }
        if (status == 404) {
            return new QuotaFetchError(QuotaError.Kind.notFound, "HTTP 404 " + endpoint, 404, null, 8, null);
        }
        if (status == 429) {
            return new QuotaFetchError(QuotaError.Kind.rateLimited, "HTTP 429 " + endpoint, 429, retryAfter(r.getHeaders().get("retry-after"), now));
        }
        if (500 <= status && status < 600) {
            return new QuotaFetchError(QuotaError.Kind.server, "HTTP " + r.getStatus() + StringUtils.SPACE + endpoint, Integer.valueOf(r.getStatus()), retryAfter(r.getHeaders().get("retry-after"), now));
        }
        return new QuotaFetchError(QuotaError.Kind.badResponse, "HTTP " + r.getStatus() + StringUtils.SPACE + endpoint, Integer.valueOf(r.getStatus()), null, 8, null);
    }

    public final Long retryAfter(String raw, long now) {
        String s = raw != null ? StringsKt.trim((CharSequence) raw).toString() : null;
        if (s == null) {
            s = "";
        }
        if (s.length() == 0) {
            return null;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(s);
        if (doubleOrNull != null) {
            double secs = doubleOrNull.doubleValue();
            if (secs >= 0.0d) {
                return Long.valueOf(Math.min((long) (((double) 1000) * secs), 86400000L) + now);
            }
        }
        Long lHttpDate = httpDate(s);
        if (lHttpDate == null) {
            return null;
        }
        long date = lHttpDate.longValue();
        return Long.valueOf(Math.min(Math.max(date, now), now + 86400000));
    }

    public final Long httpDate(String raw) {
        Object objM13175constructorimpl;
        if (raw == null) {
            return null;
        }
        SimpleDateFormat f = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
        f.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
        try {
            Result.Companion companion = Result.INSTANCE;
            QuotaHttp quotaHttp = this;
            Date date = f.parse(raw);
            objM13175constructorimpl = Result.m13175constructorimpl(date != null ? Long.valueOf(date.getTime()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Long) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final Long clockOffset(QuotaHttpResponse r, long now) {
        Intrinsics.checkNotNullParameter(r, "r");
        Long lHttpDate = httpDate(r.getHeaders().get("date"));
        if (lHttpDate == null) {
            return null;
        }
        long it = lHttpDate.longValue();
        return Long.valueOf(it - now);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$3(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setLenient(false);
        return Unit.INSTANCE;
    }

    public final Json getJson() {
        return json;
    }

    public final JsonObject jsonObject(byte[] data, String endpoint) throws QuotaFetchError {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        try {
            Result.Companion companion = Result.INSTANCE;
            QuotaHttp quotaHttp = this;
            JsonElement toJsonElement = json.parseToJsonElement(StringsKt.decodeToString(data));
            objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject jsonObject = (JsonObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (jsonObject != null) {
            return jsonObject;
        }
        throw new QuotaFetchError(QuotaError.Kind.unsupportedResponse, "unreadable JSON " + endpoint, null, null, 12, null);
    }
}
