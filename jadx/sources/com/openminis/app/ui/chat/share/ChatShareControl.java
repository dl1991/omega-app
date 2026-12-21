package com.openminis.app.ui.chat.share;

import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSharePreviewControls.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareControl;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "active", "", "onClick", "Lkotlin/Function0;", "", "iconRotation", "", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;F)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getLabel", "()Ljava/lang/String;", "getActive", "()Z", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getIconRotation", "()F", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareControl {
    public static final int $stable = 0;
    private final boolean active;
    private final ImageVector icon;
    private final float iconRotation;
    private final String label;
    private final Function0<Unit> onClick;

    public ChatShareControl(ImageVector icon, String label, boolean active, Function0<Unit> onClick, float iconRotation) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.icon = icon;
        this.label = label;
        this.active = active;
        this.onClick = onClick;
        this.iconRotation = iconRotation;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChatShareControl(ImageVector imageVector, String str, boolean z, Function0 function0, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        float f2;
        if ((i & 16) == 0) {
            f2 = f;
        } else {
            f2 = 0.0f;
        }
        this(imageVector, str, z, function0, f2);
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final float getIconRotation() {
        return this.iconRotation;
    }
}
