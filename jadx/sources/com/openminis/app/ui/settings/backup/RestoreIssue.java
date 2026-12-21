package com.openminis.app.ui.settings.backup;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RestoreReportIssues.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreIssue;", "", "kind", "Lcom/openminis/app/ui/settings/backup/RestoreIssueKind;", "categoryKey", "", "count", "", "detail", "<init>", "(Lcom/openminis/app/ui/settings/backup/RestoreIssueKind;Ljava/lang/String;ILjava/lang/String;)V", "getKind", "()Lcom/openminis/app/ui/settings/backup/RestoreIssueKind;", "getCategoryKey", "()Ljava/lang/String;", "getCount", "()I", "getDetail", "severity", "Lcom/openminis/app/ui/settings/backup/RestoreIssueSeverity;", "getSeverity", "()Lcom/openminis/app/ui/settings/backup/RestoreIssueSeverity;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RestoreIssue {
    public static final int $stable = 0;
    private final String categoryKey;
    private final int count;
    private final String detail;
    private final RestoreIssueKind kind;

    public static /* synthetic */ RestoreIssue copy$default(RestoreIssue restoreIssue, RestoreIssueKind restoreIssueKind, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            restoreIssueKind = restoreIssue.kind;
        }
        if ((i2 & 2) != 0) {
            str = restoreIssue.categoryKey;
        }
        if ((i2 & 4) != 0) {
            i = restoreIssue.count;
        }
        if ((i2 & 8) != 0) {
            str2 = restoreIssue.detail;
        }
        return restoreIssue.copy(restoreIssueKind, str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RestoreIssueKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryKey() {
        return this.categoryKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final RestoreIssue copy(RestoreIssueKind kind, String categoryKey, int count, String detail) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        return new RestoreIssue(kind, categoryKey, count, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestoreIssue)) {
            return false;
        }
        RestoreIssue restoreIssue = (RestoreIssue) other;
        return this.kind == restoreIssue.kind && Intrinsics.areEqual(this.categoryKey, restoreIssue.categoryKey) && this.count == restoreIssue.count && Intrinsics.areEqual(this.detail, restoreIssue.detail);
    }

    public int hashCode() {
        return (((((this.kind.hashCode() * 31) + this.categoryKey.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + (this.detail == null ? 0 : this.detail.hashCode());
    }

    public String toString() {
        return "RestoreIssue(kind=" + this.kind + ", categoryKey=" + this.categoryKey + ", count=" + this.count + ", detail=" + this.detail + ")";
    }

    public RestoreIssue(RestoreIssueKind kind, String categoryKey, int count, String detail) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.kind = kind;
        this.categoryKey = categoryKey;
        this.count = count;
        this.detail = detail;
    }

    public /* synthetic */ RestoreIssue(RestoreIssueKind restoreIssueKind, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(restoreIssueKind, str, i, (i2 & 8) != 0 ? null : str2);
    }

    public final RestoreIssueKind getKind() {
        return this.kind;
    }

    public final String getCategoryKey() {
        return this.categoryKey;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final RestoreIssueSeverity getSeverity() {
        return this.kind.getSeverity();
    }
}
