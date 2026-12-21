package com.mibot.core.workspace;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FdSys.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006 "}, d2 = {"Lcom/mibot/core/workspace/FdStat;", "", "kind", "Lcom/mibot/core/workspace/FdStat$Kind;", "nlink", "", "size", "dev", "ino", "<init>", "(Lcom/mibot/core/workspace/FdStat$Kind;JJJJ)V", "getKind", "()Lcom/mibot/core/workspace/FdStat$Kind;", "getNlink", "()J", "getSize", "getDev", "getIno", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Kind", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FdStat {
    private final long dev;
    private final long ino;
    private final Kind kind;
    private final long nlink;
    private final long size;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getNlink() {
        return this.nlink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDev() {
        return this.dev;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getIno() {
        return this.ino;
    }

    public final FdStat copy(Kind kind, long nlink, long size, long dev2, long ino) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new FdStat(kind, nlink, size, dev2, ino);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FdStat)) {
            return false;
        }
        FdStat fdStat = (FdStat) other;
        return this.kind == fdStat.kind && this.nlink == fdStat.nlink && this.size == fdStat.size && this.dev == fdStat.dev && this.ino == fdStat.ino;
    }

    public int hashCode() {
        return (((((((this.kind.hashCode() * 31) + Long.hashCode(this.nlink)) * 31) + Long.hashCode(this.size)) * 31) + Long.hashCode(this.dev)) * 31) + Long.hashCode(this.ino);
    }

    public String toString() {
        return "FdStat(kind=" + this.kind + ", nlink=" + this.nlink + ", size=" + this.size + ", dev=" + this.dev + ", ino=" + this.ino + ")";
    }

    /* JADX INFO: compiled from: FdSys.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/workspace/FdStat$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "FILE", "DIR", "LINK", "OTHER", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        FILE,
        DIR,
        LINK,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public FdStat(Kind kind, long nlink, long size, long dev2, long ino) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.nlink = nlink;
        this.size = size;
        this.dev = dev2;
        this.ino = ino;
    }

    public final long getDev() {
        return this.dev;
    }

    public final long getIno() {
        return this.ino;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final long getNlink() {
        return this.nlink;
    }

    public final long getSize() {
        return this.size;
    }
}
