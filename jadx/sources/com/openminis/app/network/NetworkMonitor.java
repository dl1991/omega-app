package com.openminis.app.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.util.Log;
import com.openminis.app.sandbox.RootfsManager;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u0019\u001a\u00020\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/openminis/app/network/NetworkMonitor;", "", "<init>", "()V", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/network/NetworkMonitor$NetworkStatus;", "status", "Lkotlinx/coroutines/flow/StateFlow;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "connectivityManager", "Landroid/net/ConnectivityManager;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "okHttpClient", "Lokhttp3/OkHttpClient;", "appContext", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "start", "", "context", "client", "stop", "evictConnectionPool", "refreshSandboxDns", "reason", "", "NetworkStatus", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkMonitor {
    private static final String TAG = "NetworkMonitor";
    private Context appContext;
    private ConnectivityManager connectivityManager;
    private ConnectivityManager.NetworkCallback networkCallback;
    private OkHttpClient okHttpClient;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ConnectionPool sharedLLMConnectionPool = new ConnectionPool(5, 5, TimeUnit.MINUTES);
    private final MutableStateFlow<NetworkStatus> _status = StateFlowKt.MutableStateFlow(NetworkStatus.DISCONNECTED);
    private final StateFlow<NetworkStatus> status = FlowKt.asStateFlow(this._status);
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: compiled from: NetworkMonitor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/network/NetworkMonitor$NetworkStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CONNECTED", "DISCONNECTED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum NetworkStatus {
        CONNECTED,
        DISCONNECTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<NetworkStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: NetworkMonitor.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/network/NetworkMonitor$Companion;", "", "<init>", "()V", "TAG", "", "sharedLLMConnectionPool", "Lokhttp3/ConnectionPool;", "getSharedLLMConnectionPool", "()Lokhttp3/ConnectionPool;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ConnectionPool getSharedLLMConnectionPool() {
            return NetworkMonitor.sharedLLMConnectionPool;
        }
    }

    public final StateFlow<NetworkStatus> getStatus() {
        return this.status;
    }

    public static /* synthetic */ void start$default(NetworkMonitor networkMonitor, Context context, OkHttpClient okHttpClient, int i, Object obj) {
        if ((i & 2) != 0) {
            okHttpClient = null;
        }
        networkMonitor.start(context, okHttpClient);
    }

    public final void start(Context context, OkHttpClient client) {
        NetworkStatus networkStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        this.okHttpClient = client;
        this.appContext = context.getApplicationContext();
        Object systemService = context.getSystemService("connectivity");
        this.connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        ConnectivityManager cm = this.connectivityManager;
        if (cm == null) {
            Log.e(TAG, "ConnectivityManager not available");
            return;
        }
        Network activeNetwork = cm.getActiveNetwork();
        NetworkCapabilities capabilities = activeNetwork != null ? cm.getNetworkCapabilities(activeNetwork) : null;
        MutableStateFlow<NetworkStatus> mutableStateFlow = this._status;
        boolean z = false;
        if (capabilities != null && capabilities.hasCapability(12)) {
            z = true;
        }
        if (z) {
            networkStatus = NetworkStatus.CONNECTED;
        } else {
            networkStatus = NetworkStatus.DISCONNECTED;
        }
        mutableStateFlow.setValue(networkStatus);
        Log.d(TAG, "Initial network status: " + this._status.getValue());
        refreshSandboxDns("initial");
        NetworkRequest request = new NetworkRequest.Builder().addCapability(12).build();
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.openminis.app.network.NetworkMonitor$start$callback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                NetworkMonitor.NetworkStatus previousStatus = (NetworkMonitor.NetworkStatus) this.this$0._status.getValue();
                this.this$0._status.setValue(NetworkMonitor.NetworkStatus.CONNECTED);
                if (previousStatus == NetworkMonitor.NetworkStatus.DISCONNECTED) {
                    Log.d("NetworkMonitor", "Network transition: DISCONNECTED -> CONNECTED");
                    this.this$0.evictConnectionPool();
                }
                this.this$0.refreshSandboxDns("onAvailable");
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                this.this$0._status.setValue(NetworkMonitor.NetworkStatus.DISCONNECTED);
                Log.d("NetworkMonitor", "Network transition: CONNECTED -> DISCONNECTED");
                this.this$0.evictConnectionPool();
                this.this$0.refreshSandboxDns("onLost");
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                Intrinsics.checkNotNullParameter(network, "network");
                Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                boolean hasInternet = networkCapabilities.hasCapability(12);
                NetworkMonitor.NetworkStatus newStatus = hasInternet ? NetworkMonitor.NetworkStatus.CONNECTED : NetworkMonitor.NetworkStatus.DISCONNECTED;
                if (newStatus != this.this$0._status.getValue()) {
                    Log.d("NetworkMonitor", "Network capabilities changed: " + this.this$0._status.getValue() + " -> " + newStatus);
                    this.this$0._status.setValue(newStatus);
                    this.this$0.evictConnectionPool();
                    this.this$0.refreshSandboxDns("onCapabilitiesChanged");
                }
            }
        };
        this.networkCallback = networkCallback;
        cm.registerNetworkCallback(request, networkCallback);
        Log.d(TAG, "Network monitoring started");
    }

    public final void stop() {
        ConnectivityManager.NetworkCallback callback = this.networkCallback;
        if (callback != null) {
            try {
                ConnectivityManager connectivityManager = this.connectivityManager;
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(callback);
                }
                Log.d(TAG, "Network monitoring stopped");
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "Callback was not registered: " + e.getMessage());
            }
        }
        this.networkCallback = null;
        this.connectivityManager = null;
        this.okHttpClient = null;
        this.appContext = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void evictConnectionPool() {
        ConnectionPool connectionPool;
        sharedLLMConnectionPool.evictAll();
        OkHttpClient okHttpClient = this.okHttpClient;
        if (okHttpClient != null && (connectionPool = okHttpClient.connectionPool()) != null) {
            connectionPool.evictAll();
        }
        Log.d(TAG, "OkHttp connection pools evicted (shared LLM pool + registered client)");
    }

    /* JADX INFO: renamed from: com.openminis.app.network.NetworkMonitor$refreshSandboxDns$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkMonitor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.NetworkMonitor$refreshSandboxDns$1", f = "NetworkMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$reason = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ctx, this.$reason, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        RootfsManager.Companion.getInstance(this.$ctx).refreshDns();
                        Log.d(NetworkMonitor.TAG, "[DNS] sandbox resolv.conf refreshed (" + this.$reason + ")");
                        break;
                    } catch (Throwable t) {
                        Log.w(NetworkMonitor.TAG, "[DNS] refresh failed (" + this.$reason + "): " + t.getMessage());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshSandboxDns(String reason) {
        Context ctx = this.appContext;
        if (ctx == null) {
            return;
        }
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(ctx, reason, null), 3, (Object) null);
    }
}
