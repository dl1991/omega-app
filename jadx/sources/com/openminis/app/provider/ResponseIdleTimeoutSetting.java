package com.openminis.app.provider;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ResponseIdleTimeoutSetting.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eJ%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/provider/ResponseIdleTimeoutSetting;", "", "<init>", "()V", "DEFAULT_SECONDS", "", "MIN_SECONDS", "MAX_SECONDS", "PRESETS", "", "getPRESETS", "()Ljava/util/List;", "SOCKET_READ_DEFAULT_SECONDS", "PREFS", "", "clamp", "seconds", "key", "instanceId", "context", "Landroid/content/Context;", "set", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)V", "readTimeoutSeconds", "idleSeconds", "(I)Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponseIdleTimeoutSetting {
    public static final int DEFAULT_SECONDS = 120;
    public static final int MAX_SECONDS = 3600;
    public static final int MIN_SECONDS = 30;
    private static final String PREFS = "provider_response_idle_timeout";
    public static final int SOCKET_READ_DEFAULT_SECONDS = 600;
    public static final ResponseIdleTimeoutSetting INSTANCE = new ResponseIdleTimeoutSetting();
    private static final List<Integer> PRESETS = CollectionsKt.listOf((Object[]) new Integer[]{120, 300, 600, 1800, 3600});
    public static final int $stable = 8;

    private ResponseIdleTimeoutSetting() {
    }

    public final List<Integer> getPRESETS() {
        return PRESETS;
    }

    public final int clamp(int seconds) {
        return RangesKt.coerceIn(seconds, 30, 3600);
    }

    public final String key(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return "provider.responseIdleTimeout." + instanceId;
    }

    public final int seconds(Context context, String instanceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = instanceId;
        if (str == null || str.length() == 0) {
            return 120;
        }
        SharedPreferences p = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        if (p.contains(key(instanceId))) {
            return clamp(p.getInt(key(instanceId), 120));
        }
        return 120;
    }

    public final void set(Context context, String instanceId, Integer seconds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        SharedPreferences.Editor e = context.getApplicationContext().getSharedPreferences(PREFS, 0).edit();
        if (seconds == null || clamp(seconds.intValue()) == 120) {
            e.remove(key(instanceId));
        } else {
            e.putInt(key(instanceId), clamp(seconds.intValue()));
        }
        e.apply();
    }

    public final Integer readTimeoutSeconds(int idleSeconds) {
        if (idleSeconds > 600) {
            return Integer.valueOf(idleSeconds + 30);
        }
        return null;
    }
}
