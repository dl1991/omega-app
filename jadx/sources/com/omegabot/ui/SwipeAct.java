package com.omegabot.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J>\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/omegabot/ui/SwipeAct;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "Landroidx/compose/ui/graphics/Color;", "run", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getColor-0d7_KjU", "()J", "J", "getRun", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "copy", "copy-9LQNqLg", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;)Lcom/omegabot/ui/SwipeAct;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class SwipeAct {
    private final long color;
    private final ImageVector icon;
    private final String label;
    private final Function0<Unit> run;

    public /* synthetic */ SwipeAct(String str, ImageVector imageVector, long j, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageVector, j, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-9LQNqLg$default, reason: not valid java name */
    public static /* synthetic */ SwipeAct m9429copy9LQNqLg$default(SwipeAct swipeAct, String str, ImageVector imageVector, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = swipeAct.label;
        }
        if ((i & 2) != 0) {
            imageVector = swipeAct.icon;
        }
        ImageVector imageVector2 = imageVector;
        if ((i & 4) != 0) {
            j = swipeAct.color;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function0 = swipeAct.run;
        }
        return swipeAct.m9431copy9LQNqLg(str, imageVector2, j2, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final Function0<Unit> component4() {
        return this.run;
    }

    /* JADX INFO: renamed from: copy-9LQNqLg, reason: not valid java name */
    public final SwipeAct m9431copy9LQNqLg(String label, ImageVector icon, long color, Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(run, "run");
        return new SwipeAct(label, icon, color, run, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwipeAct)) {
            return false;
        }
        SwipeAct swipeAct = (SwipeAct) other;
        return Intrinsics.areEqual(this.label, swipeAct.label) && Intrinsics.areEqual(this.icon, swipeAct.icon) && Color.m5204equalsimpl0(this.color, swipeAct.color) && Intrinsics.areEqual(this.run, swipeAct.run);
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Color.m5210hashCodeimpl(this.color)) * 31) + this.run.hashCode();
    }

    public String toString() {
        return "SwipeAct(label=" + this.label + ", icon=" + this.icon + ", color=" + Color.m5211toStringimpl(this.color) + ", run=" + this.run + ")";
    }

    private SwipeAct(String label, ImageVector icon, long color, Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(run, "run");
        this.label = label;
        this.icon = icon;
        this.color = color;
        this.run = run;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m9432getColor0d7_KjU() {
        return this.color;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0<Unit> getRun() {
        return this.run;
    }
}
