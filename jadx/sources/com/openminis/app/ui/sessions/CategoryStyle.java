package com.openminis.app.ui.sessions;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/sessions/CategoryStyle;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getColor-0d7_KjU", "()J", "J", "component1", "component2", "component2-0d7_KjU", "copy", "copy-4WTKRHQ", "(Landroidx/compose/ui/graphics/vector/ImageVector;J)Lcom/openminis/app/ui/sessions/CategoryStyle;", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class CategoryStyle {
    private final long color;
    private final ImageVector icon;

    public /* synthetic */ CategoryStyle(ImageVector imageVector, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageVector, j);
    }

    /* JADX INFO: renamed from: copy-4WTKRHQ$default, reason: not valid java name */
    public static /* synthetic */ CategoryStyle m11672copy4WTKRHQ$default(CategoryStyle categoryStyle, ImageVector imageVector, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            imageVector = categoryStyle.icon;
        }
        if ((i & 2) != 0) {
            j = categoryStyle.color;
        }
        return categoryStyle.m11674copy4WTKRHQ(imageVector, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: copy-4WTKRHQ, reason: not valid java name */
    public final CategoryStyle m11674copy4WTKRHQ(ImageVector icon, long color) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new CategoryStyle(icon, color, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryStyle)) {
            return false;
        }
        CategoryStyle categoryStyle = (CategoryStyle) other;
        return Intrinsics.areEqual(this.icon, categoryStyle.icon) && Color.m5204equalsimpl0(this.color, categoryStyle.color);
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + Color.m5210hashCodeimpl(this.color);
    }

    public String toString() {
        return "CategoryStyle(icon=" + this.icon + ", color=" + Color.m5211toStringimpl(this.color) + ")";
    }

    private CategoryStyle(ImageVector icon, long color) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.color = color;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m11675getColor0d7_KjU() {
        return this.color;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }
}
