package com.mibot.core.shell;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/shell/RestoreWish;", "", "revive", "", "accessibility", "<init>", "(ZZ)V", "getRevive", "()Z", "getAccessibility", "flags", "", "getFlags", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RestoreWish {
    public static final int ACCESSIBILITY = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RestoreWish NONE = new RestoreWish(false, false);
    public static final int REVIVE = 1;
    private final boolean accessibility;
    private final boolean revive;

    public static /* synthetic */ RestoreWish copy$default(RestoreWish restoreWish, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = restoreWish.revive;
        }
        if ((i & 2) != 0) {
            z2 = restoreWish.accessibility;
        }
        return restoreWish.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRevive() {
        return this.revive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAccessibility() {
        return this.accessibility;
    }

    public final RestoreWish copy(boolean revive, boolean accessibility) {
        return new RestoreWish(revive, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestoreWish)) {
            return false;
        }
        RestoreWish restoreWish = (RestoreWish) other;
        return this.revive == restoreWish.revive && this.accessibility == restoreWish.accessibility;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.revive) * 31) + Boolean.hashCode(this.accessibility);
    }

    public String toString() {
        return "RestoreWish(revive=" + this.revive + ", accessibility=" + this.accessibility + ")";
    }

    public RestoreWish(boolean revive, boolean accessibility) {
        this.revive = revive;
        this.accessibility = accessibility;
    }

    public final boolean getAccessibility() {
        return this.accessibility;
    }

    public final boolean getRevive() {
        return this.revive;
    }

    public final int getFlags() {
        return (this.revive ? 1 : 0) | (this.accessibility ? 2 : 0);
    }

    /* JADX INFO: compiled from: HelperRestore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005J0\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/shell/RestoreWish$Companion;", "", "<init>", "()V", "REVIVE", "", "ACCESSIBILITY", AppKnowledgeDrafter.NOTHING, "Lcom/mibot/core/shell/RestoreWish;", "getNONE", "()Lcom/mibot/core/shell/RestoreWish;", "fromFlags", "flags", "of", "capsuleAlways", "", "taskRunning", "accessibilityWanted", "accessibilityOn", "userExited", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RestoreWish getNONE() {
            return RestoreWish.NONE;
        }

        public final RestoreWish fromFlags(int flags) {
            return new RestoreWish((flags & 1) != 0, (flags & 2) != 0);
        }

        public static /* synthetic */ RestoreWish of$default(Companion companion, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
            boolean z6;
            if ((i & 16) == 0) {
                z6 = z5;
            } else {
                z6 = false;
            }
            return companion.of(z, z2, z3, z4, z6);
        }

        public final RestoreWish of(boolean capsuleAlways, boolean taskRunning, boolean accessibilityWanted, boolean accessibilityOn, boolean userExited) {
            if (userExited) {
                return getNONE();
            }
            boolean z = false;
            boolean revive = capsuleAlways || taskRunning || accessibilityOn;
            if (revive && accessibilityWanted && accessibilityOn) {
                z = true;
            }
            return new RestoreWish(revive, z);
        }
    }
}
