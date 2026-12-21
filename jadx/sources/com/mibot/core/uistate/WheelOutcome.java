package com.mibot.core.uistate;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelOutcome.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006$"}, d2 = {"Lcom/mibot/core/uistate/WheelOutcome;", "", "reached", "", "value", "", MainScreenWatch.KEY_FROM, "attempts", "", "method", "error", "hint", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReached", "()Z", "getValue", "()Ljava/lang/String;", "getFrom", "getAttempts", "()I", "getMethod", "getError", "getHint", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WheelOutcome {
    private final int attempts;
    private final String error;
    private final String from;
    private final String hint;
    private final String method;
    private final boolean reached;
    private final String value;

    public static /* synthetic */ WheelOutcome copy$default(WheelOutcome wheelOutcome, boolean z, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = wheelOutcome.reached;
        }
        if ((i2 & 2) != 0) {
            str = wheelOutcome.value;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = wheelOutcome.from;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            i = wheelOutcome.attempts;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str3 = wheelOutcome.method;
        }
        String str8 = str3;
        if ((i2 & 32) != 0) {
            str4 = wheelOutcome.error;
        }
        String str9 = str4;
        if ((i2 & 64) != 0) {
            str5 = wheelOutcome.hint;
        }
        return wheelOutcome.copy(z, str6, str7, i3, str8, str9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getReached() {
        return this.reached;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAttempts() {
        return this.attempts;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    public final WheelOutcome copy(boolean reached, String value, String from, int attempts, String method, String error, String hint) {
        Intrinsics.checkNotNullParameter(method, "method");
        return new WheelOutcome(reached, value, from, attempts, method, error, hint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WheelOutcome)) {
            return false;
        }
        WheelOutcome wheelOutcome = (WheelOutcome) other;
        return this.reached == wheelOutcome.reached && Intrinsics.areEqual(this.value, wheelOutcome.value) && Intrinsics.areEqual(this.from, wheelOutcome.from) && this.attempts == wheelOutcome.attempts && Intrinsics.areEqual(this.method, wheelOutcome.method) && Intrinsics.areEqual(this.error, wheelOutcome.error) && Intrinsics.areEqual(this.hint, wheelOutcome.hint);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.reached) * 31) + (this.value == null ? 0 : this.value.hashCode())) * 31) + (this.from == null ? 0 : this.from.hashCode())) * 31) + Integer.hashCode(this.attempts)) * 31) + this.method.hashCode()) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.hint != null ? this.hint.hashCode() : 0);
    }

    public String toString() {
        return "WheelOutcome(reached=" + this.reached + ", value=" + this.value + ", from=" + this.from + ", attempts=" + this.attempts + ", method=" + this.method + ", error=" + this.error + ", hint=" + this.hint + ")";
    }

    public WheelOutcome(boolean reached, String value, String from, int attempts, String method, String error, String hint) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.reached = reached;
        this.value = value;
        this.from = from;
        this.attempts = attempts;
        this.method = method;
        this.error = error;
        this.hint = hint;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WheelOutcome(boolean z, String str, String str2, int i, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        if ((i2 & 32) == 0) {
            str6 = str4;
        } else {
            str6 = null;
        }
        if ((i2 & 64) == 0) {
            str7 = str5;
        } else {
            str7 = null;
        }
        this(z, str, str2, i, str3, str6, str7);
    }

    public final boolean getReached() {
        return this.reached;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getFrom() {
        return this.from;
    }

    public final int getAttempts() {
        return this.attempts;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getError() {
        return this.error;
    }

    public final String getHint() {
        return this.hint;
    }
}
