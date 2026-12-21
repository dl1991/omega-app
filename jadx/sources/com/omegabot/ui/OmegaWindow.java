package com.omegabot.ui;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaThemeUnify.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaWindow;", "", "<init>", "()V", "bg", "", "s", "Lcom/omegabot/ui/OmegaSkin;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaWindow {
    public static final int $stable = 0;
    public static final OmegaWindow INSTANCE = new OmegaWindow();

    private OmegaWindow() {
    }

    public final int bg(OmegaSkin s) {
        Intrinsics.checkNotNullParameter(s, "s");
        float f = 255;
        return Color.argb(255, (int) (androidx.compose.ui.graphics.Color.m5209getRedimpl(OmegaComponentsKt.omegaCanvasColor(s)) * f), (int) (androidx.compose.ui.graphics.Color.m5208getGreenimpl(OmegaComponentsKt.omegaCanvasColor(s)) * f), (int) (androidx.compose.ui.graphics.Color.m5206getBlueimpl(OmegaComponentsKt.omegaCanvasColor(s)) * f));
    }
}
