package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppCopies.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/uistate/AppCopy;", "", "packageName", "", "userId", "", "userName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getUserId", "()I", "getUserName", "label", "appLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppCopy {
    private final String packageName;
    private final int userId;
    private final String userName;

    public static /* synthetic */ AppCopy copy$default(AppCopy appCopy, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appCopy.packageName;
        }
        if ((i2 & 2) != 0) {
            i = appCopy.userId;
        }
        if ((i2 & 4) != 0) {
            str2 = appCopy.userName;
        }
        return appCopy.copy(str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    public final AppCopy copy(String packageName, int userId, String userName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(userName, "userName");
        return new AppCopy(packageName, userId, userName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppCopy)) {
            return false;
        }
        AppCopy appCopy = (AppCopy) other;
        return Intrinsics.areEqual(this.packageName, appCopy.packageName) && this.userId == appCopy.userId && Intrinsics.areEqual(this.userName, appCopy.userName);
    }

    public int hashCode() {
        return (((this.packageName.hashCode() * 31) + Integer.hashCode(this.userId)) * 31) + this.userName.hashCode();
    }

    public String toString() {
        return "AppCopy(packageName=" + this.packageName + ", userId=" + this.userId + ", userName=" + this.userName + ")";
    }

    public AppCopy(String packageName, int userId, String userName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.packageName = packageName;
        this.userId = userId;
        this.userName = userName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String label(String appLabel) {
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        String str = this.userName;
        if (StringsKt.isBlank(str)) {
            str = "user " + this.userId;
        }
        return appLabel + " (another copy: " + ((Object) str) + ")";
    }
}
