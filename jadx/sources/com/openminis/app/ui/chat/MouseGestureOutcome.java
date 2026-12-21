package com.openminis.app.ui.chat;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\n\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/MouseGestureOutcome;", "", "clickUptimeMs", "", "clickPoint", "Landroidx/compose/ui/geometry/Offset;", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getClickUptimeMs", "()J", "getClickPoint-F1C5BW0", "J", "component1", "component2", "component2-F1C5BW0", "copy", "copy-Uv8p0NA", "(JJ)Lcom/openminis/app/ui/chat/MouseGestureOutcome;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MouseGestureOutcome {
    private final long clickPoint;
    private final long clickUptimeMs;

    public /* synthetic */ MouseGestureOutcome(long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2);
    }

    /* JADX INFO: renamed from: copy-Uv8p0NA$default, reason: not valid java name */
    public static /* synthetic */ MouseGestureOutcome m10762copyUv8p0NA$default(MouseGestureOutcome mouseGestureOutcome, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = mouseGestureOutcome.clickUptimeMs;
        }
        if ((i & 2) != 0) {
            j2 = mouseGestureOutcome.clickPoint;
        }
        return mouseGestureOutcome.m10764copyUv8p0NA(j, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getClickUptimeMs() {
        return this.clickUptimeMs;
    }

    /* JADX INFO: renamed from: component2-F1C5BW0, reason: not valid java name and from getter */
    public final long getClickPoint() {
        return this.clickPoint;
    }

    /* JADX INFO: renamed from: copy-Uv8p0NA, reason: not valid java name */
    public final MouseGestureOutcome m10764copyUv8p0NA(long clickUptimeMs, long clickPoint) {
        return new MouseGestureOutcome(clickUptimeMs, clickPoint, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MouseGestureOutcome)) {
            return false;
        }
        MouseGestureOutcome mouseGestureOutcome = (MouseGestureOutcome) other;
        return this.clickUptimeMs == mouseGestureOutcome.clickUptimeMs && Offset.m4956equalsimpl0(this.clickPoint, mouseGestureOutcome.clickPoint);
    }

    public int hashCode() {
        return (Long.hashCode(this.clickUptimeMs) * 31) + Offset.m4961hashCodeimpl(this.clickPoint);
    }

    public String toString() {
        return "MouseGestureOutcome(clickUptimeMs=" + this.clickUptimeMs + ", clickPoint=" + Offset.m4967toStringimpl(this.clickPoint) + ")";
    }

    private MouseGestureOutcome(long clickUptimeMs, long clickPoint) {
        this.clickUptimeMs = clickUptimeMs;
        this.clickPoint = clickPoint;
    }

    public final long getClickUptimeMs() {
        return this.clickUptimeMs;
    }

    /* JADX INFO: renamed from: getClickPoint-F1C5BW0, reason: not valid java name */
    public final long m10765getClickPointF1C5BW0() {
        return this.clickPoint;
    }
}
