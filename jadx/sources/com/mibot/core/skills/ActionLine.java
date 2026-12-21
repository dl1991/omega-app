package com.mibot.core.skills;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\\\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/mibot/core/skills/ActionLine;", "", "step", "", "tool", "", "target", "where", "changed", "", "error", "typed", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)V", "getStep", "()I", "getTool", "()Ljava/lang/String;", "getTarget", "getWhere", "getChanged", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getError", "getTyped", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)Lcom/mibot/core/skills/ActionLine;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionLine {
    private final Boolean changed;
    private final String error;
    private final int step;
    private final String target;
    private final String tool;
    private final boolean typed;
    private final String where;

    public static /* synthetic */ ActionLine copy$default(ActionLine actionLine, int i, String str, String str2, String str3, Boolean bool, String str4, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = actionLine.step;
        }
        if ((i2 & 2) != 0) {
            str = actionLine.tool;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = actionLine.target;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = actionLine.where;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            bool = actionLine.changed;
        }
        Boolean bool2 = bool;
        if ((i2 & 32) != 0) {
            str4 = actionLine.error;
        }
        String str8 = str4;
        if ((i2 & 64) != 0) {
            z = actionLine.typed;
        }
        return actionLine.copy(i, str5, str6, str7, bool2, str8, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTool() {
        return this.tool;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWhere() {
        return this.where;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getChanged() {
        return this.changed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTyped() {
        return this.typed;
    }

    public final ActionLine copy(int step, String tool, String target, String where, Boolean changed, String error, boolean typed) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        return new ActionLine(step, tool, target, where, changed, error, typed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionLine)) {
            return false;
        }
        ActionLine actionLine = (ActionLine) other;
        return this.step == actionLine.step && Intrinsics.areEqual(this.tool, actionLine.tool) && Intrinsics.areEqual(this.target, actionLine.target) && Intrinsics.areEqual(this.where, actionLine.where) && Intrinsics.areEqual(this.changed, actionLine.changed) && Intrinsics.areEqual(this.error, actionLine.error) && this.typed == actionLine.typed;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.step) * 31) + this.tool.hashCode()) * 31) + (this.target == null ? 0 : this.target.hashCode())) * 31) + (this.where == null ? 0 : this.where.hashCode())) * 31) + (this.changed == null ? 0 : this.changed.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0)) * 31) + Boolean.hashCode(this.typed);
    }

    public String toString() {
        return "ActionLine(step=" + this.step + ", tool=" + this.tool + ", target=" + this.target + ", where=" + this.where + ", changed=" + this.changed + ", error=" + this.error + ", typed=" + this.typed + ")";
    }

    public ActionLine(int step, String tool, String target, String where, Boolean changed, String error, boolean typed) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        this.step = step;
        this.tool = tool;
        this.target = target;
        this.where = where;
        this.changed = changed;
        this.error = error;
        this.typed = typed;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActionLine(int i, String str, String str2, String str3, Boolean bool, String str4, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i2 & 64) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        this(i, str, str2, str3, bool, str4, z2);
    }

    public final Boolean getChanged() {
        return this.changed;
    }

    public final String getError() {
        return this.error;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getTool() {
        return this.tool;
    }

    public final String getWhere() {
        return this.where;
    }

    public final boolean getTyped() {
        return this.typed;
    }
}
