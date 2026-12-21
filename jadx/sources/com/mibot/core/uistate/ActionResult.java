package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/uistate/ActionResult;", "", "Ok", "Failed", "Lcom/mibot/core/uistate/ActionResult$Failed;", "Lcom/mibot/core/uistate/ActionResult$Ok;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ActionResult {

    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010?\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010.J¼\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020\u00032\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020\u0015HÖ\u0001J\t\u0010F\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.¨\u0006G"}, d2 = {"Lcom/mibot/core/uistate/ActionResult$Ok;", "Lcom/mibot/core/uistate/ActionResult;", "changed", "", "appSwitched", "", "relocated", "relocatedTo", "switchedByTarget", "verification", "Lcom/mibot/core/uistate/Verification;", "hint", "secret", "settled", "coveredBy", "chooser", "Lcom/mibot/core/uistate/LaunchChoice;", "opened", "Lcom/mibot/core/uistate/OpenedElsewhere;", "inProfile", "profileUser", "", "requestedUser", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;ZLcom/mibot/core/uistate/Verification;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Lcom/mibot/core/uistate/LaunchChoice;Lcom/mibot/core/uistate/OpenedElsewhere;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getChanged", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAppSwitched", "()Ljava/lang/String;", "getRelocated", "()Z", "getRelocatedTo", "getSwitchedByTarget", "getVerification", "()Lcom/mibot/core/uistate/Verification;", "getHint", "getSecret", "getSettled", "getCoveredBy", "getChooser", "()Lcom/mibot/core/uistate/LaunchChoice;", "getOpened", "()Lcom/mibot/core/uistate/OpenedElsewhere;", "getInProfile", "getProfileUser", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRequestedUser", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;ZLcom/mibot/core/uistate/Verification;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Lcom/mibot/core/uistate/LaunchChoice;Lcom/mibot/core/uistate/OpenedElsewhere;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/mibot/core/uistate/ActionResult$Ok;", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ok implements ActionResult {
        private final String appSwitched;
        private final Boolean changed;
        private final LaunchChoice chooser;
        private final String coveredBy;
        private final String hint;
        private final String inProfile;
        private final OpenedElsewhere opened;
        private final Integer profileUser;
        private final boolean relocated;
        private final String relocatedTo;
        private final Integer requestedUser;
        private final boolean secret;
        private final Boolean settled;
        private final boolean switchedByTarget;
        private final Verification verification;

        public Ok() {
            this(null, null, false, null, false, null, null, false, null, null, null, null, null, null, null, 32767, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getChanged() {
            return this.changed;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCoveredBy() {
            return this.coveredBy;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final LaunchChoice getChooser() {
            return this.chooser;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final OpenedElsewhere getOpened() {
            return this.opened;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getInProfile() {
            return this.inProfile;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final Integer getProfileUser() {
            return this.profileUser;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Integer getRequestedUser() {
            return this.requestedUser;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAppSwitched() {
            return this.appSwitched;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRelocated() {
            return this.relocated;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRelocatedTo() {
            return this.relocatedTo;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getSwitchedByTarget() {
            return this.switchedByTarget;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Verification getVerification() {
            return this.verification;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getSecret() {
            return this.secret;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Boolean getSettled() {
            return this.settled;
        }

        public final Ok copy(Boolean changed, String appSwitched, boolean relocated, String relocatedTo, boolean switchedByTarget, Verification verification, String hint, boolean secret, Boolean settled, String coveredBy, LaunchChoice chooser, OpenedElsewhere opened, String inProfile, Integer profileUser, Integer requestedUser) {
            return new Ok(changed, appSwitched, relocated, relocatedTo, switchedByTarget, verification, hint, secret, settled, coveredBy, chooser, opened, inProfile, profileUser, requestedUser);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ok)) {
                return false;
            }
            Ok ok = (Ok) other;
            return Intrinsics.areEqual(this.changed, ok.changed) && Intrinsics.areEqual(this.appSwitched, ok.appSwitched) && this.relocated == ok.relocated && Intrinsics.areEqual(this.relocatedTo, ok.relocatedTo) && this.switchedByTarget == ok.switchedByTarget && this.verification == ok.verification && Intrinsics.areEqual(this.hint, ok.hint) && this.secret == ok.secret && Intrinsics.areEqual(this.settled, ok.settled) && Intrinsics.areEqual(this.coveredBy, ok.coveredBy) && Intrinsics.areEqual(this.chooser, ok.chooser) && Intrinsics.areEqual(this.opened, ok.opened) && Intrinsics.areEqual(this.inProfile, ok.inProfile) && Intrinsics.areEqual(this.profileUser, ok.profileUser) && Intrinsics.areEqual(this.requestedUser, ok.requestedUser);
        }

        public int hashCode() {
            return ((((((((((((((((((((((((((((this.changed == null ? 0 : this.changed.hashCode()) * 31) + (this.appSwitched == null ? 0 : this.appSwitched.hashCode())) * 31) + Boolean.hashCode(this.relocated)) * 31) + (this.relocatedTo == null ? 0 : this.relocatedTo.hashCode())) * 31) + Boolean.hashCode(this.switchedByTarget)) * 31) + (this.verification == null ? 0 : this.verification.hashCode())) * 31) + (this.hint == null ? 0 : this.hint.hashCode())) * 31) + Boolean.hashCode(this.secret)) * 31) + (this.settled == null ? 0 : this.settled.hashCode())) * 31) + (this.coveredBy == null ? 0 : this.coveredBy.hashCode())) * 31) + (this.chooser == null ? 0 : this.chooser.hashCode())) * 31) + (this.opened == null ? 0 : this.opened.hashCode())) * 31) + (this.inProfile == null ? 0 : this.inProfile.hashCode())) * 31) + (this.profileUser == null ? 0 : this.profileUser.hashCode())) * 31) + (this.requestedUser != null ? this.requestedUser.hashCode() : 0);
        }

        public String toString() {
            return "Ok(changed=" + this.changed + ", appSwitched=" + this.appSwitched + ", relocated=" + this.relocated + ", relocatedTo=" + this.relocatedTo + ", switchedByTarget=" + this.switchedByTarget + ", verification=" + this.verification + ", hint=" + this.hint + ", secret=" + this.secret + ", settled=" + this.settled + ", coveredBy=" + this.coveredBy + ", chooser=" + this.chooser + ", opened=" + this.opened + ", inProfile=" + this.inProfile + ", profileUser=" + this.profileUser + ", requestedUser=" + this.requestedUser + ")";
        }

        public Ok(Boolean changed, String appSwitched, boolean relocated, String relocatedTo, boolean switchedByTarget, Verification verification, String hint, boolean secret, Boolean settled, String coveredBy, LaunchChoice chooser, OpenedElsewhere opened, String inProfile, Integer profileUser, Integer requestedUser) {
            this.changed = changed;
            this.appSwitched = appSwitched;
            this.relocated = relocated;
            this.relocatedTo = relocatedTo;
            this.switchedByTarget = switchedByTarget;
            this.verification = verification;
            this.hint = hint;
            this.secret = secret;
            this.settled = settled;
            this.coveredBy = coveredBy;
            this.chooser = chooser;
            this.opened = opened;
            this.inProfile = inProfile;
            this.profileUser = profileUser;
            this.requestedUser = requestedUser;
        }

        public /* synthetic */ Ok(Boolean bool, String str, boolean z, String str2, boolean z2, Verification verification, String str3, boolean z3, Boolean bool2, String str4, LaunchChoice launchChoice, OpenedElsewhere openedElsewhere, String str5, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : verification, (i & 64) != 0 ? null : str3, (i & 128) == 0 ? z3 : false, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : launchChoice, (i & 2048) != 0 ? null : openedElsewhere, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : num, (i & 16384) == 0 ? num2 : null);
        }

        public final Boolean getChanged() {
            return this.changed;
        }

        public final String getAppSwitched() {
            return this.appSwitched;
        }

        public final boolean getRelocated() {
            return this.relocated;
        }

        public final String getRelocatedTo() {
            return this.relocatedTo;
        }

        public final boolean getSwitchedByTarget() {
            return this.switchedByTarget;
        }

        public final Verification getVerification() {
            return this.verification;
        }

        public final String getHint() {
            return this.hint;
        }

        public final boolean getSecret() {
            return this.secret;
        }

        public final Boolean getSettled() {
            return this.settled;
        }

        public final String getCoveredBy() {
            return this.coveredBy;
        }

        public final LaunchChoice getChooser() {
            return this.chooser;
        }

        public final OpenedElsewhere getOpened() {
            return this.opened;
        }

        public final String getInProfile() {
            return this.inProfile;
        }

        public final Integer getProfileUser() {
            return this.profileUser;
        }

        public final Integer getRequestedUser() {
            return this.requestedUser;
        }
    }

    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/uistate/ActionResult$Failed;", "Lcom/mibot/core/uistate/ActionResult;", HelperHandoff.KEY_REASON, "", "hint", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getHint", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements ActionResult {
        private final String hint;
        private final String reason;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.reason;
            }
            if ((i & 2) != 0) {
                str2 = failed.hint;
            }
            return failed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        public final Failed copy(String reason, String hint) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason, hint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.reason, failed.reason) && Intrinsics.areEqual(this.hint, failed.hint);
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + (this.hint == null ? 0 : this.hint.hashCode());
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", hint=" + this.hint + ")";
        }

        public Failed(String reason, String hint) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.hint = hint;
        }

        public /* synthetic */ Failed(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getHint() {
            return this.hint;
        }

        public final String getReason() {
            return this.reason;
        }
    }
}
