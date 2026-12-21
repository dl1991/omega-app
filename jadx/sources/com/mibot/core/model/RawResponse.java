package com.mibot.core.model;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpSupport.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0011\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÂ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/model/RawResponse;", "", NotificationCompat.CATEGORY_STATUS, "", "retryAfter", "", ChatSearchUnits.BODY, "onPacket", "Lkotlin/Function1;", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getStatus", "()I", "getRetryAfter", "()Ljava/lang/String;", "getBody", "replay", "events", "", "accept", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RawResponse {
    private final String body;
    private final Function1<String, Unit> onPacket;
    private final String retryAfter;
    private final int status;

    private final Function1<String, Unit> component4() {
        return this.onPacket;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RawResponse copy$default(RawResponse rawResponse, int i, String str, String str2, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rawResponse.status;
        }
        if ((i2 & 2) != 0) {
            str = rawResponse.retryAfter;
        }
        if ((i2 & 4) != 0) {
            str2 = rawResponse.body;
        }
        if ((i2 & 8) != 0) {
            function1 = rawResponse.onPacket;
        }
        return rawResponse.copy(i, str, str2, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRetryAfter() {
        return this.retryAfter;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final RawResponse copy(int status, String retryAfter, String body, Function1<? super String, Unit> onPacket) {
        Intrinsics.checkNotNullParameter(body, "body");
        return new RawResponse(status, retryAfter, body, onPacket);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawResponse)) {
            return false;
        }
        RawResponse rawResponse = (RawResponse) other;
        return this.status == rawResponse.status && Intrinsics.areEqual(this.retryAfter, rawResponse.retryAfter) && Intrinsics.areEqual(this.body, rawResponse.body) && Intrinsics.areEqual(this.onPacket, rawResponse.onPacket);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.status) * 31) + (this.retryAfter == null ? 0 : this.retryAfter.hashCode())) * 31) + this.body.hashCode()) * 31) + (this.onPacket != null ? this.onPacket.hashCode() : 0);
    }

    public String toString() {
        return "RawResponse(status=" + this.status + ", retryAfter=" + this.retryAfter + ", body=" + this.body + ", onPacket=" + this.onPacket + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawResponse(int status, String retryAfter, String body, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.status = status;
        this.retryAfter = retryAfter;
        this.body = body;
        this.onPacket = function1;
    }

    public /* synthetic */ RawResponse(int i, String str, String str2, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? null : function1);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getRetryAfter() {
        return this.retryAfter;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void replay(List<String> events, Function1<? super String, Unit> accept) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(accept, "accept");
        for (String event : events) {
            Function1<String, Unit> function1 = this.onPacket;
            if (function1 != null) {
                function1.invoke(event);
            }
            accept.invoke(event);
        }
    }
}
