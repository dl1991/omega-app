package com.mibot.core.userscreen;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011¨\u0006+"}, d2 = {"Lcom/mibot/core/userscreen/UserScreen;", "", "id", "", "takenAt", "", "packageName", "appLabel", "blocked", "", "lines", "", "Lcom/mibot/core/userscreen/ScreenLine;", "fromOcr", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V", "getId", "()Ljava/lang/String;", "getTakenAt", "()J", "getPackageName", "getAppLabel", "getBlocked", "()Z", "getLines", "()Ljava/util/List;", "getFromOcr", KnowledgeIndex.APP, "getApp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserScreen {
    public static final String UNKNOWN_APP = "某个 App";
    private final String appLabel;
    private final boolean blocked;
    private final boolean fromOcr;
    private final String id;
    private final List<ScreenLine> lines;
    private final String packageName;
    private final long takenAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTakenAt() {
        return this.takenAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppLabel() {
        return this.appLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBlocked() {
        return this.blocked;
    }

    public final List<ScreenLine> component6() {
        return this.lines;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getFromOcr() {
        return this.fromOcr;
    }

    public final UserScreen copy(String id, long takenAt, String packageName, String appLabel, boolean blocked, List<ScreenLine> lines, boolean fromOcr) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(lines, "lines");
        return new UserScreen(id, takenAt, packageName, appLabel, blocked, lines, fromOcr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserScreen)) {
            return false;
        }
        UserScreen userScreen = (UserScreen) other;
        return Intrinsics.areEqual(this.id, userScreen.id) && this.takenAt == userScreen.takenAt && Intrinsics.areEqual(this.packageName, userScreen.packageName) && Intrinsics.areEqual(this.appLabel, userScreen.appLabel) && this.blocked == userScreen.blocked && Intrinsics.areEqual(this.lines, userScreen.lines) && this.fromOcr == userScreen.fromOcr;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + Long.hashCode(this.takenAt)) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + (this.appLabel != null ? this.appLabel.hashCode() : 0)) * 31) + Boolean.hashCode(this.blocked)) * 31) + this.lines.hashCode()) * 31) + Boolean.hashCode(this.fromOcr);
    }

    public String toString() {
        return "UserScreen(id=" + this.id + ", takenAt=" + this.takenAt + ", packageName=" + this.packageName + ", appLabel=" + this.appLabel + ", blocked=" + this.blocked + ", lines=" + this.lines + ", fromOcr=" + this.fromOcr + ")";
    }

    public UserScreen(String id, long takenAt, String packageName, String appLabel, boolean blocked, List<ScreenLine> lines, boolean fromOcr) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.id = id;
        this.takenAt = takenAt;
        this.packageName = packageName;
        this.appLabel = appLabel;
        this.blocked = blocked;
        this.lines = lines;
        this.fromOcr = fromOcr;
    }

    public /* synthetic */ UserScreen(String str, long j, String str2, String str3, boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? false : z2);
    }

    public final String getId() {
        return this.id;
    }

    public final long getTakenAt() {
        return this.takenAt;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getAppLabel() {
        return this.appLabel;
    }

    public final boolean getBlocked() {
        return this.blocked;
    }

    public final List<ScreenLine> getLines() {
        return this.lines;
    }

    public final boolean getFromOcr() {
        return this.fromOcr;
    }

    public final String getApp() {
        String p0 = this.appLabel;
        if (p0 != null) {
            if (StringsKt.isBlank(p0)) {
                p0 = null;
            }
            if (p0 != null) {
                return p0;
            }
        }
        String str = this.packageName;
        return str == null ? UNKNOWN_APP : str;
    }
}
