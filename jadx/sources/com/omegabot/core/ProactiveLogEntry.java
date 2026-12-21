package com.omegabot.core;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/omegabot/core/ProactiveLogEntry;", "", MainScreenWatch.KEY_AT, "", "kind", "", "text", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getAt", "()J", "getKind", "()Ljava/lang/String;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProactiveLogEntry {
    public static final int $stable = 0;
    private final long at;
    private final String kind;
    private final String text;

    public static /* synthetic */ ProactiveLogEntry copy$default(ProactiveLogEntry proactiveLogEntry, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = proactiveLogEntry.at;
        }
        if ((i & 2) != 0) {
            str = proactiveLogEntry.kind;
        }
        if ((i & 4) != 0) {
            str2 = proactiveLogEntry.text;
        }
        return proactiveLogEntry.copy(j, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final ProactiveLogEntry copy(long at, String kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ProactiveLogEntry(at, kind, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProactiveLogEntry)) {
            return false;
        }
        ProactiveLogEntry proactiveLogEntry = (ProactiveLogEntry) other;
        return this.at == proactiveLogEntry.at && Intrinsics.areEqual(this.kind, proactiveLogEntry.kind) && Intrinsics.areEqual(this.text, proactiveLogEntry.text);
    }

    public int hashCode() {
        return (((Long.hashCode(this.at) * 31) + this.kind.hashCode()) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "ProactiveLogEntry(at=" + this.at + ", kind=" + this.kind + ", text=" + this.text + ")";
    }

    public ProactiveLogEntry(long at, String kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        this.at = at;
        this.kind = kind;
        this.text = text;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getText() {
        return this.text;
    }
}
