package com.openminis.app.ui.settings;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: AddProviderScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/settings/SaveOnce;", "", "<init>", "()V", "claimed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "claim", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveOnce {
    public static final int $stable = 8;
    private final AtomicBoolean claimed = new AtomicBoolean(false);

    public final boolean claim() {
        return this.claimed.compareAndSet(false, true);
    }
}
