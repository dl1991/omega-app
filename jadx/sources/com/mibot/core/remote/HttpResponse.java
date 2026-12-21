package com.mibot.core.remote;

import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HttpServer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/remote/HttpResponse;", "", NotificationCompat.CATEGORY_STATUS, "", ChatSearchUnits.BODY, "", "headers", "", "", "<init>", "(I[BLjava/util/Map;)V", "getStatus", "()I", "getBody", "()[B", "getHeaders", "()Ljava/util/Map;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] body;
    private final Map<String, String> headers;
    private final int status;

    /* JADX INFO: compiled from: HttpServer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bJ$\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b¨\u0006\r"}, d2 = {"Lcom/mibot/core/remote/HttpResponse$Companion;", "", "<init>", "()V", "json", "Lcom/mibot/core/remote/HttpResponse;", NotificationCompat.CATEGORY_STATUS, "", "text", "", "extra", "", "empty", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpResponse json$default(Companion companion, int i, String str, Map map, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.json(i, str, map);
        }

        public final HttpResponse json(int status, String text, Map<String, String> extra) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(extra, "extra");
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new HttpResponse(status, bytes, MapsKt.plus(MapsKt.mapOf(TuplesKt.to(HttpHeaders.CONTENT_TYPE, "application/json")), extra));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpResponse empty$default(Companion companion, int i, Map map, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.empty(i, map);
        }

        public final HttpResponse empty(int status, Map<String, String> extra) {
            Intrinsics.checkNotNullParameter(extra, "extra");
            return new HttpResponse(status, new byte[0], extra);
        }
    }

    public HttpResponse(int status, byte[] body, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.status = status;
        this.body = body;
        this.headers = headers;
    }

    public /* synthetic */ HttpResponse(int i, byte[] bArr, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? new byte[0] : bArr, (i2 & 4) != 0 ? MapsKt.emptyMap() : map);
    }

    public final byte[] getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int getStatus() {
        return this.status;
    }
}
