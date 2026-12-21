package com.omegabot.core;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/omegabot/core/Signal;", "", "kind", "", "text", "high", "", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZJ)V", "getKind", "()Ljava/lang/String;", "getText", "getHigh", "()Z", "getAt", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Signal {
    public static final int $stable = 0;
    private final long at;
    private final boolean high;
    private final String kind;
    private final String text;

    public static /* synthetic */ Signal copy$default(Signal signal, String str, String str2, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signal.kind;
        }
        if ((i & 2) != 0) {
            str2 = signal.text;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            z = signal.high;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            j = signal.at;
        }
        return signal.copy(str, str3, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHigh() {
        return this.high;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    public final Signal copy(String kind, String text, boolean high, long at) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Signal(kind, text, high, at);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Signal)) {
            return false;
        }
        Signal signal = (Signal) other;
        return Intrinsics.areEqual(this.kind, signal.kind) && Intrinsics.areEqual(this.text, signal.text) && this.high == signal.high && this.at == signal.at;
    }

    public int hashCode() {
        return (((((this.kind.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.high)) * 31) + Long.hashCode(this.at);
    }

    public String toString() {
        return "Signal(kind=" + this.kind + ", text=" + this.text + ", high=" + this.high + ", at=" + this.at + ")";
    }

    public Signal(String kind, String text, boolean high, long at) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        this.kind = kind;
        this.text = text;
        this.high = high;
        this.at = at;
    }

    public /* synthetic */ Signal(String str, String str2, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? System.currentTimeMillis() : j);
    }

    public final long getAt() {
        return this.at;
    }

    public final boolean getHigh() {
        return this.high;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getText() {
        return this.text;
    }
}
