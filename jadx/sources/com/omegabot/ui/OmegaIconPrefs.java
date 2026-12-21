package com.omegabot.ui;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/omegabot/ui/OmegaIconPrefs;", "", "<init>", "()V", "KEY", "", "_style", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/ui/OmegaIconStyle;", "style", "Lkotlinx/coroutines/flow/StateFlow;", "getStyle", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", "init", "", "ctx", "Landroid/content/Context;", "set", "s", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaIconPrefs {
    private static final String KEY = "icon_style";
    private static volatile boolean loaded;
    public static final OmegaIconPrefs INSTANCE = new OmegaIconPrefs();
    private static final MutableStateFlow<OmegaIconStyle> _style = StateFlowKt.MutableStateFlow(OmegaIconStyle.OMEGA);
    private static final StateFlow<OmegaIconStyle> style = FlowKt.asStateFlow(_style);
    public static final int $stable = 8;

    private OmegaIconPrefs() {
    }

    public final StateFlow<OmegaIconStyle> getStyle() {
        return style;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        OmegaIconStyle s = OmegaIconStyle.INSTANCE.byId(OmegaPrefs.INSTANCE.p(ctx).getString(KEY, null));
        _style.setValue(s);
        OmegaIconState.INSTANCE.setStyle$app_githubDebug(s);
    }

    public final void set(Context ctx, OmegaIconStyle s) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        OmegaPrefs.INSTANCE.p(ctx).edit().putString(KEY, s.getId()).apply();
        _style.setValue(s);
        OmegaIconState.INSTANCE.setStyle$app_githubDebug(s);
    }
}
