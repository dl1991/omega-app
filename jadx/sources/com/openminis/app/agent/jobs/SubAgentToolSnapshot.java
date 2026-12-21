package com.openminis.app.agent.jobs;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.ShellService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubAgentTermination.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentToolSnapshot;", "", HintConstants.AUTOFILL_HINT_NAME, "", NotificationCompat.CATEGORY_STATUS, ShellService.KEY_COPY_SUMMARY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getStatus", "getSummary", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubAgentToolSnapshot {
    public static final int $stable = 0;
    private final String name;
    private final String status;
    private final String summary;

    public static /* synthetic */ SubAgentToolSnapshot copy$default(SubAgentToolSnapshot subAgentToolSnapshot, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subAgentToolSnapshot.name;
        }
        if ((i & 2) != 0) {
            str2 = subAgentToolSnapshot.status;
        }
        if ((i & 4) != 0) {
            str3 = subAgentToolSnapshot.summary;
        }
        return subAgentToolSnapshot.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    public final SubAgentToolSnapshot copy(String name, String status, String summary) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new SubAgentToolSnapshot(name, status, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentToolSnapshot)) {
            return false;
        }
        SubAgentToolSnapshot subAgentToolSnapshot = (SubAgentToolSnapshot) other;
        return Intrinsics.areEqual(this.name, subAgentToolSnapshot.name) && Intrinsics.areEqual(this.status, subAgentToolSnapshot.status) && Intrinsics.areEqual(this.summary, subAgentToolSnapshot.summary);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.status.hashCode()) * 31) + this.summary.hashCode();
    }

    public String toString() {
        return "SubAgentToolSnapshot(name=" + this.name + ", status=" + this.status + ", summary=" + this.summary + ")";
    }

    public SubAgentToolSnapshot(String name, String status, String summary) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.name = name;
        this.status = status;
        this.summary = summary;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSummary() {
        return this.summary;
    }
}
