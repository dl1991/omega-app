package com.mibot.teach;

import androidx.core.app.NotificationCompat;
import com.mibot.core.teach.TeachObservation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachRuntime.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/teach/TeachRuntime;", "", "<init>", "()V", "wantsEvents", "", "blocksTasks", "offer", "", NotificationCompat.CATEGORY_EVENT, "Lcom/mibot/core/teach/TeachObservation;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachRuntime {
    public static final int $stable = 0;

    public final boolean wantsEvents() {
        return false;
    }

    public final boolean blocksTasks() {
        return false;
    }

    public final void offer(TeachObservation event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
