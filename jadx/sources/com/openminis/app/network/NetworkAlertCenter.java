package com.openminis.app.network;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.logging.AppLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: NetworkAlertCenter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005J\u001d\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020&H\u0000¢\u0006\u0002\b'J\u0006\u0010(\u001a\u00020!J\b\u0010)\u001a\u0004\u0018\u00010\nJ\u000e\u0010*\u001a\u00020!2\u0006\u0010%\u001a\u00020&J\u0018\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0011H\u0002J\r\u0010.\u001a\u00020!H\u0000¢\u0006\u0002\b/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u00100\tX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u00100\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R*\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u001ej\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0007`\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/openminis/app/network/NetworkAlertCenter;", "", "<init>", "()V", "TAG", "", "SNOOZE_MS", "", "_banner", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/network/NetworkAlertEvent;", "banner", "Lkotlinx/coroutines/flow/StateFlow;", "getBanner", "()Lkotlinx/coroutines/flow/StateFlow;", "_failing", "", "Lcom/openminis/app/network/NetworkAlertEvent$Subject;", "failing", "getFailing", "isOnline", "Lkotlin/Function0;", "", "()Lkotlin/jvm/functions/Function0;", "setOnline", "(Lkotlin/jvm/functions/Function0;)V", MainScreenWatch.KEY_NOW, "getNow", "setNow", "snoozedUntil", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "ingest", "", "line", "handle", "e", "s", "Lcom/openminis/app/network/NetworkSettings;", "handle$app_githubDebug", "dismissBanner", "takeBanner", "prune", "inUse", "subject", "describe", "resetForTest", "resetForTest$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkAlertCenter {
    public static final long SNOOZE_MS = 1800000;
    private static final String TAG = "Network";
    public static final NetworkAlertCenter INSTANCE = new NetworkAlertCenter();
    private static final MutableStateFlow<NetworkAlertEvent> _banner = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<NetworkAlertEvent> banner = FlowKt.asStateFlow(_banner);
    private static final MutableStateFlow<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> _failing = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> failing = FlowKt.asStateFlow(_failing);
    private static volatile Function0<Boolean> isOnline = new Function0() { // from class: com.openminis.app.network.NetworkAlertCenter$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(NetworkAlertCenter.isOnline$lambda$0());
        }
    };
    private static volatile Function0<Long> now = NetworkAlertCenter$now$1.INSTANCE;
    private static final HashMap<NetworkAlertEvent.Subject, Long> snoozedUntil = new HashMap<>();
    public static final int $stable = 8;

    private NetworkAlertCenter() {
    }

    public final StateFlow<NetworkAlertEvent> getBanner() {
        return banner;
    }

    public final StateFlow<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> getFailing() {
        return failing;
    }

    public final Function0<Boolean> isOnline() {
        return isOnline;
    }

    public final void setOnline(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        isOnline = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isOnline$lambda$0() {
        return true;
    }

    public final Function0<Long> getNow() {
        return now;
    }

    public final void setNow(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        now = function0;
    }

    public final void ingest(String line) {
        NetworkAlertEvent it;
        Intrinsics.checkNotNullParameter(line, "line");
        if ((StringsKt.contains$default((CharSequence) line, (CharSequence) "[Net][Alert]", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) line, (CharSequence) "[Net][Recovered]", false, 2, (Object) null)) && (it = NetworkAlertEvent.INSTANCE.parse(line)) != null) {
            INSTANCE.handle$app_githubDebug(it, NetworkHub.INSTANCE.getSettings().getValue());
        }
    }

    public final synchronized void handle$app_githubDebug(NetworkAlertEvent e, NetworkSettings s) {
        Map<NetworkAlertEvent.Subject, NetworkAlertEvent> value;
        Map<NetworkAlertEvent.Subject, NetworkAlertEvent> value2;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(s, "s");
        if (e.getRecovered()) {
            MutableStateFlow<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> mutableStateFlow = _failing;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, MapsKt.minus(value2, e.getSubject())));
            NetworkAlertEvent value3 = _banner.getValue();
            if (Intrinsics.areEqual(value3 != null ? value3.getSubject() : null, e.getSubject())) {
                _banner.setValue(null);
            }
            AppLogger.INSTANCE.info("Network", "[Net][Alert] " + describe(e.getSubject()) + " works again - banner cleared");
            return;
        }
        if (inUse(e.getSubject(), s)) {
            MutableStateFlow<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> mutableStateFlow2 = _failing;
            do {
                value = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(e.getSubject(), e))));
            if (!isOnline.invoke().booleanValue()) {
                AppLogger.INSTANCE.info("Network", "[Net][Alert] " + describe(e.getSubject()) + " failed " + e.getFailures() + "x while the device is offline - no banner");
                return;
            }
            Long l = snoozedUntil.get(e.getSubject());
            if ((l != null ? l.longValue() : 0L) > now.invoke().longValue()) {
                AppLogger.INSTANCE.info("Network", "[Net][Alert] " + describe(e.getSubject()) + " failed " + e.getFailures() + "x - banner dismissed earlier, not shown again yet");
            } else {
                AppLogger.INSTANCE.warning("Network", "[Net][Alert] " + describe(e.getSubject()) + " failed " + e.getFailures() + "x in a row (stage=" + e.getStage() + " class=" + e.getFailureClass() + ") - showing banner");
                _banner.setValue(e);
            }
        }
    }

    public final synchronized void dismissBanner() {
        NetworkAlertEvent b = _banner.getValue();
        if (b == null) {
            return;
        }
        snoozedUntil.put(b.getSubject(), Long.valueOf(now.invoke().longValue() + 1800000));
        _banner.setValue(null);
    }

    public final synchronized NetworkAlertEvent takeBanner() {
        NetworkAlertEvent value;
        value = _banner.getValue();
        NetworkAlertEvent networkAlertEvent = value;
        _banner.setValue(null);
        return value;
    }

    public final synchronized void prune(NetworkSettings s) {
        Map<NetworkAlertEvent.Subject, NetworkAlertEvent> value;
        LinkedHashMap result$iv;
        Intrinsics.checkNotNullParameter(s, "s");
        MutableStateFlow<Map<NetworkAlertEvent.Subject, NetworkAlertEvent>> mutableStateFlow = _failing;
        do {
            value = mutableStateFlow.getValue();
            result$iv = new LinkedHashMap();
            for (Map.Entry<NetworkAlertEvent.Subject, NetworkAlertEvent> entry : value.entrySet()) {
                if (INSTANCE.inUse(entry.getKey(), s)) {
                    result$iv.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, result$iv));
        NetworkAlertEvent it = _banner.getValue();
        if (it != null && !INSTANCE.inUse(it.getSubject(), s)) {
            _banner.setValue(null);
        }
    }

    private final boolean inUse(NetworkAlertEvent.Subject subject, NetworkSettings s) {
        boolean z;
        if (!(subject instanceof NetworkAlertEvent.Subject.Proxy)) {
            if (Intrinsics.areEqual(subject, NetworkAlertEvent.Subject.Tailscale.INSTANCE)) {
                return s.getNodeWanted();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (s.getForceDirect()) {
            return false;
        }
        Iterable $this$any$iv = s.getProxies();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            for (Object element$iv : $this$any$iv) {
                ProxyServer it = (ProxyServer) element$iv;
                if (Intrinsics.areEqual(it.getId(), ((NetworkAlertEvent.Subject.Proxy) subject).getId())) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    private final String describe(NetworkAlertEvent.Subject subject) {
        if (subject instanceof NetworkAlertEvent.Subject.Proxy) {
            return "proxy " + StringsKt.take(((NetworkAlertEvent.Subject.Proxy) subject).getId(), 8);
        }
        if (Intrinsics.areEqual(subject, NetworkAlertEvent.Subject.Tailscale.INSTANCE)) {
            return "tailscale";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final synchronized void resetForTest$app_githubDebug() {
        _banner.setValue(null);
        _failing.setValue(MapsKt.emptyMap());
        snoozedUntil.clear();
        isOnline = new Function0() { // from class: com.openminis.app.network.NetworkAlertCenter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NetworkAlertCenter.resetForTest$lambda$9());
            }
        };
        now = NetworkAlertCenter$resetForTest$2.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resetForTest$lambda$9() {
        return true;
    }
}
