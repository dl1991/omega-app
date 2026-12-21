package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: SandboxPackages.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"SANDBOX_PACKAGES", "", "", "getSANDBOX_PACKAGES", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SandboxPackagesKt {
    private static final List<String> SANDBOX_PACKAGES = CollectionsKt.listOf((Object[]) new String[]{"python3", "nodejs", "py3-pillow", "py3-pypdf", "tzdata"});

    public static final List<String> getSANDBOX_PACKAGES() {
        return SANDBOX_PACKAGES;
    }
}
