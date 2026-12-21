package com.openminis.app.data.model;

import com.openminis.app.provider.TlsFailure;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LLMError.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001f2\u00060\u0001j\u0002`\u0002:\n\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u0011\u0010\u0013\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\t !\"#$%&'(¨\u0006)"}, d2 = {"Lcom/openminis/app/data/model/LLMError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "isNetworkError", "", "()Z", "isRetryable", "isFallbackable", "httpServerErrorStatus", "", "getHttpServerErrorStatus", "()Ljava/lang/Integer;", "isHttpServerError", "fallbackReason", "getFallbackReason", "()Ljava/lang/String;", "InvalidApiKey", "NetworkError", "ProviderError", "DecodingError", "RateLimited", "TransientError", "CertificateError", "Cancelled", "Unknown", "Companion", "Lcom/openminis/app/data/model/LLMError$Cancelled;", "Lcom/openminis/app/data/model/LLMError$CertificateError;", "Lcom/openminis/app/data/model/LLMError$DecodingError;", "Lcom/openminis/app/data/model/LLMError$InvalidApiKey;", "Lcom/openminis/app/data/model/LLMError$NetworkError;", "Lcom/openminis/app/data/model/LLMError$ProviderError;", "Lcom/openminis/app/data/model/LLMError$RateLimited;", "Lcom/openminis/app/data/model/LLMError$TransientError;", "Lcom/openminis/app/data/model/LLMError$Unknown;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LLMError extends Exception {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);
    private static final Regex LEADING_STATUS = new Regex("^\\[(\\d{3})\\]");

    public /* synthetic */ LLMError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/model/LLMError$InvalidApiKey;", "Lcom/openminis/app/data/model/LLMError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidApiKey extends LLMError {
        public static final int $stable = 0;
        private final String detail;

        /* JADX WARN: Multi-variable type inference failed */
        public InvalidApiKey() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public InvalidApiKey(String detail) {
            super(StringsKt.isBlank(detail) ? "Invalid API key" : "Invalid API key: " + detail, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }

        public /* synthetic */ InvalidApiKey(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final String getDetail() {
            return this.detail;
        }
    }

    private LLMError(String message, Throwable cause) {
        super(message, cause);
    }

    public /* synthetic */ LLMError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/data/model/LLMError$NetworkError;", "Lcom/openminis/app/data/model/LLMError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NetworkError extends LLMError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkError(Throwable cause) {
            super("Network error: " + cause.getMessage(), cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/data/model/LLMError$ProviderError;", "Lcom/openminis/app/data/model/LLMError;", "detail", "", "httpStatus", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getDetail", "()Ljava/lang/String;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ProviderError extends LLMError {
        public static final int $stable = 0;
        private final String detail;
        private final Integer httpStatus;

        public /* synthetic */ ProviderError(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final Integer getHttpStatus() {
            return this.httpStatus;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ProviderError(String detail, Integer num) {
            super("Provider error: " + detail, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
            this.httpStatus = num;
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/data/model/LLMError$DecodingError;", "Lcom/openminis/app/data/model/LLMError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DecodingError extends LLMError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecodingError(Throwable cause) {
            super("Decoding error: " + cause.getMessage(), cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/data/model/LLMError$RateLimited;", "Lcom/openminis/app/data/model/LLMError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RateLimited extends LLMError {
        public static final int $stable = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public RateLimited() {
            super("Rate limited — please try again later", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/data/model/LLMError$TransientError;", "Lcom/openminis/app/data/model/LLMError;", "detail", "", "httpStatus", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getDetail", "()Ljava/lang/String;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TransientError extends LLMError {
        public static final int $stable = 0;
        private final String detail;
        private final Integer httpStatus;

        public /* synthetic */ TransientError(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final Integer getHttpStatus() {
            return this.httpStatus;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TransientError(String detail, Integer num) {
            super("Transient error: " + detail, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
            this.httpStatus = num;
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/data/model/LLMError$CertificateError;", "Lcom/openminis/app/data/model/LLMError;", "host", "", "kind", "Lcom/openminis/app/provider/TlsFailure$Kind;", "cause", "", "<init>", "(Ljava/lang/String;Lcom/openminis/app/provider/TlsFailure$Kind;Ljava/lang/Throwable;)V", "getHost", "()Ljava/lang/String;", "getKind", "()Lcom/openminis/app/provider/TlsFailure$Kind;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CertificateError extends LLMError {
        public static final int $stable = 0;
        private final String host;
        private final TlsFailure.Kind kind;

        public final String getHost() {
            return this.host;
        }

        public final TlsFailure.Kind getKind() {
            return this.kind;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CertificateError(String host, TlsFailure.Kind kind, Throwable cause) {
            super(CertificateErrorText.INSTANCE.describe(kind, host) + "\n(" + cause.getMessage() + ")", cause, null);
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.host = host;
            this.kind = kind;
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/data/model/LLMError$Cancelled;", "Lcom/openminis/app/data/model/LLMError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Cancelled extends LLMError {
        public static final int $stable = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public Cancelled() {
            super("Request was cancelled", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/data/model/LLMError$Unknown;", "Lcom/openminis/app/data/model/LLMError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Unknown extends LLMError {
        public static final int $stable = 0;

        public Unknown(Throwable cause) {
            super("Unknown error: " + (cause != null ? cause.getMessage() : null), cause, null);
        }
    }

    public final boolean isNetworkError() {
        return this instanceof NetworkError;
    }

    public final boolean isRetryable() {
        return (this instanceof NetworkError) || (this instanceof TransientError);
    }

    public final boolean isFallbackable() {
        return (this instanceof RateLimited) || (this instanceof InvalidApiKey) || (this instanceof ProviderError) || (this instanceof CertificateError);
    }

    public final Integer getHttpServerErrorStatus() {
        List<String> groupValues;
        String str;
        Integer intOrNull;
        if (this instanceof TransientError) {
            Integer httpStatus = ((TransientError) this).getHttpStatus();
            if (httpStatus == null) {
                return null;
            }
            int it = httpStatus.intValue();
            if (500 <= it && it < 600) {
                return httpStatus;
            }
            return null;
        }
        if (!(this instanceof ProviderError)) {
            return null;
        }
        Integer httpStatus2 = ((ProviderError) this).getHttpStatus();
        if (httpStatus2 != null) {
            int it2 = httpStatus2.intValue();
            if (((500 > it2 || it2 >= 600) ? 0 : 1) == 0) {
                httpStatus2 = null;
            }
            if (httpStatus2 != null) {
                return httpStatus2;
            }
        }
        MatchResult matchResultFind$default = Regex.find$default(LEADING_STATUS, ((ProviderError) this).getDetail(), 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return null;
        }
        int it3 = intOrNull.intValue();
        if (500 <= it3 && it3 < 600) {
            return intOrNull;
        }
        return null;
    }

    public final boolean isHttpServerError() {
        return getHttpServerErrorStatus() != null;
    }

    /* JADX INFO: compiled from: LLMError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/model/LLMError$Companion;", "", "<init>", "()V", "LEADING_STATUS", "Lkotlin/text/Regex;", "getLEADING_STATUS", "()Lkotlin/text/Regex;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getLEADING_STATUS() {
            return LLMError.LEADING_STATUS;
        }
    }

    public final String getFallbackReason() {
        if (this instanceof RateLimited) {
            return "Rate limited";
        }
        if (this instanceof InvalidApiKey) {
            return "Invalid API key";
        }
        if (this instanceof ProviderError) {
            return "Provider error";
        }
        if (this instanceof TransientError) {
            return "Transient error";
        }
        if (this instanceof NetworkError) {
            return "Network error";
        }
        if (this instanceof CertificateError) {
            return "Certificate not trusted (" + ((CertificateError) this).getHost() + ")";
        }
        if (this instanceof DecodingError) {
            return "Decoding error";
        }
        if (this instanceof Cancelled) {
            return "Cancelled";
        }
        if (this instanceof Unknown) {
            return "Unknown error";
        }
        throw new NoWhenBranchMatchedException();
    }
}
