package com.openminis.app.config.confirm;

import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.readable.ReadableSummary;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingConfigChange.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003Je\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001c¨\u0006,"}, d2 = {"Lcom/openminis/app/config/confirm/PendingConfigChangeItem;", "", "id", "", "displayName", "path", "oldDisplay", "newDisplay", "verb", "risk", "Lcom/openminis/app/config/ConfigRisk;", "readable", "Lcom/openminis/app/config/readable/ReadableSummary;", "isApproved", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/config/ConfigRisk;Lcom/openminis/app/config/readable/ReadableSummary;Z)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getPath", "getOldDisplay", "getNewDisplay", "getVerb", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "getReadable", "()Lcom/openminis/app/config/readable/ReadableSummary;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingConfigChangeItem {
    public static final int $stable = 8;
    private final String displayName;
    private final String id;
    private final boolean isApproved;
    private final String newDisplay;
    private final String oldDisplay;
    private final String path;
    private final ReadableSummary readable;
    private final ConfigRisk risk;
    private final String verb;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOldDisplay() {
        return this.oldDisplay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNewDisplay() {
        return this.newDisplay;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVerb() {
        return this.verb;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ConfigRisk getRisk() {
        return this.risk;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ReadableSummary getReadable() {
        return this.readable;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsApproved() {
        return this.isApproved;
    }

    public final PendingConfigChangeItem copy(String id, String displayName, String path, String oldDisplay, String newDisplay, String verb, ConfigRisk risk, ReadableSummary readable, boolean isApproved) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(oldDisplay, "oldDisplay");
        Intrinsics.checkNotNullParameter(newDisplay, "newDisplay");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(risk, "risk");
        return new PendingConfigChangeItem(id, displayName, path, oldDisplay, newDisplay, verb, risk, readable, isApproved);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingConfigChangeItem)) {
            return false;
        }
        PendingConfigChangeItem pendingConfigChangeItem = (PendingConfigChangeItem) other;
        return Intrinsics.areEqual(this.id, pendingConfigChangeItem.id) && Intrinsics.areEqual(this.displayName, pendingConfigChangeItem.displayName) && Intrinsics.areEqual(this.path, pendingConfigChangeItem.path) && Intrinsics.areEqual(this.oldDisplay, pendingConfigChangeItem.oldDisplay) && Intrinsics.areEqual(this.newDisplay, pendingConfigChangeItem.newDisplay) && Intrinsics.areEqual(this.verb, pendingConfigChangeItem.verb) && this.risk == pendingConfigChangeItem.risk && Intrinsics.areEqual(this.readable, pendingConfigChangeItem.readable) && this.isApproved == pendingConfigChangeItem.isApproved;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.path.hashCode()) * 31) + this.oldDisplay.hashCode()) * 31) + this.newDisplay.hashCode()) * 31) + this.verb.hashCode()) * 31) + this.risk.hashCode()) * 31) + (this.readable == null ? 0 : this.readable.hashCode())) * 31) + Boolean.hashCode(this.isApproved);
    }

    public String toString() {
        return "PendingConfigChangeItem(id=" + this.id + ", displayName=" + this.displayName + ", path=" + this.path + ", oldDisplay=" + this.oldDisplay + ", newDisplay=" + this.newDisplay + ", verb=" + this.verb + ", risk=" + this.risk + ", readable=" + this.readable + ", isApproved=" + this.isApproved + ")";
    }

    public PendingConfigChangeItem(String id, String displayName, String path, String oldDisplay, String newDisplay, String verb, ConfigRisk risk, ReadableSummary readable, boolean isApproved) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(oldDisplay, "oldDisplay");
        Intrinsics.checkNotNullParameter(newDisplay, "newDisplay");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(risk, "risk");
        this.id = id;
        this.displayName = displayName;
        this.path = path;
        this.oldDisplay = oldDisplay;
        this.newDisplay = newDisplay;
        this.verb = verb;
        this.risk = risk;
        this.readable = readable;
        this.isApproved = isApproved;
    }

    public /* synthetic */ PendingConfigChangeItem(String str, String str2, String str3, String str4, String str5, String str6, ConfigRisk configRisk, ReadableSummary readableSummary, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, str4, str5, str6, configRisk, (i & 128) != 0 ? null : readableSummary, (i & 256) != 0 ? true : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getOldDisplay() {
        return this.oldDisplay;
    }

    public final String getNewDisplay() {
        return this.newDisplay;
    }

    public final String getVerb() {
        return this.verb;
    }

    public final ConfigRisk getRisk() {
        return this.risk;
    }

    public final ReadableSummary getReadable() {
        return this.readable;
    }

    public final boolean isApproved() {
        return this.isApproved;
    }
}
