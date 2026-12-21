package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.BackupImporter;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RestoreReportIssues.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"restoreIssues", "", "Lcom/openminis/app/ui/settings/backup/RestoreIssue;", "report", "Lcom/openminis/app/backup/BackupImporter$Report;", "restoreCredentialsNotice", "Lcom/openminis/app/ui/settings/backup/RestoreCredentialsNotice;", Routes.PROVIDER_LIST, "Lcom/openminis/app/backup/BackupImporter$CategoryReport;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RestoreReportIssuesKt {
    public static final List<RestoreIssue> restoreIssues(BackupImporter.Report report) {
        Intrinsics.checkNotNullParameter(report, "report");
        List $this$restoreIssues_u24lambda_u241 = CollectionsKt.createListBuilder();
        for (BackupImporter.CategoryReport c : report.getCategories()) {
            String it = c.getFailed();
            if (it != null) {
                $this$restoreIssues_u24lambda_u241.add(new RestoreIssue(RestoreIssueKind.FAILED, c.getCategory(), 1, it));
            }
            if (c.getMissingBlobs() > 0) {
                $this$restoreIssues_u24lambda_u241.add(new RestoreIssue(RestoreIssueKind.MISSING_FROM_PACKAGE, c.getCategory(), c.getMissingBlobs(), null, 8, null));
            }
            if (c.getUnreadable() > 0) {
                $this$restoreIssues_u24lambda_u241.add(new RestoreIssue(RestoreIssueKind.UNREADABLE, c.getCategory(), c.getUnreadable(), null, 8, null));
            }
            if (c.getSizeSkippedInPackage() > 0) {
                $this$restoreIssues_u24lambda_u241.add(new RestoreIssue(RestoreIssueKind.SIZE_SKIPPED, c.getCategory(), c.getSizeSkippedInPackage(), null, 8, null));
            }
            if (c.getNotDownloadedInPackage() > 0) {
                $this$restoreIssues_u24lambda_u241.add(new RestoreIssue(RestoreIssueKind.NOT_DOWNLOADED, c.getCategory(), c.getNotDownloadedInPackage(), null, 8, null));
            }
        }
        return CollectionsKt.build($this$restoreIssues_u24lambda_u241);
    }

    public static final RestoreCredentialsNotice restoreCredentialsNotice(BackupImporter.CategoryReport providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        if (providers.getCredentialsRestored() > 0) {
            return RestoreCredentialsNotice.RESTORED;
        }
        if (providers.getCredentialsKept() > 0) {
            return RestoreCredentialsNotice.KEPT;
        }
        if (providers.getImported() + providers.getUpdated() > 0) {
            return RestoreCredentialsNotice.NONE_IN_PACKAGE;
        }
        return null;
    }
}
