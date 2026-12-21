package com.omegabot.ui;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/omegabot/ui/OmegaChatColorPrefs;", "", "<init>", "()V", "_color", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/ui/OmegaChatColor;", "color", "Lkotlinx/coroutines/flow/StateFlow;", "getColor", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", "init", "", "ctx", "Landroid/content/Context;", "set", "c", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaChatColorPrefs {
    private static volatile boolean loaded;
    public static final OmegaChatColorPrefs INSTANCE = new OmegaChatColorPrefs();
    private static final MutableStateFlow<OmegaChatColor> _color = StateFlowKt.MutableStateFlow(OmegaChatColor.MAGENTA);
    private static final StateFlow<OmegaChatColor> color = FlowKt.asStateFlow(_color);
    public static final int $stable = 8;

    private OmegaChatColorPrefs() {
    }

    public final StateFlow<OmegaChatColor> getColor() {
        return color;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        _color.setValue(OmegaChatColor.INSTANCE.byId(OmegaPrefs.INSTANCE.p(ctx).getString("chat_color", null)));
    }

    public final void set(Context ctx, OmegaChatColor c) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(c, "c");
        OmegaPrefs.INSTANCE.p(ctx).edit().putString("chat_color", c.getId()).apply();
        _color.setValue(c);
    }
}
