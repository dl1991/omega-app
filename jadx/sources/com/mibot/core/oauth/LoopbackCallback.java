package com.mibot.core.oauth;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.adb.OwnListeningPorts;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.acra.ACRAConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LoopbackCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJv\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\u0004\u0012\u00020\u00150\u00142.\u0010\u0016\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J0\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006%"}, d2 = {"Lcom/mibot/core/oauth/LoopbackCallback;", "Ljava/io/Closeable;", "server", "Ljava/net/ServerSocket;", "<init>", "(Ljava/net/ServerSocket;)V", "port", "", "getPort", "()I", "redirectUri", "", "getRedirectUri", "()Ljava/lang/String;", "host", "await", "", "timeoutMs", "", "accept", "Lkotlin/Function1;", "", "page", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "respond", "out", "Ljava/io/OutputStream;", "code", HelperHandoff.KEY_REASON, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, ChatSearchUnits.BODY, "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoopbackCallback implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String HOST = "127.0.0.1";
    public static final String PATH = "/auth/callback";
    private static final int POLL_MS = 300;
    private static final int READ_TIMEOUT_MS = 5000;
    private final ServerSocket server;

    public /* synthetic */ LoopbackCallback(ServerSocket serverSocket, DefaultConstructorMarker defaultConstructorMarker) {
        this(serverSocket);
    }

    private LoopbackCallback(ServerSocket server) {
        this.server = server;
        OwnListeningPorts.INSTANCE.add(this.server.getLocalPort());
    }

    public final int getPort() {
        return this.server.getLocalPort();
    }

    public final String getRedirectUri() {
        return redirectUri("127.0.0.1");
    }

    public final String redirectUri(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return "http://" + host + ":" + getPort() + PATH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object await$default(LoopbackCallback loopbackCallback, long j, Function1 function1, Function2 function2, Continuation continuation, int i, Object obj) {
        Function1 function3;
        if ((i & 2) == 0) {
            function3 = function1;
        } else {
            function3 = new Function1() { // from class: com.mibot.core.oauth.LoopbackCallback$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(LoopbackCallback.await$lambda$0((Map) obj2));
                }
            };
        }
        return loopbackCallback.await(j, function3, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean await$lambda$0(Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.LoopbackCallback$await$3, reason: invalid class name */
    /* JADX INFO: compiled from: LoopbackCallback.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.LoopbackCallback$await$3", f = "LoopbackCallback.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"params"}, s = {"L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        final /* synthetic */ Function1<Map<String, String>, Boolean> $accept;
        final /* synthetic */ Function2<Map<String, String>, Continuation<? super String>, Object> $page;
        final /* synthetic */ long $timeoutMs;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ LoopbackCallback this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(long j, LoopbackCallback loopbackCallback, Function1<? super Map<String, String>, Boolean> function1, Function2<? super Map<String, String>, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.this$0 = loopbackCallback;
            this.$accept = function1;
            this.$page = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$timeoutMs, this.this$0, this.$accept, this.$page, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:86:0x01c3, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x01c4, code lost:
        
            r2 = r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws SocketException {
            Socket socket;
            Throwable th;
            BufferedReader bufferedReader;
            String line;
            String line2;
            String str;
            Object $result;
            Object objM13175constructorimpl;
            Map<String, String> map;
            Object $result2;
            int i;
            OutputStream outputStream;
            String str2;
            String str3;
            LoopbackCallback loopbackCallback;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result3 = obj;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    long deadline = System.currentTimeMillis() + this.$timeoutMs;
                    this.this$0.server.setSoTimeout(300);
                    while (System.currentTimeMillis() < deadline) {
                        CoroutineScopeKt.ensureActive($this$withContext);
                        try {
                            Socket socket2 = this.this$0.server.accept();
                            socket = socket2;
                            LoopbackCallback loopbackCallback2 = this.this$0;
                            Function1<Map<String, String>, Boolean> function1 = this.$accept;
                            Function2<Map<String, String>, Continuation<? super String>, Object> function2 = this.$page;
                            try {
                                Socket s = socket;
                                s.setSoTimeout(5000);
                                InputStream inputStream = s.getInputStream();
                                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.ISO_8859_1);
                                if (inputStreamReader instanceof BufferedReader) {
                                    try {
                                        bufferedReader = (BufferedReader) inputStreamReader;
                                        break;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            CloseableKt.closeFinally(socket, th);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                                }
                                BufferedReader reader = bufferedReader;
                                try {
                                    line = reader.readLine();
                                } catch (IOException e) {
                                    line = null;
                                }
                                if (line == null) {
                                    $result = $result3;
                                } else {
                                    String requestLine = line;
                                    do {
                                        try {
                                            line2 = reader.readLine();
                                        } catch (IOException e2) {
                                            line2 = null;
                                        }
                                        str = line2;
                                        break;
                                    } while (!(str == null || str.length() == 0));
                                    List parts = StringsKt.split$default((CharSequence) requestLine, new char[]{' '}, false, 0, 6, (Object) null);
                                    String target = (String) CollectionsKt.getOrNull(parts, 1);
                                    if (target == null) {
                                        target = "";
                                    }
                                    $result = $result3;
                                    String path = StringsKt.substringBefore$default(target, '?', (String) null, 2, (Object) null);
                                    if (Intrinsics.areEqual(CollectionsKt.firstOrNull(parts), ShareTarget.METHOD_GET) && Intrinsics.areEqual(path, LoopbackCallback.PATH)) {
                                        try {
                                            Result.Companion companion = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(LoopbackCallback.INSTANCE.parseQuery(StringsKt.substringAfter(target, '?', "")));
                                        } catch (Throwable th4) {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                                        }
                                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                            objM13175constructorimpl = null;
                                        }
                                        Map<String, String> map2 = (Map) objM13175constructorimpl;
                                        if (map2 != null && function1.invoke(map2).booleanValue()) {
                                            OutputStream outputStream2 = s.getOutputStream();
                                            Intrinsics.checkNotNullExpressionValue(outputStream2, "getOutputStream(...)");
                                            this.L$0 = socket;
                                            this.L$1 = map2;
                                            this.L$2 = "text/html; charset=utf-8";
                                            this.L$3 = "OK";
                                            this.L$4 = outputStream2;
                                            this.L$5 = loopbackCallback2;
                                            this.I$0 = 200;
                                            this.label = 1;
                                            Object objInvoke = function2.invoke(map2, this);
                                            if (objInvoke == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            map = map2;
                                            $result2 = objInvoke;
                                            i = 200;
                                            outputStream = outputStream2;
                                            str2 = "OK";
                                            str3 = "text/html; charset=utf-8";
                                            loopbackCallback = loopbackCallback2;
                                            loopbackCallback.respond(outputStream, i, str2, str3, (String) $result2);
                                            CloseableKt.closeFinally(socket, null);
                                            return map;
                                        }
                                        OutputStream outputStream3 = s.getOutputStream();
                                        Intrinsics.checkNotNullExpressionValue(outputStream3, "getOutputStream(...)");
                                        loopbackCallback2.respond(outputStream3, 400, "Bad Request", "text/plain", "Bad Request");
                                    } else {
                                        OutputStream outputStream4 = s.getOutputStream();
                                        Intrinsics.checkNotNullExpressionValue(outputStream4, "getOutputStream(...)");
                                        loopbackCallback2.respond(outputStream4, 404, "Not Found", "text/plain", "Not Found");
                                    }
                                }
                                try {
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(socket, null);
                                    $result3 = $result;
                                } catch (Throwable th5) {
                                    th = th5;
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (SocketTimeoutException e3) {
                            $result3 = $result3;
                        } catch (IOException e4) {
                            return null;
                        }
                        break;
                    }
                    return null;
                case 1:
                    $result2 = obj;
                    int i2 = this.I$0;
                    LoopbackCallback loopbackCallback3 = (LoopbackCallback) this.L$5;
                    OutputStream outputStream5 = (OutputStream) this.L$4;
                    String str4 = (String) this.L$3;
                    String str5 = (String) this.L$2;
                    map = (Map) this.L$1;
                    socket = (Closeable) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result2);
                        loopbackCallback = loopbackCallback3;
                        i = i2;
                        outputStream = outputStream5;
                        str2 = str4;
                        str3 = str5;
                        loopbackCallback.respond(outputStream, i, str2, str3, (String) $result2);
                        CloseableKt.closeFinally(socket, null);
                        return map;
                    } catch (Throwable th7) {
                        th = th7;
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object await(long timeoutMs, Function1<? super Map<String, String>, Boolean> function1, Function2<? super Map<String, String>, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super Map<String, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(timeoutMs, this, function1, function2, null), continuation);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OwnListeningPorts.INSTANCE.remove(this.server.getLocalPort());
        try {
            Result.Companion companion = Result.INSTANCE;
            LoopbackCallback $this$close_u24lambda_u241 = this;
            $this$close_u24lambda_u241.server.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void respond(OutputStream out, int code, String reason, String type, String body) {
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String head = "HTTP/1.1 " + code + StringUtils.SPACE + reason + "\r\nContent-Type: " + type + "\r\nContent-Length: " + bytes.length + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n";
        try {
            Result.Companion companion = Result.INSTANCE;
            LoopbackCallback loopbackCallback = this;
            byte[] bytes2 = head.getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            out.write(bytes2);
            out.write(bytes);
            out.flush();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: LoopbackCallback.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\bJ\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/oauth/LoopbackCallback$Companion;", "", "<init>", "()V", "HOST", "", "PATH", "POLL_MS", "", "READ_TIMEOUT_MS", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/mibot/core/oauth/LoopbackCallback;", "port", "parseQuery", "", SearchIntents.EXTRA_QUERY, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ LoopbackCallback open$default(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            return companion.open(i);
        }

        public final LoopbackCallback open(int port) {
            return new LoopbackCallback(new ServerSocket(port, 4, InetAddress.getByName("127.0.0.1")), null);
        }

        public final Map<String, String> parseQuery(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            Iterable $this$filter$iv = StringsKt.split$default((CharSequence) query, new char[]{Typography.amp}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (it.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable<String> $this$associate$iv = (List) destination$iv$iv;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            for (String kv : $this$associate$iv) {
                String k = StringsKt.substringBefore$default(kv, '=', (String) null, 2, (Object) null);
                String v = StringsKt.substringAfter(kv, '=', "");
                Pair pair = TuplesKt.to(URLDecoder.decode(k, ACRAConstants.UTF8), URLDecoder.decode(v, ACRAConstants.UTF8));
                destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
            }
            return destination$iv$iv2;
        }
    }
}
