package com.mibot.cap.sandbox;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Process;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.a11y.LazyPhoneScreen;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.shell.HelperHandoff;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: SandboxBridge.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B£\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012H\u0010\u0006\u001aD\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012,\b\u0002\u0010\u000f\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0013\u001a\u00020\u0014R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RR\u0010\u0006\u001aD\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u000f\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxBridge;", "", "onProgress", "Lkotlin/Function1;", "", "", "onShare", "Lkotlin/Function3;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "sandboxPath", "Lkotlin/coroutines/Continuation;", "info", "Lkotlin/Function0;", "Lkotlinx/serialization/json/JsonObject;", "onPhone", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/mibot/cap/sandbox/SandboxBridge$Session;", "Session", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxBridge {
    public static final int $stable = 8;
    private final Function0<JsonObject> info;
    private final Function3<String, JsonObject, Continuation<? super JsonObject>, Object> onPhone;
    private final Function1<String, Unit> onProgress;
    private final Function3<String, String, Continuation<? super String>, Object> onShare;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxBridge(Function1<? super String, Unit> onProgress, Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> onShare, Function0<JsonObject> info, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onShare, "onShare");
        Intrinsics.checkNotNullParameter(info, "info");
        this.onProgress = onProgress;
        this.onShare = onShare;
        this.info = info;
        this.onPhone = function3;
    }

    public /* synthetic */ SandboxBridge(Function1 function1, Function3 function3, Function0 function0, Function3 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function3, (i & 4) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.SandboxBridge$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SandboxBridge._init_$lambda$0();
            }
        } : function0, (i & 8) != 0 ? null : function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject _init_$lambda$0() {
        return new JsonObject(MapsKt.emptyMap());
    }

    public final Session open() {
        SecureRandom rnd = new SecureRandom();
        char[] cArr = new char[16];
        for (int i = 0; i < 16; i++) {
            cArr[i] = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(rnd.nextInt(62));
        }
        String name = "mika-bridge-" + new String(cArr);
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        byte[] p0 = new byte[32];
        rnd.nextBytes(p0);
        String token = encoderWithoutPadding.encodeToString(p0);
        Intrinsics.checkNotNull(token);
        return new Session(name, token, new LocalServerSocket(name), this.onProgress, this.onShare, this.info, this.onPhone);
    }

    /* JADX INFO: compiled from: SandboxBridge.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012*\u0010\n\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012*\u0010\u0011\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010(\u001a\u00020\tH\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001cH\u0002J \u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0082@¢\u0006\u0002\u0010-J\u001e\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u00101J\u0010\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0003H\u0002J\b\u00104\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\n\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0011\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u001a\u001a&\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c \u001d*\u0012\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010\u001e0\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxBridge$Session;", "Ljava/io/Closeable;", HintConstants.AUTOFILL_HINT_NAME, "", HelperHandoff.KEY_TOKEN, "server", "Landroid/net/LocalServerSocket;", "onProgress", "Lkotlin/Function1;", "", "onShare", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "info", "Lkotlin/Function0;", "Lkotlinx/serialization/json/JsonObject;", "onPhone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/LocalServerSocket;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getName", "()Ljava/lang/String;", "getToken", "Lkotlin/jvm/functions/Function3;", AppsAfterTask.KEY_CLOSED, "", "clients", "", "Landroid/net/LocalSocket;", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "gate", "Lcom/mibot/cap/sandbox/ProgressGate;", "work", "Lkotlinx/coroutines/CoroutineScope;", "phoneLock", "Lkotlinx/coroutines/sync/Mutex;", "acceptor", "Ljava/lang/Thread;", "acceptLoop", "serve", "s", "share", "path", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phone", "tool", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_PROGRESS, "text", AppAfterTask.CLOSE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Session implements Closeable {
        public static final int $stable = 8;
        private final Thread acceptor;
        private final Set<LocalSocket> clients;
        private volatile boolean closed;
        private final ProgressGate gate;
        private final Function0<JsonObject> info;
        private final String name;
        private final Function3<String, JsonObject, Continuation<? super JsonObject>, Object> onPhone;
        private final Function1<String, Unit> onProgress;
        private final Function3<String, String, Continuation<? super String>, Object> onShare;
        private final Mutex phoneLock;
        private final LocalServerSocket server;
        private final String token;
        private final CoroutineScope work;

        /* JADX WARN: Multi-variable type inference failed */
        public Session(String name, String token, LocalServerSocket server, Function1<? super String, Unit> onProgress, Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> onShare, Function0<JsonObject> info, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(server, "server");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            Intrinsics.checkNotNullParameter(onShare, "onShare");
            Intrinsics.checkNotNullParameter(info, "info");
            this.name = name;
            this.token = token;
            this.server = server;
            this.onProgress = onProgress;
            this.onShare = onShare;
            this.info = info;
            this.onPhone = function3;
            this.clients = Collections.synchronizedSet(new LinkedHashSet());
            this.gate = new ProgressGate(0L, null, 3, null);
            this.work = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
            this.phoneLock = MutexKt.Mutex$default(false, 1, null);
            this.acceptor = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "mika-bridge-accept", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.cap.sandbox.SandboxBridge$Session$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SandboxBridge.Session.acceptor$lambda$0(this.f$0);
                }
            });
        }

        public final String getName() {
            return this.name;
        }

        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit acceptor$lambda$0(Session this$0) {
            this$0.acceptLoop();
            return Unit.INSTANCE;
        }

        private final void acceptLoop() {
            Object objM13175constructorimpl;
            while (!this.closed) {
                try {
                    final LocalSocket s = this.server.accept();
                    if (this.closed) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Session session = this;
                            s.close();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            return;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Session session2 = this;
                        objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(s.getPeerCredentials().getUid()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    Integer uid = (Integer) objM13175constructorimpl;
                    int iMyUid = Process.myUid();
                    if (uid != null && uid.intValue() == iMyUid && this.clients.size() < 4) {
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            Session session3 = this;
                            s.setSoTimeout(30000);
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th3));
                        }
                        Set<LocalSocket> clients = this.clients;
                        Intrinsics.checkNotNullExpressionValue(clients, "clients");
                        clients.add(s);
                        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "mika-bridge-conn", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.cap.sandbox.SandboxBridge$Session$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SandboxBridge.Session.acceptLoop$lambda$5(this.f$0, s);
                            }
                        });
                    } else {
                        try {
                            Result.Companion companion7 = Result.INSTANCE;
                            Session session4 = this;
                            s.close();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            Result.Companion companion8 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th4));
                        }
                    }
                } catch (IOException e) {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit acceptLoop$lambda$5(Session this$0, LocalSocket $s) {
            Intrinsics.checkNotNull($s);
            this$0.serve($s);
            return Unit.INSTANCE;
        }

        private final void serve(LocalSocket s) {
            BridgeReply bridgeReply;
            try {
                InputStream inputStream = s.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                BufferedInputStream input = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                OutputStream output = s.getOutputStream();
                while (!this.closed) {
                    BridgeProtocol.Line line = BridgeProtocol.readLine$default(BridgeProtocol.INSTANCE, input, 0, 2, null);
                    if (Intrinsics.areEqual(line, BridgeProtocol.Line.End.INSTANCE)) {
                        break;
                    }
                    if (!Intrinsics.areEqual(line, BridgeProtocol.Line.TooLarge.INSTANCE)) {
                        if (!(line instanceof BridgeProtocol.Line.Text)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bridgeReply = (BridgeReply) BuildersKt__BuildersKt.runBlocking$default(null, new SandboxBridge$Session$serve$reply$1(line, this, null), 1, null);
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                    bridgeReply = new BridgeReply("{\"ok\":false,\"error\":\"too_large\"}", true);
                    BridgeReply reply = bridgeReply;
                    byte[] bytes = (reply.getJson() + StringUtils.LF).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    output.write(bytes);
                    output.flush();
                    if (reply.getClose()) {
                        break;
                    }
                }
                Set<LocalSocket> clients = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients, "clients");
                clients.remove(s);
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    Session session = this;
                    s.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                Set<LocalSocket> clients2 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients2, "clients");
                clients2.remove(s);
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    s.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (CancellationException e2) {
                Set<LocalSocket> clients3 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients3, "clients");
                clients3.remove(s);
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    s.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                Set<LocalSocket> clients4 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients4, "clients");
                clients4.remove(s);
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    s.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th5));
                }
                throw th4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object share(String path, String name, Continuation<? super String> continuation) {
            if (!this.closed) {
                return BuildersKt__Builders_commonKt.async$default(this.work, null, null, new SandboxBridge$Session$share$2(this, path, name, null), 3, null).await(continuation);
            }
            throw new CancellationException("bridge session closed");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object phone(String tool, JsonObject args, Continuation<? super JsonObject> continuation) {
            if (this.closed) {
                throw new CancellationException("bridge session closed");
            }
            Function3<String, JsonObject, Continuation<? super JsonObject>, Object> function3 = this.onPhone;
            if (function3 != null) {
                return BuildersKt__Builders_commonKt.async$default(this.work, null, null, new SandboxBridge$Session$phone$2(this, function3, tool, args, null), 3, null).await(continuation);
            }
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(builder$iv, "error", LazyPhoneScreen.PHONE_UNAVAILABLE);
            return builder$iv.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean progress(String text) {
            if (this.closed || !this.gate.offer()) {
                return false;
            }
            this.onProgress.invoke(text);
            return true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws InterruptedException {
            Iterable list;
            if (this.closed) {
                return;
            }
            this.closed = true;
            CoroutineScopeKt.cancel$default(this.work, null, 1, null);
            long deadline = System.currentTimeMillis() + 1000;
            while (this.acceptor.isAlive() && System.currentTimeMillis() < deadline) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Session $this$close_u24lambda_u249 = this;
                    LocalSocket localSocket = new LocalSocket();
                    try {
                        LocalSocket it = localSocket;
                        it.connect(new LocalSocketAddress($this$close_u24lambda_u249.name));
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(localSocket, null);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        this.acceptor.join(50L);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(localSocket, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Session $this$close_u24lambda_u2410 = this;
                $this$close_u24lambda_u2410.server.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
            Set<LocalSocket> clients = this.clients;
            Intrinsics.checkNotNullExpressionValue(clients, "clients");
            synchronized (clients) {
                Set<LocalSocket> clients2 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients2, "clients");
                list = CollectionsKt.toList(clients2);
            }
            Iterable $this$forEach$iv = list;
            for (Object element$iv : $this$forEach$iv) {
                LocalSocket c = (LocalSocket) element$iv;
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    Session session = this;
                    c.shutdownInput();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th5));
                }
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    Session session2 = this;
                    c.close();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th6) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th6));
                }
            }
        }
    }
}
