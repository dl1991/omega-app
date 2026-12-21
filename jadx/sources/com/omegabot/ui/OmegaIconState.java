package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/omegabot/ui/OmegaIconState;", "", "<init>", "()V", "<set-?>", "Lcom/omegabot/ui/OmegaIconStyle;", "style", "getStyle", "()Lcom/omegabot/ui/OmegaIconStyle;", "setStyle$app_githubDebug", "(Lcom/omegabot/ui/OmegaIconStyle;)V", "style$delegate", "Landroidx/compose/runtime/MutableState;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaIconState {
    public static final int $stable = 0;
    public static final OmegaIconState INSTANCE = new OmegaIconState();

    /* JADX INFO: renamed from: style$delegate, reason: from kotlin metadata */
    private static final MutableState style = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(OmegaIconStyle.OMEGA, null, 2, null);

    private OmegaIconState() {
    }

    public final OmegaIconStyle getStyle() {
        State $this$getValue$iv = style;
        return (OmegaIconStyle) $this$getValue$iv.getValue();
    }

    public final void setStyle$app_githubDebug(OmegaIconStyle omegaIconStyle) {
        Intrinsics.checkNotNullParameter(omegaIconStyle, "<set-?>");
        MutableState $this$setValue$iv = style;
        $this$setValue$iv.setValue(omegaIconStyle);
    }
}
