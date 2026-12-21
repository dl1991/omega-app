package com.openminis.app.mibot.plugins;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginManifests.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003Jm\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006-"}, d2 = {"Lcom/openminis/app/mibot/plugins/ManifestFacts;", "", "pushedAt", "", "hasPackageJson", "", "hasRequirements", "dshHost", "hostDetail", "", "desktop", "", "checkedAt", "skillOnly", "blocked", "<init>", "(JZZZLjava/lang/String;Ljava/util/List;JZLjava/lang/String;)V", "getPushedAt", "()J", "getHasPackageJson", "()Z", "getHasRequirements", "getDshHost", "getHostDetail", "()Ljava/lang/String;", "getDesktop", "()Ljava/util/List;", "getCheckedAt", "getSkillOnly", "getBlocked", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ManifestFacts {
    public static final int $stable = 8;
    private final String blocked;
    private final long checkedAt;
    private final List<String> desktop;
    private final boolean dshHost;
    private final boolean hasPackageJson;
    private final boolean hasRequirements;
    private final String hostDetail;
    private final long pushedAt;
    private final boolean skillOnly;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPushedAt() {
        return this.pushedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasPackageJson() {
        return this.hasPackageJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasRequirements() {
        return this.hasRequirements;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDshHost() {
        return this.dshHost;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHostDetail() {
        return this.hostDetail;
    }

    public final List<String> component6() {
        return this.desktop;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getCheckedAt() {
        return this.checkedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSkillOnly() {
        return this.skillOnly;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBlocked() {
        return this.blocked;
    }

    public final ManifestFacts copy(long pushedAt, boolean hasPackageJson, boolean hasRequirements, boolean dshHost, String hostDetail, List<String> desktop, long checkedAt, boolean skillOnly, String blocked) {
        Intrinsics.checkNotNullParameter(desktop, "desktop");
        return new ManifestFacts(pushedAt, hasPackageJson, hasRequirements, dshHost, hostDetail, desktop, checkedAt, skillOnly, blocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestFacts)) {
            return false;
        }
        ManifestFacts manifestFacts = (ManifestFacts) other;
        return this.pushedAt == manifestFacts.pushedAt && this.hasPackageJson == manifestFacts.hasPackageJson && this.hasRequirements == manifestFacts.hasRequirements && this.dshHost == manifestFacts.dshHost && Intrinsics.areEqual(this.hostDetail, manifestFacts.hostDetail) && Intrinsics.areEqual(this.desktop, manifestFacts.desktop) && this.checkedAt == manifestFacts.checkedAt && this.skillOnly == manifestFacts.skillOnly && Intrinsics.areEqual(this.blocked, manifestFacts.blocked);
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.pushedAt) * 31) + Boolean.hashCode(this.hasPackageJson)) * 31) + Boolean.hashCode(this.hasRequirements)) * 31) + Boolean.hashCode(this.dshHost)) * 31) + (this.hostDetail == null ? 0 : this.hostDetail.hashCode())) * 31) + this.desktop.hashCode()) * 31) + Long.hashCode(this.checkedAt)) * 31) + Boolean.hashCode(this.skillOnly)) * 31) + (this.blocked != null ? this.blocked.hashCode() : 0);
    }

    public String toString() {
        return "ManifestFacts(pushedAt=" + this.pushedAt + ", hasPackageJson=" + this.hasPackageJson + ", hasRequirements=" + this.hasRequirements + ", dshHost=" + this.dshHost + ", hostDetail=" + this.hostDetail + ", desktop=" + this.desktop + ", checkedAt=" + this.checkedAt + ", skillOnly=" + this.skillOnly + ", blocked=" + this.blocked + ")";
    }

    public ManifestFacts(long pushedAt, boolean hasPackageJson, boolean hasRequirements, boolean dshHost, String hostDetail, List<String> desktop, long checkedAt, boolean skillOnly, String blocked) {
        Intrinsics.checkNotNullParameter(desktop, "desktop");
        this.pushedAt = pushedAt;
        this.hasPackageJson = hasPackageJson;
        this.hasRequirements = hasRequirements;
        this.dshHost = dshHost;
        this.hostDetail = hostDetail;
        this.desktop = desktop;
        this.checkedAt = checkedAt;
        this.skillOnly = skillOnly;
        this.blocked = blocked;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ManifestFacts(long j, boolean z, boolean z2, boolean z3, String str, List list, long j2, boolean z4, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z5;
        String str3;
        if ((i & 128) == 0) {
            z5 = z4;
        } else {
            z5 = false;
        }
        if ((i & 256) == 0) {
            str3 = str2;
        } else {
            str3 = null;
        }
        this(j, z, z2, z3, str, list, j2, z5, str3);
    }

    public final long getPushedAt() {
        return this.pushedAt;
    }

    public final boolean getHasPackageJson() {
        return this.hasPackageJson;
    }

    public final boolean getHasRequirements() {
        return this.hasRequirements;
    }

    public final boolean getDshHost() {
        return this.dshHost;
    }

    public final String getHostDetail() {
        return this.hostDetail;
    }

    public final List<String> getDesktop() {
        return this.desktop;
    }

    public final long getCheckedAt() {
        return this.checkedAt;
    }

    public final boolean getSkillOnly() {
        return this.skillOnly;
    }

    public final String getBlocked() {
        return this.blocked;
    }
}
