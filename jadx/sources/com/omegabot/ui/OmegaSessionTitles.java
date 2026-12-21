package com.omegabot.ui;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/omegabot/ui/OmegaSessionTitles;", "", "<init>", "()V", "map", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "update", "", "m", "titleFor", "id", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaSessionTitles {
    public static final OmegaSessionTitles INSTANCE = new OmegaSessionTitles();
    private static final MutableStateFlow<Map<String, String>> map = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    public static final int $stable = 8;

    private OmegaSessionTitles() {
    }

    public final void update(Map<String, String> m) {
        Intrinsics.checkNotNullParameter(m, "m");
        map.setValue(m);
    }

    public final String titleFor(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String str = map.getValue().get(id);
        return str == null ? "后台会话" : str;
    }
}
