package com.openminis.app.config.readable;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/config/readable/ReadableLine;", "", "key", "", "args", "", "Lcom/openminis/app/config/readable/ReadableArg;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getKey", "()Ljava/lang/String;", "getArgs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReadableLine {
    public static final int $stable = 8;
    private final List<ReadableArg> args;
    private final String key;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReadableLine copy$default(ReadableLine readableLine, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = readableLine.key;
        }
        if ((i & 2) != 0) {
            list = readableLine.args;
        }
        return readableLine.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final List<ReadableArg> component2() {
        return this.args;
    }

    public final ReadableLine copy(String key, List<? extends ReadableArg> args) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(args, "args");
        return new ReadableLine(key, args);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadableLine)) {
            return false;
        }
        ReadableLine readableLine = (ReadableLine) other;
        return Intrinsics.areEqual(this.key, readableLine.key) && Intrinsics.areEqual(this.args, readableLine.args);
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.args.hashCode();
    }

    public String toString() {
        return "ReadableLine(key=" + this.key + ", args=" + this.args + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadableLine(String key, List<? extends ReadableArg> args) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(args, "args");
        this.key = key;
        this.args = args;
    }

    public /* synthetic */ ReadableLine(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<ReadableArg> getArgs() {
        return this.args;
    }

    public final String getKey() {
        return this.key;
    }
}
