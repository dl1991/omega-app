package com.mibot.cap.web.cdp;

import android.content.Context;
import android.icu.util.ULocale;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ScriptHandler;
import androidx.webkit.UserAgentMetadata;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.web.WebHost;
import com.mibot.cap.web.WebOwner;
import com.mibot.cap.web.WebTab;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.mibot.core.cap.web.cdp.CdpBrowserVersion;
import com.mibot.core.cap.web.cdp.CdpCommandsKt;
import com.mibot.core.cap.web.cdp.CdpDiscovery;
import com.mibot.core.cap.web.cdp.CdpSession;
import com.mibot.core.cap.web.cdp.CdpTargetInfo;
import com.mibot.core.cap.web.cdp.CdpTransport;
import com.mibot.core.shell.DevtoolsSocket;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.i18n.AppLanguage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WebDevtools.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\b\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u0019J\"\u0010 \u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u0019J\u0016\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)J\u001e\u0010*\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010,J>\u0010-\u001a\u0004\u0018\u0001H.\"\u0004\b\u0000\u0010.2\u0006\u0010!\u001a\u00020\"2\u001e\u0010/\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H.00\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\u0082@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010\u0004J&\u00103\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\u0016\u00104\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0003J\u000e\u00105\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u00106\u001a\u00020\u00152\b\u00107\u001a\u0004\u0018\u00010\u0004J\u001f\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u00109\u001a\u00020:2\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010;J\u000e\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020>J\u0018\u0010?\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010@\u001a\u00020\u0015H\u0002J\u0010\u0010A\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010B\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\u000e\u0010C\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u0019J\u0016\u0010D\u001a\u00020'2\u0006\u00107\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0015J\u0006\u0010E\u001a\u00020'J\u0006\u0010F\u001a\u00020'J\u0018\u0010`\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010a\u001a\u00020bH\u0002J\n\u0010c\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010d\u001a\u00020'2\u0006\u0010a\u001a\u00020b2\u0006\u0010@\u001a\u00020\u0015H\u0002J\u0012\u0010e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u0019H\u0002J\u0010\u0010f\u001a\u00020\u00152\u0006\u00109\u001a\u00020:H\u0002J\u0018\u0010g\u001a\u0004\u0018\u00010\u001a2\u0006\u00109\u001a\u00020:H\u0082@¢\u0006\u0002\u0010hJ\u001e\u0010i\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010kJ&\u0010l\u001a\u00020m2\u0006\u00109\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001a2\u0006\u0010n\u001a\u00020oH\u0082@¢\u0006\u0002\u0010pJ\u0018\u0010q\u001a\u0004\u0018\u00010m2\u0006\u0010j\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010rJ\u0018\u0010s\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001aH\u0002J \u0010t\u001a\u0004\u0018\u00010\u001a2\u0006\u0010u\u001a\u00020N2\u0006\u0010%\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010vJ \u0010w\u001a\u0004\u0018\u00010\u001a2\u0006\u0010u\u001a\u00020N2\u0006\u00109\u001a\u00020:H\u0082@¢\u0006\u0002\u0010xJ \u0010y\u001a\u0004\u0018\u00010\u001a2\u0006\u0010u\u001a\u00020N2\u0006\u0010z\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010vJ\u001e\u0010{\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010|\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010,J\u0010\u0010M\u001a\u0004\u0018\u00010NH\u0082@¢\u0006\u0002\u0010}J\u001c\u0010~\u001a\u0004\u0018\u00010N2\b\u0010u\u001a\u0004\u0018\u00010N2\u0006\u0010\u007f\u001a\u00020\tH\u0002J\u0018\u0010\u0080\u0001\u001a\u00020'2\u0006\u0010u\u001a\u00020NH\u0082@¢\u0006\u0003\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00152\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0082@¢\u0006\u0003\u0010\u0085\u0001R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020:0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010]\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006\u008a\u0001"}, d2 = {"Lcom/mibot/cap/web/cdp/WebDevtools;", "", "relay", "Lkotlin/Function1;", "", "Landroid/os/ParcelFileDescriptor;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "forceRoute", "Lcom/mibot/cap/web/cdp/WebDevtools$Route;", "getForceRoute", "()Lcom/mibot/cap/web/cdp/WebDevtools$Route;", "setForceRoute", "(Lcom/mibot/cap/web/cdp/WebDevtools$Route;)V", "_route", "Lkotlinx/coroutines/flow/MutableStateFlow;", "route", "Lkotlinx/coroutines/flow/StateFlow;", "getRoute", "()Lkotlinx/coroutines/flow/StateFlow;", "_available", "", "available", "getAvailable", "provider", "Lcom/mibot/cap/web/WebTab;", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "getProvider", "()Lkotlin/jvm/functions/Function1;", "setProvider", "session", "tab", "awaitSession", "timeoutMs", "", "(Lcom/mibot/cap/web/WebTab;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isMobile", "targetId", "prepare", "", "context", "Landroid/content/Context;", "beforeLoad", ImagesContract.URL, "(Lcom/mibot/cap/web/WebTab;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bounded", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/coroutines/Continuation;", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPageStarted", "setModePolicy", "policy", "setHandOperated", "agentWantsMobile", "host", "wantsMobile", "link", "Lcom/mibot/cap/web/cdp/WebDevtools$Link;", "(Lcom/mibot/cap/web/cdp/WebDevtools$Link;Ljava/lang/String;)Ljava/lang/Boolean;", "wantsDesktopHost", "view", "Landroid/webkit/WebView;", "switchMode", "mobile", "applyIdentityScript", "onViewResized", "release", "setSiteMode", "resetProvider", "resetRoute", "scope", "Lkotlinx/coroutines/CoroutineScope;", "links", "Ljava/util/concurrent/ConcurrentHashMap;", "pathLock", "Lkotlinx/coroutines/sync/Mutex;", "path", "Lcom/mibot/cap/web/cdp/WebDevtools$Path;", "directFailed", "relayFailedAt", "modes", "Lcom/mibot/cap/web/cdp/SiteModes;", "desktop", "Lkotlinx/serialization/json/JsonObject;", "desktopUa", "desktopMetadata", "Landroidx/webkit/UserAgentMetadata;", "defaultMetadata", "defaultUa", "defaultMetadataJson", "appContext", "debuggingOn", "socketName", "getSocketName", "()Ljava/lang/String;", "init", "st", "Landroid/webkit/WebSettings;", "chosenAcceptLanguage", "applySettings", "cached", "retryAllowed", HelperHandoff.METHOD_ATTACH, "(Lcom/mibot/cap/web/cdp/WebDevtools$Link;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configure", "s", "(Lcom/mibot/cap/web/cdp/WebDevtools$Link;Lcom/mibot/core/cap/web/cdp/CdpSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "baseDpr", "", "display", "", "(Lcom/mibot/cap/web/cdp/WebDevtools$Link;Lcom/mibot/core/cap/web/cdp/CdpSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readDpr", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watch", "reopen", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/mibot/cap/web/cdp/WebDevtools$Path;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "find", "(Lcom/mibot/cap/web/cdp/WebDevtools$Path;Lcom/mibot/cap/web/cdp/WebDevtools$Link;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connect", "webSocketUrl", "mark", "marker", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "r", "invalidate", "(Lcom/mibot/cap/web/cdp/WebDevtools$Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probe", "t", "Lcom/mibot/core/cap/web/cdp/CdpTransport;", "(Lcom/mibot/core/cap/web/cdp/CdpTransport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Route", HttpHeaders.LINK, "Path", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebDevtools {
    private static final long ATTACH_TIMEOUT_MS = 3000;
    private static final long BEFORE_LOAD_WAIT_MS = 2500;
    private static final long CALL_TIMEOUT_MS = 3000;
    private static final long CONNECT_TIMEOUT_MS = 2000;
    private static final long DEGRADED_RETRY_MS = 60000;
    private static final long DISCOVERY_TIMEOUT_MS = 3000;
    private static final long DPR_POLL_MS = 50;
    private static final long DPR_SETTLE_MS = 500;
    private static final long MARK_TIMEOUT_MS = 2000;
    private static final long PROBE_TIMEOUT_MS = 2000;
    private static final long RECONNECT_BACKOFF_MS = 500;
    private static final long RELAY_RETRY_MS = 15000;
    private static final String TAG = "MikaDevtools";
    private volatile Context appContext;
    private volatile boolean debuggingOn;
    private volatile UserAgentMetadata defaultMetadata;
    private volatile JsonObject defaultMetadataJson;
    private volatile JsonObject desktop;
    private volatile UserAgentMetadata desktopMetadata;
    private volatile String desktopUa;
    private volatile boolean directFailed;
    private volatile Route forceRoute;
    private volatile SiteModes modes;
    private volatile Path path;
    private final Function1<String, ParcelFileDescriptor> relay;
    private volatile long relayFailedAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final MutableStateFlow<Route> _route = StateFlowKt.MutableStateFlow(Route.Unknown);
    private final StateFlow<Route> route = FlowKt.asStateFlow(this._route);
    private final MutableStateFlow<Boolean> _available = StateFlowKt.MutableStateFlow(false);
    private final StateFlow<Boolean> available = FlowKt.asStateFlow(this._available);
    private volatile Function1<? super WebTab, CdpSession> provider = new WebDevtools$provider$1(this);
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private final ConcurrentHashMap<WebTab, Link> links = new ConcurrentHashMap<>();
    private final Mutex pathLock = MutexKt.Mutex$default(false, 1, null);
    private volatile String defaultUa = "";

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6}, l = {604, 371, 373, 373, 383, 392, 396}, m = HelperHandoff.METHOD_ATTACH, n = {"this", "link", "$this$withLock_u24default$iv", "this", "link", "$this$withLock_u24default$iv", "tab", "this", "link", "$this$withLock_u24default$iv", "tab", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "this", "link", "$this$withLock_u24default$iv", "tab", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "$this$withLock_u24default$iv", "this", "link", "$this$withLock_u24default$iv", "tab", "s", "this", "link", "$this$withLock_u24default$iv", "s"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.attach(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$baseDpr$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 4, 4}, l = {455, 460, 462, 465, 466}, m = "baseDpr", n = {"this", "link", "s", "display", "this", "link", "s", "display", "until", "this", "link", "s", "cur", "display", "until", "link", "display", "link", "display"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "L$0", "I$0", "L$0", "I$0"})
    static final class C11021 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11021(Continuation<? super C11021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.baseDpr(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$configure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10}, l = {407, 408, 412, 414, 419, 424, 427, 431, 436, 437, 439}, m = "configure", n = {"this", "link", "s", "mobile", "this", "link", "s", "mobile", "this", "link", "s", "mobile", "link", "mobile", "this", "link", "s", "mobile", "this", "link", "s", "mobile", "display", "w", "h", "this", "link", "s", "m", "mobile", "display", "w", "h", "this", "link", "s", "mobile", "display", "w", "h", "this", "link", "s", "mobile", "w", "h", "hand", "this", "link", "s", "fit", "mobile", "w", "h", "hand", "link", "s", "fit", "mobile", "w", "h", "hand"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$4", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "Z$1"})
    static final class C11051 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C11051(Continuation<? super C11051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.configure(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0}, l = {521}, m = "connect", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0"})
    static final class C11071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11071(Continuation<? super C11071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.connect(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$find$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5}, l = {498, 500, 501, 503, 505, TarConstants.XSTAR_MAGIC_OFFSET}, m = "find", n = {"this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "claimed", "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "claimed", "tabUrl", "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "candidates", "t", "this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "candidates", "t", "s", "link", "t", "s"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$0", "L$1", "L$2"})
    static final class C11081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C11081(Continuation<? super C11081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.find(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$invalidate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0}, l = {604}, m = "invalidate", n = {"this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class C11091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11091(Continuation<? super C11091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.invalidate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$mark$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0}, l = {532, 536}, m = "mark", n = {"done"}, s = {"L$0"})
    static final class C11101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11101(Continuation<? super C11101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.mark(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$path$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {604, 545, 555}, m = "path", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "forced", "direct", "this", "$this$withLock_u24default$iv", "t"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class C11151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11151(Continuation<? super C11151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.path(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {}, l = {574}, m = "probe", n = {}, s = {})
    static final class C11161 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11161(Continuation<? super C11161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.probe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$readDpr$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {}, l = {473}, m = "readDpr", n = {}, s = {})
    static final class C11171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11171(Continuation<? super C11171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.readDpr(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$reopen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0}, l = {490, 492}, m = "reopen", n = {"this", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "targetId"}, s = {"L$0", "L$1", "L$2"})
    static final class C11181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11181(Continuation<? super C11181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.reopen(null, null, this);
        }
    }

    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/cdp/WebDevtools$Route;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Direct", "Relay", "None", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Route {
        Unknown,
        Direct,
        Relay,
        None;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Route> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebDevtools(Function1<? super String, ? extends ParcelFileDescriptor> function1) {
        this.relay = function1;
    }

    public final Route getForceRoute() {
        return this.forceRoute;
    }

    public final void setForceRoute(Route route) {
        this.forceRoute = route;
    }

    public final StateFlow<Route> getRoute() {
        return this.route;
    }

    public final StateFlow<Boolean> getAvailable() {
        return this.available;
    }

    public final Function1<WebTab, CdpSession> getProvider() {
        return this.provider;
    }

    public final void setProvider(Function1<? super WebTab, CdpSession> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.provider = function1;
    }

    public final CdpSession session(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        CdpSession s = this.provider.invoke(tab);
        if (s == null) {
            return null;
        }
        Link it = this.links.get(tab);
        if (it == null) {
            return s;
        }
        s.setInputScale(it.getInputScale());
        return s;
    }

    public static /* synthetic */ Object awaitSession$default(WebDevtools webDevtools, WebTab webTab, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 3000;
        }
        return webDevtools.awaitSession(webTab, j, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$awaitSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/cdp/CdpSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$awaitSession$2", f = "WebDevtools.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CdpSession>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Link link, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebDevtools.this.new AnonymousClass2(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CdpSession> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAttach = WebDevtools.this.attach(this.$link, this);
                    return objAttach == coroutine_suspended ? coroutine_suspended : objAttach;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object awaitSession(WebTab tab, long timeoutMs, Continuation<? super CdpSession> continuation) {
        Link link = this.links.get(tab);
        if (link == null) {
            return null;
        }
        return bounded(timeoutMs, new AnonymousClass2(link, null), continuation);
    }

    public final boolean isMobile(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            return link.getMobile();
        }
        return false;
    }

    public final String targetId(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            return link.getTargetId();
        }
        return null;
    }

    public final void prepare(WebTab tab, Context context) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(context, "context");
        WebSettings st = tab.getView().getSettings();
        Intrinsics.checkNotNullExpressionValue(st, "getSettings(...)");
        init(context, st);
        final Link link = new Link(tab);
        this.links.put(tab, link);
        tab.getView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mibot.cap.web.cdp.WebDevtools$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WebDevtools.prepare$lambda$2(this.f$0, link, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        if (WebViewFeature.isFeatureSupported("REQUESTED_WITH_HEADER_ALLOW_LIST")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                WebSettingsCompat.setRequestedWithHeaderOriginAllowList(st, SetsKt.emptySet());
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        applySettings(st, false);
        applyIdentityScript(link);
        link.setAcceptLanguage(chosenAcceptLanguage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepare$lambda$2(WebDevtools this$0, Link $link, View view, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
        if (r - l != or - ol || b - t != ob - ot) {
            this$0.onViewResized($link);
        }
    }

    public final Object beforeLoad(WebTab tab, String url, Continuation<? super Unit> continuation) {
        Link link = this.links.get(tab);
        if (link == null) {
            return Unit.INSTANCE;
        }
        Boolean boolWantsMobile = wantsMobile(link, url);
        boolean mobile = boolWantsMobile != null ? boolWantsMobile.booleanValue() : false;
        boolean changed = link.getMobile() != mobile;
        if (changed) {
            switchMode(link, mobile);
        }
        String lang = chosenAcceptLanguage();
        if (!Intrinsics.areEqual(lang, link.getAcceptLanguage())) {
            link.setAcceptLanguage(lang);
            link.setConfigured(null);
        }
        Object objBounded = bounded(2500L, new AnonymousClass3(link, null), continuation);
        return objBounded == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBounded : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$beforeLoad$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/cdp/CdpSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$beforeLoad$3", f = "WebDevtools.kt", i = {1, 1, 2, 2}, l = {132, 604, 133}, m = "invokeSuspend", n = {"s", "$this$withLock_u24default$iv", "s", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super CdpSession>, Object> {
        final /* synthetic */ Link $link;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Link link, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebDevtools.this.new AnonymousClass3(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CdpSession> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ae A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00af  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            CdpSession s;
            WebDevtools webDevtools;
            CdpSession s2;
            Object $result2;
            Mutex $this$withLock_u24default$iv;
            Link link;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv2;
            Throwable th;
            CdpSession s3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object owner$iv2 = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAttach = WebDevtools.this.attach(this.$link, this);
                    if (objAttach == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAttach;
                    s = (CdpSession) $result;
                    if (s == null && !Intrinsics.areEqual(this.$link.getConfigured(), Boxing.boxBoolean(this.$link.getMobile()))) {
                        Mutex $this$withLock_u24default$iv3 = this.$link.getLock();
                        webDevtools = WebDevtools.this;
                        Link link2 = this.$link;
                        this.L$0 = s;
                        this.L$1 = $this$withLock_u24default$iv3;
                        this.L$2 = webDevtools;
                        this.L$3 = link2;
                        this.label = 2;
                        if ($this$withLock_u24default$iv3.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        s2 = s;
                        $result = $result;
                        $result2 = null;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        link = link2;
                        owner$iv = null;
                        try {
                            this.L$0 = s2;
                            this.L$1 = $this$withLock_u24default$iv;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            if (webDevtools.configure(link, s2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            s3 = s2;
                            try {
                                Unit unit = Unit.INSTANCE;
                                $this$withLock_u24default$iv2.unlock(owner$iv2);
                                return s3;
                            } catch (Throwable th2) {
                                th = th2;
                                $this$withLock_u24default$iv2.unlock(owner$iv2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            th = th3;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                    }
                case 1:
                    ResultKt.throwOnFailure($result);
                    s = (CdpSession) $result;
                    return s == null ? s : s;
                case 2:
                    $result2 = null;
                    link = (Link) this.L$3;
                    webDevtools = (WebDevtools) this.L$2;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$1;
                    s2 = (CdpSession) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = s2;
                    this.L$1 = $this$withLock_u24default$iv;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    if (webDevtools.configure(link, s2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    s3 = s2;
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return s3;
                case 3:
                    $this$withLock_u24default$iv2 = (Mutex) this.L$1;
                    s3 = (CdpSession) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return s3;
                    } catch (Throwable th4) {
                        th = th4;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$bounded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$bounded$2", f = "WebDevtools.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    static final class C11032<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Deferred<T> $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11032(Deferred<? extends T> deferred, Continuation<? super C11032> continuation) {
            super(2, continuation);
            this.$job = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11032(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C11032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$job.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object bounded(long timeoutMs, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        Deferred job = BuildersKt__Builders_commonKt.async$default(this.scope, null, null, new WebDevtools$bounded$job$1(function1, null), 3, null);
        return TimeoutKt.withTimeoutOrNull(timeoutMs, new C11032(job, null), continuation);
    }

    public final void onPageStarted(WebTab tab, String url) {
        boolean mobile;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link == null || url == null || !StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
            return;
        }
        link.setLoadedBeforeAttach(true);
        Boolean boolWantsMobile = wantsMobile(link, url);
        if (boolWantsMobile == null || link.getMobile() == (mobile = boolWantsMobile.booleanValue())) {
            return;
        }
        switchMode(link, mobile);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11131(link, this, tab, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$onPageStarted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$onPageStarted$1", f = "WebDevtools.kt", i = {}, l = {TarConstants.LF_OFFSET, 157}, m = "invokeSuspend", n = {}, s = {})
    static final class C11131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        final /* synthetic */ WebTab $tab;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WebDevtools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11131(Link link, WebDevtools webDevtools, WebTab webTab, Continuation<? super C11131> continuation) {
            super(2, continuation);
            this.$link = link;
            this.this$0 = webDevtools;
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11131 c11131 = new C11131(this.$link, this.this$0, this.$tab, continuation);
            c11131.L$0 = obj;
            return c11131;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x008f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CdpSession it = this.$link.getSession();
                    if (it != null) {
                        if (!(!it.getClosed().getValue().booleanValue())) {
                            it = null;
                        }
                        if (it != null) {
                            WebDevtools webDevtools = this.this$0;
                            Link link = this.$link;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                this.label = 1;
                                if (webDevtools.configure(link, it, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                Result.m13174boximpl(objM13175constructorimpl);
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$tab, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    try {
                        ResultKt.throwOnFailure($result);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Result.m13174boximpl(objM13175constructorimpl);
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$tab, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$onPageStarted$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: WebDevtools.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$onPageStarted$1$3", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WebTab $tab;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(WebTab webTab, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$tab = webTab;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$tab, continuation);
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
                        if (!this.$tab.getDestroyed()) {
                            this.$tab.getView().reload();
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void setModePolicy(WebTab tab, Function1<? super String, Boolean> policy) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            link.setPolicy(policy);
        }
    }

    public final void setHandOperated(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            link.setHandOperated(true);
        }
    }

    public final boolean agentWantsMobile(String host) {
        SiteModes siteModes = this.modes;
        if (siteModes != null) {
            return siteModes.isMobile(host);
        }
        return false;
    }

    private final Boolean wantsMobile(Link link, String url) {
        String host = WebUrlPolicy.INSTANCE.host(url);
        Function1<String, Boolean> policy = link.getPolicy();
        if (policy != null) {
            return policy.invoke(host);
        }
        SiteModes siteModes = this.modes;
        if (siteModes != null) {
            return Boolean.valueOf(siteModes.isMobile(host));
        }
        return null;
    }

    public final boolean wantsDesktopHost(WebView view) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(view, "view");
        Iterable iterableValues = this.links.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$firstOrNull$iv = iterableValues;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!(((Link) element$iv).getTab().getView() == view));
        Link it2 = (Link) element$iv;
        if (it2 != null) {
            return !it2.getMobile();
        }
        return false;
    }

    private final void switchMode(Link link, boolean mobile) {
        link.setMobile(mobile);
        WebSettings settings = link.getTab().getView().getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        applySettings(settings, mobile);
        applyIdentityScript(link);
        WebHost.INSTANCE.followMode(link.getTab());
    }

    private final void applyIdentityScript(Link link) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        if (WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
            if (link.getMobile()) {
                ScriptHandler it = link.getIdentityScript();
                if (it != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        WebDevtools webDevtools = this;
                        it.remove();
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Result.m13174boximpl(objM13175constructorimpl2);
                }
                link.setIdentityScript(null);
                return;
            }
            if (link.getIdentityScript() == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    WebDevtools webDevtools2 = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(WebViewCompat.addDocumentStartJavaScript(link.getTab().getView(), DesktopProfile.INSTANCE.identityScript(), SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it2 != null) {
                    Log.w(TAG, "identity script on tab " + link.getTab().getId() + ": " + it2.getMessage());
                }
                link.setIdentityScript((ScriptHandler) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl));
            }
        }
    }

    private final void onViewResized(Link link) {
        CdpSession s;
        if (!link.getMobile() && (s = link.getSession()) != null) {
            if (s.getClosed().getValue().booleanValue()) {
                s = null;
            }
            if (s != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11141(link, s, this, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$onViewResized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$onViewResized$1", f = "WebDevtools.kt", i = {0, 0, 1}, l = {604, 218}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C11141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        final /* synthetic */ CdpSession $s;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ WebDevtools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11141(Link link, CdpSession cdpSession, WebDevtools webDevtools, Continuation<? super C11141> continuation) {
            super(2, continuation);
            this.$link = link;
            this.$s = cdpSession;
            this.this$0 = webDevtools;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11141 c11141 = new C11141(this.$link, this.$s, this.this$0, continuation);
            c11141.L$0 = obj;
            return c11141;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x009c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x009d  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c2 A[Catch: all -> 0x0106, TryCatch #2 {all -> 0x0106, blocks: (B:31:0x00bc, B:33:0x00c2, B:36:0x00f9, B:17:0x0079, B:19:0x007f), top: B:46:0x0079 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object $this$withLock_u24default$iv;
            Mutex $this$withLock_u24default$iv2;
            Mutex $this$withLock_u24default$iv3;
            Link link;
            WebDevtools webDevtools;
            CdpSession cdpSession;
            Mutex mutex;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv4;
            int $i$f$withLock;
            Throwable th;
            Object objM13175constructorimpl;
            Throwable it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    Mutex $this$withLock_u24default$iv5 = this.$link.getLock();
                    Link link2 = this.$link;
                    CdpSession cdpSession2 = this.$s;
                    WebDevtools webDevtools2 = this.this$0;
                    $this$withLock_u24default$iv = null;
                    this.L$0 = $this$launch;
                    this.L$1 = $this$withLock_u24default$iv5;
                    this.L$2 = link2;
                    this.L$3 = cdpSession2;
                    this.L$4 = webDevtools2;
                    this.label = 1;
                    if ($this$withLock_u24default$iv5.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                    $this$withLock_u24default$iv3 = null;
                    link = link2;
                    webDevtools = webDevtools2;
                    cdpSession = cdpSession2;
                    try {
                        if (link.getSession() == cdpSession && !link.getMobile()) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                this.L$0 = $this$withLock_u24default$iv2;
                                this.L$1 = link;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.label = 2;
                                if (webDevtools.configure(link, cdpSession, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex = $this$withLock_u24default$iv3;
                                owner$iv = $this$withLock_u24default$iv;
                                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                                $i$f$withLock = 0;
                                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                                $this$withLock_u24default$iv = owner$iv;
                                it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it != null) {
                                    Log.w(WebDevtools.TAG, "re-fit tab " + link.getTab().getId() + ": " + it.getMessage());
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mutex = $this$withLock_u24default$iv3;
                                owner$iv = $this$withLock_u24default$iv;
                                $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                                $i$f$withLock = 0;
                                try {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                } catch (Throwable th3) {
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                                    $this$withLock_u24default$iv = owner$iv;
                                    th = th3;
                                    $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                                    throw th;
                                }
                            }
                            break;
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                        Object owner$iv2 = Unit.INSTANCE;
                        return owner$iv2;
                    } catch (Throwable th4) {
                        th = th4;
                        $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                        throw th;
                    }
                case 1:
                    $this$withLock_u24default$iv3 = null;
                    webDevtools = (WebDevtools) this.L$4;
                    CdpSession cdpSession3 = (CdpSession) this.L$3;
                    Link link3 = (Link) this.L$2;
                    $this$withLock_u24default$iv = null;
                    $this$withLock_u24default$iv2 = (Mutex) this.L$1;
                    ResultKt.throwOnFailure($result);
                    cdpSession = cdpSession3;
                    link = link3;
                    if (link.getSession() == cdpSession) {
                        Result.Companion companion3 = Result.INSTANCE;
                        this.L$0 = $this$withLock_u24default$iv2;
                        this.L$1 = link;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 2;
                        if (webDevtools.configure(link, cdpSession, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = $this$withLock_u24default$iv3;
                        owner$iv = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                        $i$f$withLock = 0;
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                        $this$withLock_u24default$iv = owner$iv;
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            Log.w(WebDevtools.TAG, "re-fit tab " + link.getTab().getId() + ": " + it.getMessage());
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                    Object owner$iv3 = Unit.INSTANCE;
                    return owner$iv3;
                case 2:
                    mutex = null;
                    $i$f$withLock = 0;
                    link = (Link) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv4 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th5) {
                        th = th5;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        break;
                    }
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                    $this$withLock_u24default$iv = owner$iv;
                    it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        Log.w(WebDevtools.TAG, "re-fit tab " + link.getTab().getId() + ": " + it.getMessage());
                    }
                    Unit unit3 = Unit.INSTANCE;
                    $this$withLock_u24default$iv2.unlock($this$withLock_u24default$iv);
                    Object owner$iv4 = Unit.INSTANCE;
                    return owner$iv4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void release(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.remove(tab);
        if (link == null) {
            return;
        }
        CdpSession s = link.getSession();
        if (s != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new WebDevtools$release$1$1(s, null), 3, null);
        }
        link.setSession(null);
    }

    public final void setSiteMode(String host, boolean mobile) {
        Intrinsics.checkNotNullParameter(host, "host");
        SiteModes siteModes = this.modes;
        if (siteModes != null) {
            siteModes.set(host, mobile);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$resetProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C11191 extends FunctionReferenceImpl implements Function1<WebTab, CdpSession> {
        C11191(Object obj) {
            super(1, obj, WebDevtools.class, "cached", "cached(Lcom/mibot/cap/web/WebTab;)Lcom/mibot/core/cap/web/cdp/CdpSession;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CdpSession invoke(WebTab p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((WebDevtools) this.receiver).cached(p0);
        }
    }

    public final void resetProvider() {
        this.provider = new C11191(this);
    }

    public final void resetRoute() {
        this.path = null;
        this.directFailed = false;
        this._route.setValue(Route.Unknown);
        this._available.setValue(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001c\u0010'\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001e\u0010*\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001a\u00109\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010\u001dR\u001a\u0010<\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001b\"\u0004\bP\u0010\u001dR\u001e\u0010Q\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bR\u0010D\"\u0004\bS\u0010FR\u001c\u0010T\u001a\u0004\u0018\u00010UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0015\"\u0004\b\\\u0010\u0017¨\u0006]"}, d2 = {"Lcom/mibot/cap/web/cdp/WebDevtools$Link;", "", "tab", "Lcom/mibot/cap/web/WebTab;", "<init>", "(Lcom/mibot/cap/web/WebTab;)V", "getTab", "()Lcom/mibot/cap/web/WebTab;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "getLock", "()Lkotlinx/coroutines/sync/Mutex;", "session", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "getSession", "()Lcom/mibot/core/cap/web/cdp/CdpSession;", "setSession", "(Lcom/mibot/core/cap/web/cdp/CdpSession;)V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "mobile", "", "getMobile", "()Z", "setMobile", "(Z)V", "policy", "Lkotlin/Function1;", "getPolicy", "()Lkotlin/jvm/functions/Function1;", "setPolicy", "(Lkotlin/jvm/functions/Function1;)V", "handOperated", "getHandOperated", "setHandOperated", "acceptLanguage", "getAcceptLanguage", "setAcceptLanguage", "configured", "getConfigured", "()Ljava/lang/Boolean;", "setConfigured", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "degradedAt", "", "getDegradedAt", "()J", "setDegradedAt", "(J)V", "loadedBeforeAttach", "getLoadedBeforeAttach", "setLoadedBeforeAttach", "everAttached", "getEverAttached", "setEverAttached", "inputScale", "", "getInputScale", "()D", "setInputScale", "(D)V", "baseDpr", "getBaseDpr", "()Ljava/lang/Double;", "setBaseDpr", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "baseDprDisplay", "", "getBaseDprDisplay", "()I", "setBaseDprDisplay", "(I)V", "metricsSet", "getMetricsSet", "setMetricsSet", "emulatedDpr", "getEmulatedDpr", "setEmulatedDpr", "identityScript", "Landroidx/webkit/ScriptHandler;", "getIdentityScript", "()Landroidx/webkit/ScriptHandler;", "setIdentityScript", "(Landroidx/webkit/ScriptHandler;)V", "sessionScriptId", "getSessionScriptId", "setSessionScriptId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Link {
        private volatile String acceptLanguage;
        private volatile Double baseDpr;
        private volatile int baseDprDisplay;
        private volatile Boolean configured;
        private volatile long degradedAt;
        private volatile Double emulatedDpr;
        private volatile boolean everAttached;
        private volatile boolean handOperated;
        private ScriptHandler identityScript;
        private volatile double inputScale;
        private volatile boolean loadedBeforeAttach;
        private final Mutex lock;
        private volatile boolean metricsSet;
        private volatile boolean mobile;
        private volatile Function1<? super String, Boolean> policy;
        private volatile CdpSession session;
        private volatile String sessionScriptId;
        private final WebTab tab;
        private volatile String targetId;

        public Link(WebTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            this.tab = tab;
            this.lock = MutexKt.Mutex$default(false, 1, null);
            this.inputScale = 1.0d;
            this.baseDprDisplay = -1;
        }

        public final WebTab getTab() {
            return this.tab;
        }

        public final Mutex getLock() {
            return this.lock;
        }

        public final CdpSession getSession() {
            return this.session;
        }

        public final void setSession(CdpSession cdpSession) {
            this.session = cdpSession;
        }

        public final String getTargetId() {
            return this.targetId;
        }

        public final void setTargetId(String str) {
            this.targetId = str;
        }

        public final boolean getMobile() {
            return this.mobile;
        }

        public final void setMobile(boolean z) {
            this.mobile = z;
        }

        public final Function1<String, Boolean> getPolicy() {
            return this.policy;
        }

        public final void setPolicy(Function1<? super String, Boolean> function1) {
            this.policy = function1;
        }

        public final boolean getHandOperated() {
            return this.handOperated;
        }

        public final void setHandOperated(boolean z) {
            this.handOperated = z;
        }

        public final String getAcceptLanguage() {
            return this.acceptLanguage;
        }

        public final void setAcceptLanguage(String str) {
            this.acceptLanguage = str;
        }

        public final Boolean getConfigured() {
            return this.configured;
        }

        public final void setConfigured(Boolean bool) {
            this.configured = bool;
        }

        public final long getDegradedAt() {
            return this.degradedAt;
        }

        public final void setDegradedAt(long j) {
            this.degradedAt = j;
        }

        public final boolean getLoadedBeforeAttach() {
            return this.loadedBeforeAttach;
        }

        public final void setLoadedBeforeAttach(boolean z) {
            this.loadedBeforeAttach = z;
        }

        public final boolean getEverAttached() {
            return this.everAttached;
        }

        public final void setEverAttached(boolean z) {
            this.everAttached = z;
        }

        public final double getInputScale() {
            return this.inputScale;
        }

        public final void setInputScale(double d) {
            this.inputScale = d;
        }

        public final Double getBaseDpr() {
            return this.baseDpr;
        }

        public final void setBaseDpr(Double d) {
            this.baseDpr = d;
        }

        public final int getBaseDprDisplay() {
            return this.baseDprDisplay;
        }

        public final void setBaseDprDisplay(int i) {
            this.baseDprDisplay = i;
        }

        public final boolean getMetricsSet() {
            return this.metricsSet;
        }

        public final void setMetricsSet(boolean z) {
            this.metricsSet = z;
        }

        public final Double getEmulatedDpr() {
            return this.emulatedDpr;
        }

        public final void setEmulatedDpr(Double d) {
            this.emulatedDpr = d;
        }

        public final ScriptHandler getIdentityScript() {
            return this.identityScript;
        }

        public final void setIdentityScript(ScriptHandler scriptHandler) {
            this.identityScript = scriptHandler;
        }

        public final String getSessionScriptId() {
            return this.sessionScriptId;
        }

        public final void setSessionScriptId(String str) {
            this.sessionScriptId = str;
        }
    }

    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/cdp/WebDevtools$Path;", "", "route", "Lcom/mibot/cap/web/cdp/WebDevtools$Route;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/mibot/core/cap/web/cdp/CdpTransport;", "<init>", "(Lcom/mibot/cap/web/cdp/WebDevtools$Route;Lcom/mibot/core/cap/web/cdp/CdpTransport;)V", "getRoute", "()Lcom/mibot/cap/web/cdp/WebDevtools$Route;", "getTransport", "()Lcom/mibot/core/cap/web/cdp/CdpTransport;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Path {
        private final Route route;
        private final CdpTransport transport;

        public Path(Route route, CdpTransport transport) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(transport, "transport");
            this.route = route;
            this.transport = transport;
        }

        public final Route getRoute() {
            return this.route;
        }

        public final CdpTransport getTransport() {
            return this.transport;
        }
    }

    private final String getSocketName() {
        return DevtoolsSocket.INSTANCE.name(Process.myPid());
    }

    private final synchronized void init(Context context, WebSettings st) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        UserAgentMetadata probe;
        List engine;
        JsonObject jsonObjectMetadata;
        UserAgentMetadata userAgentMetadataBuild;
        Iterable brandVersionList;
        if (!this.debuggingOn) {
            WebView.setWebContentsDebuggingEnabled(true);
            this.debuggingOn = true;
        }
        if (this.modes == null) {
            this.modes = new SiteModes(new File(context.getApplicationContext().getFilesDir(), WebToolKt.WEB));
        }
        if (this.appContext == null) {
            this.appContext = context.getApplicationContext();
        }
        if (this.desktopUa != null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebDevtools webDevtools = this;
            objM13175constructorimpl = Result.m13175constructorimpl(WebSettings.getDefaultUserAgent(context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        String defaultUa = (String) objM13175constructorimpl;
        this.defaultUa = defaultUa;
        DesktopProfile desktopProfile = DesktopProfile.INSTANCE;
        Intrinsics.checkNotNull(defaultUa);
        Pair<String, String> pairVersion = desktopProfile.version(defaultUa);
        if (pairVersion == null) {
            pairVersion = TuplesKt.to("120", "120.0.0.0");
        }
        String major = pairVersion.component1();
        String full = pairVersion.component2();
        boolean metadataOk = WebViewFeature.isFeatureSupported("USER_AGENT_METADATA");
        if (metadataOk) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                WebDevtools webDevtools2 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(WebSettingsCompat.getUserAgentMetadata(st));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            probe = (UserAgentMetadata) objM13175constructorimpl2;
        } else {
            probe = null;
        }
        if (probe == null || (brandVersionList = probe.getBrandVersionList()) == null) {
            engine = null;
        } else {
            Iterable $this$map$iv = brandVersionList;
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UserAgentMetadata.BrandVersion it = (UserAgentMetadata.BrandVersion) item$iv$iv;
                String brand = it.getBrand();
                String defaultUa2 = defaultUa;
                Intrinsics.checkNotNullExpressionValue(brand, "getBrand(...)");
                String majorVersion = it.getMajorVersion();
                Iterable $this$map$iv2 = $this$map$iv;
                Intrinsics.checkNotNullExpressionValue(majorVersion, "getMajorVersion(...)");
                String fullVersion = it.getFullVersion();
                Intrinsics.checkNotNullExpressionValue(fullVersion, "getFullVersion(...)");
                destination$iv$iv.add(new Brand(brand, majorVersion, fullVersion));
                defaultUa = defaultUa2;
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map;
            }
            engine = (List) destination$iv$iv;
        }
        List<Brand> listBrands = DesktopProfile.INSTANCE.brands(engine, major, full);
        this.defaultMetadata = probe;
        if (probe != null) {
            UserAgentMetadata m = probe;
            int i = 0;
            DesktopProfile desktopProfile2 = DesktopProfile.INSTANCE;
            Iterable brandVersionList2 = m.getBrandVersionList();
            Intrinsics.checkNotNullExpressionValue(brandVersionList2, "getBrandVersionList(...)");
            Iterable $this$map$iv3 = brandVersionList2;
            int $i$f$map2 = 0;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv2 : $this$map$iv3) {
                UserAgentMetadata.BrandVersion it2 = (UserAgentMetadata.BrandVersion) item$iv$iv2;
                List engine2 = engine;
                String brand2 = it2.getBrand();
                int i2 = i;
                Intrinsics.checkNotNullExpressionValue(brand2, "getBrand(...)");
                String majorVersion2 = it2.getMajorVersion();
                Iterable $this$map$iv4 = $this$map$iv3;
                Intrinsics.checkNotNullExpressionValue(majorVersion2, "getMajorVersion(...)");
                String fullVersion2 = it2.getFullVersion();
                Intrinsics.checkNotNullExpressionValue(fullVersion2, "getFullVersion(...)");
                destination$iv$iv2.add(new Brand(brand2, majorVersion2, fullVersion2));
                $this$map$iv3 = $this$map$iv4;
                $i$f$map2 = $i$f$map2;
                probe = probe;
                engine = engine2;
                i = i2;
            }
            ArrayList arrayList = (List) destination$iv$iv2;
            String fullVersion3 = m.getFullVersion();
            if (fullVersion3 == null) {
                fullVersion3 = "";
            }
            String str = fullVersion3;
            String platform = m.getPlatform();
            if (platform == null) {
                platform = "";
            }
            String str2 = platform;
            String platformVersion = m.getPlatformVersion();
            if (platformVersion == null) {
                platformVersion = "";
            }
            String str3 = platformVersion;
            String architecture = m.getArchitecture();
            if (architecture == null) {
                architecture = "";
            }
            String str4 = architecture;
            String model = m.getModel();
            if (model == null) {
                model = "";
            }
            jsonObjectMetadata = desktopProfile2.metadata(arrayList, str, str2, str3, str4, model, m.isMobile(), m.getBitness() == 0 ? "" : String.valueOf(m.getBitness()), m.isWow64());
        } else {
            jsonObjectMetadata = null;
        }
        this.defaultMetadataJson = jsonObjectMetadata;
        if (metadataOk) {
            UserAgentMetadata.Builder builder = new UserAgentMetadata.Builder();
            List<Brand> $this$map$iv5 = listBrands;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
            for (Object item$iv$iv3 : $this$map$iv5) {
                Brand it3 = (Brand) item$iv$iv3;
                destination$iv$iv3.add(new UserAgentMetadata.BrandVersion.Builder().setBrand(it3.getBrand()).setMajorVersion(it3.getMajor()).setFullVersion(it3.getFull()).build());
                $this$map$iv5 = $this$map$iv5;
            }
            userAgentMetadataBuild = builder.setBrandVersionList((List) destination$iv$iv3).setFullVersion(full).setPlatform(DesktopProfile.PLATFORM).setPlatformVersion("").setArchitecture("x86").setModel("").setMobile(false).setBitness(64).setWow64(false).build();
        } else {
            userAgentMetadataBuild = null;
        }
        this.desktopMetadata = userAgentMetadataBuild;
        this.desktop = DesktopProfile.INSTANCE.userAgentOverride(major, full, listBrands);
        this.desktopUa = DesktopProfile.INSTANCE.userAgent(major);
    }

    private final String chosenAcceptLanguage() {
        Object objM13175constructorimpl;
        Context it = this.appContext;
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                objM13175constructorimpl = Result.m13175constructorimpl(AppLanguage.INSTANCE.current(it).getTag());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String tag = (String) objM13175constructorimpl;
            if (tag != null) {
                PageLanguage pageLanguage = PageLanguage.INSTANCE;
                String languageTag = ULocale.addLikelySubtags(ULocale.forLanguageTag(tag)).toLanguageTag();
                Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
                return pageLanguage.acceptLanguage(languageTag);
            }
        }
        return null;
    }

    private final void applySettings(WebSettings st, boolean mobile) {
        st.setUserAgentString(mobile ? null : this.desktopUa);
        st.setUseWideViewPort(!mobile);
        st.setLoadWithOverviewMode(!mobile);
        UserAgentMetadata meta = mobile ? this.defaultMetadata : this.desktopMetadata;
        if (meta != null && WebViewFeature.isFeatureSupported("USER_AGENT_METADATA")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                WebSettingsCompat.setUserAgentMetadata(st, meta);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CdpSession cached(WebTab tab) {
        Link link = this.links.get(tab);
        if (link == null) {
            return null;
        }
        CdpSession it = link.getSession();
        if (it != null) {
            if (it.getClosed().getValue().booleanValue()) {
                it = null;
            }
            if (it != null) {
                return it;
            }
        }
        if (!tab.getDestroyed() && !link.getLock().isLocked() && retryAllowed(link)) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11043(link, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$cached$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$cached$3", f = "WebDevtools.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
    static final class C11043 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11043(Link link, Continuation<? super C11043> continuation) {
            super(2, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebDevtools.this.new C11043(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11043) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (WebDevtools.this.attach(this.$link, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final boolean retryAllowed(Link link) {
        return link.getDegradedAt() == 0 || SystemClock.elapsedRealtime() - link.getDegradedAt() >= 60000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x0221  */
    /* JADX WARN: Code duplicated, block: B:107:0x023b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x027f A[Catch: all -> 0x02af, TryCatch #6 {all -> 0x02af, blocks: (B:119:0x027f, B:121:0x028e, B:116:0x0262), top: B:205:0x0262 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x028e A[Catch: all -> 0x02af, TRY_LEAVE, TryCatch #6 {all -> 0x02af, blocks: (B:119:0x027f, B:121:0x028e, B:116:0x0262), top: B:205:0x0262 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:148:0x0319 A[Catch: all -> 0x039e, TryCatch #28 {all -> 0x039e, blocks: (B:146:0x0313, B:148:0x0319, B:149:0x0344, B:151:0x034a, B:153:0x0350, B:155:0x0356, B:157:0x035c), top: B:237:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x034a A[Catch: all -> 0x039e, TryCatch #28 {all -> 0x039e, blocks: (B:146:0x0313, B:148:0x0319, B:149:0x0344, B:151:0x034a, B:153:0x0350, B:155:0x0356, B:157:0x035c), top: B:237:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03d2 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:203:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x01db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0166  */
    /* JADX WARN: Code duplicated, block: B:57:0x0178  */
    /* JADX WARN: Code duplicated, block: B:58:0x017a  */
    /* JADX WARN: Code duplicated, block: B:61:0x017e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0181  */
    /* JADX WARN: Code duplicated, block: B:67:0x018f A[Catch: all -> 0x03d9, TRY_ENTER, TryCatch #25 {all -> 0x03d9, blocks: (B:52:0x0160, B:67:0x018f, B:69:0x0199, B:71:0x019f, B:73:0x01a7), top: B:231:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0199 A[Catch: all -> 0x03d9, TryCatch #25 {all -> 0x03d9, blocks: (B:52:0x0160, B:67:0x018f, B:69:0x0199, B:71:0x019f, B:73:0x01a7), top: B:231:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x0204  */
    /* JADX WARN: Code duplicated, block: B:95:0x0205  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00e7: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$f$withLock' int)]), block:B:36:0x00e5 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00f7: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$f$withLock' int)]), block:B:40:0x00f5 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00e8: MOVE (r7 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:36:0x00e5 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00f8: MOVE (r7 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY] A[D('owner$iv' java.lang.Object)]), block:B:40:0x00f5 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00e9: MOVE (r8 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:36:0x00e5 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00f9: MOVE (r8 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)]), block:B:40:0x00f5 */
    public final Object attach(Link link, Continuation<? super CdpSession> continuation) {
        AnonymousClass1 anonymousClass1;
        Object owner$iv;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv3;
        Mutex $this$withLock_u24default$iv3;
        WebDevtools webDevtools;
        int $i$f$withLock;
        Link link2;
        Mutex $this$withLock_u24default$iv4;
        CdpSession it;
        WebTab tab;
        Object objPath;
        Link link3;
        Object owner$iv4;
        int $i$f$withLock2;
        Mutex $this$withLock_u24default$iv5;
        Object link4;
        WebTab tab2;
        WebDevtools webDevtools2;
        boolean z;
        Path p;
        Mutex $this$withLock_u24default$iv6;
        WebDevtools webDevtools3;
        Object owner$iv5;
        Path p2;
        String it2;
        Object objReopen;
        Object objFind;
        CdpSession cdpSession;
        CdpSession cdpSession2;
        CdpSession s;
        int $i$f$withLock3;
        String str;
        int $i$f$withLock4;
        WebTab tab3;
        CdpSession s2;
        WebDevtools $this$attach_u24lambda_u2430_u24lambda_u2428;
        Object owner$iv6;
        Link link5;
        Mutex $this$withLock_u24default$iv7;
        Object owner$iv7;
        int $i$f$withLock5;
        Object obj;
        Mutex mutex;
        Object objM13175constructorimpl;
        WebDevtools webDevtools4;
        Link link6;
        Throwable it3;
        Object obj2;
        CdpSession s3;
        WebDevtools webDevtools5;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    webDevtools = this;
                    Mutex $this$withLock_u24default$iv8 = link.getLock();
                    $i$f$withLock = 0;
                    anonymousClass2.L$0 = webDevtools;
                    anonymousClass2.L$1 = link;
                    anonymousClass2.L$2 = $this$withLock_u24default$iv8;
                    anonymousClass2.label = 1;
                    if ($this$withLock_u24default$iv8.lock(null, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv2 = null;
                    link2 = link;
                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv8;
                    try {
                        it = link2.getSession();
                        if (it != null) {
                            tab = link2.getTab();
                            if (!tab.getDestroyed()) {
                            }
                            $this$withLock_u24default$iv4.unlock(owner$iv2);
                            return null;
                        }
                        try {
                            if (it.getClosed().getValue().booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                it = null;
                            }
                            if (it != null) {
                                CdpSession cdpSession3 = it;
                                $this$withLock_u24default$iv4.unlock(owner$iv2);
                                return cdpSession3;
                            }
                            tab = link2.getTab();
                            if (!tab.getDestroyed() || tab.getCrashed() || webDevtools.links.get(tab) != link2 || !webDevtools.retryAllowed(link2)) {
                                $this$withLock_u24default$iv4.unlock(owner$iv2);
                                return null;
                            }
                            try {
                                anonymousClass2.L$0 = webDevtools;
                                anonymousClass2.L$1 = link2;
                                anonymousClass2.L$2 = $this$withLock_u24default$iv4;
                                anonymousClass2.L$3 = tab;
                                anonymousClass2.label = 2;
                                objPath = webDevtools.path(anonymousClass2);
                                if (objPath == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                link3 = link2;
                                int i = $i$f$withLock;
                                owner$iv4 = owner$iv2;
                                $i$f$withLock2 = i;
                                WebDevtools webDevtools6 = webDevtools;
                                $this$withLock_u24default$iv5 = $this$withLock_u24default$iv4;
                                link4 = null;
                                tab2 = tab;
                                webDevtools2 = webDevtools6;
                                try {
                                    p = (Path) objPath;
                                    if (p == null) {
                                        $this$withLock_u24default$iv5.unlock(owner$iv4);
                                        return null;
                                    }
                                    try {
                                        try {
                                            it2 = link3.getTargetId();
                                            if (it2 != null) {
                                                try {
                                                    anonymousClass2.L$0 = webDevtools2;
                                                    anonymousClass2.L$1 = link3;
                                                    anonymousClass2.L$2 = $this$withLock_u24default$iv5;
                                                    anonymousClass2.L$3 = tab2;
                                                    anonymousClass2.L$4 = p;
                                                    anonymousClass2.label = 3;
                                                    objReopen = webDevtools2.reopen(p, it2, anonymousClass2);
                                                    if (objReopen == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                                    webDevtools3 = webDevtools2;
                                                    owner$iv5 = owner$iv4;
                                                    p2 = p;
                                                    try {
                                                        cdpSession = (CdpSession) objReopen;
                                                        if (cdpSession == null) {
                                                            cdpSession2 = cdpSession;
                                                        }
                                                    } catch (CancellationException e) {
                                                        e = e;
                                                        owner$iv2 = owner$iv5;
                                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                        try {
                                                            throw e;
                                                        } catch (Throwable th) {
                                                            e = th;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        try {
                                                            try {
                                                                Log.w(TAG, "attach tab " + tab2.getId() + ": " + e.getMessage());
                                                                cdpSession2 = null;
                                                            } catch (Throwable th2) {
                                                                e = th2;
                                                                owner$iv2 = owner$iv5;
                                                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                            }
                                                        } catch (Throwable th3) {
                                                            e = th3;
                                                            owner$iv2 = owner$iv5;
                                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                        }
                                                    } catch (Throwable th4) {
                                                        e = th4;
                                                        owner$iv2 = owner$iv5;
                                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                    }
                                                    s = cdpSession2;
                                                    if (s == null) {
                                                        link3.setDegradedAt(SystemClock.elapsedRealtime());
                                                        if (p2.getRoute() == Route.Relay) {
                                                            anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                                                            anonymousClass2.L$1 = null;
                                                            anonymousClass2.L$2 = null;
                                                            anonymousClass2.L$3 = null;
                                                            anonymousClass2.L$4 = null;
                                                            anonymousClass2.label = 5;
                                                            if (webDevtools3.invalidate(p2, anonymousClass2) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            $i$f$withLock5 = $i$f$withLock2;
                                                            obj = link4;
                                                            mutex = $this$withLock_u24default$iv6;
                                                            $this$withLock_u24default$iv6 = mutex;
                                                        }
                                                        $this$withLock_u24default$iv6.unlock(owner$iv5);
                                                        return null;
                                                    }
                                                    try {
                                                        link3.setSession(s);
                                                        $i$f$withLock3 = $i$f$withLock2;
                                                        str = TAG;
                                                        try {
                                                            link3.setDegradedAt(0L);
                                                            link3.setConfigured(null);
                                                            link3.setMetricsSet(false);
                                                            link3.setSessionScriptId(null);
                                                            try {
                                                                Result.Companion companion = Result.INSTANCE;
                                                                $this$attach_u24lambda_u2430_u24lambda_u2428 = webDevtools3;
                                                                anonymousClass2.L$0 = webDevtools3;
                                                                anonymousClass2.L$1 = link3;
                                                                anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                                                                anonymousClass2.L$3 = tab2;
                                                                anonymousClass2.L$4 = s;
                                                                anonymousClass2.label = 6;
                                                                if ($this$attach_u24lambda_u2430_u24lambda_u2428.configure(link3, s, anonymousClass2) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                $i$f$withLock4 = $i$f$withLock3;
                                                                owner$iv6 = link4;
                                                                link5 = link3;
                                                                $this$withLock_u24default$iv7 = $this$withLock_u24default$iv6;
                                                                owner$iv7 = owner$iv5;
                                                                tab3 = tab2;
                                                                s2 = s;
                                                                try {
                                                                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                                                    webDevtools4 = webDevtools3;
                                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                                                                    link6 = link5;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                                                                    link3 = link5;
                                                                    link4 = owner$iv6;
                                                                    owner$iv2 = owner$iv7;
                                                                    try {
                                                                        Result.Companion companion2 = Result.INSTANCE;
                                                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                                        owner$iv7 = owner$iv2;
                                                                        owner$iv6 = link4;
                                                                        webDevtools4 = webDevtools3;
                                                                        link6 = link3;
                                                                    } catch (Throwable th6) {
                                                                        e = th6;
                                                                    }
                                                                }
                                                                try {
                                                                    it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                                    if (it3 != null) {
                                                                        Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                                                                    }
                                                                    if (link6.getEverAttached() && link6.getLoadedBeforeAttach() && (!link6.getMobile() || link6.getAcceptLanguage() != null)) {
                                                                        MainCoroutineDispatcher main = Dispatchers.getMain();
                                                                        WebDevtools$attach$2$5 webDevtools$attach$2$5 = new WebDevtools$attach$2$5(tab3, null);
                                                                        anonymousClass2.L$0 = webDevtools4;
                                                                        anonymousClass2.L$1 = link6;
                                                                        anonymousClass2.L$2 = $this$withLock_u24default$iv2;
                                                                        anonymousClass2.L$3 = s2;
                                                                        anonymousClass2.L$4 = null;
                                                                        anonymousClass2.label = 7;
                                                                        if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass2) == coroutine_suspended) {
                                                                            return coroutine_suspended;
                                                                        }
                                                                        obj2 = owner$iv6;
                                                                        s3 = s2;
                                                                        owner$iv2 = owner$iv7;
                                                                        webDevtools5 = webDevtools4;
                                                                        s2 = s3;
                                                                        owner$iv7 = owner$iv2;
                                                                        webDevtools4 = webDevtools5;
                                                                    }
                                                                    try {
                                                                        link6.setEverAttached(true);
                                                                        webDevtools4.watch(link6, s2);
                                                                        $this$withLock_u24default$iv2.unlock(owner$iv7);
                                                                        return s2;
                                                                    } catch (Throwable th7) {
                                                                        e = th7;
                                                                        owner$iv2 = owner$iv7;
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    e = th8;
                                                                    owner$iv2 = owner$iv7;
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                $i$f$withLock4 = $i$f$withLock3;
                                                                owner$iv2 = owner$iv5;
                                                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                                tab3 = tab2;
                                                                s2 = s;
                                                                Result.Companion companion3 = Result.INSTANCE;
                                                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                                owner$iv7 = owner$iv2;
                                                                owner$iv6 = link4;
                                                                webDevtools4 = webDevtools3;
                                                                link6 = link3;
                                                                it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                                if (it3 != null) {
                                                                    Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                                                                }
                                                                if (link6.getEverAttached()) {
                                                                }
                                                                link6.setEverAttached(true);
                                                                webDevtools4.watch(link6, s2);
                                                                $this$withLock_u24default$iv2.unlock(owner$iv7);
                                                                return s2;
                                                            }
                                                        } catch (Throwable th10) {
                                                            e = th10;
                                                            owner$iv2 = owner$iv5;
                                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                        }
                                                    } catch (Throwable th11) {
                                                        e = th11;
                                                        owner$iv2 = owner$iv5;
                                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv6;
                                                    }
                                                } catch (CancellationException e3) {
                                                    e = e3;
                                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                                    owner$iv2 = owner$iv4;
                                                    throw e;
                                                }
                                            } else {
                                                $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                                webDevtools3 = webDevtools2;
                                                owner$iv5 = owner$iv4;
                                                p2 = p;
                                            }
                                            anonymousClass2.L$0 = webDevtools3;
                                            anonymousClass2.L$1 = link3;
                                            anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                                            anonymousClass2.L$3 = tab2;
                                            anonymousClass2.L$4 = p2;
                                            anonymousClass2.label = 4;
                                            objFind = webDevtools3.find(p2, link3, anonymousClass2);
                                            if (objFind == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            cdpSession2 = (CdpSession) objFind;
                                        } catch (CancellationException e4) {
                                            e = e4;
                                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                            owner$iv2 = owner$iv4;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                                        webDevtools3 = webDevtools2;
                                        owner$iv5 = owner$iv4;
                                        p2 = p;
                                        Log.w(TAG, "attach tab " + tab2.getId() + ": " + e.getMessage());
                                        cdpSession2 = null;
                                    } catch (Throwable th12) {
                                        e = th12;
                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                        owner$iv2 = owner$iv4;
                                    }
                                    s = cdpSession2;
                                    if (s == null) {
                                        link3.setDegradedAt(SystemClock.elapsedRealtime());
                                        if (p2.getRoute() == Route.Relay) {
                                            anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.L$2 = null;
                                            anonymousClass2.L$3 = null;
                                            anonymousClass2.L$4 = null;
                                            anonymousClass2.label = 5;
                                            if (webDevtools3.invalidate(p2, anonymousClass2) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $i$f$withLock5 = $i$f$withLock2;
                                            obj = link4;
                                            mutex = $this$withLock_u24default$iv6;
                                            $this$withLock_u24default$iv6 = mutex;
                                        }
                                        $this$withLock_u24default$iv6.unlock(owner$iv5);
                                        return null;
                                    }
                                    link3.setSession(s);
                                    $i$f$withLock3 = $i$f$withLock2;
                                    str = TAG;
                                    link3.setDegradedAt(0L);
                                    link3.setConfigured(null);
                                    link3.setMetricsSet(false);
                                    link3.setSessionScriptId(null);
                                    Result.Companion companion4 = Result.INSTANCE;
                                    $this$attach_u24lambda_u2430_u24lambda_u2428 = webDevtools3;
                                    anonymousClass2.L$0 = webDevtools3;
                                    anonymousClass2.L$1 = link3;
                                    anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                                    anonymousClass2.L$3 = tab2;
                                    anonymousClass2.L$4 = s;
                                    anonymousClass2.label = 6;
                                    if ($this$attach_u24lambda_u2430_u24lambda_u2428.configure(link3, s, anonymousClass2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $i$f$withLock4 = $i$f$withLock3;
                                    owner$iv6 = link4;
                                    link5 = link3;
                                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv6;
                                    owner$iv7 = owner$iv5;
                                    tab3 = tab2;
                                    s2 = s;
                                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                    webDevtools4 = webDevtools3;
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                                    link6 = link5;
                                    it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (it3 != null) {
                                        Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                                    }
                                    if (link6.getEverAttached()) {
                                    }
                                    link6.setEverAttached(true);
                                    webDevtools4.watch(link6, s2);
                                    $this$withLock_u24default$iv2.unlock(owner$iv7);
                                    return s2;
                                } catch (Throwable th13) {
                                    e = th13;
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                                    owner$iv2 = owner$iv4;
                                }
                            } catch (Throwable th14) {
                                e = th14;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                            }
                        } catch (Throwable th15) {
                            e = th15;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                        }
                    } catch (Throwable th16) {
                        e = th16;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                    }
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw e;
                case 1:
                    Mutex mutex2 = (Mutex) anonymousClass2.L$2;
                    Link link7 = (Link) anonymousClass2.L$1;
                    webDevtools = (WebDevtools) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    $i$f$withLock = 0;
                    link2 = link7;
                    $this$withLock_u24default$iv4 = mutex2;
                    owner$iv2 = null;
                    it = link2.getSession();
                    if (it != null) {
                        tab = link2.getTab();
                        if (!tab.getDestroyed()) {
                        }
                        $this$withLock_u24default$iv4.unlock(owner$iv2);
                        return null;
                    }
                    if (it.getClosed().getValue().booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        it = null;
                    }
                    if (it != null) {
                        CdpSession cdpSession4 = it;
                        $this$withLock_u24default$iv4.unlock(owner$iv2);
                        return cdpSession4;
                    }
                    tab = link2.getTab();
                    if (!tab.getDestroyed()) {
                    }
                    $this$withLock_u24default$iv4.unlock(owner$iv2);
                    return null;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw e;
                case 2:
                    $i$f$withLock2 = 0;
                    WebTab tab4 = (WebTab) anonymousClass2.L$3;
                    $this$withLock_u24default$iv5 = (Mutex) anonymousClass2.L$2;
                    Link link8 = (Link) anonymousClass2.L$1;
                    WebDevtools webDevtools7 = (WebDevtools) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objPath = $result;
                        link3 = link8;
                        webDevtools2 = webDevtools7;
                        owner$iv4 = null;
                        tab2 = tab4;
                        link4 = null;
                        p = (Path) objPath;
                        if (p == null) {
                            $this$withLock_u24default$iv5.unlock(owner$iv4);
                            return null;
                        }
                        it2 = link3.getTargetId();
                        if (it2 != null) {
                            anonymousClass2.L$0 = webDevtools2;
                            anonymousClass2.L$1 = link3;
                            anonymousClass2.L$2 = $this$withLock_u24default$iv5;
                            anonymousClass2.L$3 = tab2;
                            anonymousClass2.L$4 = p;
                            anonymousClass2.label = 3;
                            objReopen = webDevtools2.reopen(p, it2, anonymousClass2);
                            if (objReopen == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                            webDevtools3 = webDevtools2;
                            owner$iv5 = owner$iv4;
                            p2 = p;
                            cdpSession = (CdpSession) objReopen;
                            if (cdpSession == null) {
                                cdpSession2 = cdpSession;
                            }
                            s = cdpSession2;
                            if (s == null) {
                                link3.setDegradedAt(SystemClock.elapsedRealtime());
                                if (p2.getRoute() == Route.Relay) {
                                    anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 5;
                                    if (webDevtools3.invalidate(p2, anonymousClass2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $i$f$withLock5 = $i$f$withLock2;
                                    obj = link4;
                                    mutex = $this$withLock_u24default$iv6;
                                    $this$withLock_u24default$iv6 = mutex;
                                }
                                $this$withLock_u24default$iv6.unlock(owner$iv5);
                                return null;
                            }
                            link3.setSession(s);
                            $i$f$withLock3 = $i$f$withLock2;
                            str = TAG;
                            link3.setDegradedAt(0L);
                            link3.setConfigured(null);
                            link3.setMetricsSet(false);
                            link3.setSessionScriptId(null);
                            Result.Companion companion5 = Result.INSTANCE;
                            $this$attach_u24lambda_u2430_u24lambda_u2428 = webDevtools3;
                            anonymousClass2.L$0 = webDevtools3;
                            anonymousClass2.L$1 = link3;
                            anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                            anonymousClass2.L$3 = tab2;
                            anonymousClass2.L$4 = s;
                            anonymousClass2.label = 6;
                            if ($this$attach_u24lambda_u2430_u24lambda_u2428.configure(link3, s, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $i$f$withLock4 = $i$f$withLock3;
                            owner$iv6 = link4;
                            link5 = link3;
                            $this$withLock_u24default$iv7 = $this$withLock_u24default$iv6;
                            owner$iv7 = owner$iv5;
                            tab3 = tab2;
                            s2 = s;
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            webDevtools4 = webDevtools3;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                            link6 = link5;
                            it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it3 != null) {
                                Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                            }
                            if (link6.getEverAttached()) {
                                break;
                            }
                            link6.setEverAttached(true);
                            webDevtools4.watch(link6, s2);
                            $this$withLock_u24default$iv2.unlock(owner$iv7);
                            return s2;
                        }
                        $this$withLock_u24default$iv6 = $this$withLock_u24default$iv5;
                        webDevtools3 = webDevtools2;
                        owner$iv5 = owner$iv4;
                        p2 = p;
                        anonymousClass2.L$0 = webDevtools3;
                        anonymousClass2.L$1 = link3;
                        anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                        anonymousClass2.L$3 = tab2;
                        anonymousClass2.L$4 = p2;
                        anonymousClass2.label = 4;
                        objFind = webDevtools3.find(p2, link3, anonymousClass2);
                        if (objFind == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cdpSession2 = (CdpSession) objFind;
                        s = cdpSession2;
                        if (s == null) {
                            link3.setDegradedAt(SystemClock.elapsedRealtime());
                            if (p2.getRoute() == Route.Relay) {
                                anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                                anonymousClass2.L$1 = null;
                                anonymousClass2.L$2 = null;
                                anonymousClass2.L$3 = null;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 5;
                                if (webDevtools3.invalidate(p2, anonymousClass2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $i$f$withLock5 = $i$f$withLock2;
                                obj = link4;
                                mutex = $this$withLock_u24default$iv6;
                                $this$withLock_u24default$iv6 = mutex;
                            }
                            $this$withLock_u24default$iv6.unlock(owner$iv5);
                            return null;
                        }
                        link3.setSession(s);
                        $i$f$withLock3 = $i$f$withLock2;
                        str = TAG;
                        link3.setDegradedAt(0L);
                        link3.setConfigured(null);
                        link3.setMetricsSet(false);
                        link3.setSessionScriptId(null);
                        Result.Companion companion6 = Result.INSTANCE;
                        $this$attach_u24lambda_u2430_u24lambda_u2428 = webDevtools3;
                        anonymousClass2.L$0 = webDevtools3;
                        anonymousClass2.L$1 = link3;
                        anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                        anonymousClass2.L$3 = tab2;
                        anonymousClass2.L$4 = s;
                        anonymousClass2.label = 6;
                        if ($this$attach_u24lambda_u2430_u24lambda_u2428.configure(link3, s, anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $i$f$withLock4 = $i$f$withLock3;
                        owner$iv6 = link4;
                        link5 = link3;
                        $this$withLock_u24default$iv7 = $this$withLock_u24default$iv6;
                        owner$iv7 = owner$iv5;
                        tab3 = tab2;
                        s2 = s;
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        webDevtools4 = webDevtools3;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                        link6 = link5;
                        it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it3 != null) {
                            Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                        }
                        if (link6.getEverAttached()) {
                            break;
                        }
                        link6.setEverAttached(true);
                        webDevtools4.watch(link6, s2);
                        $this$withLock_u24default$iv2.unlock(owner$iv7);
                        return s2;
                    } catch (Throwable th17) {
                        e = th17;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                        owner$iv2 = null;
                    }
                    break;
                case 3:
                    link4 = null;
                    p2 = (Path) anonymousClass2.L$4;
                    tab2 = (WebTab) anonymousClass2.L$3;
                    owner$iv5 = null;
                    $this$withLock_u24default$iv6 = (Mutex) anonymousClass2.L$2;
                    link3 = (Link) anonymousClass2.L$1;
                    WebDevtools webDevtools8 = (WebDevtools) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objReopen = $result;
                        webDevtools3 = webDevtools8;
                        $i$f$withLock2 = 0;
                        cdpSession = (CdpSession) objReopen;
                        if (cdpSession == null) {
                            anonymousClass2.L$0 = webDevtools3;
                            anonymousClass2.L$1 = link3;
                            anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                            anonymousClass2.L$3 = tab2;
                            anonymousClass2.L$4 = p2;
                            anonymousClass2.label = 4;
                            objFind = webDevtools3.find(p2, link3, anonymousClass2);
                            if (objFind == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            cdpSession2 = (CdpSession) objFind;
                        } else {
                            cdpSession2 = cdpSession;
                        }
                        break;
                    } catch (Exception e6) {
                        e = e6;
                        webDevtools3 = webDevtools8;
                        $i$f$withLock2 = 0;
                        Log.w(TAG, "attach tab " + tab2.getId() + ": " + e.getMessage());
                        cdpSession2 = null;
                    }
                    s = cdpSession2;
                    if (s == null) {
                        link3.setDegradedAt(SystemClock.elapsedRealtime());
                        if (p2.getRoute() == Route.Relay) {
                            anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.label = 5;
                            if (webDevtools3.invalidate(p2, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $i$f$withLock5 = $i$f$withLock2;
                            obj = link4;
                            mutex = $this$withLock_u24default$iv6;
                            $this$withLock_u24default$iv6 = mutex;
                        }
                        $this$withLock_u24default$iv6.unlock(owner$iv5);
                        return null;
                    }
                    link3.setSession(s);
                    $i$f$withLock3 = $i$f$withLock2;
                    str = TAG;
                    link3.setDegradedAt(0L);
                    link3.setConfigured(null);
                    link3.setMetricsSet(false);
                    link3.setSessionScriptId(null);
                    Result.Companion companion7 = Result.INSTANCE;
                    $this$attach_u24lambda_u2430_u24lambda_u2428 = webDevtools3;
                    anonymousClass2.L$0 = webDevtools3;
                    anonymousClass2.L$1 = link3;
                    anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                    anonymousClass2.L$3 = tab2;
                    anonymousClass2.L$4 = s;
                    anonymousClass2.label = 6;
                    if ($this$attach_u24lambda_u2430_u24lambda_u2428.configure(link3, s, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $i$f$withLock4 = $i$f$withLock3;
                    owner$iv6 = link4;
                    link5 = link3;
                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv6;
                    owner$iv7 = owner$iv5;
                    tab3 = tab2;
                    s2 = s;
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    webDevtools4 = webDevtools3;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                    link6 = link5;
                    it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it3 != null) {
                        Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                    }
                    if (link6.getEverAttached()) {
                        break;
                    }
                    link6.setEverAttached(true);
                    webDevtools4.watch(link6, s2);
                    $this$withLock_u24default$iv2.unlock(owner$iv7);
                    return s2;
                case 4:
                    link4 = null;
                    p2 = (Path) anonymousClass2.L$4;
                    tab2 = (WebTab) anonymousClass2.L$3;
                    owner$iv5 = null;
                    Mutex $this$withLock_u24default$iv9 = (Mutex) anonymousClass2.L$2;
                    $this$withLock_u24default$iv6 = $this$withLock_u24default$iv9;
                    link3 = (Link) anonymousClass2.L$1;
                    WebDevtools webDevtools9 = (WebDevtools) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objFind = $result;
                        $i$f$withLock2 = 0;
                        webDevtools3 = webDevtools9;
                        cdpSession2 = (CdpSession) objFind;
                    } catch (Exception e7) {
                        e = e7;
                        $i$f$withLock2 = 0;
                        webDevtools3 = webDevtools9;
                        Log.w(TAG, "attach tab " + tab2.getId() + ": " + e.getMessage());
                        cdpSession2 = null;
                    }
                    s = cdpSession2;
                    if (s == null) {
                        link3.setDegradedAt(SystemClock.elapsedRealtime());
                        if (p2.getRoute() == Route.Relay) {
                            anonymousClass2.L$0 = $this$withLock_u24default$iv6;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.L$4 = null;
                            anonymousClass2.label = 5;
                            if (webDevtools3.invalidate(p2, anonymousClass2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $i$f$withLock5 = $i$f$withLock2;
                            obj = link4;
                            mutex = $this$withLock_u24default$iv6;
                            $this$withLock_u24default$iv6 = mutex;
                        }
                        $this$withLock_u24default$iv6.unlock(owner$iv5);
                        return null;
                    }
                    link3.setSession(s);
                    $i$f$withLock3 = $i$f$withLock2;
                    str = TAG;
                    link3.setDegradedAt(0L);
                    link3.setConfigured(null);
                    link3.setMetricsSet(false);
                    link3.setSessionScriptId(null);
                    Result.Companion companion8 = Result.INSTANCE;
                    $this$attach_u24lambda_u2430_u24lambda_u2428 = webDevtools3;
                    anonymousClass2.L$0 = webDevtools3;
                    anonymousClass2.L$1 = link3;
                    anonymousClass2.L$2 = $this$withLock_u24default$iv6;
                    anonymousClass2.L$3 = tab2;
                    anonymousClass2.L$4 = s;
                    anonymousClass2.label = 6;
                    if ($this$attach_u24lambda_u2430_u24lambda_u2428.configure(link3, s, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $i$f$withLock4 = $i$f$withLock3;
                    owner$iv6 = link4;
                    link5 = link3;
                    $this$withLock_u24default$iv7 = $this$withLock_u24default$iv6;
                    owner$iv7 = owner$iv5;
                    tab3 = tab2;
                    s2 = s;
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    webDevtools4 = webDevtools3;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                    link6 = link5;
                    it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it3 != null) {
                        Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                    }
                    if (link6.getEverAttached()) {
                        break;
                    }
                    link6.setEverAttached(true);
                    webDevtools4.watch(link6, s2);
                    $this$withLock_u24default$iv2.unlock(owner$iv7);
                    return s2;
                case 5:
                    obj = null;
                    $i$f$withLock5 = 0;
                    mutex = (Mutex) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        owner$iv5 = null;
                        $this$withLock_u24default$iv6 = mutex;
                        $this$withLock_u24default$iv6.unlock(owner$iv5);
                        return null;
                    } catch (Throwable th18) {
                        e = th18;
                        owner$iv2 = null;
                        $this$withLock_u24default$iv2 = mutex;
                    }
                    break;
                case 6:
                    owner$iv6 = null;
                    $i$f$withLock4 = 0;
                    s2 = (CdpSession) anonymousClass2.L$4;
                    tab3 = (WebTab) anonymousClass2.L$3;
                    owner$iv7 = null;
                    $this$withLock_u24default$iv7 = (Mutex) anonymousClass2.L$2;
                    link5 = (Link) anonymousClass2.L$1;
                    webDevtools3 = (WebDevtools) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        str = TAG;
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                        webDevtools4 = webDevtools3;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                        link6 = link5;
                    } catch (Throwable th19) {
                        th = th19;
                        str = TAG;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv7;
                        link3 = link5;
                        link4 = null;
                        owner$iv2 = null;
                        Result.Companion companion9 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        owner$iv7 = owner$iv2;
                        owner$iv6 = link4;
                        webDevtools4 = webDevtools3;
                        link6 = link3;
                        it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it3 != null) {
                            Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                        }
                        if (link6.getEverAttached()) {
                            break;
                        }
                        link6.setEverAttached(true);
                        webDevtools4.watch(link6, s2);
                        $this$withLock_u24default$iv2.unlock(owner$iv7);
                        return s2;
                    }
                    it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it3 != null) {
                        Log.w(str, "emulation on tab " + tab3.getId() + ": " + it3.getMessage());
                    }
                    if (link6.getEverAttached()) {
                        break;
                    }
                    link6.setEverAttached(true);
                    webDevtools4.watch(link6, s2);
                    $this$withLock_u24default$iv2.unlock(owner$iv7);
                    return s2;
                case 7:
                    obj2 = null;
                    s3 = (CdpSession) anonymousClass2.L$3;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) anonymousClass2.L$2;
                    link6 = (Link) anonymousClass2.L$1;
                    webDevtools5 = (WebDevtools) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        s2 = s3;
                        owner$iv7 = owner$iv2;
                        webDevtools4 = webDevtools5;
                        link6.setEverAttached(true);
                        webDevtools4.watch(link6, s2);
                        $this$withLock_u24default$iv2.unlock(owner$iv7);
                        return s2;
                    } catch (Throwable th20) {
                        e = th20;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e8) {
            e = e8;
            owner$iv2 = owner$iv3;
            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
        } catch (Throwable th21) {
            e = th21;
            owner$iv2 = owner$iv;
            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x0446  */
    /* JADX WARN: Code duplicated, block: B:110:0x048f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x0490  */
    /* JADX WARN: Code duplicated, block: B:123:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:124:0x0526  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x0490 -> B:202:0x049f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x04d0 -> B:121:0x04e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object configure(com.mibot.cap.web.cdp.WebDevtools.Link r37, com.mibot.core.cap.web.cdp.CdpSession r38, kotlin.coroutines.Continuation<? super kotlin.Unit> r39) {
        /*
            Method dump skipped, instruction units count: 1920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.cdp.WebDevtools.configure(com.mibot.cap.web.cdp.WebDevtools$Link, com.mibot.core.cap.web.cdp.CdpSession, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$configure$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$configure$4", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11064 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Pair<? extends Integer, ? extends Integer>, ? extends Integer>>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11064(Link link, Continuation<? super C11064> continuation) {
            super(2, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11064(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Pair<? extends Integer, ? extends Integer>, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Pair<Integer, Integer>, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Pair<Integer, Integer>, Integer>> continuation) {
            return ((C11064) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            int height;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebView v = this.$link.getTab().getView();
                    if (v.getWidth() <= 0 || v.getHeight() <= 0) {
                        numBoxInt = Boxing.boxInt(1280);
                        height = 800;
                    } else {
                        numBoxInt = Boxing.boxInt(v.getWidth());
                        height = v.getHeight();
                    }
                    Pair pair = TuplesKt.to(numBoxInt, Boxing.boxInt(height));
                    Display display = v.getDisplay();
                    return TuplesKt.to(pair, Boxing.boxInt(display != null ? display.getDisplayId() : -1));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x011a  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x0142  */
    /* JADX WARN: Code duplicated, block: B:50:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x016a -> B:36:0x0112). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object baseDpr(com.mibot.cap.web.cdp.WebDevtools.Link r27, com.mibot.core.cap.web.cdp.CdpSession r28, int r29, kotlin.coroutines.Continuation<? super java.lang.Double> r30) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.cdp.WebDevtools.baseDpr(com.mibot.cap.web.cdp.WebDevtools$Link, com.mibot.core.cap.web.cdp.CdpSession, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$baseDpr$4, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$baseDpr$4", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Double>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Link link, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Double> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxDouble(this.$link.getTab().getView().getResources().getDisplayMetrics().density);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object readDpr(CdpSession s, Continuation<? super Double> continuation) {
        C11171 c11171;
        Object objM13175constructorimpl;
        Object objEvaluate;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        if (continuation instanceof C11171) {
            c11171 = (C11171) continuation;
            if ((c11171.label & Integer.MIN_VALUE) != 0) {
                c11171.label -= Integer.MIN_VALUE;
            } else {
                c11171 = new C11171(continuation);
            }
        } else {
            c11171 = new C11171(continuation);
        }
        C11171 c11172 = c11171;
        Object $result = c11172.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11172.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.INSTANCE;
                    WebDevtools webDevtools = this;
                    c11172.label = 1;
                    objEvaluate = CdpCommandsKt.evaluate(s, "devicePixelRatio", (14 & 2) != 0 ? null : null, (14 & 4) != 0, (14 & 8) != 0, (14 & 16) != 0 ? 30000L : 3000L, c11172);
                    if (objEvaluate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objEvaluate = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JsonElement jsonElement = (JsonElement) ((JsonObject) objEvaluate).get((Object) "value");
            objM13175constructorimpl = Result.m13175constructorimpl((jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? null : Boxing.boxDouble(Double.parseDouble(contentOrNull)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            return null;
        }
        return objM13175constructorimpl;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$watch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$watch$1", f = "WebDevtools.kt", i = {1, 2}, l = {478, 483, 484}, m = "invokeSuspend", n = {"tab", "tab"}, s = {"L$0", "L$0"})
    static final class C11201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        final /* synthetic */ CdpSession $s;
        Object L$0;
        int label;
        final /* synthetic */ WebDevtools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11201(CdpSession cdpSession, Link link, WebDevtools webDevtools, Continuation<? super C11201> continuation) {
            super(2, continuation);
            this.$s = cdpSession;
            this.$link = link;
            this.this$0 = webDevtools;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11201(this.$s, this.$link, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$watch$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebDevtools.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$watch$1$1", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01671 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            C01671(Continuation<? super C01671> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01671 c01671 = new C01671(continuation);
                c01671.Z$0 = ((Boolean) obj).booleanValue();
                return c01671;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((C01671) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        boolean it = this.Z$0;
                        return Boxing.boxBoolean(it);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:26:0x009b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x009c  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            WebTab tab;
            Object objAttach;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.first(this.$s.getClosed(), new C01671(null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tab = this.$link.getTab();
                    if (this.this$0.links.get(tab) == this.$link || tab.getDestroyed() || tab.getCrashed() || this.$link.getSession() != this.$s) {
                        return Unit.INSTANCE;
                    }
                    this.$link.setSession(null);
                    this.L$0 = tab;
                    this.label = 2;
                    if (DelayKt.delay(500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = tab;
                    this.label = 3;
                    objAttach = this.this$0.attach(this.$link, this);
                    if (objAttach == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAttach;
                    if ($result == null) {
                        Log.w(WebDevtools.TAG, "tab " + tab.getId() + " lost its devtools session and could not reconnect: degraded");
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    tab = this.$link.getTab();
                    if (this.this$0.links.get(tab) == this.$link) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    tab = (WebTab) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = tab;
                    this.label = 3;
                    objAttach = this.this$0.attach(this.$link, this);
                    if (objAttach == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAttach;
                    if ($result == null) {
                        Log.w(WebDevtools.TAG, "tab " + tab.getId() + " lost its devtools session and could not reconnect: degraded");
                    }
                    return Unit.INSTANCE;
                case 3:
                    WebTab tab2 = (WebTab) this.L$0;
                    ResultKt.throwOnFailure($result);
                    tab = tab2;
                    if ($result == null) {
                        Log.w(WebDevtools.TAG, "tab " + tab.getId() + " lost its devtools session and could not reconnect: degraded");
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void watch(Link link, CdpSession s) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11201(s, link, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object reopen(Path p, String str, Continuation<? super CdpSession> continuation) {
        C11181 c11181;
        String targetId;
        Object objList$default;
        WebDevtools webDevtools;
        Path p2;
        Object element$iv;
        CdpTargetInfo t;
        String ws;
        Object objConnect;
        CdpTargetInfo it;
        if (continuation instanceof C11181) {
            c11181 = (C11181) continuation;
            if ((c11181.label & Integer.MIN_VALUE) != 0) {
                c11181.label -= Integer.MIN_VALUE;
            } else {
                c11181 = new C11181(continuation);
            }
        } else {
            c11181 = new C11181(continuation);
        }
        Object $result = c11181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11181.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                targetId = str;
                CdpDiscovery cdpDiscovery = CdpDiscovery.INSTANCE;
                CdpTransport transport = p.getTransport();
                String socketName = getSocketName();
                c11181.L$0 = this;
                c11181.L$1 = p;
                c11181.L$2 = targetId;
                c11181.label = 1;
                objList$default = CdpDiscovery.list$default(cdpDiscovery, transport, socketName, null, 3000L, c11181, 4, null);
                if (objList$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webDevtools = this;
                p2 = p;
                break;
            case 1:
                String targetId2 = (String) c11181.L$2;
                p2 = (Path) c11181.L$1;
                webDevtools = (WebDevtools) c11181.L$0;
                ResultKt.throwOnFailure($result);
                targetId = targetId2;
                objList$default = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterable $this$firstOrNull$iv = (Iterable) objList$default;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (it2.hasNext()) {
                element$iv = it2.next();
                it = (CdpTargetInfo) element$iv;
            } else {
                element$iv = null;
            }
            t = (CdpTargetInfo) element$iv;
            if (t != null || (ws = t.getWebSocketDebuggerUrl()) == null) {
                return null;
            }
            c11181.L$0 = null;
            c11181.L$1 = null;
            c11181.L$2 = null;
            c11181.label = 2;
            objConnect = webDevtools.connect(p2, ws, c11181);
            if (objConnect == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objConnect;
        } while (!Intrinsics.areEqual(it.getId(), targetId));
        t = (CdpTargetInfo) element$iv;
        if (t != null) {
            return null;
        }
        c11181.L$0 = null;
        c11181.L$1 = null;
        c11181.L$2 = null;
        c11181.label = 2;
        objConnect = webDevtools.connect(p2, ws, c11181);
        if (objConnect == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objConnect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x0383  */
    /* JADX WARN: Code duplicated, block: B:108:0x0312 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0225  */
    /* JADX WARN: Code duplicated, block: B:58:0x024e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x024f  */
    /* JADX WARN: Code duplicated, block: B:62:0x025c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0297 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0298  */
    /* JADX WARN: Code duplicated, block: B:69:0x02b5 A[Catch: all -> 0x02d6, TryCatch #0 {all -> 0x02d6, blocks: (B:67:0x02a7, B:69:0x02b5, B:71:0x02bb, B:73:0x02c1), top: B:106:0x02a7 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0305  */
    /* JADX WARN: Code duplicated, block: B:90:0x034b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x034c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x025c -> B:54:0x021f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0298 -> B:106:0x02a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x02e8 -> B:80:0x02ff). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object find(com.mibot.cap.web.cdp.WebDevtools.Path r31, com.mibot.cap.web.cdp.WebDevtools.Link r32, kotlin.coroutines.Continuation<? super com.mibot.core.cap.web.cdp.CdpSession> r33) {
        /*
            Method dump skipped, instruction units count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.cdp.WebDevtools.find(com.mibot.cap.web.cdp.WebDevtools$Path, com.mibot.cap.web.cdp.WebDevtools$Link, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object connect(Path p, String webSocketUrl, Continuation<? super CdpSession> continuation) {
        C11071 c11071;
        Path p2;
        if (continuation instanceof C11071) {
            c11071 = (C11071) continuation;
            if ((c11071.label & Integer.MIN_VALUE) != 0) {
                c11071.label -= Integer.MIN_VALUE;
            } else {
                c11071 = new C11071(continuation);
            }
        } else {
            c11071 = new C11071(continuation);
        }
        C11071 c11072 = c11071;
        Object $result = c11072.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11072.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    CdpSession.Companion companion = CdpSession.INSTANCE;
                    CdpTransport transport = p.getTransport();
                    String socketName = getSocketName();
                    String strWebSocketPath = CdpDiscovery.INSTANCE.webSocketPath(webSocketUrl);
                    c11072.L$0 = p;
                    c11072.label = 1;
                    try {
                        try {
                            $result = companion.connect(transport, socketName, strWebSocketPath, (56 & 8) != 0 ? "localhost" : null, (56 & 16) != 0 ? 67108864 : 0, (56 & 32) != 0 ? 1024 : 0, (56 & 64) != 0 ? 5000L : 2000L, c11072);
                            if ($result == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            p2 = p;
                            try {
                                return (CdpSession) $result;
                            } catch (Exception e) {
                                e = e;
                                Log.w(TAG, "devtools connect via " + p2.getRoute() + ": " + e.getMessage());
                                return null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            p2 = p;
                            Log.w(TAG, "devtools connect via " + p2.getRoute() + ": " + e.getMessage());
                            return null;
                        }
                    } catch (CancellationException e3) {
                        throw e3;
                    }
                } catch (CancellationException e4) {
                    throw e4;
                } catch (Exception e5) {
                    e = e5;
                    p2 = p;
                }
                break;
            case 1:
                p2 = (Path) c11072.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    return (CdpSession) $result;
                } catch (CancellationException e6) {
                    throw e6;
                } catch (Exception e7) {
                    e = e7;
                    Log.w(TAG, "devtools connect via " + p2.getRoute() + ": " + e.getMessage());
                    return null;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mark(WebTab tab, String marker, Continuation<? super Boolean> continuation) {
        C11101 c11101;
        CompletableDeferred done;
        Object objWithTimeoutOrNull;
        Boolean bool;
        boolean zBooleanValue;
        if (continuation instanceof C11101) {
            c11101 = (C11101) continuation;
            if ((c11101.label & Integer.MIN_VALUE) != 0) {
                c11101.label -= Integer.MIN_VALUE;
            } else {
                c11101 = new C11101(continuation);
            }
        } else {
            c11101 = new C11101(continuation);
        }
        Object $result = c11101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11101.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CompletableDeferred done2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C11112 c11112 = new C11112(tab, done2, marker, null);
                c11101.L$0 = done2;
                c11101.label = 1;
                if (BuildersKt.withContext(main, c11112, c11101) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                done = done2;
                C11123 c11123 = new C11123(done, null);
                c11101.L$0 = null;
                c11101.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(2000L, c11123, c11101);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bool = (Boolean) objWithTimeoutOrNull;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                done = (CompletableDeferred) c11101.L$0;
                ResultKt.throwOnFailure($result);
                C11123 c11124 = new C11123(done, null);
                c11101.L$0 = null;
                c11101.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(2000L, c11124, c11101);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bool = (Boolean) objWithTimeoutOrNull;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 2:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                bool = (Boolean) objWithTimeoutOrNull;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$mark$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$mark$2", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11112 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ CompletableDeferred<Boolean> $done;
        final /* synthetic */ String $marker;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11112(WebTab webTab, CompletableDeferred<Boolean> completableDeferred, String str, Continuation<? super C11112> continuation) {
            super(2, continuation);
            this.$tab = webTab;
            this.$done = completableDeferred;
            this.$marker = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11112(this.$tab, this.$done, this.$marker, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C11112) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$tab.getDestroyed()) {
                        return Boxing.boxBoolean(this.$done.complete(Boxing.boxBoolean(false)));
                    }
                    WebView view = this.$tab.getView();
                    String strMarkScript = TargetMatch.INSTANCE.markScript(this.$marker);
                    final CompletableDeferred<Boolean> completableDeferred = this.$done;
                    view.evaluateJavascript(strMarkScript, new ValueCallback() { // from class: com.mibot.cap.web.cdp.WebDevtools$mark$2$$ExternalSyntheticLambda0
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj2) {
                            WebDevtools.C11112.invokeSuspend$lambda$0(completableDeferred, (String) obj2);
                        }
                    });
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(CompletableDeferred $done, String it) {
            $done.complete(true);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.WebDevtools$mark$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.WebDevtools$mark$3", f = "WebDevtools.kt", i = {}, l = {536}, m = "invokeSuspend", n = {}, s = {})
    static final class C11123 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CompletableDeferred<Boolean> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11123(CompletableDeferred<Boolean> completableDeferred, Continuation<? super C11123> continuation) {
            super(2, continuation);
            this.$done = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11123(this.$done, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11123) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$done.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[Catch: all -> 0x01a8, TRY_LEAVE, TryCatch #3 {all -> 0x01a8, blocks: (B:52:0x00e7, B:54:0x00ef, B:56:0x0102, B:57:0x010b, B:63:0x0119, B:28:0x009f, B:30:0x00a5, B:34:0x00b0, B:38:0x00b7), top: B:108:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0 A[Catch: all -> 0x01a8, TRY_ENTER, TryCatch #3 {all -> 0x01a8, blocks: (B:52:0x00e7, B:54:0x00ef, B:56:0x0102, B:57:0x010b, B:63:0x0119, B:28:0x009f, B:30:0x00a5, B:34:0x00b0, B:38:0x00b7), top: B:108:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef A[Catch: all -> 0x01a8, TryCatch #3 {all -> 0x01a8, blocks: (B:52:0x00e7, B:54:0x00ef, B:56:0x0102, B:57:0x010b, B:63:0x0119, B:28:0x009f, B:30:0x00a5, B:34:0x00b0, B:38:0x00b7), top: B:108:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0102 A[Catch: all -> 0x01a8, TryCatch #3 {all -> 0x01a8, blocks: (B:52:0x00e7, B:54:0x00ef, B:56:0x0102, B:57:0x010b, B:63:0x0119, B:28:0x009f, B:30:0x00a5, B:34:0x00b0, B:38:0x00b7), top: B:108:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0119 A[Catch: all -> 0x01a8, TRY_LEAVE, TryCatch #3 {all -> 0x01a8, blocks: (B:52:0x00e7, B:54:0x00ef, B:56:0x0102, B:57:0x010b, B:63:0x0119, B:28:0x009f, B:30:0x00a5, B:34:0x00b0, B:38:0x00b7), top: B:108:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0127 A[Catch: all -> 0x013b, TryCatch #4 {all -> 0x013b, blocks: (B:65:0x011e, B:67:0x0127, B:69:0x012f), top: B:109:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0141 A[PHI: r8
      0x0141: PHI (r8v5 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex) = 
      (r8v4 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
      (r8v11 '$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)
     binds: [B:62:0x0117, B:71:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0149 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #1 {all -> 0x01a1, blocks: (B:75:0x0145, B:77:0x0149), top: B:104:0x0145 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0166  */
    /* JADX WARN: Code duplicated, block: B:83:0x0170 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #5 {all -> 0x004b, blocks: (B:13:0x0044, B:81:0x0168, B:83:0x0170), top: B:111:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0184  */
    /* JADX WARN: Code duplicated, block: B:90:0x0192  */
    public final Object path(Continuation<? super Path> continuation) throws Throwable {
        C11151 c11151;
        Mutex $this$withLock_u24default$iv;
        Object direct;
        WebDevtools webDevtools;
        int i;
        Mutex $this$withLock_u24default$iv2;
        Route forced;
        Path it;
        DirectTransport direct2;
        Object objProbe;
        Path pathPublish;
        Mutex $this$withLock_u24default$iv3;
        Function1<String, ParcelFileDescriptor> function1;
        RelayTransport t;
        Object objProbe2;
        int i2;
        WebDevtools webDevtools2;
        Mutex mutex;
        if (continuation instanceof C11151) {
            c11151 = (C11151) continuation;
            if ((c11151.label & Integer.MIN_VALUE) != 0) {
                c11151.label -= Integer.MIN_VALUE;
            } else {
                c11151 = new C11151(continuation);
            }
        } else {
            c11151 = new C11151(continuation);
        }
        C11151 c11152 = c11151;
        Object $result = c11152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object owner$iv = null;
        switch (c11152.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$withLock_u24default$iv = this.pathLock;
                direct = null;
                c11152.L$0 = this;
                c11152.L$1 = $this$withLock_u24default$iv;
                c11152.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c11152) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webDevtools = this;
                i = 0;
                try {
                    forced = webDevtools.forceRoute;
                    if (forced != Route.None) {
                        pathPublish = webDevtools.publish(null, Route.None);
                    } else {
                        it = webDevtools.path;
                        if (it == null && (forced == null || it.getRoute() == forced)) {
                            $this$withLock_u24default$iv.unlock(direct);
                            return it;
                        }
                        try {
                            if (forced != Route.Direct || (forced == null && !webDevtools.directFailed)) {
                                direct2 = new DirectTransport();
                                c11152.L$0 = webDevtools;
                                c11152.L$1 = $this$withLock_u24default$iv;
                                c11152.L$2 = forced;
                                c11152.L$3 = direct2;
                                c11152.label = 2;
                                objProbe = webDevtools.probe(direct2, c11152);
                                if (objProbe == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (((Boolean) objProbe).booleanValue()) {
                                    pathPublish = webDevtools.publish(new Path(Route.Direct, direct2), Route.Direct);
                                } else if (forced == null) {
                                    webDevtools.directFailed = true;
                                    Log.i(TAG, "direct devtools connection refused; trying the phone helper");
                                }
                            }
                            if (forced == Route.Relay && forced != null) {
                                owner$iv = direct;
                            } else {
                                if (forced == null) {
                                    mutex = $this$withLock_u24default$iv;
                                    try {
                                        if (SystemClock.elapsedRealtime() - webDevtools.relayFailedAt < 15000 || webDevtools.relayFailedAt == 0) {
                                            $this$withLock_u24default$iv = mutex;
                                            Mutex $this$withLock_u24default$iv4 = $this$withLock_u24default$iv;
                                            Object obj = direct;
                                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv4;
                                            owner$iv = obj;
                                            try {
                                                function1 = webDevtools.relay;
                                                if (function1 != null) {
                                                    t = new RelayTransport(function1);
                                                    c11152.L$0 = webDevtools;
                                                    c11152.L$1 = $this$withLock_u24default$iv3;
                                                    c11152.L$2 = t;
                                                    c11152.L$3 = null;
                                                    c11152.label = 3;
                                                    objProbe2 = webDevtools.probe(t, c11152);
                                                    if (objProbe2 == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    i2 = i;
                                                    webDevtools2 = webDevtools;
                                                    if (((Boolean) objProbe2).booleanValue()) {
                                                        Path pathPublish2 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                                        return pathPublish2;
                                                    }
                                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                                    try {
                                                        webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                                        webDevtools = webDevtools2;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                                    }
                                                } else {
                                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                                            }
                                        } else {
                                            pathPublish = webDevtools.publish(null, Route.None);
                                            $this$withLock_u24default$iv = mutex;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        $this$withLock_u24default$iv2 = mutex;
                                        owner$iv = direct;
                                    }
                                    $this$withLock_u24default$iv2.unlock(owner$iv);
                                    throw th;
                                }
                                Mutex $this$withLock_u24default$iv5 = $this$withLock_u24default$iv;
                                Object obj2 = direct;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv5;
                                owner$iv = obj2;
                                function1 = webDevtools.relay;
                                if (function1 != null) {
                                    t = new RelayTransport(function1);
                                    c11152.L$0 = webDevtools;
                                    c11152.L$1 = $this$withLock_u24default$iv3;
                                    c11152.L$2 = t;
                                    c11152.L$3 = null;
                                    c11152.label = 3;
                                    objProbe2 = webDevtools.probe(t, c11152);
                                    if (objProbe2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i2 = i;
                                    webDevtools2 = webDevtools;
                                    if (((Boolean) objProbe2).booleanValue()) {
                                        Path pathPublish3 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                        return pathPublish3;
                                    }
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                    webDevtools = webDevtools2;
                                } else {
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                }
                            }
                            Path pathPublish4 = webDevtools.publish(null, Route.None);
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            return pathPublish4;
                        } catch (Throwable th4) {
                            th = th4;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            owner$iv = direct;
                        }
                    }
                    $this$withLock_u24default$iv.unlock(direct);
                    return pathPublish;
                } catch (Throwable th5) {
                    th = th5;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv = direct;
                }
                break;
            case 1:
                $this$withLock_u24default$iv = (Mutex) c11152.L$1;
                WebDevtools webDevtools3 = (WebDevtools) c11152.L$0;
                ResultKt.throwOnFailure($result);
                webDevtools = webDevtools3;
                direct = null;
                i = 0;
                forced = webDevtools.forceRoute;
                if (forced != Route.None) {
                    it = webDevtools.path;
                    if (it == null) {
                    }
                    if (forced != Route.Direct) {
                    }
                    direct2 = new DirectTransport();
                    c11152.L$0 = webDevtools;
                    c11152.L$1 = $this$withLock_u24default$iv;
                    c11152.L$2 = forced;
                    c11152.L$3 = direct2;
                    c11152.label = 2;
                    objProbe = webDevtools.probe(direct2, c11152);
                    if (objProbe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objProbe).booleanValue()) {
                        if (forced == null) {
                            webDevtools.directFailed = true;
                            Log.i(TAG, "direct devtools connection refused; trying the phone helper");
                        }
                        if (forced == Route.Relay) {
                            if (forced == null) {
                                mutex = $this$withLock_u24default$iv;
                                if (SystemClock.elapsedRealtime() - webDevtools.relayFailedAt < 15000) {
                                }
                                $this$withLock_u24default$iv = mutex;
                                Mutex $this$withLock_u24default$iv6 = $this$withLock_u24default$iv;
                                Object obj3 = direct;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv6;
                                owner$iv = obj3;
                                function1 = webDevtools.relay;
                                if (function1 != null) {
                                    t = new RelayTransport(function1);
                                    c11152.L$0 = webDevtools;
                                    c11152.L$1 = $this$withLock_u24default$iv3;
                                    c11152.L$2 = t;
                                    c11152.L$3 = null;
                                    c11152.label = 3;
                                    objProbe2 = webDevtools.probe(t, c11152);
                                    if (objProbe2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i2 = i;
                                    webDevtools2 = webDevtools;
                                    if (((Boolean) objProbe2).booleanValue()) {
                                        Path pathPublish5 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                        return pathPublish5;
                                    }
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                    webDevtools = webDevtools2;
                                } else {
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                }
                                break;
                            } else {
                                Mutex $this$withLock_u24default$iv7 = $this$withLock_u24default$iv;
                                Object obj4 = direct;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv7;
                                owner$iv = obj4;
                                function1 = webDevtools.relay;
                                if (function1 != null) {
                                    t = new RelayTransport(function1);
                                    c11152.L$0 = webDevtools;
                                    c11152.L$1 = $this$withLock_u24default$iv3;
                                    c11152.L$2 = t;
                                    c11152.L$3 = null;
                                    c11152.label = 3;
                                    objProbe2 = webDevtools.probe(t, c11152);
                                    if (objProbe2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i2 = i;
                                    webDevtools2 = webDevtools;
                                    if (((Boolean) objProbe2).booleanValue()) {
                                        Path pathPublish6 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                        return pathPublish6;
                                    }
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                    webDevtools = webDevtools2;
                                } else {
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                }
                            }
                        } else if (forced == null) {
                            mutex = $this$withLock_u24default$iv;
                            if (SystemClock.elapsedRealtime() - webDevtools.relayFailedAt < 15000) {
                            }
                            $this$withLock_u24default$iv = mutex;
                            Mutex $this$withLock_u24default$iv8 = $this$withLock_u24default$iv;
                            Object obj5 = direct;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv8;
                            owner$iv = obj5;
                            function1 = webDevtools.relay;
                            if (function1 != null) {
                                t = new RelayTransport(function1);
                                c11152.L$0 = webDevtools;
                                c11152.L$1 = $this$withLock_u24default$iv3;
                                c11152.L$2 = t;
                                c11152.L$3 = null;
                                c11152.label = 3;
                                objProbe2 = webDevtools.probe(t, c11152);
                                if (objProbe2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i2 = i;
                                webDevtools2 = webDevtools;
                                if (((Boolean) objProbe2).booleanValue()) {
                                    Path pathPublish7 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                    $this$withLock_u24default$iv3.unlock(owner$iv);
                                    return pathPublish7;
                                }
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                webDevtools = webDevtools2;
                            } else {
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            }
                            break;
                        } else {
                            Mutex $this$withLock_u24default$iv9 = $this$withLock_u24default$iv;
                            Object obj6 = direct;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv9;
                            owner$iv = obj6;
                            function1 = webDevtools.relay;
                            if (function1 != null) {
                                t = new RelayTransport(function1);
                                c11152.L$0 = webDevtools;
                                c11152.L$1 = $this$withLock_u24default$iv3;
                                c11152.L$2 = t;
                                c11152.L$3 = null;
                                c11152.label = 3;
                                objProbe2 = webDevtools.probe(t, c11152);
                                if (objProbe2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i2 = i;
                                webDevtools2 = webDevtools;
                                if (((Boolean) objProbe2).booleanValue()) {
                                    Path pathPublish8 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                    $this$withLock_u24default$iv3.unlock(owner$iv);
                                    return pathPublish8;
                                }
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                webDevtools = webDevtools2;
                            } else {
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            }
                        }
                        Path pathPublish9 = webDevtools.publish(null, Route.None);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return pathPublish9;
                    }
                    pathPublish = webDevtools.publish(new Path(Route.Direct, direct2), Route.Direct);
                    break;
                } else {
                    pathPublish = webDevtools.publish(null, Route.None);
                }
                $this$withLock_u24default$iv.unlock(direct);
                return pathPublish;
            case 2:
                DirectTransport direct3 = (DirectTransport) c11152.L$3;
                Route forced2 = (Route) c11152.L$2;
                Mutex mutex2 = (Mutex) c11152.L$1;
                webDevtools = (WebDevtools) c11152.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objProbe = $result;
                    direct2 = direct3;
                    direct = null;
                    i = 0;
                    $this$withLock_u24default$iv = mutex2;
                    forced = forced2;
                    if (((Boolean) objProbe).booleanValue()) {
                        if (forced == null) {
                            webDevtools.directFailed = true;
                            Log.i(TAG, "direct devtools connection refused; trying the phone helper");
                        }
                        if (forced == Route.Relay) {
                            if (forced == null) {
                                mutex = $this$withLock_u24default$iv;
                                if (SystemClock.elapsedRealtime() - webDevtools.relayFailedAt < 15000) {
                                }
                                $this$withLock_u24default$iv = mutex;
                                Mutex $this$withLock_u24default$iv10 = $this$withLock_u24default$iv;
                                Object obj7 = direct;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv10;
                                owner$iv = obj7;
                                function1 = webDevtools.relay;
                                if (function1 != null) {
                                    t = new RelayTransport(function1);
                                    c11152.L$0 = webDevtools;
                                    c11152.L$1 = $this$withLock_u24default$iv3;
                                    c11152.L$2 = t;
                                    c11152.L$3 = null;
                                    c11152.label = 3;
                                    objProbe2 = webDevtools.probe(t, c11152);
                                    if (objProbe2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i2 = i;
                                    webDevtools2 = webDevtools;
                                    if (((Boolean) objProbe2).booleanValue()) {
                                        Path pathPublish10 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                        return pathPublish10;
                                    }
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                    webDevtools = webDevtools2;
                                } else {
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                }
                                break;
                            } else {
                                Mutex $this$withLock_u24default$iv11 = $this$withLock_u24default$iv;
                                Object obj8 = direct;
                                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv11;
                                owner$iv = obj8;
                                function1 = webDevtools.relay;
                                if (function1 != null) {
                                    t = new RelayTransport(function1);
                                    c11152.L$0 = webDevtools;
                                    c11152.L$1 = $this$withLock_u24default$iv3;
                                    c11152.L$2 = t;
                                    c11152.L$3 = null;
                                    c11152.label = 3;
                                    objProbe2 = webDevtools.probe(t, c11152);
                                    if (objProbe2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i2 = i;
                                    webDevtools2 = webDevtools;
                                    if (((Boolean) objProbe2).booleanValue()) {
                                        Path pathPublish11 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                        return pathPublish11;
                                    }
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                    webDevtools = webDevtools2;
                                } else {
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                }
                            }
                        } else if (forced == null) {
                            mutex = $this$withLock_u24default$iv;
                            if (SystemClock.elapsedRealtime() - webDevtools.relayFailedAt < 15000) {
                            }
                            $this$withLock_u24default$iv = mutex;
                            Mutex $this$withLock_u24default$iv12 = $this$withLock_u24default$iv;
                            Object obj9 = direct;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv12;
                            owner$iv = obj9;
                            function1 = webDevtools.relay;
                            if (function1 != null) {
                                t = new RelayTransport(function1);
                                c11152.L$0 = webDevtools;
                                c11152.L$1 = $this$withLock_u24default$iv3;
                                c11152.L$2 = t;
                                c11152.L$3 = null;
                                c11152.label = 3;
                                objProbe2 = webDevtools.probe(t, c11152);
                                if (objProbe2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i2 = i;
                                webDevtools2 = webDevtools;
                                if (((Boolean) objProbe2).booleanValue()) {
                                    Path pathPublish12 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                    $this$withLock_u24default$iv3.unlock(owner$iv);
                                    return pathPublish12;
                                }
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                webDevtools = webDevtools2;
                            } else {
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            }
                            break;
                        } else {
                            Mutex $this$withLock_u24default$iv13 = $this$withLock_u24default$iv;
                            Object obj10 = direct;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv13;
                            owner$iv = obj10;
                            function1 = webDevtools.relay;
                            if (function1 != null) {
                                t = new RelayTransport(function1);
                                c11152.L$0 = webDevtools;
                                c11152.L$1 = $this$withLock_u24default$iv3;
                                c11152.L$2 = t;
                                c11152.L$3 = null;
                                c11152.label = 3;
                                objProbe2 = webDevtools.probe(t, c11152);
                                if (objProbe2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i2 = i;
                                webDevtools2 = webDevtools;
                                if (((Boolean) objProbe2).booleanValue()) {
                                    Path pathPublish13 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                                    $this$withLock_u24default$iv3.unlock(owner$iv);
                                    return pathPublish13;
                                }
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                                webDevtools = webDevtools2;
                            } else {
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            }
                        }
                        Path pathPublish14 = webDevtools.publish(null, Route.None);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return pathPublish14;
                    }
                    pathPublish = webDevtools.publish(new Path(Route.Direct, direct2), Route.Direct);
                    $this$withLock_u24default$iv.unlock(direct);
                    return pathPublish;
                } catch (Throwable th6) {
                    th = th6;
                    $this$withLock_u24default$iv2 = mutex2;
                }
                break;
            case 3:
                i2 = 0;
                t = (RelayTransport) c11152.L$2;
                $this$withLock_u24default$iv3 = (Mutex) c11152.L$1;
                webDevtools2 = (WebDevtools) c11152.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objProbe2 = $result;
                    if (((Boolean) objProbe2).booleanValue()) {
                        Path pathPublish15 = webDevtools2.publish(new Path(Route.Relay, t), Route.Relay);
                        $this$withLock_u24default$iv3.unlock(owner$iv);
                        return pathPublish15;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    webDevtools2.relayFailedAt = SystemClock.elapsedRealtime();
                    webDevtools = webDevtools2;
                    Path pathPublish16 = webDevtools.publish(null, Route.None);
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return pathPublish16;
                } catch (Throwable th7) {
                    th = th7;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final Path publish(Path p, Route r) {
        this.path = p;
        this._route.setValue(r);
        this._available.setValue(Boolean.valueOf(p != null));
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object invalidate(Path path, Continuation<? super Unit> continuation) {
        C11091 c11091;
        WebDevtools webDevtools;
        Path p;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        if (continuation instanceof C11091) {
            c11091 = (C11091) continuation;
            if ((c11091.label & Integer.MIN_VALUE) != 0) {
                c11091.label -= Integer.MIN_VALUE;
            } else {
                c11091 = new C11091(continuation);
            }
        } else {
            c11091 = new C11091(continuation);
        }
        Object $result = c11091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                webDevtools = this;
                p = path;
                $this$withLock_u24default$iv = webDevtools.pathLock;
                c11091.L$0 = webDevtools;
                c11091.L$1 = p;
                c11091.L$2 = $this$withLock_u24default$iv;
                c11091.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c11091) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                owner$iv = null;
                break;
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c11091.L$2;
                p = (Path) c11091.L$1;
                webDevtools = (WebDevtools) c11091.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            if (webDevtools.path == p) {
                webDevtools.publish(null, Route.Unknown);
            }
            return Unit.INSTANCE;
        } finally {
            $this$withLock_u24default$iv.unlock(owner$iv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object probe(CdpTransport t, Continuation<? super Boolean> continuation) {
        C11161 c11161;
        Object objM13175constructorimpl;
        Object objVersion$default;
        if (continuation instanceof C11161) {
            c11161 = (C11161) continuation;
            if ((c11161.label & Integer.MIN_VALUE) != 0) {
                c11161.label -= Integer.MIN_VALUE;
            } else {
                c11161 = new C11161(continuation);
            }
        } else {
            c11161 = new C11161(continuation);
        }
        Object $result = c11161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11161.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.INSTANCE;
                    WebDevtools $this$probe_u24lambda_u2454 = this;
                    CdpDiscovery cdpDiscovery = CdpDiscovery.INSTANCE;
                    String socketName = $this$probe_u24lambda_u2454.getSocketName();
                    c11161.label = 1;
                    objVersion$default = CdpDiscovery.version$default(cdpDiscovery, t, socketName, null, 2000L, c11161, 4, null);
                    if (objVersion$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objVersion$default = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM13175constructorimpl = Result.m13175constructorimpl((CdpBrowserVersion) objVersion$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Boxing.boxBoolean(Result.m13182isSuccessimpl(objM13175constructorimpl));
    }

    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/web/cdp/WebDevtools$Companion;", "", "<init>", "()V", "TAG", "", "ATTACH_TIMEOUT_MS", "", "BEFORE_LOAD_WAIT_MS", "PROBE_TIMEOUT_MS", "DISCOVERY_TIMEOUT_MS", "CONNECT_TIMEOUT_MS", "MARK_TIMEOUT_MS", "CALL_TIMEOUT_MS", "RECONNECT_BACKOFF_MS", "DPR_SETTLE_MS", "DPR_POLL_MS", "DEGRADED_RETRY_MS", "RELAY_RETRY_MS", "of", "Lcom/mibot/cap/web/cdp/WebDevtools;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebDevtools of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return WebOwner.INSTANCE.of(context).getWebDevtools();
        }
    }
}
