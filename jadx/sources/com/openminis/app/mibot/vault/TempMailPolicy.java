package com.openminis.app.mibot.vault;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.openminis.app.mibot.mail.MailRoutes;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoKey.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tJ\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0010\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/mibot/vault/TempMailPolicy;", "", "<init>", "()V", "rejected", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "allowed", "", "ctx", "Landroid/content/Context;", "setAllowed", "", "on", "", NotificationCompat.CATEGORY_SERVICE, "markRejected", "provider", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TempMailPolicy {
    public static final TempMailPolicy INSTANCE = new TempMailPolicy();
    private static final ConcurrentHashMap<String, Set<String>> rejected = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private TempMailPolicy() {
    }

    public final boolean allowed(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getSharedPreferences(MailRoutes.LEDGER, 0).getBoolean("recipes_use_temp", true);
    }

    public final void setAllowed(Context ctx, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.getSharedPreferences(MailRoutes.LEDGER, 0).edit().putBoolean("recipes_use_temp", on).apply();
    }

    public final Set<String> rejected(String service) {
        Intrinsics.checkNotNullParameter(service, "service");
        Set<String> set = rejected.get(service);
        return set == null ? SetsKt.emptySet() : set;
    }

    public final void markRejected(String service, String provider) {
        Set<String> setPutIfAbsent;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(provider, "provider");
        ConcurrentMap $this$getOrPut$iv = rejected;
        Set<String> linkedHashSet = $this$getOrPut$iv.get(service);
        if (linkedHashSet == null && (setPutIfAbsent = $this$getOrPut$iv.putIfAbsent(service, (linkedHashSet = new LinkedHashSet()))) != null) {
            linkedHashSet = setPutIfAbsent;
        }
        linkedHashSet.add(provider);
    }
}
