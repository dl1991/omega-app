package com.mibot.cap.sandbox;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attachments.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J5\u0010\u000f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/sandbox/ImportResult;", "", "added", "", "Lkotlin/Pair;", "", "", "rejected", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAdded", "()Ljava/util/List;", "getRejected", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImportResult {
    public static final int $stable = 8;
    private final List<Pair<String, Long>> added;
    private final List<String> rejected;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportResult copy$default(ImportResult importResult, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = importResult.added;
        }
        if ((i & 2) != 0) {
            list2 = importResult.rejected;
        }
        return importResult.copy(list, list2);
    }

    public final List<Pair<String, Long>> component1() {
        return this.added;
    }

    public final List<String> component2() {
        return this.rejected;
    }

    public final ImportResult copy(List<Pair<String, Long>> added, List<String> rejected) {
        Intrinsics.checkNotNullParameter(added, "added");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        return new ImportResult(added, rejected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImportResult)) {
            return false;
        }
        ImportResult importResult = (ImportResult) other;
        return Intrinsics.areEqual(this.added, importResult.added) && Intrinsics.areEqual(this.rejected, importResult.rejected);
    }

    public int hashCode() {
        return (this.added.hashCode() * 31) + this.rejected.hashCode();
    }

    public String toString() {
        return "ImportResult(added=" + this.added + ", rejected=" + this.rejected + ")";
    }

    public ImportResult(List<Pair<String, Long>> added, List<String> rejected) {
        Intrinsics.checkNotNullParameter(added, "added");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        this.added = added;
        this.rejected = rejected;
    }

    public final List<Pair<String, Long>> getAdded() {
        return this.added;
    }

    public final List<String> getRejected() {
        return this.rejected;
    }
}
