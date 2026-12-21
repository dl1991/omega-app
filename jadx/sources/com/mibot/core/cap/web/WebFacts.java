package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.ScreenFacts;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebBarrier.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J@\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/mibot/core/cap/web/WebFacts;", "", "base", "Lcom/mibot/core/uistate/ScreenFacts;", "httpStatus", "", "frameUrls", "", "", "host", "<init>", "(Lcom/mibot/core/uistate/ScreenFacts;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;)V", "getBase", "()Lcom/mibot/core/uistate/ScreenFacts;", "getHttpStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFrameUrls", "()Ljava/util/List;", "getHost", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Lcom/mibot/core/uistate/ScreenFacts;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;)Lcom/mibot/core/cap/web/WebFacts;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebFacts {
    private final ScreenFacts base;
    private final List<String> frameUrls;
    private final String host;
    private final Integer httpStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebFacts copy$default(WebFacts webFacts, ScreenFacts screenFacts, Integer num, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            screenFacts = webFacts.base;
        }
        if ((i & 2) != 0) {
            num = webFacts.httpStatus;
        }
        if ((i & 4) != 0) {
            list = webFacts.frameUrls;
        }
        if ((i & 8) != 0) {
            str = webFacts.host;
        }
        return webFacts.copy(screenFacts, num, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScreenFacts getBase() {
        return this.base;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    public final List<String> component3() {
        return this.frameUrls;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    public final WebFacts copy(ScreenFacts base, Integer httpStatus, List<String> frameUrls, String host) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(frameUrls, "frameUrls");
        return new WebFacts(base, httpStatus, frameUrls, host);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebFacts)) {
            return false;
        }
        WebFacts webFacts = (WebFacts) other;
        return Intrinsics.areEqual(this.base, webFacts.base) && Intrinsics.areEqual(this.httpStatus, webFacts.httpStatus) && Intrinsics.areEqual(this.frameUrls, webFacts.frameUrls) && Intrinsics.areEqual(this.host, webFacts.host);
    }

    public int hashCode() {
        return (((((this.base.hashCode() * 31) + (this.httpStatus == null ? 0 : this.httpStatus.hashCode())) * 31) + this.frameUrls.hashCode()) * 31) + (this.host != null ? this.host.hashCode() : 0);
    }

    public String toString() {
        return "WebFacts(base=" + this.base + ", httpStatus=" + this.httpStatus + ", frameUrls=" + this.frameUrls + ", host=" + this.host + ")";
    }

    public WebFacts(ScreenFacts base, Integer httpStatus, List<String> frameUrls, String host) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(frameUrls, "frameUrls");
        this.base = base;
        this.httpStatus = httpStatus;
        this.frameUrls = frameUrls;
        this.host = host;
    }

    public final ScreenFacts getBase() {
        return this.base;
    }

    public final List<String> getFrameUrls() {
        return this.frameUrls;
    }

    public final String getHost() {
        return this.host;
    }

    public final Integer getHttpStatus() {
        return this.httpStatus;
    }
}
