package com.mibot.core.remote;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.device.DeviceAccess;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RemoteHost.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0001/B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u0011J\u0006\u0010.\u001a\u00020\u0011R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u00060"}, d2 = {"Lcom/mibot/core/remote/RemoteHost;", "", "tasks", "Lcom/mibot/core/remote/RemoteTasks;", HelperHandoff.KEY_TOKEN, "Lkotlin/Function0;", "", "port", "", "allowAllInterfaces", "", "serverVersion", "clock", "", "onError", "Lkotlin/Function1;", "", "", "loopbackToken", "device", "Lcom/mibot/core/device/DeviceAccess;", "history", "Lcom/mibot/core/remote/RemoteHistory;", "records", "Lcom/mibot/core/remote/RunExportSource;", "endpoints", "Lcom/mibot/core/remote/RemoteEndpoints;", "<init>", "(Lcom/mibot/core/remote/RemoteTasks;Lkotlin/jvm/functions/Function0;IZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/mibot/core/device/DeviceAccess;Lcom/mibot/core/remote/RemoteHistory;Lcom/mibot/core/remote/RunExportSource;Lcom/mibot/core/remote/RemoteEndpoints;)V", "access", "Lcom/mibot/core/remote/RemoteAccess;", MainScreenWatch.KEY_ACTIVITY, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/mibot/core/remote/RemoteActivity;", "getActivity", "()Lkotlinx/coroutines/flow/StateFlow;", "server", "Lcom/mibot/core/remote/MiniHttpServer;", "boundPort", "getBoundPort", "()I", "handle", "Lcom/mibot/core/remote/HttpResponse;", "req", "Lcom/mibot/core/remote/HttpRequest;", RootControl.KEY_START, "stop", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteHost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long RECENT_MS = 600000;
    private final RemoteAccess access;
    private final boolean allowAllInterfaces;
    private final Function0<Long> clock;
    private final RemoteEndpoints endpoints;
    private final Function1<Throwable, Unit> onError;
    private final int port;
    private MiniHttpServer server;
    private final Function0<String> token;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteHost(RemoteTasks tasks, Function0<String> token, int port, boolean allowAllInterfaces, String serverVersion, Function0<Long> clock, Function1<? super Throwable, Unit> onError, Function0<String> loopbackToken, DeviceAccess device, RemoteHistory history, RunExportSource records, RemoteEndpoints endpoints) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(loopbackToken, "loopbackToken");
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        this.token = token;
        this.port = port;
        this.allowAllInterfaces = allowAllInterfaces;
        this.clock = clock;
        this.onError = onError;
        this.endpoints = endpoints;
        this.access = new RemoteAccess(this.token, this.clock, 0, 0L, 0L, loopbackToken, 28, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RemoteHost(RemoteTasks remoteTasks, Function0 function0, int i, boolean z, String str, Function0 function1, Function1 function2, Function0 function3, DeviceAccess deviceAccess, RemoteHistory remoteHistory, RunExportSource runExportSource, RemoteEndpoints remoteEndpoints, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function4 = (i2 & 32) != 0 ? AnonymousClass1.INSTANCE : function1;
        Function1 function5 = (i2 & 64) != 0 ? new Function1() { // from class: com.mibot.core.remote.RemoteHost$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RemoteHost._init_$lambda$0((Throwable) obj);
            }
        } : function2;
        Function0 function6 = (i2 & 128) != 0 ? new Function0() { // from class: com.mibot.core.remote.RemoteHost.3
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function3;
        DeviceAccess deviceAccess2 = (i2 & 256) != 0 ? null : deviceAccess;
        RemoteHistory remoteHistory2 = (i2 & 512) != 0 ? null : remoteHistory;
        RunExportSource runExportSource2 = (i2 & 1024) != 0 ? null : runExportSource;
        this(remoteTasks, function0, i, z, str, function4, function5, function6, deviceAccess2, remoteHistory2, runExportSource2, (i2 & 2048) != 0 ? new RemoteEndpoints(remoteTasks, str, function4, deviceAccess2, remoteHistory2, runExportSource2) : remoteEndpoints);
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RemoteHost$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final StateFlow<RemoteActivity> getActivity() {
        return this.endpoints.getActivity();
    }

    public final int getBoundPort() {
        MiniHttpServer miniHttpServer = this.server;
        if (miniHttpServer != null) {
            return miniHttpServer.getPort();
        }
        return -1;
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RemoteHost$handle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RemoteHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C12481 extends AdaptedFunctionReference implements Function1<HttpRequest, HttpResponse> {
        C12481(Object obj) {
            super(1, obj, RemoteEndpoints.class, "handle", "handle(Lcom/mibot/core/remote/HttpRequest;ZZ)Lcom/mibot/core/remote/HttpResponse;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HttpResponse invoke(HttpRequest p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return RemoteEndpoints.handle$default((RemoteEndpoints) this.receiver, p0, false, false, 6, null);
        }
    }

    public final HttpResponse handle(HttpRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return this.access.handle(req, new C12481(this.endpoints));
    }

    public final void start() {
        MiniHttpServer s = new MiniHttpServer(INSTANCE.bindAddress(this.allowAllInterfaces, this.port), new RemoteHost$start$s$1(this), new Function2() { // from class: com.mibot.core.remote.RemoteHost$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(RemoteHost.start$lambda$1((InetAddress) obj, (InetAddress) obj2));
            }
        }, 0, 0, this.onError, 24, null);
        s.start();
        this.server = s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean start$lambda$1(InetAddress local, InetAddress remote) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        return RemoteAccess.INSTANCE.privateAddress(local) && RemoteAccess.INSTANCE.privateAddress(remote);
    }

    public final void stop() {
        MiniHttpServer miniHttpServer = this.server;
        if (miniHttpServer != null) {
            miniHttpServer.stop();
        }
        this.server = null;
    }

    /* JADX INFO: compiled from: RemoteHost.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/remote/RemoteHost$Companion;", "", "<init>", "()V", "RECENT_MS", "", "bindAddress", "Ljava/net/InetSocketAddress;", "allowAllInterfaces", "", "port", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InetSocketAddress bindAddress(boolean allowAllInterfaces, int port) {
            return allowAllInterfaces ? new InetSocketAddress(port) : new InetSocketAddress(InetAddress.getByAddress(new byte[]{127, 0, 0, 1}), port);
        }
    }
}
