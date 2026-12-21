package com.openminis.app.network;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.MainActivity;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.codec.language.Soundex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkHub.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\tJ\u001a\u00103\u001a\u0002012\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001005J\u001c\u00106\u001a\u00020-2\b\b\u0002\u00107\u001a\u00020\u001a2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0005J\"\u00109\u001a\u0002012\u0006\u0010:\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010;\u001a\u000201H\u0002J\u0010\u0010<\u001a\u0002012\u0006\u0010=\u001a\u00020\u0016H\u0002J\b\u0010>\u001a\u000201H\u0002J\u0006\u0010@\u001a\u000201J\u0006\u0010A\u001a\u000201J\u0006\u0010B\u001a\u000201J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0010H\u0002J\u001d\u0010E\u001a\u00020F2\u0006\u0010D\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u001aH\u0000¢\u0006\u0002\bGJ\u001d\u0010H\u001a\u00020F2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0005H\u0000¢\u0006\u0002\bLJ\u0006\u0010M\u001a\u000201J\u0006\u0010N\u001a\u000201J\u0006\u0010O\u001a\u000201J\r\u0010V\u001a\u000201H\u0000¢\u0006\u0002\bWJ\u000e\u0010X\u001a\u0002012\u0006\u00108\u001a\u00020\u0005J\u0006\u0010Y\u001a\u000201J\u0006\u0010Z\u001a\u000201J\u0018\u0010[\u001a\u0002012\u0006\u0010\\\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0005J\u000e\u0010]\u001a\u0002012\u0006\u0010^\u001a\u00020\u0005J\u0018\u0010_\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020\u00052\b\b\u0002\u0010D\u001a\u00020\u0010J\u000e\u0010`\u001a\u0002012\u0006\u0010^\u001a\u00020\u0005J\u000e\u0010d\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u0005J \u0010e\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00052\b\b\u0002\u0010f\u001a\u00020\u0005J\u000e\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020\u0005J\u0016\u0010j\u001a\u0002012\u0006\u0010k\u001a\u00020h2\u0006\u0010i\u001a\u00020\u0005J\u0006\u0010l\u001a\u000201J\u0006\u0010m\u001a\u000201J\u000e\u0010n\u001a\u000201H\u0086@¢\u0006\u0002\u0010oR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010/\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b/\u0010)R\u0010\u0010?\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010SR\u0019\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\bb\u0010c¨\u0006p"}, d2 = {"Lcom/openminis/app/network/NetworkHub;", "", "<init>", "()V", "TAG", "", "HEALTH_INTERVAL_MS", "", "appContext", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "serial", "Lkotlinx/coroutines/CoroutineDispatcher;", "_settings", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/network/NetworkSettings;", Routes.SETTINGS, "Lkotlinx/coroutines/flow/StateFlow;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "_tailscale", "Lcom/openminis/app/network/TailscaleStatus;", "tailscale", "getTailscale", "nodeUp", "", "_entryPort", "", "entryPort", "getEntryPort", "_lastError", "lastError", "getLastError", "_applying", "applying", "getApplying", "applyGeneration", "Ljava/util/concurrent/atomic/AtomicInteger;", "nodeTouched", "getNodeTouched", "()Z", "entryTouched", "getEntryTouched", "pollJob", "Lkotlinx/coroutines/Job;", "pollers", "isInitialized", "init", "", "context", "update", "change", "Lkotlin/Function1;", "apply", "restartNode", "authKey", "applyNow", "generation", "refreshStatusNow", "publishStatus", NotificationCompat.CATEGORY_STATUS, "regateTailnet", "healthJob", "onForeground", "onBackground", "verifyEntry", "hostname", "s", "routingConfig", "Lorg/json/JSONObject;", "routingConfig$app_githubDebug", "upstreamJson", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/network/ProxyServer;", HintConstants.AUTOFILL_HINT_PASSWORD, "upstreamJson$app_githubDebug", "refreshStatus", "startPolling", "stopPolling", "browserLogin", "Lcom/openminis/app/network/TailscaleLoginFlow;", "getBrowserLogin", "()Lcom/openminis/app/network/TailscaleLoginFlow;", "browserLogin$delegate", "Lkotlin/Lazy;", "bringAppForward", "bringAppForward$app_githubDebug", "login", "logout", "clearTailscale", "saveProxy", "proxy", "deleteProxy", "id", "proxyInUse", "stopUsingProxy", "pendingProxyEditor", "getPendingProxyEditor", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "proxyPassword", "testProxy", "target", "providerRoute", "Lcom/openminis/app/network/NetworkRoute;", "instanceId", "setProviderRoute", "route", "restoreDirect", "resume", "awaitIdle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkHub {
    public static final long HEALTH_INTERVAL_MS = 30000;
    private static final String TAG = "Network";
    private static final MutableStateFlow<NetworkSettings> _settings;
    private static final MutableStateFlow<TailscaleStatus> _tailscale;
    private static Context appContext;
    private static Job healthJob;
    private static volatile boolean nodeUp;
    private static Job pollJob;
    private static int pollers;
    private static final StateFlow<NetworkSettings> settings;
    private static final StateFlow<TailscaleStatus> tailscale;
    public static final NetworkHub INSTANCE = new NetworkHub();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final CoroutineDispatcher serial = CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, null, 2, null);
    private static final MutableStateFlow<Integer> _entryPort = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<Integer> entryPort = FlowKt.asStateFlow(_entryPort);
    private static final MutableStateFlow<String> _lastError = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> lastError = FlowKt.asStateFlow(_lastError);
    private static final MutableStateFlow<Boolean> _applying = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> applying = FlowKt.asStateFlow(_applying);
    private static final AtomicInteger applyGeneration = new AtomicInteger(0);

    /* JADX INFO: renamed from: browserLogin$delegate, reason: from kotlin metadata */
    private static final Lazy browserLogin = LazyKt.lazy(new Function0() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetworkHub.browserLogin_delegate$lambda$24();
        }
    });
    private static final MutableStateFlow<String> pendingProxyEditor = StateFlowKt.MutableStateFlow(null);
    public static final int $stable = 8;

    private NetworkHub() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z = false;
        String str = null;
        String str2 = null;
        List list = null;
        _settings = StateFlowKt.MutableStateFlow(new NetworkSettings(z, str, false, (String) null, str2, (Map) null, list, (Map) null, false, false, false, 2047, (DefaultConstructorMarker) null));
        settings = FlowKt.asStateFlow(_settings);
        _tailscale = StateFlowKt.MutableStateFlow(new TailscaleStatus(z, str, null, null == true ? 1 : 0, str2, null == true ? 1 : 0, list, null == true ? 1 : 0, null, 511, null));
        tailscale = FlowKt.asStateFlow(_tailscale);
    }

    public final StateFlow<NetworkSettings> getSettings() {
        return settings;
    }

    public final StateFlow<TailscaleStatus> getTailscale() {
        return tailscale;
    }

    public final StateFlow<Integer> getEntryPort() {
        return entryPort;
    }

    public final StateFlow<String> getLastError() {
        return lastError;
    }

    public final StateFlow<Boolean> getApplying() {
        return applying;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getNodeTouched() {
        return TailscaleNode.INSTANCE.getNodeTouched();
    }

    private final boolean getEntryTouched() {
        return TailscaleNode.INSTANCE.getEntryTouched();
    }

    public final boolean isInitialized() {
        return appContext != null;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInitialized()) {
            return;
        }
        appContext = context.getApplicationContext();
        final Handler main = new Handler(Looper.getMainLooper());
        NetworkRuntime.INSTANCE.addListener(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.init$lambda$1(main, (NetworkRuntime.Snapshot) obj);
            }
        });
        NetworkShellEnvironment.INSTANCE.watchRuntime(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.init$lambda$2((Set) obj);
            }
        });
        NetworkRuntime.INSTANCE.addListener(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.init$lambda$3((NetworkRuntime.Snapshot) obj);
            }
        });
        ShellTransparentNet shellTransparentNet = ShellTransparentNet.INSTANCE;
        Context context2 = appContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context2 = null;
        }
        shellTransparentNet.init(context2);
        Context context3 = appContext;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context3 = null;
        }
        Object systemService = context3.getSystemService("connectivity");
        final ConnectivityManager cm = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        NetworkAlertCenter.INSTANCE.setOnline(new Function0() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NetworkHub.init$lambda$5(cm));
            }
        });
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass5(null), 3, null);
        NetworkStatusMonitor.INSTANCE.start(settings);
        NetworkSettingsStore networkSettingsStore = NetworkSettingsStore.INSTANCE;
        Context context4 = appContext;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context4 = null;
        }
        NetworkSettings s = networkSettingsStore.load(context4);
        _settings.setValue(s);
        if (s.getNodeWanted() || s.getNeedsEntry()) {
            AppLogger.INSTANCE.info("Network", "[Net][Session] bootstrap: tailscale=" + s.getTailscaleEnabled() + " default=" + s.getDefaultRoute() + " proxies=" + s.getProxies().size() + " forceDirect=" + s.getForceDirect());
            apply$default(this, false, null, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$1(Handler $main, final NetworkRuntime.Snapshot snap) {
        Intrinsics.checkNotNullParameter(snap, "snap");
        $main.post(new Runnable() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                NetworkHub.init$lambda$1$lambda$0(snap);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1$lambda$0(NetworkRuntime.Snapshot $snap) {
        WebViewNetworkProxy.INSTANCE.apply($snap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$2(Set cleared) {
        Intrinsics.checkNotNullParameter(cleared, "cleared");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new NetworkHub$init$2$1(cleared, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$3(NetworkRuntime.Snapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new NetworkHub$init$3$1(null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean init$lambda$5(ConnectivityManager $cm) {
        Object objM13175constructorimpl;
        NetworkCapabilities networkCapabilities;
        NetworkHub networkHub = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z = false;
            if ($cm != null && (networkCapabilities = $cm.getNetworkCapabilities($cm.getActiveNetwork())) != null && networkCapabilities.hasCapability(12)) {
                z = true;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = true;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$init$5, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$init$5", f = "NetworkHub.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (NetworkHub.INSTANCE.getSettings().collect(new FlowCollector() { // from class: com.openminis.app.network.NetworkHub.init.5.1
                        public final Object emit(NetworkSettings it, Continuation<? super Unit> continuation) {
                            NetworkAlertCenter.INSTANCE.prune(it);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((NetworkSettings) value, (Continuation<? super Unit>) $completion);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void update(Function1<? super NetworkSettings, NetworkSettings> change) {
        Intrinsics.checkNotNullParameter(change, "change");
        NetworkSettings old = _settings.getValue();
        NetworkSettings next = change.invoke(old);
        if (Intrinsics.areEqual(next, old)) {
            return;
        }
        boolean restartNode = !Intrinsics.areEqual(next.getHostname(), old.getHostname()) && next.getNodeWanted() && old.getNodeWanted();
        _settings.setValue(next);
        NetworkSettingsStore networkSettingsStore = NetworkSettingsStore.INSTANCE;
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        networkSettingsStore.save(context, next);
        apply$default(this, restartNode, null, 2, null);
    }

    public static /* synthetic */ Job apply$default(NetworkHub networkHub, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return networkHub.apply(z, str);
    }

    public final Job apply(boolean restartNode, String authKey) {
        int generation = applyGeneration.incrementAndGet();
        _applying.setValue(true);
        return BuildersKt__Builders_commonKt.launch$default(scope, serial, null, new AnonymousClass1(generation, restartNode, authKey, null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$apply$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$apply$1", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $authKey;
        final /* synthetic */ int $generation;
        final /* synthetic */ boolean $restartNode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, boolean z, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$generation = i;
            this.$restartNode = z;
            this.$authKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$generation, this.$restartNode, this.$authKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    NetworkHub.INSTANCE.applyNow(this.$generation, this.$restartNode, this.$authKey);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyNow(int generation, boolean restartNode, String authKey) {
        Object objM13175constructorimpl;
        TailscaleStatus status;
        String str;
        Object objM13175constructorimpl2;
        NetworkSettings s = _settings.getValue();
        String failure = null;
        boolean nodeUp2 = false;
        if (s.getNodeWanted()) {
            if (restartNode || authKey != null) {
                try {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        NetworkHub networkHub = this;
                        TailscaleNode.INSTANCE.stop();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Exception e) {
                        TailscaleNode tailscaleNode = TailscaleNode.INSTANCE;
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Intrinsics.checkNotNull(message);
                        failure = "Tailscale: " + tailscaleNode.redact(message);
                        AppLogger.INSTANCE.error("Network", "[Net][TS] apply failed: " + failure + " (non-tailnet traffic is unaffected)");
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            TailscaleNode tailscaleNode2 = TailscaleNode.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            tailscaleNode2.start(context, authKey, hostname(s));
            TailscaleNode.INSTANCE.setAcceptRoutes(s.getAcceptRoutes());
            try {
                Result.Companion companion3 = Result.INSTANCE;
                NetworkHub networkHub2 = this;
                TailscaleNode tailscaleNode3 = TailscaleNode.INSTANCE;
                String exitNodeIP = s.getExitNodeIP();
                if (exitNodeIP == null) {
                    exitNodeIP = "";
                }
                tailscaleNode3.setExitNode(exitNodeIP);
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
            if (it != null) {
                AppLogger.INSTANCE.warning("Network", "[Net][TS] exit node not applied: " + it.getMessage());
            }
            nodeUp2 = true;
        } else if (getNodeTouched()) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                NetworkHub networkHub3 = this;
                TailscaleNode.INSTANCE.stop();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
        }
        Integer port = null;
        Integer httpPort = null;
        String password = "";
        if (s.getNeedsEntry()) {
            try {
                TailscaleNode.Entry r = TailscaleNode.INSTANCE.configureEntry(routingConfig$app_githubDebug(s, nodeUp2));
                port = Integer.valueOf(r.getPort());
                httpPort = r.getHttpPort();
                password = r.getPassword();
            } catch (Exception e2) {
                String message2 = e2.getMessage();
                if (message2 == null) {
                    message2 = e2.getClass().getSimpleName();
                }
                String msg = "Local entry: " + message2;
                failure = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{failure, msg}), ReadableCore.clauseSeparatorKey, null, null, 0, null, null, 62, null);
                AppLogger.INSTANCE.error("Network", "[Net][Entry] configure failed: " + msg + " -> direct routes go direct, proxy / tailscale routes are blocked until it works");
            }
        } else if (getEntryTouched()) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                NetworkHub networkHub4 = this;
                TailscaleNode.INSTANCE.stopEntry();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
        }
        if (getNodeTouched()) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                NetworkHub networkHub5 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(TailscaleStatus.INSTANCE.parse(TailscaleNode.INSTANCE.status()));
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th5));
            }
            TailscaleStatus tailscaleStatus = new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null);
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = tailscaleStatus;
            }
            status = (TailscaleStatus) objM13175constructorimpl;
        } else {
            status = new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null);
        }
        if (generation != applyGeneration.get()) {
            return;
        }
        _entryPort.setValue(port);
        _lastError.setValue(failure);
        _tailscale.setValue(status);
        _applying.setValue(false);
        nodeUp = nodeUp2;
        NetworkRuntime.INSTANCE.publish(new NetworkRuntime.Snapshot(port, httpPort, password, nodeUp2 && status.getTailnetUsable(), s.getDefaultRoute(), s.getTagRoutes(), 0, s.getNeedsEntry() && port == null, 64, null));
        AppLogger appLogger = AppLogger.INSTANCE;
        boolean tailscaleEnabled = s.getTailscaleEnabled();
        if (nodeUp2) {
            String backendState = status.getBackendState();
            if (backendState.length() == 0) {
                backendState = "started";
            }
            str = backendState;
        } else {
            str = "off";
        }
        appLogger.info("Network", "[Net][Session] applied tailscale=" + tailscaleEnabled + "(" + str + ") entry=" + (port != null ? port : "off") + " default=" + s.getDefaultRoute() + " proxies=" + s.getProxies().size() + " forceDirect=" + s.getForceDirect());
        ShellTransparentNet.INSTANCE.sync("apply");
        if (nodeUp2) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass7(generation, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$applyNow$7, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$applyNow$7", f = "NetworkHub.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $generation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(int i, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$generation = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.$generation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.$generation == NetworkHub.applyGeneration.get()) {
                NetworkHub.INSTANCE.refreshStatusNow();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshStatusNow() {
        Object objM13175constructorimpl;
        if (getNodeTouched()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                NetworkHub networkHub = this;
                objM13175constructorimpl = Result.m13175constructorimpl(TailscaleStatus.INSTANCE.parse(TailscaleNode.INSTANCE.status()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            TailscaleStatus tailscaleStatus = new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null);
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = tailscaleStatus;
            }
            publishStatus((TailscaleStatus) objM13175constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishStatus(TailscaleStatus status) {
        TailscaleStatus prev = _tailscale.getValue();
        boolean before = prev.getTailnetUsable();
        _tailscale.setValue(status);
        if (!Intrinsics.areEqual(prev.getBackendState(), status.getBackendState()) || prev.getRunning() != status.getRunning()) {
            ShellTransparentNet shellTransparentNet = ShellTransparentNet.INSTANCE;
            String backendState = status.getBackendState();
            if (backendState.length() == 0) {
                backendState = "-";
            }
            shellTransparentNet.sync("tailscale " + ((Object) backendState));
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16542(null), 3, null);
        }
        if (before == status.getTailnetUsable()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, serial, null, new C16553(null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$publishStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$publishStatus$2", f = "NetworkHub.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
    static final class C16542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16542(Continuation<? super C16542> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16542(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(AndroidScreen.SPILL_WINDOW_MS, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ShellTransparentNet.INSTANCE.sync("tailscale settled");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$publishStatus$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$publishStatus$3", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16553 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16553(Continuation<? super C16553> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16553(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16553) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    NetworkHub.INSTANCE.regateTailnet();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void regateTailnet() {
        TailscaleStatus status = _tailscale.getValue();
        boolean want = nodeUp && status.getTailnetUsable();
        NetworkRuntime.Snapshot cur = NetworkRuntime.INSTANCE.getSnapshot();
        if (cur.getTailscaleEnabled() == want) {
            return;
        }
        AppLogger appLogger = AppLogger.INSTANCE;
        String str = want ? "reachable" : "NOT reachable";
        String backendState = status.getBackendState();
        if (backendState.length() == 0) {
            backendState = "-";
        }
        appLogger.info("Network", "[Net][TS] tailnet " + str + " (state=" + ((Object) backendState) + " running=" + status.getRunning() + ") -> direct-routed traffic " + (want ? "goes through the local entry again" : "no longer goes through the local entry"));
        NetworkRuntime.INSTANCE.publish(NetworkRuntime.Snapshot.copy$default(cur, null, null, null, want, null, null, 0, false, 247, null));
    }

    public final synchronized void onForeground() {
        NetworkStatusMonitor.INSTANCE.onForeground();
        verifyEntry();
        if (healthJob != null) {
            return;
        }
        healthJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16531(null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$onForeground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$onForeground$1", f = "NetworkHub.kt", i = {0}, l = {343}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C16531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16531(Continuation<? super C16531> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16531 c16531 = new C16531(continuation);
            c16531.L$0 = obj;
            return c16531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0036 -> B:13:0x0039). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                switch(r1) {
                    case 0: goto L1a;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L11:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                r2 = r6
                goto L39
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                r2 = r6
            L22:
                boolean r3 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r3 == 0) goto L3f
                r3 = r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r2.L$0 = r1
                r4 = 1
                r2.label = r4
                r4 = 30000(0x7530, double:1.4822E-319)
                java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
                if (r3 != r0) goto L39
                return r0
            L39:
                com.openminis.app.network.NetworkHub r3 = com.openminis.app.network.NetworkHub.INSTANCE
                r3.verifyEntry()
                goto L22
            L3f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.network.NetworkHub.C16531.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final synchronized void onBackground() {
        NetworkStatusMonitor.INSTANCE.onBackground();
        Job job = healthJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        healthJob = null;
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$verifyEntry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$verifyEntry$1", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16581(Continuation<? super C16581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    NetworkHub.INSTANCE.refreshStatusNow();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void verifyEntry() {
        if (nodeUp) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16581(null), 3, null);
        }
        ShellTransparentNet.INSTANCE.sync("health");
        if (getEntryTouched() && _entryPort.getValue() != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, serial, null, new C16592(null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$verifyEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$verifyEntry$2", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16592(Continuation<? super C16592> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16592 c16592 = new C16592(continuation);
            c16592.L$0 = obj;
            return c16592;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0044  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        JSONObject h = TailscaleNode.INSTANCE.health();
                        if (h.optBoolean("alive")) {
                            String strOptString = h.optString("httpAddr");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            z = true;
                            if (!(strOptString.length() > 0)) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(z));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = boolBoxBoolean;
                    }
                    boolean listening = ((Boolean) objM13175constructorimpl).booleanValue();
                    if (!listening) {
                        AppLogger.INSTANCE.warning("Network", "[Net][Entry] entry on " + NetworkHub._entryPort.getValue() + " is not listening -> proxy / tailscale routes blocked, direct routes direct, until it restarts");
                        NetworkRuntime.INSTANCE.publish(NetworkRuntime.Snapshot.copy$default(NetworkRuntime.INSTANCE.getSnapshot(), null, null, "", false, null, null, 0, true, 120, null));
                        NetworkHub.INSTANCE.applyNow(NetworkHub.applyGeneration.incrementAndGet(), false, null);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final String hostname(NetworkSettings s) {
        String hostname = s.getHostname();
        if (StringsKt.isBlank(hostname)) {
            hostname = "minis-android";
        }
        String raw = hostname;
        CharSequence lowerCase = raw.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        CharSequence $this$map$iv = lowerCase;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length());
        int i = 0;
        while (true) {
            int length = $this$map$iv.length();
            char c = Soundex.SILENT_MARKER;
            if (i >= length) {
                break;
            }
            char item$iv$iv = $this$map$iv.charAt(i);
            if (Character.isLetterOrDigit(item$iv$iv) && item$iv$iv < 128) {
                c = item$iv$iv;
            }
            destination$iv$iv.add(Character.valueOf(c));
            i++;
        }
        String name = StringsKt.trim(CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, null, 62, null), Soundex.SILENT_MARKER);
        String str = name;
        if (str.length() == 0) {
            str = "minis";
        }
        return StringsKt.take(str, 63);
    }

    public final JSONObject routingConfig$app_githubDebug(NetworkSettings s, boolean tailscale2) throws JSONException {
        Intrinsics.checkNotNullParameter(s, "s");
        JSONObject $this$routingConfig_u24lambda_u2420 = new JSONObject();
        $this$routingConfig_u24lambda_u2420.put("defaultRoute", s.getDefaultRoute());
        $this$routingConfig_u24lambda_u2420.put("tags", new JSONObject(s.getTagRoutes()));
        JSONArray $this$routingConfig_u24lambda_u2420_u24lambda_u2419 = new JSONArray();
        for (ProxyServer p : s.getProxies()) {
            NetworkHub networkHub = INSTANCE;
            NetworkSecrets networkSecrets = NetworkSecrets.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            $this$routingConfig_u24lambda_u2420_u24lambda_u2419.put(networkHub.upstreamJson$app_githubDebug(p, networkSecrets.password(context, p.getId())));
        }
        Unit unit = Unit.INSTANCE;
        $this$routingConfig_u24lambda_u2420.put("upstreams", $this$routingConfig_u24lambda_u2420_u24lambda_u2419);
        $this$routingConfig_u24lambda_u2420.put("tailscale", tailscale2);
        if (s.getExitNodeDNS()) {
            $this$routingConfig_u24lambda_u2420.put("exitNodeDNS", true);
        }
        return $this$routingConfig_u24lambda_u2420;
    }

    public final JSONObject upstreamJson$app_githubDebug(ProxyServer p, String password) throws JSONException {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(password, "password");
        JSONObject $this$upstreamJson_u24lambda_u2421 = new JSONObject();
        $this$upstreamJson_u24lambda_u2421.put("id", p.getId());
        $this$upstreamJson_u24lambda_u2421.put(HintConstants.AUTOFILL_HINT_NAME, p.getDisplayName());
        $this$upstreamJson_u24lambda_u2421.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, p.getKind());
        $this$upstreamJson_u24lambda_u2421.put("host", p.getHost());
        $this$upstreamJson_u24lambda_u2421.put("port", p.getPort());
        $this$upstreamJson_u24lambda_u2421.put(HintConstants.AUTOFILL_HINT_USERNAME, p.getUsername());
        $this$upstreamJson_u24lambda_u2421.put(HintConstants.AUTOFILL_HINT_PASSWORD, password);
        $this$upstreamJson_u24lambda_u2421.put("bypass", new JSONArray((Collection) p.getBypass()));
        return $this$upstreamJson_u24lambda_u2421;
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$refreshStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$refreshStatus$1", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16561(Continuation<? super C16561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16561(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    NetworkHub.INSTANCE.refreshStatusNow();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void refreshStatus() {
        if (getNodeTouched()) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16561(null), 3, null);
        }
    }

    public final synchronized void startPolling() {
        pollers++;
        if (pollJob != null) {
            return;
        }
        pollJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C16571(null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$startPolling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$startPolling$1", f = "NetworkHub.kt", i = {0}, l = {423}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C16571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16571(Continuation<? super C16571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16571 c16571 = new C16571(continuation);
            c16571.L$0 = obj;
            return c16571;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$launch = (CoroutineScope) this.L$0;
                    break;
                case 1:
                    $this$launch = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (CoroutineScopeKt.isActive($this$launch)) {
                NetworkHub.INSTANCE.refreshStatusNow();
                this.L$0 = $this$launch;
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final synchronized void stopPolling() {
        pollers = RangesKt.coerceAtLeast(pollers - 1, 0);
        if (pollers == 0) {
            Job job = pollJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            pollJob = null;
        }
    }

    public final TailscaleLoginFlow getBrowserLogin() {
        return (TailscaleLoginFlow) browserLogin.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TailscaleLoginFlow browserLogin_delegate$lambda$24() {
        return new TailscaleLoginFlow(scope, new Function0() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NetworkHub.browserLogin_delegate$lambda$24$lambda$23();
            }
        }, new NetworkHub$browserLogin$2$2(INSTANCE), new NetworkHub$browserLogin$2$3(INSTANCE), new NetworkHub$browserLogin$2$4(null), 0L, 0L, 0L, 0L, null, 992, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TailscaleStatus browserLogin_delegate$lambda$24$lambda$23() {
        Object objM13175constructorimpl;
        if (!INSTANCE.getNodeTouched()) {
            return new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null);
        }
        NetworkHub networkHub = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(TailscaleStatus.INSTANCE.parse(TailscaleNode.INSTANCE.status()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        TailscaleStatus tailscaleStatus = new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null);
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = tailscaleStatus;
        }
        return (TailscaleStatus) objM13175constructorimpl;
    }

    public final void bringAppForward$app_githubDebug() {
        Object objM13175constructorimpl;
        Context context = appContext;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class).addFlags(872415232);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            NetworkHub networkHub = this;
            Context context3 = appContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
            } else {
                context2 = context3;
            }
            context2.startActivity(intent);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning("Network", "[Net][TS] login: could not bring the app back: " + it.getClass().getSimpleName());
        }
    }

    public final void login(String authKey) {
        Intrinsics.checkNotNullParameter(authKey, "authKey");
        apply(true, StringsKt.trim((CharSequence) authKey).toString());
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$logout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$logout$1", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16521(Continuation<? super C16521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16521 c16521 = new C16521(continuation);
            c16521.L$0 = obj;
            return c16521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        TailscaleNode.INSTANCE.logout();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    NetworkHub.INSTANCE.applyNow(NetworkHub.applyGeneration.incrementAndGet(), false, null);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void logout() {
        BuildersKt__Builders_commonKt.launch$default(scope, serial, null, new C16521(null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$clearTailscale$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$clearTailscale$1", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16511(Continuation<? super C16511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16511 c16511 = new C16511(continuation);
            c16511.L$0 = obj;
            return c16511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (NetworkHub.INSTANCE.getNodeTouched()) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            TailscaleNode.INSTANCE.logout();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void clearTailscale() {
        BuildersKt__Builders_commonKt.launch$default(scope, serial, null, new C16511(null), 2, null);
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.clearTailscale$lambda$27((NetworkSettings) obj);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(scope, serial, null, new AnonymousClass3(null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$clearTailscale$3, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$clearTailscale$3", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    TailscaleNode tailscaleNode = TailscaleNode.INSTANCE;
                    Context context = NetworkHub.appContext;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appContext");
                        context = null;
                    }
                    FilesKt.deleteRecursively(tailscaleNode.stateDirectory(context));
                    AppLogger.INSTANCE.info("Network", "[Net][TS] signed out and cleared the node state");
                    NetworkHub.INSTANCE.publishStatus(new TailscaleStatus(false, null, null, null, null, null, null, null, null, 511, null));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings clearTailscale$lambda$27(NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkSettings.copy$default(it, false, null, false, null, null, null, null, null, false, false, false, 2038, null);
    }

    public final void saveProxy(final ProxyServer proxy, String password) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        if (password != null) {
            NetworkSecrets networkSecrets = NetworkSecrets.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appContext");
                context = null;
            }
            networkSecrets.setPassword(context, proxy.getId(), password);
        }
        NetworkSettings before = _settings.getValue();
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.saveProxy$lambda$30(proxy, (NetworkSettings) obj);
            }
        });
        if (password != null && Intrinsics.areEqual(_settings.getValue(), before)) {
            apply$default(this, false, null, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings saveProxy$lambda$30(ProxyServer $proxy, NetworkSettings s) {
        List listPlus;
        Intrinsics.checkNotNullParameter(s, "s");
        int index$iv = 0;
        Iterator<ProxyServer> it = s.getProxies().iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                if (Intrinsics.areEqual(((ProxyServer) item$iv).getId(), $proxy.getId())) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int i = index$iv;
        List<ProxyServer> proxies = s.getProxies();
        if (i >= 0) {
            List it2 = CollectionsKt.toMutableList((Collection) proxies);
            it2.set(i, $proxy);
            Unit unit = Unit.INSTANCE;
            listPlus = it2;
        } else {
            listPlus = CollectionsKt.plus((Collection<? extends ProxyServer>) proxies, $proxy);
        }
        return NetworkSettings.copy$default(s, false, null, false, null, null, null, listPlus, null, false, false, false, 1983, null);
    }

    public final void deleteProxy(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        NetworkSecrets networkSecrets = NetworkSecrets.INSTANCE;
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        networkSecrets.remove(context, id);
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.deleteProxy$lambda$31(id, (NetworkSettings) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings deleteProxy$lambda$31(String $id, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.withoutProxy($id);
    }

    public static /* synthetic */ boolean proxyInUse$default(NetworkHub networkHub, String str, NetworkSettings networkSettings, int i, Object obj) {
        if ((i & 2) != 0) {
            networkSettings = _settings.getValue();
        }
        return networkHub.proxyInUse(str, networkSettings);
    }

    public final boolean proxyInUse(String id, NetworkSettings s) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(s, "s");
        String r = "proxy:" + id;
        return Intrinsics.areEqual(s.getDefaultRoute(), r) || s.getScopes().values().contains(r) || s.getProviderRoutes().values().contains(r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings stopUsingProxy$lambda$32(String $id, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.stopUsing($id);
    }

    public final void stopUsingProxy(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.stopUsingProxy$lambda$32(id, (NetworkSettings) obj);
            }
        });
        AppLogger.INSTANCE.warning("Network", "[Net] stopped using proxy " + StringsKt.take(id, 8) + " - its routes now connect directly");
    }

    public final MutableStateFlow<String> getPendingProxyEditor() {
        return pendingProxyEditor;
    }

    public final String proxyPassword(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        NetworkSecrets networkSecrets = NetworkSecrets.INSTANCE;
        Context context = appContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        return networkSecrets.password(context, id);
    }

    public static /* synthetic */ long testProxy$default(NetworkHub networkHub, ProxyServer proxyServer, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "www.apple.com:443";
        }
        return networkHub.testProxy(proxyServer, str, str2);
    }

    public final long testProxy(ProxyServer proxy, String password, String target) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(target, "target");
        return TailscaleNode.testUpstream$default(TailscaleNode.INSTANCE, upstreamJson$app_githubDebug(proxy, password), target, 0, 4, null);
    }

    public final NetworkRoute providerRoute(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return _settings.getValue().providerRoute(instanceId);
    }

    public final void setProviderRoute(final NetworkRoute route, final String instanceId) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.setProviderRoute$lambda$33(route, instanceId, (NetworkSettings) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings setProviderRoute$lambda$33(NetworkRoute $route, String $instanceId, NetworkSettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return NetworkSettings.copy$default(s, false, null, false, null, null, null, null, Intrinsics.areEqual($route, NetworkRoute.FollowDefault.INSTANCE) ? MapsKt.minus(s.getProviderRoutes(), $instanceId) : MapsKt.plus(s.getProviderRoutes(), TuplesKt.to($instanceId, $route.getRaw())), false, false, false, 1919, null);
    }

    public final void restoreDirect() {
        AppLogger.INSTANCE.warning("Network", "[Net][Session] restore direct connections: network module off");
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.restoreDirect$lambda$34((NetworkSettings) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings restoreDirect$lambda$34(NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkSettings.copy$default(it, false, null, false, null, null, null, null, null, true, false, false, 1791, null);
    }

    public final void resume() {
        AppLogger.INSTANCE.info("Network", "[Net][Session] network module back on");
        update(new Function1() { // from class: com.openminis.app.network.NetworkHub$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkHub.resume$lambda$35((NetworkSettings) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings resume$lambda$35(NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkSettings.copy$default(it, false, null, false, null, null, null, null, null, false, false, false, 1791, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkHub$awaitIdle$2, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkHub$awaitIdle$2", f = "NetworkHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object awaitIdle(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(serial, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
