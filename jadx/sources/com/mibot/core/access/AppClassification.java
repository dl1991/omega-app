package com.mibot.core.access;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.db.FolderEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppAccess.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/access/AppClassification;", "", "category", "Lcom/mibot/core/access/AppCategory;", HelperHandoff.KEY_REASON, "", FolderEntity.ORIGIN_MANUAL, "", "<init>", "(Lcom/mibot/core/access/AppCategory;Ljava/lang/String;Z)V", "getCategory", "()Lcom/mibot/core/access/AppCategory;", "getReason", "()Ljava/lang/String;", "getManual", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppClassification {
    private final AppCategory category;
    private final boolean manual;
    private final String reason;

    public static /* synthetic */ AppClassification copy$default(AppClassification appClassification, AppCategory appCategory, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            appCategory = appClassification.category;
        }
        if ((i & 2) != 0) {
            str = appClassification.reason;
        }
        if ((i & 4) != 0) {
            z = appClassification.manual;
        }
        return appClassification.copy(appCategory, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getManual() {
        return this.manual;
    }

    public final AppClassification copy(AppCategory category, String reason, boolean manual) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new AppClassification(category, reason, manual);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppClassification)) {
            return false;
        }
        AppClassification appClassification = (AppClassification) other;
        return this.category == appClassification.category && Intrinsics.areEqual(this.reason, appClassification.reason) && this.manual == appClassification.manual;
    }

    public int hashCode() {
        return (((this.category.hashCode() * 31) + this.reason.hashCode()) * 31) + Boolean.hashCode(this.manual);
    }

    public String toString() {
        return "AppClassification(category=" + this.category + ", reason=" + this.reason + ", manual=" + this.manual + ")";
    }

    public AppClassification(AppCategory category, String reason, boolean manual) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.category = category;
        this.reason = reason;
        this.manual = manual;
    }

    public /* synthetic */ AppClassification(AppCategory appCategory, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCategory, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z);
    }

    public final AppCategory getCategory() {
        return this.category;
    }

    public final boolean getManual() {
        return this.manual;
    }

    public final String getReason() {
        return this.reason;
    }
}
