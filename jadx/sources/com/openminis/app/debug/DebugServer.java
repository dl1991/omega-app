package com.openminis.app.debug;

import android.content.Context;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.view.MotionEventCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.mcp.McpRpc;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Reader;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.acra.ACRAConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugServer.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0011H\u0002J\u0018\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aH\u0002J \u0010&\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u00112\u0006\u0010*\u001a\u00020\u0011H\u0002J*\u0010+\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00112\b\b\u0002\u0010(\u001a\u00020\u0011H\u0002J\u0010\u0010.\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/openminis/app/debug/DebugServer;", "", "context", "Landroid/content/Context;", "port", "", "<init>", "(Landroid/content/Context;I)V", "serverSocket", "Ljava/net/ServerSocket;", "acceptJob", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "rpcHandler", "Lcom/openminis/app/debug/DebugRPCHandler;", "authToken", "", "getAuthToken", "()Ljava/lang/String;", "authToken$delegate", "Lkotlin/Lazy;", "generateToken", "f", "Ljava/io/File;", "stopped", "", RootControl.KEY_START, "", "stop", "handleConnection", "socket", "Ljava/net/Socket;", "schemaJSON", "sendSkill", "writer", "Ljava/io/PrintWriter;", "wantsHuman", "sendSkillAsset", "assetPath", "contentType", "readSkillAsset", "relPath", "sendResponse", "statusCode", ChatSearchUnits.BODY, "sendCorsPreflightResponse", "Companion", "HttpRequestReader", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugServer {
    private static final String TAG = "DebugServer";
    private Job acceptJob;

    /* JADX INFO: renamed from: authToken$delegate, reason: from kotlin metadata */
    private final Lazy authToken;
    private final Context context;
    private final int port;
    private final DebugRPCHandler rpcHandler;
    private final CoroutineScope scope;
    private ServerSocket serverSocket;
    private volatile boolean stopped;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public DebugServer(Context context, int port) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.port = port;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.rpcHandler = new DebugRPCHandler(this.context);
        this.authToken = LazyKt.lazy(new Function0() { // from class: com.openminis.app.debug.DebugServer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DebugServer.authToken_delegate$lambda$1(this.f$0);
            }
        });
    }

    public /* synthetic */ DebugServer(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 5321 : i);
    }

    /* JADX INFO: compiled from: DebugServer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/debug/DebugServer$Companion;", "", "<init>", "()V", "TAG", "", "isAuthorized", "", "isLoopback", "providedToken", "expectedToken", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isAuthorized(boolean isLoopback, String providedToken, String expectedToken) {
            Intrinsics.checkNotNullParameter(expectedToken, "expectedToken");
            if (isLoopback) {
                return true;
            }
            if ((expectedToken.length() == 0) || providedToken == null || providedToken.length() != expectedToken.length()) {
                return false;
            }
            int diff = 0;
            int length = expectedToken.length();
            for (int i = 0; i < length; i++) {
                diff |= providedToken.charAt(i) ^ expectedToken.charAt(i);
            }
            return diff == 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAuthToken() {
        return (String) this.authToken.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String authToken_delegate$lambda$1(DebugServer this$0) {
        File f = new File(this$0.context.getFilesDir(), "debug_server_token");
        if (f.exists()) {
            String string = StringsKt.trim((CharSequence) FilesKt.readText$default(f, null, 1, null)).toString();
            if (string.length() == 0) {
                string = this$0.generateToken(f);
            }
            return string;
        }
        return this$0.generateToken(f);
    }

    private final String generateToken(File f) {
        byte[] bytes = new byte[24];
        new SecureRandom().nextBytes(bytes);
        String token = ArraysKt.joinToString$default(bytes, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.DebugServer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DebugServer.generateToken$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        try {
            Result.Companion companion = Result.INSTANCE;
            DebugServer debugServer = this;
            FilesKt.writeText$default(f, token, null, 2, null);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateToken$lambda$2(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void start() {
        if (this.serverSocket != null) {
            return;
        }
        this.stopped = false;
        this.acceptJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugServer$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: DebugServer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugServer$start$1", f = "DebugServer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DebugServer.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    try {
                        ServerSocket ss = new ServerSocket(DebugServer.this.port, 10);
                        DebugServer.this.serverSocket = ss;
                        Log.i(DebugServer.TAG, "Debug server listening on port " + DebugServer.this.port + " (all interfaces)");
                        Log.i(DebugServer.TAG, "Remote (non-loopback) clients must send X-Minis-Token: " + DebugServer.this.getAuthToken());
                        while (!DebugServer.this.stopped) {
                            try {
                                Socket client = ss.accept();
                                BuildersKt__Builders_commonKt.launch$default($this$launch, null, null, new C01801(DebugServer.this, client, null), 3, null);
                            } catch (Exception e) {
                                if (!DebugServer.this.stopped) {
                                    Log.w(DebugServer.TAG, "Accept error: " + e.getMessage());
                                }
                            }
                            break;
                        }
                    } catch (Exception e2) {
                        Log.e(DebugServer.TAG, "Failed to start server on port " + DebugServer.this.port + ": " + e2.getMessage());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.debug.DebugServer$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DebugServer.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.debug.DebugServer$start$1$1", f = "DebugServer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Socket $client;
            int label;
            final /* synthetic */ DebugServer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01801(DebugServer debugServer, Socket socket, Continuation<? super C01801> continuation) {
                super(2, continuation);
                this.this$0 = debugServer;
                this.$client = socket;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01801(this.this$0, this.$client, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        DebugServer debugServer = this.this$0;
                        Socket socket = this.$client;
                        Intrinsics.checkNotNull(socket);
                        debugServer.handleConnection(socket);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void stop() {
        this.stopped = true;
        try {
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (Exception e) {
        }
        this.serverSocket = null;
        Job job = this.acceptJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.acceptJob = null;
        Log.i(TAG, "Server stopped");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:134:0x0308 A[Catch: Exception -> 0x03c4, all -> 0x03ed, TRY_LEAVE, TryCatch #3 {Exception -> 0x03c4, blocks: (B:68:0x01b8, B:70:0x01be, B:74:0x01c8, B:83:0x01e7, B:78:0x01d9, B:80:0x01df, B:87:0x022f, B:89:0x0239, B:91:0x024a, B:93:0x025b, B:98:0x0270, B:99:0x0275, B:145:0x0343, B:147:0x034b, B:151:0x0368, B:154:0x0383, B:156:0x0389, B:158:0x0391, B:159:0x0393, B:101:0x027d, B:116:0x02b2, B:104:0x0288, B:130:0x02e5, B:133:0x02ed, B:134:0x0308, B:107:0x0293, B:123:0x02c9, B:110:0x029e, B:113:0x02a7, B:120:0x02c0, B:127:0x02d7, B:138:0x031a, B:141:0x0327, B:54:0x011e, B:56:0x0124, B:57:0x0134, B:59:0x013f, B:60:0x014e, B:62:0x0159, B:64:0x017d), top: B:179:0x011e }] */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02dd, code lost:
    
        if (r6.equals("/skill/") == false) goto L129;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleConnection(Socket socket) {
        String strSubstringBefore$default;
        String path;
        String hostAddress;
        int contentLength;
        Socket socket2 = socket;
        try {
            Socket s = socket2;
            int i = 0;
            try {
                s.setSoTimeout(30000);
                InputStream inputStream = s.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                HttpRequestReader reader = new HttpRequestReader(inputStream);
                PrintWriter writer = new PrintWriter(s.getOutputStream(), true);
                String requestLine = reader.readLine();
                if (requestLine == null) {
                    CloseableKt.closeFinally(socket2, null);
                    return;
                }
                List parts = StringsKt.split$default((CharSequence) requestLine, new String[]{StringUtils.SPACE}, false, 3, 2, (Object) null);
                try {
                    if (parts.size() < 2) {
                        sendResponse$default(this, writer, 400, this.rpcHandler.errorJSON(McpRpc.PARSE_ERROR, "Parse error"), null, 8, null);
                        CloseableKt.closeFinally(socket2, null);
                        return;
                    }
                    String method = (String) parts.get(0);
                    String str = (String) CollectionsKt.getOrNull(parts, 1);
                    if (str == null || (strSubstringBefore$default = StringsKt.substringBefore$default(str, '?', (String) null, 2, (Object) null)) == null) {
                        strSubstringBefore$default = "/";
                    }
                    String path2 = strSubstringBefore$default;
                    if (Intrinsics.areEqual(method, "OPTIONS")) {
                        sendCorsPreflightResponse(writer);
                        CloseableKt.closeFinally(socket2, null);
                        return;
                    }
                    int contentLength2 = 0;
                    String accept = "";
                    String providedToken = null;
                    while (true) {
                        String headerLine = reader.readLine();
                        if (headerLine == null) {
                            break;
                        }
                        if (headerLine.length() == 0) {
                            break;
                        }
                        String lower = headerLine.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
                        int contentLength3 = contentLength2;
                        path2 = path2;
                        method = method;
                        if (StringsKt.startsWith$default(lower, "content-length:", false, 2, (Object) null)) {
                            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) StringsKt.substringAfter$default(headerLine, ":", (String) null, 2, (Object) null)).toString());
                            contentLength = intOrNull != null ? intOrNull.intValue() : 0;
                        } else {
                            contentLength = contentLength3;
                        }
                        contentLength2 = contentLength;
                        i = i;
                        try {
                            if (StringsKt.startsWith$default(lower, "accept:", false, 2, (Object) null)) {
                                accept = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(lower, ":", (String) null, 2, (Object) null)).toString();
                            }
                            if (StringsKt.startsWith$default(lower, "x-minis-token:", false, 2, (Object) null)) {
                                providedToken = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(headerLine, ":", (String) null, 2, (Object) null)).toString();
                            }
                            if (StringsKt.startsWith$default(lower, "authorization:", false, 2, (Object) null)) {
                                String v = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(headerLine, ":", (String) null, 2, (Object) null)).toString();
                                String lowerCase = v.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (StringsKt.startsWith$default(lowerCase, "bearer ", false, 2, (Object) null)) {
                                    String strSubstring = v.substring(7);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    providedToken = StringsKt.trim((CharSequence) strSubstring).toString();
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                        }
                    }
                    InetAddress inetAddress = s.getInetAddress();
                    boolean isLoopback = inetAddress != null && inetAddress.isLoopbackAddress();
                    if (!INSTANCE.isAuthorized(isLoopback, providedToken, getAuthToken())) {
                        if (isLoopback) {
                            hostAddress = "loopback";
                        } else {
                            InetAddress inetAddress2 = s.getInetAddress();
                            if (inetAddress2 == null || (hostAddress = inetAddress2.getHostAddress()) == null) {
                                hostAddress = "?";
                            }
                        }
                        Log.w(TAG, "401 unauthorized " + hostAddress + " (missing/wrong token)");
                        sendResponse$default(this, writer, 401, this.rpcHandler.errorJSON(-32000, "Unauthorized — send X-Minis-Token (see `adb shell run-as com.openminis.app cat files/debug_server_token`)"), null, 8, null);
                        CloseableKt.closeFinally(socket2, null);
                        return;
                    }
                    int contentLength4 = contentLength2;
                    String path3 = path2;
                    String method2 = method;
                    if (Intrinsics.areEqual(method2, ShareTarget.METHOD_GET)) {
                        boolean wantsHuman = StringsKt.contains$default((CharSequence) accept, (CharSequence) "text/html", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) accept, (CharSequence) "text/markdown", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) accept, (CharSequence) "text/plain", false, 2, (Object) null);
                        switch (path3.hashCode()) {
                            case -2144987504:
                                if (path3.equals("/schema")) {
                                    sendResponse$default(this, writer, 200, schemaJSON(), null, 8, null);
                                    CloseableKt.closeFinally(socket2, null);
                                    return;
                                }
                                break;
                            case -2137562899:
                                path = path3;
                                break;
                            case -1833034816:
                                path = path3;
                                if (!path.equals("/skill/examples/curl.md")) {
                                    break;
                                }
                                sendSkillAsset(writer, "examples/curl.md", "text/markdown; charset=utf-8");
                                CloseableKt.closeFinally(socket2, null);
                                return;
                            case -1207220011:
                                path = path3;
                                if (!path.equals("/skill/examples/python")) {
                                    break;
                                }
                                sendSkillAsset(writer, "examples/minis_rpc_android.py", "text/x-python; charset=utf-8");
                                CloseableKt.closeFinally(socket2, null);
                                return;
                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                path = path3;
                                if (!path.equals("/")) {
                                    break;
                                }
                                if (Intrinsics.areEqual(path, "/") || wantsHuman) {
                                    sendSkill(writer, wantsHuman);
                                } else {
                                    sendResponse$default(this, writer, 200, schemaJSON(), null, 8, null);
                                }
                                CloseableKt.closeFinally(socket2, null);
                                return;
                            case 744720485:
                                path = path3;
                                if (!path.equals("/skill/examples/curl")) {
                                    break;
                                }
                                sendSkillAsset(writer, "examples/curl.md", "text/markdown; charset=utf-8");
                                CloseableKt.closeFinally(socket2, null);
                                return;
                            case 1455067010:
                                path = path3;
                                if (!path.equals("/skill")) {
                                    break;
                                }
                                if (Intrinsics.areEqual(path, "/")) {
                                    sendSkill(writer, wantsHuman);
                                } else {
                                    sendSkill(writer, wantsHuman);
                                }
                                CloseableKt.closeFinally(socket2, null);
                                return;
                            case 2082145374:
                                path = path3;
                                if (!path.equals("/skill/examples/minis_rpc_android.py")) {
                                    break;
                                }
                                sendSkillAsset(writer, "examples/minis_rpc_android.py", "text/x-python; charset=utf-8");
                                CloseableKt.closeFinally(socket2, null);
                                return;
                            default:
                                break;
                        }
                    }
                    if (!Intrinsics.areEqual(method2, ShareTarget.METHOD_POST)) {
                        sendResponse$default(this, writer, 405, this.rpcHandler.errorJSON(McpRpc.INVALID_REQUEST, "Only POST accepted"), null, 8, null);
                        CloseableKt.closeFinally(socket2, null);
                        return;
                    }
                    if (contentLength4 <= 0) {
                        sendResponse$default(this, writer, 400, this.rpcHandler.errorJSON(McpRpc.PARSE_ERROR, "Empty body"), null, 8, null);
                        CloseableKt.closeFinally(socket2, null);
                        return;
                    }
                    byte[] body = new byte[contentLength4];
                    int totalRead = 0;
                    while (totalRead < contentLength4) {
                        int n = reader.read(body, totalRead, contentLength4 - totalRead);
                        if (n < 0) {
                            String jsonBody = new String(body, 0, totalRead, Charsets.UTF_8);
                            String responseJSON = (String) BuildersKt__BuildersKt.runBlocking$default(null, new DebugServer$handleConnection$1$responseJSON$1(this, jsonBody, null), 1, null);
                            sendResponse$default(this, writer, 200, responseJSON, null, 8, null);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(socket2, null);
                        }
                        totalRead += n;
                    }
                    String jsonBody2 = new String(body, 0, totalRead, Charsets.UTF_8);
                    String responseJSON2 = (String) BuildersKt__BuildersKt.runBlocking$default(null, new DebugServer$handleConnection$1$responseJSON$1(this, jsonBody2, null), 1, null);
                    sendResponse$default(this, writer, 200, responseJSON2, null, 8, null);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(socket2, null);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
            Integer.valueOf(Log.w(TAG, "Connection error: " + e.getMessage()));
            CloseableKt.closeFinally(socket2, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(socket2, th);
                throw th2;
            }
        }
    }

    private final String schemaJSON() {
        String version = "?";
        try {
            String str = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
            if (str != null) {
                version = str;
            }
        } catch (Exception e) {
        }
        return "{\"app\":\"MinisApp\",\"platform\":\"android\",\"version\":\"" + version + "\",\"rpc\":\"jsonrpc-2.0\",\"auth\":\"token-lan\",\"transport\":\"plaintext\",\"rpc_path\":\"/\",\"skill_path\":\"/skill\"}";
    }

    private final void sendSkill(PrintWriter writer, boolean wantsHuman) throws JSONException {
        String skill = readSkillAsset("SKILL.md");
        if (skill == null) {
            sendResponse$default(this, writer, 503, "{\"error\":\"skill assets not bundled in this build\"}", null, 8, null);
            return;
        }
        if (wantsHuman) {
            sendResponse(writer, 200, skill, "text/markdown; charset=utf-8");
            return;
        }
        String py = readSkillAsset("examples/minis_rpc_android.py");
        if (py == null) {
            py = "";
        }
        String skillAsset = readSkillAsset("examples/curl.md");
        String curl = skillAsset != null ? skillAsset : "";
        JSONObject payload = new JSONObject();
        payload.put(KnowledgeIndex.SKILL, skill);
        JSONObject $this$sendSkill_u24lambda_u247_u24lambda_u245 = new JSONObject();
        $this$sendSkill_u24lambda_u247_u24lambda_u245.put("python", py);
        $this$sendSkill_u24lambda_u247_u24lambda_u245.put("curl", curl);
        Unit unit = Unit.INSTANCE;
        payload.put("clients", $this$sendSkill_u24lambda_u247_u24lambda_u245);
        JSONObject $this$sendSkill_u24lambda_u247_u24lambda_u246 = new JSONObject();
        $this$sendSkill_u24lambda_u247_u24lambda_u246.put("python", "/skill/examples/python");
        $this$sendSkill_u24lambda_u247_u24lambda_u246.put("curl", "/skill/examples/curl");
        Unit unit2 = Unit.INSTANCE;
        payload.put("client_paths", $this$sendSkill_u24lambda_u247_u24lambda_u246);
        String string = payload.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sendResponse$default(this, writer, 200, string, null, 8, null);
    }

    private final void sendSkillAsset(PrintWriter writer, String assetPath, String contentType) {
        String body = readSkillAsset(assetPath);
        if (body == null) {
            sendResponse$default(this, writer, 503, "{\"error\":\"asset not bundled: " + assetPath + "\"}", null, 8, null);
        } else {
            sendResponse(writer, 200, body, contentType);
        }
    }

    private final String readSkillAsset(String relPath) {
        try {
            InputStream inputStreamOpen = this.context.getAssets().open("debug-skill/" + relPath);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                return text;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    static /* synthetic */ void sendResponse$default(DebugServer debugServer, PrintWriter printWriter, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = "application/json";
        }
        debugServer.sendResponse(printWriter, i, str, str2);
    }

    private final void sendResponse(PrintWriter writer, int statusCode, String body, String contentType) {
        String statusText;
        switch (statusCode) {
            case 200:
                statusText = "OK";
                break;
            case 400:
                statusText = "Bad Request";
                break;
            case 401:
                statusText = "Unauthorized";
                break;
            case 405:
                statusText = "Method Not Allowed";
                break;
            case 503:
                statusText = "Service Unavailable";
                break;
            default:
                statusText = "Error";
                break;
        }
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writer.print("HTTP/1.1 " + statusCode + StringUtils.SPACE + statusText + "\r\n");
        writer.print("Content-Type: " + contentType + "\r\n");
        writer.print("Content-Length: " + bytes.length + "\r\n");
        writer.print("Connection: close\r\n");
        writer.print("Access-Control-Allow-Origin: *\r\n");
        writer.print("Access-Control-Allow-Methods: GET, POST, OPTIONS\r\n");
        writer.print("Access-Control-Allow-Headers: Content-Type, X-Minis-Token, Authorization\r\n");
        writer.print("\r\n");
        writer.print(body);
        writer.flush();
    }

    /* JADX INFO: compiled from: DebugServer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/debug/DebugServer$HttpRequestReader;", "", "input", "Ljava/io/InputStream;", "<init>", "(Ljava/io/InputStream;)V", "buf", "Ljava/io/ByteArrayOutputStream;", "readLine", "", "read", "", "dst", "", "off", "len", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class HttpRequestReader {
        private final ByteArrayOutputStream buf;
        private final InputStream input;

        public HttpRequestReader(InputStream input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
            this.buf = new ByteArrayOutputStream(128);
        }

        public final String readLine() throws IOException {
            this.buf.reset();
            boolean sawAny = false;
            while (true) {
                int b = this.input.read();
                if (b < 0) {
                    if (sawAny) {
                        return this.buf.toString(ACRAConstants.UTF8);
                    }
                    return null;
                }
                sawAny = true;
                if (b == 10) {
                    return this.buf.toString(ACRAConstants.UTF8);
                }
                if (b != 13) {
                    this.buf.write(b);
                }
            }
        }

        public final int read(byte[] dst, int off, int len) {
            Intrinsics.checkNotNullParameter(dst, "dst");
            return this.input.read(dst, off, len);
        }
    }

    private final void sendCorsPreflightResponse(PrintWriter writer) {
        writer.print("HTTP/1.1 204 No Content\r\n");
        writer.print("Access-Control-Allow-Origin: *\r\n");
        writer.print("Access-Control-Allow-Methods: GET, POST, OPTIONS\r\n");
        writer.print("Access-Control-Allow-Headers: Content-Type, X-Minis-Token, Authorization\r\n");
        writer.print("Access-Control-Max-Age: 86400\r\n");
        writer.print("Connection: close\r\n");
        writer.print("\r\n");
        writer.flush();
    }
}
