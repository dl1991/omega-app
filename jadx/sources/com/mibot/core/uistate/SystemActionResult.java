package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemAction.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J`\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/mibot/core/uistate/SystemActionResult;", "", "result", "Lcom/mibot/core/uistate/ActionResult;", "handledBy", "", "nextAlarmBefore", "", "nextAlarmAfter", "alarmReadable", "", "showing", "eventUris", "", "<init>", "(Lcom/mibot/core/uistate/ActionResult;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ZZLjava/util/List;)V", "getResult", "()Lcom/mibot/core/uistate/ActionResult;", "getHandledBy", "()Ljava/lang/String;", "getNextAlarmBefore", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNextAlarmAfter", "getAlarmReadable", "()Z", "getShowing", "getEventUris", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/mibot/core/uistate/ActionResult;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ZZLjava/util/List;)Lcom/mibot/core/uistate/SystemActionResult;", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SystemActionResult {
    public static final String NOT_SUPPORTED = "not_supported";
    private final boolean alarmReadable;
    private final List<String> eventUris;
    private final String handledBy;
    private final Long nextAlarmAfter;
    private final Long nextAlarmBefore;
    private final ActionResult result;
    private final boolean showing;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SystemActionResult copy$default(SystemActionResult systemActionResult, ActionResult actionResult, String str, Long l, Long l2, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            actionResult = systemActionResult.result;
        }
        if ((i & 2) != 0) {
            str = systemActionResult.handledBy;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            l = systemActionResult.nextAlarmBefore;
        }
        Long l3 = l;
        if ((i & 8) != 0) {
            l2 = systemActionResult.nextAlarmAfter;
        }
        Long l4 = l2;
        if ((i & 16) != 0) {
            z = systemActionResult.alarmReadable;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = systemActionResult.showing;
        }
        boolean z4 = z2;
        if ((i & 64) != 0) {
            list = systemActionResult.eventUris;
        }
        return systemActionResult.copy(actionResult, str2, l3, l4, z3, z4, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActionResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHandledBy() {
        return this.handledBy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getNextAlarmBefore() {
        return this.nextAlarmBefore;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getNextAlarmAfter() {
        return this.nextAlarmAfter;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAlarmReadable() {
        return this.alarmReadable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowing() {
        return this.showing;
    }

    public final List<String> component7() {
        return this.eventUris;
    }

    public final SystemActionResult copy(ActionResult result, String handledBy, Long nextAlarmBefore, Long nextAlarmAfter, boolean alarmReadable, boolean showing, List<String> eventUris) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(eventUris, "eventUris");
        return new SystemActionResult(result, handledBy, nextAlarmBefore, nextAlarmAfter, alarmReadable, showing, eventUris);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemActionResult)) {
            return false;
        }
        SystemActionResult systemActionResult = (SystemActionResult) other;
        return Intrinsics.areEqual(this.result, systemActionResult.result) && Intrinsics.areEqual(this.handledBy, systemActionResult.handledBy) && Intrinsics.areEqual(this.nextAlarmBefore, systemActionResult.nextAlarmBefore) && Intrinsics.areEqual(this.nextAlarmAfter, systemActionResult.nextAlarmAfter) && this.alarmReadable == systemActionResult.alarmReadable && this.showing == systemActionResult.showing && Intrinsics.areEqual(this.eventUris, systemActionResult.eventUris);
    }

    public int hashCode() {
        return (((((((((((this.result.hashCode() * 31) + (this.handledBy == null ? 0 : this.handledBy.hashCode())) * 31) + (this.nextAlarmBefore == null ? 0 : this.nextAlarmBefore.hashCode())) * 31) + (this.nextAlarmAfter != null ? this.nextAlarmAfter.hashCode() : 0)) * 31) + Boolean.hashCode(this.alarmReadable)) * 31) + Boolean.hashCode(this.showing)) * 31) + this.eventUris.hashCode();
    }

    public String toString() {
        return "SystemActionResult(result=" + this.result + ", handledBy=" + this.handledBy + ", nextAlarmBefore=" + this.nextAlarmBefore + ", nextAlarmAfter=" + this.nextAlarmAfter + ", alarmReadable=" + this.alarmReadable + ", showing=" + this.showing + ", eventUris=" + this.eventUris + ")";
    }

    public SystemActionResult(ActionResult result, String handledBy, Long nextAlarmBefore, Long nextAlarmAfter, boolean alarmReadable, boolean showing, List<String> eventUris) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(eventUris, "eventUris");
        this.result = result;
        this.handledBy = handledBy;
        this.nextAlarmBefore = nextAlarmBefore;
        this.nextAlarmAfter = nextAlarmAfter;
        this.alarmReadable = alarmReadable;
        this.showing = showing;
        this.eventUris = eventUris;
    }

    public /* synthetic */ SystemActionResult(ActionResult actionResult, String str, Long l, Long l2, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionResult, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : l, (i & 8) == 0 ? l2 : null, (i & 16) != 0 ? false : z, (i & 32) == 0 ? z2 : false, (i & 64) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final ActionResult getResult() {
        return this.result;
    }

    public final String getHandledBy() {
        return this.handledBy;
    }

    public final Long getNextAlarmBefore() {
        return this.nextAlarmBefore;
    }

    public final Long getNextAlarmAfter() {
        return this.nextAlarmAfter;
    }

    public final boolean getAlarmReadable() {
        return this.alarmReadable;
    }

    public final boolean getShowing() {
        return this.showing;
    }

    public final List<String> getEventUris() {
        return this.eventUris;
    }
}
