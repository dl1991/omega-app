package com.openminis.app.offload;

import android.content.ComponentName;
import android.content.Context;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.omegabot.core.ProactiveEngine;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.settings.SmsCodes;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MinisNotificationListenerService.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/openminis/app/offload/MinisNotificationListenerService;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "onListenerConnected", "", "onListenerDisconnected", "onNotificationPosted", "sbn", "Landroid/service/notification/StatusBarNotification;", "onNotificationRemoved", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisNotificationListenerService extends NotificationListenerService {
    public static final int $stable = 0;
    public static final String SETTINGS_ACTION = "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS";
    private static final String TAG = "NotifListener";
    private static volatile boolean connected;
    private static volatile MinisNotificationListenerService instance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, CountDownLatch> postedLatches = new ConcurrentHashMap<>();

    @Override // android.service.notification.NotificationListenerService
    public void onListenerConnected() {
        super.onListenerConnected();
        instance = this;
        connected = true;
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerDisconnected() {
        instance = null;
        connected = false;
        super.onListenerDisconnected();
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Companion companion = INSTANCE;
        String packageName = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String key = companion.postKey(packageName, sbn.getId());
        CountDownLatch countDownLatchRemove = postedLatches.remove(key);
        if (countDownLatchRemove != null) {
            countDownLatchRemove.countDown();
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            MinisNotificationListenerService minisNotificationListenerService = this;
            SmsCodes.INSTANCE.onNotification(sbn);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion4 = Result.INSTANCE;
            MinisNotificationListenerService $this$onNotificationPosted_u24lambda_u241 = this;
            ProactiveEngine.INSTANCE.onNotification($this$onNotificationPosted_u24lambda_u241, sbn);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion5 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
    }

    /* JADX INFO: compiled from: MinisNotificationListenerService.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0006\u0010\u0011\u001a\u00020\u0007J \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/offload/MinisNotificationListenerService$Companion;", "", "<init>", "()V", "TAG", "", "connected", "", "instance", "Lcom/openminis/app/offload/MinisNotificationListenerService;", "postedLatches", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CountDownLatch;", "postKey", "pkg", "id", "", "isConnected", "awaitPosted", "timeoutMs", "", "getActiveNotifications", "", "Landroid/service/notification/StatusBarNotification;", "()[Landroid/service/notification/StatusBarNotification;", "isEnabled", "context", "Landroid/content/Context;", "SETTINGS_ACTION", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String postKey(String pkg, int id) {
            return pkg + "#" + id;
        }

        public final boolean isConnected() {
            return MinisNotificationListenerService.connected;
        }

        public static /* synthetic */ boolean awaitPosted$default(Companion companion, String str, int i, long j, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                j = 2000;
            }
            return companion.awaitPosted(str, i, j);
        }

        public final boolean awaitPosted(String pkg, int id, long timeoutMs) throws InterruptedException {
            String key;
            Object[] $this$any$iv;
            int length;
            int i;
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            MinisNotificationListenerService minisNotificationListenerService = MinisNotificationListenerService.instance;
            if (minisNotificationListenerService == null) {
                AppLogger.INSTANCE.warning(MinisNotificationListenerService.TAG, "awaitPosted(" + pkg + "#" + id + ") called but listener not connected");
                return false;
            }
            try {
                try {
                    Object[] activeNotifications = minisNotificationListenerService.getActiveNotifications();
                    Intrinsics.checkNotNullExpressionValue(activeNotifications, "getActiveNotifications(...)");
                    Object[] $this$any$iv2 = activeNotifications;
                    int length2 = $this$any$iv2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            Object element$iv = $this$any$iv2[i2];
                            StatusBarNotification it = (StatusBarNotification) element$iv;
                            if (Intrinsics.areEqual(it.getPackageName(), pkg) && it.getId() == id) {
                                z2 = true;
                                break;
                            }
                            i2++;
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    if (z2) {
                        return true;
                    }
                    while (true) {
                        if (i < length) {
                            Object element$iv2 = $this$any$iv[i];
                            StatusBarNotification it2 = (StatusBarNotification) element$iv2;
                            if (Intrinsics.areEqual(it2.getPackageName(), pkg) && it2.getId() == id) {
                                z = true;
                                break;
                            }
                            i++;
                        } else {
                            z = false;
                            break;
                        }
                    }
                } catch (SecurityException e) {
                }
                Object[] activeNotifications2 = minisNotificationListenerService.getActiveNotifications();
                Intrinsics.checkNotNullExpressionValue(activeNotifications2, "getActiveNotifications(...)");
                $this$any$iv = activeNotifications2;
                length = $this$any$iv.length;
                i = 0;
                if (z) {
                    MinisNotificationListenerService.postedLatches.remove(key);
                    return true;
                }
            } catch (SecurityException e2) {
            }
            key = postKey(pkg, id);
            ConcurrentHashMap concurrentHashMap = MinisNotificationListenerService.postedLatches;
            final Function1 function1 = new Function1() { // from class: com.openminis.app.offload.MinisNotificationListenerService$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MinisNotificationListenerService.Companion.awaitPosted$lambda$2((String) obj);
                }
            };
            Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(key, new Function() { // from class: com.openminis.app.offload.MinisNotificationListenerService$Companion$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return MinisNotificationListenerService.Companion.awaitPosted$lambda$3(function1, obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "computeIfAbsent(...)");
            CountDownLatch latch = (CountDownLatch) objComputeIfAbsent;
            boolean ok = latch.await(timeoutMs, TimeUnit.MILLISECONDS);
            MinisNotificationListenerService.postedLatches.remove(key);
            if (!ok) {
                AppLogger.INSTANCE.warning(MinisNotificationListenerService.TAG, "awaitPosted(" + key + ") timed out after " + timeoutMs + "ms");
            }
            return ok;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CountDownLatch awaitPosted$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new CountDownLatch(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CountDownLatch awaitPosted$lambda$3(Function1 $tmp0, Object p0) {
            return (CountDownLatch) $tmp0.invoke(p0);
        }

        public final StatusBarNotification[] getActiveNotifications() {
            try {
                MinisNotificationListenerService minisNotificationListenerService = MinisNotificationListenerService.instance;
                if (minisNotificationListenerService != null) {
                    return minisNotificationListenerService.getActiveNotifications();
                }
                return null;
            } catch (SecurityException e) {
                return null;
            }
        }

        public final boolean isEnabled(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String pkg = context.getPackageName();
            String flat = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
            if (flat == null) {
                return false;
            }
            Iterable $this$any$iv = StringsKt.split$default((CharSequence) flat, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                String entry = (String) element$iv;
                ComponentName cn = ComponentName.unflattenFromString(entry);
                if (cn == null ? false : Intrinsics.areEqual(cn.getPackageName(), pkg)) {
                    return true;
                }
            }
            return false;
        }
    }
}
