package com.omegabot.ui;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaNavBars.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/omegabot/ui/OmegaNavPrefs;", "", "<init>", "()V", "_style", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/ui/OmegaNavStyle;", "style", "Lkotlinx/coroutines/flow/StateFlow;", "getStyle", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "", "init", "", "ctx", "Landroid/content/Context;", "set", "_tabBar", "tabBar", "getTabBar", "tabLoaded", "initTabBar", "setTabBar", "on", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaNavPrefs {
    private static volatile boolean loaded;
    private static volatile boolean tabLoaded;
    public static final OmegaNavPrefs INSTANCE = new OmegaNavPrefs();
    private static final MutableStateFlow<OmegaNavStyle> _style = StateFlowKt.MutableStateFlow(OmegaNavStyle.OPENBOT);
    private static final StateFlow<OmegaNavStyle> style = FlowKt.asStateFlow(_style);
    private static final MutableStateFlow<Boolean> _tabBar = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> tabBar = FlowKt.asStateFlow(_tabBar);
    public static final int $stable = 8;

    private OmegaNavPrefs() {
    }

    public final StateFlow<OmegaNavStyle> getStyle() {
        return style;
    }

    public final void init(Context ctx) {
        String next;
        boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        SharedPreferences p = OmegaPrefs.INSTANCE.p(ctx);
        boolean keep = false;
        if (!p.getBoolean("nav_migrated_105", false)) {
            String cur = p.getString("nav_style", null);
            if (cur != null && !Intrinsics.areEqual(cur, "glass") && !Intrinsics.areEqual(cur, OmegaNavStyle.GRADIENT_CAPSULE.getId())) {
                Iterable $this$any$iv = OmegaNavStyle.getEntries();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator<OmegaNavStyle> it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            OmegaNavStyle it2 = (OmegaNavStyle) element$iv;
                            if (Intrinsics.areEqual(it2.getId(), cur)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                }
                if (z) {
                    keep = true;
                }
            }
            if (keep) {
                Intrinsics.checkNotNull(cur);
                next = cur;
            } else {
                next = OmegaNavStyle.OPENBOT.getId();
            }
            p.edit().putBoolean("nav_migrated_104", true).putBoolean("nav_migrated_105", true).putString("nav_style", next).apply();
            _style.setValue(OmegaNavStyle.INSTANCE.byId(next));
            return;
        }
        _style.setValue(OmegaNavStyle.INSTANCE.byId(p.getString("nav_style", null)));
    }

    public final void set(Context ctx, OmegaNavStyle style2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(style2, "style");
        OmegaPrefs.INSTANCE.p(ctx).edit().putString("nav_style", style2.getId()).putBoolean("nav_migrated_104", true).putBoolean("nav_migrated_105", true).apply();
        _style.setValue(style2);
    }

    public final StateFlow<Boolean> getTabBar() {
        return tabBar;
    }

    public final void initTabBar(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (tabLoaded) {
            return;
        }
        tabLoaded = true;
        _tabBar.setValue(Boolean.valueOf(OmegaPrefs.INSTANCE.p(ctx).getBoolean("tab_bar_106", false)));
    }

    public final void setTabBar(Context ctx, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        tabLoaded = true;
        OmegaPrefs.INSTANCE.p(ctx).edit().putBoolean("tab_bar_106", on).apply();
        _tabBar.setValue(Boolean.valueOf(on));
    }
}
