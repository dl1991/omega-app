package com.mibot.core.uistate;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010%\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0018\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0012¨\u0006+"}, d2 = {"Lcom/mibot/core/uistate/OpenedElsewhere;", "", "packageName", "", KnowledgeIndex.APP, "pulledBack", "", "inProfile", "picker", AppsAfterTask.KEY_CLOSED, "byUser", "needsUser", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZ)V", "getPackageName", "()Ljava/lang/String;", "getApp", "getPulledBack", "()Z", "getInProfile", "getPicker", "getClosed", "getByUser", "getNeedsUser", "onUserScreen", "getOnUserScreen", "toJson", "Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenedElsewhere {
    public static final String MAIN_PROFILE = "main";
    public static final String OTHER_PROFILE = "other";
    private final String app;
    private final boolean byUser;
    private final boolean closed;
    private final String inProfile;
    private final boolean needsUser;
    private final String packageName;
    private final boolean picker;
    private final boolean pulledBack;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPulledBack() {
        return this.pulledBack;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInProfile() {
        return this.inProfile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPicker() {
        return this.picker;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getByUser() {
        return this.byUser;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getNeedsUser() {
        return this.needsUser;
    }

    public final OpenedElsewhere copy(String packageName, String app, boolean pulledBack, String inProfile, boolean picker, boolean closed, boolean byUser, boolean needsUser) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new OpenedElsewhere(packageName, app, pulledBack, inProfile, picker, closed, byUser, needsUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenedElsewhere)) {
            return false;
        }
        OpenedElsewhere openedElsewhere = (OpenedElsewhere) other;
        return Intrinsics.areEqual(this.packageName, openedElsewhere.packageName) && Intrinsics.areEqual(this.app, openedElsewhere.app) && this.pulledBack == openedElsewhere.pulledBack && Intrinsics.areEqual(this.inProfile, openedElsewhere.inProfile) && this.picker == openedElsewhere.picker && this.closed == openedElsewhere.closed && this.byUser == openedElsewhere.byUser && this.needsUser == openedElsewhere.needsUser;
    }

    public int hashCode() {
        return (((((((((((((this.packageName.hashCode() * 31) + (this.app == null ? 0 : this.app.hashCode())) * 31) + Boolean.hashCode(this.pulledBack)) * 31) + (this.inProfile != null ? this.inProfile.hashCode() : 0)) * 31) + Boolean.hashCode(this.picker)) * 31) + Boolean.hashCode(this.closed)) * 31) + Boolean.hashCode(this.byUser)) * 31) + Boolean.hashCode(this.needsUser);
    }

    public String toString() {
        return "OpenedElsewhere(packageName=" + this.packageName + ", app=" + this.app + ", pulledBack=" + this.pulledBack + ", inProfile=" + this.inProfile + ", picker=" + this.picker + ", closed=" + this.closed + ", byUser=" + this.byUser + ", needsUser=" + this.needsUser + ")";
    }

    public OpenedElsewhere(String packageName, String app, boolean pulledBack, String inProfile, boolean picker, boolean closed, boolean byUser, boolean needsUser) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
        this.app = app;
        this.pulledBack = pulledBack;
        this.inProfile = inProfile;
        this.picker = picker;
        this.closed = closed;
        this.byUser = byUser;
        this.needsUser = needsUser;
    }

    public /* synthetic */ OpenedElsewhere(String str, String str2, boolean z, String str3, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? false : z5);
    }

    public final String getApp() {
        return this.app;
    }

    public final String getInProfile() {
        return this.inProfile;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getPicker() {
        return this.picker;
    }

    public final boolean getPulledBack() {
        return this.pulledBack;
    }

    public final boolean getByUser() {
        return this.byUser;
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final boolean getNeedsUser() {
        return this.needsUser;
    }

    public final boolean getOnUserScreen() {
        return (this.pulledBack || this.closed || this.byUser) ? false : true;
    }

    public final JsonObject toJson() {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, MainScreenWatch.KEY_PACKAGE, this.packageName);
        String it = this.app;
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, KnowledgeIndex.APP, it);
        }
        JsonElementBuildersKt.put(builder$iv, "pulledBack", Boolean.valueOf(this.pulledBack));
        if (getOnUserScreen()) {
            JsonElementBuildersKt.put(builder$iv, "onUserScreen", (Boolean) true);
        }
        if (this.needsUser) {
            JsonElementBuildersKt.put(builder$iv, "needsUser", (Boolean) true);
        }
        String it2 = this.inProfile;
        if (it2 != null) {
            JsonElementBuildersKt.put(builder$iv, "inProfile", it2);
        }
        if (this.picker) {
            JsonElementBuildersKt.put(builder$iv, "picker", (Boolean) true);
        }
        if (this.closed) {
            JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_CLOSED, (Boolean) true);
        }
        if (this.byUser) {
            JsonElementBuildersKt.put(builder$iv, "byUser", (Boolean) true);
        }
        return builder$iv.build();
    }
}
