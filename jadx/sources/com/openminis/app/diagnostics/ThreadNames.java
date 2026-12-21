package com.openminis.app.diagnostics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceWatermark.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/openminis/app/diagnostics/ThreadNames;", "", "<init>", "()V", "PREFIX", "", "of", "component", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThreadNames {
    public static final int $stable = 0;
    public static final ThreadNames INSTANCE = new ThreadNames();
    public static final String PREFIX = "mn-";

    private ThreadNames() {
    }

    public final String of(String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return PREFIX + component;
    }
}
