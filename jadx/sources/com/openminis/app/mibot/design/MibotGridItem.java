package com.openminis.app.mibot.design;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J>\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/openminis/app/mibot/design/MibotGridItem;", "", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "Landroidx/compose/ui/graphics/Color;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getColor-0d7_KjU", "()J", "J", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "copy", "copy-9LQNqLg", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function0;)Lcom/openminis/app/mibot/design/MibotGridItem;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MibotGridItem {
    public static final int $stable = 0;
    private final long color;
    private final ImageVector icon;
    private final String label;
    private final Function0<Unit> onClick;

    public /* synthetic */ MibotGridItem(String str, ImageVector imageVector, long j, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, imageVector, j, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-9LQNqLg$default, reason: not valid java name */
    public static /* synthetic */ MibotGridItem m9770copy9LQNqLg$default(MibotGridItem mibotGridItem, String str, ImageVector imageVector, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mibotGridItem.label;
        }
        if ((i & 2) != 0) {
            imageVector = mibotGridItem.icon;
        }
        ImageVector imageVector2 = imageVector;
        if ((i & 4) != 0) {
            j = mibotGridItem.color;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function0 = mibotGridItem.onClick;
        }
        return mibotGridItem.m9772copy9LQNqLg(str, imageVector2, j2, function0);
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
        return this.onClick;
    }

    /* JADX INFO: renamed from: copy-9LQNqLg, reason: not valid java name */
    public final MibotGridItem m9772copy9LQNqLg(String label, ImageVector icon, long color, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new MibotGridItem(label, icon, color, onClick, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MibotGridItem)) {
            return false;
        }
        MibotGridItem mibotGridItem = (MibotGridItem) other;
        return Intrinsics.areEqual(this.label, mibotGridItem.label) && Intrinsics.areEqual(this.icon, mibotGridItem.icon) && Color.m5204equalsimpl0(this.color, mibotGridItem.color) && Intrinsics.areEqual(this.onClick, mibotGridItem.onClick);
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + Color.m5210hashCodeimpl(this.color)) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "MibotGridItem(label=" + this.label + ", icon=" + this.icon + ", color=" + Color.m5211toStringimpl(this.color) + ", onClick=" + this.onClick + ")";
    }

    private MibotGridItem(String label, ImageVector icon, long color, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.icon = icon;
        this.color = color;
        this.onClick = onClick;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m9773getColor0d7_KjU() {
        return this.color;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }
}
