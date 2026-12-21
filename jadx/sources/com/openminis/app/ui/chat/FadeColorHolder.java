package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StreamingFade.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/FadeColorHolder;", "", "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getColor-0d7_KjU", "()J", "setColor-8_81llA", "(J)V", "J", "state", "Landroidx/compose/runtime/MutableState;", "getState", "()Landroidx/compose/runtime/MutableState;", "component1", "component1-0d7_KjU", "copy", "copy-8_81llA", "(J)Lcom/openminis/app/ui/chat/FadeColorHolder;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FadeColorHolder {
    public static final int $stable = 8;
    private long color;
    private final MutableState<Color> state;

    public /* synthetic */ FadeColorHolder(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }

    /* JADX INFO: renamed from: copy-8_81llA$default, reason: not valid java name */
    public static /* synthetic */ FadeColorHolder m10654copy8_81llA$default(FadeColorHolder fadeColorHolder, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fadeColorHolder.color;
        }
        return fadeColorHolder.m10656copy8_81llA(j);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: copy-8_81llA, reason: not valid java name */
    public final FadeColorHolder m10656copy8_81llA(long color) {
        return new FadeColorHolder(color, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FadeColorHolder) && Color.m5204equalsimpl0(this.color, ((FadeColorHolder) other).color);
    }

    public int hashCode() {
        return Color.m5210hashCodeimpl(this.color);
    }

    public String toString() {
        return "FadeColorHolder(color=" + Color.m5211toStringimpl(this.color) + ")";
    }

    private FadeColorHolder(long color) {
        this.color = color;
        this.state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m5193boximpl(this.color), null, 2, null);
    }

    public /* synthetic */ FadeColorHolder(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Color.INSTANCE.m5239getUnspecified0d7_KjU() : j, null);
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m10657getColor0d7_KjU() {
        return this.color;
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m10658setColor8_81llA(long j) {
        this.color = j;
    }

    public final MutableState<Color> getState() {
        return this.state;
    }
}
