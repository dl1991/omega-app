package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/quota/QuotaFetchError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "kind", "Lcom/openminis/app/quota/QuotaError$Kind;", "detail", "", "httpStatus", "", "retryAfter", "", "<init>", "(Lcom/openminis/app/quota/QuotaError$Kind;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "getKind", "()Lcom/openminis/app/quota/QuotaError$Kind;", "getDetail", "()Ljava/lang/String;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRetryAfter", "()Ljava/lang/Long;", "Ljava/lang/Long;", "persisted", "Lcom/openminis/app/quota/QuotaError;", MainScreenWatch.KEY_AT, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaFetchError extends Exception {
    public static final int $stable = 0;
    private final String detail;
    private final Integer httpStatus;
    private final QuotaError.Kind kind;
    private final Long retryAfter;

    public /* synthetic */ QuotaFetchError(QuotaError.Kind kind, String str, Integer num, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(kind, str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : l);
    }

    public final QuotaError.Kind getKind() {
        return this.kind;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    public final Long getRetryAfter() {
        return this.retryAfter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuotaFetchError(QuotaError.Kind kind, String detail, Integer httpStatus, Long retryAfter) {
        super(detail);
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.kind = kind;
        this.detail = detail;
        this.httpStatus = httpStatus;
        this.retryAfter = retryAfter;
    }

    public final QuotaError persisted(long at) {
        return new QuotaError(this.kind, this.detail, this.httpStatus, at, this.retryAfter);
    }
}
