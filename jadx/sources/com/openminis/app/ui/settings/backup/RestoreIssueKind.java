package com.openminis.app.ui.settings.backup;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RestoreReportIssues.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RestoreIssueKind;", "", "severity", "Lcom/openminis/app/ui/settings/backup/RestoreIssueSeverity;", "<init>", "(Ljava/lang/String;ILcom/openminis/app/ui/settings/backup/RestoreIssueSeverity;)V", "getSeverity", "()Lcom/openminis/app/ui/settings/backup/RestoreIssueSeverity;", "FAILED", "MISSING_FROM_PACKAGE", "UNREADABLE", "SIZE_SKIPPED", "NOT_DOWNLOADED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RestoreIssueKind {
    FAILED(RestoreIssueSeverity.ERROR),
    MISSING_FROM_PACKAGE(RestoreIssueSeverity.ERROR),
    UNREADABLE(RestoreIssueSeverity.ERROR),
    SIZE_SKIPPED(RestoreIssueSeverity.NOTICE),
    NOT_DOWNLOADED(RestoreIssueSeverity.NOTICE);

    private final RestoreIssueSeverity severity;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    RestoreIssueKind(RestoreIssueSeverity severity) {
        this.severity = severity;
    }

    public final RestoreIssueSeverity getSeverity() {
        return this.severity;
    }

    public static EnumEntries<RestoreIssueKind> getEntries() {
        return $ENTRIES;
    }
}
