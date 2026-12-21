package com.mibot.core.remote;

import com.mibot.core.device.DeviceAccess;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.mcp.McpRpc;
import com.mibot.core.mcp.McpTaskTools;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RemoteEndpoints.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0012j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/mibot/core/remote/RemoteEndpoints;", "", "tasks", "Lcom/mibot/core/remote/RemoteTasks;", "serverVersion", "", "clock", "Lkotlin/Function0;", "", "device", "Lcom/mibot/core/device/DeviceAccess;", "history", "Lcom/mibot/core/remote/RemoteHistory;", "records", "Lcom/mibot/core/remote/RunExportSource;", "<init>", "(Lcom/mibot/core/remote/RemoteTasks;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/mibot/core/device/DeviceAccess;Lcom/mibot/core/remote/RemoteHistory;Lcom/mibot/core/remote/RunExportSource;)V", "clients", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/remote/RemoteActivity;", "activity", "Lkotlinx/coroutines/flow/StateFlow;", "getActivity", "()Lkotlinx/coroutines/flow/StateFlow;", "handle", "Lcom/mibot/core/remote/HttpResponse;", "req", "Lcom/mibot/core/remote/HttpRequest;", "deviceAccess", "", "historyAccess", "seen", "", "remote", "Ljava/net/InetAddress;", "name", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class RemoteEndpoints {
    private final StateFlow<RemoteActivity> activity;
    private final LinkedHashMap<String, Long> clients;
    private final Function0<Long> clock;
    private final DeviceAccess device;
    private final RemoteHistory history;
    private final MutableStateFlow<RemoteActivity> mutable;
    private final RunExportSource records;
    private final String serverVersion;
    private final RemoteTasks tasks;

    public RemoteEndpoints(RemoteTasks tasks, String serverVersion, Function0<Long> function0, DeviceAccess device, RemoteHistory history, RunExportSource records) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        Intrinsics.checkNotNullParameter(function0, "clock");
        this.tasks = tasks;
        this.serverVersion = serverVersion;
        this.clock = function0;
        this.device = device;
        this.history = history;
        this.records = records;
        this.clients = new LinkedHashMap<>();
        Long l = null;
        this.mutable = StateFlowKt.MutableStateFlow(new RemoteActivity(0, l, 3, l));
        this.activity = FlowKt.asStateFlow(this.mutable);
    }

    public /* synthetic */ RemoteEndpoints(RemoteTasks remoteTasks, String str, Function0 function0, DeviceAccess deviceAccess, RemoteHistory remoteHistory, RunExportSource runExportSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTasks, str, (i & 4) != 0 ? AnonymousClass1.INSTANCE : function0, (i & 8) != 0 ? null : deviceAccess, (i & 16) != 0 ? null : remoteHistory, (i & 32) != 0 ? null : runExportSource);
    }

    /* JADX INFO: renamed from: com.mibot.core.remote.RemoteEndpoints$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteEndpoints.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m26invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final StateFlow<RemoteActivity> getActivity() {
        return this.activity;
    }

    public static /* synthetic */ HttpResponse handle$default(RemoteEndpoints remoteEndpoints, HttpRequest httpRequest, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return remoteEndpoints.handle(httpRequest, z, z2);
    }

    public final HttpResponse handle(HttpRequest req, boolean deviceAccess, boolean historyAccess) {
        Intrinsics.checkNotNullParameter(req, "req");
        String owner = req.getAccessOwner();
        if (owner == null) {
            owner = "relay";
        }
        RemoteTasks scopedTasks = this.tasks.scope(owner);
        RunExportSource runExportSource = this.records;
        RemoteTaskService service = new RemoteTaskService(scopedTasks, 0L, runExportSource != null ? runExportSource.scope(owner) : null, 2, null);
        DeviceAccess deviceAccess2 = this.device;
        if (!deviceAccess) {
            deviceAccess2 = null;
        }
        McpRpc rpc = new McpRpc(new McpTaskTools(service, deviceAccess2), this.serverVersion, new Function2() { // from class: com.mibot.core.remote.RemoteEndpoints$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2) {
                return RemoteEndpoints.handle$lambda$1(this.f$0, (InetAddress) obj, (String) obj2);
            }
        });
        if (Intrinsics.areEqual(req.getPath(), "/mcp")) {
            return rpc.handle(req);
        }
        if (Intrinsics.areEqual(req.getPath(), RemoteTaskApi.ROOT) || StringsKt.startsWith$default(req.getPath(), "/api/v1/", false, 2, (Object) null)) {
            InetAddress remote = req.getRemote();
            String strHeader = req.header("x-mika-client");
            seen(remote, strHeader != null ? StringsKt.take(strHeader, 64) : null);
            String str = this.serverVersion;
            DeviceAccess deviceAccess3 = this.device;
            if (!deviceAccess) {
                deviceAccess3 = null;
            }
            RemoteTaskApi api = new RemoteTaskApi(service, str, deviceAccess3, historyAccess ? this.history : null);
            return api.handle(req);
        }
        return RemoteTaskApi.Companion.error$default(RemoteTaskApi.INSTANCE, 404, "not_found", "No such endpoint", null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$1(RemoteEndpoints this$0, InetAddress remote, String name) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        this$0.seen(remote, name);
        return Unit.INSTANCE;
    }

    private final void seen(InetAddress remote, String name) {
        String str;
        final long now = ((Number) this.clock.invoke()).longValue();
        synchronized (this) {
            int i = 0;
            String who = remote.getHostAddress();
            if (who == null) {
                who = "?";
            }
            if (name != null) {
                str = who + "|" + name;
            } else {
                Iterable iterableKeySet = this.clients.keySet();
                Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
                Iterable $this$lastOrNull$iv = iterableKeySet;
                Object last$iv = null;
                for (Object element$iv : $this$lastOrNull$iv) {
                    String it = (String) element$iv;
                    Intrinsics.checkNotNull(it);
                    i = i;
                    if (StringsKt.startsWith$default(it, who + "|", false, 2, (Object) null)) {
                        last$iv = element$iv;
                    }
                }
                str = (String) last$iv;
                if (str == null) {
                    str = who + "|";
                }
            }
            String key = str;
            this.clients.remove(key);
            this.clients.put(key, Long.valueOf(now));
            Set<Map.Entry<String, Long>> setEntrySet = this.clients.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.mibot.core.remote.RemoteEndpoints$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RemoteEndpoints.seen$lambda$6$lambda$5(now, (Map.Entry) obj));
                }
            });
            this.mutable.setValue(new RemoteActivity(this.clients.size(), Long.valueOf(now)));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean seen$lambda$6$lambda$5(long $now, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object value = it.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        return $now - ((Number) value).longValue() > RemoteHost.RECENT_MS;
    }
}
