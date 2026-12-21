package com.mibot.core.remote;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.view.PointerIconCompat;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.setup.PairingChannel;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.mcp.McpRpc;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RelayClient.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0002()B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012$\b\u0002\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010#\u001a\u00020\u0010J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0018\u00010\u001eR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/mibot/core/remote/RelayClient;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "handle", "Lkotlin/Function1;", "Lcom/mibot/core/remote/HttpRequest;", "Lcom/mibot/core/remote/HttpResponse;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "allowLoopbackHttp", "", "reconnectDelay", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lokhttp3/OkHttpClient;ZLkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/remote/RelayState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "running", "Lkotlinx/coroutines/Job;", "current", "Lcom/mibot/core/remote/RelayClient$Session;", "identity", "", "networkChanges", "Lkotlinx/coroutines/channels/Channel;", "networkChanged", RootControl.KEY_START, PairingChannel.LEGACY, "Lcom/mibot/core/remote/RelayPairing;", "stop", "Session", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayClient {
    public static final int MAX_BODY = 1048576;
    private static final int MAX_FRAME = 2097152;
    public static final String PROTOCOL = "mika-relay.v2";
    private final boolean allowLoopbackHttp;
    private Session current;
    private final Function1<HttpRequest, HttpResponse> handle;
    private final OkHttpClient http;
    private String identity;
    private final MutableStateFlow<RelayState> mutable;
    private final Channel<Unit> networkChanges;
    private final Function2<Long, Continuation<? super Unit>, Object> reconnectDelay;
    private Job running;
    private final CoroutineScope scope;
    private final StateFlow<RelayState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.remote.RelayClient$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RelayClient.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Set<String> REQUEST_HEADERS = SetsKt.setOf((Object[]) new String[]{"authorization", HttpHeaders.ReferrerPolicyValues.ORIGIN, "x-mika-client", "content-type", "accept", "mcp-protocol-version", "mcp-method", "mcp-name", "mcp-session-id", "last-event-id"});
    private static final Set<String> RESPONSE_HEADERS = SetsKt.setOf((Object[]) new String[]{"content-type", "allow", "retry-after", "www-authenticate", "mcp-protocol-version"});
    private static final Regex CLIENT = new Regex("[0-9A-Fa-f.:/]{0,64}");

    /* JADX WARN: Multi-variable type inference failed */
    public RelayClient(CoroutineScope scope, Function1<? super HttpRequest, HttpResponse> handle, OkHttpClient http, boolean allowLoopbackHttp, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> reconnectDelay) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(reconnectDelay, "reconnectDelay");
        this.scope = scope;
        this.handle = handle;
        this.http = http;
        this.allowLoopbackHttp = allowLoopbackHttp;
        this.reconnectDelay = reconnectDelay;
        this.mutable = StateFlowKt.MutableStateFlow(RelayState.Off);
        this.state = FlowKt.asStateFlow(this.mutable);
        this.networkChanges = ChannelKt.Channel$default(-1, null, null, 6, null);
    }

    public /* synthetic */ RelayClient(CoroutineScope coroutineScope, Function1 function1, OkHttpClient okHttpClient, boolean z, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function1, (i & 4) != 0 ? RelayGateway.INSTANCE.http().newBuilder().callTimeout(0L, TimeUnit.SECONDS).pingInterval(25L, TimeUnit.SECONDS).build() : okHttpClient, (i & 8) != 0 ? false : z, (i & 16) != 0 ? new AnonymousClass1(null) : function2);
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RelayClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.remote.RelayClient$1", f = "RelayClient.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.J$0 = ((Number) obj).longValue();
            return anonymousClass1;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    long it = this.J$0;
                    this.label = 1;
                    if (DelayKt.delay(it, this) == coroutine_suspended) {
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

    public final StateFlow<RelayState> getState() {
        return this.state;
    }

    public final synchronized void networkChanged() {
        if (this.identity == null) {
            return;
        }
        Session session = this.current;
        if (session != null) {
            session.dispose();
        }
        this.networkChanges.mo14678trySendJP2dKIU(Unit.INSTANCE);
    }

    public final synchronized void start(RelayPairing pairing) {
        Intrinsics.checkNotNullParameter(pairing, "pairing");
        String key = pairing.getGateway() + StringUtils.LF + pairing.getDeviceToken();
        Job job = this.running;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z && Intrinsics.areEqual(this.identity, key)) {
            return;
        }
        stop();
        HttpUrl url = RelayGateway.INSTANCE.parse(pairing.getGateway(), this.allowLoopbackHttp).newBuilder().encodedPath("/device").build();
        this.identity = key;
        Request request = new Request.Builder().url(url).header(HttpHeaders.AUTHORIZATION, "Bearer " + pairing.getDeviceToken()).header(HttpHeaders.SEC_WEBSOCKET_PROTOCOL, PROTOCOL).build();
        this.running = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12471(request, key, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RelayClient$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.remote.RelayClient$start$1", f = "RelayClient.kt", i = {0, 0, 0, 1, 1}, l = {71, 79}, m = "invokeSuspend", n = {"$this$launch", "attempts", "session", "$this$launch", "attempts"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C12471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ Request $request;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12471(Request request, String str, Continuation<? super C12471> continuation) {
            super(2, continuation);
            this.$request = request;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12471 c12471 = RelayClient.this.new C12471(this.$request, this.$key, continuation);
            c12471.L$0 = obj;
            return c12471;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0058  */
        /* JADX WARN: Code duplicated, block: B:18:0x0063 A[Catch: all -> 0x012b, TRY_LEAVE, TryCatch #3 {, blocks: (B:16:0x0059, B:18:0x0063, B:21:0x0067), top: B:76:0x0059 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0067 A[Catch: all -> 0x012b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:16:0x0059, B:18:0x0063, B:21:0x0067), top: B:76:0x0059 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x009d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x009e  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bf A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #2 {, blocks: (B:32:0x00b5, B:34:0x00bf, B:38:0x00c4, B:40:0x00d1, B:44:0x00db, B:42:0x00d6, B:43:0x00d9), top: B:74:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d1 A[Catch: all -> 0x011b, TryCatch #2 {, blocks: (B:32:0x00b5, B:34:0x00bf, B:38:0x00c4, B:40:0x00d1, B:44:0x00db, B:42:0x00d6, B:43:0x00d9), top: B:74:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00d4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[Catch: all -> 0x011b, TryCatch #2 {, blocks: (B:32:0x00b5, B:34:0x00bf, B:38:0x00c4, B:40:0x00d1, B:44:0x00db, B:42:0x00d6, B:43:0x00d9), top: B:74:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00d9 A[Catch: all -> 0x011b, TryCatch #2 {, blocks: (B:32:0x00b5, B:34:0x00bf, B:38:0x00c4, B:40:0x00d1, B:44:0x00db, B:42:0x00d6, B:43:0x00d9), top: B:74:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:55:0x0114 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x0115  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0115 -> B:13:0x0049). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.remote.RelayClient.C12471.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.mibot.core.remote.RelayClient$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: RelayClient.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.remote.RelayClient$start$1$3", f = "RelayClient.kt", i = {0}, l = {191}, m = "invokeSuspend", n = {"waiting"}, s = {"L$0"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $attempts;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RelayClient this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(RelayClient relayClient, Ref.IntRef intRef, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = relayClient;
                this.$attempts = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$attempts, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Deferred waiting;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                            waiting = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new RelayClient$start$1$3$waiting$1(this.this$0, this.$attempts, null), 3, null);
                            RelayClient relayClient = this.this$0;
                            SelectImplementation $this$select_u24lambda_u240$iv = new SelectImplementation(get$context());
                            SelectImplementation $this$invokeSuspend_u24lambda_u240 = $this$select_u24lambda_u240$iv;
                            $this$invokeSuspend_u24lambda_u240.invoke(waiting.getOnAwait(), new RelayClient$start$1$3$1$1(null));
                            $this$invokeSuspend_u24lambda_u240.invoke((SelectClause1) relayClient.networkChanges.getOnReceive(), (Function2) new RelayClient$start$1$3$1$2(null));
                            this.L$0 = waiting;
                            this.label = 1;
                            if ($this$select_u24lambda_u240$iv.doSelect(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            waiting = (Deferred) this.L$0;
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Job.DefaultImpls.cancel$default((Job) waiting, (CancellationException) null, 1, (Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Job.DefaultImpls.cancel$default((Job) waiting, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            }
        }
    }

    public final synchronized void stop() {
        this.identity = null;
        Job job = this.running;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.running = null;
        Session session = this.current;
        if (session != null) {
            session.dispose();
        }
        this.current = null;
        this.mutable.setValue(RelayState.Off);
        do {
        } while (ChannelResult.m14703isSuccessimpl(this.networkChanges.mo14686tryReceivePtdJZtk()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u001eH\u0016J\u0018\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,H\u0016J \u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001eH\u0016J \u00101\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001eH\u0016J\"\u00102\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u00103\u001a\u0002042\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u000fH\u0002J \u00107\u001a\u00020%2\u0006\u00106\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u001e2\u0006\u0010'\u001a\u000209H\u0002J\u0006\u0010:\u001a\u00020%R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dj\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f` X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\"j\b\u0012\u0004\u0012\u00020\u001e`#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/mibot/core/remote/RelayClient$Session;", "Lokhttp3/WebSocketListener;", "parent", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/mibot/core/remote/RelayClient;Lkotlinx/coroutines/CoroutineScope;)V", "finished", "Lkotlinx/coroutines/CompletableDeferred;", "", "getFinished", "()Lkotlinx/coroutines/CompletableDeferred;", "workers", "getWorkers", "()Lkotlinx/coroutines/CoroutineScope;", "socket", "Lokhttp3/WebSocket;", "getSocket", "()Lokhttp3/WebSocket;", "setSocket", "(Lokhttp3/WebSocket;)V", "opened", "getOpened", "()Z", "setOpened", "(Z)V", "incompatible", "getIncompatible", "setIncompatible", "jobs", "Ljava/util/LinkedHashMap;", "", "Lkotlinx/coroutines/Job;", "Lkotlin/collections/LinkedHashMap;", "seen", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "onOpen", "", "webSocket", "response", "Lokhttp3/Response;", "onMessage", "text", "bytes", "Lokio/ByteString;", "onClosing", "code", "", HelperHandoff.KEY_REASON, "onClosed", "onFailure", "t", "", "reject", "ws", "reply", "id", "Lcom/mibot/core/remote/HttpResponse;", "dispose", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Session extends WebSocketListener {
        private final CompletableDeferred<Boolean> finished;
        private volatile boolean incompatible;
        private final LinkedHashMap<String, Job> jobs;
        private volatile boolean opened;
        private final HashSet<String> seen;
        private WebSocket socket;
        final /* synthetic */ RelayClient this$0;
        private final CoroutineScope workers;

        public Session(RelayClient this$0, CoroutineScope parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = this$0;
            this.finished = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            this.workers = CoroutineScopeKt.CoroutineScope(parent.getCoroutineContext().plus(SupervisorKt.SupervisorJob((Job) parent.getCoroutineContext().get(Job.INSTANCE))));
            this.jobs = new LinkedHashMap<>();
            this.seen = new HashSet<>();
        }

        public final CompletableDeferred<Boolean> getFinished() {
            return this.finished;
        }

        public final CoroutineScope getWorkers() {
            return this.workers;
        }

        public final WebSocket getSocket() {
            return this.socket;
        }

        public final void setSocket(WebSocket webSocket) {
            this.socket = webSocket;
        }

        public final boolean getOpened() {
            return this.opened;
        }

        public final void setOpened(boolean z) {
            this.opened = z;
        }

        public final boolean getIncompatible() {
            return this.incompatible;
        }

        public final void setIncompatible(boolean z) {
            this.incompatible = z;
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(response, "response");
            if (!Intrinsics.areEqual(Response.header$default(response, HttpHeaders.SEC_WEBSOCKET_PROTOCOL, null, 2, null), RelayClient.PROTOCOL)) {
                this.incompatible = true;
                webSocket.cancel();
                this.finished.complete(true);
                return;
            }
            RelayClient relayClient = this.this$0;
            RelayClient relayClient2 = this.this$0;
            synchronized (relayClient) {
                if (relayClient2.current != this) {
                    webSocket.cancel();
                    return;
                }
                this.opened = true;
                relayClient2.mutable.setValue(RelayState.Online);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String text) {
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(text, "text");
            if (text.length() <= 2097152) {
                byte[] bytes = text.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length <= 2097152) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Session session = this;
                        Json this_$iv = RelayClient.json;
                        this_$iv.getSerializersModule();
                        objM13175constructorimpl = Result.m13175constructorimpl((RelayFrame) this_$iv.decodeFromString(RelayFrame.INSTANCE.serializer(), text));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    RelayFrame f = (RelayFrame) objM13175constructorimpl;
                    if (f == null || !new Regex("[A-Za-z0-9_-]{16,64}").matches(f.getId())) {
                        reject(webSocket);
                        return;
                    }
                    boolean z = true;
                    if (Intrinsics.areEqual(f.getType(), "cancel")) {
                        synchronized (this.jobs) {
                            Job job = this.jobs.get(f.getId());
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        return;
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Session session2 = this;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Base64.getDecoder().decode(f.getBody()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    byte[] body = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
                    if (Intrinsics.areEqual(f.getType(), "request") && SetsKt.setOf((Object[]) new String[]{ShareTarget.METHOD_GET, ShareTarget.METHOD_POST, "DELETE"}).contains(f.getMethod()) && RelayClient.INSTANCE.relayPath(f.getPath()) && f.getStatus() == 0 && f.getQuery().length() <= 8192) {
                        CharSequence $this$any$iv = f.getQuery();
                        int i = 0;
                        while (true) {
                            if (i < $this$any$iv.length()) {
                                char element$iv = $this$any$iv.charAt(i);
                                char it = (element$iv == '#' || element$iv == '\r' || element$iv == '\n') ? (char) 1 : (char) 0;
                                if (it != 0) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (!z && RelayClient.CLIENT.matches(f.getClient()) && body != null && body.length <= 1048576 && RelayClient.INSTANCE.validHeaders(f.getHeaders())) {
                            LinkedHashMap<String, Job> linkedHashMap = this.jobs;
                            RelayClient relayClient = this.this$0;
                            synchronized (linkedHashMap) {
                                if (!this.seen.add(f.getId())) {
                                    reject(webSocket);
                                    return;
                                }
                                if (this.seen.size() > 4096) {
                                    webSocket.close(1001, "Reconnect");
                                    this.finished.complete(false);
                                    return;
                                } else {
                                    if (this.jobs.size() >= 8) {
                                        reply(webSocket, f.getId(), HttpResponse.Companion.json$default(HttpResponse.INSTANCE, 429, "{\"error\":\"device_busy\"}", null, 4, null));
                                        return;
                                    }
                                    Job job2 = BuildersKt__Builders_commonKt.launch$default(this.workers, null, CoroutineStart.LAZY, new RelayClient$Session$onMessage$3$job$1(f, body, this, webSocket, relayClient, null), 1, null);
                                    this.jobs.put(f.getId(), job2);
                                    job2.start();
                                    return;
                                }
                            }
                        }
                    }
                    reject(webSocket);
                    return;
                }
            }
            reject(webSocket);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString bytes) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            reject(webSocket);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            webSocket.close(code, null);
            this.finished.complete(Boolean.valueOf(code == 1008));
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.finished.complete(Boolean.valueOf(code == 1008));
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t, "t");
            boolean z = true;
            this.incompatible = response != null && response.code() == 426;
            CompletableDeferred<Boolean> completableDeferred = this.finished;
            if (!this.incompatible) {
                if (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Integer[]{401, 403}), response != null ? Integer.valueOf(response.code()) : null)) {
                    z = false;
                }
            }
            completableDeferred.complete(Boolean.valueOf(z));
        }

        private final void reject(WebSocket ws) {
            ws.close(PointerIconCompat.TYPE_TEXT, "Invalid relay message");
            this.finished.complete(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reply(WebSocket ws, String id, HttpResponse response) {
            if (response.getBody().length > 1048576) {
                reply(ws, id, RemoteTaskApi.Companion.error$default(RemoteTaskApi.INSTANCE, 502, "response_too_large", "Response exceeds relay limit", null, 8, null));
                return;
            }
            Map<String, String> headers = response.getHeaders();
            Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
            Iterable $this$associateByTo$iv$iv$iv = headers.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it = (Map.Entry) element$iv$iv$iv;
                String lowerCase = ((String) it.getKey()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                destination$iv$iv.put(lowerCase, it$iv$iv.getValue());
            }
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry entry$iv : destination$iv$iv.entrySet()) {
                String it2 = (String) entry$iv.getKey();
                if (RelayClient.RESPONSE_HEADERS.contains(it2)) {
                    result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                }
            }
            LinkedHashMap headers2 = result$iv;
            StringFormat $this$encodeToString$iv = RelayClient.json;
            String strEncodeToString = Base64.getEncoder().encodeToString(response.getBody());
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            RelayFrame relayFrame = new RelayFrame("response", id, (String) null, (String) null, headers2, strEncodeToString, response.getStatus(), (String) null, (String) null, 396, (DefaultConstructorMarker) null);
            $this$encodeToString$iv.getSerializersModule();
            if (ws.send($this$encodeToString$iv.encodeToString(RelayFrame.INSTANCE.serializer(), relayFrame))) {
                return;
            }
            ws.cancel();
            this.finished.complete(false);
        }

        public final void dispose() {
            CoroutineScopeKt.cancel$default(this.workers, null, 1, null);
            WebSocket webSocket = this.socket;
            if (webSocket != null) {
                webSocket.cancel();
            }
            this.finished.complete(false);
        }
    }

    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u001c\u0010\u0013\u001a\u00020\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/remote/RelayClient$Companion;", "", "<init>", "()V", "PROTOCOL", "", "MAX_BODY", "", "MAX_FRAME", "json", "Lkotlinx/serialization/json/Json;", "REQUEST_HEADERS", "", "RESPONSE_HEADERS", "CLIENT", "Lkotlin/text/Regex;", "relayPath", "", "path", "validHeaders", "headers", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean relayPath(String path) {
            return Intrinsics.areEqual(path, McpRpc.PATH) || Intrinsics.areEqual(path, RemoteTaskApi.ROOT) || StringsKt.startsWith$default(path, "/api/v1/", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean validHeaders(Map<String, String> headers) {
            boolean z;
            if (headers.size() > 16) {
                return false;
            }
            Iterator<T> it = headers.entrySet().iterator();
            int length = 0;
            while (it.hasNext()) {
                Map.Entry it2 = (Map.Entry) it.next();
                length += ((String) it2.getKey()).length() + ((String) it2.getValue()).length();
            }
            if (length > 8192) {
                return false;
            }
            if (headers.isEmpty()) {
                z = true;
            } else {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    String k = entry.getKey();
                    String v = entry.getValue();
                    if (((!RelayClient.REQUEST_HEADERS.contains(k) || StringsKt.contains$default((CharSequence) v, CharUtils.CR, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) v, '\n', false, 2, (Object) null)) ? 0 : 1) == 0) {
                        z = false;
                    }
                }
                z = true;
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(false);
        return Unit.INSTANCE;
    }
}
