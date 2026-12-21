package com.openminis.app.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.logging.AppLogger;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShellTransparentNet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0005J\u0010\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0005H\u0002J/\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0015H\u0000¢\u0006\u0002\b+J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0005H\u0002JM\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u0010\r\u001a\u00020\u00052\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u0005022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0005022\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0002\b5J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u000502H\u0002J\u001b\u00107\u001a\b\u0012\u0004\u0012\u00020\u0005022\u0006\u00108\u001a\u00020\u0005H\u0000¢\u0006\u0002\b9J\u000e\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000502H\u0002J\u001f\u0010;\u001a\u0004\u0018\u00010\u00052\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020/H\u0000¢\u0006\u0002\b?J\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0005022\u0006\u0010A\u001a\u00020\fJ\u000e\u0010D\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010B\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010C¨\u0006F"}, d2 = {"Lcom/openminis/app/network/ShellTransparentNet;", "", "<init>", "()V", "TAG", "", "SHELL_TAG", "value", "routesPath", "getRoutesPath", "()Ljava/lang/String;", "routesFile", "Ljava/io/File;", "mapDir", "guestResolvConf", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "lastText", MainScreenWatch.KEY_LISTENING, "", "lastOffReason", "stage2Now", "Lcom/openminis/app/network/ShellTransparentNet$Stage2;", "currentStage2", "offReason", "init", "", "context", "Landroid/content/Context;", "sync", "reason", "awaitIdle", "timeoutMs", "", "syncNow", "wanted", "forceDirect", "entryUp", "shellRoute", "Lcom/openminis/app/network/NetworkRoute;", "tailnetUsable", "wanted$app_githubDebug", "off", "routesText", "port4", "", "port6", "hook", "", "exempt", "stage2", "routesText$app_githubDebug", "guestResolvers", "parseResolvers", "text", "parseResolvers$app_githubDebug", "localPrefixes", "maskedPrefix", "a", "Ljava/net/InetAddress;", "length", "maskedPrefix$app_githubDebug", "prootArgs", "proot", "prootSupport", "Ljava/lang/Boolean;", "prootSupportsXnet", "Stage2", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellTransparentNet {
    public static final String SHELL_TAG = "shell";
    private static final String TAG = "Network";
    private static File guestResolvConf;
    private static volatile String lastOffReason;
    private static volatile String lastText;
    private static volatile boolean listening;
    private static File mapDir;
    private static volatile Boolean prootSupport;
    private static File routesFile;
    private static volatile String routesPath;
    private static volatile Stage2 stage2Now;
    public static final ShellTransparentNet INSTANCE = new ShellTransparentNet();
    private static final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda3
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return ShellTransparentNet.worker$lambda$1(runnable);
        }
    });
    public static final int $stable = 8;

    private ShellTransparentNet() {
    }

    public final String getRoutesPath() {
        return routesPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$1(Runnable r) {
        Thread $this$worker_u24lambda_u241_u24lambda_u240 = new Thread(r, "xnet-sync");
        $this$worker_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$worker_u24lambda_u241_u24lambda_u240;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    public final Stage2 currentStage2() {
        boolean z;
        Stage2 stage2 = stage2Now;
        if (stage2 != null) {
            if (routesPath == null) {
                z = false;
            } else {
                File file = routesFile;
                if (file == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routesFile");
                    file = null;
                }
                if (file.exists()) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                return stage2;
            }
        }
        return null;
    }

    public final String offReason() {
        return lastOffReason;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (routesPath != null) {
            return;
        }
        File $this$init_u24lambda_u243 = new File(context.getFilesDir(), "net");
        $this$init_u24lambda_u243.mkdirs();
        routesFile = new File($this$init_u24lambda_u243, "xnet.routes");
        mapDir = new File($this$init_u24lambda_u243, "xnet-map");
        guestResolvConf = new File(context.getFilesDir(), "alpine-rootfs/etc/resolv.conf");
        File file = routesFile;
        Unit unit = null;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routesFile");
            file = null;
        }
        routesPath = file.getAbsolutePath();
        File file2 = routesFile;
        if (file2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routesFile");
            file2 = null;
        }
        if (file2.delete()) {
            AppLogger.INSTANCE.info("Network", "[Net][Xparent] removed the routes file of an earlier process");
        }
        File file3 = mapDir;
        if (file3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDir");
            file3 = null;
        }
        File[] fileArrListFiles = file3.listFiles();
        if (fileArrListFiles != null) {
            for (File file4 : fileArrListFiles) {
                file4.delete();
            }
        }
        NetworkRuntime.INSTANCE.addListener(new Function1() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ShellTransparentNet.init$lambda$5((NetworkRuntime.Snapshot) obj);
            }
        });
        try {
            Result.Companion companion = Result.Companion;
            final ShellTransparentNet $this$init_u24lambda_u246 = this;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService(ConnectivityManager.class);
            if (connectivityManager != null) {
                connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: com.openminis.app.network.ShellTransparentNet$init$3$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLinkPropertiesChanged(Network network, LinkProperties lp) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        Intrinsics.checkNotNullParameter(lp, "lp");
                        this.$this_runCatching.sync("network change");
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        this.$this_runCatching.sync("network lost");
                    }
                });
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$5(NetworkRuntime.Snapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.sync("runtime gen=" + it.getGeneration());
        return Unit.INSTANCE;
    }

    public final void sync(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (routesPath == null) {
            return;
        }
        worker.execute(new Runnable() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ShellTransparentNet.sync$lambda$9(reason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sync$lambda$9(String $reason) {
        Object obj;
        ShellTransparentNet $this$sync_u24lambda_u249_u24lambda_u247 = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            $this$sync_u24lambda_u249_u24lambda_u247.syncNow($reason);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            INSTANCE.off("sync failed: " + it.getMessage());
        }
    }

    public static /* synthetic */ void awaitIdle$default(ShellTransparentNet shellTransparentNet, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 5000;
        }
        shellTransparentNet.awaitIdle(j);
    }

    public final void awaitIdle(long timeoutMs) {
        if (routesPath == null) {
            return;
        }
        Future<?> futureSubmit = worker.submit(new Runnable() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ShellTransparentNet.awaitIdle$lambda$10();
            }
        });
        try {
            Result.Companion companion = Result.Companion;
            ShellTransparentNet shellTransparentNet = this;
            Result.constructor-impl(futureSubmit.get(timeoutMs, TimeUnit.MILLISECONDS));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void awaitIdle$lambda$10() {
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    private final void syncNow(String reason) throws TailscaleNode.NodeException {
        Stage2 stage2;
        String text;
        NetworkRuntime.Snapshot snap = NetworkRuntime.INSTANCE.getSnapshot();
        NetworkSettings settings = (NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue();
        String decision = wanted$app_githubDebug(settings.getForceDirect(), snap.getPort() != null, snap.route(SHELL_TAG), snap.getTailscaleEnabled());
        if (decision != null) {
            off(decision);
            return;
        }
        JSONObject hook = TailscaleNode.INSTANCE.hookRoutes2(SHELL_TAG, localPrefixes(), guestResolvers());
        List<String> listSyncNow$list = syncNow$list(hook, "hook");
        List<String> listSyncNow$list2 = syncNow$list(hook, "exempt");
        if (listSyncNow$list.isEmpty()) {
            off("nothing to hook (route=" + hook.optString("route") + ", tailnet=" + hook.optBoolean("tailnet") + ")");
            return;
        }
        File file = mapDir;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDir");
            file = null;
        }
        file.mkdirs();
        TailscaleNode tailscaleNode = TailscaleNode.INSTANCE;
        File file2 = mapDir;
        if (file2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDir");
            file2 = null;
        }
        String absolutePath = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        TailscaleNode.XparentPorts ports = tailscaleNode.xparentStart(absolutePath, SHELL_TAG);
        listening = true;
        boolean failClosed = settings.getExitNodeFailClosed() && Intrinsics.areEqual(hook.optString("route"), "tailscale") && hook.optBoolean("everything");
        if (ports.getUdpPort() <= 0 || snap.getPort() == null) {
            stage2 = null;
        } else {
            if (snap.getPassword().length() > 0) {
                stage2 = new Stage2(ports.getUdpPort(), snap.getPort().intValue(), SHELL_TAG, snap.getPassword(), syncNow$list(hook, "udpHook"), syncNow$list(hook, "resolvers"), hook.optBoolean("dnsIntercept"), failClosed);
            } else {
                stage2 = null;
            }
        }
        Stage2 stage3 = stage2;
        int port4 = ports.getPort4();
        int port6 = ports.getPort6();
        File file3 = mapDir;
        if (file3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDir");
            file3 = null;
        }
        String absolutePath2 = file3.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String text2 = routesText$app_githubDebug(port4, port6, absolutePath2, listSyncNow$list, listSyncNow$list2, stage3);
        if (Intrinsics.areEqual(text2, lastText)) {
            File file4 = routesFile;
            if (file4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routesFile");
                file4 = null;
            }
            if (file4.exists()) {
                return;
            }
        }
        File file5 = routesFile;
        if (file5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routesFile");
            file5 = null;
        }
        File parentFile = file5.getParentFile();
        File file6 = routesFile;
        if (file6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routesFile");
            file6 = null;
        }
        File tmp = new File(parentFile, file6.getName() + ".tmp");
        FilesKt.writeText$default(tmp, text2, (Charset) null, 2, (Object) null);
        File file7 = routesFile;
        if (file7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routesFile");
            file7 = null;
        }
        if (!tmp.renameTo(file7)) {
            tmp.delete();
            off("could not write the routes file");
            return;
        }
        lastText = text2;
        lastOffReason = null;
        stage2Now = stage3;
        AppLogger appLogger = AppLogger.INSTANCE;
        int size = listSyncNow$list.size();
        int size2 = listSyncNow$list2.size();
        String strOptString = hook.optString("route");
        boolean zOptBoolean = hook.optBoolean("everything");
        if (stage3 != null) {
            int size3 = stage3.getUdpHook().size();
            String strJoinToString$default = CollectionsKt.joinToString$default(stage3.getResolvers(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "-";
            }
            text = " udp=" + size3 + " resolvers=" + ((Object) strJoinToString$default) + " dns=" + (stage3.getDns() ? "intercept" : "direct") + " failClosed=" + stage3.getFailClosed();
            if (text == null) {
            }
            appLogger.info("Network", "[Net][Xparent] routes: " + size + " hook, " + size2 + " exempt, route=" + strOptString + " everything=" + zOptBoolean + text + " (" + reason + ")");
        }
        text = " udp=off";
        appLogger.info("Network", "[Net][Xparent] routes: " + size + " hook, " + size2 + " exempt, route=" + strOptString + " everything=" + zOptBoolean + text + " (" + reason + ")");
    }

    private static final List<String> syncNow$list(JSONObject hook, String key) {
        ArrayList arrayList;
        JSONArray a = hook.optJSONArray(key);
        if (a != null) {
            Iterable $this$map$iv = RangesKt.until(0, a.length());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            IntIterator it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = it.nextInt();
                destination$iv$iv.add(a.optString(item$iv$iv));
            }
            arrayList = (List) destination$iv$iv;
        } else {
            arrayList = null;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public final String wanted$app_githubDebug(boolean forceDirect, boolean entryUp, NetworkRoute shellRoute, boolean tailnetUsable) {
        Intrinsics.checkNotNullParameter(shellRoute, "shellRoute");
        if (forceDirect) {
            return "Restore Direct Connections";
        }
        if (!entryUp) {
            return "no local entry";
        }
        if (!Intrinsics.areEqual(shellRoute, NetworkRoute.Direct.INSTANCE) || tailnetUsable) {
            return null;
        }
        return "shell direct and no usable tailnet";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    private final void off(String reason) {
        boolean removed;
        File file = routesFile;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routesFile");
            file = null;
        }
        if (file.exists()) {
            File file2 = routesFile;
            if (file2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routesFile");
                file2 = null;
            }
            if (file2.delete()) {
                removed = true;
            } else {
                removed = false;
            }
        } else {
            removed = false;
        }
        lastText = null;
        stage2Now = null;
        if (listening) {
            TailscaleNode.INSTANCE.xparentStop();
            listening = false;
        }
        if (removed || !Intrinsics.areEqual(reason, lastOffReason)) {
            if (removed || lastOffReason != null) {
                AppLogger.INSTANCE.info("Network", "[Net][Xparent] off: " + reason + " - shell connections go direct");
            }
            lastOffReason = reason;
        }
    }

    /* JADX INFO: compiled from: ShellTransparentNet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003Je\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006)"}, d2 = {"Lcom/openminis/app/network/ShellTransparentNet$Stage2;", "", "udpPort", "", "socksPort", MainScreenWatch.KEY_USER, "", "password", "udpHook", "", "resolvers", "dns", "", "failClosed", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZ)V", "getUdpPort", "()I", "getSocksPort", "getUser", "()Ljava/lang/String;", "getPassword", "getUdpHook", "()Ljava/util/List;", "getResolvers", "getDns", "()Z", "getFailClosed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Stage2 {
        public static final int $stable = 8;
        private final boolean dns;
        private final boolean failClosed;
        private final String password;
        private final List<String> resolvers;
        private final int socksPort;
        private final List<String> udpHook;
        private final int udpPort;
        private final String user;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getUdpPort() {
            return this.udpPort;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSocksPort() {
            return this.socksPort;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUser() {
            return this.user;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final List<String> component5() {
            return this.udpHook;
        }

        public final List<String> component6() {
            return this.resolvers;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getDns() {
            return this.dns;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getFailClosed() {
            return this.failClosed;
        }

        public final Stage2 copy(int udpPort, int socksPort, String user, String password, List<String> udpHook, List<String> resolvers, boolean dns, boolean failClosed) {
            Intrinsics.checkNotNullParameter(user, MainScreenWatch.KEY_USER);
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(udpHook, "udpHook");
            Intrinsics.checkNotNullParameter(resolvers, "resolvers");
            return new Stage2(udpPort, socksPort, user, password, udpHook, resolvers, dns, failClosed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Stage2)) {
                return false;
            }
            Stage2 stage2 = (Stage2) other;
            return this.udpPort == stage2.udpPort && this.socksPort == stage2.socksPort && Intrinsics.areEqual(this.user, stage2.user) && Intrinsics.areEqual(this.password, stage2.password) && Intrinsics.areEqual(this.udpHook, stage2.udpHook) && Intrinsics.areEqual(this.resolvers, stage2.resolvers) && this.dns == stage2.dns && this.failClosed == stage2.failClosed;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.udpPort) * 31) + Integer.hashCode(this.socksPort)) * 31) + this.user.hashCode()) * 31) + this.password.hashCode()) * 31) + this.udpHook.hashCode()) * 31) + this.resolvers.hashCode()) * 31) + Boolean.hashCode(this.dns)) * 31) + Boolean.hashCode(this.failClosed);
        }

        public String toString() {
            return "Stage2(udpPort=" + this.udpPort + ", socksPort=" + this.socksPort + ", user=" + this.user + ", password=" + this.password + ", udpHook=" + this.udpHook + ", resolvers=" + this.resolvers + ", dns=" + this.dns + ", failClosed=" + this.failClosed + ")";
        }

        public Stage2(int udpPort, int socksPort, String user, String password, List<String> list, List<String> list2, boolean dns, boolean failClosed) {
            Intrinsics.checkNotNullParameter(user, MainScreenWatch.KEY_USER);
            Intrinsics.checkNotNullParameter(password, "password");
            Intrinsics.checkNotNullParameter(list, "udpHook");
            Intrinsics.checkNotNullParameter(list2, "resolvers");
            this.udpPort = udpPort;
            this.socksPort = socksPort;
            this.user = user;
            this.password = password;
            this.udpHook = list;
            this.resolvers = list2;
            this.dns = dns;
            this.failClosed = failClosed;
        }

        public final int getUdpPort() {
            return this.udpPort;
        }

        public final int getSocksPort() {
            return this.socksPort;
        }

        public final String getUser() {
            return this.user;
        }

        public final String getPassword() {
            return this.password;
        }

        public final List<String> getUdpHook() {
            return this.udpHook;
        }

        public final List<String> getResolvers() {
            return this.resolvers;
        }

        public final boolean getDns() {
            return this.dns;
        }

        public final boolean getFailClosed() {
            return this.failClosed;
        }
    }

    public static /* synthetic */ String routesText$app_githubDebug$default(ShellTransparentNet shellTransparentNet, int i, int i2, String str, List list, List list2, Stage2 stage2, int i3, Object obj) {
        Stage2 stage3;
        if ((i3 & 32) == 0) {
            stage3 = stage2;
        } else {
            stage3 = null;
        }
        return shellTransparentNet.routesText$app_githubDebug(i, i2, str, list, list2, stage3);
    }

    public final String routesText$app_githubDebug(int port4, int port6, String mapDir2, List<String> hook, List<String> exempt, Stage2 stage2) {
        Intrinsics.checkNotNullParameter(mapDir2, "mapDir");
        Intrinsics.checkNotNullParameter(hook, "hook");
        Intrinsics.checkNotNullParameter(exempt, "exempt");
        StringBuilder sb = new StringBuilder();
        sb.append("# MinisApp Settings > Network -> proot xnet (FEAT-261021-11)\n");
        sb.append("port4 ").append(port4).append('\n');
        if (port6 > 0) {
            sb.append("port6 ").append(port6).append('\n');
        }
        sb.append("map ").append(mapDir2).append('\n');
        Iterator<T> it = hook.iterator();
        while (it.hasNext()) {
            sb.append("hook ").append((String) it.next()).append('\n');
        }
        Iterator<T> it2 = exempt.iterator();
        while (it2.hasNext()) {
            sb.append("exempt ").append((String) it2.next()).append('\n');
        }
        if (stage2 != null) {
            sb.append("udpport ").append(stage2.getUdpPort()).append('\n');
            sb.append("socks ").append(stage2.getSocksPort()).append('\n');
            sb.append("user ").append(stage2.getUser()).append('\n');
            sb.append("pass ").append(stage2.getPassword()).append('\n');
            Iterator<T> it3 = stage2.getUdpHook().iterator();
            while (it3.hasNext()) {
                sb.append("udphook ").append((String) it3.next()).append('\n');
            }
            Iterator<T> it4 = stage2.getResolvers().iterator();
            while (it4.hasNext()) {
                sb.append("resolver ").append((String) it4.next()).append('\n');
            }
            sb.append("dns ").append(stage2.getDns() ? 1 : 0).append('\n');
            if (stage2.getFailClosed()) {
                sb.append("failclosed 1\n");
            }
        }
        return sb.toString();
    }

    private final List<String> guestResolvers() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ShellTransparentNet $this$guestResolvers_u24lambda_u2421 = this;
            File file = guestResolvConf;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestResolvConf");
                file = null;
            }
            obj = Result.constructor-impl($this$guestResolvers_u24lambda_u2421.parseResolvers$app_githubDebug(FilesKt.readText$default(file, (Charset) null, 1, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final List<String> parseResolvers$app_githubDebug(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(text), new Function1() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return ShellTransparentNet.parseResolvers$lambda$22((String) obj);
            }
        }), new Function1() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ShellTransparentNet.parseResolvers$lambda$23((List) obj));
            }
        }), new Function1() { // from class: com.openminis.app.network.ShellTransparentNet$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return ShellTransparentNet.parseResolvers$lambda$24((List) obj);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List parseResolvers$lambda$22(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Regex("\\s+").split(StringsKt.trim(StringsKt.substringBefore$default(it, '#', (String) null, 2, (Object) null)).toString(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseResolvers$lambda$23(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.size() >= 2 && Intrinsics.areEqual(it.get(0), "nameserver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseResolvers$lambda$24(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.substringBefore$default((String) it.get(1), '%', (String) null, 2, (Object) null);
    }

    private final List<String> localPrefixes() {
        Object obj;
        Object obj2;
        String it;
        ArrayList arrayList;
        try {
            Result.Companion companion = Result.Companion;
            ShellTransparentNet shellTransparentNet = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                arrayList = list;
            } else {
                arrayList = null;
            }
            obj = Result.constructor-impl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List<NetworkInterface> all = (List) (Result.isFailure-impl(obj) ? null : obj);
        if (all == null) {
            all = CollectionsKt.emptyList();
        }
        LinkedHashSet out = new LinkedHashSet();
        for (NetworkInterface ni : all) {
            try {
                Result.Companion companion3 = Result.Companion;
                ShellTransparentNet shellTransparentNet2 = this;
                obj2 = Result.constructor-impl(Boolean.valueOf(!ni.isUp() || ni.isLoopback() || ni.isPointToPoint()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = true;
            }
            if (!((Boolean) obj2).booleanValue()) {
                for (InterfaceAddress ia : ni.getInterfaceAddresses()) {
                    InetAddress a = ia.getAddress();
                    if (a != null && !a.isLinkLocalAddress() && !a.isLoopbackAddress() && (it = maskedPrefix$app_githubDebug(a, ia.getNetworkPrefixLength())) != null) {
                        out.add(it);
                    }
                }
            }
        }
        return CollectionsKt.toList(out);
    }

    public final String maskedPrefix$app_githubDebug(InetAddress a, int length) {
        String hostAddress;
        Intrinsics.checkNotNullParameter(a, "a");
        byte[] bytes = a.getAddress();
        int max = bytes.length * 8;
        if (!(1 <= length && length <= max)) {
            return null;
        }
        int length2 = bytes.length;
        for (int i = 0; i < length2; i++) {
            int keep = RangesKt.coerceIn(length - (i * 8), 0, 8);
            bytes[i] = (byte) (bytes[i] & (255 << (8 - keep)) & 255);
        }
        String host = (((a instanceof Inet4Address) || (a instanceof Inet6Address)) && (hostAddress = InetAddress.getByAddress(bytes).getHostAddress()) != null) ? StringsKt.substringBefore$default(hostAddress, '%', (String) null, 2, (Object) null) : null;
        if (host == null) {
            return null;
        }
        return host + "/" + length;
    }

    public final List<String> prootArgs(File proot) {
        Intrinsics.checkNotNullParameter(proot, "proot");
        String routes = routesPath;
        if (routes != null && new File(routes).exists() && prootSupportsXnet(proot)) {
            return CollectionsKt.listOf("--xnet=" + routes);
        }
        return CollectionsKt.emptyList();
    }

    public final boolean prootSupportsXnet(File proot) {
        Object obj;
        Intrinsics.checkNotNullParameter(proot, "proot");
        Boolean bool = prootSupport;
        if (bool != null) {
            boolean it = bool.booleanValue();
            return it;
        }
        try {
            Result.Companion companion = Result.Companion;
            ShellTransparentNet shellTransparentNet = this;
            Process p = new ProcessBuilder(proot.getAbsolutePath(), "--help").redirectErrorStream(true).start();
            InputStream inputStream = p.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            String text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
            p.waitFor(3L, TimeUnit.SECONDS);
            obj = Result.constructor-impl(Boolean.valueOf(StringsKt.contains$default(text, "--xnet", false, 2, (Object) null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean ok = ((Boolean) obj).booleanValue();
        prootSupport = Boolean.valueOf(ok);
        AppLogger.INSTANCE.info("Network", "[Net][Xparent] proot " + (ok ? "supports" : "does NOT support") + " --xnet");
        return ok;
    }
}
