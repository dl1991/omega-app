package com.openminis.app.ui.components;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwipeRowActions.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JH\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/openminis/app/ui/components/SwipeRowAction;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJLkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getContainerColor-0d7_KjU", "()J", "J", "getContentColor-0d7_KjU", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "copy", "copy-OoHUuok", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJLkotlin/jvm/functions/Function0;)Lcom/openminis/app/ui/components/SwipeRowAction;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SwipeRowAction {
    public static final int $stable = 0;
    private final long containerColor;
    private final long contentColor;
    private final ImageVector icon;
    private final String label;
    private final Function0<Unit> onClick;

    public /* synthetic */ SwipeRowAction(String str, ImageVector imageVector, long j, long j2, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageVector, j, j2, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-OoHUuok$default, reason: not valid java name */
    public static /* synthetic */ SwipeRowAction m11156copyOoHUuok$default(SwipeRowAction swipeRowAction, String str, ImageVector imageVector, long j, long j2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = swipeRowAction.label;
        }
        if ((i & 2) != 0) {
            imageVector = swipeRowAction.icon;
        }
        ImageVector imageVector2 = imageVector;
        if ((i & 4) != 0) {
            j = swipeRowAction.containerColor;
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = swipeRowAction.contentColor;
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            function0 = swipeRowAction.onClick;
        }
        return swipeRowAction.m11159copyOoHUuok(str, imageVector2, j3, j4, function0);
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
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getContentColor() {
        return this.contentColor;
    }

    public final Function0<Unit> component5() {
        return this.onClick;
    }

    /* JADX INFO: renamed from: copy-OoHUuok, reason: not valid java name */
    public final SwipeRowAction m11159copyOoHUuok(String label, ImageVector icon, long containerColor, long contentColor, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new SwipeRowAction(label, icon, containerColor, contentColor, onClick, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwipeRowAction)) {
            return false;
        }
        SwipeRowAction swipeRowAction = (SwipeRowAction) other;
        return Intrinsics.areEqual(this.label, swipeRowAction.label) && Intrinsics.areEqual(this.icon, swipeRowAction.icon) && Color.m5204equalsimpl0(this.containerColor, swipeRowAction.containerColor) && Color.m5204equalsimpl0(this.contentColor, swipeRowAction.contentColor) && Intrinsics.areEqual(this.onClick, swipeRowAction.onClick);
    }

    public int hashCode() {
        return (((((((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Color.m5210hashCodeimpl(this.containerColor)) * 31) + Color.m5210hashCodeimpl(this.contentColor)) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "SwipeRowAction(label=" + this.label + ", icon=" + this.icon + ", containerColor=" + Color.m5211toStringimpl(this.containerColor) + ", contentColor=" + Color.m5211toStringimpl(this.contentColor) + ", onClick=" + this.onClick + ")";
    }

    private SwipeRowAction(String label, ImageVector icon, long containerColor, long contentColor, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.icon = icon;
        this.containerColor = containerColor;
        this.contentColor = contentColor;
        this.onClick = onClick;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m11160getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m11161getContentColor0d7_KjU() {
        return this.contentColor;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }
}
