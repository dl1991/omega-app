package com.mibot.cap.sandbox;

import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxUsage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxUsage;", "", "runtime", "", Routes.SKILLS, "workspaces", "", "Lcom/mibot/cap/sandbox/WorkspaceUsage;", "<init>", "(JJLjava/util/List;)V", "getRuntime", "()J", "getSkills", "getWorkspaces", "()Ljava/util/List;", "workspacesTotal", "getWorkspacesTotal", "total", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SandboxUsage {
    public static final int $stable = 8;
    private final long runtime;
    private final long skills;
    private final List<WorkspaceUsage> workspaces;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SandboxUsage copy$default(SandboxUsage sandboxUsage, long j, long j2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sandboxUsage.runtime;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = sandboxUsage.skills;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            list = sandboxUsage.workspaces;
        }
        return sandboxUsage.copy(j3, j4, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRuntime() {
        return this.runtime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSkills() {
        return this.skills;
    }

    public final List<WorkspaceUsage> component3() {
        return this.workspaces;
    }

    public final SandboxUsage copy(long runtime, long skills, List<WorkspaceUsage> workspaces) {
        Intrinsics.checkNotNullParameter(workspaces, "workspaces");
        return new SandboxUsage(runtime, skills, workspaces);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SandboxUsage)) {
            return false;
        }
        SandboxUsage sandboxUsage = (SandboxUsage) other;
        return this.runtime == sandboxUsage.runtime && this.skills == sandboxUsage.skills && Intrinsics.areEqual(this.workspaces, sandboxUsage.workspaces);
    }

    public int hashCode() {
        return (((Long.hashCode(this.runtime) * 31) + Long.hashCode(this.skills)) * 31) + this.workspaces.hashCode();
    }

    public String toString() {
        return "SandboxUsage(runtime=" + this.runtime + ", skills=" + this.skills + ", workspaces=" + this.workspaces + ")";
    }

    public SandboxUsage(long runtime, long skills, List<WorkspaceUsage> workspaces) {
        Intrinsics.checkNotNullParameter(workspaces, "workspaces");
        this.runtime = runtime;
        this.skills = skills;
        this.workspaces = workspaces;
    }

    public final long getRuntime() {
        return this.runtime;
    }

    public final long getSkills() {
        return this.skills;
    }

    public final List<WorkspaceUsage> getWorkspaces() {
        return this.workspaces;
    }

    public final long getWorkspacesTotal() {
        long bytes = 0;
        for (WorkspaceUsage it : this.workspaces) {
            bytes += it.getBytes();
        }
        return bytes;
    }

    public final long getTotal() {
        return this.runtime + this.skills + getWorkspacesTotal();
    }
}
