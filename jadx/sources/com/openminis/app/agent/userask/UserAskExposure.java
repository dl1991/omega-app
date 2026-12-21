package com.openminis.app.agent.userask;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskExposure;", "", "<init>", "()V", "decision", "Lcom/openminis/app/agent/userask/UserAskExposure$Decision;", "enabled", "", "isHelper", "interactive", "foreground", "userAskAnswer", "Decision", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskExposure {
    public static final int $stable = 0;
    public static final UserAskExposure INSTANCE = new UserAskExposure();

    private UserAskExposure() {
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskExposure$Decision;", "", "exposed", "", UserAskDeferred.STATUS, HelperHandoff.KEY_REASON, "", "<init>", "(ZZLjava/lang/String;)V", "getExposed", "()Z", "getDeferred", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Decision {
        public static final int $stable = 0;
        private final boolean deferred;
        private final boolean exposed;
        private final String reason;

        public static /* synthetic */ Decision copy$default(Decision decision, boolean z, boolean z2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = decision.exposed;
            }
            if ((i & 2) != 0) {
                z2 = decision.deferred;
            }
            if ((i & 4) != 0) {
                str = decision.reason;
            }
            return decision.copy(z, z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getExposed() {
            return this.exposed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getDeferred() {
            return this.deferred;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Decision copy(boolean exposed, boolean deferred, String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Decision(exposed, deferred, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) other;
            return this.exposed == decision.exposed && this.deferred == decision.deferred && Intrinsics.areEqual(this.reason, decision.reason);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.exposed) * 31) + Boolean.hashCode(this.deferred)) * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Decision(exposed=" + this.exposed + ", deferred=" + this.deferred + ", reason=" + this.reason + ")";
        }

        public Decision(boolean exposed, boolean deferred, String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.exposed = exposed;
            this.deferred = deferred;
            this.reason = reason;
        }

        public final boolean getDeferred() {
            return this.deferred;
        }

        public final boolean getExposed() {
            return this.exposed;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    public static /* synthetic */ Decision decision$default(UserAskExposure userAskExposure, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        boolean z6;
        boolean z7;
        if ((i & 8) == 0) {
            z6 = z4;
        } else {
            z6 = true;
        }
        if ((i & 16) == 0) {
            z7 = z5;
        } else {
            z7 = false;
        }
        return userAskExposure.decision(z, z2, z3, z6, z7);
    }

    public final Decision decision(boolean enabled, boolean isHelper, boolean interactive, boolean foreground, boolean userAskAnswer) {
        if (!enabled) {
            return new Decision(false, false, "setting off");
        }
        if (isHelper) {
            return new Decision(false, false, "sub agent");
        }
        if (userAskAnswer && foreground) {
            return new Decision(true, false, "answer to a deferred ask, app in foreground");
        }
        if (userAskAnswer || !interactive) {
            return new Decision(true, true, "programmatic turn");
        }
        if (!foreground) {
            return new Decision(true, true, "run started in background");
        }
        return new Decision(true, false, "interactive foreground run");
    }
}
