package com.openminis.app.backup.remote;

import androidx.core.app.NotificationCompat;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkRuntime;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.network.SocksEndpoint;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.rclone.gomobile.Gomobile;
import com.openminis.rclone.gomobile.RcloneRPCResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: RcloneBridge.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011J\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0007J&\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018H\u0002J&\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018J\u0012\u0010!\u001a\u00020\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0002J\u0006\u0010#\u001a\u00020\u0005J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBridge;", "", "<init>", "()V", "TAG", "", "initialised", "", "initializeIfNeeded", "", "applyNetworkProxy", "lastAppliedProxy", "applySocksProxy", "socks", "lastAppliedSocks", "applyNetworkProxyIfInitialised", "CONNECT_TIMEOUT_SECONDS", "", "IO_TIMEOUT_SECONDS", "LOW_LEVEL_RETRIES", "RETRIES", "durationNanos", "seconds", "globalTimeoutOptions", "", "applyGlobalOptions", "setInsecureTLS", "allow", "rpcUnchecked", "Lorg/json/JSONObject;", "method", "params", "rpc", "toJsonValue", "value", "smokeTest", "supportedBackends", "", "RPCException", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneBridge {
    public static final long CONNECT_TIMEOUT_SECONDS = 20;
    public static final long IO_TIMEOUT_SECONDS = 300;
    public static final long LOW_LEVEL_RETRIES = 1;
    public static final long RETRIES = 1;
    private static final String TAG = "Rclone";
    private static volatile boolean initialised;
    public static final RcloneBridge INSTANCE = new RcloneBridge();
    private static String lastAppliedProxy = "";
    private static String lastAppliedSocks = "";
    public static final int $stable = 8;

    private RcloneBridge() {
    }

    /* JADX INFO: compiled from: RcloneBridge.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u00060\u0001j\u0002`\u0002:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBridge$RPCException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_STATUS, "", "payload", "", "<init>", "(ILjava/lang/String;)V", "getStatus", "()I", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RPCException extends Exception {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int status;

        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: compiled from: RcloneBridge.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002¨\u0006\t"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBridge$RPCException$Companion;", "", "<init>", "()V", "extractMessage", "", NotificationCompat.CATEGORY_STATUS, "", "payload", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final String extractMessage(int status, String payload) {
                Object objM13175constructorimpl;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    String it = new JSONObject(payload).optString("error");
                    Intrinsics.checkNotNull(it);
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(it);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                String str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                return str == null ? "rclone RPC failed (status " + status + ")" : str;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RPCException(int status, String payload) {
            super(INSTANCE.extractMessage(status, payload));
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.status = status;
        }
    }

    public final synchronized void initializeIfNeeded() {
        if (initialised) {
            return;
        }
        Gomobile.rcloneInitialize(new Object[0]);
        initialised = true;
        applyGlobalOptions();
        applyNetworkProxy();
        AppLogger.INSTANCE.info(TAG, "[Rclone] initialised");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x004e  */
    public final synchronized void applyNetworkProxy() {
        String str;
        String str2;
        try {
            SocksEndpoint ep = NetworkRuntime.INSTANCE.endpoint(NetworkScope.BACKUP.getTag());
            if (ep != null) {
                str = ep.getTag() + ":" + ep.getPassword() + "@" + ep.getHost() + ":" + ep.getPort();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            applySocksProxy(str);
            if (ep != null) {
                str2 = "socks5://" + ep.getTag() + ":" + ep.getPassword() + "@" + ep.getHost() + ":" + ep.getPort();
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "";
            }
            String proxy = str2;
            if (Intrinsics.areEqual(proxy, lastAppliedProxy)) {
                return;
            }
            try {
                rpcUnchecked("options/set", MapsKt.mapOf(TuplesKt.to("main", MapsKt.mapOf(TuplesKt.to("HTTPProxy", proxy)))));
                lastAppliedProxy = proxy;
                AppLogger.INSTANCE.info(TAG, "[Net][Backup] rclone HTTPProxy " + (proxy.length() == 0 ? "cleared (direct)" : "-> local entry (backup)"));
            } catch (Exception e) {
                AppLogger.INSTANCE.warning(TAG, "[Net][Backup] couldn't set rclone HTTPProxy: " + e.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void applySocksProxy(String socks) {
        Object objM13175constructorimpl;
        String str;
        if (Intrinsics.areEqual(socks, lastAppliedSocks)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneBridge rcloneBridge = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Gomobile.rcloneSetSocks(socks));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            objM13175constructorimpl = "{\"ok\":false,\"error\":\"" + it.getClass().getSimpleName() + "\"}";
        }
        String reply = (String) objM13175constructorimpl;
        Intrinsics.checkNotNull(reply);
        if (!StringsKt.startsWith$default(reply, "{\"ok\":true", false, 2, (Object) null)) {
            AppLogger.INSTANCE.warning(TAG, "[Net][Backup] couldn't set rclone SFTP/FTP socks_proxy: " + reply);
            return;
        }
        lastAppliedSocks = socks;
        NetworkRuntime.Snapshot snap = NetworkRuntime.INSTANCE.getSnapshot();
        AppLogger appLogger = AppLogger.INSTANCE;
        if (socks.length() == 0) {
            str = "unset (direct)";
        } else {
            str = "-> backup:<password>@127.0.0.1:" + snap.getPort() + " route=" + snap.route(NetworkScope.BACKUP.getTag()).getRaw();
        }
        appLogger.info(TAG, "[Net][Backup] rclone SFTP/FTP socks_proxy " + str + "; fs cache cleared");
    }

    public final void applyNetworkProxyIfInitialised() {
        if (initialised) {
            applyNetworkProxy();
        }
    }

    public final long durationNanos(long seconds) {
        return 1000000000 * seconds;
    }

    public final Map<String, Object> globalTimeoutOptions() {
        return MapsKt.mapOf(TuplesKt.to("Timeout", Long.valueOf(durationNanos(300L))), TuplesKt.to("ConnectTimeout", Long.valueOf(durationNanos(20L))), TuplesKt.to("LowLevelRetries", 1L), TuplesKt.to("Retries", 1L));
    }

    public final void applyGlobalOptions() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneBridge $this$applyGlobalOptions_u24lambda_u244 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$applyGlobalOptions_u24lambda_u244.rpcUnchecked("options/set", MapsKt.mapOf(TuplesKt.to("main", $this$applyGlobalOptions_u24lambda_u244.globalTimeoutOptions()))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
            AppLogger.INSTANCE.info(TAG, "[Rclone] timeouts set: connect=20s io=300s lowLevelRetries=1 retries=1");
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "[Rclone] couldn't set timeouts: " + it.getMessage());
        }
    }

    public final void setInsecureTLS(boolean allow) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneBridge $this$setInsecureTLS_u24lambda_u247 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$setInsecureTLS_u24lambda_u247.rpcUnchecked("options/set", MapsKt.mapOf(TuplesKt.to("main", MapsKt.mapOf(TuplesKt.to("InsecureSkipVerify", Boolean.valueOf(allow)))))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
            AppLogger.INSTANCE.info(TAG, "[Rclone] TLS certificate verification " + (allow ? "DISABLED" : "enabled"));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "[Rclone] couldn't set TLS option: " + it.getMessage());
        }
    }

    private final JSONObject rpcUnchecked(final String method, Map<String, ? extends Object> params) throws RPCException {
        Object objM13175constructorimpl;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
        Iterable $this$associateByTo$iv$iv$iv = params.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Map.Entry it = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(it$iv$iv.getKey(), INSTANCE.toJsonValue(it.getValue()));
        }
        final String input = new JSONObject(destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(input, "toString(...)");
        RcloneRPCResult result = (RcloneRPCResult) RcloneRpcTracker.INSTANCE.track(method, new Function0() { // from class: com.openminis.app.backup.remote.RcloneBridge$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gomobile.rcloneRPC(method, input);
            }
        });
        String str = result.output;
        if (str == null) {
            str = "";
        }
        String output = str;
        if (result.status != 200) {
            throw new RPCException((int) result.status, output);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneBridge rcloneBridge = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(output));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = jSONObject;
        }
        return (JSONObject) objM13175constructorimpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JSONObject rpc$default(RcloneBridge rcloneBridge, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return rcloneBridge.rpc(str, map);
    }

    public final JSONObject rpc(final String method, Map<String, ? extends Object> params) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        initializeIfNeeded();
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
        Iterable $this$associateByTo$iv$iv$iv = params.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Map.Entry it = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(it$iv$iv.getKey(), INSTANCE.toJsonValue(it.getValue()));
        }
        final String input = new JSONObject(destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(input, "toString(...)");
        RcloneRPCResult result = (RcloneRPCResult) RcloneRpcTracker.INSTANCE.track(method, new Function0() { // from class: com.openminis.app.backup.remote.RcloneBridge$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gomobile.rcloneRPC(method, input);
            }
        });
        String str = result.output;
        if (str == null) {
            str = "";
        }
        String output = str;
        if (result.status != 200) {
            throw new RPCException((int) result.status, output);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneBridge rcloneBridge = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(output));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = jSONObject;
        }
        return (JSONObject) objM13175constructorimpl;
    }

    private final Object toJsonValue(Object value) {
        if (value != null) {
            if (!(value instanceof Map)) {
                if (!(value instanceof List)) {
                    return value;
                }
                Iterable $this$map$iv = (Iterable) value;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Object it = INSTANCE.toJsonValue(item$iv$iv);
                    destination$iv$iv.add(it);
                }
                return new JSONArray(destination$iv$iv);
            }
            Iterable $this$associate$iv = ((Map) value).entrySet();
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associate$iv) {
                Map.Entry entry = (Map.Entry) element$iv$iv;
                Object k = entry.getKey();
                Object v = entry.getValue();
                Pair pair = TuplesKt.to(String.valueOf(k), INSTANCE.toJsonValue(v));
                destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
            }
            return new JSONObject(destination$iv$iv2);
        }
        Object NULL = JSONObject.NULL;
        Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
        return NULL;
    }

    public final String smokeTest() {
        try {
            JSONObject v = rpc$default(this, "core/version", null, 2, null);
            String version = v.optString("version", "?");
            String goVersion = v.optString("goVersion", "?");
            String arch = v.optString("arch", "?");
            AppLogger.INSTANCE.info(TAG, "[Rclone] smoke OK version=" + version + " go=" + goVersion + " arch=" + arch);
            return "rclone " + version + " (" + goVersion + ReadableCore.listSeparatorKey + arch + ")";
        } catch (Exception e) {
            AppLogger.INSTANCE.error(TAG, "[Rclone] smoke FAILED: " + e.getMessage());
            return "FAILED: " + e.getMessage();
        }
    }

    public final List<String> supportedBackends() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RcloneBridge $this$supportedBackends_u24lambda_u2420 = this;
            JSONArray providers = rpc$default($this$supportedBackends_u24lambda_u2420, "config/providers", null, 2, null).optJSONArray(Routes.PROVIDER_LIST);
            if (providers == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$mapNotNull$iv = RangesKt.until(0, providers.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it).nextInt();
                JSONObject jSONObjectOptJSONObject = providers.optJSONObject(element$iv$iv$iv);
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("Name") : null;
                if (strOptString != null) {
                    destination$iv$iv.add(strOptString);
                }
                $this$supportedBackends_u24lambda_u2420 = $this$supportedBackends_u24lambda_u2420;
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it2 = (String) element$iv$iv;
                if (it2.length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.sorted((List) destination$iv$iv2));
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = listEmptyList;
            }
            return (List) objM13175constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }
}
