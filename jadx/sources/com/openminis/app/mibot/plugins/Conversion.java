package com.openminis.app.mibot.plugins;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/openminis/app/mibot/plugins/Conversion;", "", "state", "Lcom/openminis/app/mibot/plugins/ConvState;", "missing", "", "", HelperHandoff.KEY_REASON, "log", MainScreenWatch.KEY_AT, "", "<init>", "(Lcom/openminis/app/mibot/plugins/ConvState;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V", "getState", "()Lcom/openminis/app/mibot/plugins/ConvState;", "getMissing", "()Ljava/util/List;", "getReason", "()Ljava/lang/String;", "getLog", "getAt", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Conversion {
    public static final int $stable = 8;
    private final long at;
    private final String log;
    private final List<String> missing;
    private final String reason;
    private final ConvState state;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Conversion copy$default(Conversion conversion, ConvState convState, List list, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            convState = conversion.state;
        }
        if ((i & 2) != 0) {
            list = conversion.missing;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            str = conversion.reason;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = conversion.log;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            j = conversion.at;
        }
        return conversion.copy(convState, list2, str3, str4, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConvState getState() {
        return this.state;
    }

    public final List<String> component2() {
        return this.missing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLog() {
        return this.log;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    public final Conversion copy(ConvState state, List<String> missing, String reason, String log, long at) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(log, "log");
        return new Conversion(state, missing, reason, log, at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conversion)) {
            return false;
        }
        Conversion conversion = (Conversion) other;
        return this.state == conversion.state && Intrinsics.areEqual(this.missing, conversion.missing) && Intrinsics.areEqual(this.reason, conversion.reason) && Intrinsics.areEqual(this.log, conversion.log) && this.at == conversion.at;
    }

    public int hashCode() {
        return (((((((this.state.hashCode() * 31) + this.missing.hashCode()) * 31) + (this.reason == null ? 0 : this.reason.hashCode())) * 31) + this.log.hashCode()) * 31) + Long.hashCode(this.at);
    }

    public String toString() {
        return "Conversion(state=" + this.state + ", missing=" + this.missing + ", reason=" + this.reason + ", log=" + this.log + ", at=" + this.at + ")";
    }

    public Conversion(ConvState state, List<String> missing, String reason, String log, long at) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(log, "log");
        this.state = state;
        this.missing = missing;
        this.reason = reason;
        this.log = log;
        this.at = at;
    }

    public final ConvState getState() {
        return this.state;
    }

    public final List<String> getMissing() {
        return this.missing;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getLog() {
        return this.log;
    }

    public final long getAt() {
        return this.at;
    }
}
