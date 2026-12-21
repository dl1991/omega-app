package com.omegabot.ui;

import android.os.SystemClock;
import com.openminis.app.ui.components.ModelSearch;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: OmegaMotion.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013R:\u0010\u0004\u001a&\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\b0\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/omegabot/ui/OmegaEnterMemo;", "", "<init>", "()V", "seen", "", "", "kotlin.jvm.PlatformType", "", "getSeen$app_githubDebug", "()Ljava/util/Set;", "Ljava/util/Set;", "armedAt", "", "getArmedAt$app_githubDebug", "()J", "setArmedAt$app_githubDebug", "(J)V", "arm", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaEnterMemo {
    private static volatile long armedAt;
    public static final OmegaEnterMemo INSTANCE = new OmegaEnterMemo();
    private static final Set<String> seen = Collections.synchronizedSet(new HashSet());
    public static final int $stable = 8;

    private OmegaEnterMemo() {
    }

    public final Set<String> getSeen$app_githubDebug() {
        return seen;
    }

    public final long getArmedAt$app_githubDebug() {
        return armedAt;
    }

    public final void setArmedAt$app_githubDebug(long j) {
        armedAt = j;
    }

    public final void arm() {
        armedAt = SystemClock.uptimeMillis() + ((long) ModelSearch.SUBSTRING);
    }
}
